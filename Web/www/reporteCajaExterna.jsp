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

<html:form method="post" action="/reporteCajaExterna.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="reporteCajaExterna.titulo"/></strong></h2>
</div>
<div class="col-sm-12 col-centered">
    <div class="box box-default">
        <!--aqui empiezan los filtros-->
        <div class="box-header with-border" >
            <h3 class="box-title"></h3>
        </div>
        <div class="box-body">
            <div class="form-group col-sm-4">
                &nbsp;
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="reporteCajaExterna.fechaCorte"/></span>
                <div class="input-group date datetimepicker" style="width:100%">
                    <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaCorte" readonly="true"/>
                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                </div>
            </div>
            <div class="form-group col-sm-12" align="right">
                <button data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="fReporteCajaExterna(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-cog"></span></button>
                </div>
            </div>
        </div>
    </div>
    </html:form>