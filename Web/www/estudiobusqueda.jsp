<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->

            <html:form method="post" action="/catestudiosocec.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                <!--aqui empiezan los filtros-->
    
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="estudio.title"/></strong></h2>
    </div>
    <div class="col-sm-12 col-centered">
        <div class="box box-default">
        <!--aqui empiezan los filtros-->
            <div class="box-header with-border" >
                <h3 class="box-title"></h3>
            </div>
            <div class="box-body">
                    <div class="form-group col-sm-4">
                        <span><bean:message key="estudio.cuenta"/></span><br>
                        <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%;">
                                <html:text onkeypress="if(obtenTecla(event)=='13')return false;" styleClass="input" property="accId" style="width:90%;"/>
                                <button style="width:10%;" class="boton" onclick="fBtnEncuentraCuentaI(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                    <span class="glyphicon glyphicon-search"></span></button>
                            </div>
                        </div>
                    </div>
                    <%-- onkeypress="if(obtenTecla(event)=='13')return false;" --%>
                        <%-- <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%; ">
                                
                                <html:text onkeypress="if(obtenTecla(event)=='13')return false;" styleClass="input" property="accId" style="width:90%;"/>
                                <button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaI(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;" >
                                    <span class="glyphicon glyphicon-search"></span></button>
                            </div>
                        </div> --%>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="estudio.estatus"/></span>
                        <html:select style="width:100%;" styleClass="input" property="sesStatus">
                            <html:options collection="estudiobusqueda.sesStatus" property="key" labelProperty="value"/>
                        </html:select>
                    </div>
                    <div class="form-group col-sm-12" align="right">
                        <button  data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="return fBtnValBuscarESC(this.form); " class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
                            }
                            %>
                            <div class="form-group col-sm-4">
                            <button  data-toggle="tooltip" title="Alta de ESC" class="boton" onclick="fBtnAlta(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                <span class="glyphicon glyphicon-plus"></span></button>
                            </div>
                                <!--aqui empieza el grid de resultados-->
                                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                                    <thead>
                                        <tr class="headerGrid">
                                            <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                                            <th><bean:message key="estudio.cuenta"/></th>
                                            <th><bean:message key="estudio.nombre"/></th>
                                            <th><bean:message key="estudio.direccion"/></th>
                                            <th><bean:message key="estudio.motivo"/></th>
                                            <th><bean:message key="estudio.dictamen"/></th>
                                            <th><bean:message key="estudio.observacion"/></th>
                                            <th><bean:message key="estudio.estatus"/></th>
                                        </tr>
                                    </thead>
                                    <%boolean toogle = false;%>
                                    <tbody>
                                        <logic:present name="tabla" scope="request">
                                            <logic:iterate name="tabla" id="ses" type="com.tecmty.db.bean.CatEstudioSocioEconVO">
                                            <%toogle = !toogle;%>
                                                <tr class="tableResults<%=toogle?0:1%>">
                                                    <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="ses" property="pk"/></html:multibox></td>
                                                    <td><a href="catestudiosocec.do?axn=self.view&sesId=<%=ses.getPk()%>"><bean:write name="ses" property="accId"/></a></td>
                                                    <td><bean:write name="ses" property="nombre"/></td>
                                                    <td><bean:write name="ses" property="direccion"/></td>
                                                    <td><bean:write name="ses" property="sesMotive"/></td>
                                                    <td><bean:write name="ses" property="sesResolution"/></td>
                                                    <td><bean:write name="ses" property="sesGencond"/></td>
                                                    <td><bean:write name="ses" property="sesStatus"/></td>
                                                </tr>
                                            </logic:iterate>
                                        </logic:present>
                                    </tbody>
                                </table>
                                <logic:present name="alta" scope="request">
                                    <div align="center" class="error"><bean:message key="estudio.mensajealta"/></div>
                                    </logic:present>
                                    <logic:present name="estudio.error" scope="request">
                                    <div align="center" class="error"><html:errors property="estudio.error"/></div>
                                </logic:present>
                            </div>
                        </div>
                    </div>
                </div>
            </html:form>