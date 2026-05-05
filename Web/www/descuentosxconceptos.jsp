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
			<html:form method="post" action="/descuentosxconceptos.do">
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
				<h2 class="text-center"><strong><bean:message key="descuentosxConceptos.title"/></strong></h2>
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
			 				<span><bean:message key="descuentosxConceptos.descuento"/>:</span>
							
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="descuentosxConceptos.concepto"/>:</span>
								<html:select style="width:100%" styleClass="input" property="conId">
			         				<html:options collection="conId.INS" property="conId" labelProperty="conDescription"/>
			  					</html:select>
					   	</div>

						
						<div class="form-group col-sm-12" align="right">
	                   		<button data-toggle="tooltip" title="Buscar"  name="botBuscar" style="margin-top: 20px;"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find');">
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
                        			<button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form);return false;">
							<span class="glyphicon glyphicon-plus"></span></button>
							<button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form)">
							<span class="glyphicon glyphicon-trash"></span></button>
							<!--<button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
							<span class="glyphicon glyphicon-edit"></span></button>-->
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
                                                                    <th><bean:message key="descuentosxConceptos.descuento"/></th>
                                                                    <th><bean:message key="descuentosxConceptos.concepto"/></th>

									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="descuentosxconceptos" type="com.tecmty.db.bean.DescuentosxConceptosVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                 <td>
												                     <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
												                         <bean:write name="descuentosxconceptos" property="pk"/>
												                     </html:multibox>
												                 </td>
                                                                                                                <td><bean:write name="descuentosxconceptos" property="discDescription"/></td>
                                                                                                                <td><bean:write name="descuentosxconceptos" property="conDescription"/></td>

												               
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