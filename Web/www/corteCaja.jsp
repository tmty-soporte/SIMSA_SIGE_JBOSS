<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->
<FORM name="f1">

</form>
            <html:form method="post" action="/corteCaja.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
     
		<div class="col-sm-12 col-centered ">
			<h2 class="text-center"><strong><bean:message key="corteC.title2"/></strong></h2>
		</div> 
		<div class="col-sm-12 col-centered">
			<div class="box box-default">
		 	<!--aqui empiezan los filtros-->
				<div class="box-header with-border" >
					<h3 class="box-title"></h3>
				</div>
				<div class="box-body">
					<div class="form-group col-sm-3">
						<span><bean:message key="corteC.caja"/></span>
						<div style="width:100%"><bean:write name="aperturaCaja" property="cdskId" scope="session"/></div>
					</div>
					<div class="form-group col-sm-3">
						<span><bean:message key="corteC.usuario"/></span>
						<div style="width:100%"><bean:write name="aperturaCaja" property="usuarioName" scope="session"/></div>
					</div>
					<div class="form-group col-sm-3">
						<span><bean:message key="corteC.estado"/></span>
						<div style="width:100%"><bean:write name="aperturaCaja" property="hcdskStatus" scope="session"/></div>
					</div>
					<div class="form-group col-sm-3">
						<span><bean:message key="corteC.sucursal"/></span>
						<div style="width:100%"><bean:write name="aperturaCaja" property="paylocDescription" scope="session"/></div>
					</div>
					<logic:equal value="<%=Constants.ABIERTO%>" name="aperturaCaja" property="hcdskStatus"  scope="session">
						<div class="form-group col-sm-12" align="right" style="align-items: center;">
							<button  data-toggle="tooltip" title="Buscar" name="btnBuscar" onclick="buscacorte(this.form);" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-cog"></span></button>
							<logic:equal value="yabusco" name="corteFace" scope="session">
								<button class="boton" onclick="cierracaja(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
									<span class="fa fa-lock"></span></button>
							</logic:equal>
						</div>
						<div class="form-group col-sm-4">
							&nbsp;
						</div>
						<div class="form-group col-sm-4 tablenoinfo">
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
								<thead>
									<tr class="headerGrid">
										<th><bean:message key="corteC.tickets"/></th>
									</tr>
								</thead>
								<tbody>
									<tr class="tableResults0">
										<td align="center"><logic:present name="CorteCajaAction.ticket" scope="session"><bean:write name="CorteCajaAction.ticket" scope="session"/></logic:present></td>
									</tr>
								</tbody>
							</table>
						</div>
					</logic:equal>
				</div>
			</div>
		</div>
</html:form>
          
<!--aqui termina el contenido de la pagina-->