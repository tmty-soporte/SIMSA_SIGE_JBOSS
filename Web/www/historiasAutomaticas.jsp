<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/historiasAutomaticas.do">
  <html:hidden property="axn" />
  <html:hidden property="j2p" />
  <html:hidden property="pgs" />
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="historiasAutomaticas.title" /></strong></h2>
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
        <div class="box-body" onkeypress="return submitUser(event, document.forms[0]);">
          <div class="form-group col-sm-6"> 
            <div class="form-group col-sm-12">  
              <span><bean:message key="historiasAutomaticas.cuenta" /></span>
              <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                        <div class="input-group" style="width:100%; ">   
                          <html:text property="cuenta" maxlength="10" style="width:90%; "/>    
                          <button style="width:10%; " class="postfix" onclick="fBtnEncuentraCuentaI(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Encontrar">
                    <span class="glyphicon glyphicon-search"></span>
                  </button> 
                        </div>
                      </div>
                    </div>
                    <div class="form-group col-sm-12">  
              <label><bean:message key="historiasAutomaticas.colonia" /></label>
              <html:select property="colonia" style="width:100%; ">
                <html:options collection="coloniasCombo" property="key" labelProperty="value" />
              </html:select>
            </div>
            <div class="form-group col-sm-12">  
                <span>
                  <bean:message key="historiasAutomaticas.mesesAdeudo" />
                </span>
                <div class="input-daterange input-group">
                  <span class="input-group-addon" style="font-size:11px;">De</span>
                  <html:text property="mesesAdeudo"   styleClass="input"  style="width:100%;text-align: left;"/>
                  <span class="input-group-addon" style="font-size:11px;">Hasta:</span>
                  <html:text property="mesesAdeudoFinal"  styleClass="input"  style="width:100%;text-align: left;" />
                </div>
            </div>
            <div class="form-group col-sm-12">  
                <span>
                  <bean:message key="historiasAutomaticas.consumo" />
                </span>
                <div class="input-daterange input-group">
                  <span class="input-group-addon" style="font-size:11px;">De</span>
                  <html:text property="consumo"   styleClass="input"  style="width:100%;text-align: left;"/>
                  <span class="input-group-addon" style="font-size:11px;">Hasta:</span>
                  <html:text property="consumoFinal"  styleClass="input"  style="width:100%;text-align: left;" />
                </div>
            </div>
            <div class="form-group col-sm-12">  
              <span>
                  <bean:message key="historiasAutomaticas.importe" />
                </span>
                <div class="input-daterange input-group">
                  <span class="input-group-addon" style="font-size:11px;">De</span>
                  <html:text property="importe" maxlength="10"  styleClass="input"  style="width:100%;text-align: left;"/>
                  <span class="input-group-addon" style="font-size:11px;">Hasta:</span>
                  <html:text property="importeFinal" maxlength="10"  styleClass="input"  style="width:100%;text-align: left;" />
                </div>
            </div>
            <div class="form-group col-sm-12">  
              <span><bean:message key="historiasAutomaticas.diametroMedidor" /></span>
              <html:select property="diametroToma" style="width:100%">
                <html:options collection="diametroMedidor" property="dmtId"
                  labelProperty="dmtDescription" />
              </html:select>
            </div>
            <div class="form-group col-sm-12">
              <span><strong><bean:message key="historiasAutomaticas.medidor"/>:</strong></span>
              <html:text styleClass="input" property="medidor" style="width:100%" maxlength="15"/>
              <span><strong><bean:message key="historiasAutomaticas.marcaMedidor"/>:</strong></span>
              <html:select styleClass="input" property="marcaMedidor" style="width:100%">
                <html:options collection="marcaMedidor" property="mbrId" labelProperty="mbrDescription"/>
              </html:select>
              <span><strong><bean:message key="historiasAutomaticas.tipoMedidor"/>:</strong></span>
              <html:select styleClass="input" property="tipoMedidor" style="width: 100%">
                  <html:options collection="tipoMedidor" property="mtypId" labelProperty="mtypDescription"/>
              </html:select>
            </div>
        </div>
        <div class="form-group col-sm-6"> 
            
            <div class="form-group col-sm-12" align="center" style="margin-top:26px">  
              <span>
                <bean:message key="historiasAutomaticas.localizacion" />
              </span>
            </div>
                <div class="form-group col-sm-6">  
                  <span><bean:message key="historiasAutomaticas.subsistema" /></span>
                  <html:select styleClass="input" property="subsistema" style="width:100%">
                    <html:options collection="subsistemaHA" property="subId" labelProperty="subName" />
                  </html:select>
                </div>
                <div class="form-group col-sm-6">  
                  <span ><bean:message key="historiasAutomaticas.sector" /></span>
                  <html:select property="sector" style="width:100%">
                    <html:options collection="sectoresHA" property="secId" labelProperty="secName" />
                  </html:select>
                </div>
                <div class="form-group col-sm-4">  
                  <span><bean:message key="historiasAutomaticas.manzana" /></span>
                  <html:text property="manzana" maxlength="4"  style="width:100%"/>
                </div>
                <div class="form-group col-sm-4">  
                  <span> <bean:message  key="historiasAutomaticas.lote" /></span>
                  <html:text property="lote" maxlength="3" style="width:100%"/>
                </div>
                <div class="form-group col-sm-4" >  
                    <span><bean:message key="historiasAutomaticas.fraccion" /></span>
                    <html:text property="fraccion" maxlength="2" style="width:100%"/>
                </div>
            
            <div class="form-group col-sm-12">  
              <span><bean:message key="historiasAutomaticas.tarifa" /></span>
              <html:select property="tarifa" style="width:100%">
                <html:options collection="tarifasHA" property="rteId"
                  labelProperty="rteDescription" />
              </html:select>
            </div>
            <div class="form-group col-sm-12">  
              <span><bean:message key="historiasAutomaticas.giro" /></span>
              <html:select property="giro" style="width:100%">
                <html:options collection="girosHA" property="indId"
                  labelProperty="indDescription" />
              </html:select>
            </div>
            <div class="form-group col-sm-6">  
              <span><bean:message key="historiasAutomaticas.tipoUsuario" /></span>
              <html:select property="tipoUsuario" style="width:100%">
                <html:options collection="tipoUsuario" property="key"
                  labelProperty="value" />
              </html:select>
            </div>
            <div class="form-group col-sm-6">  
              <span><bean:message key="historiasAutomaticas.claseUsuario" /></span>
              <html:select property="claseUsuario" style="width:100%">
                <html:options collection="claseUsuario" property="key"
                  labelProperty="value" />
              </html:select>
            </div>
                    <div class="form-group col-sm-12">  
                    <span><bean:message key="historiasAutomaticas.anomalia" /></span>
              <html:select property="anomalia" style="width:100%">
                <html:options collection="anomalias.HA" property="anmId"
                  labelProperty="anmDescription" />
              </html:select>
            </div>
          </div>
            <div class="form-group col-sm-12" align="right">  
              <button name="botBuscar" class="tool-button right" onclick="return fBtnValBuscar(this.form)" data-toggle="tooltip" title="Encontrar">
                <span class="fa fa-cog"></span>
              </button>
            </div>
                  </div>
             </div>
         </div>
       <div class="col-sm-12 col-centered ">
        <div class="box box-default">
          <div class="box-header with-border" >
            <div class="box-body">
              <%  String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
              if(keyPage != null){
                Pager pager = (Pager)session.getAttribute(keyPage);
                if(pager != null && pager.getNumPages() > 0){
                  request.setAttribute("tabla",pager.getPage());
                }
              }
                          %>
                          <div class="form-group col-sm-12">
                            <button class="tool-button" data-toggle="tooltip" title="Imprimir"  onclick="return fImprimeReporte(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                  <span class="fa fa-print"></span>
                </button>
              </div>
                          
                          
            <!--aqui empieza el grid de resultados-->
            <!--  <div class="container" style="margin: 25px auto;">-->
            <!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                
        <thead>
          <tr>
            <th><input type="checkbox" name="cbAll"
              onclick="fCheckAll(this.form.elements,this.checked)" /></th>
            <th><bean:message key="historiasAutomaticas.cuenta" /></th>
            <th><bean:message key="historiasAutomaticas.titular" /></th>
            <th><bean:message key="historiasAutomaticas.colonia" /></th>
            <th><bean:message key="historiasAutomaticas.medidor" /></th>
            <th><bean:message key="historiasAutomaticas.mesesAdeudo" /></th>
            <th><bean:message key="historiasAutomaticas.localizacion" /></th>
            <th><bean:message key="historiasAutomaticas.consumo" /></th>
            <th><bean:message key="historiasAutomaticas.lectura" /></th>
            <th><bean:message key="historiasAutomaticas.tarifa" /></th>
            <th><bean:message key="historiasAutomaticas.importe" /></th>
          </tr>
        </thead>
        <%
          boolean toogle = false;
        %>
        <logic:present name="tabla" scope="request">
          <logic:iterate name="tabla" id="historiasAutomaticas"
            type="com.tecmty.db.bean.HistoriasAutomaticasVO">
            <%
              toogle = !toogle;
            %>
            <tr align="center" class="tableResults<%=toogle ? 0 : 1%>">
              <td><html:multibox property="cbId"
                  onclick="fBtnCheck(this.form);">
                  <bean:write name="historiasAutomaticas" property="accId" />
                </html:multibox></td>
              <td><bean:write name="historiasAutomaticas" property="accId" />
              </td>
              <td style=" white-space: unset;"><bean:write name="historiasAutomaticas"
                  property="titular" /></td>
              <td><bean:write name="historiasAutomaticas"
                  property="rznName" /></td>
              <td nowrap><bean:write name="historiasAutomaticas"
                  property="metId" /></td>
              <td><bean:write name="historiasAutomaticas"
                  property="dueMonths" /></td>
              <td nowrap><bean:write name="historiasAutomaticas"
                  property="localization" /></td>
              <td><bean:write name="historiasAutomaticas"
                  property="totalEnergy" /></td>
              <td><a
                href="aclaraciones.do?axn=lecturasViewFromLValidate&accId=<%=historiasAutomaticas.getAccId()%>"
                target="popup"
                onClick="window.open(this.href, this.target, 'width=1025,height=400,scrollbars=yes');return false;">
                  <bean:write name="historiasAutomaticas" property="lectLecture" />
              </a></td>
              <td><bean:write name="historiasAutomaticas"
                  property="rteDescription" /></td>
              <td><bean:write name="historiasAutomaticas"
                  property="importe" /></td>
            </tr>
          </logic:iterate>
        </logic:present>
        
      </table>
          <!--  </div>-->
          <!--aqui termina el grid de resultados-->
                    </div>
                  </div>
                  </div>
        </div>          
<div align="center" class="error"><html:errors property="errorBD" /></div>
  <logic:present name="finalizado">
    <script type="text/javascript">
      ALERTAGENERAL('<bean:write name="finalizado"/>');
    </script>
  </logic:present>
</html:form>
