<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/emergencias.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="source" value="emergencias.do"/>
<!--aqui empiezan los filtros-->

<script type="text/javascript">
	function fAlerta(alerta){
		ALERTAGENERAL(alerta);
	}
</script>

<!DOCTYPE html>


<logic:present name="alertaInsercion" scope="request">

<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>

</logic:present>



<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="emergencias.title"/></strong></h2>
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
			<div class="form-group col-sm-6">
				<span><bean:message key="emergencias.no"/></span>
				<div class="input-daterange input-group">
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="emergencias.inicial" /></span>
					<html:text maxlength="14" styleClass="input" property="emrId" style="width:100%;text-align: left;"/>
					<span class="input-group-addon" style="font-size: 11px;"><bean:message key="emergencias.final"/></span>
					<html:text maxlength="14" styleClass="input" property="emrFinal" style="width:100%;text-align: left;" />
					<%-- <input maxlength="14" style="width:49%; height:22px" styleClass="input" property="emrId" placeholder="<bean:message key="emergencias.inicial" />"/>
					<input maxlength="14" style="width:49%; height:22px" styleClass="input" property="emrFinal" placeholder="<bean:message key="emergencias.final"/>"/>--%>
				</div>
			</div>

			<div class="form-group col-sm-6">
				<span><bean:message key="emergencias.cuenta" /></span>
				<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
					<div class="input-group" style="width:100%; ">
						<html:text maxlength="14" styleClass="input" property="accId"  style="width:90%;"/>
						<button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaFind(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;">
							<span class="glyphicon glyphicon-search"></span>
						</button>
					</div>
				</div>
			</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.clasefuga" /></span>
					<html:select styleClass="input" property="lcId" style="width:100%">
					<html:options collection="lcId.FIND" property="lcId" labelProperty="lcDescription"/>
					</html:select>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.origenfuga" /></span>
					<html:select styleClass="input" property="loId" style="width:100%">
					<html:options collection="loId.FIND" property="loId" labelProperty="loDescription"/>
					</html:select>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.reporto" /></span>
					<html:text maxlength="14" styleClass="input" property="emrCaller" style="width:100%"/>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.telefono" /></span>
					<html:text maxlength="14" styleClass="input" property="emrPhone" style="width:100%; height:22px"/>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.telefonotipo" /></span>
					<html:select styleClass="input" property="ptId" style="width:100%">
					<html:options collection="ptId.FIND" property="ptId" labelProperty="ptDescription"/>
					</html:select>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.tecnico" /></span>
					<html:select styleClass="input" property="techniciansName" style="width:100%">
					<html:options collection="tchnName.FIND" property="key" labelProperty="value"/>
					</html:select>
				</div>
				<div class="form-group col-sm-2">
					<span style="float: left; width: 100%"><bean:message key="emergencias.fechaemergencia" /></span>
					<div class="input-group date datetimepicker1" style="width: 100%">
						<html:text onclick="fLimpiarFechaInicial(this.form);" style="height: 25px;text-align: left;" styleClass="input-sm form-control " property="fechaInicial" readonly="true"/>
						<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					</div>
				</div>
				<div class="form-group col-sm-2">
					<span style="float: left; width: 100%"><br></span>
					<div class="input-group date datetimepicker2" style="width: 100%">
						<span class="input-group-addon" style="font-size: 11px;">a</span>
						<html:text onclick="fLimpiarFechaFinal(this.form);"  style="height: 25px;text-align: left;" styleClass="input-sm form-control " property="fechaFinal" readonly="true"/>
						<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					</div>
				</div>
				<div class="form-group col-sm-4">
                               
					<span><bean:message key="emergencias.horaemergencia" /></span>
                                        <div class="input-group date timepicker1" align="left" style="width:50%">
                                         <html:text onclick="fLimpiarHora(this.form);" styleId="hhmm1" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                                        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                                        </div>
					<html:text styleId="hora1" styleClass="input" property="hora" maxlength="2" style="width:1.2em" onkeypress="soloNumeros();" onblur="fValidaHora(this.form,this.name);"
					/><p class="2p">:</p>
					<html:text styleId="minuto1" styleClass="input" property="minuto" maxlength="2" style="width:1.2em"onkeypress="soloNumeros();"
					onblur="fValidaMinuto(this.form,this.name);"
					/>
					<html:select styleId="ampm1" property="amPm" styleClass="input" style="width:4em">
					<html:options collection="AmPm" property="key" labelProperty="value"/>
					</html:select>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.veracidad" /></span>
					<html:select property="emrTruth" styleClass="input" style="width:100%">
					<html:options collection="truth.FIND" property="key" labelProperty="value"/></html:select>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.estatus" /></span>
					<html:select styleClass="input" property="emrStatus" style="width:100%">
					<html:options collection="emrStatus.FIND" property="key" labelProperty="value"/>
					</html:select>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.medionotificacion" /></span>
					<html:select styleClass="input" property="ntId" style="width:100%">
					<html:options collection="ntId.FIND" property="ntId" labelProperty="ntDescription"/>
					</html:select>
				</div>

				<div class="form-group col-sm-4">
					<span><bean:message key="emergencias.createdUser" /></span>
					<html:select styleClass="input" property="createdUser" style="width:100%">
					<html:options collection="createdUser.FIND" property="key" labelProperty="value"/>
					</html:select>
				</div>

				<div class="form-group col-sm-12" align="right">
					<button data-toggle="tooltip" title="Buscar"  name="botBuscar" class="boton"
					onclick="return fBtnValBuscarEmr(this.form);" onmouseover="fActivo(this.firstChild);"
					onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-cog"></span></span></button>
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
                <div class="table-responsive">        
			<div class="form-group col-sm-4">
				<button data-toggle="tooltip" title="Agregar"  class="boton" onclick="fBtnAlta(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-plus"></span>
				</button>
				<button data-toggle="tooltip" title="Imprimir"  class="boton" onclick="imprimir(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-print"></span>
				</button>
			</div>
			<!--aqui empieza el grid de resultados-->		
			<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
				<thead>
					<tr>
						<th><bean:message key="emergencias.no"/></th>
						<th><bean:message key="emergencias.cuenta"/></th>
						<th><bean:message key="emergencias.reporto"/></th>
						<th><bean:message key="emergencias.createdUser"/></th>
						<th><bean:message key="emergencias.clasefuga"/></th>
						<th><bean:message key="emergencias.origenfuga"/></th>
						<th><bean:message key="emergencias.telefonotipo"/></th>
						<th><bean:message key="emergencias.medionotificacion"/></th>
						<th><bean:message key="emergencias.tecnico"/></th>
						<th><bean:message key="emergencias.fechaemergencia"/></th>
						<th><bean:message key="emergencias.horaemergencia"/></th>
						<th><bean:message key="emergencias.estatus"/></th>
					</tr>
				</thead>
				<%	boolean toogle = false;
				%>
				<tbody>
					<logic:present name="tabla" scope="request">
					<logic:iterate name="tabla"  id="lookup" type="com.tecmty.db.bean.EmergenciesVO">
					<%	toogle = !toogle;
					%><tr class="tableResults<%=toogle?0:1%>">
						<td><bean:write name="lookup" property="emrId"/></td>
						<td><bean:write name="lookup" property="accId"/></td>
						<td><bean:write name="lookup" property="emrCaller"/></td>
						<td><bean:write name="lookup" property="createdUser"/></td>
						<td><bean:write name="lookup" property="lcDescription"/></td>
						<td><bean:write name="lookup" property="loDescription"/></td>
						<td><bean:write name="lookup" property="ptDescription"/></td>
						<td><bean:write name="lookup" property="ntDescription"/></td>
						<td><bean:write name="lookup" property="techniciansName"/></td>
						<td><bean:write name="lookup" property="emrDateString"/></td>
						<td><bean:write name="lookup" property="emrHour"/></td>
						<td><bean:write name="lookup" property="emrStatus"/></td>

					</tr>
				</logic:iterate>
			</logic:present>
		</tbody>
	</table>
    </div>
</div>
</div>
</div>
</div>
</html:form>
