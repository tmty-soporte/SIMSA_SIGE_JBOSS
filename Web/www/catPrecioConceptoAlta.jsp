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
<title>Alta de Precios</title>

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
<script language="javaScript" src="js/catprecioconcepto.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp();" > -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODALconc(1)" onload="ESPERE_SOBREMODALconc(0)">
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/catprecioconcepto.do">
<html:hidden property="axn"/>
<html:hidden  property="j2p"/>
<!--aqui empiezan los campos-->
  <div class="col-xs-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="catPrecioConceptoAlta"/></strong></h2>
  </div>
  <div class="col-xs-12 col-centered">
    <div class="box box-default">
      <div class="box-body">    
        <div class="form-group col-xs-12">
          <span><bean:message key="CatConceptoPrecio.tarifa"/></span>
          <html:select  property="rteId4Alta" styleClass="input" style="width:100%" onchange="fvalconcepto(this.form,this.value);">
          <html:options collection="tarifas.tarifas" property="rteId" labelProperty="rteDescription"/></html:select>
        </div>
        <div class="form-group col-xs-12">
          <span><bean:message key="CatConceptoPrecio.concepto"/></span>
          <html:select property="conId4Alta" styleClass="input" style="width:100%" onchange="fTipoConcepto(this.form,this.value);">
          <html:options collection="conceptos.conceptos" property="conId" labelProperty="conDescription"/></html:select>
        </div>
        <div class="form-group col-xs-5">
          <span><bean:message key="CatConceptoPrecio.rango"/></span>
          <html:select property="ranId4Alta" styleClass="input" style="width:100%">
          <html:options collection="rango.inicial" property="ranId" labelProperty="ranDescription"/></html:select>
        </div>
        <div class="form-group col-xs-4">
          <span><bean:message key="CatConceptoPrecio.periodo"/></span>
          <html:select property="periodo4Alta" styleClass="input" style="width:100%">
          <html:options collection="catprecioconcepto.cccPeriods" property="key" labelProperty="value"/></html:select>
        </div>
        <div class="form-group col-xs-3">
          <span><bean:message key="CatConceptoPrecio.precio"/></span>
          <html:text styleClass="input" property="precio4Alta" onkeypress="valNumeros(this.value);" style="width:100%;" maxlength="8"/>
        </div>
        <div class="form-group col-xs-4">
          <span><bean:message key="CatConceptoPrecio.impuesto"/></span>
          <html:text styleClass="input" property="impuesto4Alta" onkeypress="valNumeros(this.value);" maxlength="6"/>
        </div>
        <div class="form-group col-xs-4">
          <span><bean:message key="CatConceptoPrecio.impuesto2"/></span>
          <html:text styleClass="input" property="impuesto24Alta" onkeypress="valNumeros(this.value);" maxlength="6"/>
        </div>
        <div class="form-group col-xs-4">
          <span><bean:message key="CatConceptoPrecio.impuesto3"/></span>
          <html:text styleClass="input" property="impuesto34Alta" onkeypress="valNumeros(this.value);" maxlength="6"/>
        </div>
        <logic:present name="TIPO_CONCEPTO" scope="request">
          <logic:equal name="TIPO_CONCEPTO" value="1" scope="request">
            <div class="form-group col-xs-12">
              <span><bean:message key="CatConceptoPrecio.precioMin"/></span>
              <input type="checkbox" onclick="check(this.form,this.name,this.checked);" styleClass="input" name="precioMin4Alta"/>
              <span><bean:message key="CatConceptoPrecio.precioMinDetail"/></span>
            </div>
          </logic:equal>
          <logic:equal name="TIPO_CONCEPTO" value="0" scope="request">
            <div class="form-group col-xs-12">
              <span><bean:message key="CatConceptoPrecio.modPrecio"/></span>
              <input type="checkbox" onclick="check(this.form,this.name,this.checked);" styleClass="input" name="modPrecio4Alta"/>
              <bean:message key="CatConceptoPrecio.modPrecioDetail"/>
            </div>
            <div class="form-group col-xs-12">
              <span><bean:message key="CatConceptoPrecio.modCantidad"/></span>
              <input type="checkbox" onclick="check(this.form,this.name,this.checked);"  styleClass="input" name="modCantidad4Alta"/>
              <bean:message key="CatConceptoPrecio.modCantidadDetail"/>
            </div>
            <div class="form-group col-xs-12">
              <span><bean:message key="CatConceptoPrecio.modPlazo"/></span>
              <input  type="checkbox" onclick="check(this.form,this.name,this.checked);" styleClass="input" name="modPlazo4Alta"/>
              <bean:message key="CatConceptoPrecio.modPlazoDetail"/>
            </div>
          </logic:equal>
        </logic:present>
            <logic:present name="errorInsercion" scope="request">
                <div class="form-group col-xs-12">
                  <bean:write name="errorInsercion"/>
                </div>
            </logic:present>
            <div class="form-group col-xs-12" align="right">
          <button  data-toggle="tooltip" title="Duplicar" class="boton" onclick="if(fValPrecioConcepto(this.form))fBtnGuardar(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-floppy-disk"></span></button>
                    <button  data-toggle="tooltip" title="Cancelar" class="boton" onclick="window.close()" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                      <span class="glyphicon glyphicon-remove"></span></button>
        </div>
      </div>
    </div>
  </div>
<script type="text/javascript">
            fvalconcepto(document.forms[0],document.forms[0].rteId4Alta.value);
</script>
<script type="text/javascript">
            fvalconcepto(document.forms[0],document.forms[0].rteId4Alta.value);
</script>
<!--aqui terminan los campos-->
    <logic:present name="insercionSatisfactoria" scope="request">
            <script type="text/javascript">
                fTipoConcepto(document.forms[0],document.forms[0].conId4Alta.value);
                ALERTAGENERAL("Concepto cargado satisfactoriamente.");
            </script>
        </logic:present>
<%--<logic:present name="buscaRangos" scope="request">
            <script type="text/javascript">
                fDoGet('getSelect.do?axn=getComboRango&trg=ranId4Alta&concepto='+document.forms[0].conId4Alta.value);
            </script>
</logic:present>--%>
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
