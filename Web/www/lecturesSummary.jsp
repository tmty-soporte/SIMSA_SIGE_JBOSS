<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/lecturesSummary.do">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <!--aqui empiezan los filtros-->
            <!DOCTYPE html>

			<logic:present name="alertaInsercion" scope="request">
			<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
			</logic:present>
			
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="lectures.resumenFact"/></strong></h2>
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
					<div class="form-group col-sm-4">
						<span><bean:message key="quejas.cuenta"/></span>
						<span><bean:message key="lectures.subsistema"/></span>
						<html:select styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" property="subId" style="width:100%">
						<html:options collection="subsistemaLS" property="subId" labelProperty="subName"/></html:select>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="lectures.sector"/></span>
						<html:select styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" property="secId" style="width:100%">
						<html:options collection="sectoresLS" property="secId" labelProperty="secName"/></html:select>
					</div>
					<div class="form-group col-sm-4">
						<span><bean:message key="lectures.periodo"/></span>
						<html:select styleClass="input" onkeypress="return submitUser(event, document.forms[0]);" property="comercialCal" style="width:100%">
						<html:options collection="comercialCalendar" property="comercialCal" labelProperty="comercialCal"/></html:select>
					</div>
					<div class="form-group col-sm-12" align="right">
						<button data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnSubmit(this.form,'findSummary');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
						<span class="glyphicon glyphicon-cog"></span>
	                        </button>
					<!--aqui terminan los filtros-->
				</div>
			</div>
		</div>
	</div>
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
					<!--aqui empiezan los resultados-->
			<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
				<thead>
					<tr class="headerGrid">
                    <th class="sorting_desc" aria-sort="descending"> <bean:message key="lectures.periodo"/> </th>
                    <th> <bean:message key="lectures.subsistema"/></th>
                    <th> <bean:message key="lectures.sector"/> </th>
                    <%-- <th> <bean:message key="lectures.registradas"/></th>
                    <th> <bean:message key="lectures.validadas"/></th> --%>
                    <th> <bean:message key="lectures.facturadas"/></th>
                    <!-- </tr>
                    <tr class="headerGrid"> -->
                      <th> <span>LR <bean:message key="lectures.archivo"/></span></th>
                      <th> <span>LR <bean:message key="lectures.manual"/></span></th>
                      <th> <span>LR <bean:message key="lectures.total"/></span></th>
                      <th> <span>LV <bean:message key="lectures.aceptadas"/></span></th>
                      <th> <span>LV <bean:message key="lectures.modificadas"/></span></th>
                      <th> <span>LV <bean:message key="lectures.total"/></span></th>
                    </tr>
                    </thead>
                     <%	boolean toogle = false; %>
                     <tbody>
                    <logic:present name="tabla" scope="request">
                      <logic:iterate name="tabla" id="lecturesSummary"
                                     type="com.tecmty.db.bean.LecturesSummaryDO">
                        <%	toogle = !toogle; %>
                        <tr class="tableResults<%=toogle?0:1%>">
                            <td align="center" class="lsumary">
                            <bean:write name="lecturesSummary"
                                        property="comercialCal"/>
                          </td>
                           <td align="center" class="lsumary">
                            <bean:write name="lecturesSummary"
                                        property="subId"/>
                          </td>
                           <td align="center" class="lsumary">
                            <bean:write name="lecturesSummary"
                                        property="secName"/>
                          </td>
                          <td align="center">
                            <bean:write name="lecturesSummary"
                                        property="lsPDA"/>
                          </td>
                          <td align="center">
                            <bean:write name="lecturesSummary"
                                        property="lsManual"/>
                          </td>
                          <td align="center" class="lsumary">
                            <bean:write name="lecturesSummary"
                                        property="totalReg"/>
                          </td>

                          <td align="center">
                            <bean:write name="lecturesSummary"
                                        property="lsAccepted"/>
                          </td>
                          <td align="center">
                            <bean:write name="lecturesSummary"
                                        property="lsModified"/>
                          </td>
                           <td align="center" class="lsumary">
                            <bean:write name="lecturesSummary"
                                        property="totalVal"/>
                          </td>
                           <td align="center" class="lsumary">
                            <bean:write name="lecturesSummary"
                                        property="lsInvoiced"/>
                          </td>
                        </tr>
                      </logic:iterate>
                    </logic:present>
                    </tbody>
                  </table>
                  <!--aqui termina el grid de resultados-->

<!--AQUI EMPIEZA EL ENCABEZADO DEL PERIODO COMERCIAL-->
<br>
<table border="0" cellspacing="1" width="980" style="margin:auto;">
<tr class="tableTitle" style="font-weight:bold;">
	<td class="headerTable" colspan = "8" align="center">
		<bean:message key="lectures.parametrosFacturacion"/>
	</td>
</tr>


<tr class="headerGrid" style="font-weight:bold;">

	<td>
		<bean:message key="lectures.lectura"/>
	</td>


	<td>
		<bean:message key="lectures.validacion"/>
	</td>
	<td>
		<bean:message key="lectures.facturacion"/>
	</td>
	<td>
		<bean:message key="lectures.entrega"/>
	</td>
	<td>
		<bean:message key="lectures.limitePago"/>
	</td>
	<td>
		<bean:message key="lectures.corte"/>
	</td>

</tr>
<logic:present name="lecturessummarycalendario" scope="session">
	<tr>
		<td  align="center" class="fieldDis"><bean:write name="lecturessummarycalendario" property="cccReadString"/></td>
		<td  align="center" class="fieldDis"><bean:write name="lecturessummarycalendario" property="cccValidationString"/></td>
		<td  align="center" class="fieldDis"><bean:write name="lecturessummarycalendario" property="cccInvoiceString"/></td>
		<td  align="center" class="fieldDis"><bean:write name="lecturessummarycalendario" property="cccDeliveryString"/></td>
		<td  align="center" class="fieldDis"><bean:write name="lecturessummarycalendario" property="cccDueString"/></td>
		<td  align="center" class="fieldDis"><bean:write name="lecturessummarycalendario" property="cccCutDateString"/></td>
	</tr>



</logic:present>
</table>
<!--AQUI TERMINA EL ENCABEZAD DEL PERIODO COMERCIAL-->
        <!--aqui terminan los resultados-->
        </div>
        	</div>
        </div>
	</div>
</div>
    
          </html:form>
          
          