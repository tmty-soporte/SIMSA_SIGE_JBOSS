<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<html:form method="post" action="/generarRutas.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="axnPager"/>

<!DOCTYPE html>


<logic:present name="alertaInsercion" scope="request">

<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>

</logic:present>

<div class="col-sm-12 col-centered ">
   <h2 class="text-center"><strong><bean:message key="generarutas.rutasLectura"/></strong></h2>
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

   <div class="box-body" align="left">
    <div class="form-group col-sm-4">
       <span><bean:message key="generarutas.subsistema"/></span>
       <html:select styleClass="input" property="subsistema" style="width: 100%;">
       <html:options collection="subsistemaGR" property="subId"
       labelProperty="subName"/></html:select>
   </div>
   <div class="form-group col-sm-4">
      <span> <bean:message key="generarutas.sector"/></span>
      <html:select styleClass="input" property="sector" style="width: 100%;">
      <html:options collection="sectoresGR" property="secId"
      labelProperty="secName"/></html:select>
  </div>
  <div class="form-group col-sm-4">
   <span> <bean:message key="generarutas.subRuta"/></span>
   <html:select styleClass="input" property="subRuta" style="width: 100%;">
   <html:options collection="subRutas" property="key"
   labelProperty="value"/></html:select>
</div>
<div class="form-group col-sm-12" align="right">
   <button class="boton" onclick="fBtnSubmit(this.form,'consulta')" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Buscar">
       <span class="glyphicon glyphicon-cog"></span></button>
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
     }%>
     <div class="form-group col-sm-12" align="left">
         <logic:equal value="2" name="mariaDB" scope="request"> </logic:equal>
         <logic:equal value="1" name="mariaDB" scope="request">
         <button name="transfer" class="boton" onmouseover="fActivo(this.firstChild)"
         onmouseout="fInactivo(this.firstChild)" onclick="fBtnTransfer(this.form);return false;" disabled title="Transferir Lecturas a Toma de Lecturas"><span class="fa fa-angle-double-up"></span>
     </button>
     <%
     UserSession userSession =  (UserSession) session.getAttribute("session.user");
     session.setAttribute("permisosGenRutas", userSession.getPermisos("generarRutas.do"));
     %>
     <!-- Fin de la consulta -->
     <logic:iterate id="permiso" name="permisosGenRutas">
     <logic:equal value="generarRutas.do:sincronizarMDB:generarRutas.todo" name="permiso">
     <button name="sincronizarMDB" class="boton" onmouseover="fActivo(this.firstChild)"
     onmouseout="fInactivo(this.firstChild)" onclick="fBtnSincronizarMDB(this.form);return false;" data-toggle="tooltip" title="Sincronizar Catálogos"><span class="glyphicon glyphicon-refresh"></span>
 </button>
</logic:equal>
</logic:iterate>
<!-- Fin transferir a toma de lecturas -->
</logic:equal>


<logic:equal value="0" name="mariaDB" scope="request">
<button  data-toggle="tooltip" title="Transferir Lecturas a Toma de Lecturas" name="transfer" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnTransfer(this.form);return false;">
    <span class="fa fa-angle-double-up"></span></button>
    <!-- Transferir a toma de lecturas (Sobre escribir) -->
    <!-- Consulta los permisos del usuario -->
    <%
    UserSession userSession =  (UserSession) session.getAttribute("session.user");
    session.setAttribute("permisosGenRutas", userSession.getPermisos("generarRutas.do"));
    %>
    <!-- Fin de la consulta -->
    <logic:iterate id="permiso" name="permisosGenRutas">
    <logic:equal value="generarRutas.do:sincronizarMDB:generarRutas.todo" name="permiso">
    <button data-toggle="tooltip" title="Sincronizar Catálogos" name="sincronizarMDB" class="boton" onmouseover="fActivo(this.firstChild)"
    onmouseout="fInactivo(this.firstChild)" onclick="fBtnSincronizarMDB(this.form);return false;" >
    <span class="glyphicon glyphicon-refresh"></span></button>
</logic:equal>
</logic:iterate>
<!-- Fin transferir a toma de lecturas -->
</logic:equal>
<button  data-toggle="tooltip" title="Generar Archivos" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form);return false;">
 <span class="glyphicon glyphicon-file"></span></button>
 <button  data-toggle="tooltip" title="Imprimir" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnImprimirSubRutas(this.form);return false;">
     <span class="glyphicon glyphicon-print"></span></button>
 </div>

 <div class="form-group col-sm-4">
    <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
       <div class="input-group" style="width:100%; ">
          <html:select styleClass="input" property="lecturista" style="visibility:hidden; width: 90%;">
          <html:options collection="lecturistas" property="key"
          labelProperty="value"/></html:select>
          <button  data-toggle="tooltip" title="Editar Lecturista" name="bLecturista" class="boton" style="visibility:hidden; width: 10%;" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fActualizarLecturista(this.form);return false;">
              <span class="fa fa-check-square-o"></span></button>
          </div>
      </div>
  </div>

  <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
     <thead>
        <tr class="headerGrid">
            <td>
                <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked);fVerificaActualizarLecturista(document.forms[0]);"/>
            </td>
            <td>
                <bean:message key="generarutas.subsistema"/>
            </td>
            <td>
                <bean:message key="generarutas.sector"/>
            </td>
            <td>
                <bean:message key="generarutas.subRuta"/>
            </td>
            <td>
                <bean:message key="generarutas.lecturista"/>
            </td>
            <td>
                <bean:message key="generarutas.rangoctas"/>
            </td>
            <td>
                <bean:message key="generarutas.numeroctas"/>
            </td>
        </tr>
    </thead>
    <%	boolean toogle = false; %>
    <tbody>
        <logic:present name="tabla" scope="request">
        <logic:iterate name="tabla" id="rutas" type="com.tecmty.db.bean.RutasVO">
        <%	toogle = !toogle; %>
        <tr class="tableResults<%=toogle?0:1%>">
          <td>
            <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);fVerificaActualizarLecturista(document.forms[0]);">
            <bean:write name="rutas" property="pk"/>
            </html:multibox>
        </td>
        <logic:equal value="0" name="rutas" property="faltanCuentas">
        <td>
            <bean:write name="rutas" property="subId"/>
        </td>
        <td>
            <bean:write name="rutas"
            property="routeId"/>
        </td>
    </logic:equal>
    <logic:greaterThan value="0" name="rutas" property="faltanCuentas">
    <td style="background:yellow;">
        <bean:write name="rutas" property="subId"/>
    </td>
    <td style="background:yellow;">
        <bean:write name="rutas"
        property="routeId"/>
    </td>
</logic:greaterThan>
<td>
    <bean:write name="rutas"
    property="subRouteId"/>
</td>
<td nowrap>
    <bean:write name="rutas"
    property="lecturista"/>
</td>
<td>
    <bean:write name="rutas"
    property="rango"/>
</td>
<td>
    <bean:write name="rutas"
    property="numCuentas"/>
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

<!--aqui termina el grid de resultados-->

<div align="center" class="error"><html:errors property="errorBD"/></div>
<logic:present name="finalizado">
<script type="text/javascript">
   ALERTAGENERAL('<bean:write name="finalizado"/>');
</script>
</logic:present>
<logic:present name="error">
<bean:message key="generarutas.error"/>
</logic:present>
<logic:present name="lecturesSummary">
<script type="text/javascript">
    bootbox.dialog({
      title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
      message : "<h5 class='text-center'><strong> <bean:write name='lecturesSummary'/> </strong></h5>",
      buttons : {
         confirm: {
          label: "Aceptar",
          className: 'bootbox-close-button principal',
          callback: function(result){
            if (result) {
                document.forms[0].axn.value = 'checkMariadb';
                document.forms[0].submit();
            }
        }
    },
    cancel: {
      label: "Cancelar",
      className: 'bootbox-close-button principal'

  }
}
});

</script>
</logic:present>
<logic:present name="lecturesMariadb">
<script type="text/javascript">
    bootbox.dialog({
      title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
      message : "<h5 class='text-center'><strong> <bean:write name='lecturesMariadb'/> </strong></h5>",
      buttons : {
         confirm: {
          label: "Aceptar",
          className: 'bootbox-close-button principal',
          callback: function(result){
            if (result) {
                document.forms[0].axn.value = 'transferFinal';
                document.forms[0].submit();
            }
        }
    },
    cancel: {
      label: "Cancelar",
      className: 'bootbox-close-button principal'

  }
}
});

</script>
</logic:present>

</html:form>
