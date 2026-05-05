<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->




<html:form method="post" action="/facturaCliente.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="auxfol"/>
<html:hidden property="auxcln"/>
	<!DOCTYPE html>
<logic:notPresent name="datoscliente" scope="request">
<jsp:useBean id="datoscliente" class="com.tecmty.db.bean.ClientsVO" scope="request"/>
</logic:notPresent>

	<logic:present name="alertaInsercion" scope="request">
	<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
	</logic:present>
	
	<div class="col-sm-12 col-centered ">
			<h2 class="text-center"><strong><bean:message key="facturaCliente.title"/></strong></h2>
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
					
					<div class="box-body" onkeypress="return submitUser(event, document.forms[0]);" >
						<div class="form-group col-sm-4">
							<span><bean:message key="facturaCliente.folio"/></span>	
                            <div class="input-group col-sm-12 col-lg-12" style="width:100%;">
	                            <div class="input-group" style="width:100%; ">
	                            	<html:text style="width:90%" maxlength="19" styleClass="input" property="folId"/>
									<button  data-toggle="tooltip" title="Encontrar" style="width:10%" class="boton" onclick="fBtnEncuentraFolio(document.forms[0],this.name); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">        
	                            	<span class="glyphicon glyphicon-search"></span></button>
	     						</div>
     						</div>
                        </div>
						<div class="form-group col-sm-4">
							<span><bean:message key="facturaCliente.cliente"/></span>
                            <div class="input-group col-sm-12 col-lg-12" style="width:100%;">
	                            <div class="input-group" style="width:100%; ">
	                            <logic:equal name="cajaCliente" value="OK">
		                            <html:text style="width:90% " maxlength="19" styleClass="input" property="clnId"/>
		                            <button  data-toggle="tooltip" title="Encontrar" style="width:10%" class="boton" onclick="fBtnEncuentraCliente(document.forms[0],this.name); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
		                            <span class="glyphicon glyphicon-search"></span></button>
		                        </logic:equal>
		                        <logic:notEqual name="cajaCliente" value="OK">
		                            <html:text style="width:90% " maxlength="19" styleClass="inputDis" property="clnId"  disabled="true" />
		                            <button  data-toggle="tooltip" title="Encontrar" style="width:10%" name="cajaClnInv" class="boton" disabled="true" onclick="" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" >
		                            <span class="glyphicon glyphicon-search"></span></button>
		                        </logic:notEqual>
	     						</div>
     						</div>
                        </div>
                        <div class="form-group col-sm-12">
			                <div class="form-group col-sm-4" >
			                  <span><bean:message key="facturaCliente.cliente"/></span><br>
			                  <bean:write name="datoscliente" property="clnId"/>
			                </div>
			                <div class="form-group col-sm-4" >
			                  <span><bean:message key="facturaCliente.titular"/></span><br>
			                  <bean:write name="datoscliente" property="nombre"/>
			                </div>
			                <div class="form-group col-sm-4" >
			                  <span><bean:message key="facturaCliente.direccion"/></span><br>
			                  <bean:write name="datoscliente" property="clnDirFis"/>
			                 </div>
		                 </div>
		                 <div class="form-group col-sm-12" align="right">
			                 <button  data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalida(this.form))fBtnSubmit(this.form,'findfolio'); return false;">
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
						
						<div class="form-group col-sm-6">
				            <logic:equal name="habilitar" value="OK">
				                <button  data-toggle="tooltip" title="Imprimir Factura" name="botImp" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="verificaStatusFolio(this.form); return false;">
				                <span class="glyphicon glyphicon-print"></span></button>
				            </logic:equal>
				            <logic:notEqual name="habilitar" value="OK">
				                 <button  data-toggle="tooltip" title="" name="botImp" class="boton" disabled>
				                <span class="glyphicon glyphicon-print"></span></button>
				            </logic:notEqual>
				            <logic:equal name="habilitarC" value="OK">
				                <button  data-toggle="tooltip" title="Cancelar Factura" name="botImpC" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="valCamposC(this.form); return false;">
				                <span class="glyphicon glyphicon-remove"></span></button>
				            </logic:equal>
				            <logic:notEqual name="habilitarC" value="OK">
				                 <button  data-toggle="tooltip" title="" name="botImpC" class="boton" disabled>
				                <span class="glyphicon glyphicon-remove	"></span></button>
				            </logic:notEqual>
						</div>
						<div class="form-group col-sm-6" align="right">
							<button  data-toggle="tooltip" title="Cancelar" class="boton" onclick="fBtnCancelar(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="fa fa-ban"></span></button>
						</div>
<!--aqui terminan los botones de edicion-->
<!--aqui empieza el grid de resultados-->
						<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
							<thead>
								<tr class="headerGrid">
									<th><bean:message key="facturaCliente.concepto"/></th>
							        <th><bean:message key="facturaCliente.periodo"/></th>
									<th><bean:message key="facturaCliente.cantidad"/></th>
							        <th><bean:message key="facturaCliente.precio"/></th>
							        <th><bean:message key="facturaCliente.subtotal"/></th>
							        <th><bean:message key="facturaCliente.estado"/></th>
                					<th><bean:message key="facturaCliente.total"/></th>
                				</tr>
                			</thead>
							<%	boolean toogle = false;%>
							<tbody>
								<logic:present name="tabla" scope="request">
									<logic:iterate name="tabla" id="folios" type="com.tecmty.db.bean.HisInvoiceFoliosVO">
									<%	toogle = !toogle; %>
							<tr class="tableResults<%=toogle?0:1%>">
								<td><bean:write name="folios" property="conDescription"/></td>
								<td><bean:write name="folios" property="movApplyPeriod"/></td>
								<td><bean:write name="folios" property="movQuantity"/></td>
								<td><bean:write name="folios" property="movPrice"/></td>
								<td><bean:write name="folios" property="movSubtotal"/></td>
								<td><bean:write name="folios" property="movsDescription"/></td>
				                <td><bean:write name="folios" property="movTotal"/></td>
							</tr>
						</logic:iterate></logic:present>
						</table>
				<!--aqui termina el grid de resultados-->
					</div>
				</div>
			</div>
		</div>
<logic:present name="llamaImprimir" scope="request">
	<script type="text/javascript">valCampos(document.forms[0]);</script>
</logic:present>
		
<logic:present name="clienteInexistente">
    <script>
    ALERTAGENERAL('<bean:write name="clienteInexistente"/>');
    </script>
</logic:present>
<logic:present name="facturacompleta">
    <script>
    ALERTAGENERAL('<bean:write name="facturacompleta"/>');
    </script>
</logic:present>
<logic:present name="facturacompletacancelada">
    <script>
    ALERTAGENERAL('<bean:write name="facturacompletacancelada"/>');
    </script>
</logic:present>
<logic:present name="clienteyaFact">
    <script>
    ALERTAGENERAL('<bean:write name="clienteyaFact"/>');
    </script>
</logic:present>
 <logic:present name="rfcVacio2">
     <script type="text/javascript">
     ALERTAGENERAL('<bean:write name="rfcVacio2"/>');
</script>
</logic:present>

<!--aqui terminan los resultados-->
<logic:present name="error" scope="request">
    <script type="text/javascript">
    ALERTAGENERAL('<bean:write name="error"/>');
    </script>
</logic:present>
</html:form>