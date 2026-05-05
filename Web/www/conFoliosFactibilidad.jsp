<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/conFoliosFact.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="factibilidad.consultafoliosfactibilidad"/></strong></h2>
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
		<div class="box-body"  onkeypress="return submitUser(event, document.forms[0])"  >
			<div class="form-group col-sm-4">
				<span>Folio:</span>
				<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
           			<div class="input-group" style="width:100%; ">        
           				<html:text maxlength="15" styleClass="input" style="width:90%"  property="folio"/>    
						<button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%" onclick="fBtnEncuentraFolio(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-search"></span></button>
					</div>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="factibilidad.fraccionamiento"/></span>
				<html:select style="width:100%"  styleClass="input" property="fraccionamiento"><html:options collection="lotes.FRACCIONAMIENTOALTA" property="nbhdId" labelProperty="nbhdName" /></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="factibilidad.constructor"/></span>
				<html:select style="width:100%"  styleClass="input" property="constructor"><html:options collection="TIPOBUILDERSALTA" property="key" labelProperty="value" /></html:select>
			</div>
			<div class="form-group col-sm-4 col-sm-offset-8" align="right">
				<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBuscar(this.form);" data-toggle="tooltip"  title="Buscar"><span class="glyphicon glyphicon-cog"></span></button>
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
                      <div class="form-group col-sm-4">
                      	<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnDetalle(this.form);return false;" data-toggle="tooltip"  title="Ver Detalle"><span class="fa fa-info-circle"></span></button>
                      </div>
                      
                      
			<!--aqui empieza el grid de resultados-->
			<!--  <div class="container" style="margin: 25px auto;">-->
			<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr>
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
								<th><bean:message key="factibilidad.folio"/></th>
								<th><bean:message key="factibilidad.constructor"/></th>
								<th><bean:message key="factibilidad.fraccionamiento"/></th>
							</tr>
						</thead>
								<%	boolean toogle = false;
								%>
								<tbody>
										<logic:present name="tabla" scope="request">
										<logic:iterate name="tabla" id="factibilidades" type="com.tecmty.db.bean.FeasibilitiesHeaderVO">
										<%	toogle = !toogle;
										%>
							             <tr class="tableResults<%=toogle?0:1%>">
							                <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="factibilidades" property="folId"/></html:multibox></td>
											<td nowrap><bean:write name="factibilidades" property="folId"/></td>
											<td><bean:write name="factibilidades" property="bldDescription"/></td>
											<td><bean:write name="factibilidades" property="neighborhoodName"/></td>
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
