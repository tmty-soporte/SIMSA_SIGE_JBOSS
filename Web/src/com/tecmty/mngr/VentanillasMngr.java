package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.CorteCajaVO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.HisCashDeskDO;
import com.tecmty.db.bean.HisTicketVO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.LegalDO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PayDetailsDO;
import com.tecmty.db.bean.PayDetailsVO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.PaymentDetailsOuterVO;
import com.tecmty.db.bean.Payments2DO;
import com.tecmty.db.bean.Payments2VO;
import com.tecmty.db.bean.PaymentsOuterDO;
import com.tecmty.db.bean.PaymentsOuterVO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.RutasDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.AccxConceptsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.HisCashDeskDAO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.db.dao.LegalDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PayDetailsDAO;
import com.tecmty.db.dao.RequestDAO;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class VentanillasMngr {
    private static final Log log = LogFactory.getLog(VentanillasMngr.class);

    /**
     * Query que obtiene el tipo de folio que esta siendo procesado
     */
    private static String GET_FOLIO_TYPE = 
        "SELECT FOL_REQ_TYPE FROM FOLIOS WHERE FOL_ID = ?";

    /**
     * Función que obtiene el tipo de folio que esta siendo procesado
     * 
     * @param folio         Num de folio a ser consultado
     * @return              regresa num con tipo de folio
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getFolioType(String folio, 
                                    Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(folio);
        List lTmp = 
            DataAccessObject.select(GET_FOLIO_TYPE, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return Long.parseLong(String.valueOf((hmRow).get(Constants.FOL_REQ_TYPE)));
        } else
            return 0L;
    }
    
    private static String GET_CLN_ID_FOLIO = 
        "SELECT CLN_ID FROM FOLIOS WHERE FOL_ID = ?";

    /**
     * Función que obtiene el tipo de folio que esta siendo procesado
     * 
     * @param folio         Num de folio a ser consultado
     * @return              regresa num con el cln_id del folio
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getClnIdFolio(String folio, 
                                    Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        
        lParams.add(new Long(Long.parseLong(folio)));
        List lTmp = 
            DataAccessObject.select(GET_CLN_ID_FOLIO, lParams, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CLN_ID")).longValue();
        } else
            return 0L;
    }
    private static String GET_CHARGE_APPLET_PARAM = 
           "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME='CHARGE_APPLET'";

       /**
        * Función que obtiene una bandera para saber si ejecutar el applet para obtener la IP
        * 
        * @return              regresa num el valor de la bandera CHARGE_APPLET
        * @throws SQLException lanza excepción en caso de error en la lógica
        */
       public static String getAppFlag(Connection conGlobal) throws SQLException { 
           List lTmp = 
               DataAccessObject.select(GET_CHARGE_APPLET_PARAM, conGlobal, new ConnectorVO());
           if (lTmp.size() != 0) {
               HashMap hmRow = (HashMap)lTmp.get(0);
               return (String)((hmRow).get("VALUE"));
           } else
               return "";
       }
    /**@AUTOR: MIGUEL AGUILAR
     * Query que busca una solicitud según el folio
     */
    private static String QUERY_REQUEST_FOLIO = 
        "SELECT REQ_ID, ACC_ID, FOL_ID, CLN_ID, RTE_ID, LOT_ID, IND_ID, REQ_STATUS, LAST_UPDATE_DATETIME, " + 
        "       LAST_UPDATE_USER, RCAN_ID, CAN_COMMENTS " + "FROM REQUESTS WHERE FOL_ID = ?";

    /**@AUTOR: MIGUEL AGUILAR
     * Función que Libera un Contrato.
     * Recibe una lista de los Movimientos, si todos tienen status de PAGADO, busca la solicitud correspondiente
     * según el folio para actualizar el Ultimo Usuario que Actualizó y La Fecha de la Ultima Actualización, admás de
     * cambiar el satus a CONTRATO PAGADO. Finalmente crea una OTM bajo el trabajo de INSTALACION DE MEDIDOR.
     * 
     * @param folio número de folio que esta siendo procesada
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser  contiene los datos de la Cajera
     * @param conGlobal conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void liberarContrato(String folio, List listMovs, 
                                       UsersVO voUser, 
                                       Connection conGlobal, Date fecha) throws SQLException {
        if (validaMovimientosSaldados(listMovs)) { // Procede la Liberación del Contrato
            RequestDO doTmp = findRequest(folio, conGlobal);
            RequestDO doFilter = new RequestDO();
            RequestDO doRow = new RequestDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doFilter.setReqId(doTmp.getReqId());
            long numCuenta = getAccountId(conGlobal);
            doRow.setReqStatus(Constants.CONTRATO_PAGADO);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setLastUpdateUser(voUser.getUserId());
            doRow.setAccId(numCuenta);
            creaCuenta(numCuenta, doTmp, voUser, conGlobal);
            RequestDAO.update(doRow, doFilter, conGlobal);
            doRow.setReqId(doFilter.getReqId());
            creaConceptosCuenta(numCuenta, doRow, voUser, conGlobal,fecha);
            insertOTM(Constants.INSTALACION_MEDIDOR, numCuenta, doTmp, 0, 
                      voUser, conGlobal, fecha);
        }
    }

    /**
     * Función que crea a inserta una nueva cuenta en la tabla de ACCOUNTS.
     * La inserción se lleva a cabo después de haber saldado un Contrato por Pagar
     * 
     * @param cuenta        Num de cuenta a ser insertado
     * @param doReq         datos de la Solicitud
     * @param conGlobal     tipo de conexión a  usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static void creaCuenta(long cuenta, RequestDO doReq, 
                                   UsersVO voUser, 
                                   Connection conGlobal) throws SQLException {
        AccountsDO doAcc = new AccountsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        doAcc.setAccId(cuenta);
        doAcc.setRteId(doReq.getRteId());
        doAcc.setLotId(doReq.getLotId());
        doAcc.setIndId(doReq.getIndId());
        doAcc.setClnId(doReq.getClnId());
        doAcc.setTacId(Constants.TAC_ID_NORMAL);
        doAcc.setCacId(Constants.CAC_ID_NORMAL);
        //Son igualados el consumo sugerido y el consumo calculado
        doAcc.setConsumoSugerido(getSuggestedAverage(doReq.getFolId(), 
                                                     conGlobal));
        doAcc.setAverageConsumption(doAcc.getConsumoSugerido());
        doAcc.setAccStatus(Constants.ACTIV);
        doAcc.setCreatedDateTime(dNow);
        doAcc.setCreatedUser(voUser.getUserId());
        doAcc.setLastUpdateDateTime(dNow);
        doAcc.setLastUpdateUser(voUser.getUserId());
        doAcc.setAccDiameter(Constants.DMT_ID_SIN_DIAMETRO);
        doAcc.setInvoiceDeliveryType(doReq.getInvoiceDeliveryType());
        AccountsDAO.insert(doAcc, conGlobal);
        log.debug("******* CUENTA  CREADA *******");
    }

    /**
     * Función que crea a inserta los conceptos con los que contará la nueva cuenta.
     * La inserción se lleva a cabo después de haber saldado un Contrato por Pagar
     * 
     * @param cuenta        Num de cuenta a ser insertado
     * @param doReq         datos de la Solicitud
     * @param conGlobal     tipo de conexión a  usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static void creaConceptosCuenta(long cuenta, RequestDO doReq, 
                                            UsersVO voUser, 
                                            Connection conGlobal, Date fecha) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(doReq.getReqId()));
        Date dNow = new Timestamp(System.currentTimeMillis());
        for (Iterator it = 
             DataAccessObject.select(GET_CONCEPTS_REQUEST, lParams, conGlobal, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            AccxConceptsDO doTmp = new AccxConceptsDO();
            doTmp.setAccId(cuenta);
            doTmp.setConId(((Double)((HashMap)it.next()).get("CON_ID")).longValue());
            doTmp.setCreatedDateTime(dNow);
            doTmp.setCreatedUser(voUser.getUserId());
            doTmp.setLastUpdateDateTime(dNow);
            doTmp.setLastUpdateUser(voUser.getUserId());
            doTmp.setAccxConStatus(Constants.ACTIV);
            AccxConceptsDAO.insert(doTmp, conGlobal);
        }
        log.debug("***** CONCEPTOS DE CUENTA  CREADOS *****");
    }

    /**
     * Función que crea a inserta una orden de Micromedicion según el trabajo a realizar.
     * Utilizado para la creación de una cuenta (INSTALACION DE MEDIDOR) o para la cancelación de una cuenta 
     * (CANCELACION DE CUENTA)
     * 
     * @param trabajo       tipo de trabajo a ser realizado
     * @param cuenta        Num de cuenta a ser insertado
     * @param conGlobal     tipo de conexión a  usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static void insertOTM(String trabajo, long cuenta, 
                                  DataObject doDoTmp, long lProcedencia, 
                                  UsersVO voUser, 
                                  Connection conGlobal, Date fecha) throws SQLException {
        MicromedicionDO doTmp = new MicromedicionDO();
        voUser.getUserId();
        if (lProcedencia == 0) {
            RequestDO doReqtmp = (RequestDO)doDoTmp;
            if (doReqtmp.getLotId() != 0) //lote
                doTmp.setHisLotId(doReqtmp.getLotId());
            if (doReqtmp.getClnId() != 0) //cliente
                doTmp.setHisClnId(doReqtmp.getClnId());
            if (doReqtmp.getIndId() > 0) //ind
                doTmp.setHisIndId(doReqtmp.getIndId());
            else
                doTmp.setHisIndId(0);
            doTmp.setHisAccDiameter(Constants.DMT_ID_SIN_DIAMETRO); //Diametro
            if (getSuggestedAverage(doReqtmp.getFolId(), conGlobal) > 
                -1) //Consumo
                doTmp.setHisAverageConsumption(getSuggestedAverage(doReqtmp.getFolId(), 
                                                                   conGlobal));
            else
                doTmp.setHisAverageConsumption(0);
            doTmp.setHisMbrId(0);
            doTmp.setHisLecture(0); //lectura
            doTmp.setHisLecturePrev(0); //lectura previa
            if (doReqtmp.getRteId() != 0) //tarifa
                doTmp.setHisRteId(doReqtmp.getRteId());
        } else {
            MicromedicionVO voMicTmp = (MicromedicionVO)doDoTmp;
            if (voMicTmp.getLotId() != 0) //lote
                doTmp.setHisLotId(voMicTmp.getLotId());
            if (voMicTmp.getClnId() != 0) //cliente
                doTmp.setHisClnId(voMicTmp.getClnId());
            if (voMicTmp.getIndId() > 0) //ind
                doTmp.setHisIndId(voMicTmp.getIndId());
            else
                doTmp.setHisIndId(0);
            doTmp.setHisAccDiameter(voMicTmp.getAccDiameter()); //Diametro
            if (voMicTmp.getAverageConsumption() != -1) //Consumo
                doTmp.setHisAverageConsumption(voMicTmp.getAverageConsumption());
            doTmp.setHisMetId(voMicTmp.getAccMetId()); //met
            doTmp.setHisMbrId(voMicTmp.getAccMbrId()); //mbr
            doTmp.setHisLecture(voMicTmp.getM1LectLecture()); //lectura
            doTmp.setHisLecturePrev(voMicTmp.getM2LectLecture()); //lectura previa
            if (voMicTmp.getRteId() != 0) //tarifa
                doTmp.setHisRteId(voMicTmp.getRteId());
            doTmp.setHisLectureDate(voMicTmp.getLectDate()); //fecha lectura
        }
        Date dNow = new Timestamp(System.currentTimeMillis());
        doTmp.setAccId(cuenta);
        doTmp.setOriginDep(voUser.getDeptId());
        doTmp.setCreatedDatetime(dNow);
        doTmp.setCreatedUser(voUser.getUserId());
        doTmp.setLastUpdateDateTime(dNow);
        doTmp.setLastUpdateUser(voUser.getUserId());
        doTmp.setInsertDate(fecha);
        doTmp.setStatus(Constants.POR_IMPRIMIR);
        if (trabajo.equals(Constants.INSTALACION_MEDIDOR)) {
            doTmp.setAnomaly(Constants.SIN_MEDIDOR_ANM_ID);
            doTmp.setJobId(Constants.JOBID_INSTALA_MED);
        } else if (trabajo.equals(Constants.RETIRO_MEDIDOR)) {
            doTmp.setAnomaly(Constants.CANCELACION_CUENTA_ANM_ID);
            doTmp.setJobId(Constants.JOBID_RETIRA_MED);
        }
        MicromedicionDAO.insert(doTmp, conGlobal);
        log.debug("***** OTM " + trabajo + "*****");
    }

    /**
     * Query que busca los conceptos de una Solicitud
     */
    private static final String GET_CONCEPTS_REQUEST = 
        "SELECT REQ_ID, CON_ID FROM REQ_X_CONCEPT WHERE REQ_ID= ?";

    /**
     * Query que obtiene el consecutivo siguiente de la nueva cuenta a insertar
     */
    private static final String GET_ACCOUNT_ID = 
        "SELECT SEQ_ACCOUNTS.NEXTVAL FROM DUAL";

    /**
     * Función que obtiene el consecutivo siguiente de la nueva cuenta a insertar
     * 
     * @retunr              regresa el numero de la cuenta a insertar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getAccountId(Connection conGlobal) throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_ACCOUNT_ID, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }

    /**
     * Query que busca el Promedio sugerido de una cuenta hecho por una inspección
     */
    private static final String GET_SUGGESTED_AVERAGE = 
        "SELECT FOL_ID, INS_SUGGESTED_AVERAGE FROM INSPECTIONS WHERE FOL_ID = ?";

    /**
     * Query que busca el Promedio sugerido de un folio hecho por una inspección
     * 
     * @param folio         Num de folio a consultar
     * @return              regresa el promedio sugerido
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getSuggestedAverage(long folio, 
                                           Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(folio));
        List lTmp = 
            DataAccessObject.select(GET_SUGGESTED_AVERAGE, lParams, conGlobal, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("INS_SUGGESTED_AVERAGE")).longValue();
        } else
            return 10;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Función que busca una Solicitud según el folio ingresado.
     * 
     * @param folio número de folio que esta siendo procesada
     * @return regresa los datos de la Solicitud que corresponden a ese folio
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static RequestDO findRequest(String folio, 
                                         Connection conGlobal) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(folio);
        List lTmp = new ArrayList();
        for (Iterator i = 
             RequestDAO.select(QUERY_REQUEST_FOLIO, lParams, conGlobal, 
                               new ConnectorVO()).iterator(); i.hasNext(); ) {
            lTmp.add(RequestDO.buildFromDO((HashMap)i.next()));
        }
        return (RequestDO)lTmp.get(0);
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Función que Cambia de Nombre a una Cuenta.
     * Recibe una lista de los Movimientos, si todos tienen status de PAGADO, busca la solicitud correspondiente
     * según el folio para actualizar el Ultimo Usuario que Actualizó y la Fecha de la Ultima Actualización, además de
     * cambiar el satus a CAMBIO DE NOMBRE PAGADO.
     * 
     * @param folio número de folio que esta siendo procesada
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser  contiene los datos de la Cajera
     * @param conGlobal conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void cambioNombreCuenta(String folio, List listMovs, 
                                          UsersVO voUser, 
                                          Connection conGlobal) throws SQLException {
        if (validaMovimientosSaldados(listMovs)) { // Procede el Cambio de Nombre
            RequestDO doReqTmp = findRequest(folio, conGlobal);
            RequestDO doReqFilter = new RequestDO();
            RequestDO doReqRow = new RequestDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doReqFilter.setReqId(doReqTmp.getReqId());
            doReqRow.setReqStatus(Constants.CAMBIO_NOMBRE_PAGADO);
            doReqRow.setLastUpdateDateTime(dNow);
            doReqRow.setLastUpdateUser(voUser.getUserId());
            RequestDAO.update(doReqRow, doReqFilter, conGlobal);
            AccountsDO doAccFilter = new AccountsDO();
            AccountsDO doAccRow = new AccountsDO();
            doAccRow.setClnId(doReqTmp.getClnId());
            doAccRow.setLastUpdateUser(voUser.getUserId());
            doAccRow.setLastUpdateDateTime(dNow);
            doAccFilter.setAccId(doReqTmp.getAccId());
            AccountsDAO.update(doAccRow, doAccFilter, conGlobal);
            log.debug("***** CAMBIO DE NOMBRE REALIZADO *****");
        }
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Función que Cambia el estatus de un Certificado de no Adeudo.
     * Recibe una lista de los Movimientos, si todos tienen status de PAGADO, busca la solicitud correspondiente
     * según el folio para actualizar el Ultimo Usuario que Actualizó y la Fecha de la Ultima Actualización, además de
     * cambiar el satus a CNA PAGADO.
     * 
     * @param folio número de folio que esta siendo procesada
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser  contiene los datos de la Cajera
     * @param conGlobal conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void pagoCNA(String folio, List listMovs, UsersVO voUser, 
                               Connection conGlobal) throws SQLException {
        if (validaMovimientosSaldados(listMovs)) { // Procede el Procesamiento de la Solicitud CNA
            RequestDO doReqTmp = findRequest(folio, conGlobal);
            RequestDO doReqFilter = new RequestDO();
            RequestDO doReqRow = new RequestDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doReqFilter.setReqId(doReqTmp.getReqId());
            doReqRow.setReqStatus(Constants.CNA_PAGADO);
            doReqRow.setLastUpdateDateTime(dNow);
            doReqRow.setLastUpdateUser(voUser.getUserId());
            RequestDAO.update(doReqRow, doReqFilter, conGlobal);
            log.debug("***** CNA PAGADO *****");
        }
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Función que Cambia el estatus de una Solicitud y genera una OTI.
     * Recibe una lista de los Movimientos, si todos tienen status de PAGADO, busca la solicitud correspondiente
     * según el folio para actualizar el Ultimo Usuario que Actualizó y la Fecha de la Ultima Actualización, además de
     * cambiar el satus a EN INSPECCION, además genera una OTI.
     * 
     * @param folio número de folio que esta siendo procesada
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser  contiene los datos de la Cajera
     * @param conGlobal conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static void pagoInspeccion(String folio, List listMovs, 
                                      UsersVO voUser, 
                                      Connection conGlobal) throws SQLException {
        if (validaMovimientosSaldados(listMovs)) { // Procede el Procesamiento de la Solicitud CNA
            RequestDO doReqTmp = findRequest(folio, conGlobal);
            RequestDO doReqFilter = new RequestDO();
            RequestDO doReqRow = new RequestDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            long inspectionNum = InspectionsDAO.getInsId(); //FIXME
            doReqFilter.setReqId(doReqTmp.getReqId());
            doReqRow.setReqStatus(Constants.POR_INSPECCIONAR);
            doReqRow.setLastUpdateDateTime(dNow);
            doReqRow.setLastUpdateUser(voUser.getUserId());
            doReqRow.setInsId(inspectionNum);
            doReqRow.setReqType(String.valueOf(Constants.REQ_TYPE_INSPECTION));
            insertOTI(inspectionNum, folio, voUser, conGlobal);
            RequestDAO.update(doReqRow, doReqFilter, conGlobal);
            FoliosDO doFolFilter = new FoliosDO();
            FoliosDO doFolRow = new FoliosDO();
            doFolFilter.setFolId(Long.parseLong(folio));
            doFolRow.setFolReqType(Constants.REQ_TYPE_CONTRATO);
            FoliosDAO.update(doFolRow, doFolFilter, conGlobal);
            log.debug("***** OTI GENERADA *****");
        }
    }

    /**
     * Función que crea a inserta una orden de Inspección según el trabajo a realizar.
     * 
     * @param folio        Num de cuenta a ser insertado
     * @param conGlobal     tipo de conexión a  usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static void insertOTI(long inspectionNum, String folio, 
                                  UsersVO voUser, 
                                  Connection conGlobal) throws SQLException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        InspectionsDO doTmp = new InspectionsDO();
        doTmp.setInsId(inspectionNum);
        doTmp.setCreatedUser(voUser.getUserId());
        doTmp.setCreatedDatetime(dNow);
        doTmp.setLastUpdateDateTime(dNow);
        doTmp.setLastUpdateUser(voUser.getUserId());
        doTmp.setInsertDate(dNow);
        doTmp.setOriginDep(voUser.getDeptId());
        doTmp.setApplicant(voUser.getUserId());
        doTmp.setStatus(Constants.POR_INSPECCIONAR);
        doTmp.setAnomaly(Constants.NORMAL_ANM_ID);
        doTmp.setFolId(Long.parseLong(folio));
        InspectionsDAO.insert(doTmp, conGlobal);
        log.debug("***** OTI *****");
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Función que Cancela una cuenta.
     * Recibe una lista de los Movimientos, si todos tienen status de PAGADO, busca la solicitud correspondiente
     * según el folio para actualizar el Ultimo Usuario que Actualizó y La Fecha de la Ultima Actualización, admás de
     * cambiar el satus a CANCELACION CUENTA PAGADO. Finalmente crea una OTM bajo el trabajo de RETIRO DE MEDIDOR.
     * 
     * @param folio número de folio que esta siendo procesada
     * @param listMovs contiene los Movimientos de una cuenta con saldo pendiente
     * @param voUser  contiene los datos de la Cajera
     * @param conGlobal conGlobal tipo de Conexión a usar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    private static final

    String BORRADOREGISTRO = 
        " DELETE FROM ROUTES WHERE ACC_ID = ? AND ROUTE_ID = ? AND SUB_ID =?  AND SUBROUTE_ID = ?";
    private static final String ACTUALIZACION_REGISTRO = 
        "UPDATE  ROUTES  SET ACC_ID_NEXT_ROUTE = ? " + 
        "WHERE ACC_ID = ? AND ROUTE_ID = ? AND SUB_ID = ? AND SUBROUTE_ID = ? ";

    public static void cancelacionCuenta(String folio, long loteId, 
                                         List listMovs, UsersVO voUser, 
                                         Connection conGlobal) throws Exception {
        if (validaMovimientosSaldados(listMovs)) { // Procede la Cancelación de la Cuenta
            RequestDO doReqTmp = findRequest(folio, conGlobal);
            RequestDO doReqFilter = new RequestDO();
            RequestDO doReqRow = new RequestDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doReqFilter.setReqId(doReqTmp.getReqId());
            doReqRow.setReqStatus(Constants.CANCELA_CUENTA_PAGADO);
            doReqRow.setLastUpdateDateTime(dNow);
            doReqRow.setLastUpdateUser(voUser.getUserId());
            RequestDAO.update(doReqRow, doReqFilter, conGlobal);
            AccountsDO doAccFilter = new AccountsDO();
            AccountsDO doAccRow = new AccountsDO();
            doAccRow.setAccStatus(Constants.INACTIV);
            doAccRow.setLastUpdateUser(voUser.getUserId());
            doAccRow.setLastUpdateDateTime(dNow);
            doAccRow.setRcanId(doReqTmp.getRcanId());
            doAccRow.setCanComments(doReqTmp.getCanComments());
            doAccFilter.setAccId(doReqTmp.getAccId());
            LotesDO doLotsFilter = new LotesDO();
            LotesDO doLotsRow = new LotesDO();
            List reganterior = 
                getRegistros(doReqTmp.getAccId(), 0); //FIXME aqui empieza lo new
            List regsiguiente = getRegistros(doReqTmp.getAccId(), 1);
            RutasDO doanterior = new RutasDO();
            RutasDO dosiguiente = new RutasDO();
            List lParams = new ArrayList();
            for (Iterator it = reganterior.iterator(); it.hasNext(); ) {
                doanterior = (RutasDO)it.next();
            }
            for (Iterator iter = regsiguiente.iterator(); iter.hasNext(); ) {
                dosiguiente = (RutasDO)iter.next();
            }
            lParams.add(new Long(doReqTmp.getAccId()));
            lParams.add(new Long(dosiguiente.getRouteId()));
            lParams.add(new Long(dosiguiente.getSubId()));
            lParams.add(new Long(dosiguiente.getSubRouteId()));
            DataAccessObject.executeUpdate(BORRADOREGISTRO, lParams, conGlobal, 
                                           new ConnectorVO());
            lParams.clear();
            lParams.add(new Long(dosiguiente.getAccIdNextRoute()));
            lParams.add(new Long(doanterior.getAccId()));
            lParams.add(new Long(dosiguiente.getRouteId()));
            lParams.add(new Long(dosiguiente.getSubId()));
            lParams.add(new Long(dosiguiente.getSubRouteId()));
            DataAccessObject.executeUpdate(ACTUALIZACION_REGISTRO, lParams, conGlobal, new ConnectorVO());
            doLotsFilter.setLotId(loteId); //esto es para inactivar
            doLotsRow.setLotStatus(Constants.INACTIV); //los lotes que tengan
            LotesDAO.update(doLotsRow, doLotsFilter, 
                            conGlobal); //que ver con el folio
            AccountsDAO.update(doAccRow, doAccFilter, 
                               conGlobal); //FIXME no estaba
            long lTmp = doReqTmp.getAccId(); ///FIXME aqui cancela 
           
            insertOTM(Constants.RETIRO_MEDIDOR, lTmp, 
                      findCuenta(String.valueOf(doReqTmp.getAccId())), 1, 
                      voUser, conGlobal, dNow);
                      
            //Se deben cancelar los cargos pendientes a futuro (MOVS_ID = 9) TODO Checar el proceso con Adriana y Sandra
            int iMovsCancelled = GeneracionFacturacionMngr.cancelFutureMovs(doReqTmp.getAccId(), voUser.getUserId(), dNow, conGlobal);
            log.info("Se cancelaron " + iMovsCancelled + " movimientos de saldo a futuro");
        }
    }

    /**
     * Función que vailda que los movimientos de un folio hallan sido saldados por completo
     * @param listMovs  lista de movimientos a consultar
     * @return          regresa true si los movimientos estan saldados totalmente
     */
    private static boolean validaMovimientosSaldados(List listMovs) {
        boolean band = true; //TRUE si todos los Movimientos estan saldados
        //Checa que TODOS los Movimientos esten Saldados
        for (Iterator j = listMovs.iterator(); j.hasNext() && band; ) {
            MovementsDO doTmp = (MovementsDO)j.next();
            if (doTmp.getMovsId() == Constants.STATUS_SALDO_PENDIENTE || 
                doTmp.getMovsId() == Constants.STATUS_PAGADO_PARCIALMENTE)
                band = 
false; //Por lo menos 1 Movimiento tiene saldo, asi que no procederá la liberación
        }
        return band;
    }


    /**
     * @AUTOR: MIGUEL AGUILAR
     * Función que registra en la tabla Histórica de Cajas si una caja se abrió o se cerró.
     * Si quiere abrir caja validará que dicha caja se encuentre cerrada
     * Si quiere cerrar caja validará que dicha caja se encuentre abierta
     * 
     * @param accion indica si la caja se abrirá o se cerrará 
     * @param voUser contiene los datos de la Cajera
     * @param voPayLoc contiene los datos de la Localización
     * @param conGlobal tipo de Conexión a usar
     * @return regresa 1 en caso de que no se pueda abrir o cerrar la caja
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static int RegistroHISCASHDESK(String accion, UsersVO voUser, 
                                          PayLocalizationsDO voPayLoc, 
                                          Connection conGlobal) throws SCAException {
        int iRet = 0;
        HisCashDeskDO doHCD = new HisCashDeskDO();
        doHCD.setCdskId(voUser.getCdskId());
        doHCD.setHcdskAmount(voUser.getHcdskAmount());
        doHCD.setHcdskDate(voUser.getHcdskDate());
        doHCD.setPaylocId(voPayLoc.getPaylocId());
        doHCD.setHcdskIpAddr(voUser.getIpAddr());
        String ip = voUser.getIpAddr();
        try {
            if ("abrirCaja".equals(accion)) {
                doHCD.setHcdskStatus(Constants.ABIERTO);
                if (getCajaCerrada(doHCD.getCdskId()) != 0) {
                    log.debug("<<<< INSERT APERTURA CAJA");
                    HisCashDeskDAO.insert(doHCD, conGlobal);
                }
            } else if ("cerrarCaja".equals(accion)) {
                doHCD.setHcdskId(voUser.getHcdskId());
                doHCD.setHcdskStatus(Constants.POR_REVISAR);
                if (getCajaAbierta(doHCD.getCdskId(), ip) != 0L) {
                    log.debug("<<<< INSERT CERRAR CAJA");
                    HisCashDeskDAO.insert(doHCD, conGlobal);
                    iRet = 1;
                }
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Query que obtiene el estatus de una caja
     */
    private static final String QUERY_CAJA_CERRADA_SQL = 
        "SELECT CDSK_ID, HCDSK_STATUS FROM HIS_CASH_DESK WHERE CDSK_ID = ? AND HCDSK_DATE = (SELECT MAX(HCDSK_DATE) " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ?)";

    /**@AUTOR: MIGUEL AGUILAR
     * @MODIFIED: SALVADOR MORENO 5/05/08
     * Función que valida que una caja tenga STATUS de CERRADO o POR_REVISAR 
     * @param caja es el número de caja a validar
     * @return regresa 0L si la caja esra cerrada
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getCajaCerrada(long caja) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        List lTmp = 
            HisCashDeskDAO.select(QUERY_CAJA_CERRADA_SQL, lParams, null, 
                                  new ConnectorVO());
        if (lTmp.size() > 0) {
            HisCashDeskDO doTmp = 
                (HisCashDeskDO)HisCashDeskDO.buildFromDO((HashMap)lTmp.get(0));
            if (Constants.POR_REVISAR.equals(doTmp.getHcdskStatus()) || 
                Constants.CERRADO.equals(doTmp.getHcdskStatus()))
                return doTmp.getCdskId();
            else
                return 0L;
        } else
            return 1L;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Query que obtiene el estatus de una caja
     */
    private static final String QUERY_CAJA_ABIERTA_SQL = 
        "SELECT CDSK_ID FROM HIS_CASH_DESK WHERE CDSK_ID = ? " + 
        "AND HCDSK_DATE = (SELECT MAX(HCDSK_DATE) " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ?) " + "AND HCDSK_STATUS = ? ";

    /**@AUTOR: MIGUEL AGUILAR
     * Función que valida que una caja tenga STATUS de ABIERTO
     * 
     * @param caja es el número de caja a validar
     * @param ip Dirección del equipo donde se esta realizando la consulta
     * @return regresa 0L si la caja No esta abierta
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getCajaAbierta(long caja, 
                                      String ip) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        lParams.add(Constants.ABIERTO);
        lParams.add(ip);
        String sSQL = QUERY_CAJA_ABIERTA_SQL + " AND HCDSK_IP_ADDR = ? ";
        List lTmp = 
            DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CDSK_ID")).longValue();
        } else
            return 0L;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Función que valida que una caja no tenga STATUS de POR REVISAR (Corte)
     * 
     * @param caja es el número de caja a validar
     * @param ip Dirección del equipo donde se esta realizando la consulta
     * @return regresa 0L si la caja NO esta POR REVISAR
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getCajaPorRevisar(long caja, 
                                         String ip) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        lParams.add(Constants.POR_REVISAR);
        List lTmp = 
            DataAccessObject.select(QUERY_CAJA_ABIERTA_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CDSK_ID")).longValue();
        } else
            return 0L;
    }

    /** @AUTOR: MIGUEL AGUILAR
     * QUERY QUE BUSCA EL ULTIMO REGISTRO DE UNA APERTURA O CIERRE DE CAJA DE DETERMINADO USUARIO
     */
    private static final String QUERY_FECHA_CABIERTA_SQL = 
        "SELECT HCDSK_DATE FROM HIS_CASH_DESK WHERE CDSK_ID = ? " + 
        "AND HCDSK_DATE = (SELECT MAX(HCDSK_DATE) " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ?) " + 
        "AND HCDSK_STATUS = ? AND HCDSK_IP_ADDR = ? ";

    /**@AUTOR: MIGUEL AGUILAR
     * FUNCION QUE REGRESA LA FECHA DE LA ULTIMA VEZ QUE SE ABRIO LA CAJA CON LA IP QUE RECIBE
     * 
     * @param caja CDSK_ID DE LA CAJA QUE SE QUIERE OBTENER LA FECHA
     * @param ip   DIRECCION IP DE LA CAJA
     * @return FECHA QUE SE ABRIO LA CAJA
     * @throws SQLException
     */
    public static Date getFechaAbierta(long caja, 
                                       String ip) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        lParams.add(Constants.ABIERTO);
        lParams.add(ip);
        List lTmp = 
            DataAccessObject.select(QUERY_FECHA_CABIERTA_SQL, lParams, null, 
                                    new ConnectorVO());
        HashMap hmRow = (HashMap)lTmp.get(0);
        return ((Date)(hmRow).get("HCDSK_DATE"));
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA LA FECHA EL USUARIO Y EL MONTO CON LA QUE SE ABRIO O CERRO UNA CAJA
     * DEPENDE EL STATUS QUE RECIBA
     */
    private static final String QUERY_FECHA_HCDSKID_SQL = 
        "SELECT A.HCDSK_DATE, B.USER_ID, A.HCDSK_AMOUNT, A.CDSK_ID FROM HIS_CASH_DESK A " + 
        "INNER JOIN CASH_DESK B ON (B.CDSK_ID = A.CDSK_ID) WHERE HCDSK_ID = ? " + 
        "AND HCDSK_STATUS = ?";

    /**@AUTOR: SALVADOR MORENO
     * Regresa un objeto del tipo UsersVO donde contiene la fecha, cantidad y usuario 
     * de un HCDSK_ID Y HCDSK_STATUS determinado
     * @param hcdskid ID DE REGISTRO A REVISAR
     * @param status  STATUS A REVISAR
     * @return
     * @throws SQLException
     */
    public static UsersVO getFechaCajero(long hcdskid, 
                                         String status) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(hcdskid));
        lParams.add(status);
        List lTmp = 
            DataAccessObject.select(QUERY_FECHA_HCDSKID_SQL, lParams, null, 
                                    new ConnectorVO());
        HashMap hmRow = (HashMap)lTmp.get(0);
        UsersVO doTmp = new UsersVO();
        doTmp.setHcdskDate((Date)(hmRow).get("HCDSK_DATE"));
        doTmp.setUserId(((String)(hmRow).get("USER_ID")));
        doTmp.setHcdskAmount(((Double)(hmRow).get("HCDSK_AMOUNT")).doubleValue());
        doTmp.setCdskId(((Double)(hmRow).get("CDSK_ID")).longValue());
        return doTmp;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Query que valida que una caja este en cierto estatus en un equipo distinto a donde se esta realizando la consulta
     */
    private static final String QUERY_CAJA_ABIERTA_OTROEQUIPO_SQL = 
        "SELECT CDSK_ID FROM HIS_CASH_DESK WHERE CDSK_ID = ? " + 
        "AND HCDSK_DATE = (SELECT MAX(HCDSK_DATE) " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ?) " + 
        "AND HCDSK_STATUS = ? AND HCDSK_IP_ADDR != ? ";


    /**@AUTOR: MIGUEL AGUILAR
     * Función que valida que una caja tenga STATUS de ABIERTO en un equipo diferente a donde
     * se esta realizando la consulta
     * 
     * @param caja es el número de caja a validar
     * @param ip Dirección del equipo donde se esta realizando la consulta
     * @return regresa 0L si la caja esra abierta en otro equipo y el CDSK_ID si esta abierta en este equipo
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getCajaAbiertaOtroEquipo(long caja, 
                                                String ip) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        lParams.add(Constants.ABIERTO);
        lParams.add(ip);
        List lTmp = 
            DataAccessObject.select(QUERY_CAJA_ABIERTA_OTROEQUIPO_SQL, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CDSK_ID")).longValue();
        } else
            return 0L;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Query que obtiene la descripción de una caja
     */
    private static final String QUERY_CAJA_DESCRIPCION_SQL = 
        "SELECT H.HCDSK_ID, H.CDSK_ID, H.HCDSK_IP_ADDR, P.PAYMENT_LOC_DESCRIPTION " + 
        "FROM HIS_CASH_DESK H " + 
        "INNER JOIN PAYMENT_LOCALIZATION P ON (H.PAYMENT_LOC_ID = P.PAYMENT_LOC_ID) " + 
        "WHERE CDSK_ID = ? " + "AND HCDSK_DATE = (SELECT MAX (HCDSK_DATE) " + 
        "FROM HIS_CASH_DESK " + "WHERE CDSK_ID = ?) " + 
        "AND HCDSK_STATUS = ? ";

    /**@AUTOR: MIGUEL AGUILAR
     * Función que obtiene la descripción de la caja que tiene STATUS de ABIERTO y que no concuerda con el equipo
     * que esta haciendo lo consulta.
     * Util para saber en que LOCALIZACION y que Equipo(mediante su IP) es la que mantiene la sesión de la caja 
     * abierta.
     * 
     * @param caja es el número de caja que se describirá
     * @return regresa Lista con las descripciones
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getDescripcionCajaAbierta(long caja) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        lParams.add(Constants.ABIERTO);
        List lRet = new ArrayList();
        List lTmp = 
            DataAccessObject.select(QUERY_CAJA_DESCRIPCION_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            lRet.add((hmRow).get("CDSK_ID"));
            lRet.add((hmRow).get("HCDSK_IP_ADDR"));
            lRet.add((hmRow).get("PAYMENT_LOC_DESCRIPTION"));
            lRet.add((hmRow).get("HCDSK_ID"));
            return lRet;
        } else
            return lRet;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * Función que obtiene la descripción de la caja que tiene STATUS de POR REVISAR
     * 
     * @param caja es el número de caja que se describirá
     * @return regresa Lista con las descripciones
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static List getDescripcionPorRevisar(long caja) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        lParams.add(Constants.POR_REVISAR);
        List lRet = new ArrayList();
        List lTmp = 
            DataAccessObject.select(QUERY_CAJA_DESCRIPCION_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            lRet.add((hmRow).get("CDSK_ID"));
            lRet.add((hmRow).get("HCDSK_IP_ADDR"));
            lRet.add((hmRow).get("PAYMENT_LOC_DESCRIPTION"));
            lRet.add((hmRow).get("HCDSK_ID"));
            return lRet;
        } else
            return lRet;
    }

    /**
     * Query que obtiene la información del último registro en HisCashDesk para una Caja
     */
    private static final String GET_INFO_LAST_HIS_CASHDESK_ROW = 
        "SELECT HCDSK_ID, HCDSK_STATUS, HCDSK_DATE, HCDSK_AMOUNT, CDSK_ID, PAYMENT_LOC_ID, HCDSK_IP_ADDR " + 
        "FROM HIS_CASH_DESK " + 
        "WHERE CDSK_ID = ? AND HCDSK_DATE = (SELECT MAX(HCDSK_DATE) FROM HIS_CASH_DESK WHERE CDSK_ID = ?)";

    /**
     * Función que obtiene la información del último registro en HisCashDesk para una Cajar
     * 
     * @param caja          id de Caja a ser consultado
     * @return              regresa HashMap con la información
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static HashMap getLastHisCashDeskInfo(long caja) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(caja));
        lParams.add(new Long(caja));
        HashMap hmRet = null;
        for (Iterator it = 
             DataAccessObject.select(GET_INFO_LAST_HIS_CASHDESK_ROW, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             it.hasNext(); )
            hmRet = (HashMap)it.next();
        return hmRet;
    }

    /** @AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA TODOS LOS CONCEPTOS DE EMPRESA PAGADOS POR UNA CAJERA DESDE QUE SE ABRIO LA CAJA
     * HASTA ESTE MOMENTO
     */
    private static final String QUERY_CORTE_EMPRESA = 
        "SELECT E.CONG_DESCRIPTION GRUPO_CONCEPTO, " + 
        "COUNT(DISTINCT (MOV_ID)) CANTIDAD,  " + 
        "SUM(A.PAYMENT_DET_AMOUNT_APPLIED) IMPORTE  " + 
        "FROM PAYMENT_DETAILS A  " + 
        "LEFT JOIN PAYMENTS B ON (B.PAYMENT_ID = A.PAYMENT_ID)  " + 
        "LEFT JOIN MOVEMENTS C ON (C.MOV_ID = A.MOV_ID)  " + 
        "LEFT JOIN CAT_CONCEPTS D ON (D.CON_ID = C.CON_ID)  " + 
        "LEFT JOIN CAT_CONCEPTS_GROUPS E ON (E.CONG_ID = D.CONG_ID)  " + 
        "WHERE B.USER_ID = ? AND B.PAYMENT_DATE > = ?   " + 
        "AND B.PAYMENT_STATUS NOT IN  (?,?) " + 
        "AND B.PAYMENT_TYPE NOT IN (?,?) " + "GROUP BY E.CONG_DESCRIPTION ";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION PARA TRAER TODOS LOS CONCEPTOS PAGADOS POR EL USER_ID A PARTIR DE PAYMENT_DATE HASTA EL MOMENTO ACTUAL
     * @param user_id CAJERO DEL CUAL SE QUIERE TRAER LOS CONCEPTOS
     * @param payment_date FECHA Y HORA EN LA QUE SE ABRIO LA CAJA EN CUESTION
     * @return
     * @throws SQLException
     */
    public static List getConceptos(String user_id, 
                                    Date payment_date) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(user_id);
        lParams.add(payment_date);
        lParams.add(Constants.CAPTURA);
        lParams.add(Constants.CANCELADO);
        lParams.add(Constants.CAPTURA_TALON);
        lParams.add(Constants.CARGA_ARCHIVO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_CORTE_EMPRESA, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CorteCajaVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**CREADO POR SALVADOR MORENO
     * ESTE QUERY TRAE TODOS LOS CONCEPTOS COBRADOS POR DETERMINADO USUARIO EN EL PERIODO DESDE QUE ABRIO LA CAJA
     * HASTA QUE SE CERRO
     */
    private static final String QUERY_CORTE_BETWEEN_EMPRESA = 
        "SELECT E.CONG_DESCRIPTION GRUPO_CONCEPTO, " + 
        "COUNT(DISTINCT (C.MOV_ID)) CANTIDAD, " + 
        "SUM(A.PAYMENT_DET_AMOUNT_APPLIED) IMPORTE " + 
        "FROM PAYMENT_DETAILS A " + 
        "LEFT JOIN PAYMENTS B ON (B.PAYMENT_ID = A.PAYMENT_ID) " + 
        "LEFT JOIN MOVEMENTS C ON (C.MOV_ID = A.MOV_ID) " + 
        "LEFT JOIN CAT_CONCEPTS D ON (D.CON_ID = C.CON_ID) " + 
        "LEFT JOIN CAT_CONCEPTS_GROUPS E ON (E.CONG_ID = D.CONG_ID) " + 
        "WHERE B.USER_ID = ? AND B.PAYMENT_DATE BETWEEN ? AND ? " + 
        "AND B.PAYMENT_STATUS NOT IN (?,?) " + 
        "AND B.PAYMENT_TYPE NOT IN (?,?) " + "GROUP BY E.CONG_DESCRIPTION";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE TRAE LOS CONCEPTOS COBRADOS POR UN USER_ID DESDE LA FECHAAPERTURA HASTA LA FECHACIERRE DE LA CAJA.
     * @param user_id CAJA DE LA QUE SE QUIERE TRAER LOS CONCEPTOS DE EMPRESA
     * @param fechaapertura FECHA DE APERTURA DE LA CAJA
     * @param fechacierre FECHA DE CIERRE DE LA CAJA
     * @return
     * @throws SQLException
     */
    public static List getConceptosBetween(String user_id, Date fechaapertura, 
                                           Date fechacierre) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(user_id);
        lParams.add(fechaapertura);
        lParams.add(fechacierre);
        lParams.add(Constants.CAPTURA);
        lParams.add(Constants.CANCELADO);
        lParams.add(Constants.CAPTURA_TALON);
        lParams.add(Constants.CARGA_ARCHIVO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_CORTE_BETWEEN_EMPRESA, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CorteCajaVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /*@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA LOS PAGOS DE LIMPIEZA COBRADOS DESDE QUE SE ABRIO LA CAJA HASTA ESTE MOMENTO
     
    private static final String QUERY_CORTE_LIMPIEZA = 
        "SELECT A.USER_ID USUARIO, " + 
        "COUNT(DISTINCT (A.MOV_ID)) CANTIDAD, " + 
        "SUM(A.PAYMENT_AMOUNT) TOTAL_CAJERA_LIMPIEZA " + "FROM PAYMENTS2 A " + 
        "LEFT JOIN MOVEMENTS C ON (C.MOV_ID = A.MOV_ID) " + 
        "LEFT JOIN CAT_CONCEPTS D ON (D.CON_ID = C.CON_ID) " + 
        "LEFT JOIN CAT_CONCEPTS_GROUPS E ON (E.CONG_ID = D.CONG_ID) " + 
        "WHERE A.USER_ID = ? AND A.PAYMENT_DATE >= ? " + 
        "AND A.PAYMENT_STATUS NOT IN (?,?) " + 
        "AND A.PAYMENT_TYPE NOT IN (?,?) " + "GROUP BY A.USER_ID";
     */
     
    /* @AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA LA CANTIDAD DE MOVIMIENTOS DE LIMPIEZA COBRADOS Y EL MONTO TOTAL COBRADO
     * DESDE QUE SE ABRIO UNA CAJA HASTA ESTE MOMENTO
     * @param user_id USER_ID DE LA CAJA QUE SE QUIERE OBTENER CONCEPTOS
     * @param payment_date FECHA EN LA QUE SE ABRIO LA CAJA LA ULTIMA VEZ
     * @return
     * @throws SQLException
     
    public static List getCorteLimpieza(String user_id, 
                                        Date payment_date) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(user_id);
        lParams.add(payment_date);
        lParams.add(Constants.CAPTURA);
        lParams.add(Constants.CANCELADO);
        lParams.add(Constants.CAPTURA_TALON);
        lParams.add(Constants.CARGA_ARCHIVO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_CORTE_LIMPIEZA, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CorteCajaVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
     */

    /*@AUTOR: SALVADOR MORENO
     * QUERY PARA TRAER LOS CONCEPTOS COBRADOS POR UNA CAJA DESDE QUE SE ABRIO HASTA QUE SE CERRO
     
    private static final String QUERY_CORTE_BETWEEN_LIMPIEZA = 
        "SELECT A.USER_ID USUARIO,  COUNT(DISTINCT (A.MOV_ID)) CANTIDAD, " + 
        "SUM(A.PAYMENT_AMOUNT) TOTAL_CAJERA_LIMPIEZA FROM PAYMENTS2 A " + 
        "LEFT JOIN MOVEMENTS C ON (C.MOV_ID = A.MOV_ID) " + 
        "LEFT JOIN  CAT_CONCEPTS D ON (D.CON_ID = C.CON_ID) " + 
        "LEFT JOIN CAT_CONCEPTS_GROUPS E ON (E.CONG_ID = D.CONG_ID) " + 
        "WHERE A.USER_ID = ? AND A.PAYMENT_DATE BETWEEN ? AND ? " + 
        "AND A.PAYMENT_STATUS NOT IN (?,?) " + 
        "AND A.PAYMENT_TYPE NOT IN (?,?)" + "GROUP BY A.USER_ID";
     */
    /*@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA LA CANTIDAD DE MOVIMIENTOS Y SUS IMPORTES DE LIMPIEZA COBRADOS POR UNA CAJA
     * DENTRO DEL PERIODO DE TIEMPO DESDE QUE SE ABRIO HASTA QUE SE CERRO
     * @param user_id USER_ID DEL CAJERO EN CUESTION
     * @param fechaapertura FECHA DE APERTURA DE LA CAJA EN CUESTION
     * @param fechacierre FECHA DE CIERRE DE LA CAJA EN CUESTION
     * @return
     * @throws SQLException
     
    public static List getCorteLimpiezaBetween(String user_id, 
                                               Date fechaapertura, 
                                               Date fechacierre) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(user_id);
        lParams.add(fechaapertura);
        lParams.add(fechacierre);
        lParams.add(Constants.CAPTURA);
        lParams.add(Constants.CANCELADO);
        lParams.add(Constants.CAPTURA_TALON);
        lParams.add(Constants.CARGA_ARCHIVO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_CORTE_BETWEEN_LIMPIEZA, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CorteCajaVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    */

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE CALCULA EL SALDO A FAVOR QUE RECABO UNA CAJA DESDE QUE SE ABRIO HASTA ESTE MOMENTO.
     */
    private static final String QUERY_CORTE_SALDOFAVOR = 
        "SELECT B.USER_ID USUARIO, " + 
        "SUM(B.PAYMENT_AMOUNT) - SUM(B.PAYMENT_AMOUNT_APPLIED) SALDO_FAVOR, " + 
        "COUNT(B.PAYMENT_STATUS) CANTIDAD " + "FROM  PAYMENTS B  " + 
        "WHERE B.USER_ID = ? AND B.PAYMENT_DATE >= ? AND B.PAYMENT_STATUS = ? " + 
        "AND B.PAYMENT_TYPE NOT IN (?,?)" + "GROUP BY USER_ID";


    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA EL SALDO A FAVOR RECABADO POR UNA CAJERA DESDE QUE ABRIO LA CAJA HASTA ESTE MOMENTO
     * @param user_id USER_ID DE LA CAJA EN CUESTION
     * @param payment_date FECHA DE APERTURA DE LA CAJA
     * @return
     * @throws SQLException
     */
    public static List getCorteSaldoFavor(String user_id, 
                                          Date payment_date) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(user_id);
        lParams.add(payment_date);
        lParams.add(Constants.POR_APLICAR);
        lParams.add(Constants.CAPTURA_TALON);
        lParams.add(Constants.CARGA_ARCHIVO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_CORTE_SALDOFAVOR, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CorteCajaVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE OBTIENE LOS SALDOS A FAVOR RECAUDADOS POR UNA CAJA EN EL PERIODO DE SU APERTURA HASTA SU CIERRE
     */
    private static final String QUERY_CORTE_BETWEEN_SALDOFAVOR = 
        "SELECT B.USER_ID USUARIO, SUM(B.PAYMENT_AMOUNT) - SUM(B.PAYMENT_AMOUNT_APPLIED) SALDO_FAVOR, " + 
        "COUNT(DISTINCT(PAYMENT_MASTER_ID)) CANTIDAD  FROM  PAYMENTS B " + 
        "INNER JOIN PAYMENT_MASTER P ON (P.PAYMENT_ID=B.PAYMENT_ID) " + 
        "WHERE B.USER_ID = ? " + 
        "AND B.PAYMENT_DATE BETWEEN ? AND ?  AND B.PAYMENT_STATUS = ? " + 
        "AND B.PAYMENT_TYPE NOT IN (?,?) " + "GROUP BY USER_ID";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA LOS SALDOS A FAVOR RECAUDADOS POR UNA CAJA EN EL PERIODO DE SU APERTURA HASTA SU CIERRE
     * @param user_id USER_ID DE LA CAJA EN CUESTION
     * @param fechaapertura FECHA DE APERTURA DE LA CAJA EN CUESTION
     * @param fechacierre FECHA DE CIERRE DE LA CAJA EN CUESTION
     * @return
     * @throws SQLException
     */
    public static List getCorteSaldoFavorBetween(String user_id, 
                                                 Date fechaapertura, 
                                                 Date fechacierre) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(user_id);
        lParams.add(fechaapertura);
        lParams.add(fechacierre);
        lParams.add(Constants.POR_APLICAR);
        lParams.add(Constants.CAPTURA_TALON);
        lParams.add(Constants.CARGA_ARCHIVO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_CORTE_BETWEEN_SALDOFAVOR, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CorteCajaVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA LA SUMA DE CORTES PARCIALES REGISTRADOS PARA UNA CAJERA DESDE QUE ABRIO SU CAJA HASTA EL CIERRE
     */
    private static final String QUERY_SUMA_CORTE_PARCIAL = 
        "SELECT SUM(NVL(A.PCDSKB_BILLS_AMOUNT,0) + " + 
        "NVL(A.PCDSKB_CHECK_AMOUNT,0) +  NVL(A.PCDSKB_COINS_AMOUNT,0) + " + 
        "NVL(A.PCDSKB_VOUCHER_AMOUNT,0)) TOTAL_PARCIALES, C.USER_ID FROM PARTIAL_CASH_DESK_BALANCE A " + 
        "INNER JOIN CASH_DESK C ON (C.CDSK_ID = A.CDSK_ID) " + 
        "WHERE A.PCDSKB_DATE BETWEEN ? AND ? AND A.PCDSKB_STATUS = ? AND C.USER_ID = ? " + 
        "GROUP BY C.USER_ID";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA LA SUMA DE CORTES PARCIALES VALIDOS REGISTRADOS POR UNA CAJA DESDE QUE SE ABRIO
     * HASTA QUE SE CERRO
     * @param user_id USUARIO DE LA CAJA EN CUESTION
     * @param fechaapertura FECHA DE APERTURA DE CAJA
     * @param fechacierre   FECHA DE CIERRE DE CAJA
     * @return
     * @throws SQLException
     */
    public static List getTotalParciales(String user_id, Date fechaapertura, 
                                         Date fechacierre) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(fechaapertura);
        lParams.add(fechacierre);
        lParams.add(Constants.REVISADO);
        lParams.add(user_id);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_SUMA_CORTE_PARCIAL, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(CorteCajaVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA EL ULTIMO REGISTRO DE APERTURA O DE CIERRE DE UNA CAJA.
     */
    private static final String QUERY_VERIFICA_CAJA = 
        "SELECT HCDSK_ID, HCDSK_STATUS, HCDSK_DATE, HCDSK_AMOUNT, CDSK_ID, PAYMENT_LOC_ID, " + 
        "HCDSK_IP_ADDR FROM HIS_CASH_DESK WHERE  HCDSK_DATE = " + 
        "(SELECT MAX (HCDSK_DATE) FROM HIS_CASH_DESK WHERE CDSK_ID = ?) " + 
        "AND HCDSK_STATUS = ? AND CDSK_ID = ?";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE VALIDA SI UNA CAJA ESTA ABIERTA, REGRESA 1 SI LO ESTA, Y 0 SI NO.
     * @param numeroCaja CAJA A VERIFICAR
     * @return
     * @throws SQLException
     */
    public static int validaCajaAbierta(long numeroCaja) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(numeroCaja));
        lParams.add(Constants.ABIERTO);
        lParams.add(new Long(numeroCaja));
        int iRet = 1;
        List lTmp = 
            DataAccessObject.select(QUERY_VERIFICA_CAJA, lParams, null, new ConnectorVO());
        if (lTmp.size() == 0)
            iRet = 0;
        return iRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA LOS PAGOS REGISTRADOS TANTO A EMPRESA
     * A UNA CUENTA EN PARTICULAR POR UNA CAJA EN ESPECIFICO
     */
    private static final String QUERY_PAGOS_CUENTA = 
        "SELECT P.PAYMENT_AMOUNT " +
        "FROM PAYMENTS P " + 
        "INNER JOIN PAYMENT_MASTER PM ON (PM.PAYMENT_ID = P.PAYMENT_ID) " + 
        "WHERE P.ACC_ID = ? AND PM.PAYMENT_MASTER_ID = ? " +
        "AND P.PAYMENT_STATUS != 'CANCELADO' " +
        "/*AND P.PAYMENT_DATE >= (SELECT MAX (HCDSK_DATE) " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ? " + "AND HCDSK_STATUS=?) */"+
        "UNION ALL "+
        "SELECT PAYMENT_AMOUNT FROM PAYMENTS_OUTER PP \n" + 
        " INNER JOIN PAYMENT_MASTER PPM ON (PPM.PAYMENT_OUTER_ID = PP.PAYMENT_ID) \n" + 
        " WHERE PP.ACC_ID = ? AND PPM.PAYMENT_MASTER_ID = ? " +
        " AND PP.PAYMENT_STATUS != 'CANCELADO' ";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA EL TOTAL PAGADO POR UNA CUENTA A UN CAJERO EN PARTICULAR DE UNA CAJA ABIERTA
     * @param cuentaCancelar CUENTA A LA QUE SE QUIERE CANCELAR UN PAGO
     * @param numeroCaja NUMERO DE CAJA QUE RECIBIO EL PAGO
     * @return
     * @throws SQLException
     */
     //FIXME (Sin Limpieza)
    public static double getPagoCuentaCancelar(long cuentaCancelar, 
                                               long numeroCaja, 
                                               long idTransaccion) throws SQLException {
        double pagoCuentaCancelar = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        //lParams.add(new Long(numeroCaja));
        //lParams.add(Constants.ABIERTO);
        /*
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        lParams.add(new Long(numeroCaja));
        lParams.add(Constants.ABIERTO);
        */
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAGOS_CUENTA, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            HashMap map = (HashMap)i.next();
            pagoCuentaCancelar = 
                    pagoCuentaCancelar + ((Double)map.get("PAYMENT_AMOUNT")).doubleValue();
        }
        return pagoCuentaCancelar;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * QUERY QUE REGRESA LOS PAGOS REGISTRADOS A EMPRESA
     * A UN FOLIO EN PARTICULAR POR UNA CAJA EN ESPECIFICO
     */
    private static final String QUERY_PAGOS_FOLIO = 
        "SELECT P.PAYMENT_AMOUNT FROM PAYMENTS P  " + 
        "INNER JOIN PAYMENT_MASTER PM ON (PM.PAYMENT_ID = P.PAYMENT_ID)  " + 
        "WHERE P.FOL_ID = ? " + "AND PM.PAYMENT_MASTER_ID = ? " + 
        "AND P.PAYMENT_DATE >= (SELECT MAX (HCDSK_DATE) FROM HIS_CASH_DESK WHERE CDSK_ID = ?  AND HCDSK_STATUS=?)";

    /**@AUTOR: MIGUEL AGUILAR
     * FUNCION QUE REGRESA EL TOTAL PAGADO POR UN FOLIO A UN CAJERO EN PARTICULAR DE UNA CAJA ABIERTA
     * @param folioCancelar FOLIO AL QUE SE QUIERE CANCELAR UN PAGO
     * @param numeroCaja NUMERO DE CAJA QUE RECIBIO EL PAGO
     * @return
     * @throws SQLException
     */
    public static double getPagoFolioCancelar(long folioCancelar, 
                                              long numeroCaja, 
                                              long idTransaccion) throws SQLException {
        double pagoFolioCancelar = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(folioCancelar));
        lParams.add(new Long(idTransaccion));
        lParams.add(new Long(numeroCaja));
        lParams.add(Constants.ABIERTO);
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAGOS_FOLIO, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            HashMap map = (HashMap)i.next();
            pagoFolioCancelar = 
                    pagoFolioCancelar + ((Double)map.get("PAYMENT_AMOUNT")).doubleValue();
        }
        return pagoFolioCancelar;
    }

    /**@AUTOR: MIGUEL AGUILAR
     * QUERY QUE REGRESA UNA LISTA DE PAYMENTS DE UN FOLIO EN ESPECIFICO POR UNA CAJA DESDE QUE SE ABRIO HASTA ESTE MOMENTO
     */
    private static final String QUERY_PAYMENTS_FOLIO_MODIFICAR = 
        "SELECT P.PAYMENT_ID, P.ACC_ID, P.USER_ID, P.PAYMENT_LOC_ID, " + 
        "P.PAYMENT_DATE, P.PAYMENT_AMOUNT, " + 
        "P.PAYMENT_AMOUNT_APPLIED, P.FOL_ID, P.PAYMENT_STATUS, P.STORE_ID, " + 
        "P.PAYMENT_TYPE, P.BANK_ID, P.VOUCHER_NUMBER, " + 
        "P.CHECK_ACCOUNT_NUMBER FROM PAYMENTS P " + 
        "INNER JOIN PAYMENT_MASTER PM ON (PM.PAYMENT_ID = P.PAYMENT_ID) " + 
        "WHERE P.FOL_ID = ? AND PM.PAYMENT_MASTER_ID = ?  " + 
        "AND P.PAYMENT_DATE >= (SELECT MAX (HCDSK_DATE)  " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ? AND HCDSK_STATUS=?)";

    /**@AUTOR: MIGUEL AGUILAR
     * FUNCION QUE REGRESA UNA LISTA DE PAYMENTS QUE SE GENERARON POR UN PAGO A UN FOLIO, EN DETERMINADA CAJA DESDE 
     * QUE SE ABRIO HASTA ESTE MOMENTO
     * @param folioCancelar NUMERO DE FOLIO A CANCELAR PAGO
     * @param numeroCaja NUMERO DE CAJA QUE RECIBIO EL PAGO
     * @return
     * @throws SQLException
     */
    public static List getPaymentsCancelarFolio(long folioCancelar, 
                                                long numeroCaja, 
                                                long idTransaccion) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(folioCancelar));
        lParams.add(new Long(idTransaccion));
        lParams.add(new Long(numeroCaja));
        lParams.add(Constants.ABIERTO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAYMENTS_FOLIO_MODIFICAR, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(PaysDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA UNA LISTA DE PAYMENTS DE UNA CUENTA EN ESPECIFICO POR UNA CAJA DESDE QUE SE ABRIO HASTA ESTE MOMENTO
     */
    private static final String QUERY_PAYMENTS_MODIFICAR = 
        "SELECT P.PAYMENT_ID, P.ACC_ID, P.USER_ID, P.PAYMENT_LOC_ID, " + 
        "P.PAYMENT_DATE, P.PAYMENT_AMOUNT, " + 
        "P.PAYMENT_AMOUNT_APPLIED, P.FOL_ID, P.PAYMENT_STATUS, P.STORE_ID, " + 
        "P.PAYMENT_TYPE, P.BANK_ID, P.VOUCHER_NUMBER, " + 
        "P.CHECK_ACCOUNT_NUMBER, P.PAYMENT_SOURCE FROM PAYMENTS P " + 
        "INNER JOIN PAYMENT_MASTER PM ON (PM.PAYMENT_ID = P.PAYMENT_ID) " + 
        "WHERE P.ACC_ID = ? AND PM.PAYMENT_MASTER_ID = ?  " + 
        "/*AND P.PAYMENT_DATE >= (SELECT MAX (HCDSK_DATE)  " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ? AND HCDSK_STATUS=?)*/";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE PAYMENTS QUE SE GENERARON POR UN PAGO A UNA CUENTA, EN DETERMINADA CAJA DESDE 
     * QUE SE ABRIO HASTA ESTE MOMENTO
     * @param cuentaCancelar NUMERO DE CUENTA A CANCELAR PAGO
     * @param numeroCaja NUMERO DE CAJA QUE RECIBIO EL PAGO
     * @return
     * @throws SQLException
     */
    public static List getPaymentsCancelar(long cuentaCancelar, 
                                           long numeroCaja, 
                                           long idTransaccion) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        //lParams.add(new Long(numeroCaja));
        //lParams.add(Constants.ABIERTO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAYMENTS_MODIFICAR, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(PaysDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA LOS REGISTROS DE PAYMENTS2 DE DETERMINADA CUENTA DESDE QUE SE ABRIO DETERMINADA CAJA
     * HASTA ESTE MOMENTO
     */
    private static final String QUERY_PAYMENTS2_MODIFICAR = 
        "SELECT PP.PAYMENT_ID, PP.ACC_ID, PP.USER_ID, PP.PAYMENT_LOC_ID, " + 
        "PP.PAYMENT_DATE, PP.PAYMENT_AMOUNT, PP.PAYMENT_AMOUNT_APPLIED, " + 
        "PP.PAYMENT_STATUS, PP.STORE_ID, PP.MOV_ID, PP.PAYMENT_TYPE, " + 
        "PP.BANK_ID, PP.VOUCHER_NUMBER, " + 
        "PP.CHECK_ACCOUNT_NUMBER  FROM PAYMENTS2 PP " + 
        "INNER JOIN PAYMENT2_MASTER PPM ON (PPM.PAYMENT_ID = PP.PAYMENT_ID) " + 
        "WHERE PP.ACC_ID = ? AND PPM.PAYMENT2_MASTER_ID=? AND " + 
        "PP.PAYMENT_DATE >= (SELECT MAX (HCDSK_DATE) " + 
        "FROM HIS_CASH_DESK WHERE CDSK_ID = ? AND HCDSK_STATUS=?)";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE PAYMENTS2 GENERADOS POR EL PAGO DE UNA CUENTA EN UNA CAJA EN ESPECIFICO,
     * DESDE QUE SE ABRIO HASTA ESTE MOMENTO.
     * @param cuentaCancelar NUMERO DE CUENTA DE LA QUE SE QUIEREN LOS PAYMENTS2
     * @param numeroCaja NUMERO DE CAJA QUE RECIBIO LOS PAYMENTS2
     * @return
     * @throws SQLException
     */
    public static List getPayments2Cancelar(long cuentaCancelar, 
                                            long numeroCaja, 
                                            long idTransaccion) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        lParams.add(new Long(numeroCaja));
        lParams.add(Constants.ABIERTO);
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAYMENTS2_MODIFICAR, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(Payments2DO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE PAYDETAILS QUE SE GENERARON POR EL CONSUMO DE SALDO DE LA LISTA DE PAGOS QUE
     * RECIBE
     * @param lPaysDOCancelar LISTA DE PAYMENTS DE LOS CUALES BUSCAMOS SUS DETAILS
     * @return
     * @throws SQLException
     */
    public static List getPayDetailsCancelar(List lPaysDOCancelar) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = lPaysDOCancelar.iterator(); i.hasNext(); ) {
            PaysDO paysRow = (PaysDO)i.next();
            PayDetailsDO detailDO = new PayDetailsDO();
            detailDO.setPayId(paysRow.getPayId());
            for (Iterator j = 
                 PayDetailsDAO.select(detailDO, (PayDetailsDO)null, 
                                      null).iterator(); j.hasNext(); )
                lRet.add(j.next());
        }
        return lRet;
    }

    /**@AUTOR: SALVADOR MORENO
     * PEDAZO DE QUERY DINAMICO QUE USAMOS PARA OBTENER EL MONTO TOTAL CONSUMIDO POR UN MOVIMIENTO A UN PAGO (SUMANDO PAYMENT DETAILS)
     */
    private static final String QUERY_MOVS_SUMARIZADO = 
        "SELECT MOV_ID, SUM(PAYMENT_DET_AMOUNT_APPLIED) MONTO_TOTAL FROM PAYMENT_DETAILS WHERE ";

    /**@AUTOR: SALVADOR MORENO
     * PEDAZO DE QUERY QUE NOS SIRVE PARA ARMAR QUERY COMPLETO
     */
    private static final String GROUP_BY = "GROUP BY MOV_ID";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE MOVIDS CON LOS MONTOS PAGADOS A CADA UNO DE ELLOS POR LA LISTA DE PAYS QUE RECIBE
     * ARMA EL QUERY DINAMICAMENTE, DEPENDIENTO DE LA CANTIDAD DE PAGOS QUE RECIBE EN LA LISTA
     * @param lPaysDOCancelar LISTA DE PAYSDO 
     * @return
     * @throws SQLException
     */
    public static List getPayDetailsMovId(List lPaysDOCancelar) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        StringBuffer sbuffer = new StringBuffer();
        sbuffer.append(QUERY_MOVS_SUMARIZADO);
        for (Iterator i = lPaysDOCancelar.iterator(); i.hasNext(); ) {
            PaysDO paysRow = (PaysDO)i.next();
            lParams.add(new Long(paysRow.getPayId()));
            sbuffer.append("PAYMENT_ID = ? OR ");
        }
        String query = sbuffer.toString();
        query = query.substring(0, query.length() - 3) + GROUP_BY;
        if (lPaysDOCancelar.size() != 0) {
            for (Iterator j = 
                 DataAccessObject.select(query, lParams, null, new ConnectorVO()).iterator(); 
                 j.hasNext(); ) {
                lRet.add(PayDetailsVO.buildFromDO((HashMap)j.next()));
            }
        }
        return lRet;
    }

    /*@AUTOR: SALVADOR MORENO
     * PEDAZO DE QUERY DINAMICO QUE USAMOS PARA OBTENER EL MONTO TOTAL CONSUMIDO POR UN MOVIMIENTO DE LIMPIEZA A UN PAGO DE LIMPIEZA
     
    private static final String QUERY_MOVS_SUMARIZADO_LIMPIEZA = 
        "SELECT MOV_ID, SUM(PAYMENT_AMOUNT_APPLIED) MONTO_TOTAL FROM PAYMENTS2 WHERE ";
    */
    /*@AUTOR: SALVADOR MORENO
     * FUNCION QUE RECIBE UNA LISTA DE PAYMENTS2, CREA UN QUERY DINAMICAMENTE DEPENDIENDO LA CANTIDAD DE 
     * PAYMENTS2 QUE RECIBE, CON ESTE QUERY LLENA UNA LISTA DE MOVIDS Y DE TOTALES ABONADOS POR LOS PAGOS RECIBIDOS
     * A CADA UNO DE ESOS MOVIMIENTOS.
     * @param lPayments2DOCancelar
     * @return
     
    public static List getPayments2MovId(List lPayments2DOCancelar) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        StringBuffer sbuffer = new StringBuffer();
        sbuffer.append(QUERY_MOVS_SUMARIZADO_LIMPIEZA);
        for (Iterator i = lPayments2DOCancelar.iterator(); i.hasNext(); ) {
            Payments2DO paysRow = (Payments2DO)i.next();
            lParams.add(new Long(paysRow.getPaymentId()));
            sbuffer.append("PAYMENT_ID = ? OR ");
        }
        String query = sbuffer.toString();
        query = query.substring(0, query.length() - 3) + GROUP_BY;
        if (lPayments2DOCancelar.size() != 0) {
            for (Iterator j = 
                 DataAccessObject.select(query, lParams, null, new ConnectorVO()).iterator(); 
                 j.hasNext(); ) {
                lRet.add(Payments2VO.buildFromDO((HashMap)j.next()));
            }
        }
        return lRet;
    }
    */

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE RECIBE UNA LISTA DE MOVIDS, Y REGRESA UNA LISTA DE MOVIMIENTOS A MODIFICAR, CON LOS DATOS
     * ACTUALIZADOS PARA SU POSTERIOR UPDATE.
     * @param lPayDetailsDOMovId LISTA DE PayDetailsVO
     * @return
     */
    public static List getMovementsVOUpdated(List lPayDetailsDOMovId) throws SQLException {
        List lRet = new ArrayList();
        MovementsDO movDO = new MovementsDO();
        for (Iterator i = lPayDetailsDOMovId.iterator(); i.hasNext(); ) {
            PayDetailsVO paysDetRow = (PayDetailsVO)i.next();
            movDO.setMovId(paysDetRow.getMovId());
            for (Iterator j = 
                 MovementsDAO.select(movDO, (MovementsDO)null, null).iterator(); 
                 j.hasNext(); ) {
                MovementsDO movdotmp = new MovementsDO(); // creo do
                movdotmp = (MovementsDO)j.next(); //tomo do de la lista
                MovementsVO movtmp = new MovementsVO(); //creo VO
                // PASO CAMPO POR CAMPO DE DO A VO (NO SE DEJO EL CAST)
                if (movdotmp.getAccId() > 0)
                    movtmp.setAccId(movdotmp.getAccId());
                if (movdotmp.getConId() > 0)
                    movtmp.setConId(movdotmp.getConId());
                if (movdotmp.getCreatedDateTime() != null)
                    movtmp.setCreatedDateTime(movdotmp.getCreatedDateTime());
                if (movdotmp.getCreatedUser() != null)
                    movtmp.setCreatedUser(movdotmp.getCreatedUser());
                if (movdotmp.getFolId() > 0)
                    movtmp.setFolId(movdotmp.getFolId());
                if (movdotmp.getLastUpdateDateTime() != null)
                    movtmp.setLastUpdateDateTime(movdotmp.getLastUpdateDateTime());
                if (movdotmp.getLastUpdateUser() != null)
                    movtmp.setLastUpdateUser(movdotmp.getLastUpdateUser());
                if (movdotmp.getMovAmountDiscount() > 0)
                    movtmp.setMovAmountDiscount(movdotmp.getMovAmountDiscount());
                if (movdotmp.getMovAmountPaid() > 0)
                    movtmp.setMovAmountPaid(movdotmp.getMovAmountPaid());
                if (movdotmp.getMovAmountTax1() > 0)
                    movtmp.setMovAmountTax1(movdotmp.getMovAmountTax1());
                if (movdotmp.getMovAmountTax2() > 0)
                    movtmp.setMovAmountTax2(movdotmp.getMovAmountTax2());
                if (movdotmp.getMovAmountTax3() > 0)
                    movtmp.setMovAmountTax3(movdotmp.getMovAmountTax3());
                if (movdotmp.getMovApplyPeriod() != null)
                    movtmp.setMovApplyPeriod(movdotmp.getMovApplyPeriod());
                if (movdotmp.getMovDate() != null)
                    movtmp.setMovDate(movdotmp.getMovDate());
                if (movdotmp.getMovDescription() != null)
                    movtmp.setMovDescription(movdotmp.getMovDescription());
                if (movdotmp.getMovId() > 0)
                    movtmp.setMovId(movdotmp.getMovId());
                if (movdotmp.getMovIdAsoc() > 0)
                    movtmp.setMovIdAsoc(movdotmp.getMovIdAsoc());
                if (movdotmp.getMovPercentTax1() > 0)
                    movtmp.setMovPercentTax1(movdotmp.getMovPercentTax1());
                if (movdotmp.getMovPercentTax2() > 0)
                    movtmp.setMovPercentTax2(movdotmp.getMovPercentTax2());
                if (movdotmp.getMovPercentTax3() > 0)
                    movtmp.setMovPercentTax3(movdotmp.getMovPercentTax3());
                if (movdotmp.getMovPrice() > 0)
                    movtmp.setMovPrice(movdotmp.getMovPrice());
                if (movdotmp.getMovQuantity() > 0)
                    movtmp.setMovQuantity(movdotmp.getMovQuantity());
                if (movdotmp.getMovsId() > 0)
                    movtmp.setMovsId(movdotmp.getMovsId());
                if (movdotmp.getMovSubtotal() > 0)
                    movtmp.setMovSubtotal(movdotmp.getMovSubtotal());
                if (movdotmp.getMovTotal() > 0)
                    movtmp.setMovTotal(movdotmp.getMovTotal());
                //---------------------------------------------------------------
                movtmp.setNuevoMovAmountPaid(movtmp.getMovAmountPaid() - 
                                             paysDetRow.getMontoTotal());
                if (movtmp.getNuevoMovAmountPaid() == 0)
                    movtmp.setNuevoMovsId(Constants.STATUS_SALDO_PENDIENTE);
                else {
                    if (movtmp.getNuevoMovAmountPaid() < movtmp.getMovTotal())
                        movtmp.setNuevoMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
                    if (movtmp.getNuevoMovAmountPaid() == movtmp.getMovTotal())
                        movtmp.setNuevoMovsId(Constants.STATUS_PAGADO);
                }
                lRet.add(movtmp);
            }

        }
        return lRet;
    }

    /*@AUTOR: SALVADOR MORENO
     * FUNCION QUE RECIBE UNA LISTA DE MOVIDS, Y REGRESA UNA LISTA DE MOVIMIENTOS A MODIFICAR, CON LOS DATOS
     * ACTUALIZADOS PARA SU POSTERIOR UPDATE, PARA LIMPIEZA
     * @param lPayments2VOMovId Recibe una lista de Payments2VO
     * @param lMovementsVOUpdate Recibe la lista de MovementeVOUpdate que salio de los pagos a EMPRESA
     * @return
     
    public static List getMovementsVOUpdatedLimpieza(List lPayments2VOMovId, 
                                                     List lMovementsVOUpdate) throws SQLException {
        List lRet = lMovementsVOUpdate;
        MovementsDO movDO = new MovementsDO();
        for (Iterator i = lPayments2VOMovId.iterator(); i.hasNext(); ) {
            Payments2VO payments2Row = (Payments2VO)i.next();
            movDO.setMovId(payments2Row.getMovId());
            for (Iterator j = 
                 MovementsDAO.select(movDO, (MovementsDO)null, null).iterator(); 
                 j.hasNext(); ) {
                MovementsDO movdotmp = new MovementsDO(); // creo do
                movdotmp = (MovementsDO)j.next(); //tomo do de la lista
                MovementsVO movtmp = new MovementsVO(); //creo VO
                // PASO CAMPO POR CAMPO DE DO A VO (NO SE DEJO EL CAST)
                if (movdotmp.getAccId() > 0)
                    movtmp.setAccId(movdotmp.getAccId());
                if (movdotmp.getConId() > 0)
                    movtmp.setConId(movdotmp.getConId());
                if (movdotmp.getCreatedDateTime() != null)
                    movtmp.setCreatedDateTime(movdotmp.getCreatedDateTime());
                if (movdotmp.getCreatedUser() != null)
                    movtmp.setCreatedUser(movdotmp.getCreatedUser());
                if (movdotmp.getFolId() > 0)
                    movtmp.setFolId(movdotmp.getFolId());
                if (movdotmp.getLastUpdateDateTime() != null)
                    movtmp.setLastUpdateDateTime(movdotmp.getLastUpdateDateTime());
                if (movdotmp.getLastUpdateUser() != null)
                    movtmp.setLastUpdateUser(movdotmp.getLastUpdateUser());
                if (movdotmp.getMovAmountDiscount() > 0)
                    movtmp.setMovAmountDiscount(movdotmp.getMovAmountDiscount());
                if (movdotmp.getMovAmountPaid() > 0)
                    movtmp.setMovAmountPaid(movdotmp.getMovAmountPaid());
                if (movdotmp.getMovAmountTax1() > 0)
                    movtmp.setMovAmountTax1(movdotmp.getMovAmountTax1());
                if (movdotmp.getMovAmountTax2() > 0)
                    movtmp.setMovAmountTax2(movdotmp.getMovAmountTax2());
                if (movdotmp.getMovAmountTax3() > 0)
                    movtmp.setMovAmountTax3(movdotmp.getMovAmountTax3());
                if (movdotmp.getMovApplyPeriod() != null)
                    movtmp.setMovApplyPeriod(movdotmp.getMovApplyPeriod());
                if (movdotmp.getMovDate() != null)
                    movtmp.setMovDate(movdotmp.getMovDate());
                if (movdotmp.getMovDescription() != null)
                    movtmp.setMovDescription(movdotmp.getMovDescription());
                if (movdotmp.getMovId() > 0)
                    movtmp.setMovId(movdotmp.getMovId());
                if (movdotmp.getMovIdAsoc() > 0)
                    movtmp.setMovIdAsoc(movdotmp.getMovIdAsoc());
                if (movdotmp.getMovPercentTax1() > 0)
                    movtmp.setMovPercentTax1(movdotmp.getMovPercentTax1());
                if (movdotmp.getMovPercentTax2() > 0)
                    movtmp.setMovPercentTax2(movdotmp.getMovPercentTax2());
                if (movdotmp.getMovPercentTax3() > 0)
                    movtmp.setMovPercentTax3(movdotmp.getMovPercentTax3());
                if (movdotmp.getMovPrice() > 0)
                    movtmp.setMovPrice(movdotmp.getMovPrice());
                if (movdotmp.getMovQuantity() > 0)
                    movtmp.setMovQuantity(movdotmp.getMovQuantity());
                if (movdotmp.getMovsId() > 0)
                    movtmp.setMovsId(movdotmp.getMovsId());
                if (movdotmp.getMovSubtotal() > 0)
                    movtmp.setMovSubtotal(movdotmp.getMovSubtotal());
                if (movdotmp.getMovTotal() > 0)
                    movtmp.setMovTotal(movdotmp.getMovTotal());
                //---------------------------------------------------------------
                movtmp.setNuevoMovAmountPaid(movtmp.getMovAmountPaid() - 
                                             payments2Row.getMontoTotal());
                if (movtmp.getNuevoMovAmountPaid() == 0)
                    movtmp.setNuevoMovsId(Constants.STATUS_SALDO_PENDIENTE);
                else {
                    if (movtmp.getNuevoMovAmountPaid() < movtmp.getMovTotal())
                        movtmp.setNuevoMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
                    if (movtmp.getNuevoMovAmountPaid() == movtmp.getMovTotal())
                        movtmp.setNuevoMovsId(Constants.STATUS_PAGADO);
                }
                lRet.add(movtmp);
            }
        }
        return lRet;
    }*/

    /**@AUTOR: SALVADOR MORENO
     * QUERY PARA OBTENER EL VALOR SIGUIENTE DE LA SECUENCIA QUE SE USA
     * EN TABLA DT_REPORTS
     */
    private static final String GET_REPORT_ID = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL FROM DUAL";

    /**@autor SALVADOR MORENO
     * REGRESA EL VALOR DE LA SECUENCIA PARA INSERTAR EN TABLA DT_REPORTS
     * @return
     * @throws SQLException
     */
    public static long getSecuenciaDtResports() throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_REPORT_ID, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    private static final String QUERY_CUENTA_TICKETS = 
        "SELECT COUNT(PAYMENT_MASTER_ID) NUM_TICKETS FROM  HIS_TICKET " + 
        "WHERE CDSK_ID= ? AND PAYMENT_DATE >= ? AND STATUS <> ?";

    public static HisTicketVO getNumTickets(long cdsk_id, 
                                            Date fechaApertura) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cdsk_id));
        lParams.add(fechaApertura);
        lParams.add(Constants.CANCELADO);
        return (HisTicketVO)HisTicketVO.buildFromDO((HashMap)DataAccessObject.select(QUERY_CUENTA_TICKETS, 
                                                                                     lParams, 
                                                                                     null, 
                                                                                     new ConnectorVO()).get(0));
    }
    public static final String QUERY_CURRENT_PERIOD = 
        "SELECT CP.LIM_INF, CP.LIM_SUP, CP.CCC_PERIOD FROM CURRENT_PERIOD CP " + 
        "INNER JOIN LOTS L ON (L.SUB_ID=CP.SUB_ID AND L.SEC_ID=CP.SEC_ID) " + 
        "INNER JOIN ACCOUNTS A ON (A.LOT_ID=L.LOT_ID) " + "WHERE A.ACC_ID = ?";

    public static HisTicketVO getDateLimits(String acc_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(acc_id));
        return (HisTicketVO)HisTicketVO.buildFromDO((HashMap)DataAccessObject.select(QUERY_CURRENT_PERIOD, 
                                                                                     lParams, 
                                                                                     null, 
                                                                                     new ConnectorVO()).get(0));
    }

    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA LOS PAGOS REGISTRADOS TANTO A EMPRESA
     * A UNA CUENTA EN PARTICULAR POR UN TICKET EN ESPECIFICO
     */
    private static final String QUERY_PAGOS_CUENTA_SIEMPRE = 
        "SELECT P.PAYMENT_AMOUNT FROM PAYMENTS P " + 
        "INNER JOIN PAYMENT_MASTER PM ON (PM.PAYMENT_ID = P.PAYMENT_ID) " + 
        "WHERE P.ACC_ID = ? AND PM.PAYMENT_MASTER_ID = ? ";
        /*+ 
        "UNION ALL SELECT PAYMENT_AMOUNT FROM PAYMENTS2 PP " + 
        "INNER JOIN PAYMENT2_MASTER PPM ON (PPM.PAYMENT_ID = PP.PAYMENT_ID) " + 
        "WHERE PP.ACC_ID = ? AND PPM.PAYMENT2_MASTER_ID = ? ";*/

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA EL TOTAL PAGADO POR UNA CUENTA CON UN TICKET
     * @param cuentaCancelar CUENTA A LA QUE SE QUIERE CANCELAR UN PAGO
     * @param idTransaccion Id del ticket
     * @return
     * @throws SQLException
     */
     //FIXME (Sin Limpieza 20090819)
    public static double getPagoCuentaCancelarSiempre(long cuentaCancelar, 
                                                      long idTransaccion) throws SQLException {
        double pagoCuentaCancelar = 0;
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        /*
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        */
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAGOS_CUENTA_SIEMPRE, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            HashMap map = (HashMap)i.next();
            pagoCuentaCancelar = 
                    pagoCuentaCancelar + ((Double)map.get("PAYMENT_AMOUNT")).doubleValue();
        }
        return pagoCuentaCancelar;
    }


    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA UNA LISTA DE PAYMENTS PAGADOS POR UN TICKET
     */
    private static final String QUERY_PAYMENTS_MODIFICAR_SIEMPRE = 
        "SELECT P.PAYMENT_ID, P.ACC_ID, P.USER_ID, P.PAYMENT_LOC_ID, " + 
        "P.PAYMENT_DATE, P.PAYMENT_AMOUNT, " + 
        "P.PAYMENT_AMOUNT_APPLIED, P.FOL_ID, P.PAYMENT_STATUS, P.STORE_ID, " + 
        "P.PAYMENT_TYPE, P.BANK_ID, P.VOUCHER_NUMBER, " + 
        "P.CHECK_ACCOUNT_NUMBER FROM PAYMENTS P " + 
        "INNER JOIN PAYMENT_MASTER PM ON (PM.PAYMENT_ID = P.PAYMENT_ID) " + 
        "WHERE P.ACC_ID = ? AND PM.PAYMENT_MASTER_ID = ?";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE PAYMENTS GENERADOS POR UN TICKET DE PAGO A UNA CUENTA
     * @param cuentaCancelar NUMERO DE CUENTA A CANCELAR PAGO
     * @param idTransaccion Numero de ticket a cancelar
     * @return
     * @throws SQLException
     */
    public static List getPaymentsCancelarSiempre(long cuentaCancelar, 
                                                  long idTransaccion) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAYMENTS_MODIFICAR_SIEMPRE, lParams, 
                                     null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(PaysDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    /**@AUTOR: SALVADOR MORENO
     * QUERY QUE REGRESA LOS REGISTROS DE PAYMENTS2 DEL PAGO A UNA CUENTA POR EL TICKET DETERMINADO
     */
    private static final String QUERY_PAYMENTS2_MODIFICAR_SIEMPRE = 
        "SELECT PP.PAYMENT_ID, PP.ACC_ID, PP.USER_ID, PP.PAYMENT_LOC_ID, " + 
        "PP.PAYMENT_DATE, PP.PAYMENT_AMOUNT, PP.PAYMENT_AMOUNT_APPLIED, " + 
        "PP.PAYMENT_STATUS, PP.STORE_ID, PP.MOV_ID, PP.PAYMENT_TYPE, " + 
        "PP.BANK_ID, PP.VOUCHER_NUMBER, " + 
        "PP.CHECK_ACCOUNT_NUMBER  FROM PAYMENTS2 PP " + 
        "INNER JOIN PAYMENT2_MASTER PPM ON (PPM.PAYMENT_ID = PP.PAYMENT_ID) " + 
        "WHERE PP.ACC_ID = ? AND PPM.PAYMENT2_MASTER_ID=?";

    /**@AUTOR: SALVADOR MORENO
     * FUNCION QUE REGRESA UNA LISTA DE PAYMENTS2 DEL TICKET Y CUENTA DETERMINADO
     * @param cuentaCancelar NUMERO DE CUENTA DE LA QUE SE QUIEREN LOS PAYMENTS2
     * @param idTransaccion Numero de Ticket
     * @return
     * @throws SQLException
     */
    public static List getPayments2CancelarSiempre(long cuentaCancelar, 
                                                   long idTransaccion) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAYMENTS2_MODIFICAR_SIEMPRE, 
                                     lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(Payments2DO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    private static final String INSERT_LEGAL_LOG = 
        "INSERT INTO LEGAL_LOG (ACC_ID, CACT_ID_OLD, LDEPT_ID_OLD, COMMENTS_OLD, OPERATION, LAST_UPDATE_DATETIME, " + 
        "LAST_UPDATE_USER, DUE_MONTHS, TOTAL_DUE ) VALUES ";

    private static final String ACC_TOTAL_DUE_ALL = 
        //"SELECT NVL(TOTAL_AMOUNT,0) + NVL(TOTAL_AMOUNT_TAX,0) AS DUE FROM TOTAL_DUE_ALL_SYSTEM1 WHERE ACC_ID = ?";
        "SELECT NVL(TOTAL_AMOUNT1_LAST_PERIOD,0) + NVL(TOTAL_AMOUNT1_TAX_LAST_PERIOD,0) AS DUE FROM TOTAL_DUE WHERE ACC_ID = ? ";

    /**
     * Función que lleva a cabo la acción de quitar de Jurídico una cuenta.
     * Elimina el registro de la cuenta de la tabla LEGAL e inserta en la tabla LEGAL_LOG un registro histórico para
     * saber que cajero llevo a cabo dicha acción, cuándo y a qué hora.
     * 
     * @param voTmp         Objeto con los Datos a ser procesado
     * @param userId        Id de Usuario que esta realizando la acción
     * @param con           Tipo de conexión a utilizar
     * @throws SQLException Lanza una excepción en caso de error en la lógica
     */
    public static void accountInLegal(PaysVO voTmp, String userId, 
                                      Connection con, String localidad) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(voTmp.getAccId()));
        if (((Double)((HashMap)DataAccessObject.select(ACC_TOTAL_DUE_ALL, 
                                                       lParams, con, 
                                                       new ConnectorVO(localidad)).get(0)).get("DUE")).doubleValue() == 
            0) {
            LegalDO doRow = new LegalDO();
            LegalDO doTmpInactivar = new LegalDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setAccId(voTmp.getAccId());
            doRow.setStatus(Constants.ACTIV);
            //LegalDAO.delete(doRow, con); //Cambio de de finicion ya no se borrara solo se inactivara cunetas//FIXME
            ////////Inactivar una cuenta ////Inicio
            doTmpInactivar.setStatus(Constants.INACTIV);
            doTmpInactivar.setLastUpdateUser(userId);
            doTmpInactivar.setLastUpdateDateTime(dNow);
            doTmpInactivar.setDeleteDatatime(dNow);
            LegalDAO.update(doTmpInactivar, doRow, con);
            ////////Inactivar una cuenta ////Fin
            String sTmp;
            String sSQL = INSERT_LEGAL_LOG + "(?,";
            if (voTmp.getCactId() != 0) {
                lParams.add(new Long(voTmp.getCactId()));
                sSQL += "?,";
            } else
                sSQL += "NULL,";
            if (voTmp.getLdeptId() != 0) {
                lParams.add(new Long(voTmp.getLdeptId()));
                sSQL += "?,";
            } else
                sSQL += "NULL,";
            if ((sTmp = voTmp.getComments()) != null && !"".equals(sTmp)) {
                lParams.add(voTmp.getComments());
                sSQL += "?,";
            } else
                sSQL += "NULL,";
            sSQL += "?,?,?,?,?)";
            lParams.add(Constants.OPERATION_BD_DELETE);
            lParams.add(dNow);
            lParams.add(userId);
            lParams.add(new Long(voTmp.getDueMonthsLegal()));
            lParams.add(new Double(voTmp.getTotalDueLegal()));
            DataAccessObject.executeUpdate(sSQL, lParams, con, 
                                           new ConnectorVO(localidad));
        }
    }


    private static final String GET_LOTE_ID = 
        " SELECT L.LOT_ID FROM LOTS L " + " INNER JOIN ACCOUNTS A ON(L.LOT_ID = A.LOT_ID) " + 
        " WHERE A.ACC_ID = ? ";

    public static long getLoteId(long accId) {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = new ArrayList();
        try {
            lTmp = 
DataAccessObject.select(GET_LOTE_ID, lParams, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }


    private static final String GET_SIGUIENTE = 
        " SELECT ACC_ID_NEXT_ROUTE ,ROUTE_ID,SUBROUTE_ID,SUB_ID  FROM ROUTES WHERE ACC_ID = ? ";
    private static final String GET_ANTERIOR = 
        " SELECT ACC_ID,ROUTE_ID,SUBROUTE_ID,SUB_ID FROM ROUTES WHERE ACC_ID_NEXT_ROUTE= ? ";

    public static List getRegistros(long cuentaCancelar, 
                                    long liga) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        List lRet = new ArrayList();
        if (liga == 0) {
            for (Iterator i = 
                 DataAccessObject.select(GET_ANTERIOR, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(RutasDO.buildFromDO((HashMap)i.next()));
            }
        } else {
            for (Iterator i = 
                 DataAccessObject.select(GET_SIGUIENTE, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(RutasDO.buildFromDO((HashMap)i.next()));
            }
        }
        return lRet;
    }

    private static final String GET_BUSQUEDA_X_MICRO = 
        "SELECT ACC_ID,ACC_MET_ID,CLN_ID,ACC_DIAMETER,RTE_ID,AVERAGE_CONSUMPTION,   " + 
        " IND_ID,M1_LECT_LECTURE, M2_LECT_LECTURE, LECT_DATE,LOT_ID,ACC_MBR_ID FROM MICRO_MED_ENTRY WHERE ACC_ID = ? ";

    public static DataObject findCuenta(String cuenta) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cuenta);
        List lTmp = 
            DataAccessObject.select(GET_BUSQUEDA_X_MICRO, lParams, null, 
                                    new ConnectorVO());
        MicromedicionVO doRet = null;
        if (lTmp.size() != 0)
            doRet = 
                    (MicromedicionVO)MicromedicionVO.buildFromDO((HashMap)lTmp.get(0));
        return doRet;

    }
    /*
    private static final String GET_PAYMENTS_LIMPIEZA = 
        "SELECT HT.PAYMENT_MASTER_ID,HT.ACC_ID,HT.CDSK_ID  FROM HIS_TICKET HT " + 
        "INNER JOIN PAYMENT2_MASTER P2M ON (HT.PAYMENT_MASTER_ID = P2M.PAYMENT2_MASTER_ID) " + 
        "INNER JOIN PAYMENTS2 P2 ON (P2M.PAYMENT_ID = P2.PAYMENT_ID) " + 
        "WHERE HT.PAYMENT_MASTER_ID = ? AND P2.ACC_ID = ? AND CDSK_ID = ? ";

    public static List getPaymentsLimpieza(long ticket, long accId, 
                                           long caja) throws SCAException {
        try {
            List lRet = new ArrayList();
            List lParams = new ArrayList();
            lParams.add(new Long(ticket));
            lParams.add(new Long(accId));
            lParams.add(new Long(caja));
            List lTmp = 
                DataAccessObject.select(GET_PAYMENTS_LIMPIEZA, lParams, null, 
                                        new ConnectorVO());
            if (lTmp.size() != 0) {

                for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                    lRet.add(HisTicketDO.buildFromDO((HashMap)i.next()));
                }

                return lRet;
            } else
                return null;
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    */
    
    //FIXME
    /**
     * Query que obtiene el consecutivo 
     */
    private static final String GET_ACC_PROC_ID = 
           "SELECT SEQ_ACC_PROC_STATUS.NEXTVAL FROM DUAL";
    /**
     * Función que obtiene el consecutivo siguiente de la nueva cuenta a insertar
     * 
     * @retunr              regresa el numero de la cuenta a insertar
     * @throws SQLException lanza excepción en caso de error en la lógica
     */
    public static long getAccProcId(Connection conGlobal) throws SQLException {
        List lTmp = 
            DataAccessObject.select(GET_ACC_PROC_ID, conGlobal, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get(Constants.NEXT_VAL)).longValue();
        } else
            return 0L;
    }
    
    
    private static final String QUERY_PAYMENTS_OUTER_MODIFICAR = 
        "SELECT PP.PAYMENT_ID, PP.ACC_ID, PP.USER_ID, PP.PAYMENT_LOC_ID, \n" + 
        "PP.PAYMENT_DATE, PP.PAYMENT_AMOUNT, PP.PAYMENT_AMOUNT_APPLIED, \n" + 
        "PP.PAYMENT_STATUS, PP.STORE_ID, PP.PAYMENT_TYPE, \n" + 
        "PP.BANK_ID, PP.VOUCHER_NUMBER, \n" + 
        "PP.CHECK_ACCOUNT_NUMBER, PP.PAYMENT_SOURCE \n" + 
        "FROM PAYMENTS_OUTER PP \n" + 
        "INNER JOIN PAYMENT_MASTER PPM ON (PPM.PAYMENT_OUTER_ID  = PP.PAYMENT_ID) \n" + 
        "WHERE PP.ACC_ID = ? AND PPM.PAYMENT_MASTER_ID=?";


    public static List getPaymentsOuterCancelar(long cuentaCancelar, 
                                            long numeroCaja, 
                                            long idTransaccion) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(cuentaCancelar));
        lParams.add(new Long(idTransaccion));
        List lRet = new ArrayList();
        for (Iterator i = 
             DataAccessObject.select(QUERY_PAYMENTS_OUTER_MODIFICAR, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            lRet.add(PaymentsOuterDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    
    
    private static final String QUERY_MOVS_SUMARIZADO_OUTER = 
        "SELECT MOV_ID, SUM(PAYMENT_DET_AMOUNT_APPLIED) MONTO_TOTAL FROM PAYMENT_DETAILS_OUTER WHERE ";
     
    public static List getPaymentsOuterMovId(List lPaymentsOuterCancelar) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        StringBuffer sbuffer = new StringBuffer();
        sbuffer.append(QUERY_MOVS_SUMARIZADO_OUTER);
        for (Iterator i = lPaymentsOuterCancelar.iterator(); i.hasNext(); ) {
            PaymentsOuterDO paysRow = (PaymentsOuterDO)i.next();
            lParams.add(new Long(paysRow.getPayId()));
            sbuffer.append("PAYMENT_ID = ? OR ");
        }
        String query = sbuffer.toString();
        query = query.substring(0, query.length() - 3) + GROUP_BY;
        if (lPaymentsOuterCancelar.size() != 0) {
            for (Iterator j = 
                 DataAccessObject.select(query, lParams, null, new ConnectorVO()).iterator(); 
                 j.hasNext(); ) {
                lRet.add(PaymentDetailsOuterVO.buildFromDO((HashMap)j.next()));
            }
        }
        return lRet;
    }
    
    
    public static List getMovementsVOUpdatedOuter(List lPaymentsOuterVOMovId, 
                                                     List lMovementsVOUpdate) throws SQLException {
        List lRet = lMovementsVOUpdate;
        MovementsDO movDO = new MovementsDO();
        for (Iterator i = lPaymentsOuterVOMovId.iterator(); i.hasNext(); ) {
            PaymentDetailsOuterVO paymentsOuterRow = (PaymentDetailsOuterVO)i.next();
            movDO.setMovId(paymentsOuterRow.getMovId());
            for (Iterator j = 
                 MovementsDAO.select(movDO, (MovementsDO)null, null).iterator(); 
                 j.hasNext(); ) {
                MovementsDO movdotmp = new MovementsDO(); // creo do
                movdotmp = (MovementsDO)j.next(); //tomo do de la lista
                MovementsVO movtmp = new MovementsVO(); //creo VO
                // PASO CAMPO POR CAMPO DE DO A VO (NO SE DEJO EL CAST)
                if (movdotmp.getAccId() > 0)
                    movtmp.setAccId(movdotmp.getAccId());
                if (movdotmp.getConId() > 0)
                    movtmp.setConId(movdotmp.getConId());
                if (movdotmp.getCreatedDateTime() != null)
                    movtmp.setCreatedDateTime(movdotmp.getCreatedDateTime());
                if (movdotmp.getCreatedUser() != null)
                    movtmp.setCreatedUser(movdotmp.getCreatedUser());
                if (movdotmp.getFolId() > 0)
                    movtmp.setFolId(movdotmp.getFolId());
                if (movdotmp.getLastUpdateDateTime() != null)
                    movtmp.setLastUpdateDateTime(movdotmp.getLastUpdateDateTime());
                if (movdotmp.getLastUpdateUser() != null)
                    movtmp.setLastUpdateUser(movdotmp.getLastUpdateUser());
                if (movdotmp.getMovAmountDiscount() > 0)
                    movtmp.setMovAmountDiscount(movdotmp.getMovAmountDiscount());
                if (movdotmp.getMovAmountPaid() > 0)
                    movtmp.setMovAmountPaid(movdotmp.getMovAmountPaid());
                if (movdotmp.getMovAmountTax1() > 0)
                    movtmp.setMovAmountTax1(movdotmp.getMovAmountTax1());
                if (movdotmp.getMovAmountTax2() > 0)
                    movtmp.setMovAmountTax2(movdotmp.getMovAmountTax2());
                if (movdotmp.getMovAmountTax3() > 0)
                    movtmp.setMovAmountTax3(movdotmp.getMovAmountTax3());
                if (movdotmp.getMovApplyPeriod() != null)
                    movtmp.setMovApplyPeriod(movdotmp.getMovApplyPeriod());
                if (movdotmp.getMovDate() != null)
                    movtmp.setMovDate(movdotmp.getMovDate());
                if (movdotmp.getMovDescription() != null)
                    movtmp.setMovDescription(movdotmp.getMovDescription());
                if (movdotmp.getMovId() > 0)
                    movtmp.setMovId(movdotmp.getMovId());
                if (movdotmp.getMovIdAsoc() > 0)
                    movtmp.setMovIdAsoc(movdotmp.getMovIdAsoc());
                if (movdotmp.getMovPercentTax1() > 0)
                    movtmp.setMovPercentTax1(movdotmp.getMovPercentTax1());
                if (movdotmp.getMovPercentTax2() > 0)
                    movtmp.setMovPercentTax2(movdotmp.getMovPercentTax2());
                if (movdotmp.getMovPercentTax3() > 0)
                    movtmp.setMovPercentTax3(movdotmp.getMovPercentTax3());
                if (movdotmp.getMovPrice() > 0)
                    movtmp.setMovPrice(movdotmp.getMovPrice());
                if (movdotmp.getMovQuantity() > 0)
                    movtmp.setMovQuantity(movdotmp.getMovQuantity());
                if (movdotmp.getMovsId() > 0)
                    movtmp.setMovsId(movdotmp.getMovsId());
                if (movdotmp.getMovSubtotal() > 0)
                    movtmp.setMovSubtotal(movdotmp.getMovSubtotal());
                if (movdotmp.getMovTotal() > 0)
                    movtmp.setMovTotal(movdotmp.getMovTotal());
                //---------------------------------------------------------------
                movtmp.setNuevoMovAmountPaid(movtmp.getMovAmountPaid() - 
                                             paymentsOuterRow.getMontoTotal());
                if (movtmp.getNuevoMovAmountPaid() == 0)
                    movtmp.setNuevoMovsId(Constants.STATUS_SALDO_PENDIENTE);
                else {
                    if (movtmp.getNuevoMovAmountPaid() < movtmp.getMovTotal())
                        movtmp.setNuevoMovsId(Constants.STATUS_PAGADO_PARCIALMENTE);
                    if (movtmp.getNuevoMovAmountPaid() == movtmp.getMovTotal())
                        movtmp.setNuevoMovsId(Constants.STATUS_PAGADO);
                }
                lRet.add(movtmp);
            }
        }
        return lRet;
    }    
}
