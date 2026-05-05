package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatClaseFugaDO;
import com.tecmty.db.bean.CatOrigenFugaDO;
import com.tecmty.db.bean.CatTipoNotificacionDO;
import com.tecmty.db.bean.CatTipoTelefonoDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.EmergenciesDO;
import com.tecmty.db.bean.EmergenciesVO;
import com.tecmty.db.bean.TecnicosVO;
import com.tecmty.db.dao.EmergenciesDAO;
import com.tecmty.struts.form.EmergenciasForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class EmergenciesMngr {
    private static Log log = LogFactory.getLog(EmergenciesMngr.class);


    public static DataObject filter4FindCuenta(FormBase form) {
        EmergenciasForm forma = (EmergenciasForm)form;
        EmergenciesVO doRow = new EmergenciesVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    private static String CLASE_FUGA_SQL = 
        "SELECT LC_ID, LC_DESCRIPTION, LC_STATUS FROM CAT_LEAK_CLASS ";

    public static List getClaseFuga() {

        String Sql = CLASE_FUGA_SQL;
        String aWhere = "WHERE ";
        Sql += aWhere + "LC_STATUS = 'ACTIVO'";
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 DataAccessObject.select(Sql, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatClaseFugaDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static String ORIGEN_FUGA_SQL = 
        "SELECT LO_ID, LO_DESCRIPTION, LO_STATUS FROM CAT_LEAK_ORIGIN ";

    public static List getOrigenFuga() {
        String Sql = ORIGEN_FUGA_SQL;
        String aWhere = "WHERE ";
        Sql += aWhere + "LO_STATUS = 'ACTIVO'";
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 DataAccessObject.select(Sql, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatOrigenFugaDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

    private static String NOTIFICACION_SQL = 
        "SELECT NT_ID, NT_DESCRIPTION, NT_STATUS" + 
        " FROM CAT_NOTIFICATION_TYPE ";

    public static List getTipoNotificacion() {

        String Sql = NOTIFICACION_SQL;
        String aWhere = "WHERE ";
        Sql += aWhere + "NT_STATUS = 'ACTIVO'";
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 DataAccessObject.select(Sql, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatTipoNotificacionDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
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

    private static String TIPO_TELEFONO_SQL = 
        "SELECT PT_ID, PT_DESCRIPTION,PT_STATUS FROM CAT_PHONE_TYPE ";

    public static List getTelefono() {
        String Sql = TIPO_TELEFONO_SQL;
        String aWhere = "WHERE ";
        Sql += aWhere + "PT_STATUS = 'ACTIVO'";
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 DataAccessObject.select(Sql, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatTipoTelefonoDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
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
    private static String EMERGENCIAS_STATUS_SQL = 
        "SELECT ACC_ID, EMR_STATUS FROM EMERGENCIES " + 
        " WHERE (EMR_STATUS = ? OR EMR_STATUS = ? ) AND ACC_ID = ? ";

    public static boolean emergenciaStatusValidacion(long accId) {
       /* List lParams = new ArrayList();
        lParams.add(Constants.LLAMADA_PENDIENTE);
        lParams.add(Constants.LLAMADA_AVANCES);
        lParams.add(new Long(accId));
        boolean band = false;
        try {
            List lTmp = 
                DataAccessObject.select(EMERGENCIAS_STATUS_SQL, lParams, null, 
                                        new ConnectorVO());

            if (lTmp.size() != 0) {
                band = true;
            } else
                band = false;
        } catch (SQLException e) {
            log.error("Error al validar los estados de la emergencia, e");
        }
        return band;*/
        return false;
    }
    

     public static EmergenciesVO getEmergencias(String emrId) throws SCAException {
        EmergenciesVO doTmp = new EmergenciesVO();
        doTmp.setEmrId(Long.parseLong(emrId));//casting, cambiarlo a la hora de juntarlo para que acepte los ids con {}
        EmergenciesVO voRet = null;
        try {
            voRet = EmergenciesDAO.getEditEmergenciasRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }
    
    
public static EmergenciesDO getEmergenciesRows(EmergenciesVO voFilter)throws SCAException{
        EmergenciesVO doTmp = voFilter;
        if (doTmp != null) {
            EmergenciesDO doRow = new EmergenciesDO();
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setEmrId((doTmp.getEmrId()));
            doRow.setLastUpdateDatetime(doTmp.getLastUpdateDatetime());
            doRow.setCreatedDatetime(dNow);
            doRow.setEmrStatus(Constants.LLAMADA_PENDIENTE);
            doRow.setCreatedUser(doTmp.getCreatedUser());
            doRow.setLastUpdateUser(doTmp.getLastUpdateUser());
            if (doTmp.getAccId() > 0)
                doRow.setAccId(doTmp.getAccId());
            if (doTmp.getEmrAdress() != null)
                doRow.setEmrAdress(doTmp.getEmrAdress());
            if (doTmp.getEmrStreetsBetween() != null)
                doRow.setEmrStreetsBetween(doTmp.getEmrStreetsBetween());
            if (doTmp.getEmrPhone() != null)
                doRow.setEmrPhone(doTmp.getEmrPhone());
            if (doTmp.getEmrComments() != null)
                doRow.setEmrComments(doTmp.getEmrComments());
            if (doTmp.getLcId() > 0)
                doRow.setLcId(doTmp.getLcId());
            if (doTmp.getNtId() > 0)
                doRow.setNtId(doTmp.getNtId());
            if (doTmp.getTchnId() > 0)
                doRow.setTchnId(doTmp.getTchnId());
            if (doTmp.getLoId() > 0)
                doRow.setLoId(doTmp.getLoId());
            if (doTmp.getPtId() > 0)
                doRow.setPtId(doTmp.getPtId());
            if (doTmp.getEmrTruth() > 0)
                doRow.setEmrTruth(doTmp.getEmrTruth());
            if (doTmp.getEmrCaller() != null)
                doRow.setEmrCaller(doTmp.getEmrCaller());
            if (doTmp.getEmrHour() != null)
                doRow.setEmrHour(doTmp.getEmrHour());
            if ((doTmp.getEmrDate()) != null)
                doRow.setEmrDate(doTmp.getEmrDate());
                return doRow;
        }  else
        return null;                 
    }

    /**
     * @param voFilter Contiene los datos que se quieren actualizar en la tabla de Clientes
     * @return Regresa un ClientsDO que contiene el valor de los datos que se actulizaran 
     * @throws com.tecmty.SCAException
     */
    private static final String GET_ACC_ID = 

        " SELECT ACC_ID FROM ACCOUNTS WHERE ACC_ID = ? ";

    public static long getAccId(long accId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        List lTmp = 
            DataAccessObject.select(GET_ACC_ID, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("ACC_ID")).longValue();
        } else
            return 0;

    }
    
    private static final String GET_REPORTS_SEQ = 
        "SELECT SEQ_DT_REPORTS.NEXTVAL VAL FROM DUAL";
    
    private static final String INSERT_DT_REPORTS_SQL = 
        "INSERT INTO DT_REPORTS (DTR_ID, DTR_DESCRIPTION) VALUES (?, ?)";

    private static final String INSERT_KEY_VALUES = 
        "INSERT INTO REPORT_KEY_VALUES (KEY_VALUE, DTR_ID) VALUES (?, ?)";

    public static long getReportsSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_REPORTS_SEQ, con, new ConnectorVO()).get(0)).get("VAL"))).longValue();
    }
    
    public static String printQueja(List quejas_id, UserSession user, 
                                  Connection con) throws SQLException {
        long seq;
        String sTmp = "";
        sTmp = "USER_ID=" + user.getUserId();
        List lParam = new ArrayList();
        try {
            int resTmp = 0;
            boolean band = true;
            seq = getReportsSeq(con);
            lParam.add(new Long(seq));
            lParam.add(new String(sTmp));
            resTmp = DataAccessObject.executeUpdate(INSERT_DT_REPORTS_SQL, lParam, con, new ConnectorVO());
            for (Iterator i = quejas_id.iterator(); i.hasNext() && band; ) {
                List lParams2 = new ArrayList();
                lParams2.add(new Long(i.next().toString()));
                lParams2.add(new Long(seq));
                int res = DataAccessObject.executeUpdate(INSERT_KEY_VALUES, lParams2, con, new ConnectorVO());
                if (res == 0) {
                    band = false;
                }
            }
            if (band && resTmp == 1) {
                con.commit();
            } else {
                con.rollback();
            }
        } catch (SQLException e) {
            throw e;
        }
        return Long.toString(seq);
    }
    
     private static final String UPDATE_EMERGENCIES = 
    "UPDATE EMERGENCIES SET ";
    
    public static int UpdateEmergencies(EmergenciesDO doRow, EmergenciesDO doFilter, Connection con) throws SQLException {
        String sSQL= UPDATE_EMERGENCIES;
        List lParams = new ArrayList();        
        if(doRow.getLcId()>0){
            sSQL+= "LC_ID = ?, ";
            lParams.add(new Long(doRow.getLcId()));
        }
        else
            sSQL+= "LC_ID = NULL, ";
        if(doRow.getLoId()>0){
            sSQL+= "LO_ID = ?, ";
            lParams.add(new Long(doRow.getLoId()));
        }
        else
            sSQL+= "LO_ID=NULL, ";
        sSQL+= "EMR_CALLER = ?, ";
        lParams.add(new String(doRow.getEmrCaller()));    
        if(doRow.getEmrPhone()!=null){
            sSQL+= "EMR_PHONE = ?, ";
            lParams.add(new String(doRow.getEmrPhone()));
        }
        else
            sSQL+= "EMR_PHONE = NULL, ";
        if(doRow.getPtId()>0){
            sSQL+= "PT_ID = ?, ";
            lParams.add(new Long(doRow.getPtId()));
        }
        else
            sSQL+= "PT_ID = NULL, ";
        sSQL+= "EMR_ADDRESS = ?, ";   
        lParams.add(new String(doRow.getEmrAdress()));
        if(doRow.getEmrStreetsBetween()!=null){
            sSQL+= "EMR_STREETS_BETWEEN = ?, ";
            lParams.add(new String(doRow.getEmrStreetsBetween()));
        }
        else
            sSQL+= "EMR_STREETS_BETWEEN = NULL, ";
        if(doRow.getCreatedUser()!=null){
            sSQL+= "CREATED_USER = ?, ";
            lParams.add(new String(doRow.getCreatedUser()));
        }
        if(doRow.getNtId()>0){        
            sSQL+= "NT_ID = ?, ";
            lParams.add(new Long(doRow.getNtId()));
        }
        else
            sSQL+= "NT_ID = NULL, ";
        if(doRow.getTchnId()>0){
            sSQL+= "TCHN_ID = ?, ";
            lParams.add(new Long(doRow.getTchnId()));
        }
        else
            sSQL+= "TCHN_ID = NULL, ";
        
        //Se le da formato a la fecha
        log.debug("Fecha Update Emergencias: " + Constants.DATE_FORMAT.format( doRow.getEmrDate() ));
        sSQL+= "EMR_DATE = TO_DATE (? , 'DD/MM/YYYY'), ";
        lParams.add(  Constants.DATE_FORMAT.format( doRow.getEmrDate() )  );
        
        sSQL+= "EMR_HOUR = ?, ";
        lParams.add(new String(doRow.getEmrHour()));
        sSQL+= "EMR_TRUTH = ?, ";
        lParams.add(new Long(doRow.getEmrTruth()));
        if(doRow.getEmrComments()!=null){
            sSQL+= "EMR_COMMENTS = ?, ";
            lParams.add(new String(doRow.getEmrComments()));
        }
        else
            sSQL+= "EMR_COMMENTS = NULL, ";
        
        if(doRow.getLtId()>0){
            sSQL+= "LT_ID = ?, ";
            lParams.add(new Long(doRow.getLtId()));
        }
        else
            sSQL+= "LT_ID = NULL, ";
        sSQL+= "EMR_ARRIVAL_HOUR = ?, ";
        lParams.add(new String(doRow.getEmrArrivalHour()));
        sSQL+= "EMR_DETECTION_HOUR = ?, ";
        lParams.add(new String(doRow.getEmrDetectionHour()));
        sSQL+= "EMR_FINISH_HOUR = ?, ";
        lParams.add(new String(doRow.getEmrFinishHour()));
        if(doRow.getEmrSituationComments()!=null){
            sSQL+= "EMR_SITUATION_COMMENTS = ?, ";
            lParams.add(new String(doRow.getEmrSituationComments()));
        }
        else
            sSQL+= "EMR_SITUATION_COMMENTS = NULL, ";
        if(doRow.getEmrWorkComments()!=null){
            sSQL+= "EMR_WORK_COMMENTS = ?, ";
            lParams.add(new String(doRow.getEmrWorkComments()));
        }
        else
            sSQL+= "EMR_WORK_COMMENTS = NULL, ";
        if(doRow.getEmrObservationComments()!=null){
            sSQL+= "EMR_OBSERVATION_COMMENTS = ?, ";
            lParams.add(new String(doRow.getEmrObservationComments()));
        }
        else
            sSQL+= "EMR_OBSERVATION_COMMENTS = NULL, ";
            
        sSQL+= "EMR_STATUS = ?, ";
        lParams.add(new String(doRow.getEmrStatus()));
        
        sSQL+= "LAST_UPDATE_USER = ?, ";
        lParams.add(doRow.getLastUpdateUser());
        
        sSQL+= "LAST_UPDATE_DATETIME = TO_DATE( ?, 'DD/MM/YYYY') ";
        lParams.add(  Constants.DATE_FORMAT.format( new Date() )  );
    
        sSQL+= "WHERE EMR_ID=? ";        
        lParams.add(new Long(doFilter.getEmrId()));
        
        int iRet = DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        return iRet;
    }
    
    private static final String GET_EMERGENCIES_SEQ = 
        "SELECT SEQ_EMERGENCIES.NEXTVAL VAL FROM DUAL ";
    
    public static long getEmergenciesSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_EMERGENCIES_SEQ,con,new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }
    private static final String CREATED_USER_SQL = 
        "SELECT USER_ID, NAME||' '||LASTNAME1||' '||LASTNAME2 CREATED_USER\n" + 
        "FROM CAT_USERS\n" + 
        "WHERE USER_ID IN(\n" + 
        "SELECT DISTINCT CREATED_USER FROM EMERGENCIES\n" + 
        ")";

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
                new ComboBean((String)hmTmp.get("USER_ID"), 
                              (String)hmTmp.get("CREATED_USER"));
            lRet.add(cbTmp);
        }
        return lRet;
    }
}
