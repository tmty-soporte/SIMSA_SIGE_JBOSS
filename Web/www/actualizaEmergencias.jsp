<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/emergencias.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="emrHour4e"/>
            <html:hidden property="emrId4e"/>
            <html:hidden property="accId"/>
            <!--aqui empiezan los filtros-->
	<!DOCTYPE html>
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
						
		<div class="box-body" onkeypress="submitUser(event, document.forms[0])">
			<div class="panel-group">
		    	<div class="panel panel-default">
		     		<div class="panel-body">
							<logic:notPresent name="emergenciasModificacion" scope="request">
								<jsp:useBean id="emergenciasModificacion" class="com.tecmty.db.bean.EmergenciesVO" scope="request"/>
							</logic:notPresent>
							<logic:present name="emergenciasCuenta" scope="request">
								<div class="form-group col-sm-3">
									<span><bean:message key="emergencias.cuenta"/></span>
									<bean:write name="emergenciasCuenta" property="accId"/>
								</div>
								<div class="form-group col-sm-3">
									<span><bean:message key="emergencias.titular"/></span>
									<bean:write name="emergenciasCuenta" property="cliente"/>
								</div>
								<div class="form-group col-sm-3">
									<span><bean:message key="emergencias.direccion"/></span>
									<bean:write name="emergenciasCuenta" property="domicilio"/>
								</div>
								<div class="form-group col-sm-3">
									<span><bean:message key="emergencias.telefono"/></span>
									<bean:write name="emergenciasCuenta" property="clnTel"/>
								</div>
							</logic:present>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.no"/></span>
								<bean:write name="emergenciasModificacion" property="emrId"/>
							</div>
							<div class="form-group col-sm-12"></div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.createdUser"/></span>
								<html:select disabled="true" styleClass="inputDis" property="createdUser4e" style="width:100%">
								<html:options collection="createdUser.FIND" property="key" labelProperty="value"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.reporto"/></span>
								<html:text style="width:100%" styleClass="input" property="emrCaller4e"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.tecnico"/></span>
								<html:select styleClass="input" property="tchnId4e" style="width:100%">
								<html:options collection="tchnName.FIND" property="key" labelProperty="value"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.fechaemergencia"/></span><br>
								<div class="form-group col-xs-7" style="padding:0px;">
									<div class="input-group date datetimepicker1" style="width:100%">
										<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="emrDate4e" readonly="true"/>
										<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i> </span>
									</div>	
								</div>
								<div class="form-group col-xs-4" style="padding:0px;">
                                                                    <div class="input-group date timepicker2" align="left" style="width:100%">
                                                                        <html:text styleId="hhmm2" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                                                                        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                                                                    </div>
									<html:text styleClass="input" styleId="hora2" property="hora4e" maxlength="2" style="width:1.2em; height: 25px" onkeypress="soloNumeros(event);" onblur="fValidaHoraActualizada(this.form,this.name);"/><p class="2p">:</p>
									<html:text styleClass="input" styleId="minuto2" property="minuto4e" maxlength="2" style="width:1.2em;height: 25px" onkeypress="soloNumeros(event);" onblur="fValidaMinutoActualizada(this.form,this.name);"/>
									<html:select property="amPm4e" styleId="ampm2" styleClass="input" style="width:3em; height: 25px"><html:options collection="emergencias.AmPm" property="key" labelProperty="value"/></html:select>
								</div>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.veracidad"/></span>
								<html:checkbox value="1" property="emrTruth4e"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.clasefuga"/></span>
								<html:select style="width:100%" styleClass="input" property="lcId4e">
								<html:options collection="lcId.FIND" property="lcId" labelProperty="lcDescription" /></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.origenfuga"/></span>
								<html:select styleClass="input" property="loId4e" style="width:100%"><html:options collection="loId.FIND" property="loId" labelProperty="loDescription"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.telefono"/></span>
								<html:text style="width:100%" maxlength="15" styleClass="input" property="emrPhone4e"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.telefonotipo"/></span>
								<html:select style="width:100%" styleClass="input" property="ptId4e"><html:options collection="ptId.FIND" property="ptId" labelProperty="ptDescription"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.estatus"/></span>
								<html:select styleClass="input" property="emrStatus4e" style="width:100%"><html:options collection="emrStatus.EDIT" property="key" labelProperty="value"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.medionotificacion"/></span>
								<html:select style="width:100%" styleClass="input" property="ntId4e"><html:options collection="notificacion.EDIT" property="ntId" labelProperty="ntDescription"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.direccion"/></span>
								<html:text style="width:100%" styleClass="input" property="emrAdress4e"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.entrecalles"/></span>
								<html:text style="width:100%" styleClass="input" property="emrStreetsBetween4e" />
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.comentarios"/></span>
								<html:textarea rows="2" property="emrComments4e" styleClass="input" style="width:100%"/>
							</div>
						</div>
					</div>
				</div>
					<div class="panel panel-default">
						<div class="panel-heading" align="center" style="font-weight:bold">
							<span>RESULTADOS</span>
						</div>
						<div class="panel-body">
							
							<div class="form-group col-sm-3">
								<span><bean:message key="emergencias.fechaArribo"/></span><br>
                                                        <div class="input-group date timepicker3" align="left" style="width:50%">
                                                                <html:text styleId="hhmm3" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                                                                <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                                                        </div>
                                            <html:text styleClass="input" styleId="hora3" property="arrHour4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaHoraActualizada2(this.form.arrHour4e);"/><p class="2p">:</p>
                                            <html:text styleClass="input"  styleId="minuto3" property="arrMin4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaMinutoActualizada2(this.form.arrMin4e);"/>
                                            <html:select property="arrMerid4e" styleId="ampm3" styleClass="input" style="width:4.5em">
                                                <html:options collection="emergencias.AmPm" property="key" labelProperty="value"/>
                                            </html:select>
							</div>
							<div class="form-group col-sm-3">
								<span><bean:message key="emergencias.fechaDeteccion"/></span><br>
                                                        <div class="input-group date timepicker4" align="left" style="width:50%">
                                                                <html:text styleId="hhmm4" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                                                                <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                                                        </div>
                                                    <html:text styleClass="input" styleId="hora4" property="detHour4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaHoraActualizada2(this.form.detHour4e);"/><p class="2p">:</p>
                                                    <html:text styleClass="input" styleId="minuto4" property="detMin4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaMinutoActualizada2(this.form.detMin4e);"/>
                                                    <html:select property="detMerid4e" styleId="ampm4" styleClass="input" style="width:4.5em">
                                                        <html:options collection="emergencias.AmPm" property="key" labelProperty="value"/>
                                                    </html:select>
							</div>
							<div class="form-group col-sm-3">
                                                            <span><bean:message key="emergencias.fechaFin"/></span><br>
                                                                <div class="input-group date timepicker5" align="left" style="width:50%">
                                                                    <html:text styleId="hhmm5" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                                                                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                                                                </div>
								 <html:text styleClass="input" styleId="hora5" property="finHour4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaHoraActualizada2(this.form.finHour4e); horasTrabajadas(this.form.hora4e.value, this.form.minuto4e.value, this.form.amPm4e.value, this.form.finHour4e.value, this.form.finMin4e.value, this.form.finMerid4e.value, 'hTrabajo');"/><p class="2p">:</p>
                      <html:text styleClass="input" styleId="minuto5" property="finMin4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaMinutoActualizada2(this.form.finMin4e); horasTrabajadas(this.form.hora4e.value, this.form.minuto4e.value, this.form.amPm4e.value, this.form.finHour4e.value, this.form.finMin4e.value, this.form.finMerid4e.value, 'hTrabajo');"/>
                      <html:select property="finMerid4e" styleId="ampm5" styleClass="input" style="width:4.5em" onchange="horasTrabajadas(this.form.hora4e.value, this.form.minuto4e.value, this.form.amPm4e.value, this.form.finHour4e.value, this.form.finMin4e.value, this.form.finMerid4e.value, 'hTrabajo');">
                       <html:options collection="emergencias.AmPm" property="key" labelProperty="value"/>
                      </html:select>
							</div>
							<div class="form-group col-sm-3">
								<span><bean:message key="emergencias.fechaTrabajo"/></span><br>
								<div class="inputDisTD" id="hTrabajo"></div>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.tipoFuga"/></span>
								<html:select style="width:100%" styleClass="input" property="ltId4e"><html:options collection="tipoFuga.EDIT" property="ltId" labelProperty="ltDescription"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.comDeteccion"/></span>
								<html:textarea rows="4" styleId="sitComment4" property="sitComment4e" styleClass="input" style="width:100%"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.comTrabajo"/></span>
								<html:textarea rows="4" styleId="workComment4e" property="workComment4e" styleClass="input" style="width:100%"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="emergencias.comObservacion"/></span>
								<html:textarea rows="4" styleId="obsComment4e" property="obsComment4e" styleClass="input" style="width:100%"/>
							</div>
						</div>
					</div>
					
							<div class="form-group col-sm-12" align="right">
								<button  data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" styleclass="width: 50px;" onclick="if(textAreaMaxLength(this.form))return fSubmitActualizaEmergencias(this.form,<bean:write name="emergenciasCuenta" property="accId"/>);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-floppy-disk"></span></button>
								<logic:present name="cancelar" scope="session">
									<button  data-toggle="tooltip" title="Cancelar" class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
									<span class="glyphicon glyphicon-remove"></span></button>
								</logic:present>
								<logic:present name="backToAclarations" scope="session">
									<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnRegresaAclaracionesAccountEdit(this.form,<bean:write name="emergenciasCuenta" property="accId"/>)">
									<span class="glyphicon glyphicon-arrow-left"></span></button>
								</logic:present>
							</div>
						</div>
					</div>
				</div>
			</html:form>
<script>horasTrabajadas(document.forms[0].hora4e.value, document.forms[0].minuto4e.value, document.forms[0].amPm4e.value, document.forms[0].finHour4e.value, document.forms[0].finMin4e.value, document.forms[0].finMerid4e.value, 'hTrabajo');</script>