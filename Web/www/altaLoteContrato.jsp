<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
    <head>
       <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<meta http-equiv="X-UA-Compatible" content="IE=edge">
		<meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
		 <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
    <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <!-- Bootstrap 3.3.6 -->
<link rel="stylesheet"
	href="bootstrap/bootstrap/css/bootstrap.min.css">
<!-- Font Awesome -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
<!-- Ionicons -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/ionicons/2.0.1/css/ionicons.min.css">
<!-- Theme style -->
<link rel="stylesheet" href="bootstrap/dist/css/AdminLTE.min.css">
<link rel="stylesheet" href="bootstrap/bootstrap/css/general2.css">
<link rel="stylesheet" href="bootstrap/bootstrap/css/lightbox.css">
<link rel="stylesheet"
	href="bootstrap/plugins/daterangepicker/daterangepicker.css">
<!-- Bootstrap Color Picker -->
<link rel="stylesheet"
	href="bootstrap/plugins/colorpicker/bootstrap-colorpicker.min.css">
<link rel="stylesheet"
	href="bootstrap/plugins/timepicker/bootstrap-timepicker.min.css">
<link rel="stylesheet"
	href="bootstrap/plugins/select2/select2.min.css">
<link rel="stylesheet"
	href="bootstrap/dist/css/skins/_all-skins.min.css">
<link rel="stylesheet" href="bootstrap/plugins/iCheck/all.css">
	
	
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
<!-- AdminLTE for demo purposes -->
<script src="bootstrap/dist/js/demo.js"></script>
<!-- InputMask -->
<script src="bootstrap/plugins/input-mask/jquery.inputmask.js"></script>
<script
	src="bootstrap/plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
<script
	src="bootstrap/plugins/input-mask/jquery.inputmask.extensions.js"></script>
<!-- date-range-picker -->
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/moment.js/2.11.2/moment.min.js"></script>
	<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
	
		<!-- Google Fonts -->
		<script type="text/javascript" src="js/general.js"></script>
		<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
		<script language="javaScript" src="js/lotesList.js" type="text/javascript"></script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)" >
<!--aqui empieza el contenido de la pagina-->
<html:form method="post" action="/ligarLotes.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="stateStreet4e" styleId="stateStreet4e"/>
<html:hidden property="" styleId="screen" value="1"/>
<html:hidden property="streetId4e" styleId="streetId4e"/>
<script>

</script>
			<div class="col-sm-12 col-centered">
				<h2 class="text-center"><strong><bean:message key="lotes.alta"/></strong></h2>
            </div> 
	        <div class="col-sm-12 col-centered">
	        	<div class="box box-default">
					
					<div class="box-body">
                                        <div class="form-group col-sm-12">
						<div class = "col-sm-12 col-centered">
							<h4 class="text-center"><strong><bean:message key="lotes.direccion"/></strong></h4>
						</div>
						</div>
                                                <div class="form-group col-sm-4">
							<span><bean:message key="lotes.tipoCalle"/></span>
			                <html:select style="width:100%"  styleClass="input" property="tipoCalle4e"><html:options collection="lotesContrato.TIPOCALLEALTA" property="sttId" labelProperty="sttDescription"/>
			               	</html:select>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.calle"/></span>
						<html:text style="width:100%" onblur="fcambiaMayuscula(calle4e)" styleClass="input" property="calle4e" maxlength = "200"/>
						</div>
                                                <div class="form-group col-sm-4">
							<span><bean:message key="lotes.tipoInt"/></span>
							<html:select style="width:100%"  styleClass="input" property="tipoInt4e"><html:options collection="lotesContrato.TIPOINTERIOR" property="citId" labelProperty="citName"/></html:select>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.numext"/></span>
							<html:text style="width:100%" maxlength="5"  styleClass="input" property="numExt4e"/>
							
						</div>
                                                <div class="form-group col-sm-4">
							<span><bean:message key="lotes.numInt"/></span>
							<html:text style="width:100%" maxlength="12" styleClass="input" property="numInt4e"/>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.entreCalles"/></span>
							<html:text styleClass="input" style="width:100%" property="betweenStreets4e"/>
						</div>
						
						
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.colonia"/></span>
							<html:select style="width:100%"  styleClass="input" property="colonia4e" onchange="fGetSubSec(this.form)"><html:options collection="lotesContrato.COLONIAALTA" property="rznId" labelProperty="rznName" /></html:select>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.ciudad"/></span>
							<html:text style="width:100%" maxlength="7"   styleClass="input" property="ciudad4e"/>
						</div>
						<div class="form-group col-sm-2">
							<span><bean:message key="lotes.numCatastral"/></span>
							<html:text style="width:100%"  maxlength="15"  styleClass="input" property="numCatastral4e"/>
						</div>
						<div class="form-group col-sm-2">
							<span><bean:message key="lotes.cp"/></span>
							 <html:text style="width:100%" readonly="true" maxlength="5"   styleClass="inputDis" property="codigoPostal4e"/>
						</div>
						<% boolean toogle = false; %>
                                                <div class= "form-group col-sm-12">
							<div class = "col-sm-12  col-centered">
			 					<h4 class="text-center"><strong><bean:message key="lotes.locationnum"/></strong></h4>
			 				</div>
						</div>
                                                
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.subsistema"/></span>
             				<html:select style="width:100%"  styleClass="input" property="subsistema4e" onchange="fGetSectors(this.form)"><html:options collection="lotesContrato.SUBSISTEMAALTA" property="subId" labelProperty="subName"/></html:select>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lotes.sector"/></span>
            				<html:select style="width:100%"  styleClass="input" property="sector4e"><html:options collection="lotesContrato.SECTORALTA" property="secId" labelProperty="secName"/></html:select>
						</div>
					<div class="form-group col-sm-2">
							<span><bean:message key="lotes.estatus"/></span>
							<html:select style="width:100%"   styleClass="input" property="estatus4e"><html:options collection="lotesContrato.ESTATUSALTA" property="key" labelProperty="value"/></html:select>
						</div>
						<div class="form-group col-sm-2">
							<span><bean:message key="lotes.orientacion"/></span>
							<html:select style="width:100%"   styleClass="input" property="orientacion4e"><html:options collection="lotesContrato.ORIENTACION" property="key" labelProperty="value"/></html:select>
						</div>
                                                <div class="form-group col-sm-4">
							  <div class="input-group" style="width: 100%;">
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
                                                <div class="form-group col-sm-4">
							<span><bean:message key="lotes.circuito"/></span>
							<html:select property="lotCircuitNum" styleClass="input" style="width:100%">
                             <html:options collection="lotesContrato.Circuit" property="circuitId" labelProperty="circuitDescription"/></html:select>
                          </div> 
                          <div class="form-group col-sm-4">
							<span><bean:message key="lotes.torre"/></span>
							<html:select style="width:100%"  styleClass="input" property="torre">
							         <html:options collection="lotes.TO_ID" property="toId" labelProperty="toName"/>
							 </html:select>
						</div>   
                          
						<div class="form-group col-sm-4 col-sm-offset-8" align="right">
							<button data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" onclick="if(fvalidaGuardar(this.form)){valCamposAltaLote(this.form); return false;}else {return false;}" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
							<button data-toggle="tooltip" title="Cancelar" class="boton" onclick="fBtnCancela(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-remove"></span></button>
						</div>
					</div>
           
            	</div>
            </div>
            
        
<!--aqui terminan los resultados-->
        <logic:present name="lotes.insercionerror" scope="request">
         <div align="center" class="error"><html:errors property="lotes.insercionerror"/></div>
        </logic:present>
</html:form>
<!--aqui termina el contenido de la pagina-->
<logic:present name="lotes.loteexistente" scope="request">

<script>
fLoteExistente('<bean:write name="lotes.loteexistente"/>');
</script>

</logic:present>

<!-- Si se inserto correctamente se cierra el PopUp-->
<logic:present name="lotes.loteInsertado" scope="request">

<script>
var forma = document.getElementsByName('lotesListForm')[0];

forma.target = window.opener.name = "_winMain"; //Si inserto correctamente
forma.axn.value='find';
forma.submit();    
window.close();
</script>

</logic:present>

</body>
</html>
<!--INDNJC :D-->
