<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/accLookUp.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="actionRet"/>
<html:hidden property="axnRet"/>
<html:hidden property="fieldRet"/>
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

			<!--aqui empiezan los filtros-->
					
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
                                                    <div class="form-group col-sm-12">
                                                        <div class="form-group col-sm-2">
                                                             <span><bean:message key="clientes.rfc"/>:</span>	
                                                             <html:text styleClass="input" property="clnRFC" style="width:100%" onblur="fcambiaMayuscula(clnRFC)"/>
                                                        </div>
                                                        <div class="form-group col-sm-2">
                                                             <span><bean:message key="clientes.curp"/>:</span>
                                                             <html:text styleClass="input" style="width:100%" property="clnCURP" onblur="fcambiaMayuscula(clnCURP)"/>
                                                        </div>
                                                    </div>
                                                   
						 <div class="form-group col-sm-12">
		         <div class="form-group col-sm-4">
		          	<span><bean:message key="clientes.name"/>:</span>
		          	<html:text  property="clnName" styleClass="input" style="width:100%"/>
		         </div>
		          <div class="form-group col-sm-4">
		          	<span><bean:message key="clientes.app"/>:</span>
		          	<html:text styleClass="input" property="clnApPat" style="width:100%" />
		         </div>
		          <div class="form-group col-sm-4">
		          	<span><bean:message key="clientes.apm"/>:</span>
		          	<html:text styleClass="input" property="clnApMat" style="width:100%" />
		         </div>
                        </div>	
							
								
								<div class="form-group col-sm-4">
					 				
								</div>
								
								<div class= "form-group col-sm-12">
									<div class = "col-sm-12  col-centered">
					 					<h4 class="text-center"><strong><bean:message key="clientes.localizacion"/></strong></h4>
					 				</div>
								</div>
						<div class= "form-group col-sm-12">
					 				<div class="form-group col-sm-4">
						 				<span><bean:message key="clientes.subsistema"/></span>
							 				<html:select style="width:100%" styleClass="input" property="subsistemalupacuenta">
							            	<html:options collection="subsistemaHA" property="subName" labelProperty="subName"/></html:select>
						            </div>
						            <div class="form-group col-sm-4">
							            <span><bean:message key="clientes.sector"/></span>
							            	<html:select style="width:100%" styleClass="input" property="sectorlupacuenta">
								            <html:options collection="sectoresHA" property="secName"
								                  labelProperty="secName"/></html:select>
								    </div>
								    <div class="form-group col-sm-4">
								    	<div class="input-group date" style="width: 100%;">
								            <div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="clientes.manzana"/></span></div>
								            <div class="col-xs-4"><span><bean:message key="clientes.lote"/></span></div>
								            <div class="col-xs-4"><span><bean:message key="clientes.fraccion"/></span></div>
							        	</div>
							            
							            <div class="input-group date" style="width: 100%;height: 27px;">
							            	<html:text  styleClass="input" style="width:32%" property="manzanalupacuenta" maxlength="4"/>
							            	<html:text  styleClass="input" style="margin-left: 4px;width: 32%;margin-right: 4px;" property="lotelupacuenta" maxlength="3"/>
							            	<html:text  styleClass="input" style="width:32%" property="fraccionlupacuenta" maxlength="2"/>
							            </div>
							        </div>
							     </div>  
                                                             <div class= "form-group col-sm-12">
					 				<div class="form-group col-sm-4">
						 				<span><bean:message key="clientes.meter"/></span>
						 					<html:text  style="width:100%" styleClass="input" property="lotMeter"/>
					 				</div>
								
								<div class="form-group col-sm-4">
					 				<span><bean:message key="clientes.dirfisc"/></span>
					 				<html:text  property="clnDirFis" styleClass="input" style="width:100%"/>
								</div>
										<div class="form-group col-sm-4">
					 				<span><bean:message key="clientes.calle"/></span> 
					 				<html:text styleClass="input" property="lotStreet" style="width:100%"/>
								</div>
							</div>
                                                        <div class= "form-group col-sm-12">
								<div class="form-group col-sm-4">
					 				<span><bean:message key="clientes.numero"/></span> 
					 				<html:text styleClass="input" style="width:100%" property="lotStreetNum"/>
								</div>							
								<div class="form-group col-sm-4">
					 				<span><bean:message key="clientes.zipcode"/></span>
					 				<html:text styleClass="input" property="lotZipCode" style="width:100%"/>
								</div>
																
								<div class="form-group col-sm-4">
					 				<span><bean:message key="clientes.mail"/></span>
					 				<html:text styleClass="input" property="clnEMail" style="width:100%"/>
								</div>
							</div>
                                                        <div class= "form-group col-sm-12">
								<div class="form-group col-sm-4">
                                                                     <span><bean:message key="cancelarcuenta.motivo"/>:</span>
					 				<logic:present name="motivos.CancelacionF" scope="session">
                                                                            <html:select property="rcanId" styleClass="input" style="width:99%">
                                                                            <html:options collection="motivos.CancelacionF" property="rcanId" labelProperty="rcanName"/>
                                                                            </html:select>       
                                                                         </logic:present> 
								</div>
																
								<div class="form-group col-sm-4">
								<div class="input-group date" style="width: 100%;">
					 				<div class="col-xs-4"><span><bean:message key="clientes.tel"/></span></div>
					 				<div class="col-xs-4"><span><bean:message key="clientes.tel"/>2</span></div>
					 				<div class="col-xs-4"><span><bean:message key="clientes.cel"/></span></div>
					 				</div>
					 				
					 				<div class="input-group date" style="width: 100%;">
					 				<html:text style="width:32%" styleClass="input" property="clnTel"/>
					 				<html:text style="margin-left: 4px;width: 32%;margin-right: 4px;" styleClass="input" property="clnTel2"/>
					 				<html:text style="width:32%" styleClass="input" property="clnTelCel"/>
					 				</div>
								</div>
																
								
																
								<div class="form-group col-sm-4">
					 				
								</div>
								</div>
								<div class="form-group col-sm-12" align="right">
									<button data-toggle="tooltip" title="Buscar"  name="botBuscar" class="boton" onclick="fvalidaCamposFilter(this.form);"><span class="glyphicon glyphicon-cog"></span></button>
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
							<div class ="col-md-12">
								<button data-toggle="tooltip" title="Aceptar" name="LpAceptar" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="addNewField(this.form,this.form.fieldRet.value,fcuenta()); this.form.action=actionRet.value; this.form.axn.value=this.form.axnRet.value; this.form.submit();">
								<span class="fa fa-check-square-o"></span></button>
							</div>
							<div class="col-md-12" id="myFrame">
							<table border="0"  class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable5">
								<thead>
									<tr role="row" id="encabezado">
										<th class="sorting"><input type="checkbox" style="visibility:hidden"></th>
								        <th class="sorting" >Cuenta</th>
								        <th class="sorting"><bean:message key="clientes.localizacion"/></th>
								        <th class="sorting"><bean:message key="clientes.name"/></th>
								        <th class="sorting"><bean:message key="clientes.dirpred"/></th>
								        <th class="sorting"><bean:message key="clientes.tel"/></th>
								        <th class="sorting"><bean:message key="clientes.meter"/></th>
								        <th class="sorting"><bean:message key="clientes.marca"/></th>
								    </tr>
								</thead>
								<%	boolean toogle = false; %>
									<tbody>
								        <logic:present name="tabla" scope="request"><logic:iterate name="tabla" id="lookup" type="com.tecmty.db.bean.AccountsVO">
											<%toogle = !toogle;%>
											<tr class="tableResults<%=toogle?0:1%>">
											    <td ><html:radio value='<%=String.valueOf(lookup.getPk())%>' property="cbId" onclick="fllave(this);"/></td>
											    <td  ><bean:write name="lookup" property="accId"/></td>
											    <td  ><bean:write name="lookup" property="lotLocationNum"/></td>
											    <td  style=" white-space: pre-line;"><bean:write name="lookup" property="clnName"/> <bean:write name="lookup" property="clnApPat"/> <bean:write name="lookup" property="clnApMat"/> </td>
											    <td  style=" white-space: pre-line;"><bean:write name="lookup" property="direccion"/></td>
											    <td  ><bean:write name="lookup" property="clnTel"/></td>
											    <td ><bean:write name="lookup" property="accMeter"/></td>
											    <td  style=" white-space: pre-line;"><bean:write name="lookup" property="mbrDescription"/></td>
											</tr>
										</logic:iterate></logic:present>
									</tbody>
							</table>
                                                        </div>
							</div>
							</div>
						</div>
					</div>
			</div>
			
			
				
	</html:form>