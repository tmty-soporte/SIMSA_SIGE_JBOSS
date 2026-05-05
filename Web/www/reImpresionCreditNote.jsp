<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>


<html:form method="post" action="/reImpresionCreditNote.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="valAux"/>
<!--aqui empiezan los filtros-->

<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="reimpresionCreditNote.titulo"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
    <div class="box box-default">
        <div class="box-header with-border" >
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
                <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
                    <i class="fa fa-minus"></i>
                </button>
                <div>
                </div>
            </div>
        </div>
        <div class="box-body">
            <div class="form-group col-sm-4">
                <span><bean:message key="reimpresionCreditNote.nocuenta"/>:</span>
                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
		<div class="input-group" style="width:100%; ">
                <html:text styleClass="input" maxlength="15" property="accId" onkeypress="return submitUser(event, document.forms[0]);" style="width:90%; "/>
                <button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraCuentaFind(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;">
		<span class="glyphicon glyphicon-search"> </span></button>
             </div>
	</div>
    </div>
             <div class="form-group col-sm-4">
                <span><bean:message key="reimpresionCreditNote.nofolio"/>:</span>
                <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
		<div class="input-group" style="width:100%; ">
                <html:text styleClass="input" maxlength="15" property="folId" onkeypress="return submitUser(event, document.forms[0]);" style="width:90%; "/>
                <button  data-toggle="tooltip" title="Encontrar" class="botonSmall" onclick="fBtnEncuentraFolioFind(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" style="width:10%;">
		<span class="glyphicon glyphicon-search"> </span></button>
             </div>
	</div>
    </div>
             <div class="form-group col-sm-4">
                 <span><bean:message key="reimpresionCreditNote.nocreditnote"/>:</span>
                 <html:text styleClass="input" maxlength="15" property="creditNoteId" onkeypress="return submitUser(event, document.forms[0]);" style="width:100%; "/>
             </div>
             <div class="form-group col-sm-4">
             </div>
             <div class="form-group col-sm-12" align="right">
                <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="return fBuscarCreditNote(this.form);" data-toggle="tooltip" title="Buscar">
                <span class="glyphicon glyphicon-cog"></span>
                </button>
             </div>
        </div>
    </div>
</div>   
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
                            <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="emitirCreditNote(this.form); return false;" data-toggle="tooltip" title="Imprimir">
                            <span class="glyphicon glyphicon-print"></span></button>
                        </div>
                    <!--aqui empieza el grid de resultados-->
                    <!--  <div class="container" style="margin: 25px auto;">-->
                    <!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
                    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                        <thead>
                            <tr>
                                <th><input type="checkbox" name="ksk" style="visibility:hidden"></th>
                                <th><bean:message key="reimpresionCreditNote.nocuenta"/></th>
                                <th><bean:message key="reimpresionCreditNote.nofolio"/></th>
                                <th><bean:message key="reimpresionCreditNote.nocreditnote"/></th>
                                <th><bean:message key="reimpresionCreditNote.monto"/></th>      
                            </tr>
                        </thead>
                                <%  boolean toogle = false;
                                %>
                                <tbody>
                                        <logic:present name="ReImpresionCreditNote" scope="request">
                                        <logic:iterate name="ReImpresionCreditNote" id="ReImpresionCreditNote" type="com.tecmty.db.bean.MovementsDO">
                                        <%  toogle = !toogle;
                                        %>
                                                     <tr class="tableResults<%=toogle?0:1%>">
                                                        <td><html:multibox property="cbId"><bean:write name="ReImpresionCreditNote" property="CNoteId"/>_<bean:write name="ReImpresionCreditNote" property="accId"/>_<bean:write name="ReImpresionCreditNote" property="folId"/></html:multibox></td>
                                                        <td>
                                                            <logic:notEqual value="0" property="accId" name="ReImpresionCreditNote">
                                                                <bean:write name="ReImpresionCreditNote" property="accId"/>
                                                            </logic:notEqual>
                                                        </td>
                                                        <td>
                                                            <logic:notEqual value="0" property="folId" name="ReImpresionCreditNote">
                                                                <bean:write name="ReImpresionCreditNote" property="folId"/>
                                                            </logic:notEqual>
                                                        </td>
                                                        <td><bean:write name="ReImpresionCreditNote" property="CNoteId"/></td>
                                                        <td>$<bean:write name="ReImpresionCreditNote" property="movTotal"/></td>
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
<!--aqui terminan los resultados-->
</html:form>


