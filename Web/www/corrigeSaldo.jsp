<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/fixDue.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoFix"/>
<html:hidden property="movId"/>
<html:hidden property="radioFix"/>
<!--aqui empiezan los filtros-->
    <div class="col-sm-12 col-centered">
        <h2 class="text-center"><strong>Dividir Movimientos</strong></h2>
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
                <%-- <div class="form-group col-sm-4">
                    <html:radio value="cuenta" property="radioFix" onclick="fsetTipoFix(this.form, this.value)"/><bean:message key="descuentos.cuenta"/>
                    <html:radio value="folio" property="radioFix" onclick="fsetTipoFix(this.form, this.value)"/><bean:message key="descuentos.folio"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="lotes.cliente"/></span>    
                    <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                        <div class="input-group" style="width:100%; ">        
                            <html:text styleClass="input"  property="tipoId" onkeypress="return  fOnEnter( event,this.form);"  style="width:90%;"/>               
                            <button data-toggle="tooltip" title="Encontrar" style="width:10%;" class="boton" onclick="fBtnEncuentra(document.forms[0]);" 
                                onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                    <span class="glyphicon glyphicon-search"></span></button>
                        </div>
                    </div>
                </div> --%>
                    <logic:present name="datosCliente" scope="request">
                <div class="form-group col-sm-4" >
                    <div class="form-group col-sm-3" style="margin-top: 15px;" >
                        <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta"  >
                    </div>
                    <div class="form-group col-sm-9">
                        <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;" >
                            <div class="input-group" style="width:100%; " align="right">   
                                <html:text styleClass="input"  property="tipoId" onkeypress="return  fOnEnter( event,this.form);"  style="width:90%;"/>               
                                <button data-toggle="tooltip" title="Encontrar" style="width:10%;" class="boton" onclick="fBtnEncuentra(document.forms[0]);" 
                                    onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                        <span class="glyphicon glyphicon-search"></span></button>
                            </div>
                       </div>
                    </div>
                </div>
            </logic:present> 
                <logic:present name="datosClienteFolio" scope="request">
                    <div class="form-group col-sm-4" >
                        <div class="form-group col-sm-3" style="margin-top: 15px;" >
                        
                            <input id="toggle-event"  type="checkbox" data-toggle="toggle"  data-on="Folio" data-off="Cuenta"  checked> 
                        </div>
                        <div class="form-group col-sm-9">
                            <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;" >
                            
                                 <div class="input-group" style="width:100%" align="right">
                                     <html:text styleClass="input"  property="tipoId" onkeypress="return  fOnEnter( event,this.form);"  style="width:90%;"/>               
                                    <button data-toggle="tooltip" title="Encontrar" style="width:10%;" class="boton" onclick="fBtnEncuentra(document.forms[0]);" 
                                        onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                    <span class="glyphicon glyphicon-search"></span></button>
                                 </div>
                            </div>
                        </div>
                    </div>
                  </logic:present> 
                <div class="form-group col-sm-8">
                    <div class="form-group col-sm-4" style="margin-top:20px">
                        <logic:present name="datosCliente" scope="request">
                            <logic:notEqual value="0" name="datosCliente" property="accId" scope="request">
                               <span><bean:write name="datosCliente" property="accId" scope="request"/></span> 
                            </logic:notEqual>
                        </logic:present>
                        <logic:present name="datosClienteFolio" scope="request">
                            <logic:notEqual value="0" name="datosClienteFolio" property="folId" scope="request">
                                <span> <bean:write name="datosClienteFolio" property="folId" scope="request"/></span> 
                            </logic:notEqual>
                        </logic:present>
                    </div>
                </div>
                <logic:equal value="cuenta" name="tipoId">
                <div class="form-group col-sm-12">
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.mesfac"/></span>
                        <bean:message key='<%=((com.tecmty.db.bean.AccountsVO)request.getAttribute("datosCliente")).getMesFacturado()%>'/>
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.localiz"/></span>
                        <bean:write name="datosCliente" property="locationNum"/>
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.nombre"/></span>
                        <bean:write name="datosCliente" property="clienteName"/>
                    </div>
                </div>
                <div class="form-group col-sm-12">
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.tarifa"/></span>
                        <bean:write name="datosFactura" property="rteDescription"/>
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.dir"/><bean:message key="aclara.predio"/>:</span>
                        <bean:write name="datosCliente" property="clienteDireccion"/>
                        
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.mesade"/></span>
                        <logic:notEqual value="0" name="datosFactura" property="dueMonths" scope="request">
                             <div style="width:100%"><bean:write name="datosFactura" property="dueMonths"/></div>
                        </logic:notEqual>
                    </div>
                </div>
                <div class="form-group col-sm-12">
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.diaTom"/></span> 
                         <div style="width:100%"><bean:write name="datosFactura" property="dmtDescription"/></div>
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.consumo"/></span>
                    <logic:notEqual value="0" name="datosFactura" property="totalEnergy" scope="request">
                         <div style="width:100%"><bean:write name="datosFactura" property="totalEnergy"/></div>
                    </logic:notEqual>
                    </div>
                </div>
        </logic:equal>
        <logic:equal value="folio" name="tipoId">
        <div class="form-group col-sm-12">
            <div class="form-group col-sm-4">
                 <span><bean:message key="aclara.nombre"/></span>
                 <div style="width:100%"><bean:write name="datosClienteFolio" property="clnName"/></div>
            </div>
            <div class="form-group col-sm-4">
                 <span><bean:message key="aclara.dir"/></span>
                 <div style="width:100%"><bean:write name="datosClienteFolio" property="clnDirFis"/></div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="aclara.refFolio"/></span>
                <div style="width:100%"><bean:write name="datosClienteFolio" property="numReferencia"/></div>
            </div>
        </div>
        </logic:equal>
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
                <div class="form-group col-sm-4">
                <logic:notPresent name="tabla" scope="request">
                    <button class="boton" disabled="true"><span class="glyphicon glyphicon-open-file"></span></button>
                </logic:notPresent>
                <logic:present name="tabla" scope="request">
                    <button data-toggle="tooltip" title="Partir Movimiento" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCorregirSaldo(this.form); return false;">
                    <span class="glyphicon glyphicon-open-file"></span></button>
                </logic:present>
                    <button data-toggle="tooltip" title="Limpiar Datos" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelar(this.form); return false;">
                    <i class="fa fa-eraser"></i></button>
                    <!-- fa fa-eraser -->
                </div>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                        <thead>
        <tr class="headerGrid" align="center">
            <th>&nbsp;</th>
            <th>Movimiento</th>
            <td><bean:message key="aclara.periodo"/></td>
            <td><bean:message key="aclara.concepto"/></td>
            <td><bean:message key="aclara.subtotal"/></td>
            <td><bean:message key="aclara.iva"/></td>
            <td><bean:message key="aclara.total"/></td>
        </tr>
        </thead>
        <%  boolean toogle = false;%>
        <tbody>
        <logic:present name="tabla" scope="request"><logic:iterate name="tabla" id="fixMovs" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
        <%  toogle = !toogle;
        %>
            <tr class="tableResults<%=toogle?0:1%>">
                <td><html:radio value='<%=String.valueOf(fixMovs.getMovId())%>' property="cbId" onclick="fllave(this, form);"/></td>
                <td><bean:write name="fixMovs" property="movId"/></td>
                <td><bean:write name="fixMovs" property="movApplyPeriod"/></td>
                <td><bean:write name="fixMovs" property="conDescription"/></td>
                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="fixMovs" property="subtotal"/></fmt:formatNumber></td>
                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="fixMovs" property="taxes"/></fmt:formatNumber></td>
                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="fixMovs" property="total"/></fmt:formatNumber></td>
            </tr>

        </logic:iterate></logic:present>
        </tbody>
       </table>
      </div>
     </div>
    </div>
   </div>     
        <div align="center" class="error"><logic:notPresent name="tabla" scope="request">SIN MOVIMIENTOS PAGADOS PARCIALMENTE</logic:notPresent></div>
</html:form>
    <logic:present name="msjFix" scope="request">
        <tr>
            <logic:equal value="ERROR" name="msjFix">
                <div align="center" class="error">Imposible Dividir el Movimiento. Ha ocurrido un error</div>
            </logic:equal>
            <logic:equal value="OK" name="msjFix">
                <div align="center" class="error">Movimiento Dividido Exitosamente</div>
            </logic:equal>
        </tr>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
