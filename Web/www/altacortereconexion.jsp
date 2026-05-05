<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

         <html:form method="post" action="/altaCorteReconexion.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>

            <!--aqui empiezan los filtros-->
  <div class="col-sm-12 col-centered">
    <h2 class="text-center"><strong><bean:message key="corteReconexion.title"/></strong></h2>
  </div> 
  <div class="col-sm-12 col-centered" > <!-- onkeypress="return submitUser(event, document.forms[0])"> -->
    <div class="box box-default">
    <!--aqui empiezan los filtros-->
      <div class="box-header with-border" >
        <h3 class="box-title"></h3>
        <div class="box-tools pull-right">
          <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
          <i class="fa fa-minus"></i></button>
        </div>
      </div>
			<div class="box-body" onkeypress="return submitUser(event, document.forms[0])">
			    <div class="form-group col-sm-6">
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.cuenta"/></span>
			            <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
			                <div class="input-group" style="width:100%; ">
			                    <html:text maxlength="14" styleClass="input" property="cuenta" style="width:90%"/>
			                    <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" 
			                    onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
			                    <span class="glyphicon glyphicon-search"> </span></button>
			                </div>
			            </div>
			        </div>
			        
			        <div class="form-group col-sm-12">
			            <label><bean:message key="corteReconexion.colonia"/></label>
			            <html:select styleClass="input" property="colonia" style="width:100%">
			                <html:options collection="coloniasCombo" property="key" labelProperty="value"/>
			            </html:select>
			        </div>					
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.mesesAdeudo"/></span>
			            <div class="input-daterange input-group">
			                <span class="input-group-addon" style="font-size=11px;">De</span>
			                <html:text maxlength="14" styleClass="input" property="mesesAdeudo" style="width:100%;text-align: left;"/>
			                <span class="input-group-addon" style="font-size=11px;">a</span>
			                <html:text maxlength="14" styleClass="input" property="mesesAdeudoFinal" style="width:100%;text-align: left;" />
			            </div>
			        </div>
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.consumo"/></span>
			            <div class="input-daterange input-group">
			                <span class="input-group-addon" style="font-size=11px;">De</span>
			                <html:text maxlength="14" styleClass="input" property="consumo" style="width:100%;text-align: left;"/>
			                <span class="input-group-addon" style="font-size=11px;">a</span>
			                <html:text maxlength="14" styleClass="input" property="consumoFinal" style="width:100%;text-align: left;" />
			            </div>
			        </div>
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.importe"/></span>
			            <div class="input-daterange input-group">
			                <span class="input-group-addon" style="font-size=11px;">De</span>
			                <html:text maxlength="14" styleClass="input" property="importe" style="width:100%;text-align: left;"/>
			                <span class="input-group-addon" style="font-size=11px;">a</span>
			                <html:text maxlength="14" styleClass="input" property="importeFinal" style="width:100%;text-align: left;" />
			            </div>
			        </div>
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.diametroMedidor"/></span>
			            <html:select styleClass="input" property="diametroToma" style="width:100%">
			            <html:options collection="diametroMedidor" property="dmtId" labelProperty="dmtDescription"/></html:select>
			        </div>
			    </div>
			    <div class="form-group col-sm-6">
			        <div class="form-group col-sm-12">
			            <h4 class="text-center"><strong><bean:message key="corteReconexion.localizacion"/></strong></h4>
			        </div>
			        <div class="form-group col-sm-6">
			            <span><bean:message key="corteReconexion.subsistema"/></span>
			            <html:select styleClass="input" property="subsistema" style="width:100%">
			            <html:options collection="subsistemaCR" property="subId" labelProperty="subName"/></html:select>
			        </div>
			        <div class="form-group col-sm-6">
			            <span><bean:message key="corteReconexion.sector"/></span>
			            <html:select styleClass="input" property="sector"  style="width:100%">
			            <html:options collection="sectoresCR" property="secId" labelProperty="secName"/></html:select>
			        </div>
			        <div class="form-group col-sm-4">
			            <span><bean:message key="corteReconexion.manzana"/></span>
			            <html:text  styleClass="input" style="width:100%" property="manzana" maxlength="4"/>
			        </div>
			        <div class="form-group col-sm-4">
			            <span><bean:message key="corteReconexion.lote"/></span>
			            <html:text  styleClass="input" style="width:100%" property="lote" maxlength="3"/>
			        </div>
			        <div class="form-group col-sm-4">
			            <span><bean:message key="corteReconexion.fraccion"/></span>
			            <html:text  styleClass="input" style="width:100%" property="fraccion" maxlength="2"/>
			        </div>
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.tarifa"/></span>
			            <html:select styleClass="input" property="tarifa" style=" width:100%">
			            <html:options collection="tarifasCR" property="rteId" labelProperty="rteDescription"/></html:select>
			        </div>
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.giro"/></span>
			            <html:select styleClass="input" property="giro"  style="width:100%">
			            <html:options collection="girosCR" property="indId" labelProperty="indDescription"/></html:select>
			        </div>
			        <div class="form-group col-sm-6">
			            <span><bean:message key="corteReconexion.tipoUsuario"/></span>
			            <html:select styleClass="input" property="tipoUsuario"  style="width:100%">
			            <html:options collection="tipoUsuario" property="key" labelProperty="value"/></html:select>
			        </div>
			        <div class="form-group col-sm-6">
			            <span><bean:message key="corteReconexion.claseUsuario"/></span>
			            <html:select styleClass="input" property="claseUsuario"  style="width:100%">
			            <html:options collection="claseUsuario" property="key" labelProperty="value"/></html:select>
			        </div>
			        <div class="form-group col-sm-12">
			            <span><bean:message key="corteReconexion.anomalia"/></span>
			            <html:select styleClass="input" property="anomalia" style="width:100%">
			            <html:options collection="anomalias.CR" property="anmId" labelProperty="anmDescription"/></html:select>
			        </div>    
			    </div>
			
			    <div class="form-group col-sm-12" align="right">
			        <button  data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton" onclick="return fBtnValBuscar(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
			        <span class="glyphicon glyphicon-cog"></span></button>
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
        }%>
        <div class="table-responsive">
          <div class="form-group col-sm-4">
            <button  data-toggle="tooltip" title="Alta de Orden de Trabajo" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAltaOrdenTrabajo(this.form);return false;">
            <span class="glyphicon glyphicon-plus"></span></button>
            <logic:present name="tipoOrdenes" scope="session">
              <html:select styleClass="input" property="tipoOrden">
              <html:options collection="tipoOrdenes" property="key" labelProperty="value"/></html:select>
            </logic:present>
          </div>
          <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
            <thead>
              <tr class="headerGrid">
                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="corteReconexion.cuenta"/></th>
                <th><bean:message key="corteReconexion.localizacion"/></th>
                <th><bean:message key="corteReconexion.medidor"/></th>
                <th><bean:message key="corteReconexion.mesesAdeudo"/></th>
                <th><bean:message key="corteReconexion.importe"/></th>
                <th><bean:message key="corteReconexion.titular"/></th>
                <th><bean:message key="corteReconexion.direccion"/></th>
                <th><bean:message key="corteReconexion.tarifa"/></th>
              </tr>
            </thead>
            <%  boolean toogle = false;%>
            <tbody>
              <logic:present name="tabla" scope="request">
                <logic:iterate name="tabla" id="corteReconexion" type="com.tecmty.db.bean.WorkOrderVO">
                <%  toogle = !toogle;%>
                  <tr class="tableResults<%=toogle?0:1%>">
                    <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="corteReconexion" property="accId"/></html:multibox></td>
                    <td><bean:write name="corteReconexion" property="accId"/></td>
                    <td><bean:write name="corteReconexion" property="localizacion"/></td>
                    <td><bean:write name="corteReconexion" property="metId"/></td>
                    <td><bean:write name="corteReconexion" property="dueMonths"/></td>
                    <td ><bean:write name="corteReconexion" property="importe"/></td>
                    <td style=" white-space: unset;"><bean:write name="corteReconexion" property="titular"/></td>
                    <td style=" white-space: unset;"><bean:write name="corteReconexion" property="direccion"/></td>
                    <td nowrap><bean:write name="corteReconexion" property="rteDescription"/></td>
                  </tr>
                </logic:iterate>
              </logic:present>
            </tbody>
          </table>
          </div>
        </div>
      </div>
    </div>
  </div>
   <div align="center" class="error"><html:errors property="errorBD"/></div>
  <logic:present name="mensaje" scope="request">
    <div align="center" class="error"><span ><%=request.getAttribute("mensaje")%></span></div>
  </logic:present>
</html:form>