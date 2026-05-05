package com.tecmty.db;

import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.HashMap;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


/**
 * Class to make DataBase Connections
 */
public class DBConnector {
    private static Log log = LogFactory.getLog(DBConnector.class);

    /**
     * Returns a DB connection
     */
    public static Connection getConnection(String url_str, String user_id, 
                                           String passwd, 
                                           String datasource_name, 
                                           boolean datasource_connection,String driver) throws SQLException {
        Connection cRet = null;
        if (datasource_connection) {
            try {
                /*
                System.out.println("con+++++++++++++++++++++++++++++++++++ "+ datasource_name);
                System.out.println("con+++++++++++++++++++++++++++++++++++ "+ url_str);
                System.out.println("con+++++++++++++++++++++++++++++++++++ "+ user_id);
                System.out.println("con+++++++++++++++++++++++++++++++++++ "+ passwd);
                */
                InitialContext ic = new InitialContext();
                DataSource ds = (DataSource)ic.lookup(datasource_name);
                cRet = ds.getConnection();
            } catch (NamingException e) {
                SQLException sqlEx = 
                    new SQLException("Error al obtener la fuente de datos (DataSource)... verifica que este definida bajo " + 
                                     datasource_name);
                sqlEx.initCause(e);
                throw sqlEx;
            }
        } else {
            try {
                Class.forName(driver);
            } catch (ClassNotFoundException e) {
                log.error(e.getMessage(), e);
            }
            cRet = DriverManager.getConnection(url_str, user_id, passwd);
        }
        // el commit lo hacemos manual...
        cRet.setAutoCommit(false);
        // manejamos el nivel de aislamiento de transaccion de la manera mas segura...
        cRet.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
        return cRet;
    }

    public static Connection getConnectionReadCommitted(String url_str, 
                                                        String user_id, 
                                                        String passwd, 
                                                        String datasource_name, 
                                                        boolean datasource_connection,String driver) throws SQLException {
        Connection cRet = null;
        if (datasource_connection) {
            try {
                InitialContext ic = new InitialContext();
                DataSource ds = (DataSource)ic.lookup(datasource_name);
                cRet = ds.getConnection();
            } catch (NamingException e) {
                SQLException sqlEx = 
                    new SQLException("Error al obtener la fuente de datos (DataSource)... verifica que este definida bajo " + 
                                     datasource_name);
                sqlEx.initCause(e);
                throw sqlEx;
            }

        } else {
            try {
                Class.forName(driver);
            } catch (ClassNotFoundException e) {
                log.error(e.getMessage(), e);
            }
            cRet = DriverManager.getConnection(url_str, user_id, passwd);
        }
        // el commit lo hacemos manual...
        cRet.setAutoCommit(false);
        // manejamos el nivel de aislamiento de transaccion de la manera mas segura...
        cRet.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
        return cRet;
    }

    public static Connection getConnectionM(String url, String user, 
                                            String password, 
                                            String driver) throws SQLException {
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            log.debug("Firebird JCA-JDBC driver not found in class path");
            log.error(e.getMessage(), e);
        }
        Connection cRet = null;
        cRet = DriverManager.getConnection(url, user, password);
        cRet.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
        return cRet;
    }

    private static final String GET_SQL = 
        "SELECT\"x_$_$_tHeFoUrHoRsEmEn_$_$_\".\"x_$_$_tHeFoUrHoRsEmEn_$_$_\" FROM DUAL";

    public static long d3ux13m3f015() {
        long iRet = 0;
        try {
            HashMap hmTmp = 
                (HashMap)DataAccessObject.selectBck(GET_SQL, null, new ConnectorVO()).get(0);
            iRet = ((Double)hmTmp.get("x_$_$_tHeFoUrHoRsEmEn_$_$_")).longValue();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }
    
    public static Connection getConnectionReadCommitted(ConnectorVO connVO) throws SQLException {
        Connection cRet = null;
        if ( connVO.getDataSourceConnection() ) {
            try {
                InitialContext ic = new InitialContext();
                DataSource ds = (DataSource)ic.lookup( connVO.getDataSourceName());
                cRet = ds.getConnection();
            } catch (NamingException e) {
                SQLException sqlEx = 
                    new SQLException("Error al obtener la fuente de datos (DataSource)... verifica que este definida bajo " + 
                                     connVO.getDataSourceName());
                sqlEx.initCause(e);
                log.debug(e.getMessage() );
                throw sqlEx;
            }

        } else {
            try {
                Class.forName( connVO.getDriver() );
            } catch (ClassNotFoundException e) {
                log.error(e.getMessage(), e);
            }
            cRet = DriverManager.getConnection( connVO.getUrl_Str(), connVO.getDoSchema(), connVO.getPassword());
        }
        // el commit lo hacemos manual...
        cRet.setAutoCommit(false);
        // manejamos el nivel de aislamiento de transaccion de la manera mas segura...
        cRet.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
        return cRet;
    }
}
