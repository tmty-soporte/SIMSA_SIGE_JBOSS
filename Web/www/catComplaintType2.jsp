<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%-- import: le dicen a la jvm que clase vmos a usar dentro de este jsp--%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%-- le dicen al application server que librerias vamos a usar--%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<%-- a partir de este punto le podemos mover al codigo en html--%>
<%-- aqui solo definimos el action --%>
<html:form method="post" action="/catcomplainttype2.do">
<%-- estas tres variable escondidas NO SE DEBEN DE MOVER!!! --%>
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="quejastype2.title"/></strong></h2>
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
			<div class="box-body" onkeypress="submitUser(event, document.forms[0]);">
				<div class="form-group col-sm-4">
					<span>Descripción</span>
					<html:text style="width:100%" styleClass="input" property="cmpt2Description"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="quejastype2.grupo"/></span>
					<html:select style="width:100%" property="ctId" styleClass="input" onchange="fDoGet('getSelect.do?axn=getCatComplaintTypeFind&trg=cmptId&ctId='+this.value);">
					<html:options collection="ctId.FIND" property="ctId" labelProperty="ctDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="quejastype2.quejas"/></span>
					<html:select style="width:100%" property="cmptId" styleClass="input">
					<html:options collection="cmptId.FIND" property="cmptId" labelProperty="cmptDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="quejastype2.status"/></span>
					<logic:present name="quejastype2.Status" scope="session">
						<html:select property="cmpt2Status" styleClass="input" style="width:100%">
						<html:options collection="quejastype2.Status" property="key" labelProperty="value"/></html:select>
					</logic:present>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnSubmit(this.form,'find')" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
					<button  data-toggle="tooltip" title="Agregar" class="boton" onclick="fBtnAgregar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-plus"></span></button>
					<button  data-toggle="tooltip" title="Borrar" class="boton" onclick="return fBtnBorrar(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-trash"></span></button>
					<button  data-toggle="tooltip" title="Editar" class="boton" onclick="fBtnEditar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-edit"></span></button>
				</div>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
								<th><bean:message key="quejastype2.descripcion"/></th>
								<th><bean:message key="quejastype2.grupo"/></th>
								<th><bean:message key="quejastype2.quejas"/></th>
								<th><bean:message key="quejastype2.status"/></th>
							</tr>
						</thead>
						<%	boolean toogle = false;%>
						<tbody>
							<logic:present name="tabla" scope="request">
								<logic:iterate name="tabla" id="catcomplainttype2" type="com.tecmty.db.bean.CatComplaintType2VO">
								<%	toogle = !toogle; %>
									<tr class="tableResults<%=toogle?0:1%>">
										<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="catcomplainttype2" property="pk"/></html:multibox></td>
										<td><bean:write name="catcomplainttype2" property="cmpt2Description"/></td>
										<td><bean:write name="catcomplainttype2" property="ctDescription"/></td>
										<td><bean:write name="catcomplainttype2" property="cmptDescription"/></td>
										<td><bean:write name="catcomplainttype2" property="cmpt2Status"/></td>
									</tr>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>					
            <script type="text/javascript">
function fLoad(){
fDoGet('getSelect.do?axn=getCatComplaintTypeFind&trg=cmptId&ctId='+document.forms[0].ctId.value);}
</script>
            <!--aqui terminan los resultados-->
          </html:form>
