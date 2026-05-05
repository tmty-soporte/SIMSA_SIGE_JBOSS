<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"
         import="java.io.CharArrayWriter, java.io.PrintWriter"%>
<html>
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         
    <meta http-equiv="X-UA-Compatible" content="IE=7.5">
    <title>error</title>
  </head>
  <body>Ocurrió un error:<br/><pre>
<%	Exception e = (Exception)request.getAttribute("error");
	if (e != null) { 
		out.println(e.getMessage());
		CharArrayWriter charArrayWriter = new CharArrayWriter(); 
		PrintWriter printWriter = new PrintWriter(charArrayWriter, true); 
		e.printStackTrace(printWriter); 
		out.println(charArrayWriter.toString()); 
	} 
%></pre></body>
</html>