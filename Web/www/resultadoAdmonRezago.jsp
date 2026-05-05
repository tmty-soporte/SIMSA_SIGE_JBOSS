<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %><!--aqui terminan los taglibs requeridos -->

<div>
<html:form method="post" action="/admonRezago.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="tipoOrden4e"/>
<!--aqui empiezan los filtros-->
<logic:present name="rezago.rezagoerror" scope="request">
<div align="center" class="error"><html:errors property="rezago.rezagoerror"/></div>
</logic:present>
<div>
<logic:notPresent name="rezagoview" scope="request">
  <jsp:useBean id="rezagoview" class="com.tecmty.db.bean.WorkOrderVO" scope="request"/>
</logic:notPresent>
<!-- AKI EMPIEZA LA PANTALLA DE CAPTURA DE RESULTADO -->
<logic:equal name="admonRezagoForm" property="axn" value="self.edit">
<logic:present name="rezago.nordencapturada" scope="request">
  <script type="text/javascript">
  ALERTAGENERAL('<bean:write name="rezago.nordencapturada"/>');
  </script>
  </logic:present>
<div class="col-sm-12 col-centered ">
  <h2 class="text-center"><strong><bean:message key="rezago.titleCaptura"/></strong></h2>
 </div> 
<div class="col-sm-12 col-centered ">
    <div class="box box-default">
    <div class="box-header with-border" >
                <h3 class="box-title"></h3>
                <div class="box-tools pull-right">
                  <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                </div>
              </div>
    <div class="box-body" >
    <!-- AQUI EMPIEZA LA PARTE DE LA VISTA DE ORDENES DE CORTE Y DISPOSITIVO LIMITADOR -->
     <logic:notEqual value="2" name="rezagoview" property="woType">
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.nOrden"/>:</span>
          <html:text maxlength="20" styleClass="input" property="NOrden4e" style="width:100%" onkeyup="fdeshabilitar(this.form)" onkeypress="onEnterOrder(this.form,this.name);"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.cuenta"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="accId">
              <div style="width:100%"><bean:write name="rezagoview" property="accId"/></div>
            </logic:notEqual> 
        </div>
        <div class="form-group col-sm-4">
          <span> <bean:message key="rezago.titular"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="titular"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.direccion"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="direccion"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.localizacion"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="localizacion">
              <div style="width:100%"><bean:write name="rezagoview" property="localizacion"/></div>
            </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.estatus"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woStatus"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.mesesAdeudo"/>:</span>
          <logic:notEqual value="-1" name="rezagoview" property="dueMonths">
                    <div style="width:100%"><bean:write name="rezagoview" property="dueMonths"/></div>
                  </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaCaptura"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="captureDateString"/></div>
        </div>
        <logic:equal value="3" name="rezagoview" property="woType">
                <div class="form-group col-sm-4">
            <span><bean:message key="rezago.fechaImpresion"/>:</span>
                    <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
                  </div>
            </logic:equal>
            <logic:equal value="1" name="rezagoview" property="woType">
              <div class="form-group col-sm-4">
            <span><bean:message key="rezago.fechaImpresion"/>:</span>
                  <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
                </div>
            </logic:equal>
            <logic:equal value="2" name="rezagoview" property="woType">
              <div class="form-group col-sm-4">
            <span><bean:message key="rezago.fechaImpresion"/>:</span>
                  <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
                </div>
            </logic:equal>
          </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaAlta"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woDateString"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaRealizacion"/>:</span>
          <%-- <html:text styleId="fechaRealizacion4e" styleClass="input" property="fechaRealizacion4e"  readonly="true" style="width:8em"/>
                 <button onclick="fLimpiarFecha(this.form,'fechaRealizacion4e');displayCalendar(this.form.fechaRealizacion4e, 'dd/mm/yyyy',this);return false;"><img src="img/iCal.png" /></button> --%>
          <div class="input-group date datetimepicker1" style="width:100%">
            <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaRealizacion4e" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
          </div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.ubicacionToma"/>:</span>
          <html:select style="width:100%" property="ubicacionToma4e" styleClass="input" >
                    <html:options collection="REZAGO.EstatusUbicacionToma" property="key" labelProperty="value"/>
                  </html:select>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.atendio"/>:</span>
          <html:text styleClass="input" property="atendio4e" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.lectura"/>:</span>
          <html:text maxlength="20" styleClass="input" property="lectura4e" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.estadoMedidor"/>:</span>
          <html:select style="width:100%" property="estadoMedidor4e" styleClass="input" >
                    <html:options collection="REZAGO.EstadoMedidor" property="key" labelProperty="value"/>
                  </html:select>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.diametroMedidor"/>:</span>
          <html:select styleClass="input" property="diametroMedidor4e" style="width:100%">
                      <html:options collection="REZAGO.DMTID" property="dmtId" labelProperty="dmtDescription"/>
                   </html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.materialMedidor"/>:</span>
          <html:text maxlength="20" styleClass="input" property="materialMedidor4e" style="width:100%"/>
        </div>
        <logic:equal value="3" name="rezagoview" property="woType">
                <div class="form-group col-sm-4">
                  <span><bean:message key="rezago.dispositivoLimitador"/>:</span>
                      <html:select styleClass="input" property="dispositivoLimitador4e" style="width:100%">
                          <html:options collection="REZAGO.DEVID" property="devId" labelProperty="devDescription"/>
                      </html:select>
                  </div>
            </logic:equal>
             <!--Checkbox para resultado de orden en CORTE e INSTALACION DE DISPOSITIVO LIMITADOR-->
        <div class="form-group col-sm-4">
            <span><bean:message key="rezago.comentarios"/>:</span><br>
            <logic:equal value="0" name="rezagoview" property="closedValveComment">
               <input type="checkbox" name="closedValve4e" />
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="closedValveComment">
              <input type="checkbox" name="closedValve4e" checked="checked" />
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:notEqual>
           &nbsp; &nbsp; &nbsp; &nbsp;
              <logic:equal value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" />
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" checked="checked" />
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:notEqual>
             <br>
              <logic:equal value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" />
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" checked="checked" />
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:notEqual>
         &nbsp;
                <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" onclick="hideTextBox(this.form);" />
                <span><bean:message key="rezago.otros"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" checked="checked" onclick="hideTextBox(this.form);" />
               <span><bean:message key="rezago.otros"/></span>
             </logic:notEqual>
             
             <div id="comments4eTr">
                <html:textarea styleClass="input otherComments" property="otherComments" style="width:99%" rows="4" name="rezagoview" />
            <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <script type="text/javascript">
                    $('#comments4eTr').hide();
                </script>
              </logic:equal>
             </div>
        </div>
    <!-- Terminan checkbox para resultado de orden en CORTE e INSTALACION DE DISPOSITIVO LIMITADOR--> 
          </div>
          <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="center">
                <span><bean:message key="rezago.resultado"/></span>
                </div>
            <div class="form-group col-sm-12" align="center"> 
                 <html:textarea styleClass="input" property="comments4e" style="width:100%" rows="4"/>
                 </div>
        </div>
       <!-- Resultado de una cancelación unicamente para status de OT "CANCELADA" en pantalla solo lectura-->
          <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="center">
                <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.CANCELADA%>">
                    <div class="form-group col-sm-12" align="center">
                        <span>Resultado de Cancelación</span>
                </div>
                </logic:equal>
            </div>
            <div class="form-group col-sm-12" align="left"> 
                 <logic:notEqual value="" name="rezagoview" property="woCancellationComment">
          <span><bean:message key="rezago.observacion"/>:</span>
          <p><bean:write name="rezagoview" property="woCancellationComment"/></p>
        </logic:notEqual>
        <logic:notEqual value="" name="rezagoview" property="razon">
        <span><bean:message key="rezago.cancelacionRazon"/>:</span>
          <p><bean:write name="rezagoview" property="razon"/></p>
        </logic:notEqual>
            </div>
        </div>
        <!-- Terminan resultados de cancelación-->
        
      <div class="form-group col-sm-12" align="right">
        <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                <button class="boton" onclick="fBEliminarView(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Cancelar OT"><span class="glyphicon glyphicon-trash"></span></button>
            </logic:equal>
        <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                  <button  name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnGuardarOrdenRezago(this.form);return false;" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
              </logic:equal>
              <logic:notEqual name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                  <button name="botonGuardar" class="boton" disabled><span class="glyphicon glyphicon-floppy-disk"></span></button>
              </logic:notEqual>
              <logic:present name="backToAclarations" scope="session">
                  <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnRegresaAclaracionesAccount(this.form,<bean:write name="rezagoview" property="accId"/>)" data-toggle="tooltip" title="Cerrar"><span class="glyphicon glyphicon-arrow-left"></span></button>
              </logic:present>
              <logic:notPresent name="backToAclarations" scope="session">
                  <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelar(this.form)" data-toggle="tooltip" title="Cerrar"><span class="glyphicon glyphicon-remove"></span></button>
            </logic:notPresent>   
          </div>
        </logic:notEqual>
        <logic:equal value="2" name="rezagoview" property="woType">
        <div class="form-group col-sm-12">
          <div class="form-group col-sm-4">
            <span><bean:message key="rezago.nOrden"/>:</span>
            <html:text maxlength="20" styleClass="input" property="NOrden4e" style="width:100%" onkeyup="fdeshabilitar(this.form)" onkeypress="onEnterOrder(this.form,this.name);"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="rezago.cuenta"/>:</span>
        <logic:notEqual value="0" name="rezagoview" property="accId">
            <div style="width:100%"><bean:write name="rezagoview" property="accId"/></div>
          </logic:notEqual>
      </div>
          <div class="form-group col-sm-4">
        <span><bean:message key="rezago.titular"/>:</span>
        <div style="width:100%"><bean:write name="rezagoview" property="titular"/></div>
      </div>
    </div>
    <div class="form-group col-sm-12">
      <div class="form-group col-sm-4">
        <span><bean:message key="rezago.direccion"/>:</span>
        <div style="width:100%"><bean:write name="rezagoview" property="direccion"/></div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="rezago.localizacion"/>:</span>
        <logic:notEqual value="0" name="rezagoview" property="localizacion">
      <div style="width:100%"><bean:write name="rezagoview" property="localizacion"/></div>
          </logic:notEqual>
      </div>
    <div class="form-group col-sm-4">
        <span><bean:message key="rezago.lectura"/>:</span>
        <html:text maxlength="20" styleClass="input" property="lectura4e" style="width:98%"/>
    </div>
     
    </div>
    <div class="form-group col-sm-12">
       <!-- otra parte de orden de reconexion -->
        <div class="form-group col-sm-4">
        <span><bean:message key="rezago.fechaCaptura"/>:</span>
        <div style="width:100%"><bean:write name="rezagoview" property="captureDateString"/></div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="rezago.fechaImpresion"/>:</span>
        <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="rezago.fechaAlta"/>:</span>
        <div style="width:100%"><bean:write name="rezagoview" property="woDateString"/></div>
      </div>
     
    </div>
    <div class="form-group col-sm-12">
     <div class="form-group col-sm-4">
        <%-- <span><bean:message key="rezago.fechaRealizacion"/>:</span>
        <html:text styleId="fechaRealizacion4e" styleClass="input" property="fechaRealizacion4e"  readonly="true" style="width:8em"/>
                <fechaRealizacion4e onclick="fLimpiarFecha(this.form,'fechaRealizacion4e');displayCalendar(this.form.fechaRealizacion4e, 'dd/mm/yyyy',this);return false;"><img src="img/iCal.png" /></button> --%>
        <span><bean:message key="rezago.fechaRealizacion"/>:</span>
        <div class="input-group date datetimepicker1" style="width:100%">
          <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaRealizacion4e" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
        </div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="rezago.estatus"/>:</span>
        <div style="width:100%"><bean:write name="rezagoview" property="woStatus"/></div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="rezago.mesesAdeudo"/>:</span>
        <logic:notEqual value="-1" name="rezagoview" property="dueMonths">
              <div style="width:100%"><bean:write name="rezagoview" property="dueMonths"/></div>
            </logic:notEqual>
      </div>
      
    </div>
     <div class="form-group col-sm-12">
    <div class="form-group col-sm-4">
        <span><bean:message key="rezago.atendio"/>:</span>
        <html:text styleClass="input" property="atendio4e" style="width:100%"/>
      </div>
       <!--Checkbox para resultado de orden en RECONEXION-->
        <div class="form-group col-sm-4">
            <span><bean:message key="rezago.comentarios"/>:</span><br>
            <logic:equal value="0" name="rezagoview" property="closedValveComment">
               <input type="checkbox" name="closedValve4e" />
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="closedValveComment">
              <input type="checkbox" name="closedValve4e" checked="checked" />
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:notEqual>
           &nbsp; &nbsp; &nbsp; &nbsp;
              <logic:equal value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" />
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" checked="checked" />
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:notEqual>
             <br>
              <logic:equal value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" />
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" checked="checked" />
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:notEqual>
         &nbsp;
                <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" onclick="hideTextBox(this.form);" />
                <span><bean:message key="rezago.otros"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" checked="checked" onclick="hideTextBox(this.form);" />
               <span><bean:message key="rezago.otros"/></span>
             </logic:notEqual>
             
             <div id="comments4eTr">
                <html:textarea styleClass="input otherComments" property="otherComments" style="width:99%" rows="4" name="rezagoview" />
            <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <script type="text/javascript">
                    $('#comments4eTr').hide();
                </script>
              </logic:equal>
             </div>
        </div>
    <!-- Terminan checkbox para resultado de orden en RECONEXION--> 
      </div>
    <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="center">
                <span><bean:message key="rezago.resultado"/></span>
                </div>
            <div class="form-group col-sm-12" align="center"> 
                 <html:textarea styleClass="input" property="comments4e" style="width:100%" rows="4"/>
                 </div>
        </div>
         <!-- Resultado de una cancelación unicamente para status de OT "CANCELADA" en pantalla solo lectura-->
          <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="center">
                <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.CANCELADA%>">
                    <div class="form-group col-sm-12" align="center">
                        <span>Resultado de Cancelación</span>
                </div>
                </logic:equal>
            </div>
            <div class="form-group col-sm-12" align="left"> 
                 <logic:notEqual value="" name="rezagoview" property="woCancellationComment">
          <span><bean:message key="rezago.observacion"/>:</span>
          <p><bean:write name="rezagoview" property="woCancellationComment"/></p>
        </logic:notEqual>
        <logic:notEqual value="" name="rezagoview" property="razon">
        <span><bean:message key="rezago.cancelacionRazon"/>:</span>
          <p><bean:write name="rezagoview" property="razon"/></p>
        </logic:notEqual>
            </div>
        </div>
        <!-- Terminan resultados de cancelación-->
      <div class="form-group col-sm-12" align="right">
      <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                <button class="boton" onclick="fBEliminarView(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Cancelar OT"><span class="glyphicon glyphicon-trash"></span></button>
            </logic:equal>
          <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                  <button  name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnGuardarOrdenRezago(this.form);return false;" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
              </logic:equal>
              <logic:notEqual name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                  <button name="botonGuardar" class="boton" disabled><span class="glyphicon glyphicon-floppy-disk"></span></button>
              </logic:notEqual>
              <logic:present name="backToAclarations" scope="session">
                    <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnRegresaAclaracionesAccount(this.form,<bean:write name="rezagoview" property="accId"/>)" data-toggle="tooltip" title="Cerrar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                </logic:present>
                <logic:notPresent name="backToAclarations" scope="session">
                    <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelar(this.form)" data-toggle="tooltip" title="Cerrar"><span class="glyphicon glyphicon-remove"></span></button>
            </logic:notPresent>
          </div>
        </logic:equal>
        </div>
  </div>
</div>
  
</logic:equal>
<!-- AKI TERMINA LA PANTALLA DE CAPTURA DE RESULTADO -->
      
        
    
            
          

<!-- AKI EMPIEZA LA PANTALLA DE VISTA DE DETALLE -->
<logic:equal name="admonRezagoForm" property="axn" value="self.view">
<div class="col-sm-12 col-centered ">
  <h2 class="text-center"><strong><bean:message key="rezago.titleDetalle"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
    <div class="box box-default">
    <div class="box-header with-border" >
      <h3 class="box-title"></h3>
      <div class="box-tools pull-right">
        <div>
        </div>
      </div>
    </div>
    <div class="box-body"  >
       <!-- AQUI EMPIEZA LA PARTE DE LA VISTA DE ORDENES DE CORTE Y DISPOSITIVO LIMITADOR -->
        <logic:notEqual value="2" name="rezagoview" property="woType">
        <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.nOrden"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woId"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.cuenta"/>:</span>
            <logic:notEqual value="0" name="rezagoview" property="accId">
                <div style="width:100%"><bean:write name="rezagoview" property="accId"/></div>
             </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.titular"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="titular"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.direccion"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="direccion"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.localizacion"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="localizacion">
              <div style="width:100%"><bean:write name="rezagoview" property="localizacion"/></div>
            </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.estatus"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woStatus"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
            <span><bean:message key="rezago.mesesAdeudo"/>:</span>
                <logic:notEqual value="-1" name="rezagoview" property="dueMonths">
                    <div style="width:100%"><bean:write name="rezagoview" property="dueMonths"/></div>
                </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaCaptura"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="captureDateString"/></div>
        </div>
        <logic:equal value="3" name="rezagoview" property="woType">
                <div class="form-group col-sm-4">
                  <span><bean:message key="rezago.fechaImpresion"/>:</span>
                  <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
                </div>
            </logic:equal>
             <!-- otra parte -->
             <logic:equal value="1" name="rezagoview" property="woType">
              <div class="form-group col-sm-4">
                  <span><bean:message key="rezago.fechaImpresion"/>:</span>
                  <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
                </div>
            </logic:equal>
            <logic:equal value="2" name="rezagoview" property="woType">
              <div class="form-group col-sm-4">
                  <span><bean:message key="rezago.fechaImpresion"/>:</span>
                  <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
                </div>
            </logic:equal>
       </div>
       <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaAlta"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woDateString"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaRealizacion"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="realizationDateString"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.ubicacionToma"/>:</span>
          <logic:equal value="1" name="rezagoview" property="pipeLocation">
                <div style="width:100%">Interior</div>
                </logic:equal>
                <logic:equal value="2" name="rezagoview" property="pipeLocation">
                    <div style="width:100%">Exterior</div>
                </logic:equal>
            </div>
        </div>
        <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.atendio"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woApplicant"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.lectura"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="lecture">
                    <div style="width:100%"><bean:write name="rezagoview" property="lecture"/></div>
                </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.estadoMedidor"/>:</span>
          <logic:equal value="1" name="rezagoview" property="pipeStatus">
                  <div style="width:100%"> Completo</div>
                </logic:equal>
                <logic:equal value="2" name="rezagoview" property="pipeStatus">
                  <div style="width:100%">Incompleto</div>
                </logic:equal>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.diametroMedidor"/>:</span>
          <logic:notEqual value="-1" name="rezagoview" property="pipeDiameter">
                  <div style="width:100%"><bean:write name="rezagoview" property="dmtDescription"/></div>
              </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.materialMedidor"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="pipeMaterial"/></div>
        </div>
        <logic:equal value="3" name="rezagoview" property="woType">
                <div class="form-group col-sm-4">
            <span><bean:message key="rezago.dispositivoLimitador"/>:</span>
                    <div style="width:100%"><bean:write name="rezagoview" property="devDescription"/></div>
                </div>
            </logic:equal>
             <!--Checkbox para resultado de orden en CORTE e INSTALACION DE DISPOSITIVO LIMITADOR en pantalla solo lectura-->
        <div class="form-group col-sm-4">
            <span><bean:message key="rezago.comentarios"/>:</span><br>
            <logic:equal value="0" name="rezagoview" property="closedValveComment">
               <input type="checkbox" name="closedValve4e" disabled />
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="closedValveComment">
              <input type="checkbox" name="closedValve4e" checked="checked" disabled/>
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:notEqual>
           &nbsp; &nbsp; &nbsp; &nbsp;
              <logic:equal value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" disabled/>
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" checked="checked" disabled />
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:notEqual>
             <br>
              <logic:equal value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" disabled />
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" checked="checked" disabled/>
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:notEqual>
         &nbsp;
                <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" disabled/>
                <span><bean:message key="rezago.otros"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" checked="checked"  disabled/>
               <span><bean:message key="rezago.otros"/></span>
             </logic:notEqual>
             
             <div id="comments4eTr">
                <bean:write property="otherComments" name="rezagoview"/>
            <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <script type="text/javascript">
                    $('#comments4eTr').hide();
                </script>
              </logic:equal>
             </div>
        </div>
    <!-- Terminan checkbox para resultado de orden en CORTE e INSTALACION DE DISPOSITIVO LIMITADOR en pantalla solo lectura--> 
          </div>
            <!-- fin otra parte -->
         <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="rigth">
                <span><bean:message key="rezago.resultado"/></span>
                </div>
            <div class="form-group col-sm-12" style="width:100%" align="left">
                <bean:write name="rezagoview" property="woComments"/>
            </div>
        </div>
        <!-- Resultado de una cancelación unicamente para status de OT "CANCELADA" en pantalla solo lectura-->
          <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="center">
                <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.CANCELADA%>">
                    <div class="form-group col-sm-12" align="center">
                        <span>Resultado de Cancelación</span>
                </div>
                </logic:equal>
            </div>
            <div class="form-group col-sm-12" align="left"> 
                 <logic:notEqual value="" name="rezagoview" property="woCancellationComment">
          <span><bean:message key="rezago.observacion"/>:</span>
          <p><bean:write name="rezagoview" property="woCancellationComment"/></p>
        </logic:notEqual>
        <logic:notEqual value="" name="rezagoview" property="razon">
        <span><bean:message key="rezago.cancelacionRazon"/>:</span>
          <p><bean:write name="rezagoview" property="razon"/></p>
        </logic:notEqual>
            </div>
        </div>
        <!-- Terminan resultados de cancelación-->
        <div class="form-group col-sm-12" align="right">
          <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
            <button class="boton" onclick="fBtnEditarSelf(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Resultado de Orden"><span class="fa fa-file-text-o"></span></button>
                     </logic:equal>
                     <logic:present name="backToAclarations" scope="session">
                      <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnRegresaAclaracionesAccount(this.form,<bean:write name="rezagoview" property="accId"/>)" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                     </logic:present>
                     <logic:notPresent name="backToAclarations" scope="session">
                      <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelar(this.form)" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
              </logic:notPresent>
        </div>
      </logic:notEqual>
      <!-- AQUI TERMINA LA PARTE DE LA VISTA DE ORDENES DE CORTE Y DISPOSITIVO LIMITADOR -->
      
      <!-- AQUI EMPIEZA LA PARTE DE LA VISTA DE ORDENES DE RECONEXION -->
        <logic:equal value="2" name="rezagoview" property="woType">
        <div class="form-group col-sm-12">
          <div class="form-group col-sm-4">
          <span><bean:message key="rezago.nOrden"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woId"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.cuenta"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="accId">
              <div style="width:100%"><bean:write name="rezagoview" property="accId"/></div>
            </logic:notEqual>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.titular"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="titular"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.direccion"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="direccion"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.localizacion"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="localizacion">
              <div style="width:100%"><bean:write name="rezagoview" property="localizacion"/></div>
            </logic:notEqual>
        </div>
    <div class="form-group col-sm-4">
          <span><bean:message key="rezago.lectura"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="lecture">
              <div style="width:100%"><bean:write name="rezagoview" property="lecture"/></div>
          </logic:notEqual>
        </div>
      </div>
        <!-- otra parte de orden de reconexion -->
      <div class="form-group col-sm-12">
      <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaCaptura"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="captureDateString"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaImpresion"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="printingDateString"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaAlta"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woDateString"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
       <div class="form-group col-sm-4">
          <span><bean:message key="rezago.fechaRealizacion"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="realizationDateString"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.estatus"/>:</span>
          <div style="width:100%"><bean:write name="rezagoview" property="woStatus"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="rezago.mesesAdeudo"/>:</span>
          <logic:notEqual value="-1" name="rezagoview" property="dueMonths">
                    <div style="width:100%"><bean:write name="rezagoview" property="dueMonths"/></div>
                </logic:notEqual>
        </div>
      </div>
      <div class="form-group col-sm-12">
      <div class="form-group col-sm-4">
          <span><bean:message key="rezago.atendio"/>:</span>
          <logic:notEqual value="0" name="rezagoview" property="woApplicant">
              <div style="width:100%"><bean:write name="rezagoview" property="woApplicant"/></div>
            </logic:notEqual>
        </div>
            <!--Checkbox para resultado de orden en RECONEXION en pantalla solo lectura-->
        <div class="form-group col-sm-4">
            <span><bean:message key="rezago.comentarios"/>:</span><br>
            <logic:equal value="0" name="rezagoview" property="closedValveComment">
               <input type="checkbox" name="closedValve4e" disabled />
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="closedValveComment">
              <input type="checkbox" name="closedValve4e" checked="checked" disabled/>
              <span><bean:message key="rezago.cerradoValvula"/></span>
             </logic:notEqual>
           &nbsp; &nbsp; &nbsp; &nbsp;
              <logic:equal value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" disabled/>
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="meterRemovalComment">
                <input type="checkbox" name="meterRemoval4e" checked="checked" disabled />
                <span><bean:message key="rezago.retiroMedidor"/></span>
             </logic:notEqual>
             <br>
              <logic:equal value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" disabled />
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="padLockedComment">
                <input type="checkbox" name="padLocked4e" checked="checked" disabled/>
                <span><bean:message key="rezago.cerradoCandado"/></span>
             </logic:notEqual>
         &nbsp;
                <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" disabled/>
                <span><bean:message key="rezago.otros"/></span>
             </logic:equal>
             <logic:notEqual value="0" name="rezagoview" property="otherCommentsFlag">
                <input type="checkbox" name="otherCommentsF4e" checked="checked"  disabled/>
               <span><bean:message key="rezago.otros"/></span>
             </logic:notEqual>
             
             <div id="comments4eTr">
                <bean:write property="otherComments" name="rezagoview"/>
            <logic:equal value="0" name="rezagoview" property="otherCommentsFlag">
                <script type="text/javascript">
                    $('#comments4eTr').hide();
                </script>
              </logic:equal>
             </div>
        </div>
    <!-- Terminan checkbox para resultado de orden en RECONEXION en pantalla solo lectura--> 
        </div>
        <!-- fin otra parte -->
        <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="center">
                <span><bean:message key="rezago.resultado"/></span>
                </div>
            <div class="form-group col-sm-12" style="width:100%" align="left">
                <bean:write name="rezagoview" property="woComments"/>
            </div>
        </div>
         <!-- Resultado de una cancelación unicamente para status de OT "CANCELADA" en pantalla solo lectura-->
          <div class="form-group col-sm-12" align="center">
           <div class="form-group col-sm-12" align="center">
                <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.CANCELADA%>">
                    <div class="form-group col-sm-12" align="center">
                        <span>Resultado de Cancelación</span>
                </div>
                </logic:equal>
            </div>
            <div class="form-group col-sm-12" align="left"> 
                 <logic:notEqual value="" name="rezagoview" property="woCancellationComment">
          <span><bean:message key="rezago.observacion"/>:</span>
          <p><bean:write name="rezagoview" property="woCancellationComment"/></p>
        </logic:notEqual>
        <logic:notEqual value="" name="rezagoview" property="razon">
        <span><bean:message key="rezago.cancelacionRazon"/>:</span>
          <p><bean:write name="rezagoview" property="razon"/></p>
        </logic:notEqual>
            </div>
        </div>
        <!-- Terminan resultados de cancelación-->
      
        <div class="form-group col-sm-12" align="right">
          <logic:present name="backToAclarations" scope="session">
                        <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnRegresaAclaracionesAccount(this.form,<bean:write name="rezagoview" property="accId"/>)" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                    </logic:present>
                     <logic:notPresent name="backToAclarations" scope="session">
                        <logic:equal name="rezagoview" property="woStatus" value="<%=com.tecmty.Constants.EN_CAMPO%>">
                            <button class="boton" onclick="fBtnEditarSelf(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Resultado de Orden"><span class="fa fa-file-text-o"></span></button>
                        </logic:equal>
                        <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelar(this.form)" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
                    </logic:notPresent>
        </div>
        </logic:equal>
           <!-- AQUI TERMINA LA PARTE DE LA VISTA DE ORDENES DE RECONEXION -->
           </div>
      </div>
    </div> 
 </logic:equal>
<!-- AKI TERMINA LA PANTALLA DE VISTA DE DETALLE -->
</div>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
<br>
<!--aqui terminan los resultados-->
<logic:present name="rezago.rezagoerror" scope="request">
<div align="center" class="error"><bean:message key="rezago.rezagoerror"/></div><br>
</logic:present>

</html:form>
</div>
