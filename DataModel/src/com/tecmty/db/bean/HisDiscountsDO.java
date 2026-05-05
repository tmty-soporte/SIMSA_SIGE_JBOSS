package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisDiscountsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.HisDiscountsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_DISCOUNTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String HDISC_ID = "HDISC_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String PAYMENT_LOC_ID = "PAYMENT_LOC_ID";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String HDISC_PERCENT = "HDISC_PERCENT";
    private static final String HDISC_AMOUNT = "HDISC_AMOUNT";
    private static final String PDISC_ID = "PDISC_ID";
    private static final String HDISC_STATUS = "HDISC_STATUS";
    private static final String HDISC_COMMENTS = "HDISC_COMMENTS";
    private static final String FOL_ID = "FOL_ID";
    private static final String CNOTE_ID = "CNOTE_ID";


    private static final String[] fields = 
    { HDISC_ID, ACC_ID, PAYMENT_LOC_ID, CREATED_DATETIME, CREATED_USER, 
      HDISC_PERCENT, HDISC_AMOUNT, HDISC_STATUS, HDISC_COMMENTS, PDISC_ID, 
      LAST_UPDATE_DATETIME, LAST_UPDATE_USER, FOL_ID, CNOTE_ID };


    private HashMap pk;
    private HashMap linkAclaracion;
    private HashMap linkAclaracionFolio;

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
        this.setHdiscId(Long.parseLong((String)pk.get(HDISC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(HDISC_ID, new Long(getHdiscId()));
    }

    public HashMap getPk() {
        return pk;
    }

    protected void setLinkAclaracion(HashMap linkAclaracion) {
        setAccId(Long.parseLong((String)linkAclaracion.get(ACC_ID)));
        setHdiscId(Long.parseLong((String)linkAclaracion.get(HDISC_ID)));
        setLinkAclaracion();
    }

    public void setLinkAclaracion() {
        linkAclaracion = new HashMap();
        linkAclaracion.put(ACC_ID, new Long(getAccId()));
        linkAclaracion.put(HDISC_ID, new Long(getHdiscId()));
    }

    public HashMap getLinkAclaracion() {
        return linkAclaracion;
    }

    protected void setLinkAclaracionFolio(HashMap linkAclaracionFolio) {
        setFolId(Long.parseLong((String)linkAclaracionFolio.get(FOL_ID)));
        setHdiscId(Long.parseLong((String)linkAclaracionFolio.get(HDISC_ID)));
        setLinkAclaracionFolio();
    }

    public void setLinkAclaracionFolio() {
        linkAclaracionFolio = new HashMap();
        linkAclaracionFolio.put(FOL_ID, new Long(getFolId()));
        linkAclaracionFolio.put(HDISC_ID, new Long(getHdiscId()));
    }

    public HashMap getLinkAclaracionFolio() {
        return linkAclaracionFolio;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisDiscountsDO());
    }

    public void setHdiscId(long discId) {
        put(HDISC_ID, new Double(discId));
    }

    public long getHdiscId() {
        Double lTmp = (Double)get(HDISC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
        setLinkAclaracion();
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
        setLinkAclaracionFolio();
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setCNoteID(long cNoteId) {
        put(CNOTE_ID, new Double(cNoteId));
        setLinkAclaracionFolio();
    }

    public long getCNoteId() {
        Double lTmp = (Double)get(CNOTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPdiscId(long pdiscId) {
        put(PDISC_ID, new Double(pdiscId));
    }

    public long getPdiscId() {
        Double lTmp = (Double)get(PDISC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentLocId(long paymentLocId) {
        put(PAYMENT_LOC_ID, new Double(paymentLocId));
    }

    public long getPaymentLocId() {
        Double lTmp = (Double)get(PAYMENT_LOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCreatedDateTime(Date hdiscDate) {
        put(CREATED_DATETIME, hdiscDate);
    }

    public Date getCreatedDateTime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedUser(String userId) {
        put(CREATED_USER, userId);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setLastUpdateDateTime(Date lastUpdateDateTime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDateTime);
    }

    public Date getLastUpdateDateTime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setHdiscStatus(String hdiscStatus) {
        put(HDISC_STATUS, hdiscStatus);
    }

    public String getHdiscStatus() {
        return (String)get(HDISC_STATUS);
    }

    public void setHdiscAmount(double hdiscAmount) {
        put(HDISC_AMOUNT, new Double(hdiscAmount));
    }

    public double getHdiscAmount() {
        Double lTmp = (Double)get(HDISC_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHdiscPercent(double hdiscPercent) {
        put(HDISC_PERCENT, new Double(hdiscPercent));
    }

    public double getHdiscPercent() {
        Double lTmp = (Double)get(HDISC_PERCENT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHdiscComments(String hdiscComments) {
        put(HDISC_COMMENTS, hdiscComments);
    }

    public String getHdiscComments() {
        return (String)get(HDISC_COMMENTS);
    }
}
