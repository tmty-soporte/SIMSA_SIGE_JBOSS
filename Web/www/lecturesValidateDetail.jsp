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
<title><bean:message key="lectures.validacionLecturaDet"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/lectures.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<table width="99%" style="height:320px"><tr><td align="center">
<html:form method="post" action="/lecturesValidate.do">
<html:hidden property="axn"/>
<!--aqui empiezan los campos-->
<table border="0" cellpadding="0" cellspacing="0" align="center">
<tr>
    <td><img border="0" src="img/tl.gif"></td>
    <td class="mtb"></td>
    <td><img border="0" src="img/tr.gif"></td>
</tr>
<tr>
    <td class="mlb"></td>
    <td class="mbg">
        <table border="0" cellspacing="1" align="center">
            <tr>
                <td class="tableTitle"><bean:message key="lectures.validacionLecturaDet"/></td>
            </tr>
            <tr>
                <td>
                    <table border="0" cellspacing="1">
                        <tr class="headerGrid">
                            <th width="10%"><bean:message key="aclara.cuenta"/></th>
                            <th width="15%"><bean:message key="aclara.numSerie"/></th>
                            <th width="25%"><bean:message key="aclara.marca"/></th>
                            <th width="50%"><bean:message key="aclara.dir"/></th>
                        </tr>
                        <%boolean toogle = false;%>
                        <logic:present name="regs" scope="request">
                            <logic:iterate name="regs" id="datos" type="com.tecmty.db.bean.AccountsVO">
                                <%toogle = !toogle;%>	
                                <tr align="center" class="tableResults<%=toogle?0:1%>">
                                    <td align="center"><bean:write name="datos" property="accId"/></td>
                                    <td align="left"><bean:write name="datos" property="accMeter"/></td>
                                    <td align="left"><bean:write name="datos" property="mbrDescription"/></td>
                                    <td align="left"><bean:write name="datos" property="clnDirFis"/></td>
                                </tr>
                            </logic:iterate>
                        </logic:present>
                        <logic:notPresent name="regs" scope="request">
                            <tr align="center" class="tableResults0">
                                <td colspan="4" class="error" align="center">SIN DATOS</td>
                            </tr>
                        </logic:notPresent>
                    </table>
                </td>   
            </tr>
            <tr>
                <td align="right">
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()"><img src="img/botoncancelar1.gif" border="0" alt="Cerrar" title="Cerrar"></button>
                </td>
            </tr>
        </table>
    </td>
    <td class="mrb"></td>
</tr>
<tr>
    <td><img border="0" src="img/bl.gif"></td>
    <td class="mbb"></td>
    <td><img border="0" src="img/br.gif"></td>
</tr></table>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
<!--INDNJC :D-->
