                           
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/parcializar.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<logic:present name="noRESIDENCIAL" scope="request">
     <logic:notEqual name="valorMsje" value="****">
         <div class="error" align="center"><bean:write scope="request" name="noRESIDENCIAL"/></div>
     </logic:notEqual>
 </logic:present>
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="parcializar.titulo"/></strong></h2>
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
        <!--aqui empiezan los filtros-->
        <div class="box-body" >
              <logic:notPresent name="busquedaAccount" scope="request">
                  <jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.AccountsVO" scope="request"/>
              </logic:notPresent>
             <div class="form-group col-sm-12" style="margin-bottom:  0;padding:0;"> 
                 <div class="form-group col-sm-4">
                    <span> <bean:message key="parcializar.cuenta"/>:</span>
                    <logic:notEqual value="true" name="ParcializarJuridico" scope="session">
                         <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%; ">     
                                <html:text styleClass="input"  property="accId" onkeypress="return onEnter(event, this.form);" style="width:90%; " maxlength="12"/>
                                <button class="boton" style="width:10%; " onclick="fBtnEncuentraCuentaI(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
                                    <span class="glyphicon glyphicon-search"></span>
                                </button>
                            </div>
                         </div>
                    </logic:notEqual>
                    <logic:equal value="true" name="ParcializarJuridico" scope="session">
                        <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                            <div class="input-group" style="width:100%; ">    
                                <html:text styleClass="input" readonly="true"  property="accId" style="width:90%; " onkeydown="return onEnter(this.form);"  maxlength="12"/>
                                <button name="botonG" class="boton" style="width:10%; " disabled="disabled">
                                    <span class="glyphicon glyphicon-search"></span>
                                </button>
                            </div>
                        </div>
                    </logic:equal>
                 </div>
                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.cantidadPagar"/>:</span>
                    <div style="width:100%"> <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#,##0.00" ><bean:write name="busquedaAccount" property="cantidadPagar" /></fmt:formatNumber></div>
                 </div>
             </div>
             <div>
                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.nombre"/></span>
                    <div style="width:100%"><bean:write name="busquedaAccount" property="nombre"/></div>
                 </div>
                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.direccion"/>:</span>
                    <div style="width:100%"><bean:write name="busquedaAccount" property="direccion"/></div>
                 </div>
             </div>
             <div class="form-group col-sm-12" style="margin-bottom:  0;padding:0;">

                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.mesFacturacion"/>:</span>
                    <div style="width:100%"><bean:write name="busquedaAccount" property="mesFacturado"/></div>
                 </div>
                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.mes"/>:</span>
                    <div style="width:100%"><bean:write name="busquedaAccount" property="mes"/></div>
                 </div>
                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.mesesAdeudo"/>:</span>
                    <div style="width:100%"><bean:write name="busquedaAccount" property="dueMonths"/></div>
                 </div>
             </div>
             <div class="form-group col-sm-12" style="margin-bottom:  0;padding:0;">

                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.abono"/>:</span>
                    <html:text style="width:100%"  styleClass="input"  property="porcentaje" onkeypress="return validaCambioDatos(event, this.form);"  maxlength="10"/>
                 </div>
                 <div class="form-group col-sm-4" style="margin-bottom:5px">
                    <span><bean:message key="parcializar.plazo"/>:</span>
                    <html:text style="width:100%"  styleClass="input"  property="plazo" onkeypress="return validaCambioDatos(event, this.form);"  maxlength="2"/>
                 </div>
             </div>
             <div class="form-group col-sm-12" align="right" style="margin-bottom:0">
                <logic:empty name="busquedaAccount" property="nombre">
                             <button name="botonG" class="boton" disabled="disabled">
                                 <span class="glyphicon glyphicon-cog"></span>
                         </logic:empty>
                         <logic:notEmpty name="busquedaAccount" property="nombre">
                 <button name="botonG" class="boton" onclick="valCampos(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                     <span class="glyphicon glyphicon-cog"></span>
                 </logic:notEmpty>
             </div>
             <div class="col-sm-12 error" align="center" ><html:errors property="mensajeDeError"/></div>
                    <logic:present name="cuentaJuridico" scope="request">
                        <div class="col-sm-12 error" align="center" class="error"><%=request.getAttribute("cuentaJuridico")%></div>
                    </logic:present>
                    <logic:present name="parcializar.cuentaparcialidad" scope="session">
                        <logic:equal value="OK" name="parcializar.cuentaparcialidad" scope="session">
                            <div align="center" class="error"><html:errors property="parcializar.cuentaparcialidad"/></div>
                        </logic:equal>
                    </logic:present>
              <div class="form-group col-sm-12" style="padding:0; margin-bottom:0">
                 <div class="form-group col-sm-4">
                        <span><bean:message key="parcializar.comentarios"/>:</span>
                      <html:textarea  property="comentarios" styleClass="input" style="width:100%" rows="3"/>
                 </div>
             </div>
             <div class="form-group col-sm-12 tablenoinfo">
                       <table border="0" class="table table-bordered dt-responsive nowrap" cellspacing="0" width="100%" cellspacing="1"  id="gridTable1">
                                    <thead>
                                    <tr class="headerGrid" style="font-weight:bold">
                                        <td><bean:message key="parcializar.parcialidades"/></td>
                                        <td><bean:message key="parcializar.subtotal"/></td>
                                        <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<bean:message key="parcializar.iva"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                        <td><bean:message key="parcializar.cantidad"/></td>
                                        <td><bean:message key="parcializar.fechaVencimiento"/></td>
                                    </tr>
                                    </thead>
                        <%  boolean toogle = false;
                        %>
                        <tbody>
                                    <% int i=0;%>
                                    <logic:present name="conAbono" scope="request">
                                        <% i=-1;%>
                                    </logic:present>
                                    <logic:present name="lista.parcialidades" scope="request">
                                    <logic:iterate  id="elem" name="lista.parcialidades">
                                    <%i++;%>
                                    <tr >
                                        <td ><%=i%></td>
                                        <td ><input readonly="true" style="width:96%" Class="input" align="right" type="text" name="subtotal<%=i%>" value="<bean:write name="elem" property="subtotal"/>"></td>
                                        <td ><input readonly="true" style="width:96%" Class="input" align="right" type="text" name="taxes<%=i%>" value="<bean:write name="elem" property="taxes"/>"></td>
                                        <td ><input style="width:96%" Class="input" align="right" type="text" id="cantidad<%=i%>" name="cantidad<%=i%>" value="<bean:write name="elem" property="cantidad"/>" onkeypress="if(obtenTecla(event)=='13')return false; else return true;"></td>
                                        <td ><div class="input-group date" id="datepicker<%=i%>" style="width:100%">
                                                <input style="height: 25px; width:90%" Class="input"  styleClass="input-sm form-control" align="right" type="text" name="fechaVen<%=i%>" value="<bean:write name="elem" property="fechaVen"/>" readonly="true">
                                                <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                    </div>
                                            
                                        </td>
                                    </tr>
                                    </logic:iterate>
                                    </logic:present>
                                  </tbody>
                      </table>
             </div>
             <div class="form-group col-sm-12" align="right" style="padding:0px">
                
                 <logic:present name="lista.parcialidades" scope="request">
                       <button name="btnGuardar"  class="boton" onclick="return fBtnGuardar(this.form,'<bean:write name="parcializar.cuentaparcialidad"/>');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                       <logic:equal value="true" name="ParcializarJuridico" scope="session">
                           <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                       </logic:equal>
                   </logic:present>
                   <logic:notPresent name="lista.parcialidades" scope="request">
                      <button disabled="true" name="btnGuardar"  class="boton"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                      <logic:equal value="true" name="ParcializarJuridico" scope="session">
                          <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fRegresaJuridico(this.form, 'findLegal' , this.form.accId.value);" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                      </logic:equal>
                   </logic:notPresent>
             </div>
        </div>
    </div>
</div>             
                           
<logic:present name="HasAPartiality" scope="request">
        <script type="text/javascript">
        ALERTAGENERAL("No se puede parcializar. La cuenta tiene un convenio.");
        </script>

</logic:present>
<!--aqui terminan los filtros-->
</html:form>