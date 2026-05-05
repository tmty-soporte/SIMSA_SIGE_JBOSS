<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<html:form method="post" action="/admonServicios.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="cuenta"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="admonserv.title"/></strong></h2>
</div>
<div class="col-sm-12 col-centered">
    <div class="box box-default">
        <div class="box-header with-border" >
                                <h3 class="box-title"></h3>
                                <div class="box-tools pull-right">
                                    <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                                </div>
                            </div>
        <div class="box-body">
            <div class="form-group col-sm-12">
                <div class="form-group col-sm-4">
                    <span><bean:message key="admonserv.cuenta"/></span>
                    <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                        <div class="input-group" style="width:100%;">
                            <html:text styleClass="input" property="accId" onkeypress= "return submitUser(event, document.forms[0])" style="width:90%; " maxlength="8"/>
                            <button data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; " onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                <span class="glyphicon glyphicon-search"></span>
                            </button>
                        </div>
                    </div>
                </div>
                <div class="form-group col-sm-8" align="right">
                        <button style="margin: 20px;" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fvalidaCampos(this.form);" data-toggle="tooltip" title="Buscar">
                            <span class="glyphicon glyphicon-cog"></span>
                        </button>
                </div>
            </div>
            <logic:present name="datosCliente" scope="session">
                <div class="form-group col-sm-12">
                    <div class="form-group col-sm-4">
                        <span> Datos de la Cuenta :</span>
                        <div style="width:100%"><bean:write name="datosCliente" property="accId"/></div>
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="cobros.nombre"/>:</span>
                        <div style="width:100%"><bean:write name="datosCliente" property="clienteName"/></div>
                    </div>
                    <div class="form-group col-sm-4">
                        <span><bean:message key="cobros.dire"/>:</span>
                        <div style="width:100%"><bean:write name="datosCliente" property="clienteDireccion"/></div>
                    </div>
                </div>
            </logic:present>
            <logic:notPresent name="pagerTable" scope="request">
                <!--aqui empiezan las cajas de edicion-->
                <div class="form-group col-sm-12">
                   <div class="form-group col-sm-5">
                        <span><bean:message key="admonserv.conceptos"/> <bean:message key="admonserv.noinclu"/></span>
                        <html:select property="noIncluidos" ondblclick="fClickBtn(noIncluidos,incluidos,0);" styleClass="input" multiple="multiple" style="width:100%;height: auto;" size="15">
                             <logic:present name="Conceptos.noIncs">
                                 <html:options collection="Conceptos.noIncs" property="conId" labelProperty="conDescription"/>
                             </logic:present>
                         </html:select>
                    </div>
                    <div class="form-group col-sm-2" align="center">  
                         <div class="form-group col-sm-12" style="padding-top: 80px;"> 
                            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fClickBtn(noIncluidos,incluidos,1); return false;" data-toggle="tooltip" title="Agregar Todos"><span class="fa fa-angle-double-right" style="margin-top: 8.8%;"></span></button>
                        </div>
                        <div class="form-group col-sm-12" > 
                            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fClickBtn(noIncluidos,incluidos,0); return false;" data-toggle="tooltip" title="Agregar"><span class="fa fa-angle-right" style="margin-top: 40%;margin-bottom: 40%;"></span></button>
                        </div>
                        <div class="form-group col-sm-12" > 
                            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fClickBtn(incluidos,noIncluidos,0); return false;" data-toggle="tooltip" title="Quitar"><span class="fa fa-angle-left" style="margin-bottom: 40%;"></span></button>
                        </div>
                        <div class="form-group col-sm-12" > 
                            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fClickBtn(incluidos,noIncluidos,1); return false;" data-toggle="tooltip" title="Quitar Todos"><span class="fa fa-angle-double-left"></span></button>
                        </div>
                    </div>  
                    <div class="form-group col-sm-5">
                        <span><bean:message key="admonserv.conceptos"/> <bean:message key="admonserv.inclu"/></span>
                        <html:select property="incluidos" ondblclick="fClickBtn(incluidos,noIncluidos,0);" styleClass="input" multiple="multiple" style="width:100%;height: auto;" size="15">
                            <logic:present name="Conceptos.incs">
                                    <html:options collection="Conceptos.incs" property="conId" labelProperty="conDescription"/>
                            </logic:present>
                        </html:select>
                    </div>
                </div>
                <div class="form-group col-sm-12" align="right">
                    <logic:notPresent name="datosCliente" scope="session">
                        <button disabled="true" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fSubmit(this.form,'updateConcepts');" ><span class="glyphicon glyphicon-floppy-disk"></span></button>
                    </logic:notPresent>
                    <logic:present name="datosCliente" scope="session">
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fSubmit(this.form,'updateConcepts');return false;" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                    </logic:present>
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fSubmit(this.form,'default');" data-toggle="tooltip" title="Limpiar Datos"><span class="fa fa-eraser"></span></button>
                </div>
                <!--aqui terminan las cajas de edicion-->
            </logic:notPresent>
            <logic:present name="pagerTable" scope="request">
<div class="form-group col-sm-3"></div>
<div class="form-group col-sm-6">
<!--aqui empieza el grid de resultados-->
<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
    <thead>
    <tr class="headerGrid">
            <th><bean:message key="admonserv.clave"/></th>
            <th><bean:message key="admonserv.concepto"/></th>
            <th><bean:message key="admonserv.fechacrea"/></th>
    </tr>
    </thead>
<%  boolean toogle = false;
%><logic:present name="pagerTable" scope="request"><logic:iterate name="pagerTable" id="accxcon" type="com.tecmty.db.bean.AccxConceptsDO">
<%  toogle = !toogle;
%>  <tbody>
    <tr class="tableResults<%=toogle?0:1%>">
            <td ><bean:write name="accxcon" property="conId"/></td>
            <td><bean:write name="accxcon" property="conDescription"/></td>
            <td><bean:write name="accxcon" property="createdDateTimeString"/></td>
    </tr>
    </tbody>
</logic:iterate></logic:present>
<logic:empty name="pagerTable" scope="request"><tr class="tableResults0"><td colspan="7" class="error" align="center">CUENTA SIN CONCEPTOS</td></tr></logic:empty>
</table>
</div>
<div class="form-group col-sm-12" align="center">
<button  data-toggle="tooltip" title="Cerrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fSubmit(this.form,'default');">
<span class="glyphicon glyphicon-remove"></span></button>
</div>
</logic:present>
<!--aqui termina el grid de resultados-->
<!--aqui terminan los resultados-->
        </div>
    </div>
</div>

<!--aqui terminan los resultados-->
</html:form>