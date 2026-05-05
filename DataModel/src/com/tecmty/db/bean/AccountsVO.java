package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class AccountsVO extends AccountsDO {
    private static final String CLNID = "CLN_ID";
    private static final String CLNNAME = "CLN_NAME";
    private static final String CLNAPPAT = "CLN_LNAME_1";
    private static final String CLNAPMAT = "CLN_LNAME_2";
    private static final String CLNRFC = "CLN_RFC";
    private static final String CFDIREGIMEN = "CFDI_REGIMEN";  ///SE AGREGO CFDI REGIMEN PARA REGIMEN CFDI DE ACLARACIONES.
    private static final String CLNCURP = "CLN_CURP";
    private static final String CLNTEL = "CLN_TEL";
    private static final String CLNTEL2 = "CLN_TEL_2";
    private static final String CLNTELCEL = "CLN_TEL_CEL";
    private static final String CLNEMAIL = "CLN_EMAIL";
    private static final String CLNDIRFIS = "CLN_FISCAL_ADDR";

    private static final String LOT_LOCATION_NUM = "LOT_LOCATION_NUM";
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String LOT_BLOCK = "LOT_BLOCK";
    private static final String LOT_LOT = "LOT_LOT";
    private static final String LOT_FRACTION = "LOT_FRACTION";
    private static final String LOT_LOCATION_NUM_2 = "LOT_LOCATION_NUM_2";
    private static final String LOT_STREET = "LOT_STREET";
    private static final String LOT_STREET_NUM = "LOT_STREET_NUM";
    private static final String LOT_ZIP_CODE = "LOT_ZIP_CODE";
    private static final String LOT_CAT_NUM = "LOT_CAT_NUM";
    private static final String LOT_CITY = "LOT_CITY";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String DIRECCION = "DIRECCION";
    private static final String NOMBRE = "NOMBRE";
    private static final String CLIENTE_DIRECCION = "CLIENTE_DIRECCION";
    private static final String CLIENTE_NAME = "CLIENTE_NAME";
    private static final String MES_FACTURADO = "MES_FACTURADO";
    private static final String MES_FACTURADO2 = "MES_FACTURADO2";
    private static final String DUE_MONTHS = "DUE_MONTHS";
    private static final String PERIODO_ACTUAL = "PERIODO_ACTUAL";
    private static final String PERIODO_ANTERIOR = "PERIODO_ANTERIOR";
    private static final String CANTIDAD_PAGAR = "CANTIDAD_PAGAR";
    private static final String MES = "MES";
    private static final String MENSAJE_CUENTA = "MENSAJE_CUENTA";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String IN_LEGAL = "IN_LEGAL";
    private static final String NUM_REFERENCIA = "NUM_REFERENCIA";
    private static final String TAC_DESCRIPTION = "TAC_DESCRIPTION";
    private static final String TOTAL_AMOUNT1_LAST_PERIOD = 
        "TOTAL_AMOUNT1_LAST_PERIOD";
    private static final String TOTAL_AMOUNT1_TAX_LAST_PERIOD = 
        "TOTAL_AMOUNT1_TAX_LAST_PERIOD";
    private static final String MBR_DESCRIPTION = "MBR_DESCRIPTION";
    private static final String FECHA_LIMITE="FECHA_LIMITE";
    
    private static final String LOT_BETWEEN_STREETS = "LOT_BETWEEN_STREETS";
    private static final String TO_NAME = "TO_NAME";
    
    private static final String SUB = "SUB";
    private static final String SEC = "SEC";
    
    private static final String LOT_INT_NUM = "LOT_INT_NUM";        
    private static final String CCC_DUE_DATE = "CCC_DUE_DATE"; 
    private static final String CCC_CUT_DATE = "CCC_CUT_DATE";
    private static final String PAYMENT_DATE = "PAYMENT_DATE"; 
    private static final String AGREEMENT_DATE = "AGREEMENT_DATE";
    private static final String NOM_UBICACION_SIST = "NOM_UBICACION_SIST";
    private static final String COMPANY_STATE = "COMPANY_STATE";
    private static final String COMPANY_COUNTRY = "COMPANY_COUNTRY";
    private static final String COMPANY_ID = "COMPANY_ID";
    private static final String COMPANY_NAME = "COMPANY_NAME";
    
    private static final String[] fields = 
    { CLNID, CLNNAME, CLNAPPAT, CLNAPMAT, CLNRFC, CLNCURP, CLNTEL, CLNTEL2, 
      CLNTELCEL, CLNEMAIL, CLNDIRFIS, LOT_LOCATION_NUM, LOT_LOCATION_NUM_2, 
      LOT_STREET, LOT_ZIP_CODE, LOT_CAT_NUM, LOT_CITY, DIRECCION, NOMBRE, 
      CLIENTE_DIRECCION, CLIENTE_NAME, MES_FACTURADO, DUE_MONTHS, 
      CANTIDAD_PAGAR, MES, MENSAJE_CUENTA, LOT_STREET_NUM, RTE_DESCRIPTION, 
      IN_LEGAL, NUM_REFERENCIA, SUB_NAME, SEC_NAME, LOT_BLOCK, LOT_LOT, 
      LOT_FRACTION, TAC_DESCRIPTION, RZN_NAME, MES_FACTURADO2, 
      TOTAL_AMOUNT1_LAST_PERIOD, TOTAL_AMOUNT1_TAX_LAST_PERIOD, 
      MBR_DESCRIPTION,FECHA_LIMITE, LOT_BETWEEN_STREETS,PERIODO_ANTERIOR,PERIODO_ACTUAL ,TO_NAME,SUB,SEC, 
      LOT_INT_NUM, CCC_DUE_DATE, CCC_CUT_DATE, PAYMENT_DATE, AGREEMENT_DATE, 
      NOM_UBICACION_SIST, COMPANY_STATE, COMPANY_COUNTRY, COMPANY_ID, COMPANY_NAME,CFDIREGIMEN};

    public AccountsVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new AccountsVO());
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
    public String getBetweenStreets() {
        return (String)get(LOT_BETWEEN_STREETS);
    }

    public void setBetweenStreets(String betweenStreets) {
        put(LOT_BETWEEN_STREETS,betweenStreets );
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
    
    public void setPerAct(String perAct) {
        put(PERIODO_ACTUAL, perAct);
    }

    public String getPerAct() {
        return (String)get(PERIODO_ACTUAL);
    }
    
    public void setPerAnt(String perAnt) {
        put(PERIODO_ANTERIOR, perAnt);
    }

    public String getPerAnt() {
        return (String)get(PERIODO_ANTERIOR);
    }

    public void setClnRFC(String clnRFC) {
        put(CLNRFC, clnRFC);
    }

    public String getClnRFC() {
        return (String)get(CLNRFC);
    }
    
    public void setCfdiRegimen(String cfdiRegimen){
        put(CFDIREGIMEN,cfdiRegimen);
    }
    public String getCfdiRegimen(){
        return (String)get(CFDIREGIMEN);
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

    public void setClnDirFis(String clnDirFis) {
        put(CLNDIRFIS, clnDirFis);
    }

    public String getClnDirFis() {
        return (String)get(CLNDIRFIS);
    }

    public void setClnEMail(String clnEMail) {
        put(CLNEMAIL, clnEMail);
    }

    public String getClnEMail() {
        return (String)get(CLNEMAIL);
    }

    public String getLotLocationNum() {
        return (String)get(LOT_LOCATION_NUM);
    }

    public void setLotLocationNum(String lotlocationNum) {
        put(LOT_LOCATION_NUM, lotlocationNum);
    }

    public String getLocationNum() {
        return (String)get(LOT_LOCATION_NUM);
    }

    public void setLocationNum(String locationNum) {
        put(LOT_LOCATION_NUM, locationNum);
    }

    public long getLotLocationNum2() {
        Double lTmp = (Double)get(LOT_LOCATION_NUM_2);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getLocationNum2() {
        return (String)get(LOT_LOCATION_NUM_2);
    }

    public String getLotStreet() {
        return (String)get(LOT_STREET);
    }

    public void setLotStreet(String lotStreet) {
        put(LOT_STREET, lotStreet);
    }

    public String getLotZipCode() {
        return (String)get(LOT_ZIP_CODE);
    }

    public void setLotZipCode(String lotzipCode) {
        put(LOT_ZIP_CODE, lotzipCode);
    }

    public String getLotCatNum() {
        return (String)get(LOT_CAT_NUM);
    }

    public void setLotCatNum(String lotCatNum) {
        put(LOT_CAT_NUM, lotCatNum);
    }

    public String getLotCity() {
        return (String)get(LOT_CITY);
    }

    public void setLotCity(String lotCity) {
        put(LOT_CITY, lotCity);
    }

    public void setNombre(String clnName) {
        put(NOMBRE, clnName);
    }

    public String getNombre() {
        return (String)get(NOMBRE);
    }

    public void setDireccion(String clnDir) {
        put(DIRECCION, clnDir);
    }

    public String getDireccion() {
        return (String)get(DIRECCION);
    }

    public String getClienteDireccion() {
        return (String)get(CLIENTE_DIRECCION);
    }

    public void setClienteDireccion(String clienteDireccion) {
        put(CLIENTE_DIRECCION, clienteDireccion);
    }

    public String getClienteName() {
        return (String)get(CLIENTE_NAME);
    }

    public void setClienteName(String clienteName) {
        put(CLIENTE_NAME, clienteName);
    }

    public void setMesFacturado(String mesFacturado) {
        put(MES_FACTURADO, mesFacturado);
    }

    public String getMesFacturado() {
        return (String)get(MES_FACTURADO);
    }

    /*public void setMesFacturado2(String mesFacturado) {
		put(MES_FACTURADO2, mesFacturado);
	}
	
	public String getMesFacturado2() {
		return (String)get(MES_FACTURADO2);
	}*/

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getRznName() {
        return (String)get(RZN_NAME);
    }

    public long getDueMonths() {
        Double lTmp = (Double)get(DUE_MONTHS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDueMonths(long val) {
        put(DUE_MONTHS, new Double(val));
    }

    public void setCantidadPagar(double val) {
        put(CANTIDAD_PAGAR, new Double(val));
    }

    public double getCantidadPagar() {
        Double lTmp = (Double)get(CANTIDAD_PAGAR);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMes(String val) {
        put(MES, val);
    }

    public String getMes() {
        return (String)get(MES);
    }

    public void setMensajeCuenta(String mensajeCuenta) {
        put(MENSAJE_CUENTA, mensajeCuenta);
    }

    public String getMensajeCuenta() {
        return (String)get(MENSAJE_CUENTA);
    }

    public String getLotStreetNum() {
        return (String)get(LOT_STREET_NUM);
    }

    public void setLotStreetNum(String lotStreetNum) {
        put(LOT_STREET_NUM, lotStreetNum);
    }

    public void setRteDescription(String rteDescription) {
        put(RTE_DESCRIPTION, rteDescription);
    }

    public String getRteDescription() {
        return (String)get(RTE_DESCRIPTION);
    }

    public void setInLegal(String inLegal) {
        put(IN_LEGAL, inLegal);
    }

    public String getInLegal() {
        return (String)get(IN_LEGAL);
    }

    public void setNumReferencia(String numReferencia) {
        put(NUM_REFERENCIA, numReferencia);
    }

    public String getNumReferencia() {
        return (String)get(NUM_REFERENCIA);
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

    public void setTacDescription(String tacDescription) {
        put(TAC_DESCRIPTION, tacDescription);
    }

    public String getTacDescription() {
        return (String)get(TAC_DESCRIPTION);
    }

    public void setTotalAmount1LastPeriod(double totalAmount1LastPeriod) {
        put(TOTAL_AMOUNT1_LAST_PERIOD, new Double(totalAmount1LastPeriod));
    }

    public double getTotalAmount1LastPeriod() {
        Double lTmp = (Double)get(TOTAL_AMOUNT1_LAST_PERIOD);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setTotalAmount1TaxLastPeriod(double totalAmount1TaxLastPeriod) {
        put(TOTAL_AMOUNT1_TAX_LAST_PERIOD, 
            new Double(totalAmount1TaxLastPeriod));
    }

    public double getTotalAmount1TaxLastPeriod() {
        Double lTmp = (Double)get(TOTAL_AMOUNT1_TAX_LAST_PERIOD);
        if (lTmp != null)
            return lTmp.doubleValue();
        return 0L;
    }

    public void setMbrDescription(String mbrDescription) {
        put(MBR_DESCRIPTION, mbrDescription);
    }

    public String getMbrDescription() {
        return (String)get(MBR_DESCRIPTION);
    }
    
    public void setFechaLimite(Date fechaLimit) {
        put(FECHA_LIMITE, fechaLimit);
    }
    public Date getFechaLimite() {
        Date lTmp = (Date)get(FECHA_LIMITE);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getFechaLimiteString() {
        Date d = getFechaLimite();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    public void setToName(String toName) {
        put(TO_NAME, toName);
    }

    public String getToName() {
        return (String)get(TO_NAME);
    }
    
    public void setSub(String sub) {
        put(SUB, sub);
    }
    public String getSub() {
        return (String)get(SUB);
    }
    
    public void setSec(String sec) {
        put(SEC, sec);
    }
    public String getSec() {
        return (String)get(SEC);
    }
    
    public void setLotIntNum(String lotIntNum) {
        put(LOT_INT_NUM, lotIntNum);
    }
    public String getLotIntNum() {
        return (String)get(LOT_INT_NUM);
    }
    
    public void setCccDueDate(String cccDueDate) {
        put(CCC_DUE_DATE, cccDueDate);
    }
    public String getCccDueDate() {
        return (String)get(CCC_DUE_DATE);
    }
    
    public void setCccCutDate(String cccCutDate) {
        put(CCC_CUT_DATE, cccCutDate);
    }
    public String getCccCutDate() {
        return (String)get(CCC_CUT_DATE);
    } 
    
    public void setPaymentDate(String paymentDate) {
        put(PAYMENT_DATE, paymentDate);
    }
    public String getPaymentDate() {
        return (String)get(PAYMENT_DATE);
    } 
    
    public void setAgreementDate(String agreementDate) {
        put(AGREEMENT_DATE, agreementDate);
    }
    public String getAgreementDate() {
        return (String)get(AGREEMENT_DATE);
    }  
    
    
    public void setNomUbicacionSist(String nomUbicacionSist) {
        put(NOM_UBICACION_SIST, nomUbicacionSist);
    }
    public String getNomUbicacionSist() {
        return (String)get(NOM_UBICACION_SIST);
    }
    
    public void setCompanyState(String companyState) {
        put(COMPANY_STATE, companyState);
    }
    public String getCompanyState() {
        return (String)get(COMPANY_STATE);
    }
    
    public void setCompanyCountry(String companyCounty) {
        put(COMPANY_COUNTRY, companyCounty);
    }
    public String getCompanyCountry() {
        return (String)get(COMPANY_COUNTRY);
    }
    
    public String getCompanyId() {
        return (String)get(COMPANY_ID);
    }

    public void setCompanyId(String companyId) {
        put(COMPANY_ID, companyId);
    }  
    
    public String getCompanyName() {
        return (String)get(COMPANY_NAME);
    }

    public void setCompanyName(String companyName) {
        put(COMPANY_NAME, companyName);
    }
}
