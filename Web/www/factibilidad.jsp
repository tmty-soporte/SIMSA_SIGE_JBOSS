<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<table width="100%" style="height:100%"><tr><td align="center">
<html:form method="post" action="/factibilidad.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="0">
<logic:notPresent name="busquedafactRow" scope="request">
           <jsp:useBean id="busquedafactRow" class="com.tecmty.db.bean.ServiciosVO" scope="request"/>
            </logic:notPresent>
	     <tr><td class="headerTable" colspan="3" align="center"><bean:message key="servicios.altafactibilidades"/></td></tr> 
	 <tr>
	 	<td align="right" class="headerTable"><bean:message key="servicios.cliente"/></td>
		<td><html:text styleClass="input"  property="clnId" onkeypress="fBtnValBuscarCliente(this.form);"/></td>
		<td><button class="boton" onclick="fBtnEncuentraCliente(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonencontrar1.gif" border="0" alt="Encontrar"/></button></td>
	 </tr>
	 <%--<tr>
	 	<td colspan="3" align="right"><button class="boton" onclick="fBtnValBuscarCuenta(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonejecutar1.gif" border="0" alt="Buscar"></button></td>
	 </tr>--%>
</table>
<!--aqui empiezan los resultados-->
<table cellspacing="4" cellpadding="0">
<tr valign="top"><td align="right" width="50%"><table border="0" width="100%">
	<tr><td class="headerTable"  align="right"><bean:message key="servicios.titular"/>:</td>
		<td align="left" class="fieldDis" style="width:24em"><bean:write name="busquedafactRow" property="clnApPat"/> <bean:write name="busquedafactRow" property="clnApMat"/> <bean:write name="busquedafactRow" property="clnName"/></td>
	</tr>
	<tr><td class="headerTable" align="right"><bean:message key="servicios.rfc"/>:</td>
		<td align="left" class="fieldDis"><bean:write name="busquedafactRow" property="clnRFC"/></td>
	</tr>
	<tr><td class="headerTable" align="right"><bean:message key="servicios.direccion"/>:</td>
		<td align="left" class="fieldDis"><bean:write name="busquedafactRow" property="clnDirFis"/></td>
	</tr>
	</table></td>
<tr><td class="headerTablesinfondo" colspan="2" align="right">
	<logic:empty name="busquedafactRow" property="clnName">
		<button disabled="true"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botongenerar3.gif" border="0" alt="Generar Mensualidad"/></button>
	</logic:empty>
	<logic:notEmpty name="busquedafactRow" property="clnName">
		<button class="boton" onclick="fBtnGenMensualidad(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botongenerar1.gif" border="0" alt="Generar Mensualidad"/></button>
	</logic:notEmpty>
</td></tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los resultados-->
</html:form>
</td></tr></table>
