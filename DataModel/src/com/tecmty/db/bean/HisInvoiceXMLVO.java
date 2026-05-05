package com.tecmty.db.bean;

import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class HisInvoiceXMLVO extends HisInvoiceXMLDO {
    private static final String ACC_ID = "ACC_ID";
    private static final String CLN_EMAIL = "CLN_EMAIL";
    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_LNAME_1 = "CLN_LNAME_1";
    private static final String CLN_LNAME_2 = "CLN_LNAME_2";
    private static final String NOMBRE = "NOMBRE";
    private static final String PATH = "PATH";
    private static final String TIPO_DOC_FISCAL = "TIPO_DOC_FISCAL";
    private static final String CLN_ID = "CLN_ID";
    private static final String CLN_INVOICE_ID = "CLN_INVOICE_ID";
    private static final String EMAIL = "EMAIL";
    private static final String ERROR = "ERROR";


    private static final String[] fields = { CLN_ID, CLN_INVOICE_ID, ACC_ID, CLN_EMAIL, CLN_NAME, CLN_LNAME_1, CLN_LNAME_2, PATH, NOMBRE, TIPO_DOC_FISCAL, EMAIL, ERROR };
    public HisInvoiceXMLVO() {
    }
    
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }
    
    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new HisInvoiceXMLVO());
    }

    public void setAcc(long acc) {
        put(ACC_ID, new Double(acc));
    }

    public long getAcc() {
        Double lRet = (Double)get(ACC_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }
    
    public void setClnId(long cln) {
        put(CLN_ID, new Double(cln));
    }

    public long getClnId() {
        Double lRet = (Double)get(CLN_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }
    
    public void setClnInvoiceId(long clnInvoice) {
        put(CLN_INVOICE_ID, new Double(clnInvoice));
    }

    public long getClnInvoiceId() {
        Double lRet = (Double)get(CLN_INVOICE_ID);
        if (lRet != null)
            return lRet.longValue();
        return 0L;
    }

    public String getEmail() {
        return (String)get(CLN_EMAIL);
    }
    public void setEmail(String email) {
        put(CLN_EMAIL, email);
    }
    
    public String getClienteNombre() {
        return (String)get(CLN_NAME);
    }
    public void setClienteNombre(String nombre) {
        put(CLN_NAME, nombre);
    }
    
    public String getClienteApellidoPaterno() {
        return (String)get(CLN_LNAME_1);
    }
    public void setClienteApellidoPaterno(String apellido) {
        put(CLN_LNAME_1, apellido);
    }
    
    public String getClienteApellidoMaterno() {
        return (String)get(CLN_LNAME_2);
    }
    public void setClienteApellidoMaterno(String apellido) {
        put(CLN_LNAME_2, apellido);
    }
    
    public String getClienteNombreCompleto(){
        return getClienteNombre()+" "+getClienteApellidoPaterno()+" "+getClienteApellidoMaterno();
    }
    
    public String getPath() {
        return (String)get(PATH);
    }
    public void setPath(String path) {
        put(PATH, path);
    }
    
    public String getNombre() {
        return (String)get(NOMBRE);
    }
    public void setNombre(String nombre) {
        put(NOMBRE, nombre);
    }
    
    public String getTipoDocFiscal() {
        return (String)get(TIPO_DOC_FISCAL);
    }
    
    public void setTipoDocFiscal(String tipoDocFiscal) {
        put(TIPO_DOC_FISCAL, tipoDocFiscal);
    }
    public String getMail() {
        return (String)get(EMAIL);
    }
    
    public void setMail(String email) {
        put(EMAIL, email);
    }
    
    
    public String getError() {
        return (String)get(ERROR);
    }
    
    public void setError(String error) {
        put(ERROR, error);
    }
}