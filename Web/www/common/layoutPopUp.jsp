<%-- <%-- <!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
<!--aqui empieza el header de la pagina-->
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
        <meta http-equiv="X-UA-Compatible" content="IE=7.5"/>
        <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="stylesheet" type="text/css" href="css/styles.css"/>
        <script type="text/javascript" src="js/general.js"></script>
        <tiles:insert attribute="inc"/>
    </head>
<!--aqui termina el header de la pagina-->
<!--aqui empieza el cuerpo de la pagina-->
    <body class="popup" onbeforeunload="muestraMsgPopUp()" onload="fOnLoadPopUp();ocultaMsgPopUp();">
    <div id="msg" style="position:absolute; width:379px; height:120px; visibility: hidden">
<table width="100%" bordercolor="Gray" cellpadding="0" cellspacing="0" border="0" height="120"><tr>
<td align="center"><img src="img/cargando.png" alt=""></td>
</tr></table>
</div>
<!--aqui empieza el contenido de la pagina-->
        <tiles:insert attribute="contenido"/>
<!--aqui termina el contenido de la pagina-->
    </body>
<!--aqui termina el cuerpo de la pagina-->
</html> --%>
<%-- 
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
<!--aqui empieza el header de la pagina-->
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
        <meta http-equiv="X-UA-Compatible" content="IE=7.5"/>
        <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="stylesheet" type="text/css" href="css/styles.css"/>
        <script type="text/javascript" src="js/general.js"></script>
        <tiles:insert attribute="inc"/>
    </head>
<!--aqui termina el header de la pagina-->
<!--aqui empieza el cuerpo de la pagina-->
    <body class="popup" onbeforeunload="muestraMsgPopUp()" onload="fOnLoadPopUp();ocultaMsgPopUp();">
    <div id="msg" style="position:absolute; width:379px; height:120px; visibility: hidden">
<table width="100%" bordercolor="Gray" cellpadding="0" cellspacing="0" border="0" height="120"><tr>
<td align="center"><img src="img/cargando.png" alt=""></td>
</tr></table>
</div>
<!--aqui empieza el contenido de la pagina-->
        <tiles:insert attribute="contenido"/>
<!--aqui termina el contenido de la pagina-->
    </body>
<!--aqui termina el cuerpo de la pagina-->
</html>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/www/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<!--aqui terminan los taglibs requeridos -->
<s:if test="session.user == null || session.user.equals('')">
	<META HTTP-EQUIV="Refresh" CONTENT="0;URL=www/index.jsp">
</s:if>
<html>
<!--aqui empieza el header de la pagina-->
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
        <meta http-equiv="X-UA-Compatible" content="IE=7.5"/>
        <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="stylesheet" type="text/css" href="www/css/styles.css"/>
        <script type="text/javascript" src="www/js/general.js"></script>
        <tiles:insertAttribute name="inc"/>
    </head>
<!--aqui termina el header de la pagina-->
<!--aqui empieza el cuerpo de la pagina-->
    <body class="popup" onbeforeunload="muestraMsgPopUp()" onload="fOnLoadPopUp();ocultaMsgPopUp();">
    <div id="msg" style="position:absolute; width:379px; height:120px; visibility: hidden"><!-- 
<table width="100%" bordercolor="Gray" cellpadding="0" cellspacing="0" border="0" height="120"><tr>
<td align="center"><img src="www/img/cargando.png" alt=""></td>
</tr></table> -->
</div>
<!--aqui empieza el contenido de la pagina-->
        <tiles:insertAttribute name="contenido"/>
<!--aqui termina el contenido de la pagina-->
    </body>
<!--aqui termina el cuerpo de la pagina-->
</html> --%> 



<%-- <!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/www/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles"%>
<!--aqui terminan los taglibs requeridos -->
<s:if test="session.user == null || session.user.equals('')">
	<META HTTP-EQUIV="Refresh" CONTENT="0;URL=www/index.jsp">
</s:if>
<html>
<!--aqui empieza el header de la pagina-->
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
        <meta http-equiv="X-UA-Compatible" content="IE=7.5"/>
        <!--  <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="icon" href="favicon.ico" type="image/x-icon"/> -->
        <link rel="stylesheet" href="../bootstrap/css/bootstrap.min.css">
		<!-- jQuery 2.2.3 -->
		<script src="../bootstrap/js/jquery-2.2.3.min.js"></script>
		<!-- Bootstrap 3.3.6 -->
		<script src="../bootstrap/js/bootstrap.min.js"></script>
        <script type="text/javascript" src="www/js/general.js"></script>
        <tiles:insertAttribute name="inc"/>
    </head>
<!--aqui termina el header de la pagina-->
<!--aqui empieza el cuerpo de la pagina-->
    <body class="popup" onbeforeunload="muestraMsgPopUp()" onload="fOnLoadPopUp();ocultaMsgPopUp();">
    <div id="msg" style="position:absolute; width:379px; height:120px; visibility: hidden">
<table width="100%" bordercolor="Gray" cellpadding="0" cellspacing="0" border="0" height="120"><tr>
<td align="center"><img src="www/img/cargando.png" alt=""></td>
</tr></table>
</div>
<!--aqui empieza el contenido de la pagina-->
        <tiles:insertAttribute name="contenido"/>
<!--aqui termina el contenido de la pagina-->
    </body>
<!--aqui termina el cuerpo de la pagina-->
</html> --%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://jakarta.apache.org/struts/tags-tiles" prefix="tiles"%>

<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
<!--aqui empieza el header de la pagina-->
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
        <meta http-equiv="X-UA-Compatible" content="IE=edge"/>
        <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <!-- <link rel="stylesheet" type="text/css" href="css/styles.css"/> -->
        <script type="text/javascript" src="js/jquery.js"></script>
        <script type="text/javascript" src="js/general.js"></script>
      <!--   <script type="text/javascript" src="js/menu-bar.js"></script>
        <script type="text/javascript" src="js/menu-offcanvas.js"></script>
	<script type="text/javascript" src="js/menu-accordion.js"></script> -->
        <tiles:insert attribute="inc"/>
        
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
<link rel="stylesheet" type="text/css" href="https://cdn.jsdelivr.net/npm/css-toggle-switch@latest/dist/toggle-switch.css" />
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
	
	<!-- bootstrap datepicker -->
<link rel="stylesheet" 	href="bootstrap/plugins/datepicker/bootstrap-datepicker3.css">
<link rel="stylesheet"	href="bootstrap/bootstrap/css/bootstrap-datetimepicker.min.css">
	
	<link href="bootstrap/plugins/GRID/CSS/familyRoboto.min.css" rel="stylesheet">
		<!-- Website Font style -->
		
		<!-- Website Font style -->
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/font-awesome.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/dataTables.bootstrap.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/responsive.bootstrap.min.css">
		
		<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-toggle.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-switch.min.css">
		
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/buttons.dataTables.min.css">
		
		<!-- LIBRERIAS JS -->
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
<script src="bootstrap/plugins/daterangepicker/daterangepicker.js"></script>
<!-- bootstrap datepicker -->
<script src="bootstrap/plugins/datepicker/bootstrap-datepicker.js"></script>
<script src="bootstrap/plugins/datepicker/bootstrap-datepicker.es.min.js"></script>
<!-- datetimepicker -->
<script src="bootstrap/bootstrap/js/bootstrap-datetimepicker.min.js"></script>
<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
<!-- bootstrap color picker -->
<script
	src="bootstrap/plugins/colorpicker/bootstrap-colorpicker.min.js"></script>
	       <!--  <script type="text/javascript" src="js/general.js"></script>
	        <script type="text/javascript" src="js/reloj.js"></script>
			<script src="bootstrap/bootstrap/js/lightbox.js"></script> -->
			<!-- 			librerias GRID    JS    -->
	 <script src="bootstrap/plugins/GRID/JS/jquery.dataTables.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/dataTables.bootstrap.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/dataTables.responsive.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/responsive.bootstrap.min.js"></script>
     
     <script src="bootstrap/plugins/GRID/JS/dataTables.buttons.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/buttons.flash.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/jszip.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/pdfmake.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/vfs_fonts.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/buttons.html5.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/buttons.print.min.js"></script>
	 
	 <script src="bootstrap/plugins/switch/JS/bootstrap-switch.min.js"></script>
	 <script src="bootstrap/plugins/switch/JS/bootstrap-toggle.min.js"></script>
	 <script src="bootstrap/scripts/jquery.limit.js"></script>
    </head>
<!--aqui termina el header de la pagina-->
<!--aqui empieza el cuerpo de la pagina-->
  <!--   <body class="skin-TecnoMTY-light popup" onbeforeunload="muestraMsgPopUp()" onload="fOnLoadPopUp();ocultaMsgPopUp();"> -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)" >


<!--aqui empieza el contenido de la pagina-->
        <tiles:insert attribute="contenido"/>
<!--aqui termina el contenido de la pagina-->
    </body>
    <script >
$(document).ready(function() {
	
	if ( $( "#gridTable1" ).length ) {
		var table = $('#gridTable1').DataTable({
			 "paging": false,
			 "searching": false
		}).columns.adjust();
	}
	if ( $( "#gridTable2" ).length ) {
		var table = $('#gridTable2').DataTable({
			"paging": false,
			 "searching": false
		}).columns.adjust();
	}
});
</script>


</html>