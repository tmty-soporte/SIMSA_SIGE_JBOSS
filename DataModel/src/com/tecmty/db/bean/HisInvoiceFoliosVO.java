package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class HisInvoiceFoliosVO extends HisInvoiceFoliosDO {

    private static final String CLN_ID = "CLN_ID";
    private static final String CLNNAME = "CLN_NAME";
    private static final String CLNAPPAT = "CLN_LNAME_1";
    private static final String CLNAPMAT = "CLN_LNAME_2";
    private static final String CLNRFC = "CLN_RFC";
    private static final String CLNCURP = "CLN_CURP";
    private static final String CLNTEL = "CLN_TEL";
    private static final String CLNTEL2 = "CLN_TEL_2";
    private static final String CLNTELCEL = "CLN_TEL_CEL";
    private static final String CLNEMAIL = "CLN_EMAIL";
    private static final String CLNDIRFIS = "CLN_FISCAL_ADDR";
    private static final String CON_DESCRIPTION = "CON_DESCRIPTION";
    private static final String MOV_APPLY_PERIOD = "MOV_APPLY_PERIOD";
    private static final String MOV_QUANTITY = "MOV_QUANTITY";
    private static final String MOV_PRICE = "MOV_PRICE";
    private static final String MOV_SUBTOTAL = "MOV_SUBTOTAL";
    private static final String MOVS_DESCRIPTION = "MOVS_DESCRIPTION";
    private static final String MOV_TOTAL = "MOV_TOTAL";
    private static final String NOMBRE = "NOMBRE";
    private static final String NOMBRE_FACTURA = "NOMBRE_FACTURA";
    private static final String DIRECCION_FACTURA = "DIRECCION_FACTURA";
    private static final String CLNINVOICEIDF = "CLIENTE_FACTURA";
    private static final String FECHA="FECHA";
    private static final String CFDI_REGIMEN = "CFDI_REGIMEN";
    

    private static final String[] fields = 
    { CLN_ID,CLNNAME, CLNAPPAT, CLNAPMAT, CLNRFC, CLNCURP, CLNTEL, CLNTEL2,CLNTELCEL, CLNEMAIL, 
      CLNDIRFIS, CON_DESCRIPTION, MOV_APPLY_PERIOD, MOV_QUANTITY, MOV_PRICE, MOV_SUBTOTAL,
      MOVS_DESCRIPTION, MOV_TOTAL,NOMBRE,NOMBRE_FACTURA,DIRECCION_FACTURA,CLNINVOICEIDF,FECHA, CFDI_REGIMEN};
    public HisInvoiceFoliosVO() {
    }
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisInvoiceFoliosVO());
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }
    
    public void setClnName(String clnName) {
        put(CLNNAME, clnName);
    }

    public String getClnName() {
        return (String)get(CLNNAME);
    }

    public void setClnApPat(String clnAppat) {
        put(CLNAPPAT, clnAppat);
    }

    public String getClnApPat() {
        return (String)get(CLNAPPAT);
    }

    public void setClnApMat(String clnApmat) {
        put(CLNAPMAT, clnApmat);
    }

    public String getClnApMat() {
        return (String)get(CLNAPMAT);
    }

    public void setClnRFC(String clnRFC) {
        put(CLNRFC, clnRFC);
    }

    public String getClnRFC() {
        return (String)get(CLNRFC);
    }

    public void setClnCURP(String clnCURP) {
        put(CLNCURP, clnCURP);
    }

    public String getClnCURP() {
        return (String)get(CLNCURP);
    }

    public void setClnTel(String clnTel) {
        put(CLNTEL, clnTel);
    }

    public String getClnTel() {
        return (String)get(CLNTEL);
    }

    public void setClnTel2(String clnTel2) {
        put(CLNTEL2, clnTel2);
    }

    public String getClnTel2() {
        return (String)get(CLNTEL2);
    }

    public void setClnTelCel(String clnTelCel) {
        put(CLNTELCEL, clnTelCel);
    }

    public String getClnTelCel() {
        return (String)get(CLNTELCEL);
    }



    public void setClnEMail(String clnEMail) {
        put(CLNEMAIL, clnEMail);
    }

    public String getClnEMail() {
        return (String)get(CLNEMAIL);
    }
    
    public void setClnDirFis(String clnDirFis) {
        put(CLNDIRFIS, clnDirFis);
    }

    public String getClnDirFis() {
        return (String)get(CLNDIRFIS);
    }
    
    public void setConDescription(String concept) {
        put(CON_DESCRIPTION, concept);
    }

    public String getConDescription() {
        return (String)get(CON_DESCRIPTION);
    }
    
    public void setMovApplyPeriod(String period) {
        put(MOV_APPLY_PERIOD, period);
    }

    public String getMovApplyPeriod() {
        return (String)get(MOV_APPLY_PERIOD);
    }
    
    public void setMovQuantity(long movQuantity) {
        put(MOV_QUANTITY, new Double(movQuantity));
    }

    public long getMovQuantity() {
        Double lTmp = (Double)get(MOV_QUANTITY);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setMovPrice(double precio) {
        put(MOV_PRICE, new Double(precio));
    }

    public double getMovPrice() {
        Double lTmp = (Double)get(MOV_PRICE);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setMovSubtotal(double subtotal) {
        put(MOV_SUBTOTAL,new Double( subtotal));
    }

    public double getMovSubtotal() {
        Double lTmp = (Double)get(MOV_SUBTOTAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setMovsDescription(String estatusMov) {
        put(MOVS_DESCRIPTION, estatusMov);
    }

    public String getMovsDescription() {
        return (String)get(MOVS_DESCRIPTION);
    }
    
    public void setMovTotal(double totalMov) {
        put(MOV_TOTAL, new Double(totalMov));
    }

    public double getMovTotal() {
        Double lTmp = (Double)get(MOV_TOTAL);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }
    
    public void setNombre(String nomb) {
        put(NOMBRE, nomb);
    }

    public String getNombre() {
        return (String)get(NOMBRE);
    }
    
    public void setNombreFactura(String nombFact) {
        put(NOMBRE_FACTURA, nombFact);
    }

    public String getNombreFactura() {
        return (String)get(NOMBRE_FACTURA);
    }
    
    public void setDireccionFactura(String dirFact) {
        put(DIRECCION_FACTURA, dirFact);
    }

    public String getDireccionFactura() {
        return (String)get(DIRECCION_FACTURA);
    }
    
    public void setClnInvoiceIdF(long clnInvoiceId) {
        put(CLNINVOICEIDF, new Double(clnInvoiceId));
    }

    public long getClnInvoiceIdF() {
        Double lTmp = (Double)get(CLNINVOICEIDF);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    public String getFecha(){
        return (String)get(FECHA);
    }
    public void setFecha(Date fecha){
        put(FECHA, fecha);
    }

    public void setCfdiRegimen(String cfdiRegimen) {
        put(CFDI_REGIMEN, cfdiRegimen);
    }

    public String getCfdiRegimen() {
        return (String)get(CFDI_REGIMEN);
    }
}
