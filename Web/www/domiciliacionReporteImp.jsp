<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         
		<meta http-equiv="X-UA-Compatible" content="IE=7.5">
		<title><bean:message key="domiciliacion.subtituloImpresion"/></title>
		<link rel="stylesheet" type="text/css" href="css/styles.css">
		<script language="javaScript" src="js/general.js" type="text/javascript"></script>
	</head>
	<body onload="fOnLoad();window.print()" >
    <!--aqui empieza el contenido de la pagina-->
    	<html:form method="post" action="/domiciliacion.do">
			<html:hidden property="axn"/>
    		<div class="col-sm-12 col-centered">
    			<h2 class="text-center"><strong><bean:message key="domiciliacion.subtituloImpresion"/></strong></h2>
    		</div>
    		<div class="col-sm-12 col-centered">
    			<div class="box box-default">
    				<div class="box-body">
    					<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
    						<thead>
    							<tr>
    								<th><bean:message key="domiciliacion.cuenta"/></th>
    								<th><bean:message key="domiciliacion.localizacion"/></th>
    								<th><bean:message key="domiciliacion.limite"/></th>
    								<th><bean:message key="domiciliacion.fechaalta"/></th>
    							</tr>
    						</thead>
    						<tbody>
    							<logic:present name="regsImprimir" scope="request">
    								<logic:iterate name="regsImprimir" id="bankDomVO" type="com.tecmty.db.bean.BankDomiciliationVO">
	    								<tr>
	    									<td align="center"><bean:write name="bankDomVO" property="accId"/></td>
	    									<td align="center"><bean:write name="bankDomVO" property="primaria"/></td>
	    									<td align="center"><bean:write name="bankDomVO" property="bdConsumptionLimit"/></td>
	    									<td align="center"><bean:write name="bankDomVO" property="bdAddedDate"/></td>
	    								</tr>
    								</logic:iterate>
    							</logic:present>
    						</tbody>
    					</table>
    				</div>
    			</div>
    		</div>
</html:form>
</body>
</html>
