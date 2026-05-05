package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisCashDeskDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.HisCashDeskDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_CASH_DESK";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String HCDSK_ID = "HCDSK_ID";
    private static final String CDSK_ID = "CDSK_ID";
    private static final String HCDSK_STATUS = "HCDSK_STATUS";
    private static final String HCDSK_DATE = "HCDSK_DATE";
    private static final String HCDSK_AMOUNT = "HCDSK_AMOUNT";
    private static final String PAYLOC_ID = "PAYMENT_LOC_ID";
    private static final String HCDSK_IP_ADDR = "HCDSK_IP_ADDR";

    private static final String[] fields = 
    { HCDSK_ID, CDSK_ID, HCDSK_STATUS, PAYLOC_ID, HCDSK_DATE, HCDSK_AMOUNT, 
      HCDSK_IP_ADDR };

    private HashMap pk;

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
        this.setHcdskId(Long.parseLong((String)pk.get(HCDSK_ID)));
        this.setHcdskStatus(String.valueOf(pk.get(HCDSK_STATUS)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(HCDSK_ID, new Long(getHcdskId()));
        pk.put(HCDSK_STATUS, getHcdskStatus());
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisCashDeskDO());
    }

    public void setHcdskId(long hcdskId) {
        put(HCDSK_ID, new Double(hcdskId));
    }

    public long getHcdskId() {
        Double lTmp = (Double)get(HCDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCdskId(long cdskId) {
        put(CDSK_ID, new Double(cdskId));
    }

    public long getCdskId() {
        Double lTmp = (Double)get(CDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHcdskStatus(String hcdskStatus) {
        put(HCDSK_STATUS, hcdskStatus);
    }

    public String getHcdskStatus() {
        return (String)get(HCDSK_STATUS);
    }

    public void setPaylocId(long paylocId) {
        put(PAYLOC_ID, new Double(paylocId));
    }

    public long getPaylocId() {
        Double lTmp = (Double)get(PAYLOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHcdskDate(Date hcdskDate) {
        put(HCDSK_DATE, hcdskDate);
    }

    public Date getHcdskDate() {
        Date lTmp = (Date)get(HCDSK_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setHcdskAmount(double hcdskAmount) {
        put(HCDSK_AMOUNT, new Double(hcdskAmount));
    }

    public double getHcdskAmount() {
        Double lTmp = (Double)get(HCDSK_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHcdskIpAddr(String hcdskIpAddr) {
        put(HCDSK_IP_ADDR, hcdskIpAddr);
    }

    public String getHcdskIpAddr() {
        return (String)get(HCDSK_IP_ADDR);
    }
}
