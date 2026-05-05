<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/ajusteFactura.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="movId"/>
<html:hidden property="invoiceId"/>
<html:hidden property="ajusteLect"/>
<html:hidden property="lecturaAnt"/>
<html:hidden property="lecturaAct"/>
<html:hidden property="periodo"/>
<html:hidden property="anmId"/>
<html:hidden property="fechaMicExecution"/>
<html:hidden property="fechaLectDate"/>
<html:hidden property="fechaLastDate"/>
<html:hidden property="promedioConsumo"/>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>
<logic:present name="alertaInsercion" scope="request">
<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
</logic:present>

<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="ajusteFactura.titulo"/></strong></h2>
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
				<span><bean:message key="reimpresion.nocuenta"/></span>
				<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
					<div class="input-group" style="width:100%; ">
						<html:text styleClass="input" maxlength="15" property="accId" onkeypress="return submitUser(event, document.forms[0]);" style="width:90%; "/>
						<button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaFind(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;">
							<span class="glyphicon glyphicon-search"></span>
						</button>
					</div>
				</div>
			</div>
			<div class="form-group col-sm-8" align="right" style="margin-top:20px">
				<button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscarHis(this.form); return false;">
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
			<!-- GENERAR -->
                        <div class="table-responsive">
			<div class="form-group col-sm-4">
	<logic:present name="AjusteFactura" scope="request">
		<logic:notPresent name="invalido" scope="request">
			<logic:present name="CANCELAR" scope="request">
				<button data-toggle="tooltip" title="Imprimir" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="emitirDuplicado(this.form); return false;">
					<span class="glyphicon glyphicon-print"></span></button>
				</button>
				<button data-toggle="tooltip" title="Cancelar Factura" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="cancelarFactura(this.form); return false;">
					<span class="fa fa-times"></span>
				</button>
				<button data-toggle="tooltip" title="Generar Factura" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true">
					<span class="fa fa-cogs"></span>
				</button>
			</logic:present>
			<logic:present name="FACTURAR" scope="request">
				<button data-toggle="tooltip" title="Imprimir" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true">
					<span class="glyphicon glyphicon-print"></span></button>
				</button>
				<button data-toggle="tooltip" title="Cancelar Factura" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true">
					<span class="fa fa-times"></span>
				</button>
				<button data-toggle="tooltip" title="Generar Factura" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="ajustarFactura(this.form); return false;">
					<span class="fa fa-cogs"></span>
				</button>
			</logic:present>
		</logic:notPresent>
		<logic:present name="invalido" scope="request">
			<button data-toggle="tooltip" title="Cancelar Factura" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="cancelarFactura(this.form); return false;">
				<span class="fa fa-times"></span>
			</button>
			<button data-toggle="tooltip" title="Generar Factura" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true">
				<span class="fa fa-cogs"></span>
			</button>
		</logic:present>
	</logic:present>
	<logic:notPresent name="AjusteFactura" scope="request">
		<button data-toggle="tooltip" title="Imprimir" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="emitirDuplicado(this.form); return false;">
			<span class="glyphicon glyphicon-print"></span></button>
		</button>
		<button data-toggle="tooltip" title="Cancelar Factura" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="cancelarFactura(this.form); return false;">
			<span class="fa fa-times"></span>
		</button>
		<button data-toggle="tooltip" title="Generar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true">
			<i class="fa fa-cogs"></i>
		</button>
	</logic:notPresent>
</div>
<!--aqui terminan los botones de edicion-->
<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
	<thead>
		<tr class="headerGrid">
			<th></th>
			<th><bean:message key="reimpresion.nocuenta"/></th>
			<th><bean:message key="reimpresion.periodo"/></th>
			<th><bean:message key="reimpresion.monto"/></th>
			<th><bean:message key="micromedicion.lecturaAnterior"/></th>
			<th><bean:message key="micromedicion.lecturaActual"/></th>
			<th><bean:message key="ajusteFactura.ajuste"/></th>
		</tr>
	</thead>
	<%boolean toogle = false;%>
	<tbody>
		<logic:present name="AjusteFactura" scope="request">
		<logic:iterate name="AjusteFactura" id="fact" type="com.tecmty.db.bean.HisInvoiceVO">
		<%toogle = !toogle;%>
		<tr class="tableResults<%=toogle?0:1%>">
			<td><html:multibox property="cbId">
				<bean:write name="fact" property="period"/></html:multibox></td>
				<td id="cuenta"><bean:write name="fact" property="accId"/></td>
				<td id="period"><bean:write name="fact" property="period"/><input id="invoice" name="invoice" type="hidden" value="<bean:write name="fact" property="invoiceId"/>"></td>
				<td>$<bean:write name="fact" property="total"/></td>
				<td><fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write name="fact" property="lecturaAnterior" /></fmt:formatNumber><input id="lAnt" name="lAnt" type="hidden" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write name="fact" property="lecturaAnterior" /></fmt:formatNumber>"></td>
				<td><fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write name="fact" property="lecturaActual" /></fmt:formatNumber><input id="lAct" name="lAct" type="hidden" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write name="fact" property="lecturaActual" /></fmt:formatNumber>"></td>
				<td><input id="ajuste" name="ajuste" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write name="fact" property="lecturaActual" /></fmt:formatNumber>" style="width:96%;text-align:center;border:0px" class="tableResults<%=toogle?0:1%>" onkeypress="if(obtenTecla(event)=='13')return false; else return true;">
					<input id="anomalia" name="anomalia" type="hidden" value="<bean:write name="fact" property="anmId"/>">
					<input id="executionDate" name="executionDate" type="hidden" value="<bean:write name="fact" property="micExecutionDateString"/>">
					<input id="lecturaActual" name="lecturaActual" type="hidden" value="<bean:write name="fact" property="lectDateString"/>">
					<input id="lecturaAnterior" name="lecturaAnterior" type="hidden" value="<bean:write name="fact" property="lastDateString"/>">
					<input id="promConsumo" name="promConsumo" type="hidden" value="<bean:write name="fact" property="promedioActual"/>"></td>
				</tr>
			</logic:iterate>
		</logic:present>
	</tbody>
</table>
</div>
<!--aqui termina el grid de resultados-->
</div>
</div>
</div>
</div>
<!--aqui terminan los resultados-->
</html:form>
<logic:present name="ajustada" scope="request">
<div align="center" class="error"><bean:message key="ajusteFactura.satisfactorio"/></div>
</logic:present>
<logic:present name="error" scope="request">
<div align="center" class="error"><bean:message key="aclara.errorDB"/></div>
</logic:present>
<logic:present name="invalido" scope="request">
<div align="center" class="error"><%=request.getAttribute("invalido")%></div>
<tr><td>&nbsp;</td></tr>
</logic:present>