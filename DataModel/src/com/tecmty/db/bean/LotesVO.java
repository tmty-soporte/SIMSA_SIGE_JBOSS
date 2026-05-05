package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class LotesVO extends LotesDO {


    private static final String RZN_NAME = "RZN_NAME";
    private static final String SUB_NAME = "SUB_NAME";
    private static final String SEC_NAME = "SEC_NAME";
    private static final String STT_DESCRIPTION = "STT_DESCRIPTION";
    private static final String CIT_NAME = "CIT_NAME";
    private static final String USUARIO = "USUARIO";
    private static final String ACC_ID = "ACC_ID";
    private static final String ORDER_ID = "ORDER_ID";
    private static final String CLN_ID = "CLN_ID";
    private static final String CIRCUIT_DESCRIPTION = "CIRCUIT_DESCRIPTION";
    private static final String CIRCUIT_ID = "CIRCUIT_ID";

    //para lo de administracion de cuentas

    private static final String RTE_ID = "RTE_ID";
    private static final String IND_ID = "IND_ID";
    private static final String MET_ID = "MET_ID";
    private static final String DMT_ID = "DMT_ID";
    private static final String MBR_ID = "MBR_ID";
    private static final String DMT_DESCRIPTION = "DMT_DESCRIPTION";
    private static final String RTE_DESCRIPTION = "RTE_DESCRIPTION";
    private static final String IND_DESCRIPTION = "IND_DESCRIPTION";
    private static final String TITULAR = "TITULAR";
    private static final String CCC_INVOICE = "CCC_INVOICE";
    private static final String LOCALIZACION = "LOCALIZACION";
    private static final String TAC_ID = "TAC_ID";
    private static final String CAC_ID = "CAC_ID";
    private static final String TAC_DESCRIPTION = "TAC_DESCRIPTION";
    private static final String ACC_DELIVERY_ADDRESS = "ACC_DELIVERY_ADDRESS";
    private static final String ACC_ID_DELIVERY_ADDRESS = 
        "ACC_ID_DELIVERY_ADDRESS";
    private static final String DIRECCION = "DIRECCION";
    private static final String USER_ID = "USER_ID";
    private static final String ACC_STATUS = "ACC_STATUS";
    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_LNAME_1 = "CLN_LNAME_1";
    private static final String CLN_LNAME_2 = "CLN_LNAME_2";
    private static final String CLN_RFC = "CLN_RFC";
    private static final String CLN_CURP = "CLN_CURP";
    private static final String CLN_TYPE = "CLN_TYPE";
    private static final String CLN_TEL = "CLN_TEL";
    private static final String RTE_IND = "RTE_IND";
    private static final String GRACE_DATE = "GRACE_DATE";
    private static final String GRACE_DATE_FINAL = "GRACE_DATE_FINAL";
    private static final String MTYP_DESCRIPTION = "MTYP_DESCRIPTION";
    private static final String MTYP_ID = "MTYP_ID";
    private static final String CLN_EMAIL = "CLN_EMAIL";
    private static final String ACC_INVOICE_DELIVERY = "ACC_INVOICE_DELIVERY";
    private static final String NAME = "NAME";
    private static final String TO_ID = "TO_ID";
    private int T_MEDIDOR = 2;
    private int U_PERIODO = 2;
    private static final String FECHA_RETMED = "FECHA_RETMED";
    private static final String FECHA_ENTREGA = "FECHA_ENTREGA";
    private static final String FECHA_ENTREGA_INICIAL = "FECHA_ENTREGA_INICIAL";
    private static final String FECHA_ENTREGA_FINAL = "FECHA_ENTREGA_FINAL";
    private static final String ESTATUS_ENTREGA = "ESTATUS_ENTREGA";
    private static final String CCC_PERIOD = "CCC_PERIOD";
    
    private static final String NOMCOM = "NOMCOM";
    private static final String DELIVERY_LATITUDE = "DELIVERY_LATITUDE";
    private static final String DELIVERY_LONGITUDE = "DELIVERY_LONGITUDE";
    private static final String PERIODO_ACTUAL = "PERIODO_ACTUAL";
    private static final String SELLO_ID = "SELLO_ID";
    private static final String SBR_ID = "SBR_ID";
    
    private static final String[] fields = 
    { RZN_NAME, SUB_NAME, SEC_NAME, STT_DESCRIPTION, CIT_NAME, USUARIO, ACC_ID, 
      ORDER_ID, CLN_ID, RTE_ID, IND_ID, RTE_DESCRIPTION, IND_DESCRIPTION, TITULAR, 
      CCC_INVOICE, LOCALIZACION, TAC_ID, TAC_DESCRIPTION, ACC_DELIVERY_ADDRESS, 
      MET_ID, DMT_ID, DMT_DESCRIPTION, ACC_ID_DELIVERY_ADDRESS, DIRECCION, 
      USER_ID, ACC_STATUS, CAC_ID, CLN_NAME, CLN_LNAME_1, CLN_LNAME_2, CLN_RFC, 
      CLN_CURP, CLN_TYPE, RTE_IND, MBR_ID, GRACE_DATE, GRACE_DATE_FINAL, 
      CLN_TEL, MTYP_DESCRIPTION, MTYP_ID,CIRCUIT_DESCRIPTION,CIRCUIT_ID,FECHA_RETMED, CLN_EMAIL,NAME,TO_ID, 
      ACC_INVOICE_DELIVERY,FECHA_ENTREGA, FECHA_ENTREGA_INICIAL,FECHA_ENTREGA_FINAL,ESTATUS_ENTREGA, CCC_PERIOD,
      NOMCOM,DELIVERY_LATITUDE,DELIVERY_LONGITUDE,PERIODO_ACTUAL,SELLO_ID,SBR_ID};

    public LotesVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new LotesVO());
    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }

    public String getRznName() {
        return (String)get(RZN_NAME);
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

    public void setSttDescription(String sttDescription) {
        put(STT_DESCRIPTION, sttDescription);
    }

    public String getSttDescription() {
        return (String)get(STT_DESCRIPTION);
    }

    public void setCitName(String citName) {
        put(CIT_NAME, citName);
    }

    public String getCitName() {
        return (String)get(CIT_NAME);
    }

    public void setUsuario(String usuario) {
        put(USUARIO, usuario);
    }

    public String getUsuario() {
        return (String)get(USUARIO);
    }

    public void setAccId(long accId) {
        put(ACC_ID, new Double(accId));
    }

    public long getAccId() {
        Double lTmp = (Double)get(ACC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setOrderId(long orderId) {
        put(ORDER_ID, new Double(orderId));
    }

    public long getOrderId() {
        Double lTmp = (Double)get(ORDER_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setClnId(long clnId) {
        put(CLN_ID, new Double(clnId));
    }

    public long getClnId() {
        Double lTmp = (Double)get(CLN_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    //para lo de administracion de cuentas

    public void setRteId(long rteId) {
        put(RTE_ID, new Double(rteId));
    }

    public long getRteId() {
        Double lTmp = (Double)get(RTE_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setIndId(long indId) {
        put(IND_ID, new Double(indId));
    }

    public long getIndId() {
        Double lTmp = (Double)get(IND_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setRteDescription(String rteDescription) {
        put(RTE_DESCRIPTION, rteDescription);
    }

    public String getRteDescription() {
        return (String)get(RTE_DESCRIPTION);
    }

    public void setIndDescription(String indDescription) {
        put(IND_DESCRIPTION, indDescription);
    }

    public String getIndDescription() {
        return (String)get(IND_DESCRIPTION);
    }

    public void setTitular(String titular) {
        put(TITULAR, titular);
    }

    public String getTitular() {
        return (String)get(TITULAR);
    }

    public Date getInvoice() {
        Date lTmp = (Date)get(CCC_INVOICE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public String getInvoiceString() {
        String sTmp = "";
        if (getInvoice() != null)
            sTmp = Constants.DATE_FORMAT.format(getInvoice());
        return sTmp;
    }

    public void setInvoice(Date invoice) {
        put(CCC_INVOICE, invoice);
    }

    public void setLocalizacion(String localizacion) {
        put(LOCALIZACION, localizacion);
    }

    public String getLocalizacion() {
        return (String)get(LOCALIZACION);
    }

    public void setTacId(long tacId) {
        put(TAC_ID, new Double(tacId));
    }

    public long getTacId() {
        Double lTmp = (Double)get(TAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setCacId(long cacId) {
        put(CAC_ID, new Double(cacId));
    }

    public long getCacId() {
        Double lTmp = (Double)get(CAC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setTacDescription(String tacDescription) {
        put(TAC_DESCRIPTION, tacDescription);
    }

    public String getTacDescription() {
        return (String)get(TAC_DESCRIPTION);
    }

    public void setAccIdDeliveryAddress(long accIdDeliveryAddress) {
        put(ACC_ID_DELIVERY_ADDRESS, new Double(accIdDeliveryAddress));
    }

    public long getAccIdDeliveryAddress() {
        Double lTmp = (Double)get(ACC_ID_DELIVERY_ADDRESS);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setAccDeliveryAddress(String accDeliveryAddress) {
        put(ACC_DELIVERY_ADDRESS, accDeliveryAddress);
    }

    public String getAccDeliveryAddress() {
        return (String)get(ACC_DELIVERY_ADDRESS);
    }

    public void setMetId(String metId) {
        put(MET_ID, metId);
    }

    public String getMetId() {
        return (String)get(MET_ID);
    }

    public void setDmtId(long dmtId) {
        put(DMT_ID, new Double(dmtId));
    }

    public long getDmtId() {
        Double lTmp = (Double)get(DMT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDmtDescription(String dmtDescription) {
        put(DMT_DESCRIPTION, dmtDescription);
    }

    public String getDmtDescription() {
        return (String)get(DMT_DESCRIPTION);
    }

    public void setDireccion(String direccion) {
        put(DIRECCION, direccion);
    }

    public String getDireccion() {
        return (String)get(DIRECCION);
    }

    public void setUserId(String userId) {
        put(USER_ID, userId);
    }

    public String getUserId() {
        return (String)get(USER_ID);
    }

    public void setAccStatus(String accStatus) {
        put(ACC_STATUS, accStatus);
    }

    public String getAccStatus() {
        return (String)get(ACC_STATUS);
    }

    public void setClnName(String clnName) {
        put(CLN_NAME, clnName);
    }

    public String getClnName() {
        return (String)get(CLN_NAME);
    }

    public void setClnLName1(String clnLName1) {
        put(CLN_LNAME_1, clnLName1);
    }

    public String getClnLName1() {
        return (String)get(CLN_LNAME_1);
    }

    public void setClnLName2(String clnLName2) {
        put(CLN_LNAME_2, clnLName2);
    }

    public String getClnLName2() {
        return (String)get(CLN_LNAME_2);
    }

    public void setClnRfc(String rfc) {
        put(CLN_RFC, rfc);
    }

    public String getClnRfc() {
        return (String)get(CLN_RFC);
    }

    public void setClnCurp(String curp) {
        put(CLN_CURP, curp);
    }

    public String getClnCurp() {
        return (String)get(CLN_CURP);
    }

    public void setClnType(String clnType) {
        put(CLN_TYPE, clnType);
    }

    public String getClnType() {
        return (String)get(CLN_TYPE);
    }

    public void setRteInd(String val) {
        put(RTE_IND, val);
    }

    public String getRteInd() {
        return (String)get(RTE_IND);
    }

    public void setMbrId(long mbrId) {
        put(MBR_ID, new Double(mbrId));
    }

    public long getMbrId() {
        Double lTmp = (Double)get(MBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public Date getGraceDate() {
        Date lTmp = (Date)get(GRACE_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setGraceDate(Date graceDate) {
        put(GRACE_DATE, graceDate);
    }

    public Date getGraceDateFinal() {
        Date lTmp = (Date)get(GRACE_DATE_FINAL);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setGraceDateFinal(Date graceDateFinal) {
        put(GRACE_DATE_FINAL, graceDateFinal);
    }

    public void setClnTel(String clnTel) {
        put(CLN_TEL, clnTel);
    }

    public String getClnTel() {
        return (String)get(CLN_TEL);
    }

    public void setMeterType(String mtypDescription) {
        put(MTYP_DESCRIPTION, mtypDescription);
    }

    public String getMeterType() {
        return (String)get(MTYP_DESCRIPTION);
    }

    public void setMtypId(long mtypId) {
        put(MTYP_ID, new Double(mtypId));
    }

    public long getMtypId() {
        Double lTmp = (Double)get(MTYP_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public String getCircuitDescription() {
        return (String)get(CIRCUIT_DESCRIPTION);
    }


    public void setCircuitDescription(String circuitDescription) {
        put(CIRCUIT_DESCRIPTION, circuitDescription);
    }

    public long getCircuitId() {
        Double lTmp = (Double)get(CIRCUIT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setCircuitId(long circuitId) {
        put(CIRCUIT_ID, new Double(circuitId));
    }
    
    public void setTieneMedidor(int tmedidor){
        T_MEDIDOR = tmedidor;
    }
    
    public long getTieneMedidor(){
        return T_MEDIDOR;
    }
    
    public void setFechaRetMed(String micStatus) {
        put(FECHA_RETMED, micStatus);
    }
    
    public void setUltimoPeriodo(int uperiodo){
        U_PERIODO= uperiodo;
    }
    
    public long getUltimoPeriodo(){
        return U_PERIODO;
    }

    public Date getFechaRetMed() {
        Date lTmp = (Date)get(FECHA_RETMED);
        if (lTmp != null)
            return lTmp;
        return null;
    }   

    public String getFechaRetMedString() {
        String sTmp = "";
        if (getFechaRetMed() != null)
            sTmp = Constants.DATE_FORMAT.format(getFechaRetMed());
        return sTmp;
    }
    public void setClEmail(String ClEmail) {
        put(CLN_EMAIL, ClEmail);
    }

    public String getClEmail() {
        return (String)get(CLN_EMAIL);
    }

    public void setFechaEntrega(Date fechaEntrega) {
        put(FECHA_ENTREGA, fechaEntrega);
    }
    public Date getFechaEntrega() {
        Date lTmp = (Date)get(FECHA_ENTREGA);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getFechaEntregaString() {
        Date d = getFechaEntrega();
        return d == null ? Constants.CAD_VACIO : 
               Constants.REPORTS_FORMAT.format(d);
    }
    
    public void setFechaEntregaInicial(Date fechaEntregaIni) {
        put(FECHA_ENTREGA_INICIAL, fechaEntregaIni);
    }
    public Date getFechaEntregaInicial() {
        Date lTmp = (Date)get(FECHA_ENTREGA_INICIAL);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getFechaEntregaInicialString() {
        Date d = getFechaEntregaInicial();
        return d == null ? Constants.CAD_VACIO : 
               Constants.REPORTS_FORMAT.format(d);
    }
    
    public void setFechaEntregaFinal(Date fechaEntregaFin) {
        put(FECHA_ENTREGA_FINAL, fechaEntregaFin);
    }
    public Date getFechaEntregaFinal() {
        Date lTmp = (Date)get(FECHA_ENTREGA_FINAL);
        if (lTmp != null)
            return lTmp;
        return null;
    }
    
    public String getFechaEntregaFinalString() {
        Date d = getFechaEntregaFinal();
        return d == null ? Constants.CAD_VACIO : 
               Constants.REPORTS_FORMAT.format(d);
    }

    public void setInvoiceDeliveryType(long invoiceDeliveryType) {
        put(ACC_INVOICE_DELIVERY, new Double(invoiceDeliveryType));
    }

    public long getInvoiceDeliveryType() {
        Double lTmp = (Double)get(ACC_INVOICE_DELIVERY);
        if (lTmp != null)
            return lTmp.longValue();
        return -1;
    }

    public void setEstatusEntrega(String estatusEntrega) {
        put(ESTATUS_ENTREGA, estatusEntrega);
    }

    public void setName(String name) {
        put(NAME, name);
    }

    public String getEstatusEntrega() {
        return (String)get(ESTATUS_ENTREGA);
    }

    public String getName() {
        return (String)get(NAME);
    }

    public void setInvoicePeriod(long cccPeriod) {
        put(CCC_PERIOD, new Double(cccPeriod));
    }

    public long getInvoicePeriod() {
        Double lTmp = (Double)get(CCC_PERIOD);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
    
    public void setNomCom(String nomCom) {
        put(NOMCOM, nomCom);
    }
    public String getNomCom() {
        return (String)get(NOMCOM);
    }
    
    public void setDeliveryLatitude(String deliveryLatitude) {
        put(DELIVERY_LATITUDE, deliveryLatitude);
    }
    public String getDeliveryLatitude() {
        return (String)get(DELIVERY_LATITUDE);
    }
    
    public void setDeliveryLongitude(String deliveryLongitude) {
        put(DELIVERY_LONGITUDE, deliveryLongitude);
    }
    public String getDeliveryLongitude() {
        return (String)get(DELIVERY_LONGITUDE);
    }
    public void setPeriodoActual(String periodoActual) {
        put(PERIODO_ACTUAL, periodoActual);
    }

    public String getPeriodoActual() {
        return (String)get(PERIODO_ACTUAL);
    }
    public void setSelloId(String sellometId) {
        put(SELLO_ID, sellometId);
    }

    public String getSelloId() {
        return (String)get(SELLO_ID);
    }
    public void setSbrId(long sbrId) {
        put(SBR_ID, new Double(sbrId));
    }

    public long getSbrId() {
        Double lTmp = (Double)get(SBR_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }
}
