<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<!--aqui terminan los taglibs requeridos -->

            <html:form  method="post" action="/catCreditCard.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="ccId4e"/>
            <html:hidden property="accId"/>
            <html:hidden property="auxCuenta"/>

            <!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
  <h2 class="text-center"><strong>Captura Tarjeta de Crédito</strong></h2>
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
    <div class="box-body"  onkeypress="if(obtenTecla(event)=='13') return false; else return true;" >
      <logic:notPresent name="busquedaAccount" scope="request">
                 <jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.CatCreditCardVO" scope="request"/>
             </logic:notPresent>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.cuenta"/>:</span>
          <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
            <div class="input-group" style="width:100%; ">   
                        <html:text maxlength="14" styleClass="input" property="accId4e" onkeyup="fdeshabilitaAlta(this.form)" onkeypress="return onEnter(event, this.form,this.name);" style="width:90%"/>  
                        <button  data-toggle="tooltip" title="Encontrar" class="botonSmall" style="width:10%; " onclick="fBtnEncuentraCuenta(document.forms[0]);"  onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                              <span class="glyphicon glyphicon-search"></span>
                          </button>   
               </div>
            </div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjetas.cliente"/>:</span>
          <div style="width:100%"> <bean:write name="busquedaAccount" property="cliente"/></div>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.dirreccion"/>:</span>
          <div style="width:100%"><bean:write name="busquedaAccount" property="direccion"/></div>
        </div>
      </div>
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="domiciliacion.serviceBanckDebit"/></td></span>
          <html:select property="bankIdService4e"  onchange="fDoGet('getSelect.do?axn=getReceptorCredit&trg=bankId&bankIdService4e='+this.value); band=true;" styleClass="input" style="width:99%" >
          <html:options collection="tarjetaCredito.serviceBank" property="key" labelProperty="value"/></html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.telefono"/>:</span>
          <html:text  property="tel" maxlength="14" styleClass="input" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.titular"/>:</span>
          <html:text onblur="fcambiaMayuscula(ccBankAccOwner4e)" maxlength="100" styleClass="input" property="ccBankAccOwner4e" style="width:100%" />
        </div>
      
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.bancoReceptor"/></span>
          <html:select styleId="sel" property="bankId" styleClass="input" style="width:100%">
                       <html:options collection="tarjetaCredito.tipoBankId" property="bankId" labelProperty="bankDescription"/>
                   </html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.cuentaBanco"/>:</span>
          <html:text maxlength="16" styleClass="input" property="ccBankAccount4e" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.claveSeg"/>:</span>
          <html:text styleClass="input"  property="ccClavSeg4e" maxlength="5" style="width:100%"/>
        </div>

        <div class="form-group col-sm-4">
          <span> <bean:message key="tarjeta.referenciaBancaria"/>:</span>
          <html:text  property="ccReferenceNum4e" maxlength="14" styleClass="input" style="width:100%"/>
        </div>
        
      
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.limiteConsumo"/>:</span>
          <html:text  property="ccConsumptionLimit4e"  styleClass="input" style="width:100%" maxlength="9"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.orgienCambio"/>:</span>
          <html:select disabled="true" property="ccOrigin4e" styleClass="input" style="width:100%">
                              <html:options collection="bandera.FIND" property="key" labelProperty="value"/>
                   </html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.observ"/></span>
          <html:textarea onblur="fcambiaMayuscula(ccObserv4e)" property="ccObserv4e"  styleClass="input" style="width:100%" rows="4"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="tarjeta.vencimientoTarjeta"/><bean:message key="tarjeta.vencimientoMes"/>:</span>
          <html:select property="expirationMonth"  styleClass="input"  style="width:100%"  >
            <html:options collection="combo.mes2" property="key" style="width:100%"   labelProperty="value"/>
          </html:select>
        </div>
        <div class="form-group col-sm-4">
          <span>Vencimiento Año:</span>
          <html:text size="1"  property="expirationYear" styleId="expirationYear" maxlength="2" style="width:100%"/>
        </div>
      </div>
      <div class="form-group col-sm-12">
        
       <!--aqui va lo q borraste -->
         <div class="form-group col-sm-4 col-sm-offset-8" align="right">
          <logic:equal name="tarjetas.cuentaExistente" value="OK">
                       <button name="botonGuardar" class="boton" onclick="valCampos2(this.form,1);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                  </logic:equal>
                  <logic:notEqual name="tarjetas.cuentaExistente" value="OK">
                       <button name="botonGuardar" class="boton" disabled><span class="glyphicon glyphicon-floppy-disk"></span></button>
                  </logic:notEqual>
                  <logic:present name="cancelar" scope="session">
                    <button class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
                   </logic:present>
         </div>
      </div>
    </div>
  </div>
</div>
    <!--aqui terminan los filtros-->
    <logic:present name="duplicacionCliente">
    <script>
    ALERTAGENERAL('<bean:write name="duplicacionCliente"/>');
    </script>
</logic:present>
     <logic:present name="tarjetas.tarjetaerror" scope="request">
            <div align="center" class="error"><html:errors property="tarjetas.tarjetaerror"/></div>
                  
            </logic:present>
            <logic:present name="noExisteCuenta" scope="request">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="noExisteCuenta"/>');
        </script>
          </logic:present>
             <logic:present name="emergenciaExistente" scope="request">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="emergenciaExistente"/>');
        </script>
          </logic:present>
            </html:form>
