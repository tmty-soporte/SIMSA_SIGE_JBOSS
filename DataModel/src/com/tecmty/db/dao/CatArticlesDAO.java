package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatArticlesDO;
import com.tecmty.db.bean.CatArticlesVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatArticlesDAO extends DataAccessObject {
    private static final CatArticlesDO CatArticles = new CatArticlesDO();

    public CatArticlesDAO() {
    }

    public static List select(CatArticlesDO doFilter, CatArticlesDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatArticles, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatArticlesDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatArticlesDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(CatArticlesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatArticles, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatArticles, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(CatArticlesDO doNewVal, CatArticlesDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String voSQL = 
        "SELECT ca.art_id, ca.art_status, cd.dmt_des3, cm.med_description" + 
        "  FROM cat_articles ca INNER JOIN cat_diameter cd ON (ca.dmt_id = " + 
        " cd.dmt_id) " + 
        "INNER JOIN cat_medidores cm ON (ca.med_id = cm.med_id) ";

    public static List getVO(DataObject doFilter, 
                             String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(voSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatArticlesVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        CatArticlesDO doTmp = (CatArticlesDO)doFilter;
        if (doTmp.getArtId() > 0)
            hmRet.put("ca.art_id", new Long(doTmp.getArtId()));
        if (doTmp.getMedId() >= 0)
            hmRet.put("cm.med_id", new Long(doTmp.getMedId()));
        if (doTmp.getDmtId() >= 0)
            hmRet.put("cd.dmt_id", new Long(doTmp.getDmtId()));
        if (doTmp.getArtStatus() != null && !doTmp.getArtStatus().equals(""))
            hmRet.put("ca.art_status", new String(doTmp.getArtStatus()));
        return hmRet;
    }

}
