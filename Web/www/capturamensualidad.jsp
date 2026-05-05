<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<table width="100%" style="height:100%"><tr><td align="center">
<html:form method="post" action="/factibilidad.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="clnId"/>
<html:hidden property="feaId"/>
<html:hidden property="folId"/>

<script type="text/javascript">
	function fcantDes(){
		alert("El total de la factibilidad debe ser igual al total de los conceptos");
	}
</script>

<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif"></td><td class="mtb"></td><td><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"></td><td class="mbg">
<table border="0" cellspacing="0"  width="980">


<logic:present name="cantidadesDesiguales">
<td><script type="text/javascript">fcantDes();</script></td>
</logic:present>

<logic:present name="busquedaCln" scope="session">
<tr><td>
        <table border="0" cellspacing="0" width="800">
		<tr><td class="tableTitle" colspan="4"><bean:message key="factibilidad.title"/></td></tr>
      <tr>
        <tr><td class="headerTable" align="right"><bean:message key="factibilidad.numcliente"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnId" name="busquedaCln" scope="session"/></td>
            <td class="headerTable" align="right"><bean:message key="factibilidad.telefono"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnTel" name="busquedaCln" scope="session"/></td>
        </tr>    
        <tr><td class="headerTable" align="right"><bean:message key="factibilidad.titular"/>:</td><td  width="35%" class="fieldDis" align="left"><bean:write property="clnName" name="busquedaCln" scope="session"/> <bean:write property="clnApPat" name="busquedaCln" scope="session" />  <bean:write property="clnApMat" name="busquedaCln" scope="session" /></td>
            <td class="headerTable" align="right"><bean:message key="factibilidad.telefono2"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnTel2" name="busquedaCln" scope="session"/></td>
        </tr>
        <tr><td class="headerTable" align="right"><bean:message key="factibilidad.curp"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnCURP" name="busquedaCln" scope="session"/></td>
            <td class="headerTable" align="right"><bean:message key="factibilidad.celular"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnTelcel" name="busquedaCln" scope="session"/></td>
        </tr>
        <tr><td class="headerTable" align="right"><bean:message key="factibilidad.rfc"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnRFC" name="busquedaCln" scope="session"/></td>
            <td class="headerTable" align="right"><bean:message key="factibilidad.email"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnEMail" name="busquedaCln" scope="session"/></td>
		</tr>
        <tr><td class="headerTable" align="right"><bean:message key="factibilidad.direccion"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnAddress" name="busquedaCln" scope="session"/></td>
            <td class="headerTable" align="right"><bean:message key="factibilidad.colonia"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="rznName" name="busquedaCln" scope="session"/></td>
		</tr>
		<logic:present name="total" scope="session">
        <tr>
			<td class="headerTable" align="right"><bean:message key="factibilidad.total"/>:</td><td width="35%"  class="fieldDis" align="left" id="totalConceptos"><bean:write name="total"/></td>
		</tr>
		</logic:present>
    </tr>
</table></td></tr>
   </logic:present>

</table>
<table border="0" cellspacing="0" width="980">	
<tr><td>
        <table border="0" cellspacing="0" width="800">
	     <tr><td class="headerTable" colspan="4" align="center"><bean:message key="servicios.capturamensualidad"/></td></tr> 	 
	<%--<tr><td class="headerTable" align="right"><bean:message key="servicios.titular"/>:</td>
		<td align="left" class="fieldDis"><bean:write name="busquedafactRow" property="clnApPat"/> <bean:write name="busquedafactRow" property="clnApMat"/> <bean:write name="busquedafactRow" property="clnName"/></td>
	</tr>--%>
	
	 <tr>
	 	<td nowrap width="25%"  align="right" class="headerTable"><bean:message key="servicios.enganche"/>:</td>
		<td width="25%" ><html:text onkeyup="fdeshabilitaCM(this.form)"  style="width:98%" styleClass="input"  property="enganche"/></td>
	 	<td width="25%" nowrap align="right" class="headerTable"><bean:message key="servicios.nummensualidad"/>:</td>
		<td width="25%"><html:text maxlength="3" onkeyup="fdeshabilitaR(this.form);fdeshabilitaCM(this.form);"  style="width:98%" styleClass="input" property="numMensualidad"/></td>
	 </tr>	
	 <tr><td class="headerTablesinfondo" colspan="4" align="right">
		<button  class="boton" onclick="fBtnGenFactibilidad(this.form,'<bean:write name="total"/>');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonejecutar1.gif" border="0" alt="Generar Factibilidad"/></button>
		<logic:present name="lista.monfec" scope="request"><button  name="botonRecalcular" class="boton" onclick="fBtnRecalcular(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img name="imgRec" src="img/botoncalculonuevo1.gif" border="0" alt="Recalcular"/></button></logic:present>
		<logic:notPresent name="lista.monfec" scope="request"><button name="botonRecalcular"  class="boton" onclick="fNogenera(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img name="imgRec" src="img/botoncalculonuevo1.gif" border="0" alt="Recalcular"/></button></logic:notPresent>
</td></tr>
</table></td></tr>
</table>
<!--aqui empiezan los resultados-->
<table cellspacing="4" cellpadding="0" width="980">
<tr valign="top"><td align="center" width="50%"><table border="0" width="800">
	<tr><td class="headerTable" align="center"><bean:message key="servicios.documento"/></td>		
		<td class="headerTable" align="center"><bean:message key="servicios.monmensual"/><br><bean:message key="servicios.pesos"/></td>
		<td class="headerTable" align="center"><bean:message key="servicios.fecha"/><br><bean:message key="servicios.formatofecha"/></td>
	</tr>
<%	int i=0;
%><logic:present name="lista.monfec" scope="request"><logic:iterate  id="elem" name="lista.monfec">	
<%	i++;
%>	<tr>
		<td align="center" Class="headerTable"><%=i%></td>
		<td align="right" ><input style="width:98%"  onkeyup="fdeshabilitaCM(this.form)" Class="input" align="right" type="text" name="monto<%=i%>" value="<bean:write name="elem" property="monto"/>"></td>
		<td align="right" >
			<input style="width:89%"  Class="input" align="right" type="text" name="fecha<%=i%>" value="<bean:write name="elem" property="fecha"/>" readonly="true" >
			<button onclick="displayCalendar(this.form.fecha<%=i%>, 'dd/mm/yyyy',this);return false;"><img src="img/iCal.png" /></button>
		</td>
	</tr>
</logic:iterate></logic:present>
<logic:present name="subtotal" scope="request">
	<tr valign="middle">
		<td  class="headerTable" align="right"><bean:message key="servicios.subtotal"/>:</td>
		<td colspan="2" align="right" ><input align="right" style="width:98%" readonly="true" Class="fieldDisSubtotal" name="subtotal" value="<bean:write name="subtotal"/>" ></td>
	</tr>
</logic:present>
<logic:present name="enganche" scope="request">
	<tr valign="middle">
		<td  class="headerTable" align="right"><bean:message key="servicios.enganche2"/>:</td>
		<td colspan="2" align="right" ><input align="right" style="width:98%" readonly="true" Class="fieldDisSubtotal" name="engancheD" value="<bean:write name="enganche"/>" ></td>
	</tr>
</logic:present>
<logic:present name="totalLista" scope="request">
	<tr valign="middle">
		<td  class="headerTable" align="right"><bean:message key="servicios.total"/>:</td>
		<td colspan="2" align="right" ><input align="right" style="width:98%" readonly="true" Class="fieldDisSubtotal" name="total" value="<bean:write name="totalLista"/>" ></td>
	</tr>
</logic:present>
<logic:present name="lista.monfec" scope="request">
<tr ><td class="headerTablesinfondo" colspan="4" align="right">
		<button name="btnGuardar"  class="boton" onclick="fBtnGuardar(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img name="imgBtnG" src="img/botonguardar1.gif" border="0" alt="Guardar"/></button>
</td></tr>
</logic:present>
<logic:notPresent name="lista.monfec" scope="request">
<tr><td class="headerTablesinfondo" colspan="4" align="right">
		<button disabled="true" name="btnGuardar"  class="boton"><img name="imgBtnG" src="img/botonguardar3.gif" border="0" alt=""/></button>
</td></tr>
</logic:notPresent>

</table></td></tr>
</table>
</td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif"></td><td class="mbb"></td><td><img border="0" src="img/br.gif"></td></tr></table>
<!--aqui terminan los resultados-->
</html:form>
</td></tr></table>
