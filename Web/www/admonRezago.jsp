<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<div onkeypress="return submitUser(event, document.forms[0])">
    <html:form method="post" action="/admonRezago.do">
    <html:hidden property="axn"/>
    <html:hidden property="NOrden4e"/>
    <html:hidden property="accId4e"/>
    <html:hidden property="j2p"/>
    <html:hidden property="pgs"/>
    <html:hidden property="NOrden"/>

    <!--aqui empiezan los filtros-->
    <div class="col-sm-12 col-centered">
        <h2 class="text-center"><strong><bean:message key="rezago.title"/></strong></h2>
    </div> 
    <div class="col-sm-12 col-centered">
        <div class="box box-default">
            <!--aqui empiezan los filtros-->
            <div class="box-header with-border" >
                <h3 class="box-title"></h3>
                <div class="box-tools pull-right">
                    <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                </div>
            </div>
            <div class="box-body">
            <!-- split into two divs -->
            <div class="form-group col-sm-6">
                <!-- cuenta, no orden, fecha realizacion, fecha de impresion, meses adeudo -->
                <div class="form-group col-sm-12">
                    <span><bean:message key="rezago.cuenta"/></span>
                    <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%; ">
                                <html:text maxlength="14" styleClass="input" property="accId" style="width:90%"/>
                            <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraCuentaM(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-search"> </span></button>
                        </div>
                    </div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="rezago.tipoOrden"/></span>
                    <html:select styleClass="input" property="tipoOrden" style="width:100%" onchange="fTipoOrden(this.form)">
                    <html:options collection="rezago.tipoOrden" property="key" labelProperty="value"/></html:select>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="rezago.nOrden"/></span>
                    <div class="input-daterange input-group">
                        <span class="input-group-addon" style="font-size=11px;"><bean:message key="rezago.inicial" /></span>
                        <html:text maxlength="14" styleClass="input" property="norInicial" style="width:100%;text-align: left;"/>
                        <span class="input-group-addon" style="font-size=11px;"><bean:message key="rezago.final"/></span>
                        <html:text maxlength="14" styleClass="input" property="norFinal" style="width:100%;text-align: left;" />
                    </div>
                </div>
                <div class="form-group col-sm-12">
                        <span><bean:message key="rezago.fechaRealizacion"/></span>
                        <div class="input-daterange input-group" id="datepicker1">
                        <span class="input-group-addon" style="font-size=11px;"><bean:message key="rezago.inicial"/></span>
                        <html:text maxlength="14" style="width:100%;text-align: left;" styleClass="input" property="fechaRealizacionInicial" styleId="fechaRealizacionInicial" />
                        <span class="input-group-addon" style="font-size=11px;"><bean:message key="rezago.final" /></span>
                        <html:text maxlength="14" style="width:100%;text-align: left;" styleClass="input" property="fechaRealizacionFinal" styleId="fechaRealizacionFinal" />
                    </div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="rezago.fechaImpresion"/></span>
                    <div class="input-daterange input-group" id="datepicker2">
                        <span class="input-group-addon" style="font-size=11px;"><bean:message key="rezago.inicial"/></span>
                        <html:text maxlength="14" style="width:100%;text-align: left;" styleClass="input" property="fechaImpInicial" styleId="fechaImpInicial" />
                        <span class="input-group-addon" style="font-size=11px;"><bean:message key="rezago.final" /></span>
                        <html:text maxlength="14" style="width:100%;text-align: left;" styleClass="input" property="fechaImpFinal" styleId="fechaImpFinal" />
                    </div>
                </div>
                <div class="form-group col-sm-12">
                        <span><bean:message key="rezago.mesesAdeudo"/></span>
                        <div class="input-daterange input-group">
                        <span class="input-group-addon" style="font-size=11px;">De</span>
                        <html:text maxlength="3" styleClass="input" property="mesesAdeudoInicial" style="width:100%;text-align: left;"/>
                        <span class="input-group-addon" style="font-size=11px;">a</span>
                        <html:text maxlength="3" styleClass="input" property="mesesAdeudoFinal" style="width:100%;text-align: left;" />
                    </div>
                </div> 
            </div>
            <div class="form-group col-sm-6">
                <!-- colonia-sucursal, oficina-sector, estatus-tarifa, disp limitador  -->
                    <div class="form-group col-sm-12">
                        <div style="display:flex;">
                            <div>
                                <span><bean:message key="rezago.subsistema"/></span>
                            </div>
                            
                            <html:select styleClass="input" property="subsistema"  style="width:100%">
                            <html:options collection="subsistema.SUBID" property="subId" labelProperty="subName"/></html:select>
                            <div>
                                <span><bean:message key="rezago.sector"/></span>
                            </div>
                            <html:select styleClass="input" property="sector"  style="width:100%">
                            <html:options collection="sectores.SECID" property="secId" labelProperty="secName"/></html:select>
                        </div>
                    </div>
                <div class="form-group col-sm-12">
                    <div>
                            <span><bean:message key="rezago.colonia"/></span>
                            <html:select styleClass="input" property="colonia" style="width:100%">
                            <html:options collection="colonia.COLID" property="rznId" labelProperty="rznName"/></html:select>				
                    </div>
                    <div>
                            <span><bean:message key="rezago.sucursal"/></span>
                            <html:select styleClass="input" property="sucursalId" style="width:100%">
                            <html:options collection="sucursal.PAYLOCID" property="paylocId" labelProperty="paylocDescription"/></html:select>
                    </div>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="rezago.estatus"/></span>
                        <html:select styleClass="input" property="status" style="width:100%" value="EN CAMPO">
                        <html:options collection="rezago.status" property="key" labelProperty="value"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="rezago.tarifa"/></span>
                        <html:select styleClass="input" property="tarifa" style="width:100%">
                        <html:options collection="tarifas.TRFID" property="rteId" labelProperty="rteDescription"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="rezago.dispLim"/></span>
                        <html:select styleClass="input" property="devId" style="width:100%"  disabled="true">
                        <html:options collection="admonRezago.DEVID" property="devId" labelProperty="devDescription"/></html:select>
                    </div>

            </div>
                <div class="form-group col-sm-12" align="right">
                    <button  data-toggle="tooltip" title="Buscar"  name="botBuscar" class="boton" onclick="return fBtnValBuscarOrden(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-cog"></span></button>
                </div>
            </div>
        </div>
    </div>
    <div class="col-sm-12 col-centered ">
        <div class="box box-default">
            <div class="box-header with-border" >
                <div class="box-body">
                    <%  String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
                    if(keyPage != null){
                    Pager pager = (Pager)session.getAttribute(keyPage);
                    if(pager != null && pager.getNumPages() > 0){
                    request.setAttribute("tabla",pager.getPage());
                }
            }%>
            <div class="table-responsive">
            <div class="form-group col-sm-4">
                <button  data-toggle="tooltip" title="Cancelar OT" class="boton" onclick="fBtnBorrarOne(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-trash"></span></button>
                    <button  data-toggle="tooltip" title="Terminar" class="boton" onclick="fBtnTerminar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-ok "></span></button>
                        <button  data-toggle="tooltip" title="Imprimir" class="boton" onclick="fBtnImprimirOrden(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-print"></span></button>
                        </div>
                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                            <thead>
                                <tr class="headerGrid">
                                    <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked);"/></th>
                                    <th><bean:message key="rezago.nOrden"/></th>
                                    <th><bean:message key="rezago.cuenta"/></th>
                                    <th><bean:message key="rezago.titular"/></th>
                                    <th><bean:message key="rezago.direccion"/></th>
                                    <th><bean:message key="rezago.fechaImpresion"/></th>
                                    <th><bean:message key="rezago.atendio"/></th>
                                    <th><bean:message key="rezago.resultado"/></th>
                                    <th><bean:message key="rezago.estatus"/></th>
                                </tr>
                            </thead>
                            <%  boolean toogle = false; %>
                            <tbody>
                                <logic:present name="tabla" scope="request">
                                <logic:iterate name="tabla" id="rezago" type="com.tecmty.db.bean.WorkOrderVO">
                                <%  toogle = !toogle;%>
                                <tr class="tableResults<%=toogle?0:1%>">
                                    <td>
                                        <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkCancelada(this.nextSibling.nextSibling,this.checked,this.form);checkTerminada(this.nextSibling.nextSibling,this.checked,this.form);">
                                        <bean:write name="rezago" property="pk"/>
                                        </html:multibox>
                                        <input type="hidden" name="acc_<bean:write name="rezago" property="woId"/>" value="<bean:write name="rezago" property="accId"/>" maxlength="12"  />
                                        <input type="hidden" name="wo_<bean:write name="rezago" property="woId"/>" value="<bean:write name="rezago" property="woId"/>" maxlength="12" />
                                        <input type="hidden" name="hd<%=String.valueOf(rezago.getWoId())%>" value="<%=rezago.getWoStatus()%>"> 
                                        </td>
                                        <td><a href="admonRezago.do?axn=self.view&NOrden4e=<%=rezago.getPk()%>"><bean:write name="rezago" property="woId"/></a></td>
                                        <td><bean:write name="rezago" property="accId"/>
                                        <td style=" white-space: unset;"><bean:write name="rezago" property="titular"/></td>
                                            <td style=" white-space: unset;"><bean:write name="rezago" property="direccion"/></td>
                                            <td><bean:write name="rezago" property="printingDateString"/></td>
                                            <td><bean:write name="rezago" property="woApplicant"/></td>
                                            <td><bean:write name="rezago" property="woComments"/></td>
                                            <td><bean:write name="rezago" property="woStatus"/></td>
                                        </tr>
                                    </logic:iterate>
                                </logic:present>
                            </tbody>
                        </table>
                        </div>
                    </div>
                </div>
            </div>
    </div>
    </html:form>
</div>