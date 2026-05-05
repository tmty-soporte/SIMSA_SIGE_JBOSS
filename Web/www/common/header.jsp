<%-- <%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="javax.servlet.http.HttpServletRequest"%>
<%@ page import="com.tecmty.util.ComboBean"%>
<%@ page import="com.tecmty.db.DataAccessObject"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.db.bean.ConnectorVO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%
     String title = "";
     if(session.getAttribute("applicationTitle") != null){
         title = (String)session.getAttribute("applicationTitle");
     }else{
        String GET_TITLE_APPLICATION = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
        List lParams = new ArrayList();
        lParams.add(new String(Constants.TITLE_HEADER));
        List lTmp = DataAccessObject.select(GET_TITLE_APPLICATION, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            title = ((String)(hmRow).get("VALUE"))==null?"":((String)(hmRow).get("VALUE"));           
        } 
        session.setAttribute("applicationTitle",title); 
     }     
%>
	<table class="title" border="0" cellspacing="0" cellpadding="0" align="center"><tr>
        <td id="logo-empresa-primero" width="30%" nowrap height="56" align="left">
            <img src="img/logoEmpresaTecno.png" alt="" border="0">
        </td>
        <td width="40%" align="center"><%=title%></td>
        <td width="30%" align="right"><img src="img/logoEmpresa.png" alt="" border="0"></td>
	</tr></table>
	<table class="title2" border="0" cellspacing="3" cellpadding="0" align="center"><tr>
                <td nowrap valign="top"  height="28" id="Usuario_bienvenida"><bean:message key="header.bienvenido"/> <b><bean:write name="session.userName" /></b></td>
                <td nowrap valign="top" align="right" id="Fecha_Reloj"></td>
	</tr></table> --%>
	
<%-- 	<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="javax.servlet.http.HttpServletRequest"%>
<%@ page import="com.tecmty.util.ComboBean"%>
<%@ page import="com.tecmty.db.DataAccessObject"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.db.bean.ConnectorVO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%
     String title = "";
     if(session.getAttribute("applicationTitle") != null){
         title = (String)session.getAttribute("applicationTitle");
     }else{
        String GET_TITLE_APPLICATION = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
        List lParams = new ArrayList();
        lParams.add(new String(Constants.TITLE_HEADER));
        List lTmp = DataAccessObject.select(GET_TITLE_APPLICATION, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            title = ((String)(hmRow).get("VALUE"))==null?"":((String)(hmRow).get("VALUE"));           
        } 
        session.setAttribute("applicationTitle",title); 
     }     
%>
		<header id="main-header">
			<div id="header-logo">
				<img src="img/logoEmpresaTecno.png">
			</div>
			<div id="remaining-header">
				<div id="title-section">
					<div style="flex: 1;">
						<h6 style="margin: 0px 0px -5px; font-weight: 600; color: rgb(77, 183, 5);">
							SIGA
						</h6>
						<span style="margin: 0px; color: rgb(75, 75, 75); font-size: 15px;">
							<%= title %>
						</span>
					</div>
					<div>
						<a href="#" id="user-options" >Nombre de usuario</a>
					</div>
				</div>
				<nav id="desktop-nav">
					<ul id="navbar">
					</ul>
					
				</nav>
		</header> --%>
<%-- <%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>	
<%@ page import="com.tecmty.Constants"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="javax.servlet.http.HttpServletRequest"%>
<%@ page import="com.tecmty.util.ComboBean"%>
<%@ page import="com.tecmty.db.DataAccessObject"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.db.bean.ConnectorVO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%
     String title = "";
     if(session.getAttribute("applicationTitle") != null){
         title = (String)session.getAttribute("applicationTitle");
     }else{
        String GET_TITLE_APPLICATION = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
        List lParams = new ArrayList();
        lParams.add(new String(Constants.TITLE_HEADER));
        List lTmp = DataAccessObject.select(GET_TITLE_APPLICATION, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            title = ((String)(hmRow).get("VALUE"))==null?"":((String)(hmRow).get("VALUE"));           
        } 
        session.setAttribute("applicationTitle",title); 
     }     
%> 	 
	 <div class="row">
		<div class= "col-xs-4 col-centered" >
                <div nowrap valign="top" align="center"  height="28" id="Usuario_bienvenida"><s:text name="header.bienvenido"/> <b><%= session.getAttribute("session.userName") %></b></div>
          </div>
          <!-- <div class= "col-xs-3">
                <div nowrap valign="top" align="right" id="Fecha_Reloj"></div>
		</div> -->
	</div> 
	
	<div class="container">
				<div class="row">
					<div class="col-xs-4 col-md-4">
						<img src="img/logoEmpresaTecno.png" class="img-responsive" align="left">
					</div>
					<div class="col-xs-4 col-md-4">
						<div style="flex: 1;-webkit-flex: 1;-ms-flex:auto;">							
							<span style="margin: 0px">
								<%= title %>
							</span>
						</div>
					</div>
					<div class="col-xs-4 col-md-4">
						<img  src="img/logoEmpresa.png" class="img-responsive" align="right">
					</div>
				</div>
			</div>
 --%>
<%@ page contentType="text/html;charset=windows-1252" errorPage="/www/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="javax.servlet.http.HttpServletRequest"%>
<%@ page import="com.tecmty.util.ComboBean"%>
<%@ page import="com.tecmty.db.DataAccessObject"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.db.bean.ConnectorVO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%
     String title = "";
     if(session.getAttribute("applicationTitle") != null){
         title = (String)session.getAttribute("applicationTitle");
     }else{
        String GET_TITLE_APPLICATION = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
        List lParams = new ArrayList();
        lParams.add(new String(Constants.TITLE_HEADER));
        List lTmp = DataAccessObject.select(GET_TITLE_APPLICATION, lParams, null, new ConnectorVO());
        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            title = ((String)(hmRow).get("VALUE"))==null?"":((String)(hmRow).get("VALUE"));           
        } 
        session.setAttribute("applicationTitle",title); 
     }     
%>
	<%-- <table class="title" border="0" cellspacing="0" cellpadding="0" align="center"><tr>
        <td id="logo-empresa-primero" width="30%" nowrap height="56" align="left">
            
        </td>
        <td width="40%" align="center"><%=title%></td>
        <td width="30%" align="right"></td>
	</tr></table> --%>
	<table class="title2" border="0" cellspacing="3" cellpadding="0" align="center"><tr>
                <%-- <td nowrap valign="top"  height="28" id="Usuario_bienvenida"><s:text name="header.bienvenido"/> <b><%= session.getAttribute("session.userName") %></b></td>
                <td nowrap valign="top" align="right" id="Fecha_Reloj"></td> --%>
	</tr></table>