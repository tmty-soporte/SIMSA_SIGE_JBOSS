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
<title><bean:message key="cajaexterna.title"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/cajaExternaPopUp.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<table width="380" align="center">
<tr>
<td height="320" align="center">
<html:form method="post" action="/cajaexterna.do">
<html:hidden property="axn"/>
<html:hidden  property="paymentBarCode"/>
<!--aqui empiezan los campos-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="1" align="center">
	<tr><td class="headerTable" colspan="2" align="center"><bean:message key="cajaexterna.importepagado"/></td></tr>
       <tr>     
		<td class="headerTable" align="right"><bean:message key="cajaexterna.cuenta"/>:</td>
                <logic:present name="cuenta" scope="request">
		<td class="fieldDis"><bean:write name="cuenta" scope="request"/></td>
                </logic:present>
	</tr>
	<tr>
		<td class="headerTable" align="right"><bean:message key="cajaexterna.importe"/>:</td>
		<td><html:text styleClass="input" property="importe" maxlength="20"  onkeypress="if(obtenTecla(event)==13)return false;"/></td>
	</tr>
        <logic:present name="BarCodeError" scope="request">
            <tr>
                <td class="error" align="center" colspan="2">
                   <bean:message key="cajaexterna.codigoincorrecto"/>
                </td>
            </tr>
        </logic:present>
	<tr>
		<td colspan="2" align="right">
                <logic:notPresent name="BarCodeError" scope="request">
			<button class="boton" onclick="sendvalInsertStatusImport(this.form); " onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img alt="Guardar" src="img/botonguardar1.gif" border="0"></button>
                </logic:notPresent>
			<button class="boton" onclick="window.close()" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img alt="Cerrar" src="img/botoncancelar1.gif" border="0"></button>
		</td>
	</tr>    
</table>
<td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>

