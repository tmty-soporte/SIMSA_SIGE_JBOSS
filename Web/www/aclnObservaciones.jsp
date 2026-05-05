<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<script language="javascript" src="js/aclaraciones.js" type="text/javaScript"></script>
<script language="javascript" src="js/acInObservaciones.js" type="text/javaScript"></script>
<script language="javascript" src="js/acInObservacionesAdd.js" type="text/javaScript"></script>
<!-- <table width="100%" style="height:100%"><tr><td align="center" height="273"> -->
<html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)" enctype="multipart/form-data">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="accId"/>
<html:hidden property="folId"/>
<html:hidden property="tipoCobro"/>
<html:hidden property="axnPager"/>
<!--aqui empiezan los filtros-->
	<!DOCTYPE html>
        <link rel="stylesheet" href="./css/aclaraciones.css">
			<div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="aclara.datosUsu"/></strong></h2>
			</div>
			<!-- parte superior de la pagina -->
	        <div class="col-sm-12 col-centered">
		        	<div class="box box-default">
		        	<!--aqui empiezan los filtros-->
						<div class="box-header with-border" >
							<h3 class="box-title"></h3>
							<div class="box-tools pull-right">
							<!-- 	<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
							 --></div>
						</div>
						
						<div class="box-body" style="display: flex; flex-direction: column">
							<!-- detalles cliente -->
							<div>
								<div class="form-group col-sm-4">
									<span><bean:message key="aclara.cuenta"/></span>
									<bean:write name="datosCliente" property="accId"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="aclara.mesfac"/></span>
									<bean:write name="datosCliente" property="mesFacturado"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="aclara.nombre"/></span>
									<bean:write name="datosCliente" property="clienteName"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="aclara.localiz"/></span>
									<bean:write name="datosCliente" property="locationNum"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="aclara.dir"/> <bean:message key="aclara.predio"/></span>
									<bean:write name="datosCliente" property="clienteDireccion"/>
								</div>
								<div class="form-group col-sm-4">
									<span><bean:message key="aclara.dir"/> <bean:message key="aclara.fiscal"/></span>
									<bean:write name="datosCliente" property="clnDirFis"/>
								</div>
								<!-- Delivery Address Logic -->
								<logic:equal value="0" property="accIdDeliveryAddress" name="datosCliente">
									<div class="form-group col-sm-4">
										<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
										<bean:write name="datosCliente" property="accDA"/>
									</div>
								</logic:equal>

								<logic:notEqual value="0" property="accIdDeliveryAddress" name="datosCliente">
									<logic:equal value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
										<div class="form-group col-sm-4">
											<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
											<bean:write name="datosCliente" property="accDA"/>
										</div>
									</logic:equal>
									<logic:notEqual value='<%=String.valueOf(((com.tecmty.db.bean.AccountsVO)session.getAttribute("datosCliente")).getAccId())%>' property="accIdDeliveryAddress" name="datosCliente">
										<div class="form-group col-sm-4">
											<span><bean:message key="aclara.dir"/> <bean:message key="aclara.entrega"/></span>
											<bean:write name="datosCliente" property="accDA"/>
										</div>
									</logic:notEqual>
								</logic:notEqual>
							</div>

						</div>
					</div>
			</div>

			<!-- parte inferior -->
			<div class="col-sm-12 col-centered">
				<div class="box box-default">
					<logic:notEmpty name="imagesPath">
						<div style="display: flex; flex-direction: row;">
							<!-- aqui se muestra la imagen y el resultado del zoom -->
							<div id="imgId" class="evenFlex">
								<img id="imgCentral" class="img-hover-zoom" name="imgCentral" src="<%=((java.util.ArrayList)request.getAttribute("imagesPath")).get(0)%>" alt="">
								<div id="myresult" class="img-zoom-result"></div>
							</div>

							<!-- informacion a la derecha de la imagen -->
							<div class="evenFlex">
								<!-- ventana para subir archivos -->
								<div id="upload-window" style="opacity: 0;" disabled="true">
									<div class="col-xs-12 col-centered ">
											<h2 class="text-center"><strong><bean:message key="aclara.anadir"/> <bean:message key="aclara.observaciones"/></strong></h2>		    
									</div>
									<div class="col-xs-12 col-centered">
										<div class="box box-default">
											<div class="box-body">				
												<div class="col-xs-12">
													<div  id="drop-area">
														<p class="inputBgTxt" id="inputBgTxt">Arrastra tu archivo o has click para seleccionar!</p>
														<html:file styleClass='inputClass' styleId="fileStrutsInput" onchange="setInputs()" property="userImage"/>
													</div>	
												</div>
												<div class="form-group col-xs-12">
													<span><bean:message key="aclara.classPhoto"/></span>
													<html:select property="ccpId" styleClass="input" ><html:options collection="aclnObservaciones.classPhoto" property="key" labelProperty="value"/></html:select>
												</div>
												<div class="form-group col-xs-12">
													<html:textarea  property="imlaComments" styleClass="input" style="width:100%; height: 10vh;" rows="5"/>
												</div>
												<div class="form-group col-xs-12">
													<button type="button" data-toggle="tooltip" title="Aceptar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="saveImg(this.form);">
														<span class="glyphicon glyphicon-ok "></span></button>
													<button type="button" data-toggle="tooltip" title="Cerrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="this.form.userImage.disabled='true'; window.close();">
														<span class="glyphicon glyphicon-remove"></span></button>
												</div>
											</div>
										</div>
									</div>
								</div>

								<!-- info de imagen -->
								<div id="imgCont">
                                                                    <div style="display: flex; flex-direction: column; justify-content: center; font-size: 1.2em;">
                                                                        <div>
                                                                            <b><span>Clase: </span></b>
                                                                            <span style="font-size: 1.1em;" id="infoClase">
                                                                                    <%=((java.util.HashMap)((java.util.ArrayList)request.getAttribute("imagesHM")).get(0)).get("CLASE")%>
                                                                            </span>	
                                                                        </div>
                                                                        <div>
                                                                            <b><span>Fecha: </span></b>
                                                                            <span  style="font-size: 1.1em;" id="infoFecha" >
                                                                                    <%=((java.util.HashMap)((java.util.ArrayList)request.getAttribute("imagesHM")).get(0)).get("FECHA")%>
                                                                            </span>
                                                                        </div>
                                                                        <div>
                                                                            <b><span>Commentarios: </span></b>
                                                                            <span  style="font-size: 1.1em;" id="infoCom">
                                                                                    <%=((java.util.HashMap)((java.util.ArrayList)request.getAttribute("imagesHM")).get(0)).get("COMENTARIOS")%>
                                                                            </span>	
                                                                        </div>
                                                                    </div>
								</div>
								<!-- barra que demuenstra todas las imagenes -->
								<div style="flex-grow: 1;">
									<div class="scrollbar" style="display: flex;">	
				
                                                                                <logic:iterate id="image" name="imagesHM">
                                                                                    <bean:define id="idIm" type="java.lang.Double" name="image" property="ID"/>
                                                                                    
                                                                                    <!-- Keep the image and the CLASE property on top of eachother with this flexed div  style="display:flex; flex-direction: column;"-->
                                                                                    <div>
                                                                                        <a onclick='ShowImageInContainer("<bean:write name='image' property='IMLA_PATH'/>", "<%=idIm.longValue()%>"); return false;'>
                                                                                                <img onclick="imageZoom('imgCentral', 'myresult', this)" style="width: 90px; height: 120px; max-width: 90px; max-height: 120px; margin:0 5px;" src="<bean:write name='image' property='IMLA_PATH'/>" 
                                                                                                title="<bean:write name='image' property='FEC_M'/>: <bean:write name='image' property='COMENTARIOS'/>" 
                                                                                                alt="<bean:write name='image' property='FEC_M'/>: <bean:write name='image' property='COMENTARIOS'/>" 
                                                                                                class="thumbSize"/>
                                                                                        </a>
                                                                                        <p style="margin:0 5px;"><bean:write name='image' property='CLASE'/></p>
                                                                                    </div>
                                                                    
                                                                                    <input type="hidden" value='<bean:write name="image" property="CLASE"/>' id="<%=idIm.longValue()%>_clase"/>
                                                                                    <input type="hidden" value='<bean:write name="image" property="FECHA"/>' id="<%=idIm.longValue()%>_fecha"/>
                                                                                    <input type="hidden" value='<bean:write name="image" property="COMENTARIOS"/>' id="<%=idIm.longValue()%>_com"/>
										</logic:iterate>
									</div>
								</div>

							</div>
						</div>
			
					</logic:notEmpty>
					<logic:empty name="imagesPath">
                                                <div class="form-group col-sm-6" align="center">
                                                    <img src="img/logoEmpresaTecno.png" alt="">
                                                </div>
						<div class="form-group col-sm-6">
                                                    <span><bean:message key="aclara.sinObserva"/></span>
                                                </div>
					</logic:empty>
				</div>
				
				<!-- botones bajo la pantalla -->
				<div class="form-group col-sm-12" align="right">
					<!-- anadir imagen -->
					<logic:present name="existecuenta">
						<button type="button" data-toggle="tooltip" title="<bean:message key="aclara.anadirImagen"/>" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="openUpload(this.form); return false;">
						<span class="fa fa-upload"></span></button>
					</logic:present>
					<logic:notPresent name="existecuenta">
						<button  data-toggle="tooltip" title="Cuenta INACTIVA Imposible AÃ±adir Imagen" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)"  disabled="true" >
						<span class="fa fa-upload"></span></button>
					</logic:notPresent>
					<!-- ver imagen -->
                                        <button  type="button" data-toggle="tooltip" title="Ver" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fLoadImage(this)">
                                            <span class="glyphicon glyphicon-eye-open"></span>
                                        </button>
					<!-- regresar -->
					<button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBuscaCuenta(this.form)">
					<span class="glyphicon glyphicon-arrow-left"></span></button>
				</div>
			</div>
	<!--aqui terminan los filtros-->
    <logic:present name="errorInsertImg"> 
        <script type="text/javascript">
        ALERTAGENERAL('Fue imposible dar de alta la Imagen<br>Favor de intentarlo nuevamente. Si persiste el problema, póngase en contacto con Soporte.');
        </script>
    </logic:present>  
</html:form>