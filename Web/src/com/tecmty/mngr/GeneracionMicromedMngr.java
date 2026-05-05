package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LecturesDO;
import com.tecmty.db.bean.LecturesVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.dao.LecturesDAO;
import com.tecmty.db.dao.MicromedicionDAO;
import com.tecmty.db.dao.SubSecDAO;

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


public class GeneracionMicromedMngr {
    private static Log log = LogFactory.getLog(GeneracionMicromedMngr.class);

    private static final String GET_SECTOR_CCC_SQL = 
        "SELECT DISTINCT SEC_ID FROM CAT_COMMERCIAL_CALENDAR WHERE CCC_VALIDATION = TRUNC(SYSDATE)";

    public static String getSectorCurrentPeriod() {
        String sector = "";
        try {
            List lTmp = 
                DataAccessObject.select(GET_SECTOR_CCC_SQL, null, new ConnectorVO());
            if (lTmp.size() > 0) {
                HashMap hmTmp = (HashMap)lTmp.get(0);
                sector = 
                        Long.toString(((Double)hmTmp.get("SEC_ID")).longValue());
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return sector;
    }

    private static final String GET_LECTURES_SQL = 
        "SELECT LEC.ACC_ID,LEC.CCAL_ID,LEC.LECT_LECTURE, " + 
        "nvl((select lect_lecture from lectures where ACC_ID = LEC.ACC_ID AND CCAL_ID = TO_CHAR(ADD_MONTHS(TO_DATE(CP.CCC_PERIOD,'YYYYMM'), -1),'YYYYMM')),0) LECT_LECTURE_2, " + 
        "LEC.LECT_CONSUMPTION,LEC.ANM_ID,ANM.ANM_DESCRIPTION,NVL(ANM.JOB_ID,0)JOB_ID,  " + 
        "NVL(ACC.MET_ID,'0')MET_ID,(select trunc(COND_END_DATE) from conditional where ACC_ID = LEC.ACC_ID AND TRUNC(COND_END_DATE) > TRUNC(SYSDATE)) COND_END_DATE,  " + 
        "LEC.ANM_INFO_1_ID,LEC.ANM_INFO_2_ID,ACC.ACC_AVERAGE_CONSUMPTION,(select due_months from due_system1 where acc_id = lec.acc_id) due_months,    " + 
        "acc.rte_id,acc.ind_id,acc.lot_id,acc.cln_id,lec.lect_date,acc.mbr_id,acc.acc_diameter " + 
        "FROM LECTURES LEC   " + 
        "INNER JOIN CURRENT_PERIOD CP ON (CP.CCC_PERIOD = LEC.CCAL_ID AND CP.SUB_ID = LEC.SUB_ID AND CP.SEC_ID = LEC.SEC_ID)   " + 
        "INNER JOIN SUB_X_SEC     SXS ON (SXS.SUB_ID = LEC.SUB_ID AND SXS.SEC_ID = LEC.SEC_ID)   " + 
        "INNER JOIN CAT_ANOMALIES ANM ON (ANM.ANM_ID = LEC.ANM_ID)   " + 
        "INNER  JOIN ACCOUNTS      ACC ON (ACC.ACC_ID = LEC.ACC_ID)   " + 
        "WHERE LEC.SUB_ID = ? AND LEC.SEC_ID = ? AND SXS.SXS_BILL_STATUS = ? " + 
        "ORDER BY LEC.ACC_ID";

    public static List getLecturesListVO(String subsistema, String sector) {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Long.parseLong(subsistema)));
        lParams.add(new Long(Long.parseLong(sector)));
        lParams.add(new String(Constants.GENERACION_DE_ORDENES_PARA_MICROMEDICION));


        try {
            for (Iterator i = 
                 DataAccessObject.select(GET_LECTURES_SQL, lParams, null, 
                                         new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(LecturesVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            log.error(e.getMessage());
        }


        return lRet;
    }

    public static MicromedicionDO ejecucion(LecturesVO voTmp, double consumo, 
                                            double consumoExcesivo, 
                                            UserSession user) {
        MicromedicionDO doRow = null;
        if (voTmp.getJobId() > 0) {
            doRow = reemplaza(voTmp, consumo, consumoExcesivo, user);
        }
        return doRow;

    }

    public static MicromedicionDO reemplaza(LecturesVO voTmp, double consumo, 
                                            double consumoExcesivo, 
                                            UserSession user) {
        long anomalia = voTmp.getAnmId();
        long anomaliaInfo1 = voTmp.getAnmInfo1();
        long anomaliaInfo2 = voTmp.getAnmInfo2();
        if (!voTmp.isCondicionada() && 
            !(anomaliaInfo1 == Constants.LIM_CORTADO_ANM_INFO_ID || 
              anomaliaInfo1 == Constants.CRITERIO_BALDIO_RUINA_ANM_INFO_ID || 
              anomaliaInfo1 == Constants.MEDIDOR_NUEVO_ANM_INFO_ID || 
              anomaliaInfo2 == Constants.LIM_CORTADO_ANM_INFO_ID || 
              anomaliaInfo2 == Constants.CRITERIO_BALDIO_RUINA_ANM_INFO_ID || 
              anomaliaInfo2 == Constants.MEDIDOR_NUEVO_ANM_INFO_ID) && 
            !(anomalia == Constants.SIN_MEDIDOR_ANM_ID && 
              (voTmp.getMetId().equals("0"))) && 
            !(anomalia == Constants.CONSUMO_EXCESIVO_ANM_ID && 
              consumo < consumoExcesivo)) {

            MicromedicionDO doRow = new MicromedicionDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setCreatedUser(user.getUserId());
            doRow.setOriginDep(user.getDepartment());
            doRow.setLastUpdateUser(user.getUserId());
            doRow.setInsertDate(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setCreatedDatetime(dNow);
            doRow.setAccId(voTmp.getAccId());
            doRow.setAnomaly(voTmp.getAnmId());
            doRow.setJobId(voTmp.getJobId());
            doRow.setStatus(Constants.PREORDEN);
            doRow.setMicLecture(voTmp.getLectLecture());
            doRow.setMicLastLecture(voTmp.getLectLecture2());
            doRow.setMicId(0);
            doRow.setHisAccDiameter(voTmp.getAccDiameter());
            doRow.setHisAverageConsumption(voTmp.getPromedioActual());
            doRow.setHisClnId(voTmp.getClnId());
            doRow.setHisIndId(voTmp.getIndId());
            doRow.setHisLecture(voTmp.getLectLecture());
            doRow.setHisLecturePrev(voTmp.getLectLecture2());
            doRow.setHisLectureDate(voTmp.getLectDate());
            doRow.setHisLotId(voTmp.getLotId());
            doRow.setHisMbrId(voTmp.getMbrId());
            doRow.setHisMetId(voTmp.getMetId());
            doRow.setHisRteId(voTmp.getRteId());

            return doRow;

        }
        return null;
    }

    public static DataObject variacion(LecturesVO voTmp, double consumo, 
                                       double consumoExcesivo, 
                                       HashMap hmJobAnm, UserSession user) {
        long anomalia = voTmp.getAnmId();
        if (consumo > 20) {
            if (consumo >= (voTmp.getPromedioActual() * 2)) {
                voTmp.setAnmId(Constants.CONSUMO_EXCESIVO_ANM_ID);
                anomalia = Constants.CONSUMO_EXCESIVO_ANM_ID;
                voTmp.setJobId(((Double)hmJobAnm.get(Long.toString(voTmp.getAnmId()))).longValue());
            }
        }
        if (anomalia != Constants.NORMAL_ANM_ID && 
            !(anomalia == Constants.SIN_MEDIDOR_ANM_ID && 
              (voTmp.getMetId().equals("0"))) && 
            !(anomalia == (Constants.CONSUMO_EXCESIVO_ANM_ID) && 
              consumo < consumoExcesivo)) {

            MicromedicionDO doRow = new MicromedicionDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setCreatedUser(user.getUserId());
            doRow.setOriginDep(user.getDepartment());
            doRow.setLastUpdateUser(user.getUserId());
            doRow.setInsertDate(dNow);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setCreatedDatetime(dNow);
            doRow.setAccId(voTmp.getAccId());
            doRow.setAnomaly(voTmp.getAnmId());
            doRow.setJobId(voTmp.getJobId());
            doRow.setStatus(Constants.PREORDEN);
            doRow.setMicLecture(voTmp.getLectLecture());
            doRow.setMicLastLecture(voTmp.getLectLecture2());
            doRow.setMicId(0);
            doRow.setHisAccDiameter(voTmp.getAccDiameter());
            doRow.setHisAverageConsumption(voTmp.getPromedioActual());
            doRow.setHisClnId(voTmp.getClnId());
            doRow.setHisIndId(voTmp.getIndId());
            doRow.setHisLecture(voTmp.getLectLecture());
            doRow.setHisLecturePrev(voTmp.getLectLecture2());
            doRow.setHisLectureDate(voTmp.getLectDate());
            doRow.setHisLotId(voTmp.getLotId());
            doRow.setHisMbrId(voTmp.getMbrId());
            doRow.setHisMetId(voTmp.getMetId());
            doRow.setHisRteId(voTmp.getRteId());

            return doRow;
        }
        return voTmp;
    }

    public static int generaMany(List lRowsMicro, List lRowsLect, 
                                 SubSecDO subsecRow, SubSecDO subsecFilter, 
                                 Connection conGlobal) throws SCAException {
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

            for (Iterator i = lRowsLect.iterator(); i.hasNext(); ) {

                LecturesDO doRow = (LecturesDO)i.next();
                LecturesDO doFilter = (LecturesDO)i.next();

                iRet += LecturesDAO.update(doRow, doFilter, conGlobal);
            }
            for (Iterator i = lRowsMicro.iterator(); i.hasNext(); ) {
                MicromedicionDO doRow = (MicromedicionDO)i.next();
                iRet += MicromedicionDAO.insert(doRow, conGlobal);
            }

            SubSecDAO.update(subsecRow, subsecFilter, conGlobal);

            conGlobal.commit();
        } catch (SQLException e) {
            log.error(e.getMessage());
            try {
                conGlobal.rollback();
            } catch (SQLException x) {
                log.error(x);
            }
            throw new SCAException(e);
        } finally {
            try {
                conGlobal.close();
            } catch (SQLException x) {
                log.error(x);
            }
        }
        return iRet;
    }
    private static final String GET_ANM_DESCRIPTION_SQL = 
        "SELECT ANM_ID,NVL(JOB_ID,0)JOB_ID FROM CAT_ANOMALIES ";

    /**
     * @return Regresa un HashMap con los Id´s de las anomalias como llave y el trabajo que tienen relacionado como valor
     */
    public static HashMap getJobIdAnomalies() {

        HashMap hmRet = new HashMap();
        try {
            for (Iterator iterator = 
                 DataAccessObject.select(GET_ANM_DESCRIPTION_SQL, null, 
                                         "JOB_ID", null, 
                                         new ConnectorVO()).iterator(); 
                 iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                hmRet.put(Long.toString(((Double)hmTmp.get("ANM_ID")).longValue()), 
                          (Double)hmTmp.get("JOB_ID"));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return hmRet;
    }
    private static final String GET_MICRO_MED_SQL = 
        "SELECT ACC_ID,MIC_ID,ANM.ANM_DESCRIPTION,MIC_STATUS,JOB.JOB_DESCRIPTION " + 
        "FROM MICRO_MED MM " + 
        "INNER JOIN CAT_ANOMALIES ANM ON (ANM.ANM_ID = MM.ANM_ID) " + 
        "INNER JOIN CAT_JOBS_MICRO JOB ON (JOB.JOB_ID = MM.JOB_ID) " + 
        "WHERE CREATED_DATETIME = TRUNC(SYSDATE) AND ACC_ID in( ? ";

    public static List getMicroMed(List lRegs) {
        List lParams = 
            new ArrayList(); // Parámetros para el query GET_MICRO_MED_SQL
        MicromedicionDO doRow = new MicromedicionDO();
        String query = GET_MICRO_MED_SQL;
        List lRet = new ArrayList();

        if (lRegs.size() > 0) {

            // Arma los querys con los parámetros necesarios
            for (int i = 0; i < lRegs.size(); i++) {
                doRow = (MicromedicionDO)lRegs.get(i);
                lParams.add(new Long(doRow.getAccId()));
                if (i > 0) {
                    query += ",? ";
                }

            }

            try {

                // Devuelven una lista con los datos que se encuentran en la BD 


                for (Iterator i = 
                     DataAccessObject.select(query + ")", lParams, null, 
                                             new ConnectorVO()).iterator(); 
                     i.hasNext(); )
                    lRet.add(MicromedicionVO.buildFromDO((HashMap)i.next()));

            } catch (SQLException e) {
                log.error(e.getMessage());
            }

        }
        return lRet;
    }

    private static final String MICRO_MED_NO_TERMINADA = 
        "SELECT ACC_ID FROM MICRO_MED WHERE mic_status NOT IN(?,?) AND ACC_ID IN( ";

    public static List getMicroMedNoTerminada(List lRegs) {
        List lParams = new ArrayList();
        MicromedicionDO doRow = new MicromedicionDO();
        String query = MICRO_MED_NO_TERMINADA;
        List lRet = new ArrayList();

        if (lRegs.size() > 0) {
            lParams.add(Constants.TERMINADA);
            lParams.add(Constants.CANCELADA);
            // Arma los querys con los parámetros necesarios
            for (int i = 0; i < lRegs.size(); i++) {
                doRow = (MicromedicionDO)lRegs.get(i);
                lParams.add(new Long(doRow.getAccId()));
                if (i == 0)
                    query += "?";
                else
                    query += ",?";
            }

            try {

                // Devuelven una lista con los datos que se encuentran en la BD 


                for (Iterator i = 
                     DataAccessObject.select(query + ") group by acc_id ", 
                                             lParams, null, 
                                             new ConnectorVO()).iterator(); 
                     i.hasNext(); )
                    lRet.add(MicromedicionDO.buildFromDO((HashMap)i.next()));

            } catch (SQLException e) {
                log.error(e.getMessage());
            }

        }
        return lRet;
    }


}

