package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatEstudioSocioEconVO extends CatEstudioSocioEconDO {

    private static final String CLNID = "CLN_ID";
    private static final String NOMBRE = "NOMBRE";
    private static final String DIRECCION = "DIRECCION";
    private static final String HT_DESCRIPTION = "HT_DESCRIPTION";
    private static final String OWN_DESCRIPTION = "OWN_DESCRIPTION";

    private static final String[] fields = 
    { CLNID, NOMBRE, DIRECCION, HT_DESCRIPTION, OWN_DESCRIPTION };

    public CatEstudioSocioEconVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatEstudioSocioEconVO());
    }

    public long getClnId() {
        Double dTmp = (Double)get(CLNID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setClnId(long ClnId) {
        put(CLNID, new Long(ClnId));
    }

    public void setNombre(String clnName) {
        put(NOMBRE, clnName);
    }

    public String getNombre() {
        return (String)get(NOMBRE);
    }

    public void setDireccion(String clnDirFis) {
        put(DIRECCION, clnDirFis);
    }

    public String getDireccion() {
        return (String)get(DIRECCION);
    }

    public void setHtDescription(String value) {
        put(HT_DESCRIPTION, value);
    }

    public String getHtDescription() {
        return (String)get(HT_DESCRIPTION);
    }

    public void setOwnDescription(String clnDirFis) {
        put(OWN_DESCRIPTION, clnDirFis);
    }

    public String getOwnDescription() {
        return (String)get(OWN_DESCRIPTION);
    }

    public String getCreatedDateTimeString() {
        Date d = getCreatedDatetime();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

    public String getCaptureDateString() {
        Date d = getCaptureDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }

}
