<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.tecmty.Constants"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

            <html:form method="post" action="/catestudiosocec.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="estudio.altaesc"/></strong></h2>
		<logic:notPresent name="busquedaAccount" scope="request">
			<jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.AccountsVO" scope="request"/>
		</logic:notPresent>
	</div>
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
			</div>
			<div class="box-body">
				<div class="form-group col-sm-12">
					<div class="form-group col-sm-4">
						<span><bean:message key="estudio.fecha"/></span>
						<% Date dNow = new Date(); out.println(Constants.DATE_FORMAT.format(dNow));%>
					</div>
					<logic:present name="existe" scope="request">
						<div class="form-group col-sm-4">
							<div class="error" style="margin-top:  20px; font-size:  16px;"><bean:message key="estudio.sinDictaminar"/></div>
						</div>
					</logic:present>
					<div class="form-group col-sm-4">
						<span><bean:message key="estudio.cuenta"/></span>
						<div class="input-group col-sm-12 col-lg-12" style="width:100%">
							<div class="input-group" style="width:100%; ">
								<html:text onkeydown="return onEnter(this.form, event);" styleClass="input" property="accId" style="width:90%;"/>
								<button style="width:10%;" data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaI(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
		                        	<span class="glyphicon glyphicon-search"></span></button>
		                  	</div>
		               	</div>
					</div>
				</div>
				<div class="form-group col-sm-12">
					<div class="form-group col-sm-4">
						<span><bean:message key="estudio.nombre"/></span>
						<bean:write name="busquedaAccount" property="nombre"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="estudio.direccion"/></span>
						<bean:write name="busquedaAccount" property="direccion"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="estudio.motivo"/></span>
						<html:select styleClass="input" property="sesMotive4e" style="width:100%">
							<html:options collection="estudio.motivo" property="key" labelProperty="value"/>
						</html:select>
					</div>
				</div>
				<div class="form-group col-sm-12">
					<div class="form-group col-sm-4">
						<span><bean:message key="estudio.estatus"/></span>
						<bean:message key="estudio.pendiente"/>
					</div>
				</div>
					<div class="form-group col-sm-12" align="right">
						<logic:notEmpty name="busquedaAccount" property="nombre">
							<button  data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" onclick="valCamposAltaInsp(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-floppy-disk"></span></button>
						</logic:notEmpty>
						<logic:empty name="busquedaAccount" property="nombre">
							<button name="botonGuardar" class="boton" disabled>
								<span class="glyphicon glyphicon-floppy-disk"></span></button>
						</logic:empty>
						<button class="boton" onclick="accId.value='';fBtnCancelaron(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-remove"></span></button>
					</div>
			</div>
		</div>
	</div>
</html:form>