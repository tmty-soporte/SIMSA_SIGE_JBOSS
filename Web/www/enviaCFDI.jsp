<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<html:form method="post" action="/enviaCFDI.do">

<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="error"/>
<!--aqui empiezan los filtros-->

	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong><bean:message key="correo.titulo"/></strong></h2>
    </div>
    <div class="col-sm-12 col-centered">
  		<div class="box box-default">
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" 
						title="Minimizar"><i class="fa fa-minus"></i>
					</button>
					<div>
					</div>
				</div>
			</div>

	<div class="box-body" onkeypress="return submitUser(event, document.forms[0]);" >
				<div class="form-group col-sm-4">
					<span><bean:message key="correo.serie"/></span>
					<html:text styleClass="input" property="serie" style="width:100%;" maxlength="10"/>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="correo.folio"/></span>
					<html:text styleClass="input" property="folio" style="width:100%;" maxlength="10"/>
				</div>
				<div class="form-group col-sm-12" align="right">
					<button name="btnBuscar" onclick="fBuscarCFDI(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Buscar">
					<span class="glyphicon glyphicon-cog"></span></button>
				</div>
			</div>
		</div>
	</div>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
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
                     		<!-- changed from logic:equal infoCFDI = ok to logic:present -->
				            <logic:present name="infoCFDI" scope="request">
				                <button data-toggle="tooltip" title="Enviar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fForwardEnviarCorreo(this.form);">
								<i class="fa fa-envelope"></i></button>
        						<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fEnviarCorreo(this.form);">
								<i class="fa fa-hand-pointer-o"></i></button>
   							</logic:present>
				            <logic:present name="infoCFDI" scope="request">
                 				<button class="boton" disabled>
				                <i class="fa fa-print"></i></button>
                        	</logic:present>
                      	</div>
			<!--aqui empieza el grid de resultados-->
			<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
		<thead>
			<tr class="headerGrid">
              <th><bean:message key="correo.serie"/></th>
              <th><bean:message key="correo.folio"/></th>
              <th><bean:message key="correo.tipo"/></th>
              <th><bean:message key="correo.fecha"/></th>
              <th><bean:message key="correo.nombre"/></th>
              <th><bean:message key="correo.correo"/></th>
			</tr>
		</thead>

	<%	boolean toogle = false;
%>
<tbody>
<logic:present name="infoCFDI" scope="request">
<logic:iterate name="infoCFDI" id="correo" type="com.tecmty.db.bean.HisInvoiceXMLVO">
<%	toogle = !toogle; %>	
		<tr class="tableResults<%=toogle?0:1%>">
		<td><bean:write name="correo" property="serie"/></td>
        <td><bean:write name="correo" property="folio"/></td>
        <td><bean:write name="correo" property="tipoDocFiscal"/></td>
        <td><bean:write name="correo" property="datetimeEmission"/></td>
        <td><bean:write name="correo" property="nombre"/></td>
        <td><bean:write name="correo" property="email"/></td>
	</tr>
</logic:iterate></logic:present>
<logic:notPresent name="infoCFDI" scope="request"><tr align="center" class="tableResults0"><td colspan="6" class="error" align="center">SIN DATOS</td></tr></logic:notPresent>

							</tbody>
					</table>
                                        </div>
				</div>
			</div>
	</div>
</div>
<!--aqui terminan los resultados-->
<logic:present name="Alert" scope="request">
    <script type="text/javascript">
                    alert('<bean:write name="Alert"/>');
                    </script>
</logic:present>

<logic:notPresent name="Alert" scope="request">
    <script type="text/javascript">
                    </script>
</logic:notPresent>
</html:form>