package com.tecmty.mariadb.dao;

import com.tecmty.mariadb.bean.AccountsDO;
import com.tecmty.mariadb.MariaConnectorVO;
import com.tecmty.mariadb.MariaDataAccessObject;

import java.sql.Connection;
import java.sql.SQLException;

public class AccountsDAO extends MariaDataAccessObject {
    public AccountsDAO() {
    }
    public static int replace(AccountsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return MariaDataAccessObject.replace(doRow, conGlobal, new MariaConnectorVO());
    }
    public static int delete(AccountsDO doRow, 
                             Connection conGlobal) throws SQLException {
        return MariaDataAccessObject.delete(doRow,doRow,conGlobal, new MariaConnectorVO());
    }
}
