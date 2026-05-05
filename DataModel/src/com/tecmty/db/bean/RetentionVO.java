package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class RetentionVO extends RetentionDO {

    private static final String USER_NAME = "USER_NAME";
    private static final String PAYMENT_LOC_DESCRIPTION = 
        "PAYMENT_LOC_DESCRIPTION";

    private static final String[] fields = 
    { USER_NAME, PAYMENT_LOC_DESCRIPTION };


    public RetentionVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RetentionVO());
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDatetime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getUserName() {
        return (String)get(USER_NAME);
    }

    public void setUserName(String usuarioName) {
        put(USER_NAME, usuarioName);
    }

    public String getPaymentLocDescription() {
        return (String)get(PAYMENT_LOC_DESCRIPTION);
    }

    public void setPaymentLocDescription(String paymentLocDescription) {
        put(PAYMENT_LOC_DESCRIPTION, paymentLocDescription);
    }
}
