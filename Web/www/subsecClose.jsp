<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/subsecClose.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="subId4e"/>
            <html:hidden property="secId4e"/>
            <html:hidden property="sxsBillPeriod4e"/>
            <!DOCTYPE html>

			<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>
			
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="lectures.cierrePeriodos"/></strong></h2>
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
			<logic:notPresent name="subroute">
				<div class="form-group col-sm-4">
					<span><bean:message key="subsec.subsistema"/></span>
					<html:select style="width:100%" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" property="subId">
					<html:options  collection="subsistemaSC" property="subId" labelProperty="subName"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="subsec.sector"/></span>
                      <html:select style="width:100%" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" property="secId">
                      <html:options collection="sectoresSC" property="secId" labelProperty="secName"/></html:select>
				</div>
                    <logic:present name="routeDue" scope="session">
                        <div class="form-group col-sm-4">
                            <html:select styleClass="input" property="dueRoute" style="width:100%">
                                <html:options collection="routeDue" property="key" labelProperty="value"/>
                            </html:select>
                        </div>
                    </logic:present>
                </logic:notPresent>
                <logic:present name="subroute">
					<div class="form-group col-sm-4">
                          <span><bean:message key="subsec.subsistema"/></span>
                          <html:select style="width:100%" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" property="subId">
                          <html:options collection="subsistemaSC" property="subId" labelProperty="subName"/></html:select>
					</div>
                    <div class="form-group col-sm-4">
                          <span><bean:message key="subsec.sector"/></span>
                          <html:select style="width:100%" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" property="secId">
                          <html:options collection="sectoresSC" property="secId" labelProperty="secName"/></html:select>
					</div>
                        <logic:present name="routeDue" scope="session">
                            <div class="form-group col-sm-4" align="left">
                                <html:select  style="width:100%" 	styleClass="input" property="dueRoute">
                                    <html:options collection="routeDue" property="key" labelProperty="value"/>
                                </html:select>
                            </div>
                        </logic:present>
                </logic:present>
              <div class="form-group col-sm-12" align="right">
                  <button data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnSubmit(this.form,'findSubSec');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                <span class="glyphicon glyphicon-cog"></span></button>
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
                                     <div class="table-responsive">           
								<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
				<thead>
                    <tr class="headerGrid">
                      <th>
                        <bean:message key="subsec.subsistema"/>
                      </th>
                      <th>
                        <bean:message key="subsec.sector"/>
                      </th>
                      <th >
                        <bean:message key="subsec.status"/>
                      </th>
                      <th>&nbsp;</th>
                      
                    </tr>
               </thead>
                    <%	boolean toogle = false; %>
               <tbody>
                    <logic:present name="tabla" scope="request">
                      <logic:iterate name="tabla" id="subsec" type="com.tecmty.db.bean.SubSecVO">
                        <%	toogle = !toogle; %>
                        <tr class="tableResults<%=toogle?0:1%>">
                        <td ><bean:write name="subsec" property="subName"/></td>
                        <td ><bean:write name="subsec" property="secName"/></td>
                        <td><bean:write name="subsec" property="billPeriod"/></td>
                       	<logic:equal value="<%=com.tecmty.Constants.EMITIR_FACTURACION%>" name="subsec" property="billPeriod">
                       	<td>
                       		<button name="btn_<bean:write name='subsec' property='subId'/>_<bean:write name='subsec' property='secId'/>" class="botonGde"  onclick="btn_<bean:write name='subsec' property='subId'/>_<bean:write name='subsec' property='secId'/>.disabled='true';cerrarPeriodoEF(this.form,<bean:write name="subsec" property="subId"/>,<bean:write name="subsec" property="secId"/>,'<bean:write name="subsec" property="billPeriod"/>');return false;">CERRAR</button>
                       	</td> 
                       	</logic:equal>
                       	<logic:notEqual value="<%=com.tecmty.Constants.EMITIR_FACTURACION%>" name="subsec" property="billPeriod">
                       		<td><button name="btn_<bean:write name='subsec' property='subId'/>_<bean:write name='subsec' property='secId'/>" class="botonGde" onclick="btn_<bean:write name='subsec' property='subId'/>_<bean:write name='subsec' property='secId'/>.disabled='true';cerrarPeriodo(this.form,<bean:write name="subsec" property="subId"/>,<bean:write name="subsec" property="secId"/>,'<bean:write name="subsec" property="billPeriod"/>');return false;">CERRAR</button></td>
                       	</logic:notEqual>
                        </tr>
                      </logic:iterate>
                    </logic:present>
               </tbody>
                  </table>
                  </div>
                  <!--aqui termina el grid de resultados-->
                </div>
			</div>
		</div>
	</div>
            <logic:present name="imposibleCerrar">
                   <script type="text/javascript">
                    ALERTAGENERAL('<bean:write name="imposibleCerrar"/>');
                    </script>
            </logic:present>
             <logic:present name="errorCode">
                   <script type="text/javascript">
                    ALERTAGENERAL('Código de error: '+'<bean:write name="errorCode"/>'+'<br>Comuniquese con el administrador del sistema.');
                    </script>
            </logic:present>
             <logic:present name="statusCode">
                   <script type="text/javascript">
                    ALERTAGENERAL('Estatus:<br>'+'<bean:write name="statusCode"/>');
                    </script>
            </logic:present>
            <logic:present name="cuentasSinLectura">
                   <script type="text/javascript">
                   	  let b = this.form;
                   	  console.log(b);
                   	  console.log(this);
             	      var dialog = bootbox.dialog({
                	    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
                	    message : "<h5 class='text-center'><strong> <bean:write name='cuentasSinLectura'/> <br>Si decide continuar se generaran las lecturas de estas cuentas con valor cero.<br>Este proceso puede demorar un poco. </strong></h5>",
                	    buttons : {
                	    	confirm: {
                	            label: "Aceptar",
                	            className: 'confirmAa bootbox-close-button principal',
                	            callback: function(result){
                    	        	console.log("you clicked on Aceptar, result variable is: " + result);
                	            	 if (result) {
                    	            	 console.log("Initial form value: " + document.forms[0].axn.value);
                    	            	 console.log("Document: " + document);
                	            		 document.forms[0].axn.value = 'insertLect';
										 //alert("Script should be stopped until confirmed, aka no submit");
										 console.log("Changed form value: " + document.forms[0].axn.value);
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
               	   var test = dialog.find("confirmAa");
               	   console.log(test);
               	   test.preventDefault();
                	   

			           /*var x = confirm('<bean:write name="cuentasSinLectura"/>'+'<br>Si decide continuar se generaran las lecturas de estas cuentas con valor cero.<br>Este proceso puede demorar un poco.');
					   if(x){
						   console.log("you found confirm!");
						  document.forms[0].axn.value = 'insertLect';
						  alert("Going to submit, patience padawan");
						  document.forms[0].submit();
					   } */
					   
						/* var x = confirm('<bean:write name="cuentasSinLectura"/>'+'\n\nSi decide continuar se generaran las lecturas de estas cuentas con valor cero.\nEste proceso puede demorar un poco.');		
						if(x){
							
						    console.log(document.forms); 
						    console.log(document.forms[0]);
						    console.log(document.forms[0].axn.value);
						    alert("confirm was submitted")
						    document.forms[0].axn.value = 'insertLect';
						    document.forms[0].submit();		
						} */

                  </script>
                </logic:present>
            <!--aqui terminan los resultados-->
          </html:form>

