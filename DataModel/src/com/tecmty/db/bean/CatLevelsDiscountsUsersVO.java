package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatLevelsDiscountsUsersVO extends CatLevelsDiscountsUsersDO {
 
    private static final String NAME = "NAME";
    private static final String LASTNAME1 = "LASTNAME1";
    private static final String LASTNAME2 = "LASTNAME2";
    private static final String LDISC_DESCRIPTION = "LDISC_DESCRIPTION";
    private static final String USUARIO = "USUARIO";
    private static final String[] fields = 
    {  NAME, LASTNAME1, LASTNAME2, LDISC_DESCRIPTION, USUARIO };

    public CatLevelsDiscountsUsersVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatLevelsDiscountsUsersVO());
    }

 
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
   
   public void  setLdiscDescription(String ldiscDescription){
       put(LDISC_DESCRIPTION, ldiscDescription);
   }
   
   public String getLdiscDescription(){
       return (String)get(LDISC_DESCRIPTION);
   }
   
    public void  setUsuario(String usuario){
        put(USUARIO, usuario);
    }
    
    public String getUsuario(){
        return (String)get(USUARIO);
    }
}
