<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="emrId4e"/>
<html:hidden property="bandera"/>
<html:hidden property="axnPager"/>
<!--aqui empiezan los filtros-->


    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="aclara.cuenta"/></strong></h2>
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
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.cuenta"/></span>
                    <bean:write name="datosCliente" property="accId"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.mesfac"/></span>
                    <bean:write name="datosCliente" property="mesFacturado"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.nombre"/></span>
                    <bean:write name="datosCliente" property="clienteName"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.localiz"/></span>
                    <bean:write name="datosCliente" property="locationNum"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/></span>
                    <bean:write name="datosCliente" property="clienteDireccion"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="aclara.dir"/> <bean:message key="aclara.fiscal"/></span>
                    <bean:write name="datosCliente" property="clnDirFis"/>
                </div>
                <logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
                    <div class="form-group col-sm-4">
                        <span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
                        <bean:write name="datosCliente" property="accDA"/>
                    </div>
                </logic:equal>
                <logic:notEqual value="0" property="accIdDeliveryAddress" name="datosCliente">
                    <logic:equal value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
                        <div class="form-group col-sm-4">
                            <span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
                            <bean:write name="datosCliente" property="accDA"/>
                        </div>
                    </logic:equal>
                    <logic:notEqual value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
                        <div class="form-group col-sm-4">
                            <span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
                            <bean:write name="datosCliente" property="accDA"/>
                        </div>
                    </logic:notEqual>
                </logic:notEqual>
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
                <div class = "col-sm-12">
                    <h4 class="text-center"><strong><bean:message key="aclara.emerge"/></strong></h4>
                </div>
                
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                        <thead>
                            <tr class="headerGrid">
                                <th><bean:message key="aclara.emerId"/></th>
                                <th><bean:message key="aclara.caller"/></th>
                                <th><bean:message key="aclara.dir"/></th>            
                                <th><bean:message key="aclara.fecha"/></th>
                                <th><bean:message key="aclara.hora"/></th>
                                <th><bean:message key="aclara.tel"/></th>
                                <th><bean:message key="aclara.tipoTel"/></th>
                                <th><bean:message key="aclara.tipoFuga"/></th>
                                <th><bean:message key="aclara.origenFuga"/></th>
                                <th><bean:message key="aclara.notificacion"/></th>
                                <th><bean:message key="aclara.tecnico"/></th>
                                <th><bean:message key="aclara.veracidad"/></th>
                                <th><bean:message key="aclara.status"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogle = false;%>
                        <tbody>
                            <logic:present name="tabla" scope="request">
                                <logic:iterate name="tabla" id="accEmergency" type="com.tecmty.db.bean.EmergenciesVO">
                                <%  toogle = !toogle; %>
                                    <logic:notEqual value="LLAMADA PENDIENTE" property="emrStatus" name="accEmergency">
                                        <tr  class="tableResults<%=toogle?0:1%>">
                                            <td><a href="emergencias.do?axn=self.editAclarations&emrId4e=<%=String.valueOf(accEmergency.getEmrId())%>" property="linkAclaracion"><bean:write name="accEmergency" property="emrId"/></a></td>
                                            <td><bean:write name="accEmergency" property="emrCaller"/></td>
                                            <td><bean:write name="accEmergency" property="emrAdress"/></td>
                                            <td><bean:write name="accEmergency" property="emrDateString"/></td>
                                            <td><bean:write name="accEmergency" property="emrHour"/></td>
                                            <td><bean:write name="accEmergency" property="emrPhone"/></td>
                                            <td><bean:write name="accEmergency" property="tel"/></td>
                                            <td><bean:write name="accEmergency" property="clase"/></td>
                                            <td><bean:write name="accEmergency" property="origen"/></td>
                                            <td><bean:write name="accEmergency" property="notificacion"/></td>
                                            <td><bean:write name="accEmergency" property="tecnico"/></td>
                                            <td><bean:write name="accEmergency" property="emrTruth"/></td>
                                            <td><bean:write name="accEmergency" property="emrStatus"/></td>
                                        </tr>
                                    </logic:notEqual>
                                    
                                    <logic:equal value="LLAMADA PENDIENTE" property="emrStatus" name="accEmergency">
                                        <tr  style="background-color:#ff000057">
                                            <td><a href="emergencias.do?axn=self.editAclarations&emrId4e=<%=String.valueOf(accEmergency.getEmrId())%>" property="linkAclaracion"><bean:write name="accEmergency" property="emrId"/></a></td>
                                            <td><bean:write name="accEmergency" property="emrCaller"/></td>
                                            <td><bean:write name="accEmergency" property="emrAdress"/></td>
                                            <td><bean:write name="accEmergency" property="emrDateString"/></td>
                                            <td><bean:write name="accEmergency" property="emrHour"/></td>
                                            <td><bean:write name="accEmergency" property="emrPhone"/></td>
                                            <td><bean:write name="accEmergency" property="tel"/></td>
                                            <td><bean:write name="accEmergency" property="clase"/></td>
                                            <td><bean:write name="accEmergency" property="origen"/></td>
                                            <td><bean:write name="accEmergency" property="notificacion"/></td>
                                            <td><bean:write name="accEmergency" property="tecnico"/></td>
                                            <td><bean:write name="accEmergency" property="emrTruth"/></td>
                                            <td><bean:write name="accEmergency" property="emrStatus"/></td>
                                        </tr>
                                    </logic:equal>
                                </logic:iterate>
                            </logic:present>
                        </tbody>
                    </table>
                    <div class="form-group col-sm-12" align="right">
                    <button  data-toggle="tooltip" title="<bean:message key="aclara.altaEmergencia"/>"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fGoToEmergencies(this.form,this.form.accId.value)">
                        <span class="fa fa-file-text"></span></button>
                    <button  data-toggle="tooltip" title="Regresar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
                        <span class="fa fa-arrow-left"></span></button>
                </div>
                </div>
            </div>
        </div>
    </div>
</html:form>