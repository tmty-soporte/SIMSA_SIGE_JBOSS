package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class UsersVO extends UsersDO {
    private static final String CDSK_ID = "CDSK_ID";
    private static final String HCDSK_ID = "HCDSK_ID";
    private static final String HCDSK_STATUS = "HCDSK_STATUS";
    private static final String HCDSK_DATE = "HCDSK_DATE";
    private static final String HCDSK_AMOUNT = "HCDSK_AMOUNT";
    private static final String USUARIO_NAME = "USUARIO_NAME";
    private static final String PAYLOC_DESCRIPTION = "PAYLOC_DESCRIPTION";
    private static final String PAYLOC_ID = "PAYLOC_ID";
    private static final String IP_ADDR = "IP_ADDR";
    private static final String JOBTITLE = "JOBTITLE";
    private static final String DEPARTMENT = "DEPARTMENT";
    private static final String EMP_TYPE = "EMP_TYPE";
    private static final String ROL_NAME = "ROL_NAME";
    private static final String ROL_ID = "ROL_ID";


    private static final String[] fields = 
    { CDSK_ID, HCDSK_STATUS, HCDSK_ID, HCDSK_DATE, HCDSK_AMOUNT, USUARIO_NAME, 
      PAYLOC_DESCRIPTION, PAYLOC_ID, IP_ADDR,JOBTITLE,DEPARTMENT,EMP_TYPE,ROL_NAME, ROL_ID };

    public UsersVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new UsersVO());
    }

    public long getCdskId() {
        Double lTmp = (Double)get(CDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCdskId(long cdskId) {
        put(CDSK_ID, new Double(cdskId));
    }

    public long getHcdskId() {
        Double lTmp = (Double)get(HCDSK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHcdskId(long hcdskId) {
        put(HCDSK_ID, new Double(hcdskId));
    }

    public double getHcdskAmount() {
        Double lTmp = (Double)get(HCDSK_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setHcdskAmount(double hcdskAmount) {
        put(HCDSK_AMOUNT, new Double(hcdskAmount));
    }

    public String getUsuarioName() {
        return (String)get(USUARIO_NAME);
    }

    public void setUsuarioName(String usuarioName) {
        put(USUARIO_NAME, usuarioName);
    }

    public String getHcdskStatus() {
        return (String)get(HCDSK_STATUS);
    }

    public void setHcdskStatus(String hcdskStatus) {
        put(HCDSK_STATUS, hcdskStatus);
    }

    public Date getHcdskDate() {
        Date lTmp = (Date)get(HCDSK_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setHcdskDate(Date hcdskDate) {
        put(HCDSK_DATE, hcdskDate);
    }

    public String getHcdskDateString() {
        Date d = getHcdskDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public void setPaylocDescription(String paylocDescription) {
        put(PAYLOC_DESCRIPTION, paylocDescription);
    }

    public String getPaylocDescription() {
        return (String)get(PAYLOC_DESCRIPTION);
    }

    public void setPaylocId(long paylocId) {
        put(PAYLOC_ID, new Double(paylocId));
    }

    public long getPaylocId() {
        Double lTmp = (Double)get(PAYLOC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setIpAddr(String ipAddr) {
        put(IP_ADDR, ipAddr);
    }

    public String getIpAddr() {
        return (String)get(IP_ADDR);
    }
    
    public void setDepartment(String department) {
        put(DEPARTMENT, department);
    }

    public String getDepartment() {
        return (String)get(DEPARTMENT);
    }
    
    public void setEmpType(String empType) {
        put(EMP_TYPE, empType);
    }

    public String getEmpType() {
        return (String)get(EMP_TYPE);
    }
    
    public void setJobTitle(String jobTitle) {
        put(JOBTITLE, jobTitle);
    }

    public String getJobTitle() {
        return (String)get(JOBTITLE);
    }
    
    public void setRolName(String rolName) {
        put(ROL_NAME, rolName);
    }

    public String getRolName() {
        return (String)get(ROL_NAME);
    }
    
    public void setRolId(long rolId) {
        put(ROL_ID, new Double(rolId));
    }

    public long getRolId() {
        Double lRet = (Double)get(ROL_ID);
        if (lRet != null)
            return lRet.longValue();
        return -1;
    }
}
