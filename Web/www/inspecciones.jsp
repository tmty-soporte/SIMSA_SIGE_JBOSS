<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/inspections.do">
  <html:hidden property="axn"/>
  <html:hidden property="j2p"/>
  <html:hidden property="pgs"/>
  <html:hidden property="source" value="inspections.do"/>

  <center><h2 class=""><strong><bean:message key="inspecciones.title"/></strong></h2></center>
  <div class="col-sm-12 col-centered">
    <div class="box box-defualt">
      <div class="box-header with-border" >
        <h3 class="box-title"></h3>
        <div class="box-tools pull-right">
          <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
            <i class="fa fa-minus"></i>
          </button>
        </div>
      </div>
      <div class="box-body">
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.cuenta"/>:</span>
          <div class="input-group" style="width:100%; ">
              <html:text maxlength="14"  styleClass="input" property="accId" style="width:90%" />
              <button style="width: 10%" data-toggle="tooltip" title="Buscar" class="botonSmall" onclick="fBtnEncuentraCuentaI(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                <span class="fa fa-search"></span>
              </button>
          </div>
        </div>
        <div class="form-group col-sm-3">
          <span><bean:message key="inspecciones.folioSolicitud"/>:</span>
          <div class="input-group" style="width:100%; ">
              <html:text maxlength="14" styleClass="input" property="folId" style="width:90%"  />
              <button style="width: 10%" data-toggle="tooltip" title="Buscar" class="botonSmall" onclick="fBtnEncuentraFolioI(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                <span class="fa fa-search"></span>
              </button>
          </div>
        </div>
        <div class="form-group col-sm-3">
          <span><bean:message key="inspecciones.folioContrato"/>:</span>
          <html:select property="folioContrato" styleClass="input" style="width:100%">
            <html:options collection="inspecciones.folioContrato" property="key" labelProperty="value"/>
          </html:select>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.noti"/>:</span>
          <div class="input-daterange input-group">
            <span class="input-group-addon" style="font-size: 11px;"><bean:message key="inspecciones.inicial"/></span>
            <html:text maxlength="14"  styleClass="input" style="width: 100%" property="notiInicial" />
            <span class="input-group-addon" style="font-size: 11px;"><bean:message key="inspecciones.final" /></span>
            <html:text maxlength="14"  styleClass="input" style="width: 100%" property="notiFinal"/>
          </div>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.resultado"/>:</span>
          <html:select styleClass="input" property="result" style="width:100%">
            <html:options collection="catresultsI" property="resId" labelProperty="resDescription"/>
          </html:select>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.estatus"/>:</span>
          <html:select styleClass="input" property="status" style="width:100%">
            <html:options collection="inspecciones.Status" property="key" labelProperty="value"/>  
          </html:select>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.meter"/>:</span>
          <html:text styleClass="input" property="meter" style="width:100%"/>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.inspector"/>:</span>
          <html:select styleClass="input" property="inspector" style="width:100%">
            <html:options collection="inspectoresName" property="key" labelProperty="value"/>  
          </html:select>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.motivo"/>:</span>
          <html:select styleClass="input" property="anomaly" style="width:100%">
            <html:options collection="anomaliasAlta" property="anmId" labelProperty="anmDescription"/>
          </html:select>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.obspred"/>:</span>
          <html:select styleClass="input" property="lotComments" style="width:100%">
            <html:options collection="catobspred.OBSID" property="obsId" labelProperty="obsDescription"/>
          </html:select>
        </div>
        <div class="form-group col-sm-3">
          <span><bean:message key="inspecciones.subsistema"/>:</span>
          <html:select styleClass="input" property="subsistema" style="width:100%">
            <html:options collection="subsistema.SUBID" property="subId" labelProperty="subName"/>
          </html:select>
        </div>
        <div class="form-group col-sm-3">
          <span><bean:message key="inspecciones.sector"/>:</span>
          <html:select styleClass="input" property="sector" style="width:100%">
            <html:options collection="sectores.SECID" property="secId" labelProperty="secName"/>
          </html:select>
        </div>
        <div class="form-group col-sm-6">
          <span style="float: left; width: 100%"><bean:message key="inspecciones.fecha"/>:</span>
          <div class="input-group date datetimepicker1" style="width: 50%; float: left;">
            <span class="input-group-addon" style="font-size: 11px;"><bean:message key="inspecciones.inicial"/></span>
            <html:text  style="height: 25px; width:100%;text-align: left;" styleClass="dateSize" property="fechaInicial" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
          </div>
          <div class="input-group date datetimepicker2" style="float: right; width: 50%;">
            <span class="input-group-addon" style="font-size: 11px;"><bean:message key="inspecciones.final"/></span>
            <html:text style="height: 25px; width:100%;text-align: left;" styleClass="dateSize" property="fechaFinal" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
          </div>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="inspecciones.origen"/>:</span>
          <html:select styleClass="input" property="originDep" style="width:100%">
            <html:options collection="departamentos.DEPID" property="deptoId" labelProperty="deptoName"/>
          </html:select>
        </div>
        <div class="col-sm-12">
          <div align="right">
            <button data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton" onclick="return fBtnValBuscarInsp(event,this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
              <span class="glyphicon glyphicon-cog"></span>
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
  <div class="col-sm-12">
    <div class="box box-defualt">
      <div class="box-header">
        
      </div>
      <div class="box-body">
        <%  String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
        if(keyPage != null){
          Pager pager = (Pager)session.getAttribute(keyPage);
          if(pager != null && pager.getNumPages() > 0){
            request.setAttribute("tabla",pager.getPage());
          }
        }%>
      <div class="table-responsive">  
          <div class="form-group col-sm-8">
            <button  data-toggle="tooltip" title="Alta de Inspección"  class="boton" onclick="fBtnAlta(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
              <span class="glyphicon glyphicon-plus"></span></button>
            <button  data-toggle="tooltip" title="Cancelar Orden" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fCancelar(this.form);">
              <span class="glyphicon glyphicon-remove"></span></button>
            <button  data-toggle="tooltip" title="Imprimir" class="boton" onclick="imprimir(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
              <span class="glyphicon glyphicon-print"></span></button>
          </div>
          <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellpadding="0" width="100%" id="gridTable">
            <thead>
              <tr class="headerGrid">
                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="inspecciones.noti"/></th>
                <th><bean:message key="inspecciones.cuenta"/></th>
                <th><bean:message key="inspecciones.fechacreacion"/></th>
                <th><bean:message key="inspecciones.fechaultimamod"/></th>
                <th><bean:message key="inspecciones.folioSolicitud"/></th>
                <th><bean:message key="inspecciones.titular"/></th>
                <th><bean:message key="inspecciones.direccion"/></th>
                <th><bean:message key="inspecciones.meter"/></th>
                <th><bean:message key="inspecciones.inspector"/></th>
                <th><bean:message key="inspecciones.resultado"/></th>
                <th><bean:message key="inspecciones.estatus"/></th>
                <th><bean:message key="inspecciones.motivo"/></th>
                <th><bean:message key="inspecciones.obspred"/></th>
              </tr>
            </thead>
            <%  boolean toogle = false;%><%int i=0;%>
            <tbody>
              <logic:present name="tabla" scope="request">
                <logic:iterate name="tabla" id="inspecciones" type="com.tecmty.db.bean.InspectionsVO">
                  <%i++;%><% toogle = !toogle;%>
                  <tr class="tableResults<%=toogle?0:1%>">
                    <td><html:multibox  property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkCancelada(this.nextSibling.nextSibling,this.checked,this.form);">
                      <bean:write name="inspecciones" property="pk"/> </html:multibox><input type="hidden" id= "fol<%=i%>" name="fol<%=i%>" value="<bean:write name="inspecciones" property="folId"/>">
                      <input type="hidden" id= "fol<%=i%>" name="fol<%=i%>" value="<bean:write name="inspecciones" property="folId"/>"><input type="hidden" name="hd<%=String.valueOf(inspecciones.getInsId())%>" value="<%=inspecciones.getStatus()%>"></td>
                    <td><a href="inspections.do?axn=self.view&insId4e=<%=inspecciones.getPk()%>"><bean:write name="inspecciones" property="insId"/></a></td>
                    <td><logic:notEqual value="0" name="inspecciones" property="accId"><bean:write name="inspecciones" property="accId"/></logic:notEqual></td>
                    <td><bean:write name="inspecciones" property="createdDateTimeString"/></td>
                    <td><bean:write name="inspecciones" property="createdLastUpDateDateTimeString"/></td>
                    <td><logic:notEqual value="0" name="inspecciones" property="folId"><bean:write name="inspecciones" property="folId"/></logic:notEqual></td>
                    <td style=" white-space: unset;"><bean:write name="inspecciones" property="clnName"/><bean:write name="inspecciones" property="clnLname"/><bean:write name="inspecciones"property="clnLname2"/></td>
                    <td style=" white-space: unset;"><logic:notEmpty name="inspecciones" property="sttEquiv"><bean:write name="inspecciones" property="sttEquiv"/><bean:write name="inspecciones" property="lotStreet"/><bean:write name="inspecciones" property="lotStreetNum"/><bean:write name="inspecciones" property="lotIntNum"/>, Col. <bean:write name="inspecciones" property="rznName"/>, CP <bean:write name="inspecciones" property="lotZipCode"/> </logic:notEmpty> </td>
                    <td><logic:notEqual value="0" name="inspecciones" property="accMeter"><bean:write name="inspecciones" property="accMeter"/></logic:notEqual></td>
                    <td style=" white-space: unset;"><logic:notEqual value="0" name="inspecciones" property="inspectorName"><bean:write name="inspecciones"property="inspectorName"/></logic:notEqual></td>
                    <td><bean:write name="inspecciones" property="resDescription"/></td>
                    <td><bean:write name="inspecciones" property="status"/></td>
                    <td><bean:write name="inspecciones" property="anmDescription"/></td>
                    <td><bean:write name="inspecciones" property="obsDescription"/></td>
                  </tr>
                </logic:iterate>
              </logic:present>
            </tbody>            
          </table>
          </div>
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
        ALERTAGENERAL('***ALERTA***<br> La Cuenta <bean:write name="validaStatus"/> tiene alguna OTI sin terminar<br> Favor de ingresarle un resultado para crear una nueva');
        </script>
        </logic:present>

        <logic:present name="validaStatusFolio">
        <script type="text/javascript">
        ALERTAGENERAL('***ALERTA***<br> El Folio <bean:write name="validaStatusFolio"/> tiene alguna OTI sin terminar<br> Favor de ingresarle un resultado para crear una nueva');
        </script>
        </logic:present>
        <!--aqui terminan los resultados-->
          </html:form>

