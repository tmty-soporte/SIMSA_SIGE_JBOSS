<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/CatNivelesDescuentos.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
            <div class="col-sm-12 col-centered ">
                <h2 class="text-center"><strong><bean:message key="lvldesc.title"/></strong></h2>
            </div> 
            <div class="col-sm-12 col-centered ">
                <div class="box box-default">
                    <div class="box-header with-border" >
                        <h3 class="box-title"></h3>
                        <div class="box-tools pull-right">
                            <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
                        </div>
                    </div>
                    <div class="box-body"  onkeypress="submitUser(event, document.forms[0]);">
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvlDesc.desc"/></span>
                            <html:text styleClass="input" style="width:100%" property="ldiscDescription"/>
                        </div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvldesc.porMaxDesc"/></span>
                            <html:text styleClass="input" style="width:100%" property="ldiscPermittedPercent"/>
                        </div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvldesc.montoMax"/></span>
                            <html:text styleClass="input" style="width:100%" property="ldiscPermittedAmount"/>
                        </div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvldesc.porcAbonoParc"/></span>
                            <html:text styleClass="input" style="width:100%" property="ldiscPercentPartial"/>
                        </div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvldesc.maxParOtorgar"/></span>
                            <html:text styleClass="input" style="width:100%" property="ldiscMaximumPartial"/>
                        </div>
                        
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvldesc.liberarCuentasRet"/></span>
                            <html:select property="ldiscFreeAll" styleClass="input" style="width:100%">
                            <html:options collection="truth.FIND" property="key" labelProperty="value"/></html:select>
                        </div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvldesc.mesesNuevoDesc"/></span>
                            <html:text styleClass="input" style="width:100%" property="ldiscMwd"/>
                        </div>

                        <div class="form-group col-sm-4" style="margin-bottom: 37px;">
                            <span><bean:message key="lvldesc.mesesPermCondicDesc"/></span>
                            <html:text styleClass="input" style="width:100%" property="ldiscCondMonths"/>
                        </div>
                        
                        <div class="form-group col-sm-4">
                            <span><bean:message key="lvldesc.status"/></span>
                            <html:select property="ldiscStatus" styleClass="input" style="width:100%">
                            <html:options collection="niveles.descuentos" property="key" labelProperty="value"/></html:select>
                        </div>
                        <div class="form-group col-sm-12" align="right">
                            <button data-toggle="tooltip" title="Buscar"  name="botBuscar" style="margin-top: 20px;"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fBtnValidaGuardarDescuento(this.form))fBtnSubmit(this.form,'find');">
                                  <span class="glyphicon glyphicon-cog"></span>
                            </button>
                       </div>
                       <!--aqui terminan los filtros-->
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
                <div class="form-group col-sm-4">
                    <button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregarDescuento(this.form); return false;">
                        <span class="glyphicon glyphicon-plus"></span></button>
                    <button  data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form); return false;">
                        <span class="glyphicon glyphicon-trash"></span></button>
                    <button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
                        <span class="glyphicon glyphicon-cog"></span></button>
                </div><!--aqui empieza el grid de resultados-->
                <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                        <thead>
                            <tr class="headerGrid">
                                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                                <th><bean:message key="lvlDesc.desc"/></th>
                                <th><bean:message key="lvldesc.porMaxDesc1"/></th>
                                <th><bean:message key="lvldesc.montoMax1"/></th>
                                <th><bean:message key="lvldesc.maxParOtorgar1"/></th>
                                <th><bean:message key="lvldesc.porcAbonoParc1"/></th>
                                <th><bean:message key="lvldesc.mesesNuevoDesc1"/></th>
                                <th><bean:message key="lvldesc.status"/></th>
                                <th><bean:message key="lvldesc.liberarCuentasRet1"/></th>
                                <th><bean:message key="lvldesc.mesesPermCondicDesc1"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogle = false;%>
                        <tbody>
                        <logic:present name="tabla" scope="request">
                            <logic:iterate name="tabla" id="descuento" type="com.tecmty.db.bean.CatLevelsDiscountsDO">
                                <%  toogle = !toogle;%> 
                                <tr class="tableResults<%=toogle?0:1%>">
                                    <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="descuento" property="pk"/></html:multibox></td>
                                    <td><bean:write  name="descuento" property="ldiscDescription"/></td>
                                    <td><bean:write name="descuento" property="ldiscPermittedPercent"/></td>
                                    <td><bean:write name="descuento" property="ldiscPermittedAmount"/></td>
                                    <td><bean:write name="descuento" property="ldiscMaximumPartial"/></td>
                                    <td><bean:write name="descuento" property="ldiscPercentPartial"/></td>
                                    <td><bean:write name="descuento" property="ldiscMWD"/></td>
                                    <td><bean:write name="descuento" property="ldiscStatus"/></td>
                                    <logic:equal name="descuento" property="ldiscFreeAll" value="1">
                                        <td>SI</td>
                                    </logic:equal>
                                    <logic:notEqual name="descuento" property="ldiscFreeAll" value="1">
                                        <td>NO</td>
                                    </logic:notEqual>
                                    <td><bean:write name="descuento" property="ldiscCondMonths"/></td>
                                </tr>
                            </logic:iterate>
                        </logic:present>
                    </tbody>
                </table>
                </div>
            </div>
        </div>
    </div>
</div>
<logic:present name="validaDescuento" scope="request">
        <script type="text/javascript">
        ALERTAGENERAL('<bean:write name="validaDescuento"/>');
        </script>
          </logic:present>
</html:form>
