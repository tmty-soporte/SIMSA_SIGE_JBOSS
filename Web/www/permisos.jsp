<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<html:form method="post" action="/permisos.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<script type="text/javascript">
var band = false;
</script>
<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
		<logic:present name="alertaInsercion" scope="request">	
		<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
		</logic:present>
				
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="permisos.title"/></strong></h2>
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
					<span><bean:message key="permisos.rol"/></span>
					<html:select property="rolId" styleClass="input" style="width:100%" onchange="fDoGet('getSelect.do?axn=getModulos&trg=modId&rolId='+this.value); band=true;">
					<html:options collection="roles" property="rolId" labelProperty="rolName"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="permisos.modulo"/></span>
					<html:select property="modId" styleClass="input" style="width:100%" 
						onfocus="if(band){fDoGet('getSelect.do?axn=getPantallas&trg=scrId&rolId='+this.form.rolId.value+'&modId='+this.value);band = true;}" 
						onchange="fDoGet('getSelect.do?axn=getPantallas&trg=scrId&rolId='+this.form.rolId.value+'&modId='+this.value); band=true;" >
            		<html:options collection="modulos" property="modId" labelProperty="modName"/></html:select>
            	</div>
            	<div class="form-group col-sm-4">
            		<span><bean:message key="permisos.pantallas"/></span>
            		<html:select property="scrId" styleClass="input" style="width:100%" 
            			onfocus="if(band){fDoGet('getSelect.do?axn=getPermisos&trg=tperId&rolId='+this.form.rolId.value+'&modId='+this.form.modId.value+'&scrId='+this.value);band = false;}" 
            			onchange="fDoGet('getSelect.do?axn=getPermisos&trg=tperId&rolId='+this.form.rolId.value+'&modId='+this.form.modId.value+'&scrId='+this.value)">
            		<html:options collection="pantallas" property="scrId" labelProperty="scrTitle"/></html:select>
            	</div>
            	<div class="form-group col-sm-4">
            		<span><bean:message key="permisos.permiso"/></span>
            		<html:select property="tperId" styleClass="input" style="width:100%">
            		<html:options collection="permisos" property="tperId" labelProperty="tperDescription"/></html:select>
            	</div>
            	<div class="form-group col-sm-4">
            		<span><bean:message key="permisos.status"/></span>
            		<html:select property="status" styleClass="input" style="width:100%" >
            		<html:options collection="status" property="key" labelProperty="value"/></html:select>
            	</div>
            	<div class="form-group col-sm-12" align="right">
	            	<button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="buscar(this.form);">
	            		<span class="glyphicon glyphicon-cog"></span></button>
            	</div>
            </div>
		</div>
	</div>
	<div class="col-sm-12 col-centered ">
		<div class="box box-default">
			<div class="box-header with-border" >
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
					<button  data-toggle="tooltip" title="Agregar Rol" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fInsertar(this.form);return false;">
						<span class="glyphicon glyphicon-plus"></span></button>
					<button  data-toggle="tooltip" title="Editar Rol" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fEditar(this.form);return false;">
						<span class="glyphicon glyphicon-edit"></span></button>
					<button  data-toggle="tooltip" title="Borrar Permiso a Rol" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fEliminar(this.form);">
						<span class="glyphicon glyphicon-trash"></span></button>
					<button  data-toggle="tooltip" title="Asignar Permiso a Rol" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fAsignar(this.form);return false;">
                		<span class="glyphicon glyphicon-arrow-right"></span></button>
				</div>
					<!--aqui terminan los botones de edicion-->
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
								<th><bean:message key="permisos.rol"/></th>
								<th><bean:message key="permisos.status"/></th>
								<th><bean:message key="permisos.modulo"/></th>
								<th><bean:message key="permisos.pantallas"/></th>
								<th><bean:message key="permisos.permiso"/></th>
							</tr>
						</thead>
							<%	boolean toogle = false;%>
						<tbody>
						<logic:present name="tabla" scope="request">
						<logic:iterate name="tabla" id="permisos" type="com.tecmty.db.bean.PermisosVO">
						<%	toogle = !toogle; %>
							<tr class="tableResults<%=toogle?0:1%>">
								<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="permisos" property="modId"/>_<bean:write name="permisos" property="scrId"/>_<bean:write name="permisos" property="tperId"/>_<bean:write name="permisos" property="rolId"/></html:multibox></td>
								<td><bean:write name="permisos" property="rolName"/></td>
								<td><bean:write name="permisos" property="rolStatus"/></td>
								<td><bean:write name="permisos" property="modName"/></td>
								<td><bean:write name="permisos" property="scrTitle"/></td>
								<td><bean:write name="permisos" property="tperDescription"/></td>
							</tr>
						</logic:iterate></logic:present>
						</tbody>
					</table>
                                        </div>
				</div>
			</div>
		</div>
	</div>
</html:form>