package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatBuildersDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CatBuildersDAO extends DataAccessObject{
    private static final CatBuildersDO CatBuilders = new CatBuildersDO();
    
    public static List select(CatBuildersDO doFilter, CatBuildersDO doOrder,
                            Connection conGlobal) throws SQLException{
    List lRet = new ArrayList();
    ConnectorVO conVO = new ConnectorVO();
    for (Iterator i =
        select(CatBuilders, doFilter, doOrder, conGlobal, conVO).iterator();
        i.hasNext(); ){
            lRet.add(CatBuildersDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    public static int insert(CatBuildersDO doRow, Connection conGlobal ) 
                                                    throws SQLException {
        ConnectorVO conVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, conVO);
    }
    
    public static int delete(CatBuildersDO doFilter, Connection conGlobal)
                                    throws SQLException{
        ConnectorVO conVO = new ConnectorVO();
        return delete(CatBuilders, doFilter, conGlobal, conVO);
    }
     
     public static int deleteMany(List doFilter, Connection conGlobal)
                                        throws SQLException{
        ConnectorVO conVO = new ConnectorVO();
        return deleteMany(CatBuilders, doFilter, conGlobal, conVO);    
    }
    public static int update(CatBuildersDO doNewVal, CatBuildersDO doFilter,
                            Connection conGlobal) throws SQLException {
      ConnectorVO conVO = new ConnectorVO();
      return DataAccessObject.update(doNewVal, doFilter, conGlobal, conVO);
     }
    
}
