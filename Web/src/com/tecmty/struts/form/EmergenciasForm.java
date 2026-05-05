    package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class EmergenciasForm extends FormBase {
    private static Log log = LogFactory.getLog(UserForm.class);

    private String emrId;
    private String emrId4e;
    private String accId;
    private String accId4e;
    private String lcId;
    private String lcId4e;
    private String loId;
    private String loId4e;
    private String emrCaller;
    private String emrCaller4e;
    private String emrPhone;
    private String emrPhone4e;
    private String ptId;
    private String ptId4e;
    private String emrAdress;
    private String emrAdress4e;
    private String emrStreetsBetween;
    private String emrStreetsBetween4e;
    private String ntId;
    private String ntId4e;
    private String tchnId4e;
    private String emrDate;
    private String emrDate4e;
    private String emrHour;
    private String emrHour4e;
    private String emrTruth;
    private String emrTruth4e;
    private String emrComments;
    private String emrComments4e;
    private String emrStatus;
    private String emrStatus4e;
    private String createdDateTime;
    private String createdDateTime4e;
    private String createdUser;
    private String createdUser4e;
    private String lastUpdateDatetime;
    private String lastUpdateDatetime4e;
    private String lastUpdateUser;
    private String lastUpdateUser4e;
    private String minuto;
    private String hora;
    private String hora4e;
    private String amPm;
    private String amPm4e;
    private String eHour;
    private String eHour4e;
    private String minuto4e;
    private String fechaInicial;
    private String fechaFinal;
    private String techniciansName;
    private String accIdEmergencias;
    private String emrFinal;
    private String ltId;
    private String ltId4e;
    private String arrHour;
    private String arrHour4e;
    private String arrMin;
    private String arrMin4e;
    private String arrMerid;
    private String arrMerid4e;
    private String detHour;
    private String detHour4e;
    private String detMin;
    private String detMin4e;
    private String detMerid;
    private String detMerid4e;
    private String finHour;
    private String finHour4e;
    private String finMin;
    private String finMin4e;
    private String finMerid;
    private String finMerid4e;
    private String sitComment;
    private String sitComment4e;
    private String workComment;
    private String workComment4e;
    private String obsComment;
    private String obsComment4e;
    private String bandera;
    private String horaTP; //para property de timepicker
    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        
      
         emrId4e = null;
         accId4e= null;
         lcId4e= null;
         loId4e= null;
         emrCaller4e= null;
         emrPhone4e= null;
         ptId4e= null;
         emrAdress4e= null;
         emrStreetsBetween4e= null;
         ntId4e= null;
         tchnId4e= null;
         emrDate4e= null;
         emrHour4e= null;
         emrTruth4e= "0";
         emrComments4e= null;
         emrStatus4e= null;
         createdDateTime4e= null;
         createdUser4e= null;
         lastUpdateDatetime4e= null;
         lastUpdateUser4e= null;
         hora = null;
         hora4e = null;
         minuto = null;
         amPm = null;
         amPm4e = null;
         fechaFinal = null;
         setAxn(null);
         eHour4e = null;
         minuto4e = null;
         accIdEmergencias = null;
        ltId = null;
        ltId4e = null;
        detHour = null;
        detHour4e = null;
        finHour = null;
        finHour4e = null;
        sitComment = null;
        sitComment4e = null;
        workComment = null;
        workComment4e = null;
        obsComment = null;
        obsComment4e = null;
        detMin = null;
        detMin4e = null;
        detMerid = null;
        detMerid4e = null;
        finHour = null;
        finHour4e = null;
        finMin = null;
        finMin4e = null;
        finMerid = null;
        finMerid4e = null;
        arrHour = null;
        arrHour4e = null;
        arrMin = null;
        arrMin4e = null;
        arrMerid = null;
        arrMerid4e = null;
    }

    public void setHoraTP(String horaTP) {
        this.horaTP = horaTP;
    }

    public String getHoraTP() {
        return horaTP;
    }
    public void setEmrId(String emrId) {
        this.emrId = emrId;
    }

    public String getEmrId() {
        return emrId;
    }

    public void setEmrId4e(String emrId4e) {
        this.emrId4e = emrId4e;
    }

    public String getEmrId4e() {
        return emrId4e;
    }

    public void setAccId(String accId) {
        this.accId = accId;
    }

    public String getAccId() {
        return accId;
    }

    public void setAccId4e(String accId4e) {
        this.accId4e = accId4e;
    }

    public String getAccId4e() {
        return accId4e;
    }

    public void setLcId(String lcId) {
        this.lcId = lcId;
    }

    public String getLcId() {
        return lcId;
    }

    public void setLcId4e(String lcId4e) {
        this.lcId4e = lcId4e;
    }

    public String getLcId4e() {
        return lcId4e;
    }

    public void setLoId(String loId) {
        this.loId = loId;
    }

    public String getLoId() {
        return loId;
    }

    public void setLoId4e(String loId4e) {
        this.loId4e = loId4e;
    }

    public String getLoId4e() {
        return loId4e;
    }

    public void setEmrCaller(String emrCaller) {
        this.emrCaller = emrCaller;
    }

    public String getEmrCaller() {
        return emrCaller;
    }

    public void setEmrCaller4e(String emrCaller4e) {
        this.emrCaller4e = emrCaller4e;
    }

    public String getEmrCaller4e() {
        return emrCaller4e;
    }

    public void setEmrPhone(String emrPhone) {
        this.emrPhone = emrPhone;
    }

    public String getEmrPhone() {
        return emrPhone;
    }

    public void setEmrPhone4e(String emrPhone4e) {
        this.emrPhone4e = emrPhone4e;
    }

    public String getEmrPhone4e() {
        return emrPhone4e;
    }

    public void setPtId(String ptId) {
        this.ptId = ptId;
    }

    public String getPtId() {
        return ptId;
    }

    public void setPtId4e(String ptId4e) {
        this.ptId4e = ptId4e;
    }

    public String getPtId4e() {
        return ptId4e;
    }

    public void setEmrAdress(String emrAdress) {
        this.emrAdress = emrAdress;
    }

    public String getEmrAdress() {
        return emrAdress;
    }

    public void setEmrAdress4e(String emrAdress4e) {
        this.emrAdress4e = emrAdress4e;
    }

    public String getEmrAdress4e() {
        return emrAdress4e;
    }

    public void setEmrStreetsBetween(String emrStreetsBetween) {
        this.emrStreetsBetween = emrStreetsBetween;
    }

    public String getEmrStreetsBetween() {
        return emrStreetsBetween;
    }

    public void setEmrStreetsBetween4e(String emrStreetsBetween4e) {
        this.emrStreetsBetween4e = emrStreetsBetween4e;
    }

    public String getEmrStreetsBetween4e() {
        return emrStreetsBetween4e;
    }

    public void setNtId(String ntId) {
        this.ntId = ntId;
    }

    public String getNtId() {
        return ntId;
    }

    public void setNtId4e(String ntId4e) {
        this.ntId4e = ntId4e;
    }

    public String getNtId4e() {
        return ntId4e;
    }

    public void setTchnId4e(String tchnId4e) {
        this.tchnId4e = tchnId4e;
    }

    public String getTchnId4e() {   
        return tchnId4e;
    }

    public void setEmrDate(String emrDate) {
        this.emrDate = emrDate;
    }

    public String getEmrDate() {
        return emrDate;
    }

    public void setEmrDate4e(String emrDate4e) {
        this.emrDate4e = emrDate4e;
    }

    public String getEmrDate4e() {
        return emrDate4e;
    }

    public void setEmrHour(String emrHour) {
        this.emrHour = emrHour;
    }

    public String getEmrHour() {
        return emrHour;
    }

    public void setMinuto4e(String minuto4e) {
        this.minuto4e = minuto4e;
    }

    public String getMinuto4e() {
        return minuto4e;
    }

    public void setHora4e(String hora4e) {
        this.hora4e = hora4e;
    }

    public String getHora4e() {
        return hora4e;
    }   
    
    public void setAmPm4e(String amPm4e) {
        this.amPm4e = amPm4e;
    }

    public String getAmPm4e() {
        return amPm4e;
    }

    public void setEmrHour4e(String emrHour4e) {
        this.emrHour4e = emrHour4e;
    }

    public String getEmrHour4e() {
        return emrHour4e;
    }

    public void setEmrTruth(String emrTruth) {
        this.emrTruth = emrTruth;
    }

    public String getEmrTruth() {
        return emrTruth;
    }

    public void setEmrTruth4e(String emrTruth4e) {
        this.emrTruth4e = emrTruth4e;
    }

    public String getEmrTruth4e() {
        return emrTruth4e;
    }

    public void setEmrComments(String emrComments) {
        this.emrComments = emrComments;
    }

    public String getEmrComments() {
        return emrComments;
    }

    public void setEmrComments4e(String emrComments4e) {
        this.emrComments4e = emrComments4e;
    }

    public String getEmrComments4e() {
        return emrComments4e;
    }

    public void setEmrStatus(String emrStatus) {
        this.emrStatus = emrStatus;
    }

    public String getEmrStatus() {
        return emrStatus;
    }

    public void setEmrStatus4e(String emrStatus4e) {
        this.emrStatus4e = emrStatus4e;
    }

    public String getEmrStatus4e() {
        return emrStatus4e;
    }

    public void setCreatedDateTime(String createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public String getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime4e(String createdDateTime4e) {
        this.createdDateTime4e = createdDateTime4e;
    }

    public String getCreatedDateTime4e() {
        return createdDateTime4e;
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

    public void setLastUpdateDatetime(String lastUpdateDatetime) {
        this.lastUpdateDatetime = lastUpdateDatetime;
    }

    public String getLastUpdateDatetime() {
        return lastUpdateDatetime;
    }

    public void setLastUpdateDatetime4e(String lastUpdateDatetime4e) {
        this.lastUpdateDatetime4e = lastUpdateDatetime4e;
    }

    public String getLastUpdateDatetime4e() {
        return lastUpdateDatetime4e;
    }

    public void setLastUpdateUser(String lastUpdateUser) {
        this.lastUpdateUser = lastUpdateUser;
    }

    public String getLastUpdateUser() {
        return lastUpdateUser;
    }

    public void setLastUpdateUser4e(String lastUpdateUser4e) {
        this.lastUpdateUser4e = lastUpdateUser4e;
    }

    public String getLastUpdateUser4e() {
        return lastUpdateUser4e;
    }
    public void setEHour(String eHour) {
        this.eHour = eHour;
    }

    public String getEHour() {
        return eHour;
    }
    public void setEHour4e(String eHour4e) {
        this.eHour4e = eHour4e;
    }

    public String getEHour4e() {
        return eHour4e;
    }
    public void setFechaInicial(String fechaInicial) {
        this.fechaInicial = fechaInicial;
    }

    public String getFechaInicial() {
        return fechaInicial;
    }

    public void setFechaFinal(String fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public String getFechaFinal() {
        return fechaFinal;
    }

    public void setMinuto(String minuto) {
        this.minuto = minuto;
    }

    public String getMinuto() {
        return minuto;
    }

    public void setAmPm(String amPm) {
        this.amPm = amPm;
    }

    public String getAmPm() {
        return amPm;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getHora() {
        return hora;
    }

    public void setTechniciansName(String techniciansName) {
        this.techniciansName = techniciansName;
    }

    public String getTechniciansName() {
        return techniciansName;
    }

    public void setAccIdEmergencias(String accIdEmergencias) {
        this.accIdEmergencias = accIdEmergencias;
    }

    public String getAccIdEmergencias() {
        return accIdEmergencias;
    }

    public void setEmrFinal(String emrFinal) {
        this.emrFinal = emrFinal;
    }

    public String getEmrFinal() {
        return emrFinal;
    }

    public void setLtId(String ltId) {
        this.ltId = ltId;
    }

    public String getLtId() {
        return ltId;
    }

    public void setLtId4e(String ltId4e) {
        this.ltId4e = ltId4e;
    }

    public String getLtId4e() {
        return ltId4e;
    }

    public void setDetHour(String detHour) {
        this.detHour = detHour;
    }

    public String getDetHour() {
        return detHour;
    }

    public void setDetHour4e(String detHour4e) {
        this.detHour4e = detHour4e;
    }

    public String getDetHour4e() {
        return detHour4e;
    }

    public void setDetMin(String detMin) {
        this.detMin = detMin;
    }

    public String getDetMin() {
        return detMin;
    }

    public void setDetMin4e(String detMin4e) {
        this.detMin4e = detMin4e;
    }

    public String getDetMin4e() {
        return detMin4e;
    }

    public void setDetMerid(String detMerid) {
        this.detMerid = detMerid;
    }

    public String getDetMerid() {
        return detMerid;
    }

    public void setDetMerid4e(String detMerid4e) {
        this.detMerid4e = detMerid4e;
    }

    public String getDetMerid4e() {
        return detMerid4e;
    }

    public void setFinHour(String finHour) {
        this.finHour = finHour;
    }

    public String getFinHour() {
        return finHour;
    }

    public void setFinHour4e(String finHour4e) {
        this.finHour4e = finHour4e;
    }

    public String getFinHour4e() {
        return finHour4e;
    }

    public void setFinMin(String finMin) {
        this.finMin = finMin;
    }

    public String getFinMin() {
        return finMin;
    }

    public void setFinMin4e(String finMin4e) {
        this.finMin4e = finMin4e;
    }

    public String getFinMin4e() {
        return finMin4e;
    }

    public void setFinMerid(String finMerid) {
        this.finMerid = finMerid;
    }

    public String getFinMerid() {
        return finMerid;
    }

    public void setFinMerid4e(String finMerid4e) {
        this.finMerid4e = finMerid4e;
    }

    public String getFinMerid4e() {
        return finMerid4e;
    }

    public void setSitComment(String sitComment) {
        this.sitComment = sitComment;
    }

    public String getSitComment() {
        return sitComment;
    }

    public void setSitComment4e(String sitComment4e) {
        this.sitComment4e = sitComment4e;
    }

    public String getSitComment4e() {
        return sitComment4e;
    }

    public void setWorkComment(String workComment) {
        this.workComment = workComment;
    }

    public String getWorkComment() {
        return workComment;
    }

    public void setWorkComment4e(String workComment4e) {
        this.workComment4e = workComment4e;
    }

    public String getWorkComment4e() {
        return workComment4e;
    }

    public void setObsComment(String obsComment) {
        this.obsComment = obsComment;
    }

    public String getObsComment() {
        return obsComment;
    }

    public void setObsComment4e(String obsComment4e) {
        this.obsComment4e = obsComment4e;
    }

    public String getObsComment4e() {
        return obsComment4e;
    }

    public void setArrHour(String arrHour) {
        this.arrHour = arrHour;
    }

    public String getArrHour() {
        return arrHour;
    }

    public void setArrHour4e(String arrHour4e) {
        this.arrHour4e = arrHour4e;
    }

    public String getArrHour4e() {
        return arrHour4e;
    }

    public void setArrMin(String arrMin) {
        this.arrMin = arrMin;
    }

    public String getArrMin() {
        return arrMin;
    }

    public void setArrMin4e(String arrMin4e) {
        this.arrMin4e = arrMin4e;
    }

    public String getArrMin4e() {
        return arrMin4e;
    }

    public void setArrMerid(String arrMerid) {
        this.arrMerid = arrMerid;
    }

    public String getArrMerid() {
        return arrMerid;
    }

    public void setArrMerid4e(String arrMerid4e) {
        this.arrMerid4e = arrMerid4e;
    }

    public String getArrMerid4e() {
        return arrMerid4e;
    }

    public void setBandera(String bandera) {
        this.bandera = bandera;
    }

    public String getBandera() {
        return bandera;
    }
}
