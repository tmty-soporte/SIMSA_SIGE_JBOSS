<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<%@ taglib uri="http://java.sun.com/jstl/xml" prefix="x"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<table width="100%" style="height:100%">
    <tr>
        <td align="center">
            <html:form method="post" action="/emergencias.do">
                <html:hidden property="axn"/>
                <html:hidden property="j2p"/>
                <html:hidden property="pgs"/>
                <html:hidden property="emrHour4e"/>
                <!--aqui empiezan los filtros-->
    
    <table width="1000" border="0" cellpadding="0" cellspacing="0" align="center"><tr><td width="2"><img border="0" src="img/tl.gif"></td><td class="mtb"
                                                                                                                                              width="1743"></td><td width="12"><img border="0" src="img/tr.gif"></td></tr><tr><td class="mlb"
                                                                                                                                                                                                                                 width="2"></td><td class="mbg"
                                                                                                                                                                                                                                                    width="1743">
                            <table border="0">
    
                                <tr>
    <td class="tableTitle" colspan="3" width="1000"><div align="center">Captura Emergencia</div></td>
                                </tr>
    
    <tr><td colspan="3">&nbsp;</td></tr>
    
    <logic:notPresent name="busquedaAccount" scope="request">
               <jsp:useBean id="busquedaAccount" class="com.tecmty.db.bean.EmergenciesVO" scope="request"/>
                                </logic:notPresent>
      
                                <tr valign="top">
    <td align="left"><table border="0" align="center">
                                            <tr>
    <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.cuenta"/>
                                                    :
                                                </td>
         <td align="left" colspan="2" nowrap><html:text maxlength="14" styleClass="input"  property="accId" onkeyup="fDeshabilita(document.forms[0]);onEnter(this.form,this.name);"  style="width:8.85em; "/>
                                                    <button class="boton"
                                                            onclick="fBtnEncuentraCuenta(document.forms[0]);"
                                                            onmouseover="fActivo(this.firstChild);"
                                                            onmouseout="fInactivo(this.firstChild);">
                                        <img src="img/botonencontrar1.gif" border="0"
                                                             alt="Buscar Cuenta"/>
        </button></td>
              
                
              
              
            
                                            </tr>
            <logic:notEmpty name="busquedaAccount" property="cliente"  >
                                            <tr id="nombreTitular">
            <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.titular"/>
                                                    :
                                                </td>
            
            <td colspan="2" class="fieldDis" id="nombre"> 
                                            <bean:write name="busquedaAccount" property="cliente"/>
                                            
                                           
                                                </td>
           
            
            
                                            </tr>
 </logic:notEmpty>
                                            <tr id="direccionTitular" >
             <logic:notEmpty name="busquedaAccount" property="domicilio"  > <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.direccion"/>
                                                    :
                                                </td>
                    <td class="fieldDis" colspan="2" id="direccion">
                                 
                                                        <bean:write name="busquedaAccount"
                                                                    property="domicilio"/>
                                                       
                             
                                                </td>
                    
              </logic:notEmpty>
                                            </tr>

                                            <tr id="telefonoTitular" >
      <logic:notEmpty name="busquedaAccount" property="clnTel" >   <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.telefono"/>
                                                    :
                                                </td>
              
              <td id="telefono"><bean:write name="busquedaAccount" property="clnTel"/>
                                                </td>
               </logic:notEmpty>

                                            </tr>
                                            
<tr>
<td colspan="4">
<table border="0" width="100%" style="height:100%" >

<tr>
<td class="headerTable" align="right">
                                                    <bean:message key="emergencias.fechaemergencia"/>
                                                    :
                                                </td>

 <td nowrap align="left" colspan="2">               
               <html:text  size="9em" styleClass="dateSize" property="emrDate4e" readonly="true"/>
                <button onclick="fLimpiarFecha(this.form);displayCalendar(this.form.emrDate4e, 'dd/mm/yyyy',this);return false;"><img src="img/iCal.png" /></button> 
                
                                                
                             <td class="headerTable" align="right">
               <bean:message key="emergencias.horaemergencia"/>
                                                    :
                                                </td>
              
            <td owrap align="left" colspan="2">
                 <html:text styleClass="input"  property="hora4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros();" onblur="fValidaHoraActualizada(this.form,this.name);" />:<html:text styleClass="input"  property="minuto4e" maxlength="2" style="width:1.2em" onkeypress="soloNumeros();" onblur="fValidaMinutoActualizada(this.form,this.name);" />
                 <html:select property="amPm4e" styleClass="input" style="width:4.5em">
            <html:options collection="emergencias.AmPm" property="key" labelProperty="value"/>
                                                    </html:select>
                                                </td>
                                                
                                                <td class="headerTable" align="right">
                      <bean:message key="emergencias.reporto"/>
                                                    :
                                                </td>
              
            <td colspan="1" class="fieldDis"><html:text styleClass="input" maxlength="50" property="emrCaller4e" style="width:19em; "/>
            
                                                </td>
             

</td>
               
                                                
             


</table>
</td>
                                           
                                           

<tr>
    
              <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.direccion"/>
                                                    :
                                                </td>
                    <td class="fieldDis" colspan="2" id="dir2">
                                 <html:text styleClass="input"  property="emrAdress4e" maxlength="150" style="width:98%; "/> 
                                                </td>

                                            </tr>
            
                                            <tr>
            <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.entrecalles"/>
                                                    :
                                                </td>
            
              <td class="fieldDis" colspan="1"><html:text styleClass="input"  maxlength="80" property="emrStreetsBetween4e" style="width:19em; "/>
                                                </td>
              
            <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.veracidad"/>
                                                    :
                                                </td>
                                                <td>
            
          <html:checkbox property="emrTruth4e"  value="1" />
                              </td>
              
             
                                            </tr>
                                            <tr>
             <td colspan="1" class="headerTable" align="right">
                                                    <bean:message key="emergencias.telefono"/>
                                                    :
                                                </td>
              
              <td><html:text  styleClass="input"  property="emrPhone4e" maxlength="15" style="width:19em; " />
                                                </td>
           
              
              <td class="headerTable" align="right">
                                                    <bean:message key="emergencias.telefonotipo"/>
                                                    :
                                                </td>
              
              <td ><html:select styleClass="input" property="ptId4e" style="width:16.2em">
                     <html:options collection="tipotelefono.EDIT" property="ptId"
                                                                      labelProperty="ptDescription"/>
                                                    </html:select>
                                                </td>

                                            <tr>
            <td class="headerTable" align="right" > <bean:message key="emergencias.comentarios"/>
                                                </td>
            
            <td class="headerTable" colspan="3" ><html:textarea property="emrComments4e"  styleClass="input" style="width:99%" rows="4"/>
                                                </td>
                                            </tr>
                                            <tr>
         <td class="headerTable" >
                                                    <bean:message key="emergencias.clasefuga"/>
                                                    :
                                                </td>
                
                                                <td >
                       <html:select styleClass="input" property="lcId4e" style="width:98%">
                        <html:options collection="claseFuga.EDIT" property="lcId"
                                                                      labelProperty="lcDescription"/>
                                                    </html:select>
                                                </td>
                
                <td class="headerTable" >
                                                    <bean:message key="emergencias.origenfuga"/>
                                                    :
                                                </td>
             
                                                <td>
              <html:select styleClass="input" property="loId4e" style="width:98%">
                       <html:options collection="origenFuga.EDIT" property="loId"
                                                                      labelProperty="loDescription"/>
                                                    </html:select>
                                                </td>
                                            </tr>
                                            <tr>
        <td class="headerTable"  nowrap>
                                                    <bean:message key="emergencias.medionotificacion"/>
                                                    :
                                                </td>
              
                                                <td>
              <html:select styleClass="input" property="ntId4e" style="width:98%">
                       <html:options collection="notificacion.EDIT" property="ntId"
                                                                      labelProperty="ntDescription"/>
                                                    </html:select>
                                                </td>
              
              <td class="headerTable"  nowrap>
                                                    <bean:message key="emergencias.tecnico"/>
                                                    :
                                                </td>
              
                                                <td>
              <html:select styleClass="input" property="tchnId4e" style="width:98%">
                       <html:options collection="tecnicos.EDIT" property="tchnId"
                                                                      labelProperty="name"/>
                                                    </html:select>
                                                </td>
                                            </tr>

    

                                   
      
        

</table></td>
                        <!--aqui va lo q borraste -->
                    <tr>
                        <td colspan="3" align="right">
                           <logic:notEmpty name="busquedaAccount" property="accId">
                         <button name="botonGuardar" class="boton" onclick="valCamposAltaInsp(this.form)" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img name="imgBtn" src="img/botonguardar1.gif" border="0" alt="Guardar"></button>
                            </logic:notEmpty>
                           <logic:empty name="busquedaAccount" property="accId"> <button name="botonGuardar" class="boton" disabled><img name="imgBtn" src="img/botonguardar3.gif" border="0" alt=""></button></logic:empty>
                            <button class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><img src="img/botonsalir1.gif" border="0" alt="Cancelar"></button>
                        </td>
                    </tr>
                </table>
    <td class="mrb" width="12"></td></tr><tr><td width="2"><img border="0" src="img/bl.gif"></td><td class="mbb"
     
                                                                                                       width="1743"></td><td width="12"><img border="0" src="img/br.gif"></td></tr></table>
                                                                                                                                                                                                       
                                                                                                                                                                                                       
    <!--aqui terminan los filtros-->
     <logic:present name="emergencias.emergenciaserror" scope="request">
                <tr>
             <td align="center"><html:errors property="emergencias.emergenciaserror"/>
                    </td>
                </tr>
            </logic:present>
            <logic:present name="noExisteCuenta" scope="request">  
        <script type="text/javascript">
        alert('<bean:write name="noExisteCuenta"/>');
        </script>
          </logic:present>        
            </html:form>
        </td>
    </tr>
        </table>