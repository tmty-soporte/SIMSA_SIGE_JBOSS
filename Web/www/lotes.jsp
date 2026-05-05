<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<!-- table width="100%" style="height:100%">
	<tr>
		<td align="center"-->
		<!-- section class="container"-->
			<html:form method="post" action="/lotes.do">
			<html:hidden property="axn"/>
			<html:hidden property="j2p"/>
			<html:hidden property="pgs"/>
			<script type="text/javascript">
				function fAlerta(alerta){
					ALERTAGENERAL(alerta);
				}
			</script>
			<!DOCTYPE html>
			<!--aqui empiezan los filtros-->
			
			<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>

			<div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="lotes.title"/></strong></h2>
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
					<div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
						<div class="form-group col-sm-4">
                          	<span><bean:message key="lotes.cliente"/></span>	
                                 <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            			<div class="input-group" style="width:100%; ">        
                            				<html:text  maxlength="19" styleClass="input" style="width:90%; " property="clnId"/>                
          										<button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; " onclick="fBtnEncuentraCliente(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
          										<span class="glyphicon glyphicon-search"></span></button>
     									</div>
     								</div>
                          </div>
                          <div class="form-group col-sm-4">
                          	<span><bean:message key="lotes.cuenta"/></span>
                           	<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            	 <div class="input-group" style="width:100%; ">        
                             			<html:text  maxlength="19" style="width:90%; " styleClass="input" property="accId"/>                
           								<button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; " onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                          					<span class="glyphicon glyphicon-search"></span>
                              			 </button>   
               					</div>
      						</div>
		                  </div>
						<div class= "form-group col-sm-12">
							<div class = "col-sm-12  col-centered">
			 					<h4 class="text-center"><strong><bean:message key="lotes.locationnum"/></strong></h4>
			 				</div>
						</div>
			 			<div class="form-group col-sm-4">
			 				<span><bean:message key="lotes.subsistema" /></span>
								<html:select style="width:100%" styleClass="input" property="subsistema">
			          				<html:options collection="lotes.SUBSISTEMA" property="subId" labelProperty="subName" />
			   					</html:select>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.sector" /></span>
								<html:select style="width:100%" styleClass="input" property="sector">
			         				<html:options collection="lotes.SECTOR" property="secId" labelProperty="secName" />
			  					</html:select>
					   	</div>
						
                                                   <div class="form-group col-sm-4">
                                                         <div class="input-group " style="width: 100%;">
                                                            <div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="lotes.manzana"/></span></div>
                                                            <div class="col-xs-4"><span><bean:message key="lotes.lote"/></span></div>
                                                            <div class="col-xs-4"><span><bean:message key="lotes.fraccion"/></span></div>
                                                         </div>
	                   
                                                         <div class="input-group" style="width: 100%;height: 27px;">
                                                            <html:text  styleClass="input" style="width:32%" property="manzana" maxlength="4"/>
                                                            <html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="lote" maxlength="3"/>
                                                            <html:text  styleClass="input" style="width:32%" property="fraccion" maxlength="2"/>
                                                         </div>
                                                    </div>
                                                
							<div class="form-group col-sm-12">
						<div class = "col-sm-12 col-centered">
							<h4 class="text-center"><strong><bean:message key="lotes.direccion"/></strong></h4>
						</div>
						</div>
						
                                                <div class="form-group col-sm-4">
							<span><bean:message key="lotes.calle"/></span>
						<html:text style="width:100%"   styleClass="input" property="calle"/>
						</div>
                                                <div class="form-group col-sm-4">
							<span><bean:message key="lotes.numCatastral2"/></span>
						<html:text style="width:100%" maxlength="15"   styleClass="input" property="numCatastral"/>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.cp3"/></span>
						<html:text style="width:100%" maxlength="5"   styleClass="input" property="codigoPostal"/>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.colonia"/></span>
							<html:select style="width:100%"  styleClass="input colonia" property="colonia">
							         <html:options collection="lotes.TIPOCOLONIA" property="rznId" labelProperty="rznName"/>
							 </html:select>
						</div>
                                                <div class="form-group col-sm-4">
							<span><bean:message key="lotes.torre"/></span>
							<html:select style="width:100%"  styleClass="input tower" property="tower">
							         <html:options collection="lotes.TOWER" property="towerId" labelProperty="towerName"/>
							 </html:select>
						</div>
						
						<div class="form-group col-sm-12" align="right">
	                   		<button data-toggle="tooltip" title="Buscar"  name="botBuscar" style="margin-top: 20px;"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalida(this.form)) fBtnSubmit(this.form,'find'); else return false;">
	                              <span class="glyphicon glyphicon-cog"></span>
	                        </button>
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
                        <div class="form-group col-sm-4">
                        			<button data-toggle="tooltip" title="Aceptar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAlta(this.form);return false;"><span class="glyphicon glyphicon-plus"></span></button>
                        			<button data-toggle="tooltip" title="Editar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEdita(this.form);return false;"><span class="glyphicon glyphicon-edit"></span></button>
                        </div>
                        
                        
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                             <th>
                                             <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/>
                                             </th>
							                 <th>
							                 <bean:message key="lotes.locationnum"/>
							                 </th>
                                                                         <!--<th>
                                                                            <bean:message key="lotes.circuitoHidraulico"/>
                                                                        </th>-->
							                 <th>
							                     <bean:message key="lotes.direccion"/>
							                 </th>
							                 <th>
							                     <bean:message key="lotes.colonia"/>
							                 </th>
							                 <th>
							                     <bean:message key="lotes.cp2"/>
							                 </th>
							                 <th>
							                     <bean:message key="lotes.numCatastral"/>
							                 </th>
							                 <th>
							                     <bean:message key="lotes.titular"/>
							                 </th>
							                 <th>
							                     <bean:message key="lotes.cuenta"/>
							                 </th>
							                 <th>
							                     <bean:message key="lotes.estatus"/>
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
												                     <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
												                         <bean:write name="lotes" property="pk"/>
												                     </html:multibox>
												                 </td>
												
												                 <td nowrap>
												                     <bean:write name="lotes" property="subId"/>-<bean:write name="lotes" property="secId"/>-<bean:write name="lotes" property="lotBlock"/>-<bean:write name="lotes" property="lotLot"/>-<bean:write name="lotes" property="lotFraction"/>
												                 </td>
												<!--<td><bean:write name="lotes" property="lotCircuitNum"/></td>-->
												                 <td style=" white-space: unset;">
												                     <bean:write name="lotes" property="sttDescription"/> <bean:write name="lotes" property="lotStreet"/> <bean:write name="lotes" property="lotStreetNum"/> <bean:write name="lotes" property="citName"/> <bean:write name="lotes" property="lotIntNum"/> <bean:write name="lotes" property="lotOrient"/>
												                 </td>
												                 
												<td><bean:write name="lotes" property="rznName"/></td>
												<td><bean:write name="lotes" property="lotZipCode"/></td>
												<td><bean:write name="lotes" property="lotCatNum"/></td>
												<td style=" white-space: unset;"><bean:write name="lotes" property="usuario"/></td>
												<td><bean:write name="lotes" property="accId"/></td>
												<td><bean:write name="lotes" property="lotStatus"/></td>
												
												             </tr>
												</logic:iterate>
												</logic:present>
										</tbody>
							</table>
					<!--  </div>-->
					<!--aqui termina el grid de resultados-->
					   
					                                 
					
			</div>		
                 </div>
                 </div>
                 </div>
				</div>					
					<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->


</html:form>
<!-- /td></tr></table-->
<!-- /section-->