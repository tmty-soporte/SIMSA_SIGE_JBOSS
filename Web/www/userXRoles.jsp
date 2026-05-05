<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/userXRoles.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="userxroles.title"/></strong></h2>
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
				<span><bean:message key="userxroles.user"/>:</span>
         				<html:select property="user" styleClass="input" style="width:100%">
         					<html:options collection="usrXrls.users" property="userId" labelProperty="userId"/>
         				</html:select>
         			</div>
         			<div class="form-group col-sm-4">
				<span><bean:message key="userxroles.rol"/>:</span>
            	<html:select property="rol" styleClass="input" style="width:100%">
            		<html:options collection="usrXrls.roles" property="rolId" labelProperty="rolName"/>
            	</html:select>
            </div>
            <div class="form-group col-sm-4">
				<span><bean:message key="userxroles.status"/>:</span>
	             <html:select property="status" styleClass="input" style="width:100%">
	             	<html:options collection="usrXrls.status" property="key" labelProperty="value"/>
	             </html:select>
	        </div>
     				<div class="form-group col-sm-12" align="right">
				<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find');" data-toggle="tooltip" title="Buscar">
					<span class="glyphicon glyphicon-cog"></span>
				</button>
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
						}
                        %>
                        <div class="form-group col-sm-4">
                        	<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fInsertar(this.form);return false;" data-toggle="tooltip" title="Agregar"><span class="glyphicon glyphicon-plus"></span></button>
							<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fEliminar(this.form);return false;" data-toggle="tooltip" title="Borrar"><span class="glyphicon glyphicon-trash"></span></button>
							<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fEditar(this.form);return false;" data-togle="tooltip" title="Editar"><span class="glyphicon glyphicon-edit"></span></button>
                       	</div>
                       	
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                        <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
										<th><bean:message key="userxroles.user"/></th>
								        <th><bean:message key="userxroles.rol"/></th>
										<th><bean:message key="userxroles.status"/></th>
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="tabla" scope="request">
												<logic:iterate name="tabla" id="roles" type="com.tecmty.db.bean.UserXRolesVO">
												<%	toogle = !toogle;
												%>
										             <tr class="tableResults<%=toogle?0:1%>">
										                <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="roles" property="userId"/>_<bean:write name="roles" property="rolId"/></html:multibox></td>
														<td><bean:write name="roles" property="userId"/></td>
												        <td><bean:write name="roles" property="rol"/></td>
														<td><bean:write name="roles" property="uxrStatus"/></td>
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


<!--aqui terminan los resultados-->
</html:form>