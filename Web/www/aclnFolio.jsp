<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="axnPager"/>
<html:hidden property="focus"/>
<html:hidden property="radioCobro"/>
<!--aqui empiezan los filtros-->
    <!DOCTYPE html>
            <div class="col-sm-12 col-centered ">
                    <h2 class="text-center"><strong><bean:message key="aclara.datosUsu"/></strong></h2>
            </div>
            <div class="col-sm-12 col-centered">
                    <div class="box box-default">
                    <!--aqui empiezan los filtros-->
                        <div class="box-header with-border" >
                            <h3 class="box-title"></h3>
                            <div class="box-tools pull-right">
                            </div>
                        </div>
                        
                        <div class="box-body">
                
                    <div class="form-group col-sm-12">
                            <div class="form-group col-sm-4" style="padding:0px">
                            <div class="form-group col-xs-3" style="margin-top: 15px;">
                                <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta" checked >
                            </div>
                            <div class="form-group col-xs-9" align="right">
                                <div class="inpout-group-switch col-sm-12 col-lg-12" style="width:90%;  margin-top: 20px;" align="right">
                                 <div class="input-group" style="width:100%" >
                                            <html:text style="width:85%;" styleClass="input"  property="tipoId" onkeypress="return fOnEnter( event,this.form );" maxlength="13" onblur="this.focus();"/>
                                            <button style="width:15%;" data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                            <span class="glyphicon glyphicon-search"></span></button>
                                 </div>
                                </div>
                            </div>
                           <%--  </logic:present> --%>
                                <!-- <html:radio value="cuenta" property="radioCobro" onclick="fsetTipoCobro(this.form, this.value)"/><bean:message key="aclara.cuenta"/>
                                <html:radio value="folio" property="radioCobro" onclick="fsetTipoCobro(this.form, this.value)"/><bean:message key="aclara.folio"/>
                            </div>  
                            
                            <div class="form-group col-sm-4">
                                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                                    <div class="input-group" style="width:100%; ">
                                        <html:text style="width:90%;" styleClass="input"  property="tipoId" onkeypress="return fOnEnter( event,this.form );" onblur="this.focus();"/>
                                        <button style="width:10%;" data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                        <span class="glyphicon glyphicon-search"></span></button>
                                    </div>
                                </div>-->
                            </div>
                            
                            <div class="form-group col-sm-4" style="padding-top:10px">
                                <logic:notEqual value="0" name="datosCliente" property="folId">
                                    <span style="font-size:26px;"><bean:write name="datosCliente" property="folId"/></span>
                                </logic:notEqual>
                            </div>
                        </div>
                        <div class="form-group col-sm-6" >
                            <div class="form-group col-sm-12">
                                <span><bean:message key="aclara.nombre"/></span>
                                <div style="width:100%"><bean:write name="datosCliente" property="clnName"/></div>
                            </div>
                            <div class="form-group col-sm-12">
                                <span><bean:message key="aclara.dir"/></span>
                                <div style="width:100%"><bean:write name="datosCliente" property="clnDirFis"/></div>
                            </div>
                            <div class="form-group col-sm-12">
                                <span><bean:message key="aclara.refFolio"/></span>
                                <div style="width:100%"><bean:write name="datosCliente" property="numReferencia"/></div>
                            </div>
                            <div class="form-group col-sm-12">
                                <span><bean:message key="aclara.fecha"/></span>
                                <div style="width:100%"><bean:write name="datosCliente" property="createdDateTimeString"/></div>
                            </div>
                        </div>
                        <div class="form-group col-sm-6" >
                            <logic:present name="edoFolioEMPRESA" >
                                <logic:present name="edoFolio">
                                
                                    <div class=form-group col-sm-12" align="center" style="font-weight:bold">
                                        <span style="font-size:18px"><bean:message key="aclara.edoFolio"/></span>
                                    </div>
                                        <div class="form-group col-sm-12 tablenoinfo">
                                            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                                                <thead>
                                                    <tr class="headerGrid">
                                                        <th><bean:message key="aclara.concepto"/></th>
                                                        <th><bean:message key="aclara.subtotal"/></th>
                                                        <th><bean:message key="aclara.iva"/></th>
                                                        <th><bean:message key="aclara.total"/></th>
                                                    </tr>
                                                </thead>
                                                <%  boolean toogle = false;%>
                                                <tbody>
                                                    <logic:present name="edoFolio">
                                                        <logic:present name="edoFolioEMPRESA">
                                                            <logic:iterate name="edoFolioEMPRESA" id="folEdo" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                                            <%  toogle = !toogle;%> 
                                                                <tr class="tableResults<%=toogle?0:1%>">
                                                                    <td><bean:write name="folEdo" property="conDescription"/></td>
                                                                    <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folEdo" property="subtotal"/></fmt:formatNumber></td>
                                                                    <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folEdo" property="taxes"/></fmt:formatNumber></td>
                                                                    <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folEdo" property="total"/></fmt:formatNumber></td>
                                                                </tr>
                                                            </logic:iterate>
                                                        </logic:present>
                                                        <logic:equal value="nopagado" name="edoFolio">
                                                            <tr  class="headerTable">
                                                                <td><bean:message key="aclara.total"/>
                                                                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="edoFolioEMPRESATOTAL" property="subtotal"/></fmt:formatNumber></td>
                                                                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="edoFolioEMPRESATOTAL" property="taxes"/></fmt:formatNumber></td>
                                                                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="edoFolioEMPRESATOTAL" property="total"/></fmt:formatNumber></td>
                                                            </tr>
                                                        </logic:equal>
                                                    </logic:present>
                                                </tbody>
                                            </table>
                                        </div>
                                </logic:present>
                            </logic:present>
                            
                            <logic:present name="gridPagos" scope="request">
                                
                                    <div class="form-group col-sm-12" align="center" style="font-weight:bold">
                                        <span style="font-size:18px"><bean:message key="aclara.pagos"/></span>
                                    </div>
                                        <div class="form-group col-sm-12">
                                            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
                                                <thead>
                                                    <tr class="headerTable" >
                                                        <th><bean:message key="aclara.fecha"/></th>
                                                        <th><bean:message key="aclara.lugar"/></th>
                                                        <th><bean:message key="aclara.cajero"/></th>
                                                        <th><bean:message key="aclara.importe"/></th>
                                                    </tr>
                                                </thead>
                                                <%  boolean toogle = false;%>
                                                <tbody>
                                                    <logic:present name="datosPagosFolio" scope="request">
                                                        <logic:iterate name="datosPagosFolio" id="folPays" type="com.tecmty.db.bean.PaysVO">
                                                            <%  toogle = !toogle;%>
                                                            <tr class="tableResults<%=toogle?0:1%>" >
                                                                <td><html:link href="aclaraciones.do?axn=pagosDetailFolio" name="folPays" property="linkAclaracionFolio"><bean:write name="folPays" property="payDateString"/></html:link></td>
                                                                <td><bean:write name="folPays" property="paylocDescription"/></td>
                                                                <td><bean:write name="folPays" property="usuarioName"/></td>
                                                                <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="folPays" property="payAmountApplied" /></fmt:formatNumber></td>
                                                            </tr>
                                                        </logic:iterate>
                                                    </logic:present>
                                                </tbody>
                                            </table>
                                        </div>
                            </logic:present>
                            <logic:present name="datosDetalleFolio" scope="request">
                                    <div class="form-group col-sm-12" align="center" style="font-weight:bold">
                                        <span style="font-size:18px">Detalle de Pago : <%=((com.tecmty.db.bean.PayDetailsVO)((java.util.ArrayList)request.getAttribute("datosDetalleFolio")).get(0)).getPayDateString()%></span>
                                    </div>
                                        <div class="form-group col-sm-12">
                                            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable3">
                                                <thead>
                                                    <%  boolean toogle2 = false;%>
                                                    <tr  class="headerTable">
                                                        <td><bean:message key="aclara.concepto"/> </td>
                                                        <td><bean:message key="aclara.subtotal"/></td>
                                                        <td><bean:message key="aclara.iva"/></td>
                                                        <td><bean:message key="aclara.total"/></td>
                                                    </tr>
                                                </thead>
                                                <logic:present name="datosDetalleFolio" scope="request">
                                                    <logic:iterate name="datosDetalleFolio" id="folPaysDetalle" type="com.tecmty.db.bean.PayDetailsVO">
                                                        <logic:notEqual value="SERVICIOS" property="conDescription" name="folPaysDetalle">
                                                            <logic:notEqual value="RECARGOS" property="conDescription" name="folPaysDetalle">
                                                                <logic:notEqual value="CONSUMOS" property="conDescription" name="folPaysDetalle">
                                                                    <tbody>
                                                                        <%toogle2 = !toogle2;%>
                                                                        <tr  class="tableResults<%=toogle2?0:1%>">
                                                                            <td><bean:write name="folPaysDetalle" property="conDescription"/></td>
                                                                            <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folPaysDetalle" property="subtotal"/></fmt:formatNumber></td>
                                                                            <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folPaysDetalle" property="taxes"/></fmt:formatNumber></td>
                                                                            <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="folPaysDetalle" property="total"/></fmt:formatNumber></td>
                                                                        </tr>
                                                                    </tbody>
                                                                </logic:notEqual>
                                                            </logic:notEqual>
                                                        </logic:notEqual>
                                                    </logic:iterate>
                                                </logic:present>
                                            </table>
                                        </div>
                            </logic:present>
                            <logic:present name="datosInspeccionesFolio" scope="request">
                                    <div class="form-group col-sm-12" align="center" style="font-weight:bold">
                                        <span style="font-size:18px"><bean:message key="aclara.inspecc"/></span>
                                    </div>
                                    <div class="form-group col-sm-12">
                                            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable4">
                                                <thead>
                                                    <tr class="headerTable">
                                                        <th><bean:message key="aclara.NOTI"/></th>
                                                        <th><bean:message key="aclara.fecha"/></th>
                                                        <th><bean:message key="aclara.inspect"/></th>            
                                                        <th><bean:message key="aclara.lectura"/></th>
                                                        <th><bean:message key="aclara.promedio"/></th>
                                                        <th><bean:message key="aclara.tarifa"/></th>
                                                        <th><bean:message key="aclara.personas"/></th>
                                                        <th><bean:message key="aclara.motivo"/></th>
                                                        <th><bean:message key="aclara.status"/></th>
                                                        <th><bean:message key="aclara.result"/></th>
                                                    </tr>
                                                </thead>
                                                <%  boolean toogle2 = false;%>
                                                <tbody> 
                                                    <logic:present name="datosInspeccionesFolio" scope="request">
                                                        <logic:iterate name="datosInspeccionesFolio" id="accInspect" type="com.tecmty.db.bean.InspectionsVO">
                                                            <%  toogle2 = !toogle2;%>
                                                            <logic:notEqual value="POR INSPECCIONAR" property="status" name="accInspect">
                                                                <tr class="tableResults<%=toogle2?0:1%>">
                                                                    <td><a href="inspections.do?axn=self.viewAclaraciones&tipo=folio&insId4e=<%=accInspect.getPk()%>" property="linkAclaracionFolio" ><bean:write name="accInspect" property="insId"/></a></td>
                                                                    <td><bean:write name="accInspect" property="executionDateString"/></td>
                                                                    <td><bean:write name="accInspect" property="inspectorName"/></td>
                                                                    <td><bean:write name="accInspect" property="lectureMeter"/></td>
                                                                    <td><bean:write name="accInspect" property="averageSuggested"/></td>
                                                                    <td><bean:write name="accInspect" property="trfDescription"/></td>
                                                                    <td><bean:write name="accInspect" property="persons"/></td>
                                                                    <td><bean:write name="accInspect" property="anmDescription"/></td>
                                                                    <td><bean:write name="accInspect" property="status"/></td>
                                                                    <td><bean:write name="accInspect" property="resDescription"/></td>
                                                                </tr>
                                                            </logic:notEqual>
                                                            <logic:equal value="POR INSPECCIONAR" property="status" name="accInspect">
                                                                <tr style="background-color:#ff000057" >
                                                                    <td><a href="inspections.do?axn=self.viewAclaraciones&tipo=folio&insId4e=<%=accInspect.getPk()%>" property="linkAclaracionFolio"><bean:write name="accInspect" property="insId"/></a></td>
                                                                    <td><bean:write name="accInspect" property="executionDateString"/></td>
                                                                    <td><bean:write name="accInspect" property="inspectorName"/></td>
                                                                    <td><bean:write name="accInspect" property="lectureMeter"/></td>
                                                                    <td><bean:write name="accInspect" property="averageSuggested"/></td>
                                                                    <td><bean:write name="accInspect" property="trfDescription"/></td>
                                                                    <td><bean:write name="accInspect" property="persons"/></td>
                                                                    <td><bean:write name="accInspect" property="anmDescription"/></td>
                                                                    <td><bean:write name="accInspect" property="status"/></td>
                                                                    <td><bean:write name="accInspect" property="resDescription"/></td>
                                                                </tr>
                                                            </logic:equal>
                                                        </logic:iterate>
                                                    </logic:present>
                                                </tbody>
                                            </table>
                                        </div>
                            </logic:present>
                        </div>
                        <div class="form-group col-sm-12" >
                            <div class="form-group col-sm-12" style="margin-top:  15px;">
                                <logic:present name="edoFolioEMPRESA">
                                    <button class="botonGde"  onclick="fBtnFactibilidades(this.form)">FACTIBILIDAD</button>
                                    <button class="botonGde"  onclick="fBtnPagosFolio(this.form)">PAGOS</button>
                                    <button class="botonGde"  onclick="fBtnInspeccionesFolio(this.form)">INSPECCIONES</button>
                                    <button class="botonGde"  onclick="fBtnDescuentosFolio(this.form)">DESCUENTOS</button>
                                    <button class="botonGde"  onclick="fBtnCargosFolio(this.form)">CARGOS</button>
                                </logic:present>
                                
                            </div>
                            
                            <logic:present name="backToPayFolio" scope="session">
                                <div class="form-group col-sm-12" align="right">
                                    <button data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnRegresaCobrosFolio(this.form)">
                                    <span class="glyphicon glyphicon-arrow-left"></span></button>
                                </div>
                            </logic:present>
                        </div>
                        
                    </div>
                </div>
            </div>
            </html:form>
                            