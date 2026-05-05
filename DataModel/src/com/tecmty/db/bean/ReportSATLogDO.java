package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class ReportSATLogDO extends DataObject{
    private static final String CLASS_NAME = "com.tecmty.bean.ReportSATLogDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "REPORT_SAT_LOG";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String FILE_NAME="FILE_NAME";
    private static final String CREATED_DATETIME="CREATED_DATETIME";
    private static final String CREATED_USER="CREATED_USER";
    
    private static final String[] fields = 
    {FILE_NAME,CREATED_DATETIME,CREATED_USER};
    
    private HashMap pk;
    
     public ReportSATLogDO() {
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
        setFileName((String)pk.get(FILE_NAME));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(FILE_NAME, new String(getFileName()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ReportSATLogDO());
    }
    
    
    
    public void setFileName(String fileName){
        put(FILE_NAME, fileName);
    }
    public String getFileName(){
      return(String)get(FILE_NAME);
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
    
    public void setCreatedUser(String createdUser){
        put(CREATED_USER, createdUser);
    }
    public String getCreatedUser(){
        return(String)get(CREATED_USER);
    }
    
}
