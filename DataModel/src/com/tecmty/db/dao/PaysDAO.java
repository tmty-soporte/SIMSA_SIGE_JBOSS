package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatPayTypeDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.UsersVO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class PaysDAO extends DataAccessObject {
    private static final PaysDO Pays = new PaysDO();

    public PaysDAO() {
    }

    public static List select(PaysDO doFilter, PaysDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Pays, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(PaysDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(PaysDO doRow, 
                             Connection conGlobal, String localidad) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO(localidad));
    }

    public static int delete(PaysDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Pays, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Pays, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(PaysDO doNewVal, PaysDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }

    private static final String GET_USER_CASHIER_SQL = 
        "SELECT CU.USER_ID, CU.LASTNAME1 || ' ' || CU.LASTNAME2 || ' ' || CU.NAME AS USUARIO_NAME, " + 
        "       CD.CDSK_ID, CU.DEPT_ID " + "FROM CAT_USERS CU " + 
        "   INNER JOIN CASH_DESK CD ON (CU.USER_ID = CD.USER_ID) ";

    private static final String FOLIOS_VO_COBROS_SQL = 
        "SELECT F.FOL_ID, C.CLN_ID, C.CLN_LNAME_1 || ' ' || C.CLN_LNAME_2 || ' '|| C.CLN_NAME AS CLIENTE_NAME, C.CLN_FISCAL_ADDR, " + 
        "   NVL( TDF.SUBTOTAL,0) SUBTOTAL, NVL( TDF.TAXES ,0) TAXES " + 
        "FROM FOLIOS F INNER JOIN CLIENTS C ON (F.CLN_ID = C.CLN_ID) INNER JOIN TOTAL_DUE_FOLIOS TDF ON (F.FOL_ID = TDF.FOL_ID)";

    public static DataObject getUserCashier(UsersVO voFilter) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = GET_USER_CASHIER_SQL;
        List lFilter = new ArrayList();
        String sTmp = "";
        String sWhereAnd = "WHERE ";
        sTmp = voFilter.getUserId();
        if (sTmp != null) {
            sSQL += sWhereAnd + "CU.USER_ID = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(UsersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lRet.size() != 0) {
            voFilter = (UsersVO)lRet.get(0);
            return voFilter;
        } else
            return null;
    }

    public static DataObject getUserCashier(UsersVO voFilter, 
                                            Connection con, String localidad) throws SCAException {
        List lRet = new ArrayList();
        String sSQL = GET_USER_CASHIER_SQL;
        List lFilter = new ArrayList();
        String sTmp = "";
        String sWhereAnd = "WHERE ";
        sTmp = voFilter.getUserId();
        if (sTmp != null) {
            sSQL += sWhereAnd + "CU.USER_ID = ? ";
            lFilter.add(sTmp);
            sWhereAnd = "AND ";
        }
        try {

            for (Iterator i = 
                 select(sSQL, lFilter, con, new ConnectorVO(localidad)).iterator(); 
                 i.hasNext(); )
                lRet.add(UsersVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        if (lRet.size() != 0) {
            voFilter = (UsersVO)lRet.get(0);
            return voFilter;
        } else
            return null;
    }

    /*
    private static HashMap do2hmFilterCuenta(PaysVO voFilter) {
        HashMap hmRet = new HashMap();
        PaysVO doTmp = voFilter;
        if (doTmp.getAccId() > -1)
            hmRet.put("A.ACC_ID", new Long(doTmp.getAccId()));
        return hmRet;
    }*/

    public static PaysVO getCobrosFolioVO(PaysVO voFilter, 
                                          String sOrder) throws SQLException {
        PaysVO voRet = null;
        HashMap hmFilter = do2hmFilterFolio(voFilter);
        List lTmp = 
            select(FOLIOS_VO_COBROS_SQL, hmFilter, null, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = (PaysVO)PaysVO.buildFromDO(hmRow);
        }
        return voRet;
    }

    private static HashMap do2hmFilterFolio(PaysVO voFilter) {
        HashMap hmRet = new HashMap();
        PaysVO doTmp = voFilter;
        if (doTmp.getFolId() > -1)
            hmRet.put("F.FOL_ID", new Long(doTmp.getFolId()));
        return hmRet;
    }


    private static final String ACCOUNTS_LEGAL_SQL = 
        " SELECT ACC_ID FROM LEGAL WHERE ACC_ID = ?  AND STATUS = ? ";

    public static boolean getLegalExiste(long accId) throws SQLException {
        List lParams = new ArrayList();
        boolean bandera = false;
        lParams.add(new Double(accId));
        lParams.add(new String(Constants.ACTIV));
        List lTmp = 
            select(ACCOUNTS_LEGAL_SQL, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            bandera = true;
        }
        return bandera;
    }
    
    public static final String CUENTA_CANCELA_SQL = 
    "SELECT ACC_ID FROM WORK_ORDER WHERE ACC_ID = ? AND WO_TYPE = ? AND WO_STATUS  IN (?,?) ";
    

    public static List validaReconexion(long accId)throws SQLException,SCAException{  
                                                                           
                                                                           
    List lRet = new ArrayList();
    List lParams = new ArrayList();
    String acc = Long.toString(accId);

    lParams.add(acc);
    lParams.add(Constants.ORDEN_TRABAJO_RECONEXION);
    lParams.add(Constants.POR_IMPRIMIR);
    lParams.add(Constants.EN_CAMPO);
       try{
           List lTmp =  DataAccessObject.select(CUENTA_CANCELA_SQL, lParams, null, new ConnectorVO()); 
            if(lTmp.size() > 0){
               HashMap map = new HashMap();
               map = (HashMap)lTmp.get(0);
               
            String cuenta =  map.get("ACC_ID").toString();
               
               lRet.add(cuenta) ;
                   return lRet; 
                   
            }
            else{
                return new ArrayList();
            }
             } catch (SQLException e) {
            throw new SCAException(e);
        }  
    }
    
    private static final String GET_PAYMENT_ON_DAY =
    "SELECT P.PAYMENT_ID, P.PAYMENT_DATE, P.PAYMENT_STATUS, P.PAYMENT_AMOUNT \n" + 
    "FROM PAYMENTS P\n" + 
    "WHERE 1=1 " +
    "AND P.PAYMENT_STATUS != ? \n";
    
    public static List validaPagoDia(PaysDO valDO, Connection con) throws SQLException {
        List lParams = new ArrayList();
        String sSQL = GET_PAYMENT_ON_DAY;
        lParams.add(Constants.CE_PAGO_CANCELADO);
        
        if(valDO.getAccId() > 0){
            lParams.add(new Long(valDO.getAccId()));
            sSQL += "AND P.ACC_ID = ? \n";
        }
        
        if(valDO.getFolId() > 0){
            lParams.add(new Long(valDO.getFolId()));
            sSQL += "AND P.FOL_ID = ? \n";
        }
        
        if(valDO.getStoreId() > 0){
            lParams.add(new Long(valDO.getStoreId()));
            sSQL += "AND P.STORE_ID = ? \n";
        }
        
        if(valDO.getPayDate() != null){
            lParams.add(valDO.getPayDate());
            sSQL += "AND TRUNC(P.PAYMENT_DATE) = ? \n";
        }
        
        if(valDO.getPayAmount() > 0){
            lParams.add(new Double( valDO.getPayAmount() ));
            sSQL += "AND P.PAYMENT_AMOUNT + NVL((SELECT SUM(PO.PAYMENT_AMOUNT) \n" + 
            "                            FROM PAYMENTS_OUTER PO \n" + 
            "                            WHERE P.ACC_ID = PO.ACC_ID AND P.STORE_ID= PO.STORE_ID AND TRUNC(P.PAYMENT_DATE) = TRUNC(PO.PAYMENT_DATE)),0)= ? \n";
        }
        
        return DataAccessObject.select(sSQL, lParams, con, new ConnectorVO());
    }
}