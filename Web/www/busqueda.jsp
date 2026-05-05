<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/busquedas.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="actionRet"/>
<html:hidden property="axnRet"/>
<html:hidden property="fieldRet"/>
<html:hidden property="opcion"/>

<div class="col-sm-12 col-centered ">
     <div class="box box-default">
		<div class="box-header with-border" >
			<h3 class="box-title"></h3>
			<div class="box-tools pull-right">
			</div>				
			<div class="box-body">
				<div class="form-group col-sm-12">
					<div class="form-group col-xs-3">
						<html:radio property="opciones" onclick="fsetTipoBusqueda(this.form,this.value);" value="2"/>
						<span><bean:message key="busqueda.cuenta"/></span>        
					</div>
					<div class="form-group col-xs-3">
						<html:radio property="opciones" onclick="fsetTipoBusqueda(this.form,this.value)" value="1" />
						<span><bean:message key="busqueda.cliente"/></span>
					</div>
					<div class="form-group col-xs-3">
						<html:radio property="opciones"  onclick="fsetTipoBusqueda(this.form,this.value)" value="3"/>
						<span><bean:message key="busqueda.medidor"/></span>
					</div>
					<div class="form-group col-xs-3">
						<html:radio property="opciones"  onclick="fsetTipoBusqueda(this.form,this.value)" value="4"/>
						<span><bean:message key="busqueda.concepto"/></span>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
<logic:equal  name="busquedaForm" property="opciones" value="1" >
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="clientes.buscarcliente"/></strong></h2>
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
            	<div class="col-sm-12" onkeypress="SubmitCliente(event, this.id);">
                <div class="form-group col-sm-4">
            			<span><bean:message key="clientes.name"/>:</span>
            			<html:text  property="clnName"  styleClass="input" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.app"/>:</span>
            			<html:text styleClass="input" property="clnApPat" style="width:100%" />
            		</div>
                        <div class="form-group col-sm-4">
            			<span><bean:message key="clientes.apm"/>:</span>
            			<html:text styleClass="input" property="clnApMat" style="width:100%" />
            		</div>
            		<div class="form-group col-sm-4">
	            		<div class="input-group" style="width: 100%;">
	            			<div class="col-xs-6" style="margin-left: -15px;"><span><bean:message key="clientes.rfc"/>:</span></div>
	            			<div class="col-xs-6"><span><bean:message key="clientes.curp"/>:</span></div>
	            		</div>
	            		<div class="input-group date" style="width: 100%;">
	            			<html:text styleClass="input" property="clnRFC" style="width:49%" onblur="fcambiaMayuscula(clnRFC)"/>
	            			<html:text styleClass="input" style="margin-left: 2%;width: 49%;" property="clnCURP" onblur="fcambiaMayuscula(clnCURP)"/>
	            		</div>
	            	</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.mail"/>:</span>
            			<html:text styleClass="input" property="clnEMail" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.dirfisc"/>:</span>
            			<html:text  property="clnDirFis"  styleClass="input" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
			             <div class="input-group" style="width: 100%;">
			                    <div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="clientes.tel"/>:</span></div>
			                    <div class="col-xs-4"><span><bean:message key="clientes.tel"/>2:</span></div>
			                    <div class="col-xs-4"><span><bean:message key="clientes.cel"/>:</span></div>
			              </div>
			                   
			              <div class="input-group" style="width: 100%;height: 27px;">
			                    <html:text  styleClass="input" style="width:32%" property="clnTel"/>
			                    <html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="clnTel2"/>
			                    <html:text  styleClass="input" style="width:32%" property="clnTelCel"/>
			              </div>
              		 </div>
            		<div class="form-group col-sm-12" align="right">
            			<button  data-toggle="tooltip" title="Buscar"  name="botBuscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fvalidaCamposFilterCliente(this.form);"><span class="glyphicon glyphicon-cog"></span></button>
            		</div>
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
						}
                        %>
            <div class="table-responsive">
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                            <th><bean:message key="clientes.id"/></th>
										    <th><bean:message key="clientes.name"/></th>
										    <th><bean:message key="clientes.dirfisc"/></th>
										    <th><bean:message key="clientes.tel"/></th>
										    <th><bean:message key="clientes.tel2"/></th>
										    <th><bean:message key="clientes.cel"/></th>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="lookup" type="com.tecmty.db.bean.ClientsDO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                <td><bean:write name="lookup" property="clnId"/></td>
															    <td style=" white-space: pre-line;"><bean:write name="lookup" property="clnApPat"/> <bean:write name="lookup" property="clnApMat"/> <bean:write name="lookup" property="clnName"/></td>
															    <td style=" white-space: pre-line;"><bean:write name="lookup" property="clnDirFis"/></td>
															    <td><bean:write name="lookup" property="clnTel"/></td>
															    <td><bean:write name="lookup" property="clnTel2"/></td>
															    <td><bean:write name="lookup" property="clnTelcel"/></td>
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
</logic:equal>
			
<logic:equal  name="busquedaForm" property="opciones" value="2" >
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="clientes.buscarcuenta"/></strong></h2>
		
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
            	<div class="col-sm-12" onkeypress="SubmitCliente(event, this.id);">
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.name"/>:</span>
            			<html:text property="clnName"  styleClass="input" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.app"/>:</span>
            			<html:text styleClass="input" property="clnApPat" style="width:100%" />
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.apm"/>:</span>
            			<html:text styleClass="input" property="clnApMat" style="width:100%" />
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.calle"/>:</span>
            			<html:text styleClass="input" property="lotStreet" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.numero"/>:</span>
            			<html:text styleClass="input" style="width:100%" property="lotStreetNum"/>
            		</div>
            		<div class="form-group col-sm-12" align="center">
            			<span><bean:message key="clientes.localizacion"/>:</span>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.subsistema"/></span>
            			<html:select styleClass="input" style="width:100%" property="subsistemalupacuenta">
            				<html:options collection="subsistemaHA" property="subName"labelProperty="subName"/>
            			</html:select>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.sector"/></span>
            			<html:select styleClass="input" style="width:100%" property="sectorlupacuenta">
            				<html:options collection="sectoresHA" property="secName" labelProperty="secName"/>
            			</html:select>
            		</div>
            		<div class="form-group col-sm-4">
			             <div class="input-group " style="width: 100%;">
			                    <div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="clientes.manzana"/></span></div>
			                    <div class="col-xs-4"><span><bean:message key="clientes.lote"/></span></div>
			                    <div class="col-xs-4"><span><bean:message key="clientes.fraccion"/></span></div>
			                </div>
	                   
		                   <div class="input-group" style="width: 100%;height: 27px;">
		                    <html:text  styleClass="input" style="width:32%" property="manzanalupacuenta" maxlength="4"/>
		                    <html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="lotelupacuenta" maxlength="3"/>
		                    <html:text  styleClass="input" style="width:32%" property="fraccionlupacuenta" maxlength="2"/>
		                   </div>
              	 	</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.meter"/>:</span>
            			<html:text style="width:100%" styleClass="input" property="lotMeter"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.dirfisc"/>:</span>
            			<html:text  property="clnDirFis" styleClass="input" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.zipcode"/>:</span>
            			<html:text styleClass="input" property="lotZipCode" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="clientes.mail"/>:</span>
            			<html:text styleClass="input" property="clnEMail" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
	            		<div class="input-group" style="width: 100%;">
	            			<div class="col-xs-6" style="margin-left: -15px;"><span><bean:message key="clientes.rfc"/>:</span></div>
	            			<div class="col-xs-6"><span><bean:message key="clientes.curp"/>:</span></div>
	            		</div>
	            		<div class="input-group" style="width: 100%;">
	            			<html:text style="width:49%" styleClass="input" property="clnRFC" onblur="fcambiaMayuscula(clnRFC)"/>
	            			<html:text styleClass="input" style="margin-left: 2%;width: 49%;" property="clnCURP" onblur="fcambiaMayuscula(clnCURP)"/>
	            		</div>
	            	</div>
            		<div class="form-group col-sm-4">
	             		<div class="input-group" style="width: 100%;">
		                    <div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="clientes.tel"/>:</span></div>
		                    <div class="col-xs-4"><span><bean:message key="clientes.tel"/>2:</span></div>
		                    <div class="col-xs-4"><span><bean:message key="clientes.cel"/>:</span></div>
	                	</div>
                   
	                   <div class="input-group " style="width: 100%; height: 27px;">
		                    <html:text  styleClass="input" style="width:32%" property="clnTel"/>
		                    <html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="clnTel2"/>
		                    <html:text  styleClass="input" style="width:32%" property="clnTelCel"/>
	                   </div>
               		</div>
            		<div class="form-group col-sm-12" align="right">
            			<button  data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fvalidaCamposFilterCuenta(this.form);"><span class="glyphicon glyphicon-cog"></span></button>
            		</div>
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
						}
                        %>
                         <div class="table-responsive">
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                        <th>Cuenta</th>
								        <th><bean:message key="clientes.localizacion"/></th>
								        <th><bean:message key="clientes.name"/></th>
								        <th><bean:message key="clientes.dirpred"/></th>
								        <th><bean:message key="clientes.tel"/></th>
								        <th><bean:message key="clientes.meter"/></th>
								        <th><bean:message key="clientes.marca"/></th>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="lookup" type="com.tecmty.db.bean.AccountsVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                <td><bean:write name="lookup" property="accId"/></td>
															    <td><bean:write name="lookup" property="lotLocationNum"/></td>
															    <td style=" white-space: pre-line;"><bean:write name="lookup" property="clnApPat"/> <bean:write name="lookup" property="clnApMat"/> <bean:write name="lookup" property="clnName"/></td>
															    <td style=" white-space: pre-line;"><bean:write name="lookup" property="direccion"/></td>
															    <td><bean:write name="lookup" property="clnTel"/></td>
															    <td><bean:write name="lookup" property="accMeter"/></td>
															    <td style=" white-space: pre-line;"><bean:write name="lookup" property="mbrDescription"/></td>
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
			</logic:equal>
<logic:equal  name="busquedaForm" property="opciones" value="3" >
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="medidores.buscarmedidor"/></strong></h2>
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
            	<div class="col-sm-12" onkeypress="SubmitCliente(event, this.id);">
            		<div class="form-group col-sm-4">
            			<span><bean:message key="medidores.numSerie"/>:</span>
            			<html:text  styleClass="input" property="metId4e" style="width:100%"/>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="medidores.diametro"/>:</span>
            			<html:select styleClass="input" property="dmtId4e" style="width:100%">
                			<html:options collection="diametrosInsert.DMTID" property="dmtId"labelProperty="dmtDescription"/>
                		</html:select>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="medidores.marca"/>:</span>
            			 <html:select styleClass="input" property="mbrId4e" style="width:100%">
                			<html:options collection="marcasInsert.MBRID" property="mbrId" labelProperty="mbrDescription"/>
                		</html:select>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="medidores.tipo"/>:</span>
            			<html:select styleClass="input" property="mtypId4e" style="width:100%">
                			<html:options collection="tiposInsert.MTYPID" property="mtypId" labelProperty="mtypDescription"/>
                		</html:select>
            		</div>
            		<div class="form-group col-sm-4">
            			<span><bean:message key="medidores.status"/>:</span>
            			<html:select styleClass="input" property="estatus4e" style="width:100%">
                			<html:options collection="estatusMedidores" property="key" labelProperty="value"/>
                		</html:select>
            		</div>
            		<div class="form-group col-sm-12" align="right">
            			<button  data-toggle="tooltip" title="Buscar"  class="boton" name="botBuscar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fvalidaCamposFilterMedidor(this.form);"><span class="glyphicon glyphicon-cog"></span></button>
            		</div>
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
						}
                        %>
                        <div class="table-responsive">
                        
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
	                                    <th><bean:message key="medidores.serie"/></th>
									    <th><bean:message key="medidores.marca"/></th>
									    <th><bean:message key="medidores.diametro"/></th>
									    <th><bean:message key="medidores.tipo"/></th>
									    <th><bean:message key="medidores.status"/></th>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="lookup" type="com.tecmty.db.bean.MetersVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												             	
												                <td><bean:write name="lookup" property="metId"/></td>
															    <td><bean:write name="lookup" property="mbrDescription"/></td>
															    <td><bean:write name="lookup" property="dmtDescription"/></td>
															    <td><bean:write name="lookup" property="mtypDescription"/></td>
															    <td><bean:write name="lookup" property="mtsDescription"/></td>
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
       			</logic:equal>
       			
<logic:equal  name="busquedaForm" property="opciones" value="4" >
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="CatConceptos.lupa"/></strong></h2>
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
	            	<div class="col-sm-12" onkeypress="SubmitCliente(event, this.id);">
	            		<div class="form-group col-sm-4">
	            			<span><bean:message key="CatConceptos.description"/>:</span>
	            			<html:text styleClass="input" property="conDescription" style="width:100%"/>
	            		</div>
	            		<div class="form-group col-sm-12" align="right">
	            			<button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaConcepto(this.form))fvalidaCamposFilterConcepto(this.form);"><span class="glyphicon glyphicon-cog"></span></button>
	            		</div>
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
						}
                        %>
                       <div class="table-responsive">
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
	                                    <th><bean:message key="CatConceptos.conid"/></th>
									    <th><bean:message key="CatConceptos.description"/></th>
									    <th><bean:message key="CatConceptos.congid"/></th>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla"  id="lookup" type="com.tecmty.db.bean.CatConceptsDO">
												<%	toogle = !toogle;
												%><tr class="tableResults<%=toogle?0:1%>">
												                <td><bean:write name="lookup" property="conId"/></td>
															    <td><bean:write name="lookup" property="conDescription"/></td>
															    <td><bean:write name="lookup" property="congDescription"/></td>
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
					</logic:equal>
</html:form>