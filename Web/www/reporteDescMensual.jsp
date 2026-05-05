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

<html:form method="post" action="/reporteDescMensual.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="reporteDescMensual.titulo"/></strong></h2>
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
            <div class="form-group col-sm-8">
                <span style="float: left; width: 100%">Fecha:</span>
                <div class="input-group date datetimepicker1" style="width: 50%; float: left;">
                   <span class="input-group-addon" style="font-size: 11px; width: 15%; background-color:white;"><bean:message key="reporteDescMensual.fechaInicio"/></span>
                   <html:text  style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control" property="fechaInicial" readonly="true"/>
                   <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
               </div>
               <div class="input-group date datetimepicker2">
                <span class="input-group-addon" style="font-size: 11px;"><bean:message key="reporteDescMensual.fechaFin"/></span>
                <html:text style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control" property="fechaFinal" readonly="true"/>
                <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
            </div>
        </div>
        <div class="form-group col-sm-4">
            <span><bean:message key="reporteDescMensual.tarifa"/>:</span>
            <html:select property="rteId" styleClass="input" style="width:100%" onkeypress="return submitUser(event, document.forms[0]);">
            <html:options collection="rates" property="rteId" labelProperty="rteDescription"/>
            </html:select>
        </div>
        <div class="form-group col-sm-12" align="right">
            <button name="btnBuscar" onclick="fReporteDescMensual(this.form); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Buscar">
                <span class="glyphicon glyphicon-cog"></span>
            </button>
        </div>
    </div>
</div>
</div>
<!--aqui terminan los filtros-->
<br>
<div align="center" class="error"><html:errors property="mensajeDeError"/></div>
<br>
<!--aqui empiezan los resultados-->
<!--aqui terminan los resultados-->
</html:form>
<script type="text/javascript">
    function valor(){
        ALERTAGENERAL('#tipoReporte'.options['#tipoReporte'.selectedIndex].value);



    }
</script>
