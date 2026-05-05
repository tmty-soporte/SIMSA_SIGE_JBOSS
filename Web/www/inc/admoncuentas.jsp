<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/admoncuentas.js" type="text/javascript"></script>
<script language="javaScript" src="js/calendar.js" type="text/javascript"></script>
<script language="javaScript" type="text/javascript">
<logic:present name="AdmonCuentas.medidorasignado">alert("<bean:write name="AdmonCuentas.medidorasignado"/>");</logic:present>
function fOnLoad(){
<logic:present name="AdmonCuentas.userIdAsignadoUser">fCuentaAsignada("<bean:write name="AdmonCuentas.userIdAsignadoUser"/>",<bean:write name="AdmonCuentas.userIdAsignadoAcc"/>);</logic:present>
<logic:present name="empleadoInexistente">fEmpleadoInexistente("<bean:write name="empleadoInexistente"/>");</logic:present>
<logic:present name="AdmonCuentas.accIdInexistente">fCuentaInexistente("<bean:write name="AdmonCuentas.accIdInexistente"/>");</logic:present>


<logic:notPresent name="deshabilitacampos" scope="request">
fHabilitaCombos(document.forms[0])
fDeshabilitaLocalizacion(document.forms[0])
</logic:notPresent>
}
</script>