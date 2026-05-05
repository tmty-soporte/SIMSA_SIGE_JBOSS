<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

<div>
<html:form method="post" action="/inspections.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="tarifa4e"/>
<html:hidden property="anomaly4e"/>
<html:hidden property="comercialCal"/>
<html:hidden property="accId4e"/>
<html:hidden property="folId4e"/>
<!--aqui empiezan los filtros-->
<logic:present name="inspecciones.inspeccioneserror" scope="request">
<div align="center" class="error"><html:errors property="inspecciones.inspeccioneserror"/></div><br>
</logic:present>
<div>
  <logic:notPresent name="inspeccionview" scope="request">
    <jsp:useBean id="inspeccionview" class="com.tecmty.db.bean.InspectionsVO" scope="request"/>
  </logic:notPresent>
  <logic:present name="inspecciones.noticapturada" scope="request">
    <script type="text/javascript">
      ALERTAGENERAL('<bean:write name="inspecciones.noticapturada"/>');
    </script>
    </logic:present>
  <logic:equal name="inspectionsForm" property="axn" value="self.edit">
    <logic:present name="inspecciones.noticapturada" scope="request">
    <script type="text/javascript">
    ALERTAGENERAL('<bean:write name="inspecciones.noticapturada"/>');
    </script>
    </logic:present>
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="inspecciones.resultadodeinspeccion"/></strong></h2>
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
          <div class="box-body"  >
    <div class="panel-group">
        <div class="panel panel-default">
          <div class="panel-body">
            <div class="form-group col-sm-6" style="padding:0">
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                  <span><bean:message key="inspecciones.noti"/>:</span>
                </div>
                <div class="form-group col-sm-9">
                      <html:text maxlength="14" style="width:100%" styleClass="input" property="insId4e" onkeyup="fdeshabilitar(this.form)" onkeypress="return onEnterInspection(event, this.form,this.name);"/>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                  <span><bean:message key="inspecciones.cuenta"/>:</span>
                </div>
                <div class="form-group col-sm-9">
                    <logic:notEqual value="0" name="inspeccionview" property="accId">
                    <div style="widht:100%"><bean:write name="inspeccionview" property="accId"/></div>
                  </logic:notEqual>
                </div>
              </div>
              <div class="form-group col-sm-12">
                <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.titular"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="clnLname"/> <bean:write name="inspeccionview" property="clnLname2"/> <bean:write name="inspeccionview" property="clnName"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.direccion"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="clnFiscalAddr"/></div>
                    </div>
                  </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.localizacion"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                    <logic:notEqual value="0" name="inspeccionview" property="localization">
                    <div style="widht:100%"><bean:write name="inspeccionview" property="localization"/></div>
                  </logic:notEqual>
              </div>
            </div>
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.origen"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                <logic:notEqual value="0" name="inspeccionview" property="deptName">
                    <div style="widht:100%"><bean:write name="inspeccionview" property="deptName"/></div>
                </logic:notEqual>
              </div>
            </div>
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.estatus"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="status"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.folioSolicitud"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <logic:notEqual value="0" name="inspeccionview" property="folId">
                    <bean:write name="inspeccionview" property="folId"/>
                         <input type="hidden" value="<bean:write name="inspeccionview" property="folId"/>" id="folio" name="folio" >
                  </logic:notEqual>
              </div>
            </div>
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.telefono"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="clnTel"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.telefono2"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <html:text style="width:100%" styleClass="input" property="telefono24e" />
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.celular"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <html:text style="width:100%" styleClass="input" property="celular4e" />
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.motivo"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="anmDescription"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.subsistema"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="subName"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.sector"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="secName"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.tarifa"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="trfDescription"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.giro"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="girDescription"/></div>
                    </div>
                  </div>
                </div>
                  
                <div class="form-group col-sm-6" style="padding:0">
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.solicito"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="applicant"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.atiende"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="attendant"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.realatiende"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <html:text styleClass="input" property="realAttendant4e" style="width:100%"/>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.meter"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                <logic:notEqual value="0" name="inspeccionview" property="accMeter">
                    <div style="widht:100%"><bean:write name="inspeccionview" property="accMeter"/></div>
                  </logic:notEqual>
              </div>
            </div>
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.marca"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="mbrDescription"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.diametro"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="dmtDescription"/></div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-4">
                    <logic:notEmpty property="accMeter" name="inspeccionview">
                    <html:checkbox property="cambiarMedidor" value="1" onclick="valCorregirMedidor(this.form);"/>
                    </logic:notEmpty>
                    <logic:empty property="accMeter" name="inspeccionview">
                    <html:checkbox property="cambiarMedidor" disabled="true" value="1" onclick="valCorregirMedidor(this.form);"/>
                    </logic:empty>
                      <span><bean:message key="inspecciones.corregirMedidor"/>:</span>
                    </div>
                    <div class="form-group col-sm-4">
                <logic:notEqual value="0" name="inspeccionview" property="accId">
                <html:text style="width:100%" styleClass="input" property="meter4e" maxlength="15" disabled="true"/>
              </logic:notEqual>
                <logic:equal value="0" name="inspeccionview" property="accId">
                <html:text style="width:100%" styleClass="inputDis" property="meter4e" maxlength="15" disabled="true"/>
              </logic:equal>
              </div>
                  <div class="form-group col-sm-4">
                      <html:select style="width:100%" property="marca4e" styleClass="input" disabled="true">
                      <html:options collection="catmetersbrand.METID" property="mbrId" labelProperty="mbrDescription"/></html:select>
                </div>
              </div>
              <div class="form-group col-sm-12">
                <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.lectura"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                  <logic:notEqual value="0" name="inspeccionview" property="accId">
                  <html:text style="width:100%" styleClass="input" property="lectureMeter4e"/>
                  </logic:notEqual>
                  <logic:equal value="0" name="inspeccionview" property="accId">
                  <html:text value="" disabled="true" style="width:100%" styleClass="inputDis" property="lectureMeter4e"/>
                  </logic:equal>
              </div>
            </div>
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                <logic:notEmpty property="accMeter" name="inspeccionview">
                        <html:checkbox property="cambiarDiametro" value="1" onclick="valCorregirDiametro(this.form);"/>
                      </logic:notEmpty>
                      <logic:empty property="accMeter" name="inspeccionview">
                        <html:checkbox property="cambiarDiametro" disabled="true" value="1" onclick="valCorregirDiametro(this.form);"/>
                      </logic:empty>
                      <span><bean:message key="inspecciones.corregirDiametro"/>:</span>
                    </div>
                    <div class="form-group col-sm-9">
                      <html:select style="width:100%" property="pipeDiameter4e" styleClass="input" disabled="true">
                        <html:options collection="diametrosName" property="dmtId" labelProperty="dmtDescription"/>
                      </html:select>
                    </div>
                  </div>
                  <div class="form-group col-sm-12">
                    <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.anomaliaMedidor"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                        <logic:notEqual value="0" name="inspeccionview" property="accId">
                          <html:select styleClass="input" property="anomalyMeter4e" style="width:100%">
                            <html:options collection="anomaliasResultado" property="anmId"
                            labelProperty="anmDescription"/>
                          </html:select>
                        </logic:notEqual>
                <logic:equal value="0" name="inspeccionview" property="accId">
                  <html:select disabled="true" styleClass="input" property="anomalyMeter4e" style="width:100%">
                    <html:options collection="anomaliasResultado" property="anmId"
                    labelProperty="anmDescription"/></html:select>
                </logic:equal>
              </div>
            </div>
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.promediosugerido"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                <html:text  style="width:100%" styleClass="input" property="promSug4e"/>
              </div>
            </div>
            <div class="form-group col-sm-12">
              <div class="form-group col-sm-3">
                <span><bean:message key="inspecciones.corregirGiro"/>:</span>
              </div>
              <div class="form-group col-sm-9">
                <logic:notEqual value="0" name="inspeccionview" property="accId">
                <button onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnPopUp(this.form); return false;" data-toggle="tooltip" title="Corregir Giro"><span class="glyphicon glyphicon-edit"></span></button>
                </logic:notEqual>
                <logic:equal value="0" name="inspeccionview" property="accId">
                <button disabled="true" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton"><span class="glyphicon glyphicon-edit"></span></button>
                </logic:equal>
               </div>
            </div>
          </div>
                 <%--<logic:notEmpty property="trfDescription" name="inspeccionview">
                 <html:checkbox property="cambiarGiro" value="1" onclick="valCorregirGiro(this.form);"/>
                  </logic:notEmpty>
                  <logic:empty property="trfDescription" name="inspeccionview">
                 <html:checkbox property="cambiarGiro" disabled="true" value="1" onclick="valCorregirGiro(this.form);"/>
                  </logic:empty>
                  <bean:message key="inspecciones.corregirGiro"/>:</td>
                  <td align="left">
                <html:select onchange="fDoGet('getSelect.do?axn=getTARID&trg=giro4e&rteId='+this.value);" style="width:100%" property="tarifaCombo" styleClass="input" disabled="true" >
                      <html:options collection="tarifa.TARID" property="rteId" labelProperty="rteDescription"/></html:select>
                  </td>--%>
        
        
            <%--<tr>
                  <td align="left">
                <html:select style="width:100%" property="giro4e" styleClass="input" disabled="true">onchange="fDoGet('getSelect.do?axn=getGIRID&trg=tarifaCombo&indId='+this.value);">
                      <html:options collection="giro.GIRID" property="indId" labelProperty="indDescription"/></html:select>
                  </td>
                </tr>--%>
              <div class="form-group col-sm-12" align="center" style="padding:0">
                <div class="form-group col-sm-4" style="margin-top:35px;">
                  <div class="form-group col-sm-3">
                  <span><bean:message key="inspecciones.personas"/>:</span>
                </div>
                <div class="form-group col-sm-9">
                  <div class="form-group col-sm-6">
                    <span><bean:message key="inspecciones.adultos"/>:</span>
                          <html:text  style="width:100%" styleClass="input" property="adults4e" maxlength="5"/>
                        </div>
                        <div class="form-group col-sm-6">
                    <span><bean:message key="inspecciones.ninos"/>:</span>
                          <html:text style="width:100%"  styleClass="input" property="children4e" maxlength="5"/>
                        </div>
                      </div>
                    </div>
                    <div class="form-group col-sm-8">
                        <div class="form-group col-sm-12">
                          <div class="form-group col-sm-2"  style="margin-top:35px;">
                      <span><bean:message key="inspecciones.wc"/>:</span>
                      <html:text style="width:100%" styleClass="input" property="wc4e" maxlength="4" onkeyup="fWC(this.form);"/>
                          </div>
                    <div class="form-group col-sm-10">
                      <div class="form-group col-sm-2">
                  <span><bean:message key="inspecciones.fugaVertedero"/></span>
                      <input name="FV" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                    </div>
                    <div class="form-group col-sm-2">
                      <span><bean:message key="inspecciones.nivelAlto"/></span>
                      <input name="NA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-2">
                        <span><bean:message key="inspecciones.fugaSapito"/></span>
                        <input name="FED" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-2">
                        <span><bean:message key="inspecciones.huellaNivelAlto"/></span>
                        <input name="HNA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-2">
                            <span><bean:message key="inspecciones.cTina"/></span>
                        <input name="CT" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-2">
                        <span><bean:message key="inspecciones.noSePudoChecar"/> </span>
                  <input name="NSP" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                </div>
                <div class="form-group col-sm-2">
                  <span><bean:message key="inspecciones.ocupado"/></span>
                        <input name="O" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-2">
                        <span><bean:message key="inspecciones.normal"/></span>
                        <input name="N" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsWC(this.form);" disabled="true"/>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
                <div class="form-group col-sm-12" align="center" style="padding:0">
                <div class="form-group col-sm-4" >
                  <div class="form-group col-sm-3">
                  <span><bean:message key="inspecciones.bomba"/>:</span>
                      <html:text style="width:100%" styleClass="input" property="bomba4e" maxlength="4" onkeyup="fPUMP(this.form);"/>
                      </div>
                      <div class="form-group col-sm-9">
                  <div class="form-group col-sm-4">
                    <span><bean:message key="inspecciones.tirandoAgua"/></span>
                          <input name="TAP" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsPUMP(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-4">
                    <span><bean:message key="inspecciones.quemada"/></span>
                          <input name="QP" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsPUMP(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-4">
                    <span><bean:message key="inspecciones.normal"/></span>
                          <input name="NP" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsPUMP(this.form);" disabled="true"/>
                        </div>
                      </div>
                    </div>
                    <div class="form-group col-sm-8">
                      <div class="form-group col-sm-2">
                        <div class="form-group col-sm-12">
                    <span><bean:message key="inspecciones.hidro"/>:</span>
                    <html:text style="width:100%" styleClass="input" property="hidro4e" maxlength="4" onkeyup="fHIDRO(this.form);"/>                
                      </div>
                    </div>
                    <div class="form-group col-sm-9">
                        <div class="form-group col-sm-2">
                    <span><bean:message key="inspecciones.manometroMalEstado"/></span>
                    <input name="MME" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsHIDRO(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-2">
                    <span><bean:message key="inspecciones.pierdePresion"/></span>
                          <input name="PP" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsHIDRO(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-2">
                    <span><bean:message key="inspecciones.tirandoAgua"/></span>
                          <input name="TA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsHIDRO(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-2">
                    <span><bean:message key="inspecciones.quemada"/></span>
                    <input name="Q" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsHIDRO(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-2">
                    <span><bean:message key="inspecciones.normal"/></span>
                          <input name="NH" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsHIDRO(this.form);" disabled="true"/>
                        </div>
                      </div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12" align="center" style="padding:0">
                <div class="form-group col-sm-12" >
                  <div class="form-group col-sm-1" style="margin-top:35px;" >
                    
                          <span><bean:message key="inspecciones.tinaco"/>:</span>
                          <html:text style="width:100%" styleClass="input" property="tanque4e" maxlength="4" onkeyup="fTANK(this.form);"/>
                        
                      </div>
                      <div class="form-group col-sm-11">
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.checarPorTenerLaTapaSellada"/></span>
                        <input name="NSPS" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.checarTapaMuyPesada"/></span>
                          <input name="NSPP" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.derramandoseAgua"/></span>
                          <input name="DA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.pinchadaEnMalEstado"/></span>
                        <input name="PME" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.valvulaNoSella"/></span>
                          <input name="VNS" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.valvulaSuelta"/></span>
                          <input name="VS" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.flotadorSuelto"/></span>
                          <input name="FS" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.flotadorAbajoNivelAgua"/></span>
                          <input name="FANA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.fisuraTinacoCisterna"/></span>
                          <input name="F" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.llaveSheckNoSella"/></span>
                          <input name="CHNS" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.llaveSheckNoFuncionaRegresaAgua"/></span>
                    <input name="CHRA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.enSuperficie"/></span>
                          <input name="S" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.enterrado"/></span>
                          <input name="E" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                        <div class="form-group col-sm-1">
                    <span><bean:message key="inspecciones.normal"/></span>
                          <input name="NT" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsTANK(this.form);" disabled="true"/>
                        </div>
                      </div>
                    </div>
                  </div>
                  <div class="form-group col-sm-12" align="center" >
                <div class="form-group col-sm-1">
                <span><bean:message key="inspecciones.cisternas"/>:</span>
                    <html:text style="width:100%" styleClass="input" property="cisterna4e" maxlength="4" onkeyup="fCISTERNA(this.form);"/>
                  </div>
                  <div class="form-group col-sm-11">
                <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.checarPorTenerLaTapaSellada"/></span>
                        <input name="NSPS2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.checarTapaMuyPesada"/></span>
                        <input name="NSPP2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.derramandoseAgua"/></span>
                        <input name="DA2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                    </div>
                    <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.pinchadaEnMalEstado"/></span>
                        <input name="PME2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.valvulaNoSella"/></span>
                        <input name="VNS2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.valvulaSuelta"/></span>
                        <input name="VS2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.flotadorSuelto"/></span>
                  <input name="FS2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                    </div>
                    <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.flotadorAbajoNivelAgua"/></span>
                      <input name="FANA2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.fisuraTinacoCisterna"/></span>
                      <input name="F2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.llaveSheckNoSella"/></span>
                        <input name="CHNS2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.llaveSheckNoFuncionaRegresaAgua"/></span>
                        <input name="CHRA2" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                      <div class="form-group col-sm-1">
                  <span><bean:message key="inspecciones.normal"/></span>
                        <input name="NC" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsCISTERNA(this.form);" disabled="true"/>
                      </div>
                  </div>
                  </div>
                  
            <!--ap. de aire -->
            <div class="form-group col-sm-12" align="center" style="padding:0">
                  <div class="form-group col-sm-7" >
                    <div class="form-group col-sm-2">
                    <span><bean:message key="inspecciones.aparatodeaire"/>:</span>
                        <html:text style="width:100%" styleClass="input" property="apAire4e" maxlength="4" onkeyup="fAPAIRE(this.form);"/></td>
                        </div>
                        <div class="form-group col-sm-10">
                          <div class="form-group col-sm-2">
                      <span><bean:message key="inspecciones.desconectado"/></span>
                            <input name="D" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsAPAIRE(this.form);" disabled="true"/>
                          </div>
                          <div class="form-group col-sm-2">
                      <span><bean:message key="inspecciones.sinUso"/></span>
                            <input name="SU" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsAPAIRE(this.form);" disabled="true"/>
                          </div>
                          <div class="form-group col-sm-2">
                      <span><bean:message key="inspecciones.conFuga"/></span>
                            <input name="CF" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsAPAIRE(this.form);" disabled="true"/>
                          </div>
                          <div class="form-group col-sm-2">
                      <span><bean:message key="inspecciones.cTina"/></span>
                            <input name="CTAA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsAPAIRE(this.form);" disabled="true"/>
                          </div>
                          <div class="form-group col-sm-2">
                      <span><bean:message key="inspecciones.normal"/></span>
                            <input name="NAA" class="input" style="width:100%" maxlength="3" onkeyup="fCommentsAPAIRE(this.form);" disabled="true"/>
                          </div>
                        </div>
                      </div>
          <!--fin ap. de aire -->
          <!--lavadoras -->
              <div class="form-group col-sm-5" >
                  <div class="form-group col-sm-4">
                  <span><bean:message key="inspecciones.lavadoras"/>:</span>
                    <html:text style="width:100%" styleClass="input" property="washingMachine4e" onkeyup="fWM(this.form);" maxlength="4"/>
                </div>
                <div class="form-group col-sm-8" style="margin-top: 20px;">
                        <html:select property="combolavadoras4e" styleClass="input" style="width:100%" disabled="true" onchange="fCommentsWM(this.form);">
                        <html:options collection="lavadorasresults.LAVID" property="key" labelProperty="value"/></html:select>
                  </div>
                </div>
              </div>
          <!--fin lavadoras -->
          <div class="form-group col-sm-12" style="padding:0">
            <div class="form-group col-sm-3">
                <div class="form-group col-sm-6">
                <span><bean:message key="inspecciones.alberca"/>:</span>
                      <html:text style="width:100%" styleClass="input" property="alberca4e" maxlength="4"/>   
                    </div>
                    <div class="form-group col-sm-6">
                <span><bean:message key="inspecciones.jardin"/>:</span>
                      <html:text style="width:100%" styleClass="input" property="jardin4e" maxlength="6" onkeyup="fTipoRiego(this.form);"/>
                    </div>
                  </div>
                  <div class="form-group col-sm-3">
              <span><bean:message key="inspecciones.tipoderiego"/>:</span>
                  <html:select property="irrigationType4e" styleClass="input" disabled="true" style="width:100%">
                        <html:options collection="riegoresults.RIEID" property="key" labelProperty="value"/>
                  </html:select>
              </div>
              <div class="form-group col-sm-3">
              <span><bean:message key="inspecciones.fecha"/>:</span>
                    <div class="input-group date" id="datepicker1" style="width:100%">
                  <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" styleId="metInvoiceDate4e" property="fecha4e"/>
                  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                </div>
                    </div>
                    <div class="form-group col-sm-3">
              <span><bean:message key="inspecciones.fugainterna"/>:</span>
                    <html:checkbox property="fugaInterna4e" value="1" />
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.observacionpredio"/>:</span>
                    <html:select  property="lotComments4e" styleClass="input" style="width:100%">
                      <html:options collection="catobspred.OBSID" property="obsId" labelProperty="obsDescription"/></html:select>
                  </div>
                  <div class="form-group col-sm-4" >
              <span><bean:message key="inspecciones.resultado"/>:</span>
                    <logic:present name="folioContrato">
                      <html:select property="result4e" styleClass="input" style="width:100%">
                      <html:options collection="catresults.Contrato" property="resId" labelProperty="resDescription"/></html:select>
                    </logic:present>
                    <logic:notPresent name="folioContrato">
                      <html:select property="result4e" styleClass="input" style="width:100%">
                      <html:options collection="catresults.RESIDINS" property="resId" labelProperty="resDescription"/></html:select>
                    </logic:notPresent>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.inspector"/>:</span>
                    <html:select property="inspector4e" styleClass="input" style="width:100%">
                        <html:options collection="inspectoresNameInsert" property="key" labelProperty="value"/></html:select>
                    </div>
                  </div>
                 </div>
               </div>
               </div>
               <div class="panel panel-default">
            <div class="panel-heading" align="center" style="font-weight:bold">
              <span><bean:message key="inspecciones.descripcion"/></span>
            </div>
            <div class="panel-body">
              <html:textarea  property="comments4e" styleClass="input" style="width:100%" rows="6"/>
            </div>
          </div>
        </div>
            <div class="form-group col-sm-12" align="right">
              <logic:notEmpty name="inspeccionview" property="clnName">
                <logic:equal value="<%=com.tecmty.Constants.TERMINADA%>"  name="inspeccionview" property="status">
          
                                      <logic:present name="ultimateInspections" scope="request">
                                              <logic:equal name="ultimateInspections" value="OK">
                                                  <button  name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="return fBtnGuardarResultadoInspeccion(this.form);" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                                              </logic:equal>
                                              <logic:notEqual name="ultimateInspections" value="OK">
                                                  <button name="botonGuardar" class="boton" disabled><span class="glyphicon glyphicon-floppy-disk"></span></button>
                                              </logic:notEqual>
                                      </logic:present>
                </logic:equal>
                <logic:notEqual value="<%=com.tecmty.Constants.TERMINADA%>" name="inspeccionview" property="status">
                  <button  name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="return fBtnGuardarResultadoInspeccion(this.form);" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
                </logic:notEqual>
              </logic:notEmpty>
              <logic:empty name="inspeccionview" property="clnName"> <button name="botonGuardar" class="boton" disabled><span class="glyphicon glyphicon-floppy-disk"></span></button></logic:empty>
              <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelar(this.form)" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
            </div>
            <script type="text/javascript">
            function fLoad(){
            fTipoRiego(document.forms[0]);
            document.onkeydown = function(){ hotkeyInspecciones( document.forms[0] ) } ;
              document.onkeyup = function(){ hotkeyInspecciones( document.forms[0] ) } ;
            }
            </script>
        </div>
      </div>
    </div>
  </logic:equal>
<!-- AKI TERMINA LA PANTALLA DE CAPTURA DE RESULTADO -->


<!-- AKI EMPIEZA LA PANTALLA DE VISTA DE DETALLE -->
<logic:equal name="inspectionsForm" property="axn" value="self.view">
<html:hidden property="insId4e"/>
<div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong>Detalle de Inspección</strong></h2>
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
          <div class="box-body"  >
  <div class="panel-group">
    <div class="panel panel-default">
     <div class="panel-body">
          <div class="form-group col-sm-12">
            <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.noti"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="insId"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.cuenta"/>:</span>
                    <logic:notEqual value="0" name="inspeccionview" property="accId">
                  <div style="widht:100%"><bean:write name="inspeccionview" property="accId"/></div>
               </logic:notEqual>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.titular"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="clnLname"/> <bean:write name="inspeccionview" property="clnLname2"/> <bean:write name="inspeccionview" property="clnName"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.direccion"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="clnFiscalAddr"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.localizacion"/>:</span>
                    <logic:notEqual value="0" name="inspeccionview" property="localization">
                  <div style="widht:100%"><bean:write name="inspeccionview" property="localization"/></div>
                </logic:notEqual>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.origen"/>:</span>
                    <logic:notEqual value="0" name="inspeccionview" property="deptName">
                  <div style="widht:100%"><bean:write name="inspeccionview" property="deptName"/></div>
                </logic:notEqual>
            </div>
          </div>
          <div class="form-group col-sm-12">
            <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.estatus"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="status"/></div>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.folioSolicitud"/>:</span>
                    <logic:notEqual value="0" name="inspeccionview" property="folId">
                  <div style="widht:100%"><bean:write name="inspeccionview" property="folId"/></div>
                </logic:notEqual>
            </div>
            <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.meter"/>:</span>
                    <logic:notEqual value="0" name="inspeccionview" property="accMeter">
                  <div style="widht:100%"><bean:write name="inspeccionview" property="accMeter"/></div>
                </logic:notEqual>
            </div>
          </div>
          <div class="form-group col-sm-12">
            <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.marca"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="mbrDescription"/></div>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.diametro"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="dmtDescription"/></div>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.telefono"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="clnTel"/></div>
                </div>
              </div>
              <div class="form-group col-sm-12">
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.telefono2"/>:</span>
                  <div style="widht:100%"><bean:write name="inspeccionview" property="clnTel2"/></div>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.celular"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="clnTelCel"/></div>
                  </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.motivo"/>:</span>
                    <div style="width:100%"><bean:write name="inspeccionview" property="anmDescription"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.subsistema"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="subName"/></div>
                  </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.sector"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="secName"/></div>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.solicito"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="applicant"/></div>
                </div>
              </div>
              <div class="form-group col-sm-12">
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.atiende"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="attendant"/></div>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.realatiende"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="realAttendant"/></div>
                </div>
                <div class="form-group col-sm-4">
              <div style="widht:100%"><span><bean:message key="inspecciones.medidorReportado"/>:</span></div>
              <div class="form-group col-sm-6" style="padding:0">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="meter"/></div>
                    </div>
                    <div class="form-group col-sm-6" style="padding:0">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="mbrDescriptionIns"/></div>
                    </div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
            <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.lectura"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="lectureMeter"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.promediosugerido"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="averageSuggested"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.tarifa"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="trfDescription"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.tipodecuenta"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="tacDescription"/></div>
                </div>
                <div class="form-group col-sm-4" style="padding:0">
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.personas"/>:</span>
                    <logic:notEqual value="0" name="inspeccionview" property="persons">
                      <div style="widht:100%"><bean:write name="inspeccionview" property="persons"/></div>
                    </logic:notEqual>
                    </div>
                    <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.adultos"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="adults"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.ninos"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="children"/></div>
                  </div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.wc"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="wc"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.aparatodeaire"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="airConditioner"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.tinaco"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="tank"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.cisternas"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="cistern"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.hidro"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="hidro"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.bomba"/>:</span>
                      <div style="widht:100%"><bean:write name="inspeccionview" property="pump"/></div>
                    </div>
                    <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.jardin"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="garden"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.tipoderiego"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="riego"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.lavadoras"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="washingMachine"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.fugainterna"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="fuga"/></div>
                  </div>  
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.alberca"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="pool"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.observacionpredio"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="obsDescription"/></div>
                  </div>
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.fecha"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="executionDateString"/></div>
                  </div>
                </div>
                <div class="form-group col-sm-12">
                  <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.inspector"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="inspectorName"/></div>
                </div>
                <div class="form-group col-sm-4">
              <span><bean:message key="inspecciones.resultado"/>:</span>
                    <div style="widht:100%"><bean:write name="inspeccionview" property="resDescription"/></div>
                </div>
            </div>
        </div>
      </div>
       <div class="panel panel-default">
          <div class="panel-heading" align="center" style="font-weight:bold">
              <span><bean:message key="inspecciones.descripcion"/></span>
            </div>
            <div class="panel-body">
              <div style="widht:100%"><bean:write name="inspeccionview" property="comments"/></div>
            </div>
        </div>
      </div>
              <div class="form-group col-sm-12" align="right">
              <logic:notPresent name="regresaAclaraciones" scope="request">
                  <logic:equal name="inspeccionview" property="status" value="<%=com.tecmty.Constants.EN_INSPECCION%>">
                  <button class="boton" onclick="fBtnEditarSelf(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Resultado de Inspección" ><span class="fa fa-file-text-o"></span></button>
                       </logic:equal>
                            <logic:equal name="inspeccionview" property="status" value="<%=com.tecmty.Constants.TERMINADA%>">
                                <logic:present name="ultimateInspections" scope="request">
                                        <logic:equal name="ultimateInspections" value="OK">
                                            <button class="boton" onclick="fBtnEditarSelf(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" disabled><span class="fa fa-file-text-o"></span></button>
                                        </logic:equal>
                                </logic:present>
                            </logic:equal>
                                 <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="imprimirDetalle(this.form,'<bean:write name="inspeccionview" property="status"/>'); return false;" data-toggle="tooltip" title="Imprimir"><span class="glyphicon glyphicon-print"></span></button>
                    <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelar(this.form)" data-toggle="tooltip" title="Cancelar"><span class="glyphicon glyphicon-remove"></span></button>
                
                </logic:notPresent>
                <logic:present name="regresaAclaraciones" scope="request">
                    <logic:equal value="cuenta" name="regresaAclaraciones">
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick=" fBuscaCuentaAclaracion(this.form, 'inspeccionesView' , this.form.accId4e.value)" data-toggle="tooltip" title="Regresar" alt="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                    </logic:equal>
                    <logic:equal value="folio" name="regresaAclaraciones">
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick=" fBuscaFolioAclaracion(this.form, 'viewInspeccionesFolio' , this.form.folId4e.value)" data-toggle="tooltip" title="Regresar"><span class="glyphicon glyphicon-arrow-left"></span></button>
                    </logic:equal>
                </logic:present>
              </div>
            </div>
            </div>
          </div>
  </logic:equal>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
<br>
<!--aqui terminan los resultados-->
<logic:present name="inspecciones.inspeccioneserror" scope="request">
<div align="center" class="error"><html:errors property="inspecciones.inspeccioneserror"/></div><br>
</logic:present>

            </html:form>
           </div>
              