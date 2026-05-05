package com.tecmty.db.bean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class SubSecCtasVO {
    private static final String CUENTAS_TOTALES = "CUENTAS_TOTALES";
    private static final String EN_RUTA = "EN_RUTA";
    private static final String FUERA_RUTA = "FUERA_RUTA";
    private static final String LECTURAS_REGISTRADAS = "LECTURAS_REGISTRADAS";
    private static final String LECTURAS_PENDIENTES = "LECTURAS_PENDIENTES";
    
    protected HashMap tabla;
    protected HashMap pk;
    
    public SubSecCtasVO() {
        tabla = new HashMap();
    }

    
    private static final String[] fields = {CUENTAS_TOTALES,EN_RUTA,FUERA_RUTA, LECTURAS_REGISTRADAS,LECTURAS_PENDIENTES};
    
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
    
    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected static SubSecCtasVO buildFromDO(HashMap htOrg, 
                                                    SubSecCtasVO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        return doTgt;
    }
    public static SubSecCtasVO buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new SubSecCtasVO());
    }

    public void setCtaTotales(long ctaTotales) {
        put(CUENTAS_TOTALES,new Double(ctaTotales) );
    }

    public long getCtaTotales() {
        Double lTmp = (Double)get(CUENTAS_TOTALES);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setEnRuta(long enRuta) {
        put(EN_RUTA,new Double(enRuta) );
    }

    public long getEnRuta() {
        Double lTmp = (Double)get(EN_RUTA);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setFueraR(long fRuta) {
        put(FUERA_RUTA,new Double(fRuta) );
    }

    public long getFueraR() {
        Double lTmp = (Double)get(FUERA_RUTA);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLecReg(long LecReg) {
        put(LECTURAS_REGISTRADAS,new Double(LecReg) );
    }

    public long getLecReg() {
        Double lTmp = (Double)get(LECTURAS_REGISTRADAS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public void setLecPend(long LecPend) {
        put(LECTURAS_PENDIENTES,new Double(LecPend) );
    }

    public long getLecPend() {
        Double lTmp = (Double)get(LECTURAS_PENDIENTES);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

}
