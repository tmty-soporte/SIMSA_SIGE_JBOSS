<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%--<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>--%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/revisionCorteParcial.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="corteId"/>
<!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="corteP.revision"/> <bean:message key="corteP.title"/></strong></h2>
	</div>
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
			</div>
			<div class="box-body">
				<div class="form-group col-sm-4">
					<span><bean:message key="cobros.caja"/></span>
					<bean:write name="datosCajera" property="cdskId"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="cobros.usuario"/></span>
					<bean:write name="datosCajera" property="usuarioName"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="cobros.fecha"/> y Hora</span>
					<bean:write name="corteCajera" property="pcdskbDateString"/>
				</div>
				<logic:notPresent name="corte" scope="request">
					<div class="form-group col-sm-12" align="center" style="align-items: center;">
						<span><bean:message key="corteP.eligeCaja"/></span>
						<html:select style="width:200px" value="-1" styleClass="input" property="pcdskbId" onchange="fBtnBuscaCorte(this.form);">
							<html:options collection="Cajeras.CDSKID" property="key" labelProperty="value"/>
						</html:select>
					</div>
				</logic:notPresent>
				<logic:present name="corte" scope="request">
					<div class="form-group col-sm-4" align="right">
						<button  data-toggle="tooltip" title="Confirmar Entrega Parcial" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'self.update');">
							<span class="fa fa-check"></span></button>
						<button  data-toggle="tooltip" title="Eliminar Entrega Parcial" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEliminaCorte(this.form);return false;">
							<span class="glyphicon glyphicon-trash"></span></button>
					</div>
					<div class="form-group col-xs-12" align="center">
						&nbsp;
					</div>
					
					<div class="form-group col-xs-4" align="right">
						<span><bean:message key="corteP.concepto"/></span>
					</div>
					<div class="form-group col-xs-4" align="center">
						<span><bean:message key="corteP.cantidad"/></span>
					</div>
					<div class="form-group col-xs-4" align="left">
						<span><bean:message key="corteP.monto"/></span>
					</div>
					
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.moneda"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							&nbsp;
						</div>
						<div class="form-group col-xs-4" align="left">
							<bean:write name="corte" property="pcdskbCoinsAmount"/>  
						</div>
					</div>
					
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.billete"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							&nbsp;
						</div>
						<div class="form-group col-xs-4" align="left">
							<bean:write name="corte" property="pcdskbBillsAmount"/>  
						</div>
					</div>
					
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.voucher"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							<bean:write name="corte" property="pcdskbVoucherQuantity"/>
						</div>
						<div class="form-group col-xs-4" align="left">
							<bean:write name="corte" property="pcdskbVoucherAmount"/>  
						</div>
					</div>
					
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.cheques"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							<bean:write name="corte" property="pcdskbCheckQuantity"/>
						</div>
						<div class="form-group col-xs-4" align="left">
							<bean:write name="corte" property="pcdskbCheckAmount"/>  
						</div>
					</div>
					
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.total"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							&nbsp;
						</div>
						<div class="form-group col-xs-4" align="left">
							<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="corte" property="total"/></fmt:formatNumber>  
						</div>
					</div>
				</logic:present>
				<div class="form-group col-xs-12" align="right">
					<logic:notPresent name="corte" scope="request">
						<button data-toggle="tooltip" class="boton" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnToIndex(this.form);">
						<span class="glyphicon glyphicon-remove"></span></button>
					</logic:notPresent>
					<logic:present name="corte" scope="request">
						<button data-toggle="tooltip" class="boton" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelar(this.form);">
						<span class="glyphicon glyphicon-remove"></span></button>
					</logic:present>
				</div>
			</div>
		</div>
	</div>
</html:form>