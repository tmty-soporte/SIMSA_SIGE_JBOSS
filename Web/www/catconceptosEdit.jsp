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
<title><bean:message key="CatConceptsGroups.title"/></title>
        <!-- jQuery 2.2.3 -->
        <script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
      
       
	<script type="text/javascript" src="js/jquery.js"></script>
	<link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
        <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <!-- Bootstrap 3.3.6 -->
	<link rel="stylesheet"	href="bootstrap/bootstrap/css/bootstrap.min.css">
        <!-- Font Awesome -->
	<link rel="stylesheet"	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
        <!-- Theme style -->
	<link rel="stylesheet" href="bootstrap/dist/css/AdminLTE.min.css">
	<link rel="stylesheet" href="bootstrap/bootstrap/css/general2.css">
        <!--<link rel="stylesheet" type="text/css" href="css/select2.min.css">-->
        <link rel="stylesheet" type="text/css" href="css/chosen2.min.css">
        <!-- otras -->
	
	<link rel="stylesheet" 	href="bootstrap/dist/css/skins/_all-skins.min.css">
	<link rel="stylesheet" href="bootstrap/plugins/iCheck/all.css">
        <!--<script type="text/javascript" src="js/bootstrap/select2.min.js"></script>-->
        <script type="text/javascript" src="js/bootstrap/chosen2.jquery.min.js"></script>
        <script language="javaScript" src="js/general.js" type="text/javascript"></script>
        <script language="javaScript" src="js/catconceptos.js" type="text/javascript"></script>
        <script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
        <script language="javaScript" src="js/comboproductos.js" type="text/javascript"></script>
   
<style type="text/css">
/* The Modal (background) */
.ESPERE {
    display: none; /* Hidden by default */
    position: fixed; /* Stay in place */
    z-index: 1; /* Sit on top */
    padding-top: 100px; /* Location of the box */
    left: 0;
    top: 0;
    width: 100%; /* Full width */
    height: 100%; /* Full height */
    overflow: auto; /* Enable scroll if needed */
    background-color: rgb(0,0,0); /* Fallback color */
    background-color: rgba(0,0,0,0.4); /* Black w/ opacity */
}

/* Modal Content */
.ESPERE-CONTENT {
    background-color: #fefefe;
    margin: auto;
    padding: 20px;
    border: 1px solid #888;
    width: 50%;
    height: 30%;
}
</style>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
<body class="skin-TecnoMTY-light popup">
<div id="myModal" class="ESPERE">
  <div align="center" class="ESPERE-CONTENT">
     <img align="center" width="35" src="img/loading_apple.gif"/><br><br>
    <p style="font-size:13px; font-weight:bold;">Un momento por favor...</p>
  </div>
</div>
<!--aqui empieza el contenido de la pagina-->
<html:form method="post" action="/catconceptos.do">
<html:hidden property="axn"/>
<html:hidden property="conId4e" styleId="conId4e"/>
<html:hidden property="incrementalPrice4e"/>
<html:hidden property="serviceId4e" styleId="serviceId4e"/>

<!--aqui empiezan los campos-->
	<div class="col-xs-12 col-centered ">
		<h2 class="text-center"><strong>Catalogo Conceptos Grupos</strong></h2>
	</div>
	<html:hidden property="conId"/>
	<div class="col-xs-12 col-centered">
		<div class="box box-default">
			<div class="box-body">
				<div class="form-group col-xs-12">
					<span>Grupo de Conceptos</span>
					<html:select style="width:100%" property="congId4e" styleClass="input">
					<html:options collection="congId.EDIT" property="congId" labelProperty="congDescription"/></html:select>
				</div>
				<div class="form-group col-xs-12">
					<span>Descripci&oacute;n</span>
					<html:text style="width:100%" styleClass="input" property="conDescription4e"/>
				</div>
				<div class="form-group col-xs-12">
					<span><bean:message key="CatConceptos.estatus"/></span>
					<html:select property="conStatus4e" styleClass="input" style="width:100%">
					<html:options collection="catconceptos.tipoStatusEdit" property="key" labelProperty="value"/></html:select>
				</div>
                                <div class="form-group col-xs-12">
					<span>Precio Incremental</span>
					<html:checkbox property="checkincrementalPrice4e" value="1"/>
				</div>
				<div class="form-group col-xs-12">
					<span>Tipo de Concepto</span>
					<html:select  style="width:100%"  property="conType4e" styleClass="input">
					<html:options  collection="catconceptos.conTypeEDIT" property="key" labelProperty="value"/></html:select>
				</div>
				<div class="form-group col-xs-12">
					<span>Tipo de Cobro</span>
					<html:select  style="width:100%"  property="conTypeCharching4e" styleClass="input">
					<html:options  collection="catconceptos.conTypeCharchingEDIT" property="key" labelProperty="value"/></html:select>
				</div>
				<div class="form-group col-xs-12">
					<span>Unidad de Conceptos</span>
					<logic:present name="unit.descriptionedit" scope="session">
						<html:select styleClass="input" property="unitId4e" style="width:100%">
						<html:options collection="unit.descriptionedit" property="unitId" labelProperty="unitDescription"/></html:select>
					</logic:present>
				</div>
				<div class="form-group col-xs-12">
					<span>Factura por bloque</span>
					<html:select property="facturaPorBloque4e" styleClass="input" style="width:100%">
					<html:options collection="catconceptos.bloque" property="key" labelProperty="value"/></html:select>
				</div>
                                <div class="form-group col-xs-12">
                                        <span>Unidad:</span>
                                </div>
                              <div class="col-xs-12">
                                        <html:select property="unitCveName" styleClass="input" styleId="combo1" style="width:100%;">
                                        <html:options collection="catconceptos.nombreClaveEdit" property="unitCve" labelProperty="unitCveName"/></html:select>
                                        </div>
                               <div class="form-group col-xs-12">
                                        <span>Producto:</span>
                                        <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
					<div class="input-group" style="width:110%; ">
						 <input type="text" id="search" style="width:91%" autocomplete="off"/>
						<span id="verified" >&nbsp;<i class="glyphicon glyphicon-ok" style="color:#3fae47;"></i></span>
                                        <span id="wrong" >&nbsp;<i class="glyphicon glyphicon-remove" style="color:red;"></i></span>
                                       
					</div>
				</div>
                                        
                                </div>
                                <div class="form-group col-xs-12">
                                    <html:select property="prodDescription" styleClass="input" styleId="combo2" style="width:100%; height:100%;">
                                     <html:options collection="catconceptos.nombreProdServEdit" property="prodCve" labelProperty="prodDescription"/></html:select>
                                </div>
				<div class="form-group col-xs-12" align="right" >
					<button data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="if(fBtnValidaGuardar(this.form))fBtnSend(this.form); return false;">
						<span class="glyphicon glyphicon-floppy-disk"></span></button>
					<button data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close()">
						<span class="glyphicon glyphicon-remove"></span></button>
				</div>
			</div>
		</div>
	</div>
</html:form>
</body>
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
	