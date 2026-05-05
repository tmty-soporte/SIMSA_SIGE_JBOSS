package com.tecmty.db.bean;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class CancelCFDI33VO {
    
    private static final String CLN_ID = "CLN_ID";
    private static final String UUID = "UUID";
    private static final String INSYS_ID = "INSYS_ID"; 
    private static final String CLN_RFC = "CLN_RFC";
    private static final String TOTAL_AMOUNT = "TOTAL_AMOUNT";
    private static final String TIPO = "TIPO"; 
    private static final String CLN_EMAIL = "CLN_EMAIL";
    private static final String XML_NAME = "XML_NAME";
    private static final String PAYMENT_ID = "PAYMENT_ID";


    public CancelCFDI33VO() {
        tabla = new HashMap();
    }
    
    protected HashMap tabla;
    protected HashMap pk;
    
    private static final String[] fields = 
    { CLN_ID, UUID, INSYS_ID, CLN_RFC, TOTAL_AMOUNT, TIPO, CLN_EMAIL, XML_NAME, PAYMENT_ID};
    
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
        setClnId(Long.parseLong((String)pk.get(CLN_ID)));
        setPk();
    }

    public void setPk() {
        pk = new HashMap();
        pk.put(CLN_ID, new Long(getClnId()));
    }

    public HashMap getPk() {
        return pk;
    }
    
    protected static CancelCFDI33VO buildFromDO(HashMap htOrg, 
                                                    CancelCFDI33VO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        doTgt.setPk();
        return doTgt;
    }
    public static CancelCFDI33VO buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CancelCFDI33VO());
    }
    
    public long getClnId() {
        Double dTmp = (Double)get(CLN_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public String getUuid() {
        return (String)get(UUID);
    }

    public void setUuid(String uuid) {
        put(UUID, uuid);
    }
    
    public long getInsysId() {
        Double dTmp = (Double)get(INSYS_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setInsysId(long insysId) {
        put(INSYS_ID, new Double(insysId));
    } 
    
    public String getClnRfc() {
        return (String)get(CLN_RFC);
    }

    public void setClnRfc(String clnRfc) {
        put(CLN_RFC, clnRfc);
    } 
    
    public String getTotalAmount() {
        return (String)get(TOTAL_AMOUNT);
    }

    public void setTotalAmount(String totalAmount) {
        put(TOTAL_AMOUNT, totalAmount);
    } 
    
    public String getTipo() {
        return (String)get(TIPO);
    }

    public void setTipo(String tipo) {
        put(TIPO, tipo);
    }
    
    public String getClnEmail() {
        return (String)get(CLN_EMAIL);
    }

    public void setClnEmail(String clnEmail) {
        put(CLN_EMAIL, clnEmail); 
    } 
    
    public String getXmlName() {
        return (String)get(XML_NAME);
    }

    public void setXmlName(String xmlName) {
        put(XML_NAME, xmlName); 
    }
    
    public long getPaymentId() {
        Double dTmp = (Double)get(PAYMENT_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setPaymentId(long paymentId) {
        put(PAYMENT_ID, new Double(paymentId));
    }
}




