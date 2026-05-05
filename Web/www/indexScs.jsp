<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--<table align="center" border="0" width="1000"><tr><td align="center" height="450">

<html:errors property="mensajeDeError"/>&nbsp;

</td></tr></table>
<logic:present name="error" scope="request">
    <script type="text/javascript">
        alert('<bean:write name="error"/>');
    </script>
</logic:present>-->
<table align="center" border="0" width="1000"><tr><td align="center" height="400">
<html:errors  property="mensajeDeError"/><br>
<table align="center" border="0" width="1000" >
        <logic:present name="axnInvalidate" scope="request">
            <logic:equal name="axnInvalidate" scope="request" value="OK">
                <tr><td colspan="2"><center><button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="window.history.back();"><img src="img/botonsalir1.gif" border="0" alt="Regresar" title="Regresar"></button></td></tr>
                <br>
            </logic:equal>
        </logic:present>
</table>