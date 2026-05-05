package com.tecmty.db.bean;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;


public class ComplaintsVO extends ComplaintsDO{

    private static final String CLN_NAME = "CLN_NAME";
    private static final String CLN_LNAME_1 = "CLN_LNAME_1";
    private static final String CLN_LNAME_2 = "CLN_LNAME_2";
    private static final String LOT_STREET = "LOT_STREET";
    private static final String LOT_STREET_NUM = "LOT_STREET_NUM";
    private static final String LOT_ZIP_CODE = "LOT_ZIP_CODE";
    private static final String LOT_INT_NUM = "LOT_INT_NUM";
    private static final String STT_EQUIV = "STT_EQUIV";
    private static final String RZN_NAME = "RZN_NAME";
    private static final String DEPT_NAME = "DEPT_NAME";
    private static final String DIAS_ANTIGUEDAD = "DIAS_ANTIGUEDAD";
    private static final String CT_DESCRIPTION = "CT_DESCRIPTION";
    private static final String CMPT_DESCRIPTION = "CMPT_DESCRIPTION";
    private static final String CMPT2_DESCRIPTION = "CMPT2_DESCRIPTION";
    private static final String DIRECCION = "DIRECCION";
    private static final String DOMICILIO = "DOMICILIO";
    private static final String CLIENTE = "CLIENTE";
    private static final String USUARIO_MODIFICACION = "USUARIO_MODIFICACION";
    private static final String USUARIO_CREACION = "USUARIO_CREACION";
    private static final String TECHNICIANS_NAME ="TECHNICIANS_NAME";
    private static final String BAND = "BAND";
    private static final String[] fields = {
                                             CLN_NAME, CLN_LNAME_1, CLN_LNAME_2, LOT_STREET, LOT_STREET_NUM, LOT_ZIP_CODE, LOT_INT_NUM, STT_EQUIV, RZN_NAME, DEPT_NAME, DIAS_ANTIGUEDAD,
                                             CT_DESCRIPTION, CMPT_DESCRIPTION, CMPT2_DESCRIPTION, DIRECCION, CLIENTE, USUARIO_MODIFICACION, USUARIO_CREACION, DOMICILIO,TECHNICIANS_NAME, BAND
                                           };
    
    public ComplaintsVO() {
    }
    
    private long quejaFinal;
    private Date fechaFinal;
    private Date fechaFinalV;
    private long subsistema;
    private long sector;
    private String nivelPrioridad;
    private long limSupV;
    private long limInfA;
    private long limSupA;
    private long limInfR;
    private long afterUpdIns;
    
    public List getFields() {
        List lTmp = super.getFields();
        lTmp.addAll(Arrays.asList(fields));
        return lTmp;
    }

    public static DataObject buildFromDO(HashMap hmOrg) {
        return buildFromDO(hmOrg, new ComplaintsVO());
    }
    
    public void setCmplsIdFinal(long quejaFinal) {
        this.quejaFinal = quejaFinal;
    }
    
    public long getCmplsIdFinal() {
        return quejaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }
    
    public void setFechaFinalV(Date fechaFinalV) {
        this.fechaFinalV = fechaFinalV;
    }

    public Date getFechaFinalV() {
        return fechaFinalV;
    }
    
    public void setSubsistema(long subsistema) {
        this.subsistema = subsistema;
    }

    public long getSubsistema() {
        return subsistema;
    }

    public void setSector(long sector) {
        this.sector = sector;
    }

    public long getSector() {
        return sector;
    }
    
    public String getClnName() {
        return (String)get(CLN_NAME);
    }

    public void setClnName(String clnName) {
        put(CLN_NAME, clnName);
    }
    
    public String getClnLname() {
        return (String)get(CLN_LNAME_1);
    }

    public void setClnLname(String clnLname) {
        put(CLN_LNAME_1, clnLname);
    }
    
    public String getClnLname2() {
        return (String)get(CLN_LNAME_2);
    }

    public void setClnLname2(String clnLname2) {
        put(CLN_LNAME_2, clnLname2);
    }
    
    public String getLotStreet() {
        return (String)get(LOT_STREET);
    }
    
    public void setLotStreet(String lotStreet) {
        put(LOT_STREET, lotStreet);
    }
    
    public long getLotStreetNum() {
        Double lTmp = (Double)get(LOT_STREET_NUM);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setLotStreetNum(long lotStreetNum) {
        put(LOT_STREET_NUM, new Double(lotStreetNum));
    }
    
    public String getLotZipCode() {
        return (String)get(LOT_ZIP_CODE);
    }

    public void setLotZipCode(String lotZipCode) {
        put(LOT_ZIP_CODE, lotZipCode);
    }
    
    public String getLotIntNum() {
        return (String)get(LOT_INT_NUM);
    }

    public void setLotLotIntNum(String lotIntNum) {
        put(LOT_INT_NUM, lotIntNum);
    }
    
    public String getSttEquiv() {
        return (String)get(STT_EQUIV);
    }

    public void setSttEquiv(String sttEquiv) {
        put(STT_EQUIV, sttEquiv);
    }
    
    public String getRznName() {
        return (String)get(RZN_NAME);
    }

    public void setRznName(String rznName) {
        put(RZN_NAME, rznName);
    }
    
    public String getDeptName() {
        return (String)get(DEPT_NAME);
    }

    public void setDeptName(String deptName) {
        put(DEPT_NAME, deptName);
    }
    
    public String getCtDescription() {
        return (String)get(CT_DESCRIPTION);
    }

    public void setCtDescription(String ctDescription) {
        put(CT_DESCRIPTION, ctDescription);
    }
    
    public String getCmptDescription() {
        return (String)get(CMPT_DESCRIPTION);
    }

    public void setCmptDescription(String cmptDescription) {
        put(CMPT_DESCRIPTION, cmptDescription);
    }
    
    public String getCmpt2Description() {
        return (String)get(CMPT2_DESCRIPTION);
    }

    public void setCmpt2Description(String cmpt2Description) {
        put(CMPT2_DESCRIPTION, cmpt2Description);
    }
    
    public String getDireccion() {
        return (String)get(DIRECCION);
    }

    public void setDireccion(String direccion) {
        put(DIRECCION, direccion);
    }
    
    public String getCliente() {
        return (String)get(CLIENTE);
    }

    public void setCliente(String cliente) {
        put(CLIENTE, cliente);
    }
    
    public long getDiasAntiguedad() {
        Double lTmp = (Double)get(DIAS_ANTIGUEDAD);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setDiasAntiguedad(long diasAntiguedad) {
        put(DIAS_ANTIGUEDAD, new Double(diasAntiguedad));
    }
    
    public String getNivelPrioridad() {
        return nivelPrioridad;
    }
    
    public void setNivelPrioridad(String nivelPrioridad) {
        this.nivelPrioridad = nivelPrioridad;
    }
    
    public String getCreatedDateTimeString() {
        String sTmp = "";
        if (getCreatedDatetime() != null)
            sTmp = Constants.DATE_FORMAT.format(getCreatedDatetime());
        return sTmp;
    }
    
    public String getCmplsVisitDateString() {
        String sTmp = "";
        if (getCmplsVisitDate() != null)
            sTmp = Constants.DATE_FORMAT.format(getCmplsVisitDate());
        return sTmp;
    }
    
    public long getLimSupV() {
        return limSupV;
    }
    
    public void setLimSupV(long limSupV) {
        this.limSupV = limSupV;
    }
    
    public long getLimInfA() {
        return limInfA;
    }
    
    public void setLimInfA(long limInfA) {
        this.limInfA = limInfA;
    }
    
    public long getLimSupA() {
        return limSupA;
    }
    
    public void setLimSupA(long limSupA) {
        this.limSupA = limSupA;
    }
    
    public long getLimInfR() {
        return limInfR;
    }
    
    public void setLimInfR(long limInfR) {
        this.limInfR = limInfR;
    }
    
    public String getUsuarioModificacion() {
        return (String)get(USUARIO_MODIFICACION);
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        put(USUARIO_MODIFICACION, usuarioModificacion);
    }
    
    public String getUsuarioCreacion() {
        return (String)get(USUARIO_CREACION);
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        put(USUARIO_CREACION, usuarioCreacion);
    }
    public String getDomicilio() {
        return (String)get(DOMICILIO);
    }

    public void setDomicilio(String domicilio) {
        put(DOMICILIO, domicilio);
    }
    
    public long getTechniciansName() { 
        Double lTmp = (Double)get(TECHNICIANS_NAME);
        if (lTmp != null)
            return lTmp.longValue();
        return 0L;
    }

    public void setTechniciansName(long tchnN) {
        put(TECHNICIANS_NAME, new Double(tchnN));
    }

    public String getBand() {
        return (String)get(BAND);
    }

    public void setBand(String band) {
        put(BAND, band);
    }
    
    public long getAfterUpdIns() {
        return afterUpdIns;
    }
    
    public void setAfterUpdIns(long afterUpdIns) {
        this.afterUpdIns = afterUpdIns;
    }
   
}