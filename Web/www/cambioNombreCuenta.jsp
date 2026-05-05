<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/cambioNombreCuenta.do">
<!--<htm l:hidden property="cuenta"/>-->
<!--<htm l:hidden property="cliente"/>-->
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="folio"/>
<!DOCTYPE html>
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="cambionombre.title"/></strong></h2>
    </div>
    <div class="col-sm-12 col-centered">
        <div class="box box-defautl">
            <div class="box-header with-border" >
                                <h3 class="box-title"></h3>
                                <div class="box-tools pull-right">
                                    <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                                </div>
                            </div>
            <div class="box-body">
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.nocuenta"/></span>
                    <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                        <div class="input-group" style="width:100%; "> 
                            <html:text onkeyup="fDeshabilita2(document.forms[0]);" styleClass="input" maxlength="15" property="accId" onkeypress="return submitUser(event, this.form,'a');"  style="width:90%; "/>
                            <button  data-toggle="tooltip" title="Encontrar" class="botonSmall" style="width:10%;" onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-search"> </span></button>
                        </div>
                    </div>
                </div>
                <div class="form-group col-sm-6" style="margin:20px">
                     <div align="center" class="error"><html:errors property="cambionombre.error"/></div>
                </div>
                <div class="form-group col-sm-12" align="right">
                    <button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBuscar(this.form,'find');return false;">
                        <span class="glyphicon glyphicon-cog"></span>
                    </button>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.cuenta"/></span><br>
                    <logic:notEqual name="datosCuenta" property="accId" value="0"><bean:write name="datosCuenta" property="accId" /></logic:notEqual>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.nombre"/></span><br>
                    <bean:write name="datosCuenta" property="clnName"/>
                    <bean:write name="datosCuenta" property="clnApPat"/>
                    <bean:write name="datosCuenta" property="clnApMat"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.direccion"/></span><br>
                    <bean:write name="datosCuenta" property="direccion"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.tarifa"/></span>
                    <bean:write name="datosCuenta" property="rteDescription"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.colonia"/></span><br>
                    <bean:write name="datosCuenta" property="rznName"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.telefono"/></span><br>
                    <bean:write name="datosCuenta" property="clnTel"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.localizacion"/></span><br>
                    <bean:write name="datosCuenta" property="locationNum"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.codigoPostal"/></span><br>
                    <logic:notEqual name="datosCuenta" property="lotZipCode" value="0"><bean:write name="datosCuenta" property="lotZipCode"/></logic:notEqual>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.claveCatastral"/></span><br>
                    <bean:write name="datosCuenta" property="lotCatNum"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="cambionombre.email"/></span><br>
                    <bean:write name="datosCuenta" property="clnEMail"/>
                </div>
                <div class="form-group col-sm-12" align="center">
                    <logic:present name="viewBtnFind" scope="request">
                        <input type="checkbox" onclick="fBtnView()" id="ck" checked>
                    </logic:present>
                    <logic:notPresent name="viewBtnFind" scope="request">
                        <input type="checkbox" onclick="fBtnView()" id="ck">
                    </logic:notPresent>
                    <span><bean:message key="cambionombre.docVigente"/></span>
                </div>
                <div id="clientesTabla" style="display:none">
                     <div class="form-group col-sm-4">
                        <span><bean:message key="cambionombre.nocliente"/></span>
                        <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%; ">        
                                <logic:present name="viewBtnFind" scope="request">
                                    <html:text  styleClass="input" maxlength="15" property="clnId" onkeyup="fDeshabilita(document.forms[0]);" onkeypress="return submitUser(event, this.form,'c');"  style="width:90%; "/>
                                </logic:present>
                                <logic:notPresent name="viewBtnFind" scope="request">
                                    <html:text styleClass="input" property="clnId" disabled="true" style="width:90%; "/>
                                </logic:notPresent>
                                <logic:present name="viewBtnFind" scope="request">
                                    <button  data-toggle="tooltip" title="Buscar Cliente" name="botBuscar" class="boton" onclick="fBtnEncuentraCliente(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%; ">
                                        <span class="glyphicon glyphicon-search"></span></button>
                                </logic:present>
                                <logic:notPresent name="viewBtnFind" scope="request">
                                    <button  data-toggle="tooltip" title="Buscar Cliente" class="boton" disabled="true" style="width:10%; ">
                                        <span class="glyphicon glyphicon-search"></span></button>
                                </logic:notPresent>
                            </div>
                        </div>
                    </div>
                    <div class="form-group col-sm-6" style="margin:20px">
                         <div align="center" class="error"><html:errors property="cambionombre.errorcliente"/></div>
                    </div>
                    <div class="form-group col-sm-12" align="right">
                        <logic:present name="viewBtnFind" scope="request">
                            <button style="margin-top:20px" data-toggle="tooltip" title="Buscar" name="botBuscar2" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBuscarCln(this.form)">
                                <span class="glyphicon glyphicon-cog"></span></button>
                        </logic:present>
                        <logic:notPresent name="viewBtnFind" scope="request">
                            <button style="margin-top:20px" data-toggle="tooltip" title="Buscar" class="boton" disabled="true">
                                <span class="glyphicon glyphicon-cog"></span></button>
                        </logic:notPresent>
                    </div>
                     <div class="form-group col-sm-4">
                        <span><bean:message key="cambionombre.nombre"/></span><br>
                        <bean:write name="datosCliente" property="clnName"/>
                        <bean:write name="datosCliente" property="clnApPat"/>
                        <bean:write name="datosCliente" property="clnApMat"/>
                    </div>
                     <div class="form-group col-sm-4">
                        <span><bean:message key="cambionombre.telefono"/></span><br>
                        <bean:write name="datosCliente" property="clnTel"/>
                    </div>
                     <div class="form-group col-sm-4">
                        <span><bean:message key="cambionombre.email"/></span><br>
                        <bean:write name="datosCliente" property="clnEMail"/>
                    </div>
                     <div class="form-group col-sm-12" align="right">
                        <logic:present name="datosCliente" scope="request">
                            <button  data-toggle="tooltip" title="Guardar" name="botGuardar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnInsert(this.form)">
                                <span class="glyphicon glyphicon-floppy-disk"></span></button>
                        </logic:present>
                    </div>
                </div>
                <logic:present name="cambionombrecuenta.error" scope="request">
                    <div class="form-group col-sm-12" align="center">
                         <div align="center" class="error"><html:errors property="cambionombrecuenta.error"/></div>
                    </div>
                </logic:present>
            </div>
        </div>
    </div>
</html:form>