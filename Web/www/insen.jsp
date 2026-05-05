<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/catinsen.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="insen.title"/></strong></h2>
	</div> 
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
	 	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
			</div>
			<div class="box-body" onkeypress="return submitUser(event, document.forms[0]);">
	<logic:present name="insen.folioinsen">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="insen.folioinsen"/>');
        </script>
	</logic:present>
        <logic:present name="cuentaErrorDuplicada">
        <script type="text/javascript">
        ALERTAGENERAL('Imposible realizar el Descuento. La cuenta ya ha sido registrada');
        </script>
	</logic:present>
				<div class="form-group col-sm-4">
					<span><bean:message key="insen.cuenta"/></span>
					<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
						<div class="input-group" style="width:100%; ">
							<html:text maxlength="14" styleClass="input" property="accId"  style="width:90%;"/>
							<button style="width:10%;" data-toggle="tooltip" title="Encontrar" class="botonSmall"  onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-search"> </span></button>
						</div>
					</div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="insen.folINSEN"/>:</span>
					<html:text styleClass="input" property="inseInsenFolio" style="width:100%"/>
				</div>
				<div class="form-group col-sm-4">
					<span>Actualizado</span>
					<logic:present name="insen.buscaActualizados" scope="session">
						<html:select property="buscaActualizado" styleClass="input" style="width:100%">
						<html:options collection="insen.buscaActualizados" property="key" labelProperty="value"/></html:select>
					</logic:present>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="insen.folIFE"/>:</span>
					<html:text styleClass="input" property="inseIfeFolio" style="width:100%"/>
				</div>
                                
                                <div class="form-group col-sm-4">
                                  <span><bean:message key="insen.fechaverificacion"/></span>
                                  <div class="input-group date datetimepicker col-sm-4" style="width: 100%">
                                    <html:text onclick="fLimpiarFecha(this.form, 'FVerificacionBus');" style="height: 25px;text-align: left;" styleClass="input-sm form-control" styleId="FVerificacionBus" property="FVerificacionBus" readonly="true"/>
                                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                  </div>
                                </div>

                                <div class="form-group col-sm-4">
                                  <span><bean:message key="insen.fechavencimiento"/></span>
                                  <div class="input-group date datetimepicker col-sm-4" style="width: 100%">
                                    <html:text onclick="fLimpiarFecha(this.form, 'FVencimientoBus');" style="height: 25px;text-align: left;" styleClass="input-sm form-control" styleId="FVencimientoBus" property="FVencimientoBus" readonly="true"/>
                                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                  </div>
                                </div>
				
                                  <div class="form-group col-sm-4">
                                  <span><bean:message key="insen.fechainscripcion"/></span>
                                  <div class="input-group date datetimepicker col-sm-4" style="width: 100%">
                                    <html:text onclick="fLimpiarFecha(this.form, 'FInscripcionBus');" style="height: 25px;text-align: left;" styleClass="input-sm form-control" styleId="FInscripcionBus" property="FInscripcionBus" readonly="true"/>
                                    <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                  </div>
                                </div>

				<div class="form-group col-sm-12" align="right">
					<button data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fBtnBusqueda(this.form);">
					<span class="glyphicon glyphicon-cog"></span></button>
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
						<button data-toggle="tooltip" title="Alta INSEN" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
	                		INSEN</button>
	                	<button data-toggle="tooltip" title="Ahorradores" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAhorradores(this.form)">
	                	<span class="fa fa-money"></span></button>
	                </div>
	                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
	                	<thead>
	                		<tr class="headerGrid">
                        <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                        <th><bean:message key="insen.cuenta"/></th>
                        <th>Nombre</th>
                        <th><bean:message key="insen.folINSEN"/></th>
                        <th><bean:message key="insen.folIFE"/></th>
                        <th>Estado Beneficiario</th>
                        <th><bean:message key="insen.fVeri"/></th>
                        <th><bean:message key="insen.fVenc"/></th>
                        <th><bean:message key="insen.fInsc"/></th>
	                		</tr>
	                	</thead>
	                	<%	boolean toogle = false;%>
	                	<tbody>
	                		<logic:present name="tabla" scope="request">
	                			<logic:iterate name="tabla" id="insen" type="com.tecmty.db.bean.CatInsenVO">
	                				<%toogle = !toogle;%>
	                				<tr class="tableResults<%=toogle?0:1%>">
                            <td><html:multibox property="cbId" value='<%=insen.getAccId()%>' onclick="checkIt(this.form.cbAll,this.checked); fllave(this);"><bean:write name="insen" property="pk"/></html:multibox></td>
                            <td><bean:write name="insen" property="accId"/></td>
                            <td ><bean:write name="insen" property="clienteName"/></td>
                            <td><bean:write name="insen" property="inseInsenFolio"/></td>
                            <td><bean:write name="insen" property="inseIfeFolio"/></td>
                            <td><bean:write name="insen" property="inseStatus"/></td>
                            <td><bean:write name="insen" property="inseVerificationDateString"/></td>
                            <td><bean:write name="insen" property="inseExpireDateString"/></td>
                            <td><bean:write name="insen" property="inseInscriptionDateString"/></td>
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