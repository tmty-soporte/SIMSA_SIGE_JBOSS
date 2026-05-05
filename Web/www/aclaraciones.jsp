<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
   <html:hidden property="axn"/>
   <html:hidden property="j2p"/>
   <html:hidden property="pgs"/>
   <html:hidden styleId="accId" property="accId"/>
   <html:hidden property="folId"/>
   <html:hidden property="tipoCobro"/>
   <html:hidden property="focus"/>
   <html:hidden property="bandera"/>
   <html:hidden property="radioCobro"/>
   <html:hidden styleId="rutaQRS" property="rutaQR"/>
   <input type="hidden" value="" name="hostName" id="hostName" ></input>
   <!--aqui empiezan los filtros-->
   <!DOCTYPE html>
   <logic:present name="edoCuentaEMPRESA" scope="request">
      <logic:notEqual value="****" property="mensajeCuenta" name="datosCliente">
         <div align="center" class="error">
            <bean:write name="datosCliente" property="mensajeCuenta"/>
         </div>
      </logic:notEqual>
   </logic:present>
   <div class="col-sm-12 col-centered ">
      <h2 class="text-center">
         <strong>
            <bean:message key="aclara.datosUsu"/>
         </strong>
      </h2>
   </div>
   <div class="col-sm-12 col-centered">
      <div class="box box-default">
         <!--aqui empiezan los filtros-->
         <div class="box-header with-border" >       
         </div>
         <div class="box-body">
            <div class="form-group col-sm-12" style="padding:0" >
               <div class="form-group col-sm-4"  style="padding:0">
                  <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;"  >
                     <div class="input-group" style="width:100%" >
                        <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta" >
                        <html:text style="width:181px; height:31px;" styleClass="input"  property="tipoId" onkeypress="return fOnEnter( event,this.form );" maxlength="13" onblur="this.focus();"/>
                        <button style="width:31px; height:31px;" data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                           <span class="glyphicon glyphicon-search"></span>
                        </button>
                     </div>
                  </div>
               </div>
               <div class="form-group col-sm-4" style="margin-top: 15px">
                  <span style="font-size:26px;">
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
                  </span>
               </div>
               <div class="form-group col-sm-4 datOculta" align="right">
                  <logic:present name="edoCuentaEMPRESA" scope="request">
                     <div class="navbar-custom-menu pull-rigth" >
                        <ul class="nav navbar-nav pull-right" style="width:padding:0">
                           <li class="dropdown user user-menu" >
                              <a class="btn btn-primary dropdown-toggle" style="border-radius: 8px;padding: 5px;background:  transparent;border:  transparent;" type="button" data-toggle="dropdown" href="#">
                                 <span class="glyphicon glyphicon-option-horizontal"></span>
                              </a>
                              <ul class="dropdown-menu aclara" style="background:white !important; box-shadow: 0px 0px 10px 0px rgba(0,0,0,0.75); width:45px;">
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnPagos(this.form)">
                                       <bean:message key="aclara.btnpago"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnLecturas(this.form)">
                                       <bean:message key="aclara.btnlecturas"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnTarifas(this.form)">
                                       <bean:message key="aclara.btntarifas"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnCargos(this.form)">
                                       <bean:message key="aclara.btncargos"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnSanciones(this.form)">
                                       <bean:message key="aclara.btnsanciones"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnBitacoraPadron(this.form)">
                                       <bean:message key="aclara.btnbitacora"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnCalendarioFacturacion(this.form)">
                                       <bean:message key="aclara.btncalendario"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white"  onclick="fBtnJuridico(this.form)">
                                       <bean:message key="aclara.btnjuridico"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnInspecciones(this.form)">
                                       <bean:message key="aclara.btninspecciones"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnFacturaciones(this.form)">
                                       <bean:message key="aclara.btnfacturaciones"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnDescuentos(this.form)">
                                       <bean:message key="aclara.btndescuentos"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white"  onclick="fBtnObservaciones(this.form)">
                                       <bean:message key="aclara.btnobservaciones"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnCondicionamiento(this.form)">
                                       <bean:message key="aclara.btncondicionamiento"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnParcialidades(this.form)">
                                       <bean:message key="aclara.btnparcialidades"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnRetenciones(this.form)">
                                       <bean:message key="aclara.btnretenciones"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fImprimeReporte(this.form,'<bean:write name="datosCliente" property="mensajeCuenta"/>'); return false;">
                                    <bean:message key="aclara.btnhistoria"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnEmergencies(this.form)">
                                       <bean:message key="aclara.btnemergencies"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnQuejas(this.form)">
                                       <bean:message key="aclara.btnquejas"/>
                                    </button>
                                 </li>
                                 <li>
                                    <button style="width: 100%; border:none; background: white; border:white" onclick="fBtnOrdenes(this.form)">
                                       <bean:message key="aclara.btnordenes"/>
                                    </button>
                                 </li>
                              </ul>
                           </li>
                        </ul>
                     </div>
                  </logic:present>
               </div>
            </div>
            <div class="form-group col-sm-12" >
            </div>
            <div class="form-group col-sm-6 divtab" style="border-color: #cccccc !important;
               padding: 0px;border-bottom: 2px solid; border-left: 2px solid;border-right: 2px solid;
               border-radius:  8px 0px 8px 8px;">
               <ul class="nav nav-tabs">
                  <li class="active">
                     <a data-toggle="tab" href="#tab1">
                        <bean:message key="aclara.datosUsu"/>
                     </a>
                  </li>
                  <li>
                     <a data-toggle="tab" href="#tab2"  >
                        <bean:message key="aclara.datosFac"/>
                     </a>
                  </li>
                  <li><a data-toggle="tab" href="#tab3" class="tabno" >Cuenta</a></li>
                  <li><a data-toggle="tab" href="#tab4"  class="tabno" >Opciones</a></li>
               </ul>
               <div class="tab-content">
                  <div id="tab1" class="tab-pane fade in active">
                     <br>	
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.tipocuenta"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="tacDescription"/>
                        </div>
                     </div>
                     <!--<div class="form-group col-xs-6">
                        <span><bean:message key="aclara.fecCreacion"/></span>
                        <logic:present name="creacion" scope="request">
                        <div style="width:100%"><bean:write name="creacion"  scope="request" formatKey="domiciliacion.fomatofecha"/></div>
                        </logic:present>
                        </div>-->
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.mesfac"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="mesFacturado"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.localiz"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="locationNum"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-12">
                        <span>
                           <bean:message key="aclara.nombre"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="clienteName"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-12">
                        <span>
                           <bean:message key="aclara.dir"/>
                           <bean:message key="aclara.predio"/>
                        </span>
                        <logic:notEqual value="" name="datosCliente" property="accId">
                           <div style="width:100%">
                              <bean:write name="datosCliente" property="clienteDireccion"/>
                           </div>
                        </logic:notEqual>
                     </div>
                     <div class="form-group col-xs-12">
                        <span>
                           <bean:message key="aclara.col"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="rznName"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-12">
                        <span>
                           <bean:message key="lotes.entreCalles"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="betweenStreets"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-12">
                        <span>
                           <bean:message key="aclara.dir"/>
                           <bean:message key="aclara.fiscal"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="clnDirFis"/>
                        </div>
                     </div>
                     <logic:notEqual property="accIdDeliveryAddress" value="0" name="datosCliente" scope="session">
                        <div class="form-group col-xs-12">
                           <span>
                              <bean:message key="aclara.cuentaAg"/>
                           </span>
                           <div style="width:100%">
                              <bean:write name="datosCliente" property="accIdDeliveryAddress"/>
                           </div>
                        </div>
                        <div class="form-group col-xs-12">
                           <span>
                              <bean:message key="aclara.localizAg"/>
                              <bean:message key="aclara.cuentaAg"/>
                           </span>
                           <div style="width:100%">
                              <bean:write name="datosCliente" property="locationNum2"/>
                           </div>
                        </div>
                     </logic:notEqual>
                     <logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
                        <div class="form-group col-xs-12">
                           <span>
                              <bean:message key="aclara.dir"/>
                              <bean:message key="aclara.entrega"/>
                           </span>
                           <div style="width:100%">
                              <bean:write name="datosCliente" property="accDA"/>
                           </div>
                        </div>
                     </logic:equal>
                     <logic:notEqual value="0" property="accIdDeliveryAddress" name="datosCliente">
                        <logic:equal value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
                           <div class="form-group col-xs-12">
                              <span>
                                 <bean:message key="aclara.dir"/>
                                 <bean:message key="aclara.entrega"/>
                              </span>
                              <div style="width:100%">
                                 <bean:write name="datosCliente" property="accDA"/>
                              </div>
                              <%-- <td class="rowVerde"><bean:write name="datosCliente" property="accDA"/></td> --%>
                           </div>
                        </logic:equal>
                        <logic:notEqual value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
                           <div class="form-group col-xs-12">
                              <span>
                                 <bean:message key="aclara.dir"/>
                                 <bean:message key="aclara.entrega"/>
                              </span>
                              <div style="width:100%">
                                 <bean:write name="datosCliente" property="accDA"/>
                              </div>
                              <%-- </td><td colspan="2" align="left" class="rowRojo"><bean:write name="datosCliente" property="accDA"/></td></tr> --%>
                           </div>
                        </logic:notEqual>
                     </logic:notEqual>
                     <div class="form-group col-xs-4">
                        <span>
                           <bean:message key="aclara.tel"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="clnTel"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-4">
                        <span>
                           <bean:message key="aclara.tel2"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="clnTel2"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-4">
                        <span>
                           <bean:message key="aclara.telcel"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="clnTelCel"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-12">
                        <span>Numero Referencia</span>
                        <div style="width:100%">
                           <bean:write name="datosCliente" property="numReferencia"/>
                        </div>
                     </div>
                  </div>
                  <div id="tab2" class="tab-pane fade">
                     <%-- <div class="form-group sol-sm-12" align="center" style="font-weight:bold">
                        <span style="font-size:18px;"><bean:message key="aclara.datosFac"/></span>
                        </div> --%>
                     <br>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.consumo"/>
                        </span>
                        <logic:notEqual value="0" name="datosFactura" property="totalEnergy" scope="request">
                           <div style="width:100%">
                              <bean:write name="datosFactura" property="totalEnergy"/>
                           </div>
                        </logic:notEqual>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.mesade"/>
                        </span>
                        <logic:notEqual value="0" name="datosFactura" property="dueMonths" scope="request">
                           <div style="width:100%">
                              <bean:write name="datosFactura" property="dueMonths"/>
                           </div>
                        </logic:notEqual>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.numSerie"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="metIdString"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.marca"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="mbrDescription"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.diaTom"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="dmtDescription"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.tipo"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="mtypDescription"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.promCal"/>
                        </span>
                        <logic:notEqual value="0" name="datosFactura" property="accAverageConsumption" scope="request">
                           <div style="width:100%">
                              <bean:write name="datosFactura" property="accAverageConsumption"/>
                           </div>
                        </logic:notEqual>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.promSug"/>
                        </span>
                        <logic:notEqual value="0" name="datosFactura" property="accSuggestedConsumption" scope="request">
                           <div style="width:100%">
                              <bean:write name="datosFactura" property="accSuggestedConsumption"/>
                           </div>
                        </logic:notEqual>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.promFij"/>
                        </span>
                        <logic:notEqual value="0" name="datosFactura" property="accFixConsumption" scope="request">
                           <div style="width:100%">
                              <bean:write name="datosFactura" property="accFixConsumption"/>
                           </div>
                        </logic:notEqual>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.tarifa"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="rteDescription"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.giro"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="indDescription"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-12">
                        <span>
                           <bean:message key="aclara.servicio"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="servicios"/>
                        </div>
                     </div>
                     <%-- AQUI SE QUITO EL COMBO CON LOS SERVICIOS POR PETICION DE CARLOS; LO QUISO CONCATENADO
                        <td align="right" class="headerTable"><bean:message key="aclara.servicio"/>:</td>
                        <td class="fieldDis">
                        <logic:present name="serviciosCuenta" scope="request">
                            <html:select property="servicios" styleClass="input" style="width:99%">
                                <html:options collection="serviciosCuenta" property="key" labelProperty="value"/>
                            </html:select>
                        </logic:present>
                        </td>
                        --%>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.periodoCon"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="limInfAntString"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>al:</span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="limSupAntString"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.instMed"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="instalationDateString"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.vencimiento"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="dueDateString"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.proxLect"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="nextLectureString"/>
                        </div>
                     </div>
                     <div class="form-group col-xs-6">
                        <span>
                           <bean:message key="aclara.sancion"/>
                        </span>
                        <div style="width:100%">
                           <bean:write name="datosFactura" property="cutDateString"/>
                        </div>
                     </div>
                  </div>
                  <div id="tab3" class="tab-pane fade">
                     <logic:present name="edoCuentaEMPRESA" scope="request">
                        <div class = "col-sm-12" align="center">
                           <span style="font-size:18px;">
                              <bean:message key="aclara.edoCuenta"/>
                           </span>
                        </div>
                        <div class="col-md-12 tablenoinfo">
                           <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                              <thead>
                                 <tr class="headerGrid">
                                    <th>
                                       <bean:message key="aclara.concepto"/>
                                    </th>
                                    <th>
                                       <bean:message key="aclara.subtotal"/>
                                    </th>
                                    <th>
                                       <bean:message key="aclara.iva"/>
                                    </th>
                                    <th>
                                       <bean:message key="aclara.total"/>
                                    </th>
                                 </tr>
                              </thead>
                              <%	boolean toogle = false;%>
                              <tbody>
                                 <logic:present name="edoCuentaEMPRESA" scope="request">
                                    <logic:iterate name="edoCuentaEMPRESA" id="accEdoCta" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                       <%	toogle = !toogle;%>	
                                       <tr   class="tableResults<%=toogle?0:1%>">
                                          <td style=" white-space: unset;">
                                             <html:link href="aclaraciones.do?axn=viewDetail" name="accEdoCta" property="linkDetalle">
                                                <bean:write name="accEdoCta" property="congDescription"/>
                                             </html:link>
                                          </td>
                                          <td>
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write name="accEdoCta" property="subtotal"/>
                                             </fmt:formatNumber>
                                          </td>
                                          <td>
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write name="accEdoCta" property="taxes"/>
                                             </fmt:formatNumber>
                                          </td>
                                          <td>
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write name="accEdoCta" property="total"/>
                                             </fmt:formatNumber>
                                          </td>
                                       </tr>
                                    </logic:iterate>
                                 </logic:present>
                                 <tr  class="headerGrid">
                                    <td style=" white-space: unset;">
                                       <bean:write name="edoCuentaEMPRESATOTAL" property="congDescription"/>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write name="edoCuentaEMPRESATOTAL" property="subtotal"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write name="edoCuentaEMPRESATOTAL" property="taxes"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                          <bean:write name="edoCuentaEMPRESATOTAL" property="total"/>
                                       </fmt:formatNumber>
                                    </td>
                                 </tr>
                              </tbody>
                           </table>
                           <logic:empty name="edoCuentaEMPRESA" scope="request">CUENTA SIN ADEUDO
                           </logic:empty>
                        </div>
                     </logic:present>
                     <logic:present name="datosDetalle" scope="request">
                        <div class = "col-sm-12 " align="center">
                           <span style="font-size:18px;">Detalle de Estado Cuenta</span>
                        </div>
                        <div class="col-sm-12 tablenoinfo">
                           <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
                              <thead>
                                 <tr class="headerGrid">
                                    <th>
                                       <bean:message key="aclara.concepto"/>
                                    </th>
                                    <th>
                                       <bean:message key="aclara.subtotal"/>
                                    </th>
                                    <th>
                                       <bean:message key="aclara.iva"/>
                                    </th>
                                    <th>
                                       <bean:message key="aclara.total"/>
                                    </th>
                                 </tr>
                              <thead>
                                 <%	boolean toogle = false;
                                    %>
                              <tbody>
                                 <logic:present name="datosDetalle" scope="request">
                                    <logic:iterate name="datosDetalle" id="accEdoCta" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                       <%	toogle = !toogle;
                                          %>	
                                       <logic:notEqual value="true" property="isSubtotal" name="accEdoCta">
                                          <tr align="center" class="tableResults<%=toogle?0:1%>">
                                             <td align="left">
                                                <bean:write name="accEdoCta" property="conDescription"/>
                                             </td>
                                             <td align="right">
                                                <fmt:setLocale value="es_MX"/>
                                                <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                   <bean:write name="accEdoCta" property="subtotal"/>
                                                </fmt:formatNumber>
                                             </td>
                                             <td align="right">
                                                <fmt:setLocale value="es_MX"/>
                                                <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                   <bean:write name="accEdoCta" property="taxes"/>
                                                </fmt:formatNumber>
                                             </td>
                                             <td align="right">
                                                <fmt:setLocale value="es_MX"/>
                                                <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                   <bean:write name="accEdoCta" property="total"/>
                                                </fmt:formatNumber>
                                             </td>
                                          </tr>
                                       </logic:notEqual>
                                       <logic:equal value="true" property="isSubtotal" name="accEdoCta">
                                          <tr align="center" class="tableResults<%=toogle?0:1%>">
                                             <td  align="left" class="fieldDis">
                                                <bean:write name="accEdoCta" property="conDescription"/>
                                             </td>
                                             <td  align="right" class="fieldDis">
                                                <fmt:setLocale value="es_MX"/>
                                                <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                   <bean:write  name="accEdoCta" property="subtotal"/>
                                                </fmt:formatNumber>
                                             </td>
                                             <td  align="right" class="fieldDis">
                                                <fmt:setLocale value="es_MX"/>
                                                <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                   <bean:write  name="accEdoCta" property="taxes"/>
                                                </fmt:formatNumber>
                                             </td>
                                             <td  align="right" class="fieldDis">
                                                <fmt:setLocale value="es_MX"/>
                                                <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                                   <bean:write name="accEdoCta" property="total"/>
                                                </fmt:formatNumber>
                                             </td>
                                          </tr>
                                          <tr>
                                             <td class="headerTable" colspan="4">&nbsp;</td>
                                          </tr>
                                       </logic:equal>
                                    </logic:iterate>
                                 </logic:present>
                              </tbody>
                           </table>
                        </div>
                     </logic:present>
                  </div>
                  <div id="tab4" class="tab-pane fade">
                     <div class="form-group col-md-12" style="padding:0">
                        <logic:present name="edoCuentaEMPRESA" scope="request">
                           <div class="form-group col-sm-12" style="padding:0">
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;" onclick="fBtnPagos(this.form)">
                                 <bean:message key="aclara.btnpago"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnLecturas(this.form)">
                                 <bean:message key="aclara.btnlecturas"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnTarifas(this.form)">
                                 <bean:message key="aclara.btntarifas"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnCargos(this.form)">
                                 <bean:message key="aclara.btncargos"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnSanciones(this.form)">
                                 <bean:message key="aclara.btnsanciones"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnBitacoraPadron(this.form)">
                                 <bean:message key="aclara.btnbitacora"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnCalendarioFacturacion(this.form)">
                                 <bean:message key="aclara.btncalendario"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnJuridico(this.form)">
                                 <bean:message key="aclara.btnjuridico"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnInspecciones(this.form)" >
                                 <bean:message key="aclara.btninspecciones"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnFacturaciones(this.form)">
                                 <bean:message key="aclara.btnfacturaciones"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnDescuentos(this.form)">
                                 <bean:message key="aclara.btndescuentos"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnObservaciones(this.form)">
                                 <bean:message key="aclara.btnobservaciones"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnCondicionamiento(this.form)">
                                 <bean:message key="aclara.btncondicionamiento"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnParcialidades(this.form)">
                                 <bean:message key="aclara.btnparcialidades"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnRetenciones(this.form)">
                                 <bean:message key="aclara.btnretenciones"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fImprimeReporte(this.form,'<bean:write name="datosCliente" property="mensajeCuenta"/>'); return false;">
                              <bean:message key="aclara.btnhistoria"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnEmergencies(this.form)">
                                 <bean:message key="aclara.btnemergencies"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnQuejas(this.form)">
                                 <bean:message key="aclara.btnquejas"/>
                              </button>
                              <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnOrdenes(this.form)">
                                 <bean:message key="aclara.btnordenes"/>
                              </button>
                              <button class="botonGde" onclick="fBtnEntregas(this.form)" >
                                 <bean:message key="aclara.btnentregas"/>
                              </button>
                           </div>
                        </logic:present>
                        <logic:present name="backToPayAccount" scope="session">
                           <div class="form-group col-sm-12" align="right">
                              <button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnRegresaCobrosAccount(this.form)">
                              <span class="glyphicon glyphicon-arrow-left"></span></button>
                           </div>
                        </logic:present>
                     </div>
                  </div>
               </div>
            </div>
            <div class="form-group col-sm-6 datOculta" style="padding:0;">
               <!-- <div style="OVERFLOW: auto; HEIGHT: 300px; WIDTH: 420px;"><table width="300"  border="0" align="center"> -->
               <logic:present name="edoCuentaEMPRESA" scope="request">
                  <div class = "col-sm-12" align="center">
                     <span style="font-size:18px;">
                        <bean:message key="aclara.edoCuenta"/>
                     </span>
                  </div>
                  <div class="col-md-12 tablenoinfo">
                     <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                        <thead>
                           <tr class="headerGrid">
                              <th>
                                 <bean:message key="aclara.concepto"/>
                              </th>
                              <th>
                                 <bean:message key="aclara.subtotal"/>
                              </th>
                              <th>
                                 <bean:message key="aclara.iva"/>
                              </th>
                              <th>
                                 <bean:message key="aclara.total"/>
                              </th>
                           </tr>
                        </thead>
                        <%	boolean toogle = false;%>
                        <tbody>
                           <logic:present name="edoCuentaEMPRESA" scope="request">
                              <logic:iterate name="edoCuentaEMPRESA" id="accEdoCta" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                 <%	toogle = !toogle;%>	
                                 <tr   class="tableResults<%=toogle?0:1%>">
                                    <td width="40%" align="left">
                                       <html:link href="aclaraciones.do?axn=viewDetail" name="accEdoCta" property="linkDetalle">
                                          <bean:write name="accEdoCta" property="congDescription"/>
                                       </html:link>
                                    </td>
                                    <td width="20%" align="right">
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write name="accEdoCta" property="subtotal"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td width="20%" align="right">
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write name="accEdoCta" property="taxes"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td width="20%" align="right">
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write name="accEdoCta" property="total"/>
                                       </fmt:formatNumber>
                                    </td>
                                 </tr>
                              </logic:iterate>
                           </logic:present>
                           <tr  class="headerGrid">
                              <td width="40%" align="left">
                                 <bean:write name="edoCuentaEMPRESATOTAL" property="congDescription"/>
                              </td>
                              <td width="20%" align="right">
                                 <fmt:setLocale value="es_MX"/>
                                 <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                    <bean:write name="edoCuentaEMPRESATOTAL" property="subtotal"/>
                                 </fmt:formatNumber>
                              </td>
                              <td width="20%" align="right">
                                 <fmt:setLocale value="es_MX"/>
                                 <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                    <bean:write name="edoCuentaEMPRESATOTAL" property="taxes"/>
                                 </fmt:formatNumber>
                              </td>
                              <td width="20%" align="right">
                                 <fmt:setLocale value="es_MX"/>
                                 <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                    <bean:write name="edoCuentaEMPRESATOTAL" property="total"/>
                                 </fmt:formatNumber>
                              </td>
                           </tr>
                           <logic:empty name="edoCuentaEMPRESA" scope="request">
                              <tr align="center" class="tableResults0">
                                 <td colspan="7" class="error" align="center">CUENTA SIN ADEUDO</td>
                              </tr>
                           </logic:empty>
                        </tbody>
                     </table>
                  </div>
               </logic:present>
               <div class="col-sm-12 tablenoinfo">
               	<logic:present name="datosDetalle" scope="request">
                     <div class = "col-sm-12 " align="center">
                        <span style="font-size:18px;">Detalle de Estado Cuenta</span>
                     </div>
                     <!--aqui empieza el grid de resultados-->
                     <div class="col-md-12 tablenoinfo" style="padding:0; width:-webkit-fill-available;">
                        <table border="0" class="table table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="">
                           <thead>
                              <tr class="headerGrid">
                                 <th>
                                    <bean:message key="aclara.concepto"/>
                                 </th>
                                 <th>
                                    <bean:message key="aclara.subtotal"/>
                                 </th>
                                 <th>
                                    <bean:message key="aclara.iva"/>
                                 </th>
                                 <th>
                                    <bean:message key="aclara.total"/>
                                 </th>
                              </tr>
                           <thead>
                              <%	boolean toogle = false;
                                 %>
                           <tbody>
                              <logic:present name="datosDetalle" scope="request">
                                 <logic:iterate name="datosDetalle" id="accEdoCta" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                    <%	toogle = !toogle;
                                       %>	
                                    <logic:notEqual value="true" property="isSubtotal" name="accEdoCta">
                                       <tr align="center" class="tableResults<%=toogle?0:1%>">
                                          <td align="left">
                                             <bean:write name="accEdoCta" property="conDescription"/>
                                          </td>
                                          <td align="right">
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write name="accEdoCta" property="subtotal"/>
                                             </fmt:formatNumber>
                                          </td>
                                          <td align="right">
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write name="accEdoCta" property="taxes"/>
                                             </fmt:formatNumber>
                                          </td>
                                          <td align="right">
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write name="accEdoCta" property="total"/>
                                             </fmt:formatNumber>
                                          </td>
                                       </tr>
                                    </logic:notEqual>
                                    <logic:equal value="true" property="isSubtotal" name="accEdoCta">
                                       <tr align="center" class="tableResults<%=toogle?0:1%>">
                                          <td  align="left" class="fieldDis">
                                             <bean:write name="accEdoCta" property="conDescription"/>
                                          </td>
                                          <td  align="right" class="fieldDis">
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write  name="accEdoCta" property="subtotal"/>
                                             </fmt:formatNumber>
                                          </td>
                                          <td  align="right" class="fieldDis">
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                                <bean:write  name="accEdoCta" property="taxes"/>
                                             </fmt:formatNumber>
                                          </td>
                                          <td  align="right" class="fieldDis">
                                             <fmt:setLocale value="es_MX"/>
                                             <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                                <bean:write name="accEdoCta" property="total"/>
                                             </fmt:formatNumber>
                                          </td>
                                       </tr>
                                       <tr>
                                          <td class="headerTable" colspan="4">&nbsp;</td>
                                       </tr>
                                    </logic:equal>
                                 </logic:iterate>
                              </logic:present>
                           </tbody>
                        </table>
                     </div>
                  </logic:present>
               </div>
               
            </div>
            <div class="form-group col-md-12 datOculta" style="padding:0">
               <logic:present name="edoCuentaEMPRESA" scope="request">
                  <div class="form-group col-sm-12" style="padding:0">
                     <button id="boton1" style="width: 136px; font-size:12px; height:  28px;margin: 4px;" onclick="fBtnPagos(this.form)">
                        <bean:message key="aclara.btnpago"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnLecturas(this.form)">
                        <bean:message key="aclara.btnlecturas"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnTarifas(this.form)">
                        <bean:message key="aclara.btntarifas"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnCargos(this.form)">
                        <bean:message key="aclara.btncargos"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnSanciones(this.form)">
                        <bean:message key="aclara.btnsanciones"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnBitacoraPadron(this.form)">
                        <bean:message key="aclara.btnbitacora"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnCalendarioFacturacion(this.form)">
                        <bean:message key="aclara.btncalendario"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnJuridico(this.form)">
                        <bean:message key="aclara.btnjuridico"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnInspecciones(this.form)" >
                        <bean:message key="aclara.btninspecciones"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnFacturaciones(this.form)">
                        <bean:message key="aclara.btnfacturaciones"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnDescuentos(this.form)">
                        <bean:message key="aclara.btndescuentos"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnObservaciones(this.form)">
                        <bean:message key="aclara.btnobservaciones"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnCondicionamiento(this.form)">
                        <bean:message key="aclara.btncondicionamiento"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnParcialidades(this.form)">
                        <bean:message key="aclara.btnparcialidades"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnRetenciones(this.form)">
                        <bean:message key="aclara.btnretenciones"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fImprimeReporte(this.form,'<bean:write name="datosCliente" property="mensajeCuenta"/>'); return false;">
                     <bean:message key="aclara.btnhistoria"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnEmergencies(this.form)">
                        <bean:message key="aclara.btnemergencies"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnQuejas(this.form)">
                        <bean:message key="aclara.btnquejas"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;"  onclick="fBtnOrdenes(this.form)">
                        <bean:message key="aclara.btnordenes"/>
                     </button>
                     <button style="width: 136px; font-size:12px; height:  28px;margin: 4px;" onclick="fBtnEntregas(this.form)" >
                        <bean:message key="aclara.btnentregas"/>
                     </button>
                  </div>
               </logic:present>
               <logic:present name="backToPayAccount" scope="session">
                  <div class="form-group col-sm-12" align="right">
                     <button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnRegresaCobrosAccount(this.form)">
                     <span class="glyphicon glyphicon-arrow-left"></span></button>
                  </div>
               </logic:present>
               <logic:present name="currentPeriod" scope="request">
                  <logic:equal value="No existe cuenta" name="currentPeriod" scope="request">
                     <script type="text/javascript">
                        //No existe cuenta
                        alert("No existe cuenta");
                     </script>
                  </logic:equal>
                  <logic:notEqual value="No existe cuenta" name="currentPeriod" scope="request">
                     <script type="text/javascript">
                        //Falta calendario comercial del periodo actual
                        alert("Imposible obtener la informacion de la cuenta. \n\r Favor de actualizar el Calendario Comercial");
                     </script>
                  </logic:notEqual>
               </logic:present>
               <logic:equal value="0" name="Facturacion" scope="request">
                  <script type="text/javascript">
                     //Falta calendario comercial del ultimo periodo
                     alert("Imposible obtener la informacion de la cuenta. \n\r Favor de actualizar el Calendario Comercial");
                  </script>
               </logic:equal>
            </div>
         </div>
      </div>
   </div>
</html:form>