package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class DescuentosxConceptosVO extends DescuentosxConceptosDO {
    private static final String DISC_DESCRIPTION = "DISC_DESCRIPTION";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";

    private static final String[] fields = 
    { DISC_DESCRIPTION, CON_DESCRIPTION };

    public DescuentosxConceptosVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new DescuentosxConceptosVO());
    }

    public void setDiscDescription(String discDescription) {
        put(DISC_DESCRIPTION, discDescription);
    }

    public String getDiscDescription() {
        return (String)get(DISC_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

}
