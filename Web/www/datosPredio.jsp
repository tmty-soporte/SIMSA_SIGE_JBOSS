<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->
<table width="100%" style="height:100%" border="0"><tr><td align="center">
<html:form method="post" action="/servicios.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="codigoPostal"/>
<html:hidden property="numcliente"/>
<!--aqui empiezan los filtros-->
<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">
  <table border="0" cellspacing="0" width="980">
    <tr>
      <td><!--Tabla que muestra los datos de cliente-->
         <table border="0" cellspacing="0" width="700"><tr><td class="tableTitle" colspan="8"><bean:message key="servicios.tituloAltaContrato"/></td></tr>
         <logic:present name="busquedaCln" scope="session">
           <tr> 
              <tr>
                <td class="headerTable" align="right">
                    <bean:message key="servicios.numcliente"/>:
                </td>
                <td  width="35%"   class="fieldDis" align="left" id="clnid">
                    <bean:write property="clnId" name="busquedaCln" scope="session"/>
                </td>
                <td class="headerTable" align="right">
                    <bean:message key="servicios.telefono"/>:
                </td>
                <td  width="35%" class="fieldDis" align="left">
                    <bean:write property="clnTel" name="busquedaCln" scope="session"/>
                </td>
              </tr>    
              <tr>
                <td class="headerTable" align="right"><bean:message key="servicios.nombre"/>:</td>
                <td  width="35%" class="fieldDis" align="left">
                    <bean:write property="clnName" name="busquedaCln" scope="session"/> 
                    <bean:write property="clnApPat" name="busquedaCln" scope="session"/>  
                    <bean:write property="clnApMat" name="busquedaCln" scope="session"/>
                </td>
                <td class="headerTable" align="right">
                    <bean:message key="servicios.telefono2"/>:
                </td>
                <td  width="35%" class="fieldDis" align="left">
                    <bean:write property="clnTel2" name="busquedaCln" scope="session"/>
                </td>
              </tr>
              <tr>
                <td class="headerTable" align="right">
                    <bean:message key="servicios.curp"/>:
                </td>
                <td  width="35%" class="fieldDis" align="left">
                    <bean:write property="clnCURP" name="busquedaCln" scope="session"/>
                </td>
                <td class="headerTable" align="right">
                    <bean:message key="servicios.celular"/>:
                </td>
                <td  width="35%" class="fieldDis" align="left">
                    <bean:write property="clnTelcel" name="busquedaCln" scope="session"/>
                </td>
              </tr>
              <tr>
                <td class="headerTable" align="right">
                    <bean:message key="servicios.rfc"/>:
                </td>
                <td  width="35%" class="fieldDis" align="left">
                    <bean:write property="clnRFC" name="busquedaCln" scope="session"/>
                </td>
                <td class="headerTable" align="right">
                    <bean:message key="servicios.email"/>:
                </td>
                <td  width="35%" class="fieldDis" align="left">
                    <bean:write property="clnEMail" name="busquedaCln" scope="session"/>
                </td>
              </tr>
            </logic:present>
         <tr><td height=20 colspan="4"></td></tr>
       </table></td></tr>
</table>
<!--Aqui Termina Tabla que muestra los datos de cliente-->
<!--Tabla que muestra los datos del predio-->
<table width="700" border="0">
    <tr>
        <td class="headerTable" align="center" colspan="6">
            <bean:message key="servicios.datospredio"/>
        </td>
    </tr> 
     <tr>
        <td nowrap align="right" class="headerTable"><bean:message key="servicios.irregular"/>:</td>
        <td align="left" colspan="6">
            <html:checkbox property="irregular"/>
        </td>
    </tr>
    <tr>
        <td class="headerTable" align="right">
            <bean:message key="servicios.domicilio"/>:
        </td>
        <td width="15%">
            <html:select styleClass="input" property="tipoCalle" style="width:97%">
                <html:options collection="tipocalle.STT" property="sttId" labelProperty="sttDescription"/>
            </html:select>
        </td>
        <td colspan="3">
            <html:text  onblur="cambiarMayuscula('calle')" maxlength="50" styleClass="input" style="width:99%" property="calle"/>
        </td>
        <td width="15%">
            <html:select styleClass="input" property="orientacion" style="width:100%">
                <html:options collection="altacontrato.orientacion" property="key" labelProperty="value"/>
            </html:select>
        </td>
    </tr>
    <tr>
        <td class="headerTable" align="right" width="15%">
            <bean:message key="servicios.numero"/>:</td>
        <td align="left" colspan="2">
            <html:text style="width:98%" maxlength="15" styleClass="input" property="lote"/>
        </td> 
        <td class="headerTable" align="right">
            <bean:message key="servicios.numInterior"/>:
        </td>
        <td width="15%">
            <html:select onchange="habilitaNum(this.form)" styleClass="input" property="tipoInterior" style="width:100%">
                <html:options collection="tipointerior.CIT" property="citId" labelProperty="citName"/>
            </html:select></td><td align="left" width="15%">
            <html:text disabled="true" maxlength="20" styleClass="inputDis" property="num"/>
        </td> 
   </tr> 
    <tr>
        <td class="headerTable" align="right"><bean:message key="servicios.colonia"/>:</td>
        <td colspan="2">
            <html:select styleClass="input" property="colonia" style="width:100%" onchange="fBtnSubmit(this.form,'datosPred');">
            <html:options collection="catcolonias" property="rznId" labelProperty="rznName"/>
            </html:select>
        </td>             
        <td class="headerTable" align="right" width="15%"><bean:message key="servicios.cp"/>:</td>
        <td align="left" id="codp" colspan="2">
            <html:text disabled="true"  maxlength="50" styleClass="input" style="width:98%" property="codigoPostal"/>
        </td>
    </tr>
    <tr>
        <td class="headerTable" align="right"><bean:message key="servicios.catastro"/>:</td>
        <td align="right" colspan="2">
            <html:text style="width:98%" maxlength="15" styleClass="input" property="claveCatastral"/>
        </td>
        <td class="headerTable" align="right"><bean:message key="servicios.ciudad"/>:</td>
        <td align="left" colspan="2">
            <html:text onblur="cambiarMayuscula('ciudad')" style="width:100%" disabled="true" styleClass="inputDis" property="ciudad"/>
        </td>
    </tr>
    <tr>
        <td class="headerTable" align="right"><bean:message key="servicios.subsistema"/>:</td>
        <td align="left" id="subs" colspan="2">
            <html:text   maxlength="1" styleClass="input" style="width:98%" property="subsistema"/> 
        <td class="headerTable" align="right"><bean:message key="servicios.sector"/>:</td>
        <td align="left" id="sect" colspan="2">
            <html:text  maxlength="2" styleClass="input" style="width:98%" property="sector"/>
        </td> 
    </tr>
    <tr>
        <td class="headerTable" align="center" colspan="6">
            <bean:message key="servicios.colindancia"/>
        </td>
    </tr> 
    <tr>
        <td class="headerTable" align="right"><bean:message key="servicios.cNorte"/>:</td>
        <td align="left" colspan="2">
            <html:text onblur="cambiarMayuscula('colindanciaNorte')" maxlength="50" style="width:98%" styleClass="input" property="colindanciaNorte"/>
        </td>
        <td class="headerTable" align="right"><bean:message key="servicios.cSur"/>:</td>
        <td align="left" colspan="2">
            <html:text onblur="cambiarMayuscula('colindanciaSur')" maxlength="50" style="width:98%" styleClass="input" property="colindanciaSur"/>
        </td> 
    </tr>
    <tr>
        <td class="headerTable" align="right"><bean:message key="servicios.cOeste"/>:</td>
        <td align="left" colspan="2">
            <html:text onblur="cambiarMayuscula('colindanciaOeste')" maxlength="50" style="width:98%" styleClass="input" property="colindanciaOeste"/>
        </td>
        <td class="headerTable" align="right"><bean:message key="servicios.cEste"/>:</td>
        <td align="left" colspan="2">
            <html:text onblur="cambiarMayuscula('colindanciaEste')" maxlength="50" style="width:98%" styleClass="input" property="colindanciaEste"/>
        </td>
     </tr>

   <!--boton de guardar-->
   <tr><td colspan="8" align="right">
       <logic:present name="busquedaCln" scope="session">
            <button name="botonGuardar" class="boton" onclick="fBtnGuardarDtsPred(this.form);" 
                                                      onmouseover="fActivo(this.firstChild);" 
                                                      onmouseout="fInactivo(this.firstChild);">
                <img name="imgBtn" src="img/botonultimo1.gif" border="0" alt="Siguiente">
            </button>
       </logic:present>
      </td>
   </tr>
  <!--boton de guardar-->   
</table><!--Aqui Termina Tabla que muestra los datos del predio-->
    <td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr>
</table><!--aqui terminan los filtros-->
</html:form>
</table>