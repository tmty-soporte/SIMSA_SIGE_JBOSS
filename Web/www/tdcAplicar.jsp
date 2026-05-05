<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->
    <html:form method="post" action="/tdcTarjetaCredito.do">
        <html:hidden property="axn"/>
        <html:hidden property="j2p"/>
        <html:hidden property="pgs"/>
        <html:hidden property="archivo"/>
       <div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="tdcPagAut.aplicar"/></strong></h2>
            </div> 
	        <div class="col-sm-12 col-centered ">
	        	<div class="box box-default">
					<div class="box-header with-border" >
						<h3 class="box-title"></h3>
						<div class="box-tools pull-right">
							<div>
							</div>
						</div>
					</div>
					<div class="box-body"  >
						<div class="form-group col-sm-12" align="center">
                                                <div class="form-group col-sm-12">
                                                <span><bean:message key="tdcPagAut.banco"/>:</span>
                               <html:select styleClass="input" property="bankId" style="width:15.5em">
                                   <html:options collection="tdcGeneracion.BANKID" property="bankId" labelProperty="bankDescription"/>
                               </html:select>
                               </div>
                               <div class="form-group col-sm-12">
                                <button name="btnIniciar" onclick="cargarArchivo(document.forms[0]);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Buscar archivos">
                                <span class="glyphicon glyphicon-cog"></span>
                                </button>
                                </div>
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
						}
                        %>
                  <div class="table-responsive">      
                            <!--aqui empieza el grid de resultados-->
                                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="50%"  id="gridTable" align="center">
                                	<thead>
                                    	<tr class="headerGrid" align="center"><th><bean:message key="tdcPagAut.archivos"/></th></tr> 
                                   	</thead>
									<%	boolean toogle = false;
									%>
									<tbody>
	                                    <logic:present name="tabla" scope="request">
		                                    <logic:iterate name="tabla"  id="archivos">
		                                    <%toogle = !toogle;%>
		                                    <tr class="tableResults<%=toogle?0:1%>">
		                                        <td><a href="" onclick="fdespliega(document.forms[0],'<bean:write name='archivos'/>'); return false;"><bean:write name="archivos"/></a></td>
		                                    </tr>
		                                    </logic:iterate>
	                                    </logic:present>
	                                 </tbody>
                                </table>
                                        <!--aqui termina el grid de resultados-->
                                      <div align="center" class="error"><html:errors property="mensajeDeError"/></div>
                          </div> 
					<!--  </div>-->
					<!--aqui termina el grid de resultados-->
					   
					                                 
					
					
                 </div>
                 </div>
                 </div>
				</div>					
                         
                                                                       <!--aqui termina el grid de resultados-->
                            
    </html:form>
