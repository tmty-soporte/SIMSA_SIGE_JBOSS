<%@ page contentType="text/html;charset=UTF-8" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!-- taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<html:form method="post" action="/dashboard.do" styleId="dashboard">
	<html:hidden property="axn"/>
	<html:hidden property="j2p"/>
	<html:hidden property="pgs"/>
	<html:hidden property="info"/>

	<div>
   		<%@ include file = "/common/sidebarMenuDash.jsp" %>
	</div>
	
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center">
			<strong><bean:message key="dashboard.title"/></strong>
		</h2>
	</div> 

    <div class="contenedor">
        <div class="contenedor-dashboards-index">
			<%@ include file = "/common/itemMenuDash.jsp" %>  
		</div>
	</div> 
</html:form>