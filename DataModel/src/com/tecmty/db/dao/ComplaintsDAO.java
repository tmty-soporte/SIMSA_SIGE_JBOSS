package com.tecmty.db.dao;

import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ComplaintsDO;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;

import com.tecmty.db.bean.TecnicosVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class ComplaintsDAO extends DataAccessObject {
    private static final ComplaintsDO Complaints = new ComplaintsDO();

    public ComplaintsDAO() {
    }

    public static List select(ComplaintsDO doFilter, ComplaintsDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             select(Complaints, doFilter, doOrder, conGlobal, connectorVO).iterator(); 
             i.hasNext(); )
            lRet.add(ComplaintsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(ComplaintsDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(ComplaintsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(Complaints, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(Complaints, doFilter, conGlobal, connectorVO);
    }

    public static int update(ComplaintsDO doNewVal, ComplaintsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }
    
    private static final String TECNICOS = 
    "SELECT TE.TCHN_ID , C.NAME||' '||C.LASTNAME1||' '|| C.LASTNAME2 NAME\n" + 
    "FROM TECHNICIANS TE \n" + 
    "INNER JOIN CAT_USERS C ON (C.USER_ID = TE.USER_ID)\n" + 
    "INNER JOIN CAT_DEPARTMENTS D ON (D.DEPT_ID = TE.DEPT_ID)\n" + 
    "WHERE D.DEPT_ID = ? AND TE.TCHN_STATUS = 'ACTIVO'";
    
    /** Metodo para regresar el subsistema de la colonia
     * @params rznId = Identificador de la colonia*/
    public static List getTecnicos(long tchnId) throws SCAException{

        List lRet = new ArrayList();
        try {
            List lParams = new ArrayList();
            lParams.add(new Long(tchnId));
            for (Iterator i = 
                 select(TECNICOS, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                 List lTmp = new ArrayList();
                 HashMap hmTmp = (HashMap)i.next();
                lTmp.add(0,TecnicosVO.buildFromDO(hmTmp));
                lRet.add((Object)lTmp);
            }
    
        } catch (SQLException e) {
            throw new SCAException(e);
        }
            return lRet;
    }
}
