package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class LecturesDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(LecturesDAO.class);
    private static final LecturesDO Lectures = new LecturesDO();

    public LecturesDAO() {
    }

    public static List select(LecturesDO doFilter, LecturesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Lectures, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(LecturesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(LecturesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(LecturesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Lectures, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Lectures, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(LecturesDO doNewVal, LecturesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    public static int insertMany(List lRows, HttpServletRequest request, 
                                 Connection conGlobal) throws SQLException {
        int iRet = 0;
        if (conGlobal == null)
            conGlobal = 
                    DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                                              Constants.PASSWORD, 
                                              Constants.DATASOURCE_NAME, 
                                              Constants.DATA_SOURCE_CONNECTION, 
                                              Constants.DRIVER);

        for (Iterator i = lRows.iterator(); i.hasNext(); ) {
            LecturesDO doRow = 
                (LecturesDO)DataObject.buildFromDO((LecturesVO)i.next(), 
                                                   new LecturesDO());
            for (Enumeration en = request.getParameterNames(); 
                 en.hasMoreElements(); ) {
                // Obtenemos el nombre de los objetos que contiene lectures.jsp
                String sTemp = en.nextElement().toString();
                // Solo nos interesan aquellos que empiecen con lecturistaError_ 
                // ya que son los combobox que contienen los nombres de los lecturistas correctos
                if (sTemp.indexOf("lecturistaError_") != -1) {
                    long lectIdTrue = 
                        Long.parseLong(request.getParameter(sTemp).toString());
                    long lectIdError = 
                        Long.parseLong(sTemp.replaceFirst("lecturistaError_", 
                                                          "").trim()); // Le quitamos el prefijo lecturistaError_ para obtener solamente el lecturista erroneo 
                    if (doRow.getRdrId() == lectIdError)
                        doRow.setRdrId(lectIdTrue);
                }
            }
            try {
                iRet += 
                        DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
                //conGlobal.commit();
            } catch (SQLException e) {
                if (e.getMessage().indexOf("ORA-00001") != -1) {
                    LecturesDO doFilter = new LecturesDO();
                    doFilter.setAccId(doRow.getAccId());
                    doFilter.setComercialCal(doRow.getComercialCal());
                    delete(doRow, doFilter, conGlobal, new ConnectorVO());
                    try {
                        DataAccessObject.insert(doRow, conGlobal, 
                                                new ConnectorVO());
                        //conGlobal.commit();
                    } catch (SQLException ex) {
                        log.error(ex.getMessage());
                        throw ex;
                        //conGlobal.rollback();
                    }
                } else {
                    //conGlobal.rollback();
                    throw e;
                }
            }

        }
        //conGlobal.close();
        return iRet;
    }

    /*private static String LECTURES_VO_SQL = 
        "SELECT LEC.ACC_ID,LEC.CCAL_ID,LEC.SUB_ID,LEC.SEC_ID,LEC.LECT_STATUS,RZN.RZN_TYPE_ID,LEC.ANM_ID,LEC.ANM_INFO_1_ID,  " + 
        "ACC.ACC_AVERAGE_CONSUMPTION,ACC.ACC_FIX_CONSUMPTION,ACC.ACC_SUGGESTED_CONSUMPTION,DMT.DMT_VALUE,AXC.CON_ID,  " + 
        "ACC.RTE_ID,SXS.SXS_BILL_STATUS,to_date(to_char(MIC.MIC_EXECUTION_DATE,'dd/mm/yyyy'),'dd/mm/yyyy') EXECUTION_DATE,MIC.MIC_LECTURE_METER_INS,MIC.MIC_LECTURE_METER_OUT,  " + 
        "LEC.LECT_LECTURE LECT_LECTURE  , LEC.LECT_CONSUMPTION, ANM.ANM_EQUIV ANM_DESCRIPTION,to_date(to_char(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE,  " + 
        "LEC2.LECT_LECTURE LECT_LECTURE_2,LEC2.LECT_CONSUMPTION LECT_CONSUMPTION_2,ANM2.ANM_EQUIV ANM_DESCRIPTION_2," + 
        "DECODE(LEC2.CCAL_ID,NULL,TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'),LEC2.CCAL_ID) CCAL_ID_2," + 
        "to_date(to_char(PP.LIM_INF_ANT,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE_2,  " + 
        "LEC3.LECT_LECTURE LECT_LECTURE_3,LEC3.LECT_CONSUMPTION LECT_CONSUMPTION_3,ANM3.ANM_EQUIV ANM_DESCRIPTION_3," + 
        "DECODE(LEC3.CCAL_ID,NULL,TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -2),'YYYYMM'),LEC3.CCAL_ID) CCAL_ID_3," +  
        "to_date(to_char(ACC.CREATED_DATETIME,'dd/mm/yyyy'),'dd/mm/yyyy') ACC_CREATED_DATETIME,TRUNC(PC.CCC_READ) - TRUNC(ACC.CREATED_DATETIME) NEW_ACC_DAYS_ANT,  " + 
        "CASE  WHEN TRUNC(ACC.CREATED_DATETIME) >= ( TRUNC(PC.CCC_READ) - GP.VALUE )   " + 
        "THEN TRUNC(SYSDATE)-TRUNC(ACC.CREATED_DATETIME) ELSE -1 END NEW_ACC_DAYS_ACT,GP.VALUE NEW_ACC_DAYS_LIM,GP2.VALUE MONTH_DAYS,LEC.FLAG_INVOICE," + 
        "acc.acc_diameter,acc.cln_id,(select due_months from due_months_account where acc_id = acc.acc_id) due_months," + 
        "acc.ind_id,acc.lot_id,acc.mbr_id,acc.met_id,acc.tac_id," + 
        "(select max(hmt_date) from his_meters where acc_id = acc.acc_id and met_id = acc.met_id and mbr_id = acc.mbr_id and mts_id = ? " + 
        "group by acc_id,met_id,mbr_id,mts_id)instalation_date " + 
        "FROM ACCOUNTS ACC   " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = ? AND CP.SEC_ID = ?)" + 
        "INNER JOIN LECTURES LEC   ON (LEC.ACC_ID = ACC.ACC_ID AND  LEC.CCAL_ID = CP.CCC_PERIOD)   " + 
        "LEFT  JOIN LECTURES LEC2  ON (LEC2.ACC_ID = ACC.ACC_ID AND LEC2.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'))   " + 
        "LEFT  JOIN LECTURES LEC3  ON (LEC3.ACC_ID = ACC.ACC_ID AND LEC3.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -2),'YYYYMM'))   " + 
        "INNER JOIN PREVIOUS_PERIOD    PP  ON (PP.SUB_ID = LEC.SUB_ID AND PP.SEC_ID = LEC.SEC_ID)   " + 
        "INNER JOIN CAT_COMMERCIAL_CALENDAR PC ON (PC.CCC_PERIOD = PP.CCC_PERIOD_ANT AND PC.SUB_ID = LEC.SUB_ID AND PC.SEC_ID = LEC.SEC_ID)      " + 
        "LEFT  JOIN GENERAL_PARAMETERS GP ON (GP.NAME = 'NEW_ACC_DAYS_LIM')   " + 
        "LEFT  JOIN GENERAL_PARAMETERS GP2 ON (GP2.NAME = 'MONTH_DAYS')   " + 
        "LEFT  JOIN CAT_ANOMALIES ANM   ON (ANM.ANM_ID =  LEC.ANM_ID)   " + 
        "LEFT  JOIN CAT_ANOMALIES ANM2  ON (ANM2.ANM_ID = LEC2.ANM_ID)   " + 
        "LEFT  JOIN CAT_ANOMALIES ANM3  ON (ANM3.ANM_ID = LEC3.ANM_ID)   " + 
        "INNER  JOIN CAT_DIAMETER DMT   ON (DMT.DMT_ID =  ACC.ACC_DIAMETER)   " + 
        "INNER JOIN SUB_X_SEC SXS   ON (SXS.SUB_ID =  LEC.SUB_ID AND SXS.SEC_ID = LEC.SEC_ID)   " + 
        "INNER JOIN LOTS LOT   ON (LOT.LOT_ID =  ACC.LOT_ID)   " + 
        "LEFT  JOIN CAT_RESIDENTIAL_ZONE RZN   ON (RZN.RZN_ID =  LOT.RZN_ID)    " + 
        "LEFT  JOIN (SELECT  ACC_ID,CON_ID FROM ACC_X_CONCEPT AXC WHERE CON_ID = ? AND ACC_X_CON_STATUS = ? ) AXC   ON (AXC.ACC_ID = LEC.ACC_ID)   " + 
        "LEFT  JOIN (SELECT MAX(MIC_ID)MIC_ID,MAX(MIC_EXECUTION_DATE),ACC_ID FROM MICRO_MED M INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID) " + 
        "            WHERE CJ.JOB_ID IN (?,?,?) AND MIC_STATUS = ? GROUP BY ACC_ID " + 
        "	    )MM   ON  (MM.ACC_ID = LEC.ACC_ID) " + 
        "LEFT JOIN MICRO_MED MIC ON (MIC.MIC_ID = MM.MIC_ID) ";

    public static List getLecturesListVO(String subsistema, 
                                         String sector) throws SCAException {
        String queryLectures = LECTURES_VO_SQL;
        queryLectures += 
                " WHERE LEC.SUB_ID = ? AND LEC.SEC_ID = ? AND LEC.CCAL_ID = CP.CCC_PERIOD ORDER BY ACC_ID";
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.MET_STATUS_INSTALADO));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Constants.CON_ID_AGUA_CLARIFICADA));
        lParams.add(new String(Constants.ACTIV));
        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        lParams.add(new Long(Constants.JOBID_CAMBIO_MED));
        lParams.add(new Long(Constants.JOBID_REINSTALA_MED));
        lParams.add(new String(Constants.TERMINADA));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));

        try {
            for (Iterator i = 
                 select(queryLectures, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(LecturesVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }*/
    
    private static final String LECTURES_VO_SQL = 
    /*"SELECT LEC.ACC_ID,LEC.CCAL_ID,LEC.SUB_ID,LEC.SEC_ID,LEC.LECT_STATUS,LEC.ANM_ID,LEC.ANM_INFO_1_ID," + 
    "(SELECT ACC_AVERAGE_CONSUMPTION FROM ACCOUNTS WHERE acc_id = lec.acc_id) ACC_AVERAGE_CONSUMPTION," + 
    "(SELECT SXS_BILL_STATUS FROM SUB_X_SEC SXS WHERE SUB_ID =  LEC.SUB_ID AND SEC_ID = LEC.SEC_ID)SXS_BILL_STATUS," + 
    "LEC.LECT_LECTURE LECT_LECTURE  , LEC.LECT_CONSUMPTION," + 
    "(SELECT ANM_EQUIV FROM CAT_ANOMALIES WHERE ANM_ID = LEC.ANM_ID) ANM_DESCRIPTION," + 
    "TO_DATE(TO_CHAR(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE," + 
    "LEC2.LECT_LECTURE LECT_LECTURE_2,LEC2.LECT_CONSUMPTION LECT_CONSUMPTION_2," + 
    "(SELECT ANM_EQUIV FROM CAT_ANOMALIES WHERE ANM_ID = LEC2.ANM_ID) ANM_DESCRIPTION_2," + 
    "DECODE(LEC2.CCAL_ID,NULL,TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'),LEC2.CCAL_ID) CCAL_ID_2," + 
    "TO_DATE(TO_CHAR((SELECT LIM_INF_ANT FROM PREVIOUS_PERIOD WHERE SUB_ID = LEC.SUB_ID AND SEC_ID = LEC.SEC_ID),'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE_2," + 
    "DECODE(LEC.CORRECTION_FACTOR,NULL,(SELECT CORRECTION_FACTOR FROM CALCULATION_PARAMETERS WHERE ccc_period = CP.CCC_PERIOD),LEC.CORRECTION_FACTOR) CORRECTION_FACTOR," + 
    "(SELECT CALORIFIC_POWER FROM CALCULATION_PARAMETERS WHERE ccc_period = CP.CCC_PERIOD) CALORIFIC_POWER," + 
    "LEC.FLAG_INVOICE, ACC.RTE_ID, CR.RTE_CORRECTION_FACTOR " + 
    "FROM LECTURES LEC " + 
    "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LEC.SUB_ID AND CP.SEC_ID = LEC.SEC_ID) " + 
    "LEFT  JOIN LECTURES LEC2  ON (LEC2.ACC_ID = LEC.ACC_ID AND LEC2.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'))";*/
    
    /*"    SELECT LEC.ACC_ID,LEC.CCAL_ID,LEC.SUB_ID,LEC.SEC_ID,LEC.LECT_STATUS,LEC.ANM_ID,LEC.ANM_INFO_1_ID, \n" + 
    "    (SELECT ACC_AVERAGE_CONSUMPTION FROM ACCOUNTS WHERE acc_id = lec.acc_id) ACC_AVERAGE_CONSUMPTION, \n" + 
    "    (SELECT SXS_BILL_STATUS FROM SUB_X_SEC SXS WHERE SUB_ID =  LEC.SUB_ID AND SEC_ID = LEC.SEC_ID)SXS_BILL_STATUS, \n" + 
    "    LEC.LECT_LECTURE LECT_LECTURE, LEC.LECT_CONSUMPTION,\n" + 
    "    to_date(to_char(MIC.MIC_EXECUTION_DATE,'dd/mm/yyyy'),'dd/mm/yyyy') EXECUTION_DATE,MIC.MIC_LECTURE_METER_INS,MIC.MIC_LECTURE_METER_OUT, \n" + 
    "    (SELECT ANM_EQUIV FROM CAT_ANOMALIES WHERE ANM_ID = LEC.ANM_ID) ANM_DESCRIPTION, \n" + 
    "    TO_DATE(TO_CHAR(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE, \n" + 
    "    DECODE(MIC.MIC_LECTURE_METER_INS,NULL,LEC2.LECT_LECTURE,MIC.MIC_LECTURE_METER_INS) LECT_LECTURE_2,LEC2.LECT_CONSUMPTION LECT_CONSUMPTION_2, \n" + 
    "    (SELECT ANM_EQUIV FROM CAT_ANOMALIES WHERE ANM_ID = LEC2.ANM_ID) ANM_DESCRIPTION_2, \n" + 
    "    DECODE(LEC2.CCAL_ID,NULL,TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'),LEC2.CCAL_ID) CCAL_ID_2, \n" + 
    "    TO_DATE(TO_CHAR((SELECT LIM_INF_ANT FROM PREVIOUS_PERIOD WHERE SUB_ID = LEC.SUB_ID AND SEC_ID = LEC.SEC_ID),'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE_2, \n" + 
    "    DECODE(LEC.CORRECTION_FACTOR,NULL,(SELECT CORRECTION_FACTOR FROM CALCULATION_PARAMETERS WHERE ccc_period = CP.CCC_PERIOD),LEC.CORRECTION_FACTOR) CORRECTION_FACTOR, \n" + 
    "    (SELECT CALORIFIC_POWER FROM CALCULATION_PARAMETERS WHERE ccc_period = CP.CCC_PERIOD) CALORIFIC_POWER, \n" + 
    "    LEC.FLAG_INVOICE, ACC.RTE_ID, CR.RTE_CORRECTION_FACTOR  \n" + 
    "    FROM LECTURES LEC  \n" + 
    "    INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LEC.SUB_ID AND CP.SEC_ID = LEC.SEC_ID)  \n" + 
    "    LEFT  JOIN LECTURES LEC2  ON (LEC2.ACC_ID = LEC.ACC_ID AND LEC2.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'))\n" + 
    "    LEFT  JOIN \n" + 
    "            (SELECT MAX(MIC_ID)MIC_ID,MAX(MIC_EXECUTION_DATE),ACC_ID FROM MICRO_MED M INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID)  \n" + 
    "                WHERE CJ.JOB_ID IN (?,?) AND MIC_STATUS = ? GROUP BY ACC_ID  \n" + 
    "            )MM   ON  (MM.ACC_ID = LEC.ACC_ID)  \n" + 
    "    LEFT JOIN MICRO_MED MIC ON (MIC.MIC_ID = MM.MIC_ID) " +
    "    INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = LEC.ACC_ID) " + 
    "    INNER JOIN CAT_RATES CR ON (CR.RTE_ID = ACC.RTE_ID) ";*/
    
    
    
    /*"        SELECT LEC.ACC_ID,LEC.CCAL_ID,LEC.SUB_ID,LEC.SEC_ID,LEC.LECT_STATUS,LEC.ANM_ID,LEC.ANM_INFO_1_ID,  \n" + 
    "        (SELECT ACC_AVERAGE_CONSUMPTION FROM ACCOUNTS WHERE acc_id = lec.acc_id) ACC_AVERAGE_CONSUMPTION,  \n" + 
    "        (SELECT SXS_BILL_STATUS FROM SUB_X_SEC SXS WHERE SUB_ID =  LEC.SUB_ID AND SEC_ID = LEC.SEC_ID)SXS_BILL_STATUS,  \n" + 
    "        LEC.LECT_LECTURE LECT_LECTURE, LEC.LECT_CONSUMPTION, \n" + 
    "        to_date(to_char(MIC.MIC_EXECUTION_DATE,'dd/mm/yyyy'),'dd/mm/yyyy') EXECUTION_DATE,MIC.MIC_LECTURE_METER_INS,MIC.MIC_LECTURE_METER_OUT,  \n" + 
    "        (SELECT ANM_EQUIV FROM CAT_ANOMALIES WHERE ANM_ID = LEC.ANM_ID) ANM_DESCRIPTION,  \n" + 
    "        TO_DATE(TO_CHAR(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE,  \n" + 
    "        MIC.MIC_LECTURE_METER_INS EST_LECT_INST, LEC2.LECT_LECTURE EST_LECT_ANT, DECODE(LEC2.LECT_LECTURE,NULL,'NO','SI') EST_CON_LECT_ANT, \n" +
    "        DECODE(MIC.MIC_LECTURE_METER_INS,NULL,LEC2.LECT_LECTURE,MIC.MIC_LECTURE_METER_INS) LECT_LECTURE_2,LEC2.LECT_CONSUMPTION LECT_CONSUMPTION_2,  \n" + 
    "        (SELECT ANM_EQUIV FROM CAT_ANOMALIES WHERE ANM_ID = LEC2.ANM_ID) ANM_DESCRIPTION_2,  \n" + 
    "        DECODE(LEC2.CCAL_ID,NULL,TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'),LEC2.CCAL_ID) CCAL_ID_2,  \n" + 
    "        TO_DATE(TO_CHAR((SELECT LIM_INF_ANT FROM PREVIOUS_PERIOD WHERE SUB_ID = LEC.SUB_ID AND SEC_ID = LEC.SEC_ID),'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE_2,  \n" + 
    "        DECODE(LEC.CORRECTION_FACTOR,NULL,(SELECT CORRECTION_FACTOR FROM CALCULATION_PARAMETERS WHERE ccc_period = CP.CCC_PERIOD),LEC.CORRECTION_FACTOR) CORRECTION_FACTOR,  \n" + 
    "        (SELECT CALORIFIC_POWER FROM CALCULATION_PARAMETERS WHERE ccc_period = CP.CCC_PERIOD) CALORIFIC_POWER,  \n" + 
    "        LEC.FLAG_INVOICE, ACC.RTE_ID, CR.RTE_CORRECTION_FACTOR, CR.RTE_PERCENT_CONSUMPTION    \n" + 
    "        FROM LECTURES LEC   \n" + 
    "        INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LEC.SUB_ID AND CP.SEC_ID = LEC.SEC_ID)   \n" + 
    "        LEFT  JOIN LECTURES LEC2  ON (LEC2.ACC_ID = LEC.ACC_ID AND LEC2.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM')) \n" + 
    "        LEFT  JOIN  \n" + 
    "                (\n" + 
    "                 SELECT MAX(MIC_ID)MIC_ID,MAX(MIC_EXECUTION_DATE) MIC_EXECUTION_DATE,ACC_ID FROM MICRO_MED M INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID)   \n" + 
    "                 WHERE CJ.JOB_ID IN (?,?) AND MIC_STATUS = ? \n" + 
    "                 AND MIC_EXECUTION_DATE \n" + 
    "                 BETWEEN (SELECT LIM_INF_ANT FROM PREVIOUS_PERIOD WHERE SUB_ID = ? AND SEC_ID =?) AND\n" + 
    "                         (SELECT LIM_SUP_ANT FROM PREVIOUS_PERIOD WHERE SUB_ID = ? AND SEC_ID =?)  \n" + 
    "                 GROUP BY ACC_ID      \n" + 
    "                )MM   ON  (MM.ACC_ID = LEC.ACC_ID)   \n" + 
    "        LEFT JOIN MICRO_MED MIC ON (MIC.MIC_ID = MM.MIC_ID)  \n" + 
    "        INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = LEC.ACC_ID)   \n" + 
    "        INNER JOIN CAT_RATES CR ON (CR.RTE_ID = ACC.RTE_ID) ";*/
    
    "SELECT   LEC.ACC_ID, LEC.CCAL_ID, LEC.SUB_ID, LEC.SEC_ID, LEC.LECT_STATUS, LEC.ANM_ID, LEC.ANM_INFO_1_ID,\n" + 
    "         (SELECT ACC_AVERAGE_CONSUMPTION\n" + 
    "            FROM ACCOUNTS\n" + 
    "           WHERE ACC_ID = LEC.ACC_ID) ACC_AVERAGE_CONSUMPTION, SXS.SXS_BILL_STATUS, LEC.LECT_LECTURE LECT_LECTURE,\n" + 
    "         LEC.LECT_CONSUMPTION, TO_DATE (TO_CHAR (MIC.MIC_EXECUTION_DATE, 'dd/mm/yyyy'), 'dd/mm/yyyy') EXECUTION_DATE,\n" + 
    "         MIC.MIC_LECTURE_METER_INS, MIC.MIC_LECTURE_METER_OUT, (SELECT ANM_EQUIV\n" + 
    "                                                                  FROM CAT_ANOMALIES\n" + 
    "                                                                 WHERE ANM_ID = LEC.ANM_ID) ANM_DESCRIPTION,\n" + 
    "         TO_DATE (TO_CHAR (CP.LIM_INF, 'dd/mm/yyyy'), 'dd/mm/yyyy') LECT_DATE, MIC.MIC_LECTURE_METER_INS EST_LECT_INST,\n" + 
    "         LEC2.LECT_LECTURE EST_LECT_ANT, DECODE (LEC2.LECT_LECTURE, NULL, 'NO', 'SI') EST_CON_LECT_ANT,\n" + 
    "         DECODE (MIC.MIC_LECTURE_METER_INS, NULL, LEC2.LECT_LECTURE, MIC.MIC_LECTURE_METER_INS) LECT_LECTURE_2,\n" + 
    "         LEC2.LECT_CONSUMPTION LECT_CONSUMPTION_2, (SELECT ANM_EQUIV\n" + 
    "                                                      FROM CAT_ANOMALIES\n" + 
    "                                                     WHERE ANM_ID = LEC2.ANM_ID) ANM_DESCRIPTION_2,\n" + 
    "         DECODE (LEC2.CCAL_ID,\n" + 
    "                 NULL, TO_CHAR (ADD_MONTHS (TO_DATE (CP.CCC_PERIOD, 'YYYYMM'), -1), 'YYYYMM'),\n" + 
    "                 LEC2.CCAL_ID\n" + 
    "                ) CCAL_ID_2,\n" + 
    "         TO_DATE (TO_CHAR ((SELECT LIM_INF_ANT\n" + 
    "                              FROM PREVIOUS_PERIOD\n" + 
    "                             WHERE SUB_ID = LEC.SUB_ID AND SEC_ID = LEC.SEC_ID), 'dd/mm/yyyy'),\n" + 
    "                  'dd/mm/yyyy') LECT_DATE_2,\n" + 
    "         DECODE (LEC.CORRECTION_FACTOR, NULL, CPA.CORRECTION_FACTOR, LEC.CORRECTION_FACTOR) CORRECTION_FACTOR,\n" + 
    "         CPA.CALORIFIC_POWER, LEC.FLAG_INVOICE, ACC.RTE_ID, CR.RTE_CORRECTION_FACTOR, CR.RTE_PERCENT_CONSUMPTION,\n" +
    "         ACC.CAC_ID \n" + 
    "    FROM LECTURES LEC INNER JOIN SUB_X_SEC SXS ON (SXS.SUB_ID = LEC.SUB_ID AND SXS.SEC_ID = LEC.SEC_ID)\n" + 
    "         INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LEC.SUB_ID AND CP.SEC_ID = LEC.SEC_ID)\n" + 
    "         LEFT JOIN LECTURES LEC2\n" + 
    "         ON (    LEC2.ACC_ID = LEC.ACC_ID\n" + 
    "             AND LEC2.CCAL_ID = TO_CHAR (ADD_MONTHS (TO_DATE (CP.CCC_PERIOD, 'YYYYMM'), -1), 'YYYYMM')\n" + 
    "            )\n" + 
    "         LEFT JOIN\n" + 
    "         (SELECT   MAX (MIC_ID) MIC_ID, MAX (MIC_EXECUTION_DATE) MIC_EXECUTION_DATE, ACC_ID\n" + 
    "              FROM MICRO_MED M INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID)\n" + 
    "             WHERE CJ.JOB_ID IN (?, ?, ?)\n" + 
    "               AND MIC_STATUS = ?\n" + 
    "               AND MIC_EXECUTION_DATE BETWEEN (SELECT LIM_INF_ANT\n" + 
    "                                                 FROM PREVIOUS_PERIOD\n" + 
    "                                                WHERE SUB_ID = ? AND SEC_ID = ?) AND (SELECT LIM_SUP_ANT\n" + 
    "                                                                                        FROM PREVIOUS_PERIOD\n" + 
    "                                                                                       WHERE SUB_ID = ? AND SEC_ID = ?)\n" + 
    "          GROUP BY ACC_ID) MM ON (MM.ACC_ID = LEC.ACC_ID)\n" + 
    "         LEFT JOIN MICRO_MED MIC ON (MIC.MIC_ID = MM.MIC_ID)\n" + 
    "         INNER JOIN ACCOUNTS ACC ON (ACC.ACC_ID = LEC.ACC_ID)\n" + 
    "         INNER JOIN CALCULATION_PARAMETERS CPA ON (CPA.CCC_PERIOD = CP.CCC_PERIOD AND CPA.INSYS_ID = SXS.INSYS_ID)\n" + 
    "         INNER JOIN CAT_RATES CR ON (CR.RTE_ID = ACC.RTE_ID)";
    
    public static List getLecturesListVO(String subsistema, 
                                         String sector) throws SCAException {
        String queryLectures = LECTURES_VO_SQL;
        queryLectures += 
                " WHERE LEC.SUB_ID = ? AND LEC.SEC_ID = ? AND LEC.CCAL_ID = CP.CCC_PERIOD ORDER BY ACC_ID";
        List lRet = new ArrayList();
        List lParams = new ArrayList();

        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        lParams.add(new Long(Constants.JOBID_CAMBIO_MED));
        lParams.add(new Long(Constants.JOBID_REINSTALA_MED));
        lParams.add(new String(Constants.TERMINADA));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));

        try {
            for (Iterator i = 
                 select(queryLectures, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(LecturesVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }

    /*private static String LECTURES_VO_SQL2 =

        "SELECT LEC.ACC_ID,LEC.CCAL_ID,LEC.SUB_ID,LEC.SEC_ID,LEC.LECT_STATUS,RZN.RZN_TYPE_ID,LEC.ANM_ID,LEC.ANM_INFO_1_ID,  " + 
        "ACC.ACC_AVERAGE_CONSUMPTION,ACC.ACC_FIX_CONSUMPTION,ACC.ACC_SUGGESTED_CONSUMPTION,DMT.DMT_VALUE,AXC.CON_ID,  " + 
        "ACC.RTE_ID,SXS.SXS_BILL_STATUS,to_date(to_char(MIC.MIC_EXECUTION_DATE,'dd/mm/yyyy'),'dd/mm/yyyy') EXECUTION_DATE,MIC.MIC_LECTURE_METER_INS,MIC.MIC_LECTURE_METER_OUT,  " + 
        "LEC.LECT_LECTURE LECT_LECTURE  , LEC.LECT_CONSUMPTION, ANM.ANM_EQUIV ANM_DESCRIPTION,to_date(to_char(CP.LIM_INF,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE,  " + 
        "LEC2.LECT_LECTURE LECT_LECTURE_2,LEC2.LECT_CONSUMPTION LECT_CONSUMPTION_2,ANM2.ANM_EQUIV ANM_DESCRIPTION_2," + 
        "DECODE(LEC2.CCAL_ID,NULL,TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'),LEC2.CCAL_ID) CCAL_ID_2," + 
        "to_date(to_char(PP.LIM_INF_ANT,'dd/mm/yyyy'),'dd/mm/yyyy') LECT_DATE_2,  " + 
        "LEC3.LECT_LECTURE LECT_LECTURE_3,LEC3.LECT_CONSUMPTION LECT_CONSUMPTION_3,ANM3.ANM_EQUIV ANM_DESCRIPTION_3," + 
        "DECODE(LEC3.CCAL_ID,NULL,TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -2),'YYYYMM'),LEC3.CCAL_ID) CCAL_ID_3," + 
        "to_date(to_char(ACC.CREATED_DATETIME,'dd/mm/yyyy'),'dd/mm/yyyy') ACC_CREATED_DATETIME,TRUNC(PC.CCC_READ) - TRUNC(ACC.CREATED_DATETIME) NEW_ACC_DAYS_ANT,  " + 
        "CASE  WHEN TRUNC(ACC.CREATED_DATETIME) >= ( TRUNC(PC.CCC_READ) - GP.VALUE )   " + 
        "THEN TRUNC(SYSDATE)-TRUNC(ACC.CREATED_DATETIME) ELSE -1 END NEW_ACC_DAYS_ACT,GP.VALUE NEW_ACC_DAYS_LIM,GP2.VALUE MONTH_DAYS,LEC.FLAG_INVOICE   " + 
        "FROM ACCOUNTS ACC   " + 
        "INNER JOIN LOTS LOT   ON (LOT.LOT_ID =  ACC.LOT_ID) " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.SUB_ID = LOT.SUB_ID AND CP.SEC_ID = LOT.SEC_ID) " + 
        "INNER JOIN LECTURES LEC   ON (LEC.ACC_ID = ACC.ACC_ID AND  LEC.CCAL_ID = CP.CCC_PERIOD)   " + 
        "LEFT  JOIN LECTURES LEC2  ON (LEC2.ACC_ID = ACC.ACC_ID AND LEC2.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM'))   " + 
        "LEFT  JOIN LECTURES LEC3  ON (LEC3.ACC_ID = ACC.ACC_ID AND LEC3.CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -2),'YYYYMM'))   " + 
        "INNER JOIN PREVIOUS_PERIOD    PP  ON (PP.SUB_ID = LEC.SUB_ID AND PP.SEC_ID = LEC.SEC_ID)   " + 
        "INNER JOIN CAT_COMMERCIAL_CALENDAR PC ON (PC.CCC_PERIOD = PP.CCC_PERIOD_ANT AND PC.SUB_ID = LEC.SUB_ID AND PC.SEC_ID = LEC.SEC_ID)      " + 
        "LEFT  JOIN GENERAL_PARAMETERS GP ON (GP.NAME = 'NEW_ACC_DAYS_LIM')   " + 
        "LEFT  JOIN GENERAL_PARAMETERS GP2 ON (GP2.NAME = 'MONTH_DAYS')   " + 
        "LEFT  JOIN CAT_ANOMALIES ANM   ON (ANM.ANM_ID =  LEC.ANM_ID)   " + 
        "LEFT  JOIN CAT_ANOMALIES ANM2  ON (ANM2.ANM_ID = LEC2.ANM_ID)   " + 
        "LEFT  JOIN CAT_ANOMALIES ANM3  ON (ANM3.ANM_ID = LEC3.ANM_ID)   " + 
        "INNER  JOIN CAT_DIAMETER DMT   ON (DMT.DMT_ID =  ACC.ACC_DIAMETER)   " + 
        "INNER JOIN SUB_X_SEC SXS   ON (SXS.SUB_ID =  LEC.SUB_ID AND SXS.SEC_ID = LEC.SEC_ID)   " + 
        "LEFT  JOIN CAT_RESIDENTIAL_ZONE RZN   ON (RZN.RZN_ID =  LOT.RZN_ID)    " + 
        "LEFT  JOIN (SELECT  ACC_ID,CON_ID FROM ACC_X_CONCEPT AXC WHERE CON_ID = ? AND ACC_X_CON_STATUS = ? ) AXC   ON (AXC.ACC_ID = LEC.ACC_ID)   " + 
        "LEFT  JOIN (SELECT MAX(MIC_ID)MIC_ID,MAX(MIC_EXECUTION_DATE),ACC_ID FROM MICRO_MED M INNER JOIN CAT_JOBS_MICRO CJ ON (CJ.JOB_ID = M.JOB_ID) " + 
        "            WHERE CJ.JOB_ID IN (?,?,?) AND MIC_STATUS = ? GROUP BY ACC_ID " + 
        "       )MM   ON  (MM.ACC_ID = LEC.ACC_ID) " + 
        "LEFT JOIN MICRO_MED MIC ON (MIC.MIC_ID = MM.MIC_ID) ";*/


    public static LecturesVO getAccountLecturesVO(long accId, String subsistema, String sector) throws SCAException {
        String queryLectures = LECTURES_VO_SQL;
        queryLectures += 
                " WHERE LEC.ACC_ID = ? AND LEC.CCAL_ID = CP.CCC_PERIOD ORDER BY ACC_ID";
        LecturesVO doRet = new LecturesVO();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.JOBID_INSTALA_MED));
        lParams.add(new Long(Constants.JOBID_CAMBIO_MED));
        lParams.add(new Long(Constants.JOBID_REINSTALA_MED));
        lParams.add(new String(Constants.TERMINADA));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new Long(accId));

        try {
            for (Iterator i = 
                 select(queryLectures, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                doRet = (LecturesVO)LecturesVO.buildFromDO((HashMap)i.next());
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return doRet;
    }

}
