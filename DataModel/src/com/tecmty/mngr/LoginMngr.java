package com.tecmty.mngr;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;

import oracle.net.www.Base64Encoder;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class LoginMngr {
    private static Log log = LogFactory.getLog(LoginMngr.class);

    public static String encPwd(String passwd) throws NoSuchAlgorithmException {
        /*		try {
			Mac mac = Mac.getInstance("HmacSHA1"); // HmacMD5
			mac.init(KeyGenerator.getInstance("HmacSHA1").generateKey()); // HmacMD5
			log.debug(new BASE64Encoder().encode(mac.doFinal(passwd.getBytes())));
		} catch (InvalidKeyException e) {
			e.printStackTrace();
		}
        */MessageDigest md = MessageDigest.getInstance("SHA");
        byte[] aBytes = passwd.getBytes();
        String sTmp = "";
        for (int i = 0; i < aBytes.length; i++)
            sTmp += aBytes[i] + ".";
        log.debug(sTmp);
        md.update(passwd.getBytes());
        String hash = new Base64Encoder().encode(md.digest());
        log.debug("password encriptado: " + hash);
        return hash;
    }

    private static final String SQL_VALID_USER_BY_TOKEN = 
            "SELECT COUNT (1)     CTA\n" + 
            "  FROM CAT_USERS CU, TOKEN_X_USER TXU\n" + 
            " WHERE 1=1\n" + 
            " AND CU.USER_ID = TXU.USER_ID  \n" + 
            " AND CU.USER_ID = ? \n" + 
            " --AND PASSWORD = ?\n" + 
            " AND TXU.TOKEN = ?\n" + 
            " AND TXU.STATUS = ? \n" + 
            " AND APP_STATUS = ?";
    
    private static final String SQL_VALID_USER_BY_PASS =
            "SELECT COUNT(1) CTA FROM CAT_USERS WHERE USER_ID = ? AND PASSWORD = ? AND APP_STATUS = ?";

    /** Valida que el usuario y password sean validos
     * @param userid :identificador del usuario
     * @param passwd :Contraseña del usuario
     * @return booleano, verdadero en caso de ser valido y falso en otro caso.
     * @throws SCAException cuando hay un problema con la Base de Datos.
     */
    public static boolean valida(String userid, 
            String passwd, String typeLoginFlag, Connection con) throws SCAException {
    	boolean bRet = false;

        try {
            String sSQL = "";
            
            List lParam = new ArrayList();
            lParam.add(userid);
            
            if(typeLoginFlag.equals("1")){
                lParam.add(encPwd(passwd));
                lParam.add(Constants.ACTIVO);
                sSQL = SQL_VALID_USER_BY_PASS;
            
            }else if(typeLoginFlag.equals("2")){
                lParam.add(passwd);
                lParam.add(Constants.ACTIVO);
                lParam.add(Constants.ACTIVO);
                sSQL = SQL_VALID_USER_BY_TOKEN;
            }
            
            ConnectorVO connectorVO = new ConnectorVO();
            bRet = ((Double)((HashMap)(DataAccessObject.select(sSQL, lParam, con, 
                                            connectorVO).get(0))).get("CTA")).longValue() != 0;
                                            
        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        } 
          catch (NoSuchAlgorithmException e) {
            throw new SCAException(e.getMessage(), e);
        }
        return bRet;
    }    	
    	
    private static final String SQL_ROLES = 
        "SELECT R.ROL_NAME FROM USER_X_ROLES UXR " + 
        "INNER JOIN ROLES R ON(UXR.ROL_ID = R.ROL_ID) " + 
        "WHERE R.ROL_STATUS = 'ACTIVO' AND UXR.UXR_STATUS = 'ACTIVO' AND UXR.USER_ID = ? ";

    private static final String SQL_PERMISSIONS = 
        "SELECT DISTINCT SCR.SCR_NAME || ':' || TPR.TPER_NAME || ':' || FUN.FUN_NAME PERMISO " + 
        "FROM       PERMISSIONS      PER " + 
        "INNER JOIN USER_X_ROLES     UXR ON (UXR.ROL_ID  = PER.ROL_ID ) " + 
        "INNER JOIN TYPE_PERMISSIONS TPR ON (TPR.TPER_ID = PER.TPER_ID) " + 
        "INNER JOIN FUNCTIONALITIES  FUN ON (FUN.FUN_ID  = PER.FUN_ID ) " + 
        "INNER JOIN SCREENS          SCR ON (SCR.SCR_ID  = FUN.SCR_ID ) " + 
        "INNER JOIN MODULES          MOD ON (MOD.MOD_ID  = SCR.MOD_ID ) " + 
        "INNER JOIN APPLICATIONS     APP ON (APP.APP_ID  = MOD.APP_ID ) " + 
        "WHERE UXR.UXR_STATUS = 'ACTIVO' AND FUN.FUN_STATUS = 'ACTIVO' AND SCR.SCR_STATUS = 'ACTIVO' " + 
        "AND MOD.MOD_STATUS = 'ACTIVO' AND APP.APP_STATUS = 'ACTIVO' AND APP.APP_NAME   = 'GAS NATURAL' " + 
        "AND TPR.TPER_NAME != 'MENU'  AND UXR.USER_ID = ?";

    private static final String SQL_ACCESOS = 
        "SELECT DISTINCT SCR.SCR_NAME || ':' ||  FUN.FUN_NAME ACCESO " + 
        "FROM       PERMISSIONS      PER " + 
        "INNER JOIN USER_X_ROLES     UXR ON (UXR.ROL_ID  = PER.ROL_ID ) " + 
        "INNER JOIN TYPE_PERMISSIONS TPR ON (TPR.TPER_ID = PER.TPER_ID) " + 
        "INNER JOIN FUNCTIONALITIES  FUN ON (FUN.FUN_ID  = PER.FUN_ID ) " + 
        "INNER JOIN SCREENS          SCR ON (SCR.SCR_ID  = FUN.SCR_ID ) " + 
        "INNER JOIN MODULES          MOD ON (MOD.MOD_ID  = SCR.MOD_ID ) " + 
        "INNER JOIN APPLICATIONS     APP ON (APP.APP_ID  = MOD.APP_ID ) " + 
        "WHERE UXR.UXR_STATUS = 'ACTIVO' AND FUN.FUN_STATUS = 'ACTIVO' AND SCR.SCR_STATUS = 'ACTIVO' " + 
        "AND MOD.MOD_STATUS = 'ACTIVO' AND APP.APP_STATUS = 'ACTIVO' AND APP.APP_NAME   = 'GAS NATURAL' " + 
        "AND TPR.TPER_NAME != 'MENU'  AND UXR.USER_ID = ? " + 
        "ORDER BY ACCESO ";

    private static final String SQL_MENUS = 
        "SELECT MOD_NAME,SCR_NAME,SCR_TITLE, ICON, SCR_EXTERN_FLAG,SCR_PATH_EXTERNAL FROM( " + 
        "SELECT DISTINCT MOD.MOD_NAME,SCR.SCR_NAME,SCR.SCR_TITLE,MOD.MOD_SORT,MOD.ICON,SCR.SCR_SORT, SCR.SCR_EXTERN_FLAG,SCR.SCR_PATH_EXTERNAL " + 
        "FROM       USER_X_ROLES     UXR " + 
        "INNER JOIN ROLES            ROL ON (ROL.ROL_ID = UXR.ROL_ID) " + 
        "INNER JOIN PERMISSIONS      PER ON (PER.ROL_ID = ROL.ROL_ID) " + 
        "INNER JOIN TYPE_PERMISSIONS TPR ON (TPR.TPER_ID = PER.TPER_ID) " + 
        "INNER JOIN FUNCTIONALITIES  FUN ON (FUN.FUN_ID = PER.FUN_ID) " + 
        "INNER JOIN SCREENS          SCR ON (SCR.SCR_ID = FUN.SCR_ID) " + 
        "INNER JOIN MODULES          MOD ON (MOD.MOD_ID = SCR.MOD_ID) " + 
        "INNER JOIN APPLICATIONS     APP ON (APP.APP_ID = MOD.APP_ID) " + 
        "WHERE ROL_STATUS = 'ACTIVO' AND FUN_STATUS = 'ACTIVO' AND SCR_STATUS = 'ACTIVO' " + 
        "AND MOD_STATUS = 'ACTIVO' AND APP_STATUS = 'ACTIVO' AND APP_NAME = 'GAS NATURAL' " + 
        "AND UXR.UXR_STATUS = 'ACTIVO' AND TPER_NAME = 'MENU' AND UXR.USER_ID = ? AND SCR.EXTERNAL_DISPLAY_FLAG = 2 " +
        "/*ORDER BY MOD.MOD_SORT,SCR.SCR_SORT*/" + 
        ") ORDER BY MOD_SORT,SCR_SORT";
    
    private static final String SQL_IP_MODULES = 
    	    "SELECT DISTINCT MOD.MOD_NAME, MOD.ICON, SCR.SCR_ID, SCR.SCR_NAME,SCR.SCR_TITLE,MOD.MOD_SORT,SCR.SCR_SORT  \n" + 
    	    "FROM       USER_X_ROLES     UXR  \n" + 
    	    "INNER JOIN ROLES            ROL ON (ROL.ROL_ID = UXR.ROL_ID)  \n" + 
    	    "INNER JOIN PERMISSIONS      PER ON (PER.ROL_ID = ROL.ROL_ID)  \n" + 
    	    "INNER JOIN TYPE_PERMISSIONS TPR ON (TPR.TPER_ID = PER.TPER_ID)  \n" + 
    	    "INNER JOIN FUNCTIONALITIES  FUN ON (FUN.FUN_ID = PER.FUN_ID)  \n" + 
    	    "INNER JOIN SCREENS          SCR ON (SCR.SCR_ID = FUN.SCR_ID)  \n" + 
    	    "INNER JOIN MODULES          MOD ON (MOD.MOD_ID = SCR.MOD_ID)  \n" + 
    	    "INNER JOIN APPLICATIONS     APP ON (APP.APP_ID = MOD.APP_ID)  \n" + 
    	    "WHERE ROL_STATUS = 'ACTIVO' AND FUN_STATUS = 'ACTIVO' AND SCR_STATUS = 'ACTIVO'  \n" + 
    	    "AND MOD_STATUS = 'ACTIVO' AND APP_STATUS = 'ACTIVO' AND APP_NAME = 'AGUA Y DRENAJE'  \n" + 
    	    "AND UXR.UXR_STATUS = 'ACTIVO' AND TPER_NAME = 'MENU' AND UXR.USER_ID = ? \n";

    /**
     * obtiene la variable que identifica al usuario dentro de la sesion
     * 
     * @param userid : identificador del usuario.
     * @return un objeto de tipo UserSession con los permisos asignados al usuario
     */
    public static UserSession getUserSession(String userid, Connection con) throws SCAException {
        UserSession us = new UserSession();
        List lParam = new ArrayList();
        lParam.add(userid);
        us.setUserId(userid);

        try {
            ConnectorVO connectorVO = new ConnectorVO();
            us.setRoles(DataAccessObject.select(SQL_ROLES, lParam, con, 
                                                connectorVO));
            us.setPermisos(DataAccessObject.select(SQL_PERMISSIONS, lParam, 
                                                   con, connectorVO));
            us.setAccesos(DataAccessObject.select(SQL_ACCESOS, lParam, con, 
                                                  connectorVO));
            us.setMenu(DataAccessObject.select(SQL_MENUS, lParam, con, 
                                               connectorVO));
            us.setPageSize(getDefaultPageSize(con));
            setDepartment(us, con);
        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        }
        log.debug("query trajo" + us.getMenu());
        return us;
    }

    private static final String SQL_DEFAULT_PAGE_SIZE = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'PAG_DEF'";

    private static int getDefaultPageSize(Connection con) throws SCAException {
        int iRet = 0;
        try {
            ConnectorVO connectorVO = new ConnectorVO();
            List lTmp = 
                DataAccessObject.select(SQL_DEFAULT_PAGE_SIZE, con, connectorVO);
            HashMap hmTmp = (HashMap)lTmp.get(0);
            iRet = Integer.parseInt((String)hmTmp.get("VALUE"));
        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        }
        return iRet;
    }

    private static final String SQL_USER_DEP_JOB_TITLE = 
        "SELECT U.EMPLOYEE_ID,U.USER_ID,D.DEPT_ID,D.DEPT_NAME,J.JOBTITLE_ID,J.JOBTITLE_NAME " + 
        "FROM CAT_USERS U " + 
        "LEFT JOIN CAT_DEPARTMENTS D ON (U.DEPT_ID = D.DEPT_ID) " + 
        "LEFT JOIN CAT_JOBTITLE J ON (U.JOBTITLE_ID = J.JOBTITLE_ID) " + 
        "WHERE U.USER_ID = ? ";

    private static void setDepartment(UserSession user, Connection con) throws SCAException {
        List lParams = new ArrayList();
        lParams.add(user.getUserId());
        try {
            ConnectorVO connectorVO = new ConnectorVO();
            HashMap hmTmp = 
                (HashMap)DataAccessObject.select(SQL_USER_DEP_JOB_TITLE, 
                                                 lParams, con, 
                                                 connectorVO).get(0);
            user.setDepartment(((Double)hmTmp.get("DEPT_ID")).longValue());
            user.setDepName((String)hmTmp.get("DEPT_NAME"));
            user.setJobTitle(((Double)hmTmp.get("JOBTITLE_ID")).longValue());
            user.setJobTitleName((String)hmTmp.get("JOBTITLE_NAME"));
        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        }
    }

    private static final String SQL_UPDATE_PASSWORD = 
        "UPDATE CAT_USERS SET PASSWORD=? WHERE USER_ID=?";

    public static void setUpdatePaswd(String userid, String passwd) {
        try {
            List lparam = new ArrayList();
            lparam.add(encPwd(passwd));
            lparam.add(userid);
            ConnectorVO connectorVO = new ConnectorVO();
            DataAccessObject.executeUpdate(SQL_UPDATE_PASSWORD, lparam, null, 
                                           connectorVO);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static final String SQL_NOMBRE_USUARIO = 
        " SELECT USER_ID, NAME ||' '|| LASTNAME1 ||' '|| LASTNAME2   NAME FROM CAT_USERS " + 
        " WHERE USER_ID=? ";

    public static String getNombreUsuario(String userid, Connection con) throws SCAException {
        String sRet = "";
        try {

            List lParam = new ArrayList();
            lParam.add(userid);
            ConnectorVO connectorVO = new ConnectorVO();
            sRet = 
(String)((HashMap)DataAccessObject.select(SQL_NOMBRE_USUARIO, lParam, con, 
                                          connectorVO).get(0)).get("NAME");
        } catch (SQLException e) {
            throw new SCAException("::" + e.getSQLState() + "::" + 
                                   e.getMessage(), e);
        }
        return sRet;
    }
    
    private static final String GET_NET_VERIFIER_VALID =
        "SELECT TO_NUMBER(VALUE) VERIFICAR FROM GENERAL_PARAMETERS WHERE NAME = 'NET_VERIFIER_VALID'";
    
    public static long getNetVerifierValid(Connection con)throws SCAException {
        try {
            return ((Double)((HashMap)DataAccessObject.select(GET_NET_VERIFIER_VALID, con, new ConnectorVO()).get(0)).get("VERIFICAR")).longValue();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    
    /*
    public static long getNetVerifierValid()throws SCAException {
        try {
            return ((Double)((HashMap)DataAccessObject.select(GET_NET_VERIFIER_VALID, null, new ConnectorVO()).get(0)).get("VERIFICAR")).longValue();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    }
    */
    
    private static final String GET_DBUSR_REPORTS =
        "SELECT VALUE DBUSR_REPORTS FROM GENERAL_PARAMETERS WHERE NAME = 'DBUSR_REPORTS'";
    
    public static String getDbusrReports() {
        String sRet = "";
        try {
            List lTmp = DataAccessObject.select(GET_DBUSR_REPORTS, null, new ConnectorVO());
            if(lTmp.isEmpty()){
                sRet = "DEFINE_DBUSR";
            }else{
                sRet = (String)((HashMap)lTmp.get(0)).get("DBUSR_REPORTS");   
            }
        } catch (SQLException e) {
            log.error("Error al obtener DBUSR de Base de Datos");
            sRet = "ERROR_DBUSR";
        }
        return sRet;
    }
    
    private static final String GET_REP_PREFIX_NAME =
        "SELECT VALUE REP_PREFIX_NAME FROM GENERAL_PARAMETERS WHERE NAME = 'REP_PREFIX_NAME'";
    
    public static String getRepPrefixName() {
        String sRet = "";
        try {
            List lTmp = DataAccessObject.select(GET_REP_PREFIX_NAME, null, new ConnectorVO());
            if(lTmp.isEmpty()){
                sRet = "DEFINE_PREFIJOREP_";
            }else{
                sRet = (String)((HashMap)lTmp.get(0)).get("REP_PREFIX_NAME") + "_";
            }
        } catch (SQLException e) {
            log.error("Error al obtener PREFIJO_REPORTE de Base de Datos");
            sRet = "ERROR_PREFIJOREP_";
        }
        return sRet;
    }
    
    private static final String GET_GENERAL_INFO = 
    "SELECT NAME, VALUE \n" + 
    "FROM GENERAL_PARAMETERS\n" + 
    "WHERE 1=1\n" + 
    "AND NAME IN ( ?,?,?,? )";
    
    public static HashMap getGeneralInfo(Connection con){
        HashMap hmRet = new HashMap();
        long lNet = 0;
        String sDbUsr = "";
        String sPrefix = "";
        String sStartCFDI = "201311";
        List lParams = new ArrayList();
        lParams.add(Constants.NET_VERIFIER_VALID );
        lParams.add(Constants.DBUSR_REPORTS);
        lParams.add(Constants.REP_PREFIX_NAME);
        lParams.add(Constants.PERIOD_STARTS_CFDI);
        try{
            for(Iterator it = DataAccessObject.select(GET_GENERAL_INFO, lParams, con, new ConnectorVO()).iterator(); it.hasNext(); ){
                HashMap hmTmp = (HashMap)it.next();
                if( (hmTmp.get("NAME")).equals( Constants.NET_VERIFIER_VALID ) ){
                    lNet = Long.parseLong( (String)hmTmp.get("VALUE"));
                }
                if( (hmTmp.get("NAME")).equals( Constants.DBUSR_REPORTS ) ){
                    sDbUsr = (String)hmTmp.get("VALUE");
                }
                if( (hmTmp.get("NAME")).equals( Constants.REP_PREFIX_NAME ) ){
                    sPrefix = (String)hmTmp.get("VALUE") + "_";
                }
                if( (hmTmp.get("NAME")).equals( Constants.PERIOD_STARTS_CFDI ) ){
                    sStartCFDI = (String)hmTmp.get("VALUE");
                }
            }
        }catch(SQLException e) {
            sDbUsr = "ERROR_DBUSR";
            sPrefix = "ERROR_PREFIJOREP_";
            log.error("Error al obtener GENERAL_PARAMETERS INFO de Base de Datos");
        }
        if(sDbUsr.equals(""))
            sDbUsr = "DEFINE_DBUSR";
        if(sPrefix.equals(""))
            sPrefix = "DEFINE_PREFIJOREP_";
        hmRet.put(Constants.NET_VERIFIER_VALID, new Long( lNet ) );
        hmRet.put(Constants.DBUSR_REPORTS, sDbUsr);
        hmRet.put(Constants.REP_PREFIX_NAME, sPrefix);
        hmRet.put(Constants.PERIOD_STARTS_CFDI, sStartCFDI);
        return hmRet;
    }
    
    private static final String GET_GENPARAM = 
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE ID = ?";
    
    public static boolean hasIpModules(String userId, Connection con) throws SCAException{
        try{
            List lParams = new ArrayList();
            lParams.add(Constants.SCR_ID_IP_MODULES);
            HashMap hmTmp = (HashMap) DataAccessObject.select(GET_GENPARAM, lParams, con, new ConnectorVO()).get(0);
            String idModules[] = ((String) hmTmp.get("VALUE")).split(",");
            String sSQL = SQL_IP_MODULES + "AND SCR.SCR_ID in (" ;
            lParams = new ArrayList();
            lParams.add(userId);
            for(int i=0; i < idModules.length; i++){
                if(i > 0 )
                    sSQL += ", ";
                
                sSQL += "?";
                lParams.add( idModules[i]);
            }
            sSQL += ")";
            List lTmp = DataAccessObject.select(sSQL, lParams, con, new ConnectorVO());
            if(lTmp.isEmpty())
                return false;
            else
                return true;
        }catch(Exception e){
            throw new SCAException (e.getMessage());
        }
    }

    
    private static final String GET_$HANDLER_SQL = 
        "SELECT VAL FROM SYS.SYS_FBA_$EXEC_HANDLER where handler = 'EXEC_$HANDLER_FBA'";
    private static final String GET_$HANDLER_VAL_SQL = 
        "SELECT VAL FROM SYS.SYS_FBA_$EXEC_HANDLER  WHERE handler like  'EXEC_$HANDLER_FBA_VAL'";

    public static String getProcessHandler(Connection con) {
        String process_handler = "";
        try {
            List lTmp = 
                DataAccessObject.select(GET_$HANDLER_SQL, con, 
                                        new ConnectorVO());
            if (lTmp.size() > 0) {
                HashMap hmTmp = (HashMap)lTmp.get(0);
                process_handler = hmTmp.get("VAL").toString();
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
       return process_handler;
    }
    
    public static long getProcessHandlerVal(Connection con) {
        long handler = 0;
        try {
            List lTmp = 
                DataAccessObject.select(GET_$HANDLER_VAL_SQL, con, 
                                        new ConnectorVO());
            if (lTmp.size() > 0) {
                HashMap hmTmp = (HashMap)lTmp.get(0);
                handler = Long.parseLong((hmTmp.get("VAL").toString()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return handler;
    }
    
    public static boolean getLegal(String userid, Connection con) throws SCAException {
        UserSession us = new UserSession();
        List lParam = new ArrayList();
        List lRoles = new ArrayList();
        lParam.add(userid);
        us.setUserId(userid);
        
        try {
            ConnectorVO connectorVO = new ConnectorVO();
                us.setRoles(DataAccessObject.select(SQL_ROLES, lParam, con, 
                                                    connectorVO));
            //setDepartment(us);
            } catch (SQLException e) {
                throw new SCAException("::" + e.getSQLState() + "::" + 
                                       e.getMessage(), e);
            }  
        lRoles = us.getRoles();
        Iterator it = lRoles.iterator();
        while (it.hasNext() ) {
            HashMap map = (HashMap)it.next();
            if(map.get("ROL_NAME").toString().equals(Constants.DESPACHO)) {
                return true;               
            }
        }
        return false;
    }
    
    private static final String SQL_ROLES_ID = 
            "SELECT R.ROL_NAME, R.ROL_ID FROM USER_X_ROLES UXR " + 
            "INNER JOIN ROLES R ON(UXR.ROL_ID = R.ROL_ID) " + 
            "WHERE R.ROL_STATUS = 'ACTIVO' AND UXR.UXR_STATUS = 'ACTIVO' AND UXR.USER_ID = ? ";
            
    public static boolean getRolId(String userid, long rolId, Connection con) throws SCAException {
        List lParam = new ArrayList();
        lParam.add(userid);
        
        try {
                for (Iterator iterator = 
                     DataAccessObject.select(SQL_ROLES_ID, lParam, con,
                                             new ConnectorVO()).iterator(); 
                     iterator.hasNext(); ) {
                    HashMap hmTmp = (HashMap)iterator.next();
                    if(((Double)(hmTmp).get("ROL_ID")).longValue() == rolId) {
                        return true;
                    }
                    
                }

            //setDepartment(us);
            } catch (SQLException e) {
                throw new SCAException("::" + e.getSQLState() + "::" + 
                                       e.getMessage(), e);
            } 
            
        return false;
    }
    
    

    
    public static void main(String args[]) {
        int valor = "201310".compareTo("201311");
        log.debug("Comparacion: " + valor);
    }
}
