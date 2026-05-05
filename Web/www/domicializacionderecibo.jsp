<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<%-- <html> --%>

<!-- <body class="popup" onload="fOnLoadPopUp()"> -->
<!--aqui empieza el contenido de la pagina-->
<html:form method="post" action="/domicializacionrecibo.do">
<html:hidden property="axn"/>
<html:hidden property="accId"/>
<html:hidden property="checkForma"/>
<div align="center" class="error"><html:errors property="errorBD"/></div>
<!--aqui empiezan los campos-->
<logic:notPresent name="cuenta" scope="request">
           <jsp:useBean id="cuenta" class="com.tecmty.db.bean.BankDomiciliationVO" scope="request"/>
</logic:notPresent>
<div class="col-sm-12 col-centered ">
  <logic:present name="editarRegistro" scope="request" >
            <h2 class="text-center"><strong><bean:message key="domiciliacion.tituloEditarDomi"/></strong></h2>
    </logic:present>
    <logic:present name="agregarRegistro" scope="request">
             <h2 class="text-center"><strong><bean:message key="domiciliacion.tituloDomiciliar"/></strong></h2>
    </logic:present>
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
    <div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.cuenta"/></span>
          <div style="width:100%"><bean:write name="cuenta" property="accId"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.noReferencia"/></span>
          <div style="width:100%"><bean:write name="domicializacionReciboForm" property="bdReferenceNum"/></div>
        </div>
        <div class="form-group col-sm-2">
          <span><bean:message key="domiciliacion.subsistema"/></span>
          <div style="width:100%"><bean:write name="cuenta" property="subId"/></div>
        </div>
        <div class="form-group col-sm-2">
          <span><bean:message key="domiciliacion.sector"/></span>
          <div style="width:100%"><bean:write name="cuenta" property="secId"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.statusDomi"/></span>
          <html:text styleClass="input"  property="bdStatus" value = "ACTIVO"   readonly = "true" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.cliente"/></span>
          <div style="width:100%"><bean:write name="cuenta"  property="nombre" /></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.domicilioCliente"/></span>
          <div style="width:100%"><bean:write name="cuenta" property="direccion" /></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.serviceBanckDebit"/></span>
          <html:select property="bankIdService4e" onchange="fDoGet('getSelect.do?axn=getReceptor&trg=bankId4e&bankIdService4e='+this.value); band=true;"  styleClass="input" style="width:99%" >
            <html:options collection="domicializacionrecibo.serviceBank" property="key" labelProperty="value"/>
          </html:select>
                    
        </div>
        <div class="form-group col-sm-4">
          <span> <bean:message key="domiciliacion.titularCtaBancaria"/></span>
          <html:text styleClass="input" property="bdBankAccOwner4e" style="width:100%" maxlength="80"/>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.bancoReceptor"/></span>
          <html:select property="bankId4e" styleClass="input" style="width:100%" onchange="fDoGet('getSelect.do?axn=getBankAccType&trg=batId4e&bankId='+this.value);band=true;">
                            <html:options collection="domicializacionrecibo.tipoBatId" property="bankId" labelProperty="bankDescription"/>
                    </html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.limite"/></span>
          <html:text styleClass="input" style="width:100%" property="bdConsumptionLimit4e" maxlength="15" />
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.tipoCtaBancaria"/></span>
          <html:select property="batId4e" styleClass="input"  style="width:100%">
                      <html:options collection="domicializacionrecibo.tipoCuentaBancaria" property="batId" labelProperty="batDescription"/>
                    </html:select>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.noCtaBancaria"/></span>
          <html:text styleClass="input" property="bdBankAccount4e" style="width:100%" maxlength="18"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.observaciones"/></span>
          <html:text styleClass="input" property="bdNotes4e" style="width:100%"/>
        </div>
        
        <div class="form-group col-sm-12">
          <!--aqui empiezan los botones de edicion-->
          <logic:present name="editarRegistro" scope="request" >
                        <button class="boton" name="btnGuardar" onmouseover="fActivo(this.firstChild)"  onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidacampospagedos(event,this.form)){fButtonsDes(this.form); this.form.checkForma.value='edit'; fBtnSubmit(this.form,'validarLong'); return false;}" data-toggle="tooltip"  title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                   </logic:present>
                    <logic:present name="agregarRegistro" scope="request">
                        <button class="boton" name="btnGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidacampospagedos(event,this.form)){fButtonsDes(this.form); this.form.checkForma.value='insert'; fBtnSubmit(this.form,'validarLong'); return false;}" data-toggle="tooltip"  title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                    </logic:present>
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelar(this.form);" data-toggle="tooltip"  title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
          <!--aqui terminan los botones de edicion-->
        </div>
      </div>
      <!--aqui terminan los campos-->
    </div>
  </div>
</div>

         

<div align="center" class="error"><html:errors property="errorBD"/></div>

</html:form>

<logic:present name="ctaLong" scope="request">
    <script type="text/javascript">ALERTAGENERAL('<bean:write name="ctaLong"/>');</script>
</logic:present>
<logic:present name="cuentaDomi" scope="request">
    <script type="text/javascript">ALERTAGENERAL('<bean:write name="cuentaDomi"/>');</script>
</logic:present>