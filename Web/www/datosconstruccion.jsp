<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<!--aqui terminan los taglibs requeridos -->

<table width="100%" style="height:100%" border="0"><tr><td align="center">
<html:form method="post" action="/factibilidad.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>


<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">
<!--Tabla que muestra los datos de cliente-->
<table border="0" cellspacing="0" width="980">


    <tr><td>
        <table border="0" cellspacing="0" width="800">
            <tr><td class="tableTitle" colspan="4"><bean:message key="factibilidad.title"/></td></tr>
               <logic:notPresent name="busquedaCln" scope="session">
                    <jsp:useBean id="busquedaCln" class="com.tecmty.db.bean.ClientsVO" scope="session"/>
                </logic:notPresent>

 
<logic:present name="busquedaCln" scope="session">
	<td colspan="2"><table border="0" width="100%">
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
    </tr>
	</table></td>
   </logic:present>
   
<tr><td colspan="4">&nbsp;</td></tr>
<tr valign="top"> 
    <td align="right" width="50%"  ><table border="0" width="100%">
        
          
          <tr>
			  <td width="31%" class="headerTable" align="right"><bean:message key="factibilidad.fraccionamiento"/></td>
			  <td align="left" width="69%"><html:select style="width:100%"  styleClass="input" property="fraccionamiento"><html:options collection="lotes.FRACCIONAMIENTOALTA" property="nbhdId" labelProperty="nbhdName" /></html:select></td>
		  </tr>
        <tr> 
            <td  width="31%" align="right" class="headerTable"><bean:message key="factibilidad.tipoobra"/>:</td>
			<td  align="left" width="69%"><html:select styleClass="input" property="tipoObra" style="width:100%"><html:options collection="WORKTYPESALTA" property="key" labelProperty="value"/></html:select></td>
        </tr>
        <tr> 
          <td  width="31%" align="right" class="headerTable"><bean:message key="factibilidad.ubicacionobra"/>:</td>
          <td  width="69%" align="left" ><html:text style="width:99%" styleClass="input" property="ubicacionObra" maxlength="500"/></td>
        </tr>
        <tr> 
          <td nowrap width="31%" align="right" class="headerTable"><bean:message key="factibilidad.descripcionobra"/>:</td>
          <td  width="69%" align="left" ><html:text style="width:99%" styleClass="input" property="descripcionObra" maxlength="100"/></td>
        </tr>
          <tr>
			  <td width="31%" class="headerTable" align="right"><bean:message key="factibilidad.constructor"/></td>
			  <td align="left" width="69%"><html:select style="width:100%"  styleClass="input" property="constructor"><html:options collection="TIPOBUILDERSALTA" property="key" labelProperty="value" /></html:select></td>
		  </tr>
        <tr> 
          <td nowrap width="31%" align="right" class="headerTable"><bean:message key="factibilidad.condicionespago"/>:</td>
          <td  width="69%" align="left" ><html:text style="width:99%" styleClass="input" property="condicionespago" maxlength="500"/></td>
        </tr>
		</table>
	</td>
    <td align="right" width="50%"  ><table border="0" width="100%">
        <tr>
          <td nowrap width="31%" align="right" class="headerTable"><bean:message key="factibilidad.superficieterreno"/>:</td>
          <td width="69%" align="left" ><html:text style="width:98%" styleClass="input" property="superficieTerreno" maxlength ="36" /></td>
        </tr>
        <tr> 
          <td nowrap width="31%" align="right" class="headerTable"><bean:message key="factibilidad.metrosconstruir"/>:</td>
          <td width="69%" align="left" ><html:text style="width:98%" styleClass="input" property="metrosConstruir" maxlength ="36"/></td>
        </tr>
        <tr> 
          <td width="31%" align="right" class="headerTable"><bean:message key="factibilidad.totallotes"/>:</td>
		  <td width="69%"  align="left" ><html:text style="width:98%" styleClass="input" property="totalLotes" maxlength = "18"/></td>
        </tr>
        <tr> 
          <td width="31%" align="right" class="headerTable"><bean:message key="factibilidad.totalviviendas"/>:</td>
          <td width="69%" align="left" ><html:text style="width:98%" styleClass="input" property="totalViviendas" maxlength = "18"/></td>
        </tr>
        <tr> 
          <td nowrap width="31%" align="right" class="headerTable"><bean:message key="factibilidad.manzana"/>:</td>
          <td  width="69%" align="left" ><html:text style="width:98%" styleClass="input" property="manzana" maxlength="100"/></td>
        </tr>
        <tr> 
          <td nowrap width="31%" align="right" class="headerTable"><bean:message key="factibilidad.interes"/>:</td>
          <td  width="69%" align="left" ><html:text style="width:98%" styleClass="input" property="interes" maxlength="3"/></td>
        <tr>
        <tr>
          <td colspan="2" align="center" class="headerTable"><html:checkbox  property="requisito" value="1"/><bean:message key="factibilidad.cumpleconrequisitos"/></td>
        </tr>
		</table>
	</td>
	        <tr> 
          <td nowrap colspan="2" align="center" class="headerTable"><bean:message key="factibilidad.lotesincluidos"/></td>
        </tr>
		<tr>
			<td colspan="2" align="left" ><html:text style="width:99.5%" styleClass="input" property="lotesIncluidos" maxlength ="4000"/></td>
		</tr>
	<tr>
		<td colspan="4" align="right">
			<button name="botonGuardar" class="boton" onclick="fBtnValConFac(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img name="imgBtn" src="img/botonultimo1.gif" border="0" alt="Siguiente"></button>
		</td>
	</tr>
	
</tr>
</table>
   </td>
  </tr>
</table>


<!--Aqui Termina Tabla que muestra los datos de cliente-->
</td>
	<td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr>
</table>
</html:form>
</table>
