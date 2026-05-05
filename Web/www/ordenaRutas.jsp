<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/ordenaRutas.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="listaTarget"/>
            <html:hidden property="listaSource"/>
            <html:hidden property="cuentaTarget"/>
            <html:hidden property="cuentasSource"/>
            <html:hidden property="elementosSeleccionadosSource"/>
                       
            <logic:present name="cuentasInactivas" scope="request">
             <script type="text/javascript">
             ALERTAGENERAL("Las siguientes cuentas estan inactivas: "+'<bean:write name="cuentasInactivas"/>');
             </script>
            </logic:present>
            <!DOCTYPE html>
			<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>
			
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="generarutas.ordenarRutas"/></strong></h2>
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
								<html:select styleClass="input" property="subsistema" style="width:100%;">
								<html:options collection="subsistemaOR" property="subId" labelProperty="subName"/></html:select>
							</div>
							<div class="form-group col-sm-4">
								<span><bean:message key="generarutas.sector"/></span>
								<html:select styleClass="input" property="sector" style="width:100%;">
								<html:options collection="sectoresOR" property="secId" labelProperty="secName"/></html:select>
							</div>
							<div class="form-group col-sm-12" align="right">
								<button data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnRuta(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-cog"></span></button>
							</div>
							</div>
					</div>
				</div>
				<div class="col-sm-12 col-centered ">
				<div class="box box-default">
					<div class="box-header with-border" >
						<div class="box-body">
							
						<div class="form-group col-sm-5" style="text-align: center">
							<span><bean:message key="generarutas.sinAsignar"/></span><br>
							<div class="form-group col-sm-6">
								<span><bean:message key="generarutas.cuenta"/></span>
								<input onkeypress="return onEnterCuenta2(event, this.form,sinAsignar,asignados,true);" name="cuentaAux2" class="input" style="width:100%;" />
							</div>
							<div class="form-group col-sm-6">
								<span><bean:message key="generarutas.pasarAlFinal"/></span><html:checkbox property="pasaAsignar" value="0"/>
							</div>
							   <html:select onclick="fBuscamanzana(sinAsignar,asignados,true)" property="sinAsignar" styleClass="input smallCaptions" multiple="multiple" style="width:100%;height: auto; text-align: center" size="15">
					                <html:options collection="cuentasFaltantes" property="key" labelProperty="value"/>
					           </html:select>
							
						</div>
							<div class="form-group col-sm-1" align="center" style="margin-top: 80px;">
								<div><button data-toggle="tooltip" title="Agregar Todos" name="a" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fAgregaCuenta2(sinAsignar,asignados,true,this.form); return false;" >
									<span class="fa fa-angle-double-right"></span></button></div>
								<div><button data-toggle="tooltip" title="Agregar" name="b"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fAgregaCuenta(sinAsignar,asignados,false,this.form); return false;" style="margin-top: 10px;margin-bottom: 10px;">
									<span class="fa fa-angle-right"></span></button></div>
								<div><button data-toggle="tooltip" title="Quitar" name="c"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fQuitaCuenta(asignados,sinAsignar,false,this.form); return false;" style="margin-bottom: 10px;">
									<span class="fa fa-angle-left"></span></button></div>
								<div><button data-toggle="tooltip" title="Quitar Todos" name="d" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fQuitaCuenta(asignados,sinAsignar,true,this.form); return false;">
									<span class="fa fa-angle-double-left"></span></button></div>
							</div>
						<div class="form-group col-sm-5" style="text-align: center">
							<span><bean:message key="generarutas.ruta"/></span><br>
									<div class="form-group col-sm-6" align="center">	
										<span><bean:message key="generarutas.cuenta"/></span>
										<input onkeypress="return onEnterCuenta(event, this.form,asignados,true);" name="cuentaAux" class="input" style="width:100%;"/>
										</div>
								<html:select property="asignados" styleClass="input smallCaptions" multiple="multiple" style="width:100%;height: auto; text-align: left" size="15">
                    			<html:options collection="rutaPrincipal" property="key" labelProperty="value"/></html:select>
						</div>
							
							<div class="form-group col-sm-1" align="center" style="margin-top: 80px;">
								<div><button data-toggle="tooltip" title="Arriba" name="e" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fOrdenaBtn(asignados,'T'); return false;">
									<span class="fa fa-angle-double-up"></span></button></div>
								<div><button data-toggle="tooltip" title="Subir" name="f" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fOrdenaBtn(asignados,'U'); return false;"  style="margin-top: 10px;margin-bottom: 10px;">
									<span class="fa fa-angle-up"></span></button></div>
								<div><button data-toggle="tooltip" title="Bajar" name="g" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fOrdenaBtn(asignados,'D'); return false;" style="margin-bottom: 10px;">
									<span class="fa fa-angle-down"></span></button></div>
								<div><button data-toggle="tooltip" title="Abajo" name="h" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fOrdenaBtn(asignados,'B'); return false;">
									<span class="fa fa-angle-double-down"></span></button></div>
							</div>
							<div class="form-group col-sm-12" align="right">
							<logic:present name="rutaPrincipal" scope="request">
							<button data-toggle="tooltip" title="OK" class="boton" onclick="fBtnDefineRangos(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
								<span class="glyphicon glyphicon-ok"></span></button>
							</logic:present>
							<logic:notPresent name="rutaPrincipal" scope="request">
							<button data-toggle="tooltip" title="OK" class="boton" onclick="" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" disabled="true">
								<span class="glyphicon glyphicon-ok"></span></button>
							</logic:notPresent>
							</div>
							
						</div>
					</div>
				</div>
			</div>	

            <logic:present name="finalizado" scope="request">
             <script type="text/javascript">
             ALERTAGENERAL('<bean:write name="finalizado"/>');
             </script>
            </logic:present>
          </html:form>