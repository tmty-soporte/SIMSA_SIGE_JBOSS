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
	<title><bean:message key="cajaregistradora.title"/></title>
	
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
<script language="javaScript" src="js/cajaregistradora.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">

<html:form method="post" action="/cashdesk.do">
<html:hidden property="axn"/>

<!--aqui empiezan los campos-->
		<logic:present name="buscarRegistradora" scope="request">
            <script type="text/javascript">
                fBuscar(document.forms[0]);
             </script>
        </logic:present>
	<div class="col-xs-12 col-centered ">
				<h2 class="text-center"><strong>Caja Registradora</strong></h2>		    
	</div>
	<div class="col-xs-12 col-centered">
		<div class="box box-default">
			<div class="box-body">				
				<div class="form-group col-xs-12">
					<span>Caja</span>
		            <logic:equal name="cashdeskForm" property="axn" value="insert">
		                <html:text onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="16" style="width:100%" styleClass="input" property="cdskId4e" />
		            </logic:equal>
		            <logic:equal name="cashdeskForm" property="axn" value="update">
		                <html:hidden property="cdskId4e"/>
		                <html:text style="width:100%" maxlength="16" styleClass="inputDis" property="cdskId4e" disabled="true" />
		            </logic:equal>
		            <logic:equal name="cashdeskForm" property="axn" value="self.edit">
		                <html:hidden property="cdskId4e"/>
		                <html:text style="width:100%" maxlength="16" styleClass="inputDis" property="cdskId4e" disabled="true" />
		            </logic:equal>
		            <logic:equal name="cashdeskForm" property="axn" value="validaId" >
		                <html:text onkeypress="if(obtenTecla(event)=='13')return false;" style="width:100%" maxlength="16" styleClass="input" property="cdskId4e" />
		            </logic:equal>
				</div>
				<div class="form-group col-xs-12">
					<span>Usuario</span>
	                <logic:equal name="cashdeskForm" property="axn" value="insert">
	                    <html:select  style="width:100%" property="userId4e" styleClass="input">
	                    <html:options collection="userId.EDIT" property="key" labelProperty="value"/></html:select>
	                </logic:equal>
	                <logic:equal name="cashdeskForm" property="axn" value="update">
	                    <html:select  style="width:100%" property="userId4e" styleClass="inputDis" disabled="true">
	                    <html:options collection="userId.INS" property="key" labelProperty="value"/></html:select>
	           		</logic:equal>
	           	</div>
				<div class="form-group col-xs-12" align="right">
	                <logic:equal name="cashdeskForm" property="axn" value="insert">
	                    <button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="if(fBtnValidaGuardar(this.form))fBtnAlta(this.form,0); return false;">
	                    <span class="glyphicon glyphicon-floppy-disk"></span></button>
	                </logic:equal>
	                <logic:equal name="cashdeskForm" property="axn" value="validaId">
	                    <button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="if(fBtnValidaGuardar(this.form))fBtnAlta(this.form,0); return false;">
	                    <span class="glyphicon glyphicon-floppy-disk"></span></button>
	                </logic:equal>
	                <logic:equal name="cashdeskForm" property="axn" value="update">
	                    <button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnAlta(this.form,1); return false;">
	                    <span class="glyphicon glyphicon-floppy-disk"></span></button>
	                </logic:equal>
	                    <button  data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close()">
	                    <span class="glyphicon glyphicon-remove"></span></button>
				</div>
				<!--aqui terminan los campos-->
			</div>
		</div>
	</div>
	<logic:present name="errorId" scope="request">
	    <script type="text/javascript">
	    ALERTAGENERAL('<bean:write name="errorId"/>');
	    </script>
	</logic:present>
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
<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
</html>
<!--INDNJC :D-->
