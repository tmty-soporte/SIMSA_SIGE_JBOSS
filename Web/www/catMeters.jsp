<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/catMeters.do" >
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>
			
			
			<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>
			
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="medidor.title"/></strong></h2>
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
									<span><bean:message key="medidor.NoSerie"/></span>
									<html:text maxlength="20" styleClass="input" style="width:100%" onblur="fcambiaMayuscula(metId)" property="metId"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidor.marca"/></span><br>
									<html:select property="mbrId" styleClass="input" style="width:100%">
										<html:options collection="marca.FIND" property="mbrId" labelProperty="mbrDescription" />
									</html:select>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidor.diametro"/></span>
									<html:select property="dmtId" styleClass="input" style="width:100%">
										<html:options collection="diametro.FIND" property="dmtId" labelProperty="dmtDescription"/>
									</html:select>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidor.factura"/></span>
									<html:text property="metInvoice"  styleClass="input" style="width:100%"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidor.fechaEmision"/></span>
									<div class="input-group date datetimepicker" style="width:100%">
										<html:text onclick="fLimpiarFecha(this.form, 'metInvoiceDate');" style="height: 25px; width:100%" styleId="metInvoiceDate" styleClass="input-sm form-control" property="metInvoiceDate" readonly="true"/>
									  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
									</div>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidor.estatus"/></span>
									<html:select property="mtsId" styleClass="input" style="width:100%">
										<html:options collection="status.FIND" property="mtsId" style="width:98%" labelProperty="mtsDescription"/>
									</html:select>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidor.orden"/></span>
									<html:text property="metPo" maxlength="11" style="width:100%" styleClass="input"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidior.tipoMedidor"/></span>
									<html:select property="mtypId" styleClass="input" style="width:100%">
										<html:options collection="tipoMedidor.FIND" property="mtypId" style="width:98%" labelProperty="mtypDescription"/>
									</html:select>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="medidor.topeMaximo"/></span>
									<html:text style="width:100%" maxlength="11" property="metCapMax" styleClass="input"/>
								</div>
								<div class="form-group col-sm-12" align="right">
									<button data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnValBuscarMedidor(this.form);return false;">
									<span class="glyphicon glyphicon-cog"></span></button>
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
	                        <div class="form-group col-sm-4">
	                        	<button data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAlta(this.form); return false;">
										<span class="glyphicon glyphicon-plus"></span></button>
								<button data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fBtnBorrarMedidor(this.form); return false;">
										<span class="glyphicon glyphicon-trash"></span></button>
	                        </div>
	                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
									<thead>
									<tr class="headerGrid">
										<th>
											<input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/>
										</th>
										<th><bean:message key="medidor.NoSerie"/></th>
										<th><bean:message key="medidor.marca"/></th>
										<th><bean:message key="medidor.diametro"/></th>
										<th><bean:message key="medidor.factura"/></th>
										<th><bean:message key="medidor.estatus"/></th>
										<th><bean:message key="medidor.orden"/></th>
										<th><bean:message key="medidor.fechaEmision"/></th>
										<th><bean:message key="medidor.comentarios"/></th>
										<th><bean:message key="medidior.tipoMedidor"/></th>
										<th><bean:message key="medidor.topeMaximo"/></th>
									</tr>
									</thead>
							<%
								boolean toogle = false;
							%>
							<tbody>
							<logic:present name="tabla" scope="request">
								<logic:iterate name="tabla" id="medidor" type="com.tecmty.db.bean.CatMetersVO">
									<%
										toogle = !toogle;
									%>
									<tr class="tableResults<%=toogle?0:1%>">
										<td align="center">
											<html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
												<bean:write name="medidor" property="pk"/>
											</html:multibox>
										</td>
										<td>
											<a href="catMeters.do?axn=self.edit&metId=<bean:write name="medidor" property="metId"/>&mbrId=<%=medidor.getMbrId()%>">
												<bean:write name="medidor" property="metId"/>
											</a>
										</td>
										<td><bean:write name="medidor" property="mbrDescription"/></td>
										<td><bean:write name="medidor" property="dmtDescription"/></td>
										<td><bean:write name="medidor" property="metInvoice"/></td>
										<td><bean:write name="medidor" property="mtsDescription"/></td>
										<td><bean:write name="medidor" property="metPo"/></td>
										<td><bean:write name="medidor" property="metInvoiceDateString"/></td>
										<td><bean:write name="medidor" property="metComments"/></td>
										<td><bean:write name="medidor" property="mtypDescription"/></td>
										<td><bean:write name="medidor" property="metCapMax"/></td>
									</tr>
								</logic:iterate>
							</logic:present>
							</tbody>
							
						</table>
						<logic:present name="credito.creditoerror" scope="request">
							<div align="center" class="error"><html:errors property="credito.creditoerror"/></div>
						</logic:present>
                                                        </div>
						</div>
					</div>
				</div>
			</div>
</html:form>