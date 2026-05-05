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

            <html:form method="post" action="/cancelaCobroSiempre.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                
     <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="cancelar.titulo"/></strong></h2>
    </div> 
    <div class="col-sm-12 col-centered">
        <div class="box box-default">
        <!--aqui empiezan los filtros-->
            <div class="box-header with-border" >
                <h3 class="box-title"></h3>
            </div>
            <div class="box-body">
                    <div class="form-group col-sm-3">
                        <span><bean:message key="cancelar.numeroRecibo"/></span>
                        <html:text style="width:100%" styleClass="input" property="idMaster"/>
                    </div>
                    <div class="form-group col-sm-3">
                        <span><bean:message key="cancelar.cuentaCancelar"/></span>
                        <html:text style="width:100%" styleClass="input" property="cuentaCancelar"/>
                    </div>
                    <div class="form-group col-sm-3">
                        <span><bean:message key="cancelar.cuentaPagar"/></span>
                        <html:text style="width:100%" styleClass="input" property="cuentaPagar"/>
                    </div>
                    <div class="form-group col-sm-3">
                        <span><bean:message key="cancelar.caja"/></span>
                        <html:text style="width:100%" styleClass="input" property="numeroCaja"/>
                    </div>
                    <div class="form-group col-sm-12" align="right">
                        <button  data-toggle="tooltip" title="Ejecutar" name="btnBuscar" onclick="fBtnValCuentas(this.form); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-cog"></span>
                        </button>
                    </div>
                    <div class="form-group col-sm-4"></div>
                    <div class="form-group col-sm-4">
                        <div align="center" class="error"><html:errors property="mensajeDeError"/>&nbsp;</div>
                        <logic:present name="traspasado"> 
                            <bean:message key="cancelar.traspasado"/>&nbsp; <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="traspasado"  scope="request"/></fmt:formatNumber>
                        </logic:present>
                        <logic:present name="cancelado"> 
                            <bean:message key="cancelar.cancelado"/>&nbsp; <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="cancelado"  scope="request"/></fmt:formatNumber>
                        </logic:present>
                    </div>
                </div>
            </div>
        </div>
    </html:form>