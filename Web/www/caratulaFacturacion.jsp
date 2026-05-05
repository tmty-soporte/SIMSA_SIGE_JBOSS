<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<table width="100%" style="height:100%"><tr><td align="center">
<html:form method="post" action="/caratulaFact.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="bandera"/>
<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
		<logic:present name="alertaInsercion" scope="request">
		
		<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
		
		</logic:present>
		
		<div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="carFact.titulo"/></strong></h2>
        </div> 
        <div class="col-sm-12 col-centered">
	        	<div class="box box-default">
	        	<!--aqui empiezan los filtros-->
						<div class="box-header with-border" >
							<h3 class="box-title"></h3>
							<div class="box-tools pull-right">
							</div>
						</div>
						
						<div class="box-body">
							<div class="form-group col-sm-4">
								<span><bean:message key="carFact.subsistema"/></span>
								<html:select styleClass="input" property="subsistema"  style="width:100%">
								<html:options collection="subsistema.CARATULAFAC" property="subId" labelProperty="subName"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="carFact.sector"/></span>
								<html:select styleClass="input" property="sector"  style="width:100%"> 
                                <html:options collection="sectores.CARATULAFAC" property="secId" labelProperty="secName"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="carFact.periodo"/></span>
								 <html:text maxlength="6" styleClass="input" property="periodo" style="width:100%; "/>
							</div>
							<div class="form-group col-sm-12" align="right">
								<span><bean:message key="carFact.caratula"/> </span>
				                <button data-toggle="tooltip" title="Caratula de Facturacion" name="botCar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fImprimirCaratula(this.form); return false;">
                				    <span class="glyphicon glyphicon-print"></span></button> 
                				<span>     <bean:message key="carFact.detalle"/> </span>
				                <button data-toggle="tooltip" title="Detalle Anomalía Por Lecturista" name="botDet" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fImprimirDetalle(this.form); return false;">
				                    <span class="glyphicon glyphicon-print"></span></button>
							</div>
						</div>
					</div>
				</div>
<!--aqui terminan los filtros-->
<logic:present name="carfac.alerta" scope="request">
	<logic:equal name="carfac.alerta" value="No Hay Datos Disponibles Para El Subistema y Sector Solicitado" scope="request">
		<script type="text/javascript">
		ALERTAGENERAL('<bean:write name="carfac.alerta"/>');
		</script>
	</logic:equal>
</logic:present>
</html:form>