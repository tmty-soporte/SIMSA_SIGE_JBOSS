<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="axnPager"/>
<html:hidden property="lecturaAnterior"/>
<html:hidden property="factorCorrecion"/>
<html:hidden property="poderCalorifico"/>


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
					<span><bean:message key="aclara.cuenta"/></span>
					<bean:write name="datosCliente" property="accId"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.mesfac"/></span>
					<bean:write name="datosCliente" property="mesFacturado"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.nombre"/></span>
					<bean:write name="datosCliente" property="clienteName"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.localiz"/></span>
					<bean:write name="datosCliente" property="locationNum"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/></span>
					<bean:write name="datosCliente" property="clienteDireccion"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="aclara.dir"/> <bean:message key="aclara.fiscal"/></span>
					<bean:write name="datosCliente" property="clnDirFis"/>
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
				
				<div class="form-group col-sm-4  tablenoinfo">
					<div class = "col-sm-12">
						<h4 class="text-center"><strong><bean:message key="aclara.calcFacturacion"/></strong></h4>
					</div>
					<div class="form-group col-sm-12">
						<span><bean:message key="aclara.tarifa"/></span>
						<html:select property="retId" styleClass="input" style="width:100%" >
                    	<html:options collection="aclnTarifas.tipoRetId" property="key" labelProperty="value"/></html:select>
                    </div>
                    <div class = "col-sm-12">
						<h4 class="text-center"><strong><bean:message key="aclara.servicios"/></strong></h4>
					</div>
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
						<thead>
							<tr class="headerTable">
								<th ><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked);"/></th>
								<th> <bean:message key="aclara.concepto"/></th>
							</tr>
						</thead>
						<%	        boolean toogle = false;%>     
						<tbody>         
							<logic:present name="datosTarifas" scope="request"><logic:iterate name="datosTarifas" id="conceptos" type="com.tecmty.db.bean.CatConceptsDO">
								<%	            toogle = !toogle;%>	            
								<tr  class="tableResults<%=toogle?0:1%>">
									<td ><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="conceptos" property="pk"/></html:multibox></td>
									<td style=" white-space: unset;"><bean:write name="conceptos" property="conDescription"/></td>
								</tr>
							</logic:iterate></logic:present>
						</tbody>
					</table>
					<div class="form-group col-sm-12">
                                        <logic:present name="maxLectura" scope="session">
						<span><bean:message key="aclara.calorifico"/></span>
						<%=((com.tecmty.db.bean.LecturesVO)session.getAttribute("maxLectura")).getCalorificPower()%>
                                                <br>
                                                <span><bean:message key="aclara.correccion"/></span>
						<%=((com.tecmty.db.bean.LecturesVO)session.getAttribute("maxLectura")).getCorrectionFactor()%>
                                                <br>
                                                <span><bean:message key="aclara.lecturaAnt"/></span>
						<%=((com.tecmty.db.bean.LecturesVO)session.getAttribute("maxLectura")).getLectLecture()%>
                                                <br>
                                        </logic:present>
					</div>
					<div class="form-group col-sm-12">
						<span><bean:message key="aclara.lectura"/></span>
						<html:text styleClass="input" property="lectura" style="width:80%" maxlength="10"/>
					</div>
					<div class="form-group col-sm-12" align="right">
						<button  data-toggle="tooltip" title="Calcular"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if( fvalidaCampos(this.form)){fBtnMostrarSel(this.form);return false;}">
							<span class="fa fa-calculator"></span></button>
						<button  data-toggle="tooltip" title="Calcular Nuevo"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'tarifasView');">
							<span class="fa fa-undo"></span></button>
					</div>
				</div>
				<div class="form-group col-sm-8  tablenoinfo">
					<div class = "col-sm-12">
						<h4 class="text-center"><strong><bean:message key="aclara.tarifasCalc"/></strong></h4>
					</div>
					 <table align="right"  border="0" cellspacing="1" style="width:100%" class="table  table-bordered dt-responsive nowrap" >
        
            <tr class="headerTable">
				<th> <bean:message key="aclara.concepto"/></th>
                <th> <bean:message key="aclara.rango"/></th>
                <th> <bean:message key="aclara.precioUni"/></th>
                <th> <bean:message key="aclara.consumo"/></th>
                <th> <bean:message key="aclara.consTotal"/></th>
                <th> <bean:message key="aclara.subtotal"/></th>
                <th> <bean:message key="aclara.iva"/></th>
                <th> <bean:message key="aclara.total"/></th>
            </tr>
<%	        boolean toogle2 = false;                      
%>               <logic:present name="tarifasCalcular" scope="request"><logic:iterate name="tarifasCalcular" id="calcular" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
<%	            toogle2 = !toogle2;
%>	            <tr align="center" class="tableResults<%=toogle2?0:1%>"> 
                        <td><bean:write name="calcular" property="conDescription"/></td>
                        <td><bean:write name="calcular" property="ranDescription"/></td>
                        <td><bean:write name="calcular" property="ccpPrice"/></td>
                        <td><bean:write name="calcular" property="consumo"/></td>
                        <td><bean:write name="calcular" property="consumoTotal"/></td>
                        <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="calcular" property="subtotal" /></fmt:formatNumber></td>
                        <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="calcular" property="taxes"/></fmt:formatNumber></td>
                        <td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="calcular" property="total" /></fmt:formatNumber></td>
                   </tr>
                </logic:iterate></logic:present>
              <logic:present name="calcularTotal" scope="request">  
                <tr>
                   <tr><td class="tableTitle" colspan="5">&nbsp;</td>
                   <td align="right" class="fieldDis"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="calcularTotal" property="subtotal"/></fmt:formatNumber></td>
                   <td align="right" class="fieldDis"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="calcularTotal" property="taxes"/></fmt:formatNumber></td>
                   <td align="right" class="fieldDis"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="calcularTotal" property="total"/></fmt:formatNumber></td></tr>
                <tr>
              </logic:present>
    </table>
					<%-- <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
						<thead>
							<tr class="headerTable">
								<th> <bean:message key="aclara.concepto"/></th>
								<th> <bean:message key="aclara.rango"/></th>
								<th> <bean:message key="aclara.precioUni"/></th>
								<th> <bean:message key="aclara.consumo"/></th>
								<th> <bean:message key="aclara.consTotal"/></th>
								<th> <bean:message key="aclara.subtotal"/></th>
								<th> <bean:message key="aclara.iva"/></th>
								<th> <bean:message key="aclara.total"/></th>
							</tr>
						</thead>
						<%	        boolean toogle2 = false;%>
						<tbody>
							<logic:present name="tarifasCalcular" scope="request">
								<logic:iterate name="tarifasCalcular" id="calcular" type="com.tecmty.db.bean.AclaracionEdoCtaVO">
								<%toogle2 = !toogle2;%>
									<tr  class="tableResults<%=toogle2?0:1%>">
										<td><bean:write name="calcular" property="conDescription"/></td>
										<td><bean:write name="calcular" property="ranDescription"/></td>
										<td><bean:write name="calcular" property="ccpPrice"/></td>
										<td><bean:write name="calcular" property="consumo"/></td>
										<td><bean:write name="calcular" property="consumoTotal"/></td>
										<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="calcular" property="subtotal" /></fmt:formatNumber></td>
										<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="calcular" property="taxes"/></fmt:formatNumber></td>
										<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="calcular" property="total" /></fmt:formatNumber></td>
									</tr>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable3">
						<logic:present name="calcularTotal" scope="request">
						<thead>
							<tr>
								<th> <bean:message key="aclara.subtotal"/></th>
								<th> <bean:message key="aclara.iva"/></th>
								<th> <bean:message key="aclara.total"/></th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td class="tableTitle" colspan="5">&nbsp;</td>
								<td class="fieldDis"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="calcularTotal" property="subtotal"/></fmt:formatNumber></td>
								<td class="fieldDis"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="calcularTotal" property="taxes"/></fmt:formatNumber></td>
								<td class="fieldDis"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="calcularTotal" property="total"/></fmt:formatNumber></td>
							</tr>
						</tbody>						
						</logic:present>
					</table> --%>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
						<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
			</div>
		</div>
	</div>
</div>
<logic:present name="mayorLecturaCapturada" scope="request">
	<script type="text/javascript">
	ALERTAGENERAL('<bean:write name="mayorLecturaCapturada"/>');
    </script>
</logic:present>
</html:form>