package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.AccxConceptsDO;
import com.tecmty.db.bean.CatConceptPriceDO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.bean.ClientsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.FeasibilitiesHeaderDO;
import com.tecmty.db.bean.FeasibilitiesVO;
import com.tecmty.db.bean.FoliosDO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.NoDebtCertDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.RequestVO;
import com.tecmty.db.bean.ServiciosVO;
import com.tecmty.db.dao.AccxConceptsDAO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.struts.form.AdmonCuentasForm;
import com.tecmty.struts.form.AltaContratoForm;
import com.tecmty.struts.form.CancelarCuentaForm;
import com.tecmty.struts.form.CertNoAdeudoForm;
import com.tecmty.struts.form.FactibilidadForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.OtrosCargosForm;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class ServiciosMngr {
    private static Log log = LogFactory.getLog(ServiciosMngr.class);

    private static final String GET_CONCEPTO = 
        "SELECT CC.CON_ID,CCP.CON_ID,CCP.RTE_ID,CCP.RAN_ID,CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3, " + 
        "CC.CON_DESCRIPTION,CP.CCC_PERIOD,CCP.CCP_PRICE, CCP.CCP_TERM, " + 
        "CCP.CCP_FLAG_TERM, CCP.CCP_FLAG_DISCOUNT, CCP.CCP_FLAG_PRICE, CCP.CCP_FLAG_QUANTITY " + 
        "FROM CAT_CONCEPT_PRICE CCP " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID=CCP.CON_ID) " + 
        "INNER JOIN ACCOUNTS ACC ON (CCP.RTE_ID = ACC.RTE_ID) " + 
        "LEFT  JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "LEFT  JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "WHERE CCP.CON_ID = ? AND CCP.RAN_ID = ?  AND ACC.ACC_ID = ? AND CCP.CCC_PERIOD = CP.CCC_PERIOD AND CC.CON_STATUS=? ";

    /**Funcion encargada de obtener los datos correspondientes de un concepto para una cuenta
     * @param conId es el id del concepto
     * @param ranId es el rango (rango unico = 1)
     * @param accId es la cuenta a la cual se le va a realizar el cargo del concepto
     * @return regresa una lista con la información solicitada
     * @throws SQLException, si algún dato viene incorrecto, se manda una exepción
     */
    public static List getConcepto(long conId, long ranId, 
                                   long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(conId));
        lParams.add(new Long(ranId));
        lParams.add(new Long(accId));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(GET_CONCEPTO, lParams, null, new ConnectorVO());
        return lTmp;
    }

    private static final String GET_CONCEPTO_CLIENTE = 
        "SELECT CCP.CON_ID,CCP.RTE_ID,CCP.RAN_ID,CCP_PERCENT_TAX1,CCP_PERCENT_TAX2,CCP_PERCENT_TAX3,CC.CON_DESCRIPTION, " + 
        "CCP.CCP_FLAG_TERM, CCP.CCP_FLAG_DISCOUNT, CCP.CCP_FLAG_PRICE, CCP.CCP_FLAG_QUANTITY,CCP.CCP_PRICE, CCP.CCP_TERM " + 
        "FROM CAT_CONCEPT_PRICE CCP " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID=CCP.CON_ID) " + 
        "WHERE CCP.CON_ID = ? AND CCP.RAN_ID = ? AND CCP.RTE_ID = ? AND CCP.CCC_PERIOD = ? AND CC.CON_STATUS=? ";

    /**Función encargada de obtener los datos correspondientes de un concepto para un cliente
     * @param conId es el id del concepto
     * @param ranId es el rango (rango unico = 1)
     * @param rteId es la tarifa (persona fisica = folio sin iva, persona moral = folio con iva)
     * @param periodo es el periodo correspondiente
     * @return regresa una lista con la información solicitada
     * @throws SQLException si algún dato viene incorrecto, se manda una exepción
     */
    public static List getConceptoCliente(long conId, long ranId, long rteId, 
                                          String periodo) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(conId));
        lParams.add(new Long(ranId));
        lParams.add(new Long(rteId));
        lParams.add(new String(periodo));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            DataAccessObject.select(GET_CONCEPTO_CLIENTE, lParams, null, 
                                    new ConnectorVO());
        return lTmp;
    }

    private static final String GET_TARIFA_CLIENTE = 
        "SELECT A.RTE_ID,A.ACC_ID,CR.RTE_ID,CR.RTE_DESCRIPTION FROM ACCOUNTS A " + 
        "INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID) " + 
        "WHERE A.ACC_ID = ? ";


    public static String getTarifaCliente(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_TARIFA_CLIENTE, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("RTE_DESCRIPTION");
        } else
            return null;
    }

    private static final String GET_ULTIMO_PLAZO = 
        "select TO_CHAR(ADD_MONTHS(to_date(?,'YYYYMM'),?),'YYYYMM') ULTIMO_PLAZO from dual";

    public static String getUltimoPlazo(String periodo, 
                                        long plazos) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(periodo));
        lParams.add(new Long(plazos));
        List lTmp = 
            DataAccessObject.select(GET_ULTIMO_PLAZO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("ULTIMO_PLAZO");
        } else
            return null;
    }
    
    
    private static final String GET_MINIMO = 
        "select value \n" + 
        "from General_Parameters \n" + 
        "where name=?";

    public static double getMinAdeu(String localidad) throws SQLException {
            List lParams = new ArrayList();
            lParams.add(new String(Constants.DUE_MINIM_VALUE));
            List lTmp = 
                DataAccessObject.select(GET_MINIMO, lParams, null, new ConnectorVO(localidad));
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                return Double.parseDouble((hmRow).get("VALUE").toString());
            } else
                return 0;
            }
    

    /**Método para obtener la cuenta del cliente
     * Para el certificado de no adeudo
     * Se esta tomando en cuenta que el cliente tenga o no anomalias resientes
     * @autor Omar Torres               */
    private static final

    String GET_CUENTA =

        "SELECT CR.RTE_DESCRIPTION,C.CLN_LNAME_1, C.CLN_LNAME_2, C.CLN_NAME,(L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE))AS DIRECCION, A.ACC_ID, A.LOT_ID, A.CLN_ID FROM ACCOUNTS A " + 
        "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN CAT_RATES CR ON (A.RTE_ID = CR.RTE_ID) " +
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) ";

    /**Query encargado de tomar los campos necesarios de la cuenta para mostrarlos
     * @param voFilter Es el Objeto mediante el cual se realiza el filtrado
     * @param sOrder El orden que se le realiza a los campos
     * @return regresa una lista de los registros encontrados
     * @throws SQLException si la cuenta no es valida manda una exepcion
     */
    public static List getCuenta(ServiciosVO voFilter, 
                                 String sOrder) throws SQLException {
        List lRet = null;
        if (voFilter.getAccId() > 0) {
            HashMap hmFilter = do2hmFilterAccount(voFilter);
            lRet = DataAccessObject.select(GET_CUENTA, hmFilter, sOrder, null, new ConnectorVO());
        }
        return lRet;
    }

    /** Pone las clausulas "where" para la consulta de la cuenta
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado de la cuenta
     * @return regresa un HashMap con el filtrado requerido
     */
    private static HashMap do2hmFilterAccount(ServiciosVO voFilter) {
        HashMap hmRet = new HashMap();
        ServiciosVO doTmp = voFilter;
        if (doTmp.getAccId() > 0) {
            hmRet.put("ACC_ID", new Long(doTmp.getAccId()));
            hmRet.put("ACC_STATUS", new String(Constants.ACTIV));
        }
        return hmRet;
    }

    /**Función encargada de realizar el filtrado para la busqueda de la factibilidad
     * @param form para obtener la factibilidad de la forma
     * @return regresa un FeasibilitiesVO con el filtrado que se va a realizar
     */
    public static DataObject buildFilterForFindFactibilidad(FormBase form) {
        FactibilidadForm forma = (FactibilidadForm)form;
        FeasibilitiesVO doRow = new FeasibilitiesVO();
        String sTmp = null;
        if ((sTmp = forma.getFeaId()) != null && sTmp.length() != 0)
            doRow.setFeaId(Long.parseLong(sTmp));
        return doRow;
    }


    /** Función encargada de realizar el filtrado para la busqueda del cliente
     * @param form para obtener la cliente de la forma
     * @return regresa un ServiciosVO con el filtrado que se va a realizar
     */
    public static DataObject buildFilterForFindCliente(FormBase form) {
        ServiciosVO doRow = new ServiciosVO();
        if (form instanceof FactibilidadForm) {
            FactibilidadForm forma = (FactibilidadForm)form;
            String sTmp = null;
            if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
                doRow.setClnId(Long.parseLong(sTmp));
        }
        if (form instanceof OtrosCargosForm) {
            OtrosCargosForm forma = (OtrosCargosForm)form;
            String sTmp = null;
            if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
                doRow.setClnId(Long.parseLong(sTmp));
        }
        return doRow;
    }

    /** Función encargada de realizar el filtrado para la busqueda de la cuenta
     * @return regresa un ServiciosVO con el filtrado que se va a realizar
     */
    public static DataObject buildFilterForFindCuentaCNA(String cuenta) {
        ServiciosVO doRow = new ServiciosVO();
        doRow.setAccId(Long.parseLong(cuenta));
        //doRow.setReqType(Long.toString(Constants.REQ_TYPE_CNA));
        return doRow;
    }

    /** Funcion encargada de realizar el filtrado para la busqueda del CNA
     * unicamente por el estatus
     * @param estado es la varible mediante la cual se realiza el filtrado
     * @return regresa un ServiciosVO con el filtrado que se va a realizar
     */
    public static DataObject buildFilterForFindCuentaCNAUpdate(String estado) {
        ServiciosVO doRow = new ServiciosVO();
        doRow.setReqStatus(estado);
        return doRow;
    }


    /** Funcion encargada de realizar el filtrado para la busqueda de
     * administracion de cuentas
     * @param cuenta es la variable mediante la cual se realiza el filtrado
     * @return regresa un LotesVO con el filteado que se va a realizar
     */
    public static DataObject buildFilterForFindCuentaAdmonAcc(String cuenta) {
        LotesVO doRow = new LotesVO();
        doRow.setAccId(Long.parseLong(cuenta));
        return doRow;
    }


    /////
    private static final String GET_TIPO_EMPLEADO = 
        "SELECT EMP_TYPE FROM CAT_PAY_EMP CPE " + 
        "INNER JOIN CAT_USERS CU ON (CPE.PAYMENT_FREQ_ID = CU.PAYMENT_FREQ_ID) " + 
        "WHERE USER_ID = ? ";


    public static String getTipoEmpleado(String userId) throws SQLException {
        List lParams = new ArrayList();
        log.debug("userId " + userId);
        lParams.add(new String(userId));
        List lTmp = 
            DataAccessObject.select(GET_TIPO_EMPLEADO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("EMP_TYPE");
        } else
            return null;
    }


    /////

    /** Método que se encarga de mostrarnos los datos de la factibilidad
     * @autor Omar Torres               */
    private static final

    String FACTIBILIDAD_SERVICIOS_VO_SQL = 
        "SELECT FEA_ID,FOL_ID,FHD_DOWNPAYMENT,FHD_MONTHLY_PAYMENTS,FHD_MONTHLY_INTEREST,FHD_TOTAL_AMOUNT,FHD_INITIAL_DATE,FHD_FINAL_DATE " + 
        "FROM FEASIBILITIES_HEADER ";


    /**Query encargado de tomar los campos necesarios de factibilidad para mostrarlos
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @param sOrder el es orden que se llevan los registros
     * @return regresa una lista con los registros requeridos
     * @throws SQLException si la factibilidad no es correcta manda una exepcion
     */
    public static List getServiciosFactibilidadVO(FeasibilitiesHeaderDO voFilter, 
                                                  String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterFactibilidad(voFilter);
        lRet = 
DataAccessObject.select(FACTIBILIDAD_SERVICIOS_VO_SQL, hmFilter, sOrder, null, new ConnectorVO());

        return lRet;
    }

    private static final String CLIENTE_SERVICIOS_VO_SQL = 
        "SELECT cln_id, cln_name, cln_lname_1, cln_lname_2, cln_status, cln_fiscal_addr, cln_rfc, cln_curp, cln_tel, cln_tel_2, cln_tel_cel, cln_email" + 
        "  FROM clients ";

    /**Query encargado de tomar los campos necesarios del cliente para mostrarlos
     * @param voFilter Es el objeto con el cual se realiza el filtrado
     * @param sOrder es el orden que se le aplica a los registros
     * @return Regresa una lista con los elementos o datos requeridos
     * @throws SQLException si el cliente no es correcto manda una exepcion
     */
    public static List getServiciosClienteVO(ServiciosVO voFilter, 
                                             String sOrder) throws SQLException {
        List lRet = null;
        if (voFilter.getClnId() > 0) {
            HashMap hmFilter = do2hmFilterCliente(voFilter);
            lRet = 
DataAccessObject.select(CLIENTE_SERVICIOS_VO_SQL, hmFilter, sOrder, null, new ConnectorVO());
        }
        return lRet;
    }

    /** Pone las clausulas "where" para la consulta del cliente
     * @param voFilter Es el objeto mediante el cual se le realiza el filtrado
     * @return regresa un HashMap con el filtrado requerido
     */
    private static HashMap do2hmFilterCliente(ServiciosVO voFilter) {
        HashMap hmRet = new HashMap();
        ServiciosVO doTmp = voFilter;
        if (doTmp.getClnId() > 0)
            hmRet.put("CLN_ID", new Long(doTmp.getClnId()));
        return hmRet;
    }

    /** Pone las clausulas "where" para la consulta de la factibilidad
     * @param voFilter Es el objeto mediante el cual se le realiza el filtrado
     * @return regresa un HashMap con el filtrado requerido
     */
    private static

    HashMap do2hmFilterFactibilidad(FeasibilitiesHeaderDO voFilter) {
        HashMap hmRet = new HashMap();
        FeasibilitiesHeaderDO doTmp = voFilter;
        if (doTmp.getFeaId() > 0)
            hmRet.put("FEA_ID", new Long(doTmp.getFeaId()));
        return hmRet;
    }

    /**Método para obtener la cuenta del cliente
     * Para el certificado de no adeudo
     * Se esta tomando en cuenta que el cliente tenga o no anomalias resientes y adeudo
     * @autor Omar Torres               */
    private static final

    String CUENTA_SERVICIOS_VO_SQL = 
        "SELECT A.ACC_ID,  A.CLN_ID, " + "T.TOTAL_AMOUNT,T.TOTAL_AMOUNT_TAX, " + 
        "A.MET_ID, " + "A.RTE_ID " + "FROM ACCOUNTS A " + 
        "INNER JOIN TOTAL_DUE_ALL_SYSTEM1 T ON (A.ACC_ID = T.ACC_ID) ";


    /**Query encargado de tomar los campos necesarios de la cuenta para mostrarlos
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @param sOrder Es el orden que se le aplica a los registros
     * @return
     * @throws SQLException si la cuenta no es correcta manda una exepcion
     */
    public static List getServiciosCuentaVO(ServiciosVO voFilter, 
                                            String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        lRet = 
DataAccessObject.select(CUENTA_SERVICIOS_VO_SQL, hmFilter, sOrder, null, new ConnectorVO());

        return lRet;
    }
    
    private static final  String CUENTA_SERVICIOS = 
        "SELECT A.ACC_ID,T.TOTAL_AMOUNT1_LAST_PERIOD,T.TOTAL_AMOUNT1_TAX_LAST_PERIOD, A.PIPE_STATUS,  " + 
        "A.MET_ID, " + "A.RTE_ID " + "FROM ACCOUNTS A " + 
        "INNER JOIN TOTAL_DUE T ON (A.ACC_ID = T.ACC_ID) ";

    
    public static List getServiciosCuenta(PaysVO voFilter, 
                                            String sOrder, Connection conn, String localidad) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterCuentaPagos(voFilter);
        lRet = 
    DataAccessObject.select(CUENTA_SERVICIOS, hmFilter, sOrder, conn, new ConnectorVO(localidad));

        return lRet;
    }


    private static final

    String CUENTA_SERVICIOS_VO_SQL_CNA =
        /*"SELECT A.ACC_ID,L.ANM_ID,C.ANM_DESCRIPTION,A.CLN_ID,A.MET_ID,A.RTE_ID, " +
			  "I.INS_ID,R.REQ_STATUS,R.REQ_ID,R.FOL_ID,R.CREATED_DATETIME,R.LAST_UPDATE_DATETIME, " +
			  "T.TOTAL_AMOUNT,T.TOTAL_AMOUNT_TAX " +
			  "FROM      ACCOUNTS     A   LEFT JOIN REQUESTS     R ON (A.ACC_ID = R.ACC_ID) " +
			  "LEFT JOIN INSPECTIONS  I ON (R.INS_ID = I.INS_ID) " +
			  "LEFT JOIN TOTAL_DUE_ALL_SYSTEM1    T ON (A.ACC_ID = T.ACC_ID) " +
			  "LEFT JOIN LAST_LECTURE L ON (A.ACC_ID = L.ACC_ID) " +
			  "LEFT JOIN CAT_ANOMALIES C ON (C.ANM_ID = L.ANM_ID) ";*/
        "SELECT A.ACC_ID,L.ANM_ID,C.ANM_DESCRIPTION,A.CLN_ID,A.MET_ID,A.RTE_ID,  " + 
        "I.INS_ID,R.REQ_STATUS,R.REQ_ID,R.FOL_ID,R.CREATED_DATETIME,R.LAST_UPDATE_DATETIME,  " + 
        "(SELECT T.TOTAL_AMOUNT FROM TOTAL_DUE_ALL_SYSTEM1 T WHERE A.ACC_ID = T.ACC_ID) TOTAL_AMOUNT, " + 
        "(SELECT T.TOTAL_AMOUNT_TAX FROM TOTAL_DUE_ALL_SYSTEM1 T WHERE A.ACC_ID = T.ACC_ID) TOTAL_AMOUNT_TAX " + 
        "FROM      ACCOUNTS     A    " + 
        "LEFT JOIN REQUESTS     R ON (A.ACC_ID = R.ACC_ID)  " + 
        "LEFT JOIN INSPECTIONS  I ON (R.INS_ID = I.INS_ID)  " + 
        "LEFT JOIN LAST_LECTURE L ON (A.ACC_ID = L.ACC_ID)  " + 
        "LEFT JOIN CAT_ANOMALIES C ON (C.ANM_ID = L.ANM_ID) ";


    ////
    private static final

    String CUENTA_SERVICIOS_VO_SQL_CNA_2 = 
        "SELECT A.ACC_ID,L.ANM_ID,C.ANM_DESCRIPTION,A.CLN_ID,A.MET_ID,A.RTE_ID,  " + 
        "I.INS_ID,R.REQ_STATUS,R.REQ_ID,R.FOL_ID,R.CREATED_DATETIME,R.LAST_UPDATE_DATETIME,  " + 
        "(SELECT T.TOTAL_AMOUNT FROM TOTAL_DUE_ALL_SYSTEM1 T WHERE A.ACC_ID = T.ACC_ID) TOTAL_AMOUNT, " + 
        "(SELECT T.TOTAL_AMOUNT_TAX FROM TOTAL_DUE_ALL_SYSTEM1 T WHERE A.ACC_ID = T.ACC_ID) TOTAL_AMOUNT_TAX " + 
        "FROM      ACCOUNTS     A    " + 
        "LEFT JOIN REQUESTS     R ON (A.ACC_ID = R.ACC_ID AND R.REQ_TYPE = " + 
        Constants.REQ_TYPE_CNA + ") " + 
        "LEFT JOIN INSPECTIONS  I ON (R.INS_ID = I.INS_ID)  " + 
        "LEFT JOIN LAST_LECTURE L ON (A.ACC_ID = L.ACC_ID)  " + 
        "LEFT JOIN CAT_ANOMALIES C ON (C.ANM_ID = L.ANM_ID) ";


    ////


    /**Query encargado de tomar los campos necesarios de la cuenta para mostrarlos
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @param sOrder Es el orden que se le aplica a los registros
     * @return
     * @throws SQLException si la cuenta no es correcta manda una exepcion
     */
    public static List getServiciosCuentaVOCNA(ServiciosVO voFilter, 
                                               String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        String sSQL = ""; //CUENTA_SERVICIOS_VO_SQL_CNA;
        if (hmFilter.get("A.ACC_ID") == null) {
            sSQL = CUENTA_SERVICIOS_VO_SQL_CNA;
            if (hmFilter.size() == 
                0) //BUSCAMOS SIN NINGUN FILTRO EN LA PANTALLA
                sSQL += " WHERE";
            else {
                if (hmFilter.get("R.REQ_ID") != null && 
                    hmFilter.get("R.REQ_STATUS") == null) {
                    sSQL += 
                            " WHERE R.REQ_ID = " + hmFilter.get("R.REQ_ID").toString() + 
                            " AND ";
                } else {
                    if (hmFilter.get("R.REQ_ID") != null && 
                        hmFilter.get("R.REQ_STATUS") != null) {
                        sSQL += 
                                " WHERE R.REQ_ID = " + hmFilter.get("R.REQ_ID").toString() + 
                                "AND R.REQ_STATUS = " + "\'" + 
                                hmFilter.get("R.REQ_STATUS").toString() + 
                                "\'" + " AND ";
                    } else {
                        if (hmFilter.get("R.REQ_ID") == null && 
                            hmFilter.get("R.REQ_STATUS") != null) {

                            sSQL += 
                                    " WHERE R.REQ_STATUS = " + "\'" + hmFilter.get("R.REQ_STATUS").toString() + 
                                    "\'" + " AND ";
                        }
                    }
                }

                //sSQL += " AND";
                // sSQL += " ACC_ID IN (SELECT ACC_ID FROM REQUESTS WHERE R.REQ_TYPE = " + Constants.REQ_TYPE_CNA + ") ";
            }
            sSQL += " REQ_TYPE = " + Constants.REQ_TYPE_CNA + " ";
            lRet = 
DataAccessObject.select(sSQL, null, sOrder, null, HistoriasAutomaticasMngr.getMaxNumRegs(), 
       new ConnectorVO());
        } else {
            sSQL = CUENTA_SERVICIOS_VO_SQL_CNA_2;
            if (hmFilter.size() == 0)
                sSQL += " WHERE";
            else
                sSQL += " AND";
            sSQL += " REQ_TYPE = " + Constants.REQ_TYPE_CNA + "  ";
            lRet = 
DataAccessObject.select(sSQL, hmFilter, sOrder, null, HistoriasAutomaticasMngr.getMaxNumRegs(), 
       new ConnectorVO());
        }


        return lRet;
    }

    ///////

    private static final

    String CLIENTE_SERVICIOS_VO_SQL_CNA = 
        "SELECT C.CLN_ID,   " + "R.REQ_STATUS,R.REQ_ID,R.FOL_ID,R.CREATED_DATETIME,R.LAST_UPDATE_DATETIME " + 
        "FROM      CLIENTS      C " + 
        "LEFT JOIN REQUESTS     R ON (C.CLN_ID = R.CLN_ID) ";


    private static final

    String CLIENTE_SERVICIOS_VO_SQL_CNA_2 = 
        "SELECT C.CLN_ID,   " + "R.REQ_STATUS,R.REQ_ID,R.FOL_ID,R.CREATED_DATETIME,R.LAST_UPDATE_DATETIME " + 
        "FROM      CLIENTS      C " + 
        "LEFT JOIN REQUESTS     R ON (C.CLN_ID = R.CLN_ID AND R.REQ_TYPE = " + 
        Constants.REQ_TYPE_CNA + ") ";

    public static List getServiciosClienteVOCNA(ServiciosVO voFilter, 
                                                String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterClienteCNA(voFilter);
        String sSQL = "";
        if (hmFilter.get("C.CLN_ID") == null) {
            sSQL = CLIENTE_SERVICIOS_VO_SQL_CNA;
            if (hmFilter.size() == 0)
                sSQL += " WHERE";
            else
                sSQL += " AND";
            // sSQL += " ACC_ID IN (SELECT ACC_ID FROM REQUESTS WHERE R.REQ_TYPE = " + Constants.REQ_TYPE_CNA + ") ";
            sSQL += 
                    " REQ_TYPE = " + Constants.REQ_TYPE_CNA + " AND R.ACC_ID IS NULL ";
        } else {
            sSQL = CLIENTE_SERVICIOS_VO_SQL_CNA_2;
            if (hmFilter.size() == 0)
                sSQL += " WHERE";
            else
                sSQL += " AND";
            // sSQL += " ACC_ID IN (SELECT ACC_ID FROM REQUESTS WHERE R.REQ_TYPE = " + Constants.REQ_TYPE_CNA + ") ";
            sSQL += 
                    " REQ_TYPE = " + Constants.REQ_TYPE_CNA + " AND R.ACC_ID IS NULL ";
        }
        lRet = 
DataAccessObject.select(sSQL, hmFilter, sOrder, null, HistoriasAutomaticasMngr.getMaxNumRegs(), 
       new ConnectorVO());

        return lRet;
    }


    //////

    /** Pone las clausulas "where" para la consulta de la cuenta
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @return Regresa un HashMap con el filtrado requerido
     */
    private static HashMap do2hmFilterCuenta(ServiciosVO voFilter) {
        HashMap hmRet = new HashMap();
        ServiciosVO doTmp = voFilter;
        if (doTmp.getAccId() > 0) {
            hmRet.put("A.ACC_ID", new Long(doTmp.getAccId()));
            hmRet.put("A.ACC_STATUS", new String(Constants.ACTIV));
        }
        if (doTmp.getReqId() > 0)
            hmRet.put("R.REQ_ID", new Long(doTmp.getReqId()));
        if (doTmp.getReqStatus() != null)
            hmRet.put("R.REQ_STATUS", new String(doTmp.getReqStatus()));
        /*if (doTmp.getReqType() != null)
			hmRet.put("R.REQ_TYPE",new String(doTmp.getReqType()));*/
        return hmRet;
    }
    ////
     private static HashMap do2hmFilterCuentaPagos(PaysVO voFilter) {
         HashMap hmRet = new HashMap();
         PaysVO doTmp = voFilter;
         if (doTmp.getAccId() > 0) {
             hmRet.put("A.ACC_ID", new Long(doTmp.getAccId()));
             hmRet.put("A.ACC_STATUS", new String(Constants.ACTIV));
         }
         
         return hmRet;
     }

    private static HashMap do2hmFilterClienteCNA(ServiciosVO voFilter) {
        HashMap hmRet = new HashMap();
        ServiciosVO doTmp = voFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("C.CLN_ID", new Long(doTmp.getAccId()));
        if (doTmp.getReqId() > 0)
            hmRet.put("R.REQ_ID", new Long(doTmp.getReqId()));
        if (doTmp.getReqStatus() != null)
            hmRet.put("R.REQ_STATUS", new String(doTmp.getReqStatus()));
        /*if (doTmp.getReqType() != null)
		 hmRet.put("R.REQ_TYPE",new String(doTmp.getReqType()));*/
        return hmRet;
    }

    ////

    private static final String CUENTA_SERVICIOS_VO_SQL_UPDATE =

        /*"SELECT A.ACC_ID,L.ANM_ID,C.ANM_DESCRIPTION,A.CLN_ID,T.CURRENT_DUE_PERIOD,T.TOTAL_AMOUNT1_CURR_PERIOD,  "+
   "T.TOTAL_AMOUNT1_TAX_CURR_PERIOD,T.TOTAL_AMOUNT2_CURR_PERIOD,T.TOTAL_AMOUNT2_TAX_CURR_PERIOD,A.MET_ID,A.RTE_ID, "+
   "T.TOTAL_AMOUNT1_LAST_PERIOD,I.INS_ID,R.REQ_STATUS,R.REQ_ID,R.FOL_ID,R.CREATED_DATETIME,R.LAST_UPDATE_DATETIME  "+
   "FROM      ACCOUNTS     A "+
   "LEFT JOIN REQUESTS     R ON (A.ACC_ID = R.ACC_ID) "+
   "LEFT JOIN INSPECTIONS  I ON (R.INS_ID = I.INS_ID) "+
   "LEFT JOIN TOTAL_DUE    T ON (A.ACC_ID = T.ACC_ID) "+
   "LEFT JOIN LAST_LECTURE L ON (A.ACC_ID = L.ACC_ID) "+
   "LEFT JOIN CAT_ANOMALIES C ON (C.ANM_ID = L.ANM_ID) ";*/
        "SELECT A.ACC_ID,L.ANM_ID,C.ANM_DESCRIPTION,A.CLN_ID,A.MET_ID,A.RTE_ID, " + 
        "I.INS_ID,R.REQ_STATUS,R.REQ_ID,R.FOL_ID,R.CREATED_DATETIME,R.LAST_UPDATE_DATETIME, " + 
        "T.TOTAL_AMOUNT,T.TOTAL_AMOUNT_TAX " + 
        "FROM      ACCOUNTS     A   LEFT JOIN REQUESTS     R ON (A.ACC_ID = R.ACC_ID) " + 
        "LEFT JOIN INSPECTIONS  I ON (R.INS_ID = I.INS_ID) " + 
        "LEFT JOIN TOTAL_DUE_ALL_SYSTEM1    T ON (A.ACC_ID = T.ACC_ID) " + 
        "LEFT JOIN LAST_LECTURE L ON (A.ACC_ID = L.ACC_ID) " + 
        "LEFT JOIN CAT_ANOMALIES C ON (C.ANM_ID = L.ANM_ID) ";

    /**Query encargado de tomar los campos necesarios de la cuenta para mostrarlos
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @param sOrder Es el orden que se le aplica a los registros
     * @return
     * @throws SQLException si la cuenta no es correcta manda una exepcion
     */
    public static List getServiciosCuentaVOUpdate(ServiciosVO voFilter, 
                                                  String sOrder) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.REQ_TYPE_CNA));
        lParams.add(voFilter.getReqStatus());
        String sSQL = 
            /*+ " WHERE ACC_ID IN (SELECT ACC_ID FROM REQUESTS WHERE R.REQ_TYPE = ? ) "*/
            /*"AND REQ_STATUS IN (?) ORDER BY "  sOrder;*/CUENTA_SERVICIOS_VO_SQL_CNA + 
            " WHERE R.REQ_TYPE = ? AND REQ_STATUS IN (?) ORDER BY " + sOrder;
        lRet = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        return lRet;
    }

    public static List getServiciosClienteVOUpdate(ServiciosVO voFilter, 
                                                   String sOrder) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.REQ_TYPE_CNA));
        lParams.add(voFilter.getReqStatus());
        String sSQL = 
            /*+ " WHERE ACC_ID IN (SELECT ACC_ID FROM REQUESTS WHERE R.REQ_TYPE = ? ) "*/
            /*"AND REQ_STATUS IN (?) ORDER BY "  sOrder;*/CLIENTE_SERVICIOS_VO_SQL_CNA + 
            " WHERE R.REQ_TYPE = ? AND REQ_STATUS IN (?) ORDER BY " + sOrder;
        lRet = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        return lRet;
    }


    /** Pone las clausulas "where" para la consulta de la cuenta
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @return Regresa un HashMap con el filtrado requerido
     */
    private static HashMap do2hmFilterCuentaUpdate(ServiciosVO voFilter) {
        HashMap hmRet = new HashMap();
        ServiciosVO doTmp = voFilter;
        if (doTmp.getReqStatus() != null)
            hmRet.put("REQ_STATUS", new String(doTmp.getReqStatus()));
        return hmRet;
    }


    /**Método para obtener la secuencia de la factibilidad
     * @autor Omar Torres               */
    private static final

    String GET_FEAID = "SELECT SEQ_FEASIBILITIES.NEXTVAL VAL FROM DUAL";

    /**Función encargada de obtener la siguiente secuencia de la factibilidad
     * @return regresa la siguiente secuencia de la factibilidad
     * @throws SQLException si la factibilidad no es correcta manda una exepcion
     */
    public static long getfeaId() throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_FEAID, null, 
                                          new ConnectorVO()).get(0)).get("VAL"))).longValue();
    }

    /**Función encargada de insertar un registro en la tabla de Feasibilities
     * @param voFilter es el objeto mediante el cual se realiza la comparacion si es mayor que 0
     * se inserta en la tabla de Feasibilities si no, no.
     * @return
     * @throws com.tecmty.SCAException si alguno de los valores obtenidos no es correcto manda una exepcion
     */
    public static FeasibilitiesHeaderDO getFeasibilitiesRows(FeasibilitiesHeaderDO voFilter) throws SCAException {

        FeasibilitiesHeaderDO doTmp = voFilter;
        if (doTmp != null) {
            FeasibilitiesHeaderDO doRow = new FeasibilitiesHeaderDO();


            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setLastUpdateDateTime(dNow);
            doRow.setCreatedDateTime(dNow);
            doRow.setCreatedUser(doTmp.getCreatedUser());
            doRow.setLastUpdateUser(doTmp.getLastUpdateUser());
            if (doTmp.getFeaId() > 0)
                doRow.setFeaId(doTmp.getFeaId());
            if (doTmp.getClnId() > 0)
                doRow.setClnId(doTmp.getClnId());
            if (doTmp.getBldId() > 0)
                doRow.setBldId(doTmp.getBldId());
            if (doTmp.getNbhdId() > 0)
                doRow.setNbhdId(doTmp.getNbhdId());
            if (doTmp.getFolId() > 0)
                doRow.setFolId(doTmp.getFolId());
            if (doTmp.getFeaTotalAmount() != 0)
                doRow.setFeaTotalAmount(doTmp.getFeaTotalAmount());
            if (doTmp.getMonthlyPayments() != 0)
                doRow.setMonthlyPayments(doTmp.getMonthlyPayments());
            if (doTmp.getDownPayment() != 0)
                doRow.setDownPayment(doTmp.getDownPayment());
            if (doTmp.getFinalDate() != null)
                doRow.setFinalDate(doTmp.getFinalDate());
            if (doTmp.getInitalDate() != null)
                doRow.setInitialDate(doTmp.getInitalDate());
            if (doTmp.getWorkType() > 0)
                doRow.setWorkType(doTmp.getWorkType());
            if (doTmp.getFhdWorkLocation() != null)
                doRow.setFhdWorkLocation(doTmp.getFhdWorkLocation());
            if (doTmp.getFhdWorkDescription() != null)
                doRow.setFhdWorkDescription(doTmp.getFhdWorkDescription());
            if (doTmp.getFhdGroundSurface() > 0)
                doRow.setFhdGroundSurface(doTmp.getFhdGroundSurface());
            if (doTmp.getFhdMetersConstruction() > 0)
                doRow.setFhdMetersConstruction(doTmp.getFhdMetersConstruction());
            if (doTmp.getFhdLotsTotal() > 0)
                doRow.setFhdLotsTotal(doTmp.getFhdLotsTotal());
            if (doTmp.getFhdHousingTotal() > 0)
                doRow.setFhdHousingTotal(doTmp.getFhdHousingTotal());
            if (doTmp.getFhdPaymentTerms() != null)
                doRow.setFhdPaymentTerms(doTmp.getFhdPaymentTerms());
            if (doTmp.getFhdLotsIncludedFeasibility() != null)
                doRow.setFhdLotsIncludedFeasibility(doTmp.getFhdLotsIncludedFeasibility());
            if (doTmp.getFhdBlock() != null)
                doRow.setFhdBlock(doTmp.getFhdBlock());
            if (doTmp.getfhdInterest() >= 0 && doTmp.getfhdInterest()<=100)
                doRow.setfhdInterest(doTmp.getfhdInterest());
            return doRow;
        } else
            return null;
    }


    /**Función encargada de insertar un registro en la tabla de Folios
     * @param voFilter es el objeto mediante el cual se realiza la comparacion si es mayor que 0
     * se inserta en la tabla de Folios si no, no.
     * @return
     * @throws com.tecmty.SCAException si alguno de los valores obtenidos no es correcto manda una exepcion
     */
    public static FoliosDO getFolioRows(FoliosDO voFilter) throws SCAException {

        FoliosDO doTmp = voFilter;
        if (doTmp != null) {
            FoliosDO doRow = new FoliosDO();

            if (doTmp.getFolId() > 0)
                doRow.setFolId(doTmp.getFolId());
            if (doTmp.getClnId() > 0)
                doRow.setClnId(doTmp.getClnId());
            doRow.setReqType(doTmp.getReqType());

            return doRow;

        } else
            return null;
    }

    /**Función encargada de construir una fila para insertar en la tabla de Folios
     * @param voFilter Es el objeto que tiene el filtrado que se va a realizar
     * @return
     * @throws com.tecmty.SCAException si un folio o cliente viene incorrecto manda una exepcion
     */
    public static FoliosDO buildRowForInsertFolio(RequestDO voFilter) throws SCAException {
        RequestDO doTmp = voFilter;
        FoliosDO doRow = new FoliosDO();

        String sTmp = null;
        if ((sTmp = Long.toString(doTmp.getFolId())) != null && 
            sTmp.length() != 0) {
            doRow.setFolId(Long.parseLong(sTmp));
            if ((sTmp = Long.toString(doTmp.getClnId())) != null && 
                sTmp.length() != 0)
                doRow.setClnId(Long.parseLong(sTmp));
            if ((sTmp = doTmp.getReqType()) != null && sTmp.length() != 0)
                doRow.setReqType(sTmp);
            ;

            return doRow;
        } else
            return null;
    }

    /**Funcion encargada de construir un registro para insertarse en la tabla de folios
     * @param cuenta se utiliza para obtener el cliente de esa cuenta
     * @return regresa un FoliosDO con el registro construido
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exception
     */
    public static FoliosDO buildRowForInsertFolioCNA(String cuenta, 
                                                     String tipoOpcion) throws SCAException {
        FoliosDO doRow = new FoliosDO();
        try {
            doRow.setFolId(FoliosDAO.getFolioID());
            if ("cuenta".equals(tipoOpcion))
                doRow.setClnId(getClienteCuenta(Long.parseLong(cuenta)));
            else
                doRow.setClnId(Long.parseLong(cuenta));
            doRow.setReqType(Long.toString(Constants.REQ_TYPE_CNA));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRow;
    }

    /**Funcion encargada de construir un registro para insertarse en la tabla de requests
     * @param voFilter es el objeto que contiene los datos del folio
     * @param voFilterIns es el objeto que contiene los datos de la inspeccion
     * @param user es el objeto que contiene el usuario de la sesion
     * @param cuenta sirve para obtener el cliente que le pertenece a la cuenta
     * @param anom sirve para verficar si hay o no anomalia
     * @return regresa un RequestDO con el registro construido
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    public static RequestDO buildRowForInsertCNA(FoliosDO voFilter, 
                                                 InspectionsDO voFilterIns, 
                                                 UserSession user, 
                                                 String cuenta, long anom, 
                                                 String tipoOpcion) throws SCAException {

        FoliosDO doTmp = voFilter;
        InspectionsDO insTmp = voFilterIns;
        RequestDO doRow = new RequestDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        try {
            doRow.setFolId(doTmp.getFolId());
            doRow.setReqType(doTmp.getReqType());
            if ("cuenta".equals(tipoOpcion)) {
                doRow.setAccId(Long.parseLong(cuenta));
                if (anom == 0)
                    doRow.setReqStatus(Constants.PORPAGAR);
                else {
                    doRow.setReqStatus(Constants.EN_INSPECCION);
                    doRow.setInsId(insTmp.getInsId());
                }
                doRow.setClnId(getClienteCuenta(Long.parseLong(cuenta)));
            } else {
                doRow.setClnId(Long.parseLong(cuenta));
                doRow.setReqStatus(Constants.PORPAGAR);
            }
            doRow.setCreatedDateTime(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setCreatedUser(user.getUserId());
            doRow.setLastUpdateUser(user.getUserId());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRow;
    }

    /**Funcion encargada de contruir un registro para insertarse en la tabla de movements
     * @param voFilter es el objeto que contiene los datos del folio
     * @param user es el objeto que contiene los datos del usuario
     * @param cuenta es el dato que se utilizara para conocer el cliente que pertenece a la cuenta
     * @return regresa un MovementsDO con el registro construido para insertarse
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepcion
     */
    public static MovementsDO buildRowForInsertMovementCNA(FoliosDO voFilter, 
                                                           UserSession user, 
                                                           String cuenta, 
                                                           String tipoOpcion) throws SCAException {

        FoliosDO doTmp = voFilter;
        MovementsDO doRow = new MovementsDO();
        List lTmp = null;
        List lRet = new ArrayList();
        try {
            if ("cuenta".equals(tipoOpcion)) {
                lTmp = 
ServiciosMngr.getConcepto(Constants.CON_ID_CNA, MovementsDAO.getRanId(Constants.UNICO), 
                          Long.parseLong(cuenta));
            } else {
                Date dPeriod = new Date();
                long rteId = 0;
                String tipoCliente = 
                    ServiciosMngr.getTipoCliente(Long.parseLong(cuenta));
                if (tipoCliente.equals(Constants.FISICA))
                    rteId = Constants.FOLIO_SIN_IVA;
                else
                    rteId = Constants.FOLIO_CON_IVA;
                lTmp = 
ServiciosMngr.getConceptoCliente(Constants.CON_ID_CNA, MovementsDAO.getRanId(Constants.UNICO), 
                                 rteId, 
                                 Constants.COMERCIAL_CALENDAR_FORMAT.format(dPeriod));

            }
            if (lTmp != null && lTmp.size() > 0) {
                for (Iterator i = lTmp.iterator(); i.hasNext(); )
                    lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
            }
            ServiciosVO doServ = new ServiciosVO();
            double precio = 0;
            double percentTax1 = 0;
            double percentTax2 = 0;
            double percentTax3 = 0;

            if (lRet != null && lRet.size() > 0) {
                doServ = (ServiciosVO)lRet.get(0);
                precio = doServ.getPrice();
                percentTax1 = doServ.getPercentTax1();
                percentTax2 = doServ.getPercentTax2();
                percentTax3 = doServ.getPercentTax3();

                Date dNow = new Timestamp(System.currentTimeMillis());
                String movDate = Constants.DATE_FORMAT.format(dNow);
                String fechaSiguiente = 
                    MovementsDAO.getFechaSiguiente(movDate, 0);
                String periodo = 
                    Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow);
                Date dTmp = Constants.DATE_FORMAT.parse(fechaSiguiente);
                doRow.setFolId(doTmp.getFolId());
                doRow.setConId(Constants.CON_ID_CNA);
                doRow.setMovDate(dTmp);
                ///////////////
                /*if("cuenta".equals(tipoOpcion)){
					String primerPeriodo = MovementsDAO.getPrimerPeriodoOtrosCargos(Long.parseLong(cuenta));
				     doRow.setMovApplyPeriod(primerPeriodo);
				 }
				 else{
				     String periodoSiguiente = MovementsDAO.getPeriodoSiguiente(periodo, 0);
				     doRow.setMovApplyPeriod(periodoSiguiente);
				 }*/
                ///////////////
                String periodoSiguiente = 
                    MovementsDAO.getPeriodoSiguiente(periodo, 0);
                doRow.setMovApplyPeriod(periodoSiguiente);

                doRow.setMovQuantity(1);
                doRow.setMovPrice(precio);
                doRow.setMovSubtotal(precio);
                double amountTax1 = (doRow.getMovSubtotal());
                double divisoramountTax1 = percentTax1;
                divisoramountTax1 = divisoramountTax1 / 100;
                amountTax1 = amountTax1 * divisoramountTax1;

                double amountTax2 = (doRow.getMovSubtotal());
                double divisoramountTax2 = percentTax2;
                divisoramountTax2 = divisoramountTax2 / 100;
                amountTax2 = amountTax2 * divisoramountTax2;

                double amountTax3 = (doRow.getMovSubtotal());
                double divisoramountTax3 = percentTax3;
                divisoramountTax3 = divisoramountTax3 / 100;
                amountTax3 = amountTax3 * divisoramountTax3;

                doRow.setMovPercentTax1(percentTax1);
                doRow.setMovPercentTax2(percentTax2);
                doRow.setMovPercentTax3(percentTax3);
                doRow.setMovAmountTax1(amountTax1);
                doRow.setMovAmountTax2(amountTax2);
                doRow.setMovAmountTax3(amountTax3);
                doRow.setMovAmountPaid(0);
                doRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
                doRow.setMovAmountDiscount(0);
                doRow.setMovTotal(doRow.getMovSubtotal() + 
                                  (amountTax1 + amountTax2 + amountTax3));
                doRow.setCreatedDateTime(dNow);
                doRow.setLastUpdateDateTime(dNow);
                doRow.setCreatedUser(user.getUserId());
                doRow.setLastUpdateUser(user.getUserId());
            }else{
                return null;
            }

        } catch (SQLException e) {
            throw new SCAException(e);
        } catch (ParseException e) {
            throw new SCAException(e);
        }
        return doRow;
    }

    /**Funcion encargada de construir un registro para insertarse en la tabla de inspections
     * @param voFilter es el objeto que contiene los datos del folio
     * @param user es el objeto que contiene los datos del usuario
     * @return regresa un InspectionsDO con los datos construidos para insertarse
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una exception
     */
    public static InspectionsDO buildRowForInsertInspectionsCNA(FoliosDO voFilter, 
                                                                UserSession user, 
                                                                long anomalia) throws SCAException {

        FoliosDO doTmp = voFilter;
        InspectionsDO doRow = new InspectionsDO();
        try {
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setInsId(MovementsDAO.getInspectionID());
            doRow.setFolId(doTmp.getFolId());
            doRow.setStatus(Constants.POR_INSPECCIONAR);
            doRow.setOriginDep(user.getDepartment());
            doRow.setAnomaly(anomalia);
            doRow.setApplicant(user.getUserId());
            doRow.setInsertDate(dNow);
            doRow.setCreatedDatetime(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setCreatedUser(user.getUserId());
            doRow.setLastUpdateUser(user.getUserId());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRow;
    }

    private static final String GET_CLIENTE_CUENTA = 
        "SELECT C.CLN_ID FROM ACCOUNTS A INNER JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID) WHERE ACC_ID = ? ";

    public static long getClienteCuenta(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_CLIENTE_CUENTA, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CLN_ID")).longValue();
        } else
            return 0;
    }

    /**Funcion encargada de construir una fila para despues ser insertada en la tabla de folios
     * @param voFilter Es el objeto que tiene el filtrado que se va a realizar
     * @return Regresa un objeto del tipo FoliosDO 
     * @throws com.tecmty.SCAException si el folio o la cuenta vienen incorrectos manda una exepcion
     */
    public static FoliosDO buildRowForInsertFolio(FeasibilitiesHeaderDO voFilter, String user, Date dNow) throws SCAException {
        FeasibilitiesHeaderDO doTmp = voFilter;
        FoliosDO doRow = new FoliosDO();

        String sTmp = null;
        if ((sTmp = Long.toString(doTmp.getFolId())) != null && 
            sTmp.length() != 0) {
            doRow.setFolId(Long.parseLong(sTmp));
            if ((sTmp = Long.toString(doTmp.getClnId())) != null && 
                sTmp.length() != 0)
                doRow.setClnId(Long.parseLong(sTmp));
            doRow.setReqType(Long.toString(Constants.FOL_TYPE_FACTIBILIDADES));
            return doRow;
        } else
            return null;
    }


    /**Función encargada de insertar un registro en la tabla de NO_DEBT_CERT
     * @param voFilter Es el objeto que tiene el filtrado que se va a realizar
     * @return regre un objeto del tipo NoDebCertDO
     * @throws com.tecmty.SCAException si algun campo de la forma viene incorrecto, manda una exepcion
     */
    public static NoDebtCertDO getNDCRows(NoDebtCertDO voFilter) throws SCAException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        NoDebtCertDO doTmp = voFilter;
        if (doTmp != null) {
            NoDebtCertDO doRow = new NoDebtCertDO();

            if (doTmp.getNdcId() > 0)
                doRow.setNdcId(doTmp.getNdcId());
            if (doTmp.getAccId() > 0)
                doRow.setAccId(doTmp.getAccId());
            if (doTmp.getNdcStatus() != null)
                doRow.setNdcStatus(doTmp.getNdcStatus());
            doRow.setCreatedDatetime(dNow);
            doRow.setCreatedUser(doTmp.getCreatedUser());
            doRow.setLastUpdateDateTime(dNow);
            doRow.setLastUpdateUser(doTmp.getLastUpdateUser());
            return doRow;
        } else
            return null;
    }


    /**Función encargada de realizar el filtrado para la busqueda del certificado de no adeudo
     * @param form necesaria para tomar los datos s filtrar
     * @return regresa un objeto del tipo NoDebtCertVO
     */
    public static DataObject buildFilterForFindCNA(FormBase form) {
        CertNoAdeudoForm forma = (CertNoAdeudoForm)form;
        RequestVO doRow = new RequestVO();
        String sTmp = null;
        if ((sTmp = forma.getCnaId()) != null && sTmp.length() != 0)
            doRow.setReqId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCnaStatus()) != null && sTmp.length() != 1)
            doRow.setReqStatus(sTmp);
        return doRow;
    }

    private static final String CERTIFICADO_NO_ADEUDO_VO_SQL = 
        "SELECT C.CLN_NAME,C.CLN_LNAME_1,C.CLN_LNAME_2,NDC.NDC_ID,NDC.ACC_ID,NDC.NDC_STATUS,(L.LOT_STREET ||" + 
        "DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE)) AS DIRECCION from NO_DEBT_CERT NDC " + 
        "INNER JOIN ACCOUNTS A ON (NDC.ACC_ID = A.ACC_ID) " + 
        "INNER JOIN LOTS L ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " +
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) ";

    /**Query encargado de tomar los campos necesarios del certificado de no adeudo para mostrarlos
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @param sOrder Es el orden que se les da a los registros
     * @return
     * @throws SQLException si algun campo requerido viene incorrecto manda una exepcion
     */
    public static List getCNA(NoDebtCertDO voFilter, 
                              String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterCNA(voFilter);
        lRet = 
DataAccessObject.select(CERTIFICADO_NO_ADEUDO_VO_SQL, hmFilter, sOrder, null, new ConnectorVO());

        return lRet;
    }

    /**Pone las clausulas "where" para la consulta del certificado de no adeudo
     * @param voFilter es el filtrado que se va a realizar
     * @return regresa un HasMap con el filtrado requerido
     */
    private static HashMap do2hmFilterCNA(NoDebtCertDO voFilter) {
        HashMap hmRet = new HashMap();
        NoDebtCertDO doTmp = voFilter;
        if (doTmp.getNdcId() > 0)
            hmRet.put("NDC.NDC_ID", new Long(doTmp.getNdcId()));
        if (doTmp.getAccId() > 0)
            hmRet.put("NDC.ACC_ID", new Long(doTmp.getAccId()));
        if (doTmp.getNdcStatus() != null)
            hmRet.put("NDC_STATUS", doTmp.getNdcStatus());
        return hmRet;
    }


    /**Función encargada de construir una fila para insertar en la tabla de NO_DEBT_CERT
     * @param form necesaria para obtener los campos que se van a requerir
     * @param user es el usuario que esta usando el sistema
     * @return regresa un objeto del tiopo NoDebtCetDO construido
     */

    //Miguel Aguilar//

    /**
     * Función que guarda los cambios hechos a una cuenta, es decir, si se le agregaron o quitaron conceptos. 
     * @autor               Miguel Aguilar
     * 
     * @param aLista        nueva lista de conceptos a asignar a la cuenta
     * @param cuenta        cuenta en la que se esta trabajando
     * @param user          usuario que esta realizando la operación
     * @throws Exception    lanza excepción en caso de error en la lógica
     */
    public static void saveConceptosCuenta(String[] aLista, String cuenta, 
                                           String user) throws Exception {
        if (aLista != null) {
            List lConAcc = new ArrayList();
            lConAcc = getConceptosCuenta(cuenta, "update");
            Date dNow = new Timestamp(System.currentTimeMillis());
            Connection con = 
                DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                       Constants.DO_SCHEMA, 
                                                       Constants.PASSWORD, 
                                                       Constants.DATASOURCE_NAME, 
                                                       Constants.DATA_SOURCE_CONNECTION, 
                                                       Constants.DRIVER);
            con.setAutoCommit(false);
            AccxConceptsDO doTmp = null;
            for (int i = 0; i < aLista.length; i++) {
                boolean bInsert = true;
                // Si hay un concepto en la nueva lista que ya exista en la base de datos, no se inserta
                for (Iterator j = lConAcc.iterator(); j.hasNext() && bInsert; 
                ) {
                    doTmp = (AccxConceptsDO)j.next();
                    if (String.valueOf(doTmp.getConId()).equals(aLista[i]))
                        bInsert = false;
                }
                if (bInsert) {
                    doTmp = new AccxConceptsDO();
                    doTmp.setAccId(Long.parseLong(cuenta));
                    doTmp.setConId(Long.parseLong(aLista[i]));
                    doTmp.setCreatedDateTime(dNow);
                    doTmp.setLastUpdateDateTime(dNow);
                    doTmp.setCreatedUser(user);
                    doTmp.setLastUpdateUser(user);
                    doTmp.setAccxConStatus(Constants.ACTIV);
                    AccxConceptsDAO.insert(doTmp, con);
                } else if (doTmp != null)
                    lConAcc.remove(doTmp); //Borra los datos procesados
                doTmp = null;
            }
            //Elimina los conceptos asignados en la Base de Datos que no vengan en la nueva lista
            for (Iterator i = lConAcc.iterator(); i.hasNext(); ) {
                doTmp = (AccxConceptsDO)i.next();
                AccxConceptsDO doDel = new AccxConceptsDO();
                doDel.setAccId(Long.parseLong(cuenta));
                doDel.setConId(doTmp.getConId());
                AccxConceptsDAO.delete(doDel, con);
            }
            con.commit();
            con.close();
        }
    }

    /**
     * Elimina todos los conceptos asignados a una cuenta.
     * @autor               Miguel Aguilar
     * 
     * @param cuenta        cuenta con la que se esta trabajando
     * @throws Exception    lanza excepción en caso de error en la lógica
     */
    public static void deleteConceptosCuenta(String cuenta) throws Exception {
        AccxConceptsDO doTmp = new AccxConceptsDO();
        doTmp.setAccId(Long.parseLong(cuenta));
        AccxConceptsDAO.delete(doTmp, null);
        log.debug("Borrados conceptos de cuenta : " + cuenta);
    }

    /**
     * Query que busca los conceptos asignados a una cuenta, además de su descripción 
     * @autor               Miguel Aguilar
     */
    private static final String ACCOUNT_CONCEPTS_SQL = 
        "SELECT AC.ACC_ID, CC.CON_ID, CC.CONG_ID, CC.CON_DESCRIPTION " + 
        "FROM ACC_X_CONCEPT AC " + 
        "INNER JOIN CAT_CONCEPTS CC ON(CC.CON_ID = AC.CON_ID) " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CCG ON(CC.CONG_ID = CCG.CONG_ID) " + 
        "WHERE CONG_SYSTEM = ? AND ACC_ID = ?";

    /**
     * Obtiene los Conceptos asignados a una cuenta.
     * En caso de que sea modo vista, debe obtener los datos en objetos Cat ConceptsDO, en caso de que se valla a
     * realizar una actualización se deberán obtener los datos en objetos tipo AccxConceptsDO
     * @autor               Miguel Aguilar
     * 
     * @param cuenta        cuenta con la que se esta trabajando
     * @param tipo          view o update para saber en que modo procesar los datos encontrados
     * @return              regresa lista con los conceptos asignados a la cuenta
     * @throws Exception    lanza excepción en caso de error en la lógica
     */
    public static List getConceptosCuenta(String cuenta, 
                                          String tipo) throws Exception {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.SISTEMA_EMPRESA)); //Sistema de EMPRESA
        lParams.add(new Long(cuenta)); //Cuenta
        try {
            for (Iterator i = 
                 DataAccessObject.select(ACCOUNT_CONCEPTS_SQL, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                //view o update para saber el tipo de objeto para su procesamiento
                if ("view".equals(tipo))
                    lRet.add(CatConceptsDO.buildFromDO((HashMap)i.next()));
                else if ("update".equals(tipo))
                    lRet.add(AccxConceptsDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            throw new Exception(e);
        }
        return lRet;
    }

    /**
     * Query que busca todos los conceptos que no contiene una cuenta, es decir, todos los conceptos válidos existentes,
     * menos los que ya tiene asignados.
     * @autor               Miguel Aguilar
     */
    private static final String NOT_IN_ACCOUNT_CONCEPTS_SQL = 
        "SELECT CC.CON_ID, CC.CONG_ID,CC.CON_DESCRIPTION " + 
        "FROM CAT_CONCEPTS CC " + 
        "INNER JOIN CAT_CONCEPTS_GROUPS CCG ON(CC.CONG_ID = CCG.CONG_ID) " + 
        "WHERE CCG.CONG_PRESENTATION_IDENTIFIER = ? " + 
        "AND CON_ID IN ( SELECT CCP.CON_ID " + 
        "		        FROM CAT_CONCEPT_PRICE CCP " + 
        "		        	 INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = CCP.CON_ID)  " + 
        "		        WHERE CCP.RTE_ID = (SELECT RTE_ID FROM ACCOUNTS WHERE ACC_ID = ?) AND CC.CON_TYPE = ?" + 
        "		        GROUP BY CCP.CON_ID )  " + 
        "AND CON_ID NOT IN ( SELECT CC.CON_ID " + 
        "                    FROM CAT_CONCEPTS CC " + 
        "                        INNER JOIN ACC_X_CONCEPT AC ON(CC.CON_ID = AC.CON_ID) " + 
        "                        INNER JOIN CAT_CONCEPTS_GROUPS CCG ON(CC.CONG_ID = CCG.CONG_ID) " + 
        "                    WHERE CONG_SYSTEM = ? AND ACC_ID = ? ) " + 
        "ORDER BY CON_ID ";

    /**
     * Función que obtiene todos los conceptos que no contiene una cuenta, es decir, todos los conceptos válidos 
     * existentes, menos los que ya tiene asignados.
     * @autor               Miguel Aguilar
     * 
     * @param cuenta        cuenta con la que se esta trabajando
     * @return              regresa una lista con los conceptos
     * @throws Exception    lanza excepción en caso de error en la lógica
     */
    public static List getConceptos(String cuenta) throws Exception {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.CONG_IDENTIFIER_CONSUMO)); // Identificador Consumo
        lParams.add(new Long(cuenta));
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(new Long(Constants.SISTEMA_EMPRESA)); // Sistema de EMPRESA
        lParams.add(new Long(cuenta)); // Cuenta
        try {
            for (Iterator i = 
                 DataAccessObject.select(NOT_IN_ACCOUNT_CONCEPTS_SQL, lParams, 
                                         null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatConceptsDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            throw new Exception(e);
        }
        return lRet;
    }

    /**
     * Función que genera un contrato a ser pagado
     * 
     * @param doReq
     * @param lMovs
     * @param userId
     * @throws SQLException lanza excepción en caso de error en la lógica
     * @autor Miguel Aguilar
     * 
     */
    public static void cargoContrato(RequestDO doReq, List lMovs, 
                                     String userId) {
        Connection con = null;
        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            Date dNow = new Timestamp(System.currentTimeMillis());
            RequestDO doRow = new RequestDO();
            RequestDO doFilter = new RequestDO();
            doRow.setReqStatus(Constants.STATUS_CONTRATO_POR_PAGAR);
            doRow.setLastUpdateUser(userId);
            doRow.setLastUpdateDateTime(dNow);
            doFilter.setReqId(doReq.getReqId());
            RequestDAO.update(doRow, doFilter, con);
            MovementsMngr.insertMovments(lMovs, false, con);
            con.commit();
        } catch (SQLException e) {
            log.error("ERRROR " + e.getMessage());
            try {
                con.rollback();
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

    /**
     * Función que genera un cargo al folio de una inspeccion
     * 
     * @param doSol         Objeto con los atributos de la Solicitud a procesar
     * @param userId        usuario que esta realizando la operacion
     * @throws SQLException lanza excepción en caso de error en la lógica
     * @autor Miguel Aguilar
     * 
     */
    public static String cargoInspeccionContratos(RequestDO doSol, 
                                                  String userId) {
        Connection con = null;
        String sRet = "OK";
        try {
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
            Date dNow = new Timestamp(System.currentTimeMillis());
            FoliosDO doFol = new FoliosDO();
            doFol.setFolReqType(Constants.REQ_TYPE_INSPECTION);
            FoliosDO doFolFilter = new FoliosDO();
            doFolFilter.setFolId(doSol.getFolId());
            RequestDO doReq = new RequestDO();
            doReq.setReqStatus(Constants.POR_INSPECCIONAR);
            doReq.setLastUpdateDateTime(dNow);
            doReq.setLastUpdateUser(userId);
            RequestDO doReqFilter = new RequestDO();
            doReqFilter.setReqId(doSol.getReqId());
            int iRetFol = 0;
            int iRetReq = 0;
            iRetFol = FoliosDAO.update(doFol, doFolFilter, con);
            iRetReq = RequestDAO.update(doReq, doReqFilter, con);
            MovementsVO doMov = new MovementsVO();
            doMov.setFolId(doSol.getFolId());
            doMov.setConId(Constants.CON_ID_INSPECCION);
            doMov.setRteId(doSol.getRteId());
            doMov.setCreatedUser(userId);
            doMov.setLastUpdateUser(userId);
            List lTmp = new ArrayList();
            lTmp.add(doMov);
            MovementsMngr.insertMovments(lTmp, false, con);
            //MovementsMngr.insertMovementFolio(doSol.getFolId(), Constants.CON_ID_INSPECCION, userId, con);
            con.commit();
        } catch (SQLException e) {
            log.error("ERRROR " + e.getMessage());
            sRet = "ERROR";
            try {
                con.rollback();
            } catch (SQLException f) {
                log.debug("<<<< ERROR : " + f.getMessage());
                sRet = "ERROR";
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
        }
        return sRet;
    }
    /////////////Metodos para el Alta de Contrato Selene Olvera ///////////////////////

    /** Consulta para obtener los datos del cliente
     *  @autor Selene Olvera                 
     */
    private static final

    String VO_CLIENTS_SQL = 
        " SELECT cln_id, cln_name, cln_lname_1, cln_lname_2, cln_status, cln_fiscal_addr, cln_rfc, cln_curp, cln_tel, cln_tel_2, cln_tel_cel, cln_email, cln_address, rzn_id" + 
        " FROM clients ";


    /**
     * Métodos que generan nos muestran los datos del cliente filtrado.
     * 
     * @autor                   Selene Olvera
     * @param doFilter          Filtro 
     * @param sOrder            Orden dentro de la consulta
     * @return
     * @throws SQLException
     */
    public static


    List getClientesVO(DataObject doFilter, 
                       String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);

        for (Iterator i = 
             DataAccessObject.select(VO_CLIENTS_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(ClientsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    /**Metodo que genera el filtro para  obtener el cliente
     * 
     * @param form      Forma que de la que estamos obteniendo los datos
     * @return
     * @autor           Selene Olvera
     */
    public static

    DataObject buildFilterForFindCln(FormBase form) {
        ClientsVO voRet = new ClientsVO();
        /*AltaContratoForm forma = (AltaContratoForm)form;
        String sTmp = null;
        if ((sTmp = forma.getNumcliente()) != null && sTmp.length() != 0)
            voRet.setClnId(Long.parseLong(sTmp));*/
        if (form instanceof FactibilidadForm) {
            FactibilidadForm forma = (FactibilidadForm)form;
            String sTmp = null;
            if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
                voRet.setClnId(Long.parseLong(sTmp));
        }
        if (form instanceof AltaContratoForm) {
            AltaContratoForm forma = (AltaContratoForm)form;
            String sTmp = null;
            if ((sTmp = forma.getNumcliente()) != null && sTmp.length() != 0)
                voRet.setClnId(Long.parseLong(sTmp));
        }
        return voRet;
    }

    /**Metodo para el filtro de la busqueda del cliente
     * 
     * @param doFilter  Es el dato por el cual haremos la busqueda.
     * @return
     * @autor           Selene  Olvera
     */
    private static

    HashMap do2hmFilter(DataObject doFilter) {

        HashMap hmRet = new HashMap();
        ClientsVO doTmp = (ClientsVO)doFilter;

        if (doTmp.getClnId() > 0)
            hmRet.put("cln_id", new Long(doTmp.getClnId()));

        return hmRet;
    }

    /**Metodo que me despliega los conceptos que se le pueden 
     * agregar a una solicitud de contratación
     * 
     * @return
     * @autor   Selene Olvera
     */
    public static

    List getConceptos() {

        List lConceptos = null;
        CatConceptsDO vConceptosDo = new CatConceptsDO();
        String doTmp = "CON_DESCRIPTION";

        try {

            lConceptos = CatConceptsDAO.select(vConceptosDo, doTmp, null);

        } catch (SQLException e) {
            e.getMessage();
        }
        return lConceptos;
    }

    /**Método para obtener la información de la colonia
     * @autor        Selene Olvera 
     */
    private static final

    String DATOS_COLONIA_SQL = 
        " SELECT  A.RZN_ID, A.RZN_ZIP_CODE, B.SUB_ID,B.SEC_ID " + 
        " FROM  CAT_RESIDENTIAL_ZONE A " + 
        " INNER JOIN  SECTOR_X_RESIDENTIAL_ZONE B ON (A.RZN_ID = B.RZN_ID)";

    /**Metodo para obtener los datos del cliente
     * @param voFilter          Parametro del que obtenemos  el id de la colonia a mostrar.
     * @return
     * @throws SQLException
     * @autor                   Selene  Olvera
     */
    public static

    CatResidentialZoneVO getSubxSec(CatResidentialZoneVO voFilter) throws SQLException {
        CatResidentialZoneVO lRet = null;
        String sSQL = DATOS_COLONIA_SQL;
        List lParams = new ArrayList();
        //        if (voFilter.getRznId()==0 )
        //          voFilter.setRznId(1);
        if (voFilter.getRznId() >= 0) {
            lParams.add(new Long(voFilter.getRznId()));
            sSQL += " WHERE A.RZN_ID = ? ";
        }
        List lTmp = DataAccessObject.select(sSQL, lParams, null, new ConnectorVO());
        if (lTmp != null && lTmp.size() > 0)
            lRet = 
(CatResidentialZoneVO)CatResidentialZoneVO.buildFromDO((HashMap)lTmp.get(0));
        return lRet;
    }

    /**Metodo que genera el filtro para  obtener el cliente 
     * @param form      Forma de la que obtenemos los datos
     * @return
     * @autor           Selene Olvera
     */
    public static DataObject buildFilterForFindSubxSec(FormBase form) {
        CatResidentialZoneVO voRet = new CatResidentialZoneVO();
        AltaContratoForm forma = (AltaContratoForm)form;
        String sTmp = null;
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            voRet.setRznId(Long.parseLong(sTmp));
        return voRet;
    }

    /**Método para armar lo que se va insertar en la base de datos
     * @param voFilter Campo que contiene los datos a insertar a la base de dotos
     * @return
     * @throws com.tecmty.SCAException
     * @autor Selene Olvera
     */
    public static RequestDO getRequestRows(RequestDO voFilter) throws SCAException {

        RequestDO doTmp = voFilter;
        if (doTmp != null) {
            RequestDO doRow = new RequestDO();

            if (doTmp.getAccId() > 0)
                doRow.setAccId(doTmp.getAccId());
            if (doTmp.getFolId() > 0)
                doRow.setFolId(doTmp.getFolId());
            if (doTmp.getReqAccDelivery() > 0)
                doRow.setReqAccDelivery(doTmp.getReqAccDelivery());
            if (doTmp.getReqCatNum() != null)
                doRow.setReqCatNum(doTmp.getReqCatNum());
            if (doTmp.getReqCity() != null)
                doRow.setReqCity(doTmp.getReqCity());
            if (doTmp.getReqEastBorder() != null)
                doRow.setReqEastBorder(doTmp.getReqEastBorder());
            if (doTmp.getReqAnonymous() > 0)
                doRow.setReqAnonymous(doTmp.getReqAnonymous());
            if (doTmp.getReqId() > 0)
                doRow.setReqId(doTmp.getReqId());
            if (doTmp.getReqNorthBorder() != null)
                doRow.setReqNorthBorder(doTmp.getReqNorthBorder());
            if (doTmp.getReqOrient() != null)
                doRow.setReqOrient(doTmp.getReqOrient());
            if (doTmp.getReqSouthBorder() != null)
                doRow.setReqSouthBorder(doTmp.getReqSouthBorder());
            if (doTmp.getReqStatus() != null)
                doRow.setReqStatus(doTmp.getReqStatus());
            if (doTmp.getReqStreet() != null)
                doRow.setReqStreet(doTmp.getReqStreet());
            if (doTmp.getReqStreetNum() > 0)
                doRow.setReqStreetNum(doTmp.getReqStreetNum());
            if (doTmp.getReqWestBorder() != null)
                doRow.setReqWestBorder(doTmp.getReqWestBorder());
            if (doTmp.getReqZipCode() != null)
                doRow.setReqZipCode(doTmp.getReqZipCode());
            if (doTmp.getRteId() > 0)
                doRow.setRteId(doTmp.getRteId());
            if (doTmp.getSttId() > 0)
                doRow.setSttId(doTmp.getSttId());
            if (doTmp.getSecId() > 0)
                doRow.setSecId(doTmp.getSecId());
            if (doTmp.getSubId() > 0)
                doRow.setSubId(doTmp.getSubId());
            if (doTmp.getRznId() >= 0)
                doRow.setRznId(doTmp.getRznId());
            if (doTmp.getCitId() > 0)
                doRow.setCitId(doTmp.getCitId());
            if (doTmp.getClnId() > 0)
                doRow.setClnId(doTmp.getClnId());
            if (doTmp.getCreatedDateTime() != null)
                doRow.setCreatedDateTime(doTmp.getCreatedDateTime());
            if (doTmp.getCreatedUser() != null)
                doRow.setCreatedUser(doTmp.getCreatedUser());
            if (doTmp.getFolId() > 0)
                doRow.setFolId(doTmp.getFolId());
            if (doTmp.getLastUpdateDateTime() != null)
                doRow.setLastUpdateDateTime(doTmp.getLastUpdateDateTime());
            if (doTmp.getIndId() >= 0)
                doRow.setIndId(doTmp.getIndId());
            if (doTmp.getLastUpdateUser() != null)
                doRow.setLastUpdateUser(doTmp.getLastUpdateUser());
            if (doTmp.getLotId() > 0)
                doRow.setLotId(doTmp.getLotId());
            if (doTmp.getReqIrregular() > 0)
                doRow.setReqIrregular(doTmp.getReqIrregular());
            if (doTmp.getReqType() != null)
                doRow.setReqType(doTmp.getReqType());
            if (doTmp.getReqIntNum() != null)
                doRow.setReqIntNum(doTmp.getReqIntNum());
            return doRow;
        } else
            return null;
    }

    /**
     * Query para encontrar la dirección de entrega de una cuenta.
     * @autor                   Selene Olvera
     */
    private static final

    String CUENTA_DIRDELIVERY_SQL = 
        "SELECT ACC_ID, ACC_DELIVERY_ADDRESS " + "FROM ACCOUNTS A ";
    //String CUENTA_DIRDELIVERY_SQL = "SELECT ACC_ID, ACC_DELIVERY_ADDRESS " + "FROM ACCOUNTS ";

    /**
     * Método para obtener la Dirección de entrega para un contrato.
     * 
     * @param voFilter          Filtro del que obtenemos el numero de la cuenta
     * @param sOrder            Campo por el cual ordenaremos la consulta
     * @return
     * @throws SQLException
     * @autor                   Selene Olvera
     */
    public static List getDireccionCuentaVO(ServiciosVO voFilter, 
                                            String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        lRet = 
DataAccessObject.select(CUENTA_DIRDELIVERY_SQL, hmFilter, sOrder, null, new ConnectorVO());
        return lRet;
    }

    /**Metodo que genera el filtro para  obtener la cuenta.
     * 
     * @param form          Forma de la que estamos obteniendo los datos
     * @return
     * @autor               Selene
     */
    public static DataObject buildFilterForFindCuentaDirEntrega(FormBase form) {
        AltaContratoForm forma = (AltaContratoForm)form;
        ServiciosVO doRow = new ServiciosVO();
        String sTmp = null;
        if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    private static final String VO_CLIENTS_SQL_FAC = 
        "SELECT C.CLN_ID, C.CLN_NAME, C.CLN_LNAME_1, C.CLN_LNAME_2, C.CLN_STATUS, C.CLN_FISCAL_ADDR, C.CLN_RFC, " + 
        "C.CLN_CURP, C.CLN_TEL, C.CLN_TEL_2, C.CLN_TEL_CEL, C.CLN_EMAIL, C.CLN_ADDRESS, C.RZN_ID, CRZ.RZN_ID,CRZ.RZN_NAME " + 
        "FROM CLIENTS C " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (C.RZN_ID = CRZ.RZN_ID) ";

    /**Funcion encargada de regresar los datos del cliente
     * @param voFilter Es el objeto mediante el cual se realiza el filtrado
     * @param sOrder Es el objeto que contiene el orden en que se realiza la busqueda
     * @return Regresa una lista con los elemenetos requeridos a mostrar
     * @throws SQLException Si algun dato viene incorrecto, se manda una excepcion
     */
    public static List getClientesVOFac(ClientsVO voFilter, 
                                        String sOrder) throws SQLException {
        List lRet = null;
        if (voFilter.getClnId() > 0) {
            HashMap hmFilter = do2hmFilterFac(voFilter);
            lRet = 
DataAccessObject.select(VO_CLIENTS_SQL_FAC, hmFilter, sOrder, null, new ConnectorVO());
        }

        return lRet;
    }

    private static HashMap do2hmFilterFac(ClientsVO voFilter) {
        HashMap hmRet = new HashMap();
        ClientsVO doTmp = voFilter;
        if (doTmp.getClnId() > 0)
            hmRet.put("CLN_ID", new Long(doTmp.getClnId()));
        return hmRet;
    }


    private static final String GET_CUENTA_CAMBIO = 
        "SELECT C.CLN_NAME CLN_NAME, C.CLN_LNAME_1 CLN_LNAME_1, C.CLN_LNAME_2 CLN_LNAME_2, C.CLN_ID CLN_ID, " + 
        "(ST.STT_DESCRIPTION || ' ' || L.LOT_STREET || DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM) ) AS DIRECCION, A.MET_ID, " + 
        "L.LOT_CITY LOT_CITY,L.LOT_ZIP_CODE LOT_ZIP_CODE, A.ACC_ID ACC_ID, " + 
        "LPAD (L.SUB_ID, 2, '0') " + "|| '-' " + "|| LPAD (L.SEC_ID, 2, '0') " + "|| '-' " + 
        "|| LPAD (L.LOT_BLOCK, 4, '0') " + "|| '-' " + 
        "|| LPAD (L.LOT_LOT, 3, '0') " + "|| '-' " + 
        "|| LPAD (L.LOT_FRACTION, 2, '0') LOT_LOCATION_NUM, " + 
        "R.RZN_NAME RZN_NAME, L.LOT_CAT_NUM LOT_CAT_NUM,(SELECT RTE_DESCRIPTION FROM CAT_RATES WHERE rte_id = a.rte_id)RTE_DESCRIPTION, " + 
        "C.CLN_EMAIL CLN_EMAIL " + 
        "FROM            ACCOUNTS               A  " + 
        "INNER JOIN LOTS                   L    ON (A.LOT_ID = L.LOT_ID) " + 
        "INNER JOIN CLIENTS                C    ON (A.CLN_ID = C.CLN_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE   R    ON (L.RZN_ID = R.RZN_ID) " + 
        "LEFT JOIN CAT_STREET_TYPES       ST    ON (L.STT_ID = ST.STT_ID) " + 
        "WHERE A.ACC_ID = ? AND A.ACC_STATUS = '" + Constants.ACTIV + "'";


    /**Metodo encargado de ejecutar el query GET_CUENTA_CAMBIO que es trae la información necesaria para mostrar
     * en la pantalla de cambio de nombre.
     * 
     * @param voFilter    Es el Objeto mediante el cual se realiza el filtrado.
     * @return            Retorna una lista de los registros encontrados.
     * @throws SQLException  Si la cuenta no es valida manda una exepcion.
     */
    public static List getCtaClnDir(AccountsVO voFilter) throws SQLException {
        List lRet = null;
        if (voFilter.getAccId() > 0) {
            HashMap hmFilter = do2hmFilterCtaClnDir(voFilter);
            lRet = 
DataAccessObject.select(GET_CUENTA_CAMBIO, hmFilter, null, new ConnectorVO());
        }
        return lRet;
    }

    /**Este el metodo encargado de pasar los datos del AccountsVO a un Hasmap para usarlo como lista de parametros
     * 
     * @param voFilter
     * @return
     */
    private static HashMap do2hmFilterCtaClnDir(AccountsVO voFilter) {
        HashMap hmRet = new HashMap();
        AccountsVO doTmp = voFilter;
        if (doTmp.getAccId() > 0) {
            hmRet.put("ACC_ID", new Long(doTmp.getAccId()));
        }
        return hmRet;
    }

    private static final String GET_TOTAL_DUE_ACC = 
        "SELECT ACC_ID, TOTAL_AMOUNT + TOTAL_AMOUNT_TAX AS TOTAL FROM TOTAL_DUE_ALL_SYSTEM1 WHERE ACC_ID = ? ";

    public static List getAccTotDue(AccountsVO voFilter) throws SQLException {
        List lRet = null;
        if (voFilter.getAccId() > 0) {
            HashMap hmFilter = do2hmFilterAccTotDue(voFilter);
            lRet = 
DataAccessObject.select(GET_TOTAL_DUE_ACC, hmFilter, null, new ConnectorVO());
        }
        return lRet;
    }

    /**Este el metodo encargado de pasar los datos del AccountsVO a un Hasmap para usarlo como lista de parametros
     * 
     * @param voFilter
     * @return
     */
    private static HashMap do2hmFilterAccTotDue(AccountsVO voFilter) {
        HashMap hmRet = new HashMap();
        AccountsVO doTmp = voFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("ACC_ID", new Long(doTmp.getAccId()));
        return hmRet;
    }


    private static final String SQL_GET_CLIENTS = 
        "SELECT  F.CLN_ID, " + "C.CLN_LNAME_1 CLN_LNAME_1, C.CLN_LNAME_2 CLN_LNAME_2, C.CLN_NAME CLN_NAME " + 
        "FROM FOLIOS F INNER JOIN CLIENTS C ON (F.CLN_ID = C.CLN_ID) " + 
        "WHERE F.FOL_ID = ?";


    /**Metodo encargado de ejecutar el query SQL_GET_CLIENTS que es trae la información necesaria para mostrar
     * en la pantalla de otros cargos.
     * 
     * @param voFilter    Es el Objeto mediante el cual se realiza el filtrado.
     * @return            Retorna una lista de los registros encontrados.
     * @throws SQLException  Si la cuenta no es valida manda una exepcion.
     */
    public static List getClientsName(FoliosDO voFilter) throws SQLException {
        List lRet = null;
        if (voFilter.getFolId() > 0) {
            HashMap hmFilter = do2hmFilterClientsName(voFilter);
            lRet = DataAccessObject.select(SQL_GET_CLIENTS, hmFilter, null, new ConnectorVO());
        }
        return lRet;
    }

    private static HashMap do2hmFilterClientsName(FoliosDO voFilter) {
        HashMap hmRet = new HashMap();
        FoliosDO doTmp = voFilter;
        if (doTmp.getFolId() > 0)
            hmRet.put("FOL_ID", new Long(doTmp.getFolId()));
        return hmRet;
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

    public static String printCNA(List ins_id, UserSession user, 
                                  Connection con) throws SQLException {

        long seq;
        String sTmp = "";
        String list_ins = "";
        String str_ins_id = "";
        for (Iterator i = ins_id.iterator(); i.hasNext(); ) {
            str_ins_id += " " + i.next().toString() + ",";
        }
        list_ins = str_ins_id.substring(0, str_ins_id.length() - 1);

        sTmp = 
"USER_ID=" + user.getUserId() + "&P_ACC_ID=acc_id IN (" + list_ins + ")";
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
    //////////////////

    public static String printCNACliente(String clnId, UserSession user, 
                                         String localizacion, 
                                         Connection con) throws SQLException {

        long seq;
        String sTmp = "";

        sTmp = 
"USER_ID=" + user.getUserId() + "&P_CLN_ID=" + clnId + " &P_DIRECCION=" + 
 localizacion;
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


    //////////////////

    /**
     * @autor: ? 
     * Modificacion: Miguel Aguilar
     */
    private static final String GET_CONCEPTOS_SERVICIOS_OF_RTE = 
        "SELECT CCP.CON_ID, CC.CON_DESCRIPTION, CC.CONG_ID " + 
        "FROM CAT_CONCEPT_PRICE CCP " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = CCP.CON_ID) " + 
        "WHERE CCP.RTE_ID = ? AND CC.CON_TYPE = ? " + 
        "GROUP BY CCP.CON_ID, CC.CON_DESCRIPTION, CC.CONG_ID " + 
        "ORDER BY CON_ID";


    /**
     * @autor: ?
     * Modificacion: Miguel Aguilar
     * 
     * @param tarifa
     * @return
     * @throws SQLException
     */
    public static List getConceptosServicios(String tarifa) throws SQLException {
        //FIXME traer conceptos de la tarifa
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(tarifa);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        List lTmp = 
            DataAccessObject.select(GET_CONCEPTOS_SERVICIOS_OF_RTE, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(CatConceptsDO.buildFromDO((HashMap)i.next()));
            }
            return lRet;
        } else
            return null;
    }


    private static final String SQL_GET_METER = 
        "SELECT MTS_ID FROM ACCOUNTS AC, CAT_METERS CM " + 
        "WHERE CM.MET_ID = AC.MET_ID " + " AND CM.MTS_ID = 1  " + 
        "AND  AC.ACC_ID = ? ";

    /**Metodo encargado de ejecutar el query SQL_GET_METERS que es trae la información necesaria para mostrar
     * en la pantalla de otros cargos.
     * 
     * @param voFilter    Es el Objeto mediante el cual se realiza el filtrado.
     * @return            Retorna una lista de los registros encontrados.
     * @throws SQLException  Si la cuenta no es valida manda una exepcion.
     */
    public static List getMeter(MicromedicionDO voFilter) throws SQLException {
        List lRet = null;
        List lParams = null;
        if (voFilter.getAccId() > 0) {
            lParams.add(voFilter);
            //HashMap hmFilter =do2hmFilterMeter(voFilter);
            lRet = DataAccessObject.select(SQL_GET_METER, lParams, null, new ConnectorVO());
        }
        return lRet;
    }

    private static HashMap do2hmFilterMeter(MicromedicionDO voFilter) {
        HashMap hmRet = new HashMap();
        MicromedicionDO doTmp = voFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("ACC_ID", new Long(doTmp.getAccId()));
        return hmRet;
    }


    private static final String GET_CUENTAS_DATOS = 
        " SELECT L.LOT_STATUS,SS.SUB_NAME,SS.SUB_ID," + 
        "S.SEC_ID,CST.STT_ID,CIT.CIT_ID,C.CLN_TEL," + 
        "CRZ.RZN_ID,CRZ.RZN_NAME,L.LOT_ID," + 
        "L.LOT_CIRCUIT_NUM,CIT.CIT_NAME,L.LOT_INT_NUM," + 
        "L.LOT_ZIP_CODE,L.LOT_CITY,L.RZN_ID,L.SUB_ID," + 
        "L.SEC_ID,L.STT_ID,L.CIT_ID,L.LOT_CAT_NUM," + 
        "L.LOT_ORIENT,A.ACC_ID,A.CLN_ID,A.MET_ID,A.MBR_ID," + 
        "CD.DMT_ID,CD.DMT_DESCRIPTION,CMT.MTYP_ID,CMT.MTYP_DESCRIPTION," + 
        "(DECODE(LENGTH(SS.SUB_ID),1,'0'||SS.SUB_ID,SS.SUB_ID) || '-' || DECODE(LENGTH(S.SEC_ID),1,'0'||S.SEC_ID,S.SEC_ID)  " + 
        "|| '-' || LPAD (L.LOT_BLOCK, 4, '0')  " + 
        "|| '-' || LPAD (L.LOT_LOT, 3, '0')  " + 
        "|| '-' || LPAD (L.LOT_FRACTION, 2, '0')) AS LOCALIZACION," + 
        "(CST.STT_DESCRIPTION || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)) AS DIRECCION," + 
        "(C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' ' || C.CLN_NAME) AS TITULAR  " + 
        "FROM LOTS L " + "INNER JOIN SUBSYSTEM SS ON (L.SUB_ID = SS.SUB_ID) " + 
        "INNER JOIN SECTORS S ON (L.SEC_ID = S.SEC_ID) " + 
        "INNER JOIN CAT_STREET_TYPES CST ON (L.STT_ID = CST.STT_ID) " + 
        "LEFT JOIN CAT_INTERIOR_TYPES CIT ON (L.CIT_ID = CIT.CIT_ID) " + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) " + 
        "LEFT JOIN ACCOUNTS A ON (A.LOT_ID = L.LOT_ID) " + 
        "LEFT JOIN CAT_METERS CM ON (CM.MET_ID = A.MET_ID AND CM.MBR_ID = A.MBR_ID) " + 
        "INNER JOIN CAT_DIAMETER CD ON (CD.DMT_ID = A.ACC_DIAMETER) " + 
        "LEFT JOIN CAT_METER_TYPES CMT ON (CMT.MTYP_ID = CM.MTYP_ID) " + 
        "LEFT JOIN CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "WHERE A.ACC_ID = ? AND A.ACC_STATUS = ? ";

    /**Funcion que se encarga de tomar de la base de datos la informacion requerida para la busqueda de Cuentas
     * @return regresa una lista de los elementos encontrados
     * @throws SQLException si algun dato es incorrecto, se manda una exepcion
     */
    public static List getSelectCuentas(long cuenta) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(cuenta));
        lParams.add(Constants.ACTIV);
        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_CUENTAS_DATOS, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(LotesVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static HashMap do2hmFilterLots(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        LotesVO doTmp = (LotesVO)doFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("A.ACC_ID", new Long(doTmp.getAccId()));
        return hmRet;
    }


    private static final String GET_CONSUMO = 
        "  SELECT LL.LECT_LECTURE LECT_LECTURE, L2L.AVERAGE_CONSUMPTION ACC_AVERAGE_CONSUMPTION " + 
        "  FROM LAST_LECTURE LL, LAST_12_LECTURES L2L ";


    /**Funcion que se encarga de tomar de la base de datos la informacion requerida para la busqueda de Consumos
     * @param doFilter Es el objeto que contiene el filtrado con el que se realiza la busqueda
     * @param sOrder Es el objeto que contiene el orden en que se muestra la busqueda
     * @return regresa una lista de los elementos encontrados
     * @throws SQLException si algun dato es incorrecto, se manda una exepcion
     */
    public static DataObject getSelectConsumo(DataObject doFilter, 
                                              String sOrder) throws SQLException {
        HashMap hmFilter = do2hmFilterConsumo(doFilter);
        LecturesVO doTmp = new LecturesVO();
        List lTmp = 
            DataAccessObject.select(GET_CONSUMO, hmFilter, sOrder, null, new ConnectorVO());
        if (lTmp.size() > 0) {
            HashMap hmTmp = (HashMap)lTmp.get(0);
            doTmp.setLectLecture(((Double)hmTmp.get("LECT_LECTURE")).longValue());
            doTmp.setPromedioActual(((Double)hmTmp.get("ACC_AVERAGE_CONSUMPTION")).longValue());
        }
        return doTmp;
    }


    private static final String GET_FOLIO_GENERACION_CONTRATO = 
        "SELECT FOL_ID FROM REQUESTS WHERE REQ_ID = ? ";

    public static long getFolioGeneracionContrato(long reqId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(reqId));
        List lTmp = 
            DataAccessObject.select(GET_FOLIO_GENERACION_CONTRATO, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("FOL_ID")).longValue();
        } else
            return 0;
    }

    ///////    

    private static final String GET_CUENTA_GENERACION_CONTRATO = 
        "SELECT ACC_ID FROM REQUESTS WHERE REQ_ID = ? ";

    public static long getCuentaGeneracionContrato(long reqId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(reqId));
        List lTmp = 
            DataAccessObject.select(GET_CUENTA_GENERACION_CONTRATO, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("ACC_ID")).longValue();
        } else
            return 0;
    }

    /////////


    public static String printGeneracionFactura(String folId, UserSession user, 
                                                Connection con) throws SQLException {

        long seq;
        String sTmp = "";

        sTmp = "USER_ID=" + user.getUserId() + "&p_fol_id=" + folId;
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

        /*long seq;
		String sTmp = "";

                if(tipoContrato==0)
                    sTmp = "USER_ID=" + user.getUserId() + "&p_fol_id=" + tipoId;
                else
                    sTmp = "USER_ID=" + user.getUserId() + "&p_acc_id=" + tipoId;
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

		return Long.toString(seq);*/
    }

    public static String printGeneracionContrato(String tipoId, 
                                                 UserSession user, 
                                                 Connection con, 
                                                 long tipoContrato, long lSolicitud) throws SQLException {

        long seq;
        String sTmp = "";
        if (tipoContrato == 0)
            sTmp = "USER_ID=" + user.getUserId() + "&p_fol_id=" + tipoId  + "&p_req_id=" + lSolicitud; //+ "&p_diametro=A.13 mm. D. 152 mm.&p_duracion=INDEFINIDO";
        else
            sTmp = "USER_ID=" + user.getUserId() + "&p_acc_id=" + tipoId  + "&p_req_id=" + lSolicitud; //+ "&p_diametro=A.13 mm. D. 152 mm.&p_duracion=INDEFINIDO";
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


    private static final String GET_ESTATUS_GENERACION_CONTRATO = 
        "SELECT REQ_STATUS FROM REQUESTS WHERE REQ_ID = ? ";


    public static String getEstatusGeneracionContrato(long reqId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(reqId));
        List lTmp = 
            DataAccessObject.select(GET_ESTATUS_GENERACION_CONTRATO, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("REQ_STATUS");
        } else
            return null;
    }


    private static HashMap do2hmFilterConsumo(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        LecturesVO doTmp = (LecturesVO)doFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("ll.ACC_ID", new Long(doTmp.getAccId()));
        if (doTmp.getAccId() > 0)
            hmRet.put("l2l.ACC_ID", new Long(doTmp.getAccId()));
        return hmRet;
    }

    private static final String GET_CONCEPTOS = 
        "SELECT  A.ACC_ID, A.RTE_ID,CC.CON_ID,CC.CON_DESCRIPTION,CT.RAN_ID,DECODE(CCP.CCP_PRICE,NULL,CCP3.CCP_PRICE,CCP.CCP_PRICE) CCP_PRICE,CCP.CCC_PERIOD,CCP.CCP_FLAG_MINIMUM," + 
        "CCP.CCP_PERCENT_TAX1,CCP.CCP_PERCENT_TAX1,CCP.CCP_PERCENT_TAX2,CCP.CCP_PERCENT_TAX3,CCP2.CCP_PRICE MINIMUM_PRICE " + 
        "FROM ACCOUNTS A " + 
        "LEFT JOIN CAT_RANGES CT ON ? BETWEEN RAN_MIN_VAL AND RAN_MAX_VAL " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = A.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "INNER JOIN ACC_X_CONCEPT AXC ON (AXC.ACC_ID = A.ACC_ID AND AXC.ACC_X_CON_STATUS = ?) " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = AXC.CON_ID AND CC.CON_TYPE = ?) " + 
        "INNER JOIN CAT_CONCEPT_PRICE CCP ON (CCP.CON_ID = CC.CON_ID AND CCP.RTE_ID = A.RTE_ID AND CCP.RAN_ID = CT.RAN_ID " + 
        "AND CCP.CCC_PERIOD = CP.CCC_PERIOD ) " + 
        "LEFT  JOIN CAT_CONCEPT_PRICE      CCP2 ON (CCP2.CON_ID = CC.CON_ID AND CCP2.RTE_ID = A.RTE_ID AND CCP2.CCP_FLAG_MINIMUM = ? " + 
        "AND CCP2.RAN_ID = ? AND CCP2.CCC_PERIOD = CP.CCC_PERIOD) " + 
        "LEFT  JOIN CAT_CONCEPT_PRICE      CCP3 ON (CCP3.CON_ID = CC.CON_ID AND CCP3.RTE_ID = A.RTE_ID AND CCP3.RAN_ID = ? " + 
        "AND CCP3.CCC_PERIOD = CP.CCC_PERIOD) " + "WHERE A.ACC_ID = ?";

    private static final String GET_CONCEPTO_CANCELACION_CUENTA = 
        "SELECT  A.ACC_ID, A.RTE_ID,NVL (CCP.CCP_PRICE, 0) CCP_PRICE,CC.CON_DESCRIPTION,CCP.CON_ID," + 
        "CCP.CCC_PERIOD,CCP.CCP_PERCENT_TAX1,CCP.CCP_PERCENT_TAX1,CCP.CCP_PERCENT_TAX2,CCP.CCP_PERCENT_TAX3,CCP.RAN_ID " + 
        "FROM ACCOUNTS A " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = A.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "INNER JOIN CANCEL_CONTRACT_PRICE CONP ON (CONP.DMT_ID = A.ACC_DIAMETER) " + 
        "INNER JOIN CAT_CONCEPT_PRICE CCP ON ( CCP.CON_ID = CONP.CON_ID AND CCP.RTE_ID = A.RTE_ID AND CCP.RAN_ID = ? " + 
        "AND CCP.CCC_PERIOD = CP.CCC_PERIOD ) " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = CCP.CON_ID) " + 
        "WHERE A.ACC_ID = ? ";

    /**Funcion que se encarga de tomar de la base de datos la informacion requerida para la busqueda de Consumos
     * @param forma Es el objeto que contiene el filtrado con el que se realiza la busqueda
     * @return regresa una lista de los elementos encontrados
     * @throws SQLException si algun dato es incorrecto, se manda una exepcion
     */
    public static List getSelectConceptos(CancelarCuentaForm forma) {
        double totalConceptos = 0;
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(forma.getConsumo());
        lParams.add(Constants.ACTIV);
        lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
        lParams.add(new Long(Constants.CCP_FLAG_MINIMUM));
        lParams.add(new Long(Constants.RANGO_UNICO_CAT_RANGES));
        lParams.add(new Long(Constants.RANGO_UNICO_CAT_RANGES));
        lParams.add(forma.getAccId());
        List lParam = new ArrayList();
        lParam.add(new Long(Constants.RANGO_UNICO_CAT_RANGES));
        lParam.add(forma.getAccId());

        try {
            lTmp = 
DataAccessObject.select(GET_CONCEPTOS, lParams, null, new ConnectorVO());
            if ((lTmp.size() > 0) || (lTmp.size()==0 && Long.parseLong(forma.getConsumo())==0)) {
                List lTempo = new ArrayList();
                lTempo = 
                        DataAccessObject.select(GET_CONCEPTO_CANCELACION_CUENTA, 
                                                lParam, null, 
                                                new ConnectorVO());
                if (lTempo.size() > 0)
                    lTmp.add(lTempo.get(0));
            }
            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                FacturacionVO voTmp = 
                    FacturacionVO.buildFromDO((HashMap)i.next());
                MovementsVO doRet = new MovementsVO();
                doRet.setMinimumPrice(voTmp.getMinimumPrice());
                doRet.setMovPrice(voTmp.getCcpPrice());
                doRet.setMovQuantity(Double.parseDouble(forma.getConsumo()));

                if (voTmp.getCcpFlagMinimum() == Constants.CCP_FLAG_MINIMUM || 
                    voTmp.getRanId() == Constants.RANGO_UNICO_CAT_RANGES)
                    doRet.setMovSubtotal(doRet.getMovPrice());
                else
                    doRet.setMovSubtotal(Math.rint((doRet.getMovQuantity() * 
                                         doRet.getMovPrice())*100)/100);

                doRet.setMovApplyPeriod(Constants.COMERCIAL_CALENDAR_FORMAT.format(new Date()));
                doRet.setConId(voTmp.getConId());
                doRet.setConDescription(voTmp.getConDescription());
                doRet.setMovPercentTax1(voTmp.getCcpPercentTax1());
                doRet.setMovPercentTax2(voTmp.getCcpPercentTax2());
                doRet.setMovPercentTax3(voTmp.getCcpPercentTax3());
                doRet.setMovAmountTax1(MovementsMngr.getPercentAmount(doRet.getMovSubtotal(), 
                                                                      doRet.getMovPercentTax1()));
                doRet.setMovAmountTax2(MovementsMngr.getPercentAmount(doRet.getMovSubtotal(), 
                                                                      doRet.getMovPercentTax2()));
                doRet.setMovAmountTax3(MovementsMngr.getPercentAmount(doRet.getMovSubtotal(), 
                                                                      doRet.getMovPercentTax3()));
                doRet.setTotalImpuestos(Math.rint((doRet.getMovAmountTax1() + 
                                                   doRet.getMovAmountTax2() + 
                                                   doRet.getMovAmountTax3()) * 
                                                  100) / 100);
                double total = 
                    Math.rint((doRet.getMovSubtotal() + doRet.getMovAmountTax1() + 
                               doRet.getMovAmountTax2() + 
                               doRet.getMovAmountTax3()) * 100) / 100;
                doRet.setMovTotal(total);
                if (total == 0)
                    doRet.setMovsId(Constants.STATUS_PAGADO);
                totalConceptos += total;
                lRet.add(doRet);
            }
            forma.setTotalConceptos("$ " + Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format( totalConceptos ) );
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return lRet;
    }

    private static final String GET_METER_PRICE = 
        "SELECT CCP.CCP_PERCENT_TAX1,CCP.CCP_PERCENT_TAX2,CCP.CCP_PERCENT_TAX3,CCP_PRICE,CCP.CON_ID " + 
        "FROM CAT_CONCEPT_PRICE CCP " + 
        "INNER JOIN CAT_METER_PRICE CMP ON (CMP.CON_ID = CCP.CON_ID) " + 
        "INNER JOIN ACCOUNTS ACC ON (ACC.RTE_ID = CCP.RTE_ID) " + 
        "INNER JOIN LOTS LOT ON (LOT.LOT_ID = ACC.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "WHERE CMP.DMT_ID = ? AND CMP.MTYP_ID = ? AND ACC.ACC_ID = ? AND CCP.CCC_PERIOD = CP.CCC_PERIOD";

    /**
     * 
     * Obtiene el precio de el medidor asociado a una cuenta segun su diametro y su tipo
     * 
     * @param voTmp Objeto que contiene los datos del diametro tipo y cuenta
     * @return Regresa un objeto del tipo MovementsDO 
     */
    public static MovementsVO getMeterPrice(LotesVO voTmp) {
        MovementsVO doRet = new MovementsVO();
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(new Long(voTmp.getDmtId()));
        lParams.add(new Long(voTmp.getMtypId()));
        lParams.add(new Long(voTmp.getAccId()));
        try {
            lTmp = 
DataAccessObject.select(GET_METER_PRICE, lParams, null, new ConnectorVO());

            if (lTmp.size() > 0) {
                CatConceptPriceDO doTmp = 
                    (CatConceptPriceDO)CatConceptPriceDO.buildFromDO((HashMap)lTmp.get(0));
                doRet.setMovPrice(doTmp.getCcpPrice());
                doRet.setMovQuantity(1);
                doRet.setMovApplyPeriod(Constants.COMERCIAL_CALENDAR_FORMAT.format(new Date()));
                doRet.setConId(doTmp.getConId());
                doRet.setMovDescription(Constants.RETIRO_MEDIDOR);
                doRet.setMovSubtotal(doTmp.getCcpPrice());
                doRet.setMovPercentTax1(doTmp.getCcpPercentTax1());
                doRet.setMovPercentTax2(doTmp.getCcpPercentTax2());
                doRet.setMovPercentTax3(doTmp.getCcpPercentTax3());
                doRet.setMovAmountTax1(MovementsMngr.getPercentAmount(doRet.getMovSubtotal(), 
                                                                      doRet.getMovPercentTax1()));
                doRet.setMovAmountTax2(MovementsMngr.getPercentAmount(doRet.getMovSubtotal(), 
                                                                      doRet.getMovPercentTax2()));
                doRet.setMovAmountTax3(MovementsMngr.getPercentAmount(doRet.getMovSubtotal(), 
                                                                      doRet.getMovPercentTax3()));
                double total = 
                    Math.rint((doRet.getMovSubtotal() + doRet.getMovAmountTax1() + 
                               doRet.getMovAmountTax2() + 
                               doRet.getMovAmountTax3()) * 100) / 100;
                doRet.setMovTotal(total);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return doRet;
    }

    private static final String GET_TYPE_ACCOUNT_SQL = 
        "SELECT ACC.ACC_ID,TAC.TAC_ID,CPE.EMP_TYPE,CPE.MAX_CONSUMPTION,CS.SUBSIDY_ID," + 
        "CS.SUBSIDY_PERCENTAGE,NVL(AB.CONG_DESCRIPTION,' ')CONG_DESCRIPTION,CP.CCC_PERIOD " + 
        "FROM ACCOUNTS ACC " + 
        "INNER JOIN LOTS                    LOT ON (LOT.LOT_ID = ACC.LOT_ID)  " + 
        "INNER JOIN CURRENT_PERIOD           CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "INNER JOIN CAT_COMMERCIAL_CALENDAR CCC ON (CCC.CCC_PERIOD = CP.CCC_PERIOD AND CCC.SUB_ID = LOT.SUB_ID AND CCC.SEC_ID = LOT.SEC_ID) " + 
        "LEFT  JOIN CAT_USERS                CU ON (CU.USER_ID = ACC.USER_ID) " + 
        "LEFT  JOIN CAT_PAY_EMP        	CPE ON (CPE.PAYMENT_FREQ_ID = CU.PAYMENT_FREQ_ID) " + 
        "LEFT  JOIN CAT_TYPE_ACCOUNTS       TAC ON (TAC.TAC_ID = ACC.TAC_ID AND TAC.TAC_STATUS = ? ) " + 
        "LEFT  JOIN CAT_SUBSIDIES            CS ON (CS.SUBSIDY_ID = TAC.SUBSIDY_ID) " + 
        "LEFT  JOIN ACCOUNT_BALANCE          AB ON (AB.ACC_ID = ACC.ACC_ID AND AB.CONG_DESCRIPTION = ?) " + 
        "WHERE ACC.ACC_ID = ?";

    /**
     * 
     * Obtiene el tipo de cuenta, si contiene subsidio, el porcentaje y si pertenece a un empleado, su tope de consumo
     * 
     * @param cuenta
     * @return RegreSa un objeto del tipo FacturacionVO
     */
    public static FacturacionVO getTypeAccount(long cuenta) {
        FacturacionVO doRet = new FacturacionVO();
        List lParams = new ArrayList();
        List lTmp = new ArrayList();
        lParams.add(Constants.ACTIV);
        lParams.add(Constants.REZAGO);
        lParams.add(new Long(cuenta));
        try {
            lTmp = 
DataAccessObject.select(GET_TYPE_ACCOUNT_SQL, lParams, null, new ConnectorVO());

            if (lTmp.size() > 0)
                doRet = FacturacionVO.buildFromDO((HashMap)lTmp.get(0));

        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return doRet;
    }

    /**
     * 
     * Inserta en la tabla de Request con status por pagar 
     * 
     * @param fRow Contiene los datos del folio generado antes de llamar la funcion (folio,cliente)
     * @param cuenta
     * @param con
     * @param user
     * @throws SQLException
     */
    public static void insertRequest(FoliosDO fRow, long cuenta, long motivoCancelacion, String comments,
                                     Connection con, 
                                     UserSession user) throws SQLException {

        RequestDO doRow = new RequestDO();
        Date dNow = new Timestamp(System.currentTimeMillis());

        try {
            doRow.setFolId(fRow.getFolId());
            doRow.setReqType(fRow.getReqType());
            doRow.setAccId(cuenta);
            doRow.setReqStatus(Constants.PORPAGAR);
            doRow.setClnId(fRow.getClnId());
            doRow.setCreatedDateTime(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setCreatedUser(user.getUserId());
            doRow.setLastUpdateUser(user.getUserId());
            doRow.setRcanId(motivoCancelacion);
            doRow.setCanComments(comments);
            RequestDAO.insert(doRow, con);
        } catch (SQLException e) {
            throw e;
        }
    }

    /**
     * 
     * Modifica un objeto del tipo MovementsDO para asignarle los datos que seran insertados en un registro de MOVEMENTS
     * No funciona para movimientos de cuentas, unicamente para folios
     * Los valores MovPrice,MovQuantity,MovApplyPeriod,ConId,MovSubtotal,MovPercentTax1,MovPercentTax2,
     * MovPercentTax3,MovAmountTax1,MovAmountTax2, MovAmountTax3,MovTotal deben haber sido asignados antes de llamar la funcion
     * 
     * @param voTmp Contiene los datos necesarios(precios,subsidios,consumo,etc.) para generar movimientos(cobros) a las cuentas de un determinado subsistema-sector   
     * @param movRow Objeto al cual se le asignaran todos los datos del movimiento 
     * @param folio Folio al cual se le asignara el movimiento
     * @param user
     
     */
    public static

    void generateMovements(FacturacionVO voTmp, MovementsVO movRow, long folio, 
                           UserSession user) {
        Date dNow = new Timestamp(System.currentTimeMillis());
        long consumo = (long)movRow.getMovQuantity();
        long topeConsumo = voTmp.getMaxConsumption();

        /*if (movRow.getMovsId() != Constants.STATUS_PAGADO) {

            //Esta condición es para saber a que movimientos se aplicaran los subsidios(si los tiene), si no se entrego el medidor siempre sera cobrado 
            if ((movRow.getMovDescription() == null || 
                 !movRow.getMovDescription().equals(Constants.RETIRO_MEDIDOR)) && 
                (movRow.getConId() != Constants.CON_ID_CANCELAR_CONTRATO || 
                 topeConsumo > 0 || 
                 voTmp.getTacId() == Constants.TAC_ID_CANCELACION_DE_IMPORTES_GOBIERNO)) {

                //CU-FACT-004 RN4.1 
                if (topeConsumo > 
                    0) { //Si el campo MAX_CONSUMPTION es mayor de cero quiere decir que es un empleado de EMPRESA
                    if (topeConsumo >= consumo) {
                        movRow.setMovSubsidyAmount(MovementsMngr.getPercentAmount(movRow.getMovSubtotal(), 
                                                                                  voTmp.getSubsidyPercentage()));
                        movRow.setSubsidyId(voTmp.getSubsidyId());
                        movRow.setMovsId(Constants.STATUS_SALDADO_POR_SUBSIDIO);
                    } else {
                        double subtotal = movRow.getMovSubtotal();
                        double descuento = subtotal * (topeConsumo / consumo);
                        movRow.setMovSubsidyAmount(descuento);
                        movRow.setSubsidyId(voTmp.getSubsidyId());
                    }
                }
                //CU-FACT-004 RN5.9 
                if (voTmp.getTacId() == Constants.TAC_ID_INSEN) {
                    if ((consumo < 51 && consumo >= 10) && 
                        !voTmp.getCongDescription().equals(Constants.REZAGO)) {
                        double descuento = 
                            MovementsMngr.getPercentAmount(movRow.getMovSubtotal(), 
                                                           voTmp.getSubsidyPercentage());
                        double subtotal = movRow.getMovSubtotal();
                        if ((subtotal - descuento) > movRow.getMinimumPrice())
                            movRow.setMovSubsidyAmount(descuento);
                        else
                            movRow.setMovSubsidyAmount(subtotal - 
                                                       movRow.getMinimumPrice());

                        movRow.setSubsidyId(voTmp.getSubsidyId());
                    }


                }
                //CU-FACT-004 RN5.13  
                if (voTmp.getTacId() == 
                    Constants.TAC_ID_CANCELACION_DE_IMPORTES_GOBIERNO) {
                    movRow.setMovSubsidyAmount(MovementsMngr.getPercentAmount(movRow.getMovSubtotal(), 
                                                                              voTmp.getSubsidyPercentage()));
                    movRow.setSubsidyId(voTmp.getSubsidyId());
                    movRow.setMovsId(Constants.STATUS_SALDADO_POR_SUBSIDIO);
                }

            }

        }*/

        movRow.setFolId(folio);
        movRow.setMovAmountDiscount(Constants.DEFAULT_0);
        movRow.setCreatedUser(user.getUserId());
        movRow.setLastUpdateUser(user.getUserId());
        movRow.setMovDate(dNow);
        movRow.setMovAmountPaid(Constants.DEFAULT_0);
        if (movRow.getMovsId() == 0)
            movRow.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
        movRow.setCreatedDateTime(dNow);
        movRow.setLastUpdateDateTime(dNow);

        //Recalculo Impuestos si la cuenta tiene subsidio
        if (movRow.getMovSubsidyAmount() > 0) {
            movRow.setMovAmountTax1(MovementsMngr.getPercentAmount(movRow.getMovSubtotal() - 
                                                                   movRow.getMovSubsidyAmount(), 
                                                                   movRow.getMovPercentTax1()));
            movRow.setMovAmountTax2(MovementsMngr.getPercentAmount(movRow.getMovSubtotal() - 
                                                                   movRow.getMovSubsidyAmount(), 
                                                                   movRow.getMovPercentTax2()));
            movRow.setMovAmountTax3(MovementsMngr.getPercentAmount(movRow.getMovSubtotal() - 
                                                                   movRow.getMovSubsidyAmount(), 
                                                                   movRow.getMovPercentTax3()));
            double total = 
                Math.rint((movRow.getMovSubtotal() - movRow.getMovSubsidyAmount() + 
                           movRow.getMovAmountTax1() + 
                           movRow.getMovAmountTax2() + 
                           movRow.getMovAmountTax3()) * 100) / 100;
            movRow.setMovTotal(total);
        }


    }

    private static final String TIPO_CLIENTE = 
        "SELECT CLN_TYPE FROM CLIENTS WHERE CLN_ID = ? ";

    /**Función encargada de obtener el tipo de cliente de un cliente
     * @param clnId es el dato que sirve como filtro
     * @return regresa el tipo de cliente de dicho cliente
     * @throws SQLException, si algún dato viene incorrecto, se manda una exepción
     */
    public static String getTipoCliente(long clnId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(clnId));
        List lTmp = 
            DataAccessObject.select(TIPO_CLIENTE, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("CLN_TYPE");
        } else
            return null;
    }


    private static final String GET_CLIENTE = 
        "	SELECT C.CLN_ID FROM CLIENTS C INNER JOIN FOLIOS F ON (C.CLN_ID = F.CLN_ID) " + 
        "	WHERE F.FOL_ID = ? ";

    /**Función encargada de obtener el cliente al que le corresponde un folio
     * @param folId es el dato que sirve como filtro para realizar la consulta
     * @return regresa el id del cliente
     * @throws SQLException, si algun dato viene incorrecto, se manda una exepción
     */
    public static long getCliente(long folId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(folId));
        List lTmp = 
            DataAccessObject.select(GET_CLIENTE, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("CLN_ID")).longValue();
        } else
            return 0;
    }


    /**
     * @autor Miguel Aguilar
     */
    private static final String GET_GIROS_FROM_TARIFA = 
        "SELECT IND_ID, IND_DESCRIPTION " + "FROM CAT_INDUSTRIES " + 
        "WHERE RTE_ID = ? AND IND_STATUS IN (?) " + "ORDER BY IND_ID";

    /**
     * @autor Miguel Aguilar
     * 
     * @param rte
     * @return
     * @throws SQLException
     */
    public static List getGirosFromTarifa(String rte) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(rte);
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        for (Iterator it = 
             DataAccessObject.select(GET_GIROS_FROM_TARIFA, lParams, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            CatGirosDO voTmp = 
                (CatGirosDO)CatGirosDO.buildFromDO((HashMap)it.next());
            lRet.add(voTmp);
        }
        return lRet;
    }


    /**	Query que se encarga de verificar si una cuenta posee saldo a favor
     */
    private static final String GET_ACC_SALDO_A_FAVOR = 
        "SELECT ACC_ID FROM PAYMENTS WHERE ACC_ID = ? AND PAYMENT_STATUS = ?";

    /**Función encargada de verificar si una cuenta posee saldo a favor
     * @param acc_id es el id de la cuenta
     * @return regresa 0 si la cuenta no tiene saldo a favor o la cuenta si posee saldo a favor
     * @throws SQLException si algún dato viene incorrecto, se manda una excepción
     */
    public static long getAccIdSaldoFavor(long acc_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(acc_id));
        lParams.add(new String(Constants.POR_APLICAR));
        List lTmp = 
            DataAccessObject.select(GET_ACC_SALDO_A_FAVOR, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("ACC_ID")).longValue();
        } else
            return 0;
    }

    /**Función encargada de counstruir listas con los servicios nuevos,activos e inactivos para cargarselos a la cuenta
     * @param sesion las listas se guardan temporalmente en la sesion hasta que el usuario guarde los cambios
     * @param user es el usuario de la aplicacion
     * @param lUpdatesFinal es la lista donde se guardan los servicios a inactivar
     * @param lInsertsFinal es la lista donde se guardan los servicios a agregar
     * @param forma es el objeto donde se leen los datos
     */
    public static void creaListaAccxConcepts(HttpSession sesion, 
                                             UserSession user, 
                                             List lUpdatesFinal, 
                                             List lInsertsFinal, 
                                             AdmonCuentasForm forma) {
        List lUpdates = new ArrayList();
        List lInserts = new ArrayList();
        long conId = 0;
        AccxConceptsDO doAccxCon = new AccxConceptsDO();
        List lAnterior = new ArrayList();
        List lActual = new ArrayList();
        if ((List)sesion.getAttribute("inspecciones.listavieja") != null)
            lAnterior = (List)sesion.getAttribute("inspecciones.listavieja");
        if ((List)sesion.getAttribute("inspecciones.listanueva") != null)
            lActual = (List)sesion.getAttribute("inspecciones.listanueva");
        for (Iterator i = lAnterior.iterator(); i.hasNext(); ) {
            doAccxCon = (AccxConceptsDO)i.next();
            conId = doAccxCon.getConId();
            int bandInactivos = 
                0; //bandera que valida si un servicio ha sido retirado de la cuenta
            for (int j = 0; j < lActual.size(); j++) {
                if (conId == Long.parseLong(lActual.get(j).toString())) {
                    bandInactivos = 
                            1; //el concepto no se quito por lo tanto lo dejamos igual
                }
            }
            if (bandInactivos == 
                0) { //si no la encontro se agrega a la lista de conceptos inactivos
                lUpdates.add(new Long(conId));
            }
        }
        long conIdlActual = 0;
        for (int j = 0; j < lActual.size(); j++) {
            conIdlActual = Long.parseLong(lActual.get(j).toString());
            int bandInsert = 
                0; //bandera que valida si se le va a agregar un nuevo servicio a la cuenta
            for (Iterator i = lAnterior.iterator(); i.hasNext(); ) {
                doAccxCon = (AccxConceptsDO)i.next();
                conId = doAccxCon.getConId();
                if (conIdlActual == conId) {
                    bandInsert = 
                            1; //el concepto ya existe por lo tanto no se agrega
                }
            }
            if (bandInsert == 0) {
                lInserts.add(new Long(conIdlActual)); //si no lo encontró lo agregamos a la lista de de inserciones
            }
        }

        Date dNow = new Timestamp(System.currentTimeMillis());

        for (int i = 0; i < lUpdates.size(); i++) {
            AccxConceptsDO doUpdates = new AccxConceptsDO();
            doUpdates.setAccId(Long.parseLong(forma.getAccId4e()));
            doUpdates.setConId(Long.parseLong(lUpdates.get(i).toString()));
            lUpdatesFinal.add(doUpdates);
        }

        for (int i = 0; i < lInserts.size(); i++) {
            AccxConceptsDO doInserts = new AccxConceptsDO();
            doInserts.setAccId(Long.parseLong(forma.getAccId4e()));
            doInserts.setConId(Long.parseLong(lInserts.get(i).toString()));
            doInserts.setCreatedDateTime(dNow);
            doInserts.setCreatedUser(user.getUserId());
            doInserts.setLastUpdateDateTime(dNow);
            doInserts.setLastUpdateUser(user.getUserId());
            doInserts.setAccxConStatus(Constants.ACTIV);
            lInsertsFinal.add(doInserts);
        }

    }

    /*private static final String GET_CARGOS_FOLIO_CONTRATO_SQL = 
        "SELECT FOL_ID  FROM MOVEMENTS WHERE FOL_ID = ? AND CON_ID IN (?,?) ";


    public static List getCargosFolioContrato(long folId) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(folId));
        lParams.add(new Long(Constants.CON_ID_DERECHOS_CONT_AGUA));
        lParams.add(new Long(Constants.CON_ID_DERECHOS_CONT_DREN));
        List lTmp = 
            DataAccessObject.select(GET_CARGOS_FOLIO_CONTRATO_SQL, lParams, 
                                    null, new ConnectorVO());
        if (lTmp.size() != 0) {

            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                lRet.add(ServiciosVO.buildFromDO((HashMap)i.next()));
            }

            return lRet;
        } else
            return null;
    }*/

    private static final String GET_CLIENTE_ANONIMO = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE ID = ? ";

    /**Funcion encargada de obtener el id del cliente, para clientes anonimos
     * @param id de la tabla de GENERAL_PARAMETERS 
     * @return regresa el valor del campo VALUE del id que se mando como parametro (400000 por omision)
     * @throws SQLException si algun dato viene incorrecto, se manda una exepcion
     */
    public static String getClienteAnonimo(long id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(id));
        List lTmp = 
            DataAccessObject.select(GET_CLIENTE_ANONIMO, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((String)(hmRow).get("VALUE"));
        } else
            return null;
    }
    
    private static final String GET_EXECUTE_CITY = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
    
    public static String getCityExecution() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.EXECUTE_CITY));
        List lTmp = DataAccessObject.select(GET_EXECUTE_CITY, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return (String)(hmRow).get("VALUE");
        } else
            return null;
    }

}
