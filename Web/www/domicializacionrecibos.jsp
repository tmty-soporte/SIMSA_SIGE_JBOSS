<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/domicializacionrecibo.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<div align="center" class="error"><html:errors property="errorBD"/></div>
<!--aqui empiezan los filtros-->      <!--this.form-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="domiciliacion.tituloDomiciliar"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
    <div class="box box-default">
        <div class="box-header with-border" >
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
                <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" 
                    title="Minimizar"><i class="fa fa-minus"></i>
                </button>
                <div>
                </div>
            </div>
        </div>
        <div class="box-body"  onkeypress="return submitUser(event, document.forms[0])">
            <div class="form-group col-sm-4">
                <span><bean:message key="domiciliacion.cuenta"/></span>
                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
                    <div class="input-group" style="width:100%; ">  
                        <html:text  styleClass="input" property="accId" onkeypress="if(obtenTecla(event)=='13')return false;"  maxlength="15" style="width:90%"/>
                        <button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; "  onclick="fBtnEncuentraCuenta(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                            <span class="glyphicon glyphicon-search"></span>
                        </button>       
                    </div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <span><bean:message key="domiciliacion.statusDomi"/></span>
                <html:select property="bdStatus" styleClass="input" style="width:100%" >
                  <html:options collection="domicializacionrecibo.tipoStatus" property="key" labelProperty="value"/>
                </html:select>
            </div>
            <div class="form-group col-sm-12" align="right">
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fvalNumeric(this.form))fBtnSubmit(this.form,'find');" data-toggle="tooltip"  title="Buscar">
                    <span class="glyphicon glyphicon-cog"></span>
                </button>
                                          <!--<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="if(fBtnValidaBuscar(this.form))fBtnSubmit(this.form,'find');"><img src="img/botonejecutar1.gif" border="0" alt="Buscar"></button>-->
            </div>
        </div>
    </div>
</div>
 <logic:present name="ctanofind" scope="request">
            <script>ALERTAGENERAL("Imposible Domiciliar esta cuenta ");</script>
           </logic:present>
<!--aqui terminan los filtros-->
<!--aqui empiezan los resultados-->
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
                 <div class="table-responsive">     
                      <div class="form-group col-sm-4">
                                <button class="boton" onclick= "if( fvalidaCamposInsert(this.form))fBtnCambio(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip"  title="Alta de Domiciliación"><span class="glyphicon glyphicon-plus"></span></button>
                                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="Editar(this.form);return false;" data-toggle="tooltip" title="Editar"><span class="glyphicon glyphicon-edit"></span></button>
                                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnInactivar(this.form);return false;" data-toggle="tooltip"  title="Inactivar"><span class="glyphicon glyphicon-remove-circle"></span></button>
                                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnActivar(this.form);return false;" data-toggle="tooltip"  title="Activar"><span class="glyphicon glyphicon-ok-circle"></span></button>
                                        <button class="boton" onclick="fImprimir(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip"  title="Imprimir"><span class="glyphicon glyphicon-print"></span></button>
                                <!--<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;"><img src="img/botoneditar1.gif" border="0" alt="Editar"></button>-->
                     </div>
                      
            <!--aqui empieza el grid de resultados-->
            <!--  <div class="container" style="margin: 25px auto;">-->
            <!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                        <thead>
                            <tr>
                                <th ><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                                <th><bean:message key="domiciliacion.cuenta"/></th>
                                <th><bean:message key="domiciliacion.banco"/></th>
                                <th ><bean:message key="domiciliacion.noReferencia"/></th>
                                <th><bean:message key="domiciliacion.fechaalta"/></th>
                                <th><bean:message key="domiciliacion.titularCtaBancaria"/></th>
                                <th><bean:message key="domiciliacion.noCtaBancaria"/></th>
                                <th><bean:message key="domiciliacion.limite"/></th>
                                <th ><bean:message key="domiciliacion.fechaBaja"/></th>
                                <th ><bean:message key="domiciliacion.statusDomi"/></th>
                                <th><bean:message key="domiciliacion.statusPago"/></th>
                            </tr>
                        </thead>
                        <%  boolean toogle = false;%>
                        <tbody>
                            <logic:present name="tabla" scope="request">
                                <logic:iterate name="tabla" id="domicializacionrecibos" type="com.tecmty.db.bean.BankDomiciliationVO">
                                    <%  toogle = !toogle;%>
                                    <tr class="tableResults<%=toogle?0:1%>">
                                        <td><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                            <bean:write name="domicializacionrecibos" property="accId"/>_<bean:write name="domicializacionrecibos" property="bdStatus"/></html:multibox></td>
                                        <td><bean:write name="domicializacionrecibos" property="accId"/></td>
                                        <td><bean:write name="domicializacionrecibos" property="bankDescription"/></td>
                                        <td ><bean:write name="domicializacionrecibos" property="bdReferenceNum"/></td>
                                        <td><bean:write name="domicializacionrecibos" property="bdAddedDateString" /></td>
                                        <td><bean:write name="domicializacionrecibos" property="bdBankAccOwner"/></td>
                                        <td><bean:write name="domicializacionrecibos" property="bdBankAccount"/></td>
                                        <td><bean:write name="domicializacionrecibos" property="bdConsumptionLimit"/></td>
                                        <td><bean:write name="domicializacionrecibos" property="bdRemovedDateString"/></td>
                                        <td><bean:write name="domicializacionrecibos" property="bdStatus"/></td>
                                        <td><logic:equal value="ACTIVO" name="domicializacionrecibos" property="bdStatus">
                                            <bean:write name="domicializacionrecibos" property="estatusPago"/></logic:equal></td>
                                    </tr>
                                    </logic:iterate>
                                </logic:present>
                            </tbody>
                    </table>
                    </div> 
            <!--  </div>-->
            <!--aqui termina el grid de resultados-->
            </div>
         </div>
     </div>
</div>                  

<!--aqui termina el grid de resultados-->
        <logic:present name="ctaLong" scope="request">
                <script type="text/javascript">ALERTAGENERAL('<bean:write name="ctaLong"/>');</script>
        </logic:present>
        <logic:present name="imposibleEditar" scope="request">
                <script type="text/javascript">ALERTAGENERAL('<bean:write name="imposibleEditar"/>');</script>
        </logic:present>
        <logic:present name="cuentaDomi" scope="request">
            <script type="text/javascript">ALERTAGENERAL('<bean:write name="cuentaDomi"/>');</script>
        </logic:present>
<!--aqui terminan los resultados-->
<div align="center" class="error"><html:errors property="errorBD"/></div>
        <logic:present name="lotes.insercionerror" scope="request">
        <div align="center" class="error"><html:errors property="lotes.insercionerror"/></div>
       </logic:present>

</html:form>