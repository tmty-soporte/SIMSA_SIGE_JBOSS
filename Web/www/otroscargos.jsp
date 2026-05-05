<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/otroscargos.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="preBand"/>
<html:hidden property="canBand"/>
<html:hidden property="plaBand"/>
<html:hidden property="desBand"/>
<html:hidden property="focusHabilita"/>
<html:hidden property="camposHabilita"/>
<html:hidden property="tipoOpcion"/>
<html:hidden property="tipoOpcionIva"/>
<html:hidden property="actionRetOtrosCargos"/>
<html:hidden property="axnRetOtrosCargos"/>
<html:hidden property="validStatus"/>
<html:hidden property="valPrecioAbajo"/>
<html:hidden property="radioOpcion"/>
<logic:notPresent name="contratosFolio" scope="request">
<html:hidden property="folId"/>
</logic:notPresent>
<!--aqui empiezan los filtros-->

<div>

<logic:present name="otroscargos.conceptoexistente" scope="request">
        <script type="text/javascript">
        ALERTAGENERAL('El concepto <bean:write name="otroscargos.conceptoexistente"/> ya ha sido agregado, no se puede volver a agregar');
        </script>
</logic:present>

<logic:notPresent name="busquedaAccount" scope="request">
           <jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.ServiciosVO" scope="request"/>
            </logic:notPresent>

<logic:notPresent name="busquedaConcepto" scope="request">
           <jsp:useBean id="busquedaConcepto" class="com.tecmty.db.bean.ServiciosVO" scope="request"/>
            </logic:notPresent>


	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="servicios.otroscargos"/></strong></h2>
	</div> 
	<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
			<h3 class="box-title"></h3>
			<div class="box-tools pull-right">
				<div>
				</div>
			</div>
		</div>
		<div class="box-body" >      
			<logic:notPresent name="contratosFolio" property="clnName">
				<logic:present name="micromedicion" scope="session">
					<div class="form-group col-sm-4" >
						<span>Cuenta:</span>
						<html:text disabled="true" style="width:100%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
					</div>
				</logic:present>
				<logic:notPresent name="micromedicion" scope="session">
			<%-- 	 <logic:present name="cue" scope="request">  --%>
			<logic:present name="cobrariva" scope="request">
					<logic:equal value="1" name="cobrariva" scope="request">
				<div class="form-group col-sm-4" style="padding:0">
					<div class="form-group col-sm-3" style="margin-top: 15px;" >
						<input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Cliente" data-off="Cuenta"  >
					</div>
					<div class="form-group col-sm-9">
						<logic:present name="otroscargos.deshabilitaAccId" scope="session">
								<logic:equal value="0" name="otroscargos.deshabilitaAccId" scope="session">
								<div class="inpout-group-sw col-sm-12 col-lg-12" style="margin-top: 20px; width:100%; " >
                            		<div class="input-group" style="width:100%; " align="right">   
										<html:text disabled="true" style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
										<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
											<span class="glyphicon glyphicon-search"></span>
										</button>
									</div>
								</div>
								</logic:equal>	
								<logic:notEqual value="0" name="otroscargos.deshabilitaAccId" scope="session">
									<div class="inpout-group-sw col-sm-12 col-lg-12" style="margin-top: 20px; width:100%; ">
	                            		<div class="input-group" style="width:100%; " align="right">
											<html:text  style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
											<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
												<span class="glyphicon glyphicon-search"></span>
											</button>
										</div>
									</div>
								</logic:notEqual>
							</logic:present>
							<logic:notPresent name="otroscargos.deshabilitaAccId" scope="session">
								<div class="inpout-group-sw col-sm-12 col-lg-12" style="margin-top:  20px;width:100%;">
                            		<div class="input-group" style="margin-top: 20px;width:100%; " align="right">
										<html:text style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
										<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
											<span class="glyphicon glyphicon-search"></span>
										</button>
									</div>
								</div>
							</logic:notPresent>
                	</div>
                </div>
                </logic:equal>
                 <%-- 
          </logic:present>  --%>
               <%--  <logic:notPresent name="cue" scope="request"> --%>
               <logic:equal value="0" name="cobrariva" scope="request">
                	<div class="form-group col-sm-4" style="padding:0">
						<div class="form-group col-sm-3" style="margin-top: 15px;" >
						
						 	<input id="toggle-event"  type="checkbox" data-toggle="toggle"  data-on="Cliente" data-off="Cuenta"  checked> 
						</div>
						<div class="form-group col-sm-9">
							<logic:present name="otroscargos.deshabilitaAccId" scope="session">
								<logic:equal value="0" name="otroscargos.deshabilitaAccId" scope="session">
								<div class="inpout-group-sw col-sm-12 col-lg-12" style="margin-top:  20px;width:100%;" >
                            		<div class="input-group" style="width:100%; ">   
										<html:text disabled="true" style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
										<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
											<span class="glyphicon glyphicon-search"></span>
										</button>
									</div>
								</div>
								</logic:equal>	
								<logic:notEqual value="0" name="otroscargos.deshabilitaAccId" scope="session">
									<div class="inpout-group-sw col-sm-12 col-lg-12" style="margin-top:  20px;width:100%;">
	                            		<div class="input-group" style="width:100%; "align="right" >
											<html:text  style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
											<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
												<span class="glyphicon glyphicon-search"></span>
											</button>
										</div>
									</div>
								</logic:notEqual>
							</logic:present>
							<logic:notPresent name="otroscargos.deshabilitaAccId" scope="session">
								<div class="inpout-group-sw  col-sm-12 col-lg-12" style="margin-top:  20px;width:100%;">
                            		<div class="input-group" style="width:100%; ">
										<html:text style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
										<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
											<span class="glyphicon glyphicon-search"></span>
										</button>
									</div>
								</div>
							</logic:notPresent>
						</div>
					</div>
					</logic:equal>
                  </logic:present> 
						<%-- <div class="form-group col-sm-4">
			        	 <span><html:radio value="cuenta"    property="radioOpcion"   onclick="fsetTipoCobro(this.form,value)"/>Cuenta    <html:radio value="cliente" property="radioOpcion" onclick="fsetTipoCobro(this.form,value)"/>Cliente</span>
			        	 
						
							<logic:present name="otroscargos.deshabilitaAccId" scope="session">
								<logic:equal value="0" name="otroscargos.deshabilitaAccId" scope="session">
								<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            		<div class="input-group" style="width:100%; ">   
										<html:text disabled="true" style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
										<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
											<span class="glyphicon glyphicon-search"></span>
										</button>
									</div>
								</div>
								</logic:equal>	
								<logic:notEqual value="0" name="otroscargos.deshabilitaAccId" scope="session">
									<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
	                            		<div class="input-group" style="width:100%; ">
											<html:text  style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
											<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
												<span class="glyphicon glyphicon-search"></span>
											</button>
										</div>
									</div>
								</logic:notEqual>
							</logic:present>
							<logic:notPresent name="otroscargos.deshabilitaAccId" scope="session">
								<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            		<div class="input-group" style="width:100%; ">
										<html:text style="width:90%; "  maxlength="15" styleClass="input"  property="accId" onkeyup="fLimpiar(this.form);" onkeypress="return submitUser(event, document.forms[0]);"/>
										<button style="width:10%" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
											<span class="glyphicon glyphicon-search"></span>
										</button>
									</div>
								</div>
							</logic:notPresent>
						</div> --%>
				</logic:notPresent>
			</logic:notPresent>
			 <logic:present name="contratosFolio" scope="request">
			     <div class="form-group col-sm-4">
			        <span>Folio:</span>
			            <html:text disabled="true" readonly="true" style="width:100%; "  maxlength="15" styleClass="input"  property="folId" onkeyup="fLimpiar(this.form);"/>
			     </div>
			     <div class="form-group col-sm-4">
			     	<span><bean:message key="servicios.titular"/>:</span> 
			         <div style="width:100%; "> <bean:write name="contratosFolio" property="clnName"/> 
			                <bean:write name="contratosFolio" property="clnApPat"/> 
			                <bean:write name="contratosFolio" property="clnApMat"/> </div>
			                
			     </div>
			</logic:present>
			<logic:notPresent name="contratosFolio" scope="request">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.titular"/>:</span>
				 	<div style="width:100%; "><bean:write name="busquedaAccount" property="clnApPat"/> <bean:write name="busquedaAccount" property="clnApMat"/> <bean:write name="busquedaAccount" property="clnName"/></div>
				</div>
			</logic:notPresent>
			<logic:present name="busquedaAccount" property="direccion" scope="request">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.direccion"/>:</span>
					<div style="width:100%; "><bean:write name="busquedaAccount" property="direccion"/></div>
				</div>
			</logic:present>
			<logic:present name="busquedaAccount" property="rteDescription" scope="request">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.tarifa"/>:</span>
					<div style="width:100%; "><bean:write name="busquedaAccount" property="rteDescription"/></div>
				</div>
			</logic:present>
			<logic:present name="busquedaAccount" property="clnRFC" scope="request">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.rfc"/>:</span>
					<div style="width:100%; "><bean:write name="busquedaAccount" property="clnRFC"/></div>
				</div>
			</logic:present>
			<logic:present name="busquedaAccount" property="clnDirFis" scope="request">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.direccion"/>:</span>
					<div style="width:100%; "><bean:write name="busquedaAccount" property="clnDirFis"/></div>
				</div>
			</logic:present>
		<table border="0" width="100%">
			<logic:notPresent name="contratosFolio" property="clnName">
	            <logic:empty name="busquedaAccount" property="clnName">
	            	<div class="form-group col-sm-4">
						<span><bean:message key="servicios.agregaritem"/>:</span>
						<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%; "> 
			                    <html:text disabled="true"  style="width:90%; " maxlength="15" onkeypress="return submitUser(event, document.forms[0]);" styleClass="inputDis"  property="conId"/>
			                    <button style="width:10%; " name="botonConcepto" disabled="true" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
			                    	<span class="glyphicon glyphicon-search"></span>
			                    </button>
			                </div>
			            </div>
	            	</div>
	            </logic:empty>
	            <logic:notEmpty name="busquedaAccount" property="clnName">
		            <div class="form-group col-sm-4">
	                    <span><bean:message key="servicios.agregaritem"/>:</span>
	                    <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%; ">  
			                   <html:text disabled="false" onkeyup="fDeshabilitaGuardar(this.form)"   style="width:90%; " onkeypress="return submitUserCalculo(event, document.forms[0]);"  maxlength="15" styleClass="input"  property="conId"/>
			                   	<button style="width:10%;" name="botonConcepto" class="boton" onclick="fBtnEncuentraConcepto(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
			                   		<span class="glyphicon glyphicon-search"></span>
			                   	</button>
			                </div>
			            </div>
		            </div>
	            </logic:notEmpty>
			 </logic:notPresent>
			        <logic:present name="contratosFolio" property="clnName">
			            <div class="form-group col-sm-4">
                    		<span><bean:message key="servicios.agregaritem"/>:</span>
                    		<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            	<div class="input-group" style="width:100%; ">       
					                <html:text disabled="false" onkeyup="fDeshabilitaGuardar(this.form)"   style="width:90%; " onkeypress="return submitUserCalculo(event, document.forms[0]);"  maxlength="15" styleClass="input"  property="conId"/>
					                <button style="width:10%; " name="botonConcepto" class="boton" onclick="fBtnEncuentraConcepto(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
					                	<span class="glyphicon glyphicon-search"></span>
					                </button>
					            </div>
					        </div>
			            </div>
			        </logic:present>
			
				 <div class="form-group col-sm-4">
                    <span><bean:message key="servicios.concepto"/>:</span>
					<div style="width:100%"><bean:write name="busquedaConcepto" property="conDescription"/></div>
				</div>
				<logic:present name="cobrariva" scope="request">
					<logic:equal value="1" name="cobrariva" scope="request">
						<tr><td colspan="2">&nbsp;</td></tr>
					</logic:equal>
					<logic:notEqual value="1" name="cobrariva" scope="request">
						<logic:present name="habilitaiva" scope="request">
							<logic:equal value="1" name="habilitaiva" scope="request">
								<div class="form-group col-sm-4">
									<span><html:radio  value="siniva"    property="radioIva"/>Sin IVA    <html:radio value="coniva" property="radioIva"/>Con IVA</span>
								</div>
							</logic:equal>
							<logic:notEqual value="1" name="habilitaiva" scope="request">
								<div class="form-group col-sm-4">
									<span><html:radio disabled="true"  value="siniva"    property="radioIva"/>Sin IVA    <html:radio disabled="true" value="coniva" property="radioIva"/>Con IVA</span>
								</div>
							</logic:notEqual>
						</logic:present>
					</logic:notEqual>
				</logic:present>
				<logic:present name="busquedaConcepto" scope="request">
				<logic:equal value="0" name="busquedaConcepto" property="flagPrice">
					<div class="form-group col-sm-4">
						<span><bean:message key="servicios.precio2"/>:</span>
						<div id="precioBand" class="fieldDis"><bean:write  name="busquedaConcepto" property="price"/></div>
					</div>
				</logic:equal>
				<logic:notEqual value="0" name="busquedaConcepto" property="flagPrice">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.precio"/>:</span>
					<div id="precioBand"><html:text  style="width:99%" onkeypress="return fBtnAgregarItem(event, this.form,1);"  maxlength="15" styleClass="input"  property="precio"/></div>
				</div>
				</logic:notEqual>
				</logic:present>
				<logic:present name="busquedaConcepto"  scope="request">
				<logic:equal value="0" name="busquedaConcepto" property="flagQuantity">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.cantidad"/>:</span>
					<div id="cantidadBand"><bean:write name="busquedaConcepto" property="cantidad"/></div>
				</div>
				</logic:equal>
				<logic:notEqual value="0" name="busquedaConcepto" property="flagQuantity">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.cantidad"/>:</span>
					<div id="cantidadBand" ><html:text style="width:99%" onkeypress="return fBtnAgregarItem(event, this.form,2);"  maxlength="15" styleClass="input"  property="cantidad"/></div>
				</div>
				</logic:notEqual>
				</logic:present>
				<logic:present name="busquedaConcepto" scope="request">
				<logic:equal value="0" name="busquedaConcepto" property="flagTerm">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.plazospormeses"/>:</span>
					<div id="plazoBand" ><bean:write name="busquedaConcepto" property="term"/></div>
				</div>
				</logic:equal>
				<logic:notEqual value="0" name="busquedaConcepto" property="flagTerm">
				<div class="form-group col-sm-4">
					<span><bean:message key="servicios.plazospormeses"/>:</span>
					<div id="plazoBand" ><html:text style="width:99%" onkeypress="return fBtnAgregarItem(event,this.form,3);"  maxlength="15" styleClass="input"  property="plazos"/></div>
				</div>
				</logic:notEqual>
				</logic:present>
				
				<%--<logic:present name="busquedaConcepto" scope="request">
				<logic:equal value="0" name="busquedaConcepto" property="flagDiscount">
				<tr><td nowrap class="headerTable" align="right"><bean:message key="servicios.descuento2"/>:</td>
					<td align="left" id="descuentoBand" class="fieldDis"><bean:write name="busquedaConcepto" property="descuento"/></td>
				</tr>
				</logic:equal>
				<logic:notEqual value="0" name="busquedaConcepto" property="flagDiscount">
				<tr><td nowrap class="headerTable" align="right"><bean:message key="servicios.descuento2"/>:</td>
					<td align="left" id="descuentoBand" ><html:text style="width:99%" onkeypress="fBtnAgregarItem(this.form,4)"  maxlength="15" styleClass="input"  property="descuento"/></td>
				</tr>
				</logic:notEqual>
				</logic:present>--%>
	</table>


			<div class="col-sm-12">
			<div  class="form-group col-sm-12" >
			<!--aqui empiezan los botones de edicion-->
			    <!--habilita y deshabilita el boton de eliminar tomando en cuenta si entro por otros cargos-->    
			      <logic:notPresent name="contratosFolio" property="clnName"> 
			            <logic:empty name="busquedaAccount" property="clnName">
			               <button name="botonEliminar" class="boton" disabled="true">
			               		<span class="glyphicon glyphicon-trash"></span>
			               </button>
			            </logic:empty>
			            <logic:notEmpty name="busquedaAccount" property="clnName">
			            	<logic:notPresent name="limpiaLista" scope="request">
			                    <button name="botonEliminar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form); return false;" data-toggle="tooltip" title="Borrar">
			                    	<span class="glyphicon glyphicon-trash"></span>
			                    </button>
			                </logic:notPresent> 
			             	<logic:present name="limpiaLista" scope="request">
			                    <button name="botonEliminar" class="boton" disabled="true" data-toggle="tooltip" title="Encontrar">
			                    	<span class="glyphicon glyphicon-trash"></span>	
			                    </button>
			               </logic:present>
			            </logic:notEmpty>
			     </logic:notPresent>
			 <!--habilita y deshabilita el boton de eliminar toma en cuenta si llego por la pantalla de servicios-->    
			        <logic:present name="contratosFolio" property="clnName">
			            <logic:empty name="contratosFolio" property="clnName">
			                <button name="botonEliminar" class="boton" disabled="true">
			               	<span class="glyphicon glyphicon-trash"></span>
			                </button>
			            </logic:empty><logic:notEmpty name="contratosFolio" property="clnName">
			            <logic:notPresent name="limpiaLista" scope="request">
				            <button data-toggle="tooltip" title="Borrar" name="botonEliminar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form);return false;">
				            	<span class="glyphicon glyphicon-trash"></span>
				            </button>
			            </logic:notPresent> 
			            <logic:present name="limpiaLista" scope="request">
			            	<button name="botonEliminar" class="boton" disabled="true">
			            		<span class="glyphicon glyphicon-trash"></span>
		                    </button>
			            </logic:present>
			        </logic:notEmpty>
			    </logic:present>
				</div>
			<!--aqui terminan los botones de edicion-->
		
			<!--aqui empiezan los botones de navegacion-->
			<div class="form-group col-sm-12 tablenoinfo">
			<!--aqui terminan los botones de navegacion-->
			<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
								<thead>
									<tr><th><input value="1" type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
										<th><bean:message key="servicios.concepto"/></th>
										<th><bean:message key="servicios.cantidad"/></th>
										<th><bean:message key="servicios.plazospormeses"/></th>
										<th><bean:message key="servicios.precio"/></th>
										<th><bean:message key="servicios.ivapor"/></th>
										<th><bean:message key="servicios.iva"/></th>
										<th><bean:message key="servicios.total"/></th>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
											
												<logic:present name="otroscargos.lista" scope="session">
												<logic:iterate name="otroscargos.lista" id="otroscargos" type="com.tecmty.db.bean.ServiciosVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                <td><html:multibox  property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="otroscargos" property="indexTemp" /></html:multibox></td>
																<td><bean:write name="otroscargos" property="conDescription"/></td>
																<td><bean:write name="otroscargos" property="cantidad"/></td>
																<td><bean:write name="otroscargos" property="term"/></td>
																<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="otroscargos" property="price"/></fmt:formatNumber></td>
																<%--<td><bean:write name="otroscargos" property="descuento"/></td>--%>
														               
																<td><bean:write name="otroscargos" property="percentTax1"/></td>		
																<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="otroscargos" property="amountTax1"/></fmt:formatNumber></td>
																<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="otroscargos" property="subtotal"/></fmt:formatNumber></td>
												             </tr>
												</logic:iterate>
												</logic:present>
										</tbody>
									<!-- 	<logic:notPresent name="otroscargos.lista" scope="session">
			<tr align="center" class="tableResults0"><td colspan="8" class="error" align="center">
			<bean:message key="general.sinDatos"/></td></tr>
			</logic:notPresent> -->
			</table>
			</div>
			<div  class="form-group col-sm-12" align="center">
			<logic:present name="grantotal" scope="request">
				<div><span><bean:message key="servicios.grantotal"/>:</span><bean:write  name="grantotal"/></div>
			</logic:present>
			</div>
			<div  class="form-group col-sm-12" align="right">
			<logic:notPresent name="contratosFolio" property="clnName"> 
			<logic:empty name="busquedaAccount" property="clnName">
	            <button name="botonGuardar" disabled="true" class="boton" >
	                <span class="glyphicon glyphicon-floppy-disk"></span>
	            </button>
	            <logic:present name="quitarSalir" scope="request">
	                <button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="this.form.action=actionRetOtrosCargos.value;this.form.axn.value=this.form.axnRetOtrosCargos.value;addNewField(this.form,'tokenRet','true'); this.form.submit();" data-toggle="tooltip" title="Salir">
	                    <span class="glyphicon glyphicon-arrow-left"></span>
	                </button>
	            </logic:present>
			</logic:empty>
			<logic:notEmpty name="busquedaAccount" property="clnName">
			    <logic:notPresent name="limpiaLista" scope="request">
	                <button onclick="fgeneraLista(this.form);return false;" name="botonGuardar" class="boton"  onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar">
	                    <span class="glyphicon glyphicon-floppy-disk"></span>
	                </button>
	                <logic:present name="quitarSalir" scope="request">
	                    <button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="this.form.action=actionRetOtrosCargos.value;this.form.axn.value=this.form.axnRetOtrosCargos.value;addNewField(this.form,'tokenRet','true'); this.form.submit();" data-toggle="tooltip" title="Salir">
	                        <span class="glyphicon glyphicon-arrow-left"></span>
	                    </button>
	                </logic:present>
			    </logic:notPresent> 
			    <logic:present name="limpiaLista" scope="request">
	                <button name="botonGuardar" disabled="true" class="boton" >
	                    <span class="glyphicon glyphicon-floppy-disk"></span>
	                </button>
	                <logic:present name="quitarSalir" scope="request">
	                    <button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="this.form.action=actionRetOtrosCargos.value;this.form.axn.value=this.form.axnRetOtrosCargos.value;addNewField(this.form,'tokenRet','true'); this.form.submit();" data-toggle="tooltip" title="Salir">
	                        <span class="glyphicon glyphicon-arrow-left"></span>
	                    </button>
	                </logic:present>
			    </logic:present>
			</logic:notEmpty>
			</logic:notPresent>
			
			<logic:present name="contratosFolio" property="clnName"> 
				<logic:empty name="contratosFolio" property="clnName">
		            <button name="botonGuardar" disabled="true" class="boton" data-toggle="tooltip" title="Guardar">
		            	<span class="glyphicon glyphicon-floppy-disk"></span>
		            </button>
		            <logic:present name="quitarSalir" scope="request">
		                <button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="this.form.action=actionRetOtrosCargos.value;this.form.axn.value=this.form.axnRetOtrosCargos.value;addNewField(this.form,'tokenRet','true'); this.form.submit();" data-toggle="tooltip" title="Salir">
		                    <span class="glyphicon glyphicon-arrow-left"></span>
		                </button>
		            </logic:present>
				</logic:empty>
			
			<logic:notEmpty name="contratosFolio" property="clnName">
			    <logic:notPresent name="limpiaLista" scope="request">
			                <button onclick="fgeneraLista(this.form);return false;" name="botonGuardar" class="boton"  onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar">
			                	<span class="glyphicon glyphicon-floppy-disk"></span>
			                </button>
			                <logic:present name="quitarSalir" scope="request">
			                    <button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="this.form.action=actionRetOtrosCargos.value;this.form.axn.value=this.form.axnRetOtrosCargos.value;addNewField(this.form,'tokenRet','true'); this.form.submit();" data-toggle="tooltip" title="Salir">
			                        <span class="glyphicon glyphicon-arrow-left"></span>
			                    </button>
			                </logic:present>
			    </logic:notPresent> 
			    <logic:present name="limpiaLista" scope="request">
			                <button name="botonGuardar" disabled="true" class="boton" >
			                    <span class="glyphicon glyphicon-floppy-disk"></span>
			                </button>
			                <logic:present name="quitarSalir" scope="request">
			                    <button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="this.form.action=actionRetOtrosCargos.value;this.form.axn.value=this.form.axnRetOtrosCargos.value;addNewField(this.form,'tokenRet','true'); this.form.submit();" data-toggle="tooltip" title="Salir">
			                        <span class="glyphicon glyphicon-arrow-left"></span>
			                    </button>
			                </logic:present>
			    </logic:present>
			</logic:notEmpty>
			</logic:present>
							</div>
			
			
			</div>
</div>
</div>
</div>
        <logic:present name="otroscargos.error" scope="request">
        <div align="center" class="error"><html:errors property="otroscargos.error"/></div>
        </logic:present>
        <logic:present name="Conceptos.completos" scope="request">
            <logic:notPresent name="sConceptosMin">
                <script language="Javascript">
                ALERTAGENERAL("No puede avanzar hasta que capture todos los conceptos correspondientes al tipo de contrato");
                </script>
            </logic:notPresent>
            <logic:present name="sConceptosMin">
                <script language="Javascript">
                ALERTAGENERAL("No puede avanzar hasta que capture todos los conceptos correspondientes al tipo de contrato.<br>Los conceptos a cargar son:<br><bean:write name='sConceptosMin'/>");
                </script>
            </logic:present>
        </logic:present>
        <logic:present name="Cantidades.distintas" scope="request">
            <script language="Javascript">
            ALERTAGENERAL("Imposible generar los cargos<br>La cantidad capturada para los conceptos del tipo de contrato son diferentes");
            </script>
        </logic:present>
<!--aqui terminan los filtros-->
<!--aqui terminan los resultados-->

<logic:present name="cargoAplicadoCuenta">
    <script language="javaScript" type="text/javascript">
    fcargoAplicadoCuenta(<bean:write name="cargoAplicadoCuenta"/>);
    </script>
</logic:present>
<logic:present name="cargoAplicadoFolio">
    <script language="javaScript" type="text/javascript">
    fcargoAplicadoFolio(<bean:write name="cargoAplicadoFolio"/>);
    </script>
</logic:present>
<logic:present name="datosVencidosGuardar">
    <script language="javaScript" type="text/javascript">
    ALERTAGENERAL('Imposible realizar los cargos.<br>Datos de pantalla vencidos.');
    </script>
</logic:present>
<logic:present name="datosVencidosConcepto">
    <script language="javaScript" type="text/javascript">
    ALERTAGENERAL('Imposible continuar con la busqueda de conceptos.<br>Datos de pantalla vencidos.');
    </script>
</logic:present>

</html:form>
