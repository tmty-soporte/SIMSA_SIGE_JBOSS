package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class CatCreditCardVO extends CatCreditCardDO {
    private static final String BAT_DESCRIPTION = "BAT_DESCRIPTION";
    private static final String USUARIO_MODIFICACION="USUARIO_MODIFICACION";
    private static final String USUARIO_CREACION="USUARIO_CREACION";
    private static final String NAME = "NAME";
    private static final String DIRECCION = "DIRECCION";
    private static final String CLIENTE = "CLIENTE";
    private static final String TELEFONO="TELEFONO";
    
    private static final String PRIMARIA = "PRIMARIA";
    private static final String NOMBRE = "NOMBRE";
    private static final String SUB_ID = "SUB_ID";
    private static final String SEC_ID = "SEC_ID";
    private static final String CREATED_DATETIME = "CREATED_DATETIME";
    private static final String BANK_DESCRIPTION = "BANK_DESCRIPTION";
    private static final String ESTATUS_PAGO = "ESTATUS_PAGO";
    private static final String LOT_BLOCK = "LOT_BLOCK";
    private static final String LOT_LOT = "LOT_LOT";
    private static final String BANK_ID_SERVICE = "BANK_ID_SERVICE";
    private static final String BANK_ID = "BANK_ID";
    
    private static final String[] fields = 
    { BAT_DESCRIPTION,USUARIO_MODIFICACION,USUARIO_CREACION,NAME,DIRECCION,CLIENTE,TELEFONO, 
    PRIMARIA, NOMBRE, SUB_ID, SEC_ID, CREATED_DATETIME, BANK_DESCRIPTION, ESTATUS_PAGO, LOT_BLOCK, LOT_LOT,
    BANK_ID_SERVICE, BANK_ID};

    public CatCreditCardVO() {
    }

    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new CatCreditCardVO());
    }
    
    public String getTelefono() {
        return (String)get(TELEFONO);
    }

    public void setTelefono(String tel) {
        put(TELEFONO, tel);
    }
    
    public String getCliente() {
        return (String)get(CLIENTE);
    }

    public void setCliente(String cliente) {
        put(CLIENTE, cliente);
    }
    
    public void setUsuarioModificacion(String UserModif) {
        put(USUARIO_MODIFICACION, UserModif);
    }

    public String getUsuarioModificacion() {
        return (String)get(USUARIO_MODIFICACION);
    }
    
    public void setUsuarioCreacion(String userCreacion) {
        put(USUARIO_CREACION, userCreacion);
    }

    public String getUsuarioCreacion() {
        return (String)get(USUARIO_CREACION);
    }

    public void setName(String name) {
        put(NAME, name);
    }

    public String getName() {
        return (String)get(NAME);
    }


    public String getCcAddedDateString() {
        Date d = getCcAddedDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public String getCcRemovedDateString() {
        Date d = getCcRemovedDate();
        return d == null ? Constants.CAD_VACIO : 
               Constants.DATE_FORMAT.format(d);
    }
    
    public String getPrimaria() {
        return (String)get(PRIMARIA);
    }

    public void setPrimaria(String valor) {
        put(PRIMARIA, valor);
    }

    public String getDireccion() {
        return (String)get(DIRECCION);
    }

    public void setDireccion(String direccion) {
        put(DIRECCION, direccion);
    }

    public String getNombre() {
        return (String)get(NOMBRE);
    }

    public void setNombre(String nombre) {
        put(NOMBRE, nombre);
    }

    public void setSecId(long secId) {
        put(SEC_ID, new Double(secId));
    }

    public long getSecId() {
        Double lTmp = (Double)get(SEC_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setSubId(long subId) {
        put(SUB_ID, new Double(subId));
    }

    public long getSubId() {
        Double lTmp = (Double)get(SUB_ID);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public Date getCreatedDatetime() {
        return (Date)get(CREATED_DATETIME);
    }

    public void setCreatedDatetime(Date CreatedDatetime) {
        put(CREATED_DATETIME, CreatedDatetime);
    }

    public String getBdAddedDateString() {
        return Constants.DATE_FORMAT.format(getCcAddedDate());

    }

    public String getCreatedDatetimeString() {
        return Constants.DATE_FORMAT.format(getCreatedDatetime());

    }

    public String getBdRemovedDateString() {
        String sRet = "";
        if (getCcRemovedDate() != null)
            sRet = Constants.DATE_FORMAT.format(getCcRemovedDate());
        return sRet;
    }

    public String getBatDescription() {
        return (String)get(BAT_DESCRIPTION);
    }

    public void setBatDescription(String batdescription) {
        put(BAT_DESCRIPTION, batdescription);
    }

    public String getBankDescription() {
        return (String)get(BANK_DESCRIPTION);
    }

    public void setBankDescription(String bankDescription) {
        put(BANK_DESCRIPTION, bankDescription);
    }

    public String getEstatusPago() {
        return (String)get(ESTATUS_PAGO);
    }

    public void setEstatusPago(String estatusPago) {
        put(ESTATUS_PAGO, estatusPago);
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
    
    public void setBankIdService(long bankIdService) {
        put(BANK_ID_SERVICE, new Double(bankIdService));
    }

    public long getBankIdService() {
        Double lTmp = (Double)get(BANK_ID_SERVICE);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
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

}
