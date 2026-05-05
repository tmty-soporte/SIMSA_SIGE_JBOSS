<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/lecturesValidate.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="cuenta"/>
            
            
                    <!--aqui empiezan los filtros-->
                    
			<!DOCTYPE html>
			
			
			<logic:present name="alertaInsercion" scope="request">
			
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			
			</logic:present>
			
			<div class="col-md-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="lectures.validacionLectura"/></strong></h2>
	        </div> 
	        <div class="col-md-12 col-centered">
		        	<div class="box box-default">
		        	<!--aqui empiezan los filtros-->
							<div class="box-header with-border" >
								<h3 class="box-title"></h3>
								<div class="box-tools pull-right">
									<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
								</div>
							</div>
							
							<div class="box-body">
								<div class="form-group col-md-4">
									<span><bean:message key="lectures.subsistema"/></span>
									<html:select style="width:100%" styleClass="input" property="subsistema" onchange="fDoGet('getSelect.do?axn=getLibros&trg=subruta&subsistema='+this.value+'&sector='+this.form.sector.value); band=true;">
				                  <html:options collection="subsistemaLV" property="subId"
				                  labelProperty="subName"/></html:select>
								</div>
								<div class="form-group col-md-4">
									<span><bean:message key="lectures.sector"/></span>
					                <html:select style="width:100%" styleClass="input" property="sector" onchange="fDoGet('getSelect.do?axn=getLibros&trg=subruta&subsistema='+this.form.subsistema.value+'&sector='+this.value); band=true;">                  
					                <html:options collection="sectoresLV" property="secId" labelProperty="secName"/></html:select>
								</div>
								<div class="form-group col-md-12" align="right">
									<button data-toggle="tooltip" title="Buscar" class="boton" onclick="if(fBtnValida(this.form))fBtnSubmit(this.form,'validateLectures'); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
									<span class="glyphicon glyphicon-cog"></span></button>
								</div>
							</div>
						</div>
					</div>
					
			<div class="col-md-12 col-centered ">
				<div class="box box-default">
					<div class="box-header with-border" >
						<div class="box-body tablenoinfo">
							<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
						if(keyPage != null){
							Pager pager = (Pager)session.getAttribute(keyPage);
							if(pager != null && pager.getNumPages() > 0){
								request.setAttribute("tabla",pager.getPage());
							}
						}%>
              <div class="table-responsive">                                  
                <logic:present name="errorParameters" scope="request">                  
                     <div align="center" class="error"> <bean:write name="errorParameters"/></div>
                </logic:present>
                <div class="form-group col-md-4">
                	<img src="img/descriptionColors.png" border="0" alt="">
                </div>
                <div class="form-group col-md-8" align="right">
                    <logic:present name="tabla" scope="request">
                            <button data-toggle="tooltip" title="Detalles"  name=btnDetail class="boton" onclick="fBtnDetail(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="fa fa-info-circle"></span> </button>
                       <logic:notPresent name="errorParameters" scope="request">
                            <button   data-toggle="tooltip" title="Validar"  name=btnValidate class="boton" onclick="btnValidate.disabled=true; if(validaInputLectLectures(this.form)){fBtnSubmit(this.form,'updateLectures');btnValidate.disabled='true';}else{btnValidate.disabled=false;  ocultaMsg();};return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-ok"></span></button>
                        </logic:notPresent>
                    </logic:present>
                    <logic:notPresent name="tabla" scope="request">
                        <button   data-toggle="tooltip" title="Detalles"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="fa fa-info-circle"></span></button>
                        <button   data-toggle="tooltip" title="Validar"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-ok"></span></button>
                    </logic:notPresent>
                 </div>
             <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable7">
             	<thead>
                  <tr class="headerGrid">
                      <th>
                        <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/>
                      </th>
                      <th>
                        <bean:message key="lectures.cuenta"/>
                      </th>
                      <th>
                        <bean:message key="lectures.totalEnergia"/>
                      </th>
                      <%--<th>
                        <bean:message key="lectures.poderCalorifico"/>
                      </th>--%>
                      <!--<th>
                        <bean:message key="lectures.volumenCorregido"/>
                      </th>-->
                      <%--<th>
                        <bean:message key="lectures.factorCorreccion"/>
                      </th>--%>
                      <logic:notPresent name="tabla" scope="request">
                      	<th><bean:message key="lectures.consumo"/></th>
                      </logic:notPresent>
                     <logic:present name="tabla" scope="request">
	                    <logic:present name="comercialCal" scope="session">
	                      <logic:iterate id="comercialCal" name="comercialCal" scope="session">
	                        <th style=" white-space: unset;"> <span><%-- <bean:message key="lectures.consumo"/> --%>Vol. sin corregir
	                        <bean:write name="comercialCal"/>
	                        </span></th>
	                      </logic:iterate>
	                    </logic:present>
                    </logic:present>
                    <logic:notPresent name="tabla" scope="request">
                      	<th><bean:message key="lectures.lectura"/></th>
                      </logic:notPresent>
                     <logic:present name="tabla" scope="request">
	                    <logic:present name="comercialCal" scope="session">
	                      <logic:iterate id="comercialCal" name="comercialCal" scope="session">
	                        <th style=" white-space: unset;"> <span> <bean:message key="lectures.lectura"/>
	                        <bean:write name="comercialCal"/>
	                        </span></th>
	                      </logic:iterate>
	                    </logic:present>
                    </logic:present>
                       <th>
                        <bean:message key="lectures.promedio"/>
                      </th>
                      <logic:notPresent name="tabla" scope="request">
                      	<th style=" white-space: unset;"><bean:message key="lectures.anomalia"/> </th>
                      </logic:notPresent>
                     <logic:present name="tabla" scope="request">
	                    <logic:present name="comercialCal" scope="session">
	                      <logic:iterate id="comercialCal" name="comercialCal" scope="session">
	                        <th style=" white-space: unset;"> <span><bean:message key="lectures.anomalia"/> 
	                        <bean:write name="comercialCal"/>
	                        </span></th>
	                      </logic:iterate>
	                    </logic:present>
                    </logic:present>
                        <th>
                        <bean:message key="lectures.status"/>
                      </th>
                        <th>
                        <bean:message key="lectures.validacion"/>
                      </th>
                      </tr>

                    <%-- <tr>
                    <logic:present name="tabla" scope="request">
                    <logic:present name="comercialCal" scope="session">
                      <logic:iterate id="comercialCal" name="comercialCal" scope="session">
                      <th>
                        <bean:write name="comercialCal"/>
                      </th>
                      </logic:iterate>
                       <logic:iterate id="comercialCal" name="comercialCal" scope="session">
                      <th>
                        <bean:write name="comercialCal"/>
                      </th>
                      </logic:iterate>
                       <logic:iterate id="comercialCal" name="comercialCal" scope="session">
                      <th>
                        <bean:write name="comercialCal"/>
                      </th>
                      </logic:iterate>
                    </logic:present>
                    </logic:present> 
                    </tr> --%>
                    
                    <%-- <tr>
                    
                    </tr> --%>
                    </thead>
                    <%	boolean toogle = false; %>
                    <tbody>
                    <logic:present name="tabla" scope="request">
                      <logic:iterate name="tabla" id="lectures"
                                     type="com.tecmty.db.bean.LecturesVO">
                        <%	toogle = !toogle;
%>

                <tr align="center" class="tableResults<%=toogle?0:1%>"  name="trlectures_<bean:write name="lectures" property="accId"/>" id="trlectures_<bean:write name="lectures" property="accId"/>">
                          <!--
                          <td>
                            <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="lectures" property="pk"/></html:multibox>
                          </td>
                          -->
                         <td align="center">
                            <logic:notEqual value="<%=com.tecmty.Constants.MODIFICADA%>" name="lectures" property="lectStatus">
                                <logic:notEqual value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                                    <logic:notEqual value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                                        <html:multibox property="cbId" title="Generar Orden de Inspección">
                                            <bean:write name="lectures" property="pk"/>
                                        </html:multibox>
                                    </logic:notEqual>
                                    <logic:equal value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                                        <html:checkbox property="cbId" disabled="true"/>
                                    </logic:equal>
                                </logic:notEqual>
                                <logic:equal value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                                    <html:checkbox property="cbId" disabled="true"/>
                                </logic:equal>
                            </logic:notEqual>
                            <logic:equal value="<%=com.tecmty.Constants.MODIFICADA%>" name="lectures" property="lectStatus">
                                <html:multibox property="cbId" title="Generar Orden de Inspección" disabled="true">
                                    <bean:write name="lectures" property="pk"/>
                                </html:multibox>
                            </logic:equal>
                        </td> 
                          
                       <%--   <!-- Inspeccion 1 se quitaria el anterior
                        <td align="center">
                            <logic:notEqual value="<%=com.tecmty.Constants.MODIFICADA%>" name="lectures" property="lectStatus">
                                <logic:notEqual value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                                    <logic:notEqual value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                                        <html:multibox property="cbId" title="Generar Orden de Inspección" onclick="checkOne(this.checked, this.form.cbId, this.form.anm2, 'cbId')">
                                            <bean:write name="lectures" property="pk" />
                                        </html:multibox>
                                    </logic:notEqual> 
                                    <logic:equal value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                                        <logic:equal value="<%=com.tecmty.Constants.TIPO_INSP_AC%>" name="lectures" property="inspectionAnmId">
                                            <input type="checkbox" name="cbId" disabled="true" checked>
                                        </logic:equal>
                                        <logic:notEqual value="<%=com.tecmty.Constants.TIPO_INSP_AC%>" name="lectures" property="inspectionAnmId">
                                            <input type="checkbox" name="cbId" disabled="true" >
                                        </logic:notEqual>
                                    </logic:equal>
                                </logic:notEqual>
                                <logic:equal value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                                    <logic:equal value="<%=com.tecmty.Constants.TIPO_INSP_AC%>" name="lectures" property="inspectionAnmId">
                                        <input type="checkbox" name="cbId" disabled="true" checked>
                                    </logic:equal>
                                    <logic:notEqual value="<%=com.tecmty.Constants.TIPO_INSP_AC%>" name="lectures" property="inspectionAnmId">
                                        <input type="checkbox" name="cbId" disabled="true">
                                    </logic:notEqual>
                                </logic:equal>
                            </logic:notEqual>
                            <logic:equal value="<%=com.tecmty.Constants.MODIFICADA%>" name="lectures" property="lectStatus">
                                <html:multibox property="cbId" title="Generar Orden de Inspección" disabled="true" onclick="checkOne(this.checked, this.form.cbId, this.form.anm2, 'cbId')">
                                    <bean:write name="lectures" property="pk"/>
                                </html:multibox>
                            </logic:equal>
                        </td>
                        -->
                        <!--Inspeccion 2-->
                        <!--
                        <td align="center">
                            <logic:notEqual value="<%=com.tecmty.Constants.MODIFICADA%>" name="lectures" property="lectStatus">
                                <logic:notEqual value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                                    <logic:notEqual value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                                        <html:multibox property="anm2" title="Inspección prevención de Facturación" onclick="checkOne(this.checked, this.form.cbId, this.form.anm2, 'anm2')">
                                            <bean:write name="lectures" property="pk"/>
                                        </html:multibox>
                                    </logic:notEqual>
                                    <logic:equal value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                                        <logic:equal value="<%=com.tecmty.Constants.TIPO_INSP_AC_2%>" name="lectures" property="inspectionAnmId">
                                            <input type="checkbox" name="anm2" disabled="true" checked>
                                        </logic:equal>
                                        <logic:notEqual value="<%=com.tecmty.Constants.TIPO_INSP_AC_2%>" name="lectures" property="inspectionAnmId">
                                            <input type="checkbox" name="anm2" disabled="true">
                                        </logic:notEqual>
                                    </logic:equal>
                                </logic:notEqual>
                                <logic:equal value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                                    <logic:equal value="<%=com.tecmty.Constants.TIPO_INSP_AC_2%>" name="lectures" property="inspectionAnmId">
                                        <input type="checkbox" name="anm2" disabled="true" checked>
                                    </logic:equal>
                                    <logic:notEqual value="<%=com.tecmty.Constants.TIPO_INSP_AC_2%>" name="lectures" property="inspectionAnmId">
                                        <input type="checkbox" name="anm2" disabled="true">
                                    </logic:notEqual>
                                </logic:equal>
                            </logic:notEqual>
                            <logic:equal value="<%=com.tecmty.Constants.MODIFICADA%>" name="lectures" property="lectStatus">
                                <html:multibox property="anm2" title="Inspección prevención de Facturación" disabled="true" onclick="checkOne(this.checked, this.form.cbId, this.form.anm2, 'anm2');">
                                    <bean:write name="lectures" property="pk"/>
                                </html:multibox>
                            </logic:equal>
                        </td>
                    -->
                          <!-- -->
                           --%>
                          <!-- Cuenta -->
                          <td align="center">
                            <a href="aclaraciones.do?axn=lecturasViewFromLValidate&accId=<%=lectures.getAccId()%>" target="popup" onClick="window.open(this.href, this.target, 'width=1025,height=400,scrollbars=yes');return false;">
                            <bean:write name="lectures"
                                        property="accId"/>
                                        </a>
                          </td>

                          <!-- Total Energía -->
                          <td align="center" >
            
                            <input style="width:98%;text-align:center;border:0px" name="totalEnergy_<bean:write name="lectures" property="accId"/>" readonly class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="totalEnergy"/></fmt:formatNumber>"/>
                                        
                          </td>
                          <!-- Promedio Poder Calorífico  -->
                          <%--<td align="center">
                            <bean:write name="lectures"
                                        property="calorificPower"/>
                                        
                          </td>--%>
                          <!-- Volúmen Corregido -->
                          <!--<td align="center">
                            <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="correctVolume"/></fmt:formatNumber>
                          </td>-->
                           <!-- Factor Corrección Total  -->
                          <%--<logic:equal value="0" name="lectures" property="rteCorrectionFactor">
                              <td align="center">
                                <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="correctionFactor"/></fmt:formatNumber>
                              </td>
                          </logic:equal>
                          <logic:equal value="1" name="lectures" property="rteCorrectionFactor">
                              <td align="center">
                                <input style="width:98%;text-align:center;border:0px" name="CF_<bean:write name="lectures" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<bean:write name="lectures"
                                property="correctionFactor"/>"/>  
                              </td>
                          </logic:equal>--%>
                          <!-- Volumen Sin Corregir 201108  -->
                            
                          
                          <logic:equal value="consumoNegCong" name="lectures" property="tipoConsumo">
                              <td align="center" class="lvalidateNegCong" name="tdlectures_<bean:write name="lectures" property="accId"/>" id="tdlectures_<bean:write name="lectures" property="accId"/>" style="width:58px">
                               <input style="width:75%;text-align:center;border:0px" id="inlectures_<bean:write name="lectures" property="accId"/>" name="inlectures_<bean:write name="lectures" property="accId"/>" readonly class="lvalidateNegCong" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="lectConsumption"/></fmt:formatNumber>"/>
                               </td>
                          </logic:equal>
                          <logic:equal value="consumoNegativo" name="lectures" property="tipoConsumo">
                              <td align="center" class="lvalidateNegativo" name="tdlectures_<bean:write name="lectures" property="accId"/>" id="tdlectures_<bean:write name="lectures" property="accId"/>" style="width:58px">
                                <input style="width:75%;text-align:center;border:0px" id="inlectures_<bean:write name="lectures" property="accId"/>" name="inlectures_<bean:write name="lectures" property="accId"/>" readonly class="lvalidateNegativo" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="lectConsumption"/></fmt:formatNumber>"/>
                               </td>
                          </logic:equal>
                          <logic:equal value="consumoAlto" name="lectures" property="tipoConsumo">
                              <td align="center" class="lvalidaterojo" name="tdlectures_<bean:write name="lectures" property="accId"/>" id="tdlectures_<bean:write name="lectures" property="accId"/>" style="width:58px">
                               <input style="width:75%;text-align:center;border:0px" id="inlectures_<bean:write name="lectures" property="accId"/>" name="inlectures_<bean:write name="lectures" property="accId"/>" readonly class="lvalidaterojo" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="lectConsumption"/></fmt:formatNumber>"/>
                              </td>
                          </logic:equal>
                          <logic:equal value="consumoTSSS" name="lectures" property="tipoConsumo">
                              <td align="center" class="lvalidateNegativo" name="tdlectures_<bean:write name="lectures" property="accId"/>" id="tdlectures_<bean:write name="lectures" property="accId"/>" style="width:58px">
                                <input style="width:75%;text-align:center;border:0px" id="inlectures_<bean:write name="lectures" property="accId"/>" name="inlectures_<bean:write name="lectures" property="accId"/>" readonly class="lvalidateNegativo" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="lectConsumption"/></fmt:formatNumber>"/>
                              </td>
                          </logic:equal>
                          <logic:equal value="consumoBajo" name="lectures" property="tipoConsumo">
                              <td align="center" class="lvalidateverde" name="tdlectures_<bean:write name="lectures" property="accId"/>" id="tdlectures_<bean:write name="lectures" property="accId"/>" style="width:58px">
                                 <input style="width:75%;text-align:center;border:0px" id="inlectures_<bean:write name="lectures" property="accId"/>" name="inlectures_<bean:write name="lectures" property="accId"/>" readonly class="lvalidateverde" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="lectConsumption"/></fmt:formatNumber>"/>
                                </td>
                          </logic:equal>
                          <logic:equal value="normal" name="lectures" property="tipoConsumo">
                              <td align="center" name="tdlectures_<bean:write name="lectures" property="accId"/>" id="tdlectures_<bean:write name="lectures" property="accId"/>" style="width:58px">
                                <input style="width:75%;text-align:center;border:0px" id="inlectures_<bean:write name="lectures" property="accId"/>" name="inlectures_<bean:write name="lectures" property="accId"/>" readonly class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="lectConsumption"/></fmt:formatNumber>"/>
                               </td>
                          </logic:equal>
                         <!-- Volumen Sin Corregir 201107  -->
                          <td align="center">
                           <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" > <bean:write  name="lectures" property="lectConsumption2"/></fmt:formatNumber>
                                        
                          </td>
                           
                          <!-- Lectura 201108  -->
                          <logic:notEqual value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                            <%--<logic:notEqual value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">--%>
                            <td>
                                <input style="width:98%;text-align:center;border:0px" name="lect_<bean:write name="lectures" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures"
                                        property="lectLecture"/></fmt:formatNumber>"/>  
                            </td>
                            <%--</logic:notEqual>--%>
                          </logic:notEqual>
                          <logic:equal value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                          <td align="center">
                            <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures"
                                        property="lectLecture"/>  </fmt:formatNumber>
                          </td>
                          </logic:equal>
                          <%--
                          <logic:equal value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                          <td align="center">
                            <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures"
                                        property="lectLecture"/>  </fmt:formatNumber>
                          </td>
                          </logic:equal>
                          --%>
                          <!-- Lectura 201107  -->
                          <logic:present name="bandModificarLectAnt" scope="session">
                          <logic:equal value="TRUE" name="bandModificarLectAnt">
                              <logic:notEqual value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                                 <%--<logic:notEqual value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">--%>
                                  <td>
                                   <input style="width:98%;text-align:center;border:0px" name="last_<bean:write name="lectures" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures"
                                            property="lectLecture2"/></fmt:formatNumber>"/>  
                                 </td>
                                 <%--</logic:notEqual>--%>
                              </logic:notEqual>
                          <logic:equal value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                          <td align="center">
                            <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures"
                                        property="lectLecture2"/>  </fmt:formatNumber>
                          </td>
                          </logic:equal>
                          <%--
                          <logic:equal value="<%=com.tecmty.Constants.ACEPTADA_CON_INSPECCION%>" name="lectures" property="lectStatus">
                          <td align="center">
                            <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures"
                                        property="lectLecture2"/>  </fmt:formatNumber>
                          </td>
                          </logic:equal>
                          --%>
                          </logic:equal>
                          <logic:notEqual value="TRUE" name="bandModificarLectAnt">
                               <td align="center">
                                <fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write  name="lectures" property="lectLecture2"/></fmt:formatNumber>  
                              </td>
                          </logic:notEqual>
                          </logic:present>
                         <%-- <logic:greaterThan value="20" name="lectures" property="secId">
                           <td align="center">
                           <input style="width:98%;text-align:center;border:0px" name="prom_<bean:write name="lectures" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<bean:write name="lectures"
                                        property="promedioActual"/>"/>  
                          </td>
                          </logic:greaterThan>
                          <logic:lessThan value="21" name="lectures" property="secId">
                           <td align="center">
                           <bean:write name="lectures"
                                        property="promedioActual"/> 
                          </td>
                          </logic:lessThan>--%>
						  <td align="center">
                           <input style="width:98%;text-align:center;border:0px" name="prom_<bean:write name="lectures" property="accId"/>" class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber    pattern="#########0.####" ><bean:write name="lectures"
                                         property="promedioActual"/></fmt:formatNumber>"/>  
                          </td>

                         
                          
                          <td align="center">
                            <bean:write name="lectures"
                                        property="anmDescription2"/>
                          </td>                         
                          <td align="center">
                            <input style="width:98%;text-align:center;border:0px" name="status_<bean:write name="lectures" property="accId"/>" readonly class="tableResults<%=toogle?0:1%>" value="<bean:write name="lectures"
                                        property="lectStatus"/>"/>  
                          </td>
                          <td align="center" >
                          <logic:present name="tabla" scope="request">
                       <logic:notPresent name="errorParameters" scope="request">
                       <logic:notEqual value="<%=com.tecmty.Constants.EN_INSPECCION%>" name="lectures" property="lectStatus">
                            <a style="cursor:  pointer;" id="aValidate_<bean:write name="lectures" property="accId"/>" name=btnValidat class="boton"
                                    onclick="createfDoGet('lecturesValidate.do','getInput','<bean:write name="lectures" property="accId"/>',this.form); return false;">
                            Validar
                          </a>
                          </logic:notEqual>
                          </logic:notPresent>
                          </logic:present>
                          <logic:notPresent name="tabla" scope="request">
                        
                          </logic:notPresent>
                          
                          </td>
                        </tr>
                      </logic:iterate>
                    </logic:present>
                    
                    <logic:present name="sinLecturas" scope="request">
                    <tr>
                        <td colspan="14" class="error">
                        <bean:write name="sinLecturas"/>
                        </td>
                     </tr>   
                    </logic:present>
                    </tbody>
                  </table>
                  </div>
				</div>
			</div>
		</div>
		<!-- <script>
		window.onload = function() {
			TablaGrid();
			};
	</script> -->
	</div>

        <!--aqui terminan los resultados-->

        
            <logic:present name="updateNegativo">
                <script type="text/javascript">
                    ALERTAGENERAL('La modificacion a la cuenta ' + '<bean:write name="updateNegativo"/>' + ' genera consumo negativo. Favor de corregirla.');
                </script>
            </logic:present>
            <logic:present name="consumosNegativos">
                <script type="text/javascript">
                    ALERTAGENERAL('Existen algunas cuentas con consumos negativos:<br> - Favor de corregir las cuentas mostradas en color AZUL para poder validar las lecturas.<br> - Las cuentas mostradas en AMARILLO son cuentas en toma suspendida.');
                </script>
            </logic:present>
            <logic:present name="fueraPeriodo">
                <script type="text/javascript">
                    ALERTAGENERAL('<bean:write name="fueraPeriodo"/>');
                </script>
            </logic:present>
            <logic:present name="imposibleCerrar">
                <script type="text/javascript">
                    ALERTAGENERAL('<bean:write name="imposibleCerrar"/>');
                </script>
            </logic:present>
            <logic:present name="finalizado" scope="request">
                <script type="text/javascript">
                    ALERTAGENERAL('<bean:write name="finalizado"/>');
                </script>
            </logic:present>
          </html:form>
