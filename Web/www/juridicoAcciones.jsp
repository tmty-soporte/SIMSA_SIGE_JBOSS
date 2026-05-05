<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ taglib uri="http://java.sun.com/jstl/xml" prefix="x"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/juridico.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-xs-12 col-centered ">
  <h2 class="text-center"><strong><bean:message key="juridico.titulo"/></strong></h2>
</div>
<div class="col-xs-12 col-centered">
  <div class="box box-default">
    <div class="box-body">
      <logic:notPresent name="detalle" scope="request">
      <jsp:useBean id="detalle" class="com.tecmty.db.bean.LegalVO" scope="request"/>
    </logic:notPresent>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.cuenta"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <div style="width:100%"><bean:write name="detalle" property="accId"/></div>
      </div>
    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.titular"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <div style="width:100%"><bean:write name="detalle" property="nombre"/></div>
      </div>
    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.direccion"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <div style="width:100%"><bean:write name="detalle" property="direccion"/></div>
      </div>
    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.telefono"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <div style="width:100%"><bean:write name="detalle" property="telefono"/></div>
      </div>
    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.mesesade"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <div style="width:100%"><bean:write name="detalle" property="dueMonths"/></div>
      </div>
    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.saldo"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <div style="width:100%"><bean:write name="detalle" property="saldo"/></div>
      </div>
    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.creditoFiscal"/>:</span>
      </div>

    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.acciones"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <html:select styleClass="input" property="accion4e" style="width:100%">
        <html:options collection="juridico.cambiaAccion" property="key" labelProperty="value"/>
        </html:select>
      </div>
    </div>
    <div class="form-group col-xs-12" style="padding:  0;">
      <div class="form-group col-xs-4" >
        <span><bean:message key="juridico.comentarios"/>:</span>
      </div>
      <div class="form-group col-xs-8" >
        <html:textarea styleClass="input"  property="comments4e" rows="3" cols="53" style="width:100%" /> 
      </div>
    </div>
    <!--aqui va lo q borraste -->
    <div class="form-group col-xs-12" align="right" style="">
     <logic:notEmpty name="detalle" property="accId">
     <button name="botonGuardar" class="boton" onclick="actualizaAcciones(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
   </logic:notEmpty>
   <logic:empty name="detalle" property="accId"> 
   <button name="botonGuardar" class="boton" disabled ><span class="glyphicon glyphicon-floppy-disk"></span></button>
 </logic:empty>
 <button class="boton" onclick="window.close();" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
</div>
<logic:present name="error">
<script type="text/javascript">
 ALERTAGENERAL('<bean:write name="error"/>');
</script>
</logic:present>
<!--aqui terminan los filtros-->
<logic:present name="find" scope="request">
<script type="text/javascript">
  function fLoad(){
   document.forms.target = window.opener.name;
   window.opener.document.forms[0].axn.value = 'findLegal';
   window.opener.document.forms[0].submit();
   window.close();
 }
</script>
</logic:present>
</div>
</div>
</div>
</html:form>