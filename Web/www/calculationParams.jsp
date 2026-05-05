<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/calculationParams.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="calculationParams.titulo"/></strong></h2>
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
				<logic:present name="periodoActual" scope="request">
					<div class="form-group col-sm-12" align="center">
						<span><bean:message key="calculationParams.periodoProgreso"/></span><br>
						<bean:write name="periodoActual"/>
					</div>
				</logic:present>
				<div class="form-group col-sm-4">
					<span><bean:message key="calculationParams.inSys"/></span>
					<html:select property="inSys" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" style="width:100%;">
					<html:options collection="inSys.description" property="key" labelProperty="value"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="calculationParams.periodo"/></span>
					<html:select property="periodoComercial" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" style="width:100%;">
					<html:options style="width:100%;" collection="calculatioParam.periods" property="key" labelProperty="value"/></html:select>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscar(this.form);return false;">
					<span class="glyphicon glyphicon-cog"></span></button>
				</div>
			</div>
		</div>
	</div>
	<div class="col-sm-12 col-centered ">
				<div class="box box-default">
					<div class="box-header with-border" >
						<div class="box-body">
                                                <div class="table-responsive">
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
								<thead>
									<tr class="headerGrid">
										<th><bean:message key="calculationParams.inSys"/></th>
										<th><bean:message key="calculationParams.periodo"/></th>
										<th><bean:message key="calculationParams.factorCorreccion"/></th>
										<th><bean:message key="calculationParams.poderCalorifico"/></th>
										<th>&nbsp;</th>
									</tr>
								</thead>	
								<%boolean toogle = false;%>
								<logic:present name="tabla" scope="request">
									<logic:iterate name="tabla" id="calcParams" type="com.tecmty.db.bean.CalculationParametersVO">
									<%toogle = !toogle;%>
										<tbody>
											<tr class="tableResults<%=toogle?0:1%>">
												<td><bean:write name="calcParams" property="insysDescription"/></td>
												<td><a href="calculationParams.do?axn=findParameters&periodoComercial=<%=calcParams.getCccPeriod()%>"><bean:write name="calcParams" property="cccPeriod"/></a></td>
												<td><bean:write name="calcParams" property="correctionFactor"/></td>
												<td><bean:write name="calcParams" property="calorificPower"/></td>
												<td>&nbsp;</td>
											</tr>
										</tbody>
									</logic:iterate>
								</logic:present>
								<logic:present name="showParameters" scope="request">
									<logic:iterate name="showParameters" id="calcParams" type="com.tecmty.db.bean.CalculationParametersVO">
										<tbody>
											<tr class="tableResults0">
												<td><bean:write name="calcParams" property="insysDescription"/></td>
												<td><bean:write name="calcParams" property="cccPeriod"/></td>
												<logic:present name="editParameters" scope="request">
													<td><html:text maxlength="6" styleClass="tableResults0" property="factorCorreccion4e" onkeypress="return valNumeros(event, this.value);"/></td>
													<td><html:text maxlength="9" styleClass="tableResults0" property="poderCalorifico4e" onkeypress="return valNumeros(event, this.value);"/></td>
												</logic:present>
												<logic:notPresent name="editParameters" scope="request">
													<td><bean:write name="calcParams" property="correctionFactor"/></td>
													<td><bean:write name="calcParams" property="calorificPower"/></td>
												</logic:notPresent>
												<logic:present name="editParameters" scope="request">
													<td><button  data-toggle="tooltip" title="Guardar" class="boton" onclick="fBtnGuardar(this.form,'updateParameters');return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
														<span class="glyphicon glyphicon-floppy-disk"></span></button></td>
												</logic:present>
											</tr>
										</tbody>
									</logic:iterate>
								</logic:present>
								<logic:notPresent name="showParameters" scope="request">
									<logic:present name="insertParams" scope="request">
										<tbody>	
											<tr class="tableResults0">
												<td><html:text maxlength="10" styleClass="tableResults0" property="insysDescription4e" readonly="true"/></td>
												<td><html:text maxlength="6" styleClass="tableResults0" property="periodoComercial4e" onkeypress="soloNumeros();" readonly="true"/></td>
												<td><html:text maxlength="6" styleClass="input" property="factorCorreccion4e" onkeypress="return valNumeros(event, this.value);"/></td>
												<td><html:text maxlength="9" styleClass="input" property="poderCalorifico4e" onkeypress="return valNumeros(event, this.value);"/></td>
												<td><button  data-toggle="tooltip" title="Guardar" class="boton" onclick="fBtnGuardar(this.form,'insertParameters');return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
													<span class="glyphicon glyphicon-floppy-disk"></span></button></td>
											</tr>
										</tbody>
									</logic:present>
								</logic:notPresent>
							</table>
                                                        </div>
						</div>
					</div>
				</div>
			</div>
		</html:form>
                   