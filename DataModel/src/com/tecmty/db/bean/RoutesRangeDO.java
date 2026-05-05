package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class RoutesRangeDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.RoutesRangeDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "ROUTES_RANGE";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SUBROUTE_ID = "SUBROUTE_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String ROUTE_ID = "ROUTE_ID";
    private static final String RDR_ID = "RDR_ID";
    private static final String RANGE = "RANGE";
    private static final String LECTURISTA = "LECTURISTA";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";

    private static final String[] fields = 
    { SUBROUTE_ID, SUB_ID, ROUTE_ID, RDR_ID, RANGE, LECTURISTA, LAST_UPDATE_USER, LAST_UPDATE_DATETIME };

    private HashMap pk;

    public RoutesRangeDO() {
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
        setRouteId(Long.parseLong((String)pk.get(ROUTE_ID)));
        setSubRouteId(Long.parseLong((String)pk.get(SUBROUTE_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SUB_ID, new Long(getSubId()));
        pk.put(ROUTE_ID, new Long(getRouteId()));
        pk.put(SUBROUTE_ID, new Long(getSubRouteId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RoutesRangeDO());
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

    public long getSubRouteId() {
        Double lTmp = (Double)get(SUBROUTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubRouteId(long subRouteId) {
        put(SUBROUTE_ID, new Double(subRouteId));
    }

    public long getRouteId() {
        Double lTmp = (Double)get(ROUTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRouteId(long routeId) {
        put(ROUTE_ID, new Double(routeId));
    }

    public long getRdrId() {
        Double lTmp = (Double)get(RDR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRdrId(long rdrId) {
        put(RDR_ID, new Double(rdrId));
    }

    public void setLecturista(String lecturista) {
        put(LECTURISTA, lecturista);
    }

    public String getLecturista() {
        return (String)get(LECTURISTA);
    }
    
    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String val) {
        put(LAST_UPDATE_USER, val);
    }
    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDatetime(Date date) {
        put(LAST_UPDATE_DATETIME, date);
    }
}
