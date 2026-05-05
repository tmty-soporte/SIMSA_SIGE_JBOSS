<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="javax.servlet.http.HttpServletRequest"%>
<%@ page import="com.tecmty.util.ComboBean"%>

<%!	String buildOptions(List lista){
		StringBuffer sbRet = new StringBuffer("");
		for(Iterator i = lista.iterator(); i.hasNext();){
			ComboBean cbTmp = (ComboBean)i.next();
			sbRet.append("<option value='").append(cbTmp.getKey()).append("'>").append(cbTmp.getValue()).append("</option>");
		}
		return sbRet.toString();
	}
%>
<!--aqui terminan los taglibs requeridos -->
          <html:form method="post" action="/generarEntrega.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:errors property="errorBD"/>
            
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="generarutas.generaRutasEntrega"/></strong></h2>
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
					<span><bean:message key="generarutas.subsistema"/></span>
					<html:select styleClass="input" property="subsistema"  style="width:100%">
					<html:options collection="subsistemaGE" property="subId" labelProperty="subName"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="generarutas.sector"/></span>
					<html:select styleClass="input" property="sector" style="width:100%">
					<html:options collection="sectoresGE" property="secId" labelProperty="secName"/></html:select>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button  data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnEntrega(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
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
                           <div class="table-responsive">     
					<logic:notPresent name="fueraPeriodo" scope="request">
						<logic:equal name="disabled" value="false" scope="request">
							<div class="form-group col-sm-4">
								<button class="boton" onclick="fBtnAgregarSubRuta(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Agregar">
								<span class="glyphicon glyphicon-plus"></span></button>
								<button class="boton" onclick="fBtnBorrarSubRuta(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Borrar">
								<span class="glyphicon glyphicon-trash"></span></button>
								<button class="boton" onclick="calculaRangos(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Calcula Rangos">
								<span class="fa fa-calculator"></span></button>
							</div>
						</logic:equal>
					</logic:notPresent>
					<logic:notPresent name="fueraPeriodo" scope="request">
						<logic:equal name="disabled" value="false" scope="request">
							<div class="form-group col-sm-4">
								<button class="boton" onclick="fBtnAgregarSubRuta(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Agregar">
								<span class="glyphicon glyphicon-plus"></span></button>
								<button class="boton" onclick="fBtnBorrarSubRuta(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Borrar">
								<span class="glyphicon glyphicon-trash"></span></button>
								<button class="boton" onclick="calculaRangos(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Calcula Rangos">
								<span class="fa fa-calculator"></span></button>
							</div>
						</logic:equal>
					</logic:notPresent>
					<logic:notPresent name="fueraPeriodo" scope="request">
						<logic:equal name="disabled" value="false" scope="request">
							<div class="form-group col-sm-4">
								<span><bean:message key="generarutas.numeroctas"/></span>
								<html:text styleClass="input" property="numCuentas" style="border:none;width:100%" readonly="true"/>
							</div>
						</logic:equal>
					</logic:notPresent>
					
					<logic:present name="tabla" scope="request">
						<div class="form-group col-sm-4">
							<button data-toggle="tooltip" title="OK" name=btnValidate class="boton" onclick="if(validaRangos(this.form)){fBtnSubmitOrdena(this.form);btnValidate.disabled='true';};return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="glyphicon glyphicon-cog"></span></button>
						</div>
					</logic:present>
                    <logic:notPresent name="tabla" scope="request">
                    	<div class="form-group col-sm-4">
                    		<button data-toggle="tooltip" title="OK" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    		<span class="glyphicon glyphicon-ok "></span></button>
                    	</div>
                    </logic:notPresent>
				<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th></th>
								<th><bean:message key="generarutas.subRuta"/></th>
								<th><bean:message key="generarutas.rango"/></th>
								<th><bean:message key="generarutas.notificador"/></th>
								<th><bean:message key="generarutas.notificadorAnterior"/></th>
							</tr>
						</thead>
						<%	boolean toogle = false; %>
						<tbody>
						<logic:present name="tabla" scope="request">
							<logic:iterate name="tabla" id="rutas" type="com.tecmty.db.bean.DeliveryRangeDO">
							<%	toogle = !toogle; %>
								<tr class="tableResults<%=toogle?0:1%>">
									<td><html:multibox property="cbId"><bean:write name="rutas" property="pk"/></html:multibox></td>
									<td><bean:write name="rutas" property="subRouteId"/></td>
									<td><logic:notEqual value="-1" name="rutas" property="range">
										<input style="width:80%;height:15px;text-align:center;" onkeypress="if(obtenTecla(event)=='13') return false; else return true;"  onkeyup="sumaRangos(event,this.form);" name="rango_<bean:write name="rutas" property="pk"/>" class="tableResults<%=toogle?0:1%>" value="<bean:write name="rutas" property="range"/>"/>
										</logic:notEqual>
										<logic:equal value="-1" name="rutas" property="range">
										<input style="width:80%;height:15px;text-align:center;" onkeypress="if(obtenTecla(event)=='13') return false; else return true;" onkeyup="sumaRangos(event,this.form);" name="rango_<bean:write name="rutas" property="pk"/>" class="tableResults<%=toogle?0:1%>" value=""/>
										</logic:equal></td>
									<td><select class="input" name="notificador_<bean:write name="rutas" property="pk"/>" style="height:17px;font-size:8pt;font-family:Tahoma;">
											<%=buildOptions((List)request.getAttribute("comboNotificadores"))%></select></td>
									<td><bean:write name="rutas" property="notificador"/></td>
									</tr>
								</logic:iterate>
								<tr class="tableResults<%=toogle?0:1%>">
									<td></td>
									<td></td>
									<td><html:text  styleClass="input" property="totalRangos" style="width:80%;height:15px;text-align:center;" readonly="true"/></td>
									<td></td>
									<td></td>
								</tr>
								<tr class="tableResults<%=toogle?0:1%>">
									<td></td>
									<td></td>
									<td><html:text  styleClass="input" property="cuentasFaltantes" style="width:80%;height:15px;text-align:center;color:red;border-color:red;font-weight: bold;" readonly="true"/></td>
									<td></td>
									<td></td>
								</tr>
							</logic:present>
						</tbody>
					</table>
                                        </div>
				</div>
			</div>
		</div>
	</div>
	<html:errors property="errorBD"/>
	<script type="text/javascript">
		function fLoad(){
			sumaRangos(document.forms[0]);
		}
	</script>
	<logic:present name="finalizado" scope="request">
		<script type="text/javascript">
			ALERTAGENERAL('<bean:write name="finalizado"/>');
		</script>
	</logic:present>
	<logic:present name="fueraPeriodo" scope="request">
		<script type="text/javascript">
			ALERTAGENERAL('<bean:write name="fueraPeriodo"/>');
		</script>
	</logic:present>
</html:form>
