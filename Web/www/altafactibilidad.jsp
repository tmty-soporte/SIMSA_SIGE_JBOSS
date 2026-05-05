<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/factibilidad.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

<script type="text/javascript">
function fFactibilidad(fact,cliente){
	ALERTAGENERAL("Su numero de factibilidad es: "+fact+" para el cliente: "+cliente);
	}
function fAlerta(alerta){
	ALERTAGENERAL(alerta);
	}
</script>
<!--aqui empiezan los filtros-->

<logic:present name="factibilidad">
<td><script type="text/javascript">fFactibilidad(<bean:write name="factibilidad" />,<bean:write name="cliente"/>);</script></td>
</logic:present>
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
			<logic:present name="alertaInsercion">
				<div><script type="text/javascript">fAlerta(<bean:write name="alertaInsercion" />);</script></div>
			</logic:present>
			<logic:notPresent name="busquedaCln" scope="request">
                <jsp:useBean id="busquedaCln" class="com.tecmty.db.bean.ClientsVO" scope="request"/>
             </logic:notPresent>
             <div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="factibilidad.numcliente"/>:</span>
					<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
	                   	 <div class="input-group" style="width:100%; ">
	                   	 	<html:text maxlength="14" styleClass="input" property="clnId" onkeyup="fdeshabilita(this.form)" onkeypress="return onEnterCliente(this.form,this.name, event);" style="width:90%; "/>        
	               			 <button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; " onclick="fBtnEncuentraNumCliente(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
	                        	<span class="glyphicon glyphicon-search"></span>
	                        </button>        
	      				</div>
					</div>
				</div>
				<div class="form-group col-sm-4">
					<span><bean:message key="factibilidad.titular"/>:</span>
					<div style="width:100%"><bean:write name="busquedaCln" property="clnName"/> <bean:write name="busquedaCln" property="clnApPat"/> <bean:write name="busquedaCln" property="clnApMat"/></div>
				</div>
				<div class="form-group col-sm-2">
            			<span><bean:message key="factibilidad.rfc"/>:</span>	
            			<div style="width:100%"><bean:write name="busquedaCln" property="clnRFC"/></div>
            			
            	</div>
            	<div class="form-group col-sm-2">
            		<span><bean:message key="factibilidad.curp"/>:</span>
            		<div style="width:100%;"><bean:write name="busquedaCln" property="clnCURP"/></div>
            	</div>
			</div>
			
			<div class="form-group col-sm-4">
				<div class="form-group col-xs-4">
					<span><bean:message key="factibilidad.telefono"/>:</span>
					<div style="width:100%"><bean:write name="busquedaCln" property="clnTel"/></div>
				</div>
				<div class="form-group col-xs-4">
					<span><bean:message key="factibilidad.telefono"/>2:</span>
					<div style="width:100%"><bean:write name="busquedaCln" property="clnTel2"/></div>
				</div>
				<div class="form-group col-xs-4">
					<span><bean:message key="factibilidad.celular"/>:</span>
	                 <div style="width:100%"><bean:write name="busquedaCln" property="clnTelcel"/></div>          
          		</div>
          	</div>
	        <div class="form-group col-sm-8">
				<div class="form-group col-sm-6">
					<span><bean:message key="factibilidad.email"/>:</span>
					<div style="width:100%"><bean:write name="busquedaCln" property="clnEMail"/></div>
				</div>
				<div class="form-group col-sm-6">
					<span><bean:message key="factibilidad.direccion"/>:</span>
					<html:text style="width:100%"  styleClass="input"  property="direccion"/>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="lotes.colonia"/></span>
					<html:select style="width:100%"  styleClass="input" property="colonia">
						<html:options collection="lotes.TIPOCOLONIAALTA" property="rznId" labelProperty="rznName" />
					</html:select>
				</div>
			</div>
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4 col-sm-offset-8" align="right">
					<logic:notEmpty name="busquedaCln" property="clnName">
			          <button name="botonGuardar" class="boton" onclick="fBtnValidaDatosCons(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Siguiente"><span class="fa fa-angle-double-right"></span></button>
			        </logic:notEmpty>
			        <logic:empty name="busquedaCln" property="clnName">
			          <button name="botonGuardar" class="boton" disabled><span class="fa fa-angle-double-right"></span></button>
			        </logic:empty>
				</div>
			</div>
		</div>
	</div>
</div>
</html:form>

