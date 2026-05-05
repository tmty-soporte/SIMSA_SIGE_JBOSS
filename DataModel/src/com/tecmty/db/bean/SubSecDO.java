package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class SubSecDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.SubSecDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "SUB_X_SEC";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String SXS_STATUS = "SXS_STATUS";
    private static final String SXS_BILL_STATUS = "SXS_BILL_STATUS";
    private static final String INSYS_ID = "INSYS_ID";
    private static final String START_LATITUDE = "START_LATITUDE";
    private static final String START_LONGITUDE = "START_LONGITUDE";
    private static final String START_ZOOM = "START_ZOOM";
    private static final String PERIOD_FLAG = "PERIOD_FLAG";
    private static final String PERIOD_INFO = "PERIOD_INFO";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_SOURCE_OPERATION = "LAST_SOURCE_OPERATION";

    private static final String[] fields = { SUB_ID, SEC_ID, SXS_STATUS, SXS_BILL_STATUS, INSYS_ID, START_LATITUDE, START_LONGITUDE, START_ZOOM, PERIOD_FLAG, PERIOD_INFO, LAST_UPDATE_USER, LAST_UPDATE_DATETIME, LAST_SOURCE_OPERATION };

    private HashMap pk;

    public SubSecDO() {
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
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(SUB_ID, new Long(getSubId()));
        pk.put(SEC_ID, new Long(getSecId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new SubSecDO());
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public String getBillPeriod() {
        return (String)get(SXS_BILL_STATUS);
    }

    public void setBillPeriod(String billPeriod) {
        put(SXS_BILL_STATUS, billPeriod);
    }

    public String getSxsStatus() {
        return (String)get(SXS_STATUS);
    }

    public void setSxsStatus(String val) {
        put(SXS_STATUS, val);
    }

    public long getInsysId() {
        Double lTmp = (Double)get(INSYS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setInsysId(long insysId) {
        put(INSYS_ID, new Double(insysId));
    }
    
    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }
    
    public Date getLastUpdateDateTime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDateTime(Date lastUpdateDateTime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDateTime);
    }
    
    public String getLastSourceOperation() {
        return (String)get(LAST_SOURCE_OPERATION);
    }

    public void setLastSourceOperation(String lastSourceOperation) {
        put(LAST_SOURCE_OPERATION, lastSourceOperation);
    }
    
  public String getStartLatitude()
  {
    return (String)get(START_LATITUDE);
  }
  
  public void setStartLatitude(String startLatitude)
  {
    put(START_LATITUDE, startLatitude);
  }
  
  public String getStartLongitude()
  {
    return (String)get(START_LONGITUDE);
  }
  
  public void setStartLongitude(String startLongitude)
  {
    put(START_LONGITUDE, startLongitude);
  }
  
  public String getStartZoom()
  {
    return (String)get(START_ZOOM);
  }
  
  public void setStartZoom(String startZoom)
  {
    put(START_ZOOM, startZoom);
  }
  
  public long getPeriodFlag()
  {
    Double lTmp = (Double)get(PERIOD_FLAG);
    if (lTmp != null)
      return lTmp.longValue();
    return 0L;
  }
  
  public void setPeriodFlag(long periodFlag)
  {
    put(PERIOD_FLAG, new Double(periodFlag));
  }
  
  public long getPeriodInfo()
  {
    Double lTmp = (Double)get(PERIOD_INFO);
    if (lTmp != null)
      return lTmp.longValue();
    return 0L;
  }
  
  public void setPeriodInfo(long periodInfo)
  {
    put(PERIOD_INFO, new Double(periodInfo));
  }
}
