<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/aplazamientos.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="maxDias"/>
<html:hidden property="reqAutoriz"/>
<html:hidden property="fechaVenc"/>
<html:hidden property="fechaMax"/>
<html:hidden property="diasAplazo"/>
<html:hidden property="accIdAux"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="aplaza.titulo"/></strong></h2>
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
        <div class="box-body">
            <%--Llama a la impresión del Documento de Aplazamiento--%>
            <logic:present name="imprimeAplazo" scope="request">
                <tr><td><script type="text/javascript">fImprimeAplazo(document.forms[0]);</script></td></tr>
            </logic:present>
            
                <logic:present name="noRESIDENCIAL" scope="request">
                    <logic:notEqual name="valorMsje" value="****">
                        <div class="form-group col-sm-4">
                            <span><bean:write scope="request" name="noRESIDENCIAL"/></span>
                        </div>
                    </logic:notEqual>
                </logic:present>
            <div class="form-group col-sm-12">          
                <div class="form-group col-sm-4">
                    <span><bean:message key="descuentos.cuenta"/></span>
                    <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                         <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                              <div class="input-group" style="width:100%; ">   
                                    <html:text styleClass="input"  property="accId" onkeypress="return fOnEnter( event, this.form ); "  style="width:90%;"/>
                                    <button class="boton" onclick="fBtnEncuentraCuenta(this.form);" onmouseover="fActivo(this.firstChild);"
                                            onmouseout="fInactivo(this.firstChild);" style="width:10%;" data-toggle="tooltip" title="Encontrar"><span class="glyphicon glyphicon-search"></span>
                                    </button>
                               </div>
                          </div>
                    </logic:notEqual>
                    <logic:equal value="true" name="DescuentosJuridico" scope="session">
                        <html:text styleClass="input"  property="accId" readonly="true" onkeypress="return fOnEnter( event, this.form ); "  style="width:1000%;"/>
                        <button name="botonG" class="boton" disabled="disabled" data-toggle="tooltip" title="Encontrar"><span class="glyphicon glyphicon-search"></span></button>
                    </logic:equal>
                </div>
                <div class="form-group col-sm-4" style="margin-top:8px">
                    <logic:notEqual value="0" name="datosCliente" scope="request" property="accId">
                        <span style="font-size:26px"><bean:write name="datosCliente" property="accId" scope="request"/></span>
                    </logic:notEqual>
                </div>
            </div>
            <div class="form-group col-sm-12">
                <!-- nombre, direccion, tarifa-->
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.nombre"/>:</span>
                    <div style="width:100%"><bean:write name="datosCliente" property="clienteName"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/>:</span>
                    <div style="width:100%"><bean:write name="datosCliente" property="clienteDireccion"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.tarifa"/>:</span>
                    <div style="width:100%"><bean:write name="datosFactura" property="rteDescription"/></div>
                </div>
            </div>
            <div class="form-group col-sm-12">
                <!-- localizacion, periodo facturacion, meses ade-->
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.localiz"/>:</span>
                    <div style="width:100%"><bean:write name="datosCliente" property="locationNum"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.mesfac"/>:</span>
                    <div style="width:100%"><bean:message key='<%=((com.tecmty.db.bean.AccountsVO)request.getAttribute("datosCliente")).getMesFacturado()%>'/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.mesade"/>:</span>
                    <logic:notEqual value="0" name="datosFactura" property="dueMonths" scope="request">
                        <div style="width:100%"><bean:write name="datosFactura" property="dueMonths"/></div>
                    </logic:notEqual>
                </div>

            </div>
            <div class="form-group col-sm-12">
                <!-- diamtoma, consumo-->
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.diaTom"/>:</span>
                    <div style="width:100%"><bean:write name="datosFactura" property="dmtDescription"/></div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.consumo"/>:</span>
                    <logic:notEqual value="0" name="datosFactura" property="totalEnergy" scope="request">
                        <div style="width:100%"><bean:write name="datosFactura" property="totalEnergy"/></div>
                    </logic:notEqual>
                </div>
            </div>
            <div class="form-group col-sm-12" align="right">
                <logic:equal value="true" name="vistaVaciaDescuentosJuridico" scope="session">
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                </logic:equal>
            </div>
            <div class="col-sm-12 col-centered  ">
                    <!--aqui empieza el grid de resultados-->
                    <!--  <div class="container" style="margin: 25px auto;">-->
                    <!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
                            
                <logic:present scope="request" name="accAplaza">
                    <div class="col-sm-12 tablenoinfo"> 
                        <!--aqui empieza el grid de resultados-->
                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%" cellspacing="1"  id="gridTable1">
                        <thead>
                            <tr class="headerGrid" >
                                <th><bean:message key="aplaza.periodo"/></th>
                                <th><bean:message key="aplaza.fechaVenc"/></th>
                                <th><bean:message key="aplaza.cantidad"/></th>
                                <th><bean:message key="aplaza.fechaAplaza"/></th>
                                <th><bean:message key="aplaza.diasAplaza"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogle = false;
                        %>
                        <tbody>
                            <tr  class="tableResults1">
                                <td><bean:write name="accAplaza" property="hdefPeriod"/></td>
                                <td><bean:write name="accAplaza" property="hdefDueDateString"/></td>
                                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="accAplaza" property="hdefAmount" /></fmt:formatNumber></td> 
                                <td>
                                    <div class="input-group date" id="datepicker1" style="width:100%">
                                        <html:text style="height: 25px" styleClass="input-sm form-control" property="fechaAplazamiento" onchange="fCalculaDias(this.form);"/>
                                      <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                    </div>
                                </td>
                                <td id="tDiasAplazo"></td>
                            </tr>
                            </tbody>
                        </table>
                     </div>
                        <!--aqui termina el grid de resultados-->
                        
                        
                        <div class="col-sm-12" align="right">
                            <logic:present name="invalido" scope="request">
                                <button class="boton" disabled="true"><span class="fa fa-check-square-o"></span></button>
                            </logic:present>
                            <logic:notPresent name="invalido" scope="request">
                                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fAplazaPago(this.form); return false;" data-toggle="tooltip" title="Aplazar Pago"><span class="fa fa-check-square-o"></span></button>
                            </logic:notPresent>
                            
                            
                            <logic:notEqual value="true" name="DescuentosJuridico" scope="session">
                                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCancelar(this.form); return false;" data-toggle="tooltip" title="Cerrar"><span class="glyphicon glyphicon-remove"></span></button>
                            </logic:notEqual>
                            <logic:equal value="true" name="DescuentosJuridico" scope="session">
                                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                            </logic:equal>
                        </div>
                </logic:present>
                    <!--  </div>-->
                    <!--aqui termina el grid de resultados-->
            </div>
        </div>
    </div>
</div>

            
<!--aqui terminan los filtros-->
</html:form>
<div class="col-sm-12"  style="color:red;">
    <logic:present scope="request" name="invalido">
       <div align="center" class="error"><%=request.getAttribute("invalido")%></div>
    </logic:present>
    <logic:present scope="request" name="aplazoCorrecto">
       <div align="center" class="error"><bean:message key="aplaza.aplazaCorrecto"/><%=request.getAttribute("aplazoCorrecto")%></div>
    </logic:present>
    <logic:present name="cuentaInvalida" scope="request">
        <div align="center" class="error"><%=request.getAttribute("cuentaInvalida")%></div>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
    <logic:present name="cuentaJuridico" scope="request">
        <div align="center" class="error"><%=request.getAttribute("cuentaJuridico")%></div>
        <tr><td>&nbsp;</td></tr>
    </logic:present>
</div>
    