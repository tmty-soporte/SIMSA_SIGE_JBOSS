<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/catPaymentLocalization.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="payLoc.title"/></strong></h2>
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
					<span><bean:message key="payLoc.description"/></span>
					<html:text style="width:100%" styleClass="input" property="paymentLocDescription" onblur="caractEsp(paymentLocDescription)"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="payLoc.subnet"/></span>
					<html:text style="width:100%" styleClass="input" property="paymentLocSubnet" onblur="caractEsp(paymentLocSubnet)"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="payLoc.subnet_mask"/></span>
					<html:text style="width:100%" styleClass="input" property="paymentLocSubnetMask" onblur="caractEsp(paymentLocSubnetMask)"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="payLoc.status"/></span>
					<logic:present name="catPayLoc.tipoStatus" scope="session">
						<html:select property="paymentLocStatus" styleClass="input" style="width:100%">
						<html:options collection="catPayLoc.tipoStatus" property="key" labelProperty="value"/></html:select>
					</logic:present>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find');">
						<span class="glyphicon glyphicon-cog"></span>
					</button>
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
					<button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form); return false;">
						<span class="glyphicon glyphicon-plus"></span></button>
					<button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fBtnBorrar(this.form)">
						<span class="glyphicon glyphicon-trash"></span></button>
					<button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
						<span class="glyphicon glyphicon-edit"></span></button>
				</div>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
								<th><bean:message key="payLoc.description"/></th>
								<th><bean:message key="payLoc.subnet"/></th>
								<th><bean:message key="payLoc.subnet_mask"/></th>
								<th><bean:message key="payLoc.status"/></th>
							</tr>
						</thead>
						<%	boolean toogle = false; %>
						<tbody>
							<logic:present name="tabla" scope="request">
								<logic:iterate name="tabla" id="payLocal" type="com.tecmty.db.bean.PayLocalizationsDO">
								<%	toogle = !toogle; %>
									<tr class="tableResults<%=toogle?0:1%>">
										<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="payLocal" property="pk"/></html:multibox></td>
										<td><bean:write name="payLocal" property="paylocDescription"/></td>
										<td><bean:write name="payLocal" property="paylocSubnet"/></td>
										<td><bean:write name="payLocal" property="paylocSubnetMask"/></td>
										<td><bean:write name="payLocal" property="paylocStatus"/></td>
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
</html:form>