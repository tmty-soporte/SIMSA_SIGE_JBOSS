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
    <title><bean:message key="insys.title"/></title>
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
    
     <link href="bootstrap/plugins/GRID/CSS/familyRoboto.min.css" rel="stylesheet">
        
        <link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/font-awesome.min.css">
        <link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/dataTables.bootstrap.min.css">
        <link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/responsive.bootstrap.min.css">
        
        <link href="bootstrap/plugins/GRID/CSS/familyRaleway.min.css" rel="stylesheet">
        <link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/buttons.dataTables.min.css">
    
    
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/catFacturaSistema.js" type="text/javascript"></script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
<!--aqui empieza el contenido de la pagina-->
<html:form method="post" action="/catFacturaSistema.do">
<html:hidden property="axn"/>
<html:hidden property="insysId"/>
<!--aqui empiezan los campos-->
    <div class="col-xs-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="insys.title2"/></strong></h2>            
    </div>
    <div class="col-xs-12 col-centered">
        <div class="box box-default">
            <div class="box-body">
                <logic:present name="ins" scope="request">
                    <logic:equal value="0" name="ins" scope="request">
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.descripcion"/></span>
                    <html:text styleClass="input" style="width:100%" property="insysDescription4e" onblur="fcambiaMayuscula(insysDescription4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.nomUbicSistema"/></span>
                    <html:text styleClass="input" style="width:100%" property="nomUbicacionSist4e" onblur="fcambiaMayuscula(nomUbicacionSist4e);"/>
                </div>
                <div class="form-group col-xs-8">
                    <span><bean:message key="insys.direccionEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyAddress4e"/>
                </div>
                <div class="form-group col-xs-4">
                    <span><bean:message key="insys.statusSis"/></span>
                    <html:select  style="width:100%" property="insysStatus4e" styleClass="input">
                    <html:options collection="statusEdit" property="key" labelProperty="value"/></html:select>
                </div>
                <div class= "form-group col-xs-12">
                    <div class = "col-xd-12  col-centered">
                        <h4 class="text-center"><strong><bean:message key="insys.title3"/></strong></h4>
                    </div>
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.nombreEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="nombreEmpresa4e" onblur="fcambiaMayuscula(nombreEmpresa4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.calleEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyStreet4e" onblur="fcambiaMayuscula(companyStreet4e);"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.numExtEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyExtNum4e"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.orientacionEmp"/></span>
                    <html:select  style="width:100%" property="companyExtNumCol4e" styleClass="input">
                    <html:options collection="orientacionEdit" property="key" labelProperty="value"/></html:select>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.coloniaEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyResidZone4e" onblur="fcambiaMayuscula(companyResidZone4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.ciudadOEmp"/></span>
                    <html:text styleClass="input" style="width:99%" property="executeCity4e" onblur="fcambiaMayuscula(executeCity4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.estadoEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyState4e" onblur="fcambiaMayuscula(companyState4e);"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.paisEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyCountry4e" maxlength="3" onblur="fcambiaMayuscula(companyCountry4e);"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.cpEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyCP4e"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.telEmerEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyEmergency4e" maxlength="9"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.telEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyTel4e" maxlength="9"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.rfcEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="RFCCompany4e" onblur="fcambiaMayuscula(RFCCompany4e);" maxlength="12"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.referenciaBanEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="bankReference4e" maxlength="20"/>
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.regimenSat"/></span>
                    <html:text property="regimenSat4e"  styleClass="input" style="width:100%"  onblur="fcambiaMayuscula(regimenSat4e)" />
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.sloganEmp"/></span>
                    <html:text property="companySlogan4e"  styleClass="input" style="width:100%" />
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.msjImp"/></span>
                    <html:textarea property="invoiceMessage4e"  styleClass="input" style="width:100%" rows="2"/>
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.disSucursal"/></span>
                    <html:textarea property="subLocation4e"  styleClass="input" style="width:100%" rows="2"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.cedulaEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="cedulaImagePath4e"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.logoEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="logoImagePath4e"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.opcionPagoEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="opcionPagoPath4e"/>
                </div>
            </logic:equal>
            <logic:equal value="1" name="ins" scope="request">
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.descripcion"/></span>
                    <html:text styleClass="input" style="width:100%" property="insysDescription4e" onblur="fcambiaMayuscula(insysDescription4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.nomUbicSistema"/></span>
                    <html:text styleClass="input" style="width:100%" property="nomUbicacionSist4e" onblur="fcambiaMayuscula(nomUbicacionSist4e);"/>
                </div>
                <div class="form-group col-xs-8">
                    <span><bean:message key="insys.direccionEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyAddress4e"/>
                </div>
                <div class="form-group col-xs-4">
                    <span><bean:message key="insys.statusSis"/></span>
                    <html:select  style="width:100%" property="insysStatus4e" styleClass="input">
                    <html:options collection="statusEdit" property="key" labelProperty="value"/></html:select>
                </div>
                <div class= "form-group col-xd-12">
                    <div class = "col-xd-12  col-centered">
                        <h4 class="text-center"><strong><bean:message key="insys.title3"/></strong></h4>
                    </div>
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.nombreEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="nombreEmpresa4e" onblur="fcambiaMayuscula(nombreEmpresa4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.calleEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyStreet4e" onblur="fcambiaMayuscula(companyStreet4e);"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.numExtEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyExtNum4e"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.orientacionEmp"/></span>
                    <html:select  style="width:100%" property="companyExtNumCol4e" styleClass="input">  
                    <html:options collection="orientacionEdit" property="key" labelProperty="value"/></html:select>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.coloniaEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyResidZone4e" onblur="fcambiaMayuscula(companyResidZone4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.ciudadOEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="executeCity4e" onblur="fcambiaMayuscula(executeCity4e);"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.estadoEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyState4e" onblur="fcambiaMayuscula(companyState4e);"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.paisEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyCountry4e" maxlength="3" onblur="fcambiaMayuscula(companyCountry4e);"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.cpEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyCP4e"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.telEmerEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyEmergency4e" maxlength="9"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.telEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyTel4e" maxlength="9"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.rfcEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="RFCCompany4e" onblur="fcambiaMayuscula(RFCCompany4e);" maxlength="12"/>
                </div>
                <div class="form-group col-xs-3">
                    <span><bean:message key="insys.referenciaBanEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="bankReference4e" maxlength="20"/>
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.regimenSat"/></span>
                    <html:text property="regimenSat4e"  styleClass="input" style="width:100%" onblur="fcambiaMayuscula(regimenSat4e)" />
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.sloganEmp"/></span>
                    <html:text property="companySlogan4e"  styleClass="input" style="width:100%" />
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.msjImp"/></span>
                    <html:textarea property="invoiceMessage4e"  styleClass="input" style="width:100%" rows="2"/>
                </div>
                <div class="form-group col-xs-12">
                    <span><bean:message key="insys.disSucursal"/></span>
                    <html:textarea property="subLocation4e"  styleClass="input" style="width:100%" rows="2"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.cedulaEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="cedulaImagePath4e"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.logoEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="logoImagePath4e"/>
                </div>
                <div class="form-group col-xs-6">
                    <span><bean:message key="insys.opcionPagoEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="opcionPagoPath4e"/>
                </div>
            </logic:equal>
        </logic:present>
            <div class="form-group col-xs-12" align="right">
                    <logic:present name="ins" scope="request">
                    <logic:equal value="0" name="ins" scope="request">
                        <button  data-toggle="tooltip" title="Informacion" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fInfo(this.form); return false;">
                            <span class="fa fa-question"></span></button>
                        <button  data-toggle="tooltip" title="Guardar" name="btnGuardar" onclick="valCamposUsuario(this.form,'insertDatos'); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-floppy-disk"></span></button>
                    </logic:equal>
                    <logic:equal value="1" name="ins" scope="request">
                        <button  data-toggle="tooltip" title="Guardar" name="btnGuardar" onclick="valCamposUsuario1(this.form,'edita'); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
    <script type="text/javascript">  ALERTAGENERAL('<bean:write name="usuarioRegistrado"/>');</script>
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
<!--            librerias GRID    JS    -->
 <script src="bootstrap/plugins/GRID/JS/jquery.dataTables.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/dataTables.bootstrap.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/dataTables.responsive.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/responsive.bootstrap.min.js"></script>
     
     <script src="bootstrap/plugins/GRID/JS/dataTables.buttons.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/buttons.flash.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/jszip.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/pdfmake.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/vfs_fonts.js"></script>
     <script src="bootstrap/plugins/GRID/JS/buttons.html5.min.js"></script>
     <script src="bootstrap/plugins/GRID/JS/buttons.print.min.js"></script>
<!--INDNJC :D-->