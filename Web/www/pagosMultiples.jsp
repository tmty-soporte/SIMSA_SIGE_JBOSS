<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         <meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title>Pagos Múltiples</title>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
	<meta http-equiv="X-UA-Compatible" content="IE=edge">
	<meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
	
	<meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
    <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
    <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <!-- Bootstrap 3.3.6 -->
	<link rel="stylesheet"	href="bootstrap/bootstrap/css/bootstrap.min.css">
<!-- Font Awesome -->
	<link rel="stylesheet"	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
<!-- Theme style -->
	<link rel="stylesheet" href="bootstrap/dist/css/AdminLTE.min.css">
	<link rel="stylesheet" href="bootstrap/bootstrap/css/general2.css">
<!-- otras -->
	<link rel="stylesheet" 	href="bootstrap/plugins/select2/select2.min.css">
	<link rel="stylesheet" 	href="bootstrap/dist/css/skins/_all-skins.min.css">
	<link rel="stylesheet" href="bootstrap/plugins/iCheck/all.css">
	
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/cobros.js" type="text/javascript"></script>
<script language="javaScript" src="js/calendar.js" type="text/javascript"></script>
</head>
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0); fLoadCalculadoraCuenta( document.forms[0] );" onkeydown="return hotkeyPagosMultiples(event, document.forms[0] );">
<!-- <body class="skin-TecnoMTY-light popupCobros" onbeforeunload="muestraMsgPopUp()" onload="ocultaMsgPopUp(); fLoadCalculadoraCuenta( document.forms[0] );" onkeydown="return hotkeyPagosMultiples(event, document.forms[0] );"> -->
<!--aqui empieza el contenido de la pagina-->
<div id="msg" style="position:absolute;visibility: hidden">
   <!--  <table width="100%" bordercolor="Gray" cellpadding="0" cellspacing="0" border="0" height="120"><tr >
        <td align="center"><img src="img/cargando.png" alt=""></td>
    </tr></table> -->
</div>
<html:form method="post" action="/cobros.do">
<html:hidden property="axn"/>
<html:hidden property="sumaReset"/>
<html:hidden property="sumaTOTAL"/>
<html:hidden property="tipoCobroPM" value="efectivo"/>
<html:hidden property="token"/>

<div class="col-xs-12 col-centered">
	<div class="box box-default">
	 	<div class="box-body">
			<div class="form-group col-xs-4">
	        	<span><bean:message key="cobros.cuenta"/></span>
            	<html:text styleClass="input"  property="accId4suma" onkeypress="return fOnEnterPagosMultiples( event, this.form );" style="width:100%;"/>
           	</div>
           	<div class="form-group col-xs-12">
		        <table width="100%"  cellspacing="1" class="table table-striped table-bordered dt-responsive nowrap">
		            <tr class="headerGrid">
		                <th><bean:message key="cobros.cuenta"/></th>
		                <th><bean:message key="cobros.nombre"/></th>
		                <th><bean:message key="cobros.dire"/></th>
		                <th><bean:message key="cobros.totalservicio"/></th>
		                <%--<th width="15%"><bean:message key="cobros.totallimp"/></th>
		                <th width="15%"><bean:message key="cobros.totalgral"/></th>--%>
		            </tr>
		            <%	boolean toogle = false;
		            %><logic:present name="sumaCuentas" scope="request"><logic:iterate name="sumaCuentas" id="cuentas" type="com.tecmty.db.bean.PaysVO">
		            <%toogle = !toogle;
		            %><tr>
		                <td class="tableTotalResults<%=toogle?0:1%>"><a href="cobros.do?axn=quitAccountPM&accId4suma=<%=String.valueOf(cuentas.getAccId())%>" ><bean:write name="cuentas" property="accId"/></a></td>
		                <td class="tableTotalResults<%=toogle?0:1%>"><bean:write name="cuentas" property="clienteName"/></td>
		                <td class="tableTotalResults<%=toogle?0:1%>"><bean:write name="cuentas" property="clienteDireccion"/></td>
		                <%--
		                <td align="right"><bean:write name="cuentas" property="totalEmpresa" CAMBIAR EN CASO DE DESCOMENTAR formatKey="cobros.Cantidad"/></td>
		                <td align="right"><bean:write name="cuentas" property="totalLimpieza" CAMBIAR EN CASO DE DESCOMENTAR formatKey="cobros.Cantidad"/></td>
		                <td align="right"><bean:write name="cuentas" property="total" CAMBIAR EN CASO DE DESCOMENTAR formatKey="cobros.Cantidad"/></td>
		                --%>
		                <td class="tableTotalResults<%=toogle?0:1%>"><input style="width:96%;text-align:right;border:0px" name="empresa_<bean:write name="cuentas" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" ><bean:write name="cuentas" property="totalEmpresa"/></fmt:formatNumber>" readonly="true"/></td>
		                <%--
		                <td align="right" class="tableTotalResults<%=toogle?0:1%>" nowrap="true">
		                    <input type="checkbox"  checked="true" onclick="fPagosMultiplesLimpieza(this.name, this.checked, this.form);"  onMouseDown="fNoAction(this.form);" name="cb_<bean:write name="cuentas" property="accId"/>" value="1" ><input style="width:53%;text-align:right;border:0px" name="limp_<bean:write name="cuentas" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<bean:write name="cuentas" property="totalLimpieza" CAMBIAR EN CASO DE DESCOMENTAR formatKey="cobros.Cantidad"/>" readonly="true"/>
		                    <input align="right" style="visibility:hidden" size="1" name="limpieza_<bean:write name="cuentas" property="accId" />"   class="tableResults<%=toogle?0:1%>" value="<bean:write name="cuentas" property="totalLimpieza"/>" readonly="true"/>
		                </td>
		                <td align="center"  class="tableTotalResults<%=toogle?0:1%>"><input style="width:96%;text-align:right;border:0px" name="tot_<bean:write name="cuentas" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<bean:write name="cuentas" property="total" CAMBIAR EN CASO DE DESCOMENTAR formatKey="cobros.Cantidad"/>" readonly="true"/></td>
		                --%>
		            </tr>
		            </logic:iterate></logic:present>
		            <logic:notPresent name="sumaCuentas" scope="request">
		            <tr class="tableResults0"><td colspan="10" class="error" align="center">SIN DATOS A SUMAR<script></script></td></tr></logic:notPresent>
		            <%--<logic:present name="datosEnCaptura" scope="request"><tr align="center" class="tableResults0"><td colspan="11" class="error" align="center"><script> alert('Imposible Guardar<br>No existen Datos Capturados');</script></td></tr></logic:present>--%>
		            <logic:present name="sumaTOTAL" scope="request">
		            <tr align="center" class="headerTable">
		                <td colspan="6">&nbsp;</td>
		            </tr>
		            <tr class="fieldDisSubtotal" style="font-weight:  bold;">
		                <td colspan="3" class="fieldDis" align="center"><%=((java.util.ArrayList)request.getAttribute("sumaCuentas")).size()%> <bean:message key="cobros.recibos"/></td>
		                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sumaTOTAL" property="totalEmpresa" /></fmt:formatNumber></td>
		                <%--<td id="Limpieza"><bean:write name="sumaTOTAL" property="totalLimpieza" CAMBIAR EN CASO DE DESCOMENTAR formatKey="cobros.formatoCantidad"/></td>
		                <td id="Total"><bean:write name="sumaTOTAL" CAMBIAR EN CASO DE DESCOMENTAR property="total" formatKey="cobros.formatoCantidad"/></td>--%>
		            </tr>
		            </logic:present>
		        </table>
		    </div>
        <!--aqui termina el grid de resultados-->
        <div class="form-group col-xs-12">
        <logic:notEmpty name="sumaCuentas">
	        <div class="form-group col-xs-6">
				<div class="form-group col-xs-12" id="tarj" align="center">
					<div style="font-weight:  bold; font-size: 24px;"><span><bean:message key="cobros.tipopago"/>:</span></div>
				</div>
				<div class="form-group col-xs-12" >
					<span><input type="radio" value="efectivo" onMouseDown="fNoAction(this.form);" checked="true" name="tipoPagoMultiple" onclick="fsetTipoCobroPM(event, this.form, this.value)"/><bean:message key="cobros.efectivo"/></span>
				</div>
				<div class="form-group col-xs-12" >
					<span><input type="radio" value="tarjeta" onMouseDown="fNoAction(this.form);" name="tipoPagoMultiple" onclick="fsetTipoCobroPM(event, this.form, this.value)"/><bean:message key="cobros.tarjeta"/></span>
				</div>
				<div class="form-group col-xs-12" >
					<span><input type="radio" value="cheque" onMouseDown="fNoAction(this.form);" name="tipoPagoMultiple" onclick="fsetTipoCobroPM(event, this.form, this.value)"/><bean:message key="cobros.cheque"/></span>
				</div>
				<div class="form-group col-xs-12" align="center" id="cambio" style="font-weight:  bold;font-size:  25px;">&nbsp;
				</div>
			</div>
            <div class="form-group col-xs-6">
            	<div id="tarj">
	             	<div class="form-group col-xs-12" >
	             		<div  class="form-group col-xs-5" style="margin-bottom:1px">
							<span><bean:message key="cobros.efectivo"/> $</span>
						</div>
						<div  class="form-group col-xs-7" style="margin-bottom:1px">
							<html:text styleClass="input" style="width:100%" property="efectivo" onkeypress="return fvalidaCamposPM(event, document.forms[0]);" onkeydown="fResetPM(event, document.forms[0]);" maxlength="12"/>
						</div>
					</div>
				</div>
				<%-- Tabla de Tarjeta --%>
				<div id="tarj">
					<div class="form-group col-xs-12" id="tablaEfectivo">
						<div  class="form-group col-xs-5" style="margin-bottom:1px">
	                     	<span> <bean:message key="cobros.tarjeta"/> $</span>
	                    </div>
	                    <div  class="form-group col-xs-7" style="margin-bottom:1px">
	                     	<html:text styleClass="inputDis" style="width:100%" disabled="true" property="tarjeta" onkeypress="return fvalidaCamposPM(event, document.forms[0]);" onkeydown="fResetPM(event, document.forms[0]);" onkeyup="fHabilitaTPM(event, document.forms[0]);" maxlength="12"/>
	               		</div>
	               	</div>
	                <div class="form-group col-xs-12">
	                	<div  class="form-group col-xs-5" style="margin-bottom:1px">
	                    	<span><bean:message key="cobros.voucher"/>:</span>
	                    </div>
	                    <div  class="form-group col-xs-7" style="margin-bottom:1px">
	                    	<input type="text" class="inputDis" style="width:100%" name="voucher" disabled="true" onkeydown="fResetPM(event, document.forms[0]);" onkeypress="return fvalidaCamposPM(event, document.forms[0]);" maxlength="30">
	               		</div>
	               </div>
	               <div class="form-group col-xs-12">
	               		<div  class="form-group col-xs-5" style="margin-bottom:1px">
	                    	<span><bean:message key="cobros.banco"/>:</span>
	                    </div>
	                    <div  class="form-group col-xs-7" style="margin-bottom:1px">
		                    <html:select style="width:100%" styleClass="input" property="bankIdTarjeta" disabled="true" onkeypress="return fvalidaCamposPM(event, this.form);">
		                        <html:options collection="Bancos.BANKID" property="bankId" labelProperty="bankDescription"/>
		                    </html:select>
		               </div>
	               </div>
	           </div>
               <%-- Tabla de Cheque --%>
                  <div  id="cheq">
	                  <div class="form-group col-xs-12">
	                  	<div  class="form-group col-xs-5" style="margin-bottom:1px">
	                  		<span><bean:message key="cobros.cheque"/> $</span>
	                  	</div>
	                  	<div  class="form-group col-xs-7" style="margin-bottom:1px">
	                    	<html:text styleClass="inputDis" style="width:100%" disabled="true" property="cheque" onkeypress="return fvalidaCamposPM(event, this.form);" onkeydown="fResetPM(event, this.form)" onkeyup="fHabilitaCPM(event, this.form)" maxlength="12"/>
	                   	</div>
	                 </div>
                   	<div class="form-group col-xs-12">
                   		<div  class="form-group col-xs-5" style="margin-bottom:1px">
                   			<span><bean:message key="cobros.ctacheque"/>:</span>
                   		</div>
                   		<div  class="form-group col-xs-7" style="margin-bottom:1px">
                           <input type="text" class="inputDis" style="width:100%" name="ccheques" disabled="true" onkeydown="fResetPM(event, this.form);" onkeypress="return fvalidaCamposPM(event, this.form);" maxlength="15">
                        </div>
                    </div>
                    <div class="form-group col-xs-12">
                    	<div  class="form-group col-xs-5" style="margin-bottom:1px">
                   			<span><bean:message key="cobros.banco"/>:</span>
                   		</div>
                   		<div  class="form-group col-xs-7" style="margin-bottom:1px">
                            <html:select style="width:100%" styleClass="input" property="bankIdCheque" disabled="true" onkeypress="return fvalidaCamposPM(event, this.form);">
                                <html:options collection="Bancos.BANKID" property="bankId" labelProperty="bankDescription"/>
                            </html:select>
                        </div>
                   </div>
			</div>
		</div>
                        <%--<tr>
<td class="headerTable" align="right">
<bean:message key="cobros.fecha"/>
</td>
<td>
<button onclick="displayCalendar(this.form.fecha, 'dd/mm/yyyy', this); return false;">
<img src="img/iCal.png"/>
</button>
<html:text styleClass="input" style="width:10em"  property="fecha"  readonly="true"/>
</td>
            </tr>--%>
        </logic:notEmpty>
        </div>
        <%--<tr><td colspan="2">&nbsp;</td></tr>--%>
       <div class="form-group col-xs-12" align="right">
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnPagosMultiples(this.form);" data-toggle="tooltip" title="Sumar"><span class="fa fa-calculator"></span></button>
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fReCalculatorPagosMultiples(this.form);" data-toggle="tooltip" title="Nuevo Calculo"><span class="fa fa-undo"></span></button>
                <button name="btnPagar" class="boton" disabled onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fDoMultiplePayments(event, this.form);" data-toggle="tooltip" title="Pagar"><span class="glyphicon glyphicon-ok "></span></button>
            </div>
  		</div>
	</div>
</div>
	

<%--aqui terminan los filtros--%>
</html:form>
<%--aqui termina el contenido de la pagina--%>
</body>
<!-- jQuery 2.2.3 -->
<script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
<!-- Bootstrap 3.3.6 -->
<script src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
<!-- SlimScroll -->
<script src="bootstrap/plugins/slimScroll/jquery.slimscroll.min.js"></script>
<!-- iCheck 1.0.1 -->
<script src="bootstrap/plugins/iCheck/icheck.min.js"></script>
<!-- FastClick -->
<script src="bootstrap/plugins/fastclick/fastclick.js"></script>
<!-- AdminLTE App -->
<script src="bootstrap/dist/js/app.min.js"></script>
<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
</html>
<!--INDNJC :D-->