<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/certnoadeudo.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="estatusCambiar"/>
<html:hidden property="accId4e"/>
<html:hidden property="tipoOpcion"/>
<html:hidden property="radioOpcion"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="servicios.certificadonoadeudo"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
								<h3 class="box-title"></h3>
								<div class="box-tools pull-right">
									<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
								</div>
							</div>
		<div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >	
		
			 <logic:present name="CNA.cliente" scope="request">
			<div class="form-group col-sm-4" style="padding:0px">
				<div class="form-group col-sm-3" style="margin-top: 15px;">
					<input id="toggle-event"  type="checkbox" data-toggle="toggle" data-on="Cliente" data-off="Cuenta" checked >
				</div>
				<div class="form-group col-sm-9">
				<div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;">
			     <div class="input-group" style="width:100%" align="right">
			      <html:text maxlength="15" styleClass="input" property="accId" style="width:90%;"/>
			      <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraCuentaCNA(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
			       <span class="glyphicon glyphicon-search"></span></button>
			     </div>
			     </div>
			    </div>
			</div>
			</logic:present>
			<logic:present name="CNA.cuenta" scope="request"> 
				<div class="form-group col-sm-4" style="padding:0px">
					<div class="form-group col-sm-3" style="margin-top: 15px;">
						<input id="toggle-event"  type="checkbox" data-toggle="toggle"  data-on="Cliente" data-off="Cuenta" style="width:20%;">
					</div>
					<div class="form-group col-sm-9">
						<div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;">
						     <div class="input-group" style="width:100%" align="right">
							      <html:text maxlength="15" styleClass="input" property="accId" style="width:90%;"/>
							      <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraCuentaCNA(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							       <span class="glyphicon glyphicon-search"></span></button>
						     </div>
					    </div>
					</div>
			</div>
			</logic:present> 
			<logic:notPresent name="CNA.cuenta" scope="request"> 
			<logic:notPresent name="CNA.cliente" scope="request"> 
				<div class="form-group col-sm-4" style="padding:0px">
					<div class="form-group col-sm-3" style="margin-top: 15px;">
						<input id="toggle-event"  type="checkbox" data-toggle="toggle"  data-on="Cliente" data-off="Cuenta" style="width:20%;">
					</div>
					<div class="form-group col-sm-9">
						<div class="inpout-group-sw col-sm-12 col-lg-12" style="width:100%;  margin-top: 20px;">
						     <div class="input-group" style="width:100%" align="right">
							      <html:text maxlength="15" styleClass="input" property="accId" style="width:90%;"/>
							      <button style="width:10%" data-toggle="tooltip" title="Encontrar" class="boton" onclick="fBtnEncuentraCuentaCNA(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							       <span class="glyphicon glyphicon-search"></span></button>
						     </div>
					    </div>
					</div>
			</div>
			</logic:notPresent> 
			</logic:notPresent> 
			<!--  <div class="form-group col-sm-4">
				<html:radio value="cuenta"  property="radioOpcion" onclick="fsetTipoCobro(this.form,value)"/>Cuenta    
				<html:radio value="cliente" property="radioOpcion" onclick="fsetTipoCobro(this.form,value)"/>Cliente
			</div>-->

			<div class="form-group col-sm-8">
				<div class="form-group col-sm-6">
					<span><bean:message key="servicios.CNA"/>:</span>
					<html:text maxlength="15" style="width:100%" styleClass="input"  property="cnaId"/>
				</div>
				<div class="form-group col-sm-6">
					<logic:present name="CNA.cuenta" scope="request">
						<span><bean:message key="servicios.EstadoCNA"/>:</span>
					    <html:select style="width:100%" property="cnaStatus" styleClass="input" >
					         <html:options collection="EstatusCNA" property="key" labelProperty="value"/>
					    </html:select>
					</logic:present>
					<logic:present name="CNA.cliente" scope="request">
					    <span><bean:message key="servicios.EstadoCNA"/>:</span>
					    <html:select style="width:100%" property="cnaStatus" styleClass="input" >
					       <html:options collection="EstatusCNA.CLIENTE" property="key" labelProperty="value"/>
					    </html:select>
					</logic:present>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4 col-sm-offset-8" align="right">
					<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBuscar(this.form);" data-toggle="tooltip" title="Buscar">
						<span class="glyphicon glyphicon-cog"></span> 
					</button>
				</div>										
			</div>
		</div>
	</div>
</div>
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
			<div class="box-body">
				<%--aqui pongo el grid de los resultados de anomalia y adeudo--%>
				<logic:present name="CNA.cliente" scope="request">
				
				<logic:notPresent name="locationView" scope="request">
				    <%="<div id='locationTabla'> "%>
				</logic:notPresent>
				<logic:present name="locationView" scope="request">
				   <%="<div id='locationTabla' style=display:none> "%>
				</logic:present>
				<%--<table border="0" cellspacing="0" width="505">
					<tr>
						<td width="30%" align="right" class="headerTable" ><bean:message   key="servicios.localizacionPropiedad"/>:</td>
						<td width="70%" colspan="2" ><html:text onkeyup="fImprimirCliente2(this.form,'<%=com.tecmty.Constants.EN_FIRMA%>'); " style="width:98%" styleClass="input"  property="locProp"/></td>
					</tr>
				</table>--%>
				<%="</div>"%>
				</logic:present>
						<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
						if(keyPage != null){
							Pager pager = (Pager)session.getAttribute(keyPage);
							if(pager != null && pager.getNumPages() > 0){
								request.setAttribute("tabla",pager.getPage());
							}
						}
                        %>
                        <div class="table-responsive">
                        <div class="form-group col-sm-8">
                        	<logic:present name="CNA.cuenta" scope="request" >
                        		<logic:present name="certnoadeudo.do:certnoadeudo.servicios">
                        			<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnInserta(this.form);return false;" data-toggle="tooltip" title="Agregar"><span class="glyphicon glyphicon-plus"></span></button>
                        			<%--<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarPorPagar(this.form,'<%=com.tecmty.Constants.CON_RESULTADO%>','<%=com.tecmty.Constants.POR_PAGAR%>');return false;"><img src="img/botonporpagar1.gif" border="0" alt="Por Pagar"></button>--%>
                        			<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fImprimir(this.form,'<%=com.tecmty.Constants.CNA_PAGADO%>','<%=com.tecmty.Constants.EN_FIRMA%>',true);return false;" data-toggle="tooltip" title="En Firma"><span class="glyphicon glyphicon-pencil"></span></button>
                        		</logic:present>
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarFirmado(this.form,'<%=com.tecmty.Constants.EN_FIRMA%>','<%=com.tecmty.Constants.FIRMADO%>');return false;" data-toggle="tooltip" title="Firmado"><span class="glyphicon glyphicon-ok"></span></button>
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarEntregado(this.form,'<%=com.tecmty.Constants.FIRMADO%>','<%=com.tecmty.Constants.ENTREGADO%>');return false;"  data-toggle="tooltip" title="Entregado"><span class="glyphicon glyphicon-envelope"></span></button>
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarErrorFirmado(this.form,'<%=com.tecmty.Constants.EN_FIRMA%>','<%=com.tecmty.Constants.CNA_PAGADO%>');return false;" data-toggle="tooltip"title="Pagado (Error Impresora)"><span class="fa fa-undo"></span></button>
                        		<%-- <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fImprimirCliente3(this.form);return false;"><img src="img/botonimprimir1.gif" border="0" alt="Imprimir Certificado" title="Imprimir Certificado"></button>
                        		<button disabled="true" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fImprimirCliente3(this.form);return false;"><img src="img/botonimprimir3.gif" border="0" alt="Imprimir Certificado" title="Imprimir Certificado"></button>--%>
                        		<%-- <logic:present name="certnoadeudo.do:certnoadeudo.ventanillas"> 
                        			<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarPagado(this.form,'<%=com.tecmty.Constants.POR_PAGAR%>','<%=com.tecmty.Constants.CNA_PAGADO%>');return false;"><img src="img/botoncobrar1.gif" border="0" alt="Pagado"></button>
                        			</logic:present> --%>
                        	</logic:present>
                        	<logic:present name="CNA.cliente" scope="request">
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnInserta(this.form);return false;"  data-toggle="tooltip" title="Agregar"><span class="glyphicon glyphicon-plus"></span></button>
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fImprimir(this.form,'<%=com.tecmty.Constants.CNA_PAGADO%>','<%=com.tecmty.Constants.EN_FIRMA%>',false);return false;"  data-toggle="tooltip" title="En Firma"> <span class="glyphicon glyphicon-pencil"></span></button>
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarFirmado(this.form,'<%=com.tecmty.Constants.EN_FIRMA%>','<%=com.tecmty.Constants.FIRMADO%>');return false;" data-toggle="tooltip" title="Firmado"><span class="glyphicon glyphicon-ok"></span></button>
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarEntregado(this.form,'<%=com.tecmty.Constants.FIRMADO%>','<%=com.tecmty.Constants.ENTREGADO%>');return false;" data-toggle="tooltip" title="Entregado"><span class="glyphicon glyphicon-envelope"></span></button>
                        		<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditarErrorFirmado(this.form,'<%=com.tecmty.Constants.EN_FIRMA%>','<%=com.tecmty.Constants.CNA_PAGADO%>');return false;" data-toggle="tooltip" title="Pagado (Error Impresora)"><span class="fa fa-undo"></span></button>
                        	</logic:present>
                        </div>
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
						<logic:present name="CNA.cuenta" scope="request">
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                        <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
										<th><bean:message key="servicios.cuenta"/></th>
										<%--<th><bean:message key="servicios.anomalia"/></th>--%>
										<th><bean:message key="servicios.adeudo"/></th>
										<th><bean:message key="servicios.folio"/></th>
										<th><bean:message key="servicios.CNA"/></th>
										<%--<th><bean:message key="servicios.inspeccion"/></th>--%>
										<th><bean:message key="servicios.EstadoCNA"/></th>
										<th><bean:message key="servicios.fechacreacion"/></th>
										<th><bean:message key="servicios.fechamodificacion"/></th>
									</tr>
								</thead>
									<%	boolean toogle = false;
									%>
									<tbody>
										<logic:present name="tabla" scope="request">
											<logic:iterate name="tabla" id="CNA" type="com.tecmty.db.bean.ServiciosVO">
											<%	toogle = !toogle;
											%>
									             <tr class="tableResults<%=toogle?0:1%>">
													<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="CNA" property="accId"/>_<bean:write name="CNA" property="reqId"/>_<bean:write name="CNA" property="reqStatus"/>_<bean:write name="CNA" property="folId"/></html:multibox></td>
													<td><bean:write name="CNA" property="accId"/>
													<%--<td><bean:write name="CNA" property="anmDescription"/></td>--%>
													<td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="CNA" property="adeudo"/></fmt:formatNumber></td>
													<td><bean:write name="CNA" property="folId"/></td>
													<td><bean:write name="CNA" property="reqId"/></td>
													<%--<td><bean:write name="CNA" property="insId"/></td>--%>
													<td><bean:write name="CNA" property="reqStatus"/></td>
													<td><bean:write name="CNA" property="createdDateTimeString"/></td>
													<td><bean:write name="CNA" property="lastUpdateDateTimeString"/></td>
									             </tr>
											</logic:iterate>
										</logic:present>
									</tbody>
							</table>
						</logic:present>
						<%--- AQUI EMPIEZA PARA UN CLIENTE --%>
						<logic:present name="CNA.cliente" scope="request">
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>
                                        <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked);fOcultaLoc(this.form);"/></th>
										<th><bean:message key="servicios.cliente"/></th>
										<th><bean:message key="servicios.folio"/></th>
										<th><bean:message key="servicios.CNA"/></th>
										<th><bean:message key="servicios.EstadoCNA"/></th>
										<th><bean:message key="servicios.fechacreacion"/></th>
										<th><bean:message key="servicios.fechamodificacion"/></th>
									</tr>
								</thead>
									<%	boolean toogle = false;
									%>
									<tbody>
										<logic:present name="tabla" scope="request">
											<logic:iterate  name="tabla" id="CNA" type="com.tecmty.db.bean.ServiciosVO">
											<%	toogle = !toogle;
											%>
									             <tr class="tableResults<%=toogle?0:1%>">
													<td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);fOcultaLoc(this.form)"><bean:write name="CNA" property="clnId"/>_<bean:write name="CNA" property="reqId"/>_<bean:write name="CNA" property="reqStatus"/>_<bean:write name="CNA" property="folId"/></html:multibox></td>
													<td><bean:write name="CNA" property="clnId"/>
													<td><bean:write name="CNA" property="folId"/></td>
													<td><bean:write name="CNA" property="reqId"/></td>
													<td><bean:write name="CNA" property="reqStatus"/></td>
													<td><bean:write name="CNA" property="createdDateTimeString"/></td>
													<td><bean:write name="CNA" property="lastUpdateDateTimeString"/></td>
									             </tr>
											</logic:iterate>
										</logic:present>
									</tbody>
							</table>
						</logic:present>	
						<!--aqui terminan los resultados-->
                                                </div>
			</div>
		</div>
	</div>
</div>		   
<logic:present name="CNA.error" scope="request">
  <div align="center" class="error"><html:errors property="CNA.error"/></div>
</logic:present>
 <logic:present name="ImprimeA" scope="request">
    <script language="javaScript" type="text/javascript">
	    forma=document.forms[0];
	    window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
	    forma.target = '_detail';
	    forma.axn.value = 'printCNA';
	    forma.submit();
	    forma.target = '_mainWin';
	</script>
</logic:present>
<logic:present name="ImprimeC" scope="request">
	<script language="javaScript" type="text/javascript">
	    forma=document.forms[0];
	    window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
	    forma.target = '_detail';
	    forma.axn.value = 'printCNACliente';
	    forma.submit();
	    forma.target = '_mainWin';
	</script>
</logic:present>
<!--aqui terminan los resultados-->
</html:form>