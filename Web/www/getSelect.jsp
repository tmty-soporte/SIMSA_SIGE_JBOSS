<%@ page import="java.util.List"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>iframe oculto</title>
<script language="JavaScript">
var arrOpciones = Array(<%
	List lTab = (List)request.getAttribute("getSelect.combo");
	String sIdx = (String)request.getAttribute("getSelect.idx");
	String sDsc = (String)request.getAttribute("getSelect.dsc");
	StringBuffer bs = new StringBuffer(" ");
	for(Iterator i = lTab.iterator();i.hasNext();){
		HashMap htTmp = (HashMap)i.next();
		String    sDsc1 = ((String)htTmp.get(sDsc)).replaceAll("\"","\\\\\"");
		String    sIdx1 = ((String)htTmp.get(sIdx)).replaceAll("\"","\\\\\"");
		bs.append("\n	Array(\"" + sDsc1 + "\",\"" + sIdx1 + "\"),");
	}
	out.print(bs.substring(0,bs.length()-1));
%>
);
function fOnLoad(){if(parent!=self) parent.fSetOptions(arrOpciones,"<%=request.getParameter("trg")%>");}
</script>
</head>
<body onload="fOnLoad()"></body>
</html>
