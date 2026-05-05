package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PermissionsDO;
import com.tecmty.db.bean.PermissionsVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PermissionsDAO extends DataAccessObject {
    private static final PermissionsDO Permissions = new PermissionsDO();

    public PermissionsDAO() {
    }

    public static List select(PermissionsDO doFilter, PermissionsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Permissions, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PermissionsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PermissionsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(PermissionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Permissions, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Permissions, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(PermissionsDO doNewVal, PermissionsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String permisosSQL = 
        "SELECT p.fun_id, p.tper_id, p.rol_id, f.fun_id, f.fun_description, tp.tper_id, tp.tper_description, r.rol_id, r.rol_name, " + 
        "f.fun_name, tp.tper_name "+
        "FROM permissions p INNER JOIN ROLES r ON (r.rol_id = p.rol_id) " + 
        "INNER JOIN functionalities f ON (f.fun_id = p.fun_id) " + 
        "INNER JOIN type_permissions tp ON (tp.tper_id = p.tper_id)";

    public static List getPermisos(DataObject doFilter, 
                                   String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(permisosSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PermissionsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static final String GET_COMBO_SQL_PER = 
        "SELECT distinct to_char(tp.tper_id || ':' || f.fun_id) tper_id, tp.tper_Description " + 
        "FROM permissions p INNER JOIN ROLES r ON (r.rol_id = p.rol_id) " + 
        "INNER JOIN functionalities f ON (f.fun_id = p.fun_id) " + 
        "INNER JOIN type_permissions tp ON (tp.tper_id = p.tper_id)";


    public static List getPermissions(String funId, 
                                      String sOrder) throws SQLException {
        HashMap hmTmp = new HashMap();
        hmTmp.put("p.fun_Id", funId);
        return select(GET_COMBO_SQL_PER, hmTmp, sOrder, null, 
                      new ConnectorVO());
    }

    private static final String GET_COMBO_SQL_ROL = 
        "SELECT distinct to_char(r.rol_id) rol_id, r.rol_name " + 
        "FROM permissions p INNER JOIN ROLES r ON (r.rol_id = p.rol_id) " + 
        "INNER JOIN functionalities f ON (f.fun_id = p.fun_id) " + 
        "INNER JOIN type_permissions tp ON (tp.tper_id = p.tper_id)";

    public static List getRoles(String tperId, 
                                String sOrder) throws SQLException {
        HashMap hmTmp = new HashMap();
        System.out.println(tperId);
        String[] sSepara = tperId.split(":");
        hmTmp.put("p.tper_Id", sSepara[0]);
        hmTmp.put("p.fun_id", sSepara[1]);
        return select(GET_COMBO_SQL_ROL, hmTmp, sOrder, null, 
                      new ConnectorVO());
    }
    
    private static final String GET_COMBO_SQL_ROL2 = 
        "select distinct to_char(p.rol_id || ':' || p.fun_id) rol_id, (select rol_name from roles where rol_id=p.rol_id) rol_name from permissions p ";

    public static List getRoles2(String funId) throws SQLException {
        HashMap hmTmp = new HashMap();
        hmTmp.put("p.fun_Id", funId);
        return select(GET_COMBO_SQL_ROL2, hmTmp, null, null, 
                      new ConnectorVO());
    }
    
    private static final String GET_COMBO_SQL_PERMISIONS2 = 
        "select x.tper_id, (select tper_description from type_permissions where tper_id=x.tper_id) tper_description from " + 
        "( " + 
        "select fun_id, tper_id  from func_x_permissions where fun_id= ? " + 
        "minus " + 
        "select fun_id, tper_id from permissions where fun_id= ? and rol_id= ? " + 
        ") x";

    public static List getPermissions2(String rolId) throws SQLException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        List resp=null;
        
        System.out.println(rolId);
        String[] sSepara = rolId.split(":");
        lFilter.add(new Long(sSepara[1]));
        lFilter.add(new Long(sSepara[1]));
        lFilter.add(new Long(sSepara[0]));
       
            
           lRet = DataAccessObject.select(GET_COMBO_SQL_PERMISIONS2,lFilter,null,new ConnectorVO());
        
           
            return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        PermissionsDO doTmp = (PermissionsDO)doFilter;
        if (doTmp.getFunId() > 0)
            hmRet.put("p.fun_id", new Long(doTmp.getFunId()));
        if (doTmp.getTperId() > 0)
            hmRet.put("p.tper_id", new Long(doTmp.getTperId()));
        if (doTmp.getRolId() > 0)
            hmRet.put("p.rol_id", new Long(doTmp.getRolId()));
        return hmRet;
    }
    
    private static final String GET_Dato = 
    "select count(*) CONT from permissions where fun_id= ? and tper_id = ? and rol_id=?";
    
    public static long getValida(PermissionsDO voFilter) throws SQLException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long cont=0;
        lFilter.add(new Long(voFilter.getFunId()));
        lFilter.add(new Long(voFilter.getTperId()));
        lFilter.add(new Long(voFilter.getRolId()));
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
    
    private static final String GET_Permissos = 
        "select rol_id, tper_id, fun_id from permissions where rol_id=? and tper_id=? and fun_id=? ";

    public static List getPermisos(PermissionsDO filtro) throws SQLException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        List resp=null;
        
        lFilter.add(new Long(filtro.getRolId()));
        lFilter.add(new Long(filtro.getTperId()));
        lFilter.add(new Long(filtro.getFunId()));
       
            
           lRet = DataAccessObject.select(GET_Permissos,lFilter,null,new ConnectorVO());
        
           
            return lRet;
    }
    
    private static final String GET_Per = 
    "select count(*) CONT from permissions where rol_id=? and tper_id=? and fun_id=?";
    
    public static long getPer(PermissionsVO voFilter) throws SQLException, 
                                                             SCAException {
       
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long cont=0;
        lFilter.add(new Long(voFilter.getRolId()));
        lFilter.add(new Long(voFilter.getTperId()));
        lFilter.add(new Long(voFilter.getFunId()));
        
        try {
            
            lRet = DataAccessObject.select(GET_Per,lFilter,null,new ConnectorVO());
            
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


