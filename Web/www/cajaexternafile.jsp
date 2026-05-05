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

<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->
            <html:form method="post" action="/cajaexternafile.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                <html:hidden property="archivo"/>


<!--aqui empiezan los filtros-->
    <logic:equal name="JavaFace" value="SinCaja">
        <div class="col-sm-12 col-centered ">
            <h2 class="text-center"><strong><bean:message key="cajaexterna.establecimiento"/></strong></h2>
        </div>
    </logic:equal>
    
    <logic:notEqual name="JavaFace" value="GridCuentas">
        <logic:notEqual name="cajaexternaForm" property="axn" value="">
            <div class="col-sm-12 col-centered">
                <div class="box box-default">
                <!--aqui empiezan los filtros-->

                    <div class="box-body">
                        <div class="form-group col-sm-4"></div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="cajaexterna.establecimiento"/></span>
                            <html:select property="storeId" styleClass="input">
                                <html:options collection="catstore.storeDescriptionFile" property="storeId" labelProperty="storeDescription"/>
                            </html:select>
                        </div>
                    </div>
                </div>
            </div>
        </logic:notEqual>
    </logic:notEqual>           `
 <!--aqui terminan los filtros-->
    <logic:equal name="JavaFace" value="GridArchivo">
        <logic:present name="cajaexternafile.advertencia">
            <script type="text/javascript">
            ALERTAGENERAL('<bean:write name="cajaexternafile.advertencia"/>');
            </script>
        </logic:present>
        <div class="col-sm-12 col-centered ">
            <h2 class="text-center"><strong><bean:message key="cajaexterna.title"/> - <bean:message key="cajaexterna.capturaArch"/></strong></h2>
        </div>
        <div class="col-sm-12 col-centered">
            <div class="box box-default">
            <!--aqui empiezan los filtros-->
                <div class="box-body">
                    <div class="form-group col-sm-12" align="center" style="align-items: center;">
                        <button  data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fbtnSalir(this.form)">
                            <span class="glyphicon glyphicon-remove"></span></button>
                        <logic:equal name="cajaexternaForm" property="axn" value="">
                            <button  data-toggle="tooltip" title="Buscar Archivos" name="btnIniciar" onclick="cargarArchivo(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                <span class="glyphicon glyphicon-cog"></span></button>
                        </logic:equal>
                    </div>
                </div>
            </div>
        </div>
        <div class="col-sm-12 col-centered ">
            <div class="box box-default">
                <div class="box-header with-border" >
                    <div class="box-body">
                    
                    <%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
						if(keyPage != null){
							Pager pager = (Pager)session.getAttribute(keyPage);
							if(pager != null && pager.getNumPages() > 0){
								request.setAttribute("tabla",pager.getPage());
							}
						}
                        %>
                    
                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
                            <thead>
                                <tr class="headerGrid">
                                    <th><bean:message key="cajaexterna.archivos"/></th>
                                </tr>
                            </thead>
                            <%boolean toogle = false;%>
                            <tbody>
                                <logic:present name="tabla" scope="request">
                                    <logic:iterate name="tabla" id="archivos">
                                        <%toogle = !toogle;%>
                                        <tr class="tableResults<%=toogle?0:1%>">
                                            <td><a href="" onclick="fdespliega(document.forms[0],'<bean:write name='archivos'/>'); return false;"><bean:write name="archivos"/></a></td>
                                        </tr>
                                    </logic:iterate>
                                </logic:present>
                            </tbody>
                        </table>
                    <div class="form-group col-sm-12" align="center" style="align-items: center;">
                            &nbsp;
                    </div>
                    <logic:present name="mensajeDeErrorCuenta" scope="request">
                        <%=request.getAttribute("mensajeDeErrorCuenta")%>
                    </logic:present>
                    <logic:present name="mensajeDeErrorFolio" scope="request">
                        <%=request.getAttribute("mensajeDeErrorFolio")%>
                    </logic:present>
                    <logic:present name="errorException" scope="request">
                        <script type="text/javascript">'<bean:write  name="errorException"/>'</script>
                    </logic:present>
                     <div align="center" class="error"><html:errors property="mensajeDeError"/></div>
                    
                <!--aqui terminan los resultados-->
                
                </div>
            </div>
        </div>
    </div>
                    </logic:equal>
    
    <logic:equal name="JavaFace" value="GridCuentas">
    <div class="col-sm-12 col-centered ">
            <div class="box box-default">
                <div class="box-header with-border" >
                    <div class="box-body">
                    
  		<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
						if(keyPage != null){
							Pager pager = (Pager)session.getAttribute(keyPage);
							if(pager != null && pager.getNumPages() > 0){
								request.setAttribute("tabla2",pager.getPage());
							}
						}
                        %>
  		
        <div class="form-group col-sm-12" align="center" style="align-items: center;">
            <button  data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fbtnSalir(this.form)">
                <span class="glyphicon glyphicon-remove"></span></button>
            <logic:present name="archivoCargado" scope="request">
                <button  data-toggle="tooltip" title="Imprimir" name="btnImprimir" onclick="imprimir(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-print"></span></button>
            </logic:present>
            <button  data-toggle="tooltip" title="Cargar Archivo" name="btnCarga" onclick="cargarArchivo(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                <span class="fa fa-upload"></span></button>
            <logic:notPresent name="archivoCargado" scope="request">
                <logic:present name="cajaexterna.porintegracion" scope="session">
                    <logic:equal value="OK" name="cajaexterna.porintegracion" scope="session">
                        <button  data-toggle="tooltip" title="Integrar" name="btnIntegrar" disabled="true" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="fa fa-file-archive-o"></span></button>
                    </logic:equal>
                    <logic:notEqual value="OK" name="cajaexterna.porintegracion" scope="session">
                        <logic:present name="recibocobrado" scope="session">
                            <logic:equal value="0" name="recibocobrado" scope="session">
                                <button  data-toggle="tooltip" title="Integrar"  name="btnIntegrar" disabled="true" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                    <span class="fa fa-file-archive-o"></span></button>
                            </logic:equal>
                            <logic:notEqual value="0" name="recibocobrado" scope="session">
                                <button  data-toggle="tooltip" title="Integrar"  name="btnIntegrar" onclick="Integra(this.form); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                    <span class="fa fa-file-archive-o"></span></button>
                            </logic:notEqual>
                        </logic:present>
                    </logic:notEqual>
                </logic:present>
                <logic:notPresent name="cajaexterna.porintegracion" scope="session" >

                </logic:notPresent>
            </logic:notPresent>
        </div>
                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                            <thead>
                                <tr class="headerGrid">
                                    <th><bean:message key="cajaexterna.cuenta"/></th>
                                    <th><bean:message key="cajaexterna.folio"/></th>
                                    <th><bean:message key="cajaexterna.tipofolio"/></th>
                                    <th><bean:message key="cajaexterna.saldoempresa"/></th>
                                    <th><bean:message key="cajaexterna.pagoempresa"/></th>
                                    <th><bean:message key="cajaexterna.establecimiento"/></th>
                                    <th><bean:message key="cajaexterna.statusPago"/></th>
                                </tr>
                            </thead>
                            <% boolean toogle = false; %>
                            <tbody>
                                <logic:present name="tabla2" scope="request">
                                    <logic:iterate name="tabla2" id="payments2" type="com.tecmty.db.bean.Payments2VO">
                                        <% toogle = !toogle; %>
                                        <tr class="tableResults<%=toogle?0:1%>">
                                            <td><logic:notEqual value="0" name="payments2" property="cuenta">
                                            <bean:write name="payments2" property="cuenta"/></logic:notEqual></td>
                                            <td><logic:notEqual value="0" name="payments2" property="folio">
                                            <bean:write name="payments2" property="folio"/></logic:notEqual></td>
                                            <td><bean:write name="payments2" property="folReqTypeDesc"/></td>
                                            <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="payments2" property="saldoEmpresa"/></fmt:formatNumber></td>
                                            <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="payments2" property="pagoEmpresa"/></fmt:formatNumber></td>
                                            <td><bean:write name="payments2" property="storeDescription"/></td>
                                            <td><bean:write name="payments2" property="statusPagoCe"/></td>
                                        </tr>
                                    </logic:iterate>
                                </logic:present>
                            </tbody>
                        </table>
                        <div class="form-group col-sm-12" align="center" style="align-items: center;">
                            &nbsp;
                        </div>
                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                            <thead>
                                <tr class="headerGrid">
                                    <th><bean:message key="cajaexterna.totalrecibosrecibidos"/></th>
                                    <th><bean:message key="cajaexterna.totalreciboscobrados"/></th>
                                    <th><bean:message key="cajaexterna.totalempresa"/></th>
                                    <th><bean:message key="cajaexterna.totalgeneral"/></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr class="tableResults0">
                                    <td><logic:present name="recibocobrado" scope="session"><bean:write name="recibocobrado" scope="session"/></logic:present></td>
                                    <td><logic:present name="recibovalido" scope="session"><bean:write name="recibovalido" scope="session"/></logic:present></td>
                                    <td align="center" colspan="3"><logic:present name="totalempresa" scope="session"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalempresa" scope="session"/></fmt:formatNumber></logic:present></td>
                                    <logic:present name="BarCodeError" scope="request">
                                        <td><bean:message key="cajaexterna.codigoincorrecto"/></td>
                                    </logic:present>
                                    <logic:present name="repetido" scope="request">
                                        <td><bean:message key="cajaexterna.capconant"/></td>
                                    </logic:present>
                                    <logic:present name="mensajeDeErrorCuenta" scope="request">
                                        <td><%=request.getAttribute("mensajeDeErrorCuenta")%></td>
                                    </logic:present>
                                    <logic:present name="mensajeDeErrorFolio" scope="request">
                                        <td><%=request.getAttribute("mensajeDeErrorFolio")%></td>
                                    </logic:present>
                                    <logic:present name="NoExiste" scope="request">
                                        <td><bean:message key="cajaexterna.men1"/> "<bean:write name="NoExiste"/>" <bean:message key="cajaexterna.men2"/></td>
                                        <logic:iterate name="NoExisteStr" id="noExisteStr" type="String">
                                            <td><bean:write name="noExisteStr"/></td>
                                        </logic:iterate>
                                    </logic:present>
                                    <logic:present name="NoExisteFolio" scope="request">
                                        <td><bean:message key="cajaexterna.men1"/> "<bean:write name="NoExisteFolio"/>" <bean:message key="cajaexterna.men2"/></td>
                                        <logic:iterate name="NoExisteStrFolio" id="noExisteStrFolio" type="String">
                                            <td><bean:write name="noExisteStrFolio"/></td>
                                        </logic:iterate>
                                    </logic:present>
                                    <logic:present name="errorException" scope="request">
                                        <td><script type="text/javascript">'<bean:write  name="errorException"/>'</script></td>
                                    </logic:present>
                                    <logic:present name="errorDB" scope="request">
                                        <td><bean:message key="cajaexterna.men3"/></td>
                                    </logic:present>
                                    <logic:present name="archivoCargado" scope="request">
                                        <td><bean:message key="cajaexterna.men4"/></td>
                                        <script type="text/javascript">
                                        ALERTAGENERAL('<bean:message key="cajaexterna.men4"/>');
                                        </script>
                                    </logic:present>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
                    </logic:equal>

                
                </html:form>