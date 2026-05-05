<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%--<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>--%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<div>
<html:form method="post" action="/cobros.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="totalPagar"/>
<html:hidden property="totalPagar2"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="periodoPago"/>
<%--<html:hidden property="cobroLimpieza"/>--%>
<html:hidden property="focusPago" value="true"/>
<html:hidden property="sumaReset"/>
<html:hidden property="montoTotal"/>
<html:hidden property="imprimiendoTicket"/>
<html:hidden property="aplazoVencido"/>
<!--aqui empiezan los filtros-->

<div align="center" class="error"><html:errors property="errorBD"/></div>
<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="cobros.title2"/></strong></h2>
	</div>
    <div class="col-sm-12 col-centered ">
		<div class="box box-default">
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
				<div></div>
				</div>
			</div>
                     <div class="box-body" >
                        <logic:present name="aperturaCaja">
                        <div class="form-group col-sm-12">
                            <div class="form-group col-sm-4">
                                <span><bean:message key="cobros.caja"/>:</span>
                                <div style="width:100%" ><bean:write name="aperturaCaja" property="cdskId"/></div>
                            </div>
                             <div class="form-group col-sm-4">
                                <span><bean:message key="cobros.usuario"/>:</span>
                                <div style="width:100%" ><bean:write name="aperturaCaja" property="usuarioName"/></div>
                            </div>
                            <div class="form-group col-sm-4">
                                <span><bean:message key="cobros.fecha"/>:</span>
                                <div style="width:100%" ><bean:write name="aperturaCaja" property="hcdskDateString"/></div>
                            </div>
                        </div>
                </logic:present>


        <div class="form-group col-sm-12" >
                    <div class="form-group col-sm-4"  style="padding:0">
            <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;"  >
		<div class="input-group" style="width:100%" >

                    <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta" >
                    &nbsp;
                                <html:text styleClass="input"  style="width:181px;" property="tipoId" onblur="if(this.form.focusPago.value=='true')this.focus();" onkeypress="return fOnEnter( event, this.form ); "/>
                                <button style="width:31px;" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentra(document.forms[1]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                <span class="glyphicon glyphicon-search"></span>
                                </button>
                    </div>
		</div>
            </div>

                    <div class="form-group col-sm-4" style="margin-top:10px;">
                        <span style="font-size:26px;">
                            <div id="valorId">
                                <logic:notPresent name="folioView" scope="request">
                                    <logic:notEqual value="0" name="datosCliente" property="accId">
                                        <bean:write name="datosCliente" property="accId"/>
                                    </logic:notEqual>
                                </logic:notPresent>
                                <logic:present name="folioView" scope="request">
                                    <logic:notEqual value="0" name="datosCliente" property="folId">
                                        <bean:write name="datosCliente" property="folId"/>
                                    </logic:notEqual>
                                </logic:present>
                            </div>
                        </span>
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="cobros.nombre"/>:</span>
                        <div style="width:100%"><bean:write name="datosCliente" property="clienteName"/></div>
                    </div>
                    <div class="form-group col-sm-12">
                        <div class="form-group col-sm-4">
                            <logic:present name="introView" scope="request">
                                <td class="headerTable" align="center" colspan="4"><a href="" onclick="return false;">&nbsp;</a></td>
                            </logic:present>
                            <logic:present name="folioView" scope="request">
                                <div style="width:100%"><span><a href="" onclick="return false;">&nbsp;</a></span></div>
                            </logic:present>
                            <logic:present name="currentView" scope="request">
                                <div style="width:100%"><span><a href="" onclick="fBtnSaldosAnteriores(document.forms[1]); return false;">Mostrar Saldo al Ultimo Periodo</a></span></div>
                            </logic:present>
                            <logic:present name="lastView" scope="request">
                                <div style="width:100%"><span><a href="" onclick="fBtnSaldosActuales(document.forms[1]); return false;">Mostrar Saldo a la Fecha Actual</a></span></div>
                            </logic:present>

                        <logic:present name="introView" scope="request">
                            <td class="headerTable" colspan="4">&nbsp;</td>
                        </logic:present>
                        <logic:present name="folioView" scope="request">

                            <div style="width:100%"><span><html:link href="aclaraciones.do?axn=findFolioToPays" name="datosCliente" property="linkAclaracionFolio">Detalles y Aclaraciones</html:link></span></div>

                        </logic:present>
                        <logic:present name="currentView" scope="request">

                                <div style="width:100%"><span><html:link href="aclaraciones.do?axn=findAccountToPays" name="datosCliente" property="linkAclaracion">Detalles y Aclaraciones</html:link></span></div>

                        </logic:present>
                        <logic:present name="lastView" scope="request">

                                <div style="width:100%"><span><html:link href="aclaraciones.do?axn=findAccountToPays" name="datosCliente" property="linkAclaracion">Detalles y Aclaraciones</html:link></span></div>

                        </logic:present>
                        </div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="cobros.dire"/>:</span>
                            <logic:notEqual value="VACIO" name="datosCliente" property="clnFiscalAddr">
                                <div style="width:100%"><bean:write name="datosCliente" property="clnFiscalAddr"/></div>
                            </logic:notEqual>
                            <logic:notEqual value="VACIO" name="datosCliente" property="clienteDireccion">
                                <div style="width:100%"><bean:write name="datosCliente" property="clienteDireccion"/></div>
                            </logic:notEqual>
                        </div>
                        <div class="form-group col-sm-2">
                            <span><bean:message key="cobros.tarifa"/>:</span>
                            <logic:notEqual value="-1" name="datosCliente" property="rteId">
                                <div style="width:100%"><bean:write name="datosCliente" property="rteId"/></div>
                            </logic:notEqual>
                        </div>
                        <div class="form-group col-sm-2">
                            <span><bean:message key="cobros.mesadeudo"/>:</span>
                           <logic:notEqual value="-1" name="datosCliente" property="dueMonths">
                               <div style="width:100%"><bean:write name="datosCliente" property="dueMonths"/></div>
                           </logic:notEqual>
                        </div>
                    </div>
                    <div class="form-group col-sm-12">
                         <div class="form-group col-sm-4">
                            <span><bean:message key="aclara.refFolio"/>:</span>
                             <div style="width:100%"><bean:write name="datosCliente" property="numReferencia"/></div>
                         </div>
                    </div>
                </div>
                <logic:present name="error" scope="request">
                    <script type="text/javascript">
                        ALERTAGENERAL('Fue imposible realizar la Transacción ( pago de ' + '<%=request.getAttribute("error")%>' + ' )\n\nFavor de realizar el pago nuevamente. Si persiste el problema, póngase en contacto con Soporte.');
                    </script>
                </logic:present>
              <logic:notPresent name="currentView" scope="request">
                <div class="form-group col-sm-12">
                        <logic:notEqual value="" name="datosCliente" property="msjFechaCobro">
                        <div class="form-group col-sm-12" align="center"><span><bean:write name="datosCliente" property="msjFechaCobro"/>
                        <logic:equal value="<%=String.valueOf(com.tecmty.Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO)%>" property="pipeStatus" name="datosCliente">

                                    <bean:message key="cobros.cargoRec"/>
                        </logic:equal></span></div>
                        </logic:notEqual>
                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                                            <thead>
                                                <tr>
                                                    <td>&nbsp;</td>
                                                    <td ><span><bean:message key="cobros.subtotal"/></span></td>
                                                    <td ><span><bean:message key="cobros.iva"/></span></td>
                                                    <td ><span><bean:message key="cobros.TOTAL"/></span></td>

                                                </tr>
                                            </thead>

                                                    <tbody>

                                                                         <tr >
                                                                            <td ><span><bean:message key="cobros.totalservicio"/>:</span></td>
                                                                            <td  id="subS">
                                                                            <logic:notEqual value="-1" name="datosCliente" property="totalAmount1LastPeriod">
                                                                                <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" ><bean:write name="datosCliente" property="totalAmount1LastPeriod" /></fmt:formatNumber>
                                                                            </logic:notEqual>
                                                                            </td>
                                                                            <td  id="ivaS">
                                                                            <logic:notEqual value="-1" name="datosCliente" property="totalAmount1TaxLastPeriod">
                                                                               <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" > <bean:write name="datosCliente" property="totalAmount1TaxLastPeriod" /></fmt:formatNumber>
                                                                            </logic:notEqual>
                                                                            </td>
                                                                            <td  id="totS">
                                                                            <logic:notEqual value="-1" name="datosCliente" property="totalEmpresa">
                                                                                <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" ><bean:write name="datosCliente" property="totalEmpresa" /></fmt:formatNumber>
                                                                            </logic:notEqual>
                                                                            </td>
                                                                         </tr>
                                                    </tbody>
                                        </table>

                                         <div class="col-sm-12" align="center">
                                            <span style="font-size:20px"><bean:message key="cobros.TOTAL"/>
                                            <div  id="totResult">
                                              <logic:notEqual value="-1" name="datosCliente" property="total">
                                                  <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="datosCliente" property="total" /></fmt:formatNumber>
                                              </logic:notEqual>
                                            </div></span>
                                         </div>



                                <div class="form-group col-sm-12" align="right">
                                    <logic:present name="lastView" scope="request">
                                        <button class="boton" title="Cobrar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fPopUpActual(this.form); return false;" data-toggle="tooltip" title="Cobrar">
                                        <span class="glyphicon glyphicon-usd"></span></button>
                                    </logic:present>
                                    <logic:present name="folioView" scope="request">
                                        <button class="boton" title="Cobrar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fPopUpFolio(this.form); return false;" data-toggle="tooltip" title="Cobrar">
                                            <span class="glyphicon glyphicon-usd"></span>
                                        </button>
                                    </logic:present>
                                </div>

                    </div>
                </logic:notPresent>
                <logic:present name="currentView" scope="request">
                    <logic:notEqual value="" name="datosCliente" property="msjFechaCobro">
                     <div class="form-group col-sm-12" align="center"><span><bean:write name="datosCliente" property="msjFechaCobro"/>

                    <logic:equal value="<%=String.valueOf(com.tecmty.Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO)%>" property="pipeStatus" name="datosCliente">
                        <tr class="tableResults0">
                            <td class="error">
                                <bean:message key="cobros.cargoRec"/>
                            </td>
                        </tr>
                    </logic:equal></span></div>
                    </logic:notEqual>
                    <div class="form-group col-sm-12">
                     <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
                        <thead>
                            <tr>
                                <td  class="headerTable">&nbsp;</td>
                                <td><span><bean:message key="cobros.subtotal"/></span></td>
                                <td><span><bean:message key="cobros.iva"/></span></td>
                                <td><span><bean:message key="cobros.TOTAL"/></span></td>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td ><span><bean:message key="cobros.totalservicio"/>:</span></td>
                                <td id="subS2">
                                <logic:notEqual value="-1" name="datosCliente" property="totalAmount1CurrPeriod">
                                    <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" ><bean:write name="datosCliente" property="totalAmount1CurrPeriod" /></fmt:formatNumber>
                                </logic:notEqual>
                                </td>
                                <td  id="ivaS2">
                                <logic:notEqual value="-1" name="datosCliente" property="totalAmount1TaxCurrPeriod">
                                    <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" ><bean:write name="datosCliente" property="totalAmount1TaxCurrPeriod"/></fmt:formatNumber>
                                </logic:notEqual>
                                </td>
                                <td  id="totS2">
                                <logic:notEqual value="-1" name="datosCliente" property="totalEmpresa2">
                                    <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" ><bean:write name="datosCliente" property="totalEmpresa2" /></fmt:formatNumber>
                                </logic:notEqual>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    </div>

                        <div>
                            <div class="form-group col-sm-12" align="center">
                                <span style="font-size:20px"><bean:message key="cobros.TOTAL"/>
                                <div  id="totResult2">
                                    <logic:notEqual value="-1" name="datosCliente" property="total2">
                                        <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="datosCliente" property="total2" /></fmt:formatNumber>
                                    </logic:notEqual>
                                </div> </span>
                            </div>
                             <div class="form-group col-sm-12" align="right">
                                 <button class="boton" title="Cobrar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fPopUpUltimo(this.form); return false;" data-toggle="tooltip" title="Cobrar">
                                    <span class="glyphicon glyphicon-usd"></span>
                                 </button>
                             </div>
                        </div>

            </logic:present>
<!--aqui terminan los filtros-->

            </div>
        </div>
    </div>
  <logic:present name="altaOTI.insId">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="altaOTI.insId"/>');
        </script>
    </logic:present>
    <logic:present name="validaStatus">
        <script type="text/javascript">
        ALERTAGENERAL('Fue imposible dar de alta la Inpeccion<br>La Cuenta <bean:write name="validaStatus"/> tiene una Inspeccion sin terminar<br> Favor de ponerse en contacto con el personal de Inspecciones');
        </script>
    </logic:present>
    <logic:present name="errorHisTicket">
        <script type="text/javascript">
        ALERTAGENERAL('Fue imposible accesar a la Historia de los Tickets<br>Favor de intentarlo nuevamente. Si persiste el problema, póngase en contacto con Soporte.');
        </script>
    </logic:present>
    <logic:present name="errorPagoMultiple">
       <script type="text/javascript">
            ALERTAGENERAL('Fue imposible realizar el Pago Multiple<br>Favor de intentarlo nuevamente. Si persiste el problema, póngase en contacto con Soporte.');
        </script>
    </logic:present>

     <logic:notPresent name="aperturaCaja">
        <script type="text/javascript">
            if(document.forms[1].tipoCobro.value=="cuenta"){
                fBtnSubmit(document.forms[1],'findAccount');
            }
            else if (document.forms[1].tipoCobro.value=="folio"){
                fBtnSubmit(document.forms[1],'findFolio');
            }
            //fVistaVacia(document.forms[0]);
        </script>
    </logic:notPresent>
</html:form>
</div>
