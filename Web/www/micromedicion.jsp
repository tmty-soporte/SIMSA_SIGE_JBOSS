<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/micromedicion.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="micromedicion.title"/></strong></h2>
</div>
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
			<h3 class="box-title"></h3>
			<div class="box-tools pull-right">
				<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" 
				title="Minimizar"><i class="fa fa-minus"></i>
			</button>
			<div>
			</div>
		</div>
	</div>
	<div class="box-body"  onkeypress="return submitUser(event, document.forms[0])">
		<div class="form-group col-sm-4">
			<span><bean:message key="micromedicion.cuenta"/></span>
			<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
				<div class="input-group" style="width:100%; ">
					<html:text maxlength="14" styleClass="input" property="accId" style="width:90%"/>
					<button  data-toggle="tooltip" title="Buscar Cuenta" style="width:10%" class="boton" onclick="fBtnEncuentraCuentaM(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-search"></span></button>
					</div>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.notm"/></span>
				<div class="input-daterange input-group">
					<span class="input-group-addon" style="font-size:11px;"><bean:message key="micromedicion.inicial"/></span>
					<html:text maxlength="14"   styleClass="input" style="width:100%;text-align: left;"property="notmInicial"/>
					<span class="input-group-addon" style="font-size:11px;"><bean:message key="micromedicion.final"/></span>
					<html:text maxlength="14"  styleClass="input"  style="width:100%;text-align: left;"property="notmFinal"/>
				</div>
			</div>
			<div class="form-group col-sm-2">
				<span style="float: left; width: 100%"><bean:message key="micromedicion.fechaAlta"/></span>
				<div class="input-group date datetimepicker1" style=" width: 100%">
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="micromedicion.inicial"/></span>
					<html:text onclick="fLimpiarFechaAltaI(this.form)" styleId="fechaAltaInicial" readonly="true" style="width:100%;text-align: left;" styleClass="dateSize" property="fechaAltaInicial"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
				</div>
			</div>
			<div class="form-group col-sm-2">
				<span style="float: left; width: 100%"><br></span>
				<div class="input-group date datetimepicker2" style=" width: 100%">
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="micromedicion.final"/></span>
					<html:text onclick="fLimpiarFechaAltaF(this.form)" styleId="fechaAltaFinal" readonly="true" style="width:100%;text-align: left;" styleClass="dateSize" property="fechaAltaFinal"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.mesesAdeudo"/></span>
				<div class="input-daterange input-group">
					<span class="input-group-addon" style="font-size:11px;">De</span>
					<html:text maxlength="3"  styleClass="input"  style="width:100%;text-align: left;" property="mesesAdeudoInicial"/>
					<span class="input-group-addon" style="font-size:11px;">a</span>
					<html:text maxlength="3"  styleClass="input"  style="width:100%;text-align: left;" property="mesesAdeudoFinal"/>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.tipo"/></span>
				<html:select styleClass="input" property="tipoMedidor" style="width:100%">
				<html:options collection="tiposInsert.MTYPID" property="mtypId" labelProperty="mtypDescription"/></html:select>
			</div>
			<div class="form-group col-sm-2">
				<span style="float: left; width: 100%;"><bean:message key="micromedicion.fechaInstalacion"/></span>
				<div class="input-group date datetimepicker3" style="width: 100%">
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="micromedicion.inicial"/></span>
					<html:text onclick="fLimpiarFechaInstI(this.form)" styleId="fechaInstInicial" readonly="true" style="width:100%;text-align: left;" styleClass="dateSize" property="fechaInstInicial"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
				</div>
			</div>
			<div class="form-group col-sm-2">
				<span style="float: left; width: 100%"><br></span>
				<div class="input-group date datetimepicker4" style="width: 100%">
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="micromedicion.final"/></span>
					<html:text onclick="fLimpiarFechaInstF(this.form)" styleId="fechaInstFinal" readonly="true"  style="width:100%;text-align: left;" styleClass="dateSize" property="fechaInstFinal"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.medidor"/></span>
				<html:text maxlength="20" styleClass="input" property="meter" style="width:100%"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.diametro"/></span>
				<html:select styleClass="input" property="diametro" style="width:100%">
				<html:options collection="diametro.DMTID" property="dmtId" labelProperty="dmtDescription"/></html:select>
			</div>
			<div class="form-group col-sm-2">
				<span style="float: left; width: 100%"><bean:message key="micromedicion.fechaRealizacion"/></span>
				<div class="input-group date datetimepicker5"style="width: 100%;">
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="micromedicion.inicial"/></span>
					<html:text onclick="fLimpiarFechaRealizacionI(this.form)" readonly="true"  style="width:100%;text-align: left;" styleClass="dateSize" property="fechaRealizacionInicial" styleId="fechaRealizacionInicial"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
				</div>
			</div>
			<div class="form-group col-sm-2">
				<span style="float: left; width: 100%"><br></span>
				<div class="input-group date datetimepicker6" style="width: 100%">
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="micromedicion.final"/></span>
					<html:text onclick="fLimpiarFechaRealizacionF(this.form)" readonly="true"  style="width:100%;text-align: left;" styleClass="dateSize" property="fechaRealizacionFinal" styleId="fechaRealizacionFinal"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
				</div>
			</div>
                        <div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.subsistema"/></span>
				<html:select styleClass="input" property="subsistema"  style="width:100%">
				<html:options collection="subsistema.SUBID" property="subId" labelProperty="subName"/></html:select>
			</div>
                        <div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.sector"/></span>
				<html:select styleClass="input" property="sector"  style="width:100%">
				<html:options collection="sectores.SECID" property="secId" labelProperty="secName"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.origen"/></span>
				<html:select styleClass="input" property="originDep" style="width:100%">
				<html:options collection="departamentos.DEPID" property="deptoId" labelProperty="deptoName"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.colonia"/></span>
				<html:select styleClass="input" property="colonia" style="width:100%">
				<html:options collection="colonia.COLID" property="rznId" labelProperty="rznName"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.anomalia"/></span>
				<html:select styleClass="input" property="anomaly" style="width:100%">
				<html:options collection="anomalias.ANMID" property="anmId" labelProperty="anmDescription"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.trabajo"/></span>
				<html:select styleClass="input" property="trabajo" style="width:100%">
				<html:options collection="trabajo.TRBID" property="jobId" labelProperty="jobDescription"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.motivo"/></span>
				<html:select styleClass="input" property="motivo" style="width:100%">
				<html:options collection="catobspred.OBSID" property="obsId" labelProperty="obsDescription"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.fontanero"/></span>
				<html:select styleClass="input" property="fontanero" style="width:100%">
				<html:options collection="tecnicosName" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.resultado"/></span>
				<html:select styleClass="input" property="result" style="width:100%">
				<html:options collection="catresultsM" property="resId" labelProperty="resDescription"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.condicionamiento"/></span>
				<html:select property="condicionamiento" styleClass="input" style="width:100%">
				<html:options collection="micromedicion.conditioning" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.estatus"/></span>
				<html:select styleClass="input" property="status" style="width:100%">
				<html:options collection="micromedicion.Status" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.tarifa"/></span>
				<html:select styleClass="input" property="tarifa" style="width:100%">
				<html:options collection="tarifas.TRFID" property="rteId" labelProperty="rteDescription"/></html:select>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button  data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton" onclick="fBtnValBuscarMicro(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-cog"></span></button>
				</div>
			</div>
		</div>
	</div>
	<div class="col-sm-12 col-centered ">
		<div class="box box-default">
			<div class="box-header with-border" >
				<div class="box-body">
					<!--aqui terminan los filtros-->
					<!--aqui empiezan los resultados-->
					<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
					if(keyPage != null){
					Pager pager = (Pager)session.getAttribute(keyPage);
					if(pager != null && pager.getNumPages() > 0){
					request.setAttribute("tabla",pager.getPage());
				}
			}
			%>
                <div class="table-responsive">        
			<div class="form-group col-sm-6">
				<button class="boton" onclick="fBtnAlta(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Alta de Orden de Trabajo">
					<span class="glyphicon glyphicon-plus"></span></button>
					<button class="boton" onclick="fBtnCancelaOrden(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Cancelar">
						<span class="glyphicon glyphicon-remove"></span></button>
						<button class="boton" data-toggle="tooltip" title="Altas Masivas (Preorden)" onclick="fBtnAltasMasivas(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="fa fa-plus-square"></span></button>
							<button class="boton" onclick="imprimir(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Imprimir">
								<span class="glyphicon glyphicon-print"></span></button>
							</div>
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr class="headerGrid">
										<th>
											<input type="checkbox" name="cbAll"
											onclick="fCheckAll(this.form.elements,this.checked);"/>
										</th>
										<th>
											<bean:message key="micromedicion.notm"/>
										</th>
										<th>
											<bean:message key="micromedicion.cuenta"/>
										</th>
										<th>
											<bean:message key="micromedicion.titular"/>
										</th>
										<th>
											<bean:message key="micromedicion.direccion"/>
										</th>
										<th>
											<bean:message key="micromedicion.colonia"/>
										</th>
										<th>
											<bean:message key="micromedicion.fechaInstalacion"/>
										</th>
										<th>
											<bean:message key="micromedicion.mesesAdeudo"/>
										</th>
										<th>
											<bean:message key="micromedicion.anomalia"/>
										</th>
										<th>
											<bean:message key="micromedicion.estatus"/>
										</th>
									</tr>
								</thead>
								<%	boolean toogle = false;%>
								<tbody>
									<logic:present name="tabla" scope="request">
									<logic:iterate name="tabla" id="micromedicion" type="com.tecmty.db.bean.MicromedicionVO">
									<%	toogle = !toogle; %>
									<tr class="tableResults<%=toogle?0:1%>">
										<td>
											<html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkPreorden(this.nextSibling.nextSibling,this.checked,this.form);checkCancelada(this.nextSibling.nextSibling,this.checked,this.form);">
											<bean:write name="micromedicion" property="pk"/>
											</html:multibox>
											<input type="hidden" name="hd<%=String.valueOf(micromedicion.getMicId())%>" value="<%=micromedicion.getStatus()%>"> 
										</td>
										<td>
											<a href="micromedicion.do?axn=self.view&micId4e=<%=micromedicion.getPk()%>"><bean:write name="micromedicion" property="micId"/></a>
										</td>
										<td>
											<bean:write name="micromedicion"
											property="accId"/>
										</td>
										<td style=" white-space: unset;">
											<bean:write name="micromedicion"
											property="titular"/>
										</td>
										<td style=" white-space: unset;">
											<bean:write name="micromedicion"
											property="adress"/>
										</td>
										<td>
											<bean:write name="micromedicion"
											property="rznName"/>
										</td>
										<td>
											<bean:write name="micromedicion"
											property="instalationDateString"/>
										</td> 
										<td>
											<bean:write name="micromedicion"
											property="dueMonths"/>
										</td>
										<td>
											<bean:write name="micromedicion"
											property="anmDescription"/>
										</td>
										<td>
											<bean:write name="micromedicion"
											property="status"/>
										</td>
									</tr>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table> 
					
					<!--aqui termina el grid de resultados-->
					</div>
				</div>
			</div>
		</div>
	</div>
	<logic:present name="altaOTM.micId">
	<script type="text/javascript">
		ALERTAGENERAL('Su número de orden es: <bean:write name="altaOTM.micId"/>');
	</script>
</logic:present>
<logic:present name="validaStatusMic">
<script type="text/javascript">
	ALERTAGENERAL('La Cuenta <bean:write name="validaStatusMic"/> tiene alguna OTM sin terminar<br> Favor de ingresarle un resultado para crear una nueva');
</script>
</logic:present>

<logic:present name="validaCuentaCondicionada">
<script type="text/javascript">
	ALERTAGENERAL('La Cuenta <bean:write name="validaCuentaCondicionada"/> Se encuentra condicionada, no es posible generarle una orden');
</script>
</logic:present>
<!--aqui terminan los resultados-->
</html:form>