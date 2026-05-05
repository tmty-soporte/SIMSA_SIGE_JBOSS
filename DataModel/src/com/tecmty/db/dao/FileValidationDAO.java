package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FileValidationDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class FileValidationDAO extends DataAccessObject {
    private static final FileValidationDO FileValidation = 
        new FileValidationDO();

    public FileValidationDAO() {
    }

    public static List select(FileValidationDO doFilter, 
                              FileValidationDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(FileValidation, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FileValidationDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(FileValidationDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(FileValidation, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(FileValidationDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(FileValidationDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(FileValidationDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(FileValidation, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(FileValidation, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(FileValidationDO doNewVal, 
                             FileValidationDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
}

