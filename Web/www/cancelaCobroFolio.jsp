<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<!--aqui empieza el contenido de la pagina-->
<table width="100%" style="height:100%">
    <tr>
        <td align="center" valign="top">
            <html:form method="post" action="/cancelaCobroFol.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                <table border="0" cellpadding="0" cellspacing="0" align="center">
                    <tr>
                        <td><img border="0" src="img/tl.gif" alt=""></td>
                        <td class="mtb"></td>
                        <td><img border="0" src="img/tr.gif" alt=""></td>
                    </tr>
                    <tr>
                        <td class="mlb"></td>
                        <td class="mbg">
                            <table border="0" cellspacing="0">
                                <tr>
                                    <td colspan="2" align="center" Class="tableTitle"><bean:message key="cancelar.titulo"/></td>
                                </tr>
                                <tr>
                                    <td class="headerTable" align="right"><bean:message key="cancelar.numeroRecibo"/></td>
                                    <td align="left"><html:text styleClass="input" property="idMaster"/>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="headerTable" align="right"><bean:message key="cancelar.folioCancelar"/></td>
                                    <td align="left"><html:text styleClass="input" property="folioCancelar"/>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="headerTable" align="right"><bean:message key="cancelar.caja"/></td>
                                    <td align="left"><html:text styleClass="input" property="numeroCaja"/>
                                    </td>
                                </tr>
                                <tr><td colspan="2" align="right"><button name="btnBuscar" onclick="return fBtnValCuentasFol(this.form); " class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonejecutar1.gif" alt="Ejecutar"></button></td></tr>
                            </table>
                        </td>
                        <td class="mrb"></td>
                    </tr>
                    <tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr>
                </table>
                <table align="center" border="0" width="1000"><tr><td align="center"><html:errors property="mensajeDeError"/>&nbsp;</td></tr></table>
                <logic:present name="cancelado"> <table align="center" border="0" width="1000"><tr><td align="center"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:message key="cancelar.cancelado"/><bean:write name="cancelado" scope="request"/></fmt:formatNumber></td></tr></table></logic:present>           
            </html:form>
        </td>
    </tr>
</table>
<!--aqui termina el contenido de la pagina-->