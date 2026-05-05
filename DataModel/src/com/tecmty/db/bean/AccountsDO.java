package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class AccountsDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.db.bean.AccountsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "ACCOUNTS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String ACC_ID = "ACC_ID";
    private static final String LOT_ID = "LOT_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String RTE_ID = "RTE_ID";
    private static final String IND_ID = "IND_ID";
    private static final String MET_ID = "MET_ID";
    private static final String MBR_ID = "MBR_ID";
    private static final String TAC_ID = "TAC_ID";
    private static final String CAC_ID = "CAC_ID";
    private static final String ACC_STATUS = "ACC_STATUS";
    private static final String ACC_DIAMETER = "ACC_DIAMETER";
    private static final String ACC_AVERAGE_CONSUMPTION = 
        "ACC_AVERAGE_CONSUMPTION";
    private static final String ACC_FIX_CONSUMPTION = "ACC_FIX_CONSUMPTION";
    private static final String ACC_SUGGESTED_CONSUMPTION = 
        "ACC_SUGGESTED_CONSUMPTION";
    private static final String ACC_DELIVERY_ADDRESS = "ACC_DELIVERY_ADDRESS";
    private static final String ACC_ID_DELIVERY_ADDRESS = 
        "ACC_ID_DELIVERY_ADDRESS";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String USER_ID = "USER_ID";
    private static final String GRACE_DATE = "GRACE_DATE";
    private static final String GRACE_DATE_FINAL = "GRACE_DATE_FINAL";
    private static final String PIPE_STATUS = "PIPE_STATUS";
    private static final String DEV_ID = "DEV_ID";
    private static final String RCAN_ID = "RCAN_ID";
    private static final String CAN_COMMENTS = "CAN_COMMENTS";
    private static final String ACC_INVOICE_DELIVERY = "ACC_INVOICE_DELIVERY";
	private static final String SELLO_ID = "SELLO_ID";
    private static final String SBR_ID = "SBR_ID";


    private static final String[] fields = 
    { ACC_ID, LOT_ID, CLN_ID, RTE_ID, IND_ID, MET_ID, ACC_DIAMETER, TAC_ID, 
      CAC_ID, MBR_ID, ACC_AVERAGE_CONSUMPTION, ACC_FIX_CONSUMPTION, 
      ACC_SUGGESTED_CONSUMPTION, ACC_DELIVERY_ADDRESS, ACC_ID_DELIVERY_ADDRESS, 
      ACC_STATUS, CREATED_DATETIME, CREATED_USER, LAST_UPDATE_DATETIME, 
      LAST_UPDATE_USER, USER_ID, GRACE_DATE, GRACE_DATE_FINAL, PIPE_STATUS, DEV_ID, RCAN_ID, CAN_COMMENTS,ACC_INVOICE_DELIVERY,SELLO_ID,SBR_ID };

    private HashMap pk;

    public AccountsDO() {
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
        setAccId(Long.parseLong((String)pk.get(ACC_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(ACC_ID, new Long(getAccId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new AccountsDO());
    }

    public long getMbrId() {
        Double lTmp = (Double)get(MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMbrId(long mbrId) {
        put(MBR_ID, new Double(mbrId));
    }

    public long getAccId() {
        Double dTmp = (Double)get(ACC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccIdDeliveryAddress() {
        Double dTmp = (Double)get(ACC_ID_DELIVERY_ADDRESS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccIdDeliveryAddress(long accIdDeliveryAddress) {
        put(ACC_ID_DELIVERY_ADDRESS, new Double(accIdDeliveryAddress));
    }

    public long getTacId() {
        Double dTmp = (Double)get(TAC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setTacId(long tacId) {
        put(TAC_ID, new Double(tacId));
    }

    public long getCacId() {
        Double lTmp = (Double)get(CAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCacId(long cacId) {
        put(CAC_ID, new Double(cacId));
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
        return 0L;
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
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

    public String getAccMeter() {
        return (String)get(MET_ID);

    }

    public void setAccMeter(String accMeter) {
        put(MET_ID, accMeter);
    }

    public String getAccStatus() {
        return (String)get(ACC_STATUS);
    }

    public void setAccStatus(String accStatus) {
        put(ACC_STATUS, accStatus);
    }

    public long getAccDiameter() {
        Double lTmp = (Double)get(ACC_DIAMETER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccDiameter(long accDiameter) {
        put(ACC_DIAMETER, new Double(accDiameter));
    }

    public double getAverageConsumption() {
        Double lTmp = (Double)get(ACC_AVERAGE_CONSUMPTION);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setAverageConsumption(double promedio) {
        put(ACC_AVERAGE_CONSUMPTION, new Double(promedio));
    }

    public long getPromedioFijo() {
        Double lTmp = (Double)get(ACC_FIX_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPromedioFijo(long promedioFijo) {
        put(ACC_FIX_CONSUMPTION, new Double(promedioFijo));
    }

    public long getConsumoSugerido() {
        Double lTmp = (Double)get(ACC_SUGGESTED_CONSUMPTION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setConsumoSugerido(long consumoSugerido) {
        put(ACC_SUGGESTED_CONSUMPTION, new Double(consumoSugerido));
    }

    public void setAccDA(String accDA) {
        put(ACC_DELIVERY_ADDRESS, accDA);
    }

    public String getAccDA() {
        return (String)get(ACC_DELIVERY_ADDRESS);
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

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }

    public Date getGraceDate() {
        Date lTmp = (Date)get(GRACE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setGraceDate(Date graceDate) {
        put(GRACE_DATE, graceDate);
    }

    public Date getGraceDateFinal() {
        Date lTmp = (Date)get(GRACE_DATE_FINAL);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setGraceDateFinal(Date graceDateFinal) {
        put(GRACE_DATE_FINAL, graceDateFinal);
    }

    public long getPipeStatus() {
        Double lTmp = (Double)get(PIPE_STATUS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPipeStatus(long pipeStatus) {
        put(PIPE_STATUS, new Double(pipeStatus));
    }

    public long getDevId() {
        Double lTmp = (Double)get(DEV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDevId(long devId) {
        put(DEV_ID, new Double(devId));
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
        Double lTmp = (Double)get(ACC_INVOICE_DELIVERY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setInvoiceDeliveryType(long invoiceDeliveryType) {
        put(ACC_INVOICE_DELIVERY, new Double(invoiceDeliveryType));
    }
	
	public String getAccSello() {
        return (String)get(SELLO_ID);

    }

    public void setAccSello(String selloMeter) {
        put(SELLO_ID, selloMeter);
    }
    
    public long getSbrId() {
        Double lTmp = (Double)get(SBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSbrId(long sbrId) {
        put(SBR_ID, new Double(sbrId));
    }
}
