package com.tecmty.struts.form;

import java.sql.Timestamp;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class QuejasForm extends FormBase{
    private static Log log = LogFactory.getLog(AclaracionesForm.class);

    private String cmplsId;
    private String accId;
    private String ctId;
    private String cmptId;
    private String cmpt2Id;
    private String caller;
    private String deptId;
    private String address;
    private String streetsBetween;
    private String visitDate;
    private String visitHour;
    private String level;
    private String status;
    private String description;
    private String quejaInicial;
    private String quejaFinal;
    private String fechaInicial;
    private String fechaFinal;
    private String fechaInicialV;
    private String fechaFinalV;
    private String subId;
    private String secId;
    private String cmplsId4e;
    private String accId4e;
    private String ctId4e;
    private String cmptId4e;
    private String cmpt2Id4e;
    private String caller4e;
    private String deptId4e;
    private String address4e;
    private String streetsBetween4e;
    private String visitDate4e;
    private String visitHour4e;
    private String level4e;
    private String status4e;
    private String description4e;
    private String hora;
    private String hora4e;
    private String minuto;
    private String minuto4e;
    private String amPm;
    private String amPm4e;
    private String axnPager;
    private String limSupV;
    private String limInfA;
    private String limSupA;
    private String limInfR;
    private String afterInsert;
    private String accIdAclaraciones;
    private String solution;
    private String DeptOwner;
    private String DeptOwner4e;
    private String bandera;
    private String techniciansName;
    private String createdUser;
    private String createdUser4e;
    private String tchnId4e;
    private String bandera2;
    private String horaTP; //para la property del timepicker
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        setAxn(null);
        cmplsId = null;
        ctId = null;
        cmptId = null;
        cmpt2Id = null;
        caller = null;
        deptId = null;
        address = null;
        streetsBetween = null;
        visitDate = null;
        visitDate4e = null;
        visitHour = null;
        visitHour4e = null;
        level = null;
        status = null;
        description = null;
        solution = null;
        cmplsId4e = null;
        accId = null;
        accId4e = null;
        ctId4e = null;
        cmptId4e = null;
        cmpt2Id4e = null;
        caller4e = null;
        deptId4e = null;
        address4e = null;
        streetsBetween4e = null;
        visitDate4e = null;
        visitHour4e = null;
        level4e = null;
        status4e = null;
        description4e = null;
        amPm = null;
        hora = null;
        hora4e = null;
        minuto = null;
        minuto4e = null;
        quejaInicial = null;
        quejaFinal = null;
        fechaInicial = null;
        fechaFinal = null;
        fechaInicialV = null;
        fechaFinalV = null;
        subId = null;
        secId = null;
        DeptOwner = null;
        DeptOwner4e = null;
        createdUser4e= null;
        tchnId4e= null;
        
    }
    public void setHoraTP(String horaTP) {
        this.horaTP = horaTP;
    }

    public String getHoraTP() {
        return horaTP;
    }
    public void setCmplsId(String cmplsId) {
        this.cmplsId = cmplsId;
    }

    public String getCmplsId() {
        return cmplsId;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setCtId(String ctId) {
        this.ctId = ctId;
    }

    public String getCtId() {
        return ctId;
    }

    public void setCmptId(String cmptId) {
        this.cmptId = cmptId;
    }

    public String getCmptId() {
        return cmptId;
    }

    public void setCmpt2Id(String cmpt2Id) {
        this.cmpt2Id = cmpt2Id;
    }

    public String getCmpt2Id() {
        return cmpt2Id;
    }

    public void setCaller(String caller) {
        this.caller = caller;
    }

    public String getCaller() {
        return caller;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setStreetsBetween(String streetsBetween) {
        this.streetsBetween = streetsBetween;
    }

    public String getStreetsBetween() {
        return streetsBetween;
    }

    public void setVisitDate(String visitDate) {
        this.visitDate = visitDate;
    }

    public String getVisitDate() {
        return visitDate;
    }

    public void setVisitHour(String visitHour) {
        this.visitHour = visitHour;
    }

    public String getVisitHour() {
        return visitHour;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getLevel() {
        return level;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setCmplsId4e(String cmplsId4e) {
        this.cmplsId4e = cmplsId4e;
    }

    public String getCmplsId4e() {
        return cmplsId4e;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setCt_Id4e(String ctId4e) {
        this.ctId4e = ctId4e;
    }

    public String getCtId4e() {
        return ctId4e;
    }

    public void setCmptId4e(String cmptId4e) {
        this.cmptId4e = cmptId4e;
    }

    public String getCmptId4e() {
        return cmptId4e;
    }

    public void setCmpt2Id4e(String cmpt2Id4e) {
        this.cmpt2Id4e = cmpt2Id4e;
    }

    public String getCmpt2Id4e() {
        return cmpt2Id4e;
    }

    public void setCaller4e(String caller4e) {
        this.caller4e = caller4e;
    }

    public String getCaller4e() {
        return caller4e;
    }

    public void setDeptId4e(String deptId4e) {
        this.deptId4e = deptId4e;
    }

    public String getDeptId4e() {
        return deptId4e;
    }

    public void setAddress4e(String address4e) {
        this.address4e = address4e;
    }

    public String getAddress4e() {
        return address4e;
    }

    public void setStreetsBetween4e(String streetsBetween4e) {
        this.streetsBetween4e = streetsBetween4e;
    }

    public String getStreetsBetween4e() {
        return streetsBetween4e;
    }

    public void setVisitDate4e(String visitDate4e) {
        this.visitDate4e = visitDate4e;
    }

    public String getVisitDate4e() {
        return visitDate4e;
    }

    public void setVisitHour4e(String visitHour4e) {
        this.visitHour4e = visitHour4e;
    }

    public String getVisitHour4e() {
        return visitHour4e;
    }

    public void setLevel4e(String level4e) {
        this.level4e = level4e;
    }

    public String getLevel4e() {
        return level4e;
    }

    public void setStatus4e(String status4e) {
        this.status4e = status4e;
    }

    public String getStatus4e() {
        return status4e;
    }

    public void setDescription4e(String description4e) {
        this.description4e = description4e;
    }

    public String getDescription4e() {
        return description4e;
    }

    public void setAmPm(String amPm) {
        this.amPm = amPm;
    }

    public String getAmPm() {
        return amPm;
    }

    public void setQuejaInicial(String quejaInicial) {
        this.quejaInicial = quejaInicial;
    }

    public String getQuejaInicial() {
        return quejaInicial;
    }

    public void setQuejaFinal(String quejaFinal) {
        this.quejaFinal = quejaFinal;
    }

    public String getQuejaFinal() {
        return quejaFinal;
    }

    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }

    public void setFechaFinalV(String fechaFinalV) {
        this.fechaFinalV = fechaFinalV;
    }

    public String getFechaFinalV() {
        return fechaFinalV;
    }
    
    public void setFechaInicialV(String fechaInicialV) {
        this.fechaInicialV = fechaInicialV;
    }

    public String getFechaInicialV() {
        return fechaInicialV;
    }

    public void setFechaFinal(String fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getFechaFinal() {
        return fechaFinal;
    }

    public void setCtId4e(String ctId4e) {
        this.ctId4e = ctId4e;
    }

    public void setSubId(String subId) {
        this.subId = subId;
    }

    public String getSubId() {
        return subId;
    }

    public void setSecId(String secId) {
        this.secId = secId;
    }

    public String getSecId() {
        return secId;
    }
    
    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getHora() {
        return hora;
    }

    public void setMinuto(String minuto) {
        this.minuto = minuto;
    }

    public String getMinuto() {
        return minuto;
    }

    public void setAxnPager(String axnPager) {
        this.axnPager = axnPager;
    }

    public String getAxnPager() {
        return axnPager;
    }

    public void setLimSupV(String limSupV) {
        this.limSupV = limSupV;
    }

    public String getLimSupV() {
        return limSupV;
    }

    public void setLimSupA(String limSupA) {
        this.limSupA = limSupA;
    }

    public String getLimSupA() {
        return limSupA;
    }

    public void setLimInfR(String limInfR) {
        this.limInfR = limInfR;
    }

    public String getLimInfR() {
        return limInfR;
    }

    public void setLimInfA(String limInfA) {
        this.limInfA = limInfA;
    }

    public String getLimInfA() {
        return limInfA;
    }

    public void setAmPm4e(String amPm4e) {
        this.amPm4e = amPm4e;
    }

    public String getAmPm4e() {
        return amPm4e;
    }

    public void setMinuto4e(String minuto4e) {
        this.minuto4e = minuto4e;
    }

    public String getMinuto4e() {
        return minuto4e;
    }


    public void setAfterInsert(String afterInsert) {
        this.afterInsert = afterInsert;
    }

    public String getAfterInsert() {
        return afterInsert;
    }

    public void setHora4e(String hora4e) {
        this.hora4e = hora4e;
    }

    public String getHora4e() {
        return hora4e;
    }

    public void setAccIdAclaraciones(String accIdAclaraciones) {
        this.accIdAclaraciones = accIdAclaraciones;
    }

    public String getAccIdAclaraciones() {
        return accIdAclaraciones;
    }

    public void setSolution(String solution) {
        this.solution = solution;
    }

    public String getSolution() {
        return solution;
    }

    public void setDeptOwner(String deptOwner) {
        this.DeptOwner = deptOwner;
    }

    public String getDeptOwner() {
        return DeptOwner;
    }

    public void setDeptOwner4e(String deptOwner4e) {
        this.DeptOwner4e = deptOwner4e;
    }

    public String getDeptOwner4e() {
        return DeptOwner4e;
    }

    public void setBandera(String bandera) {
        this.bandera = bandera;
    }

    public String getBandera() {
        return bandera;
    }
    public void setTechniciansName(String techniciansName) {
        this.techniciansName = techniciansName;
    }

    public String getTechniciansName() {
        return techniciansName;
    }
    
    public void setCreatedUser(String createdUser) {
        this.createdUser = createdUser;
    }

    public String getCreatedUser() {
        return createdUser;
    }

    public void setCreatedUser4e(String createdUser4e) {
        this.createdUser4e = createdUser4e;
    }

    public String getCreatedUser4e() {
        return createdUser4e;
    }
    
    public void setTchnId4e(String tchnId4e) {
        this.tchnId4e = tchnId4e;
    }

    public String getTchnId4e() {   
        return tchnId4e;
    }

    public void setBandera2(String bandera2) {
        this.bandera2 = bandera2;
    }

    public String getBandera2() {
        return bandera2;
    }
}
