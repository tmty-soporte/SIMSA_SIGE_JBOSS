<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<table  width="100%" style="height:100%"><tr><td align="center">
<html:form  method="post" action="/Permissions.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="0">
	<tr><td class="headerTable" colspan="2"><bean:message key="Permissions.title"/></td></tr>
	<tr>
        <td class="headerTable" align="right">
        <bean:message key="Permissions.funid"/>:</td>
        <td align="left"><html:select style="width:12em" styleClass="input" property="funcId" onchange="fDoGet('getSelect.do?axn=getPermissions&trg=permisoId&funId='+this.value)">
        <html:options collection="Permiso.FUNCIONID" property="funId" labelProperty="funDescription"/></html:select>
        </td></tr>
        <tr>
        <td class="headerTable" align="right">
        <bean:message key="Permissions.perid"/>:</td>
        <td align="left"><html:select style="width:12em" styleClass="input" property="permisoId" onchange="fDoGet('getSelect.do?axn=getRoles&trg=rolId&tperId='+this.value)">
        <html:options collection="Permiso.PERMISOID" property="tperId" labelProperty="tperDescription"/></html:select>
        </td></tr>
	<tr>
        <td class="headerTable" align="right">
        <bean:message key="Permissions.rolid"/>:</td>
        <td align="left"><html:select style="width:12em" styleClass="input" property="rolId">
        <html:options collection="Permiso.ROLID" property="rolId" labelProperty="rolName"/></html:select>
        </td></tr>
	<tr><td colspan="2" align="right"><button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find')"><img src="img/botonejecutar1.gif" border="0" alt="Buscar"></button></td></tr>          
</table>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
            <table cellspacing="4" cellpadding="0">
<tr>
<td align="left">
<!--aqui empiezan los botones de edicion-->
	<table cellspacing="0" cellpadding="0"><tr><td>
		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fInsertar(this.form);return false;"><img src="img/botonanadir1.gif" border="0" alt="Agregar"></button>
		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form)"><img src="img/botonquitar1.gif" border="0" alt="Borrar"></button>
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
	</td></tr></table>
<!--aqui terminan los botones de navegacion-->
</td>
</tr>
<tr><td colspan="2">
<!--aqui empieza el grid de resultados-->
<table border="0" cellspacing="1">
	<tr class="headerGrid">
		<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="Permissions.funname"/></th>
		<th><bean:message key="Permissions.pername"/></th>
		<th><bean:message key="Permissions.rolname"/></th>
	</tr>
<%	boolean toogle = false;
%><logic:present name="tabla" scope="request"><logic:iterate  name="tabla" id="Permissions" type="com.tecmty.db.bean.PermissionsVO">
<%	toogle = !toogle;
%>	<tr align="center" class="tableResults<%=toogle?0:1%>">
		<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="Permissions" property="pk"/></html:multibox></td>
                <td><bean:write name="Permissions" property="funDescription"/></td>
		<td><bean:write name="Permissions" property="tperDescription"/></td>
		<td><bean:write name="Permissions" property="rolName"/></td>
	</tr>
</logic:iterate></logic:present>
<logic:notPresent name="tabla" scope="request"><tr align="center" class="tableResults0"><td colspan="7" class="error" align="center"><bean:message key="general.sinDatos"/></td></tr></logic:notPresent>
</table>
<!--aqui termina el grid de resultados-->
</td></tr>


</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los resultados-->
</html:form>
</td></tr></table>