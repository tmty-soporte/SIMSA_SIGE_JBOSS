<%-- contetnttype: define el tipo de caracteres que vamos a regresarle al usuario--%>
<%-- errorpage: define define la pagina a mostrar si hay un error dentro de este jsp--%> 
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%-- import: le dicen a la jvm que clase vmos a usar dentro de este jsp--%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%-- le dicen al application server que librerias vamos a usar--%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<%-- a partir de este punto le podemos mover al codigo en html--%>

<%-- aqui solo definimos el action --%>
<html:form method="post" action="/neighborhood.do">
<%-- estas tres variable escondidas NO SE DEBEN DE MOVER!!! --%>
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered">
		<h2 class="text-center"><strong><bean:message key="neighborhood.title"/></strong></h2>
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
					<span><bean:message key="neighborhood.id"/></span>
					<html:text styleClass="input" style="width:100%" property="id"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="neighborhood.name"/></span>
					<html:text styleClass="input" style="width:100%" property="name"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="neighborhood.total_area"/></span>
					<html:text styleClass="input" style="width:100%" property="total_area"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="neighborhood.tipo"/></span>
					<html:select styleClass="input" style="width:100%" property="rzntypeid">
					<html:options collection="neighborhood.tipo" property="rznId" labelProperty="rznDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="neighborhood.rzn_id"/></span>
					<html:select styleClass="input" style="width:100%" property="rznid">
					<html:options collection="neighborhood.colonia" property="rznId" labelProperty="rznName"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="neighborhood.nbhd_status"/></span>
					<html:select styleClass="input" style="width:100%" property="nbhdStatus">
					<html:options collection="neighborhood.status" property="key" labelProperty="value"/></html:select>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnSubmit(this.form,'find')" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
					<button  data-toggle="tooltip" title="Agregar" class="boton" onclick="fBtnAgregar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-plus"></span></button>
					<button  data-toggle="tooltip" title="Borrar" class="boton" onclick="fBtnBorrar(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-trash"></span></button>
					<button  data-toggle="tooltip" title="Editar" class="boton" onclick="fBtnEditar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-edit"></span></button>
				</div>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
		                    <tr class="headerGrid">
		                      <th>
		                        <input type="checkbox" name="cbAll"
		                               onclick="fCheckAll(this.form.elements,this.checked)"/>
		                      </th>
		                      <th>
		                        <bean:message key="neighborhood.id"/>
		                      </th>
		                      <th>
		                        <bean:message key="neighborhood.name"/>
		                      </th>
		                      <th>
		                        <bean:message key="neighborhood.total_area"/>
		                      </th>
		                      <th>
		                        <bean:message key="neighborhood.tipo"/>
		                      </th>
		                      <th>
		                        <bean:message key="neighborhood.rzn_id"/>
		                      </th>
		                      <th>
		                        <bean:message key="neighborhood.nbhd_status"/>
		                      </th>
	                    </tr>
					</thead>
                    <%	boolean toogle = false; %>
                    <tbody>
                    	<logic:present name="tabla" scope="request">
                    		<logic:iterate name="tabla" id="aplicaciones" type="com.tecmty.db.bean.NeighborhoodDO">
                    		<%	toogle = !toogle; %>
		                        <tr class="tableResults<%=toogle?0:1%>">
		                          <td>
		                            <html:multibox property="cbId"
		                                           onclick="checkIt(this.form.cbAll,this.checked);">
		                            <bean:write name="aplicaciones" property="pk"/></html:multibox>
		                          </td>
		                          <td>
		                            <bean:write name="aplicaciones" property="nbhdId"/>
		                          </td>
		                          <td>
		                            <bean:write name="aplicaciones" property="nbhdName"/>
		                          </td>
		                          <td>
		                            <bean:write name="aplicaciones" property="nbhdTotalArea"/>
		                          </td>
		                          <td>
		                            <bean:write name="aplicaciones" property="rznTypeDescription"/>
		                          </td>
		                          <td>
		                            <bean:write name="aplicaciones" property="rznName"/>
		                          </td>
		                          <td>
		                            <bean:write name="aplicaciones" property="nbhdStatus"/>
		                          </td>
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
