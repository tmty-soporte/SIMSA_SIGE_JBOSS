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
<title><bean:message key="cobros.reimpresion"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/cobros.js" type="text/javascript"></script>
</head>
<body class="popupCobros" onkeydown="return hotkeyRePrint(event, document.forms[0],<%=((java.util.ArrayList)request.getAttribute("ultimosTickets")).size()%>);">
<!--aqui empieza el contenido de la pagina-->
<table width="100%" style="height:100%"><tr><td align="center">
<html:form method="post" action="/cobros.do">
<html:hidden property="axn"/>
<html:hidden property="payMasterId"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb" width="98%"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg" width="98%">
<table border="0" height="380" cellspacing="0">
	<%--<tr><td align="center" class="headerTable" colspan="2">Pagos</td></tr>--%>
	<tr valign="top"><td><table width="290" border="0">
            <tr>
                <td nowrap class="tableTitle" align="center" colspan="4" ><bean:message key="cobros.reimpresion"/></td>
            </tr>
            <tr class="headerTable">
                <th></th>
                <th><bean:message key="cobros.fecha"/></th>
                <th><bean:message key="cobros.sucursal"/></th>            
                <th><bean:message key="cobros.cantidadDesc"/></th>
            </tr>
            <%	boolean toogle = false;
            %><logic:present name="ultimosTickets" scope="request"><logic:iterate name="ultimosTickets" id="hisTicket" type="com.tecmty.db.bean.HisTicketVO">
            <%	toogle = !toogle;
            %>
            <tr align="center" class="tableResults<%=toogle?0:1%>">
                <td width="10%" align="left" class="fieldDis"><html:radio value='<%=hisTicket.getPk()%>' property="cbId" onclick="fllave(this);" onkeypress="if(obtenTecla(event)=='13'){fPrintTicket(this.form);}"/></td>
                <td width="30%" align="right" class="fieldDis"><bean:write name="hisTicket" property="paymentDateString"/></td>
                <td width="30%" align="right" class="fieldDis"><bean:write name="hisTicket" property="paymentLocDescription"/></td>
                <td width="30%" align="right" class="fieldDis"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="hisTicket" property="paymentAmountApplied" /></fmt:formatNumber></td>
            </tr>
            </logic:iterate></logic:present>
            <logic:empty name="ultimosTickets" scope="request"><tr align="center" class="tableResults0"><td colspan="7" class="error" align="center">CUENTA SIN PAGOS</td></tr></logic:empty>
	</table></td>
        <tr  valign="bottom">
            <td colspan="2" align="right" height="30"><button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fPrintTicket(this.form);"><img src="img/botonelegir1.gif" border="0" alt="Imprimir"></button></td>
	</tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb" width="98%"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<!--aqui terminan los filtros-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
<!--INDNJC :D-->
