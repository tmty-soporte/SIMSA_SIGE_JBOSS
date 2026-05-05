<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!-- Taglibs que se usaran -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/catbuilders.do">
   <html:hidden property="axn"/>
   <html:hidden property="j2p"/>
   <html:hidden property="pgs"/>
   <div class="col-sm-12 col-centered ">
      <h2 class="text-center">
         <strong>
            <bean:message key="catbuilders.title"/>
         </strong>
      </h2>
   </div>
   <div class="col-sm-12 col-centered">
      <div class="box box-default">
         <!--aqui empiezan los filtros-->
         <div class="box-header with-border" >
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
               <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
               <i class="fa fa-minus"></i>
               </button>
            </div>
         </div>
         <div class="box-body">
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="catbuilders.description"/>
               </span>
               <html:text styleClass="input" style="width:100%" property="bldDescription" onblur="caractEsp(bldDescription)"/>
            </div>
            <div class="form-group col-sm-4">
               <span>
                  <bean:message key="catbuilders.status"/>
               </span>
               <logic:present name="catBuilders.tipoStatus" scope="session">
                  <html:select property="bldStatus" styleClass="input" style="width:100%">
                     <html:options collection="catBuilders.tipoStatus" property="key" labelProperty="value"/>
                  </html:select>
               </logic:present>
            </div>
            <div class="form-group col-sm-4" align="right" style="margin-top:2%;">
               <button  data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'find');return false;">
               <span class="glyphicon glyphicon-cog"></span></button>
            </div>
            <!--aqui terminan los filtros-->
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
               <div class="form-group col-sm-4">
                  <button  data-toggle="tooltip" title="Agregar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAgregar(this.form); return false;">
                  <span class="glyphicon glyphicon-plus"></span></button>
                  <button data-toggle="tooltip" title="Borrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnBorrar(this.form); return false;">
                  <span class="glyphicon glyphicon-trash"></span></button>
                  <button  data-toggle="tooltip" title="Editar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEditar(this.form); return false;">
                  <span class="glyphicon glyphicon-edit"></span></button>
               </div>
               <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                  <thead>
                     <tr class="headerGrid">
                        <th>
                           <input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/>
                        </th>
                        <th>
                           <bean:message key="catbuilders.OC"/>
                        </th>
                        <th>
                           <bean:message key="catbuilders.description"/>
                        </th>
                        <th>
                           <bean:message key="catbuilders.status"/>
                        </th>
                     </tr>
                  </thead>
                  <%  boolean toogle = false; %>
                  <tbody>
                     <logic:present name="tabla" scope="request">
                        <logic:iterate name="tabla" id="catbuilders" type="com.tecmty.db.bean.CatBuildersDO">
                           <%  toogle = !toogle;%>
                           <tr class="tableResults<%=toogle?0:1%>">
                              <td>
                                 <html:multibox property="cbId" onclick="checkIt(this.form.cbAll,this.checked);">
                                    <bean:write name="catbuilders" property="pk"/>
                                 </html:multibox>
                              </td>
                              <td>
                                 <bean:write name="catbuilders" property="bldId"/>
                              </td>
                              <td>
                                 <bean:write name="catbuilders" property="bldDescription"/>
                              </td>
                              <td>
                                 <bean:write name="catbuilders" property="bldStatus"/>
                              </td>
                           </tr>
                        </logic:iterate>
                     </logic:present>
                  </tbody>
               </table>
            </div>
         </div>
      </div>
   </div>
</html:form>