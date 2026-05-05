<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/descuentos.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoDescuento"/>
<html:hidden property="totalAmount"/>
<html:hidden property="amountDiscount"/>
<html:hidden property="percentDiscount"/>
<html:hidden property="isTotalDiscount"/>
<html:hidden property="radioDescuento"/>
<!DOCTYPE html>


<logic:present name="imprimircuentadescuentos" scope="request">
    <script type="text/javascript">fImprimirCuenta(document.forms[0]);</script>
</logic:present>
<div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="descuentos.titulo"/></strong></h2>
    </div> 
    <div class="col-sm-12 col-centered">
        <div class="box box-default">
        <!--aqui empiezan los filtros-->
            <div class="box-header with-border" >
                <h3 class="box-title"></h3>
                <div class="box-tools pull-right">
                </div>
            </div>
        <logic:present name="noRESIDENCIAL" scope="request">
            <logic:notEqual name="valorMsje" value="****">
                <div class="col-sm-12 col-centered">
                    <div class="error" align="center"><bean:write scope="request" name="noRESIDENCIAL"/></div>
                </div>
            </logic:notEqual>
        </logic:present>
            <div class="box-body">
                <div class="form-group col-sm-12" style="padding:0; margin-bottom:0;">
                <div class="form-group col-sm-4" style="padding:0px">
                <logic:present name="descuentos.do:descuentos.todo"> 
                        <!--<html:radio value="cuenta" property="radioDescuento" onclick="fsetTipoDescuento(this.form, this.value)"/><bean:message key="descuentos.cuenta"/>    
                        <html:radio value="folio" property="radioDescuento" onclick="fsetTipoDescuento(this.form, this.value)"/><bean:message key="descuentos.folio"/>-->
                
                        <logic:present name="datosCliente" scope="request">     
                                
                        
                            <div class="form-group col-sm-3" style="margin-top: 15px;">
                                <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta"  >
                            </div>
                            <div class="form-group col-sm-9">
                            <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;" >
                             <div class="input-group" style="width:100%" align="right">
                              <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                                            <html:text styleClass="input"  property="tipoId" onkeypress="return fOnEnter( event, this.form ); "  style="width:90%;"/>
                                                <button  data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;" >
                                                <span class="glyphicon glyphicon-search"></span></button>
                                        </logic:notEqual>
                                        <logic:equal value="true" name="DescuentosJuridico" scope="session">
                                            <html:text styleClass="input"  property="tipoId" readonly="true" onkeypress="fOnEnter( this.form ); "  style="width:90%;"/>
                                            <button style="width:10%;" name="botonG" class="boton" disabled="disabled">
                                            <span class="glyphicon glyphicon-search"></span></button>
                                        </logic:equal>
                             </div>
                             </div>
                            </div>
                            </logic:present>
                            <logic:present name="datosClienteFolio" scope="request">        
                                
                        
                            <div class="form-group col-sm-3" style="margin-top: 15px;">
                                <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta" checked >
                            </div>
                            <div class="form-group col-sm-9">
                            <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;">
                             <div class="input-group" style="width:100%" align="right">
                                        <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                                            <html:text styleClass="input"  property="tipoId" onkeypress="return fOnEnter( event, this.form ); "  style="width:90%;"/>
                                                <button  data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;" >
                                                <span class="glyphicon glyphicon-search"></span></button>
                                        </logic:notEqual>
                                        <logic:equal value="true" name="DescuentosJuridico" scope="session">
                                            <html:text styleClass="input"  property="tipoId" readonly="true" onkeypress="fOnEnter( this.form ); "  style="width:90%;"/>
                                            <button style="width:10%;" name="botonG" class="boton" disabled="disabled">
                                            <span class="glyphicon glyphicon-search"></span></button>
                                        </logic:equal>
                             </div>
                             </div>
                            </div>
                            </logic:present>
                    
                </logic:present> 
                    <logic:present name="descuentos.do:descuentos.cuenta">
                        <span><bean:message key="descuentos.cuenta"/></span>
                    </logic:present>
                    <logic:present name="descuentos.do:descuentos.folio">
                        <span><bean:message key="descuentos.folio"/></span>
                    </logic:present>
                </div>
                
            <!--    <div class="form-group col-sm-4">
                    <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                        <div class="input-group" style="width:100%; ">
                            <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                                <html:text styleClass="input"  property="tipoId" onkeypress="return fOnEnter( event, this.form ); "  style="width:90%;"/>
                                    <button  data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;" >
                                    <span class="glyphicon glyphicon-search"></span></button>
                            </logic:notEqual>
                            <logic:equal value="true" name="DescuentosJuridico" scope="session">
                                <html:text styleClass="input"  property="tipoId" readonly="true" onkeypress="fOnEnter( this.form ); "  style="width:90%;"/>
                                <button style="width:10%;" name="botonG" class="boton" disabled="disabled">
                                <span class="glyphicon glyphicon-search"></span></button>
                            </logic:equal>
                        </div>
                    </div>
                </div> -->
                <div class="form-group col-sm-4" style="margin-top:20px">
                    <logic:present name="datosCliente">
                        <logic:notEqual value="0" name="datosCliente" property="accId" scope="request">
                            <span style="font-size:26px"><bean:write name="datosCliente" property="accId" scope="request"/></span>
                        </logic:notEqual>
                    </logic:present>
                    <logic:present name="datosClienteFolio">
                        <logic:notEqual value="0" name="datosClienteFolio" property="folId" scope="request">
                            <span style="font-size:26px"><bean:write name="datosClienteFolio" property="folId" scope="request"/></span>
                        </logic:notEqual>
                    </logic:present>
                </div>
                </div>
                
                <logic:equal value="cuenta" name="tipoId">
                <div class="form-group col-sm-12" style="padding:0; margin-bottom:0;">
                    <!--Nombre, Direccion, Tarifa-->
              
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.nombre"/></span>
                        <div style="width:100%"><bean:write name="datosCliente" property="clienteName"/></div>
                    </div>
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/></span>
                        <div style="width:100%"><bean:write name="datosCliente" property="clienteDireccion"/></div>
                    </div>
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.tarifa"/></span>
                        <div style="width:100%"><bean:write name="datosFactura" property="rteDescription"/></div>
                    </div>


                </div>
                <div class="form-group col-sm-12" style="padding:0; margin-bottom:0;">
                    <!-- Localizacion, Periodo Facturacion, Meses Adelanto-->
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.localiz"/></span>
                        <div style="width:100%"><bean:write name="datosCliente" property="locationNum"/></div>
                    </div>
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.mesfac"/></span>
                        <div style="width:100%"><bean:message key='<%=((com.tecmty.db.bean.AccountsVO)request.getAttribute("datosCliente")).getMesFacturado()%>'/></div>
                    </div>                         

                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.mesade"/></span>
                        <logic:notEqual value="0" name="datosFactura" property="dueMonths" scope="request">
                            <div style="width:100%"><bean:write name="datosFactura" property="dueMonths"/></div>
                        </logic:notEqual>
                    </div>
                </div>
                <div class="form-group col-sm-12" style="padding:0; margin-bottom:0;">
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.diaTom"/></span>
                        <div style="width:100%"><bean:write name="datosFactura" property="dmtDescription"/></div>
                    </div>
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.consumo"/></span>
                        <logic:notEqual value="0" name="datosFactura" property="totalEnergy" scope="request">
                            <div style="width:100%"><bean:write name="datosFactura" property="totalEnergy"/></div>
                        </logic:notEqual>
                    </div>
                </div>
                
                        <logic:equal value="true" name="vistaVaciaDescuentosJuridico" scope="session">
                            <div class="form-group col-sm-12" align="right">
                                <button class="boton" data-toggle="tooltip" title="Regresar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);">
                                <span class="fa fa-arrow-left"></span></button>
                            </div>
                        </logic:equal>
                    
                </logic:equal>
                
                <logic:equal value="folio" name="tipoId">
                <div class="form-group col-sm-12" style="margin-bottom:0; padding:0">
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.nombre"/></span>
                        <div style="width:100%"><bean:write name="datosClienteFolio" property="clnName"/></div>
                    </div>
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.dir"/></span>
                        <div style="width:100%"><bean:write name="datosClienteFolio" property="clnDirFis"/></div>
                    </div>
                    <div class="form-group col-sm-4" style="margin-bottom:5px">
                        <span><bean:message key="aclara.refFolio"/></span>
                        <div style="width:100%"><bean:write name="datosClienteFolio" property="numReferencia"/></div>
                    </div>
                </div>
        </logic:equal>
        <div class="form-group col-sm-12" style="padding: 0px; margin:0px"></div>
        <logic:notPresent name="cuentaInvalida" scope="request">
            <logic:present name="edoCuentaEMPRESA" scope="request">
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.motivoDesc"/></span>
                    <logic:present name="motivosDescuentos.PDISCID" scope="session">
                        <html:select property="pdiscDescription" styleClass="input" style="width:100%">
                        <html:options collection="motivosDescuentos.PDISCID" property="pdiscId" labelProperty="pdiscDescription"/></html:select>
                    </logic:present>
                    <html:textarea  property="hdiscComments" styleClass="input" style="width:100%" rows="5"/>
                </div>

        <!--  GRID DE GRUPOS   -->
                <div class="form-group col-sm-5 tablenoinfo">
                    <table border="0" class="table table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
                        <thead>
                            <tr class="headerGrid">
                                <th>Grupo</th>
                                <th><bean:message key="aclara.subtotal"/></th>
                                <th><bean:message key="aclara.descuento"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogleG = false;%>
                        <tbody>
                            <logic:present name="edoCuentaGoups" scope="request">
                                <logic:iterate name="edoCuentaGoups" id="edoCtaG" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                <%  toogleG = !toogleG;%>
                                    <tr class="tableResults<%=toogleG?0:1%>">
                                        <td><bean:write name="edoCtaG" property="congDescription"/></td>
                                        <td><input style="width:96%;border:0px" name="subG_<bean:write name="edoCtaG" property="congId"/>" class="tableResults<%=toogleG?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="edoCtaG" property="subtotal"/></fmt:formatNumber>" readonly="true" maxlength="12"/></td>
                                        <td><input style="width:96%;border:0px" name="congG_<bean:write name="edoCtaG" property="congId"/>" class="tableResults<%=toogleG?0:1%>" value="0.00" onkeypress="return fCaculateGroups(event, this.form);" maxlength="12"/>
                                        <input type="hidden" name="numConceptsG_<bean:write name="edoCtaG" property="congId"/>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="edoCtaG" property="numConcepts"/></fmt:formatNumber>" maxlength="12"/></td>
                                    </tr>
                                </logic:iterate>
                            </logic:present>
                        </tbody>
                    </table>
                </div>
                <div class="form-group col-sm-3">
                    <span><bean:message key="aclara.percentDesc"/></span>
                    <div  style="width:100%"  id="percentDescuento">0.00 %</div>
                </div>
                
            <%--    <%  String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
                if(keyPage != null){
                    Pager pager = (Pager)session.getAttribute(keyPage);
                    if(pager != null && pager.getNumPages() > 0){
                        request.setAttribute("tabla",pager.getPage());
                    }
                }%> --%>
             <div class="table-responsive">   
                <div class="form-group col-sm-12 tablenoinfo" align="center">
                    <logic:equal value="cuenta" name="tipoId">
                        <span><bean:message key="aclara.edoCuenta"/></span>
                    </logic:equal>
                    <logic:equal value="folio" name="tipoId">
                        <span><bean:message key="aclara.edoFolio"/></span>
                    </logic:equal>
                    <table border="0" class="table table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                        <thead>
                            <tr  style="font-weight:bold;">
                                <td><bean:message key="aclara.periodo"/></td>
                                <td><bean:message key="aclara.concepto"/></td>
                                <td><bean:message key="aclara.importe"/></td>
                                <td><bean:message key="aclara.descuento"/></td>
                                <td><bean:message key="aclara.subtotal"/></td>
                                <td><bean:message key="aclara.iva"/></td>
                                <td><bean:message key="aclara.total"/></td>
                            </tr>
                        </thead>
                        <%  boolean toogle = false;%>
                        <tbody> 
                            <logic:present name="edoCuentaEMPRESA" scope="request">
                                <logic:iterate name="edoCuentaEMPRESA" id="accEdoCta" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                <%  toogle = !toogle;%>
                                <logic:equal value="" property="conDescription" name="accEdoCta">
                                    <tr class="tableResults<%=toogle?0:1%>">
                                        <td>&nbsp;</td>
                                        <td>&nbsp;</td>
                                        <td>&nbsp;</td>
                                        <td>&nbsp;</td>
                                        <td>&nbsp;</td>
                                        <td>&nbsp;</td>
                                        <td>&nbsp;</td>
                                        
                                    </tr>
                                </logic:equal>
                                <logic:notEqual value="" property="conDescription" name="accEdoCta">
                                    <logic:notEqual value="19000" property="congId" name="accEdoCta">
                                        
                                            <logic:equal value="<%=String.valueOf(com.tecmty.Constants.STATUS_SALDO_PENDIENTE)%>" property="movsId" name="accEdoCta">
                                            <tr class="tableResults<%=toogle?0:1%>">
                                                <td><bean:write name="accEdoCta" property="movApplyPeriod"/></td>
                                                <td><bean:write name="accEdoCta" property="conDescription"/></td>
                                                <td><input  name="sub_<bean:write name="accEdoCta" property="movId"/>" id="sub_<bean:write name="accEdoCta" property="movId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="subtotal"/></fmt:formatNumber>" readonly="true" maxlength="12"/></td>
                                                <td><input  name="mov_<bean:write name="accEdoCta" property="movId"/>" id="mov_<bean:write name="accEdoCta" property="movId"/>"  onkeypress="return fCaculate(event, this.form,0);"  class="tableResults<%=toogle?0:1%>" value="0.00" maxlength="12"/></td>
                                                <td><input  name="tot_<bean:write name="accEdoCta" property="movId"/>" id="tot_<bean:write name="accEdoCta" property="movId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="subtotal"/></fmt:formatNumber>" readonly="true" maxlength="12"/></td>
                                                <td><input  name="tax_<bean:write name="accEdoCta" property="movId"/>" id="tax_<bean:write name="accEdoCta" property="movId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="accEdoCta" property="taxes"/></fmt:formatNumber>"  readonly="true" maxlength="12"/>
                                                <input type="hidden" name="percTax_<bean:write name="accEdoCta" property="movId"/>" id="percTax_<bean:write name="accEdoCta" property="movId"/>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="percentTaxes"/></fmt:formatNumber>" maxlength="12"/>
                                                <input type="hidden" name="movGroup_<bean:write name="accEdoCta" property="movId"/>_<bean:write name="accEdoCta" property="congId"/>" id="movGroup_<bean:write name="accEdoCta" property="movId"/>_<bean:write name="accEdoCta" property="congId"/>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="congId"/></fmt:formatNumber>" maxlength="12"/>                 </td>
                                                <td><input  name="total_<bean:write name="accEdoCta" property="movId"/>" id="total_<bean:write name="accEdoCta" property="movId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="total"/></fmt:formatNumber>" readonly="true" maxlength="12"/></td>
                                            </tr>
                                            </logic:equal>
                        
                                            <logic:equal value="<%=String.valueOf(com.tecmty.Constants.STATUS_PAGADO_PARCIALMENTE)%>" property="movsId" name="accEdoCta">
                                            <tr class="tableResultsDis">
                                                <td><bean:write name="accEdoCta" property="movApplyPeriod"/></td>
                                                <td ><bean:write name="accEdoCta" property="conDescription"/></td>
                                                <td ><input  name="sub_<bean:write name="accEdoCta" property="movId"/>" id="sub_<bean:write name="accEdoCta" property="movId"/>" class="tableResultsDis" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="accEdoCta" property="subtotal"/></fmt:formatNumber>" readonly="true" maxlength="12"/></td>
                                                <td ><input  name="mov_<bean:write name="accEdoCta" property="movId"/>" id="mov_<bean:write name="accEdoCta" property="movId"/>" onkeypress="return fCaculate(event, this.form, 0);" onkeydown="fdisabledButon(this.form)" class="tableResultsDis" value="0.00" readonly="true" maxlength="12"/></td>
                                                <td ><input  name="tot_<bean:write name="accEdoCta" property="movId"/>" id="tot_<bean:write name="accEdoCta" property="movId"/>" class="tableResultsDis" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="subtotal"/></fmt:formatNumber>" readonly="true" maxlength="12"/></td>
                                                <td ><input  name="tax_<bean:write name="accEdoCta" property="movId"/>" id="tax_<bean:write name="accEdoCta" property="movId"/>" class="tableResultsDis" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="taxes"/></fmt:formatNumber>" readonly="true" maxlength="12"/>
                                                <input type="hidden" name="percTax_<bean:write name="accEdoCta" property="movId"/>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="percentTaxes"/></fmt:formatNumber>" maxlength="12"/>
                                                <input type="hidden" name="movGroup_<bean:write name="accEdoCta" property="movId"/>_S/D<bean:write name="accEdoCta" property="congId"/>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="congId"/></fmt:formatNumber>" maxlength="12"/></td>
                                                <td ><input  name="total_<bean:write name="accEdoCta" property="movId"/>" id="total_<bean:write name="accEdoCta" property="movId"/>" class="tableResultsDis" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="accEdoCta" property="total"/></fmt:formatNumber>" readonly="true" maxlength="12"/></td>
                                            </tr>
                                            </logic:equal>
                                    </logic:notEqual>
                                </logic:notEqual>
                                </logic:iterate>
                            </logic:present>
                        </table>
                    </div>
                    <div class="form-group col-sm-offset-3 tablenoinfo">
                        <table border="0" class="table table-bordered dt-responsive nowrap"  cellspacing="0" width="100%"  id="gridTable3">
                            <thead> 
                                <tr class="tituloOculo" style="font-weight:bold;">
                                    <td></td>
                                    <td><bean:message key="aclara.importe"/></td>
                                    <td><bean:message key="aclara.descuento"/></td>
                                    <td><bean:message key="aclara.subtotal"/></td>
                                    <td><bean:message key="aclara.iva"/></td>
                                    <td><bean:message key="aclara.total"/></td>
                                </tr>
                            </thead>
                            <tbody>
                                <tr style="font-weight:bold;">
                                    <td><bean:message key="aclara.total"/></td>
                                    <td id="subtotalImporte"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="edoCuentaEMPRESATOTAL" property="subtotal"/></fmt:formatNumber></td>
                                    <td id="subtotalDisc">0.00</td>
                                    <td id="subtotalSubtotal"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="edoCuentaEMPRESATOTAL" property="subtotal"/></fmt:formatNumber></td>
                                    <td id="subtotalTaxes"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="edoCuentaEMPRESATOTAL" property="taxes"/></fmt:formatNumber></td>
                                    <td id="subtotalTotal"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="edoCuentaEMPRESATOTAL" property="total"/></fmt:formatNumber></td>
                                </tr>
                            </tbody>    
                        </table>
                        </div>
                    </div>
                    <div class="form-group col-sm-12">
                        <logic:empty name="edoCuentaEMPRESA" scope="request"><div align="center" class="error" >CUENTA SIN ADEUDO</div></logic:empty>
                    </div>
                    <div class="form-group col-sm-12" align="right">
                        <button type="button" data-toggle="tooltip" title="Información" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fDescuentosInfo(this.form); return false;">
                        <span class="fa fa-question"></span></button>
                        <button  data-toggle="tooltip" title="Realizar Descuento" name="btnDesc" disabled="true" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fDoDiscount(this.form); return false;">
                        <span class="fa fa-sort-numeric-desc"></span></button>

                        <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                            <button  data-toggle="tooltip" title="Cancelar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelar(this.form); return false;">
                            <span class="glyphicon glyphicon-remove"></span></button>
                        </logic:notEqual>
                        <logic:equal value="true" name="DescuentosJuridico" scope="session">
                            <button  data-toggle="tooltip" title="Regresar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);">
                            <span class="glyphicon glyphicon-arrow-left"></span></button>
                        </logic:equal>
                    </div>
                </logic:present>
            </logic:notPresent>
        </div>
    </div>
</div>
</html:form>
    <logic:present name="cuentaInvalida" scope="request">
        <div align="center" class="error"><%=request.getAttribute("cuentaInvalida")%></div>>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
    <logic:present name="accountNotLegal" scope="request">
        <div align="center" class="error"><%=request.getAttribute("accountNotLegal")%></div>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
<logic:present name="rfcVacio3">
    <script type="text/javascript">
    ALERTAGENERAL('<bean:write name="rfcVacio3"/>');
    </script>
</logic:present>

<logic:present name="rfcVacio4">
    <script type="text/javascript">
    ALERTAGENERAL('<bean:write name="rfcVacio4"/>');
    </script>
</logic:present>
<logic:present scope="request" name="datosUsuario">
	<!--aqui empiezan los campos-->
	<div id="descInfo" style="visibility: hidden;">
		<div class="col-xs-12 col-centered" align="center">
			<h2><strong><bean:message key="aclara.usuario"/></strong></h2>
		</div>
		<div class="col-xs-12 col-centered">
			<div class="box box-default">
				<div class="box-body">
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-7" style="margin-bottom:1px">	
							<span><bean:message key="aclara.percentLim"/></span>
						</div>
						<div class="form-group col-xs-5" align="right" style="margin-bottom:1px">	
							<div style="width:100%"><bean:write name="datosUsuario" property="ldiscPermittedPercent"/>%</div>
						</div>
					</div>
					<div class="form-group col-xs-12">	
						<div class="form-group col-xs-7" style="margin-bottom:1px">	
							<span><bean:message key="aclara.amountLim"/></span>
						</div>
						<div class="form-group col-xs-5" align="right" style="margin-bottom:1px">	
							<div style="width:100%">
								<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="datosUsuario" property="ldiscPermittedAmount"/></fmt:formatNumber>
							</div>
						</div>
					</div>
					<div class="form-group col-xs-12">	
						<div class="form-group col-xs-7" style="margin-bottom:1px">	
							<span><bean:message key="aclara.amountMax"/></span>
						</div>
						<div class="form-group col-xs-5" align="right" style="margin-bottom:1px">	
								<div style="width:100%">
									<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="datosUsuario" property="maxAmountDiscount"/></fmt:formatNumber>
								</div>
							</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<!--aqui terminan los campos-->
</logic:present>
<!-- END -->