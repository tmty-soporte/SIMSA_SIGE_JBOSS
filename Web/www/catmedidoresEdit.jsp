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
<title><bean:message key="medidores.title"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/catmedidores.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<table width="380px" style="height:320px" width="100%"><tr><td align="center">
<html:form method="post" action="/catmedidores.do">
<html:hidden property="axn"/>
<html:hidden property="medId4e"/>
<!--aqui empiezan los campos-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="1" align="center">
	<tr><td class="headerTable" colspan="2">Medidores</td></tr>
	<tr>
		<td class="headerTable" align="right"><bean:message key="medidores.desc"/></td>
		<td><html:text styleClass="input" property="medDescription4e" onkeypress="if(obtenTecla(event)=='13')return false;" maxlength="80"/></td>
	</tr>
        <tr>
		<td class="headerTable" align="right"><bean:message key="medidores.status"/></td>
                  <logic:present name="medidores.tipoStatusEdit" scope="session">
                  <td align="left"><html:select property="medStatus4e" styleClass="input" style="width:99%">
                    
                      <html:options collection="medidores.tipoStatusEdit" property="key" labelProperty="value"/></html:select></td>       
        </logic:present>
	</tr>
	<tr>
		<td colspan="2" align="right">
			<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if( fvalidaCamposInsert(this.form) ) fBtnSend(this.form);"><img src="img/botonguardar1.gif" border="0" alt="Guardar" title="Guardar"></button>
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="window.close()"><img src="img/botoncancelar1.gif" border="0" alt="Cancelar" title="Cancelar"></button>
		</td>
	</tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
<!--INDNJC :D-->
