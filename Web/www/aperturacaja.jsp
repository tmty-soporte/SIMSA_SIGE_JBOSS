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
<html:form method="post" action="/cobros.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<table width="500" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">
<table width="480" border="0" cellspacing="0">
    <logic:notPresent name="aperturaCaja" scope="request">
        <jsp:useBean id="aperturaCaja" class="com.tecmty.db.bean.PaysVO" scope="request"/>
    </logic:notPresent>
	<tr><td class="tableTitle" colspan="6"><bean:message key="cobros.apertura"/></td></tr>
        <tr>
            <td width="15%" class="headerTable" align="right"><bean:message key="cobros.caja"/>:</td><td width="15%" align="left" class="fieldDis"><bean:write name="aperturaCaja" property="cdskId"/></td>
            <td width="15%" class="headerTable" align="right"><bean:message key="cobros.fecha"/>:</td><td width="15%" align="left" class="fieldDis"><bean:write name="aperturaCaja" property="hcdskDateString"/></td>
        </tr>
        <tr>
            <td width="10%" class="headerTable" align="right"><bean:message key="cobros.usuario"/>:</td><td colspan="3" width="40%" align="left" class="fieldDis"><bean:write name="aperturaCaja" property="usuarioName"/></td>
        </tr>
        <tr>
            <td class="headerTable" align="right"><bean:message key="cobros.sucursal"/>:</td><td align="left" class="fieldDis"><bean:write name="aperturaCaja" property="paylocDescription"/></td>
            <td class="headerTable" align="right"><bean:message key="cobros.montoIni"/>:</td><td><html:text styleClass="input" property="montoInicial" onkeypress="if(obtenTecla(event)=='13')return false;"  style="width:97%" maxlength="12"/></td>
        </tr>
        <tr>
            <td colspan="6" align="right"> 
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAbrirCaja(this.form);"><img src="img/botonguardar1.gif" border="0" alt="Guardar"></button>
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelar(this.form);"><img src="img/botoncancelar1.gif" border="0" alt="Cancelar"></button>
            </td>
        </tr>
   
</table>
<logic:present name="invalidoAbrirCaja" scope="request"><script>alert( '<bean:write name="invalidoAbrirCaja"/>' ); document.forms[0].action='indexScs.jsp'; document.forms[0].submit();</script></logic:present>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<!--aqui terminan los filtros-->
</html:form>
</td></tr></table>