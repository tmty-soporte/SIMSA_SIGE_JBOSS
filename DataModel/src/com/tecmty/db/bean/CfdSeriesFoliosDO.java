package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CfdSeriesFoliosDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CfdSeriesFoliosDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CFD_SERIES_FOLIOS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SERIE_TRANSACTION_ID = "SERIE_TRANSACTION_ID";
    private static final String SERIE_NAME = "SERIE_NAME";
    private static final String DESCRIPTION = "DESCRIPTION";
    private static final String ATTRIBUTE1 = "ATTRIBUTE1";
    private static final String ATTRIBUTE2 = "ATTRIBUTE2";
    private static final String ATTRIBUTE3 = "ATTRIBUTE3";
    private static final String START_FOLIO = "START_FOLIO";
    private static final String END_FOLIO = "END_FOLIO";
    private static final String INSYS_ID = "INSYS_ID";
    private static final String NUMBER_CERTIFICATE = "NUMBER_CERTIFICATE";
    private static final String ACTIVE_DATE = "ACTIVE_DATE";
    private static final String INACTIVE_DATE = "INACTIVE_DATE";
    private static final String CERT_PATH = "CERT_PATH";
    private static final String KEY_PATH = "KEY_PATH";
    private static final String PASSWORD_KEY = "PASSWORD_KEY";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String FOLIO_ACTUAL = "FOLIO_ACTUAL";
    private static final String FOLIO_NEXT = "FOLIO_NEXT";
    private static final String SERIE_ANO_APROBACION = "SERIE_ANO_APROBACION";
    private static final String SERIE_NUMERO_APROBACION = 
        "SERIE_NUMERO_APROBACION";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String STATUS = "STATUS";
    private static final String SEQ_NAME = "SEQ_NAME";


    private static final String[] fields = { 
    SERIE_TRANSACTION_ID,
    SERIE_NAME,
    DESCRIPTION,
    ATTRIBUTE1,
    ATTRIBUTE2,
    ATTRIBUTE3,
    START_FOLIO,
    END_FOLIO,
    INSYS_ID,
    NUMBER_CERTIFICATE,
    ACTIVE_DATE,
    INACTIVE_DATE,
    CERT_PATH,
    KEY_PATH,
    PASSWORD_KEY,
    CREATED_USER,
    CREATED_DATETIME,
    FOLIO_ACTUAL,
    FOLIO_NEXT,
    SERIE_ANO_APROBACION,
    SERIE_NUMERO_APROBACION,
    LAST_UPDATE_USER,
    LAST_UPDATE_DATETIME,
    STATUS,
    SEQ_NAME
    };

    private HashMap pk;

    public CfdSeriesFoliosDO() {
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
        setSerieTransactionId(Long.parseLong((String)pk.get(SERIE_TRANSACTION_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SERIE_TRANSACTION_ID, new Long(getSerieTransactionId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CfdSeriesFoliosDO());
    }

    public long getSerieTransactionId() {
        Double dTmp = (Double)get(SERIE_TRANSACTION_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSerieTransactionId(long serieTransactionId) {
        put(SERIE_TRANSACTION_ID, new Double(serieTransactionId));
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

    public long getSerieAnoAprobacion() {
        Double dTmp = (Double)get(SERIE_ANO_APROBACION);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSerieAnoAprobacion(long serieAnoAprobacion) {
        put(SERIE_ANO_APROBACION, new Double(serieAnoAprobacion));
    }

    public long getSerieNumeroAprobacion() {
        Double dTmp = (Double)get(SERIE_NUMERO_APROBACION);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSerieNumeroAprobacion(long serieNumeroAprobacion) {
        put(SERIE_NUMERO_APROBACION, new Double(serieNumeroAprobacion));
    }

    public String getSerieName() {
        return (String)get(SERIE_NAME);
    }

    public void setSerieName(String serieName) {
        put(SERIE_NAME, serieName);
    }

    public String getDescription() {
        return (String)get(DESCRIPTION);
    }

    public void setDescription(String description) {
        put(DESCRIPTION, description);
    }

    public String getAttribute1() {
        return (String)get(ATTRIBUTE1);
    }

    public void setAttribute1(String attribute1) {
        put(ATTRIBUTE1, attribute1);
    }

    public String getAttribute2() {
        return (String)get(ATTRIBUTE2);
    }

    public void setAttribute2(String attribute2) {
        put(ATTRIBUTE2, attribute2);
    }

    public String getAttribute3() {
        return (String)get(ATTRIBUTE3);
    }

    public void setAttribute3(String attribute3) {
        put(ATTRIBUTE3, attribute3);
    }

    public String getStartFolio() {
        return (String)get(START_FOLIO);
    }

    public void setStartFolio(String startFolio) {
        put(START_FOLIO, startFolio);
    }

    public String getEndFolio() {
        return (String)get(END_FOLIO);
    }

    public void setEndFolio(String endFolio) {
        put(END_FOLIO, endFolio);
    }

    public String getNumberCertificate() {
        return (String)get(NUMBER_CERTIFICATE);
    }

    public void setNumberCertificate(String numberCertificate) {
        put(NUMBER_CERTIFICATE, numberCertificate);
    }

    public String getCertPath() {
        return (String)get(CERT_PATH);
    }

    public void setCertPath(String certPath) {
        put(CERT_PATH, certPath);
    }

    public String getKeyPath() {
        return (String)get(KEY_PATH);
    }

    public void setKeyPath(String keyPath) {
        put(KEY_PATH, keyPath);
    }

    public String getPasswordKey() {
        return (String)get(PASSWORD_KEY);
    }

    public void setPasswordKey(String passwordKey) {
        put(PASSWORD_KEY, passwordKey);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public String getFolioActual() {
        return (String)get(FOLIO_ACTUAL);
    }

    public void setFolioActual(String folioActual) {
        put(FOLIO_ACTUAL, folioActual);
    }

    public String getFolioNext() {
        return (String)get(FOLIO_NEXT);
    }

    public void setFolioNext(String folioNext) {
        put(FOLIO_NEXT, folioNext);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public String getStatus() {
        return (String)get(STATUS);
    }

    public void setStatus(String status) {
        put(STATUS, status);
    }

    public String getSeqName() {
        return (String)get(SEQ_NAME);
    }

    public void setSeqName(String seqName) {
        put(SEQ_NAME, seqName);
    }

    public Date getActiveDate() {
        Date lTmp = (Date)get(ACTIVE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setActiveDate(Date activeDate) {
        put(ACTIVE_DATE, activeDate);
    }

    public Date getInactiveDate() {
        Date lTmp = (Date)get(INACTIVE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInactiveDate(Date inactiveDate) {
        put(INACTIVE_DATE, inactiveDate);
    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDatetime(Date lastUpdateDatetime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDatetime);
    }
}