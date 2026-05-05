<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/lotes.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

<!--aqui empiezan los filtros-->

<!DOCTYPE html>
<logic:present name="altaact" scope="session">
	<logic:equal value="0" name="altaact" scope="session">
		<div class="col-sm-12 col-centered">
			<h2 class="text-center"><strong><bean:message key="lotes.alta"/></strong></h2>
		</div>
	</logic:equal>
	<logic:equal value="1" name="altaact" scope="session">
		<div class="col-sm-12 col-centered">
             <h2 class="text-center"><strong><bean:message key="lotes.actualizacion"/></strong></h2>
       	</div>
	</logic:equal>
</logic:present>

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
		<div class="box-body">
				<div class="form-group col-sm-12">
						<div class = "col-sm-12 col-centered">
							<h4 class="text-center"><strong><bean:message key="lotes.direccion"/></strong></h4>
						</div>
						</div>
                                                <div class="form-group col-sm-4">
            	<span><bean:message key="lotes.tipoCalle"/></span>
                <html:select style="width:100%"  styleClass="input" property="tipoCalle4e">
                    <html:options collection="lotes.TIPOCALLEALTA" property="sttId" labelProperty="sttDescription"/>
                </html:select>
	            </div>
	           <div class="form-group col-sm-4">
	            	<span><bean:message key="lotes.calle"/></span>
	                <html:text styleId="calle4e" onkeyup="return validaDiv(this.form,this);" style="width:100%;" onblur="fcambiaMayuscula(calle4e)" styleClass="input" property="calle4e" maxlength = "200"/>
	            </div>  
	            <div class="form-group col-sm-4">
	            	<span><bean:message key="lotes.tipoInt"/></span>
	               	<html:select style="width:100%;"  styleClass="input" property="tipoInt4e"><html:options collection="lotes.TIPOINTERIOR" property="citId" labelProperty="citName"/></html:select>
	            </div>
				
				
				<div class="form-group col-sm-4">
	            	<span><bean:message key="lotes.numInt"/></span>
	               	<html:text maxlength="20" style="width:100%;" styleClass="input" property="numInt4e"/>
	            </div>
	            <div class="form-group col-sm-4">
	            	<span><bean:message key="lotes.numext"/></span>
	                <html:text style="width:100%"  maxlength="5"  styleClass="input" property="numExt4e"/>
	            </div>
	            <div class="form-group col-sm-4">
	            	<span><bean:message key="lotes.entreCalles"/></span>
	                <html:text styleClass="input" style="width:100%" property="betweenStreets4e"/>
	            </div>
			
				<div class="form-group col-sm-4">
				 	<span ><bean:message key="lotes.colonia"/></span>
					<html:select style="width:100%"  styleClass="input" property="colonia4e" onchange="fGetSubSec(this.form)">
	                      <html:options collection="lotes.COLONIAALTA" property="rznId" labelProperty="rznName" />
	               	</html:select>
				</div>
				<div class="form-group col-sm-4">
                  	<span><bean:message key="lotes.ciudad"/></span>
                      <html:text style="width:100%" maxlength="80"   styleClass="input" property="ciudad4e"/>
                </div>
                <div class="form-group col-sm-2">
                  	<span><bean:message key="lotes.numCatastral"/></span>
                     <html:text style="width:100%"  maxlength="15"  styleClass="input" property="numCatastral4e"/>
                </div>
			
			
				<div class="form-group col-sm-2">
                  	<span><bean:message key="lotes.cp"/></span>
                      <html:text readonly="true" style="width:100%" maxlength="5"   styleClass="inputDis" property="codigoPostal4e"/>
                 </div>
				<% boolean toogle = false; %>
                <div class= "form-group col-sm-12">
							<div class = "col-sm-12  col-centered">
			 					<h4 class="text-center"><strong><bean:message key="lotes.locationnum"/></strong></h4>
			 				</div>
						</div>
                 <div class="form-group col-sm-4">
                	<span><bean:message key="lotes.subsistema"/></span>
                    <html:select style="width:100%"  styleClass="input" property="subsistema4e" onchange="fGetSectors(this.form);">
                        <html:options collection="lotes.SUBSISTEMAALTA" property="subId" labelProperty="subName"/>
                    </html:select>
                 </div>
                 <div class="form-group col-sm-4">
                	<span><bean:message key="lotes.sector"/></span>
                    <html:select style="width:100%"  styleClass="input" property="sector4e">
                        <html:options collection="lotes.SECTORALTA" property="secId" labelProperty="secName"/>
                    </html:select>
                 </div>
			
				<div class="form-group col-sm-4">
                                                         <div class="input-group " style="width: 100%;">
                                                            <div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="lotes.manzana"/></span></div>
                                                            <div class="col-xs-4"><span><bean:message key="lotes.lote"/></span></div>
                                                            <div class="col-xs-4"><span><bean:message key="lotes.fraccion"/></span></div>
                                                         </div>
	                   
                                                         <div class="input-group" style="width: 100%;height: 27px;">
                                                            <html:text  styleClass="input" style="width:32%" property="manzana4e" maxlength="4"/>
                                                            <html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="lote4e" maxlength="3"/>
                                                            <html:text  styleClass="input" style="width:32%" property="fraccion4e" maxlength="2"/>
                                                         </div>
                                                    </div>
				
	            <div class="form-group col-sm-2">
	            	<span><bean:message key="lotes.estatus"/></span>
	                <html:select style="width:100%"  styleClass="input" property="estatus4e"><html:options collection="lotes.ESTATUSALTA" property="key" labelProperty="value"/></html:select>
	            </div>

	            <div class="form-group col-sm-2">
		            <logic:present name="altaact" scope="session">
							<logic:equal value="0" name="altaact" scope="session">
								<span><bean:message key="lotes.orientacion"/></span>
							</logic:equal>
							<logic:equal value="1" name="altaact" scope="session">
								<span><bean:message key="lotes.orientacion"/></span>
							</logic:equal>
					</logic:present>
					<logic:present name="altaact" scope="session">
		                    <logic:equal value="0" name="altaact" scope="session">
		                            <td><html:select style="width:100%"  styleClass="input" property="orientacion4e"><html:options collection="lotes.ORIENTACION" property="key" labelProperty="value"/></html:select></td>
		                    </logic:equal>
		                    <logic:equal value="1" name="altaact" scope="session">
		                            <td><html:select style="width:100%"  styleClass="input" property="orientacion4e"><html:options collection="lotes.ORIENTACION" property="key" labelProperty="value"/></html:select></td>	
		                    </logic:equal>
		            </logic:present>
				</div>
             <div class="form-group col-sm-4">
	            	<span><bean:message key="lotes.circuito"/></span>
	                 <html:select property="lotCircuitNum" styleClass="input" style="width:100%">
          		<html:options collection="lotes.Circuit" property="circuitId" labelProperty="circuitDescription"/></html:select>
	            </div>
              <div class="form-group col-sm-4">
							<span><bean:message key="lotes.torre"/></span>
							<html:select style="width:100%"  styleClass="input" property="torre">
							         <html:options collection="lotes.TO_ID" property="toId" labelProperty="toName"/>
							 </html:select>
						</div>                 
             <div class="form-group col-sm-12" align="right"> 
             <div align="right">
             	<logic:present name="altaact" scope="session">
									<logic:equal value="0" name="altaact" scope="session">
																	
                               <button data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton"  onclick="if(fvalidaGuardar(this.form)){valCamposAltaLote(this.form); return false; }else return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                   <span class="glyphicon glyphicon-floppy-disk"></span>
                               </button>
							                                           
										<%--<button class="boton" onclick="return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonimprimir1.gif" border="0" alt="Imprimir"></button>--%>
									</logic:equal>
								</logic:present>
								<logic:present name="altaact" scope="session">
									<logic:equal value="1" name="altaact" scope="session">
										<button data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" onclick="if(fvalidaGuardar(this.form)){valCamposActLote(this.form);}else return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
																			                                                   
									</logic:equal>
								</logic:present>
								
								
									<button data-toggle="tooltip" title="Cancelar" class="boton" onclick="fBtnCancelar(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-remove"></span></button>
							</div>
             	</div>       
             </div>    
		</div>
	</div>
<!--aqui terminan los resultados-->
        <logic:present name="lotes.insercionerror" scope="request">
           <div align="center" class="error"><html:errors property="lotes.insercionerror"/><%=request.getAttribute("lotes.insercionerror")%>
           </div>
        </logic:present>
        <logic:present name="lotes.loteexistente" scope="request">
            <div align="center" class="error"> <html:errors property="lotes.loteexistente"/><%=request.getAttribute("lotes.loteexistente")%></div>
        </logic:present>
</html:form>

