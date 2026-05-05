<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/areaComercialReport.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<SCRIPT>
var cuenta
</SCRIPT>
<div class="col-sm-12 col-centered ">
  <h2 class="text-center"><strong><bean:message key="areacomer.title"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
    <div class="box box-default">
   <div class="box-header with-border" >
                <h3 class="box-title"></h3>
                <div class="box-tools pull-right">
                  <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                </div>
              </div>
    <div class="box-body"  >
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.colonia"/>:</span>
         <html:select styleClass="input" property="colonia" style="width:100%">
                <html:options collection="areacomer.COLONIA" property="key" labelProperty="value"/>
              </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.clasecuenta"/>:</span>
        <html:select style="width:100%"  styleClass="input" property="claseCuenta"><html:options collection="areacomer.CLASECUENTA" property="cacId" labelProperty="cacDescription" /></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.tipocuenta"/>:</span>
        <html:select onchange="fHabilitaTipoEmpleado(this.form)" style="width:100%"  styleClass="input" property="tipoCuenta"><html:options collection="areacomer.TIPOCUENTA" property="tacId" labelProperty="tacDescription" /></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.tipoempleado"/>:</span>
        <html:select style="width:100%"  disabled="true" styleClass="input" property="tipoEmpleado"><html:options collection="areacomer.TIPOEMPLEADO" property="key" labelProperty="value" /></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.anomalia"/>:</span>
        <html:select styleClass="input" property="anomalia" style="width:100%">
                        <html:options collection="areacomer.ANOMALIA" property="anmId" labelProperty="anmDescription"/>
                 </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span> <bean:message key="areacomer.subsistema"/>:</span>
        <html:select styleClass="input" property="subsistema"  style="width:100%">
                        <html:options collection="subsistema.AREACOMER" property="subId" labelProperty="subName"/>
                </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.tarifa"/>:</span>
        <html:select onchange=" fDoGet('getSelect.do?axn=getTARID&trg=giro&rteInd='+this.value);deshabilitagiro(this.form);" style="width:100%"  styleClass="input" property="tarifa"><html:options collection="areacomer.TARIFA" property="rteId" labelProperty="rteDescription" /></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span> <bean:message key="areacomer.giro"/>:</span>
        <html:select  style="width:100%"  styleClass="input" property="giro">
      <html:options collection="areacomer.GIROEDICION" property="rteInd" labelProperty="indDescription" /></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.medidor"/>:</span>
        <html:select style="width:100%"  styleClass="input" property="medidor"><html:options collection="areacomer.MEDIDOR" property="key" labelProperty="value"/></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.circuitohidraulico"/>:</span>
        <html:text style="width:100%" styleClass="input" property="cicuitoHidraulico"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.diametro"/>:</span>
        <html:select styleClass="input" property="diametro" style="width:100%">
                  <html:options collection="areacomer.DIAMETRO" property="dmtId"
                  labelProperty="dmtDescription"/></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.sector"/>:</span>
        <html:select styleClass="input" property="sector"  style="width:100%">
                <html:options collection="sectores.AREACOMER" property="secId" labelProperty="secName"/>
                </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.mesesadeudo"/>:</span>
        <div class="input-daterange input-group"  style="padding-top:0px">
          <span class="input-group-addon" style="font-size=11px;">De</span>
          <html:text  style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"  property="mesesAdeudoInicial"/>
            <span class="input-group-addon" style="font-size=11px;">a</span>
            <html:text style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"  property="mesesAdeudoFinal"/>
        </div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.consumo"/>:</span>
        <div class="input-daterange input-group"  style="padding-top:0px">
          <span class="input-group-addon" style="font-size=11px;">De</span>
          <html:text  style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"   property="consumoInicial"/>
            <span class="input-group-addon" style="font-size=11px;">a</span>
            <html:text style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"  property="consumoFinal"/>
        </div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.importe"/>:</span>
        <div class="input-daterange input-group"  style="padding-top:0px">
          <span class="input-group-addon" style="font-size=11px;">De</span>
          <html:text  style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"  property="importeInicial"/>
            <span class="input-group-addon" style="font-size=11px;">a</span>
            <html:text style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"  property="importeFinal"/>
        </div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.manzana"/>:</span>
        <div class="input-daterange input-group"  style="padding-top:0px">
          <span class="input-group-addon" style="font-size=11px;">De</span>
          <html:text  style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"   property="manzanaInicial"/>
            <span class="input-group-addon" style="font-size=11px;">a</span>
            <html:text style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control"  property="manzanaFinal"/>
        </div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.pdf" /></span><html:radio property="pdf" value="1" />
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="areacomer.excel" /></span><html:radio property="pdf" value="2" />
      </div>
      <!--aqui terminan los campos del cliente-->
      <div class="form-group col-sm-12" align="right">
        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(validaImprimir(this.form))fBtnSubmit(this.form,'self.find'); return false;" data-toggle="tooltip" title = "Imprimir"><span class="glyphicon glyphicon-print"></span></button>
      </div>
    </div>
  </div>
</div>
    
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
<!--aqui terminan los resultados-->
</html:form>