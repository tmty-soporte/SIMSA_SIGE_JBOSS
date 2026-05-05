<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/user.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<logic:present name="correcto">
<script language="javaScript" type="text/javascript">
     //alert("entre");
     //alert(this.form.modId.value);
     fAlertCorrecto(document.forms[0]);

 </script>
</logic:present>
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="usuarios.title"/></strong></h2>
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
				<span><bean:message key="usuarios.id"/></span>
				<html:text styleClass="input" style="width:100%" property="userId"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.nombre"/></span>
				<html:text styleClass="input" style="width:100%" property="nombre"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.apPaterno"/></span>
				<html:text styleClass="input" style="width:100%" property="apPaterno"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.apMaterno"/></span>
				<html:text styleClass="input" style="width:100%" property="apMaterno"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.status"/></span>
				<html:select  style="width:100%" property="status" styleClass="input"><html:options collection="statusCombo" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.statusAp"/></span>
				<html:select style="width:100%" property="statusAplicacion" styleClass="input">
				<html:options collection="statusAppCombo" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.tituloTrabajo"/></span>
				<html:select  style="width:100%" property="tituloTrabajo" styleClass="input">
				<html:options collection="tituloTrabajoCombo" property="jobTitleId" labelProperty="jobTitleName"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.departamento"/></span>
				<html:select  style="width:100%" property="departamento" styleClass="input">
				<html:options collection="departamentoCombo" property="deptoId" labelProperty="deptoName"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.tipoEmpleado"/></span>
				<html:select  style="width:100%" property="tipoEmpleado" styleClass="input">
				<html:options collection="tipoEmpleadoCombo" property="paymentFreqId" labelProperty="empType"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="usuarios.rol"/></span>
				<html:select  style="width:100%" property="rolId" styleClass="input">
				<html:options collection="rolCombo" property="rolId" labelProperty="rolName"/></html:select>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button  data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="return fBtnSubmit(this.form,'find');" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-cog"></span></button>
				</div>
			</div>
		</div>
	</div>
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
			<div class="box-header with-border">
				<div class="box-body">
					<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
					if(keyPage != null){
					Pager pager = (Pager)session.getAttribute(keyPage);
					if(pager != null && pager.getNumPages() > 0){
					request.setAttribute("tabla",pager.getPage());
				}
			}%>
                 <div class="table-responsive">       
			<div class="form-group col-sm-4">
				<button  data-toggle="tooltip" title="Agregar Usuario" name="btnAgregar" onclick="return fInsertar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-plus"></span></button>
					<button  data-toggle="tooltip" title="Editar Usuario" name="btnEditar" onclick="return fEditar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-edit"></span></button>
						<button  data-toggle="tooltip" title="Asignar Rol a Usuario" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fAsignar(this.form);return false;">
							<span class="glyphicon glyphicon-arrow-right"></span></button>
							<button  data-toggle="tooltip" title="Eliminar Rol"  name="btnBorrar" onclick="return fBorrar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-trash"></span></button>
							</div>
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr class="headerGrid">
										<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
										<th><bean:message key="usuarios.id"/></th>
										<th><bean:message key="usuarios.nombre"/></th>
										<th><bean:message key="usuarios.password"/></th>
										<th><bean:message key="usuarios.status"/></th>
										<th><bean:message key="usuarios.mail"/></th>
										<th><bean:message key="usuarios.statusAp"/></th>
										<th><bean:message key="usuarios.tituloTrabajo"/></th>
										<th><bean:message key="usuarios.departamento"/></th>
										<th><bean:message key="usuarios.tipoEmpleado"/></th>
										<th><bean:message key="usuarios.rol"/></th>
										
										<%-- <th><bean:message key="userxroles.status"/><th> --%>
										</tr>
									</thead>
									<%	boolean toogle = false;%>
									<tbody>	
										<logic:present name="tabla" scope="request">
										<logic:iterate name="tabla" id="usuario" type="com.tecmty.db.bean.UsersVO">
										<%	toogle = !toogle;%>	
										<tr class="tableResults<%=toogle?0:1%>">
											<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="usuario" property="userId"/>_<bean:write name="usuario" property="rolId"/></html:multibox></td>
											<td><bean:write name="usuario" property="userId"/></td>
											<td style=" white-space: unset;"><bean:write name="usuario" property="name"/>&nbsp;<bean:write name="usuario" property="lastName1"/>&nbsp;<bean:write name="usuario" property="lastName2"/></td>
											<td><bean:write name="usuario" property="password"/></td>
											<td><%String status = "";
											if(com.tecmty.Constants.ACTIVO.equals(usuario.getStatus())){
											status = com.tecmty.Constants.ACTIV;
										}
										if(com.tecmty.Constants.INACTIVO_B.equals(usuario.getStatus())){
										status = com.tecmty.Constants.INACTIV;
									}%>
									<%=status%></td>
									<td><bean:write name="usuario" property="email"/></td>
									<td><%String appStatus = "";
									if(com.tecmty.Constants.ACTIVO.equals(usuario.getAppStatus())){
									appStatus = com.tecmty.Constants.ACTIV;
								}
								if(com.tecmty.Constants.INACTIVO.equals(usuario.getAppStatus())){
								appStatus = com.tecmty.Constants.INACTIV;
							}%>
							<%=appStatus%></td>
							<td style=" white-space: unset;"><bean:write name="usuario" property="jobTitle"/></td>
							<td><bean:write name="usuario" property="department"/></td>
							<td><bean:write name="usuario" property="empType"/></td>
							<td><bean:write name="usuario" property="rolName"/></td>
							
						</tr>
					</logic:iterate>
				</logic:present>
			</tbody>
		</table>
                </div>
	</div>
</div>
</div>
</div>
<logic:present name="usuarioRegistrado" scope="request">
<script type="text/javascript">
	ALERTAGENERAL('<bean:write name="usuarioRegistrado"/>');
</script>
</logic:present>
</html:form>