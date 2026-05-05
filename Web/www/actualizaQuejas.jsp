<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/quejas">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="visitHour4e"/>
            <html:hidden property="cmplsId4e"/>
             <html:hidden property="accId"/>
            <!--aqui empiezan los filtros-->
<script type="text/javascript">
var band = false;
</script>
        <!DOCTYPE html>

            <logic:present name="alertaInsercion" scope="request">
            
            <script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
            
            </logic:present>
            
            <div class="col-sm-12 col-centered ">
                    <h2 class="text-center"><strong><bean:message key="quejas.resultadoQueja"/></strong></h2>
            </div> 
            
  <logic:notPresent name="quejasModificacion" scope="request">
           <jsp:useBean id="quejasModificacion" class="com.tecmty.db.bean.ComplaintsVO" scope="request"/>
  </logic:notPresent>
                <div class="col-sm-12 col-centered">
                    <div class="box box-default">
                    <!--aqui empiezan los filtros-->
                            <!-- <div class="box-header with-border" >
                                <h3 class="box-title"></h3>
                                <div class="box-tools pull-right">
                                    <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                                </div>
                            </div> -->
                            
                            <div class="box-body">
                                <div class="form-group col-sm-6" align="center">
                                    <span><bean:message key="quejas.cuenta"/>: </span>
                                    <bean:write name="quejasModificacion" property="accId"/>
                                </div>
                                <div class="form-group col-sm-6">
                                    <span><bean:message key="quejas.noQueja"/>: </span>
                                    <bean:write name="quejasModificacion" property="cmplsId"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.quejoso"/></span>
                                    <html:text style="width:100%" styleClass="input"  property="caller4e" maxlength="50" size="40%"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.direccion"/></span>
                                    <html:text styleClass="input"  property="address4e" maxlength="100" style="width:100%"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.entreCalles"/></span>
                                    <html:text styleClass="input"  property="streetsBetween4e" maxlength="80" style="width:100%"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.visitar"/></span>
                                    <div class="input-group date datetimepicker" align="left" style="width:100%">
                                            <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="visitDate4e" readonly="true"/>
                                          <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                                    </div>
                                </div>
                                <div class="form-group col-sm-2">
                                    <span><br></span>
                                    <div class="input-group date timepicker1" align="left" style="width:100%">
                                            <html:text styleId="hhmm1" style="height: 25px; width:100%" styleClass="input-sm form-control" property="horaTP" readonly="true"/>
                                          <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-time"></i></span>
                                    </div>
                                    <html:text  styleClass="input"  styleId="hora1" property="hora4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaHora(this.form,this.name);"/><p id="2p">:</p>
                                    <html:text styleClass="input"  styleId="minuto1" property="minuto4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros(event);" onblur="fValidaMinuto(this.form,this.name);"/>
                                    <html:select property="amPm4e" styleId="ampm" styleClass="input" style="width:3.5em">
                                        <html:options collection="quejas.AmPm" property="key" labelProperty="value"/>
                                    </html:select>
                                </div>
                                <div class="form-group col-sm-6">
                                    <span><bean:message key="quejas.descripcion"/></span>
                                    <html:textarea property="description4e" styleClass="input" style="width:100%;border: 1px solid #1a21a5 /*ColorSecLetras*/;" rows="3"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.tipoLlamada"/></span>
                                    <html:select property="ctId4e" styleClass="input" style="width:100%" onchange="fDoGet('getSelect.do?axn=getCatComplaintType&trg=cmptId4e&ctId4e='+this.value);band=true;">
                                        <html:options collection="comboTipoLlamada" property="ctId" labelProperty="ctDescription"/>
                                    </html:select>
                                     <html:select property="cmptId4e" styleClass="input" style="width:100%;margin-bottom: 5px;margin-top: 5px;" onfocus="if(band){fDoGet('getSelect.do?axn=getCatComplaintType2&trg=cmpt2Id4e&ctId4e='+this.form.ctId4e.value+'&cmptId4e='+this.value);band = false;}" onchange="fDoGet('getSelect.do?axn=getCatComplaintType2&trg=cmpt2Id4e&ctId4e='+this.form.ctId4e.value+'&cmptId4e='+this.value)">
                                        <html:options collection="comboTipoQueja1" property="cmptId" labelProperty="cmptDescription"/>
                                    </html:select>
            
                                    <logic:present name="comboTipoQueja2" scope="request">
                                        <html:select property="cmpt2Id4e" styleClass="input" style="width:100%">
                                            <html:options collection="comboTipoQueja2" property="cmpt2Id" labelProperty="cmpt2Description"/>
                                        </html:select>
                                    </logic:present>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.queja"/></span>
                                    <html:checkbox property="level4e" value="1"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.departamento"/></span>
                                    <html:select property="deptId4e" styleClass="input" style="width:99%">
                                        <html:options collection="departamentos.Quejas" property="deptId" labelProperty="deptName"/>
                                    </html:select>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.estatus"/></span>
                                    <html:select styleClass="input" property="status4e" style="width:100%">
                                        <html:options collection="quejasactualizacion.estatus" property="key" labelProperty="value"/>
                                      </html:select>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.tecnico"/></span>
                                    <html:select styleClass="input" property="tchnId4e" style="width:100%">
                                        <html:options collection="tchnName.FIND" property="key" labelProperty="value"/>
                                    </html:select>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.titular"/></span>
                                    <html:text style="width:100%" styleClass="input"  property="cliente" name="quejasModificacion" readonly="true"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.direccion"/></span>
                                    <html:text style="width:100%" styleClass="input"  property="direccion" name="quejasModificacion" readonly="true"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.usuarioCreacion"/></span>
                                    <html:text style="width:100%" styleClass="input"  property="usuarioCreacion" name="quejasModificacion" readonly="true"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.usuarioActualizacion"/></span>
                                    <html:text style="width:100%" styleClass="input"  property="usuarioModificacion" name="quejasModificacion" readonly="true"/>
                                </div>
                                <div class="form-group col-sm-4">
                                    <span><bean:message key="quejas.solution"/></span>
                                    <html:textarea property="solution" styleClass="input" style="width:100%;border: 1px solid #1a21a5 /*ColorSecLetras*/;" rows="3"/>
                                </div>
                                <div class="form-group col-sm-12" align="right">
                                <button data-toggle="tooltip" title="Guardar" onclick="return valCampos(this.form,2,<bean:write name="quejasModificacion" property="accId"/>)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                    <i class="glyphicon glyphicon-floppy-disk"></i>
                                </button>
                                      <logic:present name="cancelar" scope="session">
                                            <button  data-toggle="tooltip" title="Cancelar" class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                            <span class="glyphicon glyphicon-remove"></span></button>
                                    </logic:present>
                                    <logic:present name="backToAclarations" scope="session">
                                        <button  data-toggle="tooltip" title="Regresar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnRegresaAclaracionesAccountEdit(this.form,<bean:write name="quejasModificacion" property="accId"/>)">
                                        <span class="glyphicon glyphicon-arrow-left"></span></button>
                                    </logic:present>
                                </div>
                            </div>
                        </div>
                    </div>

          </html:form>
