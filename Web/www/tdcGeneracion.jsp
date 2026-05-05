<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<!--aqui terminan los taglibs requeridos -->
<!DOCTYPE html>

<!--aqui empieza el contenido de la pagina-->
            <html:form method="post" action="/tdcTarjetaCredito.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                <!--aqui empiezan los filtros-->
                <logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>
			
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="tdcPagAut.generacion"/></strong></h2>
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
									<span><bean:message key="tdcPagAut.subsistema"/></span>
                                    <logic:notEqual value="Generar" name="generacionFace">
                                        <html:select styleClass="input" property="subId" style="width:100%">
                                            <html:options collection="tdc.subsistema.SUBID" property="subId" labelProperty="subName"/>
                                        </html:select>
                                    </logic:notEqual>
                                    <logic:equal value="Generar" name="generacionFace">
                                    <!-- <td align="left" class="fieldDis"> -->
                                        <bean:write name="subsistema" scope="session"/>
                                    </logic:equal>
								</div>
								<div class="form-group col-sm-4">
                                    <span><bean:message key="tdcPagAut.sector"/></span>
                                    <logic:notEqual value="Generar" name="generacionFace">
                                        <html:select styleClass="input" property="secId" style="width:100%">
                                            <html:options collection="tdc.sectores.SECID" property="secId" labelProperty="secName"/>
                                        </html:select>
                                    </logic:notEqual>
                                    <logic:equal value="Generar" name="generacionFace">
                                        <bean:write name="sector" scope="session"/>
                                    </logic:equal>
								</div>
								<div class="form-group col-sm-4">
                                    <span><bean:message key="tdcPagAut.banco"/></span>
                                    <logic:notEqual value="Generar" name="generacionFace">
                                        <html:select styleClass="input" property="bankId" style="width:100%">
                                            <html:options collection="tdcGeneracion.BANKID" property="bankId" labelProperty="bankDescription"/>
                                        </html:select>
                                    </logic:notEqual>
                                    <logic:equal value="Generar" name="generacionFace">
                                        <bean:write name="banco" scope="session"/>
                                    </logic:equal>
                                </div>
                                <logic:notEqual value="Generar" name="generacionFace">
                                <div class="form-group col-sm-12" align="right">
                                   <button  data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="fBuscar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                   <span class="glyphicon glyphicon-cog"></span></button>
                                </div>
                                </logic:notEqual>
                        <!--aqui terminan los filtros-->
					</div>
				</div>
			</div>                        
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
						}%>
                                    <div class="table-responsive">            
						        <logic:equal value="Generar" name="generacionFace">
						        <div class="form-group col-sm-4">
                                    <button data-toggle="tooltip" title="Generar" name="btnGenerar" onclick="fGenerar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                        <span class ="glyphicon glyphicon-file"></span>
                                    </button>
                                </div>
                                </logic:equal>
                                    <logic:notEqual value="Resultado" name="generacionFace">
                                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
										  <thead>
                                            <tr class="headerGrid">
                                                <th><bean:message key="tdcPagAut.cuenta"/></th>
                                                <th><bean:message key="tdcPagAut.subsistema"/></th>
                                                <th width="8%"><bean:message key="tdcPagAut.sector"/></th>
                                                <th width="20%"><bean:message key="tdcPagAut.banco"/></th>
                                                <th><bean:message key="tdcPagAut.consumo"/></th>
                                                <th><bean:message key="tdcPagAut.limite"/></th>
                                                <th><bean:message key="tdcPagAut.incidenciafactura"/></th>
                                                <th><bean:message key="tdcPagAut.incidenciadomiciliar"/></th>
                                                <th width="10%"><bean:message key="tdcPagAut.importe"/></th>
                                                <th><bean:message key="tdcPagAut.fechaenvio"/></th>
                                                <th><bean:message key="tdcPagAut.fechapago"/></th>
                                            </tr>
                                          </thead>
                                            <%boolean toogle = false;%>
                                          <tbody>
                                            <logic:present name="tabla" scope="request">
                                                <logic:iterate name="tabla" id="TdcGenVO" type="com.tecmty.db.bean.TDCGenVO">
                                                    <%toogle = !toogle;%>
                                                    <tr class="tableResults<%=toogle?0:1%>">
                                                        <td><a href="tdcTarjetaCredito.do?axn=delete&cuenta=<%=TdcGenVO.getPk()%>"><bean:write name="TdcGenVO" property="cuenta"/></a></td>
                                                        <td><bean:write name="TdcGenVO" property="subName"/></td>
                                                        <td><bean:write name="TdcGenVO" property="secName"/></td>
                                                        <td><bean:write name="TdcGenVO" property="bankDescription"/></td>
                                                        <td><bean:write name="TdcGenVO" property="consumo"/></td>
                                                        <td><bean:write name="TdcGenVO" property="tope"/></td>
                                                        <td><bean:write name="TdcGenVO" property="anomalia"/></td>
                                                        <td><bean:write name="TdcGenVO" property="incidenciadomiciliar"/></td>
                                                        <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="TdcGenVO" property="importe" /></fmt:formatNumber></td>
                                                        <td><bean:write name="TdcGenVO" property="fechaEnvio" formatKey="tdcPagAut.fomatofecha"/></td>
                                                        <td><bean:write name="TdcGenVO" property="fechaLimite" formatKey="tdcPagAut.fomatofecha"/></td>
                                                    </tr>
                                                </logic:iterate>
                                            </logic:present>
                                           </tbody>
                                        </table>
                                        </logic:notEqual>
                                        <!--aqui termina el grid de resultados-->
                                        <logic:equal value="Resultado" name="generacionFace">
                                          <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
										   <thead>
                                            <tr class="headerGrid">
                                                <th>
                                                    <bean:message key="tdcPagAut.totalcuentas"/>
                                                </th>
                                                <th>
                                                    <bean:message key="tdcPagAut.totalimporte"/>
                                                </th>
                                                <th>
                                                    <bean:message key="tdcPagAut.fechageneracion"/>
                                                </th>
                                                <th>
                                                    <bean:message key="tdcPagAut.nombrearchivo"/>
                                                </th>
                                            </tr>
                                           </thead>
                                           <%boolean toogle = false;%>
                                           <tbody>
                                            <!-- <tr align="center" class="tableResults0"> -->
                                            <tr class="tableResults<%=toogle?0:1%>">
                                                <td>
                                                    <logic:present name="totalcuentas" scope="request">
                                                        <bean:write name="totalcuentas" scope="request"/>
                                                    </logic:present>
                                                </td>
                                                <td>
                                                    <logic:present name="totalimporte" scope="request">
                                                        <bean:write name="totalimporte" scope="request"/>
                                                    </logic:present>
                                                </td>
                                                <td>
                                                    <logic:present name="fechageneracion" scope="request">
                                                        <bean:write name="fechageneracion" scope="request"/>
                                                    </logic:present>
                                                </td>
                                                <td>
                                                    <logic:present name="nombrearchivo" scope="request">
                                                        <bean:write name="nombrearchivo" scope="request"/>
                                                    </logic:present>
                                                </td>
                                            </tr>
                                          </tbody>
                                        </table>
                                        </logic:equal>
                                        </div>
						</div>
					</div>
				</div>
			</div>

            <!--aqui terminan los resultados :D-->
            </html:form>