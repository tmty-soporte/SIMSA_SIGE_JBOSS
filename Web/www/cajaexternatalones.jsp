<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui empieza el contenido de la pagina-->
            <html:form method="post" action="/cajaexterna.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                <input type="hidden" value="true" id="focusPayment"/>
<!--aqui empiezan los filtros-->
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="cajaexterna.title"/> - <bean:message key="cajaexterna.captura"/></strong></h2>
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
                <div class="form-group col-sm-4"></div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cajaexterna.establecimiento"/> </span>
                    <logic:notPresent name="player">
                        <html:select property="storeId" styleClass="input" style="width: 79%;">
                            <html:options collection="catstore.storeDescription" property="storeId" labelProperty="storeDescription"/>
                        </html:select>
                    </logic:notPresent>
                    <logic:equal name="player" value="stop">
                        <html:select property="storeId" styleClass="input"  style="width: 59%;">
                            <html:options collection="catstore.storeDescription" property="storeId" labelProperty="storeDescription"/>
                        </html:select>
                    </logic:equal>
                    <logic:equal name="player" value="play">
                        <bean:write name="descripcion" scope="session"/>
                        <br>
                    </logic:equal>
                    
                    <logic:equal name="player" value="play">
                        
                            <span><bean:message key="cajaexterna.barcode"/></span>
                                <script type="text/javascript">
                                    var player = "<%=(String)session.getAttribute("player")%>";
                                </script>
                            <html:text styleClass="input"   property="paymentBarCode" onkeypress= "return submitUser(event, document.forms[0]);"  onblur="if(this.form.focusPayment.value=='true')this.focus();"/>
                        
                    </logic:equal>
                    
                    
                    
                    <logic:notPresent name="player">
                        <button  data-toggle="tooltip" title="Iniciar" name="btnIniciar" onclick="fbtnIniciar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" >
                            <span class="glyphicon glyphicon-cog"></span></button>
                    </logic:notPresent>
                    <logic:equal name="player" value="stop">
                        <button  data-toggle="tooltip" title="Iniciar" name="btnIniciar" onclick="fbtnIniciar(this.form);"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" >
                            <span class="glyphicon glyphicon-cog"></span></button>
                    </logic:equal>
                    <logic:equal name="player" value="play">
                        <button  data-toggle="tooltip" title="Terminar"  name="btnTerminar" onclick="fbtnDetener(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="fa fa-hand-paper-o"></span></button>
                    </logic:equal>  
                </div>
                
                <div class="form-group col-sm-12" align="right">
                    <logic:notPresent name="player">
                        <button data-toggle="tooltip" title="Cargar Archivo" name="btnCarga" onclick="fbtnArchivo(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="fa fa-upload"></span></button>
                    </logic:notPresent>
                    <logic:equal name="player" value="stop">
                        <button data-toggle="tooltip" title="Cargar Archivo" name="btnCarga" onclick="fbtnArchivo(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="fa fa-upload"></span></button>
                    </logic:equal>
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
                <logic:present name="tabla" scope="request">
                    <logic:equal name="player" value="stop">
                        <logic:notEqual name="javaFace" value="talonesIntegrados" scope="session">
                            <button  data-toggle="tooltip" title="Integrar" name="btnIntegrar" onclick="Integra(this.form); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                <span class="fa fa-file-text"></span></button>
                        </logic:notEqual>
                    </logic:equal>
                </logic:present>
                <logic:equal name="player" value="play">
                    <button  data-toggle="tooltip" title="Eliminar" name="btnBorrar" onclick="fBtnBorrarCaptura(this.form,player); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-trash"></span></button>
                </logic:equal>
                <logic:equal name="javaFace" value="talonesIntegrados" scope="session">
                    <button  data-toggle="tooltip" title="Imprimir" name="btnImprimir" onclick="imprimir(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-print"></span></button>
                </logic:equal>
               </div>
                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
                        <thead>
                            <tr class="headerGrid">
                                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                                <th><bean:message key="cajaexterna.cuenta"/></th>
                                <th><bean:message key="cajaexterna.saldoempresa"/></th>
                                <th><bean:message key="cajaexterna.pagoempresa"/></th>
                                <th><bean:message key="cajaexterna.establecimiento"/></th>
                            </tr>
                        </thead>
                        <% boolean toogle = false; %>
                        <tbody>
                            <logic:present name="tabla" scope="request">
                                <logic:iterate name="tabla" id="payments2" type="com.tecmty.db.bean.Payments2VO">
                                    <%toogle = !toogle;%>
                                    <tr class="tableResults<%=toogle?0:1%>">
                                        <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="payments2" property="cuenta"/></html:multibox></td>
                                        <td><bean:write name="payments2" property="cuenta"/></td>
                                        <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="payments2" property="saldoEmpresa" /></fmt:formatNumber></td>
                                        <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="payments2" property="pagoEmpresa" /></fmt:formatNumber></td>
                                        <td><bean:write name="payments2" property="storeDescription"/></td>
                                    </tr>
                                </logic:iterate>
                            </logic:present>
                        </tbody>
                    </table>
                    
                    <div class="form-group col-sm-12" align="center" style="align-items: center;">
                            &nbsp;
                    </div>
                    <logic:present name="errorDB" scope="request">
                        <div class="form-group col-sm-4">
                            <span><bean:message key="cajaexterna.tNoIntegrados"/></span>
                        </div>
                    </logic:present>
                    <logic:equal name="javaFace" value="talonesIntegrados" scope="session">
                        <div class="form-group col-sm-4">
                            <span><bean:message key="cajaexterna.integrados"/></span>
                        </div>
                    </logic:equal>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                        <thead>
                            <tr class="headerGrid">
                                <th><bean:message key="cajaexterna.totalreciboscobrados"/></th>
                                <th><bean:message key="cajaexterna.totalempresa"/></th>
                                <th><bean:message key="cajaexterna.totalgeneral"/></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <logic:present name="recibocobrado" scope="session">
                                    <td><bean:write name="recibocobrado" scope="session"/></td>
                                </logic:present>
                                <logic:notPresent name="recibocobrado" scope="session">
                                    <td></td>
                                </logic:notPresent>
                                
                                <logic:present name="totalempresa" scope="session">
                                    <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" > <bean:write name="totalempresa" scope="session"/></fmt:formatNumber></td>
                                </logic:present>
                                 <%--
                                 <logic:present name="totallimpieza" scope="session">
                                 <bean:write name="totallimpieza" scope="session" CAMBIAR EN CASO DE DESCOMENTAR formatKey="cobros.formatoCantidad"/>
                                 </logic:present>
                                 --%>
                                <logic:notPresent name="totalempresa" scope="session">
                                    <td></td>
                                </logic:notPresent>
                                
                                <logic:present name="totalgeneral" scope="session">
                                    <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalgeneral" scope="session"/></fmt:formatNumber></td>
                                </logic:present>
                                <logic:notPresent name="totalgeneral" scope="session">
                                    <td></td>
                                </logic:notPresent>
                            </tr>
                        </tbody>
                    </table>
                </div>
                    <div class="form-group col-sm-12" align="center" style="align-items: center;">
                        <logic:present name="BarCodeError" scope="request">
                            <span><bean:message key="cajaexterna.codigoincorrecto"/></span>
                        </logic:present>
                        <logic:present name="repetido" scope="request">
                            <span><bean:message key="cajaexterna.taloncapturado"/></span>
                        </logic:present>
                        <logic:present name="NoExiste" scope="request">
                            <span><bean:message key="cajaexterna.cuentaNoExiste"/></span>
                        </logic:present>
                        <logic:present name="msjError" scope="request">
                            <span><bean:message key="cajaexterna.errorGeneral"/></span>
                        </logic:present>
                    </div>
                </div>
            </div>
        </div>
    </div>
</html:form>