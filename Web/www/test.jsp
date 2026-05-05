<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%--@ page contentType="text/html;charset=windows-1252" isELIgnored="true"--%>
<%@ page contentType="text/html;charset=windows-1252" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c"%>
<%--@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt"--%>
<%
/*
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix="fmt"% >
<%@ taglib uri="http://java.sun.com/jstl/sql" prefix="sql"% >
<%@ taglib uri="http://java.sun.com/jstl/xml" prefix="x"% >

<%@ taglib uri="http://java.sun.com/jstl/core_rt" prefix="c_rt"% >
<%@ taglib uri="http://java.sun.com/jstl/fmt_rt" prefix="fmt_rt"% >
<%@ taglib uri="http://java.sun.com/jstl/sql_rt" prefix="sql_rt"% >
<%@ taglib uri="http://java.sun.com/jstl/xml_rt" prefix="x_rt"% >

<%@ taglib uri="http://jakarta.apache.org/taglibs/standard/permittedTaglibs" prefix="permittedTaglibs"% >
<%@ taglib uri="http://jakarta.apache.org/taglibs/standard/scriptfree" prefix="scriptfree"% >
*/
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         <meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title>test</title>
</head>
<body>
<c:out value="${pageContext.request.remoteHost}"/>
<c:out value="${param.val}"/>
</body>
</html>