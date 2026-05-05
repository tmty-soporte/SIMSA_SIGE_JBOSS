package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class InspectionsMetersMicroVO extends InspectionsVO {
    private static final String TITULAR = "TITULAR";
    private static final String ADRESS = "ADRESS";
    private static final String MBR_DESCRIPTION_ACCOUNT = "MBR_DESCRIPTION_ACCOUNT";
    private static final String MBR_DESCRIPTION_INSPECTION = "MBR_DESCRIPTION_INSPECTION";

    private static final String[] fields = { TITULAR, ADRESS, MBR_DESCRIPTION_ACCOUNT, MBR_DESCRIPTION_INSPECTION };

    public InspectionsMetersMicroVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new InspectionsMetersMicroVO());
    }

    public String getTitular() {
        return (String)get(TITULAR);
    }

    public void setTitular(String titular) {
        put(TITULAR, titular);
    }

    public String getAdress() {
        return (String)get(ADRESS);
    }

    public void setAdress(String adress) {
        put(ADRESS, adress);
    }

    public String getMbrDescriptionAccount() {
        return (String)get(MBR_DESCRIPTION_ACCOUNT);
    }

    public void setMbrDescriptionAccount(String mbrDescriptionAccount) {
        put(MBR_DESCRIPTION_ACCOUNT, mbrDescriptionAccount);
    }

    public String getMbrDescriptionInspection() {
        return (String)get(MBR_DESCRIPTION_INSPECTION);
    }

    public void setMbrDescriptionInspection(String mbrDescriptionInspection) {
        put(MBR_DESCRIPTION_INSPECTION, mbrDescriptionInspection);
    }


}
