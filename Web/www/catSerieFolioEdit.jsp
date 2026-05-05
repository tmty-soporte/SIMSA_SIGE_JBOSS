<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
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
<title><bean:message key="folioserie.title"/></title>
  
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
    <script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
    <script language="javaScript" src="js/catSeriesFolios.js" type="text/javascript"></script>
  </head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()" > -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
<!--aqui empieza el contenido de la pagina-->
  <html:form method="post" action="/catSeriesFolios">
            <html:hidden property="axn"/>
            <html:hidden property="sfId4e"/>
            <html:hidden property="sfUpdateDisable4e"/>
            <!--aqui empiezan los campos-->
  <div class="col-xs-12 col-centered ">
    <h2 class="text-center"><strong>Folios</strong></h2>
  </div>
  <div class="box box-default">
      <div class="box-body">    
        <logic:equal name="CatSeriesFoliosForm" property="sfEstatus4e" value="POR ACTIVAR">
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.nomSerie"/></span>
            <html:text styleClass="input" style="width:100%" onblur="fcambiaMayuscula(sfNomSerie4e)" property="sfNomSerie4e" maxlength="3" />
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.iniFolio"/></span>
            <html:text styleClass="input" style="width:100%" property="sfIniFolio4e" maxlength="20"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.finFolio"/></span>
            <html:text styleClass="input" property="sfFinFolio4e" style="width:100%" maxlength="20"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.numAprobacion"/></span>
            <html:text styleClass="input" property="sfNumAprobacion4e" style="width:100%" maxlength="6"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.numCertificado"/></span>
            <html:text styleClass="input" property="sfNumCertificado4e" maxlength="20" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pathCertificado"/></span>
            <html:text styleClass="input" property="sfPathCert4e" maxlength="500" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pathKey"/></span>
            <html:text styleClass="input" property="sfPathKey4e" maxlength="500" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pwdKey"/></span>
            <html:text styleClass="input" property="sfPwdKey4e" maxlength="20" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.inSys"/></span>
            <html:select styleClass="input" property="sfInvSysDesc4e" style="width:100%" >
            <html:options collection="sfInvSys4e" property="insysId" labelProperty="insysDescription"/></html:select>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.status"/></span>
            <html:select property="sfEstatus4e" styleClass="input" style="width:100%">
            <html:options collection="folioserieEdicion.tipoStatus" property="key" labelProperty="value"/></html:select>
          </div>
        </logic:equal>
        <logic:equal name="CatSeriesFoliosForm" property="sfEstatus4e" value="ACTIVO">
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.nomSerie"/></span>
            <html:text readonly="true" styleClass="inputDis" property="sfNomSerie4e" maxlength="3" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.iniFolio"/></span>
            <html:text readonly="true" styleClass="inputDis" property="sfIniFolio4e" maxlength="20" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.finFolio"/></span>
            <html:text readonly="true" styleClass="inputDis" property="sfFinFolio4e" maxlength="20" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.numAprobacion"/></span>
            <html:text style="width:100%" readonly="true" styleClass="inputDis" property="sfNumAprobacion4e" maxlength="6"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.numCertificado"/></span>
            <html:text readonly="true" style="width:100%" styleClass="inputDis" property="sfNumCertificado4e" maxlength="20"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pathCertificado"/></span>
            <html:text styleClass="input" property="sfPathCert4e" style="width:100%" maxlength="500"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pathKey"/></span>
            <html:text styleClass="input" property="sfPathKey4e" maxlength="500" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pwdKey"/></span>
            <html:text styleClass="input" property="sfPwdKey4e" maxlength="8" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.inSys"/></span>
            <html:text readonly="true" styleClass="inputDis" property="sfInvSysDesc4e" maxlength="8" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.status"/></span>
            <html:text readonly="true" styleClass="inputDis" property="sfEstatus4e" maxlength="8" style="width:100%"/>
          </div>
        </logic:equal>
        <logic:equal value="0" name="ins" scope="request">
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.nomSerie"/></span>
            <html:text styleClass="input" onblur="fcambiaMayuscula(sfNomSerie4e)" property="sfNomSerie4e" maxlength="3" style="width:100%" />
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.iniFolio"/></span>
            <html:text styleClass="input" property="sfIniFolio4e" maxlength="20" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.finFolio"/></span>
            <html:text styleClass="input" property="sfFinFolio4e" maxlength="20" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.numAprobacion"/></span>
            <html:text styleClass="input" property="sfNumAprobacion4e" maxlength="6" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.numCertificado"/></span>
            <html:text styleClass="input" property="sfNumCertificado4e" style="width:100%" maxlength="20"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pathCertificado"/></span>
            <html:text styleClass="input" property="sfPathCert4e" maxlength="500" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pathKey"/></span>
            <html:text styleClass="input" property="sfPathKey4e" maxlength="500" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.pwdKey"/></span>
            <html:text styleClass="input" property="sfPwdKey4e" maxlength="8" style="width:100%"/>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.inSys"/></span>
            <html:select styleClass="input" property="sfInvSysDesc4e" style="width:100%">
            <html:options collection="sfInvSys4e" property="insysId" labelProperty="insysDescription"/></html:select>
          </div>
          <div class="form-group col-xs-12">
            <span><bean:message key="folioserie.status"/></span>
            <html:select property="sfEstatus4e" styleClass="input" style="width:100%">
            <html:options collection="folioserieEdicion.tipoStatus" property="key" labelProperty="value"/></html:select>
          </div>
        </logic:equal>
        <div class="form-group col-xs-12" align="right">
          <button data-toggle="tooltip" title="Guardar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fvalidaCamposInsert(this.form);return false;">
            <span class="glyphicon glyphicon-floppy-disk"></span>
          </button>
          <button class="boton" data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()">
            <span class="glyphicon glyphicon-remove"></span>
          </button>
        </div>
        <logic:present name="sfValMax">
          <script>
          ALERTAGENERAL('<bean:write name="sfValMax"/>');
          </script>
        </logic:present>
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
<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
</html>
<!--INDNJC :D-->