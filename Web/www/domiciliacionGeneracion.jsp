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
<html:form method="post" action="/domiciliacion.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>
<logic:present name="alertaInsercion" scope="request">
<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
</logic:present>

<div class="col-sm-12 col-centered ">
 <h2 class="text-center"><strong><bean:message key="domiciliacion.generacion"/></strong></h2>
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
    <span><bean:message key="domiciliacion.subsistema"/></span>
    <logic:notEqual value="Generar" name="generacionFace">
    <html:select styleClass="input" property="subId" style="width:100%">
    <html:options collection="domiciliacion.subsistema.SUBID" property="subId" labelProperty="subName"/>
    </html:select>
  </logic:notEqual>
  <logic:equal value="Generar" name="generacionFace">
  <bean:write name="subsistema" scope="session"/>
</logic:equal>
</div>

<div class="form-group col-sm-4">
  <span><bean:message key="domiciliacion.sector"/></span>
  <div class="input-daterange input-group" style="width:100%;">
    <logic:notEqual value="Generar" name="generacionFace">
    <html:select styleClass="input" property="secId" style="width:100%; text-align: left;">
    <html:options collection="domiciliacion.sectores.SECID" property="secId" labelProperty="secName"/>
    </html:select>
  </logic:notEqual>
  <logic:equal value="Generar" name="generacionFace">
  <bean:write name="sector" scope="session"/>
</logic:equal>

</div>
</div>


<div class="form-group col-sm-4">
 <span><bean:message key="domiciliacion.banco"/></span>
 <logic:notEqual value="Generar" name="generacionFace">
 <html:select styleClass="input" property="bankId" style="width:100%" onchange="fDoGet('getSelect.do?axn=getReceptorD&trg=bankIdr&bankId='+this.value);">
 <html:options collection="bancosGenera.BANKID" property="bankId"
 labelProperty="bankDescription"/></html:select> 
</logic:notEqual>
<logic:equal value="Generar" name="generacionFace">
<bean:write name="banco" scope="session"/>
</logic:equal>
</div>

<div class="form-group col-sm-4">
 <span><bean:message key="domiciliacion.bancoReceptor"/></span>
 <logic:notEqual value="Generar" name="generacionFace">
 <html:select styleClass="input" property="bankIdr" style="width:100%">
 <html:options collection="receptor" property="bankIdr"
 labelProperty="bankDescription"/>
 </html:select>  
</logic:notEqual>
<logic:equal value="Generar" name="generacionFace">
<bean:write name="bancoR" scope="session"/>
</logic:equal>
</div>

<div class="form-group col-sm-12" align="right">
  <logic:notEqual value="Generar" name="generacionFace">
  <button name="btnBuscar" onclick="fBuscar(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
    <span class="glyphicon glyphicon-cog"></span></button>
  </logic:notEqual>
</div>
</div>
</div>
</div>
<!--aqui terminan los filtros-->

<!--aqui empiezan los resultados-->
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
 }%>
 <div class="form-group col-sm-4">
  <logic:equal value="Generar" name="generacionFace">
  <button name="btnGenerar" onclick="fGenerar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"data-toggle="tooltip" title="Generar">
    <span class="glyphicon glyphicon-cog"></span></button>
  </logic:equal>
</div>

<logic:notEqual value="Resultado" name="generacionFace">
<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
 <thead>
  <tr class="headerGrid">
    <th><bean:message key="domiciliacion.cuenta"/></th>
    <th><bean:message key="domiciliacion.subsistema"/></th>
    <th width="8%"><bean:message key="domiciliacion.sector"/></th>
    <th width="20%"><bean:message key="domiciliacion.banco"/></th>
    <th><bean:message key="domiciliacion.consumo"/></th>
    <th><bean:message key="domiciliacion.limite"/></th>
    <th><bean:message key="domiciliacion.incidenciafactura"/></th>
    <th><bean:message key="domiciliacion.incidenciadomiciliar"/></th>
    <th width="10%"><bean:message key="domiciliacion.importe"/></th>
    <th><bean:message key="domiciliacion.fechaenvio"/></th>
    <th><bean:message key="domiciliacion.fechapago"/></th>
  </tr>
</thead>
<%
boolean toogle = false;
%>
<tbody>
  <logic:present name="tabla" scope="request">
  <logic:iterate name="tabla" id="DomGenVO" type="com.tecmty.db.bean.DomiciliacionGenVO">
  <%
  toogle = !toogle;
  %>
  <tr class="tableResults<%=toogle?0:1%>">
    <td><a href="domiciliacion.do?axn=delete&cuenta=<%=DomGenVO.getPk()%>"><bean:write name="DomGenVO" property="cuenta"/></a></td>
    <td><bean:write name="DomGenVO" property="subName"/></td>
    <td><bean:write name="DomGenVO" property="secName"/></td>
    <td><bean:write name="DomGenVO" property="bankDescription"/></td>
    <td><bean:write name="DomGenVO" property="consumo"/></td>
    <td><bean:write name="DomGenVO" property="tope"/></td>
    <td><bean:write name="DomGenVO" property="anomalia"/></td>
    <td><bean:write name="DomGenVO" property="incidenciadomiciliar"/></td>
    <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="DomGenVO" property="importe" /></fmt:formatNumber></td>
    <td><bean:write name="DomGenVO" property="fechaEnvio" formatKey="domiciliacion.fomatofecha"/></td>
    <td><bean:write name="DomGenVO" property="fechaLimite" formatKey="domiciliacion.fomatofecha"/></td>

  </tr>
</logic:iterate>
</logic:present>
</tbody>
</table>
</logic:notEqual>
<!--aqui termina el grid de resultados-->
<logic:equal value="Resultado" name="generacionFace">
<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
 <thead>
  <tr class="headerGrid">
    <th>
      <bean:message key="domiciliacion.totalcuentas"/>
    </th>
    <th>
      <bean:message key="domiciliacion.totalimporte"/>
    </th>
    <th>
      <bean:message key="domiciliacion.fechageneracion"/>
    </th>
    <th>
      <bean:message key="domiciliacion.nombrearchivo"/>
    </th>
  </tr>
</thead>
<tbody>
  <tr class="tableResults0">
    <td>
      <logic:present name="totalcuentas" scope="request">
      <bean:write name="totalcuentas" scope="request"/>
    </logic:present>
  </td>
  <td>
    <logic:present name="totalimporte" scope="request">
    <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalimporte" scope="request" /></fmt:formatNumber>
  </logic:present>
</td>
<td>
  <logic:present name="fechageneracion" scope="request">
  <bean:write name="fechageneracion" scope="request"/>
</logic:present>
</td>
<td>
  <logic:present name="nombrearchivo" scope="request">
  <bean:write name="nombrearchivo" scope="request"/>
</logic:present>
</td>
</tr>
</tbody>
</table>
</logic:equal>

</div>
</div>
</div>
</div>
<!--aqui terminan los resultados-->
</html:form>