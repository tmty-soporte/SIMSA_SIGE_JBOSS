package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;



public class HisTicketVO extends HisTicketDO {
    private static final String PAYMENT_LOC_DESCRIPTION = 
        "PAYMENT_LOC_DESCRIPTION";
    private static final String NUM_TICKETS = "NUM_TICKETS";
    private static final String LIM_INF = "LIM_INF";
    private static final String LIM_SUP = "LIM_SUP";
    private static final String CCC_PERIOD = "CCC_PERIOD";

    private static final String[] fields = 
    { PAYMENT_LOC_DESCRIPTION, NUM_TICKETS, LIM_INF, LIM_SUP, CCC_PERIOD};

    public HisTicketVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisTicketVO());
    }

    public void setPaymentLocDescription(String paymentLocDescription) {
        put(PAYMENT_LOC_DESCRIPTION, paymentLocDescription);
    }

    public String getPaymentLocDescription() {
        return (String)get(PAYMENT_LOC_DESCRIPTION);
    }

    public String getPaymentDateString() {
        Date d = getPaymentDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public long getNumTickets() {
        Double lTmp = (Double)get(NUM_TICKETS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public Date getLimInf() {
        Date lTmp = (Date)get(LIM_INF);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLimInf(Date createdDateTime) {
        put(LIM_INF, createdDateTime);
    }

    public Date getLimSup() {
        Date lTmp = (Date)get(LIM_SUP);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLimSup(Date createdDateTime) {
        put(LIM_SUP, createdDateTime);
    }

    public void setCccPeriod(String val) {
        put(CCC_PERIOD, val);
    }

    public String getCccPeriod() {
        return (String)get(CCC_PERIOD);
    }
   
}
