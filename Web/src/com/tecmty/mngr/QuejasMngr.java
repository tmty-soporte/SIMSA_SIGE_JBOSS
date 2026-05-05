package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ComplaintsDO;
import com.tecmty.db.bean.ComplaintsVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.TecnicosVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class QuejasMngr {

    private static Log log = LogFactory.getLog(QuejasMngr.class);

    public QuejasMngr() {
    }

    private static final String GET_SEG_MON_LLAMADA_SQL = 
        "SELECT VALUE, NAME FROM GENERAL_PARAMETERS WHERE NAME IN (?,?) ";

    public static List getGenerarSegMonLlamada(Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new String(Constants.SEG_MON_LLAMADA1));
        lParams.add(new String(Constants.SEG_MON_LLAMADA2));
        return DataAccessObject.select(GET_SEG_MON_LLAMADA_SQL, lParams, con, 
                                       new ConnectorVO());
    }

    public static List getSeguimientoSolicitudGeneralParameters(String rango1, 
                                                                String rango2) {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        lRet.add(new ComboBean("V_0_" + rango1, "0-" + rango1 + " DIAS"));
        lRet.add(new ComboBean("A_" + 
                               Long.toString((Long.parseLong(rango1) + 1)) + 
                               "_" + rango2, 
                               Long.parseLong(rango1) + 1 + "-" + rango2 + 
                               " DIAS"));
        lRet.add(new ComboBean("R_" + 
                               Long.toString((Long.parseLong(rango2) + 1)), 
                               "MAYORES A " + rango2 + " DIAS"));
        return lRet;
    }

    private static final String QUEJAS_BUSQUEDA_SQL =

    "SELECT C.CMPLS_ID, C.ACC_ID, C.CREATED_DATETIME,C.CMPLS_VISIT_DATE,C.CREATED_USER, CLN.CLN_NAME, CLN.CLN_LNAME_1, CLN.CLN_LNAME_2,    \n" + 
        "                CST.STT_EQUIV, L.LOT_STREET, L.LOT_STREET_NUM, L.LOT_INT_NUM, CRZ.RZN_NAME, L.LOT_ZIP_CODE,  \n" + 
        "                CT.CT_DESCRIPTION,   \n" + 
        "                CASE WHEN CCT.CMPT_DESCRIPTION IS NULL THEN   \n" + 
        "                          CCT.CMPT_DESCRIPTION       \n" + 
        "                          ELSE   \n" + 
        "                          ' / ' || CCT.CMPT_DESCRIPTION  \n" + 
        "                          END  \n" + 
        "                          CMPT_DESCRIPTION,  \n" + 
        "                CASE WHEN CCT2.CMPT2_DESCRIPTION IS NULL THEN   \n" + 
        "                          CCT2.CMPT2_DESCRIPTION  \n" + 
        "                          ELSE   \n" + 
        "                          ' / ' || CCT2.CMPT2_DESCRIPTION  \n" + 
        "                          END   \n" + 
        "                          CMPT2_DESCRIPTION,\n" + 
        "                (CASE WHEN CCT.CMPT_DESCRIPTION  = 'CANCELACION DE RAISER'  OR CCT.CMPT_DESCRIPTION = 'REUBICACION' OR CCT.CMPT_DESCRIPTION = 'TOMA NUEVA' \n" + 
        "                          THEN 'TRUE'\n" + 
        "                          ELSE   \n" + 
        "                           'FALSE'\n" + 
        "                          END)\n" + 
        "                          BAND,   \n" + 
        "                C.CMPLS_CALLER, C.CMPLS_ADDRESS, CD.DEPT_NAME, C.CMPLS_LEVEL, C.CMPLS_DESCRIPTION, C.CMPLS_STATUS,    \n" + 
        "                TRUNC(SYSDATE-C.CREATED_DATETIME) DIAS_ANTIGUEDAD,  \n" + 
        "                (SELECT U.LASTNAME1||' '||U.LASTNAME2||' '||U.NAME AS NAME   \n" + 
        "                    FROM CAT_USERS U,   \n" + 
        "                    TECHNICIANS TCHN   \n" + 
        "                    WHERE U.USER_ID = TCHN.USER_ID AND TCHN.TCHN_STATUS ='ACTIVO' AND TCHN.TCHN_ID = C.TCHN_ID) TECHNICIANS_NAME   \n" + 
        "                FROM COMPLAINTS C  \n" + 
        "                INNER JOIN ACCOUNTS A ON (A.ACC_ID = C.ACC_ID)   \n" + 
        "                INNER JOIN CLIENTS  CLN ON (A.CLN_ID = CLN.CLN_ID)   \n" + 
        "                LEFT JOIN  LOTS     L ON (A.LOT_ID = L.LOT_ID)   \n" + 
        "                LEFT JOIN  CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)   \n" + 
        "                LEFT JOIN  CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)   \n" + 
        "                LEFT JOIN  CAT_CALL_TYPE CT ON (CT.CT_ID = C.CT_ID)   \n" + 
        "                LEFT JOIN  CAT_COMPLAINT_TYPE CCT ON (CCT.CT_ID = C.CT_ID AND CCT.CMPT_ID = C.CMPT_ID)   \n" + 
        "                LEFT JOIN  CAT_COMPLAINT_TYPE_2 CCT2 ON (CCT2.CT_ID = C.CT_ID AND CCT2.CMPT_ID = C.CMPT_ID AND CCT2.CMPT2_ID = C.CMPT2_ID)   \n" + 
        "                LEFT JOIN  CAT_DEPARTMENTS CD ON (C.DEPT_ID = CD.DEPT_ID)   \n" + 
        "                WHERE 1=1   "; 

    public static List getConciliacionPlazas(ComplaintsVO voFilter) throws SCAException {
        String sSQL = QUEJAS_BUSQUEDA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        log.debug("-"+voFilter.getAfterUpdIns()+"<-");
        if(voFilter.getAfterUpdIns()==1){
            lFilter.add(new String(Constants.LLAMADA_PENDIENTE));
            lFilter.add(new String(Constants.LLAMADA_AVANCES));
            sSQL += " AND C.CMPLS_STATUS IN (?,?) ";
        }
        else{            
            if (voFilter.getAccId() > 0) {
                lFilter.add(new Long(voFilter.getAccId()));
                sSQL += "AND C.ACC_ID = ? ";
            }
            if (voFilter.getCmplsId() > 0 && voFilter.getCmplsIdFinal() > 0) {
                lFilter.add(new Long(voFilter.getCmplsId()));
                lFilter.add(new Long(voFilter.getCmplsIdFinal()));
                sSQL += "AND C.CMPLS_ID BETWEEN ? AND ? ";
            } else {
                if (voFilter.getCmplsId() > 0) {
                    lFilter.add(new Long(voFilter.getCmplsId()));
                    sSQL += "AND C.CMPLS_ID = ? ";
                }
            }
            if (voFilter.getCmplsStatus() != null) {
                lFilter.add(new String(voFilter.getCmplsStatus()));
                sSQL += "AND C.CMPLS_STATUS = ? ";
            }
            if (voFilter.getCtId() > 0) {
                lFilter.add(new Long(voFilter.getCtId()));
                sSQL += "AND C.CT_ID = ? ";
            }
            
            if (voFilter.getTechniciansName() >0) {
                lFilter.add(new Long(voFilter.getTechniciansName()));
                sSQL += "and c.tchn_id = ? ";
            }
            
            if (voFilter.getCreatedUser() != null) {
                lFilter.add(voFilter.getCreatedUser());
                sSQL += "and c.Created_User = ? ";
            }
            
            if (voFilter.getCmptId() > 0) {
                lFilter.add(new Long(voFilter.getCmptId()));
                sSQL += "AND C.CMPT_ID = ? ";
            }
            if (voFilter.getCmpt2Id() > 0) {
                lFilter.add(new Long(voFilter.getCmpt2Id()));
                sSQL += "AND C.CMPT2_ID = ? ";
            }
            if (voFilter.getNivelPrioridad() != null) {
                String sCadena = voFilter.getNivelPrioridad();
                String sColor = sCadena.split("_")[0];
                long rangoInicial = 0;
                long rangoFinal = 0;
                if ("V".equals(sColor) || "A".equals(sColor)) {
                    rangoInicial = Long.parseLong(sCadena.split("_")[1]);
                    rangoFinal = Long.parseLong(sCadena.split("_")[2]);
                    lFilter.add(new Long(rangoInicial));
                    lFilter.add(new Long(rangoFinal));
                    sSQL += 
                            "AND TRUNC(SYSDATE-C.CREATED_DATETIME) >= ? AND TRUNC(SYSDATE-C.CREATED_DATETIME) <= ? ";
                } else {
                    rangoInicial = Long.parseLong(sCadena.split("_")[1]);
                    lFilter.add(new Long(rangoInicial));
                    sSQL += "AND TRUNC(SYSDATE-C.CREATED_DATETIME) >= ? ";
                }
            }
            if (voFilter.getCreatedDatetime() != null) {
                if (voFilter.getFechaFinal() != null) {
                    lFilter.add(voFilter.getCreatedDatetime());
                    lFilter.add(voFilter.getFechaFinal());
                    sSQL += "AND TRUNC(C.CREATED_DATETIME) BETWEEN ? AND ? ";
                } else {
                    lFilter.add(voFilter.getCreatedDatetime());
                    sSQL += "AND TRUNC(C.CREATED_DATETIME) = ? ";
                }
            }
            if (voFilter.getCmplsVisitDate() != null) {
                if (voFilter.getFechaFinalV() != null) {
                    lFilter.add(voFilter.getCmplsVisitDate());
                    lFilter.add(voFilter.getFechaFinalV());
                    sSQL += "AND TRUNC(C.CMPLS_VISIT_DATE) BETWEEN ? AND ? ";
                } else {
                    lFilter.add(voFilter.getCreatedDatetime());
                    sSQL += "AND TRUNC(C.CMPLS_VISIT_DATE) = ? ";
                }
            }
            
            if (voFilter.getSubsistema() > 0) {
                lFilter.add(new Long(voFilter.getSubsistema()));
                sSQL += "AND L.SUB_ID = ? ";
            }
            if (voFilter.getSector() > 0) {
                lFilter.add(new Long(voFilter.getSector()));
                sSQL += "AND L.SEC_ID = ? ";
            }
    
            if (voFilter.getDeptId() != -1) {
    
                lFilter.add(new Long(voFilter.getDeptId()));
                sSQL += "AND C.DEPT_ID = ? ";
            }
        }
        sSQL += " ORDER BY CMPLS_ID DESC";
        try {
            for (Iterator i = 
                 DataAccessObject.select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(ComplaintsVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }

    private static final String QUEJAS_BUSQUEDA_ACCOUNT_ALTA_SQL = 
        "SELECT (CST.STT_DESCRIPTION || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE))\n" + 
        "AS DIRECCION, (CLN.CLN_NAME || ' ' || CLN.CLN_LNAME_1 || ' ' || CLN.CLN_LNAME_2) AS CLIENTE\n" + 
        "FROM ACCOUNTS ACC\n" + 
        "INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID) \n" + 
        "LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID)\n" + 
        "LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)\n" + 
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)\n" + 
        "WHERE 1=1";

    public static List getBusquedaAccount(ComplaintsVO voFilter) throws SCAException {
        String sSQL = QUEJAS_BUSQUEDA_ACCOUNT_ALTA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        if (voFilter.getAccId() > 0) {
            lFilter.add(new Long(voFilter.getAccId()));
            lFilter.add(new String(Constants.ACTIV));
            sSQL += "AND ACC.ACC_ID = ? AND ACC.ACC_STATUS = ? ";
        }
        try {
            for (Iterator i = 
                 DataAccessObject.select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(ComplaintsVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    private static final String GET_COMPLAINTS_SEQ = 
        "SELECT SEQ_COMPLAINTS.NEXTVAL VAL FROM DUAL ";

    public static long getComplaintsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_COMPLAINTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

    public static ComplaintsVO getQueja(String sIdQueja) throws SCAException {
        ComplaintsDO doTmp = new ComplaintsDO();
        doTmp.setCmplsId(Long.parseLong(sIdQueja));
        ComplaintsVO voRet = null;
        try {
            voRet = getQuejaRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    private static final String QUEJA_ROW_SQL = 
        "        SELECT C.CMPLS_ID, C.ACC_ID, C.CMPLS_CALLER, T.TCHN_ID,  \n" + 
        "        (CST.STT_DESCRIPTION || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE)) AS DIRECCION, \n" + 
        "        (CLN.CLN_NAME || ' ' || CLN.CLN_LNAME_1 || ' ' || CLN.CLN_LNAME_2) AS CLIENTE, C.CMPLS_VISIT_DATE, C.CMPLS_VISIT_HOUR, \n" + 
        "        C.CMPLS_DESCRIPTION, C.CT_ID, C.CMPT_ID, C.CMPT2_ID, C.LAST_UPDATE_USER, (CU.NAME || ' ' || CU.LASTNAME1 || ' ' || CU.LASTNAME2) AS USUARIO_MODIFICACION, (CU2.NAME || ' ' || CU2.LASTNAME1 || ' ' || CU2.LASTNAME2) AS USUARIO_CREACION,  \n" + 
        "        C.CMPLS_STREETS_BETWEEN, C.CMPLS_ADDRESS, C.CMPLS_LEVEL, C.CMPLS_STATUS, C.CMPLS_SOLUTION, C.DEPT_ID\n" + 
        "        FROM COMPLAINTS C \n" + 
        "        INNER JOIN ACCOUNTS ACC ON (C.ACC_ID = ACC.ACC_ID) \n" + 
        "        INNER JOIN CLIENTS CLN ON (ACC.CLN_ID = CLN.CLN_ID)\n " +
        "        LEFT JOIN TECHNICIANS T ON(C.TCHN_ID = T.TCHN_ID)\n" + 
        "        LEFT JOIN CAT_USERS CU ON (C.LAST_UPDATE_USER = CU.USER_ID) \n" + 
        "        LEFT JOIN CAT_USERS CU2 ON (C.CREATED_USER = CU2.USER_ID) \n" + 
        "        LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID) \n" + 
        "        LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID) \n" + 
        "        LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) \n" + 
        "        WHERE C.CMPLS_ID=?";

    public static ComplaintsVO getQuejaRow(ComplaintsDO doFilter) throws SQLException {
        ComplaintsVO voRet = new ComplaintsVO();
        List lFilter = new ArrayList();
        List lTmp = new ArrayList();
        lFilter.add(new Long(doFilter.getCmplsId()));
        for (Iterator it = 
             DataAccessObject.select(QUEJA_ROW_SQL, lFilter, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lTmp.add((ComplaintsVO.buildFromDO((HashMap)it.next())));
        }
        voRet = (ComplaintsVO)lTmp.get(0);
        return voRet;
    }

    private static final String UPDATE_COMPLAINTS_SQL = 
        "UPDATE COMPLAINTS SET ";

    public static int UpdateComplaints(ComplaintsDO doRow, 
                                       ComplaintsDO doFilter, 
                                       Connection con) throws SQLException {
        String sSQL = UPDATE_COMPLAINTS_SQL;
        List lParams = new ArrayList();
        sSQL += "DEPT_ID = ?, ";
        lParams.add(new Long(doRow.getDeptId()));
        sSQL += "CMPLS_CALLER = ?, ";
        lParams.add(new String(doRow.getCmplsCaller()));
        sSQL += "CMPLS_ADDRESS = ?, ";
        lParams.add(new String(doRow.getCmplsAddress()));
        if (doRow.getCmplsStreetsBetween() != null) {
            lParams.add(new String(doRow.getCmplsStreetsBetween()));
            sSQL += "CMPLS_STREETS_BETWEEN = ?, ";
        } else
            sSQL += "CMPLS_STREETS_BETWEEN = NULL, ";
        sSQL += "CMPLS_VISIT_DATE = ?, ";
        lParams.add(doRow.getCmplsVisitDate());
        sSQL += "CMPLS_VISIT_HOUR = ?, ";
        lParams.add(new String(doRow.getCmplsVisitHour()));
        if (doRow.getCmplsDescription() != null) {
            sSQL += "CMPLS_DESCRIPTION = ?, ";
            lParams.add(new String(doRow.getCmplsDescription()));
        } else
            sSQL += "CMPLS_DESCRIPTION = NULL, ";
        sSQL += "CT_ID = ?, ";
        lParams.add(new Long(doRow.getCtId()));
        sSQL += "CMPT_ID = ?, ";
        lParams.add(new Long(doRow.getCmptId()));
        if (doRow.getCmpt2Id() > 0) {
            lParams.add(new Long(doRow.getCmpt2Id()));
            sSQL += "CMPT2_ID = ?, ";
        } else
            sSQL += "CMPT2_ID = NULL, ";
        sSQL += "CMPLS_STATUS = ?, ";
        lParams.add(new String(doRow.getCmplsStatus()));
        sSQL += "LAST_UPDATE_DATETIME = ?, ";
        lParams.add(doRow.getLastUpdateDatetime());
        sSQL += "LAST_UPDATE_USER = ?, ";
        lParams.add(new String(doRow.getLastUpdateUser()));
        sSQL += "CMPLS_LEVEL = ?, ";
        lParams.add(new Long(doRow.getCmplsLevel()));
        sSQL += "TCHN_ID = ?, ";
        lParams.add(new Long(doRow.getTchnId()));

        if (doRow.getCmplsSolution() != null) {
            sSQL += "CMPLS_SOLUTION = ? ";
            lParams.add(new String(doRow.getCmplsSolution()));
        } else
            sSQL += "CMPLS_SOLUTION = NULL ";

        sSQL += "WHERE CMPLS_ID=? ";
        lParams.add(new Long(doFilter.getCmplsId()));

        int iRet = 
            DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        return iRet;
    }

    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";

    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    private static final String INSERT_KEY_VALUES = 
        "INSERT INTO REPORT_KEY_VALUES (KEY_VALUE, DTR_ID) VALUES (?, ?)";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();
    }

    public static String printQueja(List quejas_id, UserSession user, 
                                    Connection con) throws SQLException {
        long seq;
        String sTmp = "";
        sTmp = "USER_ID=" + user.getUserId();
        List lParam = new ArrayList();
        
        int resTmp = 0;
        boolean band = true;
        seq = getReportsSeq(con);
        lParam.add(new Long(seq));
        lParam.add(new String(sTmp));
        resTmp = 
                DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, 
                                               con, new ConnectorVO());
        for (Iterator i = quejas_id.iterator(); i.hasNext() && band; ) {
            List lParams2 = new ArrayList();
            lParams2.add(new Long(i.next().toString()));
            lParams2.add(new Long(seq));
            int res = 
                DataAccessObject.executeUpdate(INSERT_KEY_VALUES, lParams2, 
                                               con, new ConnectorVO());
            if (res == 0) {
                band = false;
            }
        }
        
        /* Se quito el try/catch de SQLException y se manda a su llamda
        if (band && resTmp == 1) {
            con.commit();
        } else {
            con.rollback();
        }
        */
        
        return Long.toString(seq);
    }
    
    private static String QUERY_TECNICOS_SQL = 
        "SELECT TCHN.TCHN_ID, (SELECT U.LASTNAME1||' '||U.LASTNAME2||' '||U.NAME AS NAME FROM CAT_USERS U " + 
        "WHERE U.USER_ID = TCHN.USER_ID) NAME " + 
        "FROM TECHNICIANS TCHN  WHERE TCHN.TCHN_STATUS ='ACTIVO'";

    /**
     * @return Regresa Una lista con los nombres de los tecnicos activos
     * @throws SQLException
     */
    public static List getTecnicosName() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_TECNICOS_SQL, null, "NAME", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("TCHN_ID")).longValue()), 
                              (String)hmTmp.get("NAME"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    private static String CREATED_USER_SQL = 
        "SELECT DISTINCT CREATED_USER FROM COMPLAINTS";

    /**
     * @return Regresa Una lista con los nombres de los usuarios que dieron de alta una emergencia
     * @throws SQLException
     */
    public static List getCreatedUser() throws SQLException {
        List lRet = new ArrayList();
        for (Iterator iterator = 
             DataAccessObject.select(CREATED_USER_SQL, null, "CREATED_USER", null, 
                                     new ConnectorVO()).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            ComboBean cbTmp = 
                new ComboBean((String)hmTmp.get("CREATED_USER"), 
                              (String)hmTmp.get("CREATED_USER"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
    
    private static String TECNICOS_SQL = 
        "SELECT T.TCHN_ID, T.USER_ID, C.NAME||' ' ||C.LASTNAME1||' '||C.LASTNAME2 NAME, T.TCHN_STATUS " + 
        "FROM CAT_USERS C INNER JOIN TECHNICIANS T ON (C.USER_ID = T.USER_ID) ";

    public static List getTecnicos() {
        String Sql = TECNICOS_SQL;
        String aWhere = "WHERE ";
        Sql += aWhere + "T.TCHN_STATUS = 'ACTIVO'";
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 DataAccessObject.select(Sql, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(TecnicosVO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }
    
    public static final String QUERY_GET_GARANTIA_INSTALACION = 
    "SELECT ADD_MONTHS(MM.MIC_INSTALATION_DATE, (\n" + 
    "            SELECT TO_NUMBER(VALUE) \n" + 
    "            FROM GENERAL_PARAMETERS GP\n" + 
    "            WHERE GP.NAME = 'M_GARANTIA_INST'\n" + 
    "        )\n" + 
    "    ) GARANTIA,\n" + 
    "(SELECT\n" + 
    "    ADD_MONTHS(MM.MIC_INSTALATION_DATE, (\n" + 
    "            SELECT TO_NUMBER(VALUE) \n" + 
    "            FROM GENERAL_PARAMETERS GP\n" + 
    "            WHERE GP.NAME = 'M_GARANTIA_CONV'\n" + 
    "    ))\n" + 
    "FROM \n" + 
    "    MICRO_MED MM\n" + 
    "    INNER JOIN CAT_COMPLAINT_TYPE_2 CMPT2\n" + 
    "        ON \n" + 
    "            MM.CT_ID = CMPT2.CT_ID AND\n" + 
    "            MM.CMPT_ID = CMPT2.CMPT_ID  AND\n" + 
    "            MM.CMPT2_ID = CMPT2.CMPT2_ID\n" + 
    "WHERE \n" + 
    "    MM.MIC_ID = (\n" + 
    "        SELECT MIN(MM2.MIC_ID)\n" + 
    "        FROM MICRO_MED MM2\n" + 
    "        WHERE\n" + 
    "            MM2.ACC_ID = ? AND\n" + 
    "            MM2.MIC_STATUS = ? AND\n" + 
    "            MM2.JOB_ID = ?\n" + 
    "    )\n" + 
    "  ) CONVERSION\n" +
    "FROM MICRO_MED MM\n" + 
    "WHERE MM.MIC_ID = (\n" + 
    "    SELECT MIN(MM2.MIC_ID)\n" + 
    "    FROM MICRO_MED MM2\n" + 
    "    WHERE\n" + 
    "        MM2.ACC_ID = ? AND\n" + 
    "        MM2.MIC_STATUS = ? AND\n" + 
    "        MM2.JOB_ID = ? \n" + 
    ")";
    
    public static List getGarantiaInstalacion(String accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(accId);
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.ORDEN_TRABAJO_INSTALACION_DL);
        lParams.add(accId);
        lParams.add(Constants.TERMINADA);
        lParams.add(Constants.ORDEN_TRABAJO_INSTALACION_DL);
        return DataAccessObject.select(QUERY_GET_GARANTIA_INSTALACION, lParams, null, new ConnectorVO());
    }
}
