<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/factibilidad.js" type="text/javascript"></script>
<script language="javaScript" src="js/calendar.js" type="text/javascript"></script>
<script language="javaScript" type="text/javascript">
function fLoad(){
<logic:present name="Factibilidad.folio">fcargoAplicadoFolio(<bean:write name="Factibilidad.folio"/>);</logic:present>
<logic:present name="Factibilidad.error">fError('<bean:write name="Factibilidad.error"/>');</logic:present>
}
</script>