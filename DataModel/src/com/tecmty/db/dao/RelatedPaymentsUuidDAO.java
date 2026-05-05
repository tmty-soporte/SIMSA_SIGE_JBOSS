package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.RelatedPaymentsUuidDO;
import com.tecmty.db.bean.RelationShipUuidDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class RelatedPaymentsUuidDAO extends DataAccessObject{
    private static final RelatedPaymentsUuidDO RelatedPaymentsUuid = new RelatedPaymentsUuidDO();
    public RelatedPaymentsUuidDAO() {
    }
    
    public static List select(RelatedPaymentsUuidDO doFilter,  RelatedPaymentsUuidDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(RelatedPaymentsUuid, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(RelatedPaymentsUuidDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(RelatedPaymentsUuidDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(RelatedPaymentsUuidDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(RelatedPaymentsUuid, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(RelatedPaymentsUuid, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(RelatedPaymentsUuidDO doNewVal, RelatedPaymentsUuidDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}
