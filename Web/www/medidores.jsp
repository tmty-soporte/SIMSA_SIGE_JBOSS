<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/medidores.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="llaveDuplicada" value=""/>
<html:hidden property="datosCapturados" value=""/>

<script type="text/javascript">
	function fAlerta(alerta){
		ALERTAGENERAL(alerta);
	}
</script>
<!DOCTYPE html>
<logic:present name="alertaInsercion" scope="request">

<script type="text/javascript">ALERTAGENERAL("<bean:write name="alertaInsercion"/>");</script>

</logic:present>

<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="medidores.title2"/></strong></h2>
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
			<div class="form-group col-sm-12" align="center">
				<span><bean:message key="medidores.datos"/></span>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.numPO"/></span>
					<html:text style="width:100%" styleClass="input" property="metPO4e" maxlength="10"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.Nfactura"/></span>
					<html:text  styleClass="input" property="metInvoice4e" onblur="fcambiaMayuscula(this.form.metInvoice4e)" style="width:100%" maxlength="20"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.Ffactura"/></span>
					<div class="input-group date datetimepicker" style="width:100%">
						<html:text onclick="fLimpiarFecha(this.form)" style="height: 25px" styleClass="input-sm form-control" property="metInvoiceDate4e" readonly="true"/>
						<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
					</div>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.prefijo"/></span>
					<html:text style="width:100%" styleClass="input" property="prefijoId4e" maxlength="3"/>
				</div>
				<div class="form-group col-sm-4">
					<span><%-- <bean:message key="medidores.numSeriesIni"/> --%>N° Serie </span>
					<div class="input-daterange input-group">
						<span class="input-group-addon" style="font-size=11px;">Del</span>
						<html:text style="width:100%;text-align: left; " styleClass="input" property="inicialId" maxlength="14"/>
						<span class="input-group-addon" style="font-size=11px;"><bean:message key="medidores.numSeriesFin"/></span>
						<html:text style="width:100%;text-align: left;"  styleClass="input" property="finalId" maxlength="14"/>
					</div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.sufijo"/></span>
					<html:text style="width:100%" styleClass="input" property="sufijoId4e" maxlength="3"/>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.diametro"/></span>
					<html:select styleClass="input" property="dmtId4e" style="width:100%">
					<html:options collection="diametrosInsert.DMTID" property="dmtId"
					labelProperty="dmtDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.marca"/></span>
					<html:select styleClass="input" property="mbrId4e" style="width:100%">
					<html:options collection="marcasInsert.MBRID" property="mbrId"
					labelProperty="mbrDescription"/></html:select>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.tipo"/></span>
					<html:select styleClass="input" property="mtypId4e" style="width:100%">
					<html:options collection="tiposInsert.MTYPID" property="mtypId"
					labelProperty="mtypDescription"/></html:select>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="medidores.tope"/></span>
					<html:text style="width:100%" styleClass="input" property="maxTope" maxlength="10"/>
				</div>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button data-toggle="tooltip" title="Buscar"  class="boton" name="btnPlay" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCampos(this.form,'busqueda')){ fInactivar(this.form); fBtnBuscar(this.form);} else return false;"><span class="glyphicon glyphicon-cog"></span></button>
				<button data-toggle="tooltip" title="Añadir"  name="btnAnade" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCampos(this.form,'inserta')){ fInactivar(this.form); fBtnInsertarMasivo(this.form);} else return false;"><i class="fa fa-plus"></i></button>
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
		}
		%>
         <div class="table-responsive">       
		<div class="form-group col-sm-4">
			<button data-toggle="tooltip" title="Elimina"  name="btnBorrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fInactivar(this.form); fBtnBorrarCapturas(this.form);return false;">
				<span class="glyphicon glyphicon-trash"></span></button>
				<button data-toggle="tooltip" title="Guardar"  name="btnGuardar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fInactivar(this.form); return fBtnGuardarCapturas(this.form);">
					<span class="glyphicon glyphicon-floppy-disk"></span></button>
				</div>
				<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
					<thead>
						<tr>
							<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
							<th><bean:message key="medidores.serie"/></th>
							<th><bean:message key="medidores.marca"/></th>
							<th><bean:message key="medidores.diametro"/></th>
							<th><bean:message key="medidores.tipo"/></th>
							<th><bean:message key="medidores.status"/></th>
						</tr>
					</thead>
					<%	boolean toogle = false;%>
					<tbody>
						<logic:present name="tabla" scope="request">
						<logic:iterate name="tabla" id="medidores" type="com.tecmty.db.bean.MetersVO">
						<%toogle = !toogle;%>
						<tr class="tableResults<%=toogle?0:1%>">
							<td style="width:20px"><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="medidores" property="pk"/></html:multibox></td>
							<td style="width:100px" align="center"><bean:write name="medidores" property="metId"/></td>
							<td style="width:80px"><bean:write name="medidores" property="mbrDescription"/></td>
							<td style="width:130px"><bean:write name="medidores" property="dmtDescription"/></td>
							<td style="width:250px"><bean:write name="medidores" property="mtypDescription"/></td>
							<td style="width:70px"><bean:write name="medidores" property="mtsDescription"/></td>
						</tr>
					</logic:iterate></logic:present>
				</tbody>
				
				<logic:present name="llaveDuplicada" scope="request">
				<script>ALERTAGENERAL('Imposible Capturar los Datos Ingresados<br>Existen N° Serie de Medidor Duplicados'); </script>
			</logic:present>
			<logic:present name="datosEnCaptura" scope="request">
			<script> ALERTAGENERAL('Imposible Guardar<br>No existen Datos Capturados');</script>
		</logic:present>
	</table>
        
	<logic:present name="llaveDuplicada" scope="request"><script>fInactivarDuplicado(document.forms[0]);</script></logic:present>
</div>
</div>
</div>
</div>
</div>
</html:form>
 <%-- <logic:notPresent name="llaveDuplicada" scope="request">
    <tr>
        <td align="left">
    </td>
    <td align="right">
    <!--aqui empiezan los botones de navegacion-->
	<table cellspacing="0" cellpadding="0"><tr><td>
    <%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
	if(keyPage != null){
		Pager pager = (Pager)session.getAttribute(keyPage);
		if(pager != null && pager.getNumPages() > 0){
			out.println( pager.isFirst() ? "<span class=\"inputDis\">&lt;&lt;</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.first');return false;\">&lt;&lt;</a>");
			out.println(!pager.hasPrev() ? "<span class=\"inputDis\">&lt;</span>"     : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.prev');return false;\">&lt;</a>"     );
			for(int i=pager.getIRange();i<=pager.getFRange();i++)
				out.println(i == pager.getCurrentPage() ? "<span class=\"inputDis\">" + i + "</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.jump'," + i + ");return false;\">" + i + "</a>");
			out.println(!pager.hasNext() ? "<span class=\"inputDis\">&gt;</span>"     : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.next');return false;\">&gt;</a>"    );
			out.println(pager.isLast()   ? "<span class=\"inputDis\">&gt;&gt;</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.last');return false;\">&gt;&gt;</a>");
		  request.setAttribute("tabla",pager.getPage());
		}
	}
    %><logic:present name="pager.pageSizes" scope="session">
        <html:select property="sel" styleClass="input" onchange="fBtnSubmit(document.forms[0],'pager.setPg',this.value);return false;"><html:options name="pager.pageSizes"/></html:select>
    </logic:present>
    </td></tr></table>
    <!--aqui terminan los botones de navegacion-->
    </td>
    </tr>
    </logic:notPresent>
    <logic:present name="llaveDuplicada" scope="request">
    <%
        String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
        Pager pager = (Pager)session.getAttribute(keyPage);
        request.setAttribute("tabla",pager.getPage());
    %>
    </logic:present> --%>