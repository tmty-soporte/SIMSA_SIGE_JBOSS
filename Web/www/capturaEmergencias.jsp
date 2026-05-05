<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ taglib uri="http://java.sun.com/jstl/xml" prefix="x"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui terminan los taglibs requeridos -->
            <html:form method="post" action="/emergencias.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                <html:hidden property="emrHour4e"/>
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
							<h2 class="text-center"><strong>Captura Emergencia</strong></h2>
			        </div> 
			        <div class="col-sm-12 col-centered">
				        	<div class="box box-default">
				        		<logic:notPresent name="busquedaAccount" scope="request">
				        			<jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.EmergenciesVO" scope="request"/>
                                </logic:notPresent>
				        	<!--aqui empiezan los filtros-->
									<div class="box-header with-border" >
										<h3 class="box-title"></h3>
										<div class="box-tools pull-right">
											<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
										</div>
									</div>
									
									<div class="box-body">	
										<div class="form-group col-sm-4">
							 				<span><bean:message key="emergencias.cuenta"/></span><br>
							 				<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
							 				<div class="input-group" style="width:100%; ">
												<html:text maxlength="14" styleClass="input"  property="accId" onkeyup="fDeshabilita(document.forms[0]);"  onkeypress="return onEnter(event, this.form,this.name);"  style="width:90%"/>
												<button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;">
                                                            <span class="glyphicon glyphicon-search"></span></button>
                                                </div>
                                                </div>
										</div>
										<logic:notEmpty name="busquedaAccount" property="cliente">
											<div class="form-group col-sm-4">
												<span><bean:message key="emergencias.titular"/></span><br>
												<bean:write name="busquedaAccount" property="cliente"/>
											</div>
										</logic:notEmpty>
										<logic:notEmpty name="busquedaAccount" property="cliente">
											<div class="form-group col-sm-4">
												<span><bean:message key="emergencias.direccion"/></span><br>
												<bean:write name="busquedaAccount" property="domicilio"/>
										</div>
										</logic:notEmpty>
										
										<logic:notEmpty name="busquedaAccount" property="clnTel" >
											<div class="form-group col-sm-4">
												<span><bean:message key="emergencias.telefono"/></span>
												<bean:write name="busquedaAccount" property="clnTel"/>
											</div>
										</logic:notEmpty>										
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.fechaemergencia"/></span>
												<div class="input-group date datetimepicker1" style="width:100%">
												<html:text style="height: 25px" styleClass="input-sm form-control" property="emrDate4e" readonly="true"/>
												  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
												</div>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.horaemergencia"/>  </span>
                                                                                         <div class="input-group date timepicker1" align="left" style="width:50%">
                                                                                            <html:text styleId="hhmm1" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                                                                                            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                                                                                            </div>
											<html:text styleClass="input" styleId="hora1" property="hora4e" maxlength="2" style="width:10%" onkeypress="soloNumeros(event);" onblur="fValidaHoraActualizada(this.form,this.name);" /><p class="2p">:</p><html:text styleId="minuto1" styleClass="input"  property="minuto4e" maxlength="2" style="width:10%" onkeypress="soloNumeros(event);" onblur="fValidaMinutoActualizada(this.form,this.name);" />
                                                                                        <html:select styleId="ampm1" property="amPm4e" styleClass="input" style="width:18%">
                                                                                        <html:options collection="emergencias.AmPm" property="key" labelProperty="value"/>
                                                    </html:select>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.reporto"/></span>
											<html:text styleClass="input" maxlength="50" property="emrCaller4e" style="width:100%; "/>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.direccion"/></span>
											<html:text styleClass="input"  property="emrAdress4e" maxlength="150" style="width:100%; "/>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.entrecalles"/></span>
											<html:text styleClass="input"  maxlength="80" property="emrStreetsBetween4e" style="width:100%; "/>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.veracidad"/></span>
											<html:checkbox property="emrTruth4e"  value="1" style="width:5%"/>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.telefono"/></span>
											<html:text  styleClass="input"  property="emrPhone4e" maxlength="15" style="width:100%; " />
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.telefonotipo"/></span>
											<html:select styleClass="input" property="ptId4e" style="width:100%">
                     							<html:options collection="tipotelefono.EDIT" property="ptId" labelProperty="ptDescription"/></html:select>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.comentarios"/></span>
											<html:text property="emrComments4e"  styleClass="input" style="width:100%"/>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.clasefuga"/></span>
											<html:select styleClass="input" property="lcId4e" style="width:100%">
                       						 <html:options collection="claseFuga.EDIT" property="lcId" labelProperty="lcDescription"/></html:select>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.origenfuga"/></span>
											 <html:select styleClass="input" property="loId4e" style="width:100%">
											 	<html:options collection="origenFuga.EDIT" property="loId" labelProperty="loDescription"/></html:select>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.tipoFuga"/></span>
											 <html:select style="width:100%" styleClass="input" property="ltId4e">
                                            <html:options collection="tipoFuga.EDIT" property="ltId" labelProperty="ltDescription"/>
                                        </html:select>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.medionotificacion"/></span>
											 <html:select styleClass="input" property="ntId4e" style="width:100%">
                                             <html:options collection="notificacion.EDIT" property="ntId" labelProperty="ntDescription"/>
                                        </html:select>
										</div>
										<div class="form-group col-sm-4">
											<span><bean:message key="emergencias.tecnico"/></span>
											 <html:select styleClass="input" property="tchnId4e" style="width:100%">
                                            <html:options collection="tecnicos.EDIT" property="tchnId" labelProperty="name"/>
                                        </html:select>											
										</div>
										<div class="form-group col-sm-12" align="right">
											 <logic:notEmpty name="busquedaAccount" property="accId">
							                 	<button data-toggle="tooltip" title="Guardar"  name="botonGuardar" class="boton" onclick="return valCamposAltaInsp(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
							                 </logic:notEmpty>
							                 <logic:empty name="busquedaAccount" property="accId"> 
							                 	<button data-toggle="tooltip" title=""  name="botonGuardar" class="boton" disabled><span class="glyphicon glyphicon-ban-circle"></span></button>
							                 </logic:empty>
							                 <logic:present name="cancelar" scope="session">
							                 	<button data-toggle="tooltip" title="Cancelar"  class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-remove"></span></button>
							                 </logic:present>
							                 <logic:present name="backToAclarations" scope="session">
							                	<button data-toggle="tooltip" title="Atras"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnRegresaAclaracionesAccount(this.form)"><span class="glyphicon glyphicon-arrow-left"></span></button>
							            	</logic:present>
										</div>
										
										<div>
											 <logic:present name="emergencias.emergenciaserror" scope="request">
               <div align="center" class="error"><html:errors property="emergencias.emergenciaserror"/></div>
            </logic:present>
            <logic:present name="noExisteCuenta" scope="request">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="noExisteCuenta"/>');
        </script>
          </logic:present>
             <logic:present name="emergenciaExistente" scope="request">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="emergenciaExistente"/>');
        </script>
          </logic:present>
										</div>
										
									</div>
							</div>
					</div>
            </html:form>
                       
    <!--aqui terminan los filtros-->
    