package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class AccxConceptsVO extends AccxConceptsDO {
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String[] fields = { CON_DESCRIPTION };

    public AccxConceptsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new AccxConceptsVO());
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDateTime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
}
