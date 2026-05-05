package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.UserXRolesDO;
import com.tecmty.db.bean.UserXRolesVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class UserXRolesDAO extends DataAccessObject {
    private static final UserXRolesDO UserXRoles = new UserXRolesDO();

    public UserXRolesDAO() {
    }

    public static List select(UserXRolesDO doFilter, UserXRolesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(UserXRoles, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(UserXRolesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static List select2(UserXRolesDO doFilter, UserXRolesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(UserXRoles, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(UserXRolesVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(UserXRolesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(UserXRolesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(UserXRoles, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(UserXRoles, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(UserXRolesDO doNewVal, UserXRolesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    private static final String GET_UXR = 
    "SELECT UXR.USER_ID,UXR.ROL_ID, (SELECT ROL_NAME FROM ROLES WHERE ROL_ID = UXR.ROL_ID) ROL, UXR.UXR_STATUS \n" + 
    "FROM USER_X_ROLES UXR \n" + 
    "WHERE 1=1 ";
    
    public static List getUXR(UserXRolesDO voFilter) throws SQLException {
        List lRet = new ArrayList();
        String sSQL = GET_UXR;
        List lFilter = new ArrayList();
        String sTmp = "";
        long lTmp = -1;
        sTmp = voFilter.getUserId();
        if (sTmp != null) {
            sSQL += "AND UXR.USER_ID = ? ";
            lFilter.add(sTmp);
        }
        lTmp = voFilter.getRolId();
        if (lTmp > 0) {
            sSQL += "AND UXR.ROL_ID = ? ";
            lFilter.add(new Long(lTmp));
        }
        sTmp = voFilter.getUxrStatus();
        if (sTmp != null){
            sSQL += "AND UXR.UXR_STATUS = ? ";
            lFilter.add(sTmp);
        }
        
        sSQL += " order by LPAD(UXR.USER_ID,10,'0')"; 
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(UserXRolesVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw e;
        }
       return lRet;
    }
    
    
    private static final String GET_Dato = 
    "select count(*) CONT from user_x_roles where user_id= ? and rol_id=?";
    
    public static long getValida(UserXRolesDO voFilter) throws SQLException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long cont=0;
        lFilter.add(new String(voFilter.getUserId()));
        lFilter.add(new Long(voFilter.getRolId()));
        try {
            
            lRet = DataAccessObject.select(GET_Dato,lFilter,null,new ConnectorVO());
            
            if(lRet.size()>0){
                HashMap hmRow = (HashMap)lRet.get(0);
                cont=((Double)(hmRow).get("CONT")).longValue();
            }
            /*for (Iterator i = 
                 select(GET_Dato, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(UserXRolesVO.buildFromDO((HashMap)i.next()));*/
                
        } catch (SQLException e) {
            throw e;
        }
       return cont;
    }
    
    
    private static final String UPDATE_STATUS =
    "UPDATE USER_X_ROLES SET UXR_STATUS=? WHERE USER_ID=? AND ROL_ID=?";
        
    public static final void updateStatus(String status, String user, String rol, Connection conGlobal)throws SQLException{
        try{
           
                List lParams = new ArrayList();
                lParams.add(new String(status));
                lParams.add(new String(user));
                lParams.add(new Long(rol));
                DataAccessObject.executeUpdate(UPDATE_STATUS, lParams, conGlobal, new ConnectorVO());
        }catch (SQLException e) {
              throw e;
        }
    }
    
    private static final String GET_Roles = 
        "select user_id, rol_id, uxr_status from user_x_roles where user_id= ? and rol_id=? ";

    public static List getRoles(UserXRolesDO filtro) throws SQLException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        lFilter.add(new String(filtro.getUserId()));
        lFilter.add(new Long(filtro.getRolId()));
        
       
            
           lRet = DataAccessObject.select(GET_Roles,lFilter,null,new ConnectorVO());
        
           
            return lRet;
    }


   
}
