<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%--<%@ page import="com.tecmty.Constants"%>
<%@ page import="java.util.Date"%>--%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<table width="100%" style="height:100%"><tr><td align="center">
<html:form method="post" action="/cobros.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<!--aqui empiezan los filtros-->
<table width="1000" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">
<table width="980" border="0" cellspacing="0">
    <tr><td class="tableTitle" colspan="6"><bean:message key="cobros.title2"/></td></tr>
    <tr>
        <td colspan="2"><table width="80%"  border="0" align="center">
            <tr>
                <td width="15%" class="headerTable" align="right"><bean:message key="cobros.caja"/>:</td><td width="10%" align="left" class="fieldDis"><bean:write name="aperturaCaja" property="cdskId"/></td>
                <td width="10%" class="headerTable" align="right"><bean:message key="cobros.usuario"/>:</td><td width="40%" align="left" class="fieldDis"><bean:write name="aperturaCaja" property="usuarioName"/></td>
                <td width="10%" class="headerTable" align="right"><bean:message key="cobros.fecha"/>:</td><td width="15%" align="left" class="fieldDis"><bean:write name="aperturaCaja" property="hcdskDateString"/></td>
            </tr>
        </table></td>
    </tr>
</table>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
<table width="280" cellspacing="4" cellpadding="0">
<tr>
<td align="left">
<!--aqui empiezan los botones de edicion-->

<table cellspacing="0" cellpadding="0"><tr><td>
                <logic:notEqual value="NO" name="botonGuardar">
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="this.form.axn.value='closedCashDesk'; this.form.submit();"><img src="img/botoncerrarcaja1.gif" border="0" alt="Cerrar Caja"></button>
		</logic:notEqual>
                <logic:equal value="NO" name="botonGuardar">
                    <button disabled="true" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="this.form.axn.value='closedCashDesk'; this.form.submit();"><img src="img/botoncerrarcaja3.gif" border="0" alt="" ></button>
		</logic:equal>
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)"><img src="img/botonimprimir1.gif" border="0" alt="Imprimir"></button>
		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)"><img src="img/botondetalle1.gif" border="0" alt="Detalle"></button>
	</td></tr></table>
<!--aqui terminan los botones de edicion-->
</td>
<td align="right">
<!--aqui empiezan los botones de navegacion-->
	<table cellspacing="0" cellpadding="0"><tr><td>
<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
	if(keyPage != null){
		Pager pager = (Pager)session.getAttribute(keyPage);
		if(pager != null && pager.getNumPages() > 0){
			out.println( pager.isFirst() ? "<span class=\"inputDis\">&lt;&lt;</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.first');return false;\">&lt;&lt;</a>");
			out.println(!pager.hasPrev() ? "<span class=\"inputDis\">&lt;</span>"     : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.prev');return false;\">&lt;</a>"     );
			for(int i=pager.getIRange();i<=pager.getFRange();i++)
				out.println(i == pager.getCurrentPage() ? "<span class=\"inputDis\">" + i + "</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.jump'," + i + ");return false;\">" + i + "</a>");
			out.println(!pager.hasNext() ? "<span class=\"inputDis\">&gt;</span>"     : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.next');return false;\">&gt;</a>"    );
			out.println(pager.isLast()   ? "<span class=\"inputDis\">&gt;&gt;</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.last');return false;\">&gt;&gt;</a>");
		  request.setAttribute("tabla",pager.getPage());
		}
	}
%><logic:present name="pager.pageSizes" scope="session">
<html:select property="sel" styleClass="input" onchange="fBtnSubmit(document.forms[0],'pager.setPg',this.value);return false;"><html:options name="pager.pageSizes"/></html:select>
</logic:present>
<logic:present name="invalidoCerrarCaja" scope="request"><script>alert( '<bean:write name="invalidoCerrarCaja"/>' );</script></logic:present>
	</td></tr></table>
<!--aqui terminan los botones de navegacion-->
</td>
</tr>
<tr><td colspan="2">
<!--aqui empieza el grid de resultados-->
	<table border="0" cellspacing="1" align="center">
	<tr class="headerGrid">
		<th><input type="checkbox" name="cbAll"></th>
	    <th>Concepto</th>
		<th>Número</th>
	</tr>
	<tr class="tableResults0">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Consumo</td>
		<td>34</td>
	</tr>
        <%--
	<tr class="tableResults1">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Limpieza</td>
		<td>27</td>
	</tr>
        --%>
	<tr class="tableResults1">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Servicios</td>
		<td>0</td>
	</tr>
	<tr class="tableResults0">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Contratos</td>
		<td>0</td>
	</tr>
	<tr class="tableResults1">
	    <td></td>
		<td align="right">Totales</td>
		<td>61</td>
	</tr>
	</table>
<!--aqui termina el grid de resultados-->
</td></tr>
</table><%--
--<%=(request.getAttribute("invalidoCerrarCaja"))%>--%>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<!--aqui terminan los resultados-->
</html:form>
</td></tr></table>
<%--
<!--aqui empieza el grid de resultados-->
<table width="980"  border="0" cellspacing="1">
    <tr class="headerTable">
    <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
    <th><bean:message key="cobros.concepto"/></th>
    <th><bean:message key="cobros.concepto"/></th>
    </tr>
<%	boolean toogle = false;
%><logic:present name="tabla" scope="request"><logic:iterate name="tabla" id="clientes" type="com.tecmty.db.bean.ClientsDO">
<%toogle = !toogle;
%><tr align="center" class="tableResults<%=toogle?0:1%>">
    <td align="center"><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="clientes" property="pk"/></html:multibox></td>
    <td><bean:write name="clientes" property="clnStatus"/></td>
    <td><bean:write name="clientes" property="clnDirFis"/></td>
    <td><bean:write name="clientes" property="clnRFC"/></td>
    <td><bean:write name="clientes" property="clnCURP"/></td>
    <td><bean:write name="clientes" property="clnTel"/></td>
    <td><bean:write name="clientes" property="clnEMail"/></td>
	</tr>
</logic:iterate></logic:present>
<logic:notPresent name="tabla" scope="request"><tr align="center" class="tableResults0"><td colspan="11" class="error" align="center">SIN DATOS</td></tr></logic:notPresent>
</table>
<!--aqui termina el grid de resultados-->
<!--aqui empieza el grid de resultados-->
	<table border="0" cellspacing="1" align="center">
	<tr class="headerTable">
		<th><input type="checkbox" name="cbAll"></th>
	    <th>Concepto</th>
		<th>Número</th>
	</tr>
	<tr class="tableResults0">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Consumo</td>
		<td>34</td>
	</tr>
	<tr class="tableResults1">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Limpieza</td>
		<td>27</td>
	</tr>
	<tr class="tableResults0">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Servicios</td>
		<td>0</td>
	</tr>
	<tr class="tableResults1">
		<td align="center"><input type="checkbox"></td>
		<td align="right">Contratos</td>
		<td>0</td>
	</tr>
	<tr class="tableResults0">
	    <td></td>
		<td align="right">Totales</td>
		<td>61</td>
	</tr>
	</table>
<!--aqui termina el grid de resultados-->
</td></tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<!--aqui terminan los resultados-->
</html:form>
</td></tr></table>--%>