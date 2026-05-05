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
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
<meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title><bean:message key="inspecciones.corregirGiro"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/inspecciones.js" type="text/javascript"></script>
</head>
<body class="popupCobros">
<!--aqui empieza el contenido de la pagina-->
<table width="800" align="center">
<tr >
<td  align="center" height="400">
<html:form method="post" action="/inspections.do">
<html:hidden property="axn"/>
<html:hidden property="prioridadCuenta"/>
<html:hidden property="prioridadTemporal"/>
<html:hidden property="bandTarifa2"/>

<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb" width="98%"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg" width="98%">
<table border="0" cellspacing="0">
			<tr >
              <td class="tableTitle" colspan="8" ><bean:message key="servicios.concepto"/></td>
            </tr>
			<tr ><td colspan="3"><table border="0" cellspacing="1" width="725">
            <tr>
                <td class="headerTable" width="10"><bean:message key="servicios.tarifa"/></td>
                <td width="230">
                    <html:select property="tarifaCombo" styleClass="input" style="width:100%" onchange="fChangeComboTarifa(this.form);"><%--fDoGet('getSelect.do?axn=getTARID&trg=giro&rteId='+this.value);--%>
                       <html:options collection="tarifa.TARID" property="rteId" labelProperty="rteDescription"/>
                    </html:select>
                </td>
                <td class="headerTable" width="10"><bean:message key="servicios.giro"/></td>
                <td width="400">
                    <html:select property="giro4e" styleClass="input" style="width:100%">
                       <html:options collection="giro.GIRID" property="indId" labelProperty="indDescription"/>
                    </html:select>
                </td>
			</tr></table></td></tr>

<tr class="headerTable">
            <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
            <th><bean:message key="servicios.idconcepto"/></th>
            <th><bean:message key="servicios.concepto"/></th>
        </tr>
<%boolean toogle = false;%>
<logic:present name="conceptos" scope="request"><logic:iterate name="conceptos" id="con" type="com.tecmty.db.bean.CatConceptsDO">
    <%toogle = !toogle;%>
	<tr align="center" class="tableResults<%=toogle?0:1%>">
            <td align="center" width="10"><html:multibox property="cbId"  onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="con" property="pk"/></html:multibox></td>
            <td align="center" width="80"><bean:write name="con" property="conId"/></td>
            <td align="left" width="600"><bean:write name="con" property="conDescription"/></td>
	</tr>
</logic:iterate>

	 <logic:present name="conceptosCuenta" scope="request"><logic:iterate name="conceptosCuenta" id="conCuenta" type="com.tecmty.db.bean.AccxConceptsDO">
		<td><script type="text/javascript">HabilitaCheck('<bean:write  name="conCuenta" property="conId"/>',document.forms[0]);</script></td>
	 </logic:iterate>
	 </logic:present> 
	 

</logic:present>
<logic:notPresent name="conceptos" scope="request"><tr align="center" class="tableResults0"><td colspan="7" class="error" align="center">SIN DATOS</td></tr></logic:notPresent>
<logic:present name="cerrarPopUp" scope="request">
	<td><script type="text/javascript">cerrarPopUp();</script></td>
</logic:present>
	<tr>
		<td colspan="8" align="right">
          <button name="botonGuardar" class="boton" onclick="fBtnGuardarServicios(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img name="imgBtn" src="img/botonguardar1.gif" border="0" alt="Guardar"></button>
		  <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.close()"><img src="img/botonsalir1.gif" border="0" alt="Cancelar"></button>
		</td>
	</tr>

</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb" width="98%"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
</html:form>
</td></tr></table>

<!--aqui termina el contenido de la pagina-->
</body>
</html>

