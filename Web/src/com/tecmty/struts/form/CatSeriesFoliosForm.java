package com.tecmty.struts.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;


public class CatSeriesFoliosForm  extends FormBase {

    private static Log log = LogFactory.getLog(CatColoniasForm.class);

    /**Reset all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     */
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        super.reset(mapping, request);
        sfId4e= null;
        sfNomSerie4e = null;
        sfAñoAprobacion4e = null;
        sfNumCertificado4e = null;
        sfEstatus4e = null;
        sfInvSys4e = null;
        sfIniFolio4e = null;
        sfFinFolio4e = null;
        sfNumAprobacion4e = null;
        sfPathCert4e = null;
        sfPathKey4e = null;
        sfPwdKey4e = null;
        sfFolioNext4e=null;
        sfUpdateDisable4e=null;
        sfValMax4e=null;
        sfCbStatus=null;
        setAxn(null);
    }
    
    /**Validate all properties to their default values.
     * @param mapping The ActionMapping used to select this instance.
     * @param request The HTTP Request we are processing.
     * @return ActionErrors A list of all errors found.
     */
    public ActionErrors validate(ActionMapping mapping, 
                                 HttpServletRequest request) {
        return super.validate(mapping, request);
    }
    private String sfId4e;
    private String sfNomSerie4e;
    private String sfAñoAprobacion4e;
    private String sfNumCertificado4e;
    private String sfNumAprobacion4e;
    private String sfEstatus4e;
    private String sfInvSys4e;
    private String sfInvSysDesc4e;
    private String sfIniFolio4e;
    private String sfFinFolio4e;
    private String sfPathCert4e;
    private String sfPathKey4e;
    private String sfPwdKey4e;
    private String sfFolioNext4e;
    private String sfUpdateDisable4e;
    private String sfValMax4e;
    private String sfCbStatus;
    
    
    private String sfId;
    private String sfNomSerie;
    private String sfAñoAprobacion;
    private String sfNumCertificado;
    private String sfNumAprobacion;
    private String sfEstatus;
    private String sfInvSys;
    private String sfIniFolio;
    private String sfFinFolio;
    private String sfPathCert;
    private String sfPathKey;
    private String sfPwdKey;
    private String sfInvSysDesc;
    private String[] cbIdTmp;
    
    
    public CatSeriesFoliosForm() {
    }


    public void setSfNomSerie(String sfNomSerie) {
        this.sfNomSerie = sfNomSerie;
    }

    public String getSfNomSerie() {
        return sfNomSerie;
    }

    public void setSfAñoAprobacion(String sfAñoAprobacion) {
        this.sfAñoAprobacion = sfAñoAprobacion;
    }

    public String getSfAñoAprobacion() {
        return sfAñoAprobacion;
    }

    public void setSfNumCertificado(String sfNumCertificado) {
        this.sfNumCertificado = sfNumCertificado;
    }

    public String getSfNumCertificado() {
        return sfNumCertificado;
    }

    public void setSfNumAprobacion(String sfNumAprobacion) {
        this.sfNumAprobacion = sfNumAprobacion;
    }

    public String getSfNumAprobacion() {
        return sfNumAprobacion;
    }

    public void setSfEstatus(String sfEstatus) {
        this.sfEstatus = sfEstatus;
    }

    public String getSfEstatus() {
        return sfEstatus;
    }

    public void setSfNomSerie4e(String sfNomSerie4e) {
        this.sfNomSerie4e = sfNomSerie4e;
    }

    public String getSfNomSerie4e() {
        return sfNomSerie4e;
    }

    public void setSfNumCertificado4e(String sfNumCertificado4e) {
        this.sfNumCertificado4e = sfNumCertificado4e;
    }

    public String getSfNumCertificado4e() {
        return sfNumCertificado4e;
    }

    public void setSfEstatus4e(String sfEstatus4e) {
        this.sfEstatus4e = sfEstatus4e;
    }

    public String getSfEstatus4e() {
        return sfEstatus4e;
    }

    public void setSfInvSys4e(String sfInvSys4e) {
        this.sfInvSys4e = sfInvSys4e;
    }

    public String getSfInvSys4e() {
        return sfInvSys4e;
    }

    public void setSfInvSys(String sfInvSys) {
        this.sfInvSys = sfInvSys;
    }

    public String getSfInvSys() {
        return sfInvSys;
    }

    public void setSfIniFolio4e(String sfIniFolio4e) {
        this.sfIniFolio4e = sfIniFolio4e;
    }

    public String getSfIniFolio4e() {
        return sfIniFolio4e;
    }

    public void setSfFinFolio4e(String sfFinFolio4e) {
        this.sfFinFolio4e = sfFinFolio4e;
    }

    public String getSfFinFolio4e() {
        return sfFinFolio4e;
    }

    public void setSfIniFolio(String sfIniFolio) {
        this.sfIniFolio = sfIniFolio;
    }

    public String getSfIniFolio() {
        return sfIniFolio;
    }

    public void setSfFinFolio(String sfFinFolio) {
        this.sfFinFolio = sfFinFolio;
    }

    public String getSfFinFolio() {
        return sfFinFolio;
    }

    public void setSfId4e(String sfId4e) {
        this.sfId4e = sfId4e;
    }

    public String getSfId4e() {
        return sfId4e;
    }

    public void setSfId(String sfId) {
        this.sfId = sfId;
    }
    public String getSfId() {
        return sfId;
    }
    public void setCbIdTmp(String[] cbIdTmp) {
        this.cbIdTmp = cbIdTmp;
    }
    public String[] getCbIdTmp() {
        return cbIdTmp;
    }

    public void setSfAñoAprobacion4e(String sfAñoAprobacion4e) {
        this.sfAñoAprobacion4e = sfAñoAprobacion4e;
    }

    public String getSfAñoAprobacion4e() {
        return sfAñoAprobacion4e;
    }

    public void setSfNumAprobacion4e(String sfNumAprobacion4e) {
        this.sfNumAprobacion4e = sfNumAprobacion4e;
    }

    public String getSfNumAprobacion4e() {
        return sfNumAprobacion4e;
    }

    public void setSfPathCert4e(String sfPathCert4e) {
        this.sfPathCert4e = sfPathCert4e;
    }

    public String getSfPathCert4e() {
        return sfPathCert4e;
    }

    public void setSfPathKey4e(String sfPathKey4e) {
        this.sfPathKey4e = sfPathKey4e;
    }

    public String getSfPathKey4e() {
        return sfPathKey4e;
    }

    public void setSfPwdKey4e(String sfPwdKey4e) {
        this.sfPwdKey4e = sfPwdKey4e;
    }

    public String getSfPwdKey4e() {
        return sfPwdKey4e;
    }

    public void setSfPathCert(String sfPathCert) {
        this.sfPathCert = sfPathCert;
    }

    public String getSfPathCert() {
        return sfPathCert;
    }

    public void setSfPathKey(String sfPathKey) {
        this.sfPathKey = sfPathKey;
    }

    public String getSfPathKey() {
        return sfPathKey;
    }

    public void setSfPwdKey(String sfPwdKey) {
        this.sfPwdKey = sfPwdKey;
    }

    public String getSfPwdKey() {
        return sfPwdKey;
    }

    public void setSfInvSysDesc4e(String sfInvSysDesc4e) {
        this.sfInvSysDesc4e = sfInvSysDesc4e;
    }

    public String getSfInvSysDesc4e() {
        return sfInvSysDesc4e;
    }

    public void setSfInvSysDesc(String sfInvSysDesc) {
        this.sfInvSysDesc = sfInvSysDesc;
    }

    public String getSfInvSysDesc() {
        return sfInvSysDesc;
    }

    public void setSfFolioNext4e(String sfFolioNext4e) {
        this.sfFolioNext4e = sfFolioNext4e;
    }

    public String getSfFolioNext4e() {
        return sfFolioNext4e;
    }

    public void setSfUpdateDisable4e(String sfUpdateDisable4e) {
        this.sfUpdateDisable4e = sfUpdateDisable4e;
    }

    public String getSfUpdateDisable4e() {
        return sfUpdateDisable4e;
    }

    public void setSfValMax4e(String sfValMax4e) {
        this.sfValMax4e = sfValMax4e;
    }

    public String getSfValMax4e() {
        return sfValMax4e;
    }

    public void setSfCbStatus(String sfCbStatus) {
        this.sfCbStatus = sfCbStatus;
    }

    public String getSfCbStatus() {
        return sfCbStatus;
    }
}
