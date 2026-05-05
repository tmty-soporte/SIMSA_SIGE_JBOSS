<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/screens.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            
	<!DOCTYPE html>
		<logic:present name="alertaInsercion" scope="request">
		
		<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
		
		</logic:present>
		
		<div class="col-sm-12 col-centered ">
			<h2 class="text-center"><strong><bean:message key="pantallas.title"/></strong></h2>
       </div> 
	       <div class="col-sm-12 col-centered">
	        	<div class="box box-default">
	        	<!--aqui empiezan los filtros-->
					<div class="box-header with-border" >
						<h3 class="box-title"></h3>
						<div class="box-tools pull-right">
							<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>						</div>
					</div>
					
		<div class="box-body">	
			<div class="form-group col-sm-3">
				<span><bean:message key="pantallas.idmod"/></span>
                  <html:select styleClass="input" property="modId" style="width:100%">
                  <html:options collection="modulos.MODID" property="modId" labelProperty="modName"/></html:select>
			</div>
			<div class="form-group col-sm-3">
				<span><bean:message key="pantallas.name"/></span>
                  <html:text styleClass="input" property="panName" style="width:100%"/>
			</div>
			<div class="form-group col-sm-3">
				<span><bean:message key="pantallas.tit"/></span>
                  <html:text styleClass="input" property="panTitle" style="width:100%"/>
            </div>
            <div class="form-group col-sm-3">
            	<span><bean:message key="pantallas.status"/></span>
            	<logic:present name="screens.tipoStatus" scope="session">
                <html:select property="panStatus" styleClass="input" style="width:100%"> 
                <html:options collection="screens.tipoStatus" property="key" labelProperty="value"/></html:select> 
                </logic:present>
			</div>
			<div class="form-group col-sm-12" align="right">
                  <button  data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnSubmit(this.form,'find')" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                  <span class="glyphicon glyphicon-cog"></span></button>
			</div>
            <!--aqui terminan los filtros-->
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
                    <button  data-toggle="tooltip" title="Borrar" class="boton" onclick="fBtnBorrar(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    	<span class="glyphicon glyphicon-trash"></span></button>
		        	<button  data-toggle="tooltip" title="Editar" class="boton" onclick="fBtnEditar(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
		        		<span class="glyphicon glyphicon-edit"></span></button>
		        </div>
		        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
					<thead>
						<tr class="headerGrid">
	                      <th>
	                        <input type="checkbox" name="cbAll"
	                               onclick="fCheckAll(this.form.elements,this.checked)"/>
	                      </th>
	                      <th>
	                        <bean:message key="pantallas.idmod"/>
	                      </th>
	                      <th>
	                        <bean:message key="pantallas.name"/>
	                      </th>
	                      <th>
	                        <bean:message key="pantallas.tit"/>
	                      </th>
	                      <th>
	                        <bean:message key="pantallas.status"/>
	                      </th>
	                    </tr>
					</thead>
	                    <%	boolean toogle = false; %>
	                <tbody>
	                    <logic:present name="tabla" scope="request">
	                      <logic:iterate name="tabla" id="pantallas" type="com.tecmty.db.bean.ScreensVO">
	                        <%	toogle = !toogle; %>
	                        <tr class="tableResults<%=toogle?0:1%>">
	                          <td>
	                            <html:multibox property="cbId"
	                                           onclick="checkIt(this.form.cbAll,this.checked);">
	                            <bean:write name="pantallas" property="pk"/></html:multibox>
	                          </td>
	                          <td>
	                            <bean:write name="pantallas" property="modName"/>
	                          </td>
	                          <td>
	                            <bean:write name="pantallas" property="scrName"/>
	                          </td>
	                          <td>
	                            <bean:write name="pantallas" property="scrTitle"/>
	                          </td>
	                          <td>
	                            <bean:write name="pantallas"
	                                        property="scrStatus"/>
	                          </td>
	                        </tr>
	                      </logic:iterate>
	                    </logic:present>
					</tbody>
				</table>
				</div>
			</div>
		</div>
	</div>
</html:form>