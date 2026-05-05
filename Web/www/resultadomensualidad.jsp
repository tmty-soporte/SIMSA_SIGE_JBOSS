<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/factibilidad.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="feaId"/>
<html:hidden property="clnId"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="servicios.resultadoMensualidades"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
			<h3 class="box-title"></h3>
			<div class="box-tools pull-right">
				<div>
				</div>
			</div>
		</div>
		<div class="box-body" >
			<logic:notPresent name="busquedafactRow" scope="request">
			    <jsp:useBean id="busquedafactRow" class="com.tecmty.db.bean.ServiciosVO" scope="request"/>
			</logic:notPresent>
			
			<logic:notPresent name="feasibility" scope="request">
			    <jsp:useBean id="feasibility" class="com.tecmty.db.bean.FeasibilitiesHeaderDO" scope="request"/>
			</logic:notPresent>
			
			<logic:notPresent name="lmensualidades" scope="request">
           		<jsp:useBean id="lmensualidades" class="com.tecmty.db.bean.MovementsDO" scope="request"/>
            </logic:notPresent>
            <%--<tr><td class="headerTable" align="right"><bean:message key="servicios.titular"/>:</td>
				<td align="left" class="fieldDis"><bean:write name="busquedafactRow" property="clnApPat"/> <bean:write name="busquedafactRow" property="clnApMat"/> <bean:write name="busquedafactRow" property="clnName"/></td>
			</tr>--%>
            <div class="form-group col-sm-4">
				<span><bean:message key="factibilidad.numcliente"/>:</span>
				<div style="width:100%"><bean:write property="clnId" name="busquedaCln" scope="session"/></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="factibilidad.telefono"/>:</span>
				<div style="width:100%"><bean:write property="clnTel" name="busquedaCln" scope="session"/></div>
			</div>
			<div class="form-group col-sm-4">	
				<span><bean:message key="factibilidad.titular"/>:</span>
				<div style="width:100%"><bean:write property="clnName" name="busquedaCln" scope="session"/> <bean:write property="clnApPat" name="busquedaCln" scope="session" />  <bean:write property="clnApMat" name="busquedaCln" scope="session" /></div>
			</div>
			<div class="form-group col-sm-4">
            	<span><bean:message key="factibilidad.telefono2"/>:</span>
            	<div style="width:100%"><bean:write property="clnTel2" name="busquedaCln" scope="session"/></div>
            </div>
        	<div class="form-group col-sm-4">
        		<span><bean:message key="factibilidad.curp"/>:</span>
        		<div style="width:100%"><bean:write property="clnCURP" name="busquedaCln" scope="session"/></div>
        	</div>
        	<div class="form-group col-sm-4">
            	<span><bean:message key="factibilidad.celular"/>:</span>
            	<div style="width:100%"><bean:write property="clnTelcel" name="busquedaCln" scope="session"/></div>
            </div>
            <div class="form-group col-sm-4">
        		<span><bean:message key="factibilidad.rfc"/>:</span>
        		<div style="width:100%"><bean:write property="clnRFC" name="busquedaCln" scope="session"/></div>
        	</div>
        	<div class="form-group col-sm-4">
            	<span><bean:message key="factibilidad.email"/>:</span>
            	<div style="width:100%"><bean:write property="clnEMail" name="busquedaCln" scope="session"/></div>
            </div>
            <div class="form-group col-sm-4">
				<span><bean:message key="factibilidad.direccion"/>:</span>
				<div style="width:100%"><bean:write property="clnAddress" name="busquedaCln" scope="session"/></div>
			</div>
			<div class="form-group col-sm-4">
            	<span><bean:message key="factibilidad.colonia"/>:</span>
            	<div style="width:100%"><bean:write property="rznName" name="busquedaCln" scope="session"/></div>
            </div>
            <div class="form-group col-sm-4">
				<span><bean:message key="servicios.enganche"/>:</span>
				<div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="feasibility" property="downPayment" /></fmt:formatNumber></div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="servicios.nummensualidad"/>:</span>
				<div style="width:100%"><bean:write name="feasibility" property="monthlyPayments"/></div>
			</div>
			<div class="form-group col-sm-4">
	 			<span><bean:message key="factibilidad.total"/>:</span>
	 			<div style="width:100%"><bean:write name="total" scope="session"/></div>
	 		</div>
	 		<!--aqui empiezan los resultados-->
	 		<div class="form-group col-sm-12" align="center">
				<table  border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="50%" >
					<tr style="font-weight:  bold;"><td class="headerGrid" align="center"><bean:message key="servicios.documento"/></td>
						<td class="headerGrid" align="center"><bean:message key="servicios.monmensual"/><br><bean:message key="servicios.pesos"/></td>
						<td class="headerGrid" align="center"><bean:message key="servicios.fecha"/><br><bean:message key="servicios.formatofecha"/></td>
					</tr>
				<%	boolean toogle = false; int i = 0;
				%><logic:present name="lmensualidades" scope="request"><logic:iterate id="lmensualidades" name="lmensualidades" >
				<%	toogle = !toogle;i++;
				%>	<tr align="center" class="tableResults<%=toogle?0:1%>">
						<td Class="headerTable" align="right"><%=i%></td>
						<td align="right"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="lmensualidades" property="movTotal" /></fmt:formatNumber></td>
						<td align="right"><bean:write name="lmensualidades" property="captureMovDateString"/></td>
					</tr>
				</logic:iterate></logic:present>
					<tr>
						<td class="headerTable" align="right" style="font-weight:  bold;"><bean:message key="servicios.subtotal"/>:</td><td colspan="2" align="center" Class="fieldDisSubtotal"><bean:write  name="subtotal"/></td>
					</tr>
					<tr>
						<td class="headerTable" align="right" style="font-weight:  bold;"><bean:message key="servicios.enganche2"/>:</td><td colspan="2" align="center" Class="fieldDisSubtotal"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="feasibility" property="downPayment"/></fmt:formatNumber></td>
					</tr>
					<tr>
						<td class="headerTable" align="right" style="font-weight:  bold;"><bean:message key="servicios.total"/>:</td><td colspan="2" align="center" Class="fieldDisSubtotal"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="feasibility" property="feaTotalAmount"/></fmt:formatNumber></td>
					</tr>
				</table>
			</div>
			<div class="form-group col-sm-12" align="right">
					<button  class="boton" title="Imprimir Factura" onclick="imprimir(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Imprimir Factura"><span class="glyphicon glyphicon-print"></span></button>
				<% if (i==0) {%>
					<button  disabled="true" class="boton"  onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-print"></span></button>
				<%} else { %>
					<button  class="boton" title="Imprimir Documentos" onclick="imprimirDocumento(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Imprimir Documentos"><span class="glyphicon glyphicon-print"></span></button>
				<% } %>
					<button  class="boton" title="Salir" onclick="fCancelar(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Salir"><span class="glyphicon glyphicon-remove"></span></button>
			</div>

<!--aqui terminan los resultados-->
</html:form>
