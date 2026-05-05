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
<html:hidden property="cmplsId"/>
<html:hidden property="bandera"/>
<html:hidden property="axnPager"/>
<!--aqui empiezan los filtros-->
    <!DOCTYPE html>
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="aclara.datosUsu"/></strong></h2>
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
                        <h4 class="text-center"><strong><bean:message key="aclara.quejas"/></strong></h4>
                    </div>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                        <thead>
                            <tr class="headerGrid">
                                <th><bean:message key="aclara.cmpls"/></th>
                                <th><bean:message key="aclara.cmplsFechaCreacion"/></th>
                                <th><bean:message key="aclara.cmplsTitular"/></th>
                                <th><bean:message key="aclara.cmplsDireccion"/></th>
                                <th><bean:message key="aclara.cmplsTipoLlamada"/></th>
                                <th><bean:message key="aclara.cmplsSolicito"/></th>
                                <th><bean:message key="aclara.cmplsDireccion"/></th>
                                <th><bean:message key="aclara.cmplsDepartamento"/></th>
                                <th><bean:message key="aclara.cmplsEstatus"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogle = false;%>
                        <tbody>
                            <logic:present name="tabla" scope="request">
                                <logic:iterate name="tabla" id="quejas" type="com.tecmty.db.bean.ComplaintsVO">
                                <%  toogle = !toogle;%>
                                    <logic:equal value="1" property="cmplsLevel" name="quejas">
                                        <logic:equal name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
                                            <tr style="background-color: #00ff1c57;"> <!-- VERDE -->
                                                <td><a href="quejas.do?axn=self.editAclarations&cmplsId4e=<%=quejas.getCmplsId()%>" property="linkAclaracion"><bean:write name="quejas" property="cmplsId"/></a></td>
                                                <td><bean:write name="quejas" property="createdDateTimeString"/></td>
                                                <td><bean:write name="quejas" property="cliente"/></td>
                                                <td><bean:write name="quejas" property="domicilio"/></td>
                                                <td><bean:write name="quejas" property="ctDescription"/></td>
                                                <td><bean:write name="quejas" property="cmplsCaller"/></td>
                                                <td><bean:write name="quejas" property="cmplsAddress"/></td>
                                                <td><bean:write name="quejas" property="deptName"/></td>
                                                <td><bean:write name="quejas" property="cmplsStatus"/></td>
                                            </tr>
                                        </logic:equal>
                                        <logic:notEqual name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
                                            <tr style="background-color:#ff000057" > <!-- ROJO -->
                                                <td><a href="quejas.do?axn=self.editAclarations&cmplsId4e=<%=quejas.getCmplsId()%>" property="linkAclaracion"><bean:write name="quejas" property="cmplsId"/></a></td>
                                                <td><bean:write name="quejas" property="createdDateTimeString"/></td>
                                                <td><bean:write name="quejas" property="cliente"/></td>
                                                <td><bean:write name="quejas" property="domicilio"/></td>
                                                <td><bean:write name="quejas" property="ctDescription"/></td>
                                                <td><bean:write name="quejas" property="cmplsCaller"/></td>
                                                <td><bean:write name="quejas" property="cmplsAddress"/></td>
                                                <td><bean:write name="quejas" property="deptName"/></td>
                                                <td><bean:write name="quejas" property="cmplsStatus"/></td>
                                            </tr>
                                        </logic:notEqual>
                                    </logic:equal>
                                    <logic:notEqual value="1" property="cmplsLevel" name="quejas">
                                        <logic:notEqual name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
                                            <logic:lessEqual name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimSupV())%>'>
                                                <tr style="background-color: #00ff1c57;"> <!-- VERDE -->
                                                    <td><a href="quejas.do?axn=self.editAclarations&cmplsId4e=<%=quejas.getCmplsId()%>" property="linkAclaracion"><bean:write name="quejas" property="cmplsId"/></a></td>
                                                    <td><bean:write name="quejas" property="createdDateTimeString"/></td>
                                                    <td><bean:write name="quejas" property="cliente"/></td>
                                                    <td><bean:write name="quejas" property="domicilio"/></td>
                                                    <td><bean:write name="quejas" property="ctDescription"/></td>
                                                    <td><bean:write name="quejas" property="cmplsCaller"/></td>
                                                    <td><bean:write name="quejas" property="cmplsAddress"/></td>
                                                    <td><bean:write name="quejas" property="deptName"/></td>
                                                    <td><bean:write name="quejas" property="cmplsStatus"/></td>
                                                </tr>
                                            </logic:lessEqual>
                                            <logic:greaterThan name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimSupV())%>'>
                                                <logic:lessEqual name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimSupA())%>'>
                                                    <tr style="background-color:#000bff57"> <!-- AZUL -->
                                                        <td><a href="quejas.do?axn=self.editAclarations&cmplsId4e=<%=quejas.getCmplsId()%>" property="linkAclaracion"><bean:write name="quejas" property="cmplsId"/></a></td>
                                                        <td><bean:write name="quejas" property="createdDateTimeString"/></td>
                                                        <td><bean:write name="quejas" property="cliente"/></td>
                                                        <td><bean:write name="quejas" property="domicilio"/></td>
                                                        <td><bean:write name="quejas" property="ctDescription"/></td>
                                                        <td><bean:write name="quejas" property="cmplsCaller"/></td>
                                                        <td><bean:write name="quejas" property="cmplsAddress"/></td>
                                                        <td><bean:write name="quejas" property="deptName"/></td>
                                                        <td><bean:write name="quejas" property="cmplsStatus"/></td>
                                                    </tr>
                                                </logic:lessEqual>
                                            </logic:greaterThan>
                                            <logic:greaterEqual name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimInfR())%>'>
                                                <tr style="background-color:#ff000057" > <!-- ROJO -->
                                                    <td><a href="quejas.do?axn=self.editAclarations&cmplsId4e=<%=quejas.getCmplsId()%>" property="linkAclaracion"><bean:write name="quejas" property="cmplsId"/></a></td>
                                                    <td><bean:write name="quejas" property="createdDateTimeString"/></td>
                                                    <td><bean:write name="quejas" property="cliente"/></td>
                                                    <td><bean:write name="quejas" property="domicilio"/></td>
                                                    <td><bean:write name="quejas" property="ctDescription"/></td>
                                                    <td><bean:write name="quejas" property="cmplsCaller"/></td>
                                                    <td><bean:write name="quejas" property="cmplsAddress"/></td>
                                                    <td><bean:write name="quejas" property="deptName"/></td>
                                                    <td><bean:write name="quejas" property="cmplsStatus"/></td>
                                                </tr>
                                            </logic:greaterEqual>
                                        </logic:notEqual>
                                        <logic:equal name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
                                            <tr style="background-color: #00ff1c57;"> <!-- VERDE -->
                                                <td><a href="quejas.do?axn=self.editAclarations&cmplsId4e=<%=quejas.getCmplsId()%>" property="linkAclaracion"><bean:write name="quejas" property="cmplsId"/></a></td>
                                                <td><bean:write name="quejas" property="createdDateTimeString"/></td>
                                                <td><bean:write name="quejas" property="cliente"/></td>
                                                <td><bean:write name="quejas" property="domicilio"/></td>
                                                <td><bean:write name="quejas" property="ctDescription"/></td>
                                                <td><bean:write name="quejas" property="cmplsCaller"/></td>
                                                <td><bean:write name="quejas" property="cmplsAddress"/></td>
                                                <td><bean:write name="quejas" property="deptName"/></td>
                                                <td><bean:write name="quejas" property="cmplsStatus"/></td>
                                            </tr>
                                        </logic:equal>
                                    </logic:notEqual>
                                </logic:iterate>
                            </logic:present>
                        </tbody>
                    </table>
                    <div class="form-group col-sm-12" align="right">
                     <button data-toggle="tooltip" title="<bean:message key="aclara.altaQueja"/>" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fGoToComplaints(this.form,this.form.accId.value)">
                        <span class="fa fa-file-text"></span></button>
                    <button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
                        <span class="glyphicon glyphicon-arrow-left"></span></button>
                </div>
                </div>
            </div>
        </div>
    </div>
</html:form>