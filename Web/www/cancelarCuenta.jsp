<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<script language="javaScript" src="js/cancelarCuenta.js" type="text/javascript"></script>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/cancelarCuenta.do">
<!--<htm l:hidden property="cuenta"/>-->
<!--<htm l:hidden property="cliente"/>-->
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/> 
<html:hidden property="clnId"/>

<table align="center"><tr><td  style="color: red; font-weight: bold;" ><html:errors property="errorBD"/></td></tr></table>
 <div class="col-md-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="cancelarcuenta.title"/></strong></h2>
 </div> 
 <div class="col-md-12 col-centered ">
                <div class="box box-default">
                    <div class="box-header with-border" >
                                <h3 class="box-title"></h3>
                                <div class="box-tools pull-right">
                                    <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                                </div>
                            </div>
                    <div class="box-body">

<div onkeypress="return submitUser(event, document.forms[0]);">
       <div class="form-group col-md-12">
                <div class="form-group col-md-4">
                    <span><bean:message key="cancelarcuenta.nocuenta"/>:</span>
                     <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                         <div class="input-group" style="width:100%; ">
                            <html:text maxlength="15" styleClass="input" property="accId" onkeyup="" style="width:90%; "/>
                            <button style="width:10%; " class="boton" onclick="fBtnEncuentraCuenta(document.forms[0]);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Buscar Cuenta">
                                <span class="glyphicon glyphicon-search"></span>
                            </button>     
                         </div>
                     </div>
                </div>
                </div>
                <div class="form-group">
                    <div class="col-md-12" >
                        <div class="col-md-12" align="right">
                             <button class="boton" onclick="fBtnBuscarAcc(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Buscar">
                             <span class="glyphicon glyphicon-cog"></span>
                         </button>
                        </div>
                    </div>
                </div>
            <logic:present name="imposibleCancelar" scope="request">
            <logic:equal value="adeudo" name="imposibleCancelar">
            <tr>
            <td class="fieldDis" colspan="2" align="right" style="color:red;">
            <bean:message key="cancelarcuenta.adeudoPendiente"/>:
            <html:text property="totalDue" styleClass="input" readonly="true" style="color: red;border:0px;background:none;"/></td> 
            </tr>
            </logic:equal>
            <logic:equal value="noExiste" name="imposibleCancelar">
            <tr>
            <td class="fieldDis" colspan="2" align="center" style="color:red;">
            <bean:message key="cancelarcuenta.noexistecuenta"/>
            </td> 
            </tr>
            </logic:equal>
            <logic:equal value="noConcepto" name="imposibleCancelar">
            <tr>
            <td class="fieldDis" colspan="2" align="center" style="color:green;">
            <bean:message key="cancelarcuenta.cuentasinconceptos"/>
            </td> 
            </tr>
            </logic:equal>
            </logic:present>
</div>
  <div>
        
               <div class="form-group col-md-12">
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.medidor"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="metId"/></div>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.diametro"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="dmtDescription"/></div>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.tipo"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="meterType"/></div>
            </div>
        </div>
        <div class="form-group col-md-12">
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.nombre"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="titular"/></div>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.direccion"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="direccion"/></div>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.colonia"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="rznName"/></div>
            </div>
         </div>
          <div class="form-group col-md-12">
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.telefono"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="clnTel"/></div>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.localizacion"/>:</span>
                <div style="width:100%; "><bean:write name="datosCuenta" property="localizacion"/></div>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.codigoPostal"/>:</span>
                <div style="width:100%; ">
                    <logic:notEqual name="datosCuenta" property="lotZipCode" value="0">
                        <bean:write name="datosCuenta" property="lotZipCode"/>
                    </logic:notEqual>
                </div>
            </div>
         </div>
            
         
    <logic:present name="cancelar" scope="request">
        <div class="form-group col-md-12">
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.ultimalectura"/></span>
                <div style="width:100%; "><bean:write name="datosConsumo" property="lectLecture"/></div>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.consumopromedio"/></span>
                <div style="width:100%; "> 
                    <logic:notEqual value="0" property="promedioActual" name="datosConsumo">
                        <bean:write name="datosConsumo" property="promedioActual"/>
                    </logic:notEqual>
                </div>
            </div>
             <!-- <bean:message key="cancelarcuenta.docVigente"/>
                <html:multibox property="cbId" onclick="fBtnMd(this.form);">1</html:multibox> -->
            <div class="form-group col-md-4">
                <span> <bean:message key="cancelarcuenta.motivo"/></span>
                <div style="width:100%; ">
                    <logic:present name="motivos.Cancelacion" scope="session">
                        <html:select property="rcanId" styleClass="input" style="width:100%">
                            <html:options collection="motivos.Cancelacion" property="rcanId" labelProperty="rcanName"/>
                        </html:select>       
                    </logic:present> 
                </div>
            </div>
        </div>
        <div class="form-group col-md-12">
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.precio"/>:</span>
                <html:text styleClass="fieldDis" property="precioMedidor" style="border:none;width:100%;text-align:center;" maxlength="9" disabled="false" readonly="true"/>
            </div>
            <div class="form-group col-md-4">
                <span><bean:message key="cancelarcuenta.consumo"/>:</span>
                <html:text styleClass="input" style="width:100%" property="consumo" onkeypress="return submitUserConsumo(event,this.form);"/>
            </div>
            
         </div>
         <div class="form-group col-md-12">
            <logic:present name="tabla" scope="request"> 
            <div class="form-group col-md-8">
            <table  class="table table-striped table-bordered dt-responsive nowrap">

    <tr align="center">
        <th colspan="2"><bean:message key="cancelarcuenta.concepto"/></th>
        <th colspan="2"><bean:message key="cancelarcuenta.precio"/></th>
        <th colspan="2"><bean:message key="cancelarcuenta.impuesto"/></th>
    </tr>
<%boolean toogle = false;%>
<logic:iterate name="tabla" id="conceptos" type="com.tecmty.db.bean.MovementsVO">
<%toogle = !toogle;%>
<tr  class="tableResults<%=toogle?0:1%>">
    <td nowrap="false" colspan="2">
        <bean:write name="conceptos" property="conDescription"/>
    </td>
    <td nowrap="false" colspan="2">
        $&nbsp;<bean:write name="conceptos" property="movSubtotal"/>
    </td>
     <td nowrap="false" colspan="2">
        $&nbsp;<bean:write name="conceptos" property="totalImpuestos"/>
    </td>
</tr>
</logic:iterate>
<tr>
<td colspan="6" class="headerTable">
<table align="center">
<tr>
<td class="headerTable">
  <span><bean:message key="cancelarcuenta.total"/>:</span>
</td>
<td>
<html:text styleClass="fieldDis" property="totalConceptos" style ="border:none;width:7em;text-align:center;" disabled="false" readonly="true"/>
</td>
</tr>
</table>
</td>
</tr>

            </table>
            </div>
<div class="form-group col-md-4">
    <br>
    <br>
    <br>
    <br>
    <br>
</div>
<div class="form-group col-md-4">
<table align="center">
<tr>
<td class="headerTable" style="font-size:20px">
  <span><bean:message key="cancelarcuenta.total"/>:</span>
</td>
<td>
<html:text  styleClass="fieldDis" property="total" style ="border:none;width:7em;text-align:center;font-size:18px;" disabled="false" readonly="true"/>
</td>
</tr>
</table>
        </div>

<div class="form-group col-md-12">
        <html:textarea styleClass="input" property="comments" style="width:100%" rows="3"/>
</div>
</logic:present>
       </div>
    </logic:present>
        <div class="form-group col-md-12" align="right">
            <div class="form-group col-md-12" align="right">
                <logic:present name="cancelar" scope="request">  
                   <logic:present name="tabla" scope="request">
                    <button  name="botonGuardar" class="boton" data-toggle="tooltip" title="Cancelar Cuenta" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelAcc(this.form,<bean:write name="datosCuenta" property="clnId"/>); return false;">
                        <span class="glyphicon glyphicon-floppy-disk"></span>
                    </button>
                    </logic:present>
                    <logic:notPresent name="tabla" scope="request">
                     <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true" data-toggle="tooltip" title="Cancelar Cuenta">
                        <span class="glyphicon glyphicon-floppy-disk"></span>
                     </button>
                    </logic:notPresent>
                </logic:present>
                <logic:notPresent name="cancelar" scope="request">   
                    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" disabled="true" data-toggle="tooltip" title="Cancelar Cuenta">
                        <span class="glyphicon glyphicon-floppy-disk"></span>
                    </button>
                </logic:notPresent>
            </div>
        </div>
    </div>
</div>
</div>
</div>
<!--aqui terminan los resultados-->
 <br> 
        <table align="center"><tr><td style="color: red; font-weight: bold;"><html:errors property="errorBD"/></td></tr></table>
<logic:present name="cancelar" scope="request">
<script type="text/javascript">
sumaTotal(document.forms[0]);
</script>
<script type="text/javascript">
/*fBtnMd(document.forms[0]);*/
</script>
</logic:present>
<logic:present name="finalizado">
  <script type="text/javascript">
  ALERTAGENERAL('<bean:write name="finalizado"/>');
  </script>
  <script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
</logic:present>
</html:form>