<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<table width = "100%" style = "height:400px"><tr><td align="center">
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>

<html:form method="post" action="/catprecioconcepto.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden  property="cccPeriodpopup"/>
<html:hidden  property="conId"/>
<html:hidden  property="rteId"/>
<html:hidden  property="ranId"/>
<html:hidden  property="cccPeriod"/>
<%--aqui empiezan los filtros--%>
<table border="0" cellpadding="0" cellspacing="0" align="center">
    <tr>
       <td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td>
    </tr>
    <tr><td class="mlb"></td>
        <td class="mbg">
                <table border="0" cellspacing="0" style="width:300px" height="200">
                      <tr>
                         <td class="headerTable" colspan="2" align="center"><bean:message key="CatConceptoPrecio.title"/></td>
                      </tr>
                      <tr>
                          <td class="headerTable" align="right" width="50%"><bean:message key="CatConceptoPrecio.precio"/></td><td  width="100%"><html:text  styleClass="input" maxlength="20" property="ccpPrice4e"/></td>
                      </tr>
                      <tr>
                          <td class="headerTable" align="right" width="50%"><bean:message key="CatConceptoPrecio.iva"/></td><td width="100%"><html:text styleClass="input" maxlength="5" property="ccpPercentTax14e"/></td>
                      </tr>
                      <tr>
                          <td class="headerTable" align="right" width="50%"><bean:message key="CatConceptoPrecio.impuesto2"/></td><td   width="100%"><html:text styleClass="input" maxlength="5" property="ccpPercentTax24e"/></td>
                      </tr>
                      <tr>
                         <td class="headerTable" align="right" width="50%"><bean:message key="CatConceptoPrecio.impuesto3"/></td><td  width="100%"><html:text  styleClass="input" maxlength="5" property="ccpPercentTax34e"/></td>
                      </tr>
                      <tr>
                         <td colspan="2" align="right">
                            <button class="boton" onclick="if(fvalidacamposedicion(this.form)) fGuardarEdition(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img alt="Guardar" src="img/botonguardar1.gif" border="0"></button>
                            <button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"  onclick="fCancelar(this.form);"><img alt="Cerrar" src="img/botoncancelar1.gif" border="0"></button>
                         </td>
                      </tr>
                </table>
        </td>
        <td class="mrb"></td>
    </tr>
    <tr>
         <td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td>
    </tr>
</table>
</html:form>
</td></tr></table>