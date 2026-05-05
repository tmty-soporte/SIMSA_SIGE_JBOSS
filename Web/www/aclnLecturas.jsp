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
<html:hidden property="axnPager"/>
<!--aqui empiezan los filtros-->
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
                <%-- <logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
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
                </logic:notEqual> --%>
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
                
                <div class="form-group col-sm-12">
                    <div class="form-group col-sm-6" align="right">
                        <logic:present name="toLecturesValidate" scope="session">
                            <img src="img/lecturaEnValidacion.gif" alt=""/>
                        </logic:present>
                        <img src="img/lecturaModificada.gif" alt=""/>
                    </div>
                </div>
                <div class="form-group col-sm-7 tablenoinfo">
                    <div class = "col-sm-12">
                        <h4 class="text-center"><strong><bean:message key="aclara.lecturas"/></strong></h4>
                    </div>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable7">
                        <thead>
                            <tr class="headerGrid">
                                <th>Mes</th>
                                <%--<th><bean:message key="lectures.totalEnergia"/></th>--%>
                                <th style=" white-space: unset;"><bean:message key="lectures.consumo"/></th>
                                <th><bean:message key="aclara.lectura"/></th>           
                                <th><bean:message key="aclara.anomalia"/></th>
                                <th><bean:message key="aclara.aInfo"/></th>
                                <th><bean:message key="aclara.fecha"/></th>
                                <th><bean:message key="aclara.lecturista"/></th> 
                            </tr>
                        </thead>
                        <%  boolean toogle = false;%>
                        <tbody>
                            <logic:present name="tabla" scope="request"><logic:iterate name="tabla" id="accLect" type="com.tecmty.db.bean.LecturesVO">
                            <%  
                                toogle = !toogle;
                                String sClass = "";
                                com.tecmty.db.bean.LecturesVO voTmp = (com.tecmty.db.bean.LecturesVO)accLect;
                                if(voTmp.getLectStatus().equals(com.tecmty.Constants.ACEPTADA)){
                                    sClass = "tableResults" + String.valueOf(toogle?0:1);
                                }else if(voTmp.getLectStatus().equals(com.tecmty.Constants.MODIFICADA)){
                                    sClass = "rowAmarillo";
                                }else{
                                    sClass = "tableResultsDis";
                                }
                            %>
                                <tr class="<%=sClass%>">
                                    <td><bean:message  key='<%=((com.tecmty.db.bean.LecturesVO)accLect).getComercialCal()%>'/></td>
                                    <%--<td width="10%" align="center"><fmt:setLocale value="es_MX"/><fmt:formatNumber pattern="#########0.####" ><bean:write name="accLect" property="totalEnergy" /></fmt:formatNumber></td>--%>
                                    <td><fmt:setLocale value="es_MX"/><fmt:formatNumber pattern="#########0.####" ><bean:write name="accLect" property="lectConsumption"/></fmt:formatNumber></td>
                                    <td><fmt:setLocale value="es_MX"/><fmt:formatNumber pattern="#########0.####" ><bean:write name="accLect" property="lectLecture" /></fmt:formatNumber></td>
                                    <td style=" white-space: unset;"> 
                                        
                                    <td><bean:write name="accLect" property="anmInfoDescription1"/></td>
                                    <td><bean:write name="accLect" property="lectDateString"/></td>
                                    <td><bean:write name="accLect" property="rdrName"/></td>
                                </tr>
                                
                                 
                            </logic:iterate></logic:present>
                        </tbody>
                    </table>
                </div>
            <!-- <div id="myModal" class="modal">
                  <span class="close">&times;</span>
                  <span>Mayra</span>
                  <img class="modal-content" id="img01">
                  <div id="caption"></div>
                </div>  -->
                <div class="form-group col-sm-5 tablenoinfo">
                    <div class = "col-sm-12">
                        <h4 class="text-center"><strong><bean:message key="aclara.micromedicion"/></strong></h4>
                    </div>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
                        <thead>
                            <tr >
                                <th><bean:message key="aclara.NOTM"/></th>
                                <th><bean:message key="aclara.fecha"/></th>            
                                <th><bean:message key="aclara.trabajo"/></th>
                                <th><bean:message key="aclara.lectNvo"/></th>
                                <th><bean:message key="aclara.result"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogle2 = false;%>
                        <tbody>
                            <logic:present name="datosMicroMed" scope="request">
                                <logic:iterate name="datosMicroMed" id="accMM" type="com.tecmty.db.bean.MicromedicionVO">
                                    <%  toogle2 = !toogle2;%>
                                    <tr  class="tableResults<%=toogle2?0:1%>">
                                        <td><a href="micromedicion.do?axn=self.viewAclaraciones&micId4e=<%=accMM.getPk()%>"><bean:write name="accMM" property="micId"/></a></td>
                                        <td><bean:write name="accMM" property="executionDateString"/></td>
                                        <td><bean:write name="accMM" property="jobDescription"/></td>
                                        <td><logic:notEqual value="-1" property="lectureMeterIns" name="accMM"><bean:write name="accMM" property="lectureMeterIns"/></logic:notEqual></td>
                                        <td><bean:write name="accMM" property="resDescription"/></td>
                                    </tr>
                                </logic:iterate>
                            </logic:present>
                        </tbody>
                    </table>
                </div>
            <div class="form-group col-sm-12" align="center">
                <logic:present name="tabla" scope="request">
                    <logic:present name="reporteId" scope="request">
                        <img class="img-responsive" id="contenedor-grafico" src="<%=request.getAttribute("reporteId")%>" alt="grafico"/>
                    </logic:present>
                </logic:present>
            </div>
            <div class="form-group col-sm-12" align="right">
                    <logic:notPresent name="toLecturesValidate" scope="session">
                        <button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
                        <span class="glyphicon glyphicon-arrow-left"></span></button>
                    </logic:notPresent>
                </div>
        </div>
    </div>
</div>
</div>
</html:form>