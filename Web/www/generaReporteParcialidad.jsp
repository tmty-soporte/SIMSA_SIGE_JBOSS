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

<html:form method="post" action="/generaReporteParcialidad.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="generaReporteParcialidad.title"/></strong></h2>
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
        <div class="box-body"  >
            <div class="form-group col-sm-4">
                <span><bean:message key="generaReporteParcialidad.cuenta"/></span>
                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                    <div class="input-group" style="width:100%; ">
                        <html:text styleClass="input" style="width:90%" property="cuenta" onkeypress="return submitUser(event, document.forms[0]);"/>
                        <button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaFind(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;">
                            <span class="glyphicon glyphicon-search"></span>
                        </button>
                    </div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="generaReporteParcialidad.parcialidad"/></span>
                <html:text styleClass="input" property="parcialidad"  style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="generaReporteParcialidad.estatus"/></span>
                <html:select styleClass="input" property="estatus" style="width:100%">
                <html:options collection="generaReporteParcialidad.ESTATUS" property="estatus" labelProperty="descripcion"/>
                </html:select>
            </div>
            <div class="form-group col-sm-12" align="right">
                <button name="btnBuscar" onclick="return fParcialidad(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Ejecutar"><span class="glyphicon glyphicon-cog"></span></button>
            </div>
        </div>
    </div>
</div>

<div align="center" class="error"><html:errors property="mensajeDeError"/></div>
<logic:present name="traspasado"> <div style="width:100%" align="center"><bean:message key="cancelar.traspasado"/><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="traspasado"  scope="request"/></fmt:formatNumber></div></logic:present>
<logic:present name="cancelado"> <div style="width:100%" align="center"><bean:message key="cancelar.cancelado"/><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="cancelado"  scope="request"/></fmt:formatNumber></div></logic:present>
</html:form>
<!--aqui termina el contenido de la pagina-->