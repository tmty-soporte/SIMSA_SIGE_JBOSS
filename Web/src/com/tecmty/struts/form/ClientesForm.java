package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMapping;


public class ClientesForm extends FormBase {
    private static Log log = LogFactory.getLog(ClientesForm.class);

    private String clnId;
    private String clnName;
    private String clnApPat;
    private String clnApMat;
    private String clnRFC;
    private String clnCURP;
    private String clnType;
    private String clnTel;
    private String clnTel2;
    private String clnTelcel;
    private String clnEMail;
    private String clnDirFis;
    private String clnStatus;
    private String clnFactibilidad;
    private String clnCalleFis;
    private String clnNumExtFis;
    private String clnNumIntFis;
    private String clnColoniaFis;
    private String clnCiudadFis;
    private String clnCPFis;
    private String clnEstadoFis;
    private String clnTipoClnFis;
    private String clnOrientFis;
    private String clnUsoCfdi;
    private String clndescription;
    private String clnCveUsoCfdi;
    private String fechaBday;
    private String  description;
    //private String checkclnFactibilidad;
    private String clnId4e;
    private String clnName4e;
    private String clnApPat4e;
    private String clnApMat4e;
    private String clnRFC4e;
    private String clnCURP4e;
    private String clnType4e;
    private String clnTel4e;
    private String clnTel24e;
    private String clnTelcel4e;
    private String clnEMail4e;
    private String clnDirFis4e;
    private String clnStatus4e;
    private String clnFactibilidad4e;
    private String checkclnFactibilidad4e;
    private String clnCalleFis4e;
    private String clnNumExtFis4e;
    private String clnNumIntFis4e;
    private String clnColoniaFis4e;
    private String clnCiudadFis4e;
    private String clnCPFis4e;
    private String clnEstadoFis4e;
    private String clnTipoClnFis4e;
    private String clnOrientFis4e;
    private String clnUsoCfdi4e;
    private String clndescription4e;
    private String clnCveUsoCfdi4e;
    private String sttDescription;
    private String auxAction;
    /*
    public ActionErrors validate(ActionMapping mapping,
                                                             HttpServletRequest request) {
            super.validate(mapping, request);
            ActionErrors x = new ActionErrors();
            try{
               Long.parseLong(rolId);
            } catch(NumberFormatException e){
                x.add("",new ActionMessage("El dato debe ser numérico"));
            }
            return x;
    }*/

    public void setLog(Log log) {
        this.log = log;
    }

    public Log getLog() {
        return log;
    }

    public void setClnId(String clnId) {
        this.clnId = clnId;
    }

    public String getClnId() {
        return clnId;
    }

    public void setClnName(String clnName) {
        this.clnName = clnName;
    }

    public String getClnName() {
        return clnName;
    }

    public void setClnApPat(String clnApPat) {
        this.clnApPat = clnApPat;
    }

    public String getClnApPat() {
        return clnApPat;
    }

    public void setClnApMat(String clnApMat) {
        this.clnApMat = clnApMat;
    }

    public String getClnApMat() {
        return clnApMat;
    }

    public void setClnRFC(String clnRFC) {
        this.clnRFC = clnRFC;
    }

    public String getClnRFC() {
        return clnRFC;
    }

    public void setClnCURP(String clnCURP) {
        this.clnCURP = clnCURP;
    }

    public String getClnCURP() {
        return clnCURP;
    }

    public void setClnTel(String clnTel) {
        this.clnTel = clnTel;
    }

    public String getClnTel() {
        return clnTel;
    }

    public void setClnEMail(String clnEMail) {
        this.clnEMail = clnEMail;
    }

    public String getClnEMail() {
        return clnEMail;
    }

    public void setClnDirFis(String clnDirFis) {
        this.clnDirFis = clnDirFis;
    }

    public String getClnDirFis() {
        return clnDirFis;
    }

    public void setClnType(String clnType) {
        this.clnType = clnType;
    }

    public String getClnType() {
        return clnType;
    }

    public void setClnStatus(String clnStatus) {
        this.clnStatus = clnStatus;
    }

    public String getClnStatus() {
        return clnStatus;
    }
    public void setFechaBday(String fechaBday) {
        this.fechaBday = fechaBday;
    }
    
    public String getFechaBday() {
        return fechaBday;
    }


    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        clnId4e = null;
        clnName4e = null;
        clnApPat4e = null;
        clnApMat4e = null;
        clnRFC4e = null;
        clnCURP4e = null;
        clnType4e = null;
        clnTel4e = null;
        clnTel24e = null;
        clnTelcel4e = null;
        clnEMail4e = null;
        //clnDirFis4e = null;
        clnStatus4e = null;
        checkclnFactibilidad4e = "0";
        clnCalleFis4e=null;
        clnNumExtFis4e=null;
        clnNumIntFis4e=null;
        clnColoniaFis4e=null;
        clnCiudadFis4e=null;
        clnCPFis4e=null;
        clnEstadoFis4e=null;
        clnTipoClnFis4e=null;
        clnOrientFis4e=null;
        clnCveUsoCfdi4e = null; 
        fechaBday=null;
        setAxn(null);
    }

    public void setClnId4e(String clnId4e) {
        this.clnId4e = clnId4e;
    }

    public String getClnId4e() {
        return clnId4e;
    }

    public void setClnName4e(String clnName4e) {
        this.clnName4e = clnName4e;
    }

    public String getClnName4e() {
        return clnName4e;
    }

    public void setClnApPat4e(String clnApPat4e) {
        this.clnApPat4e = clnApPat4e;
    }

    public String getClnApPat4e() {
        return clnApPat4e;
    }

    public void setClnApMat4e(String clnApMat4e) {
        this.clnApMat4e = clnApMat4e;
    }

    public String getClnApMat4e() {
        return clnApMat4e;
    }

    public void setClnRFC4e(String clnRFC4e) {
        this.clnRFC4e = clnRFC4e;
    }

    public String getClnRFC4e() {
        return clnRFC4e;
    }

    public void setClnCURP4e(String clnCURP4e) {
        this.clnCURP4e = clnCURP4e;
    }

    public String getClnCURP4e() {
        return clnCURP4e;
    }

    public void setClnType4e(String clnType4e) {
        this.clnType4e = clnType4e;
    }

    public String getClnType4e() {
        return clnType4e;
    }

    public void setClnTel4e(String clnTel4e) {
        this.clnTel4e = clnTel4e;
    }

    public String getClnTel4e() {
        return clnTel4e;
    }

    public void setClnEMail4e(String clnEMail4e) {
        this.clnEMail4e = clnEMail4e;
    }

    public String getClnEMail4e() {
        return clnEMail4e;
    }

    public void setClnDirFis4e(String clnDirFis4e) {
        this.clnDirFis4e = clnDirFis4e;
    }

    public String getClnDirFis4e() {
        return clnDirFis4e;
    }

    public void setClnStatus4e(String clnStatus4e) {
        this.clnStatus4e = clnStatus4e;
    }

    public String getClnStatus4e() {
        return clnStatus4e;
    }

    public void setClnTelcel(String clnTelcel) {
        this.clnTelcel = clnTelcel;
    }

    public String getClnTelcel() {
        return clnTelcel;
    }

    public void setClnTelcel4e(String clnTelcel4e) {
        this.clnTelcel4e = clnTelcel4e;
    }

    public String getClnTelcel4e() {
        return clnTelcel4e;
    }

    public void setClnTel24e(String clnTel24e) {
        this.clnTel24e = clnTel24e;
    }

    public String getClnTel24e() {
        return clnTel24e;
    }

    public void setClnTel2(String clnTel2) {
        this.clnTel2 = clnTel2;
    }

    public String getClnTel2() {
        return clnTel2;
    }

    public void setClnFactibilidad4e(String clnFactibilidad4e) {
        this.clnFactibilidad4e = clnFactibilidad4e;
    }

    public String getClnFactibilidad4e() {
        return clnFactibilidad4e;
    }

    public void setCheckclnFactibilidad4e(String checkclnFactibilidad4e) {
        this.checkclnFactibilidad4e = checkclnFactibilidad4e;
    }

    public String getCheckclnFactibilidad4e() {
        return checkclnFactibilidad4e;
    }

    public void setClnFactibilidad(String clnFactibilidad) {
        this.clnFactibilidad = clnFactibilidad;
    }

    public String getClnFactibilidad() {
        return clnFactibilidad;
    }

    /*	public void setCheckclnFactibilidad(String checkclnFactibilidad) {
		this.checkclnFactibilidad = checkclnFactibilidad;
	}

	public String getCheckclnFactibilidad() {
		return checkclnFactibilidad;
	}*/

    public void setClnCalleFis(String clnCalleFis) {
        this.clnCalleFis = clnCalleFis;
    }

    public String getClnCalleFis() {
        return clnCalleFis;
    }

    public void setClnNumExtFis(String clnNumExtFis) {
        this.clnNumExtFis = clnNumExtFis;
    }

    public String getClnNumExtFis() {
        return clnNumExtFis;
    }

    public void setClnNumIntFis(String clnNumIntFis) {
        this.clnNumIntFis = clnNumIntFis;
    }

    public String getClnNumIntFis() {
        return clnNumIntFis;
    }

    public void setClnColoniaFis(String clnColoniaFis) {
        this.clnColoniaFis = clnColoniaFis;
    }

    public String getClnColoniaFis() {
        return clnColoniaFis;
    }

    public void setClnCiudadFis(String clnCiudadFis) {
        this.clnCiudadFis = clnCiudadFis;
    }

    public String getClnCiudadFis() {
        return clnCiudadFis;
    }

    public void setClnCPFis(String clnCPFis) {
        this.clnCPFis = clnCPFis;
    }

    public String getClnCPFis() {
        return clnCPFis;
    }

    public void setClnEstadoFis(String clnEstadoFis) {
        this.clnEstadoFis = clnEstadoFis;
    }

    public String getClnEstadoFis() {
        return clnEstadoFis;
    }

    public void setClnCalleFis4e(String clnCalleFis4e) {
        this.clnCalleFis4e = clnCalleFis4e;
    }

    public String getClnCalleFis4e() {
        return clnCalleFis4e;
    }

    public void setClnNumExtFis4e(String clnNumExtFis4e) {
        this.clnNumExtFis4e = clnNumExtFis4e;
    }

    public String getClnNumExtFis4e() {
        return clnNumExtFis4e;
    }

    public void setClnNumIntFis4e(String clnNumIntFis4e) {
        this.clnNumIntFis4e = clnNumIntFis4e;
    }

    public String getClnNumIntFis4e() {
        return clnNumIntFis4e;
    }

    public void setClnColoniaFis4e(String clnColoniaFis4e) {
        this.clnColoniaFis4e = clnColoniaFis4e;
    }

    public String getClnColoniaFis4e() {
        return clnColoniaFis4e;
    }

    public void setClnCiudadFis4e(String clnCiudadFis4e) {
        this.clnCiudadFis4e = clnCiudadFis4e;
    }

    public String getClnCiudadFis4e() {
        return clnCiudadFis4e;
    }

    public void setClnCPFis4e(String clnCPFis4e) {
        this.clnCPFis4e = clnCPFis4e;
    }

    public String getClnCPFis4e() {
        return clnCPFis4e;
    }

    public void setClnEstadoFis4e(String clnEstadoFis4e) {
        this.clnEstadoFis4e = clnEstadoFis4e;
    }

    public String getClnEstadoFis4e() {
        return clnEstadoFis4e;
    }

    public void setClnTipoClnFis(String clnTipoClnFis) {
        this.clnTipoClnFis = clnTipoClnFis;
    }

    public String getClnTipoClnFis() {
        return clnTipoClnFis;
    }

    public void setClnOrientFis(String clnOrientFis) {
        this.clnOrientFis = clnOrientFis;
    }

    public String getClnOrientFis() {
        return clnOrientFis;
    }

    public void setClnTipoClnFis4e(String clnTipoClnFis4e) {
        this.clnTipoClnFis4e = clnTipoClnFis4e;
    }

    public String getClnTipoClnFis4e() {
        return clnTipoClnFis4e;
    }

    public void setClnOrientFis4e(String clnOrientFis4e) {
        this.clnOrientFis4e = clnOrientFis4e;
    }

    public String getClnOrientFis4e() {
        return clnOrientFis4e;
    }

    public void setSttDescription(String sttDescription) {
        this.sttDescription = sttDescription;
    }

    public String getSttDescription() {
        return sttDescription;
    }

    public void setAuxAction(String auxAction) {
        this.auxAction = auxAction;
    }

    public String getAuxAction() {
        return auxAction;
    }
    public void setClnUsoCfdi(String clnUsoCfdi) {
        this.clnUsoCfdi = clnUsoCfdi;
    }

    public String getClnUsoCfdi() {
        return clnUsoCfdi;
    }
    public void setClnCveUsoCfdi(String clnCveUsoCfdi) {
        this.clnCveUsoCfdi = clnCveUsoCfdi;
    }

    public String getClnCveUsoCfdi() {
        return clnCveUsoCfdi;
    }
    public void setClndescription(String clndescription) {
        this.clndescription = clndescription;
    }

    public String getClndescription() {
        return clndescription;
    }
    public void setClnUsoCfdi4e(String clnUsoCfdi4e) {
        this.clnUsoCfdi4e = clnUsoCfdi4e;
    }

    public String getClnUsoCfdi4e() {
        return clnUsoCfdi4e;
    }
    public void setClndescription4e(String clndescription4e) {
        this.clndescription4e = clndescription4e;
    }

    public String getClndescription4e() {
        return clndescription4e;
    }
    public void setClnCveUsoCfdi4e(String clnCveUsoCfdi4e) {
        this.clnCveUsoCfdi4e = clnCveUsoCfdi4e;
    }

    public String getClnCveUsoCfdi4e() {
        return clnCveUsoCfdi4e;
    }
}
