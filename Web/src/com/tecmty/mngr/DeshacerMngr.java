package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AclaracionEdoCtaVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisCreditNoteCancelledDO;
import com.tecmty.db.bean.HisDiscountsDO;
import com.tecmty.db.bean.HisDiscountsVO;
import com.tecmty.db.bean.HisInvoiceXMLDO;
import com.tecmty.db.bean.HisPartialityDO;
import com.tecmty.db.bean.HisPartialityVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.dao.HisCreditNoteCancelledDAO;
import com.tecmty.db.dao.HisInvoiceXMLDAO;
import com.tecmty.db.dao.HisPartialityDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.util.XML;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class DeshacerMngr {
    private static Log log = LogFactory.getLog(DiscountsMngr.class);

    /**
     * Query que actualiza la cabecera de un descuento.
     * Cambia el estatus a APLICADO o CANCELADO POR SISTEMA según corresponda.
     * Se concatena en la función "undoDiscount()" su clausula WHERE.
     */
    private static final String UPDATE_HIS_DISC_STATUS = 
        "UPDATE HIS_DISCOUNTS SET HDISC_STATUS = ?, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?  WHERE HDISC_ID IN ";

    /**
     * Query que actualiza la bandera CANCELLED_FLAG en la tabla RELATIONSHIP_UUID.
     * esto para la cancelación de descuentos..
     */  
    private static final String UPDATE_RELATIONSHIP_UUID_CANCELLED_FLAG=
        "UPDATE RELATIONSHIP_UUID SET CANCELLED_FLAG = 1, LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ? WHERE CNOTE_ID = ? AND MAIN_UUID =?";
    /**
     * Query que actualiza a los movimientos por un descuento CANCELADO POR SISTEMA.
     * Cambia el estatus a  PAGADO PARCIALMENTE o SALDO PENDIENTE según corresponda.
     * Quita el id de descuento y pone en 0 la cantidad de descuento, además de recalcular sus impuestos y total.
     * Se concatena en la función "undoDiscount()" su clausula WHERE.
     */
    private static final String UNDO_DISCOUNTS_MOVS = 
        "UPDATE MOVEMENTS SET HDISC_ID = NULL, MOV_AMOUNT_DISCOUNT = ?, MOVS_ID = DECODE( MOV_AMOUNT_PAID, 0, ?, ?), " + 
        "       LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?, " + 
        "	MOV_AMOUNT_TAX1 =(MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX1/100), " + 
        "       MOV_AMOUNT_TAX2 =(MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX2/100), " + 
        "       MOV_AMOUNT_TAX3 =(MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX3/100), " + 
        "	MOV_TOTAL = MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT + " + 
        "       ((MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX1/100)) + " + 
        "       ((MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX2/100)) + " + 
        "       ((MOV_SUBTOTAL - MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX3/100)) " + 
        "WHERE HDISC_ID IN ";

    private static final String CHECK_HDISC = 
        "SELECT HDISC_ID, CNOTE_ID FROM HIS_DISCOUNTS WHERE HDISC_ID = ? AND HDISC_STATUS NOT IN ?";

    public static String undoDiscount(String discId, String userId, String tipo,HttpServletRequest request ) throws FileNotFoundException, 
                                                            SCAException, 
                                                            Exception {
        String sRet = "";
        String sRetCan = "";
        long bandDescuento = 0;
        long bandCancelDesc = 0;
        List UUID = new ArrayList();
        String oldName = "";
        String newName = "";
        List CancelFlagUUID = new ArrayList();
        boolean bandValDesc = true;
        boolean bandmlEx = true;
        try {
            bandDescuento = getValidaDescuento(Long.parseLong(discId));
            bandValDesc = 
                    getValidaDescuentosNoAplicados(Long.parseLong(discId));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (bandDescuento > 0 || 
            bandValDesc == true) { //primero validamos que el id del historico de descuentos exista, si existe procedemos a deshacer el descuento
            Connection con = null;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                Date dNow = new Timestamp(System.currentTimeMillis());
                List lParams = new ArrayList();
                //lParams.add(discId);
                List lUndoIds = new ArrayList();
                lUndoIds.add(discId);
                lParams.add(discId);
                lParams.add(Constants.CANCELADO_POR_SISTEMA);
                List lvalidate = 
                    DataAccessObject.select(CHECK_HDISC, lParams, con, 
                                            new ConnectorVO());
                //Se lleva a cabo deshacer el Descuento
                if (lvalidate.size() > 0) {
                
                    //Cancela el folio con el SAT
                    
                    long cNoteId=((HisDiscountsDO)HisDiscountsDO.buildFromDO( (HashMap)lvalidate.get(0) )).getCNoteId();
                    HisCreditNoteCancelledDO cNoteCanDO = new HisCreditNoteCancelledDO();
                    HisInvoiceXMLDO doTmp1 = new HisInvoiceXMLDO();
                    doTmp1.setCnoteId(cNoteId);
                    
                    //valida si hay UUID Relacionados con bandera CancelledFlag = 1
                    CancelFlagUUID = getUUID_CancelledFlag(cNoteId,con);
                        //for (Iterator it = CancelFlagUUID.iterator(); it.hasNext(); ) {
                    for (int i = 0; i < CancelFlagUUID.size(); i++) {
                        
                            try {
                                
                                HisInvoiceXMLDO note = (HisInvoiceXMLDO)HisInvoiceXMLDAO.select(doTmp1, null,con).get(i);
								//armo el nombre
                                oldName = note.get("XML_NAME").toString();
                                newName = oldName.replaceAll(".xml","_C.xml");
								//actualizo nombre
								List params = new ArrayList();
								params.add(newName);
								params.add(String.valueOf(cNoteId));
								params.add(oldName);
								int j = DataAccessObject.executeUpdate(UPDATE_NAME_CNOTE, params, con, new ConnectorVO());
								log.debug("Nombre xml: " + j);
								cNoteCanDO.setCancellationUser(userId);
								cNoteCanDO.setCancellationDate(dNow);
								cNoteCanDO.setCnoteId(cNoteId);
								//double CNoteId = Double.parseDouble(note.get("CNOTE_ID").toString());
                                 
								FacturacionVO voTmp = (FacturacionVO)CancelFlagUUID.get(i);
								//Cambia bandera CancelledFlag = 1 --> Table Relationship_UUID 
								List lParamsCancelFlag = new ArrayList();
								/*SE COMENTA EL LLAMADO AL TIMBRADO DE  CANCELACION DE DESCUENTOS*************/
								/*HashMap hmCancelaCFDI = CFDI2013Mngr.generateCancelledCFDI(cNoteId , con,"DCTO");
								if(((String)hmCancelaCFDI.get("CANCELADO")).equals("NO")){
									String sMessage = "CFDIERROR Error al Cancelar el CFDI: ";
									if( !((String)hmCancelaCFDI.get("ESTATUSUUID")).equals("") )
										sMessage += hmCancelaCFDI.get("ESTATUSUUID");
									else
										sMessage += hmCancelaCFDI.get("XML");
									throw new Exception(sMessage);
								}*/
								//TODO Se almacena el XML respuesta de cancelacion
								//cNoteCanDO.setXmlResponse((String)hmCancelaCFDI.get("XML"));
								cNoteCanDO.setUUID(voTmp.getUUID());
								//EL INSERT LO HACE DENTRO DE LA ITEACION POR CADA XML
								HisCreditNoteCancelledDAO.insert(cNoteCanDO, con);
								
								lParamsCancelFlag.add(Constants.USER_SYSTEM);
								lParamsCancelFlag.add(dNow);
								lParamsCancelFlag.add(new Long(cNoteId));
								lParamsCancelFlag.add(voTmp.getUUID());
								DataAccessObject.executeUpdate(UPDATE_RELATIONSHIP_UUID_CANCELLED_FLAG, lParamsCancelFlag, con, new ConnectorVO());
								
								
								
                            }
                            //si ocurre algun error en la cancelación, si no se concluyo, lanza mensaje siguiente.
                            catch (Exception e ) {
                                log.error(e.getMessage());
                                String sError = "El proceso de Cancelación se inició, pero quedó inconcluso <br><br>Favor de intentarlo nuevamente hasta finalizar el proceso<br><br>Si persiste el problema póngase en contacto con Sistemas<br><br>";
                                request.setAttribute("CancelUUID", sError);
                                throw new Exception(sError);   
                            }
                        	con.commit();
                        }
                    
                    if(1==1){
                    	HisInvoiceXMLDO note = (HisInvoiceXMLDO)HisInvoiceXMLDAO.select(doTmp1, null,con).get(0);
						//armo el nombre
	                    oldName = note.get("XML_NAME").toString();
	                    newName = oldName.replaceAll(".xml","_C.xml");
                    }    
                    
                    
                    
                    //TODO Crear XML de Respuesta
                    List lXML = new ArrayList();
                    XML obTmp = new XML(oldName);
                    obTmp.setNuevoNombre(newName);
                    lXML.add(obTmp);
                    if(tipo.length() == 0){
                        tipo = ((HashMap)lvalidate.get(0)).get("CNOTE_ID") != null ? "cuenta" : "folio";
                    }
                    bandmlEx = false;
                    generateXMLCancel(dNow,tipo,oldName,newName,request);
                    //CFDI2013Mngr.generateCancelledCFDI(Long.pasreLong())///TODO la cancelacion
                    //Parámetros para la atualización de HIS_DISOCUNTS
                    sRet = "ok";
                    bandmlEx = true;
                    lParams = new ArrayList();
                    lParams.add(Constants.STATUS_DESCUENTO_CANCELADO);
                    lParams.add(userId);
                    lParams.add(dNow);
                    //Parámetros para la actualización de MOVEMENTS
                    List lParamsMovs = new ArrayList();
                    lParamsMovs.add(new Long(Constants.DEFAULT_0));
                    lParamsMovs.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
                    lParamsMovs.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
                    lParamsMovs.add(userId);
                    lParamsMovs.add(dNow);
                    String sSQL = "( ";
                    for (Iterator it = lUndoIds.iterator(); it.hasNext(); ) {
                        long idTmp = Long.parseLong(String.valueOf(it.next()));
                        lParams.add(new Long(idTmp));
                        lParamsMovs.add(new Long(idTmp));
                        sSQL += "?";
                        if (it.hasNext())
                            sSQL += ", ";
                    }
                    sSQL += " )";
                    //Cambia estatus a Headers de Descuentos
                    DataAccessObject.executeUpdate(UPDATE_HIS_DISC_STATUS + 
                                                   sSQL, lParams, con, 
                                                   new ConnectorVO());
                    //Deshace descuentos en Movimientos
                    DataAccessObject.executeUpdate(UNDO_DISCOUNTS_MOVS + sSQL, 
                                                   lParamsMovs, con, 
                                                   new ConnectorVO());
                    
                }
                con.commit();
            } catch (Exception e) {
                log.error(e.getMessage());
                try {
                    con.rollback();
                    sRet = "error";
                } catch (SQLException f) {
                    log.error(f.getMessage());
                }
            } finally {
                try {
                    if (con != null)
                        con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }

        }
        if (bandValDesc == true && 
            !sRet.equals("ok") && bandmlEx==true) //si no existe procedemos a mandar el mensaje al usuario
            sRet = "noexiste";
        else if (bandValDesc == false && 
                 bandDescuento == 0) //Si esta pagado parcialmente o totalmente
            sRet = "pagoParcial";
        else if (bandmlEx == false) //Cuando el Xml del descuento a cancelar no existe en el directorio
            sRet = "CancelUUID";

        return sRet;
    }
    
    private static final String UPDATE_NAME_CNOTE =
        "UPDATE HIS_INVOICE_X_XML SET XML_NAME = ? WHERE CNOTE_ID = ? AND XML_NAME = ?";

    private static final String UPDATE_MOV_CANCELADOS_X_PARCIALIDAD = 
        "UPDATE MOVEMENTS SET MOVS_ID = ? ,LAST_UPDATE_USER = ?, LAST_UPDATE_DATETIME = ?, HPAR_ID = NULL WHERE MOV_ID = ? ";

    public static String undoPartialities(String hParId, String cuenta, 
                                          String usuario) {
        String sRet = "ok";
        long idParcialidad = 0;
        try {
            long bandParcialidad = 0;
            if (hParId.equals("")) {
                idParcialidad = getUltimaParcialidad(Long.parseLong(cuenta));
            } else
                idParcialidad = Long.parseLong(hParId);
            if (idParcialidad == 0)
                bandParcialidad = 0;
            else
                bandParcialidad = getValidaParcialidad(idParcialidad);
            if (bandParcialidad > 
                0) { //primero validamos que el id de la parcialidad a deshacer exista, si existe continuamos...
                long contador = getParcialidadSobreParcialidad(idParcialidad);
                if (contador > 
                    0) { //ahora validamos que el id de la parcialidad no sea sobre una parcialidad (parcialidad sobre parcialidad)
                    sRet = "advertencia";
                } else { // si  no procedemos a deshacer la parcialidad
                    try {
                        Date dNow = 
                            new Timestamp(System.currentTimeMillis()); //Obtenemos Fecha de hoy
                        MovementsDO movCanFilter = 
                            new MovementsDO(); // Creo DO movimientos
                        movCanFilter.setHparId(idParcialidad); //Le paso el Hpar_id para filtro
                        List lMovCanParcialidad = 
                            MovementsDAO.select(movCanFilter, 
                                                (MovementsDO)null, 
                                                null); //Traigo movimientos cancelados por la parcialidad
                        MovementsDO movCreadosFilter = 
                            new MovementsDO(); // Creo DO movimientos
                        movCreadosFilter.setHparIdParent(idParcialidad); //Le paso el Hpar_id para filtro
                        List lMovCreadosParcialidad = 
                            MovementsDAO.select(movCreadosFilter, 
                                                (MovementsDO)null, 
                                                null); //Traigo movimientos creados por la parcialidad      
                        long noCancelar = 0;
                        for (Iterator i = lMovCreadosParcialidad.iterator(); 
                             i.hasNext(); 
                        ) { //vamos a iterar por cada parcialidad creada
                            MovementsDO movDO = (MovementsDO)i.next();
                            if (movDO.getMovsId() == Constants.STATUS_PAGADO || 
                                movDO.getMovsId() == 
                                Constants.STATUS_PAGADO_PARCIALMENTE || 
                                movDO.getMovsId() == 
                                Constants.STATUS_MONTO_CANCELADO_PARCIALIDAD) {
                                noCancelar = 1;
                            }
                        }
                        if (noCancelar == 0) {
                            //-------------------------------------------------------------------------------------
                            //---------------------ABRIMOS CONECCION PARA INICIAR TRANSACCION ---------------------
                            //-------------------------------------------------------------------------------------
                            Connection con;
                            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                            try {
                                //-------------------------------------------------------------------------------------
                                //-----------------------MODIFICAMOS LA TABLA DE HIS_PARTIALITY------------------------
                                //-------------------------------------------------------------------------------------
                                HisPartialityDO updateVal = 
                                    new HisPartialityDO();
                                updateVal.setHparStatus(Constants.CANCELADO_POR_SISTEMA);
                                updateVal.setLastUpdateDatetime(dNow);
                                updateVal.setLastUpdateUser(usuario);
                                HisPartialityDO updateFilter = 
                                    new HisPartialityDO();
                                updateFilter.setHparId(idParcialidad);

                                if (HisPartialityDAO.update(updateVal, 
                                                            updateFilter, 
                                                            con) == 
                                    1) { //Checamos consistencia de datos
                                    //-----------------------SE ACTUALIZAN LOS MOVIMIENTOS----------------------
                                    //-----------------------CANCELADOS POR LA PARCIALIDAD----------------------
                                    //---------------------------QUE SE VA A CANCELAR---------------------------
                                    long countMovActulizados = 0;
                                    for (Iterator i = 
                                         lMovCanParcialidad.iterator(); 
                                         i.hasNext(); ) {
                                        List lParams = new ArrayList();
                                        MovementsDO movDoTemp = 
                                            (MovementsDO)i.next();
                                        if (movDoTemp.getMovAmountPaid() > 0)
                                            lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
                                        else
                                            lParams.add(new Long(Constants.STATUS_SALDO_PENDIENTE));
                                        lParams.add(new String(usuario));
                                        lParams.add(dNow);
                                        lParams.add(new Long(movDoTemp.getMovId()));
                                        countMovActulizados = 
                                                countMovActulizados + 
                                                DataAccessObject.executeUpdate(UPDATE_MOV_CANCELADOS_X_PARCIALIDAD, 
                                                                               lParams, 
                                                                               con, 
                                                                               new ConnectorVO());
                                    }
                                    //-----------------------SE CANCELAN LOS MOVIMIENTOS------------------------
                                    //-----------------------GENERADOS POR LA PARCIALIDAD-----------------------
                                    //---------------------------QUE SE VA A CANCELAR---------------------------
                                    long countParCanceladas = 0;
                                    for (Iterator i = 
                                         lMovCreadosParcialidad.iterator(); 
                                         i.hasNext(); ) {
                                        MovementsDO movDoTemp = 
                                            (MovementsDO)i.next();
                                        MovementsDO movDoFilter = 
                                            new MovementsDO();
                                        movDoFilter.setMovId(movDoTemp.getMovId());
                                        MovementsDO newMovDO = 
                                            new MovementsDO();
                                        newMovDO.setMovsId(Constants.STATUS_MONTO_CANCELADO_POR_SISTEMA);
                                        newMovDO.setLastUpdateDateTime(dNow);
                                        newMovDO.setLastUpdateUser(usuario);
                                        countParCanceladas = 
                                                countParCanceladas + 
                                                MovementsDAO.update(newMovDO, 
                                                                    movDoFilter, 
                                                                    con);
                                    }
                                    if ((countParCanceladas + 
                                         countMovActulizados) == 
                                        (lMovCreadosParcialidad.size() + 
                                         lMovCanParcialidad.size())) {
                                        con.commit();
                                        log.debug("Movimientos modificados =" + 
                                                  (countParCanceladas + 
                                                   countMovActulizados));
                                    } else {
                                        log.error("OJO: No se pudieron modificar todos los movimientos");
                                        sRet = "error";
                                        con.rollback();
                                    }
                                } else {
                                    log.error("OJO: No se pudO modificar His_Partiality");
                                    sRet = "error";
                                    con.rollback();
                                }
                            } catch (Exception e) {
                                log.error(e.getMessage());
                                sRet = "error";
                                con.rollback();
                            } finally {
                                if (con != null)
                                    con.close();
                            }
                        } else { //FIXME
                            //no se puede cancelar por que ES PARCIALIDFAD SOBRE PARCIALIDAD
                            log.error("OJO: pARCIALIDAD SOBRE PARCIALIDAD");
                            sRet = "error";
                        }
                    } catch (Exception e) {
                        log.error(e.getMessage());
                        sRet = "error";
                    }
                }

            } else { //la parcialidad no existe, mandamos el mensaje de que no existe dicha parcialidad
                sRet = "noexiste";
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }


        return sRet;
    }

    public static void addToList(List lista, long value) {
        boolean band = true;
        for (int i = 0; i < lista.size(); i++) {
            if (Long.parseLong(String.valueOf(lista.get(i))) == value)
                band = false;
        }
        if (band)
            lista.add(new Long(value));
    }


    private static final String GET_VALIDACION_PARCIALIDAD_SOBRE_PARCIALIDAD = 
        " SELECT COUNT(*) CONTADOR FROM MOVEMENTS WHERE HPAR_ID_PARENT = ? AND ( HDISC_ID IS NOT NULL OR MOVS_ID IN (?, ?, ?, ?, ?, ?) ) "; //FIXME

    public static long getParcialidadSobreParcialidad(long hparId) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        //lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(hparId));
        lParams.add(new Long(Constants.STATUS_PAGADO));
        lParams.add(new Long(Constants.STATUS_MONTO_CANCELADO_PARCIALIDAD));
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(new Long(Constants.STATUS_MONTO_CANCELADO));
        lParams.add(new Long(Constants.STATUS_SALDADO_DESCUENTO));
        lParams.add(new Long(Constants.STATUS_SALDADO_POR_SUBSIDIO));


        lTmp = 
DataAccessObject.select(GET_VALIDACION_PARCIALIDAD_SOBRE_PARCIALIDAD, lParams, 
                        null, new ConnectorVO());

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CONTADOR")).longValue();
        } else
            return 0;
    }

    private static final String UPDATE_HPAR_ID_MOVEMENTS = 
        "UPDATE MOVEMENTS SET HPAR_ID=NULL WHERE MOV_ID=? ";

    public static int UpdateHparId(long movId, 
                                   Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(movId));
        int iRet = 
            DataAccessObject.executeUpdate(UPDATE_HPAR_ID_MOVEMENTS, lParams, 
                                           conGlobal, new ConnectorVO());
        return iRet;

    }


    private static final String GET_VALIDACION_DESCUENTO_EXISTE = 
        "SELECT COUNT(*) CONTADOR FROM HIS_DISCOUNTS WHERE HDISC_ID = ? AND HDISC_STATUS = ? ";

    public static long getValidaDescuento(long hdiscId) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(new Long(hdiscId));
        lParams.add(new String(Constants.POR_APLICAR));

        lTmp = 
DataAccessObject.select(GET_VALIDACION_DESCUENTO_EXISTE, lParams, null, 
                        new ConnectorVO());

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CONTADOR")).longValue();
        } else
            return 0;
    }


    private static final String GET_VALIDACION_PARCIALIDAD_EXISTENTE = 
        "SELECT COUNT(*) CONTADOR FROM HIS_PARTIALITY WHERE HPAR_ID = ? AND HPAR_STATUS = ? ";

    public static long getValidaParcialidad(long hparId) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(new Long(hparId));
        lParams.add(new String(Constants.ACTIV));

        lTmp = 
DataAccessObject.select(GET_VALIDACION_PARCIALIDAD_EXISTENTE, lParams, null, 
                        new ConnectorVO());

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CONTADOR")).longValue();
        } else
            return 0;
    }


    private static final String GET_VALIDACION_DESCUENTOS_NO_APLICADOS = 
        "SELECT COUNT(*) CONTADOR FROM MOVEMENTS WHERE HDISC_ID = ? AND (MOVS_ID = ? OR MOVS_ID = ?) ";

    public static boolean getValidaDescuentosNoAplicados(long hdisc) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(String.valueOf(hdisc));
        lParams.add(String.valueOf(Constants.STATUS_PAGADO));
        lParams.add(String.valueOf(Constants.STATUS_PAGADO_PARCIALMENTE));
        lTmp = 
DataAccessObject.select(GET_VALIDACION_DESCUENTOS_NO_APLICADOS, lParams, null, 
                        new ConnectorVO());
        HashMap hmRow = (HashMap)lTmp.get(0);
        if ((long)Double.parseDouble((hmRow).get("CONTADOR").toString()) > 0) {
            return false;
        } else
            return true;
    }

    private static final String GET_ULTIMA_PARCIALIDAD_CUENTA = 
        " SELECT HPAR_ID FROM HIS_PARTIALITY " + 
        " WHERE ACC_ID =? AND CREATED_DATETIME = (SELECT MAX(CREATED_DATETIME) FROM HIS_PARTIALITY WHERE ACC_ID = ? AND HPAR_STATUS = ? ) AND HPAR_STATUS = ? ";

    public static long getUltimaParcialidad(long cuenta) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(new Long(cuenta));
        lParams.add(new Long(cuenta));
        lParams.add(new String(Constants.ACTIV));
        lParams.add(new String(Constants.ACTIV));
        lTmp = 
DataAccessObject.select(GET_ULTIMA_PARCIALIDAD_CUENTA, lParams, null, 
                        new ConnectorVO());

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("HPAR_ID")).longValue();
        } else
            return 0;
    }
    private static final String GET_NIVEL_USUARIO = 
        "SELECT LDISC_ID FROM CAT_USERS CU " + 
        " INNER JOIN CAT_LEVELS_DISCOUNTS_X_USERS CLDU ON (CLDU.USER_ID = CU.USER_ID) " + 
        " WHERE CU.USER_ID = ?  ";

    public static long getNivelUsuario(String usuario) throws SQLException {
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(new String(usuario));
        lTmp = 
DataAccessObject.select(GET_NIVEL_USUARIO, lParams, null, new ConnectorVO());

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("LDISC_ID")).longValue();
        } else
            return 0;
    }
    private static final String PARTIALITY_ACCOUNTS = 
        " SELECT HP.HPAR_HITCH,HP.HPAR_TOTAL,M.MOV_DESCRIPTION,M.MOVS_ID,M.MOV_DATE,HP.HPAR_ID,HP.ACC_ID,HP.CREATED_DATETIME, HPAR_STATUS, " + 
        " M.MOV_TOTAL,M.MOV_DESCRIPTION,HP.HPAR_APPLY_PERIOD,M.MOV_APPLY_PERIOD, M.MOV_AMOUNT_TAX1, M.MOV_SUBTOTAL, MOV_PERCENT_TAX1 " + 
        " FROM HIS_PARTIALITY HP " + 
        " INNER JOIN MOVEMENTS M ON (HP.ACC_ID = M.ACC_ID AND HP.HPAR_ID = M.HPAR_ID_PARENT)   " + 
        " WHERE M.ACC_ID = ? AND M.CON_ID = ? AND M.SEQ_PARENT = ?  AND HPAR_STATUS =? " + 
        " ORDER BY HP.CREATED_DATETIME DESC ";

    /**Funcion encargada de obtener las parcialidades de una cuenta determinada
     * @param cuenta es la cuenta de la que se desean consultar sus datos
     * @return regresa una lista con la informacion solicitada
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getPartialityAccounts(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        String periodo = "";
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(cuenta)));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(Constants.ABONO_PARCIALIDAD_SEQ_PARENT));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(PARTIALITY_ACCOUNTS, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisPartialityVO voTmp = 
                    (HisPartialityVO)HisPartialityVO.buildFromDO((HashMap)i.next());
                periodo = voTmp.getHparApplyPeriod();
                voTmp.setHparApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
                voTmp.setLinkAclaracion();
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }
    private static final String PARTIALITY_ACCOUNTS_SYSDATE = 
        " SELECT HP.HPAR_HITCH,HP.HPAR_TOTAL,M.MOV_DESCRIPTION,M.MOVS_ID,M.MOV_DATE,HP.HPAR_ID,HP.ACC_ID,HP.CREATED_DATETIME, HPAR_STATUS, " + 
        " M.MOV_TOTAL,M.MOV_DESCRIPTION,HP.HPAR_APPLY_PERIOD,M.MOV_APPLY_PERIOD, M.MOV_AMOUNT_TAX1, M.MOV_SUBTOTAL, MOV_PERCENT_TAX1 " + 
        " FROM HIS_PARTIALITY HP " + 
        " INNER JOIN MOVEMENTS M ON (HP.ACC_ID = M.ACC_ID AND HP.HPAR_ID = M.HPAR_ID_PARENT)   " + 
        " WHERE M.ACC_ID = ? AND M.CON_ID = ? AND M.SEQ_PARENT = ?  AND HPAR_STATUS =? AND TRUNC(HP.CREATED_DATETIME) = TRUNC(SYSDATE)" + 
        " ORDER BY HP.CREATED_DATETIME DESC ";

    /**Funcion encargada de obtener las parcialidades de una cuenta determinada
     * @param cuenta es la cuenta de la que se desean consultar sus datos
     * @return regresa una lista con la informacion solicitada
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getPartialityAccountsSysdate(String cuenta) throws SQLException {
        List lRet = new ArrayList();
        String periodo = "";
        List lParams = new ArrayList();
        lParams.add(new String(cuenta));
        lParams.add(new Long(Constants.CON_ID_PARCIALIDAD));
        lParams.add(new Long(Constants.ABONO_PARCIALIDAD_SEQ_PARENT));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(PARTIALITY_ACCOUNTS_SYSDATE, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                HisPartialityVO voTmp = 
                    (HisPartialityVO)HisPartialityVO.buildFromDO((HashMap)i.next());
                periodo = voTmp.getHparApplyPeriod();
                voTmp.setHparApplyPeriod(AplicaPagosMngr.formatoPeriodo(periodo));
                voTmp.setLinkAclaracion();
                lRet.add(voTmp);
            }

            return lRet;
        } else
            return null;
    }
    private static final String CANCEL_DISCOUNT_ACCOUNT = 
        "SELECT HD.HDISC_ID,HD.ACC_ID,HD.CREATED_DATETIME,HD.CREATED_USER,(CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS USUARIO_NAME,HD.HDISC_PERCENT,HD.HDISC_AMOUNT,HD.HDISC_STATUS,HD.PAYMENT_LOC_ID,   " + 
        "PL.PAYMENT_LOC_DESCRIPTION  FROM HIS_DISCOUNTS HD   " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (HD.PAYMENT_LOC_ID = PL.PAYMENT_LOC_ID)   " + 
        "INNER JOIN CAT_PLEA_DISCOUNTS CPD ON (HD.PDISC_ID = CPD.PDISC_ID)   " + 
        "INNER JOIN CAT_USERS CU ON (HD.CREATED_USER = CU.USER_ID)   " + 
        "WHERE HDISC_STATUS = ? " + "AND HDISC_ID IN ( " + 
        "    SELECT  A.HDISC_ID " + "    FROM ( " + 
        "        SELECT ACC_ID, HDISC_ID, COUNT(HDISC_ID) NUM_MOVS  " + 
        "        FROM MOVEMENTS  " + "        WHERE 1=1 " + 
        "        AND HDISC_ID IS NOT NULL " + 
        "        AND ACC_ID IS NOT NULL " + 
        "        GROUP BY ACC_ID, HDISC_ID " + "    )A, " + "    ( " + 
        "        SELECT ACC_ID, HDISC_ID, COUNT(HDISC_ID) NUM_MOVS " + 
        "        FROM MOVEMENTS  " + "        WHERE 1=1 " + 
        "        AND HDISC_ID IS NOT NULL " + 
        "        AND ACC_ID IS NOT NULL " + "        AND MOVS_ID = 1 " + 
        "        GROUP BY ACC_ID, HDISC_ID " + "    )B " + "    WHERE 1=1  " + 
        "    AND A.HDISC_ID = B.HDISC_ID " + 
        "    AND A.NUM_MOVS = B.NUM_MOVS " + "    AND A.ACC_ID = ? " + ") ";

    private static final String CANCEL_DISCOUNT_FOLIO = 
        "SELECT HD.HDISC_ID,HD.FOL_ID,HD.CREATED_DATETIME,HD.CREATED_USER,(CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME) AS USUARIO_NAME,HD.HDISC_PERCENT,HD.HDISC_AMOUNT,HD.HDISC_STATUS,HD.PAYMENT_LOC_ID,   " + 
        "PL.PAYMENT_LOC_DESCRIPTION  FROM HIS_DISCOUNTS HD   " + 
        "INNER JOIN PAYMENT_LOCALIZATION PL ON (HD.PAYMENT_LOC_ID = PL.PAYMENT_LOC_ID)   " + 
        "INNER JOIN CAT_PLEA_DISCOUNTS CPD ON (HD.PDISC_ID = CPD.PDISC_ID)   " + 
        "INNER JOIN CAT_USERS CU ON (HD.CREATED_USER = CU.USER_ID)   " + 
        "WHERE HDISC_STATUS = ? " + "AND HDISC_ID IN ( " + 
        "    SELECT  A.HDISC_ID " + "    FROM ( " + 
        "        SELECT FOL_ID, HDISC_ID, COUNT(HDISC_ID) NUM_MOVS  " + 
        "        FROM MOVEMENTS  " + "        WHERE 1=1 " + 
        "        AND HDISC_ID IS NOT NULL " + 
        "        AND FOL_ID IS NOT NULL " + 
        "        GROUP BY FOL_ID, HDISC_ID " + "    )A, " + "    ( " + 
        "        SELECT FOL_ID, HDISC_ID, COUNT(HDISC_ID) NUM_MOVS " + 
        "        FROM MOVEMENTS  " + "        WHERE 1=1 " + 
        "        AND HDISC_ID IS NOT NULL " + 
        "        AND FOL_ID IS NOT NULL " + "        AND MOVS_ID = 1 " + 
        "        GROUP BY FOL_ID, HDISC_ID " + "    )B " + "    WHERE 1=1  " + 
        "    AND A.HDISC_ID = B.HDISC_ID " + 
        "    AND A.NUM_MOVS = B.NUM_MOVS " + "    AND A.FOL_ID = ? " + ") ";

    public static final String CANCEL_DISCOUNT_GROUPBY = 
        "ORDER BY HD.CREATED_DATETIME DESC ";

    public static final String CANCEL_DISCOUNT_AND_TODAY = 
        "AND TRUNC(HD.CREATED_DATETIME) = TRUNC(SYSDATE) ";

    public static List cancelDiscount(String dato, String tipo, 
                                      long usuarioDesc) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.APLICADO);
        lParams.add(dato);
        String sSQL = "";
        if ("cuenta".equals(tipo))
            sSQL = CANCEL_DISCOUNT_ACCOUNT;
        else
            sSQL = CANCEL_DISCOUNT_FOLIO;
        if (usuarioDesc != Constants.ID_SUPERUSUARIO_DESC)
            sSQL += CANCEL_DISCOUNT_AND_TODAY;
        sSQL += CANCEL_DISCOUNT_GROUPBY;
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lRet.add((HisDiscountsVO)HisDiscountsVO.buildFromDO((HashMap)it.next()));
        }
        return lRet;
    }

    public static final String MOVS_TO_FIX = 
        "SELECT M.ACC_ID, M.FOL_ID, M.MOV_ID, M.MOVS_ID, M.MOV_APPLY_PERIOD, CG.CONG_DESCRIPTION, C.CON_DESCRIPTION, CG.CONG_ID, C.CON_ID, NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0) PERCENT_TAXES,  " + 
        "       (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) SUBTOTAL,  " + 
        "       NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TAXES,  " + 
        "       (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +  " + 
        "       NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL   " + 
        "FROM   MOVEMENTS M, CAT_CONCEPTS C, CAT_CONCEPTS_GROUPS CG " + 
        "WHERE 1=1 " + "AND C.CON_ID = M.CON_ID " + 
        "AND CG.CONG_ID = C.CONG_ID " + "AND MOVS_ID = ? " + 
        "AND CG.CONG_SYSTEM = ? ";


    /**
     * Función que obtiene los Movimientos Pagados parcialmente de una Cuenta o un Folio.
     * 
     * @autor Miguel Aguilar
     * 
     * @param dato          Id de Cuenta o Folio
     * @param tipo          Tipo de dato: Cuenta o Folio
     * @return              Lista con datos del Movimiento
     * @throws SQLException lanza excepción en caso de un error en la lógica
     */
    public static List getMovsToFix(String dato, 
                                    String tipo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = MOVS_TO_FIX;
        lParams.add(new Long(Constants.STATUS_PAGADO_PARCIALMENTE));
        lParams.add(Constants.SIST_EMPRESA);
        lParams.add(dato);
        if ("cuenta".equals(tipo))
            sSQL += "AND ACC_ID = ? ";
        else
            sSQL += "AND FOL_ID = ? ";
        sSQL += "ORDER BY M.MOV_APPLY_PERIOD ASC, CG.CONG_PRIORITY   ASC";
        for (Iterator it = 
             DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AclaracionEdoCtaVO voTmp = 
                AclaracionEdoCtaVO.buildFromDO((HashMap)it.next());
            voTmp.setMovApplyPeriod(AplicaPagosMngr.formatoPeriodo(voTmp.getMovApplyPeriod()));
            lRet.add(voTmp);
        }
        return lRet;
    }

    public static final String GET_MOVEMENT = 
        "SELECT MOV_ID, ACC_ID, CON_ID, MOV_DATE, MOV_APPLY_PERIOD, MOV_QUANTITY, MOV_PRICE, MOV_PERCENT_TAX1, FOL_ID, " + 
        "   CREATED_DATETIME, CREATED_USER, HIS_RTE_ID, MOV_TOTAL " + 
        "FROM MOVEMENTS WHERE MOV_ID = ? ";

    public static final String GET_DUE_TO_FIX = 
        "SELECT (NVL(M.MOV_SUBTOTAL,0) - NVL(M.MOV_AMOUNT_DISCOUNT,0) - NVL(M.MOV_SUBSIDY_AMOUNT,0)) - (NVL(M.MOV_AMOUNT_PAID,0) * 100 / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) +  " + 
        "           NVL(M.MOV_AMOUNT_TAX1,0) + NVL(M.MOV_AMOUNT_TAX2,0) + NVL(M.MOV_AMOUNT_TAX3,0) - (NVL(M.MOV_AMOUNT_PAID,0) * (NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0)) / (100 + NVL(M.MOV_PERCENT_TAX1,0) + NVL(M.MOV_PERCENT_TAX2,0) + NVL(M.MOV_PERCENT_TAX3,0))) TOTAL " + 
        "FROM   MOVEMENTS M WHERE 1=1 AND M.MOV_ID = ?";

    public static final String UPDATE_FIX_MOVEMENT = 
        "UPDATE MOVEMENTS " + "SET MOVS_ID = ?, " + 
        "MOV_SUBTOTAL = ROUND((SELECT " + 
        "       ((MOV_AMOUNT_PAID+MOV_AMOUNT_DISCOUNT+MOV_SUBSIDY_AMOUNT) * (100)) / (100 + MOV_PERCENT_TAX1) " + 
        "        FROM   MOVEMENTS M " + "    WHERE M.MOV_ID = ? ),2), " + 
        "MOV_AMOUNT_TAX1 = ROUND((SELECT " + 
        "       ((MOV_AMOUNT_PAID+MOV_AMOUNT_DISCOUNT+MOV_SUBSIDY_AMOUNT) * (MOV_PERCENT_TAX1)) / (100 + MOV_PERCENT_TAX1) " + 
        "        FROM   MOVEMENTS M " + "    WHERE M.MOV_ID = ? ),2), " + 
        "MOV_TOTAL = ROUND(MOV_AMOUNT_PAID+MOV_AMOUNT_DISCOUNT+MOV_SUBSIDY_AMOUNT,2), " + 
        "LAST_UPDATE_DATETIME = ?, LAST_UPDATE_USER = ? , MOV_DESCRIPTION = ?, \n" +
        "MOV_PRICE = ROUND((SELECT \n" + 
        "               (((MOV_AMOUNT_PAID+MOV_AMOUNT_DISCOUNT+MOV_SUBSIDY_AMOUNT) * (100)) / (100 + MOV_PERCENT_TAX1))/MOV_QUANTITY \n" + 
        "               FROM   MOVEMENTS M     WHERE M.MOV_ID = ? ),2)\n" + 
        "WHERE MOV_ID = ? ";

    public static String fixDue(String movimiento, String usuario, 
                                String tipo) throws SCAException {
        String sRet = "";
        try {
            Connection con;
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            try {
                Date dNow = new Timestamp(System.currentTimeMillis());
                List lParams = new ArrayList();
                //Comienza el llenado del movimiento nuevo, según los datos del movimiento original
                //TODO leer el movimiento, lo que necesito.
                lParams.add(movimiento);
                List lMov = 
                    DataAccessObject.select(GET_MOVEMENT, lParams, con, new ConnectorVO());
                double saldoOriginal = 0;
                if (lMov.size() > 0) {
                    MovementsDO doTmp = 
                        (MovementsDO)MovementsDO.buildFromDO((HashMap)lMov.get(0));
                    List lSaldo = 
                        DataAccessObject.select(GET_DUE_TO_FIX, lParams, null, 
                                                new ConnectorVO());
                    double saldo = 0;
                    saldoOriginal = doTmp.getMovTotal();
                    if (lSaldo.size() > 0)
                        saldo = 
                                ((Double)((HashMap)lSaldo.get(0)).get("TOTAL")).doubleValue();
                    else {
                        //sRet = "Error al obtener el saldo";
                        throw new SQLException("Error al obtener el saldo");
                    }
                    MovementsDO doMov = 
                        buildFixMovement(doTmp, tipo, saldo, usuario, dNow);
                    MovementsDAO.insert(doMov, con);
                } else {
                    //sRet = "Error al obtener los datos del Movimiento";
                    throw new SQLException("Error al obtener los datos del Movimiento");
                }
                //Realiza el update al movimiento original para dejar el pago existente (parcial) 
                //como si fuera un pago total
                lParams = new ArrayList();
                lParams.add(new Long(Constants.STATUS_PAGADO));
                lParams.add(movimiento);
                lParams.add(movimiento);
                lParams.add(dNow);
                lParams.add(usuario);
                lParams.add("CORRECCION PAGO PARCIAL. TOTAL ORIGINAL=" + 
                            saldoOriginal);
                lParams.add(movimiento);
                lParams.add(movimiento);
                DataAccessObject.executeUpdate(UPDATE_FIX_MOVEMENT, lParams, 
                                               con, new ConnectorVO());
                con.commit();
                //con.rollback();
                sRet = "OK";
            } catch (Exception e) {
                log.error(e.getMessage());
                log.debug(e.getMessage());
                con.rollback();
                sRet = "ERROR";
            } finally {
                if (con != null)
                    con.close();
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return sRet;
    }

    private static MovementsDO buildFixMovement(MovementsDO doTmp, String tipo, 
                                                double saldo, String usuario, 
                                                Date dNow) {
        MovementsDO doMov = new MovementsDO();
        double subtotal = (saldo * 100) / (100 + doTmp.getMovPercentTax1());
        double tax = 
            (saldo * doTmp.getMovPercentTax1()) / (100 + doTmp.getMovPercentTax1());
        subtotal = (((double)Math.round((subtotal) * 100)) / 100);
        tax = (((double)Math.round((tax) * 100)) / 100);
        //Copia los datos en común para el movimiento
        if ("cuenta".equals(tipo))
            doMov.setAccId(doTmp.getAccId());
        else
            doMov.setFolId(doTmp.getFolId());
        doMov.setConId(doTmp.getConId());
        doMov.setMovDate(dNow);
        doMov.setMovApplyPeriod(doTmp.getMovApplyPeriod());
        doMov.setMovQuantity(1);
        doMov.setMovPrice(subtotal); //TODO
        doMov.setMovSubtotal(subtotal); //TODO
        doMov.setMovAmountPaid(0);
        doMov.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
        doMov.setMovAmountDiscount(0);
        doMov.setMovAmountTax1(tax); //TODO
        doMov.setMovPercentTax1(doTmp.getMovPercentTax1());
        doMov.setMovAmountTax2(0);
        doMov.setMovPercentTax2(doTmp.getMovPercentTax2());
        doMov.setMovAmountTax3(0);
        doMov.setMovPercentTax3(doTmp.getMovPercentTax3());
        doMov.setMovTotal(saldo); //TODO
        doMov.setMovDescription("GENERADO POR CORRECCION PAGO PARCIAL " + 
                                doTmp.getMovId());
        doMov.setCreatedDateTime(dNow);
        doMov.setCreatedUser(usuario);
        doMov.setLastUpdateDateTime(dNow);
        doMov.setLastUpdateUser(usuario);
        doMov.setHisRteId(doTmp.getHisRteId());
        doMov.setMovIdPar(doTmp.getMovId());     
        return doMov;
    }

    private static void generateXML(Date dNow, String tipo, List lXML) throws SQLException,
                                                      IOException {
        String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
        String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
        
        String directoryPathXML="";
        if ("cuenta".equals(tipo))
            directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteAccount();
        else if ("folio".equals(tipo))
                directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteFolio();//FIXME CAMBIARLO A LOCAL
             else throw new SQLException("NO SE ENCONTRO EL TIPO DE NOTA DE CREDITO A GENERAR");
        directoryPathXML+=sAnio+"/"+sMes;
        for(Iterator i=lXML.iterator();i.hasNext();){
            XML obTmp=(XML)i.next();
            obTmp.Renombrar(directoryPathXML);
        }
    }
    
    private static void generateXMLCancel(Date dNow, String tipo,String oldName, String newName,HttpServletRequest request) throws SQLException,
                                                      IOException, Exception {
        String sAnio= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(0,4);
        String sMes= Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow).substring(4);
        
        String directoryPathXML="";
        if ("cuenta".equals(tipo))
            directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteAccount();
        else if ("folio".equals(tipo))
                directoryPathXML=GeneracionFacturacionMngr.getDirectoryPathXmlCreditNoteFolio();//FIXME CAMBIARLO A LOCAL
             else throw new SQLException("NO SE ENCONTRO EL TIPO DE NOTA DE CREDITO A GENERAR");
        directoryPathXML+=sAnio+"/"+sMes;
        
        String fileName = directoryPathXML+"/"+oldName;
        log.debug("Se comprueba si existe el archivo: " + fileName);
        File archivo = new File(fileName);
        if(!archivo.exists()){
            log.debug("No existe el archivo: " + fileName);
            String sError = "El xml del descuento a cancelar no se encuentra en el directorio, favor de verificar";
            request.setAttribute("CancelUUID", sError);
            throw new Exception(sError);
        }
        XML obTmp= new XML(oldName,newName);
        obTmp.Renombrar(directoryPathXML,newName);
        
    }
    
    private static final String GET_UUID_CANCELLED_FLAG = 
    "SELECT MAIN_UUID UUID FROM RELATIONSHIP_UUID  \n" +
    "WHERE 1=1\n" +
    "AND CNOTE_ID = ?\n" +
    "AND CANCELLED_FLAG = ?\n";
    
    /**Funcion encargada de obtener los realcionados_uuid que tiene la bandera CANCELLED_FLAG activa**/

    public static List getUUID_CancelledFlag(long CnoteId,Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(CnoteId));
        lParams.add(new Long(Constants.Cancelled_Flag));
        
        List lTmp = DataAccessObject.select(GET_UUID_CANCELLED_FLAG, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(FacturacionVO.buildFromDO((HashMap)i.next()));
            }
        
            return lRet;
        } else
            return new ArrayList();
    }
}
