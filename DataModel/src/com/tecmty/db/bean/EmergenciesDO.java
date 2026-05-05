package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class EmergenciesDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.EmergenciesDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "EMERGENCIES";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String EMR_ID = "EMR_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String LC_ID = "LC_ID";
    private static final String LO_ID = "LO_ID";
    private static final String EMR_CALLER = "EMR_CALLER";
    private static final String EMR_PHONE = "EMR_PHONE";
    private static final String PT_ID = "PT_ID";
    private static final String EMR_ADDRESS = "EMR_ADDRESS";
    private static final String EMR_STREETS_BETWEEN = "EMR_STREETS_BETWEEN";
    private static final String NT_ID = "NT_ID";
    private static final String TCHN_ID = "TCHN_ID";
    private static final String EMR_DATE = "EMR_DATE";
    private static final String EMR_HOUR = "EMR_HOUR";
    private static final String EMR_TRUTH = "EMR_TRUTH";
    private static final String EMR_COMMENTS = "EMR_COMMENTS";
    private static final String EMR_STATUS = "EMR_STATUS";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String LT_ID = "LT_ID";
    private static final String EMR_ARRIVAL_HOUR = "EMR_ARRIVAL_HOUR";
    private static final String EMR_DETECTION_HOUR = "EMR_DETECTION_HOUR";
    private static final String EMR_FINISH_HOUR = "EMR_FINISH_HOUR";
    private static final String EMR_SITUATION_COMMENTS = "EMR_SITUATION_COMMENTS";
    private static final String EMR_WORK_COMMENTS = "EMR_WORK_COMMENTS";
    private static final String EMR_OBSERVATION_COMMENTS = "EMR_OBSERVATION_COMMENTS";
    

    private static final String[] fields = 
    { EMR_ID, ACC_ID, LC_ID,LO_ID, EMR_CALLER, EMR_PHONE, PT_ID, EMR_ADDRESS, EMR_STREETS_BETWEEN, NT_ID, TCHN_ID,
    EMR_DATE, EMR_HOUR, EMR_TRUTH, EMR_COMMENTS, EMR_STATUS, CREATED_DATETIME, CREATED_USER,
    LAST_UPDATE_DATETIME, LAST_UPDATE_USER, LT_ID, EMR_ARRIVAL_HOUR, EMR_DETECTION_HOUR, EMR_FINISH_HOUR, 
    EMR_SITUATION_COMMENTS, EMR_WORK_COMMENTS, EMR_OBSERVATION_COMMENTS};

    private HashMap pk;
    private HashMap linkAclaracion;
    public EmergenciesDO() {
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
        setEmrId(Long.parseLong((String)pk.get(EMR_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(EMR_ID, new Long(getEmrId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new EmergenciesDO());
    }
  

    public long getEmrId() {
        Double lTmp = (Double)get(EMR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setEmrId(long emrId) {
        put(EMR_ID, new Double(emrId));
    }
    public void setAccId(long accId) {
        put(ACC_ID, new Double (accId));
    }
    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if(lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setLcId(long lcId) {
        put(LC_ID,new Double (lcId));
    }
    public long getLcId() {
        Double lTmp = (Double)get(LC_ID);
        if(lTmp != null)
        return lTmp.longValue();
        return 0L;
    }
    public void setLoId(long loId){
        put(LO_ID,new Double (loId));
    }
    public long getLoId(){
        Double lTmp = (Double)get(LO_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setEmrCaller(String emrCaller){
        put(EMR_CALLER, emrCaller);
    }
    public String getEmrCaller(){
        return(String)get(EMR_CALLER);
    }
    public void setEmrPhone(String emrPhone){
        put(EMR_PHONE, emrPhone);
    }
    public String getEmrPhone(){
      return(String)get(EMR_PHONE);
    }
    public void setPtId(long ptId){
        put(PT_ID,new Double (ptId));
    }
    public long getPtId(){
        Double lTmp = (Double)get(PT_ID);
        if(lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setEmrAdress(String emrAdress){
        put(EMR_ADDRESS, emrAdress);
    }
    public String getEmrAdress(){
        return(String)get(EMR_ADDRESS);
    }
    public void setEmrStreetsBetween(String emrStreetsBetween){
        put(EMR_STREETS_BETWEEN, emrStreetsBetween);
    }
    public String getEmrStreetsBetween(){
        return(String)get(EMR_STREETS_BETWEEN);
    }
    public void setNtId(long ntId){
        put(NT_ID, new Double(ntId));
    }
    public long getNtId(){
        Double lTmp = (Double)get(NT_ID);
        if(lTmp != null)
            return lTmp.longValue();
        return 0L;    
    }
    public void setTchnId(long tchnId){
        put(TCHN_ID, new Double(tchnId));
    }
    public long getTchnId(){
        Double lTmp =(Double)get(TCHN_ID);
        if(lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public Date getEmrDate(){
        Date lTmp = (Date)get(EMR_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    public void setEmrDate(Date emrDate){
        put(EMR_DATE, emrDate);
    }
    public void setEmrHour(String emrHour){
        put(EMR_HOUR, emrHour);
    }
    public String getEmrHour(){
        return(String)get(EMR_HOUR);
    }
    public void setEmrTruth(long emrTruth){
        put(EMR_TRUTH,new Double (emrTruth));
    }
    public long getEmrTruth(){
        Double lTmp = (Double)get(EMR_TRUTH);
        if(lTmp != null)
            return lTmp.longValue();
        return -1;
    }
    public void setEmrComments(String emrComments){
        put(EMR_COMMENTS, emrComments);
    }
    public String getEmrComments(){
        return(String)get(EMR_COMMENTS);
    }
    public void setEmrStatus(String emrStatus){
        put(EMR_STATUS, emrStatus);
    }
    public String getEmrStatus(){
        return(String)get(EMR_STATUS);
    }
    public void setCreatedUser(String createdUser){
        put(CREATED_USER, createdUser);
    }
    public String getCreatedUser(){
        return(String)get(CREATED_USER);
    }
    public Date getCreatedDatetime(){
        Date lTmp = (Date)get(CREATED_DATETIME);
        if(lTmp != null)
            return lTmp;
        return null;
    }
    public void setCreatedDatetime(Date createdDatetime){
        put(CREATED_DATETIME, createdDatetime);
    }
    public void setLastUpdateDatetime(Date lastUpdateDatetime){
        put(LAST_UPDATE_DATETIME, lastUpdateDatetime);
    }
    public Date getLastUpdateDatetime(){
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if(lTmp != null)
            return lTmp;
        return null;
    }
    public void setLastUpdateUser(String lastUpdateUser){
        put(LAST_UPDATE_USER, lastUpdateUser);
    }
    public String getLastUpdateUser(){
        return(String)get(LAST_UPDATE_USER);
    }
    public void setLtId(long ltId){
        put(LT_ID, new Double(ltId));
    }
    public long getLtId(){
        Double lTmp = (Double)get(LT_ID);
        if(lTmp != null)
            return lTmp.longValue();
        return 0L;    
    }
    public void setEmrArrivalHour(String emrArrivalHour){
        put(EMR_ARRIVAL_HOUR, emrArrivalHour);
    }
    public String getEmrArrivalHour(){
        return(String)get(EMR_ARRIVAL_HOUR);
    }
    public void setEmrDetectionHour(String emrDetectionHour){
        put(EMR_DETECTION_HOUR, emrDetectionHour);
    }
    public String getEmrDetectionHour(){
        return(String)get(EMR_DETECTION_HOUR);
    }
    public void setEmrFinishHour(String emrFinishHour){
        put(EMR_FINISH_HOUR, emrFinishHour);
    }
    public String getEmrFinishHour(){
        return(String)get(EMR_FINISH_HOUR);
    }
    public void setEmrSituationComments(String emrSituationComments){
        put(EMR_SITUATION_COMMENTS, emrSituationComments);
    }
    public String getEmrSituationComments(){
        return(String)get(EMR_SITUATION_COMMENTS);
    }
    public void setEmrWorkComments(String emrWorkComments){
        put(EMR_WORK_COMMENTS, emrWorkComments);
    }
    public String getEmrWorkComments(){
        return(String)get(EMR_WORK_COMMENTS);
    }
    public void setEmrObservationComments(String emrObservationComments){
        put(EMR_OBSERVATION_COMMENTS, emrObservationComments);
    }
    public String getEmrObservationComments(){
        return(String)get(EMR_OBSERVATION_COMMENTS);
    }

    public void setLinkAclaracion(HashMap linkAclaracion) {
        linkAclaracion = new HashMap();
        linkAclaracion.put(EMR_ID, new Long(getEmrId()));
    }

    public HashMap getLinkAclaracion() {
        return linkAclaracion;
    }
}
