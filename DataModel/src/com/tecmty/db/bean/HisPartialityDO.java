package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisPartialityDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.HisPartialityDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_PARTIALITY";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String HPAR_ID = "HPAR_ID";
    private static final String HPAR_STATUS = "HPAR_STATUS";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String PAYMENT_LOC_ID = "PAYMENT_LOC_ID";
    private static final String HPAR_COMMENTS = "HPAR_COMMENTS";
    private static final String HPAR_APPLY_PERIOD = "HPAR_APPLY_PERIOD";
    private static final String HPAR_HITCH = "HPAR_HITCH";
    private static final String HPAR_TOTAL = "HPAR_TOTAL";

    private static final String[] fields = 
    { ACC_ID, HPAR_ID, HPAR_STATUS, CREATED_DATETIME, CREATED_USER, 
      LAST_UPDATE_DATETIME, LAST_UPDATE_USER, PAYMENT_LOC_ID, HPAR_COMMENTS, 
      HPAR_APPLY_PERIOD, HPAR_HITCH, HPAR_TOTAL };

    private HashMap pk;
    public HashMap linkAclaracion;


    public HisPartialityDO() {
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
        setHparId(Long.parseLong((String)pk.get(HPAR_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(HPAR_ID, new Long(getHparId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public void setLinkAclaracion(HashMap linkAclaracion) {
        setAccId(Long.parseLong(String.valueOf(linkAclaracion.get(ACC_ID))));
        setHparId(Long.parseLong(String.valueOf(linkAclaracion.get(HPAR_ID))));
        setLinkAclaracion();
    }

    public void setLinkAclaracion() {
        linkAclaracion = new HashMap();
        linkAclaracion.put(ACC_ID, new Long(getAccId()));
        linkAclaracion.put(HPAR_ID, new Long(getHparId()));
    }

    public HashMap getLinkAclaracion() {
        return linkAclaracion;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisPartialityDO());
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long val) {
        put(ACC_ID, new Double(val));
    }

    public long getHparId() {
        Double lTmp = (Double)get(HPAR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHparId(long val) {
        put(HPAR_ID, new Double(val));
    }

    public String getHparStatus() {
        return (String)get(HPAR_STATUS);
    }

    public void setHparStatus(String val) {
        put(HPAR_STATUS, val);
    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date date) {
        put(CREATED_DATETIME, date);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String val) {
        put(CREATED_USER, val);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDatetime(Date date) {
        put(LAST_UPDATE_DATETIME, date);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String val) {
        put(LAST_UPDATE_USER, val);
    }

    public long getPaymentLocId() {
        Double lTmp = (Double)get(PAYMENT_LOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentLocId(long val) {
        put(PAYMENT_LOC_ID, new Double(val));
    }

    public String getHparComments() {
        return (String)get(HPAR_COMMENTS);
    }

    public void setHparComments(String val) {
        put(HPAR_COMMENTS, val);
    }


    public String getHparApplyPeriod() {
        return (String)get(HPAR_APPLY_PERIOD);
    }

    public void setHparApplyPeriod(String val) {
        put(HPAR_APPLY_PERIOD, val);
    }

    public void setHparHitch(double val) {
        put(HPAR_HITCH, new Double(val));
    }

    public double getHparHitch() {
        Double lTmp = (Double)get(HPAR_HITCH);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHparTotal(double val) {
        put(HPAR_TOTAL, new Double(val));
    }

    public double getHparTotal() {
        Double lTmp = (Double)get(HPAR_TOTAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
}
