package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FeaXConceptsDO;
import com.tecmty.db.bean.FeasibilitiesHeaderDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.dao.FactibilidadDAO;
import com.tecmty.db.dao.FeasibilitiesHeaderDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.struts.form.FactibilidadForm;
import com.tecmty.util.ComboBean;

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


public class FactibilidadMngr {
    private static Log log = LogFactory.getLog(FactibilidadMngr.class);

    private static String QUERY_TIPOSDETRABAJO_SQL = 
        "SELECT WORK_ID,WORK_NAME,WORK_STATUS FROM CAT_CONSTRUCTION_TYPES";

    /**Función encargada de obtener el tipo de trabajo
     * @return regresa una lista con el tipo de trabajo
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List getTipoTrabajo() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_TIPOSDETRABAJO_SQL, null, 
                                     "WORK_NAME", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("WORK_ID").toString(), 
                              (String)hmTmp.get("WORK_NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    private static String QUERY_TIPOSDECONSTRUCCION_SQL = 
        "SELECT BLD_ID, BLD_DESCRIPTION, BLD_STATUS FROM CAT_BUILDERS ";

    /**Funcion encargada de obtener el tipo de construcción
     * @return regresa una lista con el tipo de contrucción
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static List TipoConstruccion() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_TIPOSDECONSTRUCCION_SQL, null, 
                                     "BLD_DESCRIPTION", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("BLD_ID").toString(), 
                              (String)hmTmp.get("BLD_DESCRIPTION"));
            lRet.add(cbTmp);
        }
        return lRet;
    }

    /**Funcion encargada de insertar registros en las tablas de folios, feasibilities_header, fea_x_concepts y movements
     * @param doInsert es el objeto que contiene los datos a insertarse en folios y en feasibilities_header
     * @param lFeaXCons Es la lista que contiene el conjunto de elementos a insertarse en fea_x_concepts
     * @param lFacs Es la lista en donde se agregan los elementos a insertarse en movements
     * @param lData Es la lista que contiene los montos y fechas a insertarse en movements
     * @param sForma Es el objeto mediante el cual se toman los datos de la forma
     * @param user Es el objeto que contiene el usuario que realiza los movimientos
     * @return Regresa el subtotal de la factibilidad
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    public static double insertFeasibility(DataObject doInsert, List lFeaXCons, 
                                           List lFacs, List lData, 
                                           FactibilidadForm sForma, 
                                           UserSession user, 
                                           HttpServletRequest request, Date dNow) throws SCAException {
        double dRet = 0.0;
        Connection con = null;
        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            FeasibilitiesHeaderDO feaTmp = 
                ServiciosMngr.getFeasibilitiesRows((FeasibilitiesHeaderDO)doInsert);
            if (feaTmp != null) {

                // inserta en folios y en feasibilities_header
                FoliosDAO.insert(ServiciosMngr.buildRowForInsertFolio((FeasibilitiesHeaderDO)doInsert, user.getUserId(), dNow), 
                                 con);
                FeasibilitiesHeaderDAO.insert(feaTmp, con);

                // inserta en fea_x_concepts
                Date userNow = new Timestamp(System.currentTimeMillis());
                List lFinal = new ArrayList();
                for (Iterator i = lFeaXCons.iterator(); i.hasNext(); ) {
                    ServiciosVO doRow = (ServiciosVO)i.next();
                    FeaXConceptsDO feaxconRow = new FeaXConceptsDO();
                    feaxconRow.setFeaId(Long.parseLong(sForma.getFeaId()));
                    feaxconRow.setConId(doRow.getConId());
                    feaxconRow.setFxcDescription(doRow.getConDescription());
                    feaxconRow.setFxcPrice(doRow.getPrice());
                    feaxconRow.setFxcAmount(doRow.getSubtotal());
                    feaxconRow.setLastUpdateDateTime(userNow);
                    feaxconRow.setCreatedDateTime(userNow);
                    feaxconRow.setCreatedUser(user.getUserId());
                    feaxconRow.setLastUpdateUser(user.getUserId());
                    lFinal.add(feaxconRow);
                }
                FactibilidadDAO.insertMany(lFinal, con);

                // inserta en movements

                long conId = Constants.CON_ID_FACTIBILIDAD;
                //long conId = MovementsDAO.getConId(Constants.FACTIBILIDAD);
                if (conId == 
                    0) { //si es 0 es porque no encontro el concepto de factibidad en cat_concepts por lo que 
                    //mandamos mensaje de error y damos un rollback para que elimine las inserciones realizadas

                    request.setAttribute("Factibilidad.error", 
                                         Constants.FACTIBILIDAD_ERROR);
                    con.rollback();
                    dRet = 0;
                    return dRet;
                }
                int cont = 1;
                
                ////// ESTO ES PARA POSIBLES CAMBIOS, MIENTRAS ESTA DE MANERA TEMPORAL
                /*long rteId = 0;
		
				 String tipoCliente = ServiciosMngr.getTipoCliente(Long.parseLong(sForma.getClnId()));
				 if(tipoCliente.equals(Constants.FISICA))
				     rteId = Constants.FOLIO_SIN_IVA;
				 else
				     rteId = Constants.FOLIO_CON_IVA;
					

		         List lTax = MovementsDAO.getTax(conId,rteId);
				 MovementsDO doTmp = (MovementsDO)lTax.get(0);*/


                /////
                if (feaTmp.getDownPayment() > 0) {
                    long rteId = 0;
                    if (sForma.getRadioIva().equals("siniva"))
                        rteId = Constants.FOLIO_SIN_IVA;
                    else
                        rteId = Constants.FOLIO_CON_IVA;
                    //Date dNow = new Timestamp(System.currentTimeMillis());
                    String periodo = null;
                    periodo = Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
                    List lTax = getTaxes(conId, rteId, periodo);
                    double percentTax1 = 0;
                    double percentTax2 = 0;
                    double percentTax3 = 0;

                    if (lTax != null) {
                        ServiciosVO voTmp = (ServiciosVO)lTax.get(0);
                        percentTax1 = voTmp.getPercentTax1();
                        percentTax2 = voTmp.getPercentTax2();
                        percentTax3 = voTmp.getPercentTax3();
                    } else {
                       
                        log.debug("ERROR TAXES NO FOUND");
                        request.setAttribute("Factibilidad.error", 
                                             Constants.FACTIBILIDAD_ERROR);
                        con.rollback();
                        dRet = 0;
                        return dRet;
                    }
                    Date dTmp = new Date();
                    List lAnticipo = new ArrayList();
                    MovementsDO movRowAnticipo = new MovementsDO();
                    movRowAnticipo.setMovId(MovementsDAO.getMovementID());
                    movRowAnticipo.setConId(conId);
                    movRowAnticipo.setMovDate(dTmp);
                    movRowAnticipo.setMovApplyPeriod(getPeriod(dTmp));
                    movRowAnticipo.setMovQuantity(1);
                    double amountTax1 = 
                        feaTmp.getDownPayment() * (percentTax1 / 100);
                    double amountTax2 = 
                        feaTmp.getDownPayment() * (percentTax2 / 100);
                    double amountTax3 = 
                        feaTmp.getDownPayment() * (percentTax3 / 100);
                    double dMonto = feaTmp.getDownPayment();
                    movRowAnticipo.setMovPrice(Math.rint(feaTmp.getDownPayment() * 
                                                         100) / 100);
                    dMonto = dMonto - (amountTax1 + amountTax2 + amountTax3);
                    movRowAnticipo.setMovsId(1);
                    movRowAnticipo.setMovTotal(Math.rint((dMonto + amountTax1 + 
                                                          amountTax2 + 
                                                          amountTax3) * 100) / 
                                               100);
                    movRowAnticipo.setFolId(Long.parseLong(sForma.getFolId()));
                    movRowAnticipo.setMovSubtotal(Math.rint(dMonto * 100) / 
                                                  100);
                    //movRow.setMovPercentDiscount(0);
                    movRowAnticipo.setMovAmountPaid(0);
                    movRowAnticipo.setMovAmountDiscount(0);

                    movRowAnticipo.setMovAmountTax1(Math.rint(amountTax1 * 
                                                              100) / 100);
                    movRowAnticipo.setMovAmountTax2(Math.rint(amountTax2 * 
                                                              100) / 100);
                    movRowAnticipo.setMovAmountTax3(Math.rint(amountTax3 * 
                                                              100) / 100);
                    movRowAnticipo.setMovPercentTax1(percentTax1);
                    movRowAnticipo.setMovPercentTax2(percentTax2);
                    movRowAnticipo.setMovPercentTax3(percentTax3);

                    //List lTax = MovementsDAO.getTax(conId,rteId);

                    /*for (Iterator j = lTax.iterator(); j.hasNext(); ) {
				     MovementsDO doTmp = (MovementsDO)j.next();
				     movRow.setMovAmountTax1(doTmp.getMovAmountTax1());
				     movRow.setMovAmountTax2(doTmp.getMovAmountTax2());
				     movRow.setMovAmountTax3(doTmp.getMovAmountTax3());
				     movRow.setMovPercentTax1(doTmp.getMovPercentTax1());
				     movRow.setMovPercentTax2(doTmp.getMovPercentTax2());
				     movRow.setMovPercentTax3(doTmp.getMovPercentTax3());
				 }*/

                    movRowAnticipo.setMovDescription(0 + "/" + 
                                                     sForma.getNumMensualidad());
                    movRowAnticipo.setLastUpdateDateTime(userNow);
                    movRowAnticipo.setCreatedDateTime(userNow);
                    movRowAnticipo.setCreatedUser(user.getUserId());
                    movRowAnticipo.setLastUpdateUser(user.getUserId());
                    lAnticipo.add(movRowAnticipo);
                    MovementsMngr.insertMovments(lAnticipo, true, con);
                }

                /////

                /////

                long rteId = 0;
                if (sForma.getRadioIva().equals("siniva"))
                    rteId = Constants.FOLIO_SIN_IVA;
                else
                    rteId = Constants.FOLIO_CON_IVA;
                //Date dNow = new Timestamp(System.currentTimeMillis());
                String periodo = null;
                periodo = Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
                List lTax = getTaxes(conId, rteId, periodo);
                double percentTax1 = 0;
                double percentTax2 = 0;
                double percentTax3 = 0;

                if (lTax != null) {
                    ServiciosVO voTmp = (ServiciosVO)lTax.get(0);
                    percentTax1 = voTmp.getPercentTax1();
                    percentTax2 = voTmp.getPercentTax2();
                    percentTax3 = voTmp.getPercentTax3();
                } else {
                    request.setAttribute("Factibilidad.error", 
                                         Constants.FACTIBILIDAD_ERROR);
                    con.rollback();
                    dRet = 0;
                    return dRet;
                }
                for (Iterator i = lData.iterator(); i.hasNext(); 
                ) { //insertamos los documentos
                    Date dPeriod = (Date)i.next();
                    double dMonto = 
                        Double.parseDouble(String.valueOf(i.next()));
                    dRet += dMonto;
                    MovementsDO movRow = new MovementsDO();
                    movRow.setMovId(MovementsDAO.getMovementID());
                    movRow.setConId(conId);
                    movRow.setMovDate(dPeriod);
                    movRow.setMovApplyPeriod(getPeriod(dPeriod));
                    movRow.setMovQuantity(1);
                    double amountTax1 = dMonto * (percentTax1 / 100);
                    double amountTax2 = dMonto * (percentTax2 / 100);
                    double amountTax3 = dMonto * (percentTax3 / 100);


                    movRow.setMovPrice(Math.rint(dMonto * 100) / 100);
                    dMonto = dMonto - (amountTax1 + amountTax2 + amountTax3);
                    movRow.setMovsId(1);
                    movRow.setMovTotal(Math.rint((dMonto + amountTax1 + 
                                                  amountTax2 + amountTax3) * 
                                                 100) / 100);
                    movRow.setFolId(Long.parseLong(sForma.getFolId()));
                    movRow.setMovSubtotal(Math.rint(dMonto * 100) / 100);
                    //movRow.setMovPercentDiscount(0);
                    movRow.setMovAmountPaid(0);
                    movRow.setMovAmountDiscount(0);

                    movRow.setMovAmountTax1(Math.rint(amountTax1 * 100) / 100);
                    movRow.setMovAmountTax2(Math.rint(amountTax2 * 100) / 100);
                    movRow.setMovAmountTax3(Math.rint(amountTax3 * 100) / 100);
                    movRow.setMovPercentTax1(percentTax1);
                    movRow.setMovPercentTax2(percentTax2);
                    movRow.setMovPercentTax3(percentTax3);
                    //List lTax = MovementsDAO.getTax(conId,rteId);

                    /*for (Iterator j = lTax.iterator(); j.hasNext(); ) {
						MovementsDO doTmp = (MovementsDO)j.next();
						movRow.setMovAmountTax1(doTmp.getMovAmountTax1());
						movRow.setMovAmountTax2(doTmp.getMovAmountTax2());
						movRow.setMovAmountTax3(doTmp.getMovAmountTax3());
						movRow.setMovPercentTax1(doTmp.getMovPercentTax1());
						movRow.setMovPercentTax2(doTmp.getMovPercentTax2());
						movRow.setMovPercentTax3(doTmp.getMovPercentTax3());
					}*/

                    movRow.setMovDescription(cont + "/" + 
                                             sForma.getNumMensualidad());
                    movRow.setLastUpdateDateTime(userNow);
                    movRow.setCreatedDateTime(userNow);
                    movRow.setCreatedUser(user.getUserId());
                    movRow.setLastUpdateUser(user.getUserId());
                    lFacs.add(movRow);
                    cont++;
                }
                MovementsMngr.insertMovments(lFacs, con);
                //insertamos el anticipo
            }
            con.commit();
            request.setAttribute("Factibilidad.folio", 
                                 Long.toString(feaTmp.getFolId()));
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("Factibilidad.error", 
                                 Constants.FACTIBILIDAD_ERROR);
            try {
                con.rollback();
            } catch (SQLException f) {
                throw new SCAException(f);
            }
            throw new SCAException(e);
        } finally {
            return dRet;
        }
    }

    /**Funcion encargada de transformar una fecha bajo la cadena yyyymm
     * @param dPeriod es la fecha al cual se le aplica el formato
     * @return regresa una cadena de fecha para el periodo bajo el formato yyyymm
     */
    private static String getPeriod(Date dPeriod) {
        return Constants.COMERCIAL_CALENDAR_FORMAT.format(dPeriod);
    }


    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    public static String printFactibilidad(String feaId, UserSession user, 
                                           Connection con) throws SQLException {

        long seq;
        String sTmp = "";

        sTmp = "USER_ID=" + user.getUserId() + "&p_FEA_ID=" + feaId;
        List lParam = new ArrayList();
        try {
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

            con.commit();
        } catch (SQLException e) {
            throw e;
        }

        return Long.toString(seq);
    }

    public static String printFactibilidadDocumento(String folId, 
                                                    UserSession user, 
                                                    Connection con) throws SQLException {

        long seq;
        String sTmp = "";

        sTmp = "USER_ID=" + user.getUserId() + "&FOLIO=" + folId;
        List lParam = new ArrayList();
        try {
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));

            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, 
                                           new ConnectorVO());

            con.commit();
        } catch (SQLException e) {
            throw e;
        }

        return Long.toString(seq);
    }

    private static final String GET_TAXES = 
        "SELECT CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3 " + 
        "FROM CAT_CONCEPT_PRICE WHERE CON_ID = ? AND RTE_ID = ? AND CCC_PERIOD = ? ";

    public static List getTaxes(long conId, long rteId, 
                                String periodo) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(conId));
        lParams.add(new Long(rteId));
        lParams.add(new String(periodo));
        List lTmp = 
            DataAccessObject.select(GET_TAXES, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }
    
/////////

 private static final String GET_INTERES_FACTIBILIDAD = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";

 public static String getInteresFactibilidad() throws SQLException {
     List lParams = new ArrayList();
     lParams.add(Constants.GENERAL_PARAMETER_INTERES_FACTIBILIDAD);
     List lTmp = 
         DataAccessObject.select(GET_INTERES_FACTIBILIDAD, lParams, null, new ConnectorVO());
     if (lTmp.size() != 0) {
         HashMap hmRow = (HashMap)lTmp.get(0);
         return (String)(hmRow).get("VALUE");
     } else
         return null;
 }

/////////

}
