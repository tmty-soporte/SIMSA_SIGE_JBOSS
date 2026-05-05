<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<div>
<html:form method="post" action="/cancelarDescuentos.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoDescuento"/>
<html:hidden property="hdiscId"/>
<html:hidden property="radioDescuento"/>
<!--aqui empiezan los filtros-->
<div>
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="canDesc.titulo"/></strong></h2>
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
                <logic:present name="cancelarDescuentos.do:cancelarDescuentos.todo">
                <logic:present name="datosCliente" scope="request">
                
                    <div class="form-group col-sm-4" style="padding:0px">
                        <div class="form-group col-sm-3" style="margin-top: 15px;">
                            <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta"  >
                        </div>
                        <div class="form-group col-sm-9">
                            <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;" >
                                <div class="input-group" style="width:100%; " align="right">   
                                     <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                                        <html:text styleClass="input" style="width:90%;" property="tipoId" onkeypress="return submitUser(event, document.forms[0]);"   />
                                        <button style="width:10%"  data-toggle="tooltip" title="Encontrar"  class="boton" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);"
                                                onmouseout="fInactivo(this.firstChild);">
                                                <span class="glyphicon glyphicon-search"></span>
                                        </button>
                                    </logic:notEqual>
                                    <logic:equal value="true" name="DescuentosJuridico" scope="session">
                                        <html:text styleClass="input"  style="width:90%;" property="tipoId" readonly="true" onkeypress="return submitUser(event, document.forms[0]);"   />
                                        <button style="width:10%" data-toggle="tooltip" title="Encontrar" name="botonG" class="boton" disabled="disabled">
                                        <span class="glyphicon glyphicon-search"></span></button>
                                    </logic:equal>
                                </div>
                           </div>
                        </div>
                    </div>
                </logic:present> 
                    <logic:present name="datosClienteFolio" scope="request">
                
                    <div class="form-group col-sm-4" style="padding:0px">
                        <div class="form-group col-sm-3" style="margin-top: 15px;">
                            <input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Folio" data-off="Cuenta" checked >
                        </div>
                        <div class="form-group col-sm-9">
                            <div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;" >
                                <div class="input-group" style="width:100%; " align="right">   
                                     <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                                        <html:text styleClass="input" style="width:90%;" property="tipoId" onkeypress="return submitUser(event, document.forms[0]);"   />
                                        <button style="width:10%"  data-toggle="tooltip" title="Encontrar"  class="boton" onclick="fBtnEncuentra(document.forms[0]);" onmouseover="fActivo(this.firstChild);"
                                                onmouseout="fInactivo(this.firstChild);">
                                                <span class="glyphicon glyphicon-search"></span>
                                        </button>
                                    </logic:notEqual>
                                    <logic:equal value="true" name="DescuentosJuridico" scope="session">
                                        <html:text styleClass="input"  style="width:90%;" property="tipoId" readonly="true" onkeypress="return submitUser(event, document.forms[0]);"   />
                                        <button style="width:10%" data-toggle="tooltip" title="Encontrar" name="botonG" class="boton" disabled="disabled">
                                        <span class="glyphicon glyphicon-search"></span></button>
                                    </logic:equal>
                                </div>
                           </div>
                        </div>
                    </div>
                </logic:present> 
            </logic:present>
                <%-- <logic:present name="cancelarDescuentos.do:cancelarDescuentos.todo">
                <html:radio value="cuenta" property="radioDescuento" onclick="fsetTipoDescuento(this.form, this.value)"/><bean:message key="descuentos.cuenta"/>    <html:radio value="folio" property="radioDescuento" onclick="fsetTipoDescuento(this.form, this.value)"/><bean:message key="descuentos.folio"/>
            </logic:present> --%>
         <%--    <div class="form-group col-sm-4">
            <logic:present name="cancelarDescuentos.do:cancelarDescuentos.cuenta">
                    <bean:message key="descuentos.cuenta"/>
            </logic:present>
            <logic:present name="cancelarDescuentos.do:cancelarDescuentos.folio">
                    <bean:message key="descuentos.folio"/>
            </logic:present>
            </div> --%>
               
                <div class="form-group col-sm-4">
                    <span>
                        <logic:present name="datosCliente" scope="request">
                            <logic:notEqual value="0" name="datosCliente" property="accId" scope="request">
                                <bean:write name="datosCliente" property="accId" scope="request"/>
                            </logic:notEqual>
                        </logic:present>
                        <logic:present name="datosClienteFolio" scope="request">
                            <logic:notEqual value="0" name="datosClienteFolio" property="folId" scope="request">
                                <bean:write name="datosClienteFolio" property="folId" scope="request"/>
                            </logic:notEqual>
                        </logic:present>
                    </span>
                </div>
           <logic:equal value="cuenta" name="tipoId">
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.mesfac"/>:</span>
                    <div style="widht:100%"><bean:message key='<%=((com.tecmty.db.bean.AccountsVO)request.getAttribute("datosCliente")).getMesFacturado()%>'/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.localiz"/>:</span>
                    <div style="widht:100%"><bean:write name="datosCliente" property="locationNum"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.nombre"/>:</span>
                    <div style="widht:100%"><bean:write name="datosCliente" property="clienteName"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.tarifa"/>:</span>
                    <div style="widht:100%"><bean:write name="datosFactura" property="rteDescription"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/>:</span>
                    <div style="widht:100%"><bean:write name="datosCliente" property="clienteDireccion"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.mesade"/></span>
                    <div style="widht:100%">
                        <logic:notEqual value="0" name="datosFactura" property="dueMonths" scope="request">
                            <bean:write name="datosFactura" property="dueMonths"/>
                        </logic:notEqual>
                    </div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.diaTom"/>:</span>
                    <div style="widht:100%"><bean:write name="datosFactura" property="dmtDescription"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.consumo"/>:</span>
                    <div style="widht:100%">
                         <logic:notEqual value="0" name="datosFactura" property="totalEnergy" scope="request">
                            <bean:write name="datosFactura" property="totalEnergy"/>
                        </logic:notEqual>
                    </div>
                </div>
                <div class="form-group col-sm-12" align="right">
                     <logic:equal value="true" name="vistaVaciaDescuentosJuridico" scope="session">
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);" data-toggle="tooltip" title="Regresar">
                            <span class="glyphicon glyphicon-arrow-left"></span>
                        </button>
                     </logic:equal>
                </div>
            </logic:equal>
                
           <logic:equal value="folio" name="tipoId">
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.nombre"/>:</span>
                    <div style="widht:100%"><bean:write name="datosClienteFolio" property="clnName"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.dir"/>:</span>
                    <div style="widht:100%"><bean:write name="datosClienteFolio" property="clnDirFis"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.refFolio"/>:</span>
                    <div style="widht:100%"><bean:write name="datosClienteFolio" property="numReferencia"/></div>
                </div>
           </logic:equal>
                      <!--aqui empiezan los botones de navegacion-->
                      <%    String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
                        if(keyPage != null){
                            Pager pager = (Pager)session.getAttribute(keyPage);
                            if(pager != null && pager.getNumPages() > 0){
                                request.setAttribute("tabla",pager.getPage());
                            }
                        }
                        %>
                        
                    <!--aqui empieza el grid de resultados-->
                    <!--  <div class="container" style="margin: 25px auto;">-->
                    <!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
                            <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                                <thead>
                                    <tr>
                                        <th>&nbsp;</th>
                                        <th><bean:message key="aclara.fecha"/></th>
                                        <th><bean:message key="aclara.lugar"/></th>
                                        <th><bean:message key="aclara.usuariocreacion"/></th>
                                        <th><bean:message key="aclara.totaldescuento"/></th>
                                        <th><bean:message key="aclara.status"/></th>
                                        <th><bean:message key="aclara.porcentajedescuento"/></th>
                                    </tr>
                                </thead>
                                        <%  boolean toogle = false;
                                        %>
                                        <tbody>
                                                <logic:present name="tabla" scope="request">
                                                <logic:iterate name="tabla" id="accDiscounts" type="com.tecmty.db.bean.HisDiscountsVO">
                                                <%  toogle = !toogle;
                                                %>
                                                             <tr class="tableResults<%=toogle?0:1%>">
                                                                    <td><html:radio value='<%=String.valueOf(accDiscounts.getPk())%>' property="cbId" onclick="fllave(this, form);"/></td>
                                                                    <td><bean:write name="accDiscounts" property="createdDateTimeString"/></td>
                                                                    <td><bean:write name="accDiscounts" property="paymentLocDescription"/></td>
                                                                    <td><bean:write name="accDiscounts" property="usuarioName"/></td>
                                                                    <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="accDiscounts" property="hdiscAmount" /></fmt:formatNumber></td>
                                                                    <td><bean:write name="accDiscounts" property="hdiscStatus" /></td>
                                                                    <td><fmt:setLocale value="es_MX"/><fmt:formatNumber     pattern="##0.00" ><bean:write  name="accDiscounts" property="hdiscPercent"/></fmt:formatNumber>%</td>
                                                             </tr>
                                                </logic:iterate>
                                                </logic:present>
                                        </tbody>
                            </table>
    
     
   

        <div class="form-group col-sm-12" align="right">
            <logic:notPresent name="tabla" scope="request">
                <button class="boton" disabled="true">
                <span class="fa fa-times-circle"></span></button>
            </logic:notPresent>
            
            <logic:present name="tabla" scope="request">
                <button data-toggle="tooltip" title="Cancelar Descuento" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelarDescuento(this.form); return false;">
                <span class="fa fa-times-circle"></span></button>
            </logic:present>


            <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelar(this.form); return false;" data-toggle="tooltip" title="Cerrar">
                <span class="glyphicon glyphicon-remove"></span></button>
            </logic:notEqual>
            <logic:equal value="true" name="DescuentosJuridico" scope="session">
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);" data-toggle="tooltip" title="Regresar" >
                    <span class="glyphicon glyphicon-arrow-left"></span>
                </button>
            </logic:equal>
        </div>
            </div>
        </div>
    </div>

        
  

</div>
<!--aqui terminan los filtros-->
</html:form>
    <logic:present name="msjDisc" scope="request">
        <tr>
            <logic:equal value="noexiste" name="msjDisc">
                <td align="center" class="errorMessage"><bean:message key="canDesc.noExiste"/></td>
            </logic:equal>
            <logic:equal value="ok" name="msjDisc">
                <td align="center" class="errorMessage"><bean:message key="canDesc.exitoso"/></td>
            </logic:equal>
        </tr>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
    <logic:present name="cuentaInvalida" scope="request">
        <tr><td align="center" class="errorMessage"><%=request.getAttribute("cuentaInvalida")%></td></tr>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
    <logic:present name="cuentaJuridico" scope="request">
        <tr><td align="center" class="errorMessage"><%=request.getAttribute("cuentaJuridico")%></td></tr>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
</div>