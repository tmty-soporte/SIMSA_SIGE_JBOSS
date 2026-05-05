<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
  <html:form method="post" action="/juridico.do">
    <html:hidden property="axn"/>
        <html:hidden property="j2p"/>
        <html:hidden property="pgs"/>
        <html:hidden property="accId"/>
        <!--aqui empiezan los filtros-->
  <title>Reasignación de Despacho</title>
  <div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="juridico.titulo2"/></strong></h2>
    </div>
    <logic:present name="despacho" scope="request">
      <jsp:useBean id="despacho" class="com.tecmty.db.bean.LegalVO" scope="request"/>
    </logic:present>
    <div class="col-sm-12 col-centered ">
      <div class="box box-default">
      <div class="box-body"  onkeypress="return submitUser(event, document.forms[0])">
        <div class="form-group col-sm-4">
          <span><bean:message key="juridico.cuenta"/></span>
          <logic:notPresent name="No_edit" scope="request">
            <bean:write name="despacho" property="accId"/>
          </logic:notPresent>
          <logic:present name="No_edit" scope="request">
            <bean:message key="juridico.sinDespcho"/>
          </logic:present>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="juridico.actual"/></span>
          <bean:write name="despacho" property="ldeptDescription"/>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="juridico.nuevo"/></span>
          <html:select property="ldeptDescription" styleClass="input" style="width:100%">
          <html:options collection="juridico.despacho" property="key"  labelProperty="value"/></html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="juridico.motivo"/></span>
          <html:textarea property="motivo" styleClass="input"  rows="5"/>
        </div>
        <div class="form-group col-sm-12" align="right">
          <logic:notPresent name="No_edit" scope="request">
            <button  data-toggle="tooltip" title="Guardar" class="boton" onclick="if(fvalidaCampo(this.form)){fGuardarReasignacion(this.form)}; return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-floppy-disk"></span></button>
          </logic:notPresent>
          <button  data-toggle="tooltip" title="Cancelar" class="boton" onclick="window.close()" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
          <span class="glyphicon glyphicon-remove"></span></button>
        </div>
        <div align="center" class="error"><html:errors property="errorBD"/></div>
      <!--aqui terminan los filtros-->
      </div>
    </div>
  </div>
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
</html:form>
<logic:present name="No_edit" scope="request">
  <script type="text/javascript"> ALERTAGENERAL('<bean:write name="No_edit"/>');</script>
</logic:present>
