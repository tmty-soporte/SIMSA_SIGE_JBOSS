<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/inspectionsMetersMicro.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            
            <script type="text/javascript">
			function fAlerta(alerta){
				ALERTAGENERAL(alerta);
			}
			</script>
			<!DOCTYPE html>
				<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">ALERTAGENERAL("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>
			
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="inspecciones.titlemeters"/></strong></h2>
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
				            	<div class="form-group col-xs-12">
						            <button data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnSubmit(this.form,'mostrar');"
	                                  onmouseover="fActivo(this.firstChild);"
	                                  onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-cog"></span></button>
			                        
					            </div>
					            <div class="form-group col-xs-12">
						            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
											<thead>
											<tr>
						                      <th>
						                        <input type="checkbox" name="cbAll"
						                               onclick="fCheckAll(this.form.elements,this.checked)"/>
						                      </th>
						                      <th nowrap>
						                        <bean:message key="inspecciones.localizacion"/>
						                      </th>
						                      <th>
						                        <bean:message key="inspecciones.titular"/>
						                      </th>
						                      <th>
						                        <bean:message key="inspecciones.direccion"/>
						                      </th>
						                        <th>
						                        <bean:message key="inspecciones.cuenta"/>
						                      </th>
						                      <th>
						                        <bean:message key="inspecciones.medidorCuenta"/>
						                      </th>
						                      <th>
						                        <bean:message key="inspecciones.marcaCuenta2"/>
						                      </th>
						                      <th>
						                        <bean:message key="inspecciones.medidorInspeccion"/>
						                      </th>
						                      <th>
						                        <bean:message key="inspecciones.marcaInspeccion2"/>
						                      </th>
						                    </tr>
						                    </thead>
						                    <%	boolean toogle = false;%>
						                    <tbody>
											<logic:present name="tabla" scope="request">
						                      <logic:iterate name="tabla" id="inspecciones"
						                                     type="com.tecmty.db.bean.InspectionsMetersMicroVO">
						                        <%	toogle = !toogle;%>
						                        <tr class="tableResults<%=toogle?0:1%>">
						                          <td>
						                            <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
						                            <bean:write name="inspecciones" property="pk"/></html:multibox>
						                          </td>
						                          <td nowrap><logic:notEqual value="0" name="inspecciones" property="accId">
						                            <bean:write name="inspecciones"
						                                        property="localization"/></logic:notEqual>
						                          </td>
						                          <td>
						                            <bean:write name="inspecciones"
						                                        property="titular"/>
						                          </td>
						                          <td>
						                            <bean:write name="inspecciones"
						                                        property="adress"/>
						
						                          </td>
						                          <td>
						                          <bean:write name="inspecciones"
						                                        property="accId"/>
						                          </td>
						                          <td>
						                          <bean:write name="inspecciones"
						                                        property="accMeter"/>
						                          </td>
						
						                          <td>
						                          <bean:write name="inspecciones"
						                                        property="mbrDescriptionAccount"/>
						                          </td>
						
						                          <td>
						                          <bean:write name="inspecciones"
						                                        property="meter"/>
						                          </td>
						
						                          <td>
						                          <bean:write name="inspecciones"
						                                        property="mbrDescriptionInspection"/>
						                          </td>
						
						                        </tr>
						                      </logic:iterate>
						                    </logic:present>
						                    </tbody>
									</table>
								</div>
								<div class="form-group col-xs-12" align="right">
									<button data-toggle="tooltip" title="Aceptar"  class="boton" onclick="return fBtnVerificados(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
			                        <span class="glyphicon glyphicon-ok"></span></button>
								</div>
									<logic:present name="altaOTI.insId">
							        <script type="text/javascript">
							        ALERTAGENERAL('Su número de Inspección es: <bean:write name="altaOTI.insId"/>');
							        </script>
							        </logic:present>
							        <logic:present name="validaStatus">
							        <script type="text/javascript">
							        ALERTAGENERAL('***ALERTA***<br> La Cuenta <bean:write name="validaStatus"/> tiene alguna OTI sin terminar<br> Favor de ingresarle un resultado para crear una nueva');
							        </script>
							        </logic:present>
							</div>
							
						</div>
					</div>
			</div>

 </html:form><!--aqui terminan los resultados-->
         
        