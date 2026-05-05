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
				
				<div class="form-group col-sm-12">
					<button class="botonGde"  onclick="fBtnPagosFoliosCuenta(this.form)">FOLIOS</button>
					<button class="botonGde"  onclick="fBtnPagosAnticipados(this.form)">ANTICIPADOS</button>
                                        <button  data-toggle="tooltip" title="Comprobante de Pago" name="btnImprimeComprobante" onclick="fbtnImprimeComprobante(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                        <span class="glyphicon glyphicon-print"></span></button>
               	</div>
				<div class = "col-sm-12">
					<h4 class="text-center"><strong><bean:message key="aclara.pagos"/></strong></h4>
				</div>
				<div class="form-group col-sm-12">
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
								<th><bean:message key="aclara.fecha"/></th>
								<th><bean:message key="aclara.ticket"/></th>
								<th><bean:message key="aclara.lugar"/></th>
								<th><bean:message key="aclara.caja"/></th>
								<th><bean:message key="aclara.cajero"/></th>           
								<th><bean:message key="aclara.importe"/></th>
								<th><bean:message key="aclara.mes"/></th>
								<th><bean:message key="aclara.mesesPag"/></th>
								<th><bean:message key="aclara.consumo"/></th>
							</tr>
						</thead>
						<% boolean toogle = false;%>
						<tbody>
							<logic:present name="tabla" scope="request">
								<logic:iterate name="tabla" id="accPays" type="com.tecmty.db.bean.PaysVO">
									<%	toogle = !toogle;%>
									<% String myString = "aclaraciones.do?axn=pagosViewDetail&pagoId=";%>
									<bean:define id="payMasId" scope="request">
										<bean:write name="accPays" property="paymentMasterId"/>
									</bean:define>
									<logic:equal value="CANCELADO" property="payStatus" name="accPays">
										<tr class="tableResultsDis">
											<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkAnonimos(this.nextSibling.nextSibling,this.checked,this.form)" value='<bean:write name="accPays" property="pk"/>'/>
												<input type="hidden"  name="hd<%=accPays.getPk()%>" value="<%=String.valueOf(accPays.getPaymentMasterId())%>/<%=accPays.getPayStatus()%>"/></td>
											<td><bean:write name="accPays" property="payDateString"/></td>
											<td><bean:write name="accPays" property="paymentMasterId"/></td>
											<td><bean:write name="accPays" property="paylocDescription"/></td>
											<td><bean:write name="accPays" property="cdskId"/></td>
											<td><bean:write name="accPays" property="usuarioName"/></td>
											<td><fmt:formatNumber type="currency" pattern="#,##0.00"><bean:write name="accPays" property="payAmount"/></fmt:formatNumber></td>
											<td><bean:write  name="accPays" property="movApplyPeriod"/></td>
											<td>---</td><!--<td width="10%" align="center"><bean:write name="accPays" property="monthsPaid"/></td>-->
											<td>---</td><!--<td width="10%" align="center"><bean:write name="accPays" property="consumption"/></td>-->
										</tr>
									</logic:equal>
									<logic:notEqual value="CANCELADO" property="payStatus" name="accPays">
										<logic:equal value="TRUE" property="paidToday" name="accPays">
											<tr style="background-color: #00ff1c57;"> <!-- VERDE -->
												<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkAnonimos(this.nextSibling.nextSibling,this.checked,this.form)" value='<bean:write name="accPays" property="pk"/>'/>
													<input type="hidden"  name="hd<%=accPays.getPk()%>" value="<%=String.valueOf(accPays.getPaymentMasterId())%>/<%=accPays.getPayStatus()%>"/></td>
												<td>
													<% String pMId = payMasId;%>
													<html:link href="<%=myString + pMId%>" name="accPays" property="linkAclaracion">
														<bean:write name="accPays" property="payDateString"/>
													</html:link>
												</td>
												<td><bean:write name="accPays" property="paymentMasterId"/></td>
												<td><bean:write name="accPays" property="paylocDescription"/></td>
												<td><bean:write name="accPays" property="cdskId"/></td>
												<td><bean:write name="accPays" property="usuarioName"/></td>
												<td><fmt:formatNumber type="currency" pattern="#,##0.00"><bean:write name="accPays" property="payAmountApplied"/></fmt:formatNumber></td>
												<td><bean:write  name="accPays" property="movApplyPeriod"/></td>
												<td><bean:write name="accPays" property="monthsPaid"/></td>
												<td><bean:write name="accPays" property="consumption"/></td>
											</tr>
										</logic:equal>
										<logic:notEqual value="TRUE" property="paidToday" name="accPays">
											<tr class="tableResults<%=toogle?0:1%>">
												<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkAnonimos(this.nextSibling.nextSibling,this.checked,this.form)" value='<bean:write name="accPays" property="pk"/>'/>
													<input type="hidden"  name="hd<%=accPays.getPk()%>" value="<%=String.valueOf(accPays.getPaymentMasterId())%>/<%=accPays.getPayStatus()%>"/></td>
												<td>
													<% String pMId = payMasId;%>
													<html:link href="<%=myString + pMId%>" name="accPays" property="linkAclaracion">
															<bean:write name="accPays" property="payDateString"/>
													</html:link>
												</td>
												<td><bean:write name="accPays" property="paymentMasterId"/></td>
												<td><bean:write name="accPays" property="paylocDescription"/></td>
												<td><bean:write name="accPays" property="cdskId"/></td>
												<td><bean:write name="accPays" property="usuarioName"/></td>
												<td align="right"><fmt:formatNumber type="currency" pattern="#,##0.00"><bean:write name="accPays" property="payAmountApplied"/></fmt:formatNumber></td>
												<td><bean:write  name="accPays" property="movApplyPeriod"/></td>
												<td><bean:write name="accPays" property="monthsPaid"/></td>
												<td><bean:write name="accPays" property="consumption"/></td>
											</tr>            
										</logic:notEqual>
									</logic:notEqual>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
				</div>
                                
                                     
				<logic:present name="datosDetalle" scope="request">
                    <div id="testingModa1" style="visibility: hidden;">               
						<div class="form-group col-sm-12" align="center">
							<h4 class="text-center">
							<strong>
								<bean:message key="aclara.ticket"/>
								<%= request.getAttribute("pagoId") %>
								<br>
								<bean:message key="aclara.detallePago"/>
								<%=((com.tecmty.db.bean.PayDetailsVO)((java.util.ArrayList)request.getAttribute("datosDetalle")).get(0)).getPayDateString()%>
							</strong>
							</h4>
						</div>
						<div class="form-group col-sm-12 tablenoinfo">
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
								<%	boolean toogle2 = false;%>
									
									<logic:present name="datosDetalle" scope="request">
										<logic:iterate name="datosDetalle" id="accPaysDet" type="com.tecmty.db.bean.PayDetailsVO">
										<thead>
											<logic:equal value="<%=com.tecmty.Constants.CONSUMOS%>" property="conDescription" name="accPaysDet">
												<tr class="headerGrid" style="font-weight:bold">
													<td><bean:message key="aclara.concepto"/> <bean:message key="aclara.consumos"/> <bean:write name="accPaysDet" property="movApplyPeriod"/></td>
													<td><bean:message key="aclara.subtotal"/></td>
													<td><bean:message key="aclara.iva"/></td>
													<td><bean:message key="aclara.total"/></td>
												</tr>
											</logic:equal>
											<logic:equal value="<%=com.tecmty.Constants.SERVICIOS%>" property="conDescription" name="accPaysDet">
												<tr class="headerTable">
													<td><bean:message key="aclara.concepto"/> <bean:message key="aclara.servicios"/> <bean:write name="accPaysDet" property="movApplyPeriod"/></td>
													<td><bean:message key="aclara.subtotal"/></td>
													<td><bean:message key="aclara.iva"/></td>
													<td><bean:message key="aclara.total"/></td>
												</tr>
											</logic:equal>
											<logic:equal value="<%=com.tecmty.Constants.RECARGOS%>" property="conDescription" name="accPaysDet">
												<tr class="headerTable">
													<td><bean:message key="aclara.concepto"/> <bean:message key="aclara.recargos"/> <bean:write name="accPaysDet" property="movApplyPeriod"/></td>
													<td><bean:message key="aclara.subtotal"/></td>
													<td><bean:message key="aclara.iva"/></td>
													<td><bean:message key="aclara.total"/></td>
												</tr>
											</logic:equal>
										</thead>
										<logic:notEqual value="<%=com.tecmty.Constants.SERVICIOS%>" property="conDescription" name="accPaysDet">
											<logic:notEqual value="<%=com.tecmty.Constants.RECARGOS%>" property="conDescription" name="accPaysDet">
												<logic:notEqual value="<%=com.tecmty.Constants.CONSUMOS%>" property="conDescription" name="accPaysDet">
												<tbody>
													<%toogle2 = !toogle2;%>
													<tr class="tableResults<%=toogle2?0:1%>" style="background-color:<%=toogle2?"#efeded":"white"%>;">
														<td><bean:write name="accPaysDet" property="conDescription"/></td>
														<td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency" pattern="#,##0.00" ><bean:write  name="accPaysDet" property="subtotal"/></fmt:formatNumber></td>
														<td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency" pattern="#,##0.00" ><bean:write  name="accPaysDet" property="taxes"/></fmt:formatNumber></td>
														<td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency" pattern="#,##0.00" ><bean:write  name="accPaysDet" property="total"/></fmt:formatNumber></td>
													</tr>
												</tbody>
												</logic:notEqual>
											</logic:notEqual>
										</logic:notEqual>
									</logic:iterate>
								</logic:present>
							</table>
						</div>
					</div>
				</logic:present>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
    			</div>
    		</div>
    	</div>
    </div>
</html:form>
<script type="text/javascript">
   
    console.log("looking for data");
    if(document.getElementById('testingModa1')){
        console.log("found data");
        let div = document.createElement("div");
        div.setAttribute('id','testingModal2');
        div.style.visibility = "visible";
        div.innerHTML = document.getElementById('testingModa1').innerHTML;
        console.log(div);
//        alert(div);
        bootbox.dialog({
		title : "</div> <h3 class='text-center'>INFORMACION</h3>",
		message : div,
		buttons : {
			success : {
				label : "Aceptar",
				className : "btn-primary principal",
			}
		}
	});
    }
</script>