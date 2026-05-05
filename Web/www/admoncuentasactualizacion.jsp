<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/admoncuentas.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="llamaLupaMedidor"/>
<html:hidden property="llamaLupaCuentaEntrega"/>
<html:hidden property="fechaGraciaFinal4e"/>


<!DOCTYPE html>
<!--aqui empiezan los filtros-->


<logic:present name="AdmonCuentasAction.cuentasindireccion">
	<script type="text/javascript">
	ALERTAGENERAL('La cuenta seleccionada de entrega no tiene una direccion de entrega asociada');
    </script>
</logic:present>
<logic:present name="AdmonCuentasAction.cuentasincuentaentrega">
	<script type="text/javascript">
	ALERTAGENERAL('La cuenta no tiene una cuenta de entrega asociada');
    </script>
</logic:present>
<logic:present name="AdmonCuentasAction.cuentaentregasindireccionentrega">
	<script type="text/javascript">
	ALERTAGENERAL('La cuenta de entrega no tiene una direccion de entrega asociada');
    </script>
</logic:present>
    <tr><td>
      <div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="admoncuentas.title"/></strong></h2>
      </div> 
      <div class="col-sm-12 col-centered ">
      	<div class="box box-default">
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
				
				</div>
			</div>
			<div class="box-body">
				<logic:notPresent name="busquedaAcc" scope="request">
                    <jsp:useBean id="busquedaAcc" class="com.tecmty.db.bean.LotesVO" scope="session"/>
                </logic:notPresent>
				<logic:present name="busquedaAcc" scope="session">
				<div class="form-group col-sm-12"> 
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.cuenta"/>:</span>
						<bean:write name="busquedaAcc" property="accId"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.titular"/>:</span>
						<bean:write  name="busquedaAcc" property="titular"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.localizacion"/>:</span>
						<bean:write  name="busquedaAcc" property="localizacion"/>
					</div>
				</div>
				<div class="form-group col-sm-12"> 
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.agrupadora"/>:</span>
						<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                           	<div class="input-group" style="width:100%; ">        
                             			<html:text style="width:90%" readonly="true"   styleClass="input"  property="accIdGrouped"/>
           								<button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%" onclick="fBtnEncuentraCuenta4e(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
           								<span class="glyphicon glyphicon-search"></span></button>  
               				</div>
      					</div>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.direccionEntrega"/>:</span>
						<html:text readonly="true" style="width:100%"  styleClass="input"  property="direccionEntrega4e"/>
					</div>
					<%--<td style="width:3em" class="headerTable" align="right"><bean:message key="admoncuentas.giro"/>:</td>--%>
						<%--<td align="left"><html:select style="width:100%"  styleClass="input" property="giro4e" ><html:options collection="giro.GIRID" property="indId" labelProperty="indDescription" /></html:select></td>"fDoGet('getSelect.do?axn=getGIRIDADMONACC&trg=tarifa4e&rteInd='+this.value);"--%><%--<html:options collection="admoncuenta.GIROEDICION" property="rteInd" labelProperty="indDescription" /></html:select></td>--%>
						<%--<td style="width:4em" class="headerTable" align="right"><bean:message key="admoncuentas.tarifa"/>:</td>--%>
						<%--<td style="width:12em" align="left"><html:select onchange="fDoGet('getSelect.do?axn=getTARID&trg=giro4e&rteId='+this.value);" style="width:100%"   styleClass="input"  property="tarifa4e"><html:options collection="tarifa.TARID" property="rteId" labelProperty="rteDescription" /></html:select></td>--%>

						<%--<td style="width:10em"  align="right" class="headerTable"><bean:message key="inspecciones.corregirGiro"/>:</td>--%>
						<%--<td align="left" style="width:7.6em"  ><button   onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnPopUp(this.form)"><img src="img/botoneditar1.gif" border="0" alt="Cambiar Giro"></button></td>--%>
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.clasecuenta"/>:</span>
						<html:select style="width:100%"  styleClass="input" property="claseCuenta4e"><html:options collection="admoncuenta.CLASECUENTAEDICION" property="cacId" labelProperty="cacDescription" /></html:select>
					</div>
				</div>
				<div class="form-group col-sm-12"> 
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.tipocuenta"/>:</span>
						<html:select style="width:100%" onchange="verifyNominaField(this.form);" styleClass="input" styleId="tipoCuenta4e"  property="tipoCuenta4e"><html:options collection="admoncuenta.TIPOCUENTAEDICION" property="tacId" labelProperty="tacDescription" /></html:select>  <!--onchange="limpiaFecha(this.form)"-->
					</div>
					
					<div class="form-group col-sm-4">
						<span><bean:message key="admoncuentas.medidor"/>:</span>
						<html:text style="width:100%" styleClass="input" readonly="true" property="meterId4e"/><!--<button class="boton" onclick="fBtnEncuentraMedidor4e(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonencontrar1.gif" border="0" alt="Encontrar" title="Encontrar"/></button>-->
					</div>
				</div>
				<div class="form-group col-sm-12"> 
					<div class="form-group col-sm-4">
						 <span><bean:message key="admoncuentas.marca"/>:</span>
						 <html:text style="width:100%" styleClass="input"  readonly="true"    property="marca4e"/>
					</div>
                                        <div class="form-group col-sm-4">
						 <span><bean:message key="admoncuentas.fecharetmed"/>:</span>
						<html:text readonly="true" style="width:98%"  styleClass="input"  property="fechaRetMet4e"/>
					</div>
                                        <div class="form-group col-sm-4">
						 <span><bean:message key="admoncuentas.diametroToma"/>:</span>
						<html:select style="width:100%"   styleClass="input"  property="diametroToma4e"><html:options collection="admoncuenta.diametroToma" property="dmtId" labelProperty="dmtDescription" />
                                                </html:select>
					</div>
					<div class="form-group col-sm-4">
						<logic:present name="admoncuentas.tomaDiametroVal" scope="request">
                             <logic:equal name="admoncuentas.tomaDiametroVal" scope="request"  value="OK">
                                <span><bean:message key="admoncuentas.diametroToma"/>:</span>
                                <html:select style="width:100%"   styleClass="input"  property="diametroToma4e"><html:options collection="admoncuenta.diametroToma" property="dmtId" labelProperty="dmtDescription" /></html:select>
                             </logic:equal>
                             <logic:notEqual name="admoncuentas.tomaDiametroVal" scope="request"  value="OK">
                                 <span><bean:message key="admoncuentas.diametroToma"/>:</span>
                                 <html:select style="width:100%"   styleClass="input"  property="diametroToma4e" disabled="true"><html:options collection="admoncuenta.diametroToma" property="dmtId" labelProperty="dmtDescription" />
                                 </html:select>
                             </logic:notEqual>
                         </logic:present>
					</div>
					 <%--<logic:present name="muestrafecha" scope="request">
                                                <logic:equal value="1" name="muestrafecha" scope="request">
                                                        <td style="width:10em" class="headerTable" align="right"><bean:message key="admoncuentas.fechagracia"/>:</td><td style="width:9em"  align="left" ><html:text style="width:72%" styleClass="input" property="fechaGracia4e" readonly="true"/><button onclick="valCorregirFechaGracia(this.form);showCalendar(this, this.form.fechaGracia4e, 'dd/mm/yyyy','es','true',-1,-1);"><img src="img/iCal.png" /></button></td>
                                                </logic:equal>
                                                <logic:notEqual value="1" name="muestrafecha" scope="request">
                                                        <td style="width:10em" class="headerTable" align="right"><bean:message key="admoncuentas.fechagracia"/>:</td><td style="width:9em"  align="left" ><html:text style="width:98%" disabled="true" styleClass="inputDis" property="fechaGracia4e" readonly="true"/></td>
                                                </logic:notEqual>
                                        </logic:present>--%>
					<div class="form-group col-sm-4">
						  <span><bean:message key="inspecciones.corregirGiro"/>:</span>
						  <button   onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnPopUp(this.form); return false;"><span class="fa fa-edit"></span></button>
					</div>
				</div>
				<div class="form-group col-sm-12"> 
					<%--<tr>
                                        <logic:present name="muestrafecha" scope="session">
							<logic:equal value="1" name="muestrafecha" scope="session">
								<td   class="headerTable" align="right"><bean:message key="admoncuentas.fechagracia"/>:</td><td   align="left"  ><html:text   styleClass="input"  property="fechaGracia4e" readonly="true"/><button name="calendario" onclick="fLimp(this.form);showCalendar(this, this.form.fechaGracia4e, 'dd/mm/yyyy','es','true',-1,-1);"><img src="img/iCal.png" /></button></td>
							</logic:equal>
							<logic:notEqual value="1" name="muestrafecha" scope="session">
								<td  class="headerTable" align="right"><bean:message key="admoncuentas.fechagracia"/>:</td><td   align="left"  ><html:text    styleClass="input"  property="fechaGracia4e" readonly="true"/><button name="calendario" disabled="true" onclick="fLimp(this.form);showCalendar(this, this.form.fechaGracia4e, 'dd/mm/yyyy','es','true',-1,-1);"><img src="img/iCal.png" /></button></td>
							</logic:notEqual>
						</logic:present>
					<logic:present name="admoncuentas.tipoEmpleado" scope="request">

							<td class="headerTable" align="right"><bean:message key="admoncuentas.tipoempleado"/>:</td><td style="width:6.5em"   align="left" class="fieldDis"><bean:write name="admoncuentas.tipoEmpleado" scope="request"/></td>

					</logic:present>
                                        </tr>--%>
                                        
                                        
                          <!--aqui empieza para los campos editables-->
						<div class="form-group col-sm-4 col-sm-offset-8" align="right">

						   <button onclick="return fvalidaGuardar(this.form,<bean:write name="busquedaAcc" property="accId"/>);" name="botonGuardar" class="boton"  onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
						   <button class="boton" onclick="fBtnCancelar(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-remove"></span></button>
						</div>
					</div>
						<!--aqui termina para los campos editables-->
                     </logic:present>
				</div>
				
                                        
				
				
				</div>
			</div>
		

<!--Aqui Termina Tabla que muestra los datos de cliente-->

        <logic:present name="SINPAGAR" scope="request">
            <script language="Javascript">
            ALERTAGENERAL("Imposible realizar cambios a la cuenta: Existen cargos de contrato POR PAGAR");
            </script>
        </logic:present>
        <logic:present name="NOPERMITIDO" scope="request">
            <script language="Javascript">
            ALERTAGENERAL("Accion no permitida<br>Una cuenta con instalacion de toma de agua pendiente<br>solamente puede pasar a clase de cuentas: Normal");
            </script>
        </logic:present>


</html:form>
    <logic:present name="imposibleCongelarAdeudo" scope="request">
            <p style="color:red;text-align:center;font-weight:bold;">No es posible suspender toma de la cuenta debido a que tiene adeudos o un aplazamiento.</p>
    </logic:present>
    <logic:present name="imposibleCongelarConsumo" scope="request">
            <p style="color:red;text-align:center;font-weight:bold;">No es posible suspender toma de la cuenta debido a que tiene consumos.</p>
    </logic:present>
    <logic:present name="imposibleSuspender" scope="request">
            <p style="color:red;text-align:center;font-weight:bold;">Solo es posible suspender servicios de cuentas con <%=request.getAttribute("MesesSusp")%> meses de adeudo consecutivos.</p>
    </logic:present>
    <logic:present name="empleadoInexistente" scope="request">
            <p style="color:red;text-align:center;font-weight:bold;"><%=request.getAttribute("empleadoInexistente")%></p>
    </logic:present>
    <logic:present name="usuarioNoDisponible" scope="request">
            <p style="color:red;text-align:center;font-weight:bold;"><%=request.getAttribute("usuarioNoDisponible")%></p>
    </logic:present>

