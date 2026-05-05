<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ taglib uri="http://java.sun.com/jstl/xml" prefix="x"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/micromedicion.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <!--aqui empiezan los filtros-->
            <logic:notPresent name="busquedaAccount" scope="request">
         	  <jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.MicromedicionVO" scope="request"/>
            </logic:notPresent>
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="micromedicion.altaOTM"/></strong></h2>
	</div> 
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
				</div>
			</div>
			<div class="box-body">
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.cuenta"/></span><br>
					<div class="input-group col-sm-12 col-lg-12" style="width:100%;">
               	 	<div class="input-group" style="width:100%;">
               	 		<html:text styleClass="input" property="accId" style="width:90%" onkeyup="deshabilitaAlta(this.form)" onkeypress="onEnter(this.form,this.name);if(obtenTecla(event)=='13')return false;" maxlength="14"/>
               	 		<button data-toggle="tooltip" title="Encontrar" style="width:10%;" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
               	 		<span class="glyphicon glyphicon-search"></span></button>
               	 	</div>
               	 	</div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.anomalia"/></span>
					<html:select onchange="verificaBajaExtravio(this.form)"  styleClass="input" property="anomaly4e" style="width:100%">
					<html:options collection="anomaliasInsert.ANMID" property="anmId" labelProperty="anmDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.trabajo"/></span>
					<html:select styleClass="input" property="trabajo4e" style="width:100%">
					<html:options collection="trabajoInsert.TRBIDALTA" property="jobId" labelProperty="jobDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.titular"/></span>
					<bean:write name="busquedaAccount" property="titular"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.direccion"/></span>
					<bean:write name="busquedaAccount" property="adress"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.localizacion"/></span>
					<logic:notEqual value="0" name="busquedaAccount" property="localization">
					<bean:write name="busquedaAccount" property="localization"/></logic:notEqual>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.tarifa"/></span>
					<bean:write name="busquedaAccount" property="trfDescription"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.lecturaAnterior"/></span>
					<logic:notEqual value="0.0" name="busquedaAccount" property="lecturaAnterior">
					<bean:write name="busquedaAccount" property="lecturaAnterior"/></logic:notEqual>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.medidor"/></span>
					<bean:write name="busquedaAccount" property="accMetId"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.marca"/></span>
					<bean:write name="busquedaAccount" property="accMbrDescription"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.diametro"/></span>
					<bean:write name="busquedaAccount" property="accDmtDescription"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.fechaInstalacion"/></span>
					<bean:write name="busquedaAccount" property="instalationDateViewString"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.fechaLectura"/></span>
					<bean:write name="busquedaAccount" property="lectDateString"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.lecturaActual"/></span>
					<logic:notEqual value="0.0" name="busquedaAccount" property="lecturaActual">
					<bean:write name="busquedaAccount" property="lecturaActual"/></logic:notEqual>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.consumoPromedio"/></span>
					<logic:notEqual value="0" name="busquedaAccount" property="averageConsumption">
					<bean:write name="busquedaAccount" property="averageConsumption"/></logic:notEqual>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.mesesAdeudo"/></span>
					<logic:notEmpty name="busquedaAccount" property="titular">
					<bean:write name="busquedaAccount" property="dueMonths"/></logic:notEmpty>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.origen"/></span>
					<bean:write name="session.user" property="depName"/>
				</div>
				<div class="form-group col-sm-12" align="right">
					<logic:notEmpty name="busquedaAccount" property="titular">
						<button data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" onclick="valCamposAltaMicro(this.form,'<%=String.valueOf(com.tecmty.Constants.ANOMALIA_BAJA_POR_EXTRAVIO_CAT_ANOMALIES)%>','<%=com.tecmty.Constants.JOBID_CAMBIO_MED%>');return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-floppy-disk"></span></button>
					</logic:notEmpty>
					<logic:empty name="busquedaAccount" property="titular"> 
						<button data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" disabled>
						<span class="glyphicon glyphicon-floppy-disk"></span></button>
					</logic:empty>
					<button  data-toggle="tooltip" title="Cancelar"  class="boton" onclick="accId.value='';fBtnCancelarAlta(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-remove"></span></button>
				</div>
			</div>
		</div>
	</div>
	<logic:present name="micromedicion.insercionerror" scope="request">
		 <div align="center" class="error"><html:errors property="micromedicion.insercionerror"/></div>
	</logic:present>
	<logic:present name="automaticFind">
		<script type="text/javascript">
			findAutomatic(document.forms[0]);
		</script>
	</logic:present>
</html:form>