<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

				<html:form method="post" action="/reporteCorteCajera.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
			<script type="text/javascript">
				function fAlerta(alerta){
					ALERTAGENERAL(alerta);
				}
			</script>
			
			<!DOCTYPE html>
			<!--aqui empiezan los filtros-->
			
			<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>


			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="reporteCorteCajera.titulo"/></strong></h2>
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
					 				<span><bean:message key="reporteCorteCajera.nombreCajera" /></span>
										<html:select styleClass="input" property="cdskId" style="width:100%">
		                                 <html:options collection="cajera.CDSKID" property="cdskId" labelProperty="usuario"/>
		                             </html:select>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="reporteCorteCajera.fechaCorte"/></span>
									<div class="input-group date" id="datepicker1" style="width:100%">
										<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaCorte"/>
										<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
									</div>
								</div>
								
								<div class="form-group col-sm-12" align="right">
		                   		<button data-toggle="tooltip" title="Buscar"  name="botBuscar" style="margin-top: 20px;"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fCortesCajeras(this.form);" data-placement="bottom">
		                              <span class="glyphicon glyphicon-cog"></span>
		                        </button>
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
								<!--aqui empieza el grid de resultados-->
								<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
									<thead>
										<tr>
                                            <th><bean:message key="reporteCorteCajera.fechaCorte"/></th>
                                            <th><bean:message key="reporteCorteCajera.numeroCaja"/></th>
                                            <th><bean:message key="reporteCorteCajera.nombreCajera"/></th>
                                       </tr>
									</thead>
										<%	boolean toogle = false;
										%>
									<tbody>
                                        <logic:present name="tabla" scope="request">
                                            <logic:iterate name="tabla" id="hisCashDeskVO" type="com.tecmty.db.bean.HisCashDeskVO">
                                                <%
                                                    toogle = !toogle;
                                                %>
                                                <tr class="tableResults<%=toogle?0:1%>">
                                                    <td>
                                                        <a href="reporteCorteCajera.do?axn=showreportcaratula&pk=<%=hisCashDeskVO.getPk()%>" title="Ejecutar Reporte Corte Caja Caratula" target="_blank">
                                                            <bean:write name="hisCashDeskVO" property="hcdskDate" formatKey="domiciliacion.fomatofecha2"/>
                                                        </a>
                                                    </td>
                                                    <td>
                                                       <a href="reporteCorteCajera.do?axn=showreport&pk=<%=hisCashDeskVO.getPk()%>" title="Ejecutar Reporte Corte Caja Detallado" target="_blank">
                                                          <bean:write name="hisCashDeskVO" property="cdskId"/>
                                                       </a>
                                                    </td>
                                                    <td>
                                                        <bean:write name="hisCashDeskVO" property="usuario"/>
                                                    </td>
                                                </tr>
                                            </logic:iterate>
                                        </logic:present>
                                      </tbody>
                                    </table>
                                   <!--aqui termina el grid de resultados-->
							</div>
						</div>
					</div>
				</div>
</html:form>