<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/admoncuentas.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="lotId"/>
<!DOCTYPE html>
<SCRIPT>
var cuenta
</SCRIPT>

<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="admoncuentas.title"/></strong></h2>
         </div> 
      <div class="col-sm-12 col-centered ">
      	<div class="box box-default">
		<div class="box-header with-border" >
			<h3 class="box-title"></h3>
			<div class="box-tools pull-right">
				<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
			<div>
			</div>
			</div>
		</div>
		<div class="box-body" onkeypress="return submitUser(event, document.forms[0]);">
			<div class= "form-group col-sm-12">
				<div class="form-group col-sm-4">
               		<span><bean:message key="admoncuentas.cuenta"/>:</span>	
                 	<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                	 	<div class="input-group" style="width:100%; ">        
                 			<html:text maxlength="14" style="width:90%; " styleClass="input" property="accId"/>                
							<button  data-toggle="tooltip" title="Encontrar" style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);"
                                      onmouseover="fActivo(this.firstChild);"
                                      onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-search"></span></button>
						</div>
					</div>
				</div>
				<div class="form-group col-sm-4">
               		<span><bean:message key="admoncuentas.cliente"/>:</span>	
                 	<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                	 	<div class="input-group" style="width:100%; ">        
                 			<html:text maxlength="14" style="width:90%; " styleClass="input" property="clnId"/>              
							<button  data-toggle="tooltip" title="Encontrar" style="width:10%" class="boton" onclick="fBtnEncuentraCliente(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-search"></span></button>
						</div>
					</div>
				</div>
				<div class="form-group col-sm-4">
               		<span><bean:message key="admoncuentas.status"/>:</span>	
                 	<html:select style="width:100%"  styleClass="input" property="estatus"><html:options collection="admoncuenta.ESTATUSALTA" property="key" labelProperty="value"/></html:select>
				</div>
			</div>
			<div class= "form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.tipocuenta"/>:</span>
					<html:select style="width:100%"  styleClass="input" property="tipoCuenta"><html:options collection="admoncuenta.TIPOCUENTA" property="tacId" labelProperty="tacDescription" /></html:select>			
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.clasecuenta"/>:</span>
					<html:select style="width:100%"  styleClass="input" property="claseCuenta"><html:options collection="admoncuenta.CLASECUENTA" property="cacId" labelProperty="cacDescription" /></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.tarifa"/>:</span>
					<html:select onchange=" fDoGet('getSelect.do?axn=getTARID&trg=giro&rteInd='+this.value);deshabilitagiro(this.form);" style="width:100%"  styleClass="input" property="tarifa"><html:options collection="admoncuenta.TARIFA" property="rteId" labelProperty="rteDescription" /></html:select>
				</div>
			</div>
			<div class= "form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.giro"/>:</span>
					<html:select  style="width:100%"  styleClass="input" property="giro">
   					<html:options collection="admoncuenta.GIROEDICION" property="rteInd" labelProperty="indDescription" /></html:select>
				</div>
				<div class="form-group col-sm-4">
               		<span><bean:message key="admoncuentas.medidor"/>:</span>	
                 	<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                	 	<div class="input-group" style="width:100%; ">                      
							<html:text styleClass="input" style="width:90%; " property="metId"/>              
							<button  data-toggle="tooltip" title="Encontrar" style="width:10%" class="boton" onclick="fBtnEncuentraMedidor(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-search"></span></button>
						</div>
					</div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.direccionEntrega"/></span>
					<html:text style="width:100%" styleClass="input" property="direccionEntrega"/>
				</div>
			</div>
			<div class= "form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.nombre"/>:</span>
					<html:text style="width:100%" styleClass="input" property="nombre"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.apellidopaterno"/>:</span>
					<html:text style="width:100%" styleClass="input" property="apPaterno"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.apellidomaterno"/>:</span>
					<html:text style="width:100%" styleClass="input" property="apMaterno"/>
				</div>
			</div>
			<div class= "form-group col-sm-12">
				
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.curp"/>:</span>
					<html:text style="width:100%" styleClass="input" property="curp"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.rfc"/>:</span>
					<html:text style="width:100%" styleClass="input" property="rfc"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.tipocliente"/>:</span>
					<html:select style="width:100%"  styleClass="input" property="tipoCliente"><html:options collection="admoncuenta.TIPOCLIENTE" property="key" labelProperty="value"/></html:select>
				</div>
			</div>
			<div class= "form-group col-sm-12">
				
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.subsistema"/>:</span>
					<html:select style="width:100%" onchange="fDeshabilitaLocalizacion(this.form)" styleClass="input" property="subsistema"><html:options collection="admoncuenta.SUBSISTEMA" property="subId" labelProperty="subName"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.sector"/>:</span>
					<html:select style="width:100%" onchange="fDeshabilitaLocalizacion(this.form)" styleClass="input" property="sector"><html:options collection="admoncuenta.SECTOR" property="secId" labelProperty="secName"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.manzana"/>:</span>
						<html:text onkeyup="fDeshabilitaLocalizacion(this.form)" maxlength="4" style="width:100%" styleClass="input" property="manzana"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.lote"/>:</span>
						<html:text onkeyup="fDeshabilitaLocalizacion(this.form)" maxlength="3" style="width:100%" styleClass="input" property="lote"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.fraccion"/>:</span>
						<html:text onkeyup="fDeshabilitaLocalizacion(this.form)" maxlength="2" style="width:100%" styleClass="input" property="fraccion"/>
					</div>
				</div>
			</div>
			<div class= "form-group col-sm-12">
				
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.ctohdr"/>:</span>
					<html:text maxlength="15" style="width:100%" styleClass="input" property="ctohdr"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.calle"/></span>
					<html:text style="width:100%"    styleClass="input" property="calle"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.numero"/></span>
					<html:text style="width:100%"  maxlength="5"   styleClass="input" property="numero"/>
				</div>
			</div>
			<div class= "form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.numCatastral"/></span>
					<html:text style="width:100%"   maxlength="15"   styleClass="input" property="numCatastral"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="admoncuentas.colonia"/></span>
					<html:select style="width:100%"  styleClass="input" property="colonia"><html:options collection="admoncuenta.TIPOCOLONIA" property="rznId" labelProperty="rznName"/></html:select>
				</div>
                                 <div class="form-group col-sm-4">
        <span><bean:message key="admoncuentas.ultimoperiodo"/>:</span>
			<html:select style="width:100%"  styleClass="input" property="ultimoPeriodo"><html:options collection="admoncuenta.TMEDIDOR" property="key" labelProperty="value"/>
      </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="admoncuentas.tienemedidor"/>:</span>
            <html:select style="width:100%"  styleClass="input" property="tieneMedidor"><html:options collection="admoncuenta.TMEDIDOR" property="key" labelProperty="value"/>
            </html:select>
        </div>
				<div class="form-group col-sm-12" align="right">
						<button data-toggle="tooltip" title="Buscar" class="boton" name="botonejecutar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fNoVacio(this.form)){if(validaBusqueda(this.form))fBtnSubmit(this.form,'find')};return false;"><span class="glyphicon glyphicon-cog"></span></button>
				</div>
			</div>
			
		</div>
	</div>
</div>
<!--aqui terminan los campos del cliente-->
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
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
						}
                        %>
                    <div class="table-responsive">    
                       <div class="form-group col-sm-4">
                        			<button data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEdita(this.form);return false;"><span class="glyphicon glyphicon-edit"></span></button>
                       			
                        </div>

<!--aqui empieza el grid de resultados-->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                             <th>
                                             <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/>
                                             </th>
							                 <th>
							                 <bean:message key="admoncuentas.cuenta"/>
							                 </th>
										     <th><bean:message key="admoncuentas.localizacion"/></th>
							                 <th>
							                     <bean:message key="admoncuentas.cliente"/>
							                 </th>
							                 <th>
							                     <bean:message key="admoncuentas.tipocuenta"/>
							                 </th>
							                 <th>
							                     <bean:message key="admoncuentas.empleado"/>
							                 </th>
							                 <th>
							                     <bean:message key="admoncuentas.tarifa"/>
							                 </th>
							                 <th>
							                     <bean:message key="admoncuentas.status"/>
							                 </th>
							                 <th>
							                     <bean:message key="admoncuentas.direccion"/>
							                 </th>
							                 <th>
							                     <bean:message key="admoncuentas.direccionEntrega"/>
							                 </th>
							                 <th>
							                     <bean:message key="admoncuentas.fechafac"/>
							                  </th>
                                                                         <th>
                                                                             <bean:message key="admoncuentas.fecharetmed"/>
                                                                         </th>
									</tr>
								</thead>
								<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="lotes" type="com.tecmty.db.bean.LotesVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                 <td>
												                     <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="lotes" property="accId"/>_<bean:write name="lotes" property="accStatus"/></html:multibox>
												                 </td>
												                <td ><bean:write name="lotes" property="accId"/></td>
											                 	<td ><bean:write name="lotes" property="localizacion"/></td>
																<td ><bean:write name="lotes" property="titular"/></td>
																<td ><bean:write name="lotes" property="tacDescription"/></td>
																<td ><bean:write name="lotes" property="userId"/></td>
																<td ><bean:write name="lotes" property="rteDescription"/></td>
																<td ><bean:write name="lotes" property="accStatus"/></td>
																<td ><bean:write name="lotes" property="direccion"/></td>
																<td ><bean:write name="lotes" property="accDeliveryAddress"/></td>
																<td ><bean:write name="lotes" property="invoiceString"/></td>
                                                                                                                                <td ><bean:write name="lotes" property="invoiceString"/></td>
												             </tr>
												</logic:iterate>
												</logic:present>
										</tbody>
							</table>
                                                </div>
		
<!--aqui terminan los resultados-->
			
			</div>
		</div>
	</div>
</div>
</html:form>
