<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.text.SimpleDateFormat"%>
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
   <html:hidden property="axnPager"/>
   <html:hidden styleId="rutaQRS" property="rutaQR"/>
   <html:hidden property="deliveryLongitud"/>
   <html:hidden property="deliveryLatitud"/>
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
               <span><bean:message key="aclara.cuenta"/></span>
               <bean:write name="datosCliente" property="accId"/>
            </div>
            <div class="form-group col-sm-4">
               <span><bean:message key="aclara.mesfac"/></span>
               <bean:write name="datosCliente" property="mesFacturado"/>
            </div>
            <div class="form-group col-sm-4">
               <span><bean:message key="aclara.nombre"/></span>
               <bean:write name="datosCliente" property="clienteName"/>
            </div>
            <div class="form-group col-sm-4">
               <span><bean:message key="aclara.localiz"/></span>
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
            <div class="form-group col-sm-12" >
               <div align="left" id="CQR" style="width: 500px; height: 250px; padding-top: 20px;">
                  <strong>
                     <bean:message key="aclara.codigoQR"/>
                  </strong>
                  <logic:present name="ruta" scope="request">
                     <div class="col-sm-12">
                        <a id="link">
                           <img id="QR">
                        </a>
                     </div>
                     <div class="col-sm-12">
                        <span id="infos" style="color: #bbb"></span>
                     </div>
                  </logic:present>
                  <logic:empty name="ruta" scope="request">
                  </logic:empty>
               </div>
            </div>
         </div>
      </div>
   </div>
   <div class="col-sm-12 col-centered ">
      <div class="box box-default">
         <div class="box-header with-border" >
            <div class="box-body">
               <div class = "col-sm-12">
                  <div class = "col-sm-12">
                     <h4 class="text-center"><strong><bean:message key="aclara.historicoentregas" /></strong></h4>
                  </div>
               </div>
               <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                  <thead>
                     <tr class="headerGrid">
                        <th><bean:message key="aclara.usuarioEntrega" /></th>
                        <th><bean:message key="aclara.fechaEntrega" /></th>
                        <th><bean:message key="aclara.ubicacionEntrega"/></th>
                     </tr>
                  </thead>
                  <tbody>
                     <% int i = 0; %>
                     <logic:iterate name="entregas" id="entrega" scope="request">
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
                  </tbody>
               </table>
               <div class="form-group col-sm-12" align="right">
                  <button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
                  <span class="glyphicon glyphicon-arrow-left"></span></button>
               </div>
            </div>
         </div>
      </div>
   </div>
</html:form>