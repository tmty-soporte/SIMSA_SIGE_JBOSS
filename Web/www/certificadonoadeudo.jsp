<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<table width="100%" style="height:100%"><tr><td align="center">
<html:form method="post" action="/certnoadeudo.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<!--nuevo-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="0">
	     <tr><td class="headerTable" colspan="3" align="center"><bean:message key="servicios.certificadonoadeudo"/></td></tr> 
	 <tr>
	 	<td align="right" class="headerTable"><bean:message key="servicios.cuenta"/></td>
		<td><html:text maxlength="15" styleClass="input"  property="accId" onkeypress="fBtnValBuscarCuenta(this.form);"/></td><td><button class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonencontrar1.gif" border="0" alt="Buscar"/></button></td>
	</tr>

	 <%--<tr>
	 	<td colspan="3" align="right"><button class="boton" onclick="fBtnValBuscarCuenta(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonejecutar1.gif" border="0" alt="Buscar"></button></td>
	 </tr>--%>
</table>
<%--aqui pongo el grid de los resultados de anomalia y adeudo--%>
<!--aqui empiezan los resultados-->
<table cellspacing="4" cellpadding="0">
<tr>
<td align="left">
<!--aqui empiezan los botones de edicion-->
	<table cellspacing="0" cellpadding="0"><tr><td>		
		<%--<button class="boton" onclick="fBtnCertificado(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botondetalle1.gif" border="0" alt="Certificado No Adeudo"/></button>--%>
	</td></tr></table>
<!--aqui terminan los botones de edicion-->
</td>


<tr><td colspan="2">
<!--aqui empieza el grid de resultados-->
<table border="0" cellspacing="1">
	<tr class="headerGrid">
		<%--<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>--%>
		<th><bean:message key="servicios.cuenta"/></th>
		<th><bean:message key="servicios.titular"/></th>
		<th><bean:message key="servicios.direccion"/></th>
		<th><bean:message key="servicios.tarifa"/></th>
		<th><bean:message key="servicios.saldopendiente"/></th>
		<th><bean:message key="servicios.periodofacturacion"/></th>
		<th><bean:message key="servicios.medidor"/></th>
		<th><bean:message key="servicios.anomalia"/></th>
	</tr>
<%	boolean toogle2 = false;
%><logic:present name="busquedaAccount" scope="request"><logic:iterate name="busquedaAccount" id="busacc" type="com.tecmty.db.bean.ServiciosVO">
<%	toogle2 = !toogle2;
%>	<tr align="center" class="tableResults<%=toogle2?0:1%>">
		<td><bean:write name="busacc" property="accId"/></td>
		<td><bean:write name="busacc" property="clnApPat"/> <bean:write name="busacc" property="clnApMat"/> <bean:write name="busacc" property="clnName"/></td>
		<td><bean:write name="busacc" property="clnDirFis"/></td>
		<td><bean:write name="busacc" property="rteStatus"/></td>
		<td><bean:write name="busacc" property="adeudo"/></td>
		<td><bean:write name="busacc" property="currentDuoPeriod"/></td>
		<td><bean:write name="busacc" property="accMeter"/></td>
		<td><bean:write name="busacc" property="anmDescription"/></td>
	</tr>
</logic:iterate></logic:present>
        
<logic:notPresent name="busquedaAccount" scope="request"><tr align="center" class="tableResults0"><td colspan="9" class="error" align="center">SIN DATOS</td></tr></logic:notPresent>
</table>

<!--aqui termina el grid de resultados-->
</td></tr>
<tr><td class="headerTablesinfondo" colspan="2" align="right">
<%--<logic:notEmpty name="busacc">
<logic:equal value="NORMAL" name="busacc" property="anmDescriptionString">
	<logic:equal value="0.0" name="busacc" property="adeudo">
		<button  class="boton" onclick="fBtnInsertaCNA(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonguardar1.gif" border="0" alt="Certificado No Adeudo"/></button>
	</logic:equal>
	<logic:notEqual value="0.0" name="busacc" property="adeudo">
		<button  disabled="true" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonguardar3.gif" border="0" alt="Certificado No Adeudo"/></button>
	</logic:notEqual>	
</logic:equal>
<logic:notEqual value="NORMAL" name="busacc" property="anmDescriptionString">
<button disabled="true"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonguardar3.gif" border="0" alt="Certificado No Adeudo"/></button>
</logic:notEqual>
</logic:notEmpty>
<logic:empty name="busacc">
<button disabled="true"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonguardar3.gif" border="0" alt="Certificado No Adeudo"/></button>
</logic:empty>--%>
</td></tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>



<%--aqui termina--%>

<!--aqui empiezan los resultados-->
<!--aqui terminan los resultados-->
</html:form>
</td></tr></table>