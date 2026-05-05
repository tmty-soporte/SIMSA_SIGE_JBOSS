package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class AccountStatusDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.db.bean.AccountStatusDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "ACC_PROC_STATUS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String ACC_PROC_STATUS = "ACC_PROC_STATUS";
    private static final String ACC_PROC_DATE = "ACC_PROC_DATE";
    private static final String ACC_USER = "ACC_USER";
    private static final String FOL_ID = "FOL_ID";
    private static final String ID = "ID";
    private static final String PAYMENT_MASTER_ID = "PAYMENT_MASTER_ID";
    
    private static final String[] fields = 
    { ACC_ID, ACC_PROC_STATUS, ACC_PROC_DATE, ACC_USER, FOL_ID, ID, PAYMENT_MASTER_ID};
    
    private HashMap pk;
    
    public AccountStatusDO() {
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
    }

    protected void setPk() {
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new AccountsDO());
    }
    
    public long getAccId() {
        Double dTmp = (Double)get(ACC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }
    
    public String getStatus() {
        return (String)get(ACC_PROC_STATUS);
    }

    public void setStatus(String accStatus) {
        put(ACC_PROC_STATUS, accStatus);
    }
    
    public Date getDate() {
        Date lTmp = (Date)get(ACC_PROC_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setDate(Date accDate) {
        put(ACC_PROC_DATE, accDate);
    }
    
    public String getAccUser() {
        return (String)get(ACC_USER);
    }

    public void setAccUser(String accUser) {
        put(ACC_USER, accUser);
    }
    
    public long getFolId() {
        Double dTmp = (Double)get(FOL_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }
    
    public long getId() {
        Double dTmp = (Double)get(ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setId(long id) {
        put(ID, new Double(id));
    }
    
    public long getPaymentMasterId() {
        Double dTmp = (Double)get(PAYMENT_MASTER_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setPaymentMasterId(long paymentMasterId) {
        put(PAYMENT_MASTER_ID, new Double(paymentMasterId));
    }
}
