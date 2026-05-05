<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<html:form method="post" action="/reporteSAT.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="anosH"/>
<html:hidden property="mesesH"/>
<html:hidden property="nameH"/>
<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="reporteSAT.subtitulo"/></strong></h2>
    </div>
    <div class="col-sm-12 col-centered ">
  		<div class="box box-default">
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" 
						title="Minimizar"><i class="fa fa-minus"></i>
					</button>
				<div>
			</div>
		</div>
	</div>
			<div class="box-body">
				<div class="form-group col-sm-4">
					<span><bean:message key="reporteSAT.ano"/></span>
					<html:select styleId="anio" style="width:100%" property="ano" styleClass="input" onchange="fDoGet('getSelect.do?axn=encuentraM&trg=mes&ano='+this.value);">
					<html:options collection="reporteSAT.ano" property="key" labelProperty="value"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="reporteSAT.mes"/></span>
					<html:select styleId="mes" style="width:100%" property="mes" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);">
					<html:options collection="reporteSAT.mes" property="mes" labelProperty="mesDesc"/></html:select>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button name="btnGenerar" onclick="fGenerar(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Generar"><i class="fa fa-cogs"></i></button>
				</div>
			</div>
		</div>
	</div>
    <!-- bootbox -->
<!-- <script src="bootbox/bootbox.min.js"></script> -->
<!--aqui terminan los filtros-->
<!--aqui terminan los resultados-->
<logic:present name="reporteDuplicado">
                  <script type="text/javascript">
                  bootbox.dialog({
          		    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
          		    message : "<h5 class='text-center'><strong>"+'<bean:write name="reporteDuplicado"/>'+"</strong></h5>",
          		    buttons : {
          		    	confirm: {
          		            label: "Aceptar",
          		            className: 'bootbox-close-button principal' ,
          		            callback: function(result){
          		            	 if (result) {
          		            		document.forms[0].axn.value = 'generaArchivo2';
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
                  /* var aut = confirm('<bean:write name="reporteDuplicado"/>');
                    if(aut){
			document.forms[0].axn.value = 'generaArchivo2';
			document.forms[0].submit();} */
		
             </script>
             </logic:present>

<logic:present name="reporteSatisfactorio">
                  <script type="text/javascript">
                  ALERTAGENERAL('<bean:write name="reporteSatisfactorio"/>');
                 </script>
             </logic:present>
</html:form>
