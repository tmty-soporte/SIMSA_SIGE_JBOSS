package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.AccountStatusDO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class AccountStatusDAO extends DataAccessObject {
    private static Log log = LogFactory.getLog(AccountStatusDAO.class);
    private static final AccountStatusDO AccountStatus = new AccountStatusDO();
    
    public AccountStatusDAO() {
    }
    
    public static List select(AccountStatusDO doFilter, AccountStatusDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(AccountStatus, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(AccountStatusDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(AccountStatusDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(AccountStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(AccountStatus, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(AccountStatus, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(AccountStatusDO doNewVal, AccountStatusDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    /**
     * Se cambia el método de deleteStatus para que pueda borrar los estatus EN PAGO y APLICANDO PAGO
     **/
    public static final String SQL_DELETE_STATUS= "delete from acc_proc_status where 1=1 and id = ? and acc_proc_status in (?,?)";

    public static long deleteStatus(String accId, String userId, String folId, long idAccProc, String localidad) throws Exception {
        
        long iRet = 0;
        String sSQL = SQL_DELETE_STATUS;
        ArrayList lParams = new ArrayList();
        lParams.add(new Long(idAccProc));
        lParams.add(Constants.PAGO_PROCESO);
        lParams.add(Constants.PAGO_ACTIVO);
            Connection con = null;
            try{
            	ConnectorVO conector = new ConnectorVO(localidad);
                con = DBConnector.getConnectionReadCommitted(conector.getUrl_Str(),
                		conector.getDoSchema(),
                		conector.getPassword(),
                		conector.getDataSourceName(),
                		conector.getDataSourceConnection(),
                		Constants.DRIVER);
                                                   
            // Si la cuenta tiene valor se agrega la condicion 
            if(!accId.equals("") && !accId.equals(null)){
                sSQL += " and acc_id = ? ";
                lParams.add(accId);
            }
        
            // Si el folio tiene valor se agrega la condicion
            if(!folId.equals("") && !folId.equals(null)){
                sSQL += " and fol_id = ? ";
                lParams.add(folId);
            }
            // Si el usuario tiene valor se agrega la condicion
            if(!userId.equals("") && !userId.equals(null)){
                sSQL += " and acc_user = ? ";
                lParams.add(userId);
            }

            iRet = DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
            con.commit();
            
            } catch (Exception e) {
                log.error( "Error al eliminar ACC_PROC_STATUS: " + e.getMessage() );
                try {
                    con.rollback();
                } catch (SQLException f) {
                    throw new SCAException(f);
                }
                if(con!=null){
                    con.close();
                }
                throw e;
            }
            finally{
                if(con!=null){
                    con.close();
                }
            }
            return iRet;
    }

    public static long deleteStatus(String accId, String userId, String folId, long idAccProc) throws Exception {
        
        long iRet = 0;
        String sSQL = SQL_DELETE_STATUS;
        ArrayList lParams = new ArrayList();
        lParams.add(new Long(idAccProc));
        lParams.add(Constants.PAGO_PROCESO);
        lParams.add(Constants.PAGO_ACTIVO);
            Connection con = null;
            try{
            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                   Constants.DO_SCHEMA, 
                                                   Constants.PASSWORD, 
                                                   Constants.DATASOURCE_NAME, 
                                                   Constants.DATA_SOURCE_CONNECTION, 
                                                   Constants.DRIVER);
                                                   
            // Si la cuenta tiene valor se agrega la condicion 
            if(!accId.equals("") && !accId.equals(null)){
                sSQL += " and acc_id = ? ";
                lParams.add(accId);
            }
        
            // Si el folio tiene valor se agrega la condicion
            if(!folId.equals("") && !folId.equals(null)){
                sSQL += " and fol_id = ? ";
                lParams.add(folId);
            }
            // Si el usuario tiene valor se agrega la condicion
            if(!userId.equals("") && !userId.equals(null)){
                sSQL += " and acc_user = ? ";
                lParams.add(userId);
            }

            iRet = DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
            con.commit();
            
            } catch (Exception e) {
                log.error( "Error al eliminar ACC_PROC_STATUS: " + e.getMessage() );
                try {
                    con.rollback();
                } catch (SQLException f) {
                    throw new SCAException(f);
                }
                if(con!=null){
                    con.close();
                }
                throw e;
            }
            finally{
                if(con!=null){
                    con.close();
                }
            }
            return iRet;
    }
    
    private static final String GET_PRINTER_NAME_SQL = 
        "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'LOG_FLAG'";
        
    public static boolean getLogFlag() {
        List lTmp = new ArrayList();
        try {
            lTmp = 
            DataAccessObject.select(GET_PRINTER_NAME_SQL, null, new ConnectorVO());
        } catch (SQLException e) {
            log.error("Error al obtener el nombre de la impresora");
        }
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            if (((String)(hmRow).get("VALUE")).equals("TRUE")){
                return true;
            } else {
                return false;
            }
        } else
            return false;
    }
    
    private static final String GET_PRINTER_NAME_BY_LOCATION_SQL = 
            "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'LOG_FLAG'";
            
        public static boolean getLogFlag(String localidad) {
            List lTmp = new ArrayList();
            
            //String sSQL = String.format(GET_PRINTER_NAME_BY_LOCATION_SQL, localidad);
            
            try {
                lTmp = 
                DataAccessObject.select(GET_PRINTER_NAME_SQL, null, new ConnectorVO(localidad));
            } catch (SQLException e) {
            	log.error(e.getMessage());
                log.error("Error al obtener el nombre de la impresora");
            }
            if (lTmp.size() != 0) {
                HashMap hmRow = (HashMap)lTmp.get(0);
                if (((String)(hmRow).get("VALUE")).equals("TRUE")){
                    return true;
                } else {
                    return false;
                }
            } else
                return false;
        }
}
