<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<!--aqui terminan los taglibs requeridos -->


<html:form method="post" action="/admoncuentas.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

<!DOCTYPE html>
		<div class="col-sm-12 col-centered ">
			<h2 class="text-center"><strong><bean:message key="admoncuentas.title"/></strong></h2>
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
						 <logic:notPresent name="busquedaAcc" scope="request">
		                    <jsp:useBean id="busquedaAcc" class="com.tecmty.db.bean.LotesVO" scope="session"/>
		              	</logic:notPresent>
						<div class="box-body">
							<logic:present name="busquedaAcc" scope="session">
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.cuenta"/></span>
									<bean:write name="busquedaAcc" property="accId"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.medidor"/></span>
									<bean:write name="busquedaAcc" property="metId"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.cliente"/></span>
									<bean:write name="busquedaAcc" property="clnId"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.giro"/></span>
									<bean:write name="busquedaAcc" property="indDescription"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.titular"/></span>
									<bean:write name="busquedaAcc" property="titular"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.diametrotoma"/></span>
									<bean:write name="busquedaAcc" property="dmtDescription"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.agrupadora"/></span>
									<bean:write name="busquedaAcc" property="accIdDeliveryAddress"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.fechafac"/></span>
									<bean:write name="busquedaAcc" property="invoiceString"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.direccionagrupadora"/></span>
									<bean:write name="busquedaAcc" property="accDeliveryAddress"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.tipocuenta"/></span>
									<bean:write  name="busquedaAcc" property="tacDescription"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="admoncuentas.lote"/></span>
									<bean:write name="busquedaAcc" property="localizacion"/>
								</div>
							</logic:present>
							<div class="form-group col-sm-4">
								<html:checkbox property="cambiarCliente" value="1" onclick="valCorregirCliente(this.form);"/><span><bean:message key="admoncuentas.cliente"/></span>
								<html:text style="width:99%" styleClass="inputDis" disabled="true" property="clnId"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="admoncuentas.titular"/></span>
								<bean:write name="busquedaAcc" property="titular"/>
							</div>
							<div class="form-group col-sm-4">
								<html:checkbox property="cambiarLote" value="1" onclick="valCorregirLote(this.form);"/>
								<span><bean:message key="admoncuentas.lote"/></span>
								<html:text style="width:99%" styleClass="inputDis" disabled="true" property="lotId"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="admoncuentas.lote"/></span>
								<bean:write name="busquedaAcc" property="localizacion"/>
							</div>
							<div class="form-group col-sm-4">
								<html:checkbox property="cambiarAccIdGrouped" value="1" onclick="valCorregirCuentaAgrupada(this.form);"/>
								<span><bean:message key="admoncuentas.agrupadora"/></span>
								<html:text style="width:99%" styleClass="inputDis" disabled="true" property="accIdGrouped"/>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="admoncuentas.direccionagrupadora"/></span>
								<bean:write name="busquedaAcc" property="accDeliveryAddress"/>
							</div>
							<div class="form-group col-sm-4">
								<html:checkbox property="cambiarTipoCuenta" value="1" onclick="valCorregirTipoCuenta(this.form);"/>
								<span><bean:message key="admoncuentas.tipocuenta"/></span>
								<html:select style="width:100%"  styleClass="inputDis" disabled="true" property="tipoCuenta"><html:options collection="admoncuenta.TIPOCUENTA" property="tacId" labelProperty="tacDescription" /></html:select>
							</div>
							<div class="form-group col-sm-4">
								<html:checkbox property="cambiarNomina" value="1" onclick="valCorregirNomina(this.form);"/>
								<span><bean:message key="admoncuentas.nomina"/></span>
								<html:text style="width:98.5%" styleClass="inputDis" disabled="true" property="userId"/>
							</div>
							<div class="form-group col-sm-4">
								<html:checkbox property="cambiarFechaGracia" value="1" onclick="valCorregirFechaGracia(this.form);"/>
								<span><bean:message key="admoncuentas.fechagracia"/></span>
								<div class="input-group date" id="datepicker1" style="width:100%">
									<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaGracia"/>
								  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
								</div>
							</div>
						</div>
					</div>
				</div>
			</html:form>
		