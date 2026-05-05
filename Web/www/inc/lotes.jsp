<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/lotes.js" type="text/javascript"></script>
<script language="javaScript" type="text/javascript">
function fLoad(){
<logic:present name="estadoLote" scope="request">fAlerta();</logic:present>
} 
<logic:present name="lotes.loteexistente" scope="request">alert('<bean:write name="lotes.loteexistente"/>');</logic:present>
</script>