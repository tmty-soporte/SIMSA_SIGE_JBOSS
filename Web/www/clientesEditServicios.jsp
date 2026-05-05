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
<title><bean:message key="clientes.title"/></title>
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
    <script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
    
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/servicios.js" type="text/javascript"></script>

<!-- datetimepicker -->
    <script src="js/moment.js"></script>
    <script type="text/javascript" src="js/es.js"></script>
    <script src="js/transition.js"></script>
    <script src="js/collapse.js"></script>
    <script src="js/bootstrap-datetimepicker.min.js"></script>
    <link rel="stylesheet" type="text/css" href="js/bootstrap/bootstrap-datetimepicker.min.css">}
    
    <style type="text/css">
		.bootstrap-datetimepicker-widget table
                    {
                        width: auto;
                      font-size: 13px;
                      color: black;
               
                        }
                        .bootstrap-datetimepicker-widget.dropdown-menu
                    {
                        width: auto;
                   
                        }
	</style>
        
    <script type="text/javascript">
    jQuery(document).ready(function($){
		        $('.datetimepicker').datetimepicker({
		            format:'DD/MM/YYYY', 
		            ignoreReadonly:true
		        });
                    });
    </script>
</head>
<!-- <body class="skin-TecnoMTY-light popup" onload="fOnLoadPopUp()"> -->
<body class="skin-TecnoMTY-light popup" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0)">
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/servicios.do">
<html:hidden property="axn"/>
<html:hidden property="clnId4e"/>
<html:hidden property="clnFactibilidad4e"/>
<!--aqui empiezan los campos-->
<script type="text/javascript">
                /* function fAlerta(alerta){
                    ALERTAGENERAL(alerta);
                } */
                 function ALERTAGENERAL(mensaje) {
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

<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong>Clientes</strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
    <div class="box box-default">
        <div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
            <div class="form-group col-sm-4">
                <span style="width: 100%"><bean:message key="clientes.clientefactibilidad"/>:</span>
                <html:checkbox property="checkclnFactibilidad4e" value="1"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.tipoper"/>:</span>
                <logic:present name="clientes.tipoClienteEdit" scope="session">
                    <html:select property="clnType4e" styleClass="input"  onchange="ftipoCliente(clnType4e, clnApPat4e, clnApMat4e, clnCURP4e);" style="width:100%">
                        <html:options collection="clientes.tipoClienteEdit" property="key" labelProperty="value"/>
                    </html:select>
                </logic:present>
            </div>
            <div class="form-group col-sm-2">
                <span><bean:message key="clientes.rfc"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnRFC4e); espacios(clnRFC4e);" styleClass="input" property="clnRFC4e" style="width:100%" maxlength="13" />
            </div>
            <div class="form-group col-sm-2">
                <span><bean:message key="clientes.curp"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnCURP4e); espacios(clnCURP4e)" styleClass="input" property="clnCURP4e" style="width:100%" maxlength="18" />
            </div>
            
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.name"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnName4e); espacios(clnName4e);" styleClass="input" property="clnName4e" maxlength="250" style="width:100%"/>
            </div>
            
            <div class="form-group col-sm-4">
                <logic:notEqual name="altaContratoForm" property="clnType4e" value="MORAL">
                    <span><bean:message key="clientes.app"/>:</span>
                    <html:text onblur="fcambiaMayuscula(clnApPat4e); espacios(clnApPat4e);" styleClass="input" property="clnApPat4e" style="width:100%"/>
                </logic:notEqual>
                <logic:equal name="altaContratoForm" property="clnType4e" value="MORAL">
                    <span><bean:message key="clientes.app"/></span>
                    <html:text styleClass="inputDis" disabled="true" property="clnApPat4e" style="width:100%" maxlength="80"/>
                </logic:equal>
            </div>
            <div class="form-group col-sm-4">
                <logic:notEqual name="altaContratoForm" property="clnType4e" value="MORAL">
                    <span><bean:message key="clientes.apm"/>:</span>
                    <html:text onblur="fcambiaMayuscula(clnApMat4e)" styleClass="input" property="clnApMat4e" maxlength="80" style="width:100%" />
                </logic:notEqual>
                <logic:equal name="altaContratoForm" property="clnType4e" value="MORAL">
                    <span><bean:message key="clientes.apm"/>:</span>
                    <html:text styleClass="inputDis" disabled="true" property="clnApMat4e" maxlength="80" style="width:100%"/>
                </logic:equal>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.callefis"/>:</span>
                <html:select styleClass="input" property="clnTipoClnFis4e" onchange="" style="width:100%;">
                    <html:options collection="tipocalle.STTEdit" property="sttDescription" labelProperty="sttDescription"/>
                </html:select>
            </div>
            <div class="form-group col-sm-4">
                <span><br></span>
                <html:text onblur="fcambiaMayuscula(clnCalleFis4e); espacios(clnCalleFis4e);" property="clnCalleFis4e"  maxlength="100" styleClass="input"  style="width: 100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.colonia"/>:</span>
                <!--<html:text styleClass="input" maxlength="80" property="clnColoniaFis4e" style="width:97%"/>-->
                <html:select property="clnColoniaFis4e" styleClass="input"  onchange="fGetCP(this.form)" style="width:98%">
                <html:options collection="catcoloniasEdit" property="key" labelProperty="value"/></html:select></td>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.mail"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnEMail4e); espacios(clnEMail4e);" styleClass="input" property="clnEMail4e" maxlength="250" style="width:100%" />
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.bday"/></span>
                <div class="input-group date datetimepicker" style="width:100%">
                    <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaBday" readonly="true"/>
                    <span style="padding: 3px 6px" class="input-group-addon">
                        <i class="glyphicon glyphicon-calendar"></i>
                    </span>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.zipcode"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnCPFis4e)" property="clnCPFis4e"  maxlength="10" styleClass="input" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.numext"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnNumExtFis4e)" property="clnNumExtFis4e"  maxlength="8" styleClass="input" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.numint"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnNumIntFis4e);" property="clnNumIntFis4e"  maxlength="20" styleClass="input" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.ciudad"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnCiudadFis4e); espacios(clnCiudadFis4e);" property="clnCiudadFis4e"  maxlength="20" styleClass="input" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="clientes.estado"/>:</span>
                <html:text onblur="fcambiaMayuscula(clnEstadoFis4e); espacios(clnEstadoFis4e);" property="clnEstadoFis4e"  maxlength="30" styleClass="input" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                    <div class="input-group" style="width: 100%;">
                        <div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="clientes.tel"/>:</span></div>
                        <div class="col-xs-4"><span><bean:message key="clientes.tel"/>2:</span></div>
                        <div class="col-xs-4"><span><bean:message key="clientes.cel"/>:</span></div>
                    </div>
                       
                  <div class="input-group" style="width: 100%;height: 27px;">
                        <html:text  styleClass="input" style="width:32%" property="clnTel4e" maxlength="15"/>
                        <html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="clnTel24e" maxlength="15"/>
                        <html:text  styleClass="input" style="width:32%" property="clnTelcel4e" maxlength="15"/>
                  </div>
            </div>
            
            <div class="form-group col-sm-12" align="right">
                <logic:present name="clientes.popup" scope="request">
                <logic:equal value="0" name="clientes.popup" scope="request">
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCamposInsert(this.form))AltaCliente(this.form);return false;" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                </logic:equal>
                <logic:notEqual value="0" name="clientes.popup" scope="request">
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCamposInsert(this.form))ActualizaCliente(this.form);return false;" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                </logic:notEqual>
            </logic:present>
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
            </div>
        </div>
    </div>
</div>
<!--aqui termina el contenido de la pagina-->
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