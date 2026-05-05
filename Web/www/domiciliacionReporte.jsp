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

<!--aqui empieza el contenido de la pagina-->
            <html:form method="post" action="/domiciliacion.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>

			<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>
			
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="domiciliacion.reporte"/></strong></h2>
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
								<html:select styleClass="input" property="subId" style="width:100%">
								<html:options collection="domiciliacion.subsistema.SUBID" property="subId" labelProperty="subName"/></html:select>
							</div>
							<div class="form-group col-sm-4">
                                                                <span><bean:message key="lectures.sector"/></span>
                                                                <html:select styleClass="input" property="secId" style="width:100%">
                                                                <html:options collection="domiciliacion.sectores.SECID" property="secId" labelProperty="secName"/></html:select>
							</div>
                                                        <div class="form-group col-sm-4">
							<span><bean:message key="lectures.banco"/></span>
							<html:select styleClass="input" property="bankId" style="width:100%" onchange="fDoGet('getSelect.do?axn=getReceptorD&trg=bankIdr&bankId='+this.value);">
                                                        <html:options collection="bancosGenera.BANKID" property="bankId"
                                                        labelProperty="bankDescription"/>
                                                        </html:select>   
							</div>
                                                        <div class="form-group col-sm-4">
							<span><bean:message key="lectures.bancoreceptor"/></span>
							  <html:select styleClass="input" property="bankIdr" style="width:100%">
                                        <html:options collection="receptor" property="bankIdr"
                  labelProperty="bankDescription"/>
                                        </html:select>   
							</div>
							<div class="form-group col-sm-12" align="right">
							<button data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="fBuscar(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
						}%>
						<div class="form-group col-sm-4">
						<logic:present name="tabla" scope="request">
                         <button data-toggle="tooltip" title="Imprimir" name="btnImprimir" onclick="imprimir(this.form); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                          <span class="glyphicon glyphicon-print"></span></button>
                        </logic:present>
                        </div>
                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
							<thead>
								<tr class="headerGrid">
									<th><bean:message key="domiciliacion.cuenta"/></th>
                                    <th><bean:message key="domiciliacion.localizacion"/></th>
                                    <th><bean:message key="domiciliacion.limite"/></th>
                                    <th><bean:message key="domiciliacion.fechaalta"/></th>
                               </tr>
                           </thead>
                                 <% boolean toogle = false; %>
                           <tbody>
                           	<logic:present name="tabla" scope="request">
                              <logic:iterate name="tabla" id="bankDomVO" type="com.tecmty.db.bean.BankDomiciliationVO">
                              <% toogle = !toogle; %>
                              <tr class="tableResults<%=toogle?0:1%>">
                              	<td align="right"><bean:write name="bankDomVO" property="accId"/></td>
                              	<td><bean:write name="bankDomVO" property="primaria"/></td>
                              	<td align="center"><bean:write name="bankDomVO" property="bdConsumptionLimit"/></td>
                              	<td align="center"><bean:write name="bankDomVO" property="bdAddedDate" formatKey="domiciliacion.fomatofecha"/></td>
                             	</tr>
                             	</logic:iterate>
                              </logic:present>
                          </tbody>
                         </table>
                        </div>
                     </div>
                  </div>
               </div>
               
                                        <!--aqui termina el grid de resultados-->
            <!--aqui terminan los resultados-->
            </html:form>