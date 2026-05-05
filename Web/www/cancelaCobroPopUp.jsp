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
<title><bean:message key="cancelar.titulo"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<table width="300" align="center">
<tr>
<td align="center" height="400">
<html:form method="post" action="/cancelaCobro.do">
<!--aqui empiezan los campos-->
<table align="center" border="0" width="100%"><tr><td align="center"><html:errors property="mensajeDeError"/></td></tr></table>
<logic:present name="cancelado"> 
    <table align="center" border="0" width="100%">
        <tr>
            <td align="center">
                <bean:message key="cancelar.cancelado"/>
                <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="cancelado" scope="request"/></fmt:formatNumber>
            </td>
        </tr>
    </table>
</logic:present>
<logic:present name="traspasado"> 
    <table align="center" border="0" width="100%">
        <tr>
            <td align="center">
                <bean:message key="cancelar.cancelado"/>
                <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="traspasado" scope="request"/></fmt:formatNumber>
            </td>
        </tr>
    </table>
</logic:present>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>

