<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/certnoadeudo.js" type="text/javascript"></script>
<script language="javaScript" src="js/calendar.js" type="text/javascript"></script>
<script language="javaScript" type="text/javascript">
function fLoad(){
<logic:present name="alerta" scope="request">fAlerta("<bean:write name="alerta"/>");</logic:present>
<logic:present name="debeSaldo" >fdebeSaldo("<bean:write name="debeSaldo"/>");</logic:present>
<logic:present name="tieneAnomalia">ftieneAnomalia("<bean:write name="tieneAnomalia"/>");</logic:present>
<logic:present name="CNA.cuentaInexistente">fcuentaInexistente(<bean:write name="CNA.cuentaInexistente"/>);</logic:present>

}
</script>
