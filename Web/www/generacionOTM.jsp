<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/generacionMicromed.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>

            <div align="center" class="error"><span><html:errors property="errorBD"/></span></div>

                    <!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="lectures.generacionOTM"/></strong></h2>
            </div> 
	        <div class="col-sm-12 col-centered ">
	        	<div class="box box-default">
					<div class="box-header with-border" >
						<h3 class="box-title"></h3>
						<div class="box-tools pull-right">
							<div>
							</div>
						</div>
					</div>
					<div class="box-body"  >
						<div>&nbsp;</div>
						<div class="form-group col-sm-4">
                          	<span><bean:message key="lectures.subsistema"/>:</span>
                            <html:select styleClass="input" property="subsistema" style="width:100%">
			                  <html:options collection="subsistemaGM" property="subId" labelProperty="subName"/>
			               	</html:select>
			            </div>
			            <div class="form-group col-sm-4">
                          	<span><bean:message key="lectures.sector"/>:</span>
               				<html:select styleClass="input" property="sector" style="width:100%">
								<html:options collection="sectoresGM" property="secId" labelProperty="secName"/>
							</html:select>
						</div>
						<div class="form-group col-sm-4">
                          	<span><bean:message key="lectures.consumoExcesivo"/></span>
              				<html:text styleClass="input" property="consumoReferencia" value="10" style="width:100%"/>
              			</div>
              			<div class="form-group col-sm-12" align="right">
                 			<button name="botonGenera" class="boton" onclick="botonGenera.disabled='true';if(fBtnValida(this.form))fBtnSubmit(this.form,'generateOTM');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Generar Ordenes"><span class="glyphicon glyphicon-cog"></span></button>
						</div>
					
						<!-- CODIGO PARA MANDAR A LLAMAR EL GRID DE LA TABLA, SOLO EN ESTE CASO SE HACE ASI PORQUE LA PAGINA COMPARTE SU JS -->
						<script>
							window.onload = function() {
								TablaGrid();
								};
						</script>
					
					       <br>
					      <div align="center" class="error"><span><html:errors property="errorBD"/></span></div>
				      <logic:present name="fueraPeriodo">
	                   <script type="text/javascript">
	                   		ALERTAGENERAL('<bean:write name="fueraPeriodo"/>');
	                    </script>
	                  </logic:present>
		              <logic:present name="finalizado">
		                 <script type="text/javascript">
		                  ALERTAGENERAL('<bean:write name="finalizado"/>');
		             	</script>
             		</logic:present>
             		</div>
				</div>
			</div>
          </html:form>
