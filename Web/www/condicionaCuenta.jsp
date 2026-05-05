<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/condicionaCuenta.do">
    <html:hidden property="axn"/>
    <html:hidden property="j2p"/>
    <html:hidden property="pgs"/>
    <div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="condicionaCuenta.title"/></strong></h2>
</div>
<div class="col-sm-12 col-centered ">
   <div class="box box-default">
        <div class="box-header with-border" >
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
                <div>
                </div>
            </div>
        </div>
        <div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);">
            <div class="form-group col-sm-4">
                <span><bean:message key="condicionaCuenta.cuenta"/></span>
                 <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                    <div class="input-group" style="width:100%; ">  
                        <html:text styleClass="input" property="cuenta" maxlength="10" style="width:90%"/>
                         <button class="boton" style="width:10%" onclick="fBtnEncuentraCuentaI(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
                         <span class="glyphicon glyphicon-search"></span>
                         </button>
                    </div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="condicionaCuenta.periodo"/></span>
                <html:text styleClass="input" property="periodo" maxlength="5" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="condicionaCuenta.motivo"/></span>
                        <html:select  property="motivo" styleClass="input"  style="width:100%">
                          <html:options collection="catConditionalMotive.motivo" property="ccmId" labelProperty="ccmDescription" />
                        </html:select>
            </div>
            <div class="form-group col-sm-12" align="right">
                 <button name="btnRetener" onclick="return fBtnValCuentas(this.form); " class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Condicionar"><i class="fa fa-exclamation-triangle" aria-hidden="true"></i></button>
            </div>
        </div>
    </div>
</div>
    
    <div align="center" class="error"><html:errors property="mensajeDeError"/></div>
    <logic:present name="cuentaCondicionada"><table align="center" border="0" width="800"><tr><td align="center"><bean:message key="condicionaCuenta.satisfactorio"/><bean:write name="cuentaCondicionada" scope="request"/></td></tr></table></logic:present>
</html:form>
<!--aqui termina el contenido de la pagina-->