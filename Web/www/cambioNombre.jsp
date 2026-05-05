<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session">
    <logic:redirect forward="noSession"/>
</logic:notPresent>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         
    <meta http-equiv="X-UA-Compatible" content="IE=7.5">
    <title><bean:message key="cambionombre.title"/></title>
    <link rel="stylesheet" type="text/css" href="css/styles.css">
    <script language="javaScript" src="js/general.js" type="text/javascript"></script>
</head>
<body class="popup" onload="fOnLoadPopUp()">
<!--aqui empieza el contenido de la pagina-->
<table width="800" style="height:400px"><tr><td align="center">
<!--aqui empiezan las etiquetas-->
<table width="780" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table width="780" border="0" cellspacing="1" align="center">
	<tr><td class="headerTable" colspan="2">DOCUMENTACIÓN NECESARIA PARA EL CAMBIO DE PROPIETARIO</td></tr>
	<tr><td valign="top" ><table width="100%" border="0">
	<tr>
		<td  class="headerTable" align="center">RESIDENCIAL</td>
	</tr>
	<tr>
		<td  class="headerTable" align="left">1.- RECIBO DE SERVICIO PAGADO</td>
	</tr>
	<tr>
		<td  class="headerTable" align="left">2.- DOCUMENTO QUE ACREDITA LA PROPIEDAD (PREDIAL, ESCRITURA, COMPRA-VENTA, TARJETA DE INSEN)</td>
        </tr>
        <tr>
		<td  class="headerTable" align="left">3.- COPIA DE IDENTIFICACIÓN OFICIAL</td>
        </tr>
	</table></td>	
	<td ><table width="100%" border="0">
	<tr>
		<td  class="headerTable" align="center">COMERCIAL</td>
	</tr>
	<tr>
		<td  class="headerTable" align="left">1.- RECIBO DE SERVICIO PAGADO</td>
	</tr>
	<tr>
		<td  class="headerTable" align="left">2.- RFC</td>
        </tr>
        <tr>
		<td  class="headerTable" align="left">3.- ALTA DE HACIENDA</td>
        </tr>
        <tr>
		<td  class="headerTable" align="left">4.- DOCUMENTO QUE ACREDITA LA PROPIEDAD EN CASO DE SER DUEÑO (PREDIAL, ESCRITURA, COMPRA-VENTA, TARJETA DE INSEN)</td>
        </tr>
        <tr>
		<td  class="headerTable" align="left">5.- CONTRATO DE ARRENDAIENTO EN CASO DE SER RENTA</td>
        </tr>
        <tr>
		<td  class="headerTable" align="left">6.- ACTA CONSTITUTIVA EN CASO DE SER DE CAPITAL VARIABLE</td>
        </tr>
        <tr>
		<td  class="headerTable" align="left">7.- IDENTIFICACION OFICIAL DEL REPRESENTANTE LEGAL</td>
        </tr>
	</table></td>
	</tr>
	<tr>
		<td colspan="2" align="right">
			<button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close()"><img src="img/botoncancelar1.gif" border="0" alt="Salir"></button>
		</td>
	</tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan las etiquetas-->
</td>
</tr>
</table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
