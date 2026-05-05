package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class HisPaymentsXMLDO extends DataObject{
    private static final String CLASS_NAME = "HisPaymentsXMLDO";
    private static final String DO_SCHEMA = Constants.DO_SCHEMA;
    private static final String DO_TABLE = "HIS_PAYMENTS_X_XML";
    private static final String DO_SCTAB = 
        DO_SCHEMA != null ? DO_SCHEMA + "." + DO_TABLE : DO_TABLE;

    private static final String PAYMENT_ID = "PAYMENT_ID";
    private static final String FOLIO = "FOLIO";
    private static final String XML_NAME = "XML_NAME";

    private static final String LOCATION_EMISSION = "LOCATION_EMISSION";
    private static final String DATETIME_EMISSION = "DATETIME_EMISSION";
    private static final String ENCRYPTED_STRING_CFD = "ENCRYPTED_STRING_CFD";
    private static final String ENCRYPTED_STRING_SAT = "ENCRYPTED_STRING_SAT";
    private static final String ORIGINAL_STRING_SAT = "ORIGINAL_STRING_SAT";
    private static final String DATETIME_CERTIFICATION = 
        "DATETIME_CERTIFICATION";
    private static final String UUID = "UUID";
    private static final String CERTIFICATION_NUMBER_SAT = 
        "CERTIFICATION_NUMBER_SAT";
    private static final String DOCUMENT_TYPE = "DOCUMENT_TYPE";
    private static final String ORG_NAME = "ORG_NAME";
    private static final String ORIGINAL_STRING = "ORIGINAL_STRING";
    private static final String ENCRYPTED_STRING = "ENCRYPTED_STRING";
    private static final String SEND_STATUS = "SEND_STATUS";
    private static final String SEND_DATE = "SEND_DATE";
    private static final String XML_TEXT = "XML_TEXT";
    private static final String SERIE = "SERIE";
    private static final String SERIE_YEAR_APPROVED = "SERIE_YEAR_APPROVED";
    private static final String SERIE_NUMBER_APPROVED = 
        "SERIE_NUMBER_APPROVED";
    private static final String FOL_ID = "FOL_ID";
    private static final String STATUS = "STATUS";
    private static final String PROCESS_PAYMENT_NUM = "PROCESS_PAYMENT_NUM";
    private static final String CNOTE_ID = "CNOTE_ID";
    private static final String SERIE_TRANSACTION_ID = "SERIE_TRANSACTION_ID";
    private static final String TIMB_VERSION = "TIMB_VERSION";
    private static final String RFC_PROV_CERTIF = "RFC_PROV_CERTIF";
    private static final String PAYMENT_FORM = "PAYMENT_FORM";
    private static final String CANCELLED_STATUS = "CANCELLED_STATUS";

    private static final String[] fields = 
    { PAYMENT_ID, FOLIO, XML_NAME, LOCATION_EMISSION, DATETIME_EMISSION, 
      ENCRYPTED_STRING_CFD, ENCRYPTED_STRING_SAT, ORIGINAL_STRING_SAT, 
      DATETIME_CERTIFICATION, UUID, CERTIFICATION_NUMBER_SAT, DOCUMENT_TYPE, 
      ORG_NAME, ORIGINAL_STRING, ENCRYPTED_STRING, SEND_STATUS, SEND_DATE, 
      XML_TEXT, SERIE, SERIE_YEAR_APPROVED, SERIE_NUMBER_APPROVED, FOL_ID, 
      STATUS, PROCESS_PAYMENT_NUM, CNOTE_ID, SERIE_TRANSACTION_ID, TIMB_VERSION, RFC_PROV_CERTIF, 
      PAYMENT_FORM, CANCELLED_STATUS };

    private HashMap pk;

    public HisPaymentsXMLDO(){
    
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

    public HashMap getPk() {
        return pk;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisPaymentsXMLDO());
    }

    protected void setPk(HashMap pk) {
        setPaymentId(Long.parseLong((String)pk.get(PAYMENT_ID)));
        setPk();
    }

    protected void setPk() {
        pk = new HashMap();
        pk.put(PAYMENT_ID, new Long(getPaymentId()));

    }

    public long getPaymentId() {
        Double lTmp = (Double)get(PAYMENT_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setPaymentId(long paymentId) {
        put(PAYMENT_ID, new Double(paymentId));
    }


    public String getFolio() {
        return (String)get(FOLIO);
    }

    public void setFolio(String folio) {
        put(FOLIO, folio);
    }

    public String getXmlName() {
        return (String)get(XML_NAME);
    }

    public void setXmlName(String xmlName) {
        put(XML_NAME, xmlName);
    }

    public long getSerieYearApproved() {
        Double dTmp = (Double)get(SERIE_YEAR_APPROVED);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSerieYearApproved(long serieYearApproved) {
        put(SERIE_YEAR_APPROVED, new Double(serieYearApproved));
    }

    public long getSerieNumberApproved() {
        Double dTmp = (Double)get(SERIE_NUMBER_APPROVED);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSerieNumberApproved(long serieNumberApproved) {
        put(SERIE_NUMBER_APPROVED, new Double(serieNumberApproved));
    }

    public long getFolId() {
        Double dTmp = (Double)get(FOL_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setFolId(long folId) {
        put(FOL_ID, new Double(folId));
    }

    public long getProcessPaymentNum() {
        Double dTmp = (Double)get(PROCESS_PAYMENT_NUM);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setProcessPaymentNum(long processPaymentNum) {
        put(PROCESS_PAYMENT_NUM, new Double(processPaymentNum));
    }

    public long getCnoteId() {
        Double dTmp = (Double)get(CNOTE_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setCnoteId(long cnoteId) {
        put(CNOTE_ID, new Double(cnoteId));
    }

    public long getSerieTransactionId() {
        Double dTmp = (Double)get(SERIE_TRANSACTION_ID);
        if (dTmp != null)
            return dTmp.longValue();
        return 0L;
    }

    public void setSerieTransactionId(long serieTransactionId) {
        put(SERIE_TRANSACTION_ID, new Double(serieTransactionId));
    }

    public String getLocationEmission() {
        return (String)get(LOCATION_EMISSION);
    }

    public void setLocationEmission(String locationEmission) {
        put(LOCATION_EMISSION, locationEmission);
    }

    public String getDatetimeEmission() {
        return (String)get(DATETIME_EMISSION);
    }

    public void setDatetimeEmission(String datetimeEmission) {
        put(DATETIME_EMISSION, datetimeEmission);
    }

    public String getEncryptedStringCfd() {
        return (String)get(ENCRYPTED_STRING_CFD);
    }

    public void setEncryptedStringCfd(String encryptedStringCfd) {
        put(ENCRYPTED_STRING_CFD, encryptedStringCfd);
    }

    public String getEncryptedStringSat() {
        return (String)get(ENCRYPTED_STRING_SAT);
    }

    public void setEncryptedStringSat(String encryptedStringSat) {
        put(ENCRYPTED_STRING_SAT, encryptedStringSat);
    }

    public String getOriginalStringSat() {
        return (String)get(ORIGINAL_STRING_SAT);
    }

    public void setOriginalStringSat(String originalStringSat) {
        put(ORIGINAL_STRING_SAT, originalStringSat);
    }

    public String getDatetimeCertification() {
        return (String)get(DATETIME_CERTIFICATION);
    }

    public void setDatetimeCertification(String datetimeCertification) {
        put(DATETIME_CERTIFICATION, datetimeCertification);
    }

    public String getUuid() {
        return (String)get(UUID);
    }

    public void setUuid(String uuid) {
        put(UUID, uuid);
    }

    public String getCertificationNumberSat() {
        return (String)get(CERTIFICATION_NUMBER_SAT);
    }

    public void setCertificationNumberSat(String certificationNumberSat) {
        put(CERTIFICATION_NUMBER_SAT, certificationNumberSat);
    }

    public String getDocumentType() {
        return (String)get(DOCUMENT_TYPE);
    }

    public void setDocumentType(String documentType) {
        put(DOCUMENT_TYPE, documentType);
    }

    public String getOrgName() {
        return (String)get(ORG_NAME);
    }

    public void setOrgName(String orgName) {
        put(ORG_NAME, orgName);
    }

    public String getSendStatus() {
        return (String)get(SEND_STATUS);
    }

    public void setSendStatus(String sendStatus) {
        put(SEND_STATUS, sendStatus);
    }

    public String getSerie() {
        return (String)get(SERIE);
    }

    public void setSerie(String serie) {
        put(SERIE, serie);
    }

    public String getStatus() {
        return (String)get(STATUS);
    }

    public void setStatus(String status) {
        put(STATUS, status);
    }

    public Date getSendDate() {
        Date lTmp = (Date)get(SEND_DATE);
        if (lTmp != null)
            return lTmp;
        return null;
    }

    public void setSendDate(Date sendDate) {
        put(SEND_DATE, sendDate);
    } 
    
    public String getTimbVersion() {
        return (String)get(TIMB_VERSION);
    }

    public void setTimbVersion(String timbVersion) {
        put(TIMB_VERSION, timbVersion);
    }
    
    public String getRfcProvCertif() {
        return (String)get(RFC_PROV_CERTIF);
    }

    public void setRfcProvCertif(String rfcProvCerti) {
        put(RFC_PROV_CERTIF, rfcProvCerti); 
    }
    
    public String getPaymentForm() {
        return (String)get(PAYMENT_FORM);
    }

    public void setPaymentForm(String paymentForm) {
        put(PAYMENT_FORM, paymentForm); 
    }
    
    public String getCancelledStatus() {
        return (String)get(CANCELLED_STATUS);
    }

    public void setCancelledStatus(String cancelledStatus) {
        put(CANCELLED_STATUS, cancelledStatus);
    }
}
