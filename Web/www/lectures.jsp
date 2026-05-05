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
<!--aqui terminan los taglibs requeridos -->
<%!	String buildOptions(List lista){
		StringBuffer sbRet = new StringBuffer("");
		for(Iterator i = lista.iterator(); i.hasNext();){
			ComboBean cbTmp = (ComboBean)i.next();
			sbRet.append("<option value='").append(cbTmp.getKey()).append("'>").append(cbTmp.getValue()).append("</option>");
		}
		return sbRet.toString();
	}
%>
<html:form method="post" action="/lectures" enctype="multipart/form-data">
	<html:hidden property="axn" />
	<html:hidden property="j2p" />
	<html:hidden property="pgs" />
	<link rel="stylesheet" href="./css/lectures.css">
	<!DOCTYPE html>

	<logic:present name="alertaInsercion" scope="request">

		<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>

	</logic:present>

	<div class="col-sm-12 col-centered ">
		<h2 class="text-center"><strong>Lecturas</strong></h2>
	</div>
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
			<!--aqui empiezan los filtros-->
			<div class="box-header with-border">
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip"
						title="Minimizar"><i class="fa fa-minus"></i></button>
				</div>
			</div>

			<div class="box-body">
				<div class="form-group col-sm-4">
					<span>
						<bean:message key="lectures.subsistema" /></span>
					<html:select styleClass="input" property="subsistema" style="width: 100%">
						<html:options collection="subsistemaL" property="subId" labelProperty="subName" />
					</html:select>
				</div>
				<div class="form-group col-sm-4">
					<span>
						<bean:message key="lectures.sector" /></span>
					<html:select styleClass="input" property="sector" style="width: 100%">
						<html:options collection="sectoresL" property="secId" labelProperty="secName" />
					</html:select>
				</div>
				<div class="form-group col-sm-12" align="right">
					<span><bean:message key="lectures.cargarArchivos" /></span>

					<!--imgIns.src='img/botonguardar3.gif';  imgBtn.src='img/botonsubir3.gif';-->
					<!-- <button data-toggle="tooltip" title="Cargar" name="botonSubir" class="boton"
						onclick="botonInsertar.disabled='true';botonSubir.disabled='true';this.form.axn.value='filesDir';this.form.submit();"
						onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="fa fa-upload"></span></button> -->
										<!-- Este boton abre la ventana "Upload window" para subir archivos -->
					<button type="button" onclick="openUpload()" data-toggle="tooltip" title="Cargar Archivo"
						onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)"><span
						class="glyphicon glyphicon-save"></span></button>
				</div>
				<!-- Esta es el boton dentro de la ventana para subir archivos -->
				<!-- Asegurar que filesDirTest exista como accion en lectures action -->
				<div class="form-group col-sm-12 upload-window" style="display:none;" align="right">
					<button type="button" data-toggle="tooltip" title="Subir Archivo"
						onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)"
						onclick="this.form.axn.value='filesDirTest', this.form.submit()"><span
							class="glyphicon glyphicon-saved"></span></button>
				</div>
				<!-- Pantalla para subir, inicialmente escondida -->
				<div class="upload-window" style="display: none;">
					<div id="drop-area">
						<p class="inputBgTxt" id="inputBgTxt">Arrastra tu archivo o has click para seleccionar!</p>
						<html:file accept=".xml" styleClass='inputClass' styleId="fileStrutsInput" property="file" />
					</div>
				</div>
			</div>
		</div>
	</div>
	<div class="col-sm-12 col-centered ">
		<div class="box box-default">
			<div class="box-header with-border">
				<div class="box-body">
					<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
						if(keyPage != null){
							Pager pager = (Pager)session.getAttribute(keyPage);
							if(pager != null && pager.getNumPages() > 0){
								request.setAttribute("tabla",pager.getPage());
							}
						}%>
					<div class="table-responsive">
						<!--inicia checkbox para seleccionar si deseamos sobreescribir las lecturas -->
						<logic:present name="guardar" scope="request">
							<div class="form-group col-xs-4">
								<span>
									<bean:message key="lectures.sobreescribirLectura" /></span>
								<html:checkbox property="sobreescribir" value="1" />
							</div>
						</logic:present>

						<logic:present name="guardar" scope="request">
							<div class="form-group col-xs-4">
								<button data-toggle="tooltip" title="Guardar" class="boton" name="botonInsertar"
									onclick="if(validateInsert(this.form)){fMessageAlert('Se agregaran los siguientes archivos:<br> <logic:iterate name="
									archivosCorrectos" id="files" scope="session"> -
									<bean:write name="files" /><br> </logic:iterate>
									<br>***',this.form);fBtnSubmit(this.form,'insertFiles');}return false;"
									onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
									<span class="glyphicon glyphicon-floppy-disk"></span></button>
							</div>
						</logic:present>
						<logic:notPresent name="guardar" scope="request">
							<div class="form-group col-xs-4">
								<button data-toggle="tooltip" title="Guardar" class="boton" name="botonInsertar"
									onclick="return false;" onmouseover="fActivo(this.firstChild);"
									onmouseout="fInactivo(this.firstChild);">
									<span class="glyphicon glyphicon-floppy-disk"></span></button>
							</div>
						</logic:notPresent>
					</div>
					<!--termina checkbox para seleccionar si deseamos sobreescribir las lecturas -->
					<!--aqui empieza el grid de resultados-->
					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0"
						width="100%" id="gridTable">
						<thead>
							<tr class="headerGrid">
								<td align="left" class="headerTable">#</td>
								<td align="left" class="headerTable">
									<bean:message key="lectures.nombre" />
								</td>
								<td align="left" class="headerTable">
									<bean:message key="lectures.estado" />
								</td>
								<td align="left" class="headerTable">
									<bean:message key="lectures.registros" />
								</td>
								<td align="left" class="headerTable">
									<bean:message key="lectures.subsec" />
								</td>
								<td align="left" class="headerTable">
									<bean:message key="lectures.lecturista" />
								</td>
							</tr>
						</thead>
						<%	boolean toogle = false; %>
						<tbody>
							<logic:present name="archivos" scope="request">
								<logic:iterate name="archivos" id="archivo" type="com.tecmty.db.bean.ArchivosVO">
									<%	toogle = !toogle; %>
									<tr class="tableResults<%=toogle?0:1%>">
										<td>
											<bean:write name="archivo" property="index" />
										</td>
										<td>
											<bean:write name="archivo" property="nombreArchivo" />
										</td>

										<logic:equal name="archivo" property="estadoArchivo" value="CORRECTO">
											<td>
												<bean:write name="archivo" property="estadoArchivo" />
											</td>
										</logic:equal>
										<logic:notEqual name="archivo" property="estadoArchivo" value="CORRECTO">
											<logic:notMatch name="archivo" property="estadoArchivo" value="ALERTA">
												<td style="background:red;color:white;">
													<bean:write name="archivo" property="estadoArchivo" />
												</td>
											</logic:notMatch>
											<logic:match name="archivo" property="estadoArchivo" value="ALERTA">
												<td style="background:yellow;">
													<bean:write name="archivo" property="estadoArchivo" />
												</td>
											</logic:match>
										</logic:notEqual>
										<td>
											<bean:write name="archivo" property="numRegistros" />
										</td>
										<td>
											<bean:write name="archivo" property="subSec" />
										</td>

										<logic:notMatch name="archivo" property="lecturista" value="lecturistaError_">
											<td>
												<bean:write name="archivo" property="lecturista" />
											</td>
										</logic:notMatch>
										<logic:match name="archivo" property="lecturista" value="lecturistaError_">
											<td>
												<select name=" <bean:write name=" archivo" property="lecturista" />"
												class="lectures" style="width:23em;">
												<%=buildOptions((List)request.getAttribute("comboLecturistas"))%>
												</select>
											</td>
										</logic:match>


									</tr>
								</logic:iterate>
							</logic:present>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>
	<script>
		window.onload = function () {
			TablaGrid();
		};
	</script>
	<!--aqui termina el grid de resultados-->
	<logic:present name="finalizado" scope="request">
		<script type="text/javascript">
			ALERTAGENERAL('<bean:write name="finalizado"/>');
		</script>
	</logic:present>
	<logic:present name="fechaLectIncorrecta" scope="request">
		<script type="text/javascript">
			ALERTAGENERAL('<bean:write name="fechaLectIncorrecta"/><br><bean:write name="subsec"/><br><bean:write name="periodoLectura"/><br><bean:write name="fechaLectura"/>');
		</script>
	</logic:present>
	<logic:present name="errorDirectorioLectura" scope="request">
		<script type="text/javascript">
			ALERTAGENERAL('<bean:write name="errorDirectorioLectura"/>');
		</script>
	</logic:present>
	<logic:present name="keyErrors" scope="request">
		<script type="text/javascript">
			ALERTAGENERAL('Error al obtener llaves de cifrado.');
		</script>
	</logic:present>
</html:form>