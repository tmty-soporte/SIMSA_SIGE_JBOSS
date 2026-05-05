<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<html:form method="post" action="/registroEntrega.do">
<html:hidden property="axn" />
<html:hidden property="j2p" />
<html:hidden property="pgs" />
<html:hidden property="deliveryLongitud"/>
<html:hidden property="deliveryLatitud"/>
<html:hidden property="estatusEntrega"/>

<!DOCTYPE html>
<center><h2 class=""><strong><bean:message key="registroEntrega.titulo" /></strong></h2></center>
<div class="col-sm-12 col-centered">
   <div class="box box-default">
      <div class="box-header with-border">
         <h3 class="box-title"></h3>
         <div class="box-tools pull-rigth">
            <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
               <i class="fa fa-minus"></i>
            </button>
         </div>
      </div>
      <div class="box-body">
         <div class="form-group col-sm-6">
            <span><bean:message key="registroEntrega.cuenta" /></span>
            <div class="input-group" style="width:100%; ">
               <html:text  styleClass="input" style="width:95%" property="cuenta" maxlength="10" />
               <button style="width: 5%" data-toggle="tooltip" title="Buscar" class="botonSmall" onclick="fBtnEncuentraCuentaI(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                  <span class="fa fa-search"/>
               </button>
            </div>
         </div>
         <div class="form-group col-sm-6">
            <span style="width: 100%; float: left;"><bean:message key="registroEntrega.localizacion"/></span>
            <div class="input-group col-sm-2" style="width: 50%; float: left;">
               <span><bean:message key="registroEntrega.subsistema"/></span>
               <logic:present name="subsistemaRegistroEntrega">
                  <html:select style="width: 100%" styleClass="input" property="subsistema">
                        <html:options collection="subsistemaRegistroEntrega" property="subId" labelProperty="subName" />
                  </html:select>
               </logic:present>
            </div>
            <div class="input-group col-sm-2" style="width: 50%; float: left;">
               <span><bean:message key="registroEntrega.sector"/></span>
               <logic:present name="sectorRegistroEntrega">
                  <html:select style="width: 100%" styleClass="input" property="sector">
                        <html:options collection="sectorRegistroEntrega" property="secId" labelProperty="secName" />
                  </html:select>
               </logic:present>
            </div>
         </div>
         <div class="form-group col-sm-6">
            <span><bean:message key="registroEntrega.periodo"/></span>
            <div class="input-group" style="width: 100%">
               <logic:present name="periodoEntrega">
                  <html:select styleClass="input" property="periodoEntrega" style="width:100%">
                     <html:options collection="periodoEntrega" property="key" labelProperty="value" />
                  </html:select>
               </logic:present>
            </div>
         </div>
         <div class="form-group col-sm-6">
            <span><bean:message key="registroEntrega.tarifa"/></span>
            <div class="input-group" style="width: 100%">
               <logic:present name="tarifasRegistroEntrega">
                  <html:select styleClass="input" property="tarifa" style="width:100%">
                     <html:options collection="tarifasRegistroEntrega" property="rteId" labelProperty="rteDescription"/>
                  </html:select>
               </logic:present>
            </div>
         </div>
         <div class="form-group col-sm-6">
            <span style="float: left; width: 100%"><bean:message key="registroEntrega.fechaEntrega"/></span>
            <div class="input-group date datetimepicker1" style="width: 50%; float: left;">
               <span class="input-group-addon" style="font-size: 11px;"><bean:message key="registroEntrega.fecheEntregaInicial" /></span>
               <html:text onclick="fLimpiarFechaInicial(this.form);" 
               style="height: 25px; width:100%;text-align: left;"styleId="fechaEntregaInicial" readonly="true" styleClass="input-sm form-control" property="fechaEntregaInicial" />
               <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
            </div>
            <div class="input-group date datetimepicker2" style="float: right; width: 50%;">
               <span class="input-group-addon" style="font-size: 11px;"><bean:message key="micromedicion.final"/></span>
               <html:text onclick="fLimpiarFechaFinal(this.form);" style="height: 25px; width:100%;text-align: left;" styleId="fechaEntregaFinal" readonly="true" styleClass="input-sm form-control" property="fechaEntregaFinal"/>
               <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
            </div>
         </div>
         <div class="form-group col-sm-6">
            <span><bean:message key="registroEntrega.usuarioEntrega" /></span>
            <div class="input-group" style="width: 100%">
               <logic:present name="usuarioEntrega">
                  <html:select styleClass="input" property="usuarioEntrega" style="width:100%">
                     <html:options collection="usuarioEntrega" property="userId" labelProperty="userId" />
                  </html:select>
               </logic:present>
            </div>
         </div>
         <div class="form-group col-sm-6">
            <span><bean:message key="registroEntrega.estatusEntregado" /></span>
            <div class="input-group" style="width:100%">
               <html:select property="estatusEntregas" styleClass="input" style="width:100%">
                  <html:options collection="estatusEntrega" property="key" labelProperty="value"/>
               </html:select>
            </div>
         </div>
         <div class="form-group col-sm-12">
            <div align="right">
               <button data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton" onclick="return fBtnValBuscar(this.form); return false;">
                  <span class="glyphicon glyphicon-cog"></span>
               </button>
            </div>
         </div>
      </div>
   </div>
</div>
<div class="col-sm-12 col-centered">
   <div class="box box-default">
      <div class="box-header with-border">
         <div class="box-body">
            <% 
               String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
               if(keyPage != null){
                  Pager pager = (Pager)session.getAttribute(keyPage);
                  if(pager != null && pager.getNumPages() > 0){
                     request.setAttribute("tabla",pager.getPage());
                  }
               }
            %>
        <div class="table-responsive">    
            <div class="form-group col-sm-4">
               <button data-toggle="tooltip" title="Exporta a Excel" name="expExe" class="boton" id="downloadExcel" onclick="excelExp('gridTable', 'Registro de Entrega de Recibo'); setTimeout(' ocultaMsg()',5000);">
                  <i class="fa fa-file-excel-o" aria-hidden="true"></i>
               </button>
            </div>
            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
               <thead>
                  <tr>
                     <th><bean:message key="registroEntrega.cuenta" /></th>
                     <th><bean:message key="registroEntrega.titular" /></th>
                     <th><bean:message key="registroEntrega.direccion" /></th>
                     <th><bean:message key="registroEntrega.usuarioEntrega" /></th>
                     <th><bean:message key="registroEntrega.estatusEntrega" /></th>
                     <th><bean:message key="registroEntrega.fechaEntrega" /></th>
                     <th><bean:message key="registroEntrega.ubicacionEntrega"/></th>
                  </tr>
               </thead>
               <%  boolean toogle = false;%>
               <tbody>
                  <logic:present name="tabla" scope="request">
                     <logic:iterate name="tabla" id="registroEntrega" type="com.tecmty.db.bean.LotesVO">
                        <% toogle = !toogle;%>
                        <tr align="center" class="tableResults<%=toogle?0:1%>">
                           <td><bean:write name="registroEntrega" property="accId" /></td>
                           <td><bean:write name="registroEntrega" property="titular" /></td>
                           <td><bean:write name="registroEntrega" property="direccion" /></td>
                       <!--<td nowrap>
                              <bean:write name="registroEntrega" property="localizacion" />
                           </td>-->
                       <!--<td nowrap>
                              <bean:write name="registroEntrega" property="userId" />
                           </td>-->
                           <td><bean:write name="registroEntrega" property="nomCom"/></td>
                           <td><bean:write name="registroEntrega" property="estatusEntrega" /></td>
                           <td><bean:write name="registroEntrega" property="fechaEntrega" format="dd/MM/yyyy hh:mm:ss"/></td>
                           <td align="center">
                              <logic:equal name="registroEntrega" property="estatusEntrega" value="No">
                              </logic:equal>
                              <logic:notEqual name="registroEntrega" property="estatusEntrega" value="No">
                                 <a href="#" onclick="ubicacion(document.forms[0],'<bean:write name='registroEntrega' property='deliveryLatitude'/>', '<bean:write name='registroEntrega' property='deliveryLongitude'/>');return false;">
                                    <bean:message key="registroEntrega.verEntrega"/>
                                 </a>
                              </logic:notEqual>
                           </td>
                        </tr>
                     </logic:iterate>
                  </logic:present>
                  <logic:notPresent name="tabla" scope="request">
                     <tr align="center" class="tableResults0">
                        <td colspan="12" class="error" align="center">
                           <bean:message key="general.sinDatos" />
                        </td>
                     </tr>
                  </logic:notPresent>
               </tbody>
            </table>
            </div>
         </div>
      </div>
   </div>
</div>
<logic:present name="finalizado">
   <script type="text/javascript">
      alert('<bean:write name="finalizado"/>');
   </script>
</logic:present>
</html:form>