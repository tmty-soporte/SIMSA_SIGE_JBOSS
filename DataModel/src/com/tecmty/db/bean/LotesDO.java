package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.math.BigDecimal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class LotesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.LotesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "LOTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String LOT_ID = "LOT_ID";
    private static final String LOT_BLOCK = "LOT_BLOCK";
    private static final String LOT_CIRCUIT_NUM = "LOT_CIRCUIT_NUM";
    private static final String LOT_LOT = "LOT_LOT";
    private static final String LOT_STREET = "LOT_STREET";
    private static final String LOT_STREET_NUM = "LOT_STREET_NUM";
    private static final String LOT_FRACTION = "LOT_FRACTION";
    private static final String LOT_INT_NUM = "LOT_INT_NUM";
    private static final String LOT_ZIP_CODE = "LOT_ZIP_CODE";
    private static final String LOT_CITY = "LOT_CITY";
    private static final String RZN_ID = "RZN_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String STT_ID = "STT_ID";
    private static final String CIT_ID = "CIT_ID";
    private static final String LOT_CAT_NUM = "LOT_CAT_NUM";
    private static final String LOT_ORIENT = "LOT_ORIENT";
    private static final String LOT_STATUS = "LOT_STATUS";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LOT_BETWEEN_STREETS = "LOT_BETWEEN_STREETS";
    private static final String GEOLATITUDE = "GEOLATITUDE";
    private static final String GEOLONGITUDE = "GEOLONGITUDE";
    private static final String TO_ID = "TO_ID";

    private static final String[] fields = 
    { LOT_ID, LOT_BLOCK, LOT_CIRCUIT_NUM, LOT_LOT, LOT_STREET, LOT_STREET_NUM, 
      LOT_FRACTION, LOT_INT_NUM, LOT_ZIP_CODE, LOT_CITY, RZN_ID, SUB_ID, 
      SEC_ID, STT_ID, CIT_ID, LOT_CAT_NUM, LOT_ORIENT, LOT_STATUS, 
      CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, LOT_BETWEEN_STREETS,GEOLATITUDE,GEOLONGITUDE,TO_ID};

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
        setLotId(Long.parseLong((String)pk.get(LOT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(LOT_ID, new Long(getLotId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new LotesDO());
    }

    public void setLotId(long lotId) {
        put(LOT_ID, new Double(lotId));
    }

    public long getLotId() {
        Double lTmp = (Double)get(LOT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotBlock(String lotBlock) {
        put(LOT_BLOCK, lotBlock);
    }

    public String getLotBlock() {
        return (String)get(LOT_BLOCK);
    }
    
    public void setBetweenStreets(String betweenStreets) {
        put(LOT_BETWEEN_STREETS, betweenStreets);
    }

    public String getBetweenStreets() {
        return (String)get(LOT_BETWEEN_STREETS);
    }

    public void setLotCircuitNum(long lotCircuitNum) {
        put(LOT_CIRCUIT_NUM, new Double(lotCircuitNum));
    }

    public long getLotCircuitNum() {
        Double lTmp = (Double)get(LOT_CIRCUIT_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public void setLotLot(String lotLot) {
        put(LOT_LOT, lotLot);
    }

    public String getLotLot() {
        return (String)get(LOT_LOT);
    }

    public void setLotStreet(String lotStreet) {
        put(LOT_STREET, lotStreet);
    }

    public String getLotStreet() {
        return (String)get(LOT_STREET);
    }

    public void setLotStreetNum(long lotStreetNum) {
        put(LOT_STREET_NUM, new Double(lotStreetNum));
    }

    public long getLotStreetNum() {
        Double lTmp = (Double)get(LOT_STREET_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotFraction(String lotFraction) {
        put(LOT_FRACTION, lotFraction);
    }

    public String getLotFraction() {
        return (String)get(LOT_FRACTION);
    }

    public void setLotIntNum(String lotIntNum) {
        put(LOT_INT_NUM, lotIntNum);
    }

    public String getLotIntNum() {
        return (String)get(LOT_INT_NUM);
    }

    public void setLotZipCode(String lotZipCode) {
        put(LOT_ZIP_CODE, lotZipCode);
    }

    public String getLotZipCode() {
        return (String)get(LOT_ZIP_CODE);
    }

    public void setLotCity(String lotCity) {
        put(LOT_CITY, lotCity);
    }

    public String getLotCity() {
        return (String)get(LOT_CITY);
    }

    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }
 
    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSttId(long sttId) {
        put(STT_ID, new Double(sttId));
    }

    public long getSttId() {
        Double lTmp = (Double)get(STT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCitId(long citId) {
        put(CIT_ID, new Double(citId));
    }

    public long getCitId() {
        Double lTmp = (Double)get(CIT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotCatNum(String lotCatNum) {
        put(LOT_CAT_NUM, lotCatNum);
    }

    public String getLotCatNum() {
        return (String)get(LOT_CAT_NUM);
    }

    public void setLotOrient(String lotOrient) {
        put(LOT_ORIENT, lotOrient);
    }

    public String getLotOrient() {
        return (String)get(LOT_ORIENT);
    }

    public void setLotStatus(String lotStatus) {
        put(LOT_STATUS, lotStatus);
    }

    public String getLotStatus() {
        return (String)get(LOT_STATUS);
    }

    public Date getCreatedDateTime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        put(CREATED_DATETIME, createdDateTime);
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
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

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);

    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }
    
    public String getGeolongitude() {
        return (String)get(GEOLONGITUDE);
    }

    public void setGeolongitude(String geolongitude) {
        put(GEOLONGITUDE, geolongitude);
    }
    
    public String getGeolatitude() {
        return (String)get(GEOLATITUDE);
    }

    public void setGeolatitude(String geolatitude) {
        put(GEOLATITUDE, geolatitude);
    }
  
    public void setToId(long toId) {
        put(TO_ID, new Double(toId));
    }

    public long getToId() {
    Double lTmp = (Double)get(TO_ID);
    if (lTmp != null)
        return lTmp.longValue();
    return 0L;
    }
    public void setTowerId(long towerId) {
        put(TO_ID, new Double(towerId));
    }

    public long getTowerId() {
    Double lTmp = (Double)get(TO_ID);
    if (lTmp != null)
        return lTmp.longValue();
    return 0L;
    }

}
