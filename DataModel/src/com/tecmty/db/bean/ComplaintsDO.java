package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class ComplaintsDO extends DataObject {

    private static final String CLASS_NAME = "ComplaintsDO";
    private static final String DO_SCHEMA = "SCA";
    private static final String DO_TABLE = "COMPLAINTS";
    private static final String DO_SCTAB = DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String LAST_UPDATE_DATETIME = "LAST_UPDATE_DATETIME";
    private static final String CMPLS_DESCRIPTION = "CMPLS_DESCRIPTION";
    private static final String CMPLS_CALLER = "CMPLS_CALLER";
    private static final String CMPLS_VISIT_HOUR = "CMPLS_VISIT_HOUR";
    private static final String CMPLS_ADDRESS = "CMPLS_ADDRESS";
    private static final String CMPLS_STREETS_BETWEEN = "CMPLS_STREETS_BETWEEN";
    private static final String CMPT_ID = "CMPT_ID";
    private static final String CMPLS_LEVEL = "CMPLS_LEVEL";
    private static final String CMPLS_VISIT_DATE = "CMPLS_VISIT_DATE";
    private static final String LAST_UPDATE_USER = "LAST_UPDATE_USER";
    private static final String CT_ID = "CT_ID";
    private static final String ACC_ID = "ACC_ID";
    private static final String CMPLS_STATUS = "CMPLS_STATUS";
    private static final String DEPT_ID = "DEPT_ID";
    private static final String CREATED_USER = "CREATED_USER";
    private static final String CMPLS_ID = "CMPLS_ID";
    private static final String CMPT2_ID = "CMPT2_ID";
    private static final String CMPLS_SOLUTION = "CMPLS_SOLUTION";
    private static final String TCHN_ID = "TCHN_ID";
    
    private static final String[] fields = {CREATED_DATETIME,LAST_UPDATE_DATETIME,CMPLS_DESCRIPTION,CMPLS_CALLER,CMPLS_VISIT_HOUR,
                                            CMPLS_ADDRESS,CMPLS_STREETS_BETWEEN,CMPT_ID,
                                            CMPLS_LEVEL,CMPLS_VISIT_DATE,LAST_UPDATE_USER,
                                            CT_ID,ACC_ID,CMPLS_STATUS,DEPT_ID,CREATED_USER,
                                            CMPLS_ID,CMPT2_ID, CMPLS_SOLUTION,TCHN_ID};
    private HashMap linkAclaracion;
    private HashMap pk;

    public ComplaintsDO() {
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

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ComplaintsDO());
    }

    protected void setPk(HashMap pk) {
        setCmplsId(Long.parseLong((String)pk.get(CMPLS_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CMPLS_ID, new Long(getCmplsId()));

    }

    public Date getCreatedDatetime() {
        Date lTmp = (Date)get(CREATED_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCreatedDatetime(Date createdDatetime) {
        put(CREATED_DATETIME, createdDatetime);
    }

    public Date getLastUpdateDatetime() {
        Date lTmp = (Date)get(LAST_UPDATE_DATETIME);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setLastUpdateDatetime(Date lastUpdateDatetime) {
        put(LAST_UPDATE_DATETIME, lastUpdateDatetime);
    }

    public String getCmplsDescription() {
        return (String)get(CMPLS_DESCRIPTION);
    }

    public void setCmplsDescription(String cmplsDescription) {
        put(CMPLS_DESCRIPTION, cmplsDescription);
    }

    public String getCmplsCaller() {
        return (String)get(CMPLS_CALLER);
    }

    public void setCmplsCaller(String cmplsCaller) {
        put(CMPLS_CALLER, cmplsCaller);
    }

    public String getCmplsVisitHour() {
        return (String)get(CMPLS_VISIT_HOUR);
    }

    public void setCmplsVisitHour(String cmplsVisitHour) {
        put(CMPLS_VISIT_HOUR, cmplsVisitHour);
    }

    public String getCmplsAddress() {
        return (String)get(CMPLS_ADDRESS);
    }

    public void setCmplsAddress(String cmplsAdress) {
        put(CMPLS_ADDRESS, cmplsAdress);
    }

    public String getCmplsStreetsBetween() {
        return (String)get(CMPLS_STREETS_BETWEEN);
    }

    public void setCmplsStreetsBetween(String cmplsStreetsBetween) {
        put(CMPLS_STREETS_BETWEEN, cmplsStreetsBetween);
    }

    public long getCmptId() {
        Double lTmp = (Double)get(CMPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCmptId(long cmptId) {
        put(CMPT_ID, new Double(cmptId));
    }

    public long getCmplsLevel() {
        Double lTmp = (Double)get(CMPLS_LEVEL);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCmplsLevel(long cmplsLevel) {
        put(CMPLS_LEVEL, new Double(cmplsLevel));
    }

    public Date getCmplsVisitDate() {
        Date lTmp = (Date)get(CMPLS_VISIT_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setCmplsVisitDate(Date cmplsVisitDate) {
        put(CMPLS_VISIT_DATE, cmplsVisitDate);
    }

    public String getLastUpdateUser() {
        return (String)get(LAST_UPDATE_USER);
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        put(LAST_UPDATE_USER, lastUpdateUser);
    }

    public long getCtId() {
        Double lTmp = (Double)get(CT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCtId(long ctId) {
        put(CT_ID, new Double(ctId));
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

    public String getCmplsStatus() {
        return (String)get(CMPLS_STATUS);
    }

    public void setCmplsStatus(String cmplsStatus) {
        put(CMPLS_STATUS, cmplsStatus);
    }

    public long getDeptId() {
        Double lTmp = (Double)get(DEPT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setDeptId(long deptId) {
        put(DEPT_ID, new Double(deptId));
    }

    public String getCreatedUser() {
        return (String)get(CREATED_USER);
    }

    public void setCreatedUser(String createdUser) {
        put(CREATED_USER, createdUser);
    }

    public long getCmplsId() {
        Double lTmp = (Double)get(CMPLS_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCmplsId(long cmplsId) {
        put(CMPLS_ID, new Double(cmplsId));
    }

    public long getCmpt2Id() {
        Double lTmp = (Double)get(CMPT2_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCmpt2Id(long cmpt2Id) {
        put(CMPT2_ID, new Double(cmpt2Id));
    }

    public String getCmplsSolution() {
        return (String)get(CMPLS_SOLUTION);
    }

    public void setCmplsSolution(String cmplsSolution) {
        put(CMPLS_SOLUTION, cmplsSolution);
    }

    public void setLinkAclaracion(HashMap linkAclaracion) {
        linkAclaracion = new HashMap();
        linkAclaracion.put(CMPLS_ID, new Long(getCmplsId()));
    }

    public HashMap getLinkAclaracion() {
        return linkAclaracion;
    }
    
   
    
    public long getTchnId() { 
        Double lTmp = (Double)get(TCHN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTchnId(long tchnId) {
        put(TCHN_ID, new Double(tchnId));
    }
    
}

