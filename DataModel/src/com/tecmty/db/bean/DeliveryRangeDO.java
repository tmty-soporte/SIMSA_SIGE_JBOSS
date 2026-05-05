package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class DeliveryRangeDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.DeliveryRangeDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "DELIVERY_RANGE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SEC_ID = "SEC_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SUBROUTE_ID = "SUBROUTE_ID";
    private static final String DLV_ID = "DLV_ID";
    private static final String RANGE = "RANGE";
    private static final String BEGIN = "BEGIN";
    private static final String END = "END";
    private static final String NOTIFICADOR = "NOTIFICADOR";

    private static final String[] fields = 
    { SEC_ID, SUB_ID, SUBROUTE_ID, DLV_ID, RANGE, END, BEGIN, NOTIFICADOR };

    private HashMap pk;

    public DeliveryRangeDO() {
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
        setSubId(Long.parseLong((String)pk.get(SUB_ID)));
        setSecId(Long.parseLong((String)pk.get(SEC_ID)));
        setSubRouteId(Long.parseLong((String)pk.get(SUBROUTE_ID)));

        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SUB_ID, new Long(getSubId()));
        pk.put(SEC_ID, new Long(getSecId()));
        pk.put(SUBROUTE_ID, new Long(getSubRouteId()));

    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new DeliveryRangeDO());
    }

    public long getRange() {
        Double dTmp = (Double)get(RANGE);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setRange(long range) {
        put(RANGE, new Double(range));
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSecId(long subRouteId) {
        put(SEC_ID, new Double(subRouteId));
    }

    public long getSubRouteId() {
        Double lTmp = (Double)get(SUBROUTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubRouteId(long routeId) {
        put(SUBROUTE_ID, new Double(routeId));
    }

    public long getDlvId() {
        Double lTmp = (Double)get(DLV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDlvId(long dlvId) {
        put(DLV_ID, new Double(dlvId));
    }

    public long getBegin() {
        Double lTmp = (Double)get(BEGIN);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBegin(long begin) {
        put(BEGIN, new Double(begin));
    }

    public long getEnd() {
        Double lTmp = (Double)get(END);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setEnd(long begin) {
        put(END, new Double(begin));
    }

    public void setNotificador(String notificador) {
        put(NOTIFICADOR, notificador);
    }

    public String getNotificador() {
        return (String)get(NOTIFICADOR);
    }
}
