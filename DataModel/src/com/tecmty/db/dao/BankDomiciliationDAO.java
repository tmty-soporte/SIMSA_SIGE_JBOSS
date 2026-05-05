package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.BankAccountTypeDO;
import com.tecmty.db.bean.BankDomiciliationDO;
import com.tecmty.db.bean.BankDomiciliationVO;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.CatCreditCardVO;
import com.tecmty.db.bean.ConnectorVO;

import com.tecmty.db.bean.ModulesDO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class BankDomiciliationDAO extends DataAccessObject {
    private static final BankDomiciliationDO BankDomiciliation = 
        new BankDomiciliationDO();
    private static Log log = LogFactory.getLog(BankDomiciliationDAO.class);

    public BankDomiciliationDAO() {
    }

    public static List select(BankDomiciliationDO doFilter, 
                              BankDomiciliationDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             select(BankDomiciliation, doFilter, doOrder, conGlobal, 
                    connectorVO).iterator(); i.hasNext(); )
            lRet.add(BankDomiciliationVO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(BankDomiciliationDO doRow, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.insert(doRow, conGlobal, connectorVO);
    }

    public static int delete(BankDomiciliationDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return delete(BankDomiciliation, doFilter, conGlobal, connectorVO);
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return deleteMany(BankDomiciliation, doFilter, conGlobal, connectorVO);
    }

    public static int update(BankDomiciliationDO doNewVal, 
                             BankDomiciliationDO doFilter, 
                             Connection conGlobal) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       connectorVO);
    }


    /**@created: SALVADOR MORENO//TODO
     */
    private static final String QUERY_BANK_SUBSEC_SQL = 
        "SELECT B.ACC_ID, LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.BD_CONSUMPTION_LIMIT, " + 
        "B.BD_ADDED_DATE  FROM BANK_DOMICILIATION B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE 1=1 " + 
        "AND B.BD_STATUS = ?";

    /**@created: SALVADOR MORENO//TODO
     * @param sub_id
     * @param sec_id
     * @return
     * @throws SQLException
     */
    public static List getBankDomiSubSec(long bankIdr, long bankId, long sub_id, long sec_id) throws SQLException {
        String query = QUERY_BANK_SUBSEC_SQL;
        List lParams = new ArrayList();
        List lRet = new ArrayList();
  //   ConnectorVO connectorVO = new ConnectorVO();
        lParams.add(Constants.ACTIV);
        if (sub_id > 0) {
            query += " AND D.SUB_ID = ? ";
            lParams.add(new Long(sub_id));
        }
        
        if (sec_id > 0){
            query +=  " AND D.SEC_ID = ? ";
            lParams.add(new Long(sec_id));
        }
        
        if(bankId > 0){
            query += " AND B.BANK_ID_SERVICE = ? ";
            lParams.add(new Long(bankId));
        }
        
        if(bankIdr > 0){
            query += " AND B.BANK_ID = ? ";
            lParams.add(new Long(bankIdr));
        }
        
        for (Iterator i = 
             DataAccessObject.select(query, lParams, 
                                     null, new ConnectorVO()).iterator(); 
                                     i.hasNext(); ) {
            lRet.add(BankDomiciliationVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    
    private static final String QUERY_BANK_SUBSEC_SQL_TDC = 
        "SELECT B.ACC_ID, LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.CC_CONSUMPTION_LIMIT, " + 
        "B.CC_ADDED_DATE  FROM CAT_CREDIT_CARD B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE D.SUB_ID = ? " + 
        "AND  D.SEC_ID = ? AND B.BD_STATUS = ?";

    /**@created: SALVADOR MORENO//TODO
     * @param sub_id
     * @param sec_id
     * @return
     * @throws SQLException
     */
    public static List getBankDomiSubSecTDC(long sub_id, 
                                         long sec_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(sub_id));
        lParams.add(new Long(sec_id));
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             DataAccessObject.select(QUERY_BANK_SUBSEC_SQL_TDC, lParams, null, 
                                     connectorVO).iterator(); i.hasNext(); ) {
            lRet.add(CatCreditCardVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO//TODO
     */
    private static final String QUERY_BANK_TODO_SQL = 
        "SELECT B.ACC_ID,LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.BD_CONSUMPTION_LIMIT, " + 
        "B.BD_ADDED_DATE  FROM BANK_DOMICILIATION B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE B.BD_STATUS = ?";

    public static List getBankDomiTodo(String bankFilter) throws SQLException {
        String query = QUERY_BANK_TODO_SQL + bankFilter;
    
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             DataAccessObject.select(query, lParams, null, 
                                     connectorVO).iterator(); i.hasNext(); ) {
            lRet.add(BankDomiciliationVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    private static final String QUERY_BANK_TODO_SQL_TDC = 
        "SELECT B.ACC_ID,LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.CC_CONSUMPTION_LIMIT, " + 
        "B.CC_ADDED_DATE  FROM CAT_CREDIT_CARD B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE B.CC_STATUS = ?";

    public static List getBankDomiTodoTDC() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.ACTIV);
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             DataAccessObject.select(QUERY_BANK_TODO_SQL_TDC, lParams, null, 
                                     connectorVO).iterator(); i.hasNext(); ) {
            lRet.add(CatCreditCardVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO//TODO
     */
    private static final String QUERY_BANK_SUB_SQL = 
        "SELECT B.ACC_ID, LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.BD_CONSUMPTION_LIMIT, " + 
        "B.BD_ADDED_DATE  FROM BANK_DOMICILIATION B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE D.SUB_ID = ? " + 
        "AND B.BD_STATUS = ?";

    /**@created: SALVADOR MORENO//TODO
     * @param sub_id
     * @return
     * @throws SQLException
     */
    public static List getBankDomiSub(long sub_id,
                                      String bankFilter ) throws SQLException {
                                      
        String query = QUERY_BANK_SUB_SQL + bankFilter;
        
        List lParams = new ArrayList();
        lParams.add(new Long(sub_id));
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             DataAccessObject.select(query, lParams, null, 
                                     connectorVO).iterator(); i.hasNext(); ) {
            lRet.add(BankDomiciliationVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }
    
    private static final String QUERY_BANK_SUB_SQL_TDC = 
        "SELECT B.ACC_ID, LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.BD_CONSUMPTION_LIMIT, " + 
        "B.CC_ADDED_DATE  FROM CAT_CREDIT_CARD B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE D.SUB_ID = ? " + 
        "AND B.CC_STATUS = ?";

    /**@created: SALVADOR MORENO//TODO
     * @param sub_id
     * @return
     * @throws SQLException
     */
    public static List getBankDomiSubTDC(long sub_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(sub_id));
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             DataAccessObject.select(QUERY_BANK_SUB_SQL_TDC, lParams, null, 
                                     connectorVO).iterator(); i.hasNext(); ) {
            lRet.add(CatCreditCardVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    /**@created: SALVADOR MORENO//TODO
     */
    private static final String QUERY_BANK_SEC_SQL = 
        "SELECT B.ACC_ID, " + "LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.BD_CONSUMPTION_LIMIT, " + 
        "B.BD_ADDED_DATE  FROM BANK_DOMICILIATION B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE D.SEC_ID = ? AND B.BD_STATUS = ?";

    /**@created: SALVADOR MORENO//TODO
     * @param sec_id
     * @return
     * @throws SQLException
     */
    public static List getBankDomiSec(long sec_id,                                      
                                      String bankFilter ) throws SQLException {
                                      
        String query = QUERY_BANK_SEC_SQL + bankFilter;
        
        List lParams = new ArrayList();
        lParams.add(new Long(sec_id));
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             DataAccessObject.select(query, lParams, null, 
                                     connectorVO).iterator(); i.hasNext(); ) {
            lRet.add(BankDomiciliationVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    private static final String QUERY_BANK_SEC_SQL_TDC = 
        "SELECT B.ACC_ID, " + "LPAD(D.SUB_ID,2,'0') || '-' || LPAD(D.SEC_ID,2,'0') || '-' || LPAD(D.LOT_BLOCK,4,'0') || '-' " + 
        "|| LPAD(D.LOT_LOT,3,'0') || '-' || LPAD(D.LOT_FRACTION,2,'0') PRIMARIA, B.CC_CONSUMPTION_LIMIT, " + 
        "B.CC_ADDED_DATE  FROM CAT_CREDIT_CARD B INNER JOIN ACCOUNTS C ON (C.ACC_ID = B.ACC_ID) " + 
        "INNER JOIN LOTS D ON (D.LOT_ID = C.LOT_ID) WHERE D.SEC_ID = ? AND B.CC_STATUS = ?";

    /**@created: SALVADOR MORENO//TODO
     * @param sec_id
     * @return
     * @throws SQLException
     */
    public static List getBankDomiSecTDC(long sec_id) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(sec_id));
        lParams.add(Constants.ACTIV);
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator i = 
             DataAccessObject.select(QUERY_BANK_SEC_SQL_TDC, lParams, null, 
                                     connectorVO).iterator(); i.hasNext(); ) {
            lRet.add(CatCreditCardVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    private static final String QUERY_TIPOSDECUENTA_SQL = 
        "SELECT BAT_ID, BAT_DESCRIPTION, BAT_LONGITUDE FROM BANK_ACCOUNT_TYPE";

    public static List TipoCuentaBancaria() throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        for (Iterator iterator = 
             DataAccessObject.select(QUERY_TIPOSDECUENTA_SQL, null, 
                                     "BAT_DESCRIPTION", null, 
                                     connectorVO).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            /*ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("BAT_ID")).longValue()), 
                              (String)hmTmp.get("BAT_DESCRIPTION"));*/
            BankAccountTypeDO cbTmp = (BankAccountTypeDO)BankAccountTypeDO.buildFromDO(hmTmp); 
            lRet.add(cbTmp);
        }

        return lRet;
    }
    
    public static List TipoCuentaBancaria(long bankId) throws SQLException {
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add(new Long(bankId));
        String sSQL = QUERY_TIPOSDECUENTA_SQL + " WHERE BANK_ID = ?"; 
        for (Iterator iterator = 
             DataAccessObject.select(sSQL, lParams
                                     , null, 
                                     connectorVO).iterator(); 
             iterator.hasNext(); ) {
            HashMap hmTmp = (HashMap)iterator.next();
            /*ComboBean cbTmp = 
                new ComboBean(Long.toString(((Double)hmTmp.get("BAT_ID")).longValue()), 
                              (String)hmTmp.get("BAT_DESCRIPTION"));*/
            BankAccountTypeDO cbTmp = (BankAccountTypeDO)BankAccountTypeDO.buildFromDO(hmTmp); 
            lRet.add(cbTmp);
        }

        return lRet;
    }
    
    private static final String QUERY_TIPOSDECUENTA_CB = 
        "SELECT TO_CHAR(BAT_ID) BAT_ID, BAT_DESCRIPTION FROM BANK_ACCOUNT_TYPE WHERE BANK_ID = ? AND BAT_ID NOT IN (?) ";
        
    public static List TipoCuentaBancariaCB(long bankId) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add(new Long(bankId));    
        lParams.add(new Long(Constants.BAT_ID_CREDITO));
        return DataAccessObject.select(QUERY_TIPOSDECUENTA_CB, lParams, null, connectorVO);
    }

    private static final String QUERY_LONGMAXIMA_CUENTA = 
        " SELECT VALUE FROM GENERAL_PARAMETERS " + 
        "WHERE NAME = 'LONGMAXIMA_CUENTA' ";

    public static long LongMaximaCuenta() throws SQLException {
        long lRet = 0;
        ConnectorVO connectorVO = new ConnectorVO();
        List lTmp = 
            DataAccessObject.select(QUERY_LONGMAXIMA_CUENTA, null, connectorVO);
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            lRet = Long.parseLong((String)(hmRow).get("VALUE"));
        }
        return lRet;
    }

    private static final String QUERY_LONGITUDCUENTA_SQL = 
        "SELECT BAT_ID, BAT_DESCRIPTION, BAT_LONGITUDE FROM BANK_ACCOUNT_TYPE WHERE BAT_ID = ? ";

    public static long getLongitudCuenta(double batId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Double(batId));
        ConnectorVO connectorVO = new ConnectorVO();
        List lTmp = 
            DataAccessObject.select(QUERY_LONGITUDCUENTA_SQL, lParams, null, 
                                    connectorVO);
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            return ((Double)(hmRow).get("BAT_LONGITUDE")).longValue();
        } else
            return 0;
    }


    private static final String QUERY_TIPOSDEBANCORECEPTOR_SQL = 
        "SELECT BANK_ID, BANK_DESCRIPTION, BANK_STATUS, BANK_DOMICILIATION_FLAG FROM CAT_BANKS WHERE BANK_DOMICILIATION_FLAG = ? " +
        "AND BANK_STATUS = 'ACTIVO' ORDER BY BANK_DESCRIPTION";

    public static List TipoBancoReceptor() throws SQLException {
        List lParams = new ArrayList();
        lParams.add(String.valueOf(Constants.BANK_DOMICILIATION_FLAG));
        List lRet = new ArrayList();
        ConnectorVO connectorVO = new ConnectorVO();
        List lTmp = 
            DataAccessObject.select(QUERY_TIPOSDEBANCORECEPTOR_SQL, lParams, 
                                    null, connectorVO);
        if (lTmp.size() != 0) {
            for (Iterator iterator = lTmp.iterator(); iterator.hasNext(); ) {
                HashMap hmTmp = (HashMap)iterator.next();
                /*ComboBean cbTmp = 
                    new ComboBean(Long.toString(((Double)hmTmp.get("BANK_ID")).longValue()), 
                                  (String)hmTmp.get("BANK_DESCRIPTION"));*/
                CatBanksDO cbTmp = (CatBanksDO) CatBanksDO.buildFromDO(hmTmp);
                lRet.add(cbTmp);
            }
            return lRet;
        } else
            return null;
    }

    /**
     * getBankDomiciliationVO: esta funcion y el String GET_DIR_CLIENT_SQL ayudan a traer el nombre, direccion, 
     * subsistema y sector concatenada de las tablas CLIENTS y LOTS.
     * 
     * @param mapping 
     * @param form 
     * @param request 
     * @param response
 
     */
    private static final String GET_DIR_CLIENT_SQL = 
        "SELECT A.CLN_ID,L.LOT_BLOCK,L.LOT_LOT, (C.CLN_LNAME_1||' '||C.CLN_LNAME_2||' '||C.CLN_NAME) AS NOMBRE, " + 
        "(L.LOT_STREET||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE))  AS DIRECCION," + 
        "A.LOT_ID,L.SEC_ID,L.SUB_ID, A.ACC_ID, A.CREATED_DATETIME FROM ACCOUNTS A  " + 
        "INNER JOIN  CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
        "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " +
        "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID)";


    public static List getBankDomiciliationVO(BankDomiciliationVO voFilter, 
                                              String sOrder) throws SQLException {
        BankDomiciliationVO voRet = null;
        HashMap hmFilter = do2hmFilterCuenta(voFilter);
        ConnectorVO connectorVO = new ConnectorVO();
        List lTmp = 
            select(GET_DIR_CLIENT_SQL, hmFilter, sOrder, null, connectorVO);
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = 
                    (BankDomiciliationVO)BankDomiciliationVO.buildFromDO(hmRow);
        }
        return lTmp;
    }

    private static HashMap do2hmFilterCuenta(BankDomiciliationVO voFilter) {
        HashMap hmRet = new HashMap();
        BankDomiciliationVO voTmp = voFilter;
        if (voTmp.getAccId() > 0) {
            hmRet.put("A.ACC_ID", new Long(voTmp.getAccId()));
            hmRet.put("A.ACC_STATUS", new String(Constants.ACTIV));
        }
        /* if (voTmp.getBdStatus() != null && !voTmp.getBdStatus().equals(""))
            hmRet.put("A.ACC_STATUS", new String(voTmp.getBdStatus()));*/
        return hmRet;
    }
    private static final String GET_ACCOUNT_SQL = 
        ("SELECT ACC_ID FROM ACCOUNTS WHERE ACC_ID = ? ");

    public static boolean getBankDomiciliationcuentaVO(long accId) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        ConnectorVO connectorVO = new ConnectorVO();
        try {
            lTmp = select(GET_ACCOUNT_SQL, lParams, null, connectorVO);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() != 0) {
            return true;
        } else
            return false;
    }
    private static final String GET_DOMICILIATION_ACCOUNT_SQL = 
        ("SELECT ACC_ID FROM BANK_DOMICILIATION WHERE ACC_ID = ? ");

    public static boolean getCuentaDomiciliadaVO(long accId) {
        List lTmp = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(accId));
        ConnectorVO connectorVO = new ConnectorVO();
        try {
            lTmp = 
select(GET_DOMICILIATION_ACCOUNT_SQL, lParams, null, connectorVO);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        if (lTmp.size() != 0) {
            return true;
        } else
            return false;
    }


    /**
     * getDomiciliationShow: esta funcion nos ayuda a traer de la tabla BANK_DOMICILIATION todos los datos a mostrar 
     * en la tabla de la pagina principal  en forma descendente dependiendo de la fecha actual.
     * 
     */
    private static final


    String GET_DOMICILIATION_EDITAR_SQL = 
        ("SELECT A.CLN_ID, (C.CLN_LNAME_1||' '||C.CLN_LNAME_2||' '||C.CLN_NAME) AS NOMBRE, " + 
         "(L.LOT_STREET||' '||DECODE(L.LOT_STREET_NUM,NULL,'',' '||L.LOT_STREET_NUM)||DECODE(L.LOT_INT_NUM,NULL,'',' '||L.LOT_INT_NUM)||DECODE(CRZ.RZN_NAME,NULL,'',' COL. ' ||CRZ.RZN_NAME)||DECODE(L.LOT_ZIP_CODE,NULL,'',' CP ' ||L.LOT_ZIP_CODE))  AS DIRECCION," + 
         "A.LOT_ID,L.SEC_ID,L.SUB_ID, A.ACC_ID, A.CREATED_DATETIME, BD_REFERENCE_NUM, BD.BAT_ID, BA.BAT_DESCRIPTION," + 
         "CB.BANK_DESCRIPTION, BD_BANK_ACCOUNT, BD_CONSUMPTION_LIMIT, BD_STATUS, BD_NOTES, BD_BANK_ACC_OWNER, CB.BANK_ID, BD.BANK_ID_SERVICE " + 
         "FROM ACCOUNTS A  " + 
         "INNER JOIN  CLIENTS C ON (A.CLN_ID = C.CLN_ID) " + 
         "INNER JOIN LOTS L ON (L.LOT_ID = A.LOT_ID) " + 
         "INNER JOIN BANK_DOMICILIATION BD ON (BD.ACC_ID = A.ACC_ID)" + 
         "INNER JOIN BANK_ACCOUNT_TYPE BA ON (BA.BANK_ID = BD.BANK_ID AND BD.BAT_ID = BA.BAT_ID)" + 
         "INNER JOIN CAT_BANKS CB ON (BA.BANK_ID = CB.BANK_ID) " +
         "LEFT JOIN CAT_RESIDENTIAL_ZONE CRZ ON (L.RZN_ID = CRZ.RZN_ID) WHERE A.ACC_ID = ? ");

    private static final String GET_DOMICILIATION_SHOW_SQL =
        /*"   SELECT  ACC_ID, BD_REFERENCE_NUM,BD_ADDED_DATE,BD_BANK_ACC_OWNER, " +
        "           BD_BANK_ACCOUNT,BD_CONSUMPTION_LIMIT,BD_REMOVED_DATE,BD_STATUS " +
        "           FROM BANK_DOMICILIATION WHERE 1 = 1 ";*/

       "SELECT  bd.ACC_ID, bd.BD_REFERENCE_NUM, bd.BD_ADDED_DATE, bd.BD_BANK_ACC_OWNER,  CABA.BANK_DESCRIPTION,\n" + 
       "        bd.BD_BANK_ACCOUNT, bd.BD_CONSUMPTION_LIMIT, bd.BD_REMOVED_DATE, bd.BD_STATUS  \n" + 
       "        , hd.ESTATUS_PAGO, bd.BANK_ID_SERVICE  \n" + 
       "        FROM BANK_DOMICILIATION bd, \n" + 
       "             CAT_BANKS CABA,\n" + 
       "            (SELECT  HD4.ACC_ID, HD4.CREATED_DATETIME, HD4.CREATED_USER, HD4.PAID_BY_BANK_FLAG,  \n" + 
       "            HD4.RETURNED_MOTIVE, HD4.RSNR_DESCRIPTION,  \n" + 
       "            CASE HD4.PAID_BY_BANK_FLAG  \n" + 
       "             WHEN ? THEN ? \n" + 
       "            WHEN ? THEN (SELECT RSNR_DESCRIPTION FROM CAT_REASON_REJECTION WHERE RSNR_ID = ? ) \n" + 
       "             WHEN ? THEN  HD4.RSNR_DESCRIPTION   END ESTATUS_PAGO  \n" + 
       "            FROM (  \n" + 
       "                     SELECT  HD3.ACC_ID, HD3.CREATED_DATETIME, HD3.CREATED_USER, HD3.PAID_BY_BANK_FLAG,  \n" + 
       "                    HD3.RETURNED_MOTIVE, CRR.RSNR_DESCRIPTION  \n" + 
       "                    FROM (  \n" + 
       "                            SELECT  HD1.ACC_ID, HD1.CREATED_DATETIME, HD1.CREATED_USER, HD1.PAID_BY_BANK_FLAG,  \n" + 
       "                             DECODE ( HD1.RETURNED_MOTIVE, NULL, 'XX',  HD1.RETURNED_MOTIVE) RETURNED_MOTIVE  \n" + 
       "                            FROM HIS_DOMICILIATION HD1,  \n" + 
       "                            (  \n" + 
       "                                SELECT HD3.ACC_ID, MAX(HD3.APPLY_PERIOD_YEAR||HD3.APPLY_PERIOD_MONTH) APPLY_PERIOD  \n" + 
       "                                 FROM HIS_DOMICILIATION HD3  \n" + 
       "                                 GROUP BY HD3.ACC_ID  ) HD2  \n" + 
       "                            WHERE 1=1  AND HD1.ACC_ID = HD2.ACC_ID  \n" + 
       "                            AND HD1.APPLY_PERIOD_YEAR||HD1.APPLY_PERIOD_MONTH = HD2.APPLY_PERIOD  \n" + 
       "                            ORDER BY HD1.ACC_ID  ) HD3,\n" + 
       "            CAT_REASON_REJECTION CRR  \n" + 
       "            WHERE 1=1  AND HD3.RETURNED_MOTIVE = CRR.RSNR_ID (+)  \n" + 
       "            ) HD4  \n" + 
       "            )hd  \n" + 
       "            WHERE 1 = 1 \n" + 
       "             AND CABA.BANK_ID=BD.BANK_ID ";


    public static List getDomiciliationShow(BankDomiciliationVO voFilter, 
                                            String sOrder) throws SCAException {
        String sSQL = GET_DOMICILIATION_SHOW_SQL;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new String(Constants.U));
        lParams.add(new String(Constants.EN_PROCESO));
        lParams.add(new String(Constants.V));
        lParams.add(new String(Constants.MOT_RECH_ACEPT));
        lParams.add(new String(Constants.F));
        long lTmp = 0;
        String sTmp;
        lTmp = voFilter.getAccId();
        if (lTmp != 0) {
            sSQL += "AND BD.ACC_ID = ? ";
            lParams.add(new Long(lTmp));
        }
        sTmp = voFilter.getBdStatus();
        if (sTmp != null) {
            sSQL += "AND BD.BD_STATUS = ? ";
            lParams.add(new String(sTmp));
        }
        sTmp = voFilter.getBankIdService() + "";
        if (sTmp != null && !sTmp.equals("0")) {
            sSQL += "AND BD.BANK_ID_SERVICE = ? ";
            lParams.add(new String(sTmp));
        }
        sSQL += "AND  BD.ACC_ID = HD.ACC_ID (+)";
        if (sOrder != null) {
            sSQL += "ORDER BY " + sOrder;
        }
        try {
            ConnectorVO connectorVO = new ConnectorVO();
            for (Iterator i = 
                 DataAccessObject.select(sSQL, lParams, null, connectorVO).iterator(); 
                 i.hasNext(); )
                lRet.add(BankDomiciliationVO.buildFromDO((HashMap)i.next()));
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }


    /**
     * BankDomiciliationVO: esta funcion nos ayuda a traer de las tablas BANK_DOMICILIATION, CLIENTS, LOTS, CAT_BANKS y
     * BANK_DOMICILIATION todos los datos a mostrar, al momento de editar el registro de domiciliacion dependiendo si
     * la cuenta tiene estatus ACTIVO
     * 
     */
    public static

    BankDomiciliationVO Domicializacioneditar(double accId) {
        List lParams = new ArrayList();
        lParams.add(new Double(accId));
        BankDomiciliationVO voRet = new BankDomiciliationVO();
        try {
            ConnectorVO connectorVO = new ConnectorVO();
            List lTmp = 
                select(GET_DOMICILIATION_EDITAR_SQL, lParams, null, connectorVO);

            HashMap hmRow = (HashMap)lTmp.get(0);
            voRet = 
                    (BankDomiciliationVO)BankDomiciliationVO.buildFromDO(hmRow);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        
        log.error(voRet.get("BANK_ID_SERVICE"));
        return voRet;
    }
    
    private static final String GET_DOM_BANK_RECEPTOR ="SELECT TO_CHAR(BANK_ID) BANK_ID, BANK_DESCRIPTION FROM CAT_BANKS WHERE ";
    
    public static List getBankReceptor(long bankId) throws Exception {
        String sSQL = GET_DOM_BANK_RECEPTOR;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(1));
        if(bankId == Constants.ID_BANCOMER_DOM){
            sSQL += " BANK_DOMICILIATION_FLAG = ?";
        }else if(bankId == Constants.ID_AFIRME_DOM){
            sSQL += " BANK_DOMICILIATION_FLAG_AF = ?";
        }else if(bankId == Constants.ID_HSBC_DOM){
            sSQL += " BANK_DOMICILIATION_FLAG_HSBC = ?";    
        } 
        sSQL += " ORDER BY BANK_DESCRIPTION";
        

        ConnectorVO connectorVO = new ConnectorVO();
        lRet = DataAccessObject.select(sSQL, lParams, null, connectorVO); 
                 
        return lRet;
    }
    
    private static final String GET_DOM_BANK_RECEPTOR_CREDIT ="SELECT TO_CHAR(BANK_ID) BANK_ID, BANK_DESCRIPTION FROM CAT_BANKS WHERE ";
    
    public static List getBankCreditReceptor(long bankId) throws Exception {
        String sSQL = GET_DOM_BANK_RECEPTOR_CREDIT;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(1));
        if(bankId == Constants.ID_BANCOMER_DOM){
            sSQL += " BANK_TDC_FLAG = ?";
        }else if(bankId == Constants.ID_AFIRME_DOM){
            sSQL += " BANK_TDC_FLAG_AF = ?";
        }  else if(bankId == Constants.ID_HSBC_DOM){
            sSQL += " BANK_TDC_FLAG_HSBC = ?";
        }  
        sSQL += " ORDER BY BANK_DESCRIPTION";

        ConnectorVO connectorVO = new ConnectorVO();
        lRet = DataAccessObject.select(sSQL, lParams, null, connectorVO); 
                 
        return lRet;
    }
    
    private static final String GET_DOM_BANK_RECEPTOR_REPORTE_DOMI =
        "SELECT TO_CHAR(BANK_ID) BANK_ID, BANK_DESCRIPTION FROM CAT_BANKS WHERE ";
      

    public static List getBankReceptorReporteDomi(long bankId) throws Exception {
        String sSQL = GET_DOM_BANK_RECEPTOR_REPORTE_DOMI;
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(1));
        if(bankId == Constants.ID_BANCOMER_DOM){
            sSQL += " BANK_DOMICILIATION_FLAG = ?";
        }else if(bankId == Constants.ID_AFIRME_DOM){
            sSQL += " BANK_DOMICILIATION_FLAG_AF = ?";
        }else if(bankId == Constants.ID_HSBC_DOM){
            sSQL += " BANK_DOMICILIATION_FLAG_HSBC = ?";
        }  
        sSQL += " ORDER BY BANK_DESCRIPTION";
        
        ConnectorVO connectorVO = new ConnectorVO();
        lRet = DataAccessObject.select(sSQL, lParams, null, connectorVO); 
                 
        return lRet;
    }
}
