<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui empieza el contenido de la pagina-->

            <html:form method="post" action="/corteCajaCoordi.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>

	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="corteC.title"/></strong></h2>
	</div> 
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
			</div>
			<div class="box-body">
				<div class="form-group col-sm-4"></div>
				<logic:notEqual value="muestraCorte" name="RevisaCorteFace" scope="session">
					<div class="form-group col-sm-4">
						<span><bean:message key="corteC.cajera"/></span>
						<html:select style="width:200px;" value="-1" styleClass="input" property="hcdskId" onchange="fBtnBuscaCorte(this.form);">
							<html:options collection="Cajeras.CDSKID" property="key" labelProperty="value"/>
						</html:select>
					</div>
				</logic:notEqual>
				<logic:equal value="muestraCorte" name="RevisaCorteFace" scope="session">
					<div class="form-group col-sm-4">
						<span><bean:message key="corteC.revisando"/></span>
						<logic:present name="usuario" scope="session">
							<bean:write name="usuario" scope="session"/>
						</logic:present>
					</div>
				</logic:equal>
				<%-- <table align="center" border="0" width="1000"><tr><td align="center"><html:errors property="mensajeDeError"/></td></tr></table> --%>
				<logic:equal value="muestraCorte" name="RevisaCorteFace" scope="session">
					<div class="form-group col-sm-12" align="center" style="align-items: center;">
						<button  data-toggle="tooltip" title="Corte Confirmado" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'self.update');">
							<span class="glyphicon glyphicon-ok "></span></button>
						<button  data-toggle="tooltip" title="Cancelar Corte (Caja Abierta)" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEliminaCorte(this.form);return false;">
							<span class="glyphicon glyphicon-trash"></span></button>
						<button  data-toggle="tooltip" title="Corte Caja Caratula" name="btnCaratula" onclick="fReporteCorteCaja(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-print"></span></button>
						<button  data-toggle="tooltip" title="Vale Corte Caja" name="btnValeCorteCaja" onclick="fValeCorteCaja(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-print"></span></button>
						<button  data-toggle="tooltip" title="Desgloce" name="btnDetalle" onclick="fReporteCajero(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-search"></span></button>
					</div>
					
					<div class="form-group col-sm-3">
						&nbsp;
					</div>
					<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
						if(keyPage != null){
						Pager pager = (Pager)session.getAttribute(keyPage);
						if(pager != null && pager.getNumPages() > 0){
							request.setAttribute("tabla",pager.getPage());
						}
					}%>
					<div class="form-group col-sm-6">
						<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
							<thead>
								<tr class="headerGrid">
									<th><bean:message key="corteC.concepto"/></th>
									<th><bean:message key="corteC.numero"/></th>
									<th><bean:message key="corteC.importe"/></th>
								</tr>
							</thead>
							<%boolean toogle = false;%>
							<tbody>
								<logic:present name="tabla" scope="request">
									<logic:iterate name="tabla" id="ses" type="com.tecmty.db.bean.CorteCajaVO">
									<%toogle = !toogle;%>
										<tr class="tableResults<%=toogle?0:1%>">
											<td><bean:write name="ses" property="grupoConcepto"/></td>
											<td><bean:write name="ses" property="cantidad"/></td>
											<td class="tableResultsAmount<%=toogle?0:1%>"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="ses" property="importe"/></fmt:formatNumber></td>
										</tr>
									</logic:iterate>
								</logic:present>
							</tbody>
						</table>
					</div>
					<div class="form-group col-sm-12" align="center" style="align-items: center;">
						<span><bean:message key="corteC.saldo"/></span>
						<logic:present name="saldo" scope="session"><bean:write name="saldo" scope="session"/></logic:present>
						<logic:present name="saldoImp" scope="session"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="saldoImp" scope="session"/></fmt:formatNumber></logic:present>
					</div>
					<div class="form-group col-sm-12" align="center" style="align-items: center;">
						<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
							<thead>
								<tr class="headerGrid">
									<th><bean:message key="corteC.totalcobrado"/></th>
									<th><bean:message key="corteC.montoinicial"/></th>
									<th><bean:message key="corteC.totalentregado"/></th>
									<th><bean:message key="corteC.totalsistema"/></th>
								</tr>
							</thead>
							<tbody>
								<tr class="tableResults0">
									<td><logic:present name="totalCobrado" scope="session"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalCobrado" scope="session"/></fmt:formatNumber></logic:present></td>
									<td><logic:present name="montoInicial" scope="session"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="montoInicial" scope="session"/></fmt:formatNumber></logic:present></td>
									<td><logic:present name="totalSistema" scope="session"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalSistema" scope="session"/></fmt:formatNumber></logic:present></td>
									<td><logic:present name="totalEntregado" scope="session"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalEntregado" scope="session"/></fmt:formatNumber></logic:present></td>
								</tr>
							</tbody>
						</table>
					</div>
				</logic:equal>
			</div>
		</div>
	</div>
</html:form>