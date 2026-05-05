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
    <title><bean:message key="permisos.title"/></title>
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
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/permisos.js" type="text/javascript"></script>

         
</head>
<body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> 
<!-- <body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)"> -->
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/permisos.do">
<html:hidden property="axn"/>
<html:hidden property="rolId4e"/>
<html:hidden property="rolNameOld4e"/>
<html:hidden property="cbId4e"/>
<html:hidden property="rol"/>
<html:hidden property="permiso"/>
<html:hidden property="funcionalidad"/>
<script type="text/javascript">
var band = false;
var band1 = true;
</script>
<!--aqui empiezan los campos-->
    <div class="col-xs-12 col-centered ">
        <logic:present name="ins" scope="request">
            <logic:equal value="0" name="ins" scope="request">
                <h2 class="text-center"><strong><bean:message key="permisos.title"/></strong></h2>
            </logic:equal>
            <logic:equal value="1" name="ins" scope="request">
                <h2 class="text-center"><strong><bean:message key="permisos.edicion"/></strong></h2>
            </logic:equal>
            <logic:equal value="2" name="ins" scope="request">
                <h2 class="text-center"><strong><bean:message key="permisos.asignacion"/></strong></h2>
            </logic:equal>
        </logic:present>
    </div>
        <div class="col-xs-12 col-centered">
            <div class="box box-default">
                <div class="box-body">
                    <div class="form-group col-xs-12">
                        <span><bean:message key="permisos.rol"/></span>
                        <logic:present name="ins" scope="request">
                            <logic:equal value="0" name="ins" scope="request">
                                <html:text style="width:100% " maxlength="50" styleClass="input" property="rolName4e"/>
                            </logic:equal>
                            <logic:equal value="1" name="ins" scope="request">
                                <html:text style="width:100% " maxlength="50" styleClass="input" property="rolName4e" />
                            </logic:equal>
                            <logic:equal value="2" name="ins" scope="request">
                                <html:text style="width:100% " maxlength="50" styleClass="inputDis" property="rolName4e" />
                            </logic:equal>
                        </logic:present>
                    </div>
                    
                    <logic:present name="ins" scope="request">
                        <logic:equal value="0" name="ins" scope="request">
                            <div class="form-group col-xs-12">
                                <span><bean:message key="permisos.modulo"/></span>
                                <html:select property="modId4e" styleClass="input" style="width:100%" 
                                    onchange="fDoGet('getSelect.do?axn=getPantallasEdit&trg=scrId4e&modId4e='+this.value); band=true;" >
                                <html:options collection="modulosEdit" property="modId" labelProperty="modName"/></html:select>
                            </div>
                        </logic:equal>
                        <logic:equal value="2" name="ins" scope="request">
                            <div class="form-group col-xs-12">
                                <span><bean:message key="permisos.modulo"/></span>
                                <html:select  property="modId4e" styleClass="input" style="width:100%" 
                                    onchange="fDoGet('getSelect.do?axn=getPantallasEditM&trg=scrId4e&rolId4e='+this.form.rolId4e.value+'&modId4e='+this.value); band1 = true;" >
                                <html:options collection="modulosEdit" property="modId" labelProperty="modName"/></html:select>
                            </div>
                        </logic:equal>
                    </logic:present>
                     <logic:present name="ins" scope="request">
                        <logic:equal value="0" name="ins" scope="request">
                            <div class="form-group col-xs-12">
                                <span><bean:message key="permisos.pantallas"/></span>
                                <html:select property="scrId4e" styleClass="input" style="width:100%" 
                                    onfocus="if(band){fDoGet('getSelect.do?axn=getPermisosEdit&trg=tperId4e&modId4e='+this.form.modId4e.value+'&scrId4e='+this.value);band = false;}" 
                                    onchange="fDoGet('getSelect.do?axn=getPermisosEdit&trg=tperId4e&modId4e='+this.form.modId4e.value+'&scrId4e='+this.value)">
                                <html:options collection="pantallasEdit" property="scrId" labelProperty="scrTitle"/></html:select>
                            </div>
                        </logic:equal>
                        <logic:equal value="2" name="ins" scope="request">
                            <div class="form-group col-xs-12">
                                <span><bean:message key="permisos.pantallas"/></span>
                                <html:select  property="scrId4e" styleClass="input" style="width:100%" 
                                    onfocus="if(band1){fDoGet('getSelect.do?axn=getPermisosEditM&trg=tperIdAssign4e&rolId4e='+this.form.rolId4e.value+'&modId4e='+this.form.modId4e.value+'&scrId4e='+this.value);band1 = false;}" 
                                    onchange="fDoGet('getSelect.do?axn=getPermisosEditM&trg=tperIdAssign4e&rolId4e='+this.form.rolId4e.value+'&modId4e='+this.form.modId4e.value+'&scrId4e='+this.value)">
                                <html:options collection="pantallasEdit" property="scrId" labelProperty="scrTitle"/></html:select>
                            </div>
                        </logic:equal>
                    </logic:present>

                    <logic:present name="ins" scope="request">
                        <logic:equal value="0" name="ins" scope="request">
                            <div class="form-group col-xs-12">
                                <span><bean:message key="permisos.permiso"/></span>
                                <html:select property="tperId4e" styleClass="input" style="width:100%">
                                <html:options collection="permisosEdit" property="tperId" labelProperty="tperDescription"/></html:select>
                            </div>
                        </logic:equal>
                        
                        <logic:equal value="2" name="ins" scope="request">
                            <div class="form-group col-xs-12">
                                <span><bean:message key="permisos.permiso"/></span>
                                <html:select property="tperIdAssign4e" styleClass="input" style="width:100%; height:200px;" multiple="true" size="20" >
                                <html:options collection="permisosEdit" property="tperId" labelProperty="tperDescription"/></html:select>
                            </div>
                        </logic:equal>
                    </logic:present>

                    <logic:present name="ins" scope="request">
                    <logic:equal value="1" name="ins" scope="request">
                        <div class="form-group col-xs-12">
                            <span><bean:message key="permisos.status"/></span>
                            <html:select property="status4e" styleClass="input" style="width:100%" >
                            <html:options collection="statusEdit" property="key" labelProperty="value"/></html:select>
                        </div>
                    </logic:equal>
                    </logic:present>
                    <div class="form-group col-xs-12" align="right">
                        <logic:present name="ins" scope="request">
                            <logic:equal value="0" name="ins" scope="request">
                                <button  data-toggle="tooltip" title="Guardar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnInsert(this.form); return false;">
                                    <span class="glyphicon glyphicon-floppy-disk"></span></button>
                            </logic:equal>
                            <logic:equal value="1" name="ins" scope="request">
                                <button  data-toggle="tooltip" title="Guardar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEdit(this.form); return false;">
                                    <span class="glyphicon glyphicon-floppy-disk"></span></button>
                            </logic:equal>
                            <logic:equal value="2" name="ins" scope="request">
                                <button  data-toggle="tooltip" title="Guardar" class="boton" name="botonAsign" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAsign(this.form); return false;">
                                    <span class="glyphicon glyphicon-floppy-disk"></span></button>
                            </logic:equal>
                        </logic:present>
                                
                                <button  data-toggle="tooltip" title="Cancelar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()">
                                    <span class="glyphicon glyphicon-remove"></span></button>
                    </div>
                </div>
            </div>
        </div>
 <logic:present name="noInsert">
                  <script type="text/javascript">
                  ALERTAGENERAL('<bean:write name="noInsert"/>');

             </script>
             </logic:present>

<logic:present name="correcto">
<script language="javaScript" type="text/javascript">
     //alert("entre");
     //alert(this.form.modId.value);
     fAlertCorrecto(document.forms[0]);

</script>
</logic:present>
 <logic:present name="RolDuplicado">
                  <script type="text/javascript">
                  ALERTAGENERAL('<bean:write name="RolDuplicado"/>');

             </script>
             </logic:present>
</html:form>
<!--aqui termina el contenido de la pagina-->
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
