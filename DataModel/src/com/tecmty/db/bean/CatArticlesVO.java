package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatArticlesVO extends CatArticlesDO {
    private static final String MED_DESCRIPTION = "MED_DESCRIPTION";
    private static final String DMT_DES3 = "DMT_DES3";

    private static final String[] fields = { MED_DESCRIPTION, DMT_DES3 };

    public CatArticlesVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatArticlesVO());
    }

    public void setMedDescription(String medDescription) {
        put(MED_DESCRIPTION, medDescription);
    }

    public String getMedDescription() {
        return (String)get(MED_DESCRIPTION);
    }

    public void setDmtDes3(String dmtDes3) {
        put(DMT_DES3, dmtDes3);
    }

    public String getDmtDes3() {
        return (String)get(DMT_DES3);
    }

}
