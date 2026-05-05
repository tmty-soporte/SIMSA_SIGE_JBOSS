<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/catlecturistas.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
        <script type="text/javascript">
                function fAlerta(alerta){
                    ALERTAGENERAL(alerta);
                }
        </script>
            
            <!DOCTYPE html>
<!--aqui empiezan los filtros-->
    <div class="col-sm-12 col-centered">
        <h2 class="text-center"><strong><bean:message key="lecturistas.title"/></strong></h2>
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
            <div class="box-body" onkeypress="submitUser(event, document.forms[0]);">
                <div class="form-group col-sm-4">
                    <span><bean:message key="lecturistas.lectorId"/></span>
                    <html:text maxlength="10" styleClass="input" style=" width:100%;" property="rdrId"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="lecturistas.usuarioId"/></span>
                    <html:select  style="width:100%" property="userId" styleClass="input">
                    <html:options collection="userId.FIND" property="key" labelProperty="value"/></html:select>
                </div>
                <div class="form-group col-sm-12" align="right">
                    <button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="submitNow(this.form,'find');">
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
                }%>
     <div class="table-responsive">           
                <div class="form-group col-sm-4">
                    <button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form); return false;">
                        <span class="glyphicon glyphicon-plus"></span></button>
                    <logic:equal value="1" name="mariaDB" scope="session">
                        <button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
                        <span class="glyphicon glyphicon-edit"></span></button>
                    </logic:equal>
                    <button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form); return false;">
                        <span class="glyphicon glyphicon-trash"></span></button>    
                </div>
                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                    <thead>
                        <tr class="headerGrid">
                            <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                            <th><bean:message key="lecturistas.lectorId"/></th>
                            <th><bean:message key="lecturistas.usuarioId"/></th>
                        </tr>
                    </thead>
                    <% boolean toogle = false;%>
                    <tbody>
                        <logic:present name="tabla" scope="request">
                            <logic:iterate name="tabla" id="lecturistas" type="com.tecmty.db.bean.CatReadersDO">
                            <% toogle = !toogle;%>
                                <tr class="tableResults<%=toogle?0:1%>">
                                    <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="lecturistas" property="pk"/></html:multibox></td>
                                    <td><bean:write name="lecturistas" property="rdrId"/></td>
                                    <td><bean:write name="lecturistas" property="userId"/></td>
                                </tr>
                            </logic:iterate>
                        </logic:present>
                    </tbody>
                </table>
                </div>
<!--aqui termina el grid de resultados-->
            </div>
        </div>
    </div>
</div>

 <logic:present name="lecturistaRegistrado">
                   <script type="text/javascript">
                   ALERTAGENERAL('<bean:write name="lecturistaRegistrado"/>');
                    </script>
                  </logic:present>
<logic:present name="imposibleBorrar">
                   <script type="text/javascript">
                   ALERTAGENERAL('<bean:write name="imposibleBorrar"/>');
                    </script>
                  </logic:present>
</html:form>