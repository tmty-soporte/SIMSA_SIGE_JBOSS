package com.tecmty.db;

import java.sql.Timestamp;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;


public abstract class DataObject {
    private HashMap tabla;
    public static final Object NULL = new Object();
    public static final String NULL_STR = "_NULL_";
    public static final byte NULL_INT = -1;
    public static final double NULL_DBL = Double.NaN;
    public static final Date NULL_DATE = new Timestamp(0);
    public DataObject() {
        tabla = new HashMap();
    }

    public Object put(Object key, Object value) {
        return tabla.put(key, value);
    }

    public Object get(Object key) {
        return tabla.get(key);
    }

    public Set keys() {
        return tabla.keySet();
    }

    public Set elements() {
        return tabla.entrySet();
    }

    public int size() {
        return tabla.size();
    }

    public abstract String getClassName();

    public abstract String getDOSchema();

    public abstract String getDOTable();

    public abstract String getDOScTab();

    public abstract List getFields();

    public abstract HashMap getPk();

    protected abstract void setPk();

    protected abstract void setPk(HashMap pk);

    public void buildPk(String sKeys) {
        HashMap pk = new HashMap();
        // la cadena tiene la siguiente estructura: {llave1=valor1, llave2=valor2, llave3=valor3}
        if (sKeys != null && sKeys.length() > 2) {
            // primero le quitamos las llaves
            String sTmp = sKeys.substring(1, sKeys.length() - 1);
            // luego lo dividimos en un arreglo del tipo [llave1=valor1] [llave2=valor2] [llave3=valor3]
            String[] aTmp = sTmp.split(", ");
            for (int i = 0; i < aTmp.length; i++) {
                // para cada llave=valor lo dividimos en llave y valor y los ponemos en el hashmap
                String[] aTmp1 = aTmp[i].split("=");
                pk.put(aTmp1[0], aTmp1[1]);
            }
        }
        setPk(pk);
    }


    public void buildPk() {
        setPk();
    }

    protected static DataObject buildFromDO(HashMap htOrg, DataObject doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        doTgt.setPk();
        return doTgt;
    }

    public static DataObject buildFromDO(DataObject doOrg, DataObject doTgt) {
        return buildFromDO(doOrg.tabla, doTgt);
    }

    public boolean equals(Object obj) {
        if (obj == null)
            throw new NullPointerException("No se puede hacer la comparacion con referencias nulas");
        if (!(obj instanceof DataObject))
            throw new ClassCastException("No se puede hacer la comparacion con referencias a objetos fuera del arbol de herencia");
        DataObject doTmp = (DataObject)obj;
        return getPk().equals(doTmp.getPk());
    }
}
