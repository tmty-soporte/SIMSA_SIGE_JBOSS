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
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
	<meta http-equiv="X-UA-Compatible" content="IE=edge">
	<meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
	<link rel="stylesheet" type="text/css" href="css/calendar.css">
	<title><bean:message key="usuarios.title"/></title>
	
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
	<!-- bootstrap datepicker -->
	<link rel="stylesheet" 	href="bootstrap/plugins/datepicker/bootstrap-datepicker3.css">

	<link rel="stylesheet" type="text/css" href="css/calendar.css">
	<script language="javaScript" src="js/generalmodified.js" type="text/javascript"></script>
	<script language="javaScript" src="js/catComercialCalendar.js" type="text/javascript"></script>
	<script language="javaScript" src="js/calendar.js" type="text/javascript"></script>
	<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
	<script language="javaScript" src="js/general.js" type="text/javascript"></script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
	<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
		<!--aqui empieza el contenido de la pagina-->

		<html:form method="post" action="/catcalendariocomercial.do">
		<html:hidden property="axn"/>
		<logic:equal value="0" name="calendarioPopup" scope="request">
		<html:hidden property="periodo24e"/>
	</logic:equal >
	<logic:equal value="1" name="calendarioPopup" scope="request">
	<html:hidden property="subsistema4e"/>
	<html:hidden property="sector4e"/>
	<html:hidden property="periodo4e"/>
</logic:equal>
<!--aqui empiezan los campos-->
<div class="col-xs-12 col-centered ">
	<h2 class="text-center"><strong>Calendario Comercial</strong></h2>		    
</div>
<div class="col-xs-12 col-centered">
	<div class="box box-default">
		<div class="box-body">				
			<logic:present name="calcomercialdatosexistentes" scope="request">
			<script type="text/javascript">
				ALERTAGENERAL('<bean:write name="calcomercialdatosexistentes"/>');
			</script>
		</logic:present>
		<logic:present name="calcomercialperiodoinvalido" scope="request">
		<script type="text/javascript">
			ALERTAGENERAL('<bean:write name="calcomercialperiodoinvalido"/>');
		</script>
	</logic:present>
	<logic:present name="calcomercialdatoscorrectos" scope="request">
	<script type="text/javascript">
		ALERTAGENERAL('<bean:write name="calcomercialdatoscorrectos"/>');
	</script>
</logic:present>
<logic:equal value="0" name="calendarioPopup" scope="request">
<div class="col-sm-12">
	<div class="form-group col-sm-6">
		<span>Oficina</span>
		<html:select styleClass="input" property="subsistema4e" style="width:100%">
		<html:options collection="subsistema.SUBIDEDIT" property="subId" labelProperty="subName"/></html:select>
	</div>
	<div class="form-group col-sm-6">
		<span>Sector</span>
		<html:select styleClass="input" property="sector4e" style="width:100%">
		<html:options collection="sectores.SECIDEDIT" property="secId" labelProperty="secName"/></html:select>
	</div>
	<div class="form-group col-sm-6">
		<span>Periodo</span>
		<html:text onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="6" style="width:100%" styleClass="input" property="periodo4e"/>
	</div>
</div>
<div class="col-sm-12">
	<div class="form-group col-sm-6">
		<span>Lectura</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" data-date-days-ofweek-Highlighted="0,6" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="lectura4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
	<div class="form-group col-sm-6">
		<span>Validación</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" data-date-to-day-Highlight="0,6" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="validacion4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
	<div class="form-group col-sm-6">
		<span>Facturación</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" data-date-today-Highlight="true" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="facturacion4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
	<div class="form-group col-sm-6">
		<span>Emisión</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" data-date-days-of-week-High-lighted="0,6" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="emision4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
	<div class="form-group col-sm-6">
		<span>Entrega</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="entrega4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
	<div class="form-group col-sm-6">
		<span>Vencimiento</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="vencimiento4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
	<div class="form-group col-sm-6">
		<span>Suspensión</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="suspension4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
	<div class="form-group col-sm-6">
		<span>Domicializacion</span>
		<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
			<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="domicializacion4e"/>
			<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
		</div>
	</div>
</logic:equal>
<!-- Aqui empieza la parte de edicion -->
<logic:notEqual value="0" name="calendarioPopup" scope="request">
<div class="form-group col-xs-12">
	<span>Lectura</span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="lectura4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span>Validacion</span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="validacion4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span>Facturacion</span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="facturacion4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span>Emision</span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="emision4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span>Entrega</span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="entrega4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span>Vencimiento</span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="vencimiento4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span>Suspensión</span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" style="width:100%">
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="suspension4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span><bean:message key="calcomercial.domicializacion"/></span>
	<div class="input-group date" data-provide="datepicker" data-date-format="dd/mm/yyyy" data-date-language="es" data-date-today-Highlight="true" data-date-days-of-week-Highlighted="0,6" style="width:100%">   <!-- days-Of-Week- -->
		<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="domicializacion4e"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
	</div>
</div>
<div class="form-group col-xs-12">
	<span>Estatus</span>
	<html:select style="width:100%"  styleClass="input" property="estatus4e"><html:options collection="estatus.ESTATUSALTA" property="key" labelProperty="value"/></html:select>
</div>
</div>
</logic:notEqual>
<div class="form-group col-xs-12" align="right">
	<logic:equal value="0" name="calendarioPopup" scope="request">
	<button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnValidaGuardar(this.form); return false;">
		<span class="glyphicon glyphicon-floppy-disk"></span></button>
	</logic:equal>
	<logic:notEqual value="0" name="calendarioPopup" scope="request">
	<button  data-toggle="tooltip" title="Actualizar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnActualizar(this.form); return false;">
		<span class="glyphicon glyphicon-ok"></span></button>
	</logic:notEqual>
	<button  data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close(); return false;">
		<span class="glyphicon glyphicon-remove"></span></button>
	</div>
	<!--aqui terminan los campos-->
</div>
</div>
</div>
<logic:present name="calcomercialdatoscorrectos" scope="request">
<script type="text/javascript">
	function fLoad(){
		doIt();
	}
</script>
</logic:present>
</html:form>
<!--aqui termina el contenido de la pagina-->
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
<!-- bootstrap datepicker -->
<script src="bootstrap/plugins/datepicker/bootstrap-datepicker.js"></script>
<script src="bootstrap/plugins/datepicker/bootstrap-datepicker.es.min.js"></script>
</html>
<!--INDNJC :D-->
