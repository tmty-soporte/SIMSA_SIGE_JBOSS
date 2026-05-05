<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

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
					<div class="col-md-12 tablenoinfo">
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
							<%	boolean toogle2 = false;%>
							<tbody>	
								<logic:present name="datosInspeccionesFolio" scope="request">
									<logic:iterate name="datosInspeccionesFolio" id="accInspect" type="com.tecmty.db.bean.InspectionsVO">
										<%	toogle2 = !toogle2;%>
										<logic:notEqual value="POR INSPECCIONAR" property="status" name="accInspect">
											<tr class="tableResults<%=toogle2?0:1%>">
												<td><a href="inspections.do?axn=self.viewAclaraciones&tipo=folio&insId4e=<%=accInspect.getPk()%>" ><bean:write name="accInspect" property="insId"/></a></td>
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
										</logic:notEqual>
										<logic:equal value="POR INSPECCIONAR" property="status" name="accInspect">
											<tr style="background-color:#ff000057">
												<td><a href="inspections.do?axn=self.viewAclaraciones&tipo=folio&insId4e=<%=accInspect.getPk()%>" ><bean:write name="accInspect" property="insId"/></a></td>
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