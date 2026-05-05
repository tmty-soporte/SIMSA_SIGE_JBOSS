package com.tecmty.db.bean;

import com.tecmty.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class UuidStatusVO{
    private static final String UUID = "UUID";
    private static final String ACC_ID = "ACC_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String RC_RESPONSE_DATE = "RC_RESPONSE_DATE";
    private static final String CANCELLED_STATUS = "CANCELLED_STATUS";
    private static final String PAYMENT_ID = "PAYMENT_ID";
    private static final String INVOICE_ID = "INVOICE_ID";
    private static final String CNOTE_ID = "CNOTE_ID";
    private static final String TIPO = "TIPO";
   
    public UuidStatusVO() {
            tabla = new HashMap();
        }
        protected HashMap tabla;
        protected HashMap pk;
         
    private static final String[] fields = 
    { UUID,ACC_ID,FOL_ID,RC_RESPONSE_DATE,CANCELLED_STATUS,PAYMENT_ID,INVOICE_ID,CNOTE_ID,TIPO }; 
      
    public Object put(Object key, Object value) {
            return tabla.put(key, value);
        }

        public Object get(Object key) {
            return tabla.get(key);
        }
        
        public Set keys() {
            return tabla.keySet();
        }

        public Set elements() {
            return tabla.entrySet();
        }

        public int size() {
            return tabla.size();
        }

        public List getFields() {
            return new ArrayList(Arrays.asList(fields));
        }
        protected void setPk(HashMap pk) {
            setAccId(Long.parseLong((String)pk.get(UUID)));
            setPk();
        }

        public void setPk() {
            pk = new HashMap();
            pk.put(UUID, new Long(getAccId()));
        }

        public HashMap getPk() {
            return pk;
        }
        protected static UuidStatusVO buildFromDO(HashMap htOrg, 
                                                        UuidStatusVO doTgt) {
            List fields = doTgt.getFields();
            for (int i = 0; i < fields.size(); i++) {
                Object oKey = fields.get(i);
                doTgt.put(oKey, htOrg.get(oKey));
            }
            doTgt.setPk();
            return doTgt;
        }
        public static UuidStatusVO buildFromDO(HashMap hmOrg) {
            return buildFromDO(hmOrg, new UuidStatusVO());
        }
        
    
    /***-----------------UUID-----------------***/     
    public String getUuId() {
             return (String)get(UUID);
    }

     public void setUuId(String uuId) {
             put(UUID, uuId);
    }
    /***-----------------ACC_ID-----------------***/       
    public long getAccId() {
            Double dTmp = (Double)get(ACC_ID);
            if (dTmp != null)
                return dTmp.longValue();
            return 0L;
    }

    public void setAccId(long accId) {
            put(ACC_ID, new Double(accId));
    }
    /***-----------------FOL_ID-----------------***/          
    public long getFolioId() {
            Double dTmp = (Double)get(FOL_ID);
            if (dTmp != null)
                return dTmp.longValue();
            return 0L;
    }

    public void setFolioId(long folioId) {
            put(FOL_ID, new Double(folioId));
    }
    /***-----------------RC_RESPONSE_DATE-----------------***/     
    public String getResponseDateString() {
            String dTmp = Constants.DATE_FORMAT.format(getResponseDate());
            if (dTmp != null)
                return dTmp;
            return null;
    }
        
    public Date getResponseDate() {
            Date lTmp = (Date)get(RC_RESPONSE_DATE);
            if (lTmp != null)
                return lTmp;
            return null;
    }

    public void setResponseDate(Date responseDate) {
            put(RC_RESPONSE_DATE, responseDate);
    }
    /***-----------------CANCELLED_STATUS-----------------***/    
    public String getCancelledStatus() {
              return (String)get(CANCELLED_STATUS);
    }

    public void setCancelledStatus(String cancelledStatus) {
              put(CANCELLED_STATUS, cancelledStatus);
    }
    /***-----------------PAYMENT_ID-----------------***/
    public long getPaymentId() {
             Double dTmp = (Double)get(PAYMENT_ID);
             if (dTmp != null)
                 return dTmp.longValue();
             return 0L;
    }

    public void setPaymentId(long paymentId) {
             put(PAYMENT_ID, new Double(paymentId));
    }
    /***-----------------INVOICE_ID-----------------***/
    public long getInvoiceId() {
             Double dTmp = (Double)get(INVOICE_ID);
             if (dTmp != null)
                 return dTmp.longValue();
             return 0L;
    }

    public void setInvoiceId(long invoiceId) {
             put(INVOICE_ID, new Double(invoiceId));
    }
    /***-----------------CNOTE_ID-----------------***/
    public long getNoteId() {
              Double dTmp = (Double)get(CNOTE_ID);
              if (dTmp != null)
                  return dTmp.longValue();
              return 0L;
    }

    public void setNoteId(long noteId) {
              put(CNOTE_ID, new Double(noteId));
    }   
    /***-----------------TIPO-----------------***/
    public String getTipo() {
               return (String)get(TIPO);
    }

    public void setTipo(String tipo) {
               put(TIPO, tipo);
    }
}
