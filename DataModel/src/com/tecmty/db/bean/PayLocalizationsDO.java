package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class PayLocalizationsDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.PayLocalizationsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "PAYMENT_LOCALIZATION";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String PAYLOC_ID = "PAYMENT_LOC_ID";
    private static final String PAYLOC_DESCRIPTION = "PAYMENT_LOC_DESCRIPTION";
    private static final String PAYLOC_SUBNET = "PAYMENT_LOC_SUBNET";
    private static final String PAYLOC_SUBNET_MASK = "PAYMENT_LOC_SUBNET_MASK";
    private static final String PAYLOC_STATUS = "PAYMENT_LOC_STATUS";

    private static final String[] fields = 
    { PAYLOC_ID, PAYLOC_DESCRIPTION, PAYLOC_SUBNET, PAYLOC_SUBNET_MASK, 
      PAYLOC_STATUS };

    private HashMap pk;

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
        setPaylocId(Long.parseLong((String)pk.get(PAYLOC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAYLOC_ID, new Long(getPaylocId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new PayLocalizationsDO());
    }

    public void setPaylocId(long paylocId) {
        put(PAYLOC_ID, new Double(paylocId));
    }

    public long getPaylocId() {
        Double lTmp = (Double)get(PAYLOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaylocDescription(String paylocDescription) {
        put(PAYLOC_DESCRIPTION, paylocDescription);
    }

    public String getPaylocDescription() {
        return (String)get(PAYLOC_DESCRIPTION);
    }

    public void setPaylocSubnet(String paylocSubnet) {
        put(PAYLOC_SUBNET, paylocSubnet);
    }

    public String getPaylocSubnet() {
        return (String)get(PAYLOC_SUBNET);
    }

    public void setPaylocSubnetMask(String paylocSubnetMask) {
        put(PAYLOC_SUBNET_MASK, paylocSubnetMask);
    }

    public String getPaylocSubnetMask() {
        return (String)get(PAYLOC_SUBNET_MASK);
    }

    public void setPaylocStatus(String paylocStatus) {
        put(PAYLOC_STATUS, paylocStatus);
    }

    public String getPaylocStatus() {
        return (String)get(PAYLOC_STATUS);
    }
}
