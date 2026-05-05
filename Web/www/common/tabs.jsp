<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Iterator"%>
<%@ page contentType="text/html;charset=windows-1252"%>
<%	StringBuffer sbMenu = new StringBuffer("");
	String sTmp = "";
	UserSession user = (UserSession)session.getAttribute("session.user");
	if(user != null)
		for(Iterator i = user.getMenu().iterator();i.hasNext();){
			HashMap htTmp = (HashMap)i.next();
			String sMenu = (String)htTmp.get("MOD_NAME");
			if(!sTmp.equals(sMenu)){
				if(!"".equals(sTmp)) sbMenu.append("</h2></div>");
				sbMenu.append("<div class='tabbertab'><h2><a href=\"#\" onclick=\"return false;\">").append(sMenu).append("</a></b>");
				sTmp = sMenu;
			}
			/*sbMenu.append("<li><a href=\"").append((String)htTmp.get("SCR_NAME")).append("\">");
			sbMenu.append((String)htTmp.get("SCR_TITLE")).append("</a></li>");*/
		}
	if(sbMenu.length()!=0) sbMenu.append("</h2><h3><a href=\"#\" onclick=\"return false;\">XXX</a></b></h3></div>");
%>	

<div align="left"  class="tabber">
 <%=sbMenu.toString()%> 
</div>
<div align="left"  class="tabber">
 <%=sbMenu.toString()%> 
</div>
