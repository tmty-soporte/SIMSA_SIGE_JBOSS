package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.CatCreditCardDO;
import com.tecmty.db.bean.CatCreditCardVO;
import com.tecmty.db.bean.ConnectorVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class CatCreditCardDAO extends DataAccessObject {
    private static final CatCreditCardDO CatCreditCard = new CatCreditCardDO();
    // private static Log log = LogFactory.getLog(CatCreditCardDAO.class);

    public CatCreditCardDAO() {

    }

    public static List select(CatCreditCardDO doFilter, 
                              CatCreditCardDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatCreditCard, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatCreditCardDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List select(CatCreditCardDO doFilter, String sOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CatCreditCard, doFilter, sOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(CatCreditCardDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(CatCreditCardDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }


    public static int delete(CatCreditCardDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(CatCreditCard, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(CatCreditCard, doFilter, conGlobal, 
                          new ConnectorVO());
    }

    public static int update(CatCreditCardDO doNewVal, 
                             CatCreditCardDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }


    public static CatCreditCardVO getCuenta(String sAccId) throws SCAException {
        CatCreditCardDO doTmp = new CatCreditCardDO();
        doTmp.setAccId(Long.parseLong(sAccId));
        CatCreditCardVO voRet = null;
        try {
            voRet = getCuentaRow(doTmp);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }


    private static final String CUENTA_ROW_SQL = 
        "SELECT A.ACC_ID,\n" + 
        "       CC.CC_ID, CC.BANK_ID,\n" + 
        "       CC.BANK_ID_SERVICE,\n" + 
        "       CC.CC_BANK_ACC_OWNER,\n" + 
        "       CC.CC_STATUS,\n" + 
        "       CC.CC_OBSERV,\n" + 
        "       CC.CC_REFERENCE_NUM,\n" + 
        "       CC.CC_BANK_ACCOUNT,\n" + 
        "       CC.CC_CLAV_SEG,\n" + 
        "       CC.LAST_UPDATE_USER, CC.CREATED_USER,\n" + 
        "       (CU.NAME || ' ' || CU.LASTNAME1 || ' ' || CU.LASTNAME2) AS USUARIO_MODIFICACION, \n" + 
        "       (CU2.NAME || ' ' || CU2.LASTNAME1 || ' ' || CU2.LASTNAME2) AS USUARIO_CREACION,CC.EXPIRE_MMYY\n" + 
        "  FROM ACCOUNTS A,\n" + "       CAT_CREDIT_CARD CC\n" + 
        "       LEFT JOIN CAT_USERS CU ON (CC.LAST_UPDATE_USER = CU.USER_ID)  \n" + 
        "       LEFT JOIN CAT_USERS CU2 ON (CC.CREATED_USER = CU2.USER_ID)\n" + 
        " WHERE A.ACC_ID=CC.ACC_ID\n" + "        AND A.ACC_ID=?";

    public static CatCreditCardVO getCuentaRow(CatCreditCardDO doFilter) throws SQLException {
        CatCreditCardVO voRet = new CatCreditCardVO();
        List lFilter = new ArrayList();
        List lTmp = new ArrayList();
        lFilter.add(new Long(doFilter.getAccId()));
        for (Iterator it = 
             DataAccessObject.select(CUENTA_ROW_SQL, lFilter, null, 
                                     new ConnectorVO()).iterator(); 
             it.hasNext(); ) {
            lTmp.add((CatCreditCardVO.buildFromDO((HashMap)it.next())));
        }
        voRet = (CatCreditCardVO)lTmp.get(0);
        return voRet;
    }

    private static final String BUSCA_TARJETA_SQL = 
        "SELECT C.ACC_ID,C.CC_REFERENCE_NUM,C.CC_CONSUMPTION_LIMIT,C.CC_BANK_ACCOUNT,C.CC_BANK_ACC_OWNER,C.CC_ADDED_DATE,\n" + 
        "C.CC_REMOVED_DATE,C.CC_STATUS,C.CC_NOTES,C.CREATED_DATETIME,C.CREATED_USER,C.LAST_UPDATE_DATETIME,\n" + 
        "C.LAST_UPDATE_USER,C.CC_ORIGIN,C.BAT_ID,C.CC_CLAV_SEG,C.CC_OBSERV,CL.CLN_NAME||' '||CL.CLN_LNAME_1||' '||CL.CLN_LNAME_2 NAME,C.EXPIRE_MMYY\n" + 
        "FROM CAT_CREDIT_CARD C INNER JOIN ACCOUNTS A \n" + 
        "ON(C.ACC_ID=A.ACC_ID)\n" + "INNER JOIN CLIENTS CL\n" + 
        "ON(A.CLN_ID = CL.CLN_ID)\n" + "WHERE 1=1 ";


    public static List buscaTarjeta(CatCreditCardVO voFilter) throws SQLException, SCAException {
        String sSQL = BUSCA_TARJETA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();

        if (voFilter.getAccId() > 0) {
            lFilter.add(new Long(voFilter.getAccId()));
            sSQL += " AND C.ACC_ID = ? ";
        }
        if (voFilter.getCcBankAccOwner() != null) {
            lFilter.add(voFilter.getCcBankAccOwner());
            sSQL += " AND C.CC_BANK_ACC_OWNER = ? ";
        }
        if (voFilter.getExpireMmyy()!= null){
            lFilter.add(voFilter.getExpireMmyy());
            sSQL += "AND C.EXPIRE_MMYY = ?";
        }
        if (voFilter.getCcBankAccount() != null) {
            lFilter.add(new Long(voFilter.getCcBankAccount()));
            sSQL += " AND CC_BANK_ACCOUNT = ? ";
        }
        if (voFilter.getCcReferenceNum() != null) {
            lFilter.add(voFilter.getCcReferenceNum());
            sSQL += " AND CC_REFERENCE_NUM = ? ";
        }
        if (voFilter.getCcConsumptionLimit() > 0) {
            lFilter.add(new Double(voFilter.getCcConsumptionLimit()));
            sSQL += " AND C.CC_CONSUMPTION_LIMIT = ?";
        }
        if (voFilter.getCcClavSeg() > 0) {
            lFilter.add(new Long(voFilter.getCcClavSeg()));
            sSQL += " AND C.CC_CLAV_SEG = ? ";
        }
        if (voFilter.getCcOrigin() != null) {
            lFilter.add(voFilter.getCcOrigin());
            System.out.println("origen "+voFilter.getCcOrigin());
            sSQL += " AND C.CC_ORIGIN = ? ";
        }
        if (voFilter.getCcStatus() != null && voFilter.getCcStatus().length() >0 ) {
            lFilter.add(voFilter.getCcStatus());
            sSQL += " AND C.CC_STATUS = ? ";
        }
         String sTmp = voFilter.getBankIdService() + "";
         if (sTmp != null && !sTmp.equals("0")) {
             lFilter.add(new String(sTmp));
             sSQL += "AND C.BANK_ID_SERVICE = ? ";            
         }         
         sTmp = voFilter.getBankId() + "";
         if (sTmp != null && !sTmp.equals("0")) {
            lFilter.add(new String(sTmp));
            sSQL += "AND C.BANK_ID = ? ";            
         }
    
        sSQL += " ORDER BY C.ACC_ID DESC ";
        try {
            for (Iterator it = 
                 DataAccessObject.select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 it.hasNext(); )
                 lRet.add(CatCreditCardVO.buildFromDO((HashMap)it.next()));
        }catch (SQLException e) {
            throw new SCAException(e);
        }return lRet;

        
            
        }
        
          private static final String UPDATE_CREDITCARD_SQL = 
        "UPDATE CAT_CREDIT_CARD SET ";

    public static int UpdateCatCreditCard(CatCreditCardDO doRow, 
                                       CatCreditCardDO doFilter, 
                                       Connection con) throws SQLException {
        String sSQL = UPDATE_CREDITCARD_SQL;
        List lParams = new ArrayList();
        if(doRow.getBankId() != 0){
            sSQL += "BANK_ID = ?, ";
            lParams.add(new Long(doRow.getBankId()));
        }
        if(doRow.getBankIdService() != 0){
            sSQL += "BANK_ID_SERVICE = ?, ";
            lParams.add(new Long(doRow.getBankIdService()));
        }
        sSQL += "CC_REFERENCE_NUM = ?, ";
        lParams.add(new Long(doRow.getCcReferenceNum()));
        sSQL += "EXPIRE_MMYY = ?, ";
        lParams.add(new String(doRow.getExpireMmyy()));
        sSQL += "CC_BANK_ACCOUNT = ?, ";
        lParams.add(new Long(doRow.getCcBankAccount()));
        sSQL += "CC_BANK_ACC_OWNER = ?, ";
        lParams.add(new String(doRow.getCcBankAccOwner()));
        sSQL += "CC_STATUS  = ?, ";
        lParams.add(doRow.getCcStatus());
        if (doRow.getCcObserv() != null) {
            sSQL += "CC_OBSERV = ?, ";
            lParams.add(new String(doRow.getCcObserv()));
        } else
            sSQL += "CC_OBSERV = NULL, ";
        sSQL += "CC_CLAV_SEG  = ?, ";
        lParams.add(new Long(doRow.getCcClavSeg()));
        sSQL += "LAST_UPDATE_DATETIME = ?, ";
        lParams.add(doRow.getLastUpdateDatetime());
        sSQL += "LAST_UPDATE_USER = ? ";
        lParams.add(new String(doRow.getLastUpdateUser()));
        sSQL += "WHERE CC_ID=? ";
        lParams.add(new Long(doFilter.getCcId()));

        int iRet = 
            DataAccessObject.executeUpdate(sSQL, lParams, con, new ConnectorVO());
        return iRet;
    }
    
    private static final String TARJETAS_BUSQUEDA_SQL =
    "";
    public static List getActualCreditCard(CatCreditCardVO voFilter) throws SCAException {
        String sSQL = TARJETAS_BUSQUEDA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        
        
        if (voFilter.getAccId() > 0) {
            lFilter.add(new Long(voFilter.getAccId()));
            sSQL += "AND C.ACC_ID = ? ";
        }
       return null;
        } 
        
    private static final String TARJETAS_BUSQUEDA_ACCOUNT_ALTA_SQL = 
        "SELECT (CST.STT_DESCRIPTION || ' ' || L.LOT_STREET ||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE))AS DIRECCION, \n" + 
        "        (CLN.CLN_NAME || ' ' || CLN.CLN_LNAME_1 || ' ' || CLN.CLN_LNAME_2) AS CLIENTE,\n" + 
        "        CLN.CLN_TEL TELEFONO\n" + 
        "        FROM ACCOUNTS ACC\n" + 
        "        INNER JOIN CLIENTS CLN ON (CLN.CLN_ID = ACC.CLN_ID) \n" + 
        "        LEFT JOIN LOTS L ON (ACC.LOT_ID = L.LOT_ID)\n" + 
        "        LEFT JOIN CAT_STREET_TYPES CST ON (CST.STT_ID = L.STT_ID)\n" + 
        "        LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (CRZ.RZN_ID = L.RZN_ID)\n" + 
        "        WHERE 1=1";

    public static List getBusquedaAccount(CatCreditCardVO voFilter) throws SCAException {
        String sSQL = TARJETAS_BUSQUEDA_ACCOUNT_ALTA_SQL;
        List lRet = new ArrayList();
        List lFilter = new ArrayList();
        if (voFilter.getAccId() > 0) {
            lFilter.add(new Long(voFilter.getAccId()));
            lFilter.add(new String(Constants.ACTIV));
            sSQL += "AND ACC.ACC_ID = ? AND ACC.ACC_STATUS = ? ";
        }
        try {
            for (Iterator i = 
                 DataAccessObject.select(sSQL, lFilter, null, new ConnectorVO()).iterator(); 
                 i.hasNext(); )
                lRet.add(CatCreditCardVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    private static final String GET_TARJETAS_SEQ = 
        "SELECT SEQ_COMPLAINTS.NEXTVAL VAL FROM DUAL ";

    public static long getTarjetasSeq(Connection con) throws SQLException {
        return ((Double)(((HashMap)DataAccessObject.select(GET_TARJETAS_SEQ, 
                                                           con, 
                                                           new ConnectorVO()).get(0)).get("VAL"))).longValue();

    }
       
}      
        
       

    


