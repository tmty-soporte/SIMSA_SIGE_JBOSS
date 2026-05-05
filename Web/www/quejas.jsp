<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/quejas.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="source" value="quejas"/>
<html:hidden property="axnPager"/>
<html:hidden property="afterInsert"/>
<!--aqui empiezan los filtros-->
<!DOCTYPE html>
<logic:present name="alertaInsercion" scope="request">
<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
</logic:present>
<center><h2 class=""><strong><bean:message key="quejas.title"/></strong></h2></center>
<div class="col-sm-12 col-centered">
  <div class="box box-default">
    <div class="box-header with-border" >
      <h3 class="box-title"></h3>
      <div class="box-tools pull-right">
        <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
      </div>
    </div>
    <div class="box-body">
      <div class="form-group col-sm-6">
        <span><bean:message key="quejas.cuenta"/>:</span>
        <div class="input-group" style="width:100%; ">
          <div class="input-group" style="width:100%; ">
            <html:text maxlength="14"  styleClass="input" property="accId" style="width: 95%;" />
            <button style="width: 5%" data-toggle="tooltip" title="Buscar" class="botonSmall" onclick="fBtnEncuentraCuentaQ(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" ><span class="fa fa-search"/>
            </button>
          </div>
        </div>
      </div>
      <div class="form-group col-sm-6">
        <span><bean:message key="quejas.prioridad"/>:</span>
        <html:select styleClass="input" property="level" style="width:100%">
        <html:options collection="quejas.prioridadBusqueda" property="key" labelProperty="value"/>
        </html:select>
      </div>
      
      <div class="form-group col-sm-6">
        <span><bean:message key="quejas.noQueja"/>:</span>
        <div class="input-daterange input-group">
         <span class="input-group-addon" style="font-size:11px;"><bean:message key="quejas.inicial"/></span>
         <html:text maxlength="14"  styleClass="input" style="width:100%" property="quejaInicial"/>
         <span class="input-group-addon" style="font-size:11px;"><bean:message key="quejas.final"/></span>
         <html:text maxlength="14"  styleClass="input" style="width:100%" property="quejaFinal" />
       </div>
     </div>
     <div class="form-group col-sm-6">
      <span style="float: left; width: 100%"><bean:message key="quejas.fechaRealizacion"/>:</span>
      <div class="input-group date datetimepicker1" style="width: 50%; float: left;">
        <span class="input-group-addon" style="font-size: 11px;"><bean:message key="quejas.inicial"/></span>
        <html:text onclick="fLimpiarFechaInicial(this.form);" style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control" property="fechaInicial" readonly="true"/>
        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
      </div>
      <br>
      <div class="input-group date datetimepicker2" style="float: right; width: 50%;">
        <span class="input-group-addon" style="font-size: 11px;"><bean:message key="quejas.final"/>&nbsp&nbsp&nbsp</span>
        <html:text onclick="fLimpiarFechaFinal(this.form);" style="height: 25px; width:100%;text-align: left;" styleClass="input-sm form-control" property="fechaFinal" readonly="true"/>
        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
      </div>
    </div>
    <br>
      <div class="form-group col-sm-6">
      <span><bean:message key="quejas.estatus"/>:</span>
      <html:select styleClass="input" property="status" style="width: 100%">
      <html:options collection="quejas.estatus" property="key" labelProperty="value"/>
      </html:select>
    </div>
    <div class="form-group col-sm-6">
      <span style="float: left; width: 100%;"><bean:message key="quejas.fechaVisita"/>:</span>
      <div class="input-group date datetimepicker3" style="width: 50%; float: left;">
        <span class="input-group-addon" style="font-size: 11px;"><bean:message key="quejas.inicial"/></span>
        <html:text onclick="fLimpiarFechaInicialV(this.form);" style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="fechaInicialV" readonly="true"/>
        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
      </div>
      <div class="input-group date datetimepicker4" style="width: 50%; float: right;">
        <span class="input-group-addon" style="font-size: 11px;"><bean:message key="quejas.final"/></span>
        <html:text onclick="fLimpiarFechaFinalV(this.form);" style="height: 25px;text-align: left;" styleClass="input-sm form-control" property="fechaFinalV" readonly="true"/>
        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
      </div>
    </div>
    <br><br>
     <div class="form-group col-sm-6">
          <span><bean:message key="quejas.subsistema"/>:</span>
      <html:select styleClass="input" property="subId" style="width:100%">
      <html:options collection="quejas.subsistema" property="subId" labelProperty="subName"/>
      </html:select>
      </div>
    <div class="form-group col-sm-6">
      <span><bean:message key="quejas.sector"/>:</span>
      <html:select styleClass="input" property="secId" style="width:100%">
      <html:options collection="quejas.sector" property="secId" labelProperty="secName"/>
      </html:select>
    </div>
  <div class="form-group col-sm-6">
    <span><bean:message key="quejas.departamento"/>:</span>
    <html:select property="deptId" styleClass="input" style="width: 100%">
    <html:options collection="departamentos.QuejasFIND" property="deptId" labelProperty="deptName"/>
    </html:select>
    <span><bean:message key="quejas.createdUser"/>:</span>
    <html:select styleClass="input" property="createdUser" style="width:100%">
    <html:options collection="createdUser.FIND" property="key" labelProperty="value"/>
    </html:select>
     <span><bean:message key="quejas.tecnico"/>:</span>
    <html:select styleClass="input" property="techniciansName" style="width:100%">
    <html:options collection="tchnName.FIND" property="key" labelProperty="value"/>
    </html:select> 
  </div>
     <div class="form-group col-sm-6">
      <span><bean:message key="quejas.tipoLlamada"/>:</span>
      <html:select property="ctId" style="width:100%" styleClass="input" onchange="fDoGet('getSelect.do?axn=getCatComplaintTypeFind&trg=cmptId&ctId='+this.value);band=true;">
      <html:options collection="comboTipoLlamadaBusqueda" property="ctId" labelProperty="ctDescription"/>
      </html:select>
      <br>
      <br>
      <html:select  property="cmptId" styleClass="input" style="width:100%" onfocus="if(band){fDoGet('getSelect.do?axn=getCatComplaintType2Find&trg=cmpt2Id&ctId='+this.form.ctId.value+'&cmptId='+this.value);band = false;}" onchange="fDoGet('getSelect.do?axn=getCatComplaintType2Find&trg=cmpt2Id&ctId='+this.form.ctId.value+'&cmptId='+this.value)">
      <html:options collection="comboTipoQueja1Busqueda" property="cmptId" labelProperty="cmptDescription"/>
      </html:select>
      <br>
      <br>
      <logic:present  name="comboTipoQueja2" scope="request">
      <html:select  property="cmpt2Id" styleClass="input" style="width:100%">
      <html:options collection="comboTipoQueja2Busqueda" property="cmpt2Id" labelProperty="cmpt2Description"/>
      </html:select>
    </logic:present>
  </div>
  <div class="form-group col-sm-6">
    
  </div>
  <div class="form-group col-sm-12">
      <div align="right">
      <button  data-toggle="tooltip" title="Buscar" name="botBuscar" class="boton"  onclick="fBtnValBuscarQuejas(this.form)">
        <span class="glyphicon glyphicon-cog"></span></button>
      </div>
    </div>
  </div>
</div>
</div>
<div class="col-sm-12 col-centered">
  <div class="box box-default">
    <div class="box-header with-border">
      <div class="box-body">
        <%  String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
        if(keyPage != null){
        Pager pager = (Pager)session.getAttribute(keyPage);
        if(pager != null && pager.getNumPages() > 0){
        request.setAttribute("tabla",pager.getPage());
      }
    }%>
    
    <div class="table-responsive">
    <div class="form-group col-sm-4">
      <button  data-toggle="tooltip" title="Alta de Solucitud" class="boton" onclick="fBtnCaptura(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
        <span class="glyphicon glyphicon-plus"></span></button>
        <button  data-toggle="tooltip" title="Imprimir"  class="boton" onclick="imprimir(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
          <span class="glyphicon glyphicon-print"></span></button>
          <button  data-toggle="tooltip" title="Imprimir Raiser"  class="boton" onclick="imprimirRaiser(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
            <span class="glyphicon glyphicon-print"></span></button>
          </div>
          <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
            <thead>
              <tr>
                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                <th><bean:message key="quejas.noQueja"/></th>
                <th><bean:message key="quejas.cuenta"/></th>
                <th><bean:message key="quejas.fechaCreacion"/></th>
                <th><bean:message key="quejas.fechaVisita"/></th>
                <th><bean:message key="quejas.titular"/></th>
                <th><bean:message key="quejas.direccion"/></th>
                <th><bean:message key="quejas.tipoLlamada"/></th>
                <th><bean:message key="quejas.solicito"/></th>
                <th><bean:message key="quejas.direccion"/></th>
                <th><bean:message key="quejas.departamento"/></th>
                <th><bean:message key="quejas.estatus"/></th>
              </tr> 
            </thead>
            <%  boolean toogle = false;%>
            <tbody>
              <logic:present name="tabla" scope="request">
              <logic:iterate name="tabla" id="quejas" type="com.tecmty.db.bean.ComplaintsVO">
              <%  toogle = !toogle;%>
              <logic:equal value="1" property="cmplsLevel" name="quejas">
              <logic:equal name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
              <tr class="tableResults<%=toogle?0:1%>">
                <td >
                  <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                  <bean:write name="quejas" property="cmplsId"/>
                  </html:multibox>
                  <input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
                </td>
                <td >
                  <a   href="quejas.do?axn=self.edit&cmplsId4e=<%=quejas.getCmplsId()%>"><bean:write name="quejas" property="cmplsId"/></a>
                </td>
                <td>
                  <bean:write name="quejas" property="accId"/>
                </td>
                <td>
                  <bean:write name="quejas"
                  property="createdDateTimeString"/>
                </td>
                <td>
                  <bean:write name="quejas"
                  property="cmplsVisitDateString"/>
                </td>
                <td style=" white-space: pre-line;">
                  <bean:write name="quejas"property="clnName"/>
                                    <%-- <bean:write name="quejas"
                                                property="clnLname"/>
                                    <bean:write name="quejas"
                                    property="clnLname2"/> --%>
                                  </td>
                                  <td>
                                    <logic:notEmpty name="quejas" property="sttEquiv">
                                    <bean:write name="quejas"property="sttEquiv"/>
                                    <%-- <bean:write name="quejas"
                                                property="lotStreet"/>
                                    <bean:write name="quejas"
                                                property="lotStreetNum"/>
                                    <bean:write name="quejas"
                                                property="lotIntNum"/>,
                                    Col. <bean:write name="quejas"
                                                property="rznName"/>,
                                    CP   <bean:write name="quejas"
                                    property="lotZipCode"/> --%>
                                  </logic:notEmpty>
                                </td>
                                <td>
                                  <!-- <td colspan="3" > -->
                <%-- <bean:write name="quejas" property="ctDescription"/>
                <bean:write name="quejas" property="cmptDescription"/> --%>
                <bean:write name="quejas" property="cmpt2Description"/>
              </td>
              <td style=" white-space: pre-line;">
                <bean:write name="quejas" property="cmplsCaller"/>
              </td>
              <td style=" white-space: pre-line;">
                <bean:write name="quejas" property="cmplsAddress"/>
              </td>

              <td>
                <bean:write name="quejas" property="deptName"/>
              </td>
              <td align="center">
                <bean:write name="quejas" property="cmplsStatus"/>
              </td>
            </tr>
          </logic:equal>
          <logic:notEqual name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
          <logic:equal name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_CANCELADA%>">
          <tr class="tableResults<%=toogle?0:1%>">
            <td  >
              <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
              <bean:write name="quejas" property="cmplsId"/></html:multibox>
              <input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
            </td>
            <td >
              <a   href="quejas.do?axn=self.edit&cmplsId4e=<%=String.valueOf(quejas.getCmplsId())%>"><bean:write name="quejas" property="cmplsId"/></a>
            </td>
            <td>
              <bean:write name="quejas" property="accId"/>
            </td>
            <td>
              <bean:write name="quejas"
              property="createdDateTimeString"/>
            </td>
            <td>
              <bean:write name="quejas"
              property="cmplsVisitDateString"/>
            </td>
            <td style=" white-space: pre-line;">
              <bean:write name="quejas"
              property="clnName"/>
                                        <%-- <bean:write name="quejas"
                                                    property="clnLname"/>
                                        <bean:write name="quejas"
                                        property="clnLname2"/> --%>
                                      </td>
                                      <td>
                                        <logic:notEmpty name="quejas" property="sttEquiv">
                                        <bean:write name="quejas"
                                        property="sttEquiv"/>
                                      <%-- <bean:write name="quejas"
                                                  property="lotStreet"/>
                                      <bean:write name="quejas"
                                                  property="lotStreetNum"/>
                                      <bean:write name="quejas"
                                                  property="lotIntNum"/>,
                                      Col. <bean:write name="quejas"
                                                  property="rznName"/>,
                                      CP   <bean:write name="quejas"
                                      property="lotZipCode"/> --%>
                                    </logic:notEmpty>
                                  </td>
                                  <td>
                                    <!-- <td colspan="3" > -->
                                      <bean:write name="quejas" property="ctDescription"/>
                                        <%-- <bean:write name="quejas" property="cmptDescription"/>
                                        <bean:write name="quejas" property="cmpt2Description"/> --%>
                                      </td>
                                      <td style=" white-space: pre-line;">
                                        <bean:write name="quejas" property="cmplsCaller"/>
                                      </td>
                                      <td style=" white-space: pre-line;">
                                        <bean:write name="quejas" property="cmplsAddress"/>
                                      </td>

                                      <td>
                                        <bean:write name="quejas" property="deptName"/>
                                      </td>
                                      <td align="center">
                                        <bean:write name="quejas" property="cmplsStatus"/>
                                      </td>
                                    </tr>
                                  </logic:equal>
                                  <logic:notEqual name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_CANCELADA%>">

                                  <tr class="rowRojo" style="background-color:rgba(255,0,0,0.45);">
                                    <td >
                                      <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                      <bean:write name="quejas" property="cmplsId"/></html:multibox>
                                      <input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
                                    </td>
                                    <td>
                                      <a href="quejas.do?axn=self.edit&cmplsId4e=<%=String.valueOf(quejas.getCmplsId())%>"><bean:write name="quejas" property="cmplsId"/></a>
                                    </td>
                                    <td>
                                      <bean:write name="quejas" property="accId"/>
                                    </td>
                                    <td>
                                      <bean:write name="quejas"
                                      property="createdDateTimeString"/>
                                    </td>
                                    <td>
                                      <bean:write name="quejas"
                                      property="cmplsVisitDateString"/>
                                    </td>
                                    <td style=" white-space: pre-line;">
                                      <bean:write name="quejas"
                                      property="clnName"/>
                                    <%-- <bean:write name="quejas"
                                                property="clnLname"/>
                                    <bean:write name="quejas"
                                    property="clnLname2"/> --%>
                                  </td>
                                  <td><logic:notEmpty name="quejas" property="sttEquiv">
                                    <bean:write name="quejas"
                                    property="sttEquiv"/>
                                    <%-- <bean:write name="quejas"
                                                property="lotStreet"/>
                                    <bean:write name="quejas"
                                                property="lotStreetNum"/>
                                    <bean:write name="quejas"
                                                property="lotIntNum"/>,
                                    Col. <bean:write name="quejas"
                                                property="rznName"/>,
                                    CP   <bean:write name="quejas"
                                    property="lotZipCode"/> --%>
                                  </logic:notEmpty>
                                </td>
                                <td>
                                  <!-- <td colspan="3" > -->
                                    <bean:write name="quejas" property="ctDescription"/>
                                   <%--  <bean:write name="quejas" property="cmptDescription"/>
                                   <bean:write name="quejas" property="cmpt2Description"/> --%>
                                 </td>
                                 <td style=" white-space: pre-line;">
                                  <bean:write name="quejas" property="cmplsCaller"/>
                                </td>
                                <td style=" white-space: pre-line;">
                                  <bean:write name="quejas" property="cmplsAddress"/>
                                </td>

                                <td>
                                  <bean:write name="quejas" property="deptName"/>
                                </td>
                                <td>
                                  <bean:write name="quejas" property="cmplsStatus"/>
                                </td>
                              </tr>
                            </logic:notEqual>
                          </logic:notEqual>
                        </logic:equal>
                        <logic:notEqual value="1" property="cmplsLevel" name="quejas">
                        <logic:notEqual name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
                        <logic:notEqual name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_CANCELADA%>">
                        <logic:lessThan name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimSupV())%>'>
                        <tr class="rowVerde" style="background-color:rgba(0,128,0,0.45);">
                          <td >
                            <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                            <bean:write name="quejas" property="cmplsId"/></html:multibox>
                            <input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
                          </td>
                          <td>
                            <a href="quejas.do?axn=self.edit&cmplsId4e=<%=String.valueOf(quejas.getCmplsId())%>"><bean:write name="quejas" property="cmplsId"/></a>
                          </td>
                          <td>
                            <bean:write name="quejas" property="accId"/>
                          </td>
                          <td>
                            <bean:write name="quejas"
                            property="createdDateTimeString"/>
                          </td>
                          <td>
                            <bean:write name="quejas"
                            property="cmplsVisitDateString"/>
                          </td>
                          <td style=" white-space: pre-line;">
                            <bean:write name="quejas"
                            property="clnName"/>
                                           <%--  <bean:write name="quejas"
                                                        property="clnLname"/>
                                            <bean:write name="quejas"
                                            property="clnLname2"/> --%>
                                          </td>
                                          <td><logic:notEmpty name="quejas" property="sttEquiv">
                                            <bean:write name="quejas"
                                            property="sttEquiv"/>
                                           <%--  <bean:write name="quejas"
                                                        property="lotStreet"/>
                                            <bean:write name="quejas"
                                                        property="lotStreetNum"/>
                                            <bean:write name="quejas"
                                                        property="lotIntNum"/>,
                                            Col. <bean:write name="quejas"
                                                        property="rznName"/>,
                                            CP   <bean:write name="quejas"
                                            property="lotZipCode"/> --%>
                                          </logic:notEmpty>
                                        </td>
                                        <td>
                                          <!-- <td colspan="3" > -->
                                            <bean:write name="quejas" property="ctDescription"/>
                                            <%-- <bean:write name="quejas" property="cmptDescription"/>
                                            <bean:write name="quejas" property="cmpt2Description"/> --%>
                                          </td>
                                          <td style=" white-space: pre-line;">
                                            <bean:write name="quejas" property="cmplsCaller"/>
                                          </td>
                                          <td style=" white-space: pre-line;">
                                            <bean:write name="quejas" property="cmplsAddress"/>
                                          </td>

                                          <td>
                                            <bean:write name="quejas" property="deptName"/>
                                          </td>
                                          <td>
                                            <bean:write name="quejas" property="cmplsStatus"/>
                                          </td>
                                        </tr>
                                      </logic:lessThan>
                                      <logic:greaterEqual name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimSupV())%>'>
                                      <logic:lessEqual name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimSupA())%>'>
                                      <tr class="rowAzul" style="background-color:rgba(0,8,61,0.45);">
                                        <td >
                                          <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                          <bean:write name="quejas" property="cmplsId"/></html:multibox>
                                          <input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
                                        </td>
                                        <td   >
                                          <a href="quejas.do?axn=self.edit&cmplsId4e=<%=String.valueOf(quejas.getCmplsId())%>"><bean:write name="quejas" property="cmplsId"/></a>
                                        </td>
                                        <td>
                                          <bean:write name="quejas" property="accId"/>
                                        </td>
                                        <td>
                                          <bean:write name="quejas"
                                          property="createdDateTimeString"/>
                                        </td>
                                        <td>
                                          <bean:write name="quejas"
                                          property="cmplsVisitDateString"/>
                                        </td>
                                        <td>
                                          <bean:write name="quejas"
                                          property="clnName"/>
                                                    <%-- <bean:write name="quejas"
                                                                property="clnLname"/>
                                                    <bean:write name="quejas"
                                                    property="clnLname2"/> --%>
                                                  </td>
                                                  <td><logic:notEmpty name="quejas" property="sttEquiv">
                                                    <bean:write name="quejas"
                                                    property="sttEquiv"/>
                                                    <%-- <bean:write name="quejas"
                                                                property="lotStreet"/>
                                                    <bean:write name="quejas"
                                                                property="lotStreetNum"/>
                                                    <bean:write name="quejas"
                                                                property="lotIntNum"/>,
                                                    Col. <bean:write name="quejas"
                                                                property="rznName"/>,
                                                    CP   <bean:write name="quejas"
                                                    property="lotZipCode"/>--%>
                                                  </logic:notEmpty>
                                                </td>
                                                <td>
                                                  <!-- <td colspan="3" > -->
                                                    <bean:write name="quejas" property="ctDescription"/>
                                                    <%-- <bean:write name="quejas" property="cmptDescription"/>
                                                    <bean:write name="quejas" property="cmpt2Description"/> --%>
                                                  </td>
                                                  <td >
                                                    <bean:write name="quejas" property="cmplsCaller"/>
                                                  </td>
                                                  <td>
                                                    <bean:write name="quejas" property="cmplsAddress"/>
                                                  </td>

                                                  <td>
                                                    <bean:write name="quejas" property="deptName"/>
                                                  </td>
                                                  <td>
                                                    <bean:write name="quejas" property="cmplsStatus"/>
                                                  </td>
                                                </tr>
                                              </logic:lessEqual>
                                            </logic:greaterEqual>
                                            <logic:greaterEqual name="quejas" property="diasAntiguedad" value='<%=String.valueOf(((com.tecmty.db.bean.ComplaintsVO)request.getAttribute("limitesPrioridad")).getLimInfR())%>'>
                                            <tr class="rowRojo" style="background-color:rgba(255,0,0,0.45);">
                                              <td >
                                                <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                                <bean:write name="quejas" property="cmplsId"/></html:multibox>
                                                <input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
                                              </td>
                                              <td>
                                                <a href="quejas.do?axn=self.edit&cmplsId4e=<%=String.valueOf(quejas.getCmplsId())%>"><bean:write name="quejas" property="cmplsId"/></a>
                                              </td>
                                              <td>
                                                <bean:write name="quejas" property="accId"/>
                                              </td>
                                              <td>
                                                <bean:write name="quejas"
                                                property="createdDateTimeString"/>
                                              </td>
                                              <td>
                                                <bean:write name="quejas"
                                                property="cmplsVisitDateString"/>
                                              </td>
                                              <td style=" white-space: pre-line;">
                                                <bean:write name="quejas"
                                                property="clnName"/>
                                                    <%-- <bean:write name="quejas"
                                                                property="clnLname"/>
                                                    <bean:write name="quejas"
                                                    property="clnLname2"/> --%>
                                                  </td>
                                                  <td><logic:notEmpty name="quejas" property="sttEquiv">
                                                    <bean:write name="quejas"
                                                    property="sttEquiv"/>
                                                    <%-- <bean:write name="quejas"
                                                                property="lotStreet"/>
                                                    <bean:write name="quejas"
                                                                property="lotStreetNum"/>
                                                    <bean:write name="quejas"
                                                                property="lotIntNum"/>,
                                                    Col. <bean:write name="quejas"
                                                                property="rznName"/>,
                                                    CP   <bean:write name="quejas"
                                                    property="lotZipCode"/> --%>
                                                  </logic:notEmpty>
                                                </td>
                                                <td>
                                                  <!-- <td colspan="3" > -->
                                                    <bean:write name="quejas" property="ctDescription"/>
                                                    <%-- <bean:write name="quejas" property="cmptDescription"/>
                                                    <bean:write name="quejas" property="cmpt2Description"/> --%>
                                                  </td>
                                                  <td style=" white-space: pre-line;">
                                                    <bean:write name="quejas" property="cmplsCaller"/>
                                                  </td>
                                                  <td style=" white-space: pre-line;">
                                                    <bean:write name="quejas" property="cmplsAddress"/>
                                                  </td>

                                                  <td>
                                                    <bean:write name="quejas" property="deptName"/>
                                                  </td>
                                                  <td>
                                                    <bean:write name="quejas" property="cmplsStatus"/>
                                                  </td>
                                                </tr>
                                              </logic:greaterEqual>
                                            </logic:notEqual>
                                          </logic:notEqual>
                                          <logic:equal name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_SOLUCIONADA%>">
                                          <tr class="tableResults<%=toogle?0:1%>" >
                                            <td >
                                              <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                              <bean:write name="quejas" property="cmplsId"/></html:multibox><input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
                                            </td>
                                            <td>
                                              <a href="quejas.do?axn=self.edit&cmplsId4e=<%=String.valueOf(quejas.getCmplsId())%>"><bean:write name="quejas" property="cmplsId"/></a>
                                            </td>
                                            <td>
                                              <bean:write name="quejas" property="accId"/>
                                            </td>
                                            <td>
                                              <bean:write name="quejas"
                                              property="createdDateTimeString"/>
                                            </td>
                                            <td>
                                              <bean:write name="quejas"
                                              property="cmplsVisitDateString"/>
                                            </td>
                                            <td style=" white-space: pre-line;">
                                              <bean:write name="quejas"
                                              property="clnName"/>
                                       <%--  <bean:write name="quejas"
                                                    property="clnLname"/>
                                        <bean:write name="quejas"
                                        property="clnLname2"/> --%>
                                      </td>
                                      <td><logic:notEmpty name="quejas" property="sttEquiv">
                                        <bean:write name="quejas"
                                        property="sttEquiv"/>
                                        <%-- <bean:write name="quejas"
                                                    property="lotStreet"/>
                                        <bean:write name="quejas"
                                                    property="lotStreetNum"/>
                                        <bean:write name="quejas"
                                                    property="lotIntNum"/>,
                                        Col. <bean:write name="quejas"
                                                    property="rznName"/>,
                                        CP   <bean:write name="quejas"
                                        property="lotZipCode"/> --%>
                                      </logic:notEmpty>
                                    </td>
                                    <td><!--  colspan="3"  -->
                                      <bean:write name="quejas" property="ctDescription"/>
                                        <%-- <bean:write name="quejas" property="cmptDescription"/>
                                        <bean:write name="quejas" property="cmpt2Description"/> --%>
                                      </td>
                                      <td style=" white-space: pre-line;">
                                        <bean:write name="quejas" property="cmplsCaller"/>
                                      </td>
                                      <td style=" white-space: pre-line;">
                                        <bean:write name="quejas" property="cmplsAddress"/>
                                      </td>
                                      <td>
                                        <bean:write name="quejas" property="deptName"/>
                                      </td>

                                      <td align="center">
                                        <bean:write name="quejas" property="cmplsStatus"/>
                                      </td>
                                    </tr>
                                  </logic:equal>
                                  <logic:equal name="quejas" property="cmplsStatus" value="<%=com.tecmty.Constants.LLAMADA_CANCELADA%>">
                                  <tr class="tableResults<%=toogle?0:1%>" >
                                    <td >
                                      <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                      <bean:write name="quejas" property="cmplsId"/></html:multibox>
                                      <input type="hidden" name="band_<bean:write name="quejas" property="cmplsId"/>" id="band_<bean:write name="quejas" property="cmplsId"/>" value="<bean:write name="quejas" property="band"/>"/>
                                    </td>
                                    <td>
                                      <a href="quejas.do?axn=self.edit&cmplsId4e=<%=String.valueOf(quejas.getCmplsId())%>"><bean:write name="quejas" property="cmplsId"/></a>
                                    </td>
                                    <td>
                                      <bean:write name="quejas" property="accId"/>
                                    </td>
                                    <td>
                                      <bean:write name="quejas"
                                      property="createdDateTimeString"/>
                                    </td>
                                    <td>
                                      <bean:write name="quejas"
                                      property="cmplsVisitDateString"/>
                                    </td>
                                    <td style=" white-space: pre-line;">
                                      <bean:write name="quejas"
                                      property="clnName"/>
                                       <%--  <bean:write name="quejas"
                                                    property="clnLname"/>
                                        <bean:write name="quejas"
                                        property="clnLname2"/> --%>
                                      </td>
                                      <td><logic:notEmpty name="quejas" property="sttEquiv">
                                        <bean:write name="quejas"
                                        property="sttEquiv"/>
                                        <%-- <bean:write name="quejas"
                                                    property="lotStreet"/>
                                        <bean:write name="quejas"
                                                    property="lotStreetNum"/>
                                        <bean:write name="quejas"
                                                    property="lotIntNum"/>,
                                        Col. <bean:write name="quejas"
                                                    property="rznName"/>,
                                        CP   <bean:write name="quejas"
                                        property="lotZipCode"/> --%>
                                      </logic:notEmpty>
                                    </td>
                                    <td > <!-- colspan="3" -->
                                      <bean:write name="quejas" property="ctDescription"/>
                                       <%--  <bean:write name="quejas" property="cmptDescription"/>
                                       <bean:write name="quejas" property="cmpt2Description"/> --%>
                                     </td>
                                     <td style=" white-space: pre-line;">
                                      <bean:write name="quejas" property="cmplsCaller"/>
                                    </td>
                                    <td style=" white-space: pre-line;">
                                      <bean:write name="quejas" property="cmplsAddress"/>
                                    </td>
                                    <td>
                                      <bean:write name="quejas" property="deptName"/>
                                    </td>

                                    <td align="center">
                                      <bean:write name="quejas" property="cmplsStatus"/>
                                    </td>
                                  </tr>
                                </logic:equal>
                              </logic:notEqual>
                            </logic:iterate>
                          </logic:present>                    
                        </tbody>
                      </table>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </html:form>