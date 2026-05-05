package com.tecmty.db.dao;

import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.HisInvoiceCanceledDO;
import com.tecmty.db.bean.HisInvoiceCanceledVO;
import com.tecmty.db.bean.HisInvoiceDO;
import com.tecmty.db.bean.HisInvoiceVO;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


public class HisInvoiceDAO extends DataAccessObject {
    private static final HisInvoiceDO HisInvoice = new HisInvoiceDO();

    public HisInvoiceDAO() {
    }

    public static List select(HisInvoiceDO doFilter, HisInvoiceDO doOrder, 
                              Connection conGlobal) throws SQLException {
        List lRet = new ArrayList();
        for (Iterator i = 
             select(HisInvoice, doFilter, doOrder, conGlobal, new ConnectorVO()).iterator(); 
             i.hasNext(); )
            lRet.add(HisInvoiceDO.buildFromDO((HashMap)i.next()));
        return lRet;
    }

    public static int insert(HisInvoiceDO doRow, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.insert(doRow, conGlobal, new ConnectorVO());
    }

    public static int delete(HisInvoiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return delete(HisInvoice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int deleteMany(List doFilter, 
                                 Connection conGlobal) throws SQLException {
        return deleteMany(HisInvoice, doFilter, conGlobal, new ConnectorVO());
    }

    public static int update(HisInvoiceDO doNewVal, HisInvoiceDO doFilter, 
                             Connection conGlobal) throws SQLException {
        return DataAccessObject.update(doNewVal, doFilter, conGlobal, 
                                       new ConnectorVO());
    }
    
    public static final String INVOICE_PERIODS_SQL = "SELECT ccc_period FROM HIS_INVOICE GROUP BY ccc_period ORDER BY ccc_period DESC";
    
    public static List getInvoicePeriods() throws SQLException {
        List lRet = new ArrayList();
        for(Iterator i = select(INVOICE_PERIODS_SQL, null, new ConnectorVO()).iterator();i.hasNext();){
            lRet.add(HisInvoiceDO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }   
    
    public static final String INVOICE_ANOS_SQL = "select distinct SUBSTR(CCC_PERIOD,0,4) ANO from HIS_INVOICE order by SUBSTR(CCC_PERIOD,0,4) desc";
    
    public static List getInvoiceAnos() throws SQLException {
        List lRet = new ArrayList();
        List lTmp = DataAccessObject.select(INVOICE_ANOS_SQL, new ArrayList(), null, new ConnectorVO());
                if (lTmp.size() != 0) {
                    for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                        lRet.add(HisInvoiceVO.buildFromDO((HashMap)i.next()));
                    }

                    
                }

        return lRet;
    }   
    
    
    public static final String INVOICE_MES_SQL = "select distinct SUBSTR(CCC_PERIOD,5,2) MES, SUBSTR(CCC_PERIOD,5,2) MESDESC from HIS_INVOICE where SUBSTR(CCC_PERIOD,0,4)= ? order by SUBSTR(CCC_PERIOD,5,2) desc";
    
    public static List getInvoiceMes(String ano) throws SQLException {
        ConnectorVO connectorVO = new ConnectorVO();
        List lParams = new ArrayList();
        lParams.add(ano);    
        return DataAccessObject.select(INVOICE_MES_SQL, lParams, null, connectorVO);
    }
    
    private static final String GETDIRECTORYPDF_SQL = 
        "SELECT (SELECT gp.VALUE\n" + 
        "		FROM GENERAL_PARAMETERS gp\n" + 
        "		WHERE gp.NAME='FACT_INVOICES_PATH' )||\n" + 
        "		TO_CHAR(TO_DATE (hi.CCC_PERIOD,'YYYYMM'),'YYYY')||\n" + 
        "		'/'||\n" + 
        "		TO_CHAR(TO_DATE (hi.CCC_PERIOD,'YYYYMM'),'MM')||\n" + 
        "		'/'||\n" + 
        "		hi.SUB_ID||\n" + 
        "		'/'||\n" + 
        "		hi.SEC_ID||\n" + 
        "		'/'||\n" + 
        "		hi.CCC_PERIOD||\n" + 
        "		'_'||\n" + 
        "		LPAD(hi.acc_id,6,'0')||\n" + 
        "		'.pdf' PATH\n" + 
        "FROM HIS_INVOICE hi\n" + 
        "WHERE hi.CCC_PERIOD=? AND hi.ACC_ID=?";

    public static List getNamePDF(String cccPeriod,String acc) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(cccPeriod);
        lParams.add(acc);
        return select(GETDIRECTORYPDF_SQL, lParams,null, new ConnectorVO());
    }
    
    public static final String INVOICE_PERIOD_SQL = "SELECT CCC_PERIOD FROM HIS_INVOICE WHERE INVOICE_ID=?";

    public static List getPeriod(String invoiceId) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(invoiceId);
        return select(INVOICE_PERIOD_SQL, lParams,null, new ConnectorVO());
    }
    
    private static final String GET_INVOICE_TO_CANCEL = 
    "select  hi.ACC_ID,\n" + 
    "        hi.CCC_PERIOD,\n" + 
    "        hi.SUB_ID,\n" + 
    "        hi.SEC_ID,\n" + 
    "        hi.CCC_DUE_DATE,\n" + 
    "        hi.CCC_CUT_DATE,\n" + 
    "        hi.PRO_BALANCE_AMOUNT,\n" + 
    "        hi.LOCALIZATION,\n" + 
    "        hi.PRO_BALANCE_APPLIED,\n" + 
    "        hi.CLN_ID,\n" + 
    "        hi.RTE_ID,\n" + 
    "        hi.TAC_ID,\n" + 
    "        hi.CAC_ID,\n" + 
    "        hi.LEGAL,\n" + 
    "        hi.DUE_MONTHS,\n" + 
    "        hi.LOT_ID,\n" + 
    "        hi.ACC_DIAMETER,\n" + 
    "        hi.MET_ID,\n" + 
    "        hi.DOMICILIATION,\n" + 
    "        hi.INVOICE_ID,\n" + 
    "        hi.DELIVERY_USER,\n" + 
    "        hi.DELIVERY_DATE,\n" + 
    "        hi.DELIVERY_LATITUDE,\n" + 
    "        hi.DELIVERY_LONGITUDE,\n" + 
    "        hi.DELIVERY_FLAG,\n" + 
    "        hi.CREATED_USER,\n" + 
    "        hi.CREATED_DATETIME,\n" + 
    "        hi.LAST_UPDATE_USER,\n" + 
    "        hi.LAST_UPDATE_DATETIME,\n" + 
    "        hixml.uuid\n" + 
    "from his_invoice hi\n" + 
    "inner join his_invoice_x_xml hixml on (hi.invoice_id = hixml.invoice_id)\n" + 
    "where 1=1 \n" + 
    "and hi.invoice_id = ?";
    
    public static HisInvoiceVO getInvoiceToCancel(String invoiceId, Connection con) throws SQLException {
        HisInvoiceVO invoiceRet = null;
        List lParams = new ArrayList();
        lParams.add(invoiceId);
        for(Iterator it = select(GET_INVOICE_TO_CANCEL, lParams, con, new ConnectorVO()).iterator(); it.hasNext(); ){
            invoiceRet = (HisInvoiceVO) HisInvoiceVO.buildFromDO((HashMap)it.next());
        }
        return invoiceRet;
    }
    
    private static final String UPDATE_NAME_INVOICE =
        "UPDATE HIS_INVOICE_X_XML SET XML_NAME = ? WHERE INVOICE_ID = ?";
    
    public static int actualizaNombreFactura(HisInvoiceCanceledVO invoiceCanceledVO, String sNewName, Connection con) throws Exception{
        
        List params = new ArrayList();
        params.add( sNewName );
        params.add( new Long( invoiceCanceledVO.getInvoiceId() ));
        return DataAccessObject.executeUpdate(UPDATE_NAME_INVOICE, params, con, new ConnectorVO());
         
    }
    
    private static final String GET_HISINVOICE_INFO =
    "select  hi.ACC_ID, \n" + 
    "        hi.CCC_PERIOD, \n" + 
    "        hi.SUB_ID, \n" + 
    "        hi.SEC_ID, \n" + 
    "        hi.CCC_DUE_DATE, \n" + 
    "        hi.CCC_CUT_DATE, \n" + 
    "        hi.PRO_BALANCE_AMOUNT, \n" + 
    "        hi.LOCALIZATION, \n" + 
    "        hi.PRO_BALANCE_APPLIED, \n" + 
    "        hi.CLN_ID, \n" + 
    "        hi.RTE_ID, \n" + 
    "        hi.TAC_ID, \n" + 
    "        hi.CAC_ID, \n" + 
    "        hi.LEGAL, \n" + 
    "        hi.DUE_MONTHS, \n" + 
    "        hi.LOT_ID, \n" + 
    "        hi.ACC_DIAMETER, \n" + 
    "        hi.MET_ID, \n" + 
    "        hi.DOMICILIATION, \n" + 
    "        hi.INVOICE_ID, \n" + 
    "        hi.DELIVERY_USER, \n" + 
    "        hi.DELIVERY_DATE, \n" + 
    "        hi.DELIVERY_LATITUDE, \n" + 
    "        hi.DELIVERY_LONGITUDE, \n" + 
    "        hi.DELIVERY_FLAG, \n" + 
    "        hi.CREATED_USER, \n" + 
    "        hi.CREATED_DATETIME, \n" + 
    "        hi.LAST_UPDATE_USER, \n" + 
    "        hi.LAST_UPDATE_DATETIME\n" + 
    "FROM HIS_INVOICE HI\n" + 
    "INNER JOIN CURRENT_PERIOD CP ON (HI.SUB_ID = CP.SUB_ID AND HI.SEC_ID = CP.SEC_ID AND HI.CCC_PERIOD = CP.CCC_PERIOD)\n" + 
    "WHERE 1=1\n" + 
    "AND ACC_ID = ?";
    
    public static HisInvoiceVO getHisInvoiceInfo(String sAccId, Connection con) throws Exception{
        HisInvoiceVO invoiceRet = null;
        List lParams = new ArrayList();
        lParams.add(sAccId);
        for(Iterator it = select(GET_HISINVOICE_INFO, lParams, con, new ConnectorVO()).iterator(); it.hasNext(); ){
            invoiceRet = (HisInvoiceVO) HisInvoiceVO.buildFromDO((HashMap)it.next());
        }
        return invoiceRet;
    }
    
    
    private static final String GET_UUID_NEW =
    "select HI.ACC_ID, HI.INVOICE_ID, HIXML.UUID\n" + 
    "FROM HIS_INVOICE HI\n" + 
    "INNER JOIN CURRENT_PERIOD CP ON (HI.SUB_ID = CP.SUB_ID AND HI.SEC_ID = CP.SEC_ID AND HI.CCC_PERIOD = CP.CCC_PERIOD)\n" + 
    "INNER JOIN HIS_INVOICE_X_XML HIXML ON (HI.INVOICE_ID = HIXML.INVOICE_ID)\n" + 
    "WHERE 1=1\n" + 
    "AND ACC_ID = ?";
    
    public static String getUUIDNew(String sAccId, Connection con)throws Exception{
        String sRet = "";
        HisInvoiceVO invoiceRet = null;
        List lParams = new ArrayList();
        lParams.add(sAccId);
        for(Iterator it = select(GET_UUID_NEW, lParams, con, new ConnectorVO()).iterator(); it.hasNext(); ){
            invoiceRet = (HisInvoiceVO) HisInvoiceVO.buildFromDO((HashMap)it.next());
            sRet = invoiceRet.getUUID();
        }
        return sRet;
    }
}
