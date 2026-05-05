<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>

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
			<%-- 				<logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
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
				<%-- <%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
				if(keyPage != null){
					Pager pager = (Pager)session.getAttribute(keyPage);
					if(pager != null && pager.getNumPages() > 0){
						request.setAttribute("tabla",pager.getPage());
					}
				}%> --%>
				<div class = "col-sm-12">
					<h4 class="text-center"><strong><bean:message key="aclara.inspecc"/></strong></h4>
				</div>
				
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
						<thead>
							<tr class="headerGrid">
								<th><bean:message key="aclara.NOTI"/></th>
								<th><bean:message key="aclara.fecha"/></th>
								<th><bean:message key="aclara.inspect"/></th>            
								<th><bean:message key="aclara.lectura"/></th>
								<th><bean:message key="aclara.promedio"/></th>
								<th><bean:message key="aclara.tarifa"/></th>
								<th><bean:message key="aclara.personas"/></th>
								<th><bean:message key="aclara.motivo"/></th>
								<th><bean:message key="aclara.status"/></th>
								<th><bean:message key="aclara.result"/></th>
							</tr>
						</thead>
						<%	boolean toogle = false;%>
						<tbody>
							<logic:present name="datosInspecciones" scope="request">
								<logic:iterate name="datosInspecciones" id="accInspect" type="com.tecmty.db.bean.InspectionsVO">
								<%	toogle = !toogle;%>
									<logic:notEqual value="POR INSPECCIONAR" property="status" name="accInspect">
										<tr  class="tableResults<%=toogle?0:1%>">
											<td><a href="inspections.do?axn=self.viewAclaraciones&tipo=cuenta&insId4e=<%=accInspect.getPk()%>" ><bean:write name="accInspect" property="insId"/></a></td>
											<td><bean:write name="accInspect" property="executionDate"/></td>
											<td><bean:write name="accInspect" property="inspectorName"/></td>
											<td><bean:write name="accInspect" property="lectureMeter"/></td>
											<td><bean:write name="accInspect" property="averageSuggested"/></td>
											<td><bean:write name="accInspect" property="trfDescription"/></td>
											<td><bean:write name="accInspect" property="persons"/></td>
											<td><bean:write name="accInspect" property="anmDescription"/></td>
											<td><bean:write name="accInspect" property="status"/></td>
											<td><bean:write name="accInspect" property="resDescription"/></td>
										</tr>
									</logic:notEqual>
									<logic:equal value="POR INSPECCIONAR" property="status" name="accInspect">
										<tr style="background-color:#ff000057" > <!-- ROJO -->
											<td><a href="inspections.do?axn=self.viewAclaraciones&tipo=cuenta&insId4e=<%=accInspect.getPk()%>" ><bean:write name="accInspect" property="insId"/></a></td>
											<td><bean:write name="accInspect" property="executionDateString"/></td>
											<td><bean:write name="accInspect" property="inspectorName"/></td>
											<td><bean:write name="accInspect" property="lectureMeter"/></td>
											<td><bean:write name="accInspect" property="averageSuggested"/></td>
											<td><bean:write name="accInspect" property="trfDescription"/></td>
											<td><bean:write name="accInspect" property="persons"/></td>
											<td><bean:write name="accInspect" property="anmDescription"/></td>
											<td><bean:write name="accInspect" property="status"/></td>
											<td><bean:write name="accInspect" property="resDescription"/></td>
										</tr>
									</logic:equal>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
					<div class="form-group col-sm-12" align="right">
					<button data-toggle="tooltip" title="<bean:message key="aclara.altaInspeccion"/>" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fGoToInspections(this.form,this.form.accId.value)">
						<span class="fa fa-file-text"></span></button>
					
					<button data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
				</div>
			</div>
		</div>
	</div>
	<logic:present name="altaOTI.insId"> 
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="altaOTI.insId"/>');
        </script>
    </logic:present>
    <logic:present name="validaStatus"> 
        <script type="text/javascript">
        ALERTAGENERAL('Fue imposible dar de alta la Inpeccion<br>La Cuenta <bean:write name="validaStatus"/> tiene una Inspeccion sin terminar<br> Favor de ponerse en contacto con el personal de Inspecciones');
        </script>
    </logic:present>
</html:form>