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
        <title><bean:message key="catgiros.title"/></title>
        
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

        <script language="javaScript" src="js/general.js" type="text/javascript"></script>
        <script language="javaScript" src="js/subsec.js" type="text/javascript"></script>
        <script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
    </head>
    <!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
    <body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
    <!--aqui empieza el contenido de la pagina-->

    <html:form method="post" action="/subsec.do">
    <html:hidden property="axn"/>
    <html:hidden property="subIdT"/>
    <html:hidden property="secIdT"/>

    <!--aqui empiezan los campos-->
    <div class="col-xs-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="subsec.title"/></strong></h2>
    </div>
    <div class="col-xs-12 col-centered">
        <div class="box box-default">
            <div class="box-body">  
                <logic:present name="ins" scope="request">
                    <logic:equal value="0" name="ins" scope="request">
                        <div class="form-group col-xs-12">
                            <span><bean:message key="subsec.subsistema"/></span>
                            <html:select styleClass="input" property="subId4e" style="width:100%">
                            <html:options collection="subsistemaEdicion.SUBID" property="subId" labelProperty="subName"/></html:select>
                        </div>
                        <div class="form-group col-xs-12">
                            <span><bean:message key="subsec.sector"/></span>
                            <html:select styleClass="input" property="secId4e" style="width:100%">
                            <html:options collection="sectoresEdicion.SECID" property="secId" labelProperty="secName"/></html:select>
                        </div>
                        <div class="form-group col-xs-12">
                            <span><bean:message key="subsec.insys"/></span>
                            <html:select styleClass="input" property="insys4e" style="width:100%">
                            <html:options collection="insys" property="insysId" labelProperty="insysDescription"/></html:select>
                        </div>
                    </logic:equal>
                    <logic:equal value="1" name="ins" scope="request">
                        <div class="form-group col-xs-12">
                            <span><bean:message key="subsec.subsistema"/></span>
                            <html:select styleClass="input" property="subId4e" disabled="true" style="width:100%">
                            <html:options collection="subsistemaEdicion.SUBID" property="subId" labelProperty="subName"/></html:select>
                        </div>
                        <div class="form-group col-xs-12">
                            <span><bean:message key="subsec.sector"/></span>
                            <html:select styleClass="input" property="secId4e" style="width:100%" disabled="true">
                            <html:options collection="sectoresEdicion.SECID" property="secId" labelProperty="secName"/></html:select>
                        </div>
                        <div class="form-group col-xs-12">
                            <span><bean:message key="subsec.insys"/></span>
                            <html:select styleClass="input" property="insys4e" style="width:100%">
                            <html:options collection="insys" property="insysId" labelProperty="insysDescription"/></html:select>
                        </div>
                    </logic:equal>
                </logic:present>
                <div class="form-group col-xs-12" align="right">
                    <logic:present name="ins" scope="request">
                        <logic:equal value="0" name="ins" scope="request">
                            <button  data-toggle="tooltip" title="Guardar" onclick="valCamposUsuario(this.form,'inserta'); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-floppy-disk"></span></button>
                        </logic:equal>
                        <logic:equal value="1" name="ins" scope="request">
                            <button  data-toggle="tooltip" title="Guardar" onclick="valCamposUsuario(this.form,'edita'); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-floppy-disk"></span></button>
                        </logic:equal>
                    </logic:present>
                        <button  data-toggle="tooltip" title="Cancelar" onclick="window.close(); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-remove"></span></button>
                </div>
            </div>
        </div>
    </div>
</html:form>
    <logic:present name="usuarioRegistrado" scope="request">
        <script type="text/javascript">ALERTAGENERAL('<bean:write name="usuarioRegistrado"/>');</script>
    </logic:present>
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


