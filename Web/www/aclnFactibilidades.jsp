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
					<%-- <%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
				if(keyPage != null){
					Pager pager = (Pager)session.getAttribute(keyPage);
					if(pager != null && pager.getNumPages() > 0){
						request.setAttribute("tabla",pager.getPage());
					}
				}%> --%>
				
			
				<div class = "col-sm-12">
					<h4 class="text-center"><strong><bean:message key="aclara.factibilidades"/></strong></h4>
				</div>
				<div class="col-md-12 tablenoinfo">
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="">
						<thead>
							<tr class="headerGrid" >
								<th><bean:message key="aclara.fechacreacion"/></th>
								<th><bean:message key="aclara.usuariocreacion"/></th>
								<th><bean:message key="aclara.total"/></th>
								<th><bean:message key="aclara.anticipo"/></th>
								<th><bean:message key="aclara.restante"/></th>
							</tr>
						</thead>
						<tbody>
							<logic:present name="aclara.factibilidadesHeader" scope="request">
								<tr  class="fieldDis">
									<td><bean:write name="aclara.factibilidadesHeader" property="createdDateTimeString"/></td>
									<td><bean:write name="aclara.factibilidadesHeader" property="usuarioName" /></td>
									<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="aclara.factibilidadesHeader" property="feaTotalAmount"/> </fmt:formatNumber></td>
									<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="aclara.factibilidadesHeader" property="downPayment"/></fmt:formatNumber></td>
									<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="aclara.factibilidadesHeader" property="feaSubtotal"/></fmt:formatNumber></td>
								</tr>
							</logic:present>
							<logic:notPresent name="aclara.factibilidadesHeader" scope="request"><tr align="center" class="tableResults0"><td colspan="5"  align="center"><bean:message key="aclara.folioSinFactibilidad"/></td></tr></logic:notPresent>
						</tbody>
					</table>
					<%	boolean toogle = false;int i = 0;%>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="">
						<logic:present name="aclara.factibilidades" scope="request">
							<div class = "col-sm-12">
								<h4 class="text-center"><strong><bean:message key="aclara.detallefactibilidad"/></strong></h4>
							</div>
							<thead>
								<tr class="headerTable" >
									<th><bean:message key="aclara.documento"/></th>
									<th><bean:message key="aclara.descripcion"/></th>
									<th><bean:message key="aclara.monto"/></th>
									<th><bean:message key="aclara.fechavencimiento"/></th>
								</tr>
							</thead>
							<tbody>
								<logic:iterate name="aclara.factibilidades" id="factibilidades" type="com.tecmty.db.bean.MovementsVO">
									<logic:equal value="0" name="factibilidades" property="isInterest">
									<%i++;%>
									</logic:equal>
									<%	toogle = !toogle;%>
									<logic:equal value="0" name="factibilidades" property="isInterest">
										<logic:equal value="0" name="factibilidades" property="parcialidadPendiente">
											<tr  class="tableResults<%=toogle?0:1%>" style="background-color:#ff000057" > <!-- ROJO -->
												<td><%=i%></td>
												<td><bean:write name="factibilidades" property="movDescription" /></td>
												<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movPrice"/></fmt:formatNumber></td>
												<td><bean:write name="factibilidades" property="movApplyPeriod" /></td>
											</tr>
										</logic:equal>
										<logic:notEqual value="0" name="factibilidades" property="parcialidadPendiente">
											<tr class="tableResults<%=toogle?0:1%>">
												<td><%=i%></td>
												<td><bean:write name="factibilidades" property="movDescription" /></td>
												<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movPrice"/></fmt:formatNumber></td>
												<td><bean:write name="factibilidades" property="movApplyPeriod" /></td>
											</tr>
										</logic:notEqual>
									</logic:equal>
									<logic:equal value="1" name="factibilidades" property="isInterest">
										<logic:equal value="0" name="factibilidades" property="parcialidadPendiente">
											<tr class="tableResults<%=toogle?0:1%>" style="background-color:#ff000057">
												<td>INTERES</td>
												<td><bean:write name="factibilidades" property="movDescription" /></td>
												<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movPrice"/></fmt:formatNumber></td>
												<td><bean:write name="factibilidades" property="movApplyPeriod" /></td>
											</tr>
										</logic:equal>
										<logic:notEqual value="0" name="factibilidades" property="parcialidadPendiente">
											<tr class="tableResults<%=toogle?0:1%>">
												<td>INTERES</td>
												<td><bean:write name="factibilidades" property="movDescription" /></td>
												<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movPrice"/></fmt:formatNumber></td>
												<td><bean:write name="factibilidades" property="movApplyPeriod" /></td>
											</tr>
										</logic:notEqual>
									</logic:equal>
								</logic:iterate>
							</tbody>
						</logic:present>
					</table>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
						<%	boolean toogle2 = false;%>
						<logic:present name="aclara.factibilidadesConcepts" scope="request">
							<div class = "col-sm-12">
								<h4 class="text-center"><strong><bean:message key="aclara.conceptofactibilidades"/></strong></h4>
							</div>
							<thead>
								<tr class="headerTable" >
									<th><bean:message key="aclara.codigo"/></th>
									<th><bean:message key="aclara.descripcion"/></th>
									<th><bean:message key="aclara.cantidad"/></th>
									<th><bean:message key="aclara.total"/></th>
								</tr>
							</thead>
							<tbody>
								<logic:iterate name="aclara.factibilidadesConcepts" id="factibilidadesConcepts" type="com.tecmty.db.bean.MovementsVO">
									<%	toogle2 = !toogle2;%>
									<tr class="tableResults<%=toogle2?0:1%>">
										<td><bean:write name="factibilidadesConcepts" property="conId" /></td>
										<td><fmt:setLocale value="es_MX"/><bean:write  name="factibilidadesConcepts" property="fxcDescription"/></td>
										<td><bean:write name="factibilidadesConcepts" property="fxcCantidad" /></td>
										<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidadesConcepts" property="fxcAmount" /></fmt:formatNumber></td>
									</tr>
								</logic:iterate>
							</tbody>
						</logic:present>
					</table>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaFolio(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
			</div>
		</div>
	</div>
</div>
</html:form>