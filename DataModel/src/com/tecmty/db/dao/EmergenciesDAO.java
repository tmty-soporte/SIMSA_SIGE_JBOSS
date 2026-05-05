package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.EmergenciesDO;
import com.tecmty.db.bean.EmergenciesVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class EmergenciesDAO extends DataAccessObject {
    
    private static final EmergenciesDO Emergencias = new EmergenciesDO();

    public EmergenciesDAO() {
    }
    /** Query mediante el cual se obtiene el número consecutivo de la inspección
     */
    private static final String GET_EMRID = 
        "SELECT SEQ_EMERGENCIES.NEXTVAL VAL FROM DUAL";
     
    /**Función encargada de obtener el consecutivo del número de inspección
     * @return
     * @throws SQLException
     */   
    public static long getEmrId() throws SQLException {
        return ((Double)(((HashMap)select(GET_EMRID, null, 
                                          new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }

   private static final String ALTASQL = "SELECT CLN.CLN_NAME||' '||CLN.CLN_LNAME_1||' '||CLN.CLN_LNAME_2 AS CLIENTE,CLN.CLN_ID,CLN_TEL, " + 
   "    CST.STT_EQUIV||' '||L.LOT_STREET||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) AS DOMICILIO" +  
   "    FROM ACCOUNTS ACC " + 
   "    INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID)   " + 
   "    LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID)" + 
   "    LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)  " + 
   "    LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID) " ;
   
    
    
    public static EmergenciesVO getEmergenciasCuentaVO(EmergenciesVO voFilter)throws SQLException{
        EmergenciesVO voRet = null;
        HashMap hmFilter = hmFilterCuenta(voFilter);
        List lTmp =
            select(ALTASQL,hmFilter,null,null,new ConnectorVO());
            if(lTmp.size() != 0){
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (EmergenciesVO)EmergenciesVO.buildFromDO(hmRow);
                
            }
            return voRet;
    }
    
    public static List select(EmergenciesDO doFilter, EmergenciesDO sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Emergencias, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(EmergenciesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(EmergenciesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(EmergenciesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Emergencias, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Emergencias, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(EmergenciesDO doNewVal, EmergenciesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
 
    private static HashMap hmFilterCuenta(EmergenciesVO voFilter){
        HashMap hmRet = new HashMap();
        EmergenciesVO doTmp = voFilter;
        if(doTmp.getAccId() > 0)
        hmRet.put("ACC_ID", new Long(doTmp.getAccId()));
        hmRet.put("ACC_STATUS", new String(Constants.ACTIV));
        return hmRet;
    }
    /**Función encargada de llenar el combo de los diferentes estatus por los que pasa una emergencia
     * @return regresa una lista de los elementos que se llenaron
     */
    public static List getEstatusEmergencias() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.TODO, Constants.TODO));
        lRet.add(new ComboBean(Constants.LLAMADA_AVANCES, 
                               Constants.LLAMADA_AVANCES));
        lRet.add(new ComboBean(Constants.LLAMADA_PENDIENTE, 
                               Constants.LLAMADA_PENDIENTE));
        lRet.add(new ComboBean(Constants.LLAMADA_SOLUCIONADA, 
                               Constants.LLAMADA_SOLUCIONADA));
        return lRet;
    }

    /**Query que se encarga de realizar una consulta de acuerdo a los parámetros de búsqueda solicitados.
     */
    private static final String EMERGENCIAS_VO_SQL = 
/*"SELECT EMR.EMR_ID,EMR.ACC_ID,EMR.LC_ID,EMR.LO_ID,EMR.EMR_CALLER,EMR.EMR_PHONE,EMR.PT_ID,EMR.EMR_ADDRESS,EMR.EMR_STREETS_BETWEEN,EMR.NT_ID,EMR.TCHN_ID,EMR.EMR_DATE,EMR.EMR_HOUR,EMR.EMR_TRUTH,EMR.EMR_COMMENTS,EMR.EMR_STATUS,EMR.CREATED_DATETIME,"+
        "U.LASTNAME1||' '||U.LASTNAME2||' '||U.NAME AS CREATED_USER,"+
        "EMR.LAST_UPDATE_DATETIME,EMR.LAST_UPDATE_USER,EMR.LT_ID,EMR.EMR_ARRIVAL_HOUR,EMR.EMR_DETECTION_HOUR,EMR.EMR_FINISH_HOUR,"+
        "EMR.EMR_SITUATION_COMMENTS,EMR.EMR_WORK_COMMENTS,EMR.EMR_OBSERVATION_COMMENTS,"+
        "( SELECT LO_DESCRIPTION FROM CAT_LEAK_ORIGIN LO WHERE LO.LO_ID = EMR.LO_ID) lo_description, "+
        "( SELECT LC_DESCRIPTION FROM CAT_LEAK_CLASS LC WHERE LC.LC_ID = EMR.LC_ID) lc_description, "+
        "(  SELECT PT_DESCRIPTION FROM CAT_PHONE_TYPE PT WHERE PT.PT_ID = EMR.PT_ID) pt_description, "+
        "(SELECT U.LASTNAME1||' '||U.LASTNAME2||' '||U.NAME AS NAME "+
            "FROM CAT_USERS U, TECHNICIANS TCHN "+
            "WHERE U.USER_ID = TCHN.USER_ID "+
            "AND TCHN.TCHN_STATUS ='ACTIVO' "+
            "AND TCHN.TCHN_ID = EMR.TCHN_ID) TECHNICIANS_NAME,"+
        "(SELECT NT_DESCRIPTION FROM CAT_NOTIFICATION_TYPE NT WHERE NT.NT_ID = EMR.NT_ID) nt_description "+
"FROM EMERGENCIES EMR "+
"INNER JOIN CAT_USERS U ON EMR.CREATED_USER = U.USER_ID ";*/
            "SELECT " +
            "EMR.EMR_ID,EMR.ACC_ID,EMR.LC_ID,EMR.LO_ID,EMR.EMR_CALLER,EMR.EMR_PHONE,EMR.PT_ID,EMR.EMR_ADDRESS,EMR.EMR_STREETS_BETWEEN," +
            "EMR.NT_ID,EMR.TCHN_ID,EMR.EMR_DATE,EMR.EMR_HOUR,EMR.EMR_TRUTH,EMR.EMR_COMMENTS,EMR.EMR_STATUS,EMR.CREATED_DATETIME,"+
            "EMR.LAST_UPDATE_DATETIME,EMR.LAST_UPDATE_USER,EMR.LT_ID,EMR.EMR_ARRIVAL_HOUR,EMR.EMR_DETECTION_HOUR,EMR.EMR_FINISH_HOUR,"+
            "EMR.EMR_SITUATION_COMMENTS,EMR.EMR_WORK_COMMENTS,EMR.EMR_OBSERVATION_COMMENTS,"+
            "( SELECT LO_DESCRIPTION FROM CAT_LEAK_ORIGIN LO WHERE LO.LO_ID = EMR.LO_ID) lo_description, " +
            "( SELECT LC_DESCRIPTION FROM CAT_LEAK_CLASS LC WHERE LC.LC_ID = EMR.LC_ID) lc_description, " +
            "(  SELECT PT_DESCRIPTION FROM CAT_PHONE_TYPE PT WHERE PT.PT_ID = EMR.PT_ID) pt_description, " +
            "(SELECT U.LASTNAME1||' '||U.LASTNAME2||' '||U.NAME AS NAME FROM CAT_USERS U, TECHNICIANS TCHN " +
            "WHERE U.USER_ID = TCHN.USER_ID AND TCHN.TCHN_STATUS ='ACTIVO' AND TCHN.TCHN_ID = EMR.TCHN_ID) TECHNICIANS_NAME, " +
            "(SELECT NT_DESCRIPTION FROM CAT_NOTIFICATION_TYPE NT WHERE NT.NT_ID = EMR.NT_ID) nt_description, " +
            "(SELECT u.lastname1 || ' ' || u.lastname2 || ' ' || u.NAME\n" + 
            "            FROM cat_users u\n" + 
            "           WHERE u.user_id = emr.created_user) CREATED_USER " +
            "FROM EMERGENCIES EMR ";


    /**Función que se encarga de realizar una búsqueda de acuerdo a los filtros establecidos
     * @param voFilter es el objeto que contiene los filtrados que se van a realizar
     * @param sOrder es el orden en que se mostraran los datos
     * @return regresa una lista de los elementos que correspan a la búsqueda solicitada
     * @throws com.tecmty.SCAException , si algun dato viene incorrecto, se manda una excepcion
     */
    public static List getEmergenciesVO(EmergenciesVO voFilter, 
                                        String sOrder) throws SCAException {
        String sSQL = EMERGENCIAS_VO_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sTmp;
        String sWhereAnd = "WHERE ";
        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "emr.acc_id = ? ";
            sWhereAnd = "AND ";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getEmrId();
        if (lTmp != 0) {
        if (voFilter.getEmrFinal() > 0) {
            lFilter.add(new Long(lTmp));
            lFilter.add(new Long(voFilter.getEmrFinal()));
            sSQL += sWhereAnd + "emr.emr_id BETWEEN ? AND ? ";
            sWhereAnd = "AND ";
        } else {
            sSQL += sWhereAnd + "emr.emr_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        }
        lTmp = voFilter.getLoId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "emr.lo_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getLcId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "emr.lc_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getPtId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "emr.pt_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getEmrCaller();
        if (sTmp != null) {
            sSQL += sWhereAnd + "emr.emr_caller = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        Date dTmp = voFilter.getEmrDate();
        if (dTmp != null) {
            if (voFilter.getFechaFinal() != null) {
                sSQL += sWhereAnd + "trunc(emr.emr_date) <= ? ";
                lFilter.add(voFilter.getFechaFinal());
                sSQL += "AND trunc(emr.emr_date) >= ? ";
                lFilter.add(dTmp);
                sWhereAnd = "AND ";
            } else {
                sSQL += sWhereAnd + "trunc(emr.emr_date) = ? ";
                lFilter.add(dTmp);
                sWhereAnd = "AND ";
            }
        }
        sTmp = voFilter.getEmrHour();
        if (sTmp != null) {
            sSQL += sWhereAnd + "emr.emr_hour = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getEmrStatus();
        if (sTmp != null) {
            sSQL += sWhereAnd + "emr.emr_status = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getEmrPhone();
        if (sTmp != null) {
            sSQL += sWhereAnd + "emr.emr_phone = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getNtId();
        if (lTmp != 0) {
            sSQL += sWhereAnd + "emr.nt_id = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getTechniciansName();
        if (sTmp != null) {
            sSQL += sWhereAnd + "emr.tchn_id = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        lTmp = voFilter.getEmrTruth();
        if (lTmp >= 0 ) {
            sSQL += sWhereAnd + "emr.emr_truth = ? ";
            lFilter.add(new Long(lTmp));
            sWhereAnd = "AND ";
        }
        sTmp = voFilter.getCreatedUser();
        if (sTmp != null) {
            sSQL += sWhereAnd + "emr.CREATED_USER = ? ";
            lFilter.add(new String(sTmp));
            sWhereAnd = "AND ";
        }
        
        if (sOrder != null) {
            sSQL += "order by " + sOrder;
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(EmergenciesVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }
    
    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        EmergenciesDO doTmp = (EmergenciesDO)doFilter;
        if (doTmp.getEmrId() > 0)
            hmRet.put("EM.EMR_ID", new Long(doTmp.getEmrId()));
        
        return hmRet;
    }
    
    /**Función encargada de realizar un filtrado por cuenta si es que se solicita
     * @param doFilter es el objeto que contiene el filtrado que se va a realizar
     * @return regresa un HashMap con lo que se realizara una búsqueda
     */
  
    
    public static EmergenciesVO getEmergenciasRow(EmergenciesDO doFilter) throws SQLException {
        HashMap hmFilter = do2hmFilter(doFilter);
        EmergenciesVO voRet = null;
        for (Iterator it = 
             select(ALTASQL, hmFilter, null, null, 
                    new ConnectorVO()).iterator(); it.hasNext(); ) {
            voRet = 
                    (EmergenciesVO)EmergenciesVO.buildFromDO((HashMap)it.next());
        }
        return voRet;
    }
    
    private static final String EDIT_EMERGENCIA = 
    "SELECT EM.EMR_ID, EM.EMR_STATUS, CLC.LC_ID, CLO.LO_ID, EM.EMR_CALLER, EM.EMR_PHONE, CPT.PT_ID, EM.EMR_ADDRESS, \n" + 
    " EM.EMR_STREETS_BETWEEN, CNT.NT_ID, TE.TCHN_ID, EM.EMR_DATE, EM.EMR_HOUR, EM.EMR_TRUTH, \n" + 
    " EM.EMR_COMMENTS, EM.EMR_STATUS, EM.LAST_UPDATE_DATETIME, EM.LAST_UPDATE_USER,\n" + 
    " DECODE(L.LOT_ID,NULL,NULL,(CST.STT_DESCRIPTION || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE))) AS DOMICILIO,\n" + 
    " (CLN.CLN_NAME || ' ' || CLN.CLN_LNAME_1 || ' ' || CLN.CLN_LNAME_2) AS CLIENTE, A.ACC_ID,\n" +
    " NVL(EM.EMR_ARRIVAL_HOUR,'00:00 AM') EMR_ARRIVAL_HOUR, " +
    " EM.LT_ID, NVL(EM.EMR_DETECTION_HOUR,'00:00 AM') EMR_DETECTION_HOUR, NVL(EM.EMR_FINISH_HOUR,'00:00 AM') EMR_FINISH_HOUR, " +
    " EM.EMR_SITUATION_COMMENTS, EM.EMR_WORK_COMMENTS, EM.EMR_OBSERVATION_COMMENTS,EM.CREATED_USER " + 
    " FROM EMERGENCIES EM\n" + 
    " LEFT JOIN ACCOUNTS A ON (EM.ACC_ID = A.ACC_ID)  \n" + 
    " LEFT JOIN CLIENTS CLN ON (A.CLN_ID = CLN.CLN_ID)\n" + 
    " LEFT JOIN LOTS L ON (A.LOT_ID = L.LOT_ID)\n" + 
    " LEFT JOIN CAT_LEAK_CLASS CLC ON (CLC.LC_ID = EM.LC_ID)  \n" + 
    " LEFT JOIN CAT_LEAK_ORIGIN CLO ON (CLO.LO_ID = EM.LO_ID)  \n" + 
    " LEFT JOIN CAT_PHONE_TYPE CPT ON (CPT.PT_ID = EM.PT_ID)  \n" + 
    " LEFT JOIN CAT_NOTIFICATION_TYPE CNT ON (CNT.NT_ID = EM.NT_ID)  \n" + 
    " LEFT JOIN TECHNICIANS TE ON (TE.TCHN_ID = EM.TCHN_ID)\n" + 
    " LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)\n" + 
    " LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)";
    
    public static EmergenciesVO getEditEmergenciasRow(EmergenciesDO doFilter) throws SQLException {
        HashMap hmFilter = do2hmFilter(doFilter);
        EmergenciesVO voRet = null;
        for (Iterator it = 
             select(EDIT_EMERGENCIA, hmFilter, null, null, 
                    new ConnectorVO()).iterator(); it.hasNext(); ) {
            voRet = 
                    (EmergenciesVO)EmergenciesVO.buildFromDO((HashMap)it.next());
        }
        return voRet;
    }        
}
