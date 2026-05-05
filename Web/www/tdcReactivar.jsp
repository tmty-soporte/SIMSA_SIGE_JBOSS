<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<!--aqui terminan los taglibs requeridos -->
<%!
private String buildTabla(HttpServletRequest request,HttpSession session){
    StringBuffer sbRet = new StringBuffer("");
    String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
    if(keyPage != null)
    {
        Pager pager = (Pager)session.getAttribute(keyPage);
        if(pager != null && pager.getNumPages() > 0)
        {
            sbRet.append( pager.isFirst() ? "<span class=\"inputDis\">&lt;&lt;</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.first');return false;\">&lt;&lt;</a>");
            sbRet.append(!pager.hasPrev() ? "<span class=\"inputDis\">&lt;</span>"     : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.prev');return false;\">&lt;</a>"     );
            for(int i=pager.getIRange();i<=pager.getFRange();i++)
                sbRet.append(i == pager.getCurrentPage() ? "<span class=\"inputDis\">" + i + "</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.jump'," + i + ");return false;\">" + i + "</a>");
            sbRet.append(!pager.hasNext() ? "<span class=\"inputDis\">&gt;</span>"     : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.next');return false;\">&gt;</a>"    );
            sbRet.append(pager.isLast()   ? "<span class=\"inputDis\">&gt;&gt;</span>" : "<a href=\".\" onclick=\"fBtnSubmit(document.forms[0],'pager.last');return false;\">&gt;&gt;</a>");
             if (!((String)session.getAttribute("generacionFace")).equals("Resultado"))
            request.setAttribute("tabla",pager.getPage());
        }
    }
    return sbRet.toString();
}
%>
<%
String botonesNavegacion = buildTabla(request,session);
%>
<!--aqui empieza el contenido de la pagina-->

                <html:form method="post" action="/tdcTarjetaCredito.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong><bean:message key="domiciliacion.reactivar"/></strong></h2>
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
                <div class="box-body" align="left">
			<div class="form-group col-sm-4">
                            <span><bean:message key="domiciliacion.subsistema"/>:</span>
                            <logic:notEqual value="Generar" name="generacionFace">
                                 <html:select styleClass="input" property="subId" style="width: 100%;">
                                 <html:options collection="tdc.subsistema.SUBID" property="subId" labelProperty="subName"/>
                                 </html:select>
                            </logic:notEqual>
                            <logic:equal value="Generar" name="generacionFace">
                                 <bean:write name="subsistema" scope="session"/>
                            </logic:equal>
                         </div>
                         <div class="form-group col-sm-4">
                            <span><bean:message key="domiciliacion.sector"/>:</span>
                            <logic:notEqual value="Generar" name="generacionFace">
                                 <html:select styleClass="input" property="secId" style="width: 100%;">
                                 <html:options collection="tdc.sectores.SECID" property="secId" labelProperty="secName"/>
                                 </html:select>
                            </logic:notEqual>
                            <logic:equal value="Generar" name="generacionFace">
                                 <bean:write name="sector" scope="session"/>
                            </logic:equal>
                        </div>
                        <div class="form-group col-sm-4">
                            <span><bean:message key="domiciliacion.banco"/>:</span>
                             <logic:notEqual value="Generar" name="generacionFace">
                                 <html:select styleClass="input" property="bankId" style="width:100%" onchange="fDoGet('getSelect.do?axn=getReceptorD&trg=bankIdr&bankId='+this.value);">
                                 <html:options collection="tdcGeneracion.BANKID" property="bankId" labelProperty="bankDescription" />
                                 </html:select>
                             </logic:notEqual>
                             <logic:equal value="Generar" name="generacionFace">
                                 <bean:write name="banco" scope="session"/>
                             </logic:equal>
                             <logic:equal value="Generar" name="generacionFace">
                                 <bean:write name="bancoR" scope="session"/>
                             </logic:equal>
                        </div>
                        <div class="form-group col-sm-12" align="right">
                             <logic:notEqual value="Generar" name="generacionFace">
                                <button data-toggle="tooltip" title="Buscar" name="btntdcBuscar" onclick="ftdcBuscar(this.form); return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                   <span class="glyphicon glyphicon-cog"></span></button>
                            </logic:notEqual>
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
                                                    <%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
						if(keyPage != null){
							Pager pager = (Pager)session.getAttribute(keyPage);
							if(pager != null && pager.getNumPages() > 0){
								request.setAttribute("tabla",pager.getPage());
							}
						}%>
                                   <div class="table-responsive">             
                                                    <div class="form-group col-sm-12" align="left">
                                                        <button data-toggle="tooltip" title="Reactivar" name="btnReactivaCuentas" onclick="fBtnReactivaCuentas(this.form);return false;" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                                                        <span class="glyphicon glyphicon-trash"></span></button>
                                                    </div>
                                                  <!--aqui empieza el grid de resultados-->   
                                                   <logic:notEqual value="Resultado" name="generacionFace">
                                        <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                                            <thead>
                                            <tr class="headerGrid">
                                                <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
                                                <th><bean:message key="tdcPagAut.cuenta"/></th>
                                                <th><bean:message key="tdcPagAut.nombreCliente"/></th>
                                                <th><bean:message key="tdcPagAut.subsistema"/></th>
                                                <th width="8%"><bean:message key="tdcPagAut.sector"/></th>
                                                <th width="10%"><bean:message key="tdcPagAut.importe"/></th>
                                                <th><bean:message key="tdcPagAut.fechaenvio"/></th>
                                                <th><bean:message key="tdcPagAut.fechapago"/></th>
                                            </tr> 
                                            </thead>
                                            <%
                                                boolean toogle = false;
                                            %>
                                             <tbody>
                                            <logic:present name="tabla" scope="request">
                                                <logic:iterate name="tabla" id="DomReaVO" type="com.tecmty.db.bean.DomiciliacionReactivarVO">
                                                    <%
                                                        toogle = !toogle;
                                                    %>
                                                    <tr align="center" class="tableResults<%=toogle?0:1%>">
                                                        <td align="center"><html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="DomReaVO" property="pk"/></html:multibox></td>
                                                        <td align="center"><bean:write name="DomReaVO" property="accId"/></a></td>
                                                        <td align="center"><bean:write name="DomReaVO" property="nombreCliente"/></td>
                                                        <td align="center"><bean:write name="DomReaVO" property="subName"/></td>
                                                        <td align="center"><bean:write name="DomReaVO" property="secName"/></td>
                                                        <td align="center"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="DomReaVO" property="totalAmount"/></fmt:formatNumber></td>
                                                        <td align="center"><bean:write name="DomReaVO" property="sentToBankDate" formatKey="tdcPagAut.fomatofecha"/></td>
                                                        <td align="center"><bean:write name="DomReaVO" property="paymentDueDate" formatKey="tdcPagAut.fomatofecha"/></td>
                                                        
                                                    </tr>
                                                </logic:iterate>
                                            </logic:present>
                                            </tbody>
                                                  
                                        </table>
                                        </logic:notEqual> 
                                        </div>
                                                </div>
                                        </div>
                                </div>
            </div>
                           
                                        <!--aqui termina el grid de resultados-->
                                        <!--<logic:equal value="Resultado" name="generacionFace">
                                          <table border="0" cellspacing="1" align="center">
                                            <tr class="headerGrid">
                                                <th>
                                                    <bean:message key="domiciliacion.totalcuentas"/>
                                                </th>
                                                <th>
                                                    <bean:message key="domiciliacion.totalimporte"/>
                                                </th>
                                                <th>
                                                    <bean:message key="domiciliacion.fechageneracion"/>
                                                </th>
                                                <th>
                                                    <bean:message key="domiciliacion.nombrearchivo"/>
                                                </th>
                                            </tr>
                                            <tr align="center" class="tableResults0">
                                                <td align="center">
                                                    <logic:present name="totalcuentas" scope="request">
                                                        <bean:write name="totalcuentas" scope="request"/>
                                                    </logic:present>
                                                </td>
                                                <td align="center">
                                                    <logic:present name="totalimporte" scope="request">
                                                        <fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalimporte" scope="request"/></fmt:formatNumber>
                                                    </logic:present>
                                                </td>
                                                <td align="center">
                                                    <logic:present name="fechageneracion" scope="request">
                                                        <bean:write name="fechageneracion" scope="request"/>
                                                    </logic:present>
                                                </td>
                                                <td align="center">
                                                    <logic:present name="nombrearchivo" scope="request">
                                                        <bean:write name="nombrearchivo" scope="request"/>
                                                    </logic:present>
                                                </td>
                                            </tr>
                                        </table>      
                                        </logic:equal>-->
                                   
                       
            <!--aqui terminan los resultados-->
            </html:form>
      

<logic:notEqual value="Generar" name="generacionFace">

    <script>
    
    document.getElementsByName('bankId')[0].value = 0;
    
    </script>
                                   
</logic:notEqual>