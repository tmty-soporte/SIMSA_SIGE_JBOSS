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

            <html:form method="post" action="/reporteCorteUbicacion.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="reporteCorteUbicacion.titulo"/></strong></h2>
	</div> 
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
			</div>
			<div class="box-body">
					<div class="form-group col-sm-4">
						<span><bean:message key="reporteCorteUbicacion.ubicacion"/></span>
						<html:select styleClass="input" property="paylocId" style="width:100%">
							<html:options collection="ubicacion.LOCID" property="paylocId" labelProperty="paylocDescription"/>
						</html:select>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="reporteCorteCajera.fechaCorte"/></span>
						<div class="input-group date" id="datepicker1" style="width:100%">
							<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaCorte"/>
						  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
						</div>
					</div>
					<div class="form-group col-sm-12" align="right">
						<button  data-toggle="tooltip" title="Genera Reporte" name="btnBuscar" onclick="fCortesUbicacion(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-cog"></span></button>
					</div>
				</div>
			</div>
		</div>
	</html:form>