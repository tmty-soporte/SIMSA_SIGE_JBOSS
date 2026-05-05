package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class TecnicosVO extends TecnicosDO {
  //  private static final String USER_ID = "USER_ID";
    private static final String NAME = "NAME";
    private static final String LASTNAME1 = "LASTNAME1";
    private static final String LASTNAME2 = "LASTNAME2";
    private static final String STATUS = "STATUS";
    private static final String DEPT_NAME ="DEPT_NAME";

    private static final String[] fields = 
    {  NAME, LASTNAME1, LASTNAME2, STATUS, DEPT_NAME };

    public TecnicosVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new TecnicosVO());
    }

   /* public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }*/
    public void setName(String name) {
        put(NAME, name);
    }

    public String getName() {
        return (String)get(NAME);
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
    public void setStatus(String status) {
        put(STATUS, status);
    }

    public String getStatus() {
        return (String)get(STATUS);
    }
    
    public String getDeptName() {
        return (String)get(DEPT_NAME);
    }
    public void setDeptName(String deptName) {
        put(DEPT_NAME, deptName);
    }
}
