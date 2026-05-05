package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfCfdiVO extends ConfCfdiDO {
    //INVOICE_SYSTEM
    private static final String NOMBRE_EMPRESA = "NOMBRE_EMPRESA";
    private static final String INSYS_DESCRIPTION = "INSYS_DESCRIPTION";

    private static final String[] fields =
    { NOMBRE_EMPRESA, INSYS_DESCRIPTION };

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hashMap) {
        return buildFromDO(hashMap, new ConfCfdiVO());
    }

    public String getNOMBRE_EMPRESA() {
        return (String)get(NOMBRE_EMPRESA);
    }

    public void setNOMBRE_EMPRESA(String NOMBRE_EMPRESA) {
        put(this.NOMBRE_EMPRESA, NOMBRE_EMPRESA);
    }

    public String getINSYS_DESCRIPTION() {
        return (String)get(INSYS_DESCRIPTION);
    }

    public void setINSYS_DESCRIPTION(String INSYS_DESCRIPTION) {
        put(this.INSYS_DESCRIPTION, INSYS_DESCRIPTION);
    }
}
