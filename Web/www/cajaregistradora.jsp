<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/cashdesk.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
		<logic:present name="alertaInsercion" scope="request">	
		<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
		</logic:present>
				
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="cajaregistradora.title"/></strong></h2>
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
				<div class="form-group col-sm-6">
					<span><bean:message key="cajaregistradora.caja"/></span>
					<html:text style="width:100%" maxlength="18" styleClass="input" property="cdskId"  />
				</div>
				<div class="form-group col-sm-6">
					<span><bean:message key="cajaregistradora.usuario"/></span>
					<html:select  style="width:100%" property="userId" styleClass="input">
					<html:options collection="userId.INS" property="key" labelProperty="value"/></html:select>
				</div>
				<div class="form-group col-sm-12" align="right">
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
                                <div class="table-responsive">
				<div class="form-group col-sm-4">
					<button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form);return false;">
						<span class="glyphicon glyphicon-plus"></span></button>
					<button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form); return false;">
						<span class="glyphicon glyphicon-trash"></span></button>
					<button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form);return false;">
						<span class="glyphicon glyphicon-edit"></span></button>
				</div>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
					            <th><bean:message key="cajaregistradora.caja"/></th>
					            <th><bean:message key="cajaregistradora.usuario"/></th>
							</tr>
						</thead>
				        <% boolean toogle = false; %>
				        <tbody>
				        	<logic:present name="tabla" scope="request"><logic:iterate name="tabla" id="cajaregistradora" type="com.tecmty.db.bean.CashDeskVO">
				            <% toogle = !toogle; %>
				            <tr class="tableResults<%=toogle?0:1%>">
                				<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="cajaregistradora" property="pk"/></html:multibox></td>
				                <td><bean:write name="cajaregistradora" property="cdskId"/></td>
				                <td><bean:write name="cajaregistradora" property="usuario"/></td>
				            </tr>
					        </logic:iterate></logic:present>
					        <!--aqui terminan los resultados-->
						</tbody>
					</table>
                                        </div>
				</div>
			</div>
		</div>
	</div>
<logic:present name="errorId" scope="request">
    <script type="text/javascript">
    ALERTAGENERAL('<bean:write name="errorId"/>');
    </script>
</logic:present>
</html:form>