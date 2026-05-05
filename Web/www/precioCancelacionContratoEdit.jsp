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
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         
<meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title><bean:message key="contrato.title"/></title>

    <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
    <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
    <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <!-- Bootstrap 3.3.6 -->
    <link rel="stylesheet"  href="bootstrap/bootstrap/css/bootstrap.min.css">
<!-- Font Awesome -->
    <link rel="stylesheet"  href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
<!-- Theme style -->
    <link rel="stylesheet" href="bootstrap/dist/css/AdminLTE.min.css">
    <link rel="stylesheet" href="bootstrap/bootstrap/css/general2.css">
<!-- otras -->
    <link rel="stylesheet"  href="bootstrap/plugins/select2/select2.min.css">
    <link rel="stylesheet"  href="bootstrap/dist/css/skins/_all-skins.min.css">
    <link rel="stylesheet" href="bootstrap/plugins/iCheck/all.css">
    <!-- jQuery 2.2.3 -->
<script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
<!-- Bootstrap 3.3.6 -->
<script src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/precioCancelacionContrato.js" type="text/javascript"></script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/precioCancelacionContrato.do">
<html:hidden property="axn"/>
<html:hidden property="dmtIdAux"/>
<html:hidden property="conIdAux"/>

<!--aqui empiezan los campos-->
<logic:present name="buscarConcepto" scope="request">
    <script type="text/javascript">
        fBuscar(document.forms[0]);
    </script>
</logic:present>
    <div class="col-xs-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="clasefuga.title"/></strong></h2>
    </div>
    <div class="col-xs-12 col-centered">
        <div class="box box-default">
            <div class="box-body">      
                <div class="form-group col-xs-12">
                    <span><bean:message key="contrato.diametro"/></span>
                    <logic:equal name="precioCancelacionContratoForm" property="axn" value="update">
                        <html:select property="dmtId4e" disabled="true" styleClass="input" style="width:100%">
                        <html:options collection="diametro.edit" property="dmtId"  labelProperty="dmtDescription"/></html:select>
                    </logic:equal>
                    
                    <logic:equal name="precioCancelacionContratoForm" property="axn" value="insert">
                        <html:select property="dmtId4e"  styleClass="input" style="width:100%">
                        <html:options collection="diametro.edit" property="dmtId"  labelProperty="dmtDescription"/></html:select>
                    </logic:equal>
                    
                    <logic:equal name="precioCancelacionContratoForm" property="axn" value="inserta">
                        <html:select property="dmtId4e"  styleClass="input" style="width:100%">
                        <html:options collection="diametro.edit" property="dmtId"  labelProperty="dmtDescription"/></html:select>
                    </logic:equal>
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="contrato.concepto"/></span>
                    <html:select property="conId4e" styleClass="input" style="width:100%">
                    <html:options collection="concepto.edit" property="conId" labelProperty="conDescription"/></html:select>
                </div>
                <div class="form-group col-xs-12" align="right">
                    <logic:equal name="precioCancelacionContratoForm" property="axn" value="insert">
                        <button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="if(fBtnValidaGuardar(this.form));fBtnSendAlta(this.form); return false;">
                        <span class="glyphicon glyphicon-floppy-disk"></span></button>
                    </logic:equal>
                    <logic:equal name="precioCancelacionContratoForm" property="axn" value="inserta">
                        <button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="if(fBtnValidaGuardar(this.form));fBtnSendAlta(this.form); return false;">
                        <span class="glyphicon glyphicon-floppy-disk"></span></button>
                    </logic:equal>
                    <logic:equal name="precioCancelacionContratoForm" property="axn" value="update">
                        <button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="if(fBtnValidaGuardar(this.form))fBtnSend(this.form); return false;">
                        <span class="glyphicon glyphicon-floppy-disk"></span></button>
                    </logic:equal>
                    <button  data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close()">
                    <span class="glyphicon glyphicon-remove"></span></button>
                </div>
            </div>
        </div>
    </div>
<!--aqui terminan los campos-->
<logic:present name="validaDiametro" scope="request" >
    <script type="text/javascript"> ALERTAGENERAL('<bean:write name="validaDiametro" />'); </script>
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

</html>
<!--INDNJC :D-->

