<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/juridico.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId4e"/>

<div class="col-sm-12 col-centered">
    <h2 class="text-center"><strong><bean:message key="juridico.tituloJuridico"/></strong></h2>
</div>
<div class="col-sm-12 col-centered">
    <div class="box box-default">
        <div class="box-header with-border" >
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
                <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
            </div>
        </div>
        <div class="box-body">
            <div class="form-group col-sm-4">
                <span><bean:message key="juridico.noCta" /></span>
                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                  <div class="input-group" style="width:100%;"> 
                    <html:text styleClass="input" property="accId" style="width:90%" maxlength="10"/>
                    <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);">
                        <span class="glyphicon glyphicon-search"></span></button>
                    </div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="false" scope="request">
                <span><bean:message key="juridico.despacho"/></span>
                <html:select property="ldeptId" styleClass="input" style="width:100%">
                <html:options collection="juridico.despachoTwo" property="key" labelProperty="value"/></html:select>
            </logic:equal>
            <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="true" scope="request">
            <span><bean:message key="juridico.despacho"/></span>
            <html:select property="ldeptId" styleClass="input" style="width:100%">
            <html:options collection="juridico.usuarioDespacho" property="key" labelProperty="value"/></html:select>
        </logic:equal>
    </div>
    <div class="form-group col-sm-4">
        <span><bean:message key="juridico.accion"/></span>
        <html:select property="accion" styleClass="input" style="width:100%">
        <html:options collection="juridico.accionTwo" property="key" labelProperty="value"/></html:select>
    </div>
    <div class="form-group col-sm-4">
        <span style="float: left; width: 100%"><bean:message key="juridico.fechIngreso" /></span>
        <div class="input-group date datetimepicker1" style="float: left; width: 50%">
            <span class="input-group-addon" style="font-size: 11px;"><bean:message key="juridico.de"/></span>
            <html:text style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="fechaIngreso" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
        </div>
        <div class="input-group date datetimepicker2" style="float: right; width: 50%">
            <span class="input-group-addon" style="font-size: 11px;"><bean:message key="juridico.a"/></span>
            <html:text style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="fechaIngresoFinal" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
        </div>
    </div>
    <div class="form-group col-sm-4">
        <span><bean:message key="juridico.mesesade"/></span>
        <div class="input-daterange input-group">
            <span class="input-group-addon" style="font-size=11px;"><bean:message key="juridico.de" /></span>
            <html:text maxlength="4" styleClass="input" property="mesesAdeudo" style="width:100%;text-align: left;"/>
            <span class="input-group-addon" style="font-size=11px;"><bean:message key="juridico.a"/></span>
            <html:text maxlength="4" styleClass="input" property="mesesAdeudoFinal" style="width:100%;text-align: left;" />
        </div>
    </div>
    <div class="form-group col-sm-4">
        <span><bean:message key="juridico.saldo"/></span>
        <div class="input-daterange input-group">
            <span class="input-group-addon" style="font-size=11px;"><bean:message key="juridico.de" /></span>
            <html:text styleClass="input" property="saldo" style="width:100%;text-align: left;"/>
            <span class="input-group-addon" style="font-size=11px;"><bean:message key="juridico.a"/></span>
            <html:text styleClass="input" property="saldoFinal" style="width:100%;text-align: left;" />
        </div>
    </div>
    <div class="form-group col-sm-4">
        <span><bean:message key="juridico.tarifa"/></span>
        <html:select styleClass="input" property="rteId" style="width:100%">
        <html:options collection="tarifas.RTEID" property="rteId" labelProperty="rteDescription"/></html:select>
    </div>
    <div class="form-group col-sm-4">
        <span><bean:message key="juridico.subsistema"/></span>
        <html:select styleClass="input" property="subId" style="width:100%">
        <html:options collection="subsistema.SUBID" property="subId" labelProperty="subName"/></html:select>
    </div>
    <div class="form-group col-sm-4">
        <span><bean:message key="juridico.sector"/></span>
        <html:select styleClass="input" property="secId" style="width:100%">
        <html:options collection="sectores.SECID" property="secId" labelProperty="secName"/></html:select>
    </div>
    <div class="form-group col-sm-12" align="right">
        <button data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCampos(this.form)){return fBtnSubmit(this.form,'findLegal'); return true;}else return false;">
            <span class="glyphicon glyphicon-cog"></span>
        </button>
    </div>
    <!--aqui terminan los filtros-->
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
        <!--aqui empiezan los botones de edicion-->
        <div class="col-sm-12">
            <div class="form-group col-sm-3">
                <button  data-toggle="tooltip" title="Sacar cuenta de juridico" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrarLegal(this.form);return false;">
                    <span class="glyphicon glyphicon-trash"></span>
                </button>
                
                <button  data-toggle="tooltip" title="Reasignar Despacho" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="Editar(this.form);return false;">
                    <span class="glyphicon glyphicon-arrow-right"></span>
                </button>
                
                <button  data-toggle="tooltip" title="Descuentos" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnDescuentos(this.form,this.form.accId.value);return false;">
                    <span class="fa fa-sort-numeric-desc"></span>
                </button>
                
                <button data-toggle="tooltip" title="Cancelar Descuento" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelarDescuentos(this.form,this.form.accId.value);return false;">
                    <span class="fa fa-times-circle"></span>
                </button>
                
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSeguimientoCta(this.form);return false;" data-toggle="tooltip" title="Seguimiento de Cuenta">
                    <span class="glyphicon glyphicon-paste"></span>
                </button>

            </div>
            
            <div class="form-group col-sm-3" style="">
                <div class="input-group date datetimepicker" style="width:100%">
                    <html:text style="height: 25px; width:100%" readonly="true" styleClass="input-sm form-control" property="fechaAviso"/>
                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                </div>
            </div>
            <div class="form-group col-sm-2" style="">
                <button class="botonGde" data-toggle="tooltip" title="Imprimir" onclick="imprimirAviso(this.form); return false;"><i class="fa fa-print" aria-hidden="true"></i></button> 
            </div>
            <div class="form-group col-sm-4" align="right" style="">
                <button  data-toggle="tooltip" title="Asignar Despacho" class="boton" name="asigna" style="visibility:hidden;" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAsignar(this.form)">
                    <span class="glyphicon glyphicon-arrow-right"></span></button>
                    
                    <html:select styleClass="input" property="ldeptId4e" style="visibility:hidden; width: 58%">
                    <html:options collection="juridico.despacho_asigna" property="key" labelProperty="value"/></html:select>
                </div>
            </div>
            <!--
            <td>JURIDIKO
                <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="false" scope="request">
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrarLegal(this.form);"><img src="img/botonquitar1.gif" border="0" alt="Sacar cuenta de juridico"></button>
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="Editar(this.form)"><img src="img/botoneditar1.gif" border="0" alt="Reasignar Despacho"></button>
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnDescuentos(this.form,this.form.accId.value);"><img src="img/botondescuento1.gif" border="0" alt="Descuentos"></button>
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelarDescuentos(this.form,this.form.accId.value);"><img src="img/botoncanceladescuento1.gif" border="0" alt="Cancelar Descuento"></button>
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnParcializar(this.form,this.form.accId.value);"><img src="img/botongenerar1.gif" border="0" alt="Parcializar"></button>
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelarParcialidad(this.form,this.form.accId.value);"><img src="img/botonquitarhoja1.gif" border="0" alt="Cancelar Parcialidad"></button>- -%>
                </logic:equal>
            </td>DESPACHOS
                <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="true" scope="request">
                    <td><button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSeguimientoCta(this.form)"><img src="img/botondetalle1.gif" border="0" alt="Seguimiento de Cuenta"></button></td>
                    <td><button class="botonGde" onclick="imprimirAviso(this.form)">AVISO</button></td>
                    <!- - <td><button class="botonGde" onclick="imprimirNotificacion(this.form)">NOTIFICACION</button></td> -->
                    <!--<td><button class="botonGde" onclick="imprimirRequerimiento(this.form)">REQUERIMIENTO</button></td>
                </logic:equal>

                <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="false" scope="request">
                    <td><button class="boton" name="asigna" style="visibility:hidden;" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAsignar(this.form)"><img src="img/botonelegir1.gif" border="0" alt="Asignar Despacho"></button></td>
                    <td>
                           <html:select styleClass="input" property="ldeptId4e" style="visibility:hidden;">
                           <html:options collection="juridico.despacho_asigna" property="key"
                          labelProperty="value"/></html:select>
                    </td>
                </logic:equal>
            -->
            <!--aqui terminan los botones de edicion-->
            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                <thead>
                    <tr>
                        <th>
                            <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="false" scope="request">
                            <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked);fBtnCheck(this.form);"/>
                        </logic:equal>
                        
                        <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="true" scope="request">
                        <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked);"/>
                    </logic:equal>
                </th>
                <th><bean:message key="juridico.cuenta"/></th>
                <th><bean:message key="juridico.subsistema"/></th>
                <th><bean:message key="juridico.sector"/></th>
                <th><bean:message key="juridico.saldo"/></th>
                <th><bean:message key="juridico.mesesadeActual"/></th>
                <th><bean:message key="juridico.saldoActual"/></th>
                <th><bean:message key="juridico.despacho"/></th>
                <th><bean:message key="juridico.accion"/></th>
                <th><bean:message key="juridico.ultimaOrden"/></th>
            </tr>
        </thead>
        <%  boolean toogle = false; %>
        <tbody>
            <logic:present name="tabla" scope="request">
            <logic:iterate name="tabla" id="juridico" type="com.tecmty.db.bean.LegalVO">
            <%  toogle = !toogle; %>
            <tr class="tableResults<%=toogle?0:1%>">
               <td>
                   <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="false" scope="request">
                   <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);fBtnCheck(this.form);"><bean:write name="juridico" property="accId"/></html:multibox>
               </logic:equal>
               <logic:equal name="<%=com.tecmty.Constants.DESPACHO_DE_JURIDICO%>" value="true" scope="request">
               <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="juridico" property="accId"/></html:multibox>
           </logic:equal>
       </td>
       <td><bean:write name="juridico" property="accId"/></td>
       <td><bean:write name="juridico" property="subId"/></td>
       <td><bean:write name="juridico" property="secId"/></td>
       <td><bean:write name="juridico" property="totalDue"/></td>
       <td><bean:write name="juridico" property="dueMonthsActual"/></td>
       <td><bean:write name="juridico" property="totalDueAmountActual"/></td>
       <td><bean:write name="juridico" property="ldeptDescription"/></td>
       <td><bean:write name="juridico" property="cactDescription"/></td>
       <td><bean:write name="juridico" property="ultimaOrden"/></td>
   </tr>
</logic:iterate>
</logic:present>
</tbody>
<!--aqui termina el grid de resultados-->
</table>
</div>
</div>
</div>
</div>
</div>
</html:form>