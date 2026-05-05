package com.tecmty.db.bean;
import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class catCircuitDO extends DataObject {

    private static final String CLASS_NAME = "com.tecmty.bean.catCircuitDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CIRCUIT";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
        
    private static final String CIRCUIT_ID = "CIRCUIT_ID";
    private static final String CIRCUIT_EQUIV = "CIRCUIT_EQUIV";
    private static final String CIRCUIT_DESCRIPTION = "CIRCUIT_DESCRIPTION";
    private static final String CIRCUIT_LOCATION = "CIRCUIT_LOCATION";
    private static final String CIRCUIT_STATUS = "CIRCUIT_STATUS";
    
    private static final String[] fields = 
    { CIRCUIT_ID, CIRCUIT_EQUIV, CIRCUIT_DESCRIPTION, CIRCUIT_LOCATION, CIRCUIT_STATUS };

    private HashMap pk;

    public catCircuitDO() {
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
        setCircuitId(Long.parseLong((String)pk.get(CIRCUIT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CIRCUIT_ID, new Long(getCircuitId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new catCircuitDO());
    }

    public long getCircuitId() {
        Double lTmp = (Double)get(CIRCUIT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCircuitId(long circuitId) {
        put(CIRCUIT_ID, new Double(circuitId));
    }

    public String getCircuitEquiv() {
        return (String)get(CIRCUIT_EQUIV);
    }
    public void setCircuitEquiv(String circuitEquiv) {
        put(CIRCUIT_EQUIV, circuitEquiv);
    }


    public String getCircuitDescription() {
        return (String)get(CIRCUIT_DESCRIPTION);
    }


    public void setCircuitDescription(String circuitDescription) {
        put(CIRCUIT_DESCRIPTION, circuitDescription);
    }
    
    public String getCircuitLocation() {
        return (String)get(CIRCUIT_LOCATION);
    }


    public void setCircuitLocation(String circuitLocation) {
        put(CIRCUIT_LOCATION, circuitLocation);
    }
    
    public String getCircuitStatus() {
        return (String)get(CIRCUIT_STATUS);
    }


    public void setCircuitStatus(String circuitStatus) {
        put(CIRCUIT_STATUS, circuitStatus);
    }
     
    
}
