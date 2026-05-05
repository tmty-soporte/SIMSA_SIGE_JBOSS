<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/repcargosaplicados.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="cargos.titulo"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
			<h3 class="box-title"></h3>
			<div class="box-tools pull-right">
				<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
				<div>
				</div>
			</div>
		</div>
		<div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
			<div class="form-group col-sm-4">
				<span><bean:message key="cargos.concepto"/>:</span>
				<html:select style="width:100%" styleClass="input" property="conId"  >
				<html:options collection="cargosaplicados.conceptos"  property="key" labelProperty="value" />
				</html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="cargos.fechaInicio"/>:</span>
				<div class="input-group date datetimepicker1" style="width:100%">
					<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaInicial" readonly="true"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i> </span>
				</div>	
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="cargos.fechaFinal"/>:</span>
				<div class="input-group date datetimepicker2" style="width:100%">
					<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaFinal" readonly="true"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i> </span>
				</div>	
			</div>
			<div class="form-group col-sm-12" align="right">
				<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fValida(this.form))fBusqueda(this.form); return false;" data-toggle="tooltip" title="Buscar">
					<span class="glyphicon glyphicon-cog"></span>
				</button>
			</div>
			<div class="form-group col-sm-12" align="center">
				<span><bean:message key="cargos.estadisticas"/></span>
				<table width="25%">
					
					<logic:present  name="cargos.total" scope="session" >
					<tr style="font-weight:bold"><td align="right" class="headerTable"><bean:message key="cargos.montototal"/>:</td>
						<td class="headerTable"><bean:write   name="cargos.total" /></td></tr>
					</logic:present>
					<logic:present  name="cargos.pagados" scope="session" >
					<tr style="font-weight:bold"><td align="right" class="rowVerde"><bean:message key="cargos.pagado"/>:</td>
						<td class="rowVerde"><bean:write name="cargos.pagados" /></td></tr>
					</logic:present>
					<logic:present  name="cargos.pagadoparcial" scope="session" >
					<tr style="font-weight:bold"><td align="right" class="rowAmarillo"><bean:message key="cargos.pagadopacialmente"/>:</td>
						<td class="rowAmarillo"><bean:write name="cargos.pagadoparcial" /></td></tr>
					</logic:present>
					<logic:present  name="cargos.saldopendiente" scope="session" >
					<tr style="font-weight:bold"><td align="right" class="rowRojo"><bean:message key="cargos.saldopendiente"/>:</td>
						<td class="rowRojo"><bean:write name="cargos.saldopendiente" /></td></tr>
					</logic:present>
				</table>
			</div>
		</div>
	</div>
</div>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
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
		}
		%>
         <div class="table-responsive">       
		<div class="form-group col-sm-4">
		</div>
		
		
		<!--aqui empieza el grid de resultados-->
		<!--  <div class="container" style="margin: 25px auto;">-->
			<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
			<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
				<thead>
					<tr>
						<!--th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th-->
						
						<th><bean:message key="cargos.cuenta"/></th>
						<th><bean:message key="cargos.folio"/></th>
						<th><bean:message key="aclara.refFolio"/></th>
						<th><bean:message key="cargos.concepto"/></th>
						<th><bean:message key="cargos.fechacargo"/></th>
						<th><bean:message key="cargos.monto"/></th>
						<th><bean:message key="cargos.status"/></th>
					</tr>
				</thead>
				<%	boolean toogle = false;
				%>
				<tbody>
					<logic:present name="cargos.todos" scope="request" >
					<logic:iterate name="cargos.todos" id="movimientos" type="com.tecmty.db.bean.MovementsVO">
					<%	toogle = !toogle;
					%>
					<tr class="tableResults<%=toogle?0:1%>">
						<!--<td><html:multibox property="cbId"  onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="movimientos" property="pk"/></html:multibox></td>-->
						<td><bean:write name="movimientos" property="accId"/></td>
						<td><bean:write name="movimientos" property="folId" /></td>
						<td><bean:write name="movimientos" property="numReferencia"/></td>
						<td><bean:write name="movimientos" property="conDescription"/></td>
						<td align="center"><bean:write name="movimientos" formatKey="domiciliacion.fomatofecha" property="movDate"/></td>
						<td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="movimientos"  property="movTotal"/></fmt:formatNumber></td>
						<td><bean:write name="movimientos" property="movsDescription"/></td>
					</tr>
				</logic:iterate>
			</logic:present>
		</tbody>
	</table>
	<!--  </div>-->
	<!--aqui termina el grid de resultados-->
	
	
	
</div>	
</div>
</div>
</div>
</div>					
</html:form>