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
<title><bean:message key="cajaexterna.tituloImp"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
</head>
<body onload="fOnLoad();window.print()" >
   <!--aqui empieza el contenido de la pagina-->
<h2 align="center"><bean:message key="cajaexternafile.tituloImp"/></h2>
<logic:present name="cajaexternafile.regimprimir" scope="request">
<% int i = 0;%>
<logic:iterate name="cajaexternafile.regimprimir" id="payments2" type="com.tecmty.db.bean.Payments2VO">
<% if(i == 0){ %>
	<h3 align="center"><bean:message key="cajaexterna.establecimiento"/>: <bean:write name="payments2" property="storeDescription"/></h3>
<%} i++; %>
</logic:iterate>
</logic:present>
<table width="100%">
<tr>
<td align="center">
<html:form method="post" action="/cajaexternafile.do">
<html:hidden property="axn"/>

<!--aqui empieza el grid de resultados-->
<table border="0" cellspacing="1">
<tr class="headerGrid">
<th><bean:message key="cajaexterna.cuenta"/></th>
<th><bean:message key="cajaexterna.folio"/></th>
<th><bean:message key="cajaexterna.tipofolio"/></th>
<th><bean:message key="cajaexterna.saldoempresa"/></th>
<%--<th><bean:message key="cajaexterna.saldolimpieza"/></th>--%>
<th><bean:message key="cajaexterna.pagoempresa"/></th>
<th><bean:message key="cajaexterna.statusPago"/></th>
<%--<th><bean:message key="cajaexterna.pagolimpieza"/></th>--%>
<logic:present name="cajaexternafile.regimprimir" scope="request">
<logic:iterate name="cajaexternafile.regimprimir" id="payments2" type="com.tecmty.db.bean.Payments2VO">
<tr align="center">

<td>
    <logic:notEqual value="0" name="payments2" property="cuenta">
        <bean:write name="payments2" property="cuenta"/>
    </logic:notEqual>
</td>
<td>
    <logic:notEqual value="0" name="payments2" property="folio">
        <bean:write name="payments2" property="folio"/>
    </logic:notEqual>
</td>
<td><bean:write name="payments2" property="folReqTypeDesc"/></td>
<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="payments2" property="saldoEmpresa"/></fmt:formatNumber></td>
<%--<td><bean:write name="payments2" property="saldoLimpieza" formatKey="cobros.formatoCantidad"/></td>--%>
<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="payments2" property="pagoEmpresa"/></fmt:formatNumber></td>
<td><bean:write name="payments2" property="statusPagoCe"/></td>
<%--<td><bean:write name="payments2" property="pagoLimpieza" formatKey="cobros.formatoCantidad"/></td>--%>
</logic:iterate>
</logic:present>
</table>
<!--aqui termina el grid de resultados-->
<table border="0" cellspacing="1" align="center">
<tr class="headerGrid">
<th><bean:message key="cajaexterna.totalrecibosrecibidos"/></th>
<th><bean:message key="cajaexterna.totalreciboscobrados"/></th>
<th><bean:message key="cajaexterna.totalempresa"/></th>
<%--<th><bean:message key="cajaexterna.totallimpieza"/></th>--%>
<th colspan="2"><bean:message key="cajaexterna.totalgeneral"/></th>
</tr>
<tr align="center">
<td align="center">
<logic:present name="recibocobrado" scope="session">
<bean:write name="recibocobrado" scope="session"/>
</logic:present>
</td>
<td>
<logic:present name="recibovalido" scope="session">
<bean:write name="recibovalido" scope="session"/>
</logic:present>
</td>
<td align="center">
<logic:present name="totalempresa" scope="session">
<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalempresa" scope="session"/></fmt:formatNumber>
</logic:present>
</td>
<td align="center">
<%--
<logic:present name="totallimpieza" scope="session">
<bean:write name="totallimpieza" scope="session" formatKey="cobros.formatoCantidad"/>
</logic:present>
--%>
</td>
<td align="center">
<logic:present name="totalgeneral" scope="session">
<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalgeneral" scope="session"/></fmt:formatNumber>
</logic:present>
</td>
</tr>
</table>
</html:form>
</td>
</tr>
</table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
