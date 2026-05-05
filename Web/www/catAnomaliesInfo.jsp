<%-- contetnttype: define el tipo de caracteres que vamos a regresarle al usuario--%>
<%-- errorpage: define define la pagina a mostrar si hay un error dentro de este jsp--%>
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%-- import: le dicen a la jvm que clase vmos a usar dentro de este jsp--%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%-- le dicen al application server que librerias vamos a usar--%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<%-- a partir de este punto le podemos mover al codigo en html--%>

<%-- aqui solo definimos el action --%>
<html:form method="post" action="/catAnomaliesInfo.do">
<%-- estas tres variable escondidas NO SE DEBEN DE MOVER!!! --%>
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
  <div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="catAnmInfo.title"/></strong></h2>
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
          <span><bean:message key="catAnmInfo.abreviacion"/></span>
          <html:text onblur="fcambiaMayuscula(anmInfoEquiv)" style="width:100%" styleClass="input" property="anmInfoEquiv"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="catAnmInfo.descripcion"/></span>
          <html:text onblur="fcambiaMayuscula(anmInfoDescripcion)" style="width:100%" styleClass="input" property="anmInfoDescripcion"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="catAnmInfo.status"/></span>
                    <html:select property="anmInfoStatus" styleClass="input" style="width:100%">
                    <html:options collection="catAnomaliesInfo.tipoStatus" property="key" labelProperty="value"/></html:select>
        </div>
        <div class="form-group col-sm-12" align="right">
          <button  data-toggle="tooltip" title="Buscar" class="boton" onclick="fBuscar(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
          <button  data-toggle="tooltip" title="Agregar" class="boton" onclick="fBtnAgregar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-plus"></span></button>
          <button  data-toggle="tooltip" title="Editar" class="boton" onclick="fBtnEditar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-edit"></span></button>
          <button  data-toggle="tooltip" title="Borrar" class="boton" onclick="fBtnBorrar(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-trash"></span></button>
        </div>
          <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
            <thead>
              <tr class="headerGrid">
                          <th>
                            <input type="checkbox" name="cbAll"
                                   onclick="fCheckAll(this.form.elements,this.checked)"/>
                          </th>
                          <th>
                            <bean:message key="catAnmInfo.abreviacion"/>
                          </th>
                          <th>
                            <bean:message key="catAnmInfo.descripcion"/>
                          </th>
                          <th>
                            <bean:message key="catAnmInfo.status"/>
                          </th>
                        </tr>
            </thead>
            <%  boolean toogle = false; %>
                    <tbody>
                    <logic:present name="tabla" scope="request">
                        <logic:iterate name="tabla" id="anomaliesInfo" type="com.tecmty.db.bean.CatAnomaliesInfoDO">
                          <%  toogle = !toogle; %>
                            <tr class="tableResults<%=toogle?0:1%>">
                                <td>
                                    <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                    <bean:write name="anomaliesInfo" property="pk"/></html:multibox>
                                  </td>
                                  <td>
                                    <bean:write name="anomaliesInfo" property="anmInfoEquiv"/>
                                  </td>
                                  <td>
                                    <bean:write name="anomaliesInfo" property="anmInfoDescription"/>
                                  </td>
                                  <td>
                                    <bean:write name="anomaliesInfo" property="anmInfoStatus"/>
                                  </td>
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