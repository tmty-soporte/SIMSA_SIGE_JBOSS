package com.tecmty.db.dao;

import com.tecmty.Constants;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.Payments2DO;
import com.tecmty.db.bean.Payments2VO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class Payments2DAO extends DataAccessObject {

    private static final Payments2DO Payments2 = new Payments2DO();

    public Payments2DAO() {
    }

    public static List select(Payments2DO doFilter, Payments2DO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(Payments2, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(Payments2DO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(Payments2DO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(Payments2DO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(Payments2, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(Payments2, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(Payments2DO doNewVal, Payments2DO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    /*
    private static final String CAPTURA_SQL = 
        "SELECT A.ACC_ID CUENTA, A.PAYMENT_ID EMPRESA_ID, B.PAYMENT_ID LIMPIEZA_ID, " + 
        "NVL(T.TOTAL_AMOUNT1_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT1_TAX_LAST_PERIOD,0) SALDO_EMPRESA, " + 
        "NVL(T.TOTAL_AMOUNT2_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT2_TAX_LAST_PERIOD,0) SALDO_LIMPIEZA, " + 
        "A.PAYMENT_AMOUNT PAGO_EMPRESA, B.PAYMENT_AMOUNT PAGO_LIMPIEZA, C.STORE_DESCRIPTION, A.STORE_ID " + 
        "FROM PAYMENTS A " + 
        "LEFT JOIN PAYMENTS2 B ON (B.ACC_ID = A.ACC_ID) " + 
        "LEFT JOIN TOTAL_DUE T ON (T.ACC_ID = A.ACC_ID) " + 
        "LEFT JOIN CAT_PAYMENT_STORES C ON (C.STORE_ID = A.STORE_ID ) " + 
        "WHERE (A.PAYMENT_STATUS='CAPTURA' " + 
        "OR B.PAYMENT_STATUS='CAPTURA') ";
    */    
    private static final String CAPTURA_SQL = 
        "SELECT A.ACC_ID CUENTA, A.PAYMENT_ID EMPRESA_ID, " + 
        "NVL(T.TOTAL_AMOUNT1_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT1_TAX_LAST_PERIOD,0) SALDO_EMPRESA,  " + 
        "NVL(T.TOTAL_AMOUNT2_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT2_TAX_LAST_PERIOD,0) SALDO_LIMPIEZA,  " + 
        "A.PAYMENT_AMOUNT PAGO_EMPRESA, C.STORE_DESCRIPTION, A.STORE_ID  " + 
        "FROM PAYMENTS A  " + 
        "LEFT JOIN TOTAL_DUE T ON (T.ACC_ID = A.ACC_ID)  " + 
        "LEFT JOIN CAT_PAYMENT_STORES C ON (C.STORE_ID = A.STORE_ID )  " + 
        "WHERE A.PAYMENT_STATUS=? ";

    /*
    private static final String CAPTURA_STORE_SQL = 
        "SELECT A.ACC_ID CUENTA, A.PAYMENT_ID EMPRESA_ID, B.PAYMENT_ID LIMPIEZA_ID, " + 
        "A.PAYMENT_AMOUNT PAGO_EMPRESA, B.PAYMENT_AMOUNT PAGO_LIMPIEZA, " + 
        "A.STORE_ID, C.STORE_DESCRIPTION " + "FROM PAYMENTS A " + 
        "LEFT JOIN PAYMENTS2 B ON (B.ACC_ID = A.ACC_ID) " + 
        "LEFT JOIN CAT_PAYMENT_STORES C ON (C.STORE_ID = A.STORE_ID) " + 
        "WHERE (A.PAYMENT_STATUS='CAPTURA' AND B.PAYMENT_STATUS='CAPTURA') " + 
        "AND A.STORE_ID = ? ORDER BY A.PAYMENT_DATE DESC";
    */
    private static final String CAPTURA_STORE_SQL = 
        "SELECT  A.ACC_ID CUENTA, A.PAYMENT_ID EMPRESA_ID, A.PAYMENT_AMOUNT PAGO_EMPRESA, " + 
        "        A.STORE_ID, C.STORE_DESCRIPTION " + 
        "FROM PAYMENTS A " + 
        "LEFT JOIN CAT_PAYMENT_STORES C ON (C.STORE_ID = A.STORE_ID) " + 
        "WHERE A.PAYMENT_STATUS = ? " + 
        "AND A.STORE_ID = ? ORDER BY A.PAYMENT_DATE DESC";

    private static final String CAPTURA_STORE_SQL_2 = 
        "SELECT NVL(TOTAL_AMOUNT1_LAST_PERIOD,0) + NVL(TOTAL_AMOUNT1_TAX_LAST_PERIOD,0) SALDO_EMPRESA, " + 
        "NVL(TOTAL_AMOUNT2_LAST_PERIOD,0) + NVL(TOTAL_AMOUNT2_TAX_LAST_PERIOD,0) SALDO_LIMPIEZA " + 
        "FROM TOTAL_DUE  WHERE ACC_ID =?";
    /*
    private static final String SINFILTRO_SQL = 
        "SELECT A.ACC_ID CUENTA, A.PAYMENT_ID EMPRESA_ID, B.PAYMENT_ID LIMPIEZA_ID, " + 
        "NVL(T.TOTAL_AMOUNT1_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT1_TAX_LAST_PERIOD,0) SALDO_EMPRESA, " + 
        "NVL(T.TOTAL_AMOUNT2_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT2_TAX_LAST_PERIOD,0) SALDO_LIMPIEZA, " + 
        "A.PAYMENT_AMOUNT PAGO_EMPRESA, B.PAYMENT_AMOUNT PAGO_LIMPIEZA, C.STORE_DESCRIPTION, A.STORE_ID, B.PAYMENT_STATUS, A.PAYMENT_STATUS " + 
        "FROM PAYMENTS A " + 
        "LEFT JOIN PAYMENTS2 B ON (B.ACC_ID = A.ACC_ID) " + 
        "LEFT JOIN TOTAL_DUE T ON (T.ACC_ID = A.ACC_ID) " + 
        "LEFT JOIN CAT_PAYMENT_STORES C ON (C.STORE_ID = A.STORE_ID ) ";
    */
    private static final String SINFILTRO_SQL = 
        "    SELECT A.ACC_ID CUENTA, A.PAYMENT_ID EMPRESA_ID, " + 
        "    NVL(T.TOTAL_AMOUNT1_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT1_TAX_LAST_PERIOD,0) SALDO_EMPRESA, " + 
        "    NVL(T.TOTAL_AMOUNT2_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT2_TAX_LAST_PERIOD,0) SALDO_LIMPIEZA, " + 
        "    A.PAYMENT_AMOUNT PAGO_EMPRESA, C.STORE_DESCRIPTION, A.STORE_ID, A.PAYMENT_STATUS " + 
        "    FROM PAYMENTS A " + 
        "    LEFT JOIN TOTAL_DUE T ON (T.ACC_ID = A.ACC_ID) " + 
        "    LEFT JOIN CAT_PAYMENT_STORES C ON (C.STORE_ID = A.STORE_ID )";

    private static final String SALDO_ACC_SQL = 
        "SELECT T.ACC_ID CUENTA, NVL(T.TOTAL_AMOUNT1_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT1_TAX_LAST_PERIOD,0) SALDO_EMPRESA," + 
        "NVL(T.TOTAL_AMOUNT2_LAST_PERIOD,0) + NVL(T.TOTAL_AMOUNT2_TAX_LAST_PERIOD,0) SALDO_LIMPIEZA " + 
        "FROM TOTAL_DUE T WHERE T.ACC_ID = ?";

    private static final String SALDO_FOLIO_SQL = 
        "SELECT F.FOL_ID FOLIO, F.FOL_REQ_TYPE, DECODE(\n" + 
        "                                                F.FOL_REQ_TYPE, ?,?,\n" + 
        "                                                                ?,?,\n" + 
        "                                                                ?,?,\n" + 
        "                                                                ?,?,\n" + 
        "                                                                ?,?,\n" + 
        "                                                                ?,?,\n" + 
        "                                                                ? \n" + 
        "                                             ) FOL_REQ_TYPE_DESC,\n" + 
        "NVL(TDF.SUBTOTAL,0) + NVL (TDF.TAXES,0) SALDO_EMPRESA\n" + 
        "FROM TOTAL_DUE_FOLIOS TDF, FOLIOS F\n" + 
        "WHERE 1=1\n" + 
        "AND TDF.FOL_ID = F.FOL_ID\n" + 
        "AND TDF.FOL_ID = ?";

    private static final String GENPARAMS_SQL = 
        "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME = 'FILE_TO_READ_PATH' OR NAME = 'FILE_READED_PATH'";

    public static List getParameters() throws SQLException {
        return select(GENPARAMS_SQL, null, new ConnectorVO());
    }


    public static List Payments2VO() throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(Constants.CAPTURA);
        for (Iterator i = 
             select(CAPTURA_SQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(Payments2VO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List Payments2VO(List lparams) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(CAPTURA_STORE_SQL, lparams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); ) {
            Payments2VO pay2do = 
                (Payments2VO)Payments2VO.buildFromDO((HashMap)i.next());
            List lparams2 = new ArrayList();
            lparams2.add(new Long(pay2do.getCuenta()));
            Payments2VO pay2dotmp = 
                (Payments2VO)Payments2VO.buildFromDO((HashMap)select(CAPTURA_STORE_SQL_2, 
                                                                     lparams2, 
                                                                     null, 
                                                                     new ConnectorVO()).get(0));
            //pay2do.setSaldoLimpieza(pay2dotmp.getSaldoLimpieza());
            pay2do.setSaldoEmpresa(pay2dotmp.getSaldoEmpresa());
            lRet.add(pay2do);
        }
        return lRet;
    }

    public static List Payments2VO(DataObject doFilter, 
                                   String sOrder) throws SQLException {
        List lRet = new ArrayList();
        HashMap hmFilter = do2hmFilter(doFilter);
        for (Iterator i = 
             select(SINFILTRO_SQL, hmFilter, sOrder, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(Payments2VO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static List saldo(DataObject doFilter) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(((Payments2VO)doFilter).getCuenta()));
        for (Iterator i = 
             select(SALDO_ACC_SQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(Payments2VO.buildFromDO((HashMap)i.next()));
        return lRet;
    }
    
    public static List saldoFolio(DataObject doFilter) throws SQLException {
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        lParams.add(new Long(Constants.REQ_TYPE_GENERAL));
        lParams.add(new String(Constants.REQ_TYPE_GENERAL_DESC));
        lParams.add(new Long(Constants.REQ_TYPE_CONTRATO));
        lParams.add(new String(Constants.REQ_TYPE_CONTRATO_DESC));
        lParams.add(new Long(Constants.REQ_TYPE_CANCELA_CONTRATO));
        lParams.add(new String(Constants.REQ_TYPE_CANCELA_CONTRATO_DESC));
        lParams.add(new Long(Constants.REQ_TYPE_CAMBIO_NOMBRE));
        lParams.add(new String(Constants.REQ_TYPE_CAMBIO_NOMBRE_DESC));
        lParams.add(new Long(Constants.REQ_TYPE_CNA));
        lParams.add(new String(Constants.REQ_TYPE_CNA_DESC));
        lParams.add(new Long(Constants.FOL_TYPE_FACTIBILIDADES));
        lParams.add(new String(Constants.FOL_TYPE_FACTIBILIDADES_DESC));
        lParams.add(new String(Constants.REQ_TYPE_GENERAL_DESC));
        lParams.add(new Long(((Payments2VO)doFilter).getFolio()));
        for (Iterator i = 
             select(SALDO_FOLIO_SQL, lParams, null, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(Payments2VO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    private static HashMap do2hmFilter(DataObject doFilter) {
        HashMap hmRet;
        hmRet = new HashMap();
        Payments2VO voTmp = (Payments2VO)doFilter;
        if (voTmp.getCuenta() > 0)
            hmRet.put("A.ACC_ID", new Long(voTmp.getCuenta()));
        if (voTmp.getPaymentStatus() != null && 
            voTmp.getPaymentStatus().length() > 0)
            hmRet.put("A.PAYMENT_STATUS", voTmp.getPaymentStatus());
        return hmRet;
    }

}