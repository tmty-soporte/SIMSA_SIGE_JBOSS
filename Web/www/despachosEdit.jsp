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
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         
<meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title><bean:message key="despachos.title"/> </title>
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
<!-- otras -->
        <!-- jQuery 2.2.3 -->
        <script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
<script src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
<script src="bootbox/bootbox.min.js"></script>

<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/despachos.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<html:form method="post" action="/despachos.do">
    <html:hidden property="axn"/>
    <html:hidden property="ldeptId4e"/>
    <html:hidden property="userId4e"/>

    <div class="col-sm-12 col-centered">
        <h2 class="text-center"><strong><bean:message key="despachos.title"/></strong></h2>
    </div>
    <div class="col-sm-12 col-centered">
        <div class="box box-default">
            <div class="box-body">
                <div class="form-group col-sm-12">
                    <span><bean:message key="despachos.description"/>:</span>
                    <html:text  styleClass="input" property="ldeptDescription4e" onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="30" style="width: 100%;"/>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="despachos.jefeDespacho"/>:</span>
                    <html:text  styleClass="input" property="ldeptBoss4e" onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="40" style="width: 100%;"/>
                </div>
                <logic:present name="despachos.insert" scope="request">
                    <div class="form-group col-sm-12">
                        <span><bean:message key="despachos.nombreUsuario"/>:</span>
                        <html:text styleClass="input" maxlength="10" property="userId" style="width: 100%;"/>
                    </div>
                </logic:present>  
                <logic:present name="despachos.edit" scope="request">
                    <div class="form-group col-sm-12">
                        <bean:message key="despachos.status"/>:
                        <html:select property="ldeptStatus4e" styleClass="input" style="width:100%">   
                            <html:options collection="despachos.tipoStatusEdit" property="key" labelProperty="value"/>
                        </html:select>
                    </div>
                </logic:present>
                <div class="form-group col-sm-12" align="right">
                    <button  data-toggle="tooltip" title="Guardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="if(fvalidaCamposInsert(this.form)) fBtnSend(this.form);">
                        <span class="glyphicon glyphicon-floppy-disk"></span></button>
                    <button data-toggle="tooltip" title="Cancelar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()">
                        <span class="glyphicon glyphicon-remove"></span>
                    </button>
                </div>
            </div>
        </div>
    </div>
</html:form>
</html>