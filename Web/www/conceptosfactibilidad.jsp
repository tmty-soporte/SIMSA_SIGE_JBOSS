<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/factibilidad.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="preBand"/>
<html:hidden property="canBand"/>
<html:hidden property="valPrecioAbajo"/>
<html:hidden property="tipoOpcionIva"/>


<script type="text/javascript">
	function fcargoExistente(concepto){
		ALERTAGENERAL("El concepto "+concepto+" ya ha sido agregado, no se puede volver a agregar");
	}

</script>
<style type="text/css">
        .dataTables_filter, .dataTables_info
dataTables_filter, .dataTables_info 
{ display: none; }
</style>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="factibilidad.title"/></strong></h2>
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
		<div class="box-body"  onkeypress="return submitUser(event, document.forms[0]);" >
			<logic:notPresent name="busquedaCln" scope="session">
                   <jsp:useBean id="busquedaCln" class="com.tecmty.db.bean.ClientsVO" scope="session"/>
            </logic:notPresent>
			<logic:notPresent name="busquedaConcepto" scope="request">
				<jsp:useBean id="busquedaConcepto" class="com.tecmty.db.bean.ServiciosVO" scope="request"/>
			</logic:notPresent>
			<logic:present name="busquedaCln" scope="session">
			<div class="form-group col-sm-8">
	            <div class="form-group col-sm-6">
	            	<span><bean:message key="factibilidad.numcliente"/>:</span>
	            	<div style="width:100%"><bean:write property="clnId" name="busquedaCln" scope="session"/></div>
				</div>
				<div class="form-group col-sm-6">
	            	<span><bean:message key="factibilidad.titular"/>:</span>
	            	<div style="width:100%"><bean:write property="clnName" name="busquedaCln" scope="session"/> <bean:write property="clnApPat" name="busquedaCln" scope="session" />  <bean:write property="clnApMat" name="busquedaCln" scope="session" /></div>
				</div>
			</div>
			<div class="form-group col-sm-4">
				<div class="form-group col-xs-4">
					<span><bean:message key="factibilidad.telefono"/>:</span>
					<div style="width:100%"><bean:write property="clnTel" name="busquedaCln" scope="session"/></div>
				</div>
				<div class="form-group col-xs-4">
					<span><bean:message key="factibilidad.telefono"/>2:</span>
					<div style="width:100%"><bean:write property="clnTel2" name="busquedaCln" scope="session"/></div>
				</div>
				<div class="form-group col-xs-4">
					<span><bean:message key="factibilidad.celular"/>:</span>
	                 <div style="width:100%"><bean:write property="clnTelcel" name="busquedaCln" scope="session"/></div>          
          		</div>
          	</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
	            	<span><bean:message key="factibilidad.curp"/>:</span>
	            	<div style="width:100%"><bean:write property="clnCURP" name="busquedaCln" scope="session"/></div>
				</div>
				<div class="form-group col-sm-4">
	            	<span><bean:message key="factibilidad.rfc"/>:</span>
	            	<div style="width:100%"><bean:write property="clnRFC" name="busquedaCln" scope="session"/></div>
				</div>
				<div class="form-group col-sm-4">
	            	<span><bean:message key="factibilidad.email"/>:</span>
	            	<div style="width:100%"><bean:write property="clnEMail" name="busquedaCln" scope="session"/></div>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
	            	<span><bean:message key="factibilidad.direccion"/>:</span>
	            	<div style="width:100%"><bean:write property="clnAddress" name="busquedaCln" scope="session"/></div>
				</div>
				<div class="form-group col-sm-4">
	            	<span><bean:message key="factibilidad.colonia"/>:</span>
	            	<div style="width:100%"><bean:write property="rznName" name="busquedaCln" scope="session"/></div>
				</div>	
			</div>
	        </logic:present>
	       <%--  <div id="items" >
	        	<div class="form-group col-sm-4">
	        		<span><bean:message key="factibilidad.codigo"/></span>
	        		<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
		                 <div class="input-group" style="width:100%; "> 
		        			<html:text style="width:90%;" onkeyup="borraCalcular(this.form);" onkeypress="calcular(this.form, event);" maxlength="15" styleClass="input"  property="codigo"/>
							<button style="width:10%" name="botonConcepto" class="boton" onclick="fBtnEncuentraConcepto(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar"><span class="glyphicon glyphicon-search"></span></button>
						</div>
					</div>
	        	</div>
	        	<div class="form-group col-sm-4">
	        		<span><bean:message key="factibilidad.descripcion"/></span>
	        		<bean:write name="busquedaConcepto" property="conDescription"/>
	        		
	        	</div>
	        	<div class="form-group col-sm-4">
	        		<span><bean:message key="factibilidad.precio2"/></span>
	        		<logic:present name="busquedaConcepto" scope="request">
						<logic:equal value="0" name="busquedaConcepto" property="flagPrice">
							<td  id="precioBand"  ><bean:write name="busquedaConcepto" property="price"/></td>
						</logic:equal>
						<logic:notEqual value="0" name="busquedaConcepto" property="flagPrice">
							<td  id="precioBand"><html:text   style="width:97%;height:26px;line-height:1.3;font-size:20px;"  maxlength="15" styleClass="input"  property="precio"/></td>
						</logic:notEqual>
					</logic:present>
	        	</div>
	        	<div class="form-group col-sm-4">
	        		<span><bean:message key="factibilidad.cantidad"/></span>
	        		<logic:present name="busquedaConcepto" scope="request">
						<logic:equal value="0" name="busquedaConcepto" property="flagQuantity">
							<td  id="cantidadBand" ><bean:write  name="busquedaConcepto" property="cantidad"/></td>
						</logic:equal>
						<logic:notEqual value="0" name="busquedaConcepto" property="flagQuantity">
							<td id="cantidadBand"><html:text  style="width:97%;height:26px;line-height:1.3;font-size:20px;"  maxlength="15" styleClass="input"  property="cantidad"/></td>
						</logic:notEqual>
					</logic:present>
	        	</div>
	        	<div class="form-group col-sm-4">
	        		<span><bean:message key="factibilidad.aplicaiva"/></span>
	        		<!--inicia para que el usuario elija o no aplicar iva-->
					<logic:present name="habilitaiva" scope="request">
						<logic:equal value="1" name="habilitaiva" scope="request">
							<td ><html:radio  value="siniva"    property="radioIva"/>NO    <html:radio value="coniva" property="radioIva"/>SI</td>
						</logic:equal>
						<logic:notEqual value="1" name="habilitaiva" scope="request">
							<td ><html:radio disabled="true"  value="siniva"    property="radioIva"/>NO    <html:radio disabled="true" value="coniva" property="radioIva"/>SI</td>
						</logic:notEqual>
					</logic:present>
					
	        	</div>
	        	<div class="form-group col-sm-12" align="right">
	        		<logic:present name="busquedaConcepto" scope="request" >
						<logic:equal value="" name="busquedaConcepto" scope="request" property="conDescription">
							<button name="botonAgregar" disabled="true" class="boton"><span class="glyphicon glyphicon-plus"></span></button>
						</logic:equal>
						<logic:notEqual value="" name="busquedaConcepto" scope="request" property="conDescription">
							<button name="botonAgregar" onclick=" return fBtnAgregarItem(this.form)" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Agregar"><span class="glyphicon glyphicon-plus"></span></button>				
						</logic:notEqual>
					</logic:present>
					<logic:notPresent name="busquedaConcepto" scope="request">
						<button name="botonAgregar" disabled="true" class="boton"><span class="glyphicon glyphicon-plus"></span></button>
					</logic:notPresent>
	        	</div>
	        </div> --%>
			
			 <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
        <tr >
        	<th ><bean:message key="factibilidad.codigo"/></th>
            <th ><bean:message key="factibilidad.descripcion"/></th>
			<th ><bean:message key="factibilidad.precio2"/></th>
			<th ><bean:message key="factibilidad.cantidad"/></th>
			<th ><bean:message key="factibilidad.aplicaiva"/></th>
			<th></th>			
        </tr>
        </thead>
		<tbody>
        <tr><td  id="items" >
        
        	<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                 <div class="input-group" style="width:100%; "> 
        			<html:text style="width:90%;" onkeyup="borraCalcular(this.form);" onkeypress="calcular(this.form, event);" maxlength="15" styleClass="input"  property="codigo"/>
					<button style="width:10%" name="botonConcepto" class="boton" onclick="fBtnEncuentraConcepto(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar"><span class="glyphicon glyphicon-search"></span></button>
				</div>
			</div>
			</td>
            <td ><bean:write name="busquedaConcepto" property="conDescription"/></td>
			<logic:present name="busquedaConcepto" scope="request">
				<logic:equal value="0" name="busquedaConcepto" property="flagPrice">
					<td  id="precioBand"  ><bean:write name="busquedaConcepto" property="price"/></td>
				</logic:equal>
				<logic:notEqual value="0" name="busquedaConcepto" property="flagPrice">
					<td  id="precioBand"><html:text   style="width:97%;height:26px;line-height:1.3;font-size:20px;"  maxlength="15" styleClass="input"  property="precio"/></td>
				</logic:notEqual>
			</logic:present>
			<logic:present name="busquedaConcepto" scope="request">
				<logic:equal value="0" name="busquedaConcepto" property="flagQuantity">
					<td  id="cantidadBand" ><bean:write  name="busquedaConcepto" property="cantidad"/></td>
				</logic:equal>
				<logic:notEqual value="0" name="busquedaConcepto" property="flagQuantity">
					<td id="cantidadBand"><html:text  style="width:97%;height:26px;line-height:1.3;font-size:20px;"  maxlength="15" styleClass="input"  property="cantidad"/></td>
				</logic:notEqual>
			</logic:present>
			<!--inicia para que el usuario elija o no aplicar iva-->
			<logic:present name="habilitaiva" scope="request">
				<logic:equal value="1" name="habilitaiva" scope="request">
					<td ><html:radio  value="siniva"    property="radioIva"/>NO    <html:radio value="coniva" property="radioIva"/>SI</td>
				</logic:equal>
				<logic:notEqual value="1" name="habilitaiva" scope="request">
					<td ><html:radio disabled="true"  value="siniva"    property="radioIva"/>NO    <html:radio disabled="true" value="coniva" property="radioIva"/>SI</td>
				</logic:notEqual>
			</logic:present>
			<!--termina para que el usuario elija o no aplicar iva-->
			<logic:present name="busquedaConcepto" scope="request" >
				<logic:equal value="" name="busquedaConcepto" scope="request" property="conDescription">
					<td ><button name="botonAgregar" disabled="true" class="boton"><span class="glyphicon glyphicon-plus"></span></button></td>
				</logic:equal>
				<logic:notEqual value="" name="busquedaConcepto" scope="request" property="conDescription">
					<td ><button name="botonAgregar" onclick=" return fBtnAgregarItem(this.form)" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Agregar"><span class="glyphicon glyphicon-plus"></span></button></td>					
				</logic:notEqual>
			</logic:present>
			<logic:notPresent name="busquedaConcepto" scope="request">
				<td ><button name="botonAgregar" disabled="true" class="boton"><span class="glyphicon glyphicon-plus"></span></button></td>
			</logic:notPresent>
        </tr>
	</table> 
					<div class="form-group col-sm-4">
						<button name="botonEliminar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form)" data-toggle="tooltip" title="Borrar"><span class="glyphicon glyphicon-trash"></span></button>
					</div>
                        
                        
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
								<thead>
									<tr>
                                        <th><input value="1" type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
										<th><bean:message key="factibilidad.codigo"/></th>
										<th><bean:message key="factibilidad.descripcion"/></th>
										<th><bean:message key="factibilidad.preciounitario"/></th>
										<th><bean:message key="factibilidad.cantidad"/></th>
										<th><bean:message key="factibilidad.subtotal"/></th>
										<th><bean:message key="factibilidad.iva"/></th>
										<th><bean:message key="factibilidad.total"/></th>     
									</tr>
								</thead>
										<%	boolean toogle = false;
										%>
										<tbody>
												<logic:present name="factibilidad.lista" scope="session">
												<logic:iterate name="factibilidad.lista" id="factibilidad" type="com.tecmty.db.bean.ServiciosVO">
												<%	toogle = !toogle;
												%>
												             <tr class="tableResults<%=toogle?0:1%>">
												                <td><html:multibox  property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="factibilidad" property="indexTemp"/></html:multibox></td>
																<td><bean:write name="factibilidad" property="conId"/></td>
																<td><bean:write name="factibilidad" property="conDescription"/></td>
																<td ><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="factibilidad" property="price"/></fmt:formatNumber></td>
																<td ><bean:write name="factibilidad" property="cantidad"/></td>
																<td ><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidad" property="subtotal"/></fmt:formatNumber></td>
																<td ><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidad" property="amountTax1"/></fmt:formatNumber></td>
																<td ><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidad" property="total"/></fmt:formatNumber></td>
												             </tr>
												</logic:iterate>
												</logic:present>
										</tbody>
							</table>
					<!--  </div>-->
					<!--aqui termina el grid de resultados-->
     		
     		<div class="form-group col-sm-4 col-sm-offset-8" align="right">
				<logic:present name="total" scope="request">
					<span><bean:message key="factibilidad.grantotal"/>:</span>
					<div style="width:100%"><bean:write  name="total"/></div>
				</logic:present>
			</div>
     		<div class="form-group col-sm-12" align="right">
     			<logic:present name="masconcepto">
					<logic:equal value="0" name="masconcepto">
							<button disabled name="botonGuardar" class="boton"><span class="glyphicon glyphicon-floppy-disk"></span></button>
					</logic:equal>
					<logic:notEqual value="0" name="masconcepto">
						<button name="botonGuardar" class="boton" onclick="fgeneraLista(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Siguiente"><span class="fa fa-angle-double-right"></span></button>
						
					</logic:notEqual>
				</logic:present>
				<logic:notPresent name="masconcepto">
					<button disabled name="botonGuardar" class="boton"><span class="glyphicon glyphicon-floppy-disk"></span></button>
				</logic:notPresent>
     		</div>
     	</div>
     </div>		
     </div>			        
			
<!--aqui termina el marco para el grid de resultados-->
<logic:present name="conceptoexistente">
<script type="text/javascript">fcargoExistente(<bean:write name="conceptoexistente"/>);</script>
</logic:present>
</html:form>
