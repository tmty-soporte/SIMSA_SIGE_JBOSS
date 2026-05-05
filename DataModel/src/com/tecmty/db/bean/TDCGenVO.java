package com.tecmty.db.bean;

import com.tecmty.Constants;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;


public class TDCGenVO {
    private static final String CUENTA = "CUENTA";
    private static final String SUBSISTEMA = "SUBSISTEMA";
    private static final String SECTOR = "SECTOR";
    private static final String PERIODO_ACTUAL = "PERIODO_ACTUAL";
    private static final String FECHA_LIMITE = "FECHA_LIMITE";
    private static final String FECHA_ENVIO = "FECHA_ENVIO";
    private static final String CONSUMO = "CONSUMO";
    private static final String TOPE = "TOPE";
    private static final String ANM_ID = "ANM_ID";
    private static final String ANOMALIA = "ANOMALIA";
    private static final String SUBTOTAL = "SUBTOTAL";
    private static final String TAXES = "TAXES";
    private static final String IMPORTE = "IMPORTE";
    private static final String BANK_ID = "BANK_ID";
    private static final String BAT_ID = "BAT_ID";
    private static final String BD_REFERENCE_NUM = "BD_REFERENCE_NUM";
    private static final String BD_BANK_ACCOUNT = "BD_BANK_ACCOUNT";
    private static final String BD_BANK_ACC_OWNER = "BD_BANK_ACC_OWNER";
    private static final String NOMBRE_CLIENTE = "NOMBRE_CLIENTE";
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String BANK_DESCRIPTION = "BANK_DESCRIPTION"; 
    private static final String CC_REFERENCE_NUM = "CC_REFERENCE_NUM";
    private static final String CC_BANK_ACCOUNT = "CC_BANK_ACCOUNT";
    private static final String CC_BANK_ACC_OWNER = "CC_BANK_ACC_OWNER";
    private static final String NUM_REFERENCIA = "NUM_REFERENCIA";
    private static final String LOT_LOT = "LOT_LOT";
    private static final String LOT_BLOCK = "LOT_BLOCK";
    private static final String BANK_ID_SERVICE = "BANK_ID_SERVICE";


    private String incidenciadomiciliar;

    private static final String[] fields = 
    { CUENTA, SUBSISTEMA, SECTOR, PERIODO_ACTUAL, FECHA_LIMITE, FECHA_ENVIO, 
      CONSUMO, TOPE, ANM_ID, ANOMALIA, SUBTOTAL, TAXES, IMPORTE, BANK_ID, 
      BAT_ID, BD_REFERENCE_NUM, BD_BANK_ACCOUNT, BD_BANK_ACC_OWNER, 
      NOMBRE_CLIENTE,SUB_NAME,SEC_NAME,BANK_DESCRIPTION ,
      CC_REFERENCE_NUM, CC_BANK_ACCOUNT, CC_BANK_ACC_OWNER, NUM_REFERENCIA,
      LOT_LOT, LOT_BLOCK,BANK_ID_SERVICE
    };

    private HashMap tabla;
    private HashMap pk;

    public TDCGenVO() {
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

    public List getFields() {
        return new ArrayList(Arrays.asList(fields));
    }

    protected void setPk(HashMap pk) {
        setCuenta(Long.parseLong((String)pk.get(CUENTA)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(CUENTA, new Long(getCuenta()));
    }

    public HashMap getPk() {
        return pk;
    }

    public static TDCGenVO buildFromDO(HashMap htOrg) {
        TDCGenVO doTgt = new TDCGenVO();
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        doTgt.setPk();
        return doTgt;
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

    public long getCuenta() {
        Double dTmp = (Double)get(CUENTA);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCuenta(long val) {
        put(CUENTA, new Double(val));
    }

    public long getSubsistema() {
        Double dTmp = (Double)get(SUBSISTEMA);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSubsistema(long val) {
        put(SUBSISTEMA, new Double(val));
    }

    public long getSector() {
        Double dTmp = (Double)get(SECTOR);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSector(long val) {
        put(SECTOR, new Double(val));
    }

    public String getPeriodoActual() {
        return (String)get(PERIODO_ACTUAL);
    }

    public void setPeriodoActual(String val) {
        put(PERIODO_ACTUAL, val);
    }

    public Date getFechaLimite() {
        Date lTmp = (Date)get(FECHA_LIMITE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setFechaLimite(Date date) {
        put(FECHA_LIMITE, date);
    }

    public Date getFechaEnvio() {
        Date lTmp = (Date)get(FECHA_ENVIO);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getFechaEnvioString() {
        Date lTmp = (Date)get(FECHA_ENVIO);
        if (lTmp != null){
            return Constants.HSBC_DATE_FORMAT.format(lTmp);
        }
        return null;
    }

    public void setFechaEnvio(Date date) {
        put(FECHA_ENVIO, date);
    }

    public double getConsumo() {
        Double dTmp = (Double)get(CONSUMO);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setConsumo(double val) {
        put(CONSUMO, new Double(val));
    }

    public long getTope() {
        Double dTmp = (Double)get(TOPE);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setTope(long val) {
        put(TOPE, new Double(val));
    }

    public long getAmnId() {
        Double dTmp = (Double)get(ANM_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAmnId(long val) {
        put(ANM_ID, new Double(val));
    }

    public String getAnomalia() {
        return (String)get(ANOMALIA);
    }

    public void setAnomalia(String val) {
        put(ANOMALIA, val);
    }

    public double getSubtotal() {
        Double dTmp = (Double)get(SUBTOTAL);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setSubtotal(double val) {
        put(SUBTOTAL, new Double(val));
    }

    public double getTaxes() {
        Double dTmp = (Double)get(TAXES);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTaxes(double val) {
        put(TAXES, new Double(val));
    }

    public double getImporte() {
        Double dTmp = (Double)get(IMPORTE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setImporte(double val) {
        put(IMPORTE, new Double(val));
    }

    public void setIncidenciadomiciliar(String incidenciadomiciliar) {
        this.incidenciadomiciliar = incidenciadomiciliar;
    }

    public String getIncidenciadomiciliar() {
        return incidenciadomiciliar;
    }

    public void setBankId(long bankId) {
        put(BANK_ID, new Double(bankId));
    }

    public long getBankId() {
        Double lTmp = (Double)get(BANK_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBatId(long batId) {
        put(BAT_ID, new Double(batId));
    }

    public long getBatId() {
        Double lTmp = (Double)get(BAT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setBdReferenceNum(String bdReferenceNum) {
        put(BD_REFERENCE_NUM, bdReferenceNum);
    }

    public String getBdReferenceNum() {
        return (String)get(BD_REFERENCE_NUM);
    }

    public void setBdBankAccount(String bdBankAccount) {
        put(BD_BANK_ACCOUNT, bdBankAccount);
    }

    public String getBdBankAccount() {
        return (String)get(BD_BANK_ACCOUNT);
    }

    public void setBdBankAccOwner(String bdBankAccOwner) {
        put(BD_BANK_ACCOUNT, bdBankAccOwner);
    }

    public String getBdBankAccOwner() {
        return (String)get(BD_BANK_ACC_OWNER);
    }

    public void setNombreCliente(String val) {
        put(NOMBRE_CLIENTE, val);
    }

    public String getNombreCliente() {
        return (String)get(NOMBRE_CLIENTE);
    }
    
    public void setSubName(String subName) {
        put(SUB_NAME, subName);
    }

    public String getSubName() {
        return (String)get(SUB_NAME);
    }
    
    public void setSecName(String secName) {
        put(SEC_NAME, secName);
    }

    public String getSecName() {
        return (String)get(SEC_NAME);
    }
    
    public String getBankDescription() {
        return (String)get(BANK_DESCRIPTION);
    }

    public void setBankDescription(String bankdes) {
        put(BANK_DESCRIPTION,bankdes);
    }

    public void setCcReferenceNum(String ccReferenceNum) {
        put(CC_REFERENCE_NUM, ccReferenceNum);
    }

    public String getCcReferenceNum() {
        return (String)get(CC_REFERENCE_NUM);
    }

    public void setCcBankAccount(String ccBankAccount) {
        put(CC_BANK_ACCOUNT, ccBankAccount);
    }

    public String getCcBankAccount() {
        return (String)get(CC_BANK_ACCOUNT);
    }

    public void setCcBankAccOwner(String ccBankAccOwner) {
        put(CC_BANK_ACCOUNT, ccBankAccOwner);
    }

    public String getCcBankAccOwner() {
        return (String)get(CC_BANK_ACC_OWNER);
    }
    
    public void setNumReferencia(String numReferencia) {
        put(NUM_REFERENCIA, numReferencia);
    }

    public String getNumReferencia() {
        return (String)get(NUM_REFERENCIA);
    }
    
    public void setLotLot(String lotlot) {
        put(LOT_LOT, lotlot);
    }

    public String getLotLot() {
        return (String)get(LOT_LOT);
    }
    
    public void setLotBlock(String lotblock) {
        put(LOT_BLOCK, lotblock);
    }

    public String getLotBlock() {
        return (String)get(LOT_BLOCK);
    }
    public void setBankIdService(long BankIdService) {
        put(BANK_ID_SERVICE, new Double(BankIdService));
    }

    public long getBankIdService() {
        Double lTmp = (Double)get(BANK_ID_SERVICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

}
