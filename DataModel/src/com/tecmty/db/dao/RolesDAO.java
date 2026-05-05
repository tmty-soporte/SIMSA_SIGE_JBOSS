package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RolesDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class RolesDAO extends DataAccessObject {
    private static final RolesDO Roles = new RolesDO();

    public RolesDAO() {
    }

    public static List select(RolesDO doFilter, RolesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Roles, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RolesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RolesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RolesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Roles, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Roles, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RolesDO doNewVal, RolesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    
    private static final String GET_Dato = 
    "select count(*) CONT from roles where rol_name=?";
    
    public static long getValida(RolesDO voFilter) throws SQLException, 
                                                             SCAException {
       
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long cont=0;
        lFilter.add(new String(voFilter.getRolName()));
        try {
            
            lRet = DataAccessObject.select(GET_Dato,lFilter,null,new ConnectorVO());
            
            if(lRet.size()>0){
                HashMap hmRow = (HashMap)lRet.get(0);
                cont=((Double)(hmRow).get("CONT")).longValue();
            }
           
                
        } catch (SQLException e) {
            throw e;
        }
        return cont;
    }
}
