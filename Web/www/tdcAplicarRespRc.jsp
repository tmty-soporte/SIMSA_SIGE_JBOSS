<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->
<table width="100%" style="height:100%"><tr><td align="center" valign="top">
    <html:form method="post" action="/tdcTarjetaCredito.do">
        <html:hidden property="axn"/>
        <html:hidden property="j2p"/>
        <html:hidden property="pgs"/>
        <html:hidden property="archivo"/>
        <br>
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
                            <td class="headerTable" align="center"><bean:message key="tdc.archivoGenerado"/></td>
                           <td align="center" class="fieldDis"><bean:write name="archivoOrg" scope="request"/></td>
                        </tr>
                        <tr>      
                            
                        </tr>
                    </table>
                </td>
                <td class="mrb"></td>
            </tr>
            <tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr>
        </table>
        <table align="center" border="0" width="100%"><tr><td align="center"><html:errors property="mensajeDeError"/></td></tr></table>
    </html:form>
</td></tr></table>