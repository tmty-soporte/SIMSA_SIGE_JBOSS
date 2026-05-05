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
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         <meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title><bean:message key="anomalias.title"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
</head>
<body onload="fOnLoad()" >
<!--aqui empieza el contenido de la pagina-->
<table width="380" style="height:320" align="center">
<tr><td align="center">
<html:form method="post" action="/catColonias.do">
<html:hidden property="axn"/>
<html:hidden property="rznId4e"/>

<!--aqui empiezan los campos-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="1" align="center">
	<tr><td class="headerTable" colspan="2">Colonias</td></tr>
     
       <logic:present name="nombrecolonia" scope="request">             
         <tr> 
          <td align="right" class="headerTable" ><bean:message key="colonia.nombreColonia"/>:</td>
          <td align="left" class="fieldDis"><bean:write name="nombrecolonia"/></td>
        </tr>
       </logic:present>  
      
      
        <tr>
                <td colspan="2">

                  <!--aqui empieza el grid de resultados-->
                  <table border="0" cellspacing="1">
                  <tr class="headerGrid">
                      <th>
                        <input type="checkbox" name="cbAll"
                               onclick="fCheckAll(this.form.elements,this.checked)"/>
                      </th>
                      <th>
                        <bean:message key="colonia.subsistema"/>
                      </th>
                      <th>
                        <bean:message key="colonia.sector"/>
                      </th>
                    </tr>
            <%boolean toogle = false;%>
                    <logic:present name="subsec" scope="request">
                      <logic:iterate name="subsec" id="subxSec" type="com.tecmty.db.bean.CatSectorxResidentialZoneVO">
                        <%	toogle = !toogle;%>
                        <tr align="center" class="tableResults<%=toogle?0:1%>">
                          <td>
                          <html:multibox property="cbId"  onclick="checkIt(this.form.cbAll,this.checked);">
                         <bean:write name="subxSec" property="pk"/></html:multibox>
                          </td>
                     <td>
                            <bean:write name="subxSec" property="subName"/>
                          </td>
                      
                          <td>
                            <bean:write name="subxSec" property="secName"/>
                          </td>
                        </tr>
                      </logic:iterate>
                    </logic:present>
                    <logic:notPresent name="subsec" scope="request">
                      <tr align="center" class="tableResults0">
                        <td colspan="7" class="error" align="center">SIN DATOS</td>
                      </tr>
                    </logic:notPresent>
 </table>
                  <!--aqui termina el grid de resultados-->
                </td>
              </tr>

<tr>
<td colspan="2" align="right">

<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAsignasxs(this.form);"><img src="img/botonguardar1.gif" border="0" alt="Guardar"></button>
<button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnCancelar(this.form);"><img src="img/botoncancelar1.gif" border="0" alt="Cancelar"></button>
</td>
</tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los campos-->
</html:form>
</td></tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>
<!--INDNJC :D-->