<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/catFacturaSistema.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="insys.title2"/></strong></h2>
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
                    <span><bean:message key="insys.descripcion"/></span>
                    <html:text styleClass="input" style="width:100%" property="insysDescription"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.nomUbicSistema"/></span>
                    <html:text styleClass="input" style="width:100%" property="nomUbicacionSist"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.direccionEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyAddress"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.statusSis"/></span>
                    <html:select  style="width:100%" property="insysStatus" styleClass="input">
                    <html:options collection="status" property="key" labelProperty="value"/></html:select>
                </div>
                <div class= "form-group col-sm-12">
                    <div class = "col-sm-12  col-centered">
                        <h4 class="text-center"><strong><bean:message key="insys.title3"/></strong></h4>
                    </div>
                </div>
                <div class="form-group col-sm-8">
                    <span><bean:message key="insys.nombreEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="nombreEmpresa"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.calleEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyStreet"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.numExtEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyExtNum"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.coloniaEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyResidZone"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.ciudadOEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="executeCity"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.estadoEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyState"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.paisEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="companyCountry" maxlength="3"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.rfcEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="RFCCompany"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="insys.referenciaBanEmp"/></span>
                    <html:text styleClass="input" style="width:100%" property="bankReference"/>
                </div>
                <div class="form-group col-sm-12" align="right">
                    <button  data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="return fBtnSubmit(this.form,'find');" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-cog"></span>
                    </button>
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
                    <button  data-toggle="tooltip" title="Agregar" name="btnAgregar" onclick="return fInsertar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-plus"></span></button>
                    <button  data-toggle="tooltip" title="Editar" name="btnEditar" onclick="return fEditar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-edit"></span></button>
                    <button  data-toggle="tooltip" title="Eliminar" name="btnBorrar" onclick="return fBorrar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-trash"></span></button>
            <%--    <button name="btnRoles" onclick="return fBtnRoles(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botondetalle1.gif" alt=""></button>--%>
                </div>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                        <thead>
                            <tr class="headerGrid">
                                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                                <th><bean:message key="insys.descripcion"/></th>
                                <th><bean:message key="insys.nombreEmp"/></th>
                                <th><bean:message key="insys.calleEmp"/></th>
                                <th><bean:message key="insys.numExtEmp"/></th>
                                <th><bean:message key="insys.coloniaEmp"/></th>
                                <th><bean:message key="insys.ciudadOEmp"/></th>
                                <th><bean:message key="insys.estadoEmp"/></th>
                                <th><bean:message key="insys.paisEmp"/></th>
                                <th><bean:message key="insys.cpEmp"/></th>
                                <th><bean:message key="insys.rfcEmp"/></th>
                                <th><bean:message key="insys.nomUbicSistema"/></th>
                                <th><bean:message key="insys.statusSis"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogle = false; %>
                        <tbody>
                            <logic:present name="tabla" scope="request">
                                <logic:iterate name="tabla" id="isys" type="com.tecmty.db.bean.InvoiceSystemVO">
                                <%  toogle = !toogle; %>
                                    <tr class="tableResults<%=toogle?0:1%>">
                                        <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="isys" property="insysId"/></html:multibox></td>
                                        <td><bean:write name="isys" property="insysDescription"/></td>
                                        <td><bean:write name="isys" property="nombreEmpresa"/></td>
                                        <td><bean:write name="isys" property="companyStreet"/></td>
                                        <td><bean:write name="isys" property="companyExtNumber"/></td>
                                        <td><bean:write name="isys" property="companyRezidZone"/></td>
                                        <td><bean:write name="isys" property="executeCity"/></td>
                                        <td><bean:write name="isys" property="companyState"/></td>
                                        <td><bean:write name="isys" property="companyCountry"/></td>
                                        <td><bean:write name="isys" property="companyCp"/></td>
                                        <td><bean:write name="isys" property="rfcCompany"/></td>
                                        <td><bean:write name="isys" property="nomUbicacionSist"/></td>
                                        <td><bean:write name="isys" property="insysStatus"/></td>
                                    </tr>
                                </logic:iterate>
                            </logic:present>
                        </tbody>
                    </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
</html:form>