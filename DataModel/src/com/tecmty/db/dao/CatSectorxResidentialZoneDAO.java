package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatSectorxResidentialZoneDO;
import com.tecmty.db.bean.CatSectorxResidentialZoneVO;
import com.tecmty.db.bean.CatTowersDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatSectorxResidentialZoneDAO extends DataAccessObject {
    private static final CatSectorxResidentialZoneDO CatSectorxResidentialZone = 
        new CatSectorxResidentialZoneDO();

    public CatSectorxResidentialZoneDAO() {
    }
  
    public static List select(CatResidentialZoneDO doFilter, 
                              CatResidentialZoneDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatSectorxResidentialZone, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatSectorxResidentialZoneDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatSectorxResidentialZoneDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatSectorxResidentialZoneDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatSectorxResidentialZone, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatSectorxResidentialZone, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatSectorxResidentialZoneDO doNewVal, 
                             CatSectorxResidentialZoneDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String SUBXSEC_VO_SQL = 
        "SELECT edo,sub_id,sec_id," + 
        "(SELECT sub_name FROM SUBSYSTEM WHERE sub_id = a.sub_id)sub_name,(SELECT sec_name FROM SECTORS WHERE sec_id = a.sec_id)sec_name " + 
        "FROM (" +
        "SELECT 0 EDO ,SUB_ID,SEC_ID FROM SUB_X_SEC WHERE SXS_STATUS = ?";

    public static List getSectorResidentialZoneVO(long rznId) throws SCAException {
        String sSQL = SUBXSEC_VO_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        lFilter.add(Constants.ACTIV);
        if(rznId != -1){
        sSQL += 
                "MINUS SELECT 0 EDO ,SUB_ID,SEC_ID FROM SECTOR_X_RESIDENTIAL_ZONE WHERE RZN_ID = ?";
        lFilter.add(new Long(rznId));
        sSQL += 
                " UNION SELECT 1 EDO ,SUB_ID,SEC_ID FROM SECTOR_X_RESIDENTIAL_ZONE WHERE RZN_ID = ?";
        lFilter.add(new Long(rznId));
        }
        sSQL += ")a order by SUB_ID,SEC_ID,EDO";

        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(CatSectorxResidentialZoneVO.buildFromDO((HashMap)i.next()));

        } catch (SQLException e) {
            throw new SCAException(e);
        }

        return lRet;

    }
    
    private static final String SUB_SEC_RZN = 
    "SELECT tbl.SUB_ID,(select sub_name from subsystem where sub_id = tbl.sub_id) SUB_NAME," + 
    "tbl.SEC_ID, (select sec_name from sectors where sec_id = tbl.sec_id) SEC_NAME " + 
    "FROM SECTOR_X_RESIDENTIAL_ZONE tbl " + 
    "WHERE tbl.RZN_ID = ? " +
    "order by tbl.sub_id,tbl.sec_id";
    
    /** Metodo para regresar el subsistema de la colonia
     * @params rznId = Identificador de la colonia*/
    public static List getSubsistemaSector(long rznId) throws SCAException{

        List lRet = new ArrayList();
        try {
            List lParams = new ArrayList();
            lParams.add(new Long(rznId));
            for (Iterator i = 
                 select(SUB_SEC_RZN, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                 List lTmp = new ArrayList();
                 HashMap hmTmp = (HashMap)i.next();
                lTmp.add(0,SubsystemDO.buildFromDO(hmTmp));
                lTmp.add(1,SectorsDO.buildFromDO(hmTmp));
                lRet.add((Object)lTmp);
            }
    
        } catch (SQLException e) {
            throw new SCAException(e);
        }
            return lRet;
    }
    public static List getTower(Connection con) throws SQLException
    {
        List lRet = new ArrayList();
        /*List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );*/
        
        for (Iterator i = DataAccessObject.select(GET_TOWER, /*lParams,*/ con, new ConnectorVO()).iterator(); i.hasNext(); )
        lRet.add(CatTowersDO.buildFromDO((HashMap)i.next()));
    
        return lRet;
    }
    private static final String GET_TOWER =
    "SELECT DISTINCT TRZ.TO_ID, CT.TO_NAME\n" + 
    "FROM CAT_TOWERS CT, TOWER_X_RESIDENTIAL_ZONE TRZ\n" + 
    "WHERE CT.TO_ID = TRZ.TO_ID\n" +
    "AND TRZ.RZN_ID > 0 ORDER BY TRZ.TO_ID ASC ";
    
    
    /** Metodo para regresar la lista de torres que le corresponden a la colonia
     * @params rznId = Identificador de la colonia*/
  public static List getTowersXRzn(long rznId) throws SCAException{

        List lRet = new ArrayList();
        try {
            List lParams = new ArrayList();
            lParams.add(new Long(rznId));
            for (Iterator i = 
                 select(TOWER_X_RZN, lParams, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                 List lTmp = new ArrayList();
                 HashMap hmTmp = (HashMap)i.next();
                 lTmp.add(0,CatTowersDO.buildFromDO(hmTmp));
                 lRet.add((Object)lTmp);
            }
    
        } catch (SQLException e) {
            throw new SCAException(e);
        }
            return lRet;
    }
    
    private static final String TOWER_X_RZN = 
    "SELECT TRZ.RZN_ID, TRZ.TO_ID, CT.TO_NAME\n" + 
    "FROM CAT_RESIDENTIAL_ZONE CRZ, CAT_TOWERS CT, TOWER_X_RESIDENTIAL_ZONE TRZ\n" + 
    "WHERE 1=1\n" + 
    "AND CRZ.RZN_ID = TRZ.RZN_ID\n" + 
    "AND CT.TO_ID = TRZ.TO_ID\n" +
    "AND TRZ.RZN_ID = ? ";


    public static List getTowersAjax(long rznId) throws Exception{
        
        List lRet = new ArrayList();
        
            List lParams = new ArrayList();
            lParams.add(new Long(rznId));
             for (Iterator i = DataAccessObject.select(TOWER_AJAX, lParams, null, new ConnectorVO()).iterator(); i.hasNext(); ){
                lRet.add( (HashMap)i.next());
             }
            return lRet;
    }
    
    private static final String TOWER_AJAX = 
    "SELECT TRZ.TO_ID, CT.TO_NAME\n" + 
    "FROM CAT_RESIDENTIAL_ZONE CRZ, CAT_TOWERS CT, TOWER_X_RESIDENTIAL_ZONE TRZ\n" + 
    "WHERE 1=1\n" + 
    "AND CRZ.RZN_ID = TRZ.RZN_ID\n" + 
    "AND CT.TO_ID = TRZ.TO_ID\n" +
    "AND TRZ.RZN_ID = ? ";
    
    public static List getAllTowersAjax(Connection con) throws SQLException
    {
        List lRet = new ArrayList();
        /*List lParams = new ArrayList();
        lParams.add( Constants.ACTIV );*/
        
        for (Iterator i = DataAccessObject.select(GET_TOWER_AJAX, /*lParams,*/ con, new ConnectorVO()).iterator(); i.hasNext(); )
        lRet.add( (HashMap)i.next());
    
        return lRet;
    }
    private static final String GET_TOWER_AJAX =
    "SELECT DISTINCT TRZ.TO_ID, CT.TO_NAME\n" + 
    "FROM CAT_TOWERS CT, TOWER_X_RESIDENTIAL_ZONE TRZ\n" + 
    "WHERE CT.TO_ID = TRZ.TO_ID\n" +
    "AND TRZ.RZN_ID > 0 ORDER BY TRZ.TO_ID ASC ";
}

    
