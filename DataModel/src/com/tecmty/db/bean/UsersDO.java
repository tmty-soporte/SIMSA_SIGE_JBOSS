package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class UsersDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.bean.UsersDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_USERS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String EMPLOYEE_ID = "EMPLOYEE_ID";
    private static final String USER_ID = "USER_ID";
    private static final String LASTNAME1 = "LASTNAME1";
    private static final String LASTNAME2 = "LASTNAME2";
    private static final String NAME = "NAME";
    private static final String DEPT_ID = "DEPT_ID";
    private static final String STATUS = "STATUS";
    private static final String EMAIL = "EMAIL";
    private static final String APP_STATUS = "APP_STATUS";
    private static final String PASSWORD = "PASSWORD";
    private static final String JOBTITLE_ID = "JOBTITLE_ID";
    private static final String PAYMENT_FREQ_ID = "PAYMENT_FREQ_ID";

    private static final String[] fields = 
    { EMPLOYEE_ID, USER_ID, LASTNAME1, LASTNAME2, NAME, DEPT_ID, STATUS, EMAIL, 
      APP_STATUS, PASSWORD, JOBTITLE_ID,PAYMENT_FREQ_ID };

    private HashMap pk;

    public UsersDO() {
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
        setEmployeeId(Long.parseLong((String)pk.get(EMPLOYEE_ID)));
        setUserId(((String)pk.get(USER_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(EMPLOYEE_ID, new Long(getEmployeeId()));
        pk.put(USER_ID, getUserId());
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new UsersDO());
    }


    public void setEmployeeId(long employeeId) {
        put(EMPLOYEE_ID, new Double(employeeId));
    }


    public long getEmployeeId() {
        Double lRet = (Double)get(EMPLOYEE_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }


    public void setUserId(String userId) {
        put(USER_ID, userId);
    }


    public String getUserId() {
        return (String)get(USER_ID);
    }


    public void setLastName1(String lastName1) {
        put(LASTNAME1, lastName1);
    }


    public String getLastName1() {
        return (String)get(LASTNAME1);
    }


    public void setLastName2(String lastName2) {
        put(LASTNAME2, lastName2);
    }


    public String getLastName2() {
        return (String)get(LASTNAME2);
    }


    public void setName(String name) {
        put(NAME, name);
    }


    public String getName() {
        return (String)get(NAME);
    }


    public void setDeptId(long deptId) {
        put(DEPT_ID, new Double(deptId));
    }


    public long getDeptId() {
        Double lRet = (Double)get(DEPT_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }


    public void setStatus(String status) {
        put(STATUS, status);
    }


    public String getStatus() {
        return (String)get(STATUS);
    }

    public void setEmail(String email) {
        put(EMAIL, email);
    }

    public String getEmail() {
        return (String)get(EMAIL);
    }


    public void setAppStatus(String appStatus) {
        put(APP_STATUS, appStatus);
    }

    public String getAppStatus() {
        return (String)get(APP_STATUS);
    }

    public void setPassword(String password) {
        put(PASSWORD, password);
    }

    public String getPassword() {
        return (String)get(PASSWORD);
    }

    public void setJobTitleId(long jobTitleId) {
        put(JOBTITLE_ID, new Double(jobTitleId));
    }

    public long getJobTitleId() {
        Double lRet = (Double)get(JOBTITLE_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }
    
    public void setPaymentFreqId(long paymentFreqId) {
        put(PAYMENT_FREQ_ID, new Double(paymentFreqId));
    }

    public long getPaymentFreqId() {
        Double lRet = (Double)get(PAYMENT_FREQ_ID);
        if (lRet != null)
            return lRet.longValue();
        return -1;
    }
}
