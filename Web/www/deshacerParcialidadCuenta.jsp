<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix="fmt"%>
<html:form method="post" action="/deshacerParcialidadCuenta.do" onreset="tipoCliente(this.form)">
   <html:hidden property="axn"/>
   <html:hidden property="j2p"/>
   <html:hidden property="pgs"/>
   <%--<html:hidden property="accId"/--%>
   <html:hidden property="hparId"/>
   <!--aqui empiezan los filtros-->
   <div class="col-sm-12 col-centered ">
      <h2 class="text-center"><strong>Cancelación de Convenios</strong></h2>
   </div>
   <logic:present name="imprimircuentadescuentos" scope="request">
      <script type="text/javascript">fImprimirCuenta(document.forms[0]);</script>
   </logic:present>
   <div class="col-sm-12 col-centered ">
      <div class="box box-default">
         <div class="box-header with-border" >
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
               <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
               <div></div>
            </div>
         </div>
         <div class="box-body">
            <div class="form-group col-sm-4"></div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="descuentos.cuenta"/>
               </span>
               <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                  <div class="input-group" style="width:100%; ">
                     <logic:equal value="true" name="ParcialidadesJuridico" scope="session">
                        <html:text styleClass="input"  property="accId" readonly="true"  style="width:90%; "/>
                        <!-- <button data-toggle="tooltip" title="Encontrar" style="width:10%;" class="boton" onmouseout="fInactivo(this.firstChild);"> -->
                        <button data-toggle="tooltip" title="Encontrar" style="width:10%;" class="boton" onmouseout="fInactivo(this.firstChild);" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);">
                        <span class="glyphicon glyphicon-search"></span></button>
                     </logic:equal>
                     <logic:notEqual value="true" name="ParcialidadesJuridico" scope="session">
                        <html:text styleClass="input"  property="accId" onkeypress="fOnEnter(this.form); "  style="width:90%; "/>
                        <button data-toggle="tooltip" title="Encontrar" style="width:10%;" class="boton" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-search"></span></button>
                     </logic:notEqual>
                  </div>
               </div>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <logic:notEqual value="0" name="datosCliente" property="accId" scope="request">
                     <bean:write name="datosCliente" property="accId" scope="request"/>
                  </logic:notEqual>
               </span>
            </div>
            <div class="form-group col-sm-12"></div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.mesfac"/>
               </span>
               <bean:message key='<%=((com.tecmty.db.bean.AccountsVO)request.getAttribute("datosCliente")).getMesFacturado()%>'/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.localiz"/>
               </span>
               <bean:write name="datosCliente" property="locationNum"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.nombre"/>
               </span>
               <bean:write name="datosCliente" property="clienteName"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.tarifa"/>
               </span>
               <bean:write name="datosFactura" property="rteDescription"/>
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
                  <bean:message key="aclara.mesade"/>
               </span>
               <logic:notEqual value="0" name="datosFactura" property="dueMonths" scope="request">
                  <bean:write name="datosFactura" property="dueMonths"/>
               </logic:notEqual>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.diaTom"/>
               </span>
               <bean:write name="datosFactura" property="dmtDescription"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="aclara.consumo"/>
               </span>
               <logic:notEqual value="0" name="datosFactura" property="totalEnergy" scope="request">
                  <bean:write name="datosFactura" property="totalEnergy"/>
               </logic:notEqual>
            </div>
            <div class="form-group col-sm-12" align="right">
               <logic:equal value="true" name="vistaVaciaDescuentosJuridico" scope="session">
                  <button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);">
                  <span class="glyphicon glyphicon-arrow-left"></span></button>
               </logic:equal>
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
                  }
                  %>
               <div class="form-group col-sm-4">
                  <logic:notPresent name="tabla" scope="request">
                     <button class="boton" disabled="true" >
                     <span class="glyphicon glyphicon-trash"></span>
                     </button>
                  </logic:notPresent>
                  <logic:present name="tabla" scope="request">
                     <button  data-toggle="tooltip" title="Cancelar Convenio"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelarParcialidad(this.form); return false;">
                     <span class="fa fa-times"></span></button>
                  </logic:present>
                  <logic:notEqual value="true" name="ParcialidadesJuridico" scope="session">
                     <button  data-toggle="tooltip" title="Cerrar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelar(this.form); return false;">
                     <span class="fa fa-times"></span></button>
                  </logic:notEqual>
                  <logic:equal value="true" name="ParcialidadesJuridico" scope="session">
                     <button  data-toggle="tooltip" title="Regresar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);">
                     <span class="glyphicon glyphicon-arrow-left"></span></button>
                  </logic:equal>
               </div>
               <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                  <thead>
                     <tr class="headerGrid">
                        <th>
                           <bean:message key="aclara.idParcialidad"/>
                        </th>
                        <th>
                           <bean:message key="aclara.fecha"/>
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
                        <th>
                           <bean:message key="aclara.abono"/>
                        </th>
                        <th>
                           <bean:message key="aclara.numparcialidades"/>
                        </th>
                        <th>
                           <bean:message key="aclara.periodorealizacion"/>
                        </th>
                     </tr>
                  </thead>
                  <%  boolean toogle = false;%>
                  <tbody>
                     <logic:present name="tabla" scope="request">
                        <logic:iterate name="tabla" id="accPartiality" type="com.tecmty.db.bean.HisPartialityVO">
                           <%  toogle = !toogle;%>
                           <tr class="tableResults<%=toogle?0:1%>">
                              <td>
                                 <bean:write name="accPartiality" property="hparId"/>
                              </td>
                              <td>
                                 <bean:write name="accPartiality" property="createdDateTimeString"/>
                              </td>
                              <td>
                                 <fmt:setLocale value="es_MX"/>
                                 <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                    <bean:write  name="accPartiality" property="movSubtotal"/>
                                 </fmt:formatNumber>
                              </td>
                              <td>
                                 <fmt:setLocale value="es_MX"/>
                                 <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                    <bean:write  name="accPartiality" property="movAmountTax1"/>
                                 </fmt:formatNumber>
                              </td>
                              <td>
                                 <fmt:setLocale value="es_MX"/>
                                 <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                    <bean:write  name="accPartiality" property="importe"/>
                                 </fmt:formatNumber>
                              </td>
                              <td>
                                 <fmt:setLocale value="es_MX"/>
                                 <fmt:formatNumber type="currency"   pattern="$#,##0.00" >
                                    <bean:write  name="accPartiality" property="abono"/>
                                 </fmt:formatNumber>
                              </td>
                              <td>
                                 <bean:write name="accPartiality" property="numero"/>
                              </td>
                              <td>
                                 <bean:write name="accPartiality" property="hparApplyPeriod"/>
                              </td>
                           </tr>
                        </logic:iterate>
                     </logic:present>
                  </tbody>
               </table>
            </div>
         </div>
      </div>
   </div>
   <!--aqui terminan los filtros-->
</html:form>
<logic:present name="msjDisc" scope="request">
   <logic:equal value="noexiste" name="msjDisc">
      <td align="center" class="errorMessage">El descuento que intent� cancelar no existe.</td>
   </logic:equal>
   <logic:equal value="ok" name="msjDisc">
      <td align="center" class="errorMessage">Descuento cancelado exitosamente.</td>
   </logic:equal>
   <tr>
      <td>&nbsp;</td>
   </tr>
</logic:present>
<logic:present name="cuentaInvalida" scope="request">
   <tr>
      <td align="center" class="errorMessage"><%=request.getAttribute("cuentaInvalida")%></td>
   </tr>
   <tr>
      <td>&nbsp;</td>
   </tr>
</logic:present>
<logic:present name="cuentaJuridico" scope="request">
   <tr>
      <td align="center" class="errorMessage"><%=request.getAttribute("cuentaJuridico")%></td>
   </tr>
   <tr>
      <td>&nbsp;</td>
   </tr>
</logic:present>
<logic:present name="msjParcCuenta" scope="request">
   <logic:equal name="msjParcCuenta" value="ok" scope="request">
      <tr>
         <td align="center" class="errorMessage">Convenio deshecho correctamente</td>
      </tr>
   </logic:equal>
   <logic:equal name="msjParcCuenta" value="error" scope="request">
      <tr>
         <td align="center" class="errorMessage">Error al deshacer el convenio</td>
      </tr>
   </logic:equal>
   <logic:equal name="msjParcCuenta" value="advertencia" scope="request">
      <tr>
         <td align="center" class="errorMessage">Convenio NO deshecho, No se puede deshacer el convenio sobre un convenio, con algun pago o con descuento</td>
      </tr>
   </logic:equal>
   <logic:equal name="msjParcCuenta" value="noexiste" scope="request">
      <tr>
         <td align="center" class="errorMessage">El id. del convenio a deshacer no existe, favor de verificar</td>
      </tr>
   </logic:equal>
</logic:present>