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
					<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
				if(keyPage != null){
					Pager pager = (Pager)session.getAttribute(keyPage);
					if(pager != null && pager.getNumPages() > 0){
						request.setAttribute("tabla",pager.getPage());
					}
				}%>
				
			
				<div class = "col-sm-12">
					<h4 class="text-center"><strong><bean:message key="aclara.descuentos"/></strong></h4>
				</div>
				<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
					<thead>
						<tr class="headerGrid" align="center">
							<th><bean:message key="aclara.fecha"/></th>
							<th>Referencia</th>
							<th><bean:message key="aclara.lugar"/></th>
							<th><bean:message key="aclara.usuariocreacion"/></th>
							<th><bean:message key="aclara.totaldescuento"/></th>
							<th><bean:message key="aclara.status"/> de Descuento</th>
							<th><bean:message key="aclara.status"/> de Pago de Descuento</th>
							<th><bean:message key="aclara.porcentajedescuento"/></th>
							<th><bean:message key="aclara.motivodescuento"/></th>
						</tr>
					</thead>
					<%	boolean toogle = false;%>
					<tbody>
						<logic:present name="tabla" scope="request">
							<logic:iterate name="tabla" id="folDiscounts" type="com.tecmty.db.bean.HisDiscountsVO">
							<%	toogle = !toogle;%>
								<tr class="tableResults<%=toogle?0:1%>">
									<td>
										<logic:equal value="<%=com.tecmty.Constants.STATUS_DESCUENTO_CANCELADO%>" name="folDiscounts" property="hdiscStatus">
											<bean:write name="folDiscounts" property="createdDateTimeString"/>
										</logic:equal>
										<logic:notEqual value="<%=com.tecmty.Constants.STATUS_DESCUENTO_CANCELADO%>" name="folDiscounts" property="hdiscStatus">
											<html:link href="aclaraciones.do?axn=descuentosViewDetailFolio" name="folDiscounts" property="linkAclaracionFolio"><bean:write name="folDiscounts" property="createdDateTimeString"/></html:link>
										</logic:notEqual>
									</td>
									<td><bean:write name="folDiscounts" property="hdiscId"/></td>
									<td><bean:write name="folDiscounts" property="paymentLocDescription"/></td>
									<td><bean:write name="folDiscounts" property="usuarioName"/></td>
									<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="folDiscounts" property="hdiscAmount"/></fmt:formatNumber></td>
									<td><bean:write name="folDiscounts" property="hdiscStatus"/></td>
									<td><bean:write name="folDiscounts" property="paymentDiscountsStatus"/></td>
									<td><fmt:setLocale value="es_MX"/><fmt:formatNumber pattern="##0.00" ><bean:write  name="folDiscounts" property="hdiscPercent"/></fmt:formatNumber>%</td>
									<td><bean:write name="folDiscounts" property="hdiscComments"/></td>
								</tr>
							</logic:iterate>
						</logic:present>
					</tbody>
				</table>
				<br>
				<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
					<%	boolean toogle2 = false;%>
					<logic:present name="descuentosDetalleFolio" scope="request">
						<logic:equal value="SI" name="muestraDetalleFolio" scope="request">
							<thead>
								<tr class="headerTable" align="center">
									<th><bean:message key="aclara.periodo"/></th>
									<th><bean:message key="aclara.concepto"/></th>
									<th><bean:message key="aclara.descuento"/></th>
								</tr>
							</thead>
							<logic:iterate id="descuentosDetalleFolio" name="descuentosDetalleFolio" >
							<%	toogle2 = !toogle2;%>
								<tbody>
									<tr class="tableResults<%=toogle2?0:1%>">
										<td><bean:write name="descuentosDetalleFolio" property="movApplyPeriod"/></td>
										<td><bean:write name="descuentosDetalleFolio" property="conDescription"/></td>
										<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="descuentosDetalleFolio" property="movAmountDiscount"/></fmt:formatNumber></td>
									</tr>
								</tbody>
							</logic:iterate>
						</logic:equal>
					</logic:present>	
					<logic:notPresent name="descuentosDetalleFolio" scope="request">
						<logic:equal value="NO" name="muestraDetalleFolio" scope="request">
							<tr class="headerTable" align="center">
								<th><bean:message key="aclara.periodo"/></th>
								<th><bean:message key="aclara.concepto"/></th>
								<th><bean:message key="aclara.descuento"/></th>
							</tr>
						</logic:equal>
					</logic:notPresent>
				</table>
				<div class="form-group col-sm-12" align="right">
					
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaFolio(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
			</div>
		</div>
	</div>
</div>
</html:form>