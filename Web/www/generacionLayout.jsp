<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>

<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/generacionLayout.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
  <h2 class="text-center"><strong><bean:message key="generacionlayout.title"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
  <div class="box box-default">
    <div class="box-header with-border" >
      <h3 class="box-title"></h3>
      <div class="box-tools pull-right">
        <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
      </div>
    </div>
    <div class="box-body">
      <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
          <span><bean:message key="generacionlayout.tipoLayout"/></span>
          <html:select property="tipoLayout" styleClass="input" style="width:100%">
          <html:options collection="genLayout.tipoLayout" property="key" labelProperty="value"/>
          </html:select>
        </div>
        <div class="form-group col-sm-4">
          <span style="width: 100%">Fecha:</span>
          <div class="input-group date datetimepicker1 col-sm-4" style="width: 100%">
            <span class="input-group-addon" style="font-size: 11px; width: 15%;background-color:white;"><bean:message key="generacionlayout.inicio"/></span>
            <html:text onclick="fLimpiarFecha(this.form, 'fechaInicial');" style="height: 25px;text-align: left;" styleClass="input-sm form-control" styleId="fechaInicial" property="fechaInicial" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
          </div>
        </div>
        <div class="form-group col-sm-4">
          <span style="float: left; width: 100%"><br></span>
          <div class="input-group date datetimepicker2 col-sm-4" style="width: 100%">
            <span class="input-group-addon" style="font-size: 11px; width: 15%; background-color:white;"><bean:message key="generacionlayout.fin"/></span>
            <html:text onclick="fLimpiarFecha(this.form, 'fechaFin');" style="height: 25px;text-align: left;" styleClass="input-sm form-control" styleId="fechaFin" property="fechaFin" readonly="true"/>
            <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
          </div>
        </div>
      </div>
      <div class="form-group col-sm-12" align="right">
        <button class="boton" name="btnEjec" onclick="fValidaEjecutar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Ejecutar">
          <span class="glyphicon glyphicon-cog"></span>
        </button>
      </div>
    </div>
  </div>
</div>


<logic:present name="success">
<script type="text/javascript">
 ALERTAGENERAL('Creación de Archivo layout Banorte terminado satisfactoriamente.');
</script>
</logic:present>
<logic:present name="sinClientes">
<script type="text/javascript">
 ALERTAGENERAL('No existen clientes nuevos.');
</script>
</logic:present>
</html:form>