<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/catconceptos.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>

<logic:present name="CatConceptosValidacion" scope="request">
<script type="text/javascript">
	ALERTAGENERAL('<bean:write name="CatConceptosValidacion" scope="request"/>');
</script>
</logic:present>

<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="CatConceptos.title"/></strong></h2>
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
		
		<div class="box-body" onkeypress="submitUser(event, document.forms[0]);" >
			<div class="form-group col-sm-4">
				<span><bean:message key="CatConceptos.congid"/></span>
				<html:select style="width:100%" property="congId" styleClass="input">
				<html:options collection="congId.INS" property="congId" labelProperty="congDescription"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="CatConceptos.description"/></span>
				<html:text style="width:100%" styleId="DescConceptos" styleClass="input" property="conDescription"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="CatConceptos.estatus"/></span>
				<html:select property="conStatus" styleClass="input" style="width:100%">
				<html:options collection="catconceptos.tipoStatus" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span>Unidad de Conceptos</span>
				<html:select property="unitId" styleClass="input" style="width:100%">
				<html:options collection="unit.descriptionedit" property="unitId" labelProperty="unitDescription"/></html:select>
			</div>
			
			
			
			<div class="form-group col-sm-4">
				<span>Factura por bloque</span>
				<html:select property="billingBlockFlag" styleClass="input" style="width:100%">
				<html:options collection="catconceptos.bloque" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button data-toggle="tooltip" title="Buscar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fBtnValidaBusqueda(this.form))fBtnSubmit(this.form,'find');">
					<span class="glyphicon glyphicon-cog"></span>
				</button>
			</div>
		</div>
	</div>
</div><div class="col-sm-12 col-centered ">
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
			<button class="boton" data-toggle="tooltip" title="Agregar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form);return false;">
				<span class="glyphicon glyphicon-plus"></span></button>
				<button class="boton" data-toggle="tooltip" title="Borrar"  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form); return false;">
					<span class="glyphicon glyphicon-trash"></span></button>
					<button class="boton" data-toggle="tooltip" title="Editar"  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form);return false;">
						<span class="glyphicon glyphicon-edit"></span></button>
						<!-- <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnReplicar(this.form);return false;"><img src="img/botongenerar1.gif" border="0" alt="Replicar"></button> -->
					</div>
					
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
								<th><bean:message key="CatConceptos.congid"/></th>
								<th><bean:message key="CatConceptos.description"/></th>
								<th><bean:message key="CatConceptos.estatus"/></th>
								<th>Factura  Bloque</th>
								<th>Unidad de Medida</th>
							</tr>
						</thead>
						<%	boolean toogle = false;%>
						<tbody>
							<logic:present name="tabla" scope="request">
							<logic:iterate name="tabla" id="catconceptos" type="com.tecmty.db.bean.CatConceptsVO">
							<%	toogle = !toogle;%>	
							<tr class="tableResults<%=toogle?0:1%>">
								<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="catconceptos" property="pk"/></html:multibox></td>
								<td><bean:write name="catconceptos" property="congDescription"/></td>
								<td><bean:write name="catconceptos" property="conDescription"/></td>
								<td align="center"><bean:write name="catconceptos" property="conStatus"/></td>
								<td align="center"><bean:write name="catconceptos" property="billingBlockFlagName"/></td>
								<td align="center"><bean:write name="catconceptos" property="unitDescription"/></td>
							</tr>
						</logic:iterate>
					</logic:present>
				</tbody>
			</table>
                        </div>
		</div>
	</div>
</div>
<div align="center" class="error"><html:errors property="CatConceptos.insercionerror"/></div>
</div>
</html:form>
