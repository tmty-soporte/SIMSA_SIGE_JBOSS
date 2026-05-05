package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatInsenDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatInsenDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_INSEN";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String INSE_ID = "INSE_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String INSE_IFE_FOLIO = "INSE_IFE_FOLIO";
    private static final String INSE_INSEN_FOLIO = "INSE_INSEN_FOLIO";
    private static final String INSE_STATUS = "INSE_STATUS";
    private static final String INSE_VERIFICATION_DATE = 
        "INSE_VERIFICATION_DATE";
    private static final String INSE_INSCRIPTION_DATE = 
        "INSE_INSCRIPTION_DATE";
    private static final String INSE_EXPIRE_DATE = "INSE_EXPIRE_DATE";
    private static final String INSE_COMMENT = "INSE_COMMENT";

    private static final String[] fields = 
    { INSE_ID, ACC_ID, INSE_IFE_FOLIO, INSE_INSEN_FOLIO, INSE_STATUS, 
      INSE_VERIFICATION_DATE, INSE_INSCRIPTION_DATE, INSE_EXPIRE_DATE, 
      INSE_COMMENT };

    private HashMap pk;

    public CatInsenDO() {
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
        setInseId(Long.parseLong((String)pk.get(INSE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(INSE_ID, new Long(getInseId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatInsenDO());
    }

    public long getInseId() {
        Double lTmp = (Double)get(INSE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInseId(long inseId) {
        put(INSE_ID, new Double(inseId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public String getInseIfeFolio() {
        return (String)get(INSE_IFE_FOLIO);
    }

    public void setInseIfeFolio(String inseIfeFolio) {
        put(INSE_IFE_FOLIO, inseIfeFolio);
    }

    public String getInseInsenFolio() {
        return (String)get(INSE_INSEN_FOLIO);
    }

    public void setInseInsenFolio(String inseIfeFolio) {
        put(INSE_INSEN_FOLIO, inseIfeFolio);
    }

    public String getInseStatus() {
        return (String)get(INSE_STATUS);
    }

    public void setInseStatus(String inseStatus) {
        put(INSE_STATUS, inseStatus);
    }

    public Date getInseVerificationDate() {
        Date lTmp = (Date)get(INSE_VERIFICATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInseVerificationDate(Date inseVerificationDate) {
        put(INSE_VERIFICATION_DATE, inseVerificationDate);
    }

    public Date getInseInscriptionDate() {
        Date lTmp = (Date)get(INSE_INSCRIPTION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInseInscriptionDate(Date inseInscriptionDate) {
        put(INSE_INSCRIPTION_DATE, inseInscriptionDate);
    }

    public Date getInseExpireDate() {
        Date lTmp = (Date)get(INSE_EXPIRE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setInseExpireDate(Date inseExpireDate) {
        put(INSE_EXPIRE_DATE, inseExpireDate);
    }

    public String getInseComment() {
        return (String)get(INSE_COMMENT);
    }

    public void setInseComment(String inseComment) {
        put(INSE_COMMENT, inseComment);
    }
}
