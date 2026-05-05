package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PermisosVO;
import com.tecmty.db.bean.PermissionsDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PermisosDAO extends DataAccessObject{
    
    
    private static final PermissionsDO Permissions = new PermissionsDO();
    public PermisosDAO() {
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
    
    private static final String busqSQL = 
        "SELECT DISTINCT  \n" + 
        "               M.MOD_ID,  \n" + 
        "               M.MOD_NAME,  \n" + 
        "               S.SCR_ID,  \n" + 
        "               S.SCR_TITLE,  \n" + 
        "               P.TPER_ID,  \n" + 
        "               TP.TPER_DESCRIPTION, \n" + 
        "               R.ROL_ID,  \n" + 
        "               R.ROL_NAME, R.ROL_STATUS  \n" + 
        "        FROM MODULES M  \n" + 
        "             INNER JOIN SCREENS S ON (M.MOD_ID=S.MOD_ID) \n" + 
        "             INNER JOIN FUNCTIONALITIES F ON (S.SCR_ID=F.SCR_ID) \n" + 
        "             INNER JOIN PERMISSIONS P ON (P.FUN_ID=F.FUN_ID) \n" + 
        "             INNER JOIN TYPE_PERMISSIONS TP ON (P.TPER_ID=TP.TPER_ID) \n" + 
        "             INNER JOIN ROLES R ON (R.ROL_ID=P.ROL_ID) ";

    public static List getBusq (PermisosVO voFilter, 
                                        String sOrder) throws SQLException, 
                                                     SCAException {
        String sSQL = busqSQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sTmp=null;
        String sWhereAnd = "WHERE 1=1 ";
        
        lTmp = voFilter.getRolId();
        sTmp=voFilter.getRolStatus();
        if (lTmp != 0) {
            sSQL += sWhereAnd +" AND R.ROL_ID=? ";
            lFilter.add(new Long(lTmp));
            if (sTmp != null) {
                sSQL += " AND R.ROL_STATUS=? ";
                lFilter.add(new String(sTmp));
            }
        }
        else {
            if (sTmp != null) {
                sSQL += sWhereAnd + " AND R.ROL_STATUS=? ";
                lFilter.add(new String(sTmp));
            }
            
        }
        
        
       
        
        lTmp = voFilter.getModId();
        if (lTmp != 0) {
            sSQL +=  " AND M.MOD_ID = ? ";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getScrId();
        if (lTmp != 0) {
            sSQL += " AND S.SCR_ID = ? ";
            lFilter.add(new Long(lTmp));
        }
        lTmp = voFilter.getTperId();
        if (lTmp != 0) {
            sSQL += " AND P.TPER_ID=?";
            lFilter.add(new Long(lTmp));
        }
        
       
        
        
        if (sOrder != null) {
            sSQL += sOrder;
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PermisosVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    private static final String busqSQL2 = 
        "select rol_id, rol_name, rol_status from roles ";
    
    public static List getBusq2 (PermisosVO voFilter) throws SQLException, 
                                                     SCAException {
        String sSQL = busqSQL2;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        long lTmp = 0;
        String sWhereAnd = "WHERE 1=1 ";
        
        lTmp = voFilter.getRolId();
        if (lTmp != 0) {
            sSQL += sWhereAnd +" AND ROL_ID=? ";
            lFilter.add(new Long(lTmp));
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PermisosVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    private static final String busqSQL3 = 
        "SELECT DISTINCT \n" + 
        "       FUN_ID \n" + 
        "FROM FUNCTIONALITIES WHERE SCR_ID = ?";
    
    public static long getFunId (long voFilter) throws SQLException, 
                                                     SCAException {
        
        List lFilter = new ArrayList();
        //lFilter.add(new Long(voFilter.getScrId()));
         lFilter.add(new Long(voFilter));
         
        return ((Double)(((HashMap)DataAccessObject.select(busqSQL3, lFilter, null, new ConnectorVO()).get(0)).get("FUN_ID"))).longValue();
        /*try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PermisosVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }*/

        //return lRet;
    }
    
    
     private static final String moduloSQL=
    "SELECT DISTINCT(MOD_ID), MOD_NAME FROM\n" + 
    "(\n" + 
    "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "FROM FUNC_X_PERMISSIONS FXP, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
    "WHERE \n" + 
    "S.MOD_ID = M.MOD_ID\n" + 
    "AND F.SCR_ID = S.SCR_ID\n" + 
    "AND F.FUN_ID = FXP.FUN_ID\n" + 
    "AND TP.TPER_ID = FXP.TPER_ID\n" + 
    "AND MOD_STATUS='ACTIVO'\n" + 
    "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "MINUS\n" + 
    "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
    "WHERE \n" + 
    "S.MOD_ID = M.MOD_ID\n" + 
    "AND F.SCR_ID = S.SCR_ID\n" + 
    "AND F.FUN_ID = P.FUN_ID\n" + 
    "AND TP.TPER_ID = P.TPER_ID\n" + 
    "AND MOD_STATUS='ACTIVO'\n" + 
    "AND P.ROL_ID=? \n" + 
    "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    ") ORDER BY MOD_ID,MOD_NAME" ;
   

    public static List getModulo (PermisosVO voFilter) throws SQLException, 
                                                     SCAException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        lFilter.add(new Long (voFilter.getRolId()));
        
        
        try {

            for (Iterator i = 
                 select(moduloSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PermisosVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    
    
    
    private static final String pantallasSQL=
    "SELECT DISTINCT(SCR_ID), mod_id,SCR_TITLE FROM\n" + 
    "(\n" + 
    "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "FROM FUNC_X_PERMISSIONS FXP, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
    "WHERE \n" + 
    "S.MOD_ID = M.MOD_ID\n" + 
    "AND F.SCR_ID = S.SCR_ID\n" + 
    "AND F.FUN_ID = FXP.FUN_ID\n" + 
    "AND TP.TPER_ID = FXP.TPER_ID\n" + 
    "AND M.MOD_ID=?\n" + 
    "AND MOD_STATUS='ACTIVO'\n" + 
    "AND SCR_STATUS='ACTIVO'\n" + 
    "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "MINUS\n" + 
    "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
    "WHERE \n" + 
    "S.MOD_ID = M.MOD_ID\n" + 
    "AND F.SCR_ID = S.SCR_ID\n" + 
    "AND F.FUN_ID = P.FUN_ID\n" + 
    "AND TP.TPER_ID = P.TPER_ID\n" + 
    "AND MOD_STATUS='ACTIVO'\n" + 
    "AND SCR_STATUS='ACTIVO'\n" + 
    "AND P.ROL_ID=?\n" + 
    "AND M.MOD_ID=?\n" + 
    "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    ") ORDER BY SCR_ID,MOD_ID,SCR_TITLE";
    
    public static List getPantalla (PermisosVO voFilter) throws SQLException, 
                                                     SCAException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        lFilter.add(new Long (voFilter.getModId()));
        lFilter.add(new Long (voFilter.getRolId()));
        lFilter.add(new Long (voFilter.getModId()));
        
        
        
        try {

            for (Iterator i = 
                 select(pantallasSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PermisosVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    private static final String permisosSQL=
    "SELECT DISTINCT(TPER_ID),TPER_DESCRIPTION FROM\n" + 
    "(\n" + 
    "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "FROM FUNC_X_PERMISSIONS FXP, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
    "WHERE \n" + 
    "S.MOD_ID = M.MOD_ID\n" + 
    "AND F.SCR_ID = S.SCR_ID\n" + 
    "AND F.FUN_ID = FXP.FUN_ID\n" + 
    "AND TP.TPER_ID = FXP.TPER_ID\n" + 
    "AND M.MOD_ID=?\n" + 
    "AND MOD_STATUS='ACTIVO'\n" + 
    "AND SCR_STATUS='ACTIVO'\n" + 
    "AND S.SCR_ID IN (?)\n" + 
    "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "MINUS\n" + 
    "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
    "WHERE \n" + 
    "S.MOD_ID = M.MOD_ID\n" + 
    "AND F.SCR_ID = S.SCR_ID\n" + 
    "AND F.FUN_ID = P.FUN_ID\n" + 
    "AND TP.TPER_ID = P.TPER_ID\n" + 
    "AND MOD_STATUS='ACTIVO'\n" + 
    "AND SCR_STATUS='ACTIVO'\n" + 
    "AND P.ROL_ID=?\n" + 
    "AND M.MOD_ID=?\n" + 
    "AND S.SCR_ID IN (?)\n" + 
    "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
    ") ORDER BY TPER_ID,TPER_DESCRIPTION";
    
    public static List getPermisos (PermisosVO voFilter) throws SQLException, 
                                                     SCAException {
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        lFilter.add(new Long (voFilter.getModId()));
        lFilter.add(new Long (voFilter.getScrId()));
        lFilter.add(new Long (voFilter.getRolId()));
        lFilter.add(new Long (voFilter.getModId()));
        lFilter.add(new Long (voFilter.getScrId()));
        
        
        
        try {

            for (Iterator i = 
                 select(permisosSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(PermisosVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;
    }
    
    private static final String GET_Dato = 
    "SELECT DISTINCT \n" + 
    "       M.MOD_ID, \n" + 
    "       M.MOD_NAME, \n" + 
    "       S.SCR_ID, \n" + 
    "       S.SCR_TITLE, \n" + 
    "       F.FUN_ID,\n" + 
    "       F.FUN_DESCRIPTION,\n" + 
    "       R.ROL_ID, \n" + 
    "       R.ROL_NAME\n" + 
    "        FROM MODULES M  \n" + 
    "             INNER JOIN SCREENS S ON (M.MOD_ID=S.MOD_ID) \n" + 
    "             INNER JOIN FUNCTIONALITIES F ON (S.SCR_ID=F.SCR_ID) \n" + 
    "             INNER JOIN PERMISSIONS P ON (P.FUN_ID=F.FUN_ID) \n" + 
    "             INNER JOIN TYPE_PERMISSIONS TP ON (P.TPER_ID=TP.TPER_ID) \n" + 
    "             INNER JOIN ROLES R ON (R.ROL_ID=P.ROL_ID) " +
    "WHERE 1=1  AND R.ROL_ID=?  AND M.MOD_ID = ?  AND S.SCR_ID = ?  AND P.TPER_ID=?";
    
    public static List getValida(PermisosVO voFilter) throws SQLException, 
                                                             SCAException {
       
            List lRet = new ArrayList();
            List lFilter = new ArrayList();
            lFilter.add(new Long(voFilter.getRolId()));
            lFilter.add(new Long(voFilter.getModId()));
            lFilter.add(new Long(voFilter.getScrId()));
            lFilter.add(new Long(voFilter.getTperId()));
            
            try {

                for (Iterator i = 
                     select(GET_Dato, lFilter, null, new ConnectorVO()).iterator(); 
                     i.hasNext(); )
                    lRet.add(PermisosVO.buildFromDO((HashMap)i.next()));
            } catch (SQLException e) {
                throw new SCAException(e);
            }

            return lRet;
    }
    
    private static final String GET_ROL_SEQ = 
        "SELECT (SEQ_ROLES.NEXTVAL)-1 SEQ FROM dual";
    
    public static long getRolSeq(Connection conGlobal) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_ROL_SEQ, conGlobal, new ConnectorVO()).get(0)).get("SEQ"))).longValue();
    }
    
    
}
