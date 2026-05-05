<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/aclaraciones.do" >
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="axnPager"/>
<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="aclara.datosUsu"/></strong></h2>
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
					<span><bean:message key="aclara.nombre"/></span>
					<bean:write name="datosCliente" property="clnName"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.dir"/> <bean:message key="aclara.fiscal"/></span>
					<bean:write name="datosCliente" property="clnDirFis"/>
				</div>
			</div>
		</div>
	</div>
	<div class="col-sm-12 col-centered ">
		<div class="box box-default">
			<div class="box-header with-border" >
				<div class="box-body">
				
					<div class = "col-sm-12">
						<h4 class="text-center"><strong><bean:message key="aclara.pagos"/></strong></h4>
					</div>
					<div class="col-md-12 tablenoinfo">
	                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
							<thead>
								<tr class="headerGrid" >
									<th><bean:message key="aclara.fecha"/></th>
									<th><bean:message key="aclara.ticket"/></th>
									<th><bean:message key="aclara.lugar"/></th>
									<th><bean:message key="aclara.caja"/></th>
									<th><bean:message key="aclara.cajero"/></th>
									<th><bean:message key="aclara.importe"/></th>
								</tr>
							</thead>
							<%	boolean toogle = false;%>
							<tbody>	
								<logic:present name="datosPagosFolio" scope="request">
									<logic:iterate name="datosPagosFolio" id="folPays" type="com.tecmty.db.bean.PaysVO">
										<%	toogle = !toogle;%>
										<tr class="tableResults<%=toogle?0:1%>" >
											<td><html:link href="aclaraciones.do?axn=pagosDetailFolio" name="folPays" property="linkAclaracionFolio"><bean:write name="folPays" property="payDateTimeString"/></html:link></td>
											<td><bean:write name="folPays" property="paymentMasterId"/></td>
											<td><bean:write name="folPays" property="paylocDescription"/></td>
											<td><bean:write name="folPays" property="cdskId"/></td>
											<td><bean:write name="folPays" property="usuarioName"/></td>
											<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="folPays" property="payAmountApplied" /></fmt:formatNumber></td>
										</tr>
									</logic:iterate>
								</logic:present>
							</tbody>
						</table>
						<logic:present name="datosDetalleFolio" scope="request">
							<div class = "col-sm-12">
								<h4 class="text-center"><strong>Detalle de Pago : <%=((com.tecmty.db.bean.PayDetailsVO)((java.util.ArrayList)request.getAttribute("datosDetalleFolio")).get(0)).getPayDateString()%></strong></h4>
							</div>
								<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
									<%	boolean toogle2 = false;%>
									<thead>
										<tr  class="headerGrid">
											<td><bean:message key="aclara.concepto"/> </td>
											<td><bean:message key="aclara.subtotal"/></td>
											<td><bean:message key="aclara.iva"/></td>
											<td><bean:message key="aclara.total"/></td>
										</tr>
									</thead>
									<tbody>
										<logic:present name="datosDetalleFolio" scope="request"><logic:iterate name="datosDetalleFolio" id="folPaysDetalle" type="com.tecmty.db.bean.PayDetailsVO">
											<logic:notEqual value="<%=com.tecmty.Constants.SERVICIOS%>" property="conDescription" name="folPaysDetalle">
												<logic:notEqual value="<%=com.tecmty.Constants.RECARGOS%>" property="conDescription" name="folPaysDetalle">
													<logic:notEqual value="<%=com.tecmty.Constants.CONSUMOS%>" property="conDescription" name="folPaysDetalle">
													<%toogle2 = !toogle2;%>
														<tr class="tableResults<%=toogle2?0:1%>">
															<td><bean:write name="folPaysDetalle" property="conDescription"/></td>
															<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folPaysDetalle" property="subtotal"/></fmt:formatNumber></td>
															<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folPaysDetalle" property="taxes"/></fmt:formatNumber></td>
															<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="folPaysDetalle" property="total"/></fmt:formatNumber></td>
														</tr>
													</logic:notEqual>
												</logic:notEqual>
											</logic:notEqual>
										</logic:iterate></logic:present>
									</tbody>
								</table>
						</logic:present>
					</div>
					<div class="form-group col-sm-12">
					<logic:notEmpty name="datosPagosFolio" scope="request">
		                <logic:present name="aclaraciones.do:aclaraciones.cajeraactiva">
		                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnPopUpReimpresion(this.form); return false;" data-toggle="tooltip" title="Reimprimir Folio"><span class="glyphicon glyphicon-print"></span></button>
		                    <logic:notEqual value="0" name="datosCliente" property="folId">
		                    </logic:notEqual>
		                </logic:present>
		            </logic:notEmpty>
		            <button data-toggle="tooltip" title="Regresar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaFolio(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
				</div>
			</div>
		</div>
	</div>
</html:form>