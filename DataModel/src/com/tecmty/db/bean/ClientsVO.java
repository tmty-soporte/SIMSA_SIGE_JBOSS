package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class ClientsVO extends ClientsDO {
    private static final String CCLDESCRIPTION = "CCL_DESCRIPTION";
    private static final String TCLDESCRIPTION = "TCL_DESCRIPTION";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String NOMBRE = "NOMBRE"; 
    
    


    private static final String[] fields = 
    { CCLDESCRIPTION, TCLDESCRIPTION, RZN_NAME,NOMBRE };

    public ClientsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ClientsVO());
    }

    public void setCclDescription(String cclDescription) {
        put(CCLDESCRIPTION, cclDescription);
    }

    public String getCclDescription() {
        return (String)get(CCLDESCRIPTION);
    }

    public void setTclDescription(String tclDescription) {
        put(TCLDESCRIPTION, tclDescription);
    }

    public String getTclDescription() {
        return (String)get(TCLDESCRIPTION);
    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getRznName() {
        return (String)get(RZN_NAME);
    }
    
    public void setNombre(String nombrec) {
        put(NOMBRE, nombrec);
    }

    public String getNombre() {
        return (String)get(NOMBRE);
    }
   

}
