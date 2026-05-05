<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="axnPager"/>

<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="aclara.datosUsu"/></strong></h2>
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
					<span><bean:message key="aclara.title"/></span>
					<bean:write name="datosCliente" property="accId"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.fechaalta"/></span>
					<bean:write name="mayoria" property="createdDatetimeString"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.status"/></span>
					<bean:write name="mayoria" property="accStatus"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.fechabaja"/></span>
					<logic:equal name="mayoria" value="INACTIVO" property="accStatus">
						<bean:write name="mayoria" property="lastUpdateDatetimeString"/>
					</logic:equal>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.nombre"/></span>
					<bean:write name="datosCliente" property="clienteName"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.mesfac"/></span>
					<bean:write name="datosCliente" property="mesFacturado"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/></span>
					<bean:write name="datosCliente" property="clienteDireccion"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.localiz"/></span>
					<bean:write name="datosCliente" property="locationNum"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.col"/></span>
					<bean:write name="mayoria" property="rznName"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.dir"/> <bean:message key="aclara.fiscal"/></span>
					<bean:write name="datosCliente" property="clnDirFis"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.tipocol"/></span>
					<bean:write name="mayoria" property="rznTypeId"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.refbanco"/></span>
					<logic:present name="referencia" scope="request">
						<bean:write name="referencia" property="bdReferenceNum"/>
					</logic:present>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.telefono"/></span>
					<bean:write name="mayoria" property="clnTel"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.circuito"/></span>
					<bean:write name="mayoria" property="lotCircuitNum"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.rfc"/></span>
					<bean:write name="mayoria" property="clnRfc"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.clvpredio"/></span>
					<bean:write name="mayoria" property="lotBlock"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.curp"/></span>
					<bean:write name="mayoria" property="clnCurp"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.mail"/></span>
					<bean:write name="mayoria" property="clnEmail"/>
				</div>
				<%-- <logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
					<div class="form-group col-sm-4">
						<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
						<bean:write name="datosCliente" property="accDA"/>
					</div>
				</logic:equal>
				<logic:notEqual value="0" property="accIdDeliveryAddress" name="datosCliente">
					<logic:equal value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
						<div class="form-group col-sm-4">
							<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
							<bean:write name="datosCliente" property="accDA"/>
						</div>
					</logic:equal>
					<logic:notEqual value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
						<div class="form-group col-sm-4">
							<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
							<bean:write name="datosCliente" property="accDA"/>
						</div>
					</logic:notEqual>
				</logic:notEqual> --%>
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
				<div class = "col-sm-12">
					<h4 class="text-center"><strong><bean:message key="aclara.titulo"/></strong></h4>
				</div>
				
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th><bean:message key="aclara.fechamodif"/></th>
								<th><bean:message key="aclara.campomodif"/></th>
								<th><bean:message key="aclara.valoranterior"/></th>
								<th><bean:message key="aclara.valoractual"/></th>
								<th><bean:message key="aclara.modifico"/></th>
							</tr>
						</thead>	
						<%	boolean toogle = false;%>
						<tbody>	
							<logic:present name="tabla" scope="request">
								<logic:iterate name="tabla" id="bitacora" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
								<%	toogle = !toogle;%>
									<tr class="tableResults<%=toogle?0:1%>" >
										<td><bean:write name="bitacora" property="lastModificationDatetimeString"/></td>
										<td><bean:write name="bitacora" property="columnName"/></td>
										<td><bean:write name="bitacora" property="oldValue"/></td>
										<td><bean:write name="bitacora" property="newValue"/></td>
										<td><bean:write name="bitacora" property="lastModificationUser"/></td>
									</tr>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
					<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
				</div>
			</div>
		</div>
	</div>
</html:form>