<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/catprecioconcepto.do" >
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="primera"/>
<logic:present name="eliminacionSatisfactoria" scope="request"></logic:present>
<!--aqui empiezan los filtros-->
  <!DOCTYPE html>
  <div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="CatConceptoPrecio.titulo"/></strong></h2>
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
              <div class="form-group col-sm-12" align="center">
                <button class="botonGde" onclick="fBtnAltaPrecioConcepto(this.form);return false;"><span><bean:message key="CatConceptoPrecio.altaPrecioConcepto"/></span></button>
                <button class="botonGde" onclick="fBtnEditarDuplica(this.form);return false;"><span><bean:message key="CatConceptoPrecio.incrementarTarifa"/></span></button>
              </div>
              <div class="form-group col-sm-12" align="center">
          <span><bean:message key="CatConceptoPrecio.modificarPrecio"/></span>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="CatConceptoPrecio.periodo"/></span>
          <html:select property="cccPeriod" styleClass="input" style="width:100%">
          <html:options collection="catprecioconcepto.cccPeriods4e" property="key" labelProperty="value"/></html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="CatConceptoPrecio.tarifa"/></span>
          <html:select  property="rteId" styleClass="input" style="width:100%">
          <html:options collection="catprecioconcepto.tarifa" property="rteId"  labelProperty="rteDescription"/></html:select>
        </div>
        <div class="form-group col-sm-4">
          <span><bean:message key="CatConceptoPrecio.concepto"/></span>
          <html:select  property="conId" styleClass="input" style="width:100%">
                    <html:options collection="catprecioconcepto.concepto" property="conId" labelProperty="conDescription"/></html:select>
        </div>
        <div class="form-group col-sm-12" align="right">
          <button  data-toggle="tooltip" title="Buscar" class="boton" onclick="if(fValidaBuscar(this.form))fBtnBuscar(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
          <span class="glyphicon glyphicon-cog"></span>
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
        }%>
    <div class="table-responsive">    
        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
          <thead>
            <tr class="headerGrid">
                   <td><bean:message key="CatConceptoPrecio.concepto"/> </td>
                   <td><bean:message key="CatConceptoPrecio.rango"/></td>
                   <td><bean:message key="CatConceptoPrecio.precio"/></td>
                   <td><bean:message key="CatConceptoPrecio.impuesto"/></td>
                   <td><bean:message key="CatConceptoPrecio.impuesto2"/></td>
                   <td><bean:message key="CatConceptoPrecio.impuesto3"/></td>
                   <td><bean:message key="CatConceptoPrecio.modPrecio"/></td>
                   <td><bean:message key="CatConceptoPrecio.modCantidad"/></td>
                   <td><bean:message key="CatConceptoPrecio.modPlazo"/></td>
                   <td><bean:message key="CatConceptoPrecio.precioMin"/></td>
            </tr>
          </thead>
          <% boolean toogle = false;%>
          <tbody>
          <logic:present name="listaconcepto" scope="request">
            <logic:iterate name="listaconcepto" id="catprecioconcepto" type="com.tecmty.db.bean.CatConceptPriceVO">
            <%  toogle = !toogle;%>
              <tr class="tableResults<%=toogle?0:1%>">
                <td><bean:write name="catprecioconcepto" property="conDescription"/></td>
                <td><bean:write name="catprecioconcepto" property="ranDescription"/>
                  <input type="hidden" name="conType_<bean:write name="catprecioconcepto" property="ranId"/>" value="<bean:write name="catprecioconcepto" property="conType"/>"/></td>
                <td>
                                    <input onkeypress="valNumeros(this.value);" name="precio_<bean:write name="catprecioconcepto" property="ranId"/>"
                                    class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="###0.00" ><bean:write  name="catprecioconcepto" property="ccpPrice"/></fmt:formatNumber>" maxlength="12"/>
                                    </td>
                                <td>
                                    <input onkeypress="valNumeros(this.value);" name="tax1_<bean:write name="catprecioconcepto" property="ranId"/>"
                                    class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="catprecioconcepto" property="ccpPercentTax1"/></fmt:formatNumber>" maxlength="12"/>
                                    </td>
                                <td>
                                    <input onkeypress="valNumeros(this.value);" name="tax2_<bean:write name="catprecioconcepto" property="ranId"/>"
                                    class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write name="catprecioconcepto" property="ccpPercentTax2"/></fmt:formatNumber>" maxlength="12"/>
                                    </td>
                                <td>
                                    <input onkeypress="valNumeros(this.value);" name="tax3_<bean:write name="catprecioconcepto" property="ranId"/>"
                                    class="tableResults<%=toogle?0:1%>" value="<fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="#,##0.00" ><bean:write  name="catprecioconcepto" property="ccpPercentTax3"/></fmt:formatNumber>" maxlength="12"/>
                                    </td>
                                <td>
                                     <logic:equal value="0" name="catprecioconcepto" property="conType">
                                         <logic:equal value="0" name="catprecioconcepto" property="ccpFlagPrice">
                                             <input type="checkbox" name="modPrecio_<bean:write name="catprecioconcepto" property="ranId"/>"/>
                                         </logic:equal>
                                         <logic:notEqual value="0" name="catprecioconcepto" property="ccpFlagPrice">
                                             <input type="checkbox" name="modPrecio_<bean:write name="catprecioconcepto" property="ranId"/>" checked/>
                                         </logic:notEqual>
                                         <bean:write name="catprecioconcepto" property="ccpFlagPrice"/>
                                     </logic:equal>
                                 </td>
                                 <td>
                                        <logic:equal value="0" name="catprecioconcepto" property="conType">
                                            <logic:equal value="0" name="catprecioconcepto" property="ccpFlagQuantity">
                                                <input type="checkbox" name="modCantidad_<bean:write name="catprecioconcepto" property="ranId"/>"/>
                                            </logic:equal>
                                            <logic:notEqual value="0" name="catprecioconcepto" property="ccpFlagQuantity">
                                                <input type="checkbox" name="modCantidad_<bean:write name="catprecioconcepto" property="ranId"/>" checked/>
                                            </logic:notEqual>
                                            <bean:write name="catprecioconcepto" property="ccpFlagQuantity"/>
                                        </logic:equal>
                                    </td>
                <td>
                                        <logic:equal value="0" name="catprecioconcepto" property="conType">
                                            <logic:equal value="0" name="catprecioconcepto" property="ccpFlagTerm">
                                                <input type="checkbox" name="modPlazo_<bean:write name="catprecioconcepto" property="ranId"/>"/>
                                            </logic:equal>
                                            <logic:notEqual value="0" name="catprecioconcepto" property="ccpFlagTerm">
                                                <input type="checkbox" name="modPlazo_<bean:write name="catprecioconcepto" property="ranId"/>" checked/>
                                            </logic:notEqual>
                                            <bean:write name="catprecioconcepto" property="ccpFlagTerm"/>
                                        </logic:equal>
                                    </td>
                <td>
                                        <logic:equal value="1" name="catprecioconcepto" property="conType">
                                            <logic:equal value="0" name="catprecioconcepto" property="ccpFlagMinimum">
                                                <input type="checkbox" name="precMinimo_<bean:write name="catprecioconcepto" property="ranId"/>"/>
                                            </logic:equal>
                                            <logic:notEqual value="0" name="catprecioconcepto" property="ccpFlagMinimum">
                                                <input type="checkbox" name="precMinimo_<bean:write name="catprecioconcepto" property="ranId"/>" checked/>
                                            </logic:notEqual>
                                            <bean:write name="catprecioconcepto" property="ccpFlagMinimum"/>
                                        </logic:equal>
                                    </td>
                          </tr>
                          </logic:iterate>
                          <div class="form-group col-sm-12" align="right">
                <button data-toggle="tooltip" title="Guardar" class="boton" onclick="if(fValidaDatos(this.form))fGuardarCambios(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                <span class="glyphicon glyphicon-floppy-disk"></span></button>
              </div> 
            </logic:present>
          </tbody>
        </table>
        </div>
      </div>
    </div>
  </div>
</div>
               <logic:present name="periodoincorrecto" scope="request">
                 <script type="text/javascript">ALERTAGENERAL('<bean:write name="periodoincorrecto"/>');</script>
               </logic:present>
</html:form>