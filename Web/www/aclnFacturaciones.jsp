<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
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
   <html:hidden property="cccPeriod"/>
   <html:hidden property="deliveryLongitud"/>
   <html:hidden property="deliveryLatitud"/>
   <!--aqui empiezan los filtros-->
   <!DOCTYPE html>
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
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
               <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
            </div>
         </div>
         <div class="box-body">
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.cuenta"/>
               </span>
               <bean:write name="datosCliente" property="accId"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.mesfac"/>
               </span>
               <bean:write name="datosCliente" property="mesFacturado"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.nombre"/>
               </span>
               <bean:write name="datosCliente" property="clienteName"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.localiz"/>
               </span>
               <bean:write name="datosCliente" property="locationNum"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.dir"/>
                  <bean:message key="aclara.predio"/>
               </span>
               <bean:write name="datosCliente" property="clienteDireccion"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.dir"/>
                  <bean:message key="aclara.fiscal"/>
               </span>
               <bean:write name="datosCliente" property="clnDirFis"/>
            </div>
            <logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
               <div class="form-group col-sm-4">
                  <span>
                     <bean:message key="aclara.dir"/>
                     <bean:message key="aclara.entrega"/>
                  </span>
                  <bean:write name="datosCliente" property="accDA"/>
               </div>
            </logic:equal>
            <logic:notEqual value="0" property="accIdDeliveryAddress" name="datosCliente">
               <logic:equal value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
                  <div class="form-group col-sm-4">
                     <span>
                        <bean:message key="aclara.dir"/>
                        <bean:message key="aclara.entrega"/>
                     </span>
                     <bean:write name="datosCliente" property="accDA"/>
                  </div>
               </logic:equal>
               <logic:notEqual value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
                  <div class="form-group col-sm-4">
                     <span>
                        <bean:message key="aclara.dir"/>
                        <bean:message key="aclara.entrega"/>
                     </span>
                     <bean:write name="datosCliente" property="accDA"/>
                  </div>
               </logic:notEqual>
            </logic:notEqual>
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
               <div class="form-group col-sm-4 tablenoinfo" >
                  <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="">
                     <thead>
                        <tr class="tableTitle" >
                           <th>
                              <bean:message key="aclara.facturacion"/>
                           </th>
                        </tr>
                     </thead>
                     <%  boolean toogle = false;%>
                     <tbody>
                        <logic:present name="tabla" scope="request">
                           <logic:iterate name="tabla" id="periodosCuenta" type="com.tecmty.db.bean.MovementsVO">
                              <%  toogle = !toogle;%>
                              <tr class="tableResults<%=toogle?0:1%>" >
                                 <td>
                                    <html:link href="aclaraciones.do?axn=conceptosFacturaciones" name="periodosCuenta" property="linkDetalleFacturacion">
                                       <bean:write name="periodosCuenta" property="cccPeriod"/>
                                    </html:link>
                                 </td>
                              </tr>
                           </logic:iterate>
                        </logic:present>
                     </tbody>
                  </table>
               </div>
               <div class="form-group col-sm-8 tablenoinfo">
                    <div class = "col-sm-12">
                        <h4 class="text-center">
                           <strong>
                                <bean:message key="aclara.entregasfactu" />
                           </strong>
                        </h4>
                    </div>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                        <thead>
                            <tr class="headerTable">
                                <th><bean:message key="aclara.usuarioEntrega" /></th>
                                <th><bean:message key="aclara.fechaEntrega" /></th>
                                <th><bean:message key="aclara.ubicacionEntrega"/></th>
                            </tr>
                        </thead>
                        <tbody>
                            <%int i = 0;%>
                            <logic:present name="periodo" scope="request">
                                <logic:iterate name="entregasFact" id="entrega" scope="request">
                                    <tr class="tableResults<%=i%>">
                                        <td align="center"><bean:write name="entrega" property="NOMCOM"/></td>
                                        <td align="center"><bean:write name="entrega" property="DELIVERY_DATE" format="dd/MM/yyyy hh:mm:ss"/></td>
                                        <td align="center">
                                          <a href="#" onclick="ubicacion(document.forms[0],'<bean:write name='entrega' property='DELIVERY_LONGITUDE'/>', '<bean:write name='entrega' property='DELIVERY_LATITUDE'/>');">
                                             <bean:message key="aclara.verEntrega"/>
                                          </a>
                                        </td>
                                    </tr>
                                </logic:iterate>
                            </logic:present>
                            <logic:empty name="periodo" scope="request">
                                <tr>
                                    <td class="tableTitle" colspan="6" align="center">
                                    </td>
                                </tr>
                            </logic:empty>
                        </tbody>
                    </table>
               </div>
               <div class="form-group col-sm-8 tablenoinfo" >
                  <div class = "col-sm-12">
                     <logic:present name="periodo" scope="request">
                        <h4 class="text-center">
                           <strong>
                              <bean:message key="aclara.lectura"/>
                              <%=request.getAttribute("periodo")%>
                           </strong>
                        </h4>
                     </logic:present>
                     <logic:empty name="periodo" scope="request">
                        <h4 class="text-center">
                           <strong>
                              <bean:message key="aclara.lectura"/>
                           </strong>
                        </h4>
                     </logic:empty>
                  </div>
                  <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                     <thead>
                        <tr class="headerTable">
                           <th>
                              <bean:message key="aclara.lectura"/>
                           </th>
                           <th>
                              <bean:message key="aclara.factLectAnt"/>
                           </th>
                           <th>
                              <bean:message key="aclara.volumenSinCorregir"/>
                           </th>
                           <th>
                              <bean:message key="aclara.totalEnergia"/>
                           </th>
                           <th>
                              <bean:message key="aclara.anomalia"/>
                           </th>
                           <th>
                              <bean:message key="aclara.fecha"/>
                           </th>
                        </tr>
                     </thead>
                     <%  boolean toogle1 = false;%>
                     <tbody>
                        <logic:present name="aclaracionLecturas" scope="request">
                           <%  toogle1 = !toogle1;%>
                           <tr  class="tableResults<%=toogle1?0:1%>" >
                              <td>
                                 <bean:write name="aclaracionLecturas" property="lectLecture"/>
                              </td>
                              <td>
                                 <bean:write name="aclaracionLecturas" property="lectLecturePrev"/>
                              </td>
                              <td>
                                 <bean:write name="aclaracionLecturas" property="lectConsumption"/>
                              </td>
                              <td>
                                 <bean:write name="aclaracionLecturas" property="totalEnergy"/>
                              </td>
                              <td>
                                 <bean:write name="aclaracionLecturas" property="anmDescription"/>
                              </td>
                              <td>
                                 <bean:write name="aclaracionLecturas" property="lectDateString"/>
                              </td>
                           </tr>
                        </logic:present>
                     </tbody>
                  </table>
               </div>
               <div class="form-group col-sm-8 tablenoinfo">
                  <div class = "col-sm-12">
                     <h4 class="text-center">
                        <strong>
                           <bean:message key="aclara.edoCuenta"/>
                        </strong>
                     </h4>
                  </div>
                  <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
                     <thead>
                        <tr class="headerTable" >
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
                     <%  boolean toogle2 = false;%>
                     <tbody>
                        <logic:present name="aclaracionFacturacion" scope="request">
                           <logic:iterate name="aclaracionFacturacion" id="facturacion" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                              <%  toogle2 = !toogle2;%>
                              <tr class="tableResults<%=toogle2?0:1%>" >
                                 <td>
                                    <html:link href="aclaraciones.do?axn=viewDetailFacturaciones" name="facturacion" property="linkDetalleFacturacion">
                                       <bean:write name="facturacion" property="congDescription"/>
                                    </html:link>
                                 </td>
                                 <td>
                                    <fmt:setLocale value="es_MX"/>
                                    <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                       <bean:write  name="facturacion" property="subtotal"/>
                                    </fmt:formatNumber>
                                 </td>
                                 <td>
                                    <fmt:setLocale value="es_MX"/>
                                    <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                       <bean:write  name="facturacion" property="taxes"/>
                                    </fmt:formatNumber>
                                 </td>
                                 <td>
                                    <fmt:setLocale value="es_MX"/>
                                    <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                       <bean:write  name="facturacion" property="total"/>
                                    </fmt:formatNumber>
                                 </td>
                              </tr>
                           </logic:iterate>
                           <!-- REZAGO INICIA -->
                           <logic:present name="aclaracionFacturacionRezago" scope="request">
                              <logic:iterate name="aclaracionFacturacionRezago" id="facturacionRezago" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                                 <%  toogle2 = !toogle2;%>
                                 <tr class="tableResults<%=toogle2?0:1%>" >
                                    <td>
                                       <html:link href="aclaraciones.do?axn=viewDetailFacturaciones" name="facturacionRezago" property="linkDetalleFacturacion">
                                          <bean:write name="facturacionRezago" property="congDescription"/>
                                       </html:link>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="facturacionRezago" property="subtotal"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="facturacionRezago" property="taxes"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="facturacionRezago" property="total"/>
                                       </fmt:formatNumber>
                                    </td>
                                 </tr>
                              </logic:iterate>
                           </logic:present>
                           <!-- REZAGO TERMINA -->
                           <logic:present name="edoCuentaEMPRESATOTAL" scope="request">
                              <tr  class="headerTable">
                                 <td>
                                    <bean:write name="edoCuentaEMPRESATOTAL" property="congDescription" />
                                 </td>
                                 <td>
                                    <fmt:setLocale value="es_MX"/>
                                    <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                       <bean:write  name="edoCuentaEMPRESATOTAL" property="subtotal"/>
                                    </fmt:formatNumber>
                                 </td>
                                 <td>
                                    <fmt:setLocale value="es_MX"/>
                                    <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                       <bean:write  name="edoCuentaEMPRESATOTAL" property="taxes"/>
                                    </fmt:formatNumber>
                                 </td>
                                 <td>
                                    <fmt:setLocale value="es_MX"/>
                                    <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                       <bean:write  name="edoCuentaEMPRESATOTAL" property="total"/>
                                    </fmt:formatNumber>
                                 </td>
                              </tr>
                              <logic:greaterThan value="0" property="proBalanceApplied" name="facturacion">
                                 <tr class="headerTable" >
                                    <td>
                                       <bean:message key="aclara.pagosAnticipados"/>
                                    </td>
                                    <td></td>
                                    <td></td>
                                    <td>
                                       - 
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="facturacion" property="proBalanceApplied"/>
                                       </fmt:formatNumber>
                                    </td>
                                 </tr>
                              </logic:greaterThan>
                              <tr  class="tableTitle" style="font-size:15px;" >
                                 <td>
                                    <bean:message key="aclara.facturacionesTotal"/>
                                 </td>
                                 <td></td>
                                 <td></td>
                                 <td>
                                    <fmt:setLocale value="es_MX"/>
                                    <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                       <bean:write  name="edoCuentaEMPRESATOTAL" property="totalFinal"/>
                                    </fmt:formatNumber>
                                 </td>
                              </tr>
                              <logic:greaterThan value="0" property="saldoAfavor" name="facturacion">
                                 <tr class="headerTable" >
                                    <td>
                                       <bean:message key="aclara.saldoPendienteAplicar"/>
                                    </td>
                                    <td></td>
                                    <td></td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                          <bean:write  name="facturacion" property="saldoAfavor"/>
                                       </fmt:formatNumber>
                                    </td>
                                 </tr>
                              </logic:greaterThan>
                           </logic:present>
                           <%-- <logic:empty name="aclaracionFacturacion" scope="request">
                              <logic:empty name="aclaracionFacturacionRezago" scope="request">
                                  <bean:message key="aclara.ctaSinFacturaciones"/>
                              </logic:empty>
                              </logic:empty> --%>
                        </logic:present>
                  </table>
               </div>
               <div class="form-group col-sm-8 tablenoinfo">
                  <logic:present name="datosDetalleFacturacion" scope="request">
                     <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable3">
                        <thead>
                           <tr class="headerTable">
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
                        <%  boolean toogle3 = false;%>
                        <tbody>
                           <logic:iterate name="datosDetalleFacturacion" id="accEdoCta" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
                              <%  toogle3 = !toogle3;%>
                              <logic:notEqual value="true" property="isSubtotal" name="accEdoCta">
                                 <tr class="tableResults<%=toogle3?0:1%>">
                                    <td>
                                       <bean:write name="accEdoCta" property="conDescription"/>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="accEdoCta" property="subtotal"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="accEdoCta" property="taxes"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                          <bean:write  name="accEdoCta" property="total"/>
                                       </fmt:formatNumber>
                                    </td>
                                 </tr>
                              </logic:notEqual>
                              <logic:equal value="true" property="isSubtotal" name="accEdoCta">
                                 <tr class="tableResults<%=toogle?0:1%>">
                                    <td>
                                       <bean:write name="accEdoCta" property="congDescription"/>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="accEdoCta" property="subtotal"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="#,##0.00" >
                                          <bean:write  name="accEdoCta" property="taxes"/>
                                       </fmt:formatNumber>
                                    </td>
                                    <td>
                                       <fmt:setLocale value="es_MX"/>
                                       <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                          <bean:write name="accEdoCta" property="total" />
                                       </fmt:formatNumber>
                                    </td>
                                 </tr>
                              </logic:equal>
                           </logic:iterate>
                        </tbody>
                     </table>
                  </logic:present>
               </div>
               <div class="form-group col-sm-12" align="right">
                  <button data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
                  <span class="glyphicon glyphicon-arrow-left"></span></button>
               </div>
            </div>
         </div>
      </div>
   </div>
</html:form>