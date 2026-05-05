package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class FeasibilitiesHeaderVO extends FeasibilitiesHeaderDO {
    private static final String NBHD_NAME = "NBHD_NAME";
    private static final String BLD_DESCRIPTION = "BLD_DESCRIPTION";


    private static final String[] fields = { NBHD_NAME, BLD_DESCRIPTION };

    public FeasibilitiesHeaderVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new FeasibilitiesHeaderVO());
    }

    public void setNeighborhoodName(String neighborhoodName) {
        put(NBHD_NAME, neighborhoodName);
    }

    public String getNeighborhoodName() {
        return (String)get(NBHD_NAME);
    }

    public void setBldDescription(String bldDescription) {
        put(BLD_DESCRIPTION, bldDescription);
    }

    public String getBldDescription() {
        return (String)get(BLD_DESCRIPTION);
    }

}
