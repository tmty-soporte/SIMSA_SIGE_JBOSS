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
<html:form method="post" action="/catrates.do">
<%-- estas tres variable escondidas NO SE DEBEN DE MOVER!!! --%>
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>
<div class="col-sm-12 col-centered ">
  <h2 class="text-center"><strong><bean:message key="catrates.title"/></strong></h2>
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
        <span><bean:message key="catrates.name"/></span>
        <html:text style="width:100%" styleClass="input" property="descripcion"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="catrates.status"/></span>
        <html:select property="status" styleClass="input" style="width:100%">
        <html:options collection="catrates.status" property="key" labelProperty="value"/></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="catrates.juridico"/></span>
        <html:text style="width:100%" maxlength="3" styleClass="input" property="monthsJuridico"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="catrates.porcentajeRecargos"/></span>
        <html:text style="width:100%" maxlength="4" styleClass="input" property="porcentajeRecargos"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="catrates.ivaPorcentajeRecargos"/></span>
        <html:text style="width:100%" maxlength="4" styleClass="input" property="ivaPorcentajeRecargos"/>
      </div>
      <div class="form-group col-sm-4">
        <span><bean:message key="catrates.tarifaAplicableCuenta"/></span>
        <html:select property="tarifaAplicableCuenta" styleClass="input" style="width:100%">
        <html:options collection="catrates.aplicableCuenta" property="key" labelProperty="value"/></html:select>
      </div>
      <div class="form-group col-sm-4">
        <span>Tipo de Facturacion</span>
        <html:select styleClass="input" property="billingTypeId" style="width:100%">
        <html:options collection="catrates.facturacion" property="billingTypeId" labelProperty="billingTypeDescription"/></html:select>
      </div>
      <div class="form-group col-sm-12" align="right">
        <button  data-toggle="tooltip" title="Buscar" class="boton" onclick="return validaBusqueda(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
        <button  data-toggle="tooltip" title="Borrar"  class="boton" onclick="return fBtnBorrar(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
          <span class="glyphicon glyphicon-trash"></span></button>
          <button  data-toggle="tooltip" title="Editar"  class="boton" onclick="fEditar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-edit"></span></button>
          </div>
          <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
            <thead>
              <tr class="headerGrid">
                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="catrates.id"/></th>
                <th><bean:message key="catrates.name"/></th>
                <th><bean:message key="rango.billingTypeDescription"/></th>
                <th><bean:message key="catrates.status"/></th>
                <th><bean:message key="catrates.juridico2"/></th>
                <th><bean:message key="catrates.porcentajeRecargos"/></th>
                <th><bean:message key="catrates.ivaPorcentajeRecargos"/></th>
                <th><bean:message key="catrates.tarifaAplicableCuenta"/></th>
                <th><bean:message key="catrates.tarifaFactCorr"/></th>
              </tr>
            </thead>
            <%  boolean toogle = false;%>
            <tbody>
              <logic:present name="tabla" scope="request">
              <logic:iterate name="tabla" id="aplicaciones" type="com.tecmty.db.bean.CatRatesVO">
              <%  toogle = !toogle;%>
              <tr class="tableResults<%=toogle?0:1%>">
                <td><html:multibox property="cbId"onclick="checkIt(this.form.cbAll,this.checked);">
                  <bean:write name="aplicaciones" property="pk"/></html:multibox></td>
                  <td><bean:write name="aplicaciones" property="rteId"/></td>
                  <td><bean:write name="aplicaciones" property="rteDescription"/></td>
                  <td><bean:write name="aplicaciones" property="billingTypeDescription"/></td>
                  <td><bean:write name="aplicaciones" property="rteStatus"/></td>
                  <td><bean:write name="aplicaciones" property="rteJuridicMonths"/></td>
                  <td><bean:write name="aplicaciones" property="rtePercentFEE"/></td>
                  <td><bean:write name="aplicaciones" property="rtePercentFEETax"/></td>
                  <td><bean:write name="aplicaciones" property="rteAccFlag"/></td>
                  <td><bean:write name="aplicaciones" property="rteCorrectionFactor"/></td>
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