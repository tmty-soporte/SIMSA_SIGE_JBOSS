<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/domiciliacion.do">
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
				<h2 class="text-center"><strong><bean:message key="domiciliacion.reactivar"/></strong></h2>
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
			 				<span><bean:message key="domiciliacion.subsistema"/>:</span>
                                                        <logic:notEqual value="Generar" name="generacionFace">
                                                            <html:select style="width:100%" styleClass="input" property="subId">
                                                                <html:options collection="domiciliacion.subsistema.SUBID" property="subId" labelProperty="subName"/>
                                                            </html:select>
                                                        </logic:notEqual>
                                                           
                                                        <logic:equal value="Generar" name="generacionFace">                                                     
                                                            <bean:write name="subsistema" scope="session"/>
                                                        </logic:equal>
						</div>
						<div class="form-group col-sm-4">
                                                        <span><bean:message key="domiciliacion.sector"/>:</span>
                                                        <logic:notEqual value="Generar" name="generacionFace">
                                                            <html:select style="width:100%" styleClass="input" property="secId">
                                                                <html:options collection="domiciliacion.sectores.SECID" property="secId" labelProperty="secName"/>
                                                            </html:select>
                                                        </logic:notEqual>
                                                           
                                                        <logic:equal value="Generar" name="generacionFace">                                                     
                                                            <bean:write name="sector" scope="session"/>
                                                        </logic:equal>
						</div>
                                                <div class="form-group col-sm-4">
                                                        <span><bean:message key="domiciliacion.banco"/>:</span>
                                                        <logic:notEqual value="Generar" name="generacionFace">
                                                            <html:select style="width:100%" styleClass="input" property="bankId" onchange="fDoGet('getSelect.do?axn=getReceptorD&trg=bankIdr&bankId='+this.value);">
                                                                 <html:options collection="bancosGenera.BANKID" property="bankId" labelProperty="bankDescription"/>
                                                            </html:select>
                                                        </logic:notEqual>
                                                           
                                                        <logic:equal value="Generar" name="generacionFace">                                                     
                                                            <bean:write name="banco" scope="session"/>
                                                        </logic:equal>
                                                </div>	
                                                <div class="form-group col-sm-4">
                                                        <span>Receptor:</span>
                                                        <logic:notEqual value="Generar" name="generacionFace">
                                                            <html:select style="width:100%" styleClass="input" property="bankIdr">
                                                                 <html:options collection="receptor" property="bankIdr" labelProperty="bankDescription"/>
                                                            </html:select>
                                                        </logic:notEqual>
                                                           
                                                        <logic:equal value="Generar" name="generacionFace">                                                     
                                                            <bean:write name="bancoR" scope="session"/>
                                                        </logic:equal>
                                                </div>
                                             <logic:notEqual value="Generar" name="generacionFace">   
						<div class="form-group col-sm-12" align="right">
                                                    <button data-toggle="tooltip" title="Buscar"  name="botBuscar" style="margin-top: 20px;"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscar(this.form); return false;">
                                                        <span class="glyphicon glyphicon-cog"></span>
                                                    </button>
                                                </div>
                                            </logic:notEqual>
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
                        			<!--<button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form);return false;">
							<span class="glyphicon glyphicon-plus"></span></button>-->
							<button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnReactivaCuentas(this.form);return false;">
							<span class="glyphicon glyphicon-trash"></span></button>
							<!--<button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
							<span class="glyphicon glyphicon-edit"></span></button>-->
                                                </div>
                        
                        <logic:notEqual value="Resultado" name="generacionFace">
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                                                    <th>
                                                                      <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/>
                                                                    </th>
                                                                    <th><bean:message key="domiciliacion.cuenta"/></th>
                                                                    <th><bean:message key="domiciliacion.nombreCliente"/></th>
                                                                    <th><bean:message key="domiciliacion.subsistema"/></th>
                                                                    <th width="8%"><bean:message key="domiciliacion.sector"/></th>
                                                                    <th width="10%"><bean:message key="domiciliacion.importe"/></th>
                                                                    <th><bean:message key="domiciliacion.fechaenvio"/></th>
                                                                    <th><bean:message key="domiciliacion.fechapago"/></th>         									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="DomReaVO" type="com.tecmty.db.bean.DomiciliacionReactivarVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                 <td>
												                     <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
												                         <bean:write name="" property="pk"/>
												                     </html:multibox>
												                 </td>
                                                                                                                <td align="center"><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="DomReaVO" property="pk"/></html:multibox></td>
                                                                                                                <td align="center"><bean:write name="DomReaVO" property="accId"/></td>
                                                                                                                <td align="center"><bean:write name="DomReaVO" property="nombreCliente"/></td>
                                                                                                                <td align="center"><bean:write name="DomReaVO" property="subName"/></td>
                                                                                                                <td align="center"><bean:write name="DomReaVO" property="secName"/></td>
                                                                                                                <td align="center"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="DomReaVO" property="totalAmount"/></fmt:formatNumber></td>
                                                                                                                <td align="center"><bean:write name="DomReaVO" property="sentToBankDate" formatKey="domiciliacion.fomatofecha"/></td>
                                                                                                                <td align="center"><bean:write name="DomReaVO" property="paymentDueDate" formatKey="domiciliacion.fomatofecha"/></td>												               
												             </tr>
												</logic:iterate>
												</logic:present>
										</tbody>
                                                                               

							</table>
                                        </logic:notEqual>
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

<logic:notEqual value="Generar" name="generacionFace">

    <script>
    
    document.getElementsByName('bankId')[0].value = 0;
    
    </script>
                                   
</logic:notEqual>