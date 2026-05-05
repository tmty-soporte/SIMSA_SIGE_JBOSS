<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%-- le dicen al application server que librerias vamos a usar--%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

      <html:form method="post" action="/catpreciodemedidores.do">
        <%-- estas tres variable escondidas NO SE DEBEN DE MOVER!!!--%>
        <html:hidden property="axn"/>
        <html:hidden property="j2p"/>
        <html:hidden property="pgs"/>
        <!--aqui empiezan los filtros-->
  <!DOCTYPE html>
  <div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="meterprice.title"/></strong></h2>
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
          <span><bean:message key="meterprice.concepto"/></span>
          <html:select property="conId" styleClass="input" style="width:100%">
          <html:options collection="conId.FIND" property="conId" labelProperty="conDescription"/></html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="meterprice.types"/></span>
          <html:select property="mtypId" styleClass="input" style="width:100%">
          <html:options collection="mtypId.FIND" property="mtypId" labelProperty="mtypDescription"/></html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="meterprice.diameter"/></span>
          <html:select property="dmtId" styleClass="input" style="width:100%">
          <html:options collection="dmtId.FIND" property="dmtId" labelProperty="dmtDescription"/></html:select>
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
          <button  data-toggle="tooltip" title="Borrar"  class="boton" onclick="fBtnBorrar(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-trash"></span></button>
          <button  data-toggle="tooltip" title="Editar"  class="boton" onclick="fBtnEditar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-edit"></span></button>
        </div>
              <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                <thead>
                  <tr class="headerGrid">
                    <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                    <th><bean:message key="meterprice.concepto"/></th>
                    <th><bean:message key="meterprice.types"/></th>
                    <th><bean:message key="meterprice.diameter"/></th>
                  </tr>
                </thead>
                <%  boolean toogle = false; %>
                <tbody>
                  <logic:present name="tabla" scope="request">
                    <logic:iterate name="tabla" id="catmeterprice" type="com.tecmty.db.bean.CatMeterPriceVO">
                    <%  toogle = !toogle; %>
                      <tr class="tableResults<%=toogle?0:1%>">
                        <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                          <bean:write name="catmeterprice" property="pk"/></html:multibox></td>
                        <td><bean:write name="catmeterprice" property="conDescription"/></td>
                        <td><bean:write name="catmeterprice" property="mtypDescription"/></td>
                        <td><bean:write name="catmeterprice" property="dmtDescription"/></td>
                      </tr>
                    </logic:iterate>
                  </logic:present>
                </tbody>
              </table>
          </div>
        </div>
      </div>
    </div>
  </div><!--aqui terminan los resultados-->
<logic:present name="errorInsercion" scope="request" >
  <script type="text/javascript"> ALERTAGENERAL('<bean:write name="errorInsercion" />'); </script>
</logic:present>
<logic:present name="errorActualizacion" scope="request" >
  <script type="text/javascript"> ALERTAGENERAL('<bean:write name="errorActualizacion" />'); </script>
</logic:present>
</html:form>
