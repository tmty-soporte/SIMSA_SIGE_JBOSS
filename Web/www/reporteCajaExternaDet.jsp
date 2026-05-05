<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/reporteCajaExternaDet.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="reporteCajaExternaDet.titulo"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered">
    <div class="box box-default">
        <!--aqui empiezan los filtros-->
        <div class="box-header with-border" >
            <h3 class="box-title"></h3>
        </div>
        <div class="box-body">
            <div class="form-group col-sm-4">
                <span><bean:message key="reporteCajaExternaDet.ubicacion"/></span>
                <html:select styleClass="input" property="storeId" style="width:100%">
                <html:options collection="cajaExternaDet.STOREID" property="storeId" labelProperty="storeDescription"/>
                </html:select>
            </div>
            <div class="form-group col-sm-4">
                <span style="float: left; width: 100%">Fecha:</span>
                <div class="input-group date datetimepicker1" style="width: 100%">
                    <span class="input-group-addon" style="font-size: 11px;"><bean:message key="reporteCajaExternaDet.fechaInicio"/></span>
                    <html:text style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="fechaInicio" readonly="true"/>
                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span style="float: left; width: 100%"><br></span>
                <div class="input-group date datetimepicker2" style="width: 100%">
                    <span class="input-group-addon" style="font-size: 11px;"><bean:message key="reporteCajaExternaDet.fechaFinal"/></span>
                    <html:text style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="fechaFinal" readonly="true"/>
                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="reporteCajaExternaDet.tarifa"/></span>
                <html:select styleClass="input" property="rteId" style="width:100%">
                <html:options collection="cajaExternaDet.RTEID" property="rteId" labelProperty="rteDescription"/>
                </html:select>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="reporteCajaExternaDet.pago"/></span>
                <html:select styleClass="input" property="tipoPago" style="width:100%">
                <html:options collection="tipoPago" property="key" labelProperty="value"/>
                </html:select>
            </div>
            <div class="form-group col-sm-12" align="right">
                <button  data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="fReporteCajaExternaDet(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-cog"></span></button>
                </div>
            </div>
        </div>
    </div>
    </html:form>
    