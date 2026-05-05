<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->


<html:form method="post" action="/lecturesManual.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

<!DOCTYPE html>

<logic:present name="alertaInsercion" scope="request">

<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>

</logic:present>

<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="lectures.registroLecturaManual"/></strong></h2>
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
				<span><bean:message key="lectures.lecturista"/></span>
				<html:select styleClass="input" property="lecturista" style="width:100%">
				<html:options collection="lecturistasName" property="key"
				labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="lectures.subsistema"/></span>
				<html:select styleClass="input" property="subsistema" style="width:100%">
				<html:options collection="subsistemaLM" property="subId"
				labelProperty="subName"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="lectures.sector"/></span>
				<html:select styleClass="input" property="sector" style="width:100%">
				<html:options collection="sectoresLM" property="secId"
				labelProperty="secName"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="lectures.fechaLectura"/></span>
				<div class="input-group date datetimepicker" style="width:100%">
					<html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="fecha" readonly="true"/>
					<span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="lectures.cuenta"/></span>
				<html:text styleClass="input" property="cuenta" maxlength="9" onkeypress="onEnter(this.form,this.name);" style="width:100%"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="lectures.lectura"/></span>
				<html:text styleClass="input" property="lectura" maxlength="9" onkeypress="onEnter(this.form,this.name);" style="width:100%"/>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="lectures.anomalia"/></span>
				<html:select styleClass="input" property="anomalia" onkeypress="onEnter(this.form,this.name);" style="width:100%">
				<html:options collection="anomalias" property="anmId"
				labelProperty="anmDescription"/></html:select>
			</div>
			<div class="form-group col-sm-4">
				<span><bean:message key="lectures.anomaliaInformativa"/></span>
				<html:select styleClass="input" property="anomaliaInfo1" onkeypress="onEnter(this.form,this.name);" style="width:100%">
				<html:options collection="anomaliasInfo" property="key"
				labelProperty="value"/></html:select>
			</div>
			<div class="form-group col-sm-12" align="right">
				<button data-toggle="tooltip" title="Capturar" class="boton" name="btnGuardar" onclick="if(valCamposLecturaManual(this.form)){fBtnSubmit(this.form,'captureLectures');} return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-floppy-disk"></span></button>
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
				<button data-toggle="tooltip" title="Borrar" class="boton" onclick="fBtnBorrarLecturas(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
					<span class="glyphicon glyphicon-trash"></span></button>
					<button data-toggle="tooltip" title="Desplegar Lecturas Capturadas" class="boton" onclick="fBtnValBuscarLecture(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-cog"></span></button>
					</div>
					<div class="form-group col-sm-8" align="right">
						<img src="img/descriptionColors.png" border="0" alt="">
					</div>

					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
						<thead>
							<tr class="headerGrid">
								<th>
									<input type="checkbox" name="cbAll"
									onclick="fCheckAll(this.form.elements,this.checked)"/>
								</th>
								<th>
									<bean:message key="lectures.cuenta"/>
								</th>
								<th>
									<bean:message key="lectures.lectura"/>
								</th>
								<th>
									<bean:message key="lectures.anomalia"/>
								</th>
								<th>
									<bean:message key="lectures.anomaliaInformativa"/>
								</th>
								<th>
									<bean:message key="lectures.subsistema"/>
								</th>
								<th>
									<bean:message key="lectures.sector"/>
								</th>

							</tr>
						</thead>
						<%	boolean toogle = false;
						%>
						<tbody>
							<logic:present name="tabla" scope="request">
							<logic:iterate name="tabla" id="lectures"
							type="com.tecmty.db.bean.LecturesVO">
							<%	toogle = !toogle; %>
							<tr class="tableResults<%=toogle?0:1%>">
								<td>
									<html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
									<bean:write name="lectures" property="pk"/></html:multibox>
								</td>
								<td>
									<bean:write name="lectures" property="accId"/>
								</td>
								<logic:equal value="consumoAlto" name="lectures" property="tipoConsumo">
								<td class="lred">
									<bean:write name="lectures"
									property="lectLecture"/>
								</td>
							</logic:equal>
							<logic:equal value="consumoBajo" name="lectures" property="tipoConsumo">
							<td class="lgreen">
								<bean:write name="lectures"
								property="lectLecture"/>
							</td>
						</logic:equal>
						<logic:equal value="normal" name="lectures" property="tipoConsumo">
						<td>
							<bean:write name="lectures"
							property="lectLecture"/>
						</td>
					</logic:equal>
					<td>
						<bean:write name="lectures"
						property="anmDescription"/>
					</td>
					<td>
						<bean:write name="lectures"
						property="anmInfoDescription1"/>
					</td>
					<td>
						<bean:write name="lectures"
						property="subId"/>
					</td>
					<td>
						<bean:write name="lectures"
						property="secId"/>
					</td>
				</tr>
			</logic:iterate>
		</logic:present>
	</table>
	<!--aqui termina el grid de resultados-->
        </div>
</div>
<script>
	window.onload = function() {
		TablaGrid();
	};
</script>
</div>
</div>
</div>
<logic:present name="cuentaNoValida">
<script type="text/javascript">
	ALERTAGENERAL('<bean:write name="cuentaNoValida"/>');
                  /*  document.forms[0].axn.value = "limpiar";
                  document.forms[0].submit(); */
              </script>
          </logic:present>
          <logic:present name="subsecNoValido">
          <script type="text/javascript">
          	ALERTAGENERAL('<bean:write name="subsecNoValido"/>');
                 /*   document.forms[0].axn.value = "limpiar";
                 document.forms[0].submit(); */
             </script>
         </logic:present>
         <logic:present name="fechaNoValida">
         <script type="text/javascript">
         	ALERTAGENERAL('<bean:write name="fechaNoValida"/>');
         </script>
     </logic:present>
     <logic:notPresent name="finalizado">
     <script type="text/javascript">
     	function fLoad(){
     		document.forms[0].axn.value = "findLecturesManual";
     		document.forms[0].submit();
     	}
     </script>
 </logic:notPresent>
 <script type="text/javascript">
 	document.forms[0].cuenta.focus();
 </script>
 </html:form>