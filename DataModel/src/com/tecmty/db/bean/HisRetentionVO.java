package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisRetentionVO extends HisRetentionDO {

    private static final String USUARIO_NAME = "USUARIO_NAME";
    private static final String HIS_RETN_MOTIVE = "HIS_RETN_MOTIVE";
    private static final String PAYMENT_LOC_DESCRIPTION = 
        "PAYMENT_LOC_DESCRIPTION";

    private static final String[] fields = 
    { USUARIO_NAME, HIS_RETN_MOTIVE, PAYMENT_LOC_DESCRIPTION };


    public HisRetentionVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisRetentionVO());
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDatetime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getUsuarioName() {
        return (String)get(USUARIO_NAME);
    }

    public void setUsuarioName(String usuarioName) {
        put(USUARIO_NAME, usuarioName);
    }

    public String getHisRetnMotive() {
        return (String)get(HIS_RETN_MOTIVE);
    }

    public void setHisRetnMotive(String retnMotive) {
        put(HIS_RETN_MOTIVE, retnMotive);
    }

    public String getPaymentLocDescription() {
        return (String)get(PAYMENT_LOC_DESCRIPTION);
    }

    public void setPaymentLocDescription(String paymentLocDescription) {
        put(PAYMENT_LOC_DESCRIPTION, paymentLocDescription);
    }
}
