package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.DescuentosxConceptosDO;
import com.tecmty.db.bean.DescuentosxConceptosVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class DescuentosxConceptosDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(DescuentosxConceptosDAO.class);
    private static final DescuentosxConceptosDO DescuentosxConceptos = 
        new DescuentosxConceptosDO();

    public DescuentosxConceptosDAO() {
    }

    public static List select(DescuentosxConceptosDO doFilter, 
                              DescuentosxConceptosDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(DescuentosxConceptos, doFilter, doOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(DescuentosxConceptosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(DescuentosxConceptosDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(DescuentosxConceptos, doFilter, sOrder, conGlobal, 
                    new ConnectorVO()).iterator(); i.hasNext(); )
            lRet.add(DescuentosxConceptosDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(DescuentosxConceptosDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(DescuentosxConceptosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(DescuentosxConceptos, doFilter, conGlobal, 
                      new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(DescuentosxConceptos, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(DescuentosxConceptosDO doNewVal, 
                             DescuentosxConceptosDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String CONDISCDESCRIPTIONSQL = 
        "SELECT CC.CON_DESCRIPTION,CC.CON_ID,CD.DISC_DESCRIPTION,CD.DISC_ID,DC.CON_ID,DC.DISC_ID " + 
        "FROM DISCOUNTS_X_CONCEPTS DC " + 
        "INNER JOIN CAT_CONCEPTS CC ON (CC.CON_ID = DC.CON_ID) " + 
        "LEFT JOIN CAT_DISCOUNTS CD ON (CD.DISC_ID = DC.DISC_ID)";

    public static List getConDiscDescription(DataObject doFilter, 
                                             String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        log.debug("hmfilter: " + hmFilter);
        for (Iterator i = 
             select(CONDISCDESCRIPTIONSQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(DescuentosxConceptosVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    /*	private static final String CONDESCRIPTIONSQL =
	"SELECT CC.CON_DESCRIPTION,CC.CON_ID "+
	"FROM CAT_CONCEPTS CC INNER JOIN DISCOUNTS_X_CONCEPTS DC ON (CC.CON_ID = DC.CON_ID) ";
	
	private static final String DISCDESCRIPTIONSQL =
	"SELECT CD.DISC_DESCRIPTION,CD.DISC_ID "+
	"FROM CAT_DISCOUNTS CD INNER JOIN DISCOUNTS_X_CONCEPTS DC ON (CD.DISC_ID = DC.DISC_ID) ";
	
	public static List getConDescription(DataObject doFilter,String sOrder) throws SQLException {
		List lRet = new ArrayList();
		HashMap hmFilter = do2hmFilter(doFilter);
		log.debug("hmfilter: "+hmFilter);
		for (Iterator i =
			 select(CONDESCRIPTIONSQL,hmFilter,sOrder,null).iterator();
			 i.hasNext(); )
			lRet.add(DescuentosxConceptosVO.buildFromDO((HashMap)i.next()));
		return lRet;
	}	
	public static List getDiscDescription(DataObject doFilter,String sOrder) throws SQLException {
		List lRet = new ArrayList();
		HashMap hmFilter = do2hmFilter(doFilter);
		log.debug("hmfilter: "+hmFilter);
		for (Iterator i =
			 select(DISCDESCRIPTIONSQL,hmFilter,sOrder,null).iterator();
			 i.hasNext(); )
			lRet.add(DescuentosxConceptosVO.buildFromDO((HashMap)i.next()));
		return lRet;
	}*/

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet = new HashMap();
        DescuentosxConceptosDO doTmp = (DescuentosxConceptosDO)doFilter;
        if (doTmp.getDiscId() > 0)
            hmRet.put("dc.disc_id", new Long(doTmp.getDiscId()));
        if (doTmp.getConId() > 0)
            hmRet.put("dc.con_id", new Long(doTmp.getConId()));
        return hmRet;
    }

}
