<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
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
<html:hidden property="fecha"/>
<html:hidden property="bandera"/>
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
				<logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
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
				</logic:notEqual>
				<div class="form-group col-sm-12">
                               
				</div>
				<div class="form-group col-sm-3">
					<span><bean:message key="aclara.consulta"/> <bean:message key="aclara.fecha"/></span>
					<div class="input-group date datetimepicker1" style="width:100%">
						<html:text maxlength="10" style="height: 25px; width:100%" styleClass="input-sm form-control" property="metInvoiceDate4e" readonly="true"/>
					  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					</div>
                                    </div>
                                   <div class="form-group col-sm-2">
                                    <span><br></span>
					<div style="width: 50%" align="left">
						<button  data-toggle="tooltip" title="Buscar Facturaci&oacute;n" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscafecha(this.form)" >
						<span class="glyphicon glyphicon-cog"></span></button>
					</div>
				</div>
				<div class="form-group col-sm-6">
					<div class = "col-sm-12">
						<h4 class="text-center"><strong><bean:message key="aclara.actividades"/></strong></h4>
					</div>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
						<logic:present name="todoscampos0"  scope="request">
							<thead>
								<tr>  <th ><bean:message key="aclara.lectura"/></th></tr>
							</thead>
							<tbody>
								<logic:iterate   name="todoscampos0" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
									<%	boolean toogles = false;%>
										<%toogles = !toogles;%>
									<tr  class="tableResults<%=toogles?0:1%>" >
										<td ><bean:write name="campos" property="subSec"/></td>
									</tr>  
								</logic:iterate>
							</tbody>
						</logic:present>
						<%	boolean toogles1 = false;%>
						<logic:present name="todoscampos1"  scope="request">
							<thead>
								<tr> <th ><bean:message key="aclara.validacion"/></th></tr>
							<thead>
							<tbody>
							<logic:iterate   name="todoscampos1" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
								<%toogles1 = !toogles1;%>
			                      <tr  class="tableResults<%=toogles1?0:1%>" >
			                          <td ><bean:write name="campos" property="subSec"/></td>
			                      </tr> 
							</logic:iterate>
							</tbody>
						</logic:present>
						<%	boolean toogles2 = false;%>
						<logic:present name="todoscampos2"  scope="request">
							<thead>
								<tr><th ><bean:message key="aclara.facturacion"/></th></tr>
							</thead>
							<tbody>
								<logic:iterate   name="todoscampos2" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
									<% toogles2 = !toogles2;%>
										<tr  class="tableResults<%=toogles2?0:1%>" >
											<td ><bean:write name="campos" property="subSec"/></td>
										</tr>
								</logic:iterate>
							</tbody>		
						</logic:present>
						<%	boolean toogles3 = false;%>
						<logic:present name="todoscampos3"  scope="request">
							<thead>
								<tr> <th ><bean:message key="aclara.impfacturacion"/></th></tr>
							</thead>
							<tbody>
								<logic:iterate   name="todoscampos3" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
								<% toogles3 = !toogles3;%>
									<tr  class="tableResults<%=toogles3?0:1%>" >
										<td ><bean:write name="campos" property="subSec"/></td>
									</tr>
								</logic:iterate>
							</tbody>	
						</logic:present>
						<% boolean toogles4 = false; %>
						<logic:present name="todoscampos4"  scope="request">
							<thead>
								<tr><th ><bean:message key="aclara.entrega"/></th></tr>
							</thead>
							<tbody>
								<logic:iterate   name="todoscampos4" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
								<%	boolean toogles = false;%>
								<%toogles4 = !toogles4;%>
								<tr  class="tableResults<%=toogles4?0:1%>" >
									<td ><bean:write name="campos" property="subSec"/></td>
								</tr>
								</logic:iterate>
							</tbody>
						</logic:present>
						<%	boolean toogles5 = false;%>
						<logic:present name="todoscampos5"  scope="request">
							<thead>
								<tr> <th ><bean:message key="aclara.vencimiento"/></th></tr>
							</thead>
							<tbody>							
								<logic:iterate   name="todoscampos5" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
									<%	toogles5 = !toogles5;%>
									<tr  class="tableResults<%=toogles5?0:1%>" >
										<td ><bean:write name="campos" property="subSec"/></td>
									</tr>
								</logic:iterate>
							</tbody>
						</logic:present>
						<%	boolean toogles6 = false; %>
						<logic:present name="todoscampos6"  scope="request">
							<thead>
								<tr><th ><bean:message key="aclara.suspension"/></th></tr>
							</thead>
							<tbody>
								<logic:iterate   name="todoscampos6" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
								<%	toogles6 = !toogles6;%>
									<tr  class="tableResults<%=toogles6?0:1%>" >
										<td ><bean:write name="campos" property="subSec"/></td>
									</tr>
								</logic:iterate>
							</tbody>	
						</logic:present>
						<% boolean toogles7 = false;  %>
						<logic:present name="todoscampos7"  scope="request">
							<thead>
								<tr><th ><bean:message key="aclara.domiciliacion"/></th></tr>
							</thead>
							<tbody>
								<logic:iterate   name="todoscampos7" id="campos" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
									<%	toogles7 = !toogles7;%>
									<tr  class="tableResults<%=toogles7?0:1%>" >
										<td ><bean:write name="campos" property="subSec"/></td>
									</tr>
								</logic:iterate>
							</tbody>
						</logic:present>
					</table>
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
					<h4 class="text-center"><strong><bean:message key="aclara.titlecf"/></strong></h4>
				</div>
				<div class="form-group col-sm-4">
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
						<thead>
							<tr class="headerGrid">
								<th><bean:message key="aclara.periodo"/></th>
								<th><bean:message key="aclara.lectura"/></th>
								<th><bean:message key="aclara.validacion"/></th>
								<th><bean:message key="aclara.facturacion"/></th>
								<th><bean:message key="aclara.entrega"/></th>
								<th><bean:message key="aclara.vencimiento"/></th>
								<th><bean:message key="aclara.suspension"/></th>
							</tr>
						</thead>
						<%	boolean toogle = false;%>
						<tbody>
							<logic:present name="tabla" scope="request">
								<logic:iterate name="tabla" id="calendario" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
								<%	toogle = !toogle;%>
									<tr class="tableResults<%=toogle?0:1%>" >
										<td><bean:write name="calendario" property="cccPeriod"/></td>
										<td><bean:write name="calendario" property="cccRead"/></td>
										<td><bean:write name="calendario" property="cccValidation"/></td>
										<td><bean:write name="calendario" property="cccInvoice"/></td>
										<td><bean:write name="calendario" property="cccDelivery"/></td>
										<td><bean:write name="calendario" property="cccDueDate"/></td>
										<td><bean:write name="calendario" property="cccCutDate"/></td>
									</tr>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
</html:form>