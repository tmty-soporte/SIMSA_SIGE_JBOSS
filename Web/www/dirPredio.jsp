<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->
<table width="100%" style="height:100%" border="0"><tr><td align="center">
<html:form method="post" action="/servicios.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="numcliente"/>
<html:hidden property="direccionFiscal"/>

<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">
<!--Tabla que muestra los datos de cliente-->
<table border="0" cellspacing="0" width="980">
        <logic:present name="busquedaAccountInactiva" scope="request"> 
        <script type="text/javascript">
        alert('<bean:write name="busquedaAccountInactiva"/>');
        </script>
        </logic:present>
<tr><td>
 <table border="0" cellspacing="0" width="680">
  <tr><td class="tableTitle" colspan="8"><bean:message key="servicios.tituloAltaContrato"/></td></tr>
    <logic:present name="busquedaCln" scope="session">
      <tr> 
        <tr><td class="headerTable" align="right"><bean:message key="servicios.numcliente"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnId" name="busquedaCln" scope="session" /></td>
            <td class="headerTable" align="right"><bean:message key="servicios.telefono"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnTel" name="busquedaCln" scope="session"/></td>
        </tr>    
        <tr><td class="headerTable" align="right"><bean:message key="servicios.nombre"/>:</td><td  width="35%" class="fieldDis" align="left"><bean:write property="clnName" name="busquedaCln" scope="session"/> <bean:write property="clnApPat" name="busquedaCln" scope="session" />  <bean:write property="clnApMat" name="busquedaCln" scope="session" /></td>
            <td class="headerTable" align="right"><bean:message key="servicios.telefono2"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnTel2" name="busquedaCln" scope="session"/></td>
        </tr>
        <tr><td class="headerTable" align="right"><bean:message key="servicios.curp"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnCURP" name="busquedaCln" scope="session"/></td>
            <td class="headerTable" align="right"><bean:message key="servicios.celular"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnTelcel" name="busquedaCln" scope="session"/></td>
        </tr>
        <tr><td class="headerTable" align="right"><bean:message key="servicios.rfc"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnRFC" name="busquedaCln" scope="session"/></td>
            <td class="headerTable" align="right"><bean:message key="servicios.email"/>:</td><td width="35%"  class="fieldDis" align="left"><bean:write property="clnEMail" name="busquedaCln" scope="session"/></td>
    </tr>
   </logic:present>
  <tr><td height=20 colspan="4"></td></tr>
 </table></td></tr>
</table>
<!--Termina la Tabla que muestra los datos de cliente-->
<table width="680" border="0">
  <tr><td class="headerTable" align="left" colspan="4"><bean:message  key="servicios.direccionfiscal"/></td></tr>
  <tr><td><html:checkbox onclick="actDireccion(this.form)" property="cmbDirFis"/></td><td align="left" colspan="3" id="dirfis"><html:text disabled="true" onblur="cambiarMayuscula('clnDirFis');"  maxlength="50" styleClass="input" style="width:99%" property="clnDirFis"/></td>
  </tr>
  <tr><td class="headerTable" align="left" colspan="4"><bean:message key="servicios.direccionentrega"/></td></tr>
  <tr><td><html:checkbox onclick="actDirEnvio(this.form)" property="cmbDirEnt"/></td>
      <td align="left"><html:text styleClass="inputDis" readonly="true" property="cuenta" onkeypress="return fBtnValBuscarCuentaDirEntrega(this.form,this.name);" style="width:8.85em; "/>         
        <button class="boton" name="botonBuscar" onclick="fBtnEncuentraCuentaDirEntrega(document.forms[0],this.name);" 
                                                      onmouseover="fActivo(this.firstChild);" 
                                                       onmouseout="fInactivo(this.firstChild);">
            <img name="imgBtn" src="img/botonencontrar1.gif" border="0" alt="Encontrar">
        </button>
  <logic:present name="busquedaAccount" scope="request">
   <td width="40%" class="headerTable" align="left"><bean:message key="servicios.direccionentrega"/></td> <td width="60%"  class="fieldDis" align="left"><bean:write  property="accDA" name="busquedaAccount" scope="request"/>  
  </logic:present>       
    </td></tr>             
    <!--boton de guardar-->
 <tr><td colspan="8" align="right"><logic:present name="busquedaCln" scope="session">
     <button name="botonGuardar" class="boton" onclick="saveDirPredio(this.form);" 
                                              onmouseover="fActivo(this.firstChild);" 
                                              onmouseout="fInactivo(this.firstChild);">
        <img name="imgBtn" src="img/botonultimo1.gif" border="0" alt="Siguiente">
     </button>

   </logic:present>
  </td>
 </tr><!--boton de guardar-->
</table>
	<td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr>
</table><!--aqui terminan los filtros-->
</html:form>
</table>