<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<html:form method="post" action="/generacionContrato.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accept"/>
<!--aqui empiezan los filtros-->
<center>
<logic:present name="solicitudInvalida" scope="request">
    <tr>
        <td align="center" class="errorMessage">
            <div style="color:red"><%=request.getAttribute("solicitudInvalida")%>   
            </div>
        </td>
    </tr>
    <tr>
        <td>&nbsp;</td>
    </tr>
</logic:present>
<logic:present name="generacioncontratocuenta.error" scope="request">
    <div align="center" class="error"><html:errors property="generacioncontratocuenta.error"/></div>
</logic:present>
<logic:present name="generacioncontrato.cuentacreada">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="generacioncontrato.cuentacreada"/>');
        </script>
    </logic:present>
        <logic:present name="generacioncontrato.cuentaDuplicada">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="generacioncontrato.cuentaDuplicada"/>');
        </script>
    </logic:present>
    <logic:present name="generacontrato.cargofolio">
     <script type="text/javascript">
     ALERTAGENERAL('<bean:write name="generacontrato.cargofolio"/>');
     </script>
    </logic:present>

<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="gencont.title"/></strong></h2>
</div>
<div class="col-sm-12 col-centered">
    <div class="box box-default">
        <div class="box-header width-border">
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
                <button type="button" class="btn btn-box-tool"  data-toggle="tooltip" title="Minimizar">
                    <i class="fa fa-minus"></i>
                </button>
                <div>
                </div>
            </div>
        </div>
        <div class="box-body onkeypress="return submitUser(event, document.forms[0]);">
            <div class="form-group col-sm-4">
                <span><bean:message key="gencont.folio"/>:</span>
                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                    <div class="input-group" style="width:100%; ">        
                            <html:text styleClass="input" property="folId" onkeypress="return submitUser(event, document.forms[0])" style="width:90%; "/>                  
                            <button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; " onclick="fBtnEncuentraFolio(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                    <span class="glyphicon glyphicon-search"></span>
                            </button>
                    </div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="gencont.cliente"/>:</span>
                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                    <div class="input-group" style="width:100%; ">        
                        <html:text styleClass="input" property="clnId" onkeypress="return submitUser(event, document.forms[0])" style="width:90%; "/>
                        <button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; " onclick="fBtnEncuentraCliente(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" >
                            <span class="glyphicon glyphicon-search"></span>
                        </button>
                    </div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="gencont.solicitud"/>:</span>
                <html:text styleClass="input" property="reqId" onkeypress="if(obtenTecla(event)=='13'){return fvalidaCampos(document.forms[0]);} else return true;" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="gencont.status"/>:</span>
                <logic:present name="gencont.tipoStatus" scope="session">
                    <html:select property="reqStatus" styleClass="input" style="width:100%">
                        <html:options collection="gencont.tipoStatus" property="key" labelProperty="value"/>
                    </html:select>
                </logic:present>
            </div>
            <div class="form-group col-sm-12" align="right">
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCampos(this.form))fBtnSubmit(this.form,'findRequest');" data-toggle="tooltip" title="Buscar">
                    <span class="glyphicon glyphicon-cog"></span>
                </button>
            </div>   
        </div>
    </div>
</div>
<div class="col-sm-12 col-centered">
    <div class="box box-default">
        <div class="box-header width-border">
            
        </div>
        <div class="box-body">
                <%  String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
                    if(keyPage != null){
                        Pager pager = (Pager)session.getAttribute(keyPage);
                        if(pager != null && pager.getNumPages() > 0){
                            request.setAttribute("tabla",pager.getPage());
                        }
                    }
                %>
                <div class="form-group col-sm-12" align="left">
                      <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAltaContrato(this.form);return false;"  data-toggle="tooltip" title="Alta Contrato"><span class="glyphicon glyphicon-plus"></span></button>
						    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAcciones(this.form, 'genera.Contrato','false', 'generar','<%=com.tecmty.Constants.CONTRATO_PAGADO%>','<%=com.tecmty.Constants.STATUS_CONTRATO_ENTREGADO%>');return false;"  data-toggle="tooltip" title="Generar Contrato o Cuenta"><span class="glyphicon glyphicon-file"></span></button>
          <!--  <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAcciones(this.form,'deleteM', 'true', 'cancelar','<%=com.tecmty.Constants.CONTRATO_PAGADO%>','<%=com.tecmty.Constants.STATUS_CONTRATO_ENTREGADO%>')"><img src="img/botonquitar1.gif" border="0" alt="Cancelar Contratos"></button> CONTRATO CARGADO CUENTA --> 
          <!--  <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAcciones(this.form, 'inspeccion.Contrato','true', 'inspeccionar','<%=com.tecmty.Constants.CONTRATO_PAGADO%>','<%=com.tecmty.Constants.STATUS_CONTRATO_ENTREGADO%>')"><img src="img/botonterminar1.gif" border="0" alt="Inspeccionar Contratos"></button> CONTRATO CARGADO CUENTA -->
          <!--  <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAcciones(this.form, 'doForward.entregaFactura','false', 'imprimir la factura','<%=com.tecmty.Constants.CONTRATO_PAGADO%>','<%=com.tecmty.Constants.STATUS_CONTRATO_ENTREGADO%>')"><img src="img/botonimprimir1.gif" border="0" alt="Imprimir Factura"></button> CONTRATO CARGADO CUENTA -->
            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAcciones(this.form, 'doForward.entregaContrato','false', 'imprimir','<%=com.tecmty.Constants.CONTRATO_PAGADO%>','<%=com.tecmty.Constants.STATUS_CONTRATO_ENTREGADO%>');return false;" data-toggle="tooltip" title="Imprimir contratos"><span class="glyphicon glyphicon-print"></span></button>
            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnOtrosCargos(this.form);return false;"  data-toggle="tooltip" title="Otros cargos"><span class="glyphicon glyphicon-usd"></span></button>
            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAsignarLot(this.form);return false;"  data-toggle="tooltip" title="Asignar Lote"><span class="glyphicon glyphicon-arrow-right"></span></button>

                </div>
                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellpadding="0" width="100%" id="gridTable">
                    <thead>
                        <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                        <th><bean:message key="gencont.solicitud"/></th>
                        <%--<th><bean:message key="gencont.folio"/></th>--%>
                        <th><bean:message key="gencont.cuenta"/></th>
                        <th><bean:message key="gencont.cliente"/></th>
                        <th><bean:message key="gencont.status"/></th>
                    </thead>
                <%  boolean toogle = false;%>
                <tbody>
                    <logic:present name="tabla" scope="request">
                        <logic:iterate name="tabla" id="gencont" type="com.tecmty.db.bean.RequestVO">
                        <%  toogle = !toogle;%>
                            <tr class="tableResults<%=toogle?0:1%>">
                                <td align="center">
                                    <%--  <logic:equal value="CONTRATO PAGADO" property="reqStatus" name="gencont"> --%>
                                    <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);checkAnonimos(this.nextSibling.nextSibling,this.checked,this.form)">
                                        <bean:write name="gencont" property="pk"/>/
                                        <bean:write name="gencont" property="reqStatus"/>
                                    </html:multibox>
                                    <%--  </logic:equal> --%>
                                    <input type="hidden" name="hd<%=gencont.getReqId()%>" value="<%=gencont.getFolId()%>/<%=gencont.getAccId()%>/<%=gencont.getReqStatus()%>/<%=gencont.getMetId()%>"> 
                                </td>
                                <td><bean:write name="gencont" property="reqId"/></td>
                                <%--<td><bean:write name="gencont" property="folId"/></td>--%>
                                <td><bean:write name="gencont" property="accId"/></td>
                                <td><bean:write name="gencont" property="clienteName"/></td>
                                <td><bean:write name="gencont" property="reqStatus"/></td>
                            </tr>       
                        </logic:iterate>
                    </logic:present>
                </tbody>
            </table>
            </div>
    </div>
</div>
<!--aqui terminan los resultados-->
</html:form>
<center/>