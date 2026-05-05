<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<html:form method="post" action="/clnLookUp.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="actionRet"/>
<html:hidden property="axnRet"/>
<html:hidden property="fieldRet"/>

<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="clientes.buscarcliente"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
	<div class="box-header with-border" >
		<h3 class="box-title"></h3>
		<div class="box-tools pull-right">
		<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
			</div>
		</div>
		<div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);">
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
	         <div class="form-group col-sm-12">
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
                 </div>
         	
	         <div class="form-group col-sm-12" align="right">
	          	<button  data-toggle="tooltip" title="Buscar"  name="botBuscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fvalidaCamposFilter(this.form); return false;"><span class="glyphicon glyphicon-cog"></span></button>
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
                        	<button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="addNewField(this.form,this.form.fieldRet.value,fcliente());this.form.action=actionRet.value; this.form.axn.value=this.form.axnRet.value; this.form.submit();" data-toggle="tooltip" title="Aceptar"><span class="	fa fa-check-square-o"></span></button>
                        </div>
                        
                        <div class="form-group col-md-12">
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable5">
								<thead>
									<tr>
                                            <th><input type="checkbox" name="ksk" style="visibility:hidden"></th>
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
																<td><html:radio value='<%=String.valueOf(lookup.getPk())%>' property="cbId" onclick="fllave(this);"/></td>
															    <td><bean:write name="lookup" property="clnId"/></td>
															    <td> <bean:write name="lookup" property="clnName"/> <bean:write name="lookup" property="clnApPat"/> <bean:write name="lookup" property="clnApMat"/></td>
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
					<!--  </div>-->
					<!--aqui termina el grid de resultados-->
										
                 </div>
                 </div>
                 </div>
				</div>			
<!--aqui terminan los resultados-->
</html:form>