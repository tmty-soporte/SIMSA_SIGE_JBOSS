<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="com.tecmty.SCAException"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!-- Forma -->
<html:form method="post" action="/ConfCFDI.do">
  <html:hidden property="axn"/>
  <html:hidden property="j2p"/>
  <html:hidden property="pgs"/>
    
  <div class="col-sm-12 col-centered">
    <h2 class="text-center"><strong><bean:message key="confCfdi.title"/></strong></h2>
  </div>
  <div class="col-sm-12 col-centered">
    <div class="box box-default">
      <div class="box-header with-border" >
        <h3 class="box-title"></h3>
        <div class="box-tools pull-right">
          <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
            <i class="fa fa-minus"></i>
          </button>
        </div>
      </div>
      <div class="box-body">
        <!--aqui empiezan los filtros-->
        <div class="form-group col-sm-6">
          <span><bean:message key="confCfdi.insys_description"/>:</span>
          <html:select property="INSYS_ID" style="width:100%">
            <html:options collection="descripciones_de_empresas" property="insysId" labelProperty="insysDescription"/>
          </html:select>
          </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="confCfdi.user_service"/>:</span>
          <html:text styleClass="input" property="USER_SERVICE" style="width: 100%;"/>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="confCfdi.password_service"/>:</span>
          <html:text styleClass="input" property="PASSWORD_SERVICE" style="width: 100%;"/>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="confCfdi.url_webservice"/>:</span>
          <html:text styleClass="input" property="URL_WEBSERVICE" style="width: 100%;"/>
        </div>
        <div class="form-group col-sm-6">
          <span><bean:message key="confCfdi.uri_server"/>:</span>
          <html:text styleClass="input" property="URI_SERVER" style="width: 100%;"/>
        </div>
        <div class="form-group col-sm-12" align="right">
          <button class="boton" onmouseover="fActivo(this.firstChild)"onmouseout="fInactivo(this.firstChild)"onclick="fBtnSubmit(this.form,'find');">
            <span class="glyphicon glyphicon-cog"></span>
          </button>
        </div>
        <!--aqui terminan los filtros-->
      </div>
    </div>
  </div>

  <!--aqui empiezan los resultados-->
  <div class="col-sm-12 col-centered">
    <div class="box box-default">
      <div class="box-header with-border">
        <div clas="box-body">
          <%  
            String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
            if(keyPage != null){
              Pager pager = (Pager)session.getAttribute(keyPage);
              if(pager != null && pager.getNumPages() > 0){
                request.setAttribute("tabla",pager.getPage());
              }
            }
          %>
          <!--aqui empiezan los botones de edicion-->
          <div class="form-group col-sm-8">
            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form); return false;" data-toggle="tooltip"  title="Agregar">
              <span class="glyphicon glyphicon-plus"></span>
            </button>
            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form); return false" data-toggle="tooltip"  title="Borrar">
              <span class="glyphicon glyphicon-trash"></span>
            </button>
            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;" data-toggle="tooltip"  title="Editar">
              <span class="glyphicon glyphicon-edit"></span>
            </button>
          </div>
          <!--aqui terminan los botones de edicion-->

          <!--aqui empieza el grid de resultados-->
          <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
            <thead>
              <tr>
                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="confCfdi.insys_description"/></th>
                <th><bean:message key="confCfdi.nombre_empresa"/></th>
                <th><bean:message key="confCfdi.user_service"/></th>
                <th><bean:message key="confCfdi.password_service"/></th>
                <th><bean:message key="confCfdi.url_webservice"/></th>
                <th><bean:message key="confCfdi.uri_server"/></th>
              </tr>
            </thead>
            <% boolean toogle = false; %>
            <tbody>
              <logic:present name="tabla" scope="request">
                <logic:iterate name="tabla" id="confCFDI" type="com.tecmty.db.bean.ConfCfdiVO">
                  <% toogle = !toogle; %>
                  <tr align="center" class="tableResults<%=toogle?0:1%>">
                    <td>
                      <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                        <bean:write name="confCFDI" property="pk"/>
                      </html:multibox>
                    </td>
                    <td><bean:write name="confCFDI" property="INSYS_DESCRIPTION"/></td>
                    <td><bean:write name="confCFDI" property="NOMBRE_EMPRESA"/></td>
                    <td><bean:write name="confCFDI" property="USER_SERVICE"/></td>
                    <td><bean:write name="confCFDI" property="PASSWORD_SERVICE"/></td>
                    <td><bean:write name="confCFDI" property="URL_WEBSERVICE"/></td>
                    <td><bean:write name="confCFDI" property="URI_SERVER"/></td>
                    </tr>
                </logic:iterate>
              </logic:present>
              <logic:notPresent name="tabla" scope="request">
                <tr align="center" class="tableResults0">
                  <td colspan="11" class="error" align="center">SIN DATOS</td>
                </tr>
              </logic:notPresent>
            </tbody>
          </table>
          <!--aqui termina el grid de resultados-->
        </div>
      </div>
    </div>
  </div>
</html:form>
<logic:present name="error" scope="request">
  <table width="100%" align="center">
    <tr>
      <td align="center" class="errorMessage">
        <%=((SCAException)request.getAttribute("error")).getMessage()%>
      </td>
    </tr>
  </table>
</logic:present>