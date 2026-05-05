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
<html:form method="post" action="/catinsen.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="inseId4e"/>
<html:hidden property="inseVerificationDate4e"/>
<!--aqui empiezan los filtros-->
<table width="1000" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg" align="center">
<table width="980" border="0" cellspacing="0" onkeypress="if(obtenTecla(event)=='13')return false; else return true;">
    <logic:notPresent name="insen" scope="request">
        <jsp:useBean id="insen" class="com.tecmty.db.bean.CatInsenVO" scope="request"/>
    </logic:notPresent>
    <logic:equal name="catinsenForm" property="axn" value="self.edit">
	<tr><td class="tableTitle" colspan="6"><bean:message key="insen.title"/></td></tr>
        <tr>
            <td class="headerTable" align="right"><bean:message key="insen.cuenta"/>:</td>
            <td align="left" nowrap><html:text styleClass="input"  property="accId4e" onkeypress="return onEnter(event,this.form,this.name);" onkeydown="fBtnGuardarDis(this.form);"  style="width:90%; " maxlength="8"/>
                                     <button class="boton"
                                      onclick="fBtnEncuentraCuentaEdit(document.forms[0]);"
                                      onmouseover="fActivo(this.firstChild);"
                                      onmouseout="fInactivo(this.firstChild);">
                                <img src="img/botonencontrar1.gif" border="0"
                                     alt="Encontrar" title="Encontrar"/>
                              </button></td>               
            <td class="headerTable" align="right"><bean:message key="insen.folINSEN"/>:</td><td><html:text styleClass="input" property="inseInsenFolio4e" style="width:99%; " maxlength="20"/></td>
            <%--<td class="headerTable" align="right"><bean:message key="insen.folINSEN"/>:</td><td><html:text styleClass="input" property="inseId" style="width:220px; "/></td>--%>
        </tr>
        <tr>
            <td class="headerTable" align="right">Nombre :</td><td align="left" class="fieldDis"><bean:write name="insen" property="clienteName"/></td>
            <td class="headerTable" align="right"><bean:message key="insen.folIFE"/>:</td><td><html:text styleClass="input" property="inseIfeFolio4e" style="width:99%" maxlength="18"/></td>
        </tr>
        <tr>
            <td class="headerTable" align="right">Dirección :</td><td align="left" class="fieldDis"><bean:write name="insen" property="clnFiscalAddr"/></td>
            <td class="headerTable" align="right">Actualizado :</td>
                <logic:present name="insen.buscaActualizados" scope="session">
                    <td align="left"><html:select property="inseStatus4e" styleClass="input" style="width:100%">
                    <html:options collection="insen.Status" property="key" labelProperty="value"/></html:select></td>       
                </logic:present>
        </tr>
        <tr>
            <td width="15%" class="headerTable" align="right"><bean:message key="insen.fVeri"/>:</td><td width="35%" align="left" class="fieldDis"><bean:write name="insen" property="inseVerificationDateString"/></td>
            <td width="15%" class="headerTable" align="right"><bean:message key="insen.fVenc"/>:</td><td width="35%"><button onclick="displayCalendar(this.form.inseExpireDate4e, 'dd/mm/yyyy',this);return false;"><img src="img/iCal.png" alt=""/></button><html:text styleClass="input" property="inseExpireDate4e" style="width:75%;height:20px;line-height:1.3;" readonly="true"/></td>
        </tr>
		<tr>
			<td align="center" class="headerTable" colspan="5"><bean:message key="insen.observaciones"/></td>
		</tr>
		<tr><td height="60" align="left" colspan="5"><html:textarea  property="comments4e" styleClass="input" style="width:100%" rows="4"/></td></tr>
		
	<tr>
            <td colspan="4" align="right"> 
                <logic:equal name="catinsenForm" property="inseInsenFolio4e" value="">
					<logic:equal name="cuentaAdeudada" value="Imposible realizar el Descuento<br><br>La cuenta no debe tener Adeudo">
						<button class="boton" disabled="true" name="btnGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" ><img src="img/botonguardar3.gif" name="imgGuardar" border="0" alt=""></button>						
					</logic:equal>
					<logic:notEqual name="cuentaAdeudada" value="Imposible realizar el Descuento<br><br>La cuenta no debe tener Adeudo">
					    <button class="boton" name="btnGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fBtnAgregarSelf(this.form);"><img src="img/botonguardar1.gif" name="imgGuardar" border="0" alt="Guardar" title="Guardar"></button>
					</logic:notEqual>
                </logic:equal>
                <logic:notEqual name="catinsenForm" property="inseInsenFolio4e" value="">
                    <button class="boton" name="btnGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fBtnActualizarSelf(this.form);"><img src="img/botonguardar1.gif" name="imgGuardar" border="0" alt="Guardar" title="Guardar"></button>
                </logic:notEqual>
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelar(this.form);"><img src="img/botoncancelar1.gif" border="0" alt="Cancelar" title="Cancelar"></button>
            </td>
        </tr>
    </logic:equal>
    
    <logic:equal name="catinsenForm" property="axn" value="self.view">
	<tr><td class="tableTitle" colspan="6"><bean:message key="insen.title"/></td></tr>
        <tr>
            <td class="headerTable" align="right"><bean:message key="insen.cuenta"/>:</td>
            <td align="left" nowrap><html:text styleClass="input"  property="accId4e" onkeypress="return onEnter(event,this.form,this.name);" onkeydown="fBtnEditarDis(this.form);"  style="width:90%; "/>
                                     <button class="boton"
                                      onclick="fBtnEncuentraCuentaEdit(document.forms[0]);"
                                      onmouseover="fActivo(this.firstChild);"
                                      onmouseout="fInactivo(this.firstChild);">
                                <img src="img/botonencontrar1.gif" border="0"
                                     alt="Encontrar" title="Encontrar"/>
                              </button></td>
            <td class="headerTable" align="right"><bean:message key="insen.folINSEN"/>:</td>                  
            <td align="left" class="fieldDisSubtotal" >
            <logic:notEqual value="0" name="insen" property="inseInsenFolio">
                <bean:write name="insen" property="inseInsenFolio"/>
            </logic:notEqual></td>
            <%--<td class="headerTable" align="right"><bean:message key="insen.folINSEN"/>:</td><td><html:text styleClass="input" property="inseId" style="width:220px; "/></td>--%>
        </tr>
        <tr>
            <td class="headerTable" align="right">Nombre :</td><td align="left" class="fieldDis"><bean:write name="insen" property="clienteName"/></td>
            <td class="headerTable" align="right"><bean:message key="insen.folIFE"/>:</td><td align="left" class="fieldDis"><bean:write name="insen" property="inseIfeFolio"/></td>
        </tr>
        <tr>
            <td class="headerTable" align="right">Dirección :</td><td align="left" class="fieldDis"><bean:write name="insen" property="clnFiscalAddr"/></td>
            <td class="headerTable" align="right"><bean:message key="insen.status"/> :</td><td align="left" class="fieldDis"><bean:write name="insen" property="inseStatus"/></td>
        </tr>
        <tr>
            <td width="15%" class="headerTable" align="right"><bean:message key="insen.fVeri"/>:</td><td width="35%" align="left" class="fieldDis"><bean:write name="insen" property="inseVerificationDateString"/></td>
            <td width="15%" class="headerTable" align="right"><bean:message key="insen.fVenc"/>:</td><td width="35%" align="left" class="fieldDis"><bean:write name="insen" property="inseExpireDateString"/></td>
        </tr>
		<tr>
			<td  colspan="4" class="headerTable" align="center"><bean:message key="insen.observaciones"/></td>
		</tr>
		<tr>
			<td colspan="4" align="left" class="fieldDis"><bean:write name="insen" property="inseComment"/></td>
		</tr>
	<tr>
            <td colspan="4" align="right">
                <logic:empty name="insen" property="clienteName">
                    <button name="btnEditar" disabled class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarSelf(this.form); onEnter(forma,'accId'); return false;"><img name="imgEditar"; src="img/botoneditar3.gif" border="0" alt="Editar" title="Editar"></button>
                </logic:empty>
                <logic:notEmpty name="insen" property="clienteName">
                    <button name="btnEditar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarSelf(this.form); return false;"><img name="imgEditar"; src="img/botoneditar1.gif" border="0" alt="Editar" title="Editar"></button>
                </logic:notEmpty>
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelar(this.form);"><img src="img/botoncancelar1.gif" border="0" alt="Cerrar" title="Cerrar"></button>
            </td>
        </tr>
    </logic:equal>
    
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr></table>
<!--aqui terminan los filtros-->
</html:form>
</td></tr>
<logic:present name="cuentaAdeudada" scope="request">
    <tr><td align="center" class="errorMessage"><%=request.getAttribute("cuentaAdeudada")%></td></tr>
    <tr><td>&nbsp;</td></tr>
</logic:present>
</table>