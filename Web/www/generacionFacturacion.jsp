<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/generacionFacturacion.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
		<!DOCTYPE html>
			<%-- <logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present> --%>
				
			<div class="col-sm-12 col-centered ">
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
							<span><bean:message key="lectures.subsistema"/></span>
							<html:select styleClass="input" property="subsistema" style="width:100%">
							<html:options collection="subsistemaGF" property="subId" labelProperty="subName"/></html:select>
						</div>
						<div class="form-group col-sm-4">
							<span><bean:message key="lectures.sector"/></span>
							<html:select styleClass="input" property="sector" style="width:100%">
							<html:options collection="sectoresGF" property="secId" labelProperty="secName"/></html:select>
						</div>
						<div class="form-group col-sm-4" align="right">
							<button style="margin-top: 20px"  data-toggle="tooltip" title="Generar Factura" name="botonGenera" class="botonGde" onclick="botonGenera.disabled='true';fBtnSubmit(this.form,'generaFact');">FACTURACION</button>
						</div>
      			<logic:present name="fueraPeriodo">
                   <script type="text/javascript">
                    ALERTAGENERAL('<bean:write name="fueraPeriodo"/>');
                    </script>
                </logic:present>
                <logic:present name="errorPeriodo">
                   <script type="text/javascript">
                    ALERTAGENERAL('<%=request.getAttribute("errorPeriodo")%>');
                    </script>
                </logic:present>
	            <logic:present name="finalizado">
	                  <script type="text/javascript">
	            	 ALERTAGENERAL('<bean:write name="finalizado"/>');
	            	</script>
	            </logic:present>
             <logic:present name="rfcVacio">
             <script type="text/javascript">
             bootbox.dialog({
         	    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
         	    message : "<h5 class='text-center'><strong> <bean:write name='rfcVacio'/> </strong></h5>",
         	    buttons : {
         	    	confirm: {
         	            label: "Aceptar",
         	           className: 'bootbox-close-button principal',
         	            callback: function(result){
         	            	 if (result) {
         	            		document.forms[0].axn.value = 'generaFact2';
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
                 /*  var aut = confirm('<bean:write name="rfcVacio"/>');
                    if(aut){
			document.forms[0].axn.value = 'generaFact2';
			document.forms[0].submit();
		} */
             </script>
             </logic:present>
            <%-- <logic:present name="alerta">
                   <script type="text/javascript">
                    var aut = confirm('<bean:write name="alerta"/>');
		if(aut){
			document.forms[0].axn.value = 'generaFact';
			document.forms[0].submit();
		}
                    </script>
                  </logic:present>--%>
                  </div>
             </div>
            </div>
         </html:form>	