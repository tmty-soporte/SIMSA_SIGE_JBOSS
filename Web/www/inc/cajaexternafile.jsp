 <%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<script language="javaScript" src="js/cajaexternafile.js" type="text/javascript"></script>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" type="text/javascript">
function fLoad(){
 <logic:present name="fileFound">fFileFounded('<bean:write name="fileFound"/>');</logic:present>
 <logic:present name="fileSuccess">fFileSuccess('<bean:write name="fileSuccess"/>');</logic:present>
 <logic:present name="errorCreateFile">fErrorCreateFile('<bean:write name="errorCreateFile"/>');</logic:present>
 <logic:present name="cuentaRepetida">fCuentaRepetida('<bean:write name="cuentaRepetida"/>');</logic:present>
}
</script>