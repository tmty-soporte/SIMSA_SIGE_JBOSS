package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HistoriasAutomaticasVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class HistoriasAutomaticasMngr {
    private static Log log = LogFactory.getLog(HistoriasAutomaticasMngr.class);

    public HistoriasAutomaticasMngr() {
    }
    private static String QUERY_CAT_RESIDENTIAL_ZONE_SQL = 
        "SELECT RZN_ID KEY,RZN_NAME || ' (' || RZN_ID || ')' VALUE FROM CAT_RESIDENTIAL_ZONE ORDER BY RZN_NAME";

    public static List getRznName() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_CAT_RESIDENTIAL_ZONE_SQL, null, 
                                         null, null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = 
                    Long.toString(((Double)hmTmp.get("KEY")).longValue());
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static String GET_TYPE_EMP = 
        "SELECT PAYMENT_FREQ_ID,EMP_TYPE FROM CAT_PAY_EMP WHERE PAYMENT_FREQ_ID > 0";

    public static List getTypeEmp() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(GET_TYPE_EMP, null, null, null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = 
                    Long.toString(((Double)hmTmp.get("PAYMENT_FREQ_ID")).longValue());
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("EMP_TYPE"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static String GET_CLASS_ACCOUNTS = 
        "SELECT CAC_ID,CAC_DESCRIPTION FROM CAT_CLASS_ACCOUNTS";

    public static List getClassAccount() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(GET_CLASS_ACCOUNTS, null, null, null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = 
                    Long.toString(((Double)hmTmp.get("CAC_ID")).longValue());
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("CAC_DESCRIPTION"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }


    private static String GET_SERVICES_CONCEPTS = 
        "SELECT CON_ID,CON_DESCRIPTION FROM CAT_CONCEPTS WHERE CON_TYPE = ? ";

    public static List getServicesConcepts() {
        List lRet = new ArrayList();
        try {
            List lParams = new ArrayList();
            lParams.add(new Long(Constants.CON_TYPE_SERVICIO));
            for (Iterator iterator = 
                 DataAccessObject.select(GET_SERVICES_CONCEPTS, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = 
                    Long.toString(((Double)hmTmp.get("CON_ID")).longValue());
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("CON_DESCRIPTION"));
                lRet.add(cbTmp);
            }
            lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static final String GET_HISTORIAS_AUTOMATICAS_SQL = 
        "SELECT ACC_ID,TITULAR,RZN_NAME,MET_ID,DUE_MONTHS,LOCALIZATION,TOTAL_ENERGY,LECT_LECTURE,RTE_DESCRIPTION,IND_DESCRIPTION,EMP_TYPE,CAC_DESCRIPTION,TOTAL_DUE_AMOUNT from (" + 
        "SELECT ACC_ID,TITULAR,RZN_NAME,MET_ID,DUE_MONTHS,LOCALIZATION,TOTAL_ENERGY,LECT_LECTURE,RTE_DESCRIPTION,IND_DESCRIPTION,EMP_TYPE,CAC_DESCRIPTION,TOTAL_DUE_AMOUNT " + 
        "FROM HISTORIAS_AUTOMATICAS " + "WHERE 1=1 ";

    public static List getHistoriasAutomaticas(HistoriasAutomaticasVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        String sSQL = GET_HISTORIAS_AUTOMATICAS_SQL;
        long lTmp = 0;
        double dTmp = 0;

        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            if (voFilter.getCuentaFinal() > 0) {
                lParams.add(new Long(lTmp));
                lParams.add(new Long(voFilter.getCuentaFinal()));
                sSQL += " AND ACC_ID BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND ACC_ID = ?";
                lParams.add(new Long(lTmp));
            }
        }

        lTmp = voFilter.getRznId();
        if (lTmp != -1) {
            if (voFilter.getColoniaFinal() > -1) {
                lParams.add(new Long(lTmp));
                lParams.add(new Long(voFilter.getColoniaFinal()));
                sSQL += " AND RZN_ID BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND RZN_ID = ?";
                lParams.add(new Long(lTmp));
            }
        }

        lTmp = voFilter.getDueMonths();
        if (lTmp >= 0) {
            if (voFilter.getMesesAdeudoFinal() > 0) {
                lParams.add(new Long(lTmp));
                lParams.add(new Long(voFilter.getMesesAdeudoFinal()));
                sSQL += " AND DUE_MONTHS BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND DUE_MONTHS = ?";
                lParams.add(new Long(lTmp));
            }
        }

        dTmp = voFilter.getTotalEnergy();
        if (dTmp != 0) {
            if (voFilter.getConsumoFinal() > 0) {
                lParams.add(new Double(dTmp));
                lParams.add(new Double(voFilter.getConsumoFinal()));
                sSQL += " AND TOTAL_ENERGY BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND TOTAL_ENERGY = ?";
                lParams.add(new Double(dTmp));
            }
        }

        if (voFilter.getSubId() > 0) {
            sSQL += "AND SUB_ID = ? ";
            lParams.add(new Long(voFilter.getSubId()));
        }

        if (voFilter.getSecId() > 0) {
            sSQL += "AND SEC_ID = ? ";
            lParams.add(new Long(voFilter.getSecId()));
        }

        if (voFilter.getLotBlock() != null) {
            sSQL += "AND LOT_BLOCK = ? ";
            lParams.add(new String(voFilter.getLotBlock()));
        }

        if (voFilter.getLotLot() != null) {
            sSQL += "AND LOT_LOT = ? ";
            lParams.add(new String(voFilter.getLotLot()));
        }

        if (voFilter.getLotFraction() != null) {
            sSQL += "AND LOT_FRACTION = ? ";
            lParams.add(new String(voFilter.getLotFraction()));
        }

        if (voFilter.getMetId() != null) {
            sSQL += "AND MET_ID = ? ";
            lParams.add(new String(voFilter.getMetId()));
        }

        if (voFilter.getMbrId() >= 0) {
            sSQL += "AND MBR_ID = ? ";
            lParams.add(new Long(voFilter.getMbrId()));
        }

        if (voFilter.getAccDiameter() >= 0) {
            sSQL += " AND ACC_DIAMETER = ? ";
            lParams.add(new Long(voFilter.getAccDiameter()));
        }

        if (voFilter.getMtypId() > 0) {
            sSQL += " AND MTYP_ID = ? ";
            lParams.add(new Long(voFilter.getMtypId()));
        }

        if (voFilter.getRteId() > 0) {
            sSQL += " AND RTE_ID = ? ";
            lParams.add(new Long(voFilter.getRteId()));
        }

        if (voFilter.getIndId() >= 0) {
            sSQL += " AND IND_ID = ? ";
            lParams.add(new Long(voFilter.getIndId()));
        }

        if (voFilter.getAnmId() >= 0) {
            sSQL += " AND ANM_ID = ? ";
            lParams.add(new Long(voFilter.getAnmId()));
        }
        /* if (voFilter.getConId() > 0) {
            sSQL += "AND CON_ID = ? ";
            lParams.add(new Long(voFilter.getConId()));
        }*/

        if (voFilter.getAccIdDeliveryAddress() > 0) {
            sSQL += " AND ACC_ID_DELIVERY_ADDRESS = ? ";
            lParams.add(new Long(voFilter.getAccIdDeliveryAddress()));
        }

        dTmp = voFilter.getImporte();
        if (dTmp != 0) {
            if (voFilter.getImporteFinal() > 0) {
                lParams.add(new Double(dTmp));
                lParams.add(new Double(voFilter.getImporteFinal()));
                sSQL += " AND TOTAL_DUE_AMOUNT BETWEEN ?";
                sSQL += " AND ? ";

            } else {
                sSQL += " AND TOTAL_DUE_AMOUNT = ?";
                lParams.add(new Double(dTmp));
            }
        }
        if (voFilter.getEmpTypeId() > 0) {
            sSQL += "AND EMP_TYPE_ID = ? ";
            lParams.add(new Long(voFilter.getEmpTypeId()));
        }

        if (voFilter.getCacId() >= 0) {
            sSQL += "AND CAC_ID = ? ";
            lParams.add(new Long(voFilter.getCacId()));
        }

        sSQL += "order by LOCALIZATION ) WHERE ROWNUM <= " + getMaxNumRegs();
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, getMaxNumRegs(), 
                                         new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lRet.add(HistoriasAutomaticasVO.buildFromDO(hmTmp));
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    public static int insertManyOTM(List lRowsMicro, 
                                    Connection conGlobal) throws SQLException {
        int iRet = 0;
        try {
            if (conGlobal == null)
                conGlobal = 
                        DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                               Constants.DO_SCHEMA, 
                                                               Constants.PASSWORD, 
                                                               Constants.DATASOURCE_NAME, 
                                                               Constants.DATA_SOURCE_CONNECTION, 
                                                               Constants.DRIVER);

            for (Iterator i = lRowsMicro.iterator(); i.hasNext(); ) {

                MicromedicionDO doRow = (MicromedicionDO)i.next();
                iRet += MicromedicionDAO.insert(doRow, conGlobal);
            }

            conGlobal.commit();
        } catch (SQLException e) {
            try {
                conGlobal.rollback();
            } catch (SQLException x) {
                log.error(x);
            }
            throw e;
        } finally {
            try {
                conGlobal.close();
            } catch (SQLException x) {
                log.error(x);
            }
        }
        return iRet;
    }

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";
    private static final String INSERT_REPORT_KEY_VALUES_SQL = 
        "INSERT INTO REPORT_KEY_VALUES VALUES(?,?)";

    public static String imprimeReporte(List lCuentas, UserSession user, 
                                        Connection con) throws SQLException {

        long seq;
        try {
            List lParams = new ArrayList();
            seq = GeneracionFacturacionMngr.getReportsSeq(con);
            lParams.add(new Long(seq));
            lParams.add(new String("USER_ID=" + user.getUserId()));
            DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParams, con, 
                                           new ConnectorVO());
            for (Iterator i = lCuentas.iterator(); i.hasNext(); ) {
                List lParam = new ArrayList();
                lParam.add(i.next());
                lParam.add(new Long(seq));
                DataAccessObject.executeUpdate(INSERT_REPORT_KEY_VALUES_SQL, 
                                               lParam, con, new ConnectorVO());
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
            throw e;
        }

        return Long.toString(seq);
    }

    public static List buildAccIdReports(FormBase form) {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String sTmp = ids[i];
            if (i == 0 || Long.parseLong(sTmp) != Long.parseLong(ids[i - 1]))
                lRet.add(new Long(Long.parseLong(sTmp)));
        }
        return lRet;
    }

    private static final String GET_MAX_NUM_REGS_SQL = 
        "SELECT NAME,VALUE FROM GENERAL_PARAMETERS GP WHERE NAME = 'MAX_NUM_REGS'";

    /**
     * Busca en la tabla de Parametros Generales el MAX_NUM_REGS
     * 
     * @return regresa el valor del MAX_NUM_REGS
     */
    public static int getMaxNumRegs() {
        double valor = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_MAX_NUM_REGS_SQL, null, new ConnectorVO());
            HashMap hmTmp = (HashMap)lTmp.get(0);
            valor = Double.parseDouble((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            log.error("Error al obtener el MAX_NUM_REGS", e);
        }

        return (int)valor;
    }

    /**
     * Query que busca el departamento del usuario
     */
    private static String QUERY_DEPARTMENT_SQL = 
        "SELECT CD.DEPT_NAME FROM CAT_USERS CU " + 
        "INNER JOIN CAT_DEPARTMENTS CD ON (CD.DEPT_ID = CU.DEPT_ID) " + 
        "WHERE USER_ID = ?";


    /**
     * @param UserId usuario que ingreso a la aplicacion
     * @return regresa si el usuario es despacho o no
     */
    public static String getDepartment(String UserId) {
        String department = "";
        List lParams = new ArrayList();
        lParams.add(new String(UserId));
        try {
            List lTmp = 
                DataAccessObject.select(QUERY_DEPARTMENT_SQL, lParams, null, 
                                        new ConnectorVO());
            if (lTmp.size() > 0)
                department = 
                        ((HashMap)lTmp.get(0)).get("DEPT_NAME").toString();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return department;
    }

    private static String GET_HIST_ACCOUNT = 
        "SELECT ACC.ACC_ID,ACC.LOT_ID HIS_LOT_ID,ACC.CLN_ID HIS_CLN_ID,ACC.RTE_ID HIS_RTE_ID,ACC.IND_ID HIS_IND_ID," + 
        " ACC.MET_ID HIS_MET_ID,decode(ACC.MBR_ID,NULL,-1,ACC.MBR_ID) HIS_MBR_ID,ACC.ACC_AVERAGE_CONSUMPTION HIS_AVERAGE_CONSUMPTION,ACC.ACC_DIAMETER HIS_ACC_DIAMETER," + 
        " (SELECT LECT_LECTURE FROM(" + 
        "  SELECT L.ACC_ID,L.CCAL_ID, L.LECT_CONSUMPTION CONSUMO, L.LECT_LECTURE " + 
        "  FROM LECTURES L " + "  WHERE LECT_STATUS not in (?,?) " + 
        "  ORDER BY CCAL_ID DESC ) WHERE ACC_ID = ACC.ACC_ID AND ROWNUM <= 1 " + 
        " )HIS_LECTURE," + " (SELECT last_lecture FROM(" + 
        "  SELECT L.ACC_ID,L.CCAL_ID, L.LECT_CONSUMPTION CONSUMO, L.LECT_LECTURE," + 
        "  (select lect_lecture from lectures where ACC_ID = l.ACC_ID AND CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(l.ccal_id,'YYYYMM'), -1),'YYYYMM')) last_lecture " + 
        "  FROM LECTURES L WHERE LECT_STATUS not in (?,?) ORDER BY CCAL_ID DESC) WHERE ACC_ID = ACC.ACC_ID AND ROWNUM <= 1" + 
        " )HIS_LECTURE_PREV," + " (SELECT LECT_DATE FROM(" + 
        "  SELECT L.ACC_ID,L.CCAL_ID, L.LECT_CONSUMPTION CONSUMO, L.LECT_LECTURE,L.LECT_DATE " + 
        "  FROM LECTURES L WHERE LECT_STATUS not in (?,?) ORDER BY CCAL_ID DESC) WHERE ACC_ID = ACC.ACC_ID AND ROWNUM <= 1" + 
        " ) HIS_LECTURE_DATE " + "FROM ACCOUNTS ACC where ACC.ACC_ID IN ( ? ";

    public static List getHistAccounts(List lTmp) throws SQLException {

        if (lTmp.size() > 0) {
            List lParams = new ArrayList();
            lParams.add(Constants.POR_VALIDAR);
            lParams.add(Constants.EN_INSPECCION);
            lParams.add(Constants.POR_VALIDAR);
            lParams.add(Constants.EN_INSPECCION);
            lParams.add(Constants.POR_VALIDAR);
            lParams.add(Constants.EN_INSPECCION);

            String sSQL = GET_HIST_ACCOUNT;
            for (int i = 0; i < lTmp.size(); i++) {
                lParams.add(new Long(((MicromedicionDO)lTmp.get(i)).getAccId()));
                if (i > 0) {
                    sSQL += ",? ";
                }
            }
            sSQL += ")";
            List lGet = new ArrayList();

            for (Iterator it = 
                 DataAccessObject.select(sSQL, lParams, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); ) {
                HashMap hmTmp = (HashMap)it.next();
                lGet.add((MicromedicionDO)MicromedicionDO.buildFromDO(hmTmp));
            }

            for (int j = lTmp.size() - 1; j >= 0; j--) {
                MicromedicionDO doTmp = (MicromedicionDO)lTmp.get(j);
                for (int i = 0; i < lGet.size(); i++) {
                    MicromedicionDO doTmp2 = (MicromedicionDO)lGet.get(i);
                    if (doTmp.getAccId() == doTmp2.getAccId()) {
                        doTmp.setHisAccDiameter(doTmp2.getHisAccDiameter());
                        doTmp.setHisAverageConsumption(doTmp2.getHisAverageConsumption());
                        doTmp.setHisClnId(doTmp2.getHisClnId());
                        doTmp.setHisIndId(doTmp2.getHisIndId());
                        doTmp.setHisLecture(doTmp2.getHisLecture());
                        doTmp.setHisLectureDate(doTmp2.getHisLectureDate());
                        doTmp.setHisLecturePrev(doTmp2.getHisLecturePrev());
                        doTmp.setHisLotId(doTmp2.getHisLotId());
                        doTmp.setHisRteId(doTmp2.getHisRteId());
                        doTmp.setHisMetId(doTmp2.getHisMetId());
                        if (doTmp2.getHisMbrId() > -1)
                            doTmp.setHisMbrId(doTmp2.getHisMbrId());

                    }
                }
            }

        }

        return lTmp;
    }
    
    private static String QUERY_TARIFAS = 
        "SELECT RTE_ID KEY, RTE_DESCRIPTION VALUE \n" + 
        "            FROM (SELECT RTE_ID, RTE_DESCRIPTION FROM CAT_RATES\n" + 
        "                  UNION\n" + 
        "                  SELECT NULL, 'TODOS' FROM DUAL)\n" + 
        "        ORDER BY RTE_ID DESC";
    public static List getTarifas() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_TARIFAS, null, 
                                         null, null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                Double tmps = (Double)hmTmp.get("KEY");
                long id = tmps.longValue();
                String key = String.valueOf(id);
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            //lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    
    private static String QUERY_PERIODOS = 
        "SELECT DISTINCT CCC_PERIOD KEY, CCC_PERIOD VALUE FROM CAT_COMMERCIAL_CALENDAR ORDER BY CCC_PERIOD";
    public static List getPeriodo() {
        List lRet = new ArrayList();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(QUERY_PERIODOS, null, 
                                         null, null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                String key = 
                    (String)hmTmp.get("KEY");
                ComboBean cbTmp = 
                    new ComboBean(key, (String)hmTmp.get("VALUE"));
                lRet.add(cbTmp);
            }
            //lRet.add(0, new ComboBean("-1", ""));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
}

