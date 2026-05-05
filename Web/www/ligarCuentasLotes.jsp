<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/ligarCuentasLotes.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="folId"/>
<html:hidden property="accept"/>
<html:hidden property="lotId"/>
<html:hidden property="retLigarCuentasLdo"/>
<html:hidden property="retLigarCuentasLaxn"/>
<!DOCTYPE html>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="ligarcuentas.title"/></strong></h2>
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
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="ligarcuentas.nosolicitud"/>:</span>
					<logic:present name="retorno" scope="request">
	                  <script type="text/javascript">fCambio(document.forms[0]);</script>
	                </logic:present>
		        	<logic:present name="ligarcuentas.deshabilitaReqId" scope="request">
		                <html:text styleClass="input" disabled="true" property="reqId" style="width:100%; "/>
					</logic:present>
					<logic:notPresent name="ligarcuentas.deshabilitaReqId" scope="request">
		                <html:text styleClass="input" property="reqId" style="width:100%; "/>
					</logic:notPresent>
				</div>
				<div class="form-group col-sm-4 col-sm-offset-4" align="right">
					<button data-toggle="tooltip" title="Buscar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnValBuscarRequest(this.form);">
	                    <span class="glyphicon glyphicon-cog"></span>
	                </button>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<logic:present name="locationView" scope="request">
    				<%="<div id='locationTabla'>"%>
				</logic:present>
				<logic:notPresent name="locationView" scope="request">
   					<%="<div id=locationTabla style=display:none>"%>
				</logic:notPresent>
    			
        			<logic:present name="locationError" scope="request">
				       <div align="center" class="error">  <html:errors property="cuentaslotes.asignada"/></div>
				    </logic:present>
				
				
					<div class="form-group col-sm-12">
						<span><bean:message key="ligarcuentas.titleasignar"/></span>
					</div>
			
					<div class="form-group col-sm-4 ">
					<span><bean:message key="ligarcuentas.nolocalizacion"/>:</span>
                        <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                             <div class="input-group" style="width:100%; ">
							<html:text disabled="true" styleClass="input" property="locationNum" onkeypress="if(obtenTecla(event)=='13'){this.form.axn.value='find'; fvalidaCampos(this.form);}" style="width:90%; "/>
							<logic:notPresent name="locationError">
	              			<logic:present name="locationSave">
	                 			<button data-toggle="tooltip" title="Insertar" style="width:10%; "  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnInsert(this.form); return false;">
			                        <span class="fa  fa-check-square-o"></span>
			                    </button>
				              </logic:present>
				            </logic:notPresent>
			                <button  data-toggle="tooltip" title="Encontrar" style="width:10%; " class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEncuentraLocations(this.form);">
			                    	<span class="glyphicon glyphicon-search"></span>
			                </button>
						</div>
					</div>
				</div>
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
                       <div class="form-group col-sm-4">
                        			<button data-toggle="tooltip" title="Posible Inspección"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="fBtnInspection(this.form); return false;">
				                            <span class="glyphicon glyphicon-eye-open"></span>
			                        </button>
			                        <button data-toggle="tooltip" title="Con Problemas"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnProblems(this.form); return false;">
			                            <span class="fa fa-warning"></span>
			                        </button> <%-- CONTRATO CARGADO CUENTA  --%>
			                        <button data-toggle="tooltip" title="Asignar Localización"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnViewLocation(this.form);return false;">
			                            <span class="glyphicon glyphicon-map-marker"></span>
			                        </button>
                        </div>
                        
                        
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
										        <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
							        <th><bean:message key="ligarcuentas.solicitud"/></th>
									<th><bean:message key="ligarcuentas.folio"/></th>
							        <th><bean:message key="ligarcuentas.direccion"/></th>
							        <th><bean:message key="ligarcuentas.sector"/></th>
							        <th><bean:message key="ligarcuentas.subsistema"/></th>
							        <th><bean:message key="ligarcuentas.status"/></th>
							    </tr>
							    </thead>
							<%	boolean toogle = false;
							%>
							<tbody>
							<logic:present name="tabla" scope="request">
							<logic:iterate name="tabla" id="solicitud" type="com.tecmty.db.bean.RequestVO">
							<%	toogle = !toogle;
							%>  <tr class="tableResults<%=toogle?0:1%>">
							        <td align="center">
							        <%--<logic:equal value="CONTRATO PAGADO" property="reqStatus" name="gencont">--%>
							        <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkAnonimos(this.nextSibling.nextSibling,this.checked,this.form)">
							            <bean:write name="solicitud" property="pk"/>
							        </html:multibox>
									<input type="hidden" name="hd<%=String.valueOf(solicitud.getReqId())%>" value="<%=String.valueOf(solicitud.getFolId())%>"> 
							        <%--</logic:equal>--%>
							        </td>
							        <td><bean:write name="solicitud" property="reqId"/></td>
									<td><bean:write name="solicitud" property="folId"/></td>
							        <td style=" white-space: unset;">
										<bean:write name="solicitud" property="sttDescription"/>
							            <bean:write name="solicitud" property="reqStreet"/>
							            <bean:write name="solicitud" property="reqOrient"/>
										<bean:write name="solicitud" property="reqStreetNum"/>
										<bean:write name="solicitud" property="citName"/>
										<bean:write name="solicitud" property="reqIntNum"/>
							            <bean:write name="solicitud" property="rznName"/>
										<bean:write name="solicitud" property="reqZipCode"/>
										<bean:write name="solicitud" property="reqCity"/>
							            
										
							        </td>
							        <td><bean:write name="solicitud" property="secId"/></td>
							        <td><bean:write name="solicitud" property="subId"/></td>
							        <td><bean:write name="solicitud" property="reqStatus"/></td>
							    </tr>
							</logic:iterate></logic:present>
							</tbody>
							</table>
                                                        </div>
						</div>
					</div>
				</div>
			</div>
										
<!--aqui terminan los resultados-->
</html:form>