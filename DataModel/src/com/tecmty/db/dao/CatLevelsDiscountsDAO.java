package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatLevelsDiscountsDO;
import com.tecmty.db.bean.CatLevelsDiscountsUsersVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class CatLevelsDiscountsDAO extends DataAccessObject {
    private static Log log = 
        LogFactory.getLog(CatLevelsDiscountsDAO.class);

    private static final CatLevelsDiscountsDO CatDescuentos = 
        new CatLevelsDiscountsDO();

    public CatLevelsDiscountsDAO() {

    }

    private static final String DESCUENTOSQL = 
        "SELECT C.NAME||' '|| C.LASTNAME1||' '|| C.LASTNAME2 AS USUARIO,L.USER_ID, " + 
        "L.LDISC_ID,D.LDISC_DESCRIPTION " + 
        "FROM CAT_USERS C INNER JOIN CAT_LEVELS_DISCOUNTS_X_USERS L ON(C.USER_ID = L.USER_ID) " + 
        "INNER JOIN CAT_LEVELS_DISCOUNTS D ON (D.LDISC_ID = L.LDISC_ID) ";


    public static List getDescuentos(DataObject doFilter, 
                                     String sOrder) throws SQLException {

        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(DESCUENTOSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatLevelsDiscountsUsersVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }


    public static List select(CatLevelsDiscountsDO doFilter, 
                              String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatDescuentos, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatLevelsDiscountsDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatLevelsDiscountsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatLevelsDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatDescuentos, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatDescuentos, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatLevelsDiscountsDO doNewVal, 
                             CatLevelsDiscountsDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatLevelsDiscountsUsersVO voTmp = (CatLevelsDiscountsUsersVO)doFilter;

        if (voTmp.getName() != null)
            hmRet.put("c.name", voTmp.getName());
        if (voTmp.getLastName1() != null)
            hmRet.put("c.lastname1", voTmp.getLastName1());
        if (voTmp.getLastName2() != null)
            hmRet.put("c.lastname2", voTmp.getLastName2());
        if (voTmp.getLdiscId() > 0)
            hmRet.put("d.ldisc_id", new Long(voTmp.getLdiscId()));
        return hmRet;
    }

    private static String LVL_DESCUENTOS_SQL = 
        "SELECT LDISC_ID, LDISC_DESCRIPTION, LDISC_STATUS " + 
        "FROM CAT_LEVELS_DISCOUNTS ";


    public static List getTipoDescuento() {

        String Sql = LVL_DESCUENTOS_SQL;
        String aWhere = "WHERE ";
        Sql += aWhere + "LDISC_STATUS = 'ACTIVO' ORDER BY LDISC_ID";
        List lRet = new ArrayList();
        try {
            for (Iterator i = 
                 DataAccessObject.select(Sql, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); ) {
                lRet.add(CatLevelsDiscountsDO.buildFromDO((HashMap)i.next()));
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return lRet;
    }

   

  
   
}