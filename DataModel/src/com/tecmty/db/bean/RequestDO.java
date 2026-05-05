package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class RequestDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.RequestsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "REQUESTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String REQ_ID = "REQ_ID";
    private static final String FOL_ID = "FOL_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String LOT_ID = "LOT_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String IND_ID = "IND_ID";
    private static final String STT_ID = "STT_ID";
    private static final String CIT_ID = "CIT_ID";
    private static final String RZN_ID = "RZN_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String REQ_ACC_DELIVERY = "REQ_ACC_DELIVERY";
    private static final String REQ_ANONYMOUS = "REQ_ANONYMOUS";
    private static final String REQ_IRREGULAR = "REQ_IRREGULAR";
    private static final String REQ_TYPE = "REQ_TYPE";
    private static final String REQ_STATUS = "REQ_STATUS";
    private static final String REQ_NORTH_BORDER = "REQ_NORTH_BORDER";
    private static final String REQ_SOUTH_BORDER = "REQ_SOUTH_BORDER";
    private static final String REQ_EAST_BORDER = "REQ_EAST_BORDER";
    private static final String REQ_WEST_BORDER = "REQ_WEST_BORDER";
    private static final String REQ_STREET = "REQ_STREET";
    private static final String REQ_STREET_NUM = "REQ_STREET_NUM";
    private static final String REQ_INT_NUM = "REQ_INT_NUM";
    private static final String REQ_ZIP_CODE = "REQ_ZIP_CODE";
    private static final String REQ_CITY = "REQ_CITY";
    private static final String REQ_ORIENT = "REQ_ORIENT";
    private static final String REQ_CAT_NUM = "REQ_CAT_NUM";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String INS_ID = "INS_ID";
    private static final String RCAN_ID = "RCAN_ID";
    private static final String CAN_COMMENTS = "CAN_COMMENTS";
    private static final String REQ_INVOICE_DELIVERY = "REQ_INVOICE_DELIVERY";
    private static final String TO_ID = "TO_ID";

    private static final String[] fields = 
    { REQ_ID, FOL_ID, ACC_ID, CLN_ID, LOT_ID, RTE_ID, IND_ID, STT_ID, CIT_ID, 
      RZN_ID, SUB_ID, SEC_ID, REQ_ACC_DELIVERY, REQ_ANONYMOUS, REQ_IRREGULAR, 
      REQ_TYPE, REQ_STATUS, REQ_NORTH_BORDER, REQ_SOUTH_BORDER, 
      REQ_EAST_BORDER, REQ_WEST_BORDER, REQ_STREET, REQ_STREET_NUM, 
      REQ_INT_NUM, REQ_ZIP_CODE, REQ_CITY, REQ_ORIENT, REQ_CAT_NUM, 
      CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, LAST_UPDATE_USER, 
      INS_ID, RCAN_ID, CAN_COMMENTS,REQ_INVOICE_DELIVERY, TO_ID };

    private HashMap pk;

    public RequestDO() {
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
        setReqId(Long.parseLong((String)pk.get(REQ_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(REQ_ID, new Long(getReqId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RequestDO());
    }

    public long getReqId() {
        Double lTmp = (Double)get(REQ_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setReqId(long reqId) {
        put(REQ_ID, new Double(reqId));
    }

    public long getFolId() {
        Double lTmp = (Double)get(FOL_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getLotId() {
        Double lTmp = (Double)get(LOT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotId(long lotId) {
        put(LOT_ID, new Double(lotId));
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
    }

    public long getSttId() {
        Double lTmp = (Double)get(STT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSttId(long sttId) {
        put(STT_ID, new Double(sttId));
    }

    public long getCitId() {
        Double lTmp = (Double)get(CIT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCitId(long citId) {
        put(CIT_ID, new Double(citId));
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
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

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public long getReqAccDelivery() {
        Double lTmp = (Double)get(REQ_ACC_DELIVERY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setReqAccDelivery(long reqAccDelivery) {
        put(REQ_ACC_DELIVERY, new Double(reqAccDelivery));
    }

    public long getReqAnonymous() {
        Double lTmp = (Double)get(REQ_ANONYMOUS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setReqAnonymous(long reqAnonymous) {
        put(REQ_ANONYMOUS, new Double(reqAnonymous));
    }

    public long getReqIrregular() {
        Double lTmp = (Double)get(REQ_IRREGULAR);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setReqIrregular(long reqIrregular) {
        put(REQ_IRREGULAR, new Double(reqIrregular));
    }

    public String getReqType() {
        return (String)get(REQ_TYPE);

    }

    public void setReqType(String reqType) {
        put(REQ_TYPE, reqType);
    }

    public String getReqStatus() {
        return (String)get(REQ_STATUS);

    }

    public void setReqStatus(String reqStatus) {
        put(REQ_STATUS, reqStatus);
    }

    public String getReqNorthBorder() {
        return (String)get(REQ_NORTH_BORDER);

    }

    public void setReqNorthBorder(String reqNorthBorder) {
        put(REQ_NORTH_BORDER, reqNorthBorder);
    }

    public String getReqSouthBorder() {
        return (String)get(REQ_SOUTH_BORDER);

    }

    public void setReqSouthBorder(String reqSouthBorder) {
        put(REQ_SOUTH_BORDER, reqSouthBorder);
    }

    public String getReqWestBorder() {
        return (String)get(REQ_WEST_BORDER);

    }

    public void setReqWestBorder(String reqWestBorder) {
        put(REQ_WEST_BORDER, reqWestBorder);
    }

    public String getReqEastBorder() {
        return (String)get(REQ_EAST_BORDER);

    }

    public void setReqEastBorder(String reqEastBorder) {
        put(REQ_EAST_BORDER, reqEastBorder);
    }

    public String getReqStreet() {
        return (String)get(REQ_STREET);

    }

    public void setReqStreet(String reqStreet) {
        put(REQ_STREET, reqStreet);
    }

    public void setReqStreetNum(long reqStreetNum) {
        put(REQ_STREET_NUM, new Double(reqStreetNum));
    }

    public long getReqStreetNum() {
        Double lTmp = (Double)get(REQ_STREET_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getReqIntNum() {
        return (String)get(REQ_INT_NUM);

    }

    public void setReqIntNum(String reqIntNum) {
        put(REQ_INT_NUM, reqIntNum);
    }

    public String getReqZipCode() {
        return (String)get(REQ_ZIP_CODE);

    }

    public void setReqZipCode(String reqZipCode) {
        put(REQ_ZIP_CODE, reqZipCode);
    }

    public String getReqCity() {
        return (String)get(REQ_CITY);

    }

    public void setReqCity(String reqCity) {
        put(REQ_CITY, reqCity);
    }

    public String getReqOrient() {
        return (String)get(REQ_ORIENT);

    }

    public void setReqOrient(String reqOrient) {
        put(REQ_ORIENT, reqOrient);
    }

    public String getReqCatNum() {
        return (String)get(REQ_CAT_NUM);

    }

    public void setReqCatNum(String reqCatNum) {
        put(REQ_CAT_NUM, reqCatNum);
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

    public void setInsId(long InsId) {
        put(INS_ID, new Double(InsId));
    }

    public long getInsId() {
        Double lTmp = (Double)get(INS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public long getRcanId() {
        Double dTmp = (Double)get(RCAN_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setRcanId(long rcanId) {
        put(RCAN_ID, new Double(rcanId));
    }
    
    public String getCanComments() {
        return (String)get(CAN_COMMENTS);
    }

    public void setCanComments(String canComments) {
        put(CAN_COMMENTS, canComments);
    }
    
    public long getInvoiceDeliveryType() {
        Double lTmp = (Double)get(REQ_INVOICE_DELIVERY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInvoiceDeliveryType(long invoiceDeliveryType) {
        put(REQ_INVOICE_DELIVERY, new Double(invoiceDeliveryType));
    }
    public long getToId() {
        Double lTmp = (Double)get(TO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setToId(long toId) {
        put(TO_ID, new Double(toId));
    }
}

