<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="axnPager"/>

<!--aqui empiezan los filtros-->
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
					<span><bean:message key="aclara.cuenta"/></span>
					<bean:write name="datosCliente" property="accId"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.mesfac"/></span>
					<bean:write name="datosCliente" property="mesFacturado"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.nombre"/></span>
					<bean:write name="datosCliente" property="clienteName"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.localiz"/></span>
					<bean:write name="datosCliente" property="locationNum"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/></span>
					<bean:write name="datosCliente" property="clienteDireccion"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.dir"/> <bean:message key="aclara.fiscal"/></span>
					<bean:write name="datosCliente" property="clnDirFis"/>
				</div>
				<%-- <logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
					<div class="form-group col-sm-4">
						<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
						<bean:write name="datosCliente" property="accDA"/>
					</div>
				</logic:equal>
				<logic:notEqual value="0" property="accIdDeliveryAddress" name="datosCliente">
					<logic:equal value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
						<div class="form-group col-sm-4">
							<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
							<bean:write name="datosCliente" property="accDA"/>
						</div>
					</logic:equal>
					<logic:notEqual value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
						<div class="form-group col-sm-4">
							<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
							<bean:write name="datosCliente" property="accDA"/>
						</div>
					</logic:notEqual>
				</logic:notEqual> --%>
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
				<div class = "col-sm-12">
					<h4 class="text-center"><strong><bean:message key="aclara.pagosFolio"/></strong></h4>
				</div>
				
				<div class="form-group col-sm-12">
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
						<thead>
							<tr class="headerGrid">
								<th><bean:message key="aclara.fecha"/></th>
								<th><bean:message key="aclara.ticket"/></th>
								<th><bean:message key="aclara.lugar"/></th>
								<th><bean:message key="aclara.caja"/></th>
								<th><bean:message key="aclara.cajero"/></th>
								<th><bean:message key="aclara.folio"/></th>
								<th><bean:message key="aclara.importe"/></th>
								<th><bean:message key="aclara.tipopago"/></th>
							</tr>
						</thead>
						<%	boolean toogle = false;%>
						<tbody>
							<logic:present name="datosPagosFoliosAccount" scope="request">
								<logic:iterate name="datosPagosFoliosAccount" id="accPaysFolio" type="com.tecmty.db.bean.PaysVO">
									<%	toogle = !toogle;%>
									<logic:equal value="TRUE" property="paidToday" name="accPaysFolio">
										<tr style="background-color: #00ff1c57;">
											<td><html:link href="aclaraciones.do?axn=pagosFolioAccountDetail" name="accPaysFolio" property="linkAclaracion"><bean:write name="accPaysFolio" property="payDateTimeString"/></html:link></td>
											<td><bean:write name="accPaysFolio" property="paymentMasterId"/></td>
											<td><bean:write name="accPaysFolio" property="paymentLocDescription"/></td>
											<td><bean:write name="accPaysFolio" property="cdskId"/></td>
											<td><bean:write name="accPaysFolio" property="usuarioName"/></td>
											<td><bean:write name="accPaysFolio" property="folId"/></td>
											<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="accPaysFolio" property="payAmountApplied"/></fmt:formatNumber></td>
											<td><bean:write name="accPaysFolio" property="paymentType"/></td>
										</tr>
									</logic:equal>
									<logic:notEqual value="TRUE" property="paidToday" name="accPaysFolio">
										<tr class="tableResults<%=toogle?0:1%>">
											<td><html:link href="aclaraciones.do?axn=pagosFolioAccountDetail" name="accPaysFolio" property="linkAclaracion"><bean:write name="accPaysFolio" property="payDateTimeString"/></html:link></td>
											<td><bean:write name="accPaysFolio" property="paymentMasterId"/></td>
											<td><bean:write name="accPaysFolio" property="paymentLocDescription"/></td>
											<td><bean:write name="accPaysFolio" property="cdskId"/></td>
											<td><bean:write name="accPaysFolio" property="usuarioName"/></td>
											<td><bean:write name="accPaysFolio" property="folId"/></td>
											<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="accPaysFolio" property="payAmountApplied" /></fmt:formatNumber></td>
											<td><bean:write name="accPaysFolio" property="paymentType"/></td>
										</tr>
									</logic:notEqual>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
				</div>
				
				<logic:present name="datosDetalleFolio" scope="request">
					<div class="form-group col-sm-12">
						<span>Detalle de Pago</span> : <%=((com.tecmty.db.bean.PayDetailsVO)((java.util.ArrayList)request.getAttribute("datosDetalleFolio")).get(0)).getPayDateString()%>
					</div>
					<div class="form-group col-sm-12">
						<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
							<thead>               
							<%	boolean toogle2 = false;%>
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
                            <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="folPaysDetalle" property="total"/></fmt:formatNumber></td>
                        </tr>
                    </logic:notEqual>
                    </logic:notEqual>
                    </logic:notEqual>
                </logic:iterate></logic:present>
                </tbody>
                </table>
                </div>
            </logic:present>
            <div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnPagos(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
					</div>
				</div>
			</div>
		</div>
	</html:form>