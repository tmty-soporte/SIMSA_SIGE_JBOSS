package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;


public class HistoriasAutomaticasVO extends DataObject {
    private static final String ACC_ID = "ACC_ID";
    private static final String TOTAL_ENERGY = "TOTAL_ENERGY";
    private static final String LECT_LECTURE = "LECT_LECTURE";
    private static final String EMP_TYPE = "EMP_TYPE";
    private static final String EMP_TYPE_ID = "EMP_TYPE_ID";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String CON_ID = "CON_ID";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String RZN_ID = "RZN_ID";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String MET_ID = "MET_ID";
    private static final String MBR_ID = "MBR_ID";
    private static final String ACC_DIAMETER_ID = "ACC_DIAMETER_ID";
    private static final String MTYP_ID = "MTYP_ID";
    private static final String LOCALIZATION = "LOCALIZATION";
    private static final String LOT_BLOCK = "LOT_BLOCK";
    private static final String LOT_LOT = "LOT_LOT";
    private static final String LOT_FRACTION = "LOT_FRACTION";
    private static final String ACC_ID_DELIVERY_ADDRESS = 
        "ACC_ID_DELIVERY_ADDRESS";
    private static final String IND_ID = "IND_ID";
    private static final String IND_DESCRIPTION = "IND_DESCRIPTION";
    private static final String RTE_ID = "RTE_ID";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String TOTAL_DUE_AMOUNT = "TOTAL_DUE_AMOUNT";
    private static final String CAC_ID = "CAC_ID";
    private static final String CAC_DESCRIPTION = "CAC_DESCRIPTION";

    private static final String ANM_ID = "ANM_ID";
    private static final String ANM_DESCRIPTION = "ANM_DESCRIPTION";
    private static final String TITULAR = "TITULAR";

    private long cuentaFinal;
    private long mesesAdeudoFinal;
    private long coloniaFinal;
    private double consumoFinal;
    private double importeFinal;


    private static final String[] fields = 
    { ACC_ID, TOTAL_ENERGY, EMP_TYPE, EMP_TYPE_ID, CON_ID, CON_DESCRIPTION, 
      SUB_ID, SEC_ID, RZN_ID, RZN_NAME, DUE_MONTHS, MET_ID, MBR_ID, 
      ACC_DIAMETER_ID, MTYP_ID, LOCALIZATION, ACC_ID_DELIVERY_ADDRESS, IND_ID, 
      RTE_ID, IND_DESCRIPTION, RTE_DESCRIPTION, TOTAL_DUE_AMOUNT, LECT_LECTURE, 
      CAC_ID, CAC_DESCRIPTION, LOT_LOT, LOT_BLOCK, LOT_FRACTION, ANM_ID, 
      ANM_DESCRIPTION, TITULAR };


    private HashMap tabla;

    public String getDOSchema() {
        return null;
    }

    public String getDOTable() {
        return null;
    }

    public String getDOScTab() {
        return null;
    }

    public String getClassName() {
        return null;
    }

    protected void setPk(HashMap pk) {

    }

    protected void setPk() {

    }

    public HashMap getPk() {
        return null;
    }

    public HistoriasAutomaticasVO() {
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

    private static HistoriasAutomaticasVO buildFromDO(HashMap htOrg, 
                                                      HistoriasAutomaticasVO doTgt) {
        List fields = doTgt.getFields();
        for (int i = 0; i < fields.size(); i++) {
            Object oKey = fields.get(i);
            doTgt.put(oKey, htOrg.get(oKey));
        }
        return doTgt;
    }

    public static HistoriasAutomaticasVO buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HistoriasAutomaticasVO());
    }

    public long getAccId() {
        Double dTmp = (Double)get(ACC_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public String getMetId() {
        return (String)get(MET_ID);
    }

    public void setMetId(String metId) {
        put(MET_ID, metId);
    }

    public long getMbrId() {
        Double dTmp = (Double)get(MBR_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return -1;
    }

    public void setMbrId(long accId) {
        put(MBR_ID, new Double(accId));
    }

    public void setConId(long conId) {
        put(CON_ID, new Double(conId));
    }

    public long getConId() {
        Double dTmp = (Double)get(CON_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public double getTotalEnergy() {
        Double dTmp = (Double)get(TOTAL_ENERGY);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setTotalEnergy(double lectConsumption) {
        put(TOTAL_ENERGY, new Double(lectConsumption));
    }

    public double getLectLecture() {
        Double dTmp = (Double)get(LECT_LECTURE);
        if (dTmp != null)
            return dTmp.doubleValue();
        return 0L;
    }

    public void setLectLecture(double lectLecture) {
        put(LECT_LECTURE, new Double(lectLecture));
    }

    public long getEmpTypeId() {
        Double lTmp = (Double)get(EMP_TYPE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setEmpTypeId(long subId) {
        put(EMP_TYPE_ID, new Double(subId));
    }

    public String getEmpType() {
        return (String)get(EMP_TYPE);
    }

    public void setEmpType(String empType) {
        put(EMP_TYPE, empType);
    }


    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }

    public void setConDescription(String conDescription) {
        put(CON_DESCRIPTION, conDescription);
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSecId(long subRouteId) {
        put(SEC_ID, new Double(subRouteId));
    }

    public String getRznName() {
        return (String)get(RZN_NAME);
    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public long getRznId() {
        Double lTmp = (Double)get(RZN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRznId(long rznId) {
        put(RZN_ID, new Double(rznId));
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setDueMonths(long val) {
        put(DUE_MONTHS, new Double(val));
    }

    public long getMtypId() {
        Double lTmp = (Double)get(MTYP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setMtypId(long mtypId) {
        put(MTYP_ID, new Double(mtypId));
    }

    public long getAccDiameter() {
        Double lTmp = (Double)get(ACC_DIAMETER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setAccDiameter(long dmtId) {
        put(ACC_DIAMETER_ID, new Double(dmtId));
    }

    public String getLocalization() {
        return (String)get(LOCALIZATION);
    }

    public void setLocalization(String localization) {
        put(LOCALIZATION, localization);
    }

    public long getAccIdDeliveryAddress() {
        Double dTmp = (Double)get(ACC_ID_DELIVERY_ADDRESS);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setAccIdDeliveryAddress(long accIdDeliveryAddress) {
        put(ACC_ID_DELIVERY_ADDRESS, new Double(accIdDeliveryAddress));
    }

    public String getIndDescription() {
        return (String)get(IND_DESCRIPTION);
    }

    public void setIndDescription(String indDescription) {
        put(IND_DESCRIPTION, indDescription);
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
    }

    public String getRteDescription() {
        return (String)get(RTE_DESCRIPTION);
    }

    public void setRteDescription(String indDescription) {
        put(RTE_DESCRIPTION, indDescription);
    }

    public void setImporte(double importe) {
        put(TOTAL_DUE_AMOUNT, new Double(importe));
    }

    public double getImporte() {
        Double lTmp = (Double)get(TOTAL_DUE_AMOUNT);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public long getCacId() {
        Double lTmp = (Double)get(CAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setCacId(long cacId) {
        put(CAC_ID, new Double(cacId));
    }

    public void setCuentaFinal(long cuentaFinal) {
        this.cuentaFinal = cuentaFinal;
    }

    public long getCuentaFinal() {
        return cuentaFinal;
    }

    public void setColoniaFinal(long coloniaFinal) {
        this.coloniaFinal = coloniaFinal;
    }

    public long getColoniaFinal() {
        return coloniaFinal;
    }

    public void setConsumoFinal(double consumoFinal) {
        this.consumoFinal = consumoFinal;
    }

    public double getConsumoFinal() {
        return consumoFinal;
    }

    public void setMesesAdeudoFinal(long mesesAdeudoFinal) {
        this.mesesAdeudoFinal = mesesAdeudoFinal;
    }

    public long getMesesAdeudoFinal() {
        return mesesAdeudoFinal;
    }

    public void setLotBlock(String lotBlock) {
        put(LOT_BLOCK, lotBlock);
    }

    public String getLotBlock() {
        return (String)get(LOT_BLOCK);
    }

    public void setLotLot(String lotLot) {
        put(LOT_LOT, lotLot);
    }

    public String getLotLot() {
        return (String)get(LOT_LOT);
    }

    public void setLotFraction(String lotFraction) {
        put(LOT_FRACTION, lotFraction);
    }

    public String getLotFraction() {
        return (String)get(LOT_FRACTION);
    }

    public void setAnmId(long anmId) {
        put(ANM_ID, new Double(anmId));
    }

    public long getAnmId() {
        Double dTmp = (Double)get(ANM_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return -1;
    }

    public void setAnmDescription(String anmDescription) {
        put(ANM_DESCRIPTION, anmDescription);
    }

    public String getAnmDescription() {
        return (String)get(ANM_DESCRIPTION);
    }

    public void setImporteFinal(double importeFinal) {
        this.importeFinal = importeFinal;
    }

    public double getImporteFinal() {
        return importeFinal;
    }

    public void setTitular(String titular) {
        put(TITULAR, titular);
    }

    public String getTitular() {
        return (String)get(TITULAR);
    }
}
