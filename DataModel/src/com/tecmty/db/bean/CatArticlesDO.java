package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatArticlesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.CatArticlessDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_ARTICLES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ART_ID = "ART_ID";
    private static final String DMT_ID = "DMT_ID";
    private static final String MED_ID = "MED_ID";
    private static final String ART_STATUS = "ART_STATUS";

    private static final String[] fields = 
    { ART_ID, DMT_ID, MED_ID, ART_STATUS };

    private HashMap pk;

    public CatArticlesDO() {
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
        setArtId(Long.parseLong((String)pk.get(ART_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ART_ID, new Long(getArtId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatArticlesDO());
    }

    public long getArtId() {
        Double lTmp = (Double)get(ART_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setArtId(long artId) {
        put(ART_ID, new Double(artId));
    }

    public String getArtStatus() {
        return (String)get(ART_STATUS);
    }


    public void setArtStatus(String artStatus) {
        put(ART_STATUS, artStatus);
    }

    public void setMedId(long medId) {
        put(MED_ID, new Double(medId));
    }

    public long getMedId() {
        Double lTmp = (Double)get(MED_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDmtId(long dmtId) {
        put(DMT_ID, new Double(dmtId));
    }

    public long getDmtId() {
        Double lTmp = (Double)get(DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}
