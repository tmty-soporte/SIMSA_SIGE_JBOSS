package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.CatEstudioSocioEconDO;
import com.tecmty.db.bean.CatEstudioSocioEconVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatEstudioSocioEconDAO extends DataAccessObject {
    private static final CatEstudioSocioEconDO CatEstudioSocioEcon = 
        new CatEstudioSocioEconDO();

    public CatEstudioSocioEconDAO() {
    }

    public static List select(CatEstudioSocioEconDO doFilter, 
                              CatEstudioSocioEconDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatEstudioSocioEcon, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(CatEstudioSocioEconDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatEstudioSocioEconDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatEstudioSocioEconDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatEstudioSocioEcon, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatEstudioSocioEcon, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatEstudioSocioEconDO doNewVal, 
                             CatEstudioSocioEconDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    private static final String voSQL = 
        "SELECT S.SES_ID, S.ACC_ID, S.SES_HHOLD, S.SES_OCUPANTS, S.SES_WORKNGO, S.OWN_ID, S.HT_ID, " + 
        "S.SES_HT_OTHER, S.SES_ROOMQTY, S.SES_LIVROOM, S.SES_KITCHEN, S.SES_BATHQTY, S.SES_FOSSA, S.SES_YARD, " + 
        "S.SES_GARDEN, S.SES_WALL, S.SES_FLOOR, S.SES_ROOF, S.SES_FACADE, S.SES_GENCOND, S.SES_MED, " + 
        "S.SES_LECT, S.SES_MED_LOC, S.SES_WINTAKE, S.SES_AIRCOND, S.SES_TECOBS, S.SES_FCINCOME, " + 
        "S.SES_OTHERINCOME1, S.SES_OTHERINCOME2, S.SES_FOOD_SPEND, S.SES_RENT_SPEND, " + 
        "S.SES_LIGHT_SPEND, S.SES_CLOTH_SPEND, S.SES_GAS_SPEND, S.SES_PHONE_SPEND, " + 
        "S.SES_TV_SPEND, S.SES_CAR_SPEND, S.SES_TRANS_SPEND, S.SES_OTHER_SPEND, S.SES_STATUS, " + 
        "S.SES_MOTIVE, S.SES_RESOLUTION, S.SES_ECONOBS, S.CREATED_DATETIME, S.CREATED_USER, " + 
        "S.SES_WASHMACHINE, S.SES_CAPTURE_DATE, C.CLN_NAME || ' ' || C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 NOMBRE, " + 
        "L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(R.RZN_NAME,NULL,'',' COL. ' ||R.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) DIRECCION, " + 
        "O.OWN_DESCRIPTION, H.HT_DESCRIPTION " + 
        "FROM CAT_SOCIAL_ECONOMIC_STUDY S " + 
        "INNER JOIN ACCOUNTS A ON (A.ACC_ID = S.ACC_ID) " + 
        "INNER JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID) " + 
        "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " + 
        "INNER JOIN CAT_RESIDENTIAL_ZONE R ON (R.RZN_ID = L.RZN_ID) " + 
        "LEFT JOIN CAT_HOUSE_TYPE H ON (H.HT_ID = S.HT_ID) " + 
        "LEFT JOIN CAT_OWN_TYPE O ON (O.OWN_ID = S.OWN_ID) ";

    public static List getCatEstudioSocioEconVO(DataObject doFilter, 
                                                String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(voSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatEstudioSocioEconVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static CatEstudioSocioEconVO getSesRow(CatEstudioSocioEconVO doFilter) throws SQLException {
        HashMap hmFilter = do2hmFilterSesId(doFilter);
        HashMap hmRow = 
            (HashMap)select(voSQL, hmFilter, null, null, new ConnectorVO()).get(0);
        CatEstudioSocioEconVO voRet = 
            (CatEstudioSocioEconVO)CatEstudioSocioEconVO.buildFromDO(hmRow);
        return voRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet;
        hmRet = new HashMap();
        CatEstudioSocioEconDO doTmp = (CatEstudioSocioEconDO)doFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("S.ACC_ID", new Long(doTmp.getAccId()));
        if (doTmp.getSesStatus() != null && doTmp.getSesStatus().length() > 0)
            hmRet.put("S.SES_STATUS", doTmp.getSesStatus());
        return hmRet;
    }

    private static HashMap do2hmFilterSesId(DataObject doFilter) {
        HashMap hmRet;
        hmRet = new HashMap();
        CatEstudioSocioEconDO doTmp = (CatEstudioSocioEconDO)doFilter;
        if (doTmp.getSesId() > 0)
            hmRet.put("S.SES_ID", new Long(doTmp.getSesId()));
        return hmRet;
    }

    private static final String accountsVoSQL = 
        "SELECT A.ACC_ID, C.CLN_NAME || ' ' || C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 NOMBRE, L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(R.RZN_NAME,NULL,'',' COL. ' ||R.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE) DIRECCION " + 
        "FROM ACCOUNTS A " + "INNER JOIN CLIENTS C ON (C.CLN_ID = A.CLN_ID)" + 
        "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID)" + 
        "INNER JOIN CAT_RESIDENTIAL_ZONE R ON (R.RZN_ID = L.RZN_ID)";

    public static List getAccountsVO(DataObject doFilter, 
                                     String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilterAccounts(doFilter);
        for (Iterator i = 
             select(accountsVoSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(AccountsVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }


    private static HashMap do2hmFilterAccounts(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        AccountsVO doTmp = (AccountsVO)doFilter;
        if (doTmp.getAccId() > 0)
            hmRet.put("A.ACC_ID", new Long(doTmp.getAccId()));
        return hmRet;
    }


}
