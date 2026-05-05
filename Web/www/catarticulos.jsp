<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<table width="100%" style="height:100%"><tr><td align="center">
<html:form method="post" action="/catarticulos.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="0">
	<tr><td class="headerTable" colspan="6"><bean:message key="articulos.title"/></td></tr>
        <tr>
	<td class="headerTable" align="right"><bean:message key="articulos.marca"/>:</td>
            <td align="left">
                <html:select styleClass="input" property="medId" style="width:10em">
                <html:options collection="medidores.MEDID" property="medId"
                labelProperty="medDescription"/></html:select></td>
        </tr>
        <tr>
            <td class="headerTable" align="right"><bean:message key="articulos.diam"/>:</td>
            <td align="left">
              <html:select styleClass="input" property="dmtId" style="width:99%">
              <html:options collection="diametros.DMTID" property="dmtId"
              labelProperty="dmtDes3"/></html:select></td>
        </tr>
        <tr>
            <td class="headerTable" align="right"><bean:message key="articulos.status"/>:</td>
                <logic:present name="CatArticulos.tipoStatus" scope="session">
                    <td align="left"><html:select property="artStatus" styleClass="input" style="width:99%">
                    <html:options collection="CatArticulos.tipoStatus" property="key" labelProperty="value"/></html:select></td>       
                </logic:present>
        </tr>
	<tr><td colspan="6" align="right"><button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find');"><img src="img/botonejecutar1.gif" border="0" alt="Buscar"></button></td></tr>
</table>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
<table cellspacing="4" cellpadding="0">
<tr>
<td align="left">
<!--aqui empiezan los botones de edicion-->
	<table cellspacing="0" cellpadding="0"><tr><td>
		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form); return false;"><img src="img/botonanadir1.gif" border="0" alt="Agregar"></button>
		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form)"><img src="img/botonquitar1.gif" border="0" alt="Borrar"></button>
		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;"><img src="img/botoneditar1.gif" border="0" alt="Editar"></button>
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
//	}else{
//		keyPage = "sinPagina";
	}
%><logic:present name="pager.pageSizes" scope="session">
<html:select property="sel" styleClass="input" onchange="fBtnSubmit(document.forms[0],'pager.setPg',this.value);return false;"><html:options name="pager.pageSizes"/></html:select>
</logic:present>
	</td></tr></table>
<!--aqui terminan los botones de navegacion-->
</td>
</tr>
<tr><td colspan="2">
<!--aqui empieza el grid de resultados-->
<table border="0" cellspacing="1">
    <tr class="headerGrid">
    <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
    <th><bean:message key="articulos.desc"/></th>
    <th><bean:message key="articulos.status"/></th>

	</tr>
<%	boolean toogle = false;
%><logic:present name="tabla" scope="request"><logic:iterate name="tabla" id="articulos" type="com.tecmty.db.bean.CatArticlesVO">
<%toogle = !toogle;
%><tr align="center" class="tableResults<%=toogle?0:1%>">
    <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="articulos" property="pk"/></html:multibox></td>
    <td nowrap="false"><bean:write name="articulos" property="dmtDes3"/> <bean:write name="articulos" property="medDescription"/></td>
    <td><bean:write name="articulos" property="artStatus"/></td>
	</tr>
</logic:iterate></logic:present>
<logic:notPresent name="tabla" scope="request"><tr align="center" class="tableResults0"><td colspan="11" class="error" align="center">SIN DATOS</td></tr></logic:notPresent>
</table>
<!--aqui termina el grid de resultados-->
</td></tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<!--aqui terminan los resultados-->
</html:form>
</td></tr></table>