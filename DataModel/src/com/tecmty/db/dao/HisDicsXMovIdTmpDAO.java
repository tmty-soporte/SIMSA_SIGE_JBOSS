package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.RelationShipUuidDO;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.HisDicsXMovIdTmpDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisDicsXMovIdTmpDAO extends DataAccessObject {
    private static final HisDicsXMovIdTmpDO HisDicsXMovIdTmpId = new HisDicsXMovIdTmpDO();

    public HisDicsXMovIdTmpDAO() {
    }

    public static List select(HisDicsXMovIdTmpDO doFilter, HisDicsXMovIdTmpDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisDicsXMovIdTmpId, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisDicsXMovIdTmpDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisDicsXMovIdTmpDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisDicsXMovIdTmpDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisDicsXMovIdTmpId, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisDicsXMovIdTmpId, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisDicsXMovIdTmpDO doNewVal, HisDicsXMovIdTmpDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
}
