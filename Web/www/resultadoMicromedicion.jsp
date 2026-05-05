<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/micromedicion.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId4e"/>
<html:hidden property="medidorRet4e"/>
<html:hidden property="marcaRet4e"/>
<html:hidden property="diametroRet4e"/>
<html:hidden property="estatusRet4e"/>
<html:hidden property="medidorIns4e"/>
<html:hidden property="marcaIns4e"/>
<html:hidden property="diametroIns4e"/>
<html:hidden property="estatusRet4e"/>
<html:hidden property="result4e2"/>
<html:hidden property="tipoRet4e"/>
<html:hidden property="tipoIns4e"/>

<html:hidden property="job4e"/>
<html:hidden property="checkotro4e"/>
<html:hidden property="checkcondicionamiento4e"/>

<html:hidden property="conId"/>
<html:hidden property="bandTerminada"/>
<html:hidden property="bandBorraIns"/>
<!--aqui empiezan los filtros-->
<logic:present name="micromedicion.micromedicionerror" scope="request">
<div align="center" class="error"><html:errors property="micromedicion.micromedicionerror"/></div><br>
</logic:present>
<logic:present name="micromedicion.medidorerror" scope="request">
</logic:present>
<logic:notPresent name="metersview" scope="request">
	           <jsp:useBean id="metersview" class="com.tecmty.db.bean.MetersVO" scope="request"/>
	           </logic:notPresent>
			<logic:notPresent name="micromedicionview" scope="request">
			           <jsp:useBean id="micromedicionview" class="com.tecmty.db.bean.MicromedicionVO" scope="request"/>
			            </logic:notPresent>
			<logic:notPresent name="checkboxotro4e" scope="session">
			           <jsp:useBean id="checkboxotro4e" class="com.tecmty.db.bean.MicromedicionVO" scope="session"/>
			            </logic:notPresent>
			<logic:notPresent name="checkboxcondicionamiento4e" scope="session">
			           <jsp:useBean id="checkboxcondicionamiento4e" class="com.tecmty.db.bean.MicromedicionVO" scope="session"/>
			            </logic:notPresent>
			<%--<logic:notPresent name="empleadoview" scope="request">
			           <jsp:useBean id="empleadoview" class="com.tecmty.db.bean.MicromedicionVO" scope="request"/>
			            </logic:notPresent>--%>
			<logic:present name="Micromedicion.empleadoinexistente">
			        <script type="text/javascript">
			        alert('<bean:write name="Micromedicion.empleadoinexistente"/>');
			        </script>
			</logic:present>
			<logic:present name="Micromedicion.CargoMedidor">
			        <script type="text/javascript">
			        alert('Se generó un Cargo de Medidor a la cuenta <bean:write name="Micromedicion.CargoMedidor"/>');
			        </script>
			</logic:present>
			
			<logic:present name="micromedicion.medidorasignado">
			        <script type="text/javascript">
			        alert("El medidor seleccionado ya se encuentra asignado a la cuenta: "+'<bean:write name="micromedicion.medidorasignado"/> '+"Favor de verificar");
			        </script>
			</logic:present>
			
			<logic:present name="micromedicion.medidorconceptos">
			        <script type="text/javascript">
			        alert('<bean:write name="micromedicion.medidorconceptos"/> ');
			        </script>
			</logic:present>
			
			<logic:present name="micromedicion.medidorconceptos2">
			        <script type="text/javascript">
			        alert('<bean:write name="micromedicion.medidorconceptos2"/> ');
			        </script>
			</logic:present>
<logic:equal name="micromedicionForm" property="axn" value="self.edit">
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="micromedicion.resultadomicromedicion"/></strong></h2>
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
		<div class="box-body"   >
			<logic:present name="micromedicion.notmcapturada" scope="request">
				<script type="text/javascript">
			        alert('<bean:write name="micromedicion.notmcapturada"/>');
				</script>
			  </logic:present>
			<logic:present name="guardarform">
			    <script type="text/javascript">
			        fBtnAhorradores2(document.forms["micromedicionForm"],'<bean:write name="cuentaId"/>');
			    </script>
			</logic:present>
			<div><script type="text/javascript">ObtieneStatus(document.forms[0],'<bean:write name="micromedicionview" property="status"/>')</script></div>
<div class="panel-group">
    <div class="panel panel-default">
     <div class="panel-body">
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.notm"/>:</span>
				<html:text maxlength="14" style="width:100%"  styleClass="input" property="micId4e" onkeyup="fdeshabilita(this.form)" onkeypress="return onEnterMicromedicion(event, this.form,this.name);"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.origen"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="deptName"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.cuenta"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accId"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.titular"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="titular"/></div>
			</div>
        	<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.fechaInstalacion"/>:</span>
					<div class="input-group date datetimepicker" style="width: 100%">
						<html:text style="width:100%"  styleClass="input-sm form-control" property="fechaInstalacion4e" readonly="true"/>
						<span class="input-group-addon">
							<i class="glyphicon glyphicon-calendar"></i>
						</span>
					</div>
				</div>
        	</logic:equal>
        	<logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
        		<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.fechaInstalacion"/>:</span>
					<html:text disabled="true" style="width:100%"  styleClass="inputDis" property="fechaInstalacion4e" readonly="true"/>
				</div>
			</logic:notEqual>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.consumoPromedio"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="averageConsumption">
					<div style="width:100%"><bean:write name="micromedicionview" property="averageConsumption"/></div>
				</logic:notEqual>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.lecturaAnterior"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="m2LectLecture">
					<div style="width:100%"><bean:write name="micromedicionview" property="m2LectLecture"/></div>
				</logic:notEqual>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.mesesAdeudo"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="dueMonths"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.anomalia"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="anmDescription"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.trabajo"/>:</span>
		           	<html:select styleClass="input" property="trabajo4e2" style="width:100%" onchange="validaJobFlag(this.form)">
		                 <html:options collection="trabajoInsert.TRBID" property="key" labelProperty="value"/>
		            </html:select>
		       	</div>
	        </logic:equal>
	        <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
	        	<div class="form-group col-sm-4">
		       		<span><bean:message key="micromedicion.trabajo"/>:</span>
		           	<html:select disabled="true" styleClass="input" property="trabajo4e2" style="width:100%" onchange="validaJobFlag(this.form)">
		                 <html:options collection="trabajoInsert.TRBID" property="key"labelProperty="value"/>
		            </html:select>
		        </div>
	        </logic:notEqual>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.fechaCreacion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="createdDateTimeString"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.localizacion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="localization"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.direccion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="adress"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.fechaLectura"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="lectDateString"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.medidor"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accMetId"/></div>
			</div>
		</div>
			<%--<tr><td class="headerTable" align="right"><bean:message key="micromedicion.fechaInstalacion"/>:</td>
			<td align="left" class="fieldDis"><bean:write name="micromedicionview" property="instalationDateString"/></td>
		</tr>--%>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.marca"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accMbrDescription"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.diametro"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accDmt"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.tipomedidor"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accMtypDescription"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.lecturaActual"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="m1LectLecture">
					<div style="width:100%"><bean:write name="micromedicionview" property="m1LectLecture"/></div>
				</logic:notEqual>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.tarifaUsuario"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="trfDescription"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.estatus"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="status"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.fechaCaptura"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="captureDateString"/></div>
			</div>
			<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
				<div class="form-group col-sm-4">
		        	<span><bean:message key="micromedicion.fechaRealizacion"/>:</span>
		        	<div class="input-group date datetimepicker" style="width:100%">
						<html:text maxlength="10" style="width:100%" styleClass="input-sm form-control"  property="fechaRealizacion4e" readonly="true"/>
					  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					</div>
                  <%--   <html:text style="width:100%"  styleClass="input" property="fechaRealizacion4e" readonly="true"/><button  onclick="return validaFechas(this,this.form);" ><img src="img/iCal.png" /></button> --%>
            	</div>    
            </logic:equal>
            <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
             	<div class="form-group col-sm-4">
             	   	<span><bean:message key="micromedicion.fechaRealizacion"/>:</span>
             	   	<div class="input-group date" id="datepicker2" style="width:100%" >
						<html:text maxlength="10" style="height: 25px; width:100%" styleClass="input-sm form-control"  property="fechaRealizacion4e" disabled="true"/>
					  	<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					</div>
                    <%-- <html:text disabled="true" style="width:100%"  styleClass="inputDis" property="fechaRealizacion4e" readonly="true"/><button  disabled="true" onclick="return validaFechas(this,this.form);" ><img src="img/iCal.png" /> --%></button>
	       		</div>
	        </logic:notEqual>
	  
	  
	        <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
	         
			<div class="form-group col-sm-4">
	        	<span><bean:message key="micromedicion.fontanero"/>:</span>
				<logic:present name="checkboxotro4e" scope="session">
					<logic:equal name="checkboxotro4e" scope="session" value="0">
						<html:select style="width:100%" property="fontanero4e" styleClass="input">
							<html:options collection="tecnicosNameInsert" property="key" labelProperty="value"/>
						</html:select>
					</logic:equal>
					<logic:notEqual name="checkboxotro4e" scope="session" value="0">
						<html:select disabled="true" style="width:100%" property="fontanero4e" styleClass="input">
							<html:options collection="tecnicosNameInsert" property="key" labelProperty="value"/>
						</html:select>
					</logic:notEqual>
			 	</logic:present>
				<logic:notPresent name="checkboxotro4e" scope="session">
					<html:select disabled="true" style="width:100%" property="fontanero4e" styleClass="input">
						<html:options collection="tecnicosNameInsert" property="key" labelProperty="value"/>
					</html:select>
				</logic:notPresent>
			</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.otro"/>:</span>
					<html:checkbox onclick="actNomina(this.form)" property="otro4e" value="1"/>
				</div>
          </logic:equal>
          
     	   
          <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
         
               <div class="form-group col-sm-4">
                	<span><bean:message key="micromedicion.fontanero"/>:</span>
					<logic:present name="checkboxotro4e" scope="session">
						<logic:equal name="checkboxotro4e" scope="session" value="0">
							<html:select disabled="true" style="width:100%" property="fontanero4e" styleClass="input">
								<html:options collection="tecnicosNameInsert" property="key" labelProperty="value"/>
							</html:select>
						</logic:equal>
						<logic:notEqual name="checkboxotro4e" scope="session" value="0">
							<html:select disabled="true" style="width:100%" property="fontanero4e" styleClass="input">
								<html:options collection="tecnicosNameInsert" property="key" labelProperty="value"/>
							</html:select>
						</logic:notEqual>
		 			</logic:present>
					 <logic:notPresent name="checkboxotro4e" scope="session">
						<html:select disabled="true" style="width:100%" property="fontanero4e" styleClass="input">
							<html:options collection="tecnicosNameInsert" property="key" labelProperty="value"/>
						</html:select>
					 </logic:notPresent>
				</div>
				<div class="form-group col-sm-4">
                		<span><bean:message key="micromedicion.otro"/>:</span>
					<html:checkbox disabled="true" onclick="actNomina(this.form)" property="otro4e" value="1"/>
				</div>
            </logic:notEqual>
            </div>
		   <%--<tr>
			   <td class="headerTable" align="right"><bean:message key="micromedicion.nomina"/>:</td>
			   <td colspan="2" align="left"><html:text style="width:99%" styleClass="input" property="nomina4e" onkeypress="onEnterNomina(this.form,this.name);"/></td>
     	   </tr>
		   <tr>
			   <td class="headerTable" align="right"><bean:message key="micromedicion.nomEmpleado"/>:</td>
			   <td colspan="2" align="left" class="fieldDis" id="empview">
               <logic:present name="empleadoview"><bean:write name="empleadoview"/></logic:present>
              </td>
     	   </tr> --%>
     	   <div class="form-group col-sm-12">
     	   <logic:present name="checkboxotro4e" scope="session">
           		<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
					<logic:equal name="checkboxotro4e" scope="session" value="0">
						<div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.nomina"/>:</span>
                            <html:text disabled="true" style="width:100%" styleClass="inputDis" property="nomina4e" onkeypress="return onEnterNomina(event, this.form,this.name);" />
                         </div>
					</logic:equal>
					<logic:notEqual name="checkboxotro4e" scope="session" value="0">
                        <div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.nomina"/>:</span>
                            <html:text style="width:100%" styleClass="input" property="nomina4e" onkeyup="borraNomEmp(this.form,this.name)" onkeypress="return onEnterNomina(event, this.form,this.name);" />
                        </div>
					</logic:notEqual>
                </logic:equal>
                <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
		  			<logic:equal name="checkboxotro4e" scope="session" value="0">
						<div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.nomina"/>:</span>
		                    <html:text disabled="true" style="width:100%" styleClass="inputDis" property="nomina4e" onkeypress="return onEnterNomina(event, this.form,this.name);" />
		                 </div>
					</logic:equal>
					<logic:notEqual name="checkboxotro4e" scope="session" value="0">
		                 <div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.nomina"/>:</span>
		                    <html:text disabled="true" style="width:100%" styleClass="inputDis" property="nomina4e" onkeyup="borraNomEmp(this.form,this.name)" onkeypress="return onEnterNomina(event, this.form,this.name);" />
		                 </div>
					</logic:notEqual>
                </logic:notEqual>
		   </logic:present>
		   
		   <logic:notPresent name="checkboxotro4e" scope="session">
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.nomina"/>:</span>
			   		<html:text disabled="true" style="width:100%" styleClass="inputDis" property="nomina4e" onkeypress="return onEnterNomina(event, this.form,this.name);" />
			   	</div>
		   </logic:notPresent>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.nomEmpleado"/>:</span>
				<logic:present name="empleadoview">
					<div style="width:100%" id="empview"><bean:write name="empleadoview"/></div>
            	</logic:present>
			</div>
			<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
			 	<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.resultado"/>:</span>
	                <html:select styleClass="input" property="result4e" style="width:100%">
	                      <html:options collection="catresultsM" property="resId"labelProperty="resDescription"/>
	                </html:select>
	         	</div>
           </logic:equal>
           <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
          	<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.resultado"/>:</span>
           	   	<html:select disabled="true" styleClass="input" property="result4e" style="width:100%">
               		<html:options collection="catresultsM" property="resId" labelProperty="resDescription"/>
              	</html:select>
            </div>
           </logic:notEqual>
           </div>
		   <%--<logic:present name="empleadoview" >
				<logic:equal value="" name="empleadoview">
					<tr>
						<td class="headerTable" align="right"><bean:message key="micromedicion.nomina"/>:</td>
						<td colspan="2" align="left"><html:text style="width:99%" styleClass="inputDis" property="nomina4e"/></td>
					</tr>
					<tr>
						<td class="headerTable" align="right"><bean:message key="micromedicion.nomEmpleado"/>:</td>
						<td colspan="2" align="left" class="fieldDis"><bean:write name="empleadoview"/></td>
					</tr>
				</logic:equal>
				<logic:notEqual value="" name="empleadoview">
					<tr>
						<td class="headerTable" align="right"><bean:message key="micromedicion.nomina"/>:</td>
						<td colspan="2" align="left"><html:text style="width:99%" styleClass="input" property="nomina4e" onkeypress="onEnterNomina(this.form,this.name);"/></td>
					</tr>
					<tr>
						<td class="headerTable" align="right"><bean:message key="micromedicion.nomEmpleado"/>:</td>
						<td colspan="2" align="left" class="fieldDis"><bean:write name="empleadoview"/></td>
					</tr>
				</logic:notEqual>
		  </logic:present>
		  <logic:notPresent name="empleadoview" >
					<tr>
						<td class="headerTable" align="right"><bean:message key="micromedicion.nomina"/>:</td>
						<td colspan="2" align="left"><html:text style="width:99%" styleClass="inputDis" property="nomina4e"/></td>
					</tr>
					<tr>
						<td class="headerTable" align="right"><bean:message key="micromedicion.nomEmpleado"/>:</td>
						<td colspan="2" align="left" class="fieldDis"><bean:write name="empleadoview"/></td>
					</tr>
		  </logic:notPresent>--%>
		   <div class="form-group col-sm-12">
		  	<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
		      <div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.fechaCondicionamiento"/>:</span>
	                <html:checkbox onclick="actMotivo(this.form)" property="condicionamiento4e" value="1"/>
	          </div>
	        </logic:equal>
	        <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
	        	<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.fechaCondicionamiento"/>:</span>
	                <html:checkbox disabled="true" onclick="actMotivo(this.form)" property="condicionamiento4e" value="1"/>
	            </div>
	        </logic:notEqual>
	        <logic:present name="checkboxcondicionamiento4e" scope="session">
            	<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
					<logic:equal name="checkboxcondicionamiento4e" scope="session" value="0">
						<div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.motivo"/>:</span>
							<html:select style="width:100%" disabled="true" property="motivo4e" styleClass="input">
								<html:options  collection="catobspred.OBSIDUP" property="obsId" labelProperty="obsDescription"/>
							</html:select>
						</div>
					</logic:equal>
					<logic:notEqual name="checkboxcondicionamiento4e" scope="session" value="0">
						<div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.motivo"/>:</span>
							<html:select style="width:100%" property="motivo4e" styleClass="input">
								<html:options  collection="catobspred.OBSIDUP" property="obsId" labelProperty="obsDescription"/>
							</html:select>
						</div>
					</logic:notEqual>
               </logic:equal>
               <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
               		<logic:equal name="checkboxcondicionamiento4e" scope="session" value="0">
                    	<div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.motivo"/>:</span>
							<html:select  style="width:100%" disabled="true" property="motivo4e" styleClass="input">
								<html:options   collection="catobspred.OBSIDUP" property="obsId" labelProperty="obsDescription"/>
							</html:select>
						</div>
					</logic:equal>
					<logic:notEqual name="checkboxcondicionamiento4e" scope="session" value="0">
						<div class="form-group col-sm-4">
							<span><bean:message key="micromedicion.motivo"/>:</span>
							<html:select disabled="true" style="width:100%" property="motivo4e" styleClass="input">
								<html:options  collection="catobspred.OBSIDUP" property="obsId" labelProperty="obsDescription"/>
							</html:select>
						</div>
					</logic:notEqual>
             	</logic:notEqual>
	         </logic:present>
	      
           <logic:notPresent name="checkboxcondicionamiento4e" scope="session">
				<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.motivo"/>:</span>
					<html:select style="width:100%" disabled="true" property="motivo4e" styleClass="input">
							<html:options  collection="catobspred.OBSIDUP" property="obsId" labelProperty="obsDescription"/>
					</html:select>
				</div>
			</logic:notPresent>
            <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
               	<div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.promedioSugerido"/>:</span>
                       <html:text maxlength="15" style="width:100%" styleClass="input" property="promsug4e" onkeypress="return falseEnter(event);"/>
                   </div>
                   </div>
                   <div class="form-group col-sm-12">
                   <div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.consumoFijoSugerido"/>:</span>
                       <html:text maxlength="15" style="width:100%" styleClass="input" property="promfijo4e" onkeypress="return falseEnter(event);"/>
                  </div>
            </logic:equal>
            <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                 <div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.promedioSugerido"/>:</span>
                    <html:text disabled="true" maxlength="15" style="width:100%" styleClass="inputDis" property="promsug4e"/>
                </div>
                </div>
                <div class="form-group col-sm-12">
                <div class="form-group col-sm-4">
					<span><bean:message key="micromedicion.consumoFijoSugerido"/>:</span>
                    <html:text disabled="true" maxlength="15" style="width:100%" styleClass="inputDis" property="promfijo4e"/>
            	</div>
            </logic:notEqual>
           </div>
           </div>
           </div>
           <div class="panel panel-default">
			<div class="panel-heading" align="center" style="font-weight:bold">
				<span><bean:message key="micromedicion.medidores"/></span>
			</div>
			<div class="panel-body">
		<div class="form-group col-sm-6">
			 <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
			 	<div class="form-group col-sm-12">
					<span><bean:message key="micromedicion.lectura"/>:</span>
                    <html:text maxlength="15" style="width:100%" onkeypress="return valNumeros(event, this.value);" styleClass="input" property="lecturaRet4e"/>
                </div>
            </logic:equal>
            <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
            	<div class="form-group col-sm-12">
					<span><bean:message key="micromedicion.lectura"/>:</span>
                    <html:text disabled="true" maxlength="15" style="width:100%"  styleClass="inputDis" property="lecturaRet4e"/>
                </div>
            </logic:notEqual>
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.retirado"/>:</span>
				<div class="form-group col-xs-12" style=" padding: 0;">
					<div class="form-group col-xs-9" style=" padding: 0;">
						<div style="width:100%" id="medidorretirado"> <bean:write name="metersview" property="metId"/></div>
					</div>
					<div class="form-group col-xs-3" align="right" style=" padding: 0;">
						<logic:empty name="micromedicionview" property="titular">	
							<button class="boton"  disabled="true" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-search"></span></button>
						</logic:empty>
						<logic:notEmpty name="micromedicionview" property="titular">
							<logic:equal value=""  name="metersview" property="metId">
								<button class="boton"  disabled="true" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-search"></span></button>
							</logic:equal>
							<logic:notEqual value=""  name="metersview" property="metId">
								<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
									<button name="botRetMed"  class="boton" onclick="fBtnEncuentraMedidorR(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar"><span class="glyphicon glyphicon-search"></span></button>
								</logic:equal>
								<logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
									<button class="boton"  disabled="true"><span class="glyphicon glyphicon-search"></span></button>
								</logic:notEqual>
							</logic:notEqual>
						</logic:notEmpty>
					</div>
				</div>
			</div>
		
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.marca"/>:</span>
				<div style="width:100%" id="marcamedidorretirado"><bean:write name="metersview" property="mbrDescription"/></div>
			</div>
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.diametro"/>:</span>
				<div style="width:100%" id="diametromedidorretirado"><bean:write name="metersview" property="dmtDescription"/></div>
			</div>
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.tipo"/>:</span>
				<div style="width:100%" id="tipomedidorretirado"><bean:write name="metersview" property="outMtypDescription"/></div>
			</div>
		
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.statusActual"/>:</span>
				<div style="width:100%" id="estatusactualmedidorretirado"><bean:write name="metersview" property="mtsDescription"/></div>
			</div>
		
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.statusDestino"/>:</span>
				<logic:empty name="metersview" property="metId">
					<logic:equal value="<%=com.tecmty.Constants.JOB_DESCRIPTION_PRUEBAS%>" name="micromedicionview" property="jobDescription">
						<html:select value="<%=String.valueOf(com.tecmty.Constants.MET_STATUS_PRUEBAS)%>" style="width:100%" property="estatusRetCombo4e" styleClass="input" disabled="true">
						<html:options collection="estatusMedRetirados" property="key" labelProperty="value"/></html:select>
					</logic:equal>
					<logic:notEqual value="<%=com.tecmty.Constants.JOB_DESCRIPTION_PRUEBAS%>" name="micromedicionview" property="jobDescription">
						<html:select style="width:100%" property="estatusRetCombo4e" styleClass="input" disabled="true">
						<html:options collection="estatusMedRetirados" property="key" labelProperty="value"/></html:select>
					</logic:notEqual>
				</logic:empty>
				<logic:notEmpty name="metersview" property="metId">
					<logic:equal value="<%=com.tecmty.Constants.JOB_DESCRIPTION_PRUEBAS%>" name="micromedicionview" property="jobDescription">
						<html:select value="<%=String.valueOf(com.tecmty.Constants.MET_STATUS_PRUEBAS)%>" style="width:100%" property="estatusRetCombo4e" styleClass="input" disabled="true">
						<html:options collection="estatusMedRetirados" property="key" labelProperty="value"/></html:select>
					</logic:equal>
					<logic:notEqual value="<%=com.tecmty.Constants.JOB_DESCRIPTION_PRUEBAS%>" name="micromedicionview" property="jobDescription">
						<logic:equal value="<%=com.tecmty.Constants.JOB_DESCRIPTION_PRUEBAS%>" name="metersview" property="mtsDescription">
						<html:select value="-1" style="width:100%" property="estatusRetCombo4e" styleClass="input" disabled="true">
						</html:select>
						</logic:equal>
						<logic:notEqual value="<%=com.tecmty.Constants.JOB_DESCRIPTION_PRUEBAS%>" name="metersview" property="mtsDescription">
                             <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                                 <logic:equal value="<%=String.valueOf(com.tecmty.Constants.JOB_FLAG_NORETNOINS)%>" name="metersview" property="jobFlag">
                                     <!--<script>alert('AKIII' + '<%=String.valueOf(com.tecmty.Constants.JOB_FLAG_NORETNOINS)%>'+'<bean:write name="metersview" property="jobFlag"/>');</script>-->
                                     <html:select disabled="true" style="width:100%" property="estatusRetCombo4e" styleClass="input">
                                     <html:options collection="estatusMedRetirados" property="key" labelProperty="value"/></html:select>
                                 </logic:equal>
                                 <logic:notEqual value="<%=String.valueOf(com.tecmty.Constants.JOB_FLAG_NORETNOINS)%>" name="metersview" property="jobFlag">
                                     <!--<script>alert('normal');</script>-->
                                     <html:select style="width:100%" property="estatusRetCombo4e" styleClass="input">
                                     <html:options collection="estatusMedRetirados" property="key" labelProperty="value"/></html:select>
                                 </logic:notEqual>
                             </logic:equal>
                             <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                                 <html:select disabled="true" style="width:100%" property="estatusRetCombo4e" styleClass="input">
                                 <html:options collection="estatusMedRetirados" property="key" labelProperty="value"/></html:select>
                             </logic:notEqual>
						</logic:notEqual>
					</logic:notEqual>
				</logic:notEmpty>
			</div>
		</div>
		<div class="form-group col-sm-6">
			<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
            	<div class="form-group col-sm-12">
					<span><bean:message key="micromedicion.lectura"/>:</span>
	                <html:text maxlength="15" style="width:100%" onkeypress="return valNumeros(event, this.value);"  styleClass="input" property="lecturaIns4e"/>
                </div>
        	</logic:equal>
        	<logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
            	<div class="form-group col-sm-12">
					<span><bean:message key="micromedicion.lectura"/>:</span>
                	<html:text disabled="true" maxlength="15" style="width:100%"  styleClass="inputDis" property="lecturaIns4e"/>
        		</div>
        	</logic:notEqual>
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.instalado"/>:</span>
				<div class="form-group col-xs-12" style=" padding: 0;">
					<div class="form-group col-xs-9" style=" padding: 0;">
						<div style="width:100%" id="medidorinstalado"><bean:write name="metersview" property="metIdIns"/></div>
					</div>
					<div class="form-group col-xs-3" align="right" style=" padding: 0;">
					<logic:empty name="micromedicionview" property="titular">
	                	<button name="botInsMed"  class="boton" disabled="true"><span class="glyphicon glyphicon-search"></span></button>
	               	</logic:empty>
	                <logic:notEmpty name="micromedicionview" property="titular">
	                        <logic:present name="micromedicion.editaInstalacion" scope="request">
	                                <logic:equal value="1" name="micromedicion.editaInstalacion" scope="request">
	                                    <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
	                                        <button name="botInsMed"   class="boton" onclick="fBtnEncuentraMedidorI(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar1"><span class="glyphicon glyphicon-search"></span></button>
	                                    </logic:equal>
	                                    <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
	                                        <button name="botInsMed" class="boton"  onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" disabled="true" onclick="fBtnEncuentraMedidorI(document.forms[0],this.name);"><span class="glyphicon glyphicon-search"></span></button>
	                                    </logic:notEqual>
	                                </logic:equal>
	                                <logic:notEqual value="1" name="micromedicion.editaInstalacion" scope="request">
	                                    <button onmouseover="fActivo(this.firstChild);"  onmouseout="fInactivo(this.firstChild);" name="botInsMed" class="boton" disabled="true" onclick="fBtnEncuentraMedidorI(document.forms[0],this.name);"><span class="glyphicon glyphicon-search"></span></button>
	                                </logic:notEqual>
	                        </logic:present>
	                        <logic:notPresent name="micromedicion.editaInstalacion" scope="request">
	                                <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
	                                        <button  name="botInsMed" class="boton"  onclick="fBtnEncuentraMedidorI(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar2"><span class="glyphicon glyphicon-search"></span></button>
	                                    </logic:equal>
	                                    <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
	                                       <button onmouseover="fActivo(this.firstChild);"  onmouseout="fInactivo(this.firstChild);" name="botInsMed" class="boton" disabled="true" onclick="fBtnEncuentraMedidorI(document.forms[0],this.name);"><span class="glyphicon glyphicon-search"></span></button>
	                                    </logic:notEqual>
	                        </logic:notPresent>
	                </logic:notEmpty>
	             </div>
	           </div>
			</div>
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.marca"/>:</span>
				<div style="width:100%" id="marcamedidorinstalado"><bean:write name="metersview" property="mbrDescriptionIns"/></div>
			</div>
		
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.diametro"/>:</span>
				<div style="width:100%" id="diametromedidorinstalado"><bean:write name="metersview" property="dmtDescriptionIns"/></div>
			</div>
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.tipo"/>:</span>
				<div style="width:100%" id="tipomedidorinstalado"><bean:write name="metersview" property="insMtypDescription"/></div>
			</div>
		
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.statusActual"/>:</span>
				<div style="width:100%" id="estatusactualmedidorinstalado"><bean:write name="metersview" property="mtsDescriptionIns"/></div>
			</div>
		
			<div class="form-group col-sm-12">
				<span><bean:message key="micromedicion.statusDestino"/>:</span>
				<logic:empty name="metersview" property="metIdIns">
					<html:select style="width:100%" property="estatusInsCombo4e" styleClass="input" disabled="true">
					<html:options collection="estatusMedInstalados" property="key" labelProperty="value"/></html:select>
				</logic:empty>
				<logic:notEmpty name="metersview" property="metIdIns">
					<html:select style="width:100%" property="estatusInsCombo4e" styleClass="input">
					<html:options collection="estatusMedInstalados" property="key" labelProperty="value"/></html:select>
				</logic:notEmpty>
			</div>
		</div>
		</div>
		</div>
		<div class="panel panel-default">
			<div class="panel-heading" align="center" style="font-weight:bold">
				<span><bean:message key="micromedicion.observaciones"/></span>
			</div>
			<div class="panel-body">
			<div class="form-group col-sm-12">
				
   				<html:textarea styleClass="input" style="width:100%" property="observaciones4e" rows="5"/>
   			</div>
   			</div>
   		</div>
   		<div class="form-group col-sm-12" align="right">
			</br>
			</br>
		</div>
			<div class="form-group col-sm-12" align="right">
				<logic:notEmpty name="micromedicionview" property="titular">
					<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
						<button name="botonOtrosCargos" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAhorradores(this.form)" data-toggle="tooltip" title="Otros Cargos"><span class="glyphicon glyphicon-usd"></span></button>
			            <button  name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="return fBtnGuardarResultadoMicromedicion(this.form,'<bean:write name="metersview" property="mtsDescriptionIns"/>','<bean:write name="micromedicionview" property="status"/>','<%=com.tecmty.Constants.MTS_STATUS_PRUEBAS%>','<%=com.tecmty.Constants.MTS_STATUS_INSTALADO%>','<%=com.tecmty.Constants.JOBID_INSTALA_MED%>','<%=com.tecmty.Constants.MTS_STATUS_BAJA%>','<%=com.tecmty.Constants.MTS_STATUS_REPARACION%>','<%=com.tecmty.Constants.JOBID_OBSERVACIONES%>');" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
			        </logic:equal>
					<logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
			            <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.TERMINADA%>">
							<button  name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnGuardarResultadoMicromedicion(this.form,'<bean:write name="metersview" property="mtsDescriptionIns"/>','<bean:write name="micromedicionview" property="status"/>','<%=com.tecmty.Constants.MTS_STATUS_PRUEBAS%>','<%=com.tecmty.Constants.MTS_STATUS_INSTALADO%>','<%=com.tecmty.Constants.JOBID_INSTALA_MED%>','<%=com.tecmty.Constants.MTS_STATUS_BAJA%>','<%=com.tecmty.Constants.MTS_STATUS_REPARACION%>','<%=com.tecmty.Constants.JOBID_OBSERVACIONES%>')" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
			            </logic:equal>
			            <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.TERMINADA%>">
			                  <button disabled="true" name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton"><span class="glyphicon glyphicon-floppy-disk"></span></button>
			            </logic:notEqual>
			            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true"><span class="glyphicon glyphicon-usd"></span></button>
					</logic:notEqual>
				</logic:notEmpty>
				<logic:empty name="micromedicionview" property="titular">
					<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true"><span class="glyphicon glyphicon-usd"></span></button>
			        <button disabled="true" name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton"><span class="glyphicon glyphicon-floppy-disk"></span></button>
				</logic:empty>
				<button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelarRM(this.form)" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
			</div>
		</div>
	</div>
</div>
</div>
</logic:equal>
<logic:equal name="micromedicionForm" property="axn" value="self.view">
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="micromedicion.detallemicromedicion"/></strong></h2>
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
		<div class="box-body"   >
<div class="panel-group">
    <div class="panel panel-default">
     <div class="panel-body">
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4">
				<span><bean:message key="micromedicion.notm"/>:</span>
        		<div style="width:100%"><bean:write name="micromedicionview" property="micId"/></div>
        	</div>
    		<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.origen"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="deptName"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.cuenta"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accId"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.titular"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="titular"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.fechaInstalacion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="instalationDateString"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.consumoPromedio"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="averageConsumption">
					<div style="width:100%"><bean:write name="micromedicionview" property="averageConsumption"/></div>
				</logic:notEqual>
			</div>
		</div>
		 <div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.lecturaAnterior"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="m2LectLecture">
					<div style="width:100%"><bean:write name="micromedicionview" property="m2LectLecture"/></div>
				</logic:notEqual>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.mesesAdeudo"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="dueMonths"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.anomalia"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="anmDescription"/></div>
			</div>
		</div>
		 <div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.trabajo"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="jobDescription"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.fechaCreacion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="createdDateTimeString"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.localizacion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="localization"/></div>
			</div>
		</div>
		 <div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.direccion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="adress"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.fechaLectura"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="lectDateString"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.medidor"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accMetId"/></div>
			</div>
		</div>
		 <div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.marca"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accMbrDescription"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.diametro"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accDmt"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.tipomedidor"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="accMtypDescription"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.lecturaActual"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="m1LectLecture">
					<div style="width:100%"><bean:write name="micromedicionview" property="m1LectLecture"/></div>
				</logic:notEqual>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.tarifaUsuario"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="trfDescription"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.estatus"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="status"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.fechaCaptura"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="captureDateString"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.fechaRealizacion"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="executionDateString"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.fontanero"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="fontanero"/></div>
			</div>
		</div>
		<div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.resultado"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="resDescription"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.fechaCondicionamiento"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="conditioningDateString"/></div>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.motivo"/>:</span>
				<div style="width:100%"><bean:write name="micromedicionview" property="motivo"/></div>
			</div>
		</div>
		 <div class="form-group col-sm-12">
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.promedioSugerido"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="averageSuggested">
			   		<div style="width:100%"><bean:write name="micromedicionview" property="averageSuggested"/></div>
			   	</logic:notEqual>
			</div>
			<div class="form-group col-sm-4" >
				<span><bean:message key="micromedicion.consumoFijoSugerido"/>:</span>
				<logic:notEqual value="0" name="micromedicionview" property="fixConsumption">
			   		<div style="width:100%"><bean:write name="micromedicionview" property="fixConsumption"/></div>
			   	</logic:notEqual>
			</div>
		</div>
		</div>
		</div>
		<div class="panel panel-default">
			<div class="panel-heading" align="center" style="font-weight:bold">
					<span>Medidores</span>
			</div>
			 <div class="panel-body">
				 <div class="form-group col-sm-12">
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.lectura"/>:</span>
						<logic:notEqual value="0" name="micromedicionview" property="lectureMeterOut">
							<div style="width:100%"><bean:write name="micromedicionview" property="lectureMeterOut"/></div>
						</logic:notEqual>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.retirado"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="meterOut"/></div>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.marca"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="outMbrDescription"/></div>
					</div>
				</div>
				<div class="form-group col-sm-12">
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.diametro"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="dmtDescriptionOut"/></div>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.tipo"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="outMtypDescription"/></div>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.status"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="mtsDescriptionOut"/></div>
					</div>
				</div>
				<div class="form-group col-sm-12">
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.lectura"/>:</span>
						<logic:notEqual value="0" name="micromedicionview" property="lectureMeterIns">
							<div style="width:100%"><bean:write name="micromedicionview" property="lectureMeterIns"/></div>
						</logic:notEqual>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.instalado"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="meterIns"/></div>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.marca"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="insMbrDescription"/></div>
					</div>
				</div>
				<div class="form-group col-sm-12">
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.diametro"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="dmtDescriptionInsDet"/></div>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.tipo"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="insMtypDescription"/></div>
					</div>
					<div class="form-group col-sm-4" >
						<span><bean:message key="micromedicion.status"/>:</span>
						<div style="width:100%"><bean:write name="micromedicionview" property="mtsDescriptionIns"/></div>
					</div>
				</div>
			</div>
		</div>
		<div class="panel panel-default">
			<div class="panel-heading" align="center" style="font-weight:bold">
					<span><bean:message key="micromedicion.observaciones"/></span>
			</div>
			<div class="panel-body">
				<bean:write name="micromedicionview" property="comments"/>
			</div>
		</div>
		<div class="form-group col-sm-12" align="right">
			</br>
			</br>
		</div>
			<div class="form-group col-sm-12" align="right">
				<logic:notPresent name="regresaAclaraciones" scope="request">
					<logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
				        <button class="boton" onclick="fBtnEditarSelf(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Editar"><span class="glyphicon glyphicon-edit"></span></button>
					</logic:equal>
			        <logic:notEqual name="micromedicionview" property="status" value="<%=com.tecmty.Constants.EN_CAMPO%>">
			            <logic:equal name="micromedicionview" property="status" value="<%=com.tecmty.Constants.TERMINADA%>">
			                <button class="boton" onclick="fBtnEditarSelf(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Editar"><span class="glyphicon glyphicon-edit"></span></button>
			            </logic:equal>
			        </logic:notEqual>
        			<button onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="imprimirDetalle(this.form, '<bean:write name="micromedicionview" property="status"/>')" data-toggle="tooltip" title="Imprimir"><span class="glyphicon glyphicon-print"></span></button>
					<button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelarAlta(this.form)" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
	    		</logic:notPresent>
			    <logic:present name="regresaAclaraciones" scope="request">
			        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick=" fBuscaCuentaAclaracion(this.form, 'lecturasView' , this.form.accId4e.value)" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
			    </logic:present>
		   </div>
		   </div>
  		</div>
	</div>
</div>
</logic:equal>
		
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
<br>
<!--aqui terminan los resultados-->
<logic:present name="micromedicion.micromedicionerror" scope="request">
    <table align="center">
    <tr>
        <td align="center" class="errorMessage">
            <bean:message key="micromedicion.micromedicionerror"/>
        </td>
    </tr>
    </table>
    <br>
</logic:present>
<logic:present name="viewEdit" scope="request">
    <script>
        validaJobFlag(document.forms[0]);
    </script>
</logic:present>
</html:form>
