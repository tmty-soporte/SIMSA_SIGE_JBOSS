package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class WorkOrderDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.WorkOrderDO";
    
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "WORK_ORDER";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String WO_ID = "WO_ID";
    private static final String WO_DATE = "WO_DATE";
    private static final String WO_STATUS = "WO_STATUS";
    private static final String WO_ORIGIN = "WO_ORIGIN";
    private static final String ACC_ID = "ACC_ID";
    private static final String DMT_ID = "DMT_ID";
    private static final String PIPE_STATUS = "PIPE_STATUS";
    private static final String PIPE_LOCATION = "PIPE_LOCATION";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String CAPTURE_DATE = "CAPTURE_DATE";
    private static final String WO_COMMENTS = "WO_COMMENTS";
    private static final String PRINTING_DATE = "PRINTING_DATE";
    private static final String LECTURE = "LECTURE";
    private static final String WO_APPLICANT = "WO_APPLICANT";
    private static final String DEV_ID = "DEV_ID";
    private static final String WO_TYPE = "WO_TYPE";
    private static final String PIPE_MATERIAL = "PIPE_MATERIAL";
    private static final String REALIZATION_DATE = "REALIZATION_DATE";
    private static final String WO_PDA = "WO_PDA";
    private static final String WO_DESCRIPTION = "WO_DESCRIPTION";
    private static final String CLOSED_VALVE_COMMENT = "CLOSED_VALVE_COMMENT";
    private static final String PADLOCKED_COMMENT = "PADLOCKED_COMMENT"; 
    private static final String METER_REMOVAL_COMMENT = "METER_REMOVAL_COMMENT"; 
    private static final String OTHER_COMMENTS_FLAG = "OTHER_COMMENTS_FLAG";
    private static final String OTHER_COMMENTS = "OTHER_COMMENTS"; 
    private static final String WO_CANCELLATION_COMMENT = "WO_CANCELLATION_COMMENT"; 
    private static final String RCAN_WO_ID = "RCAN_WO_ID";
   
    private static final String[] fields = 
    {WO_ID, WO_DATE, WO_STATUS, WO_ORIGIN, ACC_ID, DMT_ID, PIPE_STATUS, PIPE_LOCATION, CREATED_DATETIME, CREATED_USER, LAST_UPDATE_USER,
    LAST_UPDATE_DATETIME, CAPTURE_DATE, WO_COMMENTS, PRINTING_DATE, LECTURE, WO_APPLICANT, DEV_ID, WO_TYPE, PIPE_MATERIAL, REALIZATION_DATE,
    WO_PDA,WO_DESCRIPTION, CLOSED_VALVE_COMMENT, PADLOCKED_COMMENT, METER_REMOVAL_COMMENT, OTHER_COMMENTS_FLAG, OTHER_COMMENTS, WO_CANCELLATION_COMMENT, RCAN_WO_ID};

    private HashMap pk;

    public WorkOrderDO() {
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
        setWoId(Long.parseLong((String)pk.get(WO_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(WO_ID, new Long(getWoId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new WorkOrderDO());
    }

    public void setWoId(long woId) {
        put(WO_ID, new Double(woId)); 
    }

    public long getWoId() {
        Double lTmp = (Double)get(WO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public Date getWoDate() {
        Date lTmp = (Date)get(WO_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setWoDate(Date woDate) {
        put(WO_DATE, woDate);
    }
    
    public void setWoStatus(String woStatus) {
        put(WO_STATUS, woStatus);
    }

    public String getWoStatus() {
        return (String)get(WO_STATUS);
    }
  
    public void setWoOrigin(long woOrigin) {
        put(WO_ORIGIN, new Double(woOrigin));
    }

    public long getWoOrigin() {
        Double lTmp = (Double)get(WO_ORIGIN);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    

    public void setPipeDiameter(long pipeDiameter) {
        put(DMT_ID, new Double(pipeDiameter));
    }

    public long getPipeDiameter() {
        Double lTmp = (Double)get(DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setPipeStatus(long pipeStatus) {
        put(PIPE_STATUS, new Double(pipeStatus));
    }

    public long getPipeStatus() {
        Double lTmp = (Double)get(PIPE_STATUS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPipeLocation(long pipeLocation) {
        put(PIPE_LOCATION, new Double(pipeLocation));
    }

    public long getPipeLocation() {
        Double lTmp = (Double)get(PIPE_LOCATION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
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

    public Date getCaptureDate() {
        Date lTmp = (Date)get(CAPTURE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCaptureDate(Date captureDate) {
        put(CAPTURE_DATE, captureDate);
    }

    public void setWoComments(String woComments) {
        put(WO_COMMENTS, woComments);
    }

    public String getWoComments() {
        return (String)get(WO_COMMENTS);
    }   

    public Date getPrintingDate() {
        Date lTmp = (Date)get(PRINTING_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setPritingDate(Date printingDate) {
        put(PRINTING_DATE, printingDate);
    }

    public void setLecture(double lecture) {
        put(LECTURE, new Double(lecture));
    }

    public double getLecture() {
        Double lTmp = (Double)get(LECTURE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setWoApplicant(String woApplicant) {
        put(WO_APPLICANT, woApplicant);
    }

    public String getWoApplicant() {
        return (String)get(WO_APPLICANT);
    }

    public void setDevId(long devId) {
        put(DEV_ID, new Double(devId));
    }

    public long getDevId() {
        Double lTmp = (Double)get(DEV_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setWoType(long woType) {
        put(WO_TYPE, new Double(woType));
    }

    public long getWoType() {
        Double lTmp = (Double)get(WO_TYPE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getPipeMaterial() {
        return (String)get(PIPE_MATERIAL);
    }

    public void setPipeMaterial(String pipeMaterial) {
        put(PIPE_MATERIAL, pipeMaterial);
    }

    public Date getRealizationDate() {
        Date lTmp = (Date)get(REALIZATION_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setRealizationDate(Date realizationDate) {
        put(REALIZATION_DATE, realizationDate);
    }
    
    public void setWoPda(String woPda) {
        put(WO_PDA, woPda);
    }

    public String getWoPda() {
        return (String)get(WO_PDA);
    }
    
    public void setWoDescription(String woDescription) {
        put(WO_DESCRIPTION, woDescription);
    }

    public String getWoDescription() {
        return (String)get(WO_DESCRIPTION);
    }
    
    public void setClosedValveComment(long closedValveComment) {
        put(CLOSED_VALVE_COMMENT, new Double(closedValveComment));
    }

    public long getClosedValveComment() {
        Double lTmp = (Double)get(CLOSED_VALVE_COMMENT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    } 
    
    public void setPadLockedComment(long padLockedComment) {
        put(PADLOCKED_COMMENT, new Double(padLockedComment));
    }

    public long getPadLockedComment() {
        Double lTmp = (Double)get(PADLOCKED_COMMENT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    } 
    
    public void setMeterRemovalComment(long meterRemovalComment) {
        put(METER_REMOVAL_COMMENT, new Double(meterRemovalComment));
    }

    public long getMeterRemovalComment() {
        Double lTmp = (Double)get(METER_REMOVAL_COMMENT);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    } 
    
    public void setOtherCommentsFlag(long otherCommentsComment) {
        put(OTHER_COMMENTS_FLAG, new Double(otherCommentsComment));
    }

    public long getOtherCommentsFlag() {
        Double lTmp = (Double)get(OTHER_COMMENTS_FLAG);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setOtherComments(String otherComments) {
        put(OTHER_COMMENTS, otherComments);
    }

    public String getOtherComments() {
        return (String)get(OTHER_COMMENTS);
    } 
    
    public void setWoCancellationComment(String woCancellationComment) {
        put(WO_CANCELLATION_COMMENT, woCancellationComment);
    }

    public String getWoCancellationComment() {
        return (String)get(WO_CANCELLATION_COMMENT);
    }
    
    public void setRcanWoId(long rcanWoId) {
        put(RCAN_WO_ID, new Double(rcanWoId)); 
    }

    public long getRcanWoId() {
        Double lTmp = (Double)get(RCAN_WO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
        
}
