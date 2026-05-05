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
<title>Calculadora</title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/cobros.js" type="text/javascript"></script>
</head>
<body class="popupCobros" onload="fLoadCalculadoraCuenta( document.forms[0] );" onkeydown="return hotkeyCalculadoraCuentas(event, document.forms[0] );">
<!--aqui empieza el contenido de la pagina-->
<table width="100%" style="height:100px"><tr><td align="center">
<html:form method="post" action="/cobros.do">
<html:hidden property="axn"/>
<html:hidden property="sumaReset"/>
<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb" width="98%"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg" width="98%">
<table border="0"  height="300px" cellspacing="0">
        <tr height="5%">
            <td width="30%" align="rigth" class="headerTable"><bean:message key="cobros.cuenta"/></td>
            <td width="70%" align="center" >
                <html:text styleClass="input"  property="accId4suma" onkeypress="return fOnEnterCalculadoraCuenta( event, this.form );"  style="width:98%; "/>
            </td>
        </tr>
        <tr  height="90%" valign="top" ><td colspan="2">
        <!--aqui empieza el grid de resultados-->
        <table width="500"  border="0" cellspacing="1">
            <tr class="headerGrid">
                <th><bean:message key="cobros.cuenta"/></th>
                <th><bean:message key="cobros.totalservicio"/></th>
                <%--<th><bean:message key="cobros.totallimp"/></th>
                <th><bean:message key="cobros.totalgral"/></th>--%>
            </tr>
            <%	boolean toogle = false;
            %><logic:present name="sumaCuentas" scope="request"><logic:iterate name="sumaCuentas" id="cuentas" type="com.tecmty.db.bean.PaysVO">
            <%toogle = !toogle;
            %><tr align="right" class="tableTotalResults<%=toogle?0:1%>">
                <td align="right"><bean:write name="cuentas" property="accId"/></td>
                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="cuentas" property="totalEmpresa"/></fmt:formatNumber></td>
                <%--<td align="right"><bean:write name="cuentas" property="totalLimpieza" formatKey="cobros.Cantidad"/></td>
                <td align="right"><bean:write name="cuentas" property="total" formatKey="cobros.Cantidad"/></td>--%>
            </tr>
            </logic:iterate></logic:present>
            <logic:notPresent name="sumaCuentas" scope="request">
            <tr align="center" class="tableResults0"><td colspan="10" class="error" align="center">SIN DATOS A SUMAR<script></script></td></tr></logic:notPresent>
            <%--<logic:present name="datosEnCaptura" scope="request"><tr align="center" class="tableResults0"><td colspan="11" class="error" align="center"><script> alert('Imposible Guardar\n\nNo existen Datos Capturados');</script></td></tr></logic:present>--%>
            <logic:present name="sumaTOTAL" scope="request">
            <tr align="center" class="headerTable">
                <td colspan="4">&nbsp;</td>
            </tr>
            <tr align="rigth" class="fieldDisSubtotal">
                <td>&nbsp;</td>
                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sumaTOTAL" property="totalEmpresa"/></fmt:formatNumber></td>
                <%--<td><bean:write name="sumaTOTAL" property="totalLimpieza" formatKey="cobros.formatoCantidad"/></td>
                <td><bean:write name="sumaTOTAL" property="total" formatKey="cobros.formatoCantidad"/></td>--%>
            </tr>
            </logic:present>
        </table>
        <!--aqui termina el grid de resultados-->  
        </td></tr>
        <tr  height="5%">
        
            <td colspan="2" align="right">
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCalculadoraCuenta(this.form);"><img src="img/botoncalcular1.gif" border="0" alt="Sumar"></button>
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fReCalculator(this.form);"><img src="img/botoncalculonuevo1.gif" border="0" alt="Nuevo Calculo"></button>
            </td>
	</tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb" width="98%"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<%--aqui terminan los filtros--%>
</html:form>
</td></tr></table>
<%--aqui termina el contenido de la pagina--%>
</body>
</html>
<%--INDNJC :D--%>