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
<html:form method="post" action="/cargaFactores.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="archivo"/>
<!-- COMIENZA TABLE DE ARCHIVOS -->
	<div class="col-sm-12 col-centered ">
		<div class="box box-default">
			<div class="box-header with-border" >
				<div class="box-body">
					<div class="form-group col-sm-4">
					</div>
					<div class="form-group col-sm-4">
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
						<thead>
							<tr>
								<th class="headerGrid">Archivo</th>
							</tr>
						</thead>
						<%boolean toogle = false;%>
						<tbody>
							<logic:present name="archivos">
								<logic:iterate name="archivos" id="file" type="String">
									<%toogle = !toogle;%>
									<tr class="tableResults<%=toogle?0:1%>">
										<td><a href="" onclick="fdespliega(document.forms[0],'<bean:write name='file'/>'); return false;"><bean:write name="file"/></a></td>
									</tr>
								</logic:iterate>
							</logic:present>
							<logic:notPresent name="archivos">
								<tr>
									<td  align="center" class="error" >Sin archivos</td>
								</tr>
							</logic:notPresent>
						</tbody>
					</table>
				</div>
				<div class="form-group col-sm-4" align="right">
					<button  data-toggle="tooltip" title="Busca Archivos" name="btnBuscar" onclick="return fBtnFindFiles(this.form); " class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-cog"></span></button>
				</div>
				<div class="form-group col-sm-12">
				</div>
				<logic:present name="factores">
					<logic:present name="archivoACargar">
						<div class="form-group col-sm-4">
							<span>Archivo a cargar</span><br>
							<bean:write name="archivoACargar"/>
						</div>
					</logic:present>
					<div class="form-group col-sm-8" align="right">	
						<logic:notPresent name="variosPeriodos">
							<button  data-toggle="tooltip" title="Cargar Archivo" name="btnCargar" onclick="return fBtnCargarFile(this.form); " class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="fa fa-upload"></span></button>
						</logic:notPresent>
						<logic:present name="variosPeriodos">
							<button  data-toggle="tooltip" title="Cargar Archivo" disabled="true" name="btnCargar" onclick="return fBtnCargarFile(this.form); " class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
							<span class="fa fa-upload"></span></button>
						</logic:present>
					</div>
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable2">
						<thead>
							<tr class="headerGrid">
								<th>Periodo</th>
								<th>Cuenta</th>
								<th>Factor</th>
								<th>Accion</th>
							</tr>
						</thead>
						<%boolean toogle2 = false;%>
						<tbody>
							<logic:iterate name="factores" id="reg" type="com.tecmty.db.bean.LecturesVO">
							<%toogle2 = !toogle2;%>
								<tr class="tableResults<%=toogle2?0:1%>">
									<td><bean:write name="reg" property="comercialCal"/></td>
									<td><bean:write name="reg" property="accId"/></td>
									<td><bean:write name="reg" property="correctionFactor"/></td>
									<td><bean:write name="reg" property="factorValido"/></td>
								</tr>
							</logic:iterate>
						</tbody>
					</table>
                </logic:present>
                <!-- TERMINA TABLE DE CONTENIDO DE ARCHIVO DE FACTORES -->
			</div>
		</div>
	</div>
</div>
</html:form>
<logic:present name="errorArchivo">
	<script>
	ALERTAGENERAL('Imposible cargar el archivo ' + '<bean:write name="errorArchivo"/>'  + '<br>No se encontro el archivo o no es un archivo valido.')
	</script>
</logic:present>
<logic:present name="errorArchivosCarga">
	<script>
	ALERTAGENERAL('No se pueden cargar los archivos de Factores.')
	</script>
</logic:present>
<logic:present name="variosPeriodos">
    <script>
    ALERTAGENERAL('Imposible cargar el archivo.<br>Existen varios periodos dentro del archivo.')
    </script>
</logic:present>
<logic:present name="cargaExitosa">
    <script>
    ALERTAGENERAL('Se ha cargado el archivo ' + '<bean:write name="cargaExitosa"/>'  + ' exitosamente.')
    </script>
</logic:present>
   