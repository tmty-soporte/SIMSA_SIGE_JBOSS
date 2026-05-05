package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatBanksDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatBanksDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_BANKS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String BANK_ID = "BANK_ID";
    private static final String BANK_DESCRIPTION = "BANK_DESCRIPTION";
    private static final String BANK_STATUS = "BANK_STATUS";
    private static final String BANK_DOMICILIATION_FLAG = "BANK_DOMICILIATION_FLAG"; //Si domicilia a bancomer
    private static final String BANK_DOMICILIATION_FLAG_AF = "BANK_DOMICILIATION_FLAG_AF"; //Si domicilia a afirme
    private static final String BANK_TDC_FLAG = "BANK_TDC_FLAG";
    private static final String DOM_SERVICE_DEBIT_FLAG = "DOM_SERVICE_DEBIT_FLAG";
    private static final String DOM_SERVICE_CREDIT_FLAG = "DOM_SERVICE_CREDIT_FLAG";

    private static final String[] fields = 
    { BANK_ID, BANK_DESCRIPTION, BANK_STATUS, BANK_DOMICILIATION_FLAG, BANK_TDC_FLAG, DOM_SERVICE_CREDIT_FLAG, BANK_DOMICILIATION_FLAG_AF,DOM_SERVICE_DEBIT_FLAG};

    private HashMap pk;

    public CatBanksDO() {
    }

    public String getDOSchema() {
        return DO_SCHEMA;
    }

    public String getDOTable() {
        return DO_TABLE;
    }

    public String getDOScTab() {
        return DO_SCTAB;
    }

    public String getClassName() {
        return CLASS_NAME;
    }

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setBankId(Long.parseLong((String)pk.get(BANK_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(BANK_ID, new Long(getBankId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatBanksDO());
    }

    public void setBankId(long bankId) {
        put(BANK_ID, new Double(bankId));
    }

    public long getBankId() {
        Double lTmp = (Double)get(BANK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBankDescription(String bankDescription) {
        put(BANK_DESCRIPTION, bankDescription);
    }

    public String getBankDescription() {
        return (String)get(BANK_DESCRIPTION);
    }

    public void setBankStatus(String bankStatus) {
        put(BANK_STATUS, bankStatus);
    }

    public String getBankStatus() {
        return (String)get(BANK_STATUS);
    }
    
    public void setDomServiceDebitFlag(long value) {
        put(DOM_SERVICE_DEBIT_FLAG, new Double(value));
    }
    
    public long getDomServiceDebitFlag() {
        Double lTmp = (Double)get(DOM_SERVICE_DEBIT_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBankDomiciliationFlag(long value) {
        put(BANK_DOMICILIATION_FLAG, new Double(value));
    }

    public long getBankDomiciliationFlag() {
        Double lTmp = (Double)get(BANK_DOMICILIATION_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBankTdcFlag(long value) {
        put(BANK_TDC_FLAG, new Double(value));
    }
    
    public void setBankDomiciliationFlagAF(long value) {
        put(BANK_DOMICILIATION_FLAG_AF, new Double(value));
    }

	public long getBankDomiciliationFlagAF() {
        Double lTmp = (Double)get(BANK_DOMICILIATION_FLAG_AF);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getBankTdcFlag() {
        Double lTmp = (Double)get(BANK_TDC_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setBankTdcCreditFlag(long value) {
        put(DOM_SERVICE_CREDIT_FLAG, new Double(value));
    }

    public long getBankTdcCreditFlag() {
        Double lTmp = (Double)get(DOM_SERVICE_CREDIT_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

 	public String getBankIdr(){
        return "";
    }

}

