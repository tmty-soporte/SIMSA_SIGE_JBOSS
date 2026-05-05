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
<title><bean:message key="usuarios.title"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/permissions.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<table width="380px" style="height:320px"><tr><td align="center">
<html:form method="post" action="/Permissions.do">
<html:hidden property="axn"/>
<!--aqui empiezan los campos-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="1" align="center">
	<tr><td class="headerTable" colspan="2">Permisos</td></tr>
        <tr>
		<td class="headerTable" align="right">Funcionalidad: </td>

		<td align="left"><html:select style="width:12em" styleClass="input" property="funcId4e" onchange="fDoGet('getSelect.do?axn=getRoles2&trg=rolId4e&funId='+this.value)">
        <html:options collection="Permisoins.FUNCIONID" property="funId" labelProperty="funDescription"/></html:select></td>
	</tr>        
	<tr>
		<td class="headerTable" align="right">Permiso: </td>

		<td align="left"><html:select style="width:12em" styleClass="input" property="permisoId4e" >
        <html:options collection="Permisoins.PERMISOID" property="tperId" labelProperty="tperDescription"/></html:select></td>
	</tr>
	<tr>
		<td class="headerTable" align="right">Rol: </td>
		<td align="left"><html:select style="width:12em" styleClass="input" property="rolId4e" onchange="fDoGet('getSelect.do?axn=getPermissions2&trg=permisoId4e&rolId='+this.value)">
        <html:options collection="Permisoins.ROLID" property="rolId" labelProperty="rolName"/></html:select></td>
	</tr>
	<tr>
		<td colspan="2" align="right">
                        <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnInsert(this.form);"><img src="img/botonguardar1.gif" border="0" alt="Guardar"></button>&nbsp;
			<button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close()"><img src="img/botoncancelar1.gif" border="0" alt="Cancelar"></button>
		</td>
	</tr>
 <logic:present name="noInsert">
                  <script type="text/javascript">
                  alert('<bean:write name="noInsert"/>');
                    
             </script>
             </logic:present>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
<!--INDNJC :D-->