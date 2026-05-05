<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<script type="text/javascript">
  window.onload = function (){
    if(document.getElementById("expirationMonth4ee") != null)
      showMonths(document.getElementById("expirationMonth4ee"));
  }
</script>

    <html:form method="post" action="/catCreditCard">
    <html:hidden property="axn"/>
    <html:hidden property="j2p"/>
    <html:hidden property="pgs"/>
    <html:hidden property="ccId4e"/>
    <html:hidden property="accId"/>
    <html:hidden property="expirationMonth4ee" styleId="expirationMonth4ee"/>
    <!--aqui empiezan los filtros-->
    <script type="text/javascript">
      var band = false;
    </script>
<div class="col-sm-12 col-centered ">
  <h2 class="text-center"><strong><bean:message key="tarjeta.resultadoTarjetaCredito"/></strong></h2>
</div>
<div class="col-sm-12 col-centered">
  <div class="box box-default">
    <div class="box-header with-border" >
      <h3 class="box-title"></h3>
      <div class="box-tools pull-right">
        <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
      </div>
    </div>
    <div class="box-body" onkeypress="return submitUser(event, document.forms[0]);">
      <logic:notPresent name="tarjetasModificacion" scope="request">
        <jsp:useBean id="tarjetasModificacion" class="com.tecmty.db.bean.CatCreditCardVO" scope="request"/>
      </logic:notPresent>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.cuenta" />:</span>
        <div style="width:100%"><bean:write name="tarjetasModificacion" property="accId"/></div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.noFolio" />:</span>
        <div style="width:100%"><bean:write name="tarjetasModificacion" property="ccId"/></div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.titular"/>:</span>
        <html:text onblur="fcambiaMayuscula(ccBankAccOwner4e)" style="width:100%" styleClass="input"  property="ccBankAccOwner4e" maxlength="60" size="40%"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="domiciliacion.serviceBanckDebit"/></span>
        <html:select property="bankIdService4e"  onchange="fDoGet('getSelect.do?axn=getReceptorCredit&trg=bankId&bankIdService4e='+this.value); band=true;" styleClass="input" style="width:99%" >
          <html:options collection="tarjetaCredito.serviceBank" property="key" labelProperty="value"/>
        </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.bancoReceptor"/></span>
        <html:select styleId="sel" property="bankId" styleClass="input" style="width:99%">
          <html:options collection="tarjetaCredito.tipoBankId" property="bankId" labelProperty="bankDescription"/>
        </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.cuentaBanco"/>:</span>
        <html:text styleClass="input"  property="ccBankAccount4e" maxlength="16" style="width:100%"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.claveSeg" />:</span>
        <html:text styleClass="input"  property="ccClavSeg4e" maxlength="5" style="width:100%"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.referenciaBancaria"/>:</span>
        <html:text styleClass="input"  property="ccReferenceNum4e" maxlength="14" style="width:100%" />
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.status" />:</span>
        <html:select styleClass="input" property="ccStatus4e"  style="width:99%" >
          <html:options collection="tarjetaCredito.Status2" property="key" labelProperty="value" style="width:100%"/>
        </html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.vencimientoTarjeta"/>:</span>
        <div class="input-daterange input-group">
          <span class="input-group-addon" style="font-size: 11px;"><bean:message key="tarjeta.vencimientoMes"/>:</span>
          <html:select property="expirationMonth4e" styleId="expirationMonth4e" style="width:100%;text-align: left;"></html:select>
          <span class="input-group-addon" style="font-size: 11px;"><bean:message key="tarjeta.vencimientoAnio"/>:</span>
          <html:text size="1"  property="expirationYear4e" styleId="expirationYear4e" maxlength="4" style="width:100%;text-align: left;"/>
        </div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.observ"/>:</span>
        <html:textarea onblur="fcambiaMayuscula(ccObserv4e)" property="ccObserv4e" styleClass="input"  style="width:100%" rows="4" />
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.usuarioCreacion"/>:</span>
        <div style="width:100%"><bean:write name="tarjetasModificacion" property="usuarioCreacion"/></div>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.usuarioActualizacion"/>:</span>
        <div style="width:100%"><bean:write name="tarjetasModificacion" property="usuarioModificacion"/></div>
      </div>
      <div class="form-group col-sm-12" align="right">
        <%--</logic:notEqual>--%>
        <button name="botonGuardar" class="boton" onClick="valCampos(this.form,2,<bean:write name='tarjetasModificacion' property='accId'/>); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
        <%--</logic:notEqual>--%>
        <logic:present name="cancelar" scope="session">
          <button class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
        </logic:present>
      </div>
    </div>
  </div>
</div>
<logic:present name="tarjetas.tarjetaserror" scope="request">
  <tr>
    <td class="errorMessage" align="center"><bean:message key="tarjetas.error"/></td>
  </tr>
</logic:present>
</html:form>