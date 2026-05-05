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
<title><bean:message key="catDescuentos.title"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/roles.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<table width="400" style="height:200px" width="100%"><tr><td align="center">
<html:form method="post" action="/roles.do">
<html:hidden property="axn"/>
<html:hidden property="rolId4e"/>
<!--aqui empiezan los campos-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="1" align="center">
        <tr><td class="tableTitle" colspan="2" align="center"><bean:message key="aclara.usuario"/></td></tr>
        <tr>
            <td class="headerTable" align="left"><bean:message key="aclara.percentLim"/></td>
            <td class="fieldDis" align="right"><bean:write name="datosUsuario" property="ldiscPermittedPercent"/>%</td>
        </tr>
        <tr>
            <td class="headerTable" align="left"><bean:message key="aclara.amountLim"/></td>
            <td class="fieldDis" align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="datosUsuario" property="ldiscPermittedAmount"/></fmt:formatNumber></td>
        </tr>
        <tr>
            <td class="headerTable" align="left"><bean:message key="aclara.amountMax"/></td>
            <td class="fieldDis" align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="datosUsuario" property="maxAmountDiscount"/></fmt:formatNumber></td>
        </tr>
        <tr><td colspan="2">&nbsp;</td></tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
<!--INDNJC :D-->
