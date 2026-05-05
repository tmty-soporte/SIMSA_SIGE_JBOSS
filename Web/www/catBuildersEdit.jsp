<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session">
  <logic:redirect forward="noSession"/>
</logic:notPresent>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
  <meta http-equiv="X-UA-Compatible" content="IE=edge">
  <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
    <title><bean:message key="catbuilders.title"/></title>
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
    <script language="javaScript" src="js/catBuilders.js" type="text/javascript"></script>
  </head>
  <!-- <body class="skin-TecnoMTY-light popup" onload="fLoad()"> -->
  <body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
  
  <!--aqui empieza el contenido de la pagina-->

          <html:form method="post" action="/catbuilders.do">
            <html:hidden property="axn"/>
            <html:hidden property="bldId"/>
  <div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="catbuilders.title"/></strong></h2>
  </div> 
  <div class="col-sm-12 col-centered">
    <div class="box box-default">
    <!--aqui empiezan los filtros-->
      <div class="box-header with-border" >
        <h3 class="box-title"></h3>
        <div class="box-tools pull-right">
          <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
        </div>
      </div>
      <div class="box-body">
        <div class="form-group col-xs-12">
          <span><bean:message key="catbuilders.description"/></span>
          <html:text styleClass="input" property="bldDescription4e" style="width:100%" 
          onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="200"/>
        </div>
        <logic:present name="ordenCronologico" scope="request">
          <div class="form-group col-xs-12">
            <span><bean:message key="catbuilders.ordenCronologico"/></span>
            <html:select property="bldId4e" styleClass="input" style="width:100%">
                      <html:options collection="ordenCronologico" property="key" labelProperty="value"/></html:select>
          </div>
        </logic:present>
        <logic:notPresent name="ordenCronologico" scope="request">
          <div class="form-group col-xs-12">
            <span><bean:message key="catbuilders.ordenCronologico"/></span>
            <html:text styleClass="input" property="bldId4e" style="width:100%"
            onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="200"/>
          </div>
        </logic:notPresent>
        <logic:notPresent name="ordenCronologico" scope="request">
          <div class="form-group col-xs-12">
            <span><bean:message key="catbuilders.status"/></span>
            <logic:present name="catBuildersEdicion.tipoStatus" scope="session">
                          <html:select property="bldStatus4e" styleClass="input" style="width:100%">
                            <html:options collection="catBuildersEdicion.tipoStatus" property="key" labelProperty="value"/></html:select>
                        </logic:present>
          </div>
        </logic:notPresent>
        <div class="form-group col-xs-12" align="right">
          <button  data-toggle="tooltip" title="Guardar" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="if( fvalidaCamposInsert(this.form) ) fBtnSendActIns(this.form); return false ">
            <span class="glyphicon glyphicon-floppy-disk"></span></button>
          <button  data-toggle="tooltip" title="Cancelar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()">
                      <span class="glyphicon glyphicon-remove"></span></button>
        </div>
      </div>
    </div>
  </div>
        <!--aqui terminan los campos-->
        <logic:present name="errorEdit" scope="request">
                  <script type="text/javascript">
                      function fLoad(){
                          doIt();
                      }
                  </script>
              </logic:present>
              <logic:present name="errorEdit" scope="request">
                  <script type="text/javascript">
                  ALERTAGENERAL('<bean:write name="errorEdit" scope="request" />');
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
