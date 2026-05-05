package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisErrorDO extends DataObject {
    private static final String CLASS_NAME = "com.tecmty.db.bean.HisErrorDO";

    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_ERROR";
    private static final String DO_SCTAB = DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;
    
    private static final String HIS_ERROR_ID = "HIS_ERROR_ID";
    private static final String ERROR_NUM = "ERROR_NUM";
    private static final String ERROR_TXT = "ERROR_TXT";
    private static final String FECHA_OPERACION = "FECHA_OPERACION";
    private static final String OPERACION = "OPERACION";
    private static final String DESCRIPCION_OPERACION = "DESCRIPCION_OPERACION";


    private static final String[] fields = 
    { HIS_ERROR_ID, ERROR_NUM, ERROR_TXT, FECHA_OPERACION, OPERACION, 
      DESCRIPCION_OPERACION };

    private HashMap pk;
    private Date fechaFinal;
    
    public HisErrorDO() {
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
        setHisErrorId(Long.parseLong((String)pk.get(HIS_ERROR_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(HIS_ERROR_ID, new Long(getHisErrorId()));
    }

    /**
     * @return
     */
    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisErrorDO());
    }

    public long getHisErrorId() {
        Double lTmp = (Double)get(HIS_ERROR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setHisErrorId(long value) {
        put(HIS_ERROR_ID, new Double(value));
    }

    public long getErrorNum() {
        Double lTmp = (Double)get(ERROR_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setErrorNum(long value) {
        put(ERROR_NUM, new Double(value));
    }

    public String getErrorTxt() {
        return (String)get(ERROR_TXT);
    }

    public void setErrorTxt(String value) {
        put(ERROR_TXT, value);
    }

    public String getOperacion() {
        return (String)get(OPERACION);
    }

    public void setOperacion(String value) {
        put(OPERACION, value);
    }

    public String getDescripcionOperacion() {
        return (String)get(DESCRIPCION_OPERACION);
    }

    public void setDescripcionOperacion(String value) {
        put(DESCRIPCION_OPERACION, value);
    }

    public Date getFechaOperacion() {
        Date lTmp = (Date)get(FECHA_OPERACION);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setFechaOperacion(Date value) {
        put(FECHA_OPERACION, value);
    }

    public void setFechaFinal(Date value) {
        this.fechaFinal = value;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }
}
