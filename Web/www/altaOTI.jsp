<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ taglib uri="http://java.sun.com/jstl/xml" prefix="x"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/inspections.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <!--aqui empiezan los filtros-->

	<div class="col-sm-12 col-centered">
		<h2 class="text-center"><strong>Alta de Inspección</strong></h2>
	</div> 
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
				</div>
			</div>
			<div class="box-body" onkeypress="if(obtenTecla(event) == '13' )return false; else return true;">
			<logic:notPresent name="busquedaAccount" scope="request">
           <jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.InspectionsVO" scope="request"/>
            </logic:notPresent>
				<div class="form-group col-sm-4">
	 				<span><bean:message key="inspecciones.cuenta"/></span>
	 				<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
	 					<div class="input-group" style="width:100%; ">
	 					   <html:text maxlength="14" styleClass="input" property="accId" style="width:90%" onkeyup="fdeshabilitaAlta(this.form)" onkeypress="if(obtenTecla(event) == '13' ) return onEnter(event,this.form,this.name);"/>
		                    <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
		                    <span class="glyphicon glyphicon-search"> </span></button>
                        </div>
					</div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.folioSolicitud"/></span>
					<logic:present name="folioDisabled" scope="request">
		 				<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
		 					<div class="input-group" style="width:100%; ">
		 					   <html:text maxlength="14" styleClass="input" property="folId" style="width:90%" />
			                    <!--<button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="" onmouseover="" onmouseout=""> 
			                    <span class="glyphicon glyphicon-search"> </span></button>-->
	                        </div>
						</div>
					</logic:present>
					<logic:notPresent name="folioDisabled" scope="request">
						<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
		 					<div class="input-group" style="width:100%; ">
		 					   <html:text maxlength="14" styleClass="input" property="folId" style="width:90%" onkeyup="fdeshabilitaAlta(this.form)" onkeypress="return onEnter(event,this.form,this.name);"/>
			                    <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraFolio(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"> 
			                    <span class="glyphicon glyphicon-search"> </span></button>
	                        </div>
						</div>
					</logic:notPresent>
				</div>
				<div class="form-group col-sm-12"></div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.motivo"/></span>
					<html:select styleClass="input" property="anomaly4e" style="width:100%">
					<html:options collection="anomaliasAlta" property="anmId" labelProperty="anmDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.solicito"/></span>
					<html:text styleClass="input"  property="applicant4e" style="width:100%"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.atiende"/></span>
					<html:text styleClass="input"  property="attendant4e" style="width:100%"/>
				</div>
				<div class="form-group col-sm-12"></div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.titular"/></span> 
					<div style="width:100%"><bean:write name="busquedaAccount" property="clnName"/>
					<bean:write name="busquedaAccount" property="clnLname"/>
					<bean:write name="busquedaAccount" property="clnLname2"/></div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.direccion"/></span>
					<logic:notEmpty name="busquedaAccount" property="sttEquiv">
						<div style="width:100%"><bean:write name="busquedaAccount" property="sttEquiv"/>
						<bean:write name="busquedaAccount" property="lotStreet"/>
						<bean:write name="busquedaAccount" property="lotStreetNum"/>
						<bean:write name="busquedaAccount" property="lotIntNum"/>,
						Col. <bean:write name="busquedaAccount" property="rznName"/>,
						CP   <bean:write name="busquedaAccount" property="lotZipCode"/></div>
					</logic:notEmpty>
				</div>
				<div class="form-group col-sm-12"></div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.telefono"/></span>
					<div style="width:100%"><bean:write name="busquedaAccount" property="clnTel"/></div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.telefono2" /></span>
					<html:text styleClass="input"  property="tel24e" style="width:100%" />
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.celular"/></span>
					<html:text styleClass="input"  property="telCel4e" style="width:100%"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.localizacion"/></span>
					<logic:notEqual value="0" name="busquedaAccount" property="localization">
						<div style="width:100%"><bean:write name="busquedaAccount" property="localization"/></div>
					</logic:notEqual>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.subsistema"/></span>
					<div style="width:100%"><bean:write name="busquedaAccount" property="subName"/></div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.sector"/></span>
					<div style="width:100%"><bean:write name="busquedaAccount" property="secName"/></div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.diametro"/></span>
					<div style="width:100%"><bean:write name="busquedaAccount" property="dmtDescription"/></div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="inspecciones.tarifa"/></span>
					<div style="width:100%"><bean:write name="busquedaAccount" property="trfDescription"/></div>
				</div>
				
				<div class="form-group col-sm-12" align="right">
					<logic:notEmpty name="busquedaAccount" property="clnName">
						<button  data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" onclick="return valCamposAltaInsp(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-floppy-disk"></span></button>
					</logic:notEmpty>
					<logic:empty name="busquedaAccount" property="clnName">
						<button name="botonGuardar" class="boton" disabled>
						<span class="glyphicon glyphicon-floppy-disk"></span></button>
					</logic:empty>
					<button  data-toggle="tooltip" title="Cancelar" class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-remove"></span></button>
				</div>
				 <logic:present name="inspecciones.inspeccioneserror" scope="request">
 					 <div align="center" class="error"><span><html:errors property="inspecciones.inspeccioneserror"/></span></div>
 				</logic:present>
			</div>
		</div>
	</div>

</html:form>
