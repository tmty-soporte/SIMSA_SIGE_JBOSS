package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MicromedicionDO;
import com.tecmty.db.bean.MicromedicionVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class MicromedicionDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(MicromedicionDAO.class);
    private static final MicromedicionDO Micromedicion = new MicromedicionDO();

    /**
     * Estados validos de una orden de micromedicion
     */
    public

    MicromedicionDAO() {
    }

    public static List select(MicromedicionDO doFilter, 
                              MicromedicionDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Micromedicion, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(MicromedicionDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(MicromedicionDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(MicromedicionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Micromedicion, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Micromedicion, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(MicromedicionDO doNewVal, 
                             MicromedicionDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GET_MICID = 
        "SELECT SEQ_MICRO_MED.NEXTVAL VAL FROM DUAL";

    public static long getMicId() throws SQLException {
        return ((Double)(((HashMap)select(GET_MICID, null, 
                                          new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }
    private static final String MICROMEDICION_VO_SQL = /*INSTALATION_DATE*/
        "SELECT MIC_ID,MIC_STATUS,ACC_ID,TITULAR,ADRESS,RZN_NAME,ANM_DESCRIPTION,DUE_MONTHS,MIC_EXECUTION_DATE,MIC_INSTALATION_DATE,MIC_CONDITIONING_DATE from (" + 
        "SELECT MIC_ID,MIC_STATUS,ACC_ID,TITULAR,ADRESS,RZN_NAME,ANM_DESCRIPTION,DUE_MONTHS,MIC_EXECUTION_DATE,MIC_INSTALATION_DATE,MIC_CONDITIONING_DATE " + 
        "FROM MICRO_MED_SEARCH WHERE 1=1 ";

    public static List getMicromedicionVO(MicromedicionVO voFilter, 
                                          String sOrder) throws SCAException {
        //FALTA FECHA INSTALACION
        String sSQL = MICROMEDICION_VO_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        Date dTmp = null;
        String sTmp = null;
        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            sSQL += " AND ACC_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getMicId();
        if (lTmp != 0) {
            if (voFilter.getNotmFinal() == 0) {
                sSQL += " AND MIC_ID = ?";
                lFilter.add(new Long(lTmp));
            } else {
                lFilter.add(new Long(lTmp));
                lFilter.add(new Long(voFilter.getNotmFinal()));
                sSQL += " AND MIC_ID BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        dTmp = voFilter.getInsertDate();
        if (dTmp != null) {
            if (voFilter.getFechaAltaFinal() == null) {
                sSQL += " AND TRUNC(MIC_INSERT_DATE) = ?";
                lFilter.add(dTmp);
            } else {
                lFilter.add(dTmp);
                lFilter.add(voFilter.getFechaAltaFinal());
                sSQL += " AND TRUNC(MIC_INSERT_DATE) BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        dTmp = voFilter.getExecutionDate();
        if (dTmp != null) {
            if (voFilter.getFechaRealizacionFinal() == null) {
                sSQL += " AND TRUNC(MIC_EXECUTION_DATE) = ?";
                lFilter.add(dTmp);
            } else {
                lFilter.add(dTmp);
                lFilter.add(voFilter.getFechaRealizacionFinal());
                sSQL += " AND TRUNC(MIC_EXECUTION_DATE) BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        dTmp = voFilter.getInstalationDate();
        if (dTmp != null) {
            if (voFilter.getFechaInstFinal() == null) {
                sSQL += " AND TRUNC(MIC_INSTALATION_DATE) = ?";
                lFilter.add(dTmp);
            } else {
                lFilter.add(dTmp);
                lFilter.add(voFilter.getFechaInstFinal());
                sSQL += " AND TRUNC(MIC_INSTALATION_DATE) BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        lTmp = voFilter.getDueMonths();
        if (lTmp >= 0) {
            if (voFilter.getMesesAdeudoFinal() == 0) {
                sSQL += " AND DUE_MONTHS = ?";
                lFilter.add(new Long(lTmp));
            } else {
                lFilter.add(new Long(lTmp));
                lFilter.add(new Long(voFilter.getMesesAdeudoFinal()));
                sSQL += " AND DUE_MONTHS BETWEEN ?";
                sSQL += " AND ? ";
            }
        }
        sTmp = voFilter.getAccMetId();
        if (sTmp != null) {
            sSQL += " AND ACC_MET_ID = ?";
            lFilter.add(new String(sTmp));
        }
        lTmp = voFilter.getAccDmtId();
        if (lTmp != 0) {
            sSQL += " AND ACC_DMT_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        ///////////////
        lTmp = voFilter.getAccMtypId();
        if (lTmp != 0) {
            sSQL += " AND ACC_MTYP_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        ///////////////
        lTmp = voFilter.getOriginDep();
        if (lTmp != 0) {
            sSQL += " AND MIC_ORIGIN_DEP = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getRznId();
        if (lTmp != -1) {
            sSQL += " AND RZN_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getSubsistema();
        if (lTmp != 0) {
            sSQL += " AND SUB_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getSector();
        if (lTmp != 0) {
            sSQL += " AND SEC_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getAnomaly();
        if (lTmp >= 0) {
            sSQL += " AND ANM_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getJobId();
        if (lTmp != 0) {
            sSQL += " AND JOB_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getObsId();
        if (lTmp != 0) {
            sSQL += " AND OBS_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        sTmp = voFilter.getPlumber();
        if (sTmp != null) {
            sSQL += " AND MIC_PLUMBER = ?";
            lFilter.add(new String(sTmp));
        }
        lTmp = voFilter.getResult();
        if (lTmp != 0) {
            sSQL += " AND RES_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        sTmp = voFilter.getStatus();
        if (sTmp != null) {
            sSQL += " AND MIC_STATUS = ?";
            lFilter.add(sTmp);
        }
        lTmp = voFilter.getRteId();
        if (lTmp != 0) {
            sSQL += " AND RTE_ID = ?";
            lFilter.add(new Long(lTmp));
        }
        ////
        lTmp = voFilter.getMicConditioning();
        if (lTmp == 1) {
            sSQL += 
                    " AND TRUNC(MIC_CONDITIONING_DATE) IS NOT NULL AND TRUNC(SYSDATE) <=  TRUNC(MIC_CONDITIONING_DATE) ";
            //lFilter.add(dTmp);
        } else {
            if (lTmp == 0) {
                sSQL += 
                        " AND TRUNC(MIC_CONDITIONING_DATE) IS NULL OR TRUNC(SYSDATE) > TRUNC(MIC_CONDITIONING_DATE) ";
                //  lFilter.add(dTmp);
            }
        }
        ///
        /*if (sOrder != null) {
			sSQL += " order by " + sOrder;
		}*/
        sSQL += ") WHERE ROWNUM <= " + getMaxNumRegs();
        try {
            for (Iterator i = 
                 select(sSQL, lFilter, null, getMaxNumRegs(), new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(MicromedicionVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }

    public static List getEstatusMicromedicion() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        lRet.add(new ComboBean(Constants.POR_IMPRIMIR, 
                               Constants.POR_IMPRIMIR));
        lRet.add(new ComboBean(Constants.EN_CAMPO, Constants.EN_CAMPO));
        lRet.add(new ComboBean(Constants.CANCELADA, Constants.CANCELADA));
        lRet.add(new ComboBean(Constants.TERMINADA, Constants.TERMINADA));
        lRet.add(new ComboBean(Constants.PREORDEN, Constants.PREORDEN));
        lRet.add(new ComboBean(Constants.ACLARACIONES, 
                               Constants.ACLARACIONES));
        return lRet;
    }
    private static final String ACCOUNT_MICROMEDICION_VO_SQL = 
        "SELECT ACC_ID,ACC_MET_ID,CLN_ID,ACC_DIAMETER,RTE_ID,AVERAGE_CONSUMPTION, " + 
        "IND_ID,M1_LECT_LECTURE, M2_LECT_LECTURE, LECT_DATE, " + 
        "LOT_ID,DECODE(ACC_MBR_ID,NULL,-1,ACC_MBR_ID) ACC_MBR_ID,DMT_DESCRIPTION,ACC_MBR_DESCRIPTION,TITULAR,LOCALIZATION, " + 
        "RTE_DESCRIPTION,DUE_MONTHS,ADRESS,INSTALATION_DATE,ACC_SELLO_ID,ACC_SBR_ID,ACC_SBR_DESCRIPTION FROM MICRO_MED_ENTRY ";

    public static MicromedicionVO getMicromedicionCuentaVO(MicromedicionVO voFilter) throws SQLException {

        MicromedicionVO voRet = null;
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        List lTmp = 
            select(ACCOUNT_MICROMEDICION_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (MicromedicionVO)MicromedicionVO.buildFromDO(hmRow);
        }

        return voRet;
    }

    private static HashMap do2hmFilterCuenta(MicromedicionVO voFilter) {
        HashMap hmRet = new HashMap();
        MicromedicionVO doTmp = voFilter;
        if (doTmp.getAccId() > 0) {
            hmRet.put("ACC_ID", new Long(doTmp.getAccId()));
            hmRet.put("ACC_STATUS", new String(Constants.ACTIV));
        }
        return hmRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        MicromedicionDO doTmp = (MicromedicionDO)doFilter;
        if (doTmp.getMicId() > 0)
            hmRet.put("MIC_ID", new Long(doTmp.getMicId()));
        
        return hmRet;
    }

    private static final String NOTM_MICROMEDICION_VO_SQL =
        //MIC_CONDITIONING,
    "SELECT MIC_ID,ACC_ID,TITULAR,MIC_ORIGIN_DEP,MIC_CONDITIONING_DATE,MIC_CAPTURE_DATE,MIC_LECTURE_METER_OUT,DUE_MONTHS, " + 
    "ANM_ID,ANM_DESCRIPTION,JOB_ID,JOB_DESCRIPTION,JOB_FLAG,SUB_ID,SUB_NAME,SEC_ID,SEC_NAME,LOCALIZATION,ADRESS,DEPT_NAME," + 
    "ACC_MET_ID,ACC_MTS_DESCRIPTION,ACC_MTS_ID,ACC_DMT_ID,ACC_MBR_ID,MIC_INSTALATION_DATE,ACC_MBR_DESCRIPTION,MIC_METER_DIAMETER_INS,MIC_METER_DIAMETER_OUT,MIC_LECTURE_METER_INS, " + 
    "RTE_ID,RTE_DESCRIPTION,LECT_DATE,M1_LECT_LECTURE,M2_LECT_LECTURE,MIC_STATUS,MIC_SUGGESTED_AVERAGE,AVERAGE_CONSUMPTION,ACC_DMT_DESCRIPTION, ACC_MTYP_DESCRIPTION, " + 
    "LASTNAME1 || ' ' || LASTNAME2 || ' ' || NAME AS FONTANERO, " + 
    "OBS_ID,OBS_DESCRIPTION,MIC_SELLO_COMMENTS,MIC_METER_OUT,MIC_METER_INS,MIC_EXECUTION_DATE,MIC_FIX_CONSUMPTION,MIC_COMMENTS, " + 
    "INS_MBR_DESCRIPTION,OUT_MBR_DESCRIPTION, " + 
    "DMT_DESCRIPTION_INS,DMT_DESCRIPTION_OUT, " + 
    "MTS_ID_INS, MTS_DESCRIPTION_INS,MTS_DESCRIPTION_OUT, " + 
    "MTYP_DESCRIPTION_INS, MTYP_DESCRIPTION_OUT, CT_ID, CMPT_ID, CMPT2_ID, " +
    "RES_ID,RES_DESCRIPTION,CREATED_DATETIME,INS_SELLO_ID,INS_SBR_ID,INS_SBR_DESCRIPTION,STS_ID_INS,STS_DESCRIPTION_INS,STYP_ID_INS,STYP_DESCRIPTION_INS, ACC_SELLO_ID,ACC_SBR_ID,ACC_SBR_DESCRIPTION,ACC_SBR_STATUS,ACC_STS_ID,ACC_STS_DESCRIPTION,acc_styp_description,SELLOS_FLAG " + "FROM MICRO_MED_SEARCH ";

    public static MicromedicionVO getMicromedicionRow(MicromedicionDO doFilter) throws SQLException {
        HashMap hmFilter = do2hmFilter(doFilter);
        MicromedicionVO voRet = null;
        for (Iterator it = 
             select(NOTM_MICROMEDICION_VO_SQL, hmFilter, null, null, 
                    new ConnectorVO()).iterator(); it.hasNext(); ) {
            voRet = 
                    (MicromedicionVO)MicromedicionVO.buildFromDO((HashMap)it.next());
        }
        return voRet;
    }
    
    private static final String SELECTT_OTM = "SELECT  MAX(MIC_ID) AS MIC_ID FROM MICRO_MED  WHERE ACC_ID = ? AND JOB_ID = ? AND MIC_STATUS LIKE ? GROUP BY ACC_ID";
       public static List selectDateORMT(long accId) throws SQLException {
           List lParams = new ArrayList();
           lParams.add(new Long(accId));
           lParams.add(new Long(Constants.JOBID_RETIRA_MED));
           lParams.add(Constants.TERMINADA);
          return DataAccessObject.select(SELECTT_OTM, lParams, null, new ConnectorVO());      
          
       }

    private static final String EMPLEADO_VO_SQL = 
        "SELECT LASTNAME1,LASTNAME2,NAME AS EMPLEADO FROM CAT_USERS ";

    public static MicromedicionVO getnameUser(MicromedicionVO doFilter) throws SQLException {
        MicromedicionVO voRet = null;
        HashMap hmFilter = do2hmFilter(doFilter);
        List lTmp = 
            select(EMPLEADO_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (MicromedicionVO)MicromedicionVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    public static MicromedicionVO getMicromedicionNotmVO(MicromedicionVO doFilter) throws SQLException {
        MicromedicionVO voRet = null;
        HashMap hmFilter = do2hmFilter(doFilter);
        List lTmp = 
            select(NOTM_MICROMEDICION_VO_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (MicromedicionVO)MicromedicionVO.buildFromDO(hmRow);
        }
        return voRet;
    }
    private static final String GET_MICROMEDICION_JOB_VO_SQL = 
        "SELECT COUNT(1) CTA FROM MICRO_MED MM " + 
        "INNER JOIN CAT_JOBS_MICRO JM ON (MM.JOB_ID = JM.JOB_ID) " + 
        "WHERE MIC_ID = ? AND JM.JOB_DESCRIPTION = ? ";

    public static boolean estaEnPruebas(long lMicId) throws SQLException {
        boolean bRet = false;
        List lFilter = new ArrayList();
        lFilter.add(new Long(lMicId));
        lFilter.add(new String(Constants.JOB_DESCRIPTION_PRUEBAS));
        List lTmp = 
            select(GET_MICROMEDICION_JOB_VO_SQL, lFilter, null, new ConnectorVO());
        if (lTmp.size() != 0)
            bRet = 
((Double)((HashMap)lTmp.get(0)).get("CTA")).longValue() != 0;
        return bRet;
    }
    private static final String GET_STATUS_MEDIDOR_SQL = 
        "SELECT MTS_ID FROM CAT_METER_STATUS WHERE MTS_DESCRIPTION = ? ";

    public static long getEstatusMedidorEnPruebas() throws SQLException {
        /* String sRet = null;
	    List lFilter = new ArrayList();
	    lFilter.add(new String(Constants.JOB_DESCRIPTION_PRUEBAS));
	    List lTmp = select(GET_STATUS_MEDIDOR_SQL, null);
	    if (lTmp.size() != 0) sRet = (Long.toString(((Double)((HashMap)lTmp.get(0)).get("MTS_ID")).longValue()));
		return sRet;*/

        List lParams = new ArrayList();
        lParams.add(new String(Constants.JOB_DESCRIPTION_PRUEBAS));
        List lTmp = 
            DataAccessObject.select(GET_STATUS_MEDIDOR_SQL, lParams, null, 
                                    new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("MTS_ID")).longValue();
        } else
            return 0;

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

}
