<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
 <html:form method="post" action="/muestraRutasEntrega.do">
        <html:hidden property="axn"/>
        <html:hidden property="j2p"/>
        <html:hidden property="pgs"/>

            <!--aqui empiezan los filtros-->
			<div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="generarutas.rutasEntrega"/></strong></h2>
            </div> 
	        <div class="col-sm-12 col-centered ">
	        	<div class="box box-default">
					<div class="box-header with-border" >
						<h3 class="box-title"></h3>
						<div class="box-tools pull-right">
							<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
							<div>
							</div>
						</div>
					</div>
					<div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
						<div class="form-group col-sm-4">
                  			<span><bean:message key="generarutas.subsistema"/> :</span>
                			<html:select styleClass="input" property="subsistema" style="width:100%">
								<html:options collection="subsistemaMR" property="subId" labelProperty="subName"/>
                  			</html:select>
                  		</div>
                  		<div class="form-group col-sm-4">
                  			<span><bean:message key="generarutas.sector"/>:</span>
               				<html:select styleClass="input" property="sector" style="width:100%">
								<html:options collection="sectoresMR" property="secId" labelProperty="secName"/>
							</html:select>
                		</div>
                		<div class="form-group col-sm-12" align="right">
                  			<button class="boton" onclick="fBtnSubmit(this.form,'find')" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Buscar">
                  				<span class="glyphicon glyphicon-cog"></span>
                  			</button>
                  		</div>
               		</div>
               	</div>
           </div>
            <!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
<!--aqui empiezan los resultados-->
<div class="col-sm-12 col-centered ">
			<div class="box box-default">
				<div class="box-header with-border" >
					<div class="box-body">
					<!--aqui es donde va el boton de generar archivos de texto-->
		                 <%--       <table cellspacing="0" cellpadding="0">
		                            <tr>
		                                <td>
		                                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form);"><img src="img/botoneditar1.gif" border="0" alt="Editar"></button>
		                                                </td>
		                            </tr>
		                        </table> --%>
		<!--aqui termina la tabla donde va el boton de generar archivos-->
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
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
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
			                                    <bean:message key="generarutas.notificador"/>
			                                </td>
			                                <td>
			                                    <bean:message key="generarutas.rangoLocalizaciones"/>
			                                </td>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="rutas" type="com.tecmty.db.bean.DeliveryRoutesDO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                <td><bean:write name="rutas" property="subId"/></td>
										                          <td><bean:write name="rutas"
										                                        property="secId"/>
										                          </td>
										
										                          <td>
										                            <bean:write name="rutas"
										                                        property="subRouteId"/>
										                          </td>
										                          <td>
										                            <bean:write name="rutas"
										                                        property="notificador"/>
										                          </td>
										                          <td>
										                            <bean:write name="rutas"
										                                        property="rango"/>
										                          </td>
												             </tr>
												</logic:iterate>
												</logic:present>
										</tbody>
							</table>
					<!--  </div>-->
					<!--aqui termina el grid de resultados-->
					   
					                                 
					
		 </div>			
                 </div>
                 </div>
                 </div>
          </html:form>