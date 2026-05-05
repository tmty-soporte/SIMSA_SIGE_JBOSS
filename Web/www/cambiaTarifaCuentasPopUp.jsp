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
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         <meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title><bean:message key="inspecciones.corregirGiro"/></title>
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
	
	<link href="bootstrap/plugins/GRID/CSS/familyRoboto.min.css" rel="stylesheet">
		<!-- Website Font style -->
		
		<!-- Website Font style -->
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/font-awesome.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/dataTables.bootstrap.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/responsive.bootstrap.min.css">
		
		<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-toggle.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-switch.min.css">
		<link href="bootstrap/plugins/GRID/CSS/familyRaleway.min.css" rel="stylesheet">
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/buttons.dataTables.min.css">	
	
		<!-- Google Fonts -->
	<script language="javaScript" src="js/general.js" type="text/javascript"></script>
	<script language="javaScript" src="js/admoncuentas.js" type="text/javascript"></script>
</head>
<body class="skin-TecnoMTY-light popup"  onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
<!-- <body class="popupCobros" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)"> -->
<!--aqui empieza el contenido de la pagina-->
<html:form method="post" action="/admoncuentas.do">
<html:hidden property="axn"/>


<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="servicios.concepto"/></strong></h2>
</div>
 <div class="col-sm-12 col-centered ">
    <div class="box box-default">
		<div class="box-body">
			<div class="form-group col-sm-4">
				<span><bean:message key="servicios.tarifa"/></span>
				<html:select property="tarifa4e" styleClass="input" style="width:100%" onchange="fChangeComboTarifa(this.form);">
                       <html:options collection="tarifa.TARID" property="rteId" labelProperty="rteDescription"/>
                </html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="servicios.giro"/></span>
                 <html:select property="giro4e" styleClass="input" style="width:100%">
                    <html:options collection="giro.GIRID" property="indId" labelProperty="indDescription"/>
                 </html:select>
			</div>
			<div class="form-group col-sm-12"></div>
			<div class="form-group col-sm-2"></div>
			<div class="form-group col-sm-8 ">
			<!-- <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center"> -->
				<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1"> 
					<thead>
						<tr class="headerTable">
							<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
							<th><bean:message key="servicios.idconcepto"/></th>
							<th><bean:message key="servicios.concepto"/></th>
						</tr>
					</thead>
					<%boolean toogle = false;%>
					<tbody>
						<logic:present name="conceptos" scope="request">
							<logic:iterate name="conceptos" id="con" type="com.tecmty.db.bean.CatConceptsDO">
							<%toogle = !toogle;%>
								<tr class="tableResults<%=toogle?0:1%>">
									<td><html:multibox property="cbId"  onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="con" property="pk"/></html:multibox></td>
									<td><bean:write name="con" property="conId"/></td>
									<td><bean:write name="con" property="conDescription"/></td>
								</tr>
							</logic:iterate>
							<logic:present name="conceptosCuenta" scope="request">	
								<logic:iterate name="conceptosCuenta" id="conCuenta" type="com.tecmty.db.bean.AccxConceptsDO">
									<script type="text/javascript">HabilitaCheck('<bean:write  name="conCuenta" property="conId"/>',document.forms[0]);</script>
								</logic:iterate>
							</logic:present>
						</logic:present>
					</tbody>
				</table>
<logic:present name="cerrarPopUp" scope="request">
	<script type="text/javascript">cerrarPopUp();</script>
</logic:present>
			</div>
			<div class="col-sm-12" align="right">
				<button data-toggle="tooltip" title="Guardar" name="botonGuardar" class="boton" onclick="fBtnGuardarServicios(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
				<button data-toggle="tooltip" title="Cancelar"  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close()"><span class="glyphicon glyphicon-remove"></span></button>
			</div>
		</div>
	</div>
</div>
</html:form>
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
	 
</html>
