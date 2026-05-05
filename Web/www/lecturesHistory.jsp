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
<title><bean:message key="lectures.historial"/></title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
<script language="javaScript" src="js/general.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/lectures.js" type="text/javascript"></script>
</head>
<body onload="fOnLoad()" background="img/fondoPopUp_2.gif">
<!--aqui empieza el contenido de la pagina-->
<table align="center">
<tr>
<td align="left">
<html:form method="post" action="/lecturesValidate.do">
<html:hidden property="axn"/>
<html:hidden property="cuenta"/>
<logic:notPresent name="historial" scope="request">
           <jsp:useBean id="historial" class="com.tecmty.db.bean.LecturesVO" scope="request"/>
            </logic:notPresent>

<!--aqui empiezan los campos-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table cellspacing="0">

          <tr>
                <td class="headerTable" align="right">
                  <bean:message key="lectures.subsistema"/>
                  :
                </td>
               <td align="left" class="fieldDis">
                 <bean:write name="historial"
                                        property="subId"/>               
            </td>
                <td class="headerTable" align="right">
                  <bean:message key="lectures.sector"/>
                  :
                </td>
               <td align="left" class="fieldDis">
                <bean:write name="historial"
                                        property="secId"/>      
            </td>
              </tr>
             
            </table>
<table cellspacing="4" cellpadding="0" width="700">
<tr>
<td>  
<table>
           <tr> 
            <td class="headerTable" align="right">
                <bean:message key="lectures.cuenta"/> :
            </td>
            <td align="left" class="fieldDis">
                <bean:write name="historial"
                                        property="accId"/>
             </td>
             </tr>
             </table>
</td>
</tr>
<tr><td>  
<table>
           <tr> 
              <td class="headerTable" align="right">
                <bean:message key="lectures.promedioActual"/> :
            </td>
            <td align="left" class="fieldDis">
                <bean:write name="historial"
                                        property="promedioActual"/>
             </td>
              <td class="headerTable" align="right">
                <bean:message key="lectures.promedioSimulado"/> :
            </td>
            <td align="left" class="fieldDis">
                <bean:write name="historial"
                                        property="promedioSimulado"/>
             </td>
             </tr>
             </table>
</td></tr>
              <tr>
                <td colspan="2">
                  <!--aqui empieza el grid de resultados-->
                  <table border="0" cellspacing="1" width="100%">
                      
                           <tr class="headerGrid">
                          <td align="center"></td>
                          <td align="center">Actual</td>
                          <td align="center">Anterior</td>
                          <td align="center">Anterior</td>
                          <td align="center">Anterior</td>
                          <td align="center">Anterior</td>
                          <td align="center">Anterior</td>
                          
                      </tr> 
                      
                      
                       <tr>
                          <td class="headerGrid" width="15%" align="right">
                        <bean:message key="lectures.lectura"/>:
                      </td>
                          <td class="fieldDis" align="center" width="15%">
                           <bean:write name="historial" property="lectLecture"/> 
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="lectLecture2"/> 
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="lectLecture3"/> 
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="lectLecture4"/> 
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="lectLecture5"/> 
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="lectLecture6"/> 
                          </td>
                      </tr>   
                      <tr>
                          <td class="headerGrid" align="right">
                          <bean:message key="lectures.consumo"/>:
                          </td>
                          <td class="fieldDis" align="center" width="15%">
                           <bean:write name="historial" property="lectConsumption"/> 
                          </td>
                          <td class="fieldDis" align="center">
                           <bean:write name="historial" property="lectConsumption2"/> 
                          </td>
                          <td class="fieldDis" align="center">
                           <bean:write name="historial" property="lectConsumption3"/> 
                          </td>
                          <td class="fieldDis" align="center">
                           <bean:write name="historial" property="lectConsumption4"/> 
                          </td>
                          <td class="fieldDis" align="center">
                           <bean:write name="historial" property="lectConsumption5"/> 
                          </td>
                          <td class="fieldDis" align="center">
                           <bean:write name="historial" property="lectConsumption6"/> 
                          </td>
                      </tr>
                      <tr>
                      <td class="headerGrid" align="right">
                        <bean:message key="lectures.anomalia"/>:
                      </td>
                          <td class="fieldDis" align="center" width="15%">
                          <bean:write name="historial" property="anmDescription"/>
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="anmDescription2"/>
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="anmDescription3"/>
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="anmDescription4"/>
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="anmDescription5"/>
                          </td>
                          <td class="fieldDis" align="center">
                          <bean:write name="historial" property="anmDescription6"/>
                          </td>
                      </tr>
                </table>     
                  <!--aqui termina el grid de resultados-->
                </td>
              </tr>
                 
            </table>
<td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los campos-->		
</html:form>
</td>
	</tr></table>
<!--aqui termina el contenido de la pagina-->
</body>
</html>