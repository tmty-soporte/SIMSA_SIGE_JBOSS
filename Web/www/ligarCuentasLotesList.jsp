<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ page import="java.util.Date"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/ligarLotes.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="reqId"/>
<html:hidden property="actionRet"/>
<html:hidden property="axnRet"/>
<html:hidden property="fieldRet"/>
<html:hidden property="retLigarCuentasLdo"/>
<html:hidden property="retLigarCuentasLaxn"/>
<!DOCTYPE html>
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="listlotes.title"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
 	<div class="box box-default">
		<div class="box-header with-border" >
			<h3 class="box-title"></h3>
			<div class="box-tools pull-right">
				<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
				<div>
				</div>
			</div>
		</div>
		<div class="box-body">
			<div class="form-group col-sm-12">
				<div class="form-group col-sm-4">
					<span><bean:message key="listlotes.subsistema"/>:</span>
					<html:select styleClass="input" property="subsistema" style="width:100%">
		                        <html:options collection="lotesList.SUBID" property="subId" labelProperty="subName"/>
		            </html:select>
		        </div>
		        <div class="form-group col-sm-4">
		        	<span><bean:message key="listlotes.sector"/>:</span>
		        	<html:select styleClass="input" property="sector" style="width:100%">
	                        <html:options collection="lotesList.SECID" property="secId" labelProperty="secName"/>
	                </html:select>
		        </div>
		        <div class="form-group col-sm-4">
		        	<span><bean:message key="listlotes.estatus"/>:</span>
		        	<div style="width:100%"><bean:message key="listlotes.porasignar"/></div>
		        </div>
		     </div>
	         <div class="form-group col-sm-4 col-sm-offset-8" align="right">
	         	 <button data-toggle="tooltip" title="Buscar"  class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnFind(this.form,'find');">
                        <span class="glyphicon glyphicon-cog"></span>
                 </button>
                    </div>
   		</div>
    </div>
</div>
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
						}
                        %>
              <div class="table-responsive">          
                        <div class="form-group col-sm-4">
                        	<button data-toggle="tooltip" title="Aceptar"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="fRetorno(this.form);"><span class="fa fa-check-square-o"></span></button>
							<button data-toggle="tooltip" title="Agregar Lote"  class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAltaLote(this.form); return false;"><span class="glyphicon glyphicon-plus"></span></button>
									<!--aqui terminan los botones de edicion-->
                       	</div>
                        
                        
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
								<thead>
									<tr>

       

        <th></th>
        <th><bean:message key="listlotes.locationnum"/></th>
        <th><bean:message key="listlotes.direccion"/></th>
    </tr>
<%boolean toogle = false;%>
<logic:present name="tabla" scope="request"><logic:iterate name="tabla" id="lotes" type="com.tecmty.db.bean.LotesVO">
<%toogle = !toogle;%>
<tr class="tableResults<%=toogle?0:1%>">
    <td><html:radio value='<%=String.valueOf(lotes.getPk())%>' property="cbId" onclick="fllave(this);"/></td>
    <td >
        <bean:write name="lotes" property="localizacion"/>
    </td>
    <td>
        <bean:write name="lotes" property="sttDescription"/>
        <bean:write name="lotes" property="lotStreet"/>
        <bean:write name="lotes" property="lotStreetNum"/>
        <bean:write name="lotes" property="lotOrient"/>
        <bean:write name="lotes" property="rznName"/>
        <bean:write name="lotes" property="lotCity"/>
        <bean:message key="listlotes.codigopostal"/>
        <bean:write name="lotes" property="lotZipCode"/>
    </td>

	</tr>
</logic:iterate></logic:present>
<logic:notPresent name="tabla" scope="request"><tr class="tableResults0"><td colspan="11" class="error" align="center">SIN DATOS</td></tr></logic:notPresent>
</table>
</div></div></div></div></div>
<!--aqui termina el grid de resultados-->

<!--aqui terminan los resultados-->
        <logic:present name="lotes.insercionerror" scope="request">
          <div align="center" class="error">
                    <html:errors property="lotes.insercionerror"/></div>
        </logic:present>
        <logic:present name="lotes.loteexistente" scope="request">
            <script language="javaScript" type="text/javascript">
            ALERTAGENERAL('<bean:write name="lotes.loteexistente"/>');
            </script>
        </logic:present>
</html:form>