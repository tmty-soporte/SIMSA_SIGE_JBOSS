<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
    <html:form method="post" action="/quejas">
    <html:hidden property="axn"/>
    <html:hidden property="j2p"/>
    <html:hidden property="pgs"/>
    <html:hidden property="visitHour4e"/>
    <html:hidden property="accIdAclaraciones"/>
    <html:hidden property="accId"/>
    <!--aqui empiezan los filtros-->
    <script type="text/javascript">
      var band = false;
      function fAlerta(alerta){
        ALERTAGENERAL(alerta);
      }
    </script>
    <!DOCTYPE html>
      <logic:present name="alertaInsercion" scope="request">
      <script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
      </logic:present>
      <div class="col-sm-12 col-centered">
        <h2 class="text-center"><strong><bean:message key="quejas.capturaQuejas"/></strong></h2>
      </div>
      <logic:notPresent name="busquedaAccount" scope="request">
      <jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.ComplaintsVO" scope="request"/>
      </logic:notPresent>
      <div class="col-sm-12 col-centered">
        <div class="box box-default">
          <div class="box-header width-border">
          </div>
          <div class="box-body">
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.cuenta"/></span>
              <div class="input-group col-sm-12" style="width: 100%">
                <div class="input-group" style="width: 100%">
                  <html:text styleClass="input" maxlength="15"  property="accId4e" onkeyup="fdeshabilitaAlta(this.form)" onkeypress="return onEnter(event, this.form,this.name);"  style="width:90%; "/>
                  <button  data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;"/>
                  <span class="fa fa-search"/>
                </div>
              </div>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.quejoso"/></span>
              <html:text styleClass="input"  property="caller4e"  maxlength="50" size="50%" style="width:100%" />
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.direccion"/></span>
              <html:text styleClass="input"  property="address4e" maxlength="100" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.entreCalles"/></span>
              <html:text styleClass="input"  property="streetsBetween4e" maxlength="80" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.visitar"/></span><br>
              <div class="form-group col-sm-6" style="padding: initial;">
                <div class="input-group date datetimepicker1" style="width:100%;">
                  <html:text style="height: 25px;text-align: left;" styleClass="input-sm form-control fStart1" property="visitDate4e" readonly="true"/>
		<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                </div>
              </div>
              <div class="input-group date timepicker1" align="left" style="width:50%">
                 <html:text styleId="hhmm1" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                          
                <html:text styleClass="input" styleId="hora1" property="hora4e" maxlength="2" style="width:20%" onkeypress="soloNumeros(event);" onblur="fValidaHora(this.form,this.name);"/><p id="2p">:</p>
                <html:text styleClass="input" styleId="minuto1" property="minuto4e" maxlength="2" style="width:20%;" onkeypress="soloNumeros(event);" onblur="fValidaMinuto(this.form,this.name);"/>
                <html:select property="amPm4e" styleId="ampm" styleClass="input" style="width:45%">
                <html:options collection="quejas.AmPm" property="key" labelProperty="value"/></html:select>
              </div>
            </div>
            <div class="form-group col-sm-8">
              <span><bean:message key="quejas.descripcion"/></span>
              <html:textarea  property="description4e"  styleClass="input" rows="4"/>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.tipoLlamada"/></span>
              <html:select property="ctId4e" styleClass="input" style="width:100%" onchange="fDoGet('getSelect.do?axn=getCatComplaintType&trg=cmptId4e&ctId4e='+this.value);band=true;">
              <html:options collection="comboTipoLlamada" property="ctId" labelProperty="ctDescription"/></html:select>
              <html:select property="cmptId4e" styleClass="input" style="width:100%;margin-bottom: 5px;margin-top: 5px;" onfocus="if(band){fDoGet('getSelect.do?axn=getCatComplaintType2&trg=cmpt2Id4e&ctId4e='+this.form.ctId4e.value+'&cmptId4e='+this.value);band = false;}" onchange="fDoGet('getSelect.do?axn=getCatComplaintType2&trg=cmpt2Id4e&ctId4e='+this.form.ctId4e.value+'&cmptId4e='+this.value)">
              <html:options collection="comboTipoQueja1" property="cmptId" labelProperty="cmptDescription"/></html:select>
              <logic:present name="comboTipoQueja2" scope="request">
                <html:select property="cmpt2Id4e" styleClass="input" style="width:100%">
                <html:options collection="comboTipoQueja2" property="cmpt2Id" labelProperty="cmpt2Description"/></html:select>
              </logic:present>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.queja"/></span>
              <html:checkbox property="level4e" value="1"/>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.departamento"/></span>
              <html:select property="deptId4e" styleClass="input" style="width:100%">
              <html:options collection="departamentos.Quejas" property="deptId" labelProperty="deptName"/></html:select>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.tecnico"/></span>
              <html:select styleClass="input" property="tchnId4e" style="width:100%"><html:options collection="tecnicos.EDIT" property="tchnId"labelProperty="name"/></html:select>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.titular"/></span>
              <html:text name="busquedaAccount" property="cliente" style="width:100%"/>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="quejas.direccion"/></span>
              <html:text name="busquedaAccount" property="direccion" style="width:100%"/>
            </div>
            <div class="form-group col-sm-12" align="right">
              <logic:equal name="quejas.cuentaExistente" value="OK">
                <button data-toggle="tooltip" title="Guardar"  name="botonGuardar" class="boton" onclick="return valCampos(this.form,1);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                  <span class="glyphicon glyphicon-floppy-disk"></span>
                </button>
              </logic:equal>
              <logic:notEqual name="quejas.cuentaExistente" value="OK">
                <button data-toggle="tooltip" title="Seleccione Cuenta"  name="botonGuardar" class="boton" disabled>
                  <span class="glyphicon glyphicon-ban-circle"></span></button>
              </logic:notEqual>
              <logic:present name="cancelar" scope="session">
                  <button data-toggle="tooltip" title="Cancelar"  class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-remove"></span></button>
              </logic:present>
              <logic:present name="backToAclarations" scope="session">
                <button data-toggle="tooltip" title="Atras"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnRegresaAclaracionesAccount(this.form)">
                  <span class="glyphicon glyphicon-arrow-left"></span>
                </button>
              </logic:present>
            </div>
          </div>
        </div>
      </div>
      <logic:present name="quejas.quejaserror" scope="request">
      </logic:present>
</html:form>
   