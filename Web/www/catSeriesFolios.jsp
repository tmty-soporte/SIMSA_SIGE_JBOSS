<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>

<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
          <html:form method="post" action="/catSeriesFolios.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
  <!DOCTYPE html>
  
  <div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="folioserie.title"/></strong></h2>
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
          <span><bean:message key="folioserie.nomSerie"/></span>
          <html:text style="width:100%" styleClass="input" property="sfNomSerie"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="folioserie.iniFolio"/></span>
          <html:text styleClass="input" property="sfIniFolio" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="folioserie.finFolio"/></span>
          <html:text styleClass="input" property="sfFinFolio" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="folioserie.añoAprobacion"/></span>
          <html:text styleClass="input" property="sfAñoAprobacion" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="folioserie.numCertificado"/></span>
          <html:text styleClass="input" property="sfNumCertificado" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="folioserie.numAprobacion"/></span>
          <html:text styleClass="input" property="sfNumAprobacion" style="width:100%"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="folioserie.inSys"/></span>
          <html:select styleClass="input" property="sfInvSysDesc" style="width:100%">
          <html:options collection="sfInvSys" property="insysId" labelProperty="insysDescription"/></html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="folioserie.status"/></span>
          <logic:present name="folioserieEdicion.tipoStatus" scope="session">
            <html:select property="sfEstatus" styleClass="input" style="width:100%">
            <html:options collection="folioserie.status" property="key" labelProperty="value"/></html:select>
          </logic:present>
        </div>
        <div class="form-group col-sm-12" align="right">
          <button  data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnSubmit(this.form,'find')" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
        </div>
        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
            <thead>
              <tr class="headerGrid">
                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="folioserie.inSys"/></th>
                <th><bean:message key="folioserie.nomSerie"/></th>
                <th><bean:message key="folioserie.iniFolio"/></th>
                <th><bean:message key="folioserie.finFolio"/></th>
                <th><bean:message key="folioserie.añoAprobacion"/></th>
                <th><bean:message key="folioserie.numCertificado"/></th>
                <th><bean:message key="folioserie.numAprobacion"/></th>
                <th><bean:message key="folioserie.status"/></th>
              </tr>
            </thead>
            <%  boolean toogle = false;%>
            <tbody>
              <logic:present name="tabla" scope="request">
                <logic:iterate name="tabla" id="SeriesFolios" type="com.tecmty.db.bean.CatSeriesFoliosVO">
                <%  toogle = !toogle;%>
                  <tr class="tableResults<%=toogle?0:1%>">
                    <td>
                                  <logic:notEqual name="SeriesFolios" property="status" value="INACTIVO">
                                      <logic:notEqual name="SeriesFolios" property="status" value="CONSUMIDO">
                                          <html:multibox property="cbId"  onclick="checkIt(this.form.cbAll,this.checked);">
                                              <bean:write name="SeriesFolios" property="pk"/>
                                          </html:multibox>
                                      </logic:notEqual>
                                  </logic:notEqual>
                                  <logic:equal name="SeriesFolios" property="status" value="INACTIVO">
                                      <html:multibox property="cbId" disabled="true">
                                          <bean:write name="SeriesFolios" property="pk"/>
                                      </html:multibox>
                                  </logic:equal>
                                  <logic:equal name="SeriesFolios" property="status" value="CONSUMIDO">
                                      <html:multibox property="cbId" disabled="true">
                                          <bean:write name="SeriesFolios" property="pk"/>
                                      </html:multibox>
                                  </logic:equal>
                    </td>
                    <td><bean:write name="SeriesFolios" property="insysDescription"/></td>
                    <td><bean:write name="SeriesFolios" property="serieName"/></td>
                    <td><bean:write name="SeriesFolios" property="startFolio"/></td>
                    <td><bean:write name="SeriesFolios" property="endFolio"/></td>
                    <td><bean:write name="SeriesFolios" property="serieAnoAprobacion"/></td>
                    <td><bean:write name="SeriesFolios" property="numberCertificate"/></td>
                    <td><bean:write name="SeriesFolios" property="serieNumeroAprobacion"/></td>
                    <td><bean:write name="SeriesFolios" property="status"/></td>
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
   <logic:present name="errorNoCreateSeq">
       <script type="text/javascript">
       ALERTAGENERAL('<%=request.getAttribute("errorNoCreateSeq")%>');
       </script>
   </logic:present>
   <logic:present name="sfValMax">
       <script>
       ALERTAGENERAL('<%=request.getAttribute("sfValMax")%>');
       </script>
   </logic:present>