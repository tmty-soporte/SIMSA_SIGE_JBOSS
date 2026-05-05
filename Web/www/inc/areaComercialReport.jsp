 <%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>   
	<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
    <script language="javaScript" src="js/areaComercialReport.js" type="text/javascript"></script>
	<script language="javaScript" type="text/javascript">
	function fLoad(){
	
<logic:notPresent name="deshabilitacampos" scope="request">
fHabilitaCombos(document.forms[0])
fSeleccionAutomatica(document.forms[0])
</logic:notPresent>
}
</script>