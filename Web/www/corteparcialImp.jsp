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
<title><bean:message key="corteP.title"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
</head>
<body onload="fOnLoad();window.print()" >
   <!--aqui empieza el contenido de la pagina-->
<h2 align="center" class="fontToPrintBold"><bean:message key="corteP.title"/></h2>
<table width="100%"><tr><td align="center">
<html:form method="post" action="/corteParcial.do">
<html:hidden property="axn"/>
<!--aqui empiezan los campos-->
<table border="0" align="center" cellspacing="5" width="250" class="fontToPrint">
    <tr><td><table>
            <tr>
                <td align="left"><bean:message key="cobros.usuario"/> : <bean:write name="datosCajera" property="usuarioName"/></td>
            </tr>
            <tr>    
                <td align="left"><bean:message key="cobros.caja"/> : <bean:write name="datosCajera" property="cdskId"/></td>
            </tr>
            <tr>
                <td align="left"><bean:message key="cobros.fecha"/> : <bean:write name="corteCajera" property="pcdskbDateString"/></td>
            </tr>
    </table></td></tr>
    <tr><td><table>
            <tr>
                <td width="40%" align="left"><bean:message key="corteP.concepto"/></td>
                <td width="15%" align="center"><bean:message key="corteP.cantidad"/></td>
                <td width="45%" align="right"><bean:message key="corteP.monto"/></td>
            </tr>
            <tr><td>&nbsp;</td></tr>
            <tr>
                <td><bean:message key="corteP.moneda"/></td>
                <td></td><td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="corteInsertado" property="pcdskbCoinsAmount"/></fmt:formatNumber></td>
            </tr>
            <tr>
                <td><bean:message key="corteP.billete"/></td>
                <td></td><td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="corteInsertado" property="pcdskbBillsAmount" /></fmt:formatNumber></td>
            </tr>
            <%--
            <tr>
                <td width="40%"><bean:message key="corteP.vales"/></td>
                <td width="15%"><bean:write name="corteInsertado" property="pcdskbBondsQuantity"/></td>
                <td width="45%" align="right"><bean:write name="corteInsertado" property="pcdskbBondsAmount" formatKey="cobros.formatoCantidad2"/></td>
            </tr>
            --%>
            <tr>
                <td><bean:message key="corteP.voucher"/></td>
                <td><bean:write name="corteInsertado" property="pcdskbVoucherQuantity"/></td>
                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="corteInsertado" property="pcdskbVoucherAmount"/></fmt:formatNumber></td>
            </tr>
            <tr>
                <td><bean:message key="corteP.cheques"/></td>
                <td><bean:write name="corteInsertado" property="pcdskbCheckQuantity"/></td>
                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="corteInsertado" property="pcdskbCheckAmount"/></fmt:formatNumber></td>
            </tr>
            <tr>
                <td colspan="3">&nbsp;</td>
            </tr>
            <tr>
                <td colspan="2" align="right"><bean:message key="corteP.total"/> : </td>
                <td align="right"><bean:write name="total"/></td>
            </tr>
    </table></td></tr>
</table>
<tr><td><table align="center">
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
    <tr>
        <td>_______________________________</td>
    </tr>
    <tr>
        <td class="fontToPrint" align="center"><bean:message key="corteP.nomFirma"/></td>
    </tr>
</table></td></tr>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
<!--INDNJC :D-->
