package com.tecmty.mariadb.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class LectureDO extends DataObject  {
    private static final String CLASS_NAME = "com.tecmty.mariadb.bean.LectureDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "LECTURA";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
        
    private static final String CUENTA_ID = "CUENTA_ID";
    private static final String CLAVE_INFORMATIVA_ID = "CLAVE_INFORMATIVA_ID";
    private static final String ANOMALIA_ID = "ANOMALIA_ID";
    private static final String MBR_ID = "MBR_ID";
    private static final String LEC_ORDER= "LEC_ORDER";
    private static final String COMENTARIOS = "COMENTARIOS";
    private static final String CONSUMO_ALTO = "CONSUMO_ALTO";
    private static final String CONSUMO_BAJO = "CONSUMO_BAJO";
    private static final String CONSUMO_PROMEDIO = "CONSUMO_PROMEDIO";
    private static final String CORTE = "CORTE";
    private static final String GPS_LATITUD = "GPS_LATITUD";
    private static final String GPS_LONGITUD = "GPS_LONGITUD";
    private static final String LECTURA = "LECTURA";
    private static final String LECTURISTA_ID = 
        "LECTURISTA_ID";
    private static final String MODIFIED_STATUS =
                                "MODIFIED_STATUS";
    private static final String PERIODO = "PERIODO";
    //private static final String PRESION = "PRESION";
    private static final String RECONEXION = "RECONEXION";
    private static final String TIPO_CONTRATO = "TIPO_CONTRATO";
    private static final String WO = "WO";
    private static final String LECTURA_ANTERIOR = "LECTURA_ANTERIOR";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String SUBR_ID = "SUBROUTE_ID";
    private static final String FH_LECTURA = "FH_LECTURA";


    private static final String[] fields = 
    { CUENTA_ID, PERIODO, ANOMALIA_ID, CONSUMO_ALTO, CONSUMO_BAJO,
      CONSUMO_PROMEDIO, LECTURA, GPS_LATITUD, GPS_LONGITUD, CORTE,
      LECTURISTA_ID, RECONEXION, MODIFIED_STATUS,
      TIPO_CONTRATO, COMENTARIOS, SEC_ID, SUBR_ID, FH_LECTURA, LECTURA_ANTERIOR,
      WO, SUB_ID, LEC_ORDER, MBR_ID };

    private HashMap pk;
    
    public LectureDO() {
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
        setCuentaId(Long.parseLong((String)pk.get(CUENTA_ID)));
        setPeriodo(String.valueOf(pk.get(PERIODO)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CUENTA_ID, new Long(getCuentaId()));
        pk.put(PERIODO, new String(getPeriodo()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new LectureDO());
    }
    
    public String getCorte() {
        return (String)get(CORTE);
    }

    public void setCorte(String corte) {
        put(CORTE, corte);
    }

    public long getCuentaId() {
        Double dTmp = (Double)get(CUENTA_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCuentaId(long cuentaId) {
        put(CUENTA_ID, new Double(cuentaId));
    }
    
    public long getClaveInfoId() {
        Double dTmp = (Double)get(CLAVE_INFORMATIVA_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setClaveInfoId(long claveId) {
        put(CLAVE_INFORMATIVA_ID, new Double(claveId));
    }

    public String getTipoContrato() {
        return (String)get(TIPO_CONTRATO);
    }

    public void setTipoContrato(String tipoContrato) {
        put(TIPO_CONTRATO, tipoContrato);
    }

    public double getGPSLatitud() {
        Double dTmp = (Double)get(GPS_LATITUD);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setGPSLatitud(double GPSLatitud) {
        put(GPS_LATITUD, new Double(GPSLatitud));
    }

    public double getGPSLongitud() {
        Double lTmp = (Double)get(GPS_LONGITUD);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setGPSLongitud(double GPSLongitud) {
        put(GPS_LONGITUD, new Double(GPSLongitud));
    }

    public long getAnomalia() {
        Double lTmp = (Double)get(ANOMALIA_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAnomalia(long anomalia) {
        put(ANOMALIA_ID, new Double(anomalia));
    }
    
    public long getMbrId() {
        Double lTmp = (Double)get(MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMbrId(long mbrId) {
        put(MBR_ID, new Double(mbrId));
    }

    public double getConsumoAlto() {
        Double lTmp = (Double)get(CONSUMO_ALTO);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setConsumoAlto(String consumoAlto) {
        put(CONSUMO_ALTO, consumoAlto);
    }

    public double getConsumoBajo() {
        Double lTmp = (Double)get(CONSUMO_BAJO);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setConsumoBajo(String consumoBajo) {
        put(CONSUMO_BAJO, consumoBajo);
    }

    public String getPeriodo() {
        return (String)get(PERIODO);
    }

    public void setPeriodo(String periodo) {
        put(PERIODO, periodo);
    }

    public double getConsumoPromedio() {
        Double lTmp = (Double)get(CONSUMO_PROMEDIO);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;

    }

    public void setConsumoPromedio(String consumoPromedio) {
        put(CONSUMO_PROMEDIO, consumoPromedio);
    }

    public String getComentarios() {
        return (String)get(COMENTARIOS);
    }

    public void setComentarios(String comentarios) {
        put(COMENTARIOS, comentarios);
    }

    public double getLectura() {
        Double lTmp = (Double)get(LECTURA);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLectura(double lectura) {
        put(LECTURA, new Double(lectura));
    }

    public double getLecuristaId() {
        Double lTmp = (Double)get(LECTURISTA_ID);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLecuristaId(double lecuristaId) {
        put(LECTURISTA_ID, new Double(lecuristaId));
    }

    /*public long getPresion() {
        Double lTmp = (Double)get(PRESION);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPresion(long presion) {
        put(PRESION, new Double(presion));
    }*/

    public String getReconexion() {
        return (String)get(RECONEXION);
    }

    public void setReconexion(String reconexion) {
        put(RECONEXION, reconexion);
    }

    public void setModifiedStatus(String measureStatus) {
        put(MODIFIED_STATUS, measureStatus);
    }

    public String getModifiedStatus() {
        return (String)get(MODIFIED_STATUS);
    }

    public Date getFHLectura() {
        Date lTmp = (Date)get(FH_LECTURA);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setFHLectura(Date fHLectura) {
        put(FH_LECTURA, fHLectura);
    }


    public double getLecturaAnterior() {
        Double lTmp = (Double)get(LECTURA_ANTERIOR);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setLecturaAnterior(String lecturaAnterior) {
        put(LECTURA_ANTERIOR, lecturaAnterior);
    }

    public long getWO() {
        Double lTmp = (Double)get(WO);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setOrder(long order) {
        put(LEC_ORDER, new Double(order));
    }
    
    public long getOrder() {
        Double lTmp = (Double)get(LEC_ORDER);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setWO(long wO) {
        put(WO, new Double(wO));
    }

    public long getSubId() {
        Double dTmp = (Double)get(SUB_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }
    
    public long getSecId() {
        Double dTmp = (Double)get(SEC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }
    
    public long getSubrId() {
        Double dTmp = (Double)get(SUBR_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubrId(long subrId) {
        put(SUBR_ID, new Double(subrId));
    }
}
