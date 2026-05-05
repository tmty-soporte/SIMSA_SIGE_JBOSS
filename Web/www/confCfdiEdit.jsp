<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session">
  <logic:redirect forward="noSession"/>
</logic:notPresent>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="X-UA-Compatible" content="IE=7.5"></meta>
    <title>
      <bean:message key="confCfdi.title"/>
    </title>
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
    <script language="javaScript" src="js/general.js" type="text/javascript"></script>
    <script language="javaScript" src="js/confCfdi.js" type="text/javascript"></script>
  </head>
  <body class="popup" onload=" fOnLoadPopUp()">
    <html:form method="post" action="/ConfCFDI.do">
      <html:hidden property="axn"/>
      <div class="col-sm-12 col-centered"><h2 class="text-center"><strong><bean:message key="confCfdi.title"/></strong></h2></div>
      <div class="col-sm-12">
        <div class="box box-default">
          <div class="box-body">
            <div class="form-group col-sm-12">
              <strong><bean:message key="confCfdi.insys_description"/>:</strong>
              <html:select property="INSYS_ID4E" style="width:100%">
                <html:options collection="descripciones_de_empresas" property="insysId" labelProperty="insysDescription"/>
              </html:select>
            </div>
            <div class="form-group col-sm-12">
              <strong><bean:message key="confCfdi.user_service"/>:</strong>
              <html:text styleClass="input" property="USER_SERVICE4E" style="width: 100%;"/>
            </div>
            <div class="form-group col-sm-12">
              <strong><bean:message key="confCfdi.password_service"/>:</strong>
              <html:text styleClass="input" property="PASSWORD_SERVICE4E" style="width: 100%;"/>
            </div>
            <div class="form-group col-sm-12">
              <strong><bean:message key="confCfdi.url_webservice"/>:</strong>
              <html:text styleClass="input" property="URL_WEBSERVICE4E" style="width: 100%;"/>
            </div>
            <div class="form-group col-sm-12">
              <strong><bean:message key="confCfdi.uri_server"/>:</strong>
              <html:text styleClass="input" property="URI_SERVER4E" style="width: 100%;"/>
            </div>
            <div class="form-group col-sm-12" align="right">
              <button data-toggle="tooltip" title="Guardar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if( fvalidaCamposInsert(this.form) ) fBtnSend(this.form); return false;">
                <span class="glyphicon glyphicon-floppy-disk"></span>
              </button>
              <button data-toggle="tooltip" title="Cancelar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()">
                <span class="glyphicon glyphicon-remove"></span>
              </button>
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
  <!-- bootbox -->
  <script src="bootbox/bootbox.min.js"></script>
</html>