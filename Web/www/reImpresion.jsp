<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/reImpresion.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="movId"/>
<!--aqui empiezan los filtros-->

<!DOCTYPE html>

<logic:present name="alertaInsercion" scope="request">
<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
</logic:present>

<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="reimpresion.titulo"/></strong></h2>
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
				<span style="width: 100%"><bean:message key="reimpresion.nocuenta"/></span>
				<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
					<div class="input-group" style="width:100%; ">
						<html:text styleClass="input" maxlength="15" property="accId" onkeypress="return submitUser(event, document.forms[0]);" style="width:90%;"/>
						<button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaFind(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;">
							<span class="glyphicon glyphicon-search"></span>
						</button>
					</div>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="reimpresion.periodo"/></span>
				<html:select property="periodo" styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" style="width:100%;">
				<html:options collection="reimpresion.invoicePeriods" property="key" labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscarHis(this.form); return false;">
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
		<div class="table-responsive">	
			<div class="form-group col-sm-4">
				<button data-toggle="tooltip" title="Imprimir" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="emitirDuplicado(this.form); return false;">
					<span class="glyphicon glyphicon-print"></span></button>
				</div>
				<!--aqui empiezan los resultados-->
				<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
					<thead>
						<tr class="headerGrid">
							<th></th>
							<th><bean:message key="reimpresion.nocuenta"/></th>
							<th><bean:message key="reimpresion.periodo"/></th>
							<th><bean:message key="reimpresion.monto"/></th>
						</tr>
					</thead>
					<%boolean toogle = false;%>
					<tbody>
						<logic:present name="ReImpresion" scope="request">
						<logic:iterate name="ReImpresion" id="periodos" type="com.tecmty.db.bean.MovementsDO">
						<%toogle = !toogle;%>
						<tr class="tableResults<%=toogle?0:1%>">
							<td><html:multibox property="cbId">
								<bean:write name="periodos" property="movApplyPeriod"/></html:multibox></td>
								<td><bean:write name="periodos" property="accId"/></td>
								<td><bean:write name="periodos" property="movApplyPeriod"/></td>
								<td>$<bean:write name="periodos" property="movTotal"/></td>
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
<!--aqui termina el grid de resultados-->
</html:form>


