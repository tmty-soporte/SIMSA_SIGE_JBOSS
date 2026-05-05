<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/tipoFacturacion.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
		<logic:present name="alertaInsercion" scope="request">	
		<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
		</logic:present>
				
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="billingTypeFacturacion.title"/></strong></h2>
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
					<span><bean:message key="billingTypeFacturacion.descripcion"/></span>
					<html:text style="width:100%" styleClass="input" property="billingTypeDescription" onblur="caractEsp(billingTypeDescription)"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="billingTypeFacturacion.estado"/></span>
					<logic:present name="CatTipoFacturacion.tipoStatus" scope="session">
                                <html:select property="billingTypeStatus" styleClass="input" style="width:100%">
                                <html:options collection="CatTipoFacturacion.tipoStatus.find" property="key" labelProperty="value"/></html:select>
                            </logic:present>
				</div>
				<div class="form-group col-sm-4" align="right" style="margin-top:2%;">
					<button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find');">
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
				<div class="form-group col-sm-4">
					<button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form); return false;">
		            	<span class="glyphicon glyphicon-plus"></span></button>
		            <button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
		            	<span class="glyphicon glyphicon-edit"></span></button>
		            <button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" onclick="fBtnBorrar(this.form); return false;">
		            	<span class="glyphicon glyphicon-trash"></span></button>
				</div>
					<!--aqui terminan los botones de edicion-->
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
								<th><bean:message key="billingTypeFacturacion.descripcion"/></th>
								<th><bean:message key="billingTypeFacturacion.estado"/></th>
							</tr>
						</thead>
        				<%boolean toogle = false;%>
        				<tbody>
							<logic:present name="tabla" scope="request">
								<logic:iterate name="tabla" id="cattipofacturacion" type="com.tecmty.db.bean.CatTipoFacturacionDO">
								<%toogle = !toogle;%>
								<tr class="tableResults<%=toogle?0:1%>">
									<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
									<bean:write name="cattipofacturacion" property="pk"/></html:multibox></td>
									<td><bean:write name="cattipofacturacion" property="billingTypeDescription"/></td>
									<td><bean:write name="cattipofacturacion" property="billingTypeStatus"/></td>
								</tr>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
</html:form>