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
<title><bean:message key="usuarios.title"/></title>
	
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
<script language="javaScript" src="js/usuarios.js" type="text/javascript"></script>
</head>
<!--  <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()">  -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)"> 
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/user.do">
<html:hidden property="axn"/>
<script>
	 function ALERTAGENERALUSUARIO(mensaje) {
	      mensaje = mensaje.replace(/Ã¡/gi,"á");
	      mensaje = mensaje.replace(/Ã©/gi,"é");
	      mensaje = mensaje.replace(/Ã­/gi,"í");
	      mensaje = mensaje.replace(/Ã³/gi,"ó");
	      mensaje = mensaje.replace(/Ãº/gi,"ú");
	      mensaje = mensaje.replace(/Ã±/gi,"ñ");
	      
	   bootbox.dialog({
	    title : "</div> <h3 class='text-center'>AVISO</h3>",
	    message : "<h5 class='text-center'><strong>" + mensaje
	      + "</strong></h5>",
	    buttons : {
	     success : {
	      label : "Aceptar",
	      className : "btn-primary principal",
	     }
	    }
	   });
	  }
</script>

<!--aqui empiezan los campos-->
	<logic:present name="ins" scope="request">
		<logic:equal value="0" name="ins" scope="request">
			<div class="col-xs-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="usuarios.title"/></strong></h2>		    
			</div>
		</logic:equal>
        <logic:equal value="1" name="ins" scope="request">
        	<div class="col-xs-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="usuarios.edicion"/></strong></h2>
			</div>
        </logic:equal>
        <logic:equal value="2" name="ins" scope="request">
        	<div class="col-xs-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="usuarios.asignacion"/></strong></h2>
			</div>
        </logic:equal>
	</logic:present>
	<div class="col-xs-12 col-centered">
		<div class="box box-default">
			<div class="box-body">
				<div class="form-group col-xs-12" style="margin:0">
					<span><bean:message key="usuarios.id"/></span>
					<logic:present name="ins" scope="request">
						<logic:equal value="0" name="ins" scope="request">
							<html:text styleClass="input" style="width:100%" property="userId4e"/>
						</logic:equal>
				        <logic:equal value="1" name="ins" scope="request">
				        	<html:text styleClass="inputDis" style="width:100%" property="userId4e"/>
				        </logic:equal>
				        <logic:equal value="2" name="ins" scope="request">
				        	<html:text styleClass="inputDis" style="width:100%" property="userId4e"/>
				        </logic:equal>
					</logic:present>
				</div>
				<logic:present name="ins" scope="request">
			        <logic:equal value="0" name="ins" scope="request">
				        <div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.password"/></span>
							<html:password styleClass="input" maxlength="30" style="width:100%" property="pass4e"/>
						</div>
					</logic:equal>
			        <logic:equal value="1" name="ins" scope="request">
				        <div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.password"/></span>
							<html:password styleClass="input" maxlength="30" style="width:100%" property="pass4e"/>
						</div>
			        </logic:equal>
		        </logic:present>
		        <logic:present name="ins" scope="request">
					<logic:equal value="0" name="ins" scope="request">
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.nombre"/></span>
							<html:text maxlength="30" styleClass="input" style="width:100%" property="nombre4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.apPaterno"/></span>
							<html:text styleClass="input" maxlength="30" style="width:100%" property="apPaterno4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.apMaterno"/></span>
							<html:text styleClass="input" maxlength="30" style="width:100%" property="apMaterno4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.mail"/></span>
							<html:text styleClass="input" maxlength="60" style="width:100%" property="mail4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.status"/></span>
							<html:select  style="width:100%" property="status4e" styleClass="input">
							<html:options collection="statusComboEdit" property="key" labelProperty="value"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.statusAp"/></span>
							<html:select  style="width:100%" property="statusAplicacion4e" styleClass="input">
							<html:options collection="statusAppComboEdit" property="key" labelProperty="value"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.tituloTrabajo"/></span>
							<html:select  style="width:100%" property="tituloTrabajo4e" styleClass="input">
							<html:options collection="tituloTrabajoComboEdit" property="jobTitleId" labelProperty="jobTitleName"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.departamento"/></span>
							<html:select  style="width:100%" property="departamento4e" styleClass="input">
							<html:options collection="departamentoComboEdit" property="deptoId" labelProperty="deptoName"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.tipoEmpleado"/></span>
							<html:select  style="width:100%" property="tipoEmpleado4e" styleClass="input">
							<html:options collection="tipoEmpleadoComboEdit" property="paymentFreqId" labelProperty="empType"/></html:select>
						</div>
					</logic:equal>
					<logic:equal value="1" name="ins" scope="request">
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.nombre"/></span>
							<html:text maxlength="30" styleClass="input" style="width:100%" property="nombre4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.apPaterno"/></span>
							<html:text styleClass="input" maxlength="30" style="width:100%" property="apPaterno4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.apMaterno"/></span>
							<html:text styleClass="input" maxlength="30" style="width:100%" property="apMaterno4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.mail"/></span>
							<html:text styleClass="input" maxlength="60" style="width:100%" property="mail4e"/>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.status"/></span>
							<html:select  style="width:100%" property="status4e" styleClass="input">
							<html:options collection="statusComboEdit" property="key" labelProperty="value"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0"> 
							<span><bean:message key="usuarios.statusAp"/></span>
							<html:select  style="width:100%" property="statusAplicacion4e" styleClass="input">
							<html:options collection="statusAppComboEdit" property="key" labelProperty="value"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.tituloTrabajo"/></span>
							<html:select  style="width:100%" property="tituloTrabajo4e" styleClass="input">
							<html:options collection="tituloTrabajoComboEdit" property="jobTitleId" labelProperty="jobTitleName"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.departamento"/></span>
							<html:select  style="width:100%" property="departamento4e" styleClass="input">
							<html:options collection="departamentoComboEdit" property="deptoId" labelProperty="deptoName"/></html:select>
						</div>
						<div class="form-group col-xs-12" style="margin:0">
							<span><bean:message key="usuarios.tipoEmpleado"/></span>
							<html:select  style="width:100%" property="tipoEmpleado4e" styleClass="input">
							<html:options collection="tipoEmpleadoComboEdit" property="paymentFreqId" labelProperty="empType"/></html:select>
						</div>
					</logic:equal>
				</logic:present>

                <logic:present name="ins" scope="request">
	                <logic:equal value="0" name="ins" scope="request">
	                	<div class="form-group col-xs-12">
							<span><bean:message key="usuarios.rol"/></span>
							<html:select property="rolId4e" styleClass="input" style="width:100%" >
							<html:options collection="rolComboEdit" property="rolId" labelProperty="rolName"/></html:select>
						</div>
					</logic:equal>
	                <logic:equal value="2" name="ins" scope="request">
	                	<div class="form-group col-xs-12">
							<span><bean:message key="usuarios.rol"/></span>
							<html:select  property="rolId4e" styleClass="input" style="width:100%" >
							<html:options collection="rolComboM" property="rolId" labelProperty="rolName"/></html:select>
						</div>
					</logic:equal>
				</logic:present>
				<div class="form-group col-xs-12" align="right">
					<logic:present name="ins" scope="request">
						<logic:equal value="0" name="ins" scope="request">
							<button  data-toggle="tooltip" title="Guardar" name="btnGuardar" onclick="valCamposUsuario(this.form,'insertUsers'); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-floppy-disk"></span></button>
						</logic:equal>
						<logic:equal value="1" name="ins" scope="request">
							<button  data-toggle="tooltip" title="Guardar" name="btnGuardar" onclick="valCamposUsuario1(this.form,'edita'); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-floppy-disk"></span></button>
						</logic:equal>
						<logic:equal value="2" name="ins" scope="request">
							<button  data-toggle="tooltip" title="Guardar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return valCamposUsuario2(this.form,'asignaRoles'); ">
								<span class="glyphicon glyphicon-floppy-disk"></span></button>
                       </logic:equal>
					</logic:present>
						<button  data-toggle="tooltip" title="Cancelar" name="btnCancelar" onclick="window.close(); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-remove"></span></button>
				</div>
			</div>
		</div>
	</div>
<logic:present name="usuarioRegistrado" scope="request">
	<script type="text/javascript">
	ALERTAGENERALUSUARIO('<bean:write name="usuarioRegistrado"/>');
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