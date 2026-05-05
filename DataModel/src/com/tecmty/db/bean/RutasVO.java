package com.tecmty.db.bean;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class RutasVO extends RutasDO {

    private static final String SEC_ID = "SEC_ID";
    private static final String USER_ID = "USER_ID";
    private static final String NO_CUENTAS = "NO_CUENTAS";
    private static final String RANGO = "RANGO";
    private static final String LECTURISTA = "LECTURISTA";
    private static final String FALTAN = "FALTAN";
    private static final String LOCALIZATION = "LOCALIZATION";
    private static final String ACC_ID_1 = "ACC_ID_1";
    private static final String ACC_STATUS = "ACC_STATUS";
    private static final String ACC_ID_NEXT_ROUTE_1 = "ACC_ID_NEXT_ROUTE_1";
    private static final String CALLE = "CALLE";
    private static final String MET_ID = "MET_ID";

    private static final String[] fields = 
    { SEC_ID, USER_ID, NO_CUENTAS, RANGO, LECTURISTA, FALTAN, LOCALIZATION, 
      ACC_ID_1, ACC_STATUS, ACC_ID_NEXT_ROUTE_1, CALLE, MET_ID };

    public RutasVO() {

    }

    protected HashMap pk;
    protected HashMap pkRanges;


    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    protected void setPk(HashMap pk) {
        setRouteId(Long.parseLong((String)pk.get("ROUTE_ID")));
        setSubRouteId(Long.parseLong((String)pk.get("SUBROUTE_ID")));
        setSubId(Long.parseLong((String)pk.get("SUB_ID")));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put("ROUTE_ID", new Long(getRouteId()));
        pk.put("SUBROUTE_ID", new Long(getSubRouteId()));
        pk.put("SUB_ID", new Long(getSubId()));
    }

    protected void setPkRanges(HashMap pkRanges) {
        setSubId(Long.parseLong((String)pkRanges.get("SUB_ID")));
        setRouteId(Long.parseLong((String)pkRanges.get("ROUTE_ID")));
        setSubRouteId(Long.parseLong((String)pkRanges.get("SUBROUTE_ID")));


        setPkRanges();
    }

    protected void setPkRanges() {
        pkRanges = new HashMap();
        pkRanges.put("SUB_ID", new Long(getSubId()));
        pkRanges.put("ROUTE_ID", new Long(getRouteId()));
        pkRanges.put("SUBROUTE_ID", new Long(getSubRouteId()));
    }

    public HashMap getPkRanges() {
        return pkRanges;
    }

    public HashMap getPk() {
        return pk;
    }

    protected static RutasVO buildFromDO(HashMap htOrg, RutasVO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        doTgt.setPk();
        return doTgt;
    }

    public static RutasVO buildFromVO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new RutasVO());
    }

    public long getSector() {
        Double dTmp = (Double)get(SEC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSector(long sector) {
        put(SEC_ID, new Double(sector));
    }


    public String getUserId() {
        return (String)get(USER_ID);
    }

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public long getNumCuentas() {
        Double dTmp = (Double)get(NO_CUENTAS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setNumCuentas(long numCuentas) {
        put(NO_CUENTAS, new Double(numCuentas));
    }


    public String getRango() {
        return (String)get(RANGO);
    }

    public void setRango(String rango) {
        put(RANGO, rango);
    }

    public String getLecturista() {
        return (String)get(LECTURISTA);
    }

    public void setLecturista(String lecturista) {
        put(LECTURISTA, lecturista);
    }

    public long getFaltanCuentas() {
        Double dTmp = (Double)get(FALTAN);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setFaltanCuentas(String faltanCuentas) {
        put(FALTAN, new Double(faltanCuentas));
    }

    public String getLocalization() {
        return (String)get(LOCALIZATION);
    }

    public void setLocalization(String localization) {
        put(LOCALIZATION, localization);
    }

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

    public long getAccId1() {
        Double lTmp = (Double)get(ACC_ID_1);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccId1(long accId1) {
        put(ACC_ID_1, new Double(accId1));
    }

    public long getAccIdNextRoute1() {
        Double lTmp = (Double)get(ACC_ID_NEXT_ROUTE_1);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccIdNextRoute1(long accIdNextRoute1) {
        put(ACC_ID_NEXT_ROUTE_1, new Double(accIdNextRoute1));
    }
    
    public String getCalle() {
        return (String)get(CALLE);
    }

    public void setCalle(String calle) {
        put(CALLE, calle);
    }
    
    public String getAccStatus() {
        return (String) get(ACC_STATUS);
    }
    
    public void setAccStatus(String accStatus) {
        put(ACC_STATUS, accStatus);
    }
    
    public String getMetId() {
        return (String)get(MET_ID);
    }

    public void setMetId(String medidor) {
        put(MET_ID, medidor);
    }
}
