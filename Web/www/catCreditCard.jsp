<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/catCreditCard.do" >
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="tarjeta.title"/></strong></h2>
            </div> 
<div class="col-sm-12 col-centered ">
    <div class="box box-default">
    <div class="box-header with-border" >
      <h3 class="box-title"></h3>
      <div class="box-tools pull-right">
        <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" 
          title="Minimizar"><i class="fa fa-minus"></i>
        </button>
        <div>
        </div>
      </div>
    </div>
    <div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
      <div class="form-group col-sm-4">
        <span><bean:message key="tarjeta.cuenta"/></span>
        <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
          <div class="input-group" style="width:100%; ">
            <html:text maxlength="14" styleClass="input" property="accId" style="width:90%"/>
            <button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaFind(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%">
              <span class="glyphicon glyphicon-search"></span></button>
          </div>
        </div>
      </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="tarjeta.titular"/>:</span>
              <html:text maxlength="200" styleClass="input" onblur="fcambiaMayuscula(ccBankAccOwner)" property="ccBankAccOwner" style="width:100%" />
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="tarjeta.cuentaBanco"/>:</span>
              <html:text maxlength="16" styleClass="input" style="width:100%" property="ccBankAccount" />
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="tarjeta.referenciaBancaria"/>:</span>
              <html:text  property="ccReferenceNum" maxlength="14" styleClass="input"  style="width:100%" />
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="tarjeta.orgienCambio"/>:</span>
              <html:select property="ccOrigin"  styleClass="input"  style="width:100%"  >
                <html:options collection="bandera.FIND" property="key" style="width:100%"   labelProperty="value"/>
              </html:select>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="tarjeta.claveSeg"/>:</span>
              <html:text  property="ccClavSeg" styleClass="input" style="width:100%"  maxlength="19" />
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="tarjeta.status"/>:</span>
              <html:select property="ccStatus" styleClass="input" style="width:100%" >
                <html:options collection="tarjetaCredito.Status" style="width:100%" property="key" labelProperty="value"/>
              </html:select>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="domiciliacion.serviceBanckDebit"/></span>
              <html:select property="bankIdService4e"  styleClass="input" style="width:100%" >
                <html:options collection="tarjetaCredito.serviceBank" property="key" labelProperty="value"/></html:select>
            </div>
            <div class="form-group col-sm-4 col-sm-offset-8" align="right">
              <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnValBuscarTarjeta(this.form);" data-toggle="tooltip" title="Buscar">
                <span class="glyphicon glyphicon-cog"></span>
              </button>
            </div>
    </div>
  </div>
</div>
<div class="col-sm-12 col-centered ">
  <div class="box box-default">
    <div class="box-header with-border" >
      <div class="box-body">
      <!--aqui terminan los filtros-->
      <!--aqui empiezan los resultados-->
        <%  String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
          if(keyPage != null){
            Pager pager = (Pager)session.getAttribute(keyPage);
            if(pager != null && pager.getNumPages() > 0){
              request.setAttribute("tabla",pager.getPage());
            }
          }
                       %>
                    <div class="table-responsive">
                       <div class="form-group col-sm-6">
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAlta(this.form); return false;" data-toggle="tooltip" title="Agregar"><span class="glyphicon glyphicon-plus"></span></button>
              <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrarCredito(this.form);return false;" data-toggle="tooltip" title="Borrar"><span class="glyphicon glyphicon-trash"></span></button>
                  <button class="boton" onclick="fImprimir(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Imprimir"><span class="glyphicon glyphicon-print"></span></button>
                        </div>
                        
                        
          <!--aqui empieza el grid de resultados-->
          <!--  <div class="container" style="margin: 25px auto;">-->
          <!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
          <thead>
            <tr>
                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="tarjeta.cuenta"/></th>
                <th><bean:message key="tarjetas.cliente"/></th>
                <th><bean:message key="tarjeta.titular"/></th>
                <th><bean:message key="tarjeta.cuentaBanco"/></th>
                <th><bean:message key="tarjeta.referenciaBancaria"/></th>
                <th><bean:message key="tarjeta.claveSeg"/></th>
                <th><bean:message key="tarjeta.limiteConsumo"/></th>
                <th><bean:message key="tarjeta.altaCuenta"/></th>
                <th><bean:message key="tarjeta.bajaCuenta"/></th>
                <th><bean:message key="tarjeta.status"/></th>
                <th><bean:message key="tarjeta.notas"/></th>
                <th><bean:message key="tarjeta.observ"/></th>
                <th><bean:message key="tarjeta.vencimientoTarjeta"/></th>
            </tr>
          </thead>
              <%  boolean toogle = false;
              %>
              <tbody>
                  <logic:present name="tabla" scope="request">
                  <logic:iterate name="tabla" id="credito" type="com.tecmty.db.bean.CatCreditCardVO">
                    <%  toogle = !toogle;
                    %>
                    <tr class="tableResults<%=toogle?0:1%>">
                      <td align="center">
                        <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                          <bean:write name="credito" property="pk"/>
                        </html:multibox>
                      </td>
                      <td>
                        <a href="catCreditCard.do?axn=self.edit&accId=<bean:write name="credito" property="accId"/>">
                          <bean:write name="credito" property="accId"/>
                        </a>
                      </td>
                      <td><bean:write name="credito" property="name"/>
                      <td><bean:write name="credito" property="ccBankAccOwner"/></td>
                      <td><bean:write name="credito" property="ccBankAccount"/></td>
                      <td><bean:write name="credito" property="ccReferenceNum"/></td>
                      <td><bean:write name="credito" property="ccClavSeg"/></td>
                      <td><bean:write name="credito" property="ccConsumptionLimit"/></td>
                      <td><bean:write name="credito" property="ccAddedDateString"/></td>
                      <td><bean:write name="credito" property="ccRemovedDateString"/></td>
                      <td><bean:write name="credito" property="ccStatus"/></td>
                      <td><bean:write name="credito" property="ccNotes"/></td>
                      <td><bean:write name="credito" property="ccObserv"/></td>
                      <td><bean:write name="credito" property="expireMmyy"/></td>
                    </tr>
                  </logic:iterate>
                </logic:present>
              </tbody>
        </table>
        </div>
<!--aqui termina el grid de resultados-->
      </div>
    </div>
  </div>
</div>
<!--aqui terminan los resultados-->
 <logic:present name="credito.creditoerror" scope="request">
        <div align="center" class="error"><html:errors property="credito.creditoerror"/></div>
        </logic:present>
</html:form>

