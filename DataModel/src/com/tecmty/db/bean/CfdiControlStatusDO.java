package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class CfdiControlStatusDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.db.bean.CfdiControlStatusDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CFDI_CONTROL_STATUS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String STATUS = "STATUS";
    private static final String FOL_ID = "FOL_ID";
    private static final String CONTROL_DATE = "CONTROL_DATE";
    private static final String USER_ID = "USER_ID";
    private static final String CONTROL_FLAG_INFO = "CONTROL_FLAG_INFO";
    private static final String CONTROL_FLAG_CFDI_CANCELLATION = "CONTROL_FLAG_CFDI_CANCELLATION";
    private static final String CONTROL_FLAG_CFDI_BILLING = "CONTROL_FLAG_CFDI_BILLING";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    private static final String CONTROL_CFDI_MOTIVO_CANCELA = "CONTROL_CFDI_MOTIVO_CANCELA";
    private static final String CONTROL_CFDI_INVOICE_CANCELA = "CONTROL_CFDI_INVOICE_CANCELA";
    
    private static final String[] fields = { ACC_ID, STATUS, FOL_ID, CONTROL_DATE, USER_ID, CONTROL_FLAG_INFO, 
                                            CONTROL_FLAG_CFDI_CANCELLATION, CONTROL_FLAG_CFDI_BILLING, CCC_PERIOD, CONTROL_CFDI_MOTIVO_CANCELA,
                                            CONTROL_CFDI_INVOICE_CANCELA};
    private HashMap pk;

    public CfdiControlStatusDO() {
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

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CfdiControlStatusDO());
    }

    public HashMap getPk() {
        return null;
    }

    protected void setPk() {
    }

    protected void setPk(HashMap pk) {
    }

    public String getAccId() {
        return (String)get(ACC_ID);
    }

    public String getStatus() {
        return (String)get(STATUS);
    }

    public String getFolId() {
        return (String)get(FOL_ID);
    }
    
    public void setAccId(String account) {
        put(ACC_ID, account);
    }

    public void setStatus(String status) {
        put(STATUS, status);
    }

    public void setFolId(String folio) {
        put(FOL_ID, folio);
    }
    
    public String getUserId() {
        return (String)get(USER_ID);
    }
    
    public void setUserId(String userId) {
        put(USER_ID, userId);
    }
    
    public long getControlFlagInfo() {
        Double lTmp = (Double)get(CONTROL_FLAG_INFO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setControlFlagInfo(long controlFlagInfo) {
        put(CONTROL_FLAG_INFO, new Double(controlFlagInfo) );
    }
    
    public long getControlFlagCfdiCancellation() {
        Double lTmp = (Double)get(CONTROL_FLAG_CFDI_CANCELLATION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setControlFlagCfdiCancellation(long controlFlagCfdiCancellation) {
        put(CONTROL_FLAG_CFDI_CANCELLATION, new Double(controlFlagCfdiCancellation) );
    }
    
    public long getControlFlagCfdiBilling() {
        Double lTmp = (Double)get(CONTROL_FLAG_CFDI_BILLING);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setControlFlagCfdiBilling(long controlFlagCfdiBilling) {
        put(CONTROL_FLAG_CFDI_BILLING, new Double(controlFlagCfdiBilling) );
    }
    
    public void setControlDate(Date controlDate) {
        put(CONTROL_DATE, controlDate);
    }

    public Date getControlDate() {
        Date dTmp = (Date)get(CONTROL_DATE);
        if (dTmp != null)
            return dTmp;
        return null;
    }
    
    public void setCccPeriod(String cccPeriod) {
        put(CCC_PERIOD, cccPeriod);
    }
    
    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }
    
    public void setControlCfdiMotivoCancela(String controlCfdiMotivoCancela) {
        put(CONTROL_CFDI_MOTIVO_CANCELA, controlCfdiMotivoCancela);
    }
    
    public String getControlCfdiMotivoCancela() {
        return (String)get(CONTROL_CFDI_MOTIVO_CANCELA);
    }
    
    public void setControlCfdiInvoiceCancela(String controlCfdiInvoiceCancela) {
        put(CONTROL_CFDI_INVOICE_CANCELA, controlCfdiInvoiceCancela);
    }
    
    public String getControlCfdiInvoiceCancela() {
        return (String)get(CONTROL_CFDI_INVOICE_CANCELA);
    }
}