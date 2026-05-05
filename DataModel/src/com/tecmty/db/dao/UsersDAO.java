package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.util.ComboBean;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class UsersDAO extends DataAccessObject {
    private static final UsersDO Users = new UsersDO();
    private static Log log = LogFactory.getLog(UsersDAO.class);
    public UsersDAO() {
    }

    public static List select(UsersDO doFilter, UsersDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Users, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(UsersDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(UsersDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(UsersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Users, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Users, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(UsersDO doNewVal, UsersDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GET_DEPARTMENTS =
    "SELECT VALUE FROM GENERAL_PARAMETERS ";
    
    public static String getDepartamentos(List lParams){
    String sRet = "";
    String sSQL = GET_DEPARTMENTS;
    String sWhere = "WHERE 1=1 ";
    sSQL += sWhere + " AND NAME = 'DEPT_TECNICOS' ";
    try{
    List lTmp = select(sSQL,null, new ConnectorVO());
    if(lTmp.size() > 0){
        HashMap hmTmp = (HashMap)lTmp.get(0);
        String sTmp = (String)hmTmp.get("VALUE");
        String[] x = sTmp.split(",");
        if(!" ".equals(sTmp) && !"".equals(sTmp) && sTmp != null){
            sRet+="AND DEPT_ID IN (";   
            for(int i=0; i<x.length; i++){
                Long.parseLong(x[i]);
                if(i==x.length-1)
                    sRet+="?";
                else
                    sRet+="?,";
                lParams.add(new Long(x[i]));
            }
        sRet += ")";
        }
        else
            return sWhere;
    }
    }   catch (SQLException e) {
            log.error(e.getMessage());    
    }
    return sRet;
    }
    
   private static final String GET_TECHNICIANS_SQL =
   "SELECT  LASTNAME1||' '|| LASTNAME2 ||' '|| NAME NAME, USER_ID  FROM CAT_USERS WHERE 1=1 ";

   public static List getNames(){
    String orderBy = "ORDER BY NAME,LASTNAME1,LASTNAME2";
    List lParams = new ArrayList();
    String GET_TECH = " ";
    
    GET_TECH += GET_TECHNICIANS_SQL + getDepartamentos(lParams) + " AND STATUS = ? "+
    orderBy ;
    lParams.add(Constants.ACTIVO);
    List lRet = new ArrayList();
    try{
        for(Iterator i =
                select(GET_TECH, lParams,null, new ConnectorVO()).iterator();
                i.hasNext();){
                lRet.add(UsersDO.buildFromDO((HashMap)i.next()));
                }
    }catch (SQLException e) {
            log.error(e.getMessage());
   } return lRet;
   }
    
   
    
    private static final String GET_USER_CASHIER_SQL = 
        "SELECT CU.USER_ID, CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME AS USUARIO_NAME, " + 
        "CD.CDSK_ID FROM CAT_USERS CU INNER JOIN CASH_DESK CD ON (CU.USER_ID = CD.USER_ID) ";

    public static DataObject getUserCashier(UsersVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = GET_USER_CASHIER_SQL;
        List lFilter = new ArrayList();
        String sTmp = "";
        String sWhereAnd = "WHERE ";
        sTmp = voFilter.getUserId();
        if (sTmp != null) {
            sSQL += sWhereAnd + "CU.USER_ID = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(UsersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lRet.size() != 0) {
            voFilter = (UsersVO)lRet.get(0);
            return voFilter;
        } else
            return null;
    }
    
    /*private static final String GET_USERS = "SELECT TBL.EMPLOYEE_ID, TBL.USER_ID, TBL.LASTNAME1,TBL.LASTNAME2, TBL.NAME, TBL.DEPT_ID,TBL.STATUS, TBL.EMAIL, TBL.APP_STATUS,TBL.PASSWORD, TBL.JOBTITLE_ID, TBL.PAYMENT_FREQ_ID," + 
    "(SELECT DEPT_NAME FROM CAT_DEPARTMENTS WHERE DEPT_ID = TBL.DEPT_ID)DEPARTMENT," + 
    "(SELECT JOBTITLE_NAME FROM CAT_JOBTITLE WHERE JOBTITLE_ID = TBL.JOBTITLE_ID)JOBTITLE," + 
    "(SELECT EMP_TYPE FROM CAT_PAY_EMP WHERE PAYMENT_FREQ_ID = TBL.PAYMENT_FREQ_ID)EMP_TYPE " + 
    "FROM CAT_USERS TBL " + 
    "WHERE 1=1 ";*/
    
     private static final String GET_USERS = 
     "SELECT TBL.EMPLOYEE_ID, TBL.USER_ID, TBL.LASTNAME1,TBL.LASTNAME2, TBL.NAME, TBL.DEPT_ID,TBL.STATUS, TBL.EMAIL, TBL.APP_STATUS,TBL.PASSWORD, TBL.JOBTITLE_ID, TBL.PAYMENT_FREQ_ID, \n" + 
     "    (SELECT DEPT_NAME FROM CAT_DEPARTMENTS WHERE DEPT_ID = TBL.DEPT_ID)DEPARTMENT, \n" + 
     "    (SELECT JOBTITLE_NAME FROM CAT_JOBTITLE WHERE JOBTITLE_ID = TBL.JOBTITLE_ID)JOBTITLE, \n" + 
     "    (SELECT EMP_TYPE FROM CAT_PAY_EMP WHERE PAYMENT_FREQ_ID = TBL.PAYMENT_FREQ_ID)EMP_TYPE,\n" + 
     "    R.ROL_NAME, R.ROL_ID  \n" + 
     "    FROM CAT_USERS TBL\n" + 
     "    LEFT JOIN USER_X_ROLES UXR ON (UXR.USER_ID=TBL.USER_ID)\n" + 
     "    LEFT JOIN ROLES R  ON (UXR.ROL_ID=R.ROL_ID) WHERE 1=1 ";
    
    public static List getUsers(UsersVO voFilter) throws SQLException {
        List lRet = new ArrayList();
        String sSQL = GET_USERS;
        List lFilter = new ArrayList();
        String sTmp = "";
        long lTmp = -1;
        sTmp = voFilter.getUserId();
        if (sTmp != null) {
            sSQL += " AND TBL.USER_ID = ? ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getAppStatus();
        if (sTmp != null) {
            sSQL += " AND TBL.APP_STATUS = ? ";
            lFilter.add(sTmp);
        }
        lTmp = voFilter.getDeptId();
        if (lTmp > 0) {
            sSQL += " AND TBL.DEPT_ID = ? ";
            lFilter.add(new Long(lTmp));
        }
        sTmp = voFilter.getEmail();
        if (sTmp != null) {
            sSQL += " AND TBL.EMAIL = ? ";
            lFilter.add(sTmp);
        }
        lTmp = voFilter.getJobTitleId();
        if (lTmp > 0) {
            sSQL += " AND TBL.JOBTITLE_ID = ? ";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getPaymentFreqId();
        if (lTmp > -1) {
            sSQL += " AND TBL.PAYMENT_FREQ_ID = ? ";
            lFilter.add(new Long(lTmp));
        }
        sTmp = voFilter.getName();
        if (sTmp != null) {
            sSQL += " AND TBL.NAME = ? ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getLastName1();
        if (sTmp != null) {
            sSQL += " AND TBL.LASTNAME1 = ? ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getLastName2();
        if (sTmp != null) {
            sSQL += " AND TBL.LASTNAME2 = ? ";
            lFilter.add(sTmp);
        }
        sTmp = voFilter.getStatus();
        if (sTmp != null) {
            sSQL += " AND TBL.STATUS = ? ";
            lFilter.add(sTmp);
        }
        
        lTmp = voFilter.getRolId();
        if (lTmp > 0) {
            sSQL += " AND R.ROL_ID = ?  ";
            lFilter.add(new Long(lTmp));
        }
        
        
        sSQL += " AND UXR.UXR_STATUS='ACTIVO' GROUP BY TBL.EMPLOYEE_ID, TBL.USER_ID, TBL.LASTNAME1,TBL.LASTNAME2, TBL.NAME, TBL.DEPT_ID,TBL.STATUS, \n" + 
        "             TBL.EMAIL, TBL.APP_STATUS,TBL.PASSWORD, TBL.JOBTITLE_ID, TBL.PAYMENT_FREQ_ID,R.ROL_NAME, R.ROL_ID  \n" + 
        "           order by LPAD(TBL.USER_ID,10,'0')"; 
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(UsersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw e;
        }
       return lRet;
    }
    
    /**Función encargada de llenar el combo de los diferentes estatus
     * @return regresa una lista de los elementos que se llenaron
     */
    public static List getEstatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.ACTIVO, 
                               Constants.ACTIV));
        lRet.add(new ComboBean(Constants.INACTIVO_B, 
                               Constants.INACTIV));
        return lRet;
    }
    
    public static List getStatus() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.ACTIV, 
                               Constants.ACTIV));
        lRet.add(new ComboBean(Constants.INACTIV, 
                               Constants.INACTIV));
        return lRet;
    }
    
    public static List getStatus1() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean("-1",""));
        lRet.add(new ComboBean(Constants.ACTIV, 
                               Constants.ACTIV));
        lRet.add(new ComboBean(Constants.INACTIV, 
                               Constants.INACTIV));
        return lRet;
    }
    
    /**Función encargada de llenar el combo de los diferentes estatus
     * @return regresa una lista de los elementos que se llenaron
     */
    public static List getEstatusAplicacion() {
        List lRet = new ArrayList();
        lRet.add(new ComboBean(Constants.ACTIVO, 
                               Constants.ACTIV));
        lRet.add(new ComboBean(Constants.INACTIVO, 
                               Constants.INACTIV));
        return lRet;
    }
    
    private static final String GET_USUARIOS_SQL =
    "SELECT  LASTNAME1||' '|| LASTNAME2 ||' '|| NAME NAME, USER_ID  FROM CAT_USERS " +
    "WHERE STATUS = ? ";
    
    
    public static List getUsuarios(){
         String orderBy = "ORDER BY NAME,LASTNAME1,LASTNAME2";
         String GET_USER = " ";
         
         GET_USER += GET_USUARIOS_SQL + orderBy ;
         
         List lParams = new ArrayList();  
         lParams.add(Constants.ACTIVO);
         List lRet = new ArrayList();
         try{
             for(Iterator i =
                     select(GET_USER, lParams,null, new ConnectorVO()).iterator();
                     i.hasNext();){
                     lRet.add(UsersDO.buildFromDO((HashMap)i.next()));
                     }
         }catch (SQLException e) {
                 log.error(e.getMessage());
        } return lRet;
    }
    
 
    private static final String rolSQL=
    "SELECT DISTINCT(ROL_ID),ROL_NAME FROM\n" + 
    "(\n" + 
    "SELECT R.ROL_ID, R.ROL_NAME\n" + 
    "FROM ROLES R\n" + 
    "MINUS\n" + 
    "SELECT UXR.ROL_ID, R.ROL_NAME\n" + 
    "FROM USER_X_ROLES UXR, CAT_USERS U, ROLES R\n" + 
    "WHERE \n" + 
    "U.USER_ID=UXR.USER_ID\n" + 
    "AND UXR.ROL_ID=R.ROL_ID\n" + 
    "AND UXR.USER_ID=?\n" + 
    "AND UXR.UXR_STATUS NOT IN ('INACTIVO') \n"+
    "GROUP BY UXR.ROL_ID, R.ROL_NAME\n" + 
    ")" ;
    

    public static List getRol (UsersVO voFilter) throws SQLException,
                                                    SCAException {
       List lRet = new ArrayList();
       List lFilter = new ArrayList();
       lFilter.add(new String (voFilter.getUserId()));
       
       
       try {

           for (Iterator i = 
                select(rolSQL, lFilter, null, new ConnectorVO()).iterator(); 
                i.hasNext(); )
               lRet.add(UsersVO.buildFromDO((HashMap)i.next()));
       } catch (SQLException e) {
           throw new SCAException(e);
       }

       return lRet;
    }
    
    
    private static final String busqSQL2 = 
    "SELECT TBL.EMPLOYEE_ID, TBL.USER_ID, TBL.LASTNAME1,TBL.LASTNAME2, TBL.NAME, TBL.DEPT_ID,TBL.STATUS, TBL.EMAIL, TBL.APP_STATUS,TBL.PASSWORD, TBL.JOBTITLE_ID, TBL.PAYMENT_FREQ_ID, \n" + 
         "    (SELECT DEPT_NAME FROM CAT_DEPARTMENTS WHERE DEPT_ID = TBL.DEPT_ID)DEPARTMENT, \n" + 
         "    (SELECT JOBTITLE_NAME FROM CAT_JOBTITLE WHERE JOBTITLE_ID = TBL.JOBTITLE_ID)JOBTITLE, \n" + 
         "    (SELECT EMP_TYPE FROM CAT_PAY_EMP WHERE PAYMENT_FREQ_ID = TBL.PAYMENT_FREQ_ID)EMP_TYPE,\n" + 
         "    R.ROL_NAME, R.ROL_ID  \n" + 
         "    FROM CAT_USERS TBL\n" + 
         "    LEFT JOIN USER_X_ROLES UXR ON (UXR.USER_ID=TBL.USER_ID)\n" + 
         "    LEFT JOIN ROLES R  ON (UXR.ROL_ID=R.ROL_ID) WHERE 1=1 AND UXR.USER_ID=?";
    
    public static List getBusq2 (UsersVO voFilter) throws SQLException, 
                                                     SCAException {
        String sSQL = busqSQL2;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        String lTmp = null;
        
            lFilter.add(new String(voFilter.getUserId()));
       
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(UsersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
   
}

