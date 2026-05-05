<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<html:form method="post" action="/clientes.do" onreset="tipoCliente(this.form)">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="auxAction"/>

<!DOCTYPE html>
<!--aqui empiezan los filtros-->

<logic:present name="alertaInsercion" scope="request">

<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>

</logic:present>


<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="clientes.title"/></strong></h2>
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
			<div class="form-group col-sm-12">
				
				<div class="form-group col-sm-4">
					<span><bean:message key="clientes.numcliente" /></span>
					<div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
						<div class="input-group" style="width:100%;">        
							<html:text maxlength="14" style="width:90%;" styleClass="input" property="clnId"/>                
							<button  data-toggle="tooltip" title="Encontrar" style="width:10%" class="boton" onclick="fBtnEncuentraCliente2(document.forms[0],this.name);"
                                      onmouseover="fActivo(this.firstChild);"
                                      onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-search"></span></button>   
							</div>
						</div>
					</div>
					
				</div>
				<div class="form-group col-sm-12">
					<div class="form-group col-sm-2 col-offset-sm-4">
						<span><bean:message key="clientes.rfc" /></span>
						<html:text styleClass="input" maxlength="15" property="clnRFC" onblur="fcambiaMayuscula(clnRFC)" style="width:100%"/>
					</div>
					
					<div class="form-group col-sm-2">
						<span><bean:message key="clientes.curp" /></span>
						<html:text styleClass="input" maxlength="18" property="clnCURP" style="width:100%" onblur="fcambiaMayuscula(clnCURP)"/>
					</div>
					<div class="form-group col-sm-2" >
						<span><bean:message key="clientes.tipoper" /></span>
						<html:select property="clnType" styleClass="input"  onchange="" style="width:100%">
						<html:options collection="clientes.tipoCliente" property="key" labelProperty="value"/></html:select>
					</div>
					<div class="form-group col-sm-2" >
						<span><bean:message key="clientes.clientefactibilidad" /></span>
						<html:select property="clnFactibilidad" styleClass="input" style="width:100%">
						<html:options collection="clientes.tipoClienteFactibilidad" property="key" labelProperty="value"/></html:select>
					</div>
					<div class="form-group col-sm-2" >
						<span><bean:message key="clientes.status" /></span>
						<html:select property="clnStatus" style="width:100%" styleClass="input">
						<html:options collection="clientes.tipoStatus" property="key" labelProperty="value"/></html:select>
					</div>
					
					<div class="form-group col-sm-2">
						<span><bean:message key="clientes.usocfdi"/></span>
						<html:select property="clnUsoCfdi" onchange="" styleClass="input" style="width:100%">
						<html:options collection="CatUsoCfdi" property="key" labelProperty="value"/></html:select>
					</div>
					
				</div>
				
				<div class="form-group col-sm-12">
					
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.name" /></span>
						<html:text  property="clnName" maxlength="250" style="width:100%" styleClass="input"/>
					</div>
					
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.app" /></span>
						<html:text style="width:100%" styleClass="input" maxlength="80" property="clnApPat" />
					</div>
					
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.apm" /></span>
						<html:text style="width:100%" styleClass="input" maxlength="80" property="clnApMat"/>
					</div>
				</div>
				<div class="form-group col-sm-12">	
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.dirfisc" /></span>
						<html:text property="clnDirFis"  maxlength="500" style="width:100%" styleClass="input"/>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.colonia"/>:</span>
						<html:select property="clnColoniaFis" styleClass="input"  onchange="" style="width:100%">
						<html:options collection="catcolonias" property="rznName" labelProperty="rznName"/>
						</html:select>
					</div>
					
					
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.callefis" /></span>
						<html:text property="clnCalleFis"  maxlength="100" style="width:100%" styleClass="input"/>
					</div>
					
				</div>	
				<div class="form-group col-sm-12">	
					<div class="form-group col-sm-4">
						<div class="input-group " style="width: 100%;">
							<div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="clientes.zipcode"/></span></div>
							<div class="col-xs-4"><span><bean:message key="clientes.numext"/></span></div>
							<div class="col-xs-4"><span><bean:message key="clientes.numint"/></span></div>
						</div>
						
						<div class="input-group" style="width: 100%;height: 27px;">
							<html:text  styleClass="input" style="width:32%" property="clnCPFis" maxlength="4"/>
							<html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="clnNumExtFis" maxlength="3"/>
							<html:text  styleClass="input" style="width:32%" property="clnNumIntFis" maxlength="2"/>
						</div>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.ciudad" /></span>
						<html:text property="clnCiudadFis"  maxlength="20" style="width:100%" styleClass="input"/>
					</div>
					
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.estado" /></span>
						<html:text property="clnEstadoFis"  maxlength="30" style="width:100%" styleClass="input"/>
					</div>
				</div>

				<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
                                    <span><bean:message key="clientes.bday"/></span>
					<div class="input-group date datetimepicker">
					<html:text onclick="fLimpiarFecha(this.form);" style="height: 25px; width:100%" styleClass="input-sm form-control" property="fechaBday" readonly="true"/>
                                        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                          
					</div>
                                    </div>
					<div class="form-group col-sm-4">
						<span><bean:message key="clientes.mail" /></span>
						<html:text style="width:100%" styleClass="input" maxlength="250" property="clnEMail"/>
					</div>
					
					<div class="form-group col-sm-4">
						<div class="input-group " style="width: 100%;">
							<div class="col-xs-4" style="margin-left: -15px;"><span><bean:message key="clientes.tel"/></span></div>
							<div class="col-xs-4"><span><bean:message key="clientes.tel2" /></span></div>
							<div class="col-xs-4"><span><bean:message key="clientes.cel" /></span></div>
						</div>
						
						<div class="input-group" style="width: 100%;height: 27px;">
							<html:text  styleClass="input" style="width:32%" property="clnTel" maxlength="4"/>
							<html:text  styleClass="input" style="margin-left: 2%;width: 32%;margin-right: 2%;" property="clnTel2" maxlength="3"/>
							<html:text  styleClass="input" style="width:32%" property="clnTelcel" maxlength="2"/>
						</div>
					</div> 
					
					<div class="form-group col-sm-12" align="right">
						<button data-toggle="tooltip" title="Buscar" name="botBuscar" style="margin-top: 20px;" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalidaCamposFilter(this.form))fBtnSubmit(this.form,'find');return false;" data-toggle="tooltip" data-placement="bottom">
							<span class="glyphicon glyphicon-cog"></span>
						</button>
					</div>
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
			<div class="form-group col-sm-3">
				<button data-toggle="tooltip" title="Agregar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAlta(this.form); return false;"><span class="glyphicon glyphicon-plus"></span></button>
				<button data-toggle="tooltip" title="Eliminar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form);return false;"><span class="glyphicon glyphicon-trash"></span></button>
				<button data-toggle="tooltip" title="Editar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEdita(this.form); return false;"><span class="glyphicon glyphicon-edit"></span></button>
			</div>
			
			<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
				<thead>
					<tr>
						<th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
						<th><bean:message key="clientes.id2"/></th>
						<th><bean:message key="clientes.app"/></th>
						<th><bean:message key="clientes.apm"/></th>
						<th><bean:message key="clientes.name"/></th>
						<th><bean:message key="clientes.status"/></th>
						<th><bean:message key="clientes.dirfisc"/></th>
						<th><bean:message key="clientes.rfc"/></th>
						<th><bean:message key="clientes.curp"/></th>
						<th><bean:message key="clientes.tel"/></th>
						<th><bean:message key="clientes.mail"/></th>
					</tr>
				</thead>
				<%	boolean toogle = false; %>
				<tbody>
					<logic:present name="tabla" scope="request">
					<logic:iterate name="tabla" id="clientes" type="com.tecmty.db.bean.ClientsDO">
					<%toogle = !toogle;%>
					<tr class="tableResults<%=toogle?0:1%>">
						<td align="center"><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="clientes" property="pk"/></html:multibox></td>
						<td ><bean:write name="clientes" property="clnId"/></td>
                                                        <td ><bean:write name="clientes" property="clnApPat"/> 
							<td><bean:write name="clientes" property="clnApMat"/></td> 
                                                        <td><bean:write name="clientes" property="clnName"/></td>
							<td><bean:write name="clientes" property="clnStatus"/></td>
							<td style=" white-space: pre-line;"><bean:write name="clientes" property="clnDirFis"/></td>
							<td><bean:write name="clientes" property="clnRFC"/></td>
							<td><bean:write name="clientes" property="clnCURP"/></td>
							<td><bean:write name="clientes" property="clnTel"/></td>
							<td style=" white-space: pre-line;"><bean:write name="clientes" property="clnEMail"/></td>
						</tr>
					</logic:iterate></logic:present>
                                        </tbody>
				</table>
				</div>
			</div>
		</div>
	</div>
</div>

</html:form>