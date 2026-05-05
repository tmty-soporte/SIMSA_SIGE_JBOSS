<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.CobrosForm"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
<head>

    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="X-UA-Compatible" content="IE=7.5">
    <title><bean:message key="cobros.tipoPago"/></title>
    <!-- <link rel="stylesheet" type="text/css" href="css/styles.css"> -->
    <link rel="stylesheet" type="text/css" href="css/calendar.css">
    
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
    
    
    <script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
    <script type="text/javascript" src="js/jquery.js" type="text/javascript"></script>
    
    <script language="javaScript" src="js/general.js" type="text/javascript"></script>
    <script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
    <script language="javaScript" src="js/cobros.js" type="text/javascript"></script>
    <script language="javaScript" src="js/calendar.js" type="text/javascript"></script>
    
    <!-- datetimepicker -->
    <script src="js/moment.js"></script>
    <script type="text/javascript" src="js/es.js"></script>
    <script src="js/transition.js"></script>
    <script src="js/collapse.js"></script>
    <script src="js/bootstrap-datetimepicker.min.js"></script>
    <link rel="stylesheet" type="text/css" href="js/bootstrap/bootstrap-datetimepicker.min.css">
    
<script type="text/javascript">
    jQuery(document).ready(function($){
		        $('.datetimepicker1').datetimepicker({
		            format:'DD/MM/YYYY', 
		            ignoreReadonly:true
		        });
                    });
</script>

</head>
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)"  onkeydown="return hotkeyTipoPago(event, document.forms[0] );">
<!-- <body class="popupCobros" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0);" onkeydown="return hotkeyTipoPago(event, document.forms[0] );"> -->
<!-- <body class="popupCobros" onbeforeunload="muestraMsgPopUp();" onload="ocultaMsgPopUp(); fLoadTipoPago( document.forms[0] );" onkeydown="return hotkeyTipoPago(event, document.forms[0] );"> -->
<div id="msg" style="visibility: hidden">
</div>
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/cobros.do">
<html:hidden property="axn"/>
<html:hidden property="minimoPagar"/>
<html:hidden property="totalPagar"/>
<html:hidden property="pagoParcial"/>
<html:hidden property="amount"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="periodoPago"/>
<html:hidden property="montoEfectivo"/>
<html:hidden property="montoTarjeta"/>
<html:hidden property="montoCheque"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="aplazoVencido"/>
<html:hidden property="payingAccountOption" />
<html:hidden property="cheque" value="" />
<html:hidden property="tarjeta" value="" />
<html:hidden property="bankIdCheque" />
<html:hidden property="voucher" />
<html:hidden property="ccheques" />
<html:hidden property="bankIdTarjeta" />
<html:hidden property="montoTotal"/>

<div class="col-xs-12 col-centered ">
		<h2 class="text-center"><strong> Total a Pagar </strong></h2>		    
	</div>
	<div class="col-xs-12 col-centered">
		<div class="box box-default">
			<div class="box-body">  
                    
                                <div class="form-group col-sm-12 col-centered">
					<div class="form-group col-sm-12 ">
						<h2 class="text-center" style="font-size:72px;">
                                                    <strong><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency" pattern="$#,##0.00" >
                                                        <bean:write name="totalPagar" /></fmt:formatNumber>
                                                    </strong></h2>
					</div>
				</div>
                                                  
                                         <div class="form-group col-sm-12">
                                            <div class="form-group col-sm-4">
                                                <span><bean:message key="cobros.fecha"/></span>
                                                <div class="input-group date datetimepicker1" style="width: 100%">
                                                    <html:text styleClass="input" style="width:100%;" onchange="fCalculaDias(this.form)" property="fecha" readonly="true"/>
                                                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                               </div>
                                            </div>
                                                  
                                            <div class="form-group col-sm-4">
                                                    <span>Monto</span>
                                                        <div id="efecs" style="width: 100%">
                                                            <html:text styleClass="input" style="width:100%;" property="efectivo" onkeydown="fResetCambio(event, this.form);"
                                                               onkeypress="return fvalidaCampos(event, this.form);" maxlength="12"/>
                                                      </div>
                                            </div>
                                              <div class="form-group col-sm-4">
                                                    <span>Tipo de Pago:</span>
                                                        <div id="store" style="width: 100%">
                                                            <html:select style="width:100%;" styleClass="input" property="payTypeId" onchange="selectComboPayType(this.form)">
                                                                <html:options collection="Pay.PAYTYPE" property="key" labelProperty="value" />
                                                            </html:select>
                                            </div>  
                                        </div>
                                        
                                         <div class="form-group col-sm-4">
                                                    <span>Banco:</span>
                                                        <div id="store" style="width: 100%">
                                                            <html:select style="width:100%;" styleClass="input" property="storeId">
                                                                <html:options collection="StoresCE.STOREID" property="storeId" labelProperty="storeDescription"/>
                                                            </html:select>
                                            </div>  
                                        </div>
                                        
                                         <div class="form-group col-sm-4">
                                                    <span>Número de operación (Opcional):</span>
                                                        <div id="store" style="width: 100%">
                                                            <html:text styleClass="input" style="width:100%;" property="operationNumber"
                                                              onkeypress="return fvalidaCampos(event, this.form);" maxlength="10"/>
                                            </div>  
                                        </div>
                                        <div class="form-group col-sm-4">
                                                    <span>Cuenta Ordenante (Opcional):</span>
                                                        <div id="store" style="width: 100%">
                                                            <html:text styleClass="inputDis" style="width:100%;" disabled="true" property="payingAccount"
                                                                onkeypress="return fvalidaCampos(event, this.form);" maxlength="10"/>
                                                </div>  
                                        </div>
                                       
                                   <div colspan="2" nowrap="nowrap" class="fieldDisSubtotal"align="center" id="camb">&nbsp;</div>
                                 
                                 <div class="form-group col-sm-4" >
                                                    <span>Abono:</span>
                                                        <div id="abon" >
                                                            <html:text style="width:100%;" disabled="true" styleClass="inputDis" property="abono"
                                                                onkeypress="return fvalidaCampos(event, this.form);" onkeydown="fResetAbono(event, this.form);" maxlength="12"/>
                                                </div>  
                                        </div>
                                        
                    <div class="form-group col-sm-12" align="right">
					 <button name="btnPagar"
                                                        class="boton"
                                                        disabled="disabled"
                                                        onmouseover="fActivo(this.firstChild)"
                                                        onmouseout="fInactivo(this.firstChild)"
                                                        onclick="fBtnValidaSaldarCuenta(event, this.form);">
					<span class="glyphicon glyphicon-ok"></span></button>
				</div>
        </div>          
                        <!--aqui terminan los filtros-->
                       <!-- <logic:present name="errorDateCurrent"> 
                            <script type="text/javascript">
                                document.getElementById("msg").style.visibility = "hidden";
                                alert('La fecha de pago no puede ser menor a 10 días ');
                            </script>
                        </logic:present> -->
                        <logic:present name="errorDateCurrents" > 
                          
                                    <div align="center"><span>La fecha de pago no puede ser menor a 10 días</span>
                                    </div>
                                
                            <script type="text/javascript">
                                document.getElementById("msg").style.visibility = "hidden";
                                alert('La fecha de pago no puede ser menor a 10 días ');
                            </script>
                        </logic:present>
                        </div>
		</div>
	</div>
                    </html:form>
              <!--aqui termina el contenido de la pagina-->
        
</body>
		<!-- jQuery 2.2.3 -->
<script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
<!-- Bootstrap 3.3.6 -->
<script src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
<!-- SlimScroll -->
<script src="bootstrap/plugins/slimScroll/jquery.slimscroll.min.js"></script>
<!-- iCheck 1.0.1 -->
<script src="bootstrap/plugins/iCheck/icheck.min.js"></script>
<!-- FastClick -->
<script src="bootstrap/plugins/fastclick/fastclick.js"></script>
<!-- AdminLTE App -->
<script src="bootstrap/dist/js/app.min.js"></script>
</html>
<!--INDNJC :D-->