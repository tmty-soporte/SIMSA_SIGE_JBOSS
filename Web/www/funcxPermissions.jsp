<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<html:form    method="post" action="/funcxPermissions.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

	<!DOCTYPE html>
		<logic:present name="alertaInsercion" scope="request">
		
		<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
		
		</logic:present>
		
		<div class="col-sm-12 col-centered ">
			<h2 class="text-center"><strong><bean:message key="FuncxPermissions.title"/></strong></h2>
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
			<!--aqui empiezan los filtros-->
			<div class="box-body">
				<div class="form-group col-sm-4">
					<span><bean:message key="FuncxPermissions.funid"/></span>
					<html:select style="width:100%"  styleClass="input" property="funcId" onchange="fDoGet('getSelect.do?axn=getFuncXPer&trg=permisoId&funId='+this.value)" >
       				<html:options collection="funcxPermiso.FUNCIONID" property="funId" labelProperty="funName" /></html:select>
       			</div>
       			<div class="form-group col-sm-4">
       				<span><bean:message key="FuncxPermissions.perid"/></span>
       				<html:select style="width:100%" styleClass="input" property="permisoId">
       				<html:options collection="funcxPermiso.PERMISOID" property="tperId" labelProperty="tperDescription"/></html:select>
       			</div>
       			<div class="form-group col-sm-4" align="right" style="margin-top:2%;">
	       			<button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find');">
	       			<span class="glyphicon glyphicon-cog"></span></button>
       			</div>
<!--aqui terminan los filtros-->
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
						<!--aqui empiezan los botones de edicion-->
						<div class="form-group col-sm-4">
							<button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form);return false;">
								<span class="glyphicon glyphicon-plus"></span></button>
							<button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form)">
								<span class="glyphicon glyphicon-trash"></span></button>
						</div>
						<!--aqui empieza el grid de resultados-->
						<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
							<thead>
								<tr class="headerGrid">
									<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
									<th><bean:message key="FuncxPermissions.funname"/></th>
									<th><bean:message key="FuncxPermissions.pername"/></th>
								</tr>
							</thead>
								<%	boolean toogle = false; %>
							<tbody>
								<logic:present name="tabla" scope="request">
									<logic:iterate name="tabla" id="reg" type="com.tecmty.db.bean.FuncPermissionsVO">
								<%	toogle = !toogle; %>
								<tr class="tableResults<%=toogle?0:1%>">
									<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="reg" property="pk"/></html:multibox></td>
									<td><bean:write name="reg" property="funName"/></td>
									<td><bean:write name="reg" property="tperDescription"/></td>
								</tr>
									</logic:iterate>
								</logic:present>
							</tbody>
						</table>
					<logic:present name="noDelete">
						<script type="text/javascript">
						ALERTAGENERALfP('<bean:write name="noDelete"/>');
						</script>
					</logic:present>
				</div>
			</div>
		</div>
	</div>
</html:form>
	