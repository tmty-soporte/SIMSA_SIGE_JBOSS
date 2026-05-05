<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ page import="com.tecmty.bc.UserSession"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.LinkedHashMap"%>
<%@ page errorPage="/error.jsp"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.tecmty.db.bean.ConnectorVO"%>
<%@ page import="com.tecmty.db.DataAccessObject"%>
<%@ page import="java.sql.SQLException"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<%
	//Scriplets de inicialicazion 
	
	List themes = (List) session.getAttribute("ALL_THEMES");
	String theme = (String) session.getAttribute("ACTIVE_SKIN");
%>

<h1 style="text-align: center;">SETTINGS</h1>
	
<%
//scriplet de validacion de pe
UserSession permisos  = (UserSession)  session.getAttribute("session.user");
session.setAttribute("permisoSettings", permisos.getPermisos("settings.do"));
%>
<logic:iterate id="permiso" name="permisoSettings">
<!-- Permission Check -->
<logic:notEqual value="settings.do:viewSettings:settings.todo" name="permiso">
 	<p>ayylmao</p>
</logic:notEqual>
<logic:equal value="settings.do:viewSettings:settings.todo" name="permiso">
	<!-- content after validating user -->
	<html:form method="post" action="/settings">
	    <html:hidden property="axn" value="loadsettings"/>
	    <html:hidden property="theme" value=""/>
	    <div id="error">
	      <div align="center" class="error"><html:errors/></div>
	    </div>
		<!DOCTYPE html>			
		<h4 style="text-align: center;">Aqui podra seleccionar varias opciones relacionadas a la applicacion</h4>
		
		<div class="box box-default" style="text-align: center; margin-bottom: 0;">
			<div class="box-header with-border">
				<h3 class="box-title">Seleccion de Tema Activo:</h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="" data-original-title="Minimizar">
						<i class="fa fa-minus"></i>
					</button>
				</div>
			</div>
			
			<div class="box-body">
				<logic:present scope="session" name="ALL_THEMES">
					<logic:iterate name="ALL_THEMES" id="listMsgId">
						<button type="button" style="background-color: <bean:write name='listMsgId' property='STYLE_COLOR'/>; color: #fff;" 
						onclick="updateTheme(this.form,'<bean:write name='listMsgId' property='SKIN_NAME'/>', '<%=theme%>')">
							<bean:write name="listMsgId" property="DISPLAY_NAME"/>
						</button>
					</logic:iterate>			
				</logic:present>
				<logic:notPresent scope="session" name="ALL_THEMES">
					<p style="color: red;">Themes are not loaded, please contact System Administrators.</p>
				</logic:notPresent>
			</div>
		</div>
		
	</html:form>
			
	 <html:form method="post" action="/changepass">
	     <html:hidden property="axn" value="cambiopass"/>
	     <div id="error">
	       <div align="center" class="error"><html:errors/></div>
	     </div>
	<!DOCTYPE html>
	
	<div class="box box-default" style="margin-bottom: 0;">
		<div class="box-header with-border" style="text-align: center;">
			<h3 class="box-title"><bean:message key="changepass.title"/></h3>
			<div class="box-tools pull-right">
				<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="" data-original-title="Minimizar">
					<i class="fa fa-minus"></i>
				</button>
			</div>
		</div>
		<div class="box-body">
			<div class="form-group col-sm-offset-2 col-sm-3">
				<span><bean:message key="changepass.passwd"/></span>
			</div>
			<div class="form-group col-sm-7">
				<html:password styleId="passA" style="width: 210px" styleClass="input" property="passwd"/>
			</div>
			
			<div class="form-group col-sm-offset-2 col-sm-3">
				<span><bean:message key="changepass.newpasswd"/></span>
			</div>
			<div class="form-group col-sm-7">
				<html:password styleId="passB" style="width: 210px" styleClass="input" property="newpasswd"/>
			</div>
			
			<div class="form-group col-sm-offset-2 col-sm-3">
				<span><bean:message key="changepass.confirmpasswd"/></span>
			</div>
			<div class="form-group col-sm-7">
				<html:password styleId="passC" style="width: 210px" styleClass="input" property="confirmpasswd"/>
			</div>
				
			<div class="form-group col-sm-offset-2 col-sm-3">
				<input type="checkbox" style="vertical-align: middle; margin: 0;" id="cb" onclick="togglePwdVis()"><label for="cb">Show Password</label>
			</div>
			
			<div class="form-group col-sm-10" align="right">
                                <!-- Cambiar Contrasena -->
				<button data-toggle="tooltip" title="Cambiar Contraseña" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fValida(this.form)">
					<span class="fa fa-upload"></span>
				</button>
			</div>
		</div>
	</div>
	</html:form>
</logic:equal>
</logic:iterate>

	




