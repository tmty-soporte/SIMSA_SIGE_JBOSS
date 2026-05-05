package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisInvoiceFoliosDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.db.bean.HisInvoiceFoliosDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_INVOICE_FOLIOS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String FOLID="FOL_ID";
    private static final String CLNINVOICEID="CLN_INVOICE_ID";
    private static final String INVOICEDATETIME="INVOICE_DATETIME";
    private static final String INVOICESTATUS="INVOICE_STATUS";
    private static final String INVOICEID="INVOICE_ID";
    private HashMap pk;
   private static final String[] fields = 
        { FOLID,CLNINVOICEID,INVOICEDATETIME,INVOICESTATUS,INVOICEID };

    public HisInvoiceFoliosDO() {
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
            return buildFromDO(hmOrg, new HisInvoiceFoliosDO());
        }
        
    public long getFolId() {
        Double dTmp = (Double)get(FOLID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOLID, new Double(folId));
    }
    
    public long getClnInvoiceId() {
        Double dTmp = (Double)get(CLNINVOICEID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setClnInvoiceId(long clnInvoiceId) {
        put(CLNINVOICEID, new Double(clnInvoiceId));
    }
    
    public Date getInvoiceDateTime() {
        Date lTmp = (Date)get(INVOICEDATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInvoiceDateTime(Date invoiceDateTime) {
        put(INVOICEDATETIME, invoiceDateTime);
    }
    
    public String getInvoiceStatus() {
        return (String)get(INVOICESTATUS);
    }
    
    public void setInvoiceStatus(String invoiceStatus) {
        put(INVOICESTATUS, invoiceStatus);
    }

       
    public long getInvoiceId() {
        Double dTmp = (Double)get(INVOICEID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }
    
    public void setInvoiceId(long invoiceId) {
        put(INVOICEID, new Double(invoiceId));
    }
    

}
