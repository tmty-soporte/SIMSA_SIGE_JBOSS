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

<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">

<table border="0" cellspacing="0" width="980">
<tr>
     <td><!-- Tabla que muestra los datos de cliente-->
         <table border="0" cellspacing="0" width="730">
            <tr>
              <td class="tableTitle" colspan="8"><bean:message key="servicios.tituloAltaContrato"/></td>
            </tr>
                <logic:present name="busquedaCln" scope="session">
                  <tr> 
                    <tr><td class="headerTable" align="right"><bean:message key="servicios.numcliente"/>:</td><td width="35%"  class="fieldDis" align="left" id="clnid"><bean:write property="clnId" name="busquedaCln" scope="session" /></td>
                        <td class="headerTable" align="right"><bean:message key="servicios.telefono"/>:</td>  <td width="35%"  class="fieldDis" align="left"><bean:write property="clnTel" name="busquedaCln" scope="session"/></td>
                    </tr>    
                    <tr><td class="headerTable" align="right"><bean:message key="servicios.nombre"/>:</td>    <td width="35%" class="fieldDis" align="left"><bean:write property="clnName" name="busquedaCln" scope="session"/> <bean:write property="clnApPat" name="busquedaCln" scope="session" />  <bean:write property="clnApMat" name="busquedaCln" scope="session" /></td>
                        <td class="headerTable" align="right"><bean:message key="servicios.telefono2"/>:</td> <td width="35%" class="fieldDis" align="left"><bean:write property="clnTel2" name="busquedaCln" scope="session"/></td>
                    </tr>
                    <tr><td class="headerTable" align="right"><bean:message key="servicios.curp"/>:</td>      <td width="35%" class="fieldDis" align="left"><bean:write property="clnCURP" name="busquedaCln" scope="session"/></td>
                        <td class="headerTable" align="right"><bean:message key="servicios.celular"/>:</td>   <td width="35%" class="fieldDis" align="left"><bean:write property="clnTelcel" name="busquedaCln" scope="session"/></td>
                    </tr>
                    <tr><td class="headerTable" align="right"><bean:message key="servicios.rfc"/>:</td>       <td width="35%" class="fieldDis" align="left"><bean:write property="clnRFC" name="busquedaCln" scope="session"/></td>
                        <td class="headerTable" align="right"><bean:message key="servicios.email"/>:</td>     <td class="fieldDis" align="left"><bean:write property="clnEMail" name="busquedaCln" scope="session"/></td>
                    </tr>
                </tr> </logic:present>
              <tr><td height=20 colspan="4"></td></tr>
             </table>
        </td>
    </tr>
</table>
<!--Aqui Termina Tabla que muestra los datos de cliente-->

<!--Aqui empieza el grid de resultados-->
<table border="0" cellspacing="1" width="730">
        <tr>
          <td class="tableTitle" colspan="8" ><bean:message key="servicios.concepto"/></td>
        </tr>
        <tr><td colspan="3"><table border="0" cellspacing="1" width="725">
            <tr>
                <td class="headerTable" width="10"><bean:message key="servicios.tarifa"/></td>
                <td width="230">
                    <html:select property="tarifa" styleClass="input" style="width:100%" onchange="fChangeComboTarifa(this.form);"><%--fDoGet('getSelect.do?axn=getTARID&trg=giro&rteId='+this.value);--%>
                       <html:options collection="tarifa.TARID" property="rteId" labelProperty="rteDescription"/>
                    </html:select>
                </td>
                <td class="headerTable" width="10"><bean:message key="servicios.giro"/></td>
                <td width="400">
                    <html:select property="giro" styleClass="input" style="width:100%">
                       <html:options collection="giro.GIRID" property="indId" labelProperty="indDescription"/>
                    </html:select>
                </td>
        </tr></table></td></tr>
        <tr class="headerGrid">
            <th><input type="checkbox" name="cbAll" onclick="fCheckAll(this.form.elements,this.checked)"/></th>
            <th><bean:message key="servicios.idconcepto"/></th>
            <th><bean:message key="servicios.concepto"/></th>
        </tr>
<%boolean toogle = false;%>
<logic:present name="conceptos" scope="request"><logic:iterate name="conceptos" id="con" type="com.tecmty.db.bean.CatConceptsDO">
    <%toogle = !toogle;%>
	<tr align="center" class="tableResults<%=toogle?0:1%>">
            <td align="center" width="10"><html:multibox property="cbId"  onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="con" property="pk"/></html:multibox></td>
            <td align="center" width="80"><bean:write name="con" property="conId"/></td>
            <td align="left" width="600"><bean:write name="con" property="conDescription"/></td>
	</tr>
</logic:iterate>
<td></td>
</logic:present>
<logic:notPresent name="conceptos" scope="request"><tr align="center" class="tableResults0"><td colspan="7" class="error" align="center">SIN DATOS</td></tr></logic:notPresent>
   <!--boton de guardar-->
    <tr>
    <td colspan="8" align="right">
         <logic:present name="busquedaCln" scope="session"><button name="botonGuardar" class="boton" onclick="fBtnGuardarSolicitud(this.form);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img name="imgBtn" src="img/botonguardar1.gif" border="0" alt="Guardar"></button>
         </logic:present>
    </td></tr>
    <!--boton de guardar-->
</table>
 
    
	<td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr>
</table>
<!--aqui terminan los filtros-->
<logic:present name="Folio" scope="request">
<script type="text/javascript"> 
alert(<bean:write name="Folio"/>);
</script></logic:present>
</html:form>
</table>
