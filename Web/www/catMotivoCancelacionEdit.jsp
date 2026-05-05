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
<title><bean:message key="motivoCan.title"/></title>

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
<link rel="stylesheet" 	href="bootstrap/plugins/select2/select2.min.css">
<link rel="stylesheet"
	href="bootstrap/dist/css/skins/_all-skins.min.css">
	<script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
<!-- Bootstrap 3.3.6 -->
<script src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
<!-- SlimScroll -->

	
		<!-- Google Fonts -->
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/catMotivoCancelacion.js" type="text/javascript"></script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
<!--aqui empieza el contenido de la pagina-->
<html:form method="post" action="/catmotivocancelacion.do">
<html:hidden property="axn"/>
<html:hidden property="rcanId4e"/>
<!--aqui empiezan los campos-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong>Motivo de Cancelacion</strong></h2>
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
		<div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
             <div class="form-group col-sm-12">
				<div class="form-group col-sm-4">	
					<span>Nombre:</span>
					<html:text styleClass="input" style="width:100%" property="rcanName4e" onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="20"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="motivoCan.status"/></span>	
					 <logic:present name="motivosCan.tipoStatusEdit" scope="session">
                  		<html:select property="rcanStatus4e" styleClass="input" style="width:100%">
                      		<html:options collection="motivosCan.tipoStatusEdit" property="key" labelProperty="value"/>
                      	</html:select>
       			 	</logic:present>
				</div>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if( fvalidaCamposInsert(this.form) ) fBtnSend(this.form); return false;" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()"  data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
			</div>
			
		</div>
	</div>
</div>
<!--aqui terminan los campos-->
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
</html>
<!--INDNJC :D-->