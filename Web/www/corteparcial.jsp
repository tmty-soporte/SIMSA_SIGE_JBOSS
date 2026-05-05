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

<FORM name="f1">

</form>

<html:form method="post" action="/corteParcial.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="ipCliente"/>
<html:hidden property="primeraEntrada"/>
<html:hidden property="appFlag"/>

<logic:equal value="0" name="corteparcialForm" property="primeraEntrada">
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="corteP.title"/></strong></h2>
	</div>
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
				</div>
			</div>
			<div class="box-body">
				<div class="form-group col-sm-3">
					<span><bean:message key="cobros.caja"/></span>
					<bean:write name="datosCajera" property="cdskId"/>
				</div>
				<div class="form-group col-sm-3">
					<span><bean:message key="cobros.usuario"/></span>
					<bean:write name="datosCajera" property="usuarioName"/>
				</div>
				<div class="form-group col-sm-3">
					<span>Estatus</span>
					<bean:write name="corteCajera" property="pcdskbStatus"/>
				</div>
				<div class="form-group col-sm-3">
					<span><bean:message key="cobros.fecha"/> y Hora</span>
					<bean:write name="corteCajera" property="pcdskbDateString"/>
				</div>
				<div class="form-group col-sm-12" align="center" style="align-items: center;">
					&nbsp;
				</div>
				<logic:notPresent name="corteInsertado" scope="request">
					<div class="form-group col-xs-4" align="right">
						<span><bean:message key="corteP.concepto"/></span>
					</div>
					<div class="form-group col-xs-4">
						<span><bean:message key="corteP.monto"/></span>
					</div>
					<div class="form-group col-xs-4" align="left">
						<span><bean:message key="corteP.cantidad"/></span>
					</div>
					
					
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.moneda"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							<html:text style="width: 130px" onkeydown=" fDeshabilitaBtn( this.form );" onkeypress="fvalidaCamposInsert(this.form,event);" styleClass="input" property="montoMonedas" maxlength="12"/>  
						</div>
					</div>
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.billete"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							<html:text style="width: 130px" onkeydown=" fDeshabilitaBtn( this.form );" onkeypress="fvalidaCamposInsert(this.form,event);" styleClass="input" property="montoBilletes" maxlength="12"/>
						</div>
					</div>
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.voucher"/></span>
						</div>
						<div class="form-group col-xs-4" align="center">
							<html:text style="width: 102px" onkeydown=" fDeshabilitaBtn( this.form );" onkeypress="return fvalidaCamposInsert(this.form,event);" styleClass="input" property="montoVouchers" maxlength="12"/>
							<html:text style="width: 28px" onkeydown=" fDeshabilitaBtn( this.form );" onkeypress="return fvalidaCamposInsert(this.form,event);" styleClass="input" property="cantidadVouchers" maxlength="3"/>
	                	</div>
	                </div>
					<div class="form-group col-xs-12" align="center">
	                	<div class="form-group col-xs-4" align="right">
	                		<span><bean:message key="corteP.cheques"/></span>
	                	</div>
	                	<div class="form-group col-xs-4" align="center">
	                		<html:text style="width: 100px" onkeydown=" fDeshabilitaBtn( this.form );" onkeypress="return fvalidaCamposInsert(this.form,event);" styleClass="input" property="montoCheques" maxlength="12"/>
	                		<html:text style="width: 25px" onkeydown=" fDeshabilitaBtn( this.form );" onkeypress="return fvalidaCamposInsert(this.form,event);" styleClass="input" property="cantidadCheques" maxlength="3"/>
	                	</div>
					</div>
					<div class="form-group col-xs-12">
	                	<div class="form-group col-xs-4" align="right">
	                		<span><bean:message key="corteP.total"/></span>
	                	</div>
	                	<div class="form-group col-xs-4" align="center">
	                		<html:text property="total" readonly="true" styleClass="fieldDisSubtotal" style="width:130px;line-height:1.3;font-size:20px;"/>
	                	</div>
	                </div>
                </logic:notPresent>
                <logic:present name="corteInsertado" scope="request">
                	<div class="form-group col-xs-4" align="right">
						<span><bean:message key="corteP.concepto"/></span>
					</div>
					<div class="form-group col-xs-4">
						<span><bean:message key="corteP.cantidad"/></span>
					</div>
					<div class="form-group col-xs-4" align="left">
						<span><bean:message key="corteP.monto"/></span>
					</div>
					<div class="form-group col-sm-12" align="center" style="align-items: center;">
							&nbsp;
					</div>
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.moneda"/></span>
						</div>
						<div class="form-group col-xs-4">
						&nbsp;
						</div>
						<div class="form-group col-xs-4" align="left">
							<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="corteInsertado" property="pcdskbCoinsAmount"/></fmt:formatNumber>
						</div>
					</div>
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.billete"/></span>
						</div>
						<div class="form-group col-xs-4">
						&nbsp;
						</div>
						<div class="form-group col-xs-4" align="left">
							<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="corteInsertado" property="pcdskbBillsAmount"/></fmt:formatNumber>
						</div>
					</div>
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.voucher"/></span>
						</div>
						<div class="form-group col-xs-4">
							<bean:write name="corteInsertado" property="pcdskbVoucherQuantity"/>
						</div>
						<div class="form-group col-xs-4" align="left">
							<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="corteInsertado" property="pcdskbVoucherAmount"/></fmt:formatNumber>
						</div>
					</div>
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.cheques"/></span>
						</div>
						<div class="form-group col-xs-4">
							<bean:write name="corteInsertado" property="pcdskbCheckQuantity"/>
						</div>
						<div class="form-group col-xs-4" align="left">
							<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="corteInsertado" property="pcdskbCheckAmount"/></fmt:formatNumber>
						</div>
					</div>
					<div class="form-group col-xs-12">
						<div class="form-group col-xs-4" align="right">
							<span><bean:message key="corteP.total"/></span>
						</div>
						<div class="form-group col-xs-4">
						&nbsp;
						</div>
						<div class="form-group col-xs-4" align="left">
							<bean:write name="total"/>
						</div>
					</div>
				</logic:present>
				<div class="form-group col-sm-12" align="right" >
					<logic:notPresent name="corteInsertado" scope="request">
						<button  data-toggle="tooltip" title="Guardar"  id="btnGuardar" disabled class="boton" onclick="fBtnCorteParcial(this.form,'self.insert')" <%--onclick="fBtnSubmit(this.form,'self.insert',GetLocalIp());" --%>onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-floppy-disk"></span></button>
					</logic:notPresent>
					<logic:present name="corteInsertado" scope="request">
						<button data-toggle="tooltip" class="boton" title="Guardar" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-floppy-disk"></span></button>
					</logic:present>
					<logic:present name="corteInsertado" scope="request">
						<button data-toggle="tooltip" class="boton" title="Imprimir" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="imprimir(this.form);return false;">
							<span class="glyphicon glyphicon-print"></span></button>
					</logic:present>
					<button data-toggle="tooltip" class="boton" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelar(this.form);">
						<span class="glyphicon glyphicon-remove"></span></button>
				</div>
			</div>
		</div>
	</div>

<!--aqui terminan los filtros-->
</logic:equal>
</html:form>
<script language="javascript">if(document.forms[1].axn.value=='toPrincipal')GetLocalIp(document.forms[1]);</script>