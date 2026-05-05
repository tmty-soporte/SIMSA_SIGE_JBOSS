<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>


<html:form method="post" action="/conLookUp.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="actionRet"/>
<html:hidden property="axnRet"/>
<html:hidden property="fieldRet"/>
<html:hidden property="congTypeFilter"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="CatConceptos.lupa"/></strong></h2>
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
				<span><bean:message key="CatConceptos.description"/>:</span>
				<html:text styleClass="input" property="conDescription" style="width:100%"/>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCamposFilter(this.form))fBtnSubmit(this.form,'find');" data-toggle="tooltip" title="Buscar"><span class="glyphicon glyphicon-cog"></span></button>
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
           <div class="table-responsive">             
                        <div class="form-group col-sm-4">
                        	<button data-toggle="tooltip" title="Aceptar" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="addNewField(this.form,this.form.fieldRet.value,fconcepto()); this.form.action=actionRet.value; this.form.axn.value=this.form.axnRet.value; this.form.submit();"><span class="fa fa-check-square-o"></span></button>
                        </div>
                        
                        
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
						<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable5">
							<thead>
								<tr>
									<th><input type="checkbox" name="ksk" style="visibility:hidden"></th>
								 	<th><bean:message key="CatConceptos.conid"/></th>
									<th><bean:message key="CatConceptos.description"/></th>
									<th><bean:message key="CatConceptos.congid"/></th>
								</tr>
							</thead>
									<%	boolean toogle = false;
									%>
									<tbody>
											<logic:present name="tabla" scope="request">
											<logic:iterate name="tabla" id="lookup" type="com.tecmty.db.bean.CatConceptsDO">
											<%	toogle = !toogle;
											%>
											             <tr class="tableResults<%=toogle?0:1%>">
											                <td align="center"><html:radio value='<%=String.valueOf(lookup.getPk())%>' property="cbId" onclick="fllave(this);"/></td>
														    <td><bean:write name="lookup" property="conId"/></td>
														    <td><bean:write name="lookup" property="conDescription"/></td>
														    <td><bean:write name="lookup" property="congDescription"/></td>
											             </tr>
											</logic:iterate>
											</logic:present>
									</tbody>
						</table>
                                            </div>
				<!--  </div>-->
				<!--aqui termina el grid de resultados-->
				
			</div>
		</div>
	</div>
</div>					
		

</html:form>