<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>


<html:form method="post" action="/uuidStatus.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<div align="center" class="error"><html:errors property="errorBD"/></div>

<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="uuidStatus.title"/></strong></h2>
	</div> 
	<div class="col-sm-12 col-centered ">
		<div class="box box-default">
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
				<div></div>
				</div>
			</div>
			<div class="box-body" >
				<div>
					<div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.uuid"/>:</span><br>
							<html:text styleClass="input" property="uuId" styleId="input-custom" maxlength="36" style="width:100%"/>
					</div>
                                       <div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.account"/>:</span>
		                <html:text property="accId" styleClass="input" style="width:100%"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.folio"/>:</span>
		                <html:text property="folioId" styleClass="input" style="width:100%"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.status"/>:</span>
		             		<html:select property="cancelledStatus" styleClass="input" style="width:100%">
                				<html:options collection="cancelledStatus" property="key" labelProperty="value"/>
            				</html:select>
		            </div>
          			 <div class="form-group col-sm-4">
					      <span style="float: left; width: 100%;"><bean:message key="uuidStatus.dateAnswer"/>:</span>
					      <div class="input-group date datetimepicker1" style="width: 50%; float: left;">
					        <span class="input-group-addon" style="font-size: 11px;"><bean:message key="uuidStatus.inicial"/></span>
					        <html:text onclick="fLimpiarResponseDateI(this.form);" style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="responseDateI" readonly="true"/>
					        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					      </div>
					      <div class="input-group date datetimepicker2" style="width: 50%; float: right;">
					        <span class="input-group-addon" style="font-size: 11px;"><bean:message key="uuidStatus.final"/></span>
					        <html:text onclick="fLimpiarResponseDateF(this.form);" style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="responseDateF" readonly="true"/>
					        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					      </div>
					</div>
					
		            <div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.payment"/>:</span>
		                <html:text property="paymentId" styleClass="input" style="width:100%"/>
					</div>
          			<div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.invoice"/>:</span>
		                <html:text property="invoiceId" styleClass="input" style="width:100%"/>
					</div>
		            <div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.creditNote"/>:</span>
		                <html:text property="noteId" styleClass="input" style="width:100%"/>
					</div>
	               <div class="form-group col-sm-4">
						<span><bean:message key="uuidStatus.type"/>:</span>
		             		<html:select property="tipo" styleClass="input" style="width:100%">
                				<html:options collection="tipo" property="key" labelProperty="value"/>
            				</html:select>
		            </div>
		          <div class="form-group col-sm-12" align="right">
		          	<button name="botBuscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCampos(this.form)){return fBtnSubmit(this.form,'findUUID');}else return false; return false;" data-toggle="tooltip" title="Buscar">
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
                        <!--<div class="form-group col-sm-4">
                        	<button class="boton" type="button" id="downloadExcel" onclick="excelExp('gridTable', 'Estatus de UUID'); setTimeout(' ocultaMsg()',5000);" data-toggle="tooltip" title="Exporta Excel">
                        	<span class="fa fa-file-excel-o"></span></button>
                        </div>-->
                    <!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                        <th><bean:message key="uuidStatus.uuid"/></th>
											<th><bean:message key="uuidStatus.account"/></th>
											<th><bean:message key="uuidStatus.folio"/></th>
											<th><bean:message key="uuidStatus.dateAnswer"/></th>
											<th><bean:message key="uuidStatus.status"/></th>
											<th><bean:message key="uuidStatus.payment"/></th>
											<th><bean:message key="uuidStatus.invoice"/></th>
											<th><bean:message key="uuidStatus.creditNote"/></th>
											<th><bean:message key="uuidStatus.type"/></th>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="uuid" type="com.tecmty.db.bean.UuidStatusVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
																<td><bean:write name="uuid" property="uuId"/></td>
																<td><bean:write name="uuid" property="accId"/></td>
																<td><bean:write name="uuid" property="folioId"/></td>
																<td><bean:write name="uuid" property="responseDate"/></td>
																<td><bean:write name="uuid" property="cancelledStatus"/></td>
																<td><bean:write name="uuid" property="paymentId"/></td>
																<td><bean:write name="uuid" property="invoiceId"/></td>
																<td><bean:write name="uuid" property="noteId"/></td>
																<td><bean:write name="uuid" property="tipo"/></td>
																
															</tr>
												</logic:iterate>
												</logic:present>
										</tbody>
							</table>
                                                </div>
				</div>


</div>
</div>
</div>

<!--aqui terminan los resultados-->
<div align="center" class="error"><html:errors property="errorBD"/></div>
</html:form>