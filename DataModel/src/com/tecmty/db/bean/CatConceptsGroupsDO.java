package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class CatConceptsGroupsDO extends DataObject {
    private static final String CLASS_NAME = 
        "com.tecmty.bean.CatConceptsGroupsDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "CAT_CONCEPTS_GROUPS";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    private static final String CONG_ID = "CONG_ID";
    private static final String CONG_PRIORITY = "CONG_PRIORITY";
    private static final String CONG_DESCRIPTION = "CONG_DESCRIPTION";
    private static final String CONG_SYSTEM = "CONG_SYSTEM";
    private static final String CONG_MODULE = "CONG_MODULE";
    private static final String CONG_PRESENTATION_ORDER = 
        "CONG_PRESENTATION_ORDER";
    private static final String CONG_PRESENTATION_IDENTIFIER = 
        "CONG_PRESENTATION_IDENTIFIER";

    private static final String[] fields = 
    { CONG_ID, CONG_PRIORITY, CONG_DESCRIPTION, CONG_SYSTEM, CONG_MODULE, 
      CONG_PRESENTATION_ORDER, CONG_PRESENTATION_IDENTIFIER };

    private HashMap pk;

    public CatConceptsGroupsDO() {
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
        setCongId(Long.parseLong((String)pk.get(CONG_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CONG_ID, new Long(getCongId()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatConceptsGroupsDO());
    }


    public long getCongId() {
        Double lTmp = (Double)get(CONG_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }


    public long getCongPriority() {
        Double lTmp = (Double)get(CONG_PRIORITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCongDescription() {
        return (String)get(CONG_DESCRIPTION);
    }

    public void setCongId(long congId) {
        put(CONG_ID, new Double(congId));
    }

    public void setCongPriority(long congPriority) {
        put(CONG_PRIORITY, new Double(congPriority));
    }

    public void setCongDescription(String congDescription) {
        put(CONG_DESCRIPTION, congDescription);
    }

    public long getCongSystem() {
        Double lTmp = (Double)get(CONG_SYSTEM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCongSystem(long congSystem) {
        put(CONG_SYSTEM, new Double(congSystem));
    }

    public long getCongModule() {
        Double lTmp = (Double)get(CONG_MODULE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCongModule(long congModule) {
        put(CONG_MODULE, new Double(congModule));
    }

    public double getCongPresentationOrder() {
        Double lTmp = (Double)get(CONG_PRESENTATION_ORDER);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setCongPresentationOrder(double congPresentationOrder) {
        put(CONG_PRESENTATION_ORDER, new Double(congPresentationOrder));
    }

    public long getCongPresentationIdentifier() {
        Double lTmp = (Double)get(CONG_PRESENTATION_IDENTIFIER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCongPresentationIdentifier(long congPresentationIdentifier) {
        put(CONG_PRESENTATION_IDENTIFIER, 
            new Double(congPresentationIdentifier));
    }

    public String getCongSystemName() {
        double lTmp = getCongSystem();
        if (lTmp == 1)
            return "EMPRESA";
        else
            return "DESCONOCIDO";
    }

    public String getCongModuleName() {
        double lTmp = getCongModule();
        if (lTmp == 1)
            return "SI";
        else
            return "NO";
    }

    public String getCongPresentationIdentifierName() {
        double lTmp = getCongPresentationIdentifier();
        if (lTmp == 0)
            return "NINGUNO";
        if (lTmp == 1)
            return "CONSUMO";
        if (lTmp == 2)
            return "SERVICIOS";
        if (lTmp == 3)
            return "RECARGOS";
        else
            return "DESCONOCIDO";
    }
}
