package com.tecmty.struts.form;

import com.tecmty.Constants;
import com.tecmty.db.DataObject;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;


public class LecturesForm extends FormBase {
    private static Log log = LogFactory.getLog(LecturesForm.class);

    private String cuenta;
    private String lectura;
    private String fecha = Constants.DATE_FORMAT.format(new Date());
    private String anomalia;
    private String anomaliaInfo1;
    private String anomaliaInfo2;
    private String lecturista;
    private String lineaRegistro;
    private String sector;
    private String subsistema;
    private String consumoReferencia = "0";
    private List regsLect = new ArrayList();
    private List regsLectManual = new ArrayList();
    private List regsOrdTerm = new ArrayList();
    private List regsOrdNoTerm = new ArrayList();
    private FormFile file;

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }
    public void setFile(FormFile file){
    	this.file = file;
    }
    public FormFile getFile(){
    	return file;
    }
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        cuenta = null;
        lectura = null;
        anomaliaInfo1 = null;
        anomaliaInfo2 = null;
        anomalia = null;
        setAxn(null);
    }


    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setLectura(String lectura) {
        this.lectura = lectura;
    }

    public String getLectura() {
        return lectura;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getFecha() {
        return fecha;
    }

    public void setAnomalia(String anomalia) {
        this.anomalia = anomalia;
    }

    public String getAnomalia() {
        return anomalia;
    }

    public void setLecturista(String lecturista) {
        this.lecturista = lecturista;
    }

    public String getLecturista() {
        return lecturista;
    }

    public void setLineaRegistro(String lineaRegistro) {
        this.lineaRegistro = lineaRegistro;
    }

    public String getLineaRegistro() {
        return lineaRegistro;
    }


    public void setAnomaliaInfo1(String anomaliaInfo1) {
        this.anomaliaInfo1 = anomaliaInfo1;
    }

    public String getAnomaliaInfo1() {
        return anomaliaInfo1;
    }

    public void setAnomaliaInfo2(String anomaliaInfo2) {
        this.anomaliaInfo2 = anomaliaInfo2;
    }

    public String getAnomaliaInfo2() {
        return anomaliaInfo2;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getSector() {
        return sector;
    }

    public void setSubsistema(String subsistema) {
        this.subsistema = subsistema;
    }

    public String getSubsistema() {
        return subsistema;
    }

    public void addRegsLect(DataObject regs) {
        this.regsLect.add(regs);
    }

    public void setRegsLect(List regsLect) {
        this.regsLect = regsLect;
    }

    public List getRegsLect() {
        return regsLect;
    }

    public void addRegsLectManual(DataObject regs) {
        this.regsLectManual.add(regs);
    }

    public void setRegsLectManual(List regsLect) {
        this.regsLectManual = regsLect;
    }

    public List getRegsLectManual() {
        return regsLectManual;
    }

    public void setConsumoReferencia(String consumoReferencia) {
        this.consumoReferencia = consumoReferencia;
    }

    public String getConsumoReferencia() {
        return consumoReferencia;
    }
    
    public void addRegsOrdTerm(DataObject regs) {
        this.regsOrdTerm.add(regs);
    }

    public void setRegsOrdTerm(List regsOrdTerm) {
        this.regsOrdTerm = regsOrdTerm;
    }

    public List getRegsOrdTerm() {
        return regsOrdTerm;
    }

    public void addRegsOrdNoTerm(DataObject regs) {
        this.regsOrdNoTerm.add(regs);
    }
    
    public void setRegsOrdNoTerm(List regsOrdNoTerm) {
        this.regsOrdNoTerm = regsOrdNoTerm;
    }

    public List getRegsOrdNoTerm() {
        return regsOrdNoTerm;
    }
}
