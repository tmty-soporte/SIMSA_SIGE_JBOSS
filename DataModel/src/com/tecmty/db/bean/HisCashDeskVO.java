package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class HisCashDeskVO extends HisCashDeskDO {
    private static final String USUARIO = "USUARIO";

    private static final String[] fields = { USUARIO };

    public HisCashDeskVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisCashDeskVO());
    }

    public void setUsuario(String usuario) {
        put(USUARIO, usuario);
    }

    public String getUsuario() {
        return (String)get(USUARIO);
    }

}
