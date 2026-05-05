package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class NoDebtCertVO extends NoDebtCertDO {
    private static final String CLNNAME = "CLN_NAME";
    private static final String CLNAPPAT = "CLN_LNAME_1";
    private static final String CLNAPMAT = "CLN_LNAME_2";
    private static final String DIRECCION = "DIRECCION";

    private static final String[] fields = 
    { CLNNAME, CLNAPPAT, CLNAPMAT, DIRECCION };


    public NoDebtCertVO() {
    }


    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new NoDebtCertVO());
    }

    public void setClnName(String clnName) {
        put(CLNNAME, clnName);
    }

    public String getClnName() {
        return (String)get(CLNNAME);
    }

    public void setClnApPat(String clnAppat) {
        put(CLNAPPAT, clnAppat);
    }

    public String getClnApPat() {
        return (String)get(CLNAPPAT);
    }

    public void setClnApMat(String clnApmat) {
        put(CLNAPMAT, clnApmat);
    }

    public String getClnApMat() {
        return (String)get(CLNAPMAT);
    }

    public void setClnDirFis(String clnDirFis) {
        put(DIRECCION, clnDirFis);
    }

    public String getClnDirFis() {
        return (String)get(DIRECCION);
    }
}
