<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/consecutivoFacturas.do">
   <html:hidden property="axn"/>
   <html:hidden property="j2p"/>
   <html:hidden property="pgs"/>
   <html:hidden property="pdf" styleId="pdf" value="2"/>
   <SCRIPT> 
      var cuenta
   </SCRIPT> 

<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="conseFacts.Title"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered">
   <div class="box box-default">
      <div class="box-header with-border">
         <h3 class="box-title"></h3>
         <div class="box-tools pull-rigth">
            <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
               <i class="fa fa-minus"></i>
            </button>
         </div>
      </div>

      <div class="box-body">
         <div class="form-group col-sm-6">
            <span><bean:message key="conseFacts.Periodo"/>:</span>
            <html:select styleClass="input" styleId="prp" property="periodo" style="width:100%">
               <html:options collection="conseFacts.Periodos" property="key" labelProperty="value"/>
            </html:select>
         </div>
         <div class="form-group col-sm-6">
            <span><bean:message key="conseFacts.Tarifa"/>:</span>
            <html:select style="width:100%" styleId="trf" styleClass="input" property="tarifa">
               <html:options collection="conseFacts.Tarifa" property="key" labelProperty="value" />
            </html:select>
         </div>
         <div class="form-group col-sm-12" align="right">
            <button class="boton" id="btn" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(validaImprimir(this.form))fBtnSubmit(this.form,'self.find'); return false;" data-toggle="tooltip" title="Imprimir"><span class="glyphicon glyphicon-print"></span></button>
         </div>
      </div>
   </div>
</div>
</html:form>