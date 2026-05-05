<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/servicios.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<html:hidden property="anonimo"/>
<html:hidden property="numclienteAnon"/>
<html:hidden property="indexPos"/>
<html:hidden property="actionRetAltaContrato"/>
<html:hidden property="axnRetAltaContrato"/>
<html:hidden property="reqId"/>
<html:hidden property="clnDirFisAux"/>
<html:hidden property="checkIrregular"/>

<!--empieza margen de tabs-->
<script type="text/javascript">
    var bandFocus = false;
    var bandFocus2 = false;
</script>

<div class="col-sm-12 col-centered ">
   <logic:notPresent name="edit" scope="session">   
   <h2 class="text-center"><strong><bean:message key="servicios.tituloAltaContrato"/></strong></h2>
</logic:notPresent>
<logic:present name="edit" scope="session">
<h2 class="text-center"><strong><bean:message key="servicios.tituloEdicionContrato"/></strong></h2>
</logic:present>
</div> 
<div class="col-sm-12 col-centered ">
   <div class="box box-default">
       <div class="box-header with-border" >
         <h3 class="box-title"></h3>
         <div class="box-tools pull-right">
            <div>
            </div>
        </div>
    </div>
    <div class="box-body">
     
     <div align="left"  class="tabber col-sm-12" id="tabGlobal">
        
       <!--inicia primer pestaÃ±a-->
       <div class="tabbertab" id="tab1">
        <h2>Datos Cliente</h2>
        <logic:present name="clientes.cientealta"> 
        <script type="text/javascript">
            alert('<bean:write name="clientes.cientealta"/>');
        </script>
    </logic:present> 
    <%--<table border="0" cellpadding="0" cellspacing="0" align="center"><tr><td><img border="0" src="img/tl.gif" alt=""></td><td class="mtb"></td><td><img border="0" src="img/tr.gif" alt=""></td></tr><tr><td class="mlb"></td><td class="mbg">--%>
        <div class="box-header">
            
            <logic:notPresent name="busquedaCln" scope="session">
            <jsp:useBean id="busquedaCln" class="com.tecmty.db.bean.ClientsDO" scope="session"/>
        </logic:notPresent>
        
        <div class="form-group col-sm-12">
         <div class="form-group col-sm-4">
            <span><bean:message key="servicios.numcliente"/>:</span>
            <div class="input-group col-sm-12 col-lg-12" style="width:100%; ">
             <div class="input-group" style="width:100%; ">        
                <html:text maxlength="15" styleClass="input" property="numcliente" onkeyup="fDeshabilita(document.forms[0]);" onkeypress="return onEnterCliente(event, this.form,this.name);" style="width:90%; "/>  
                <button  data-toggle="tooltip" title="Encontrar" class="boton" style="width:10%; " onclick="fBtnEncuentraCliente(document.forms[0],this.name);" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                    <span class="glyphicon glyphicon-search"></span></button>            
                </div>
            </div>
        </div>
    </div>
    <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.nombre"/>:</span>
            <div style="width:100%;" id="nombre"><bean:write name="busquedaCln" property="clnName"/><bean:write name="busquedaCln" property="clnApPat"/><bean:write name="busquedaCln" property="clnApMat"/></div>
        </div>
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.curp"/>:</span>
            <div style="width:100%;" id="curp"><bean:write name="busquedaCln" property="clnCURP"/></div>
        </div>
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.rfc"/>:</span>
            <div style="width:100%;" id="fieldDis" id="rfc"><bean:write name="busquedaCln" property="clnRFC"/></div>
        </div>
    </div>
    <div class="form-group col-sm-12">  
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.telefono"/>:</span>
            <div style="width:100%;" id="fieldDis" id="tel1"><bean:write name="busquedaCln" property="clnTel"/></div>
        </div>
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.telefono2"/>:</span>
            <div style="width:100%;" id="fieldDis" id="tel2"><bean:write name="busquedaCln" property="clnTel2"/></div>
        </div>
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.celular"/>:</span>
            <div style="width:100%;" id="fieldDis" id="telcel"><bean:write name="busquedaCln" property="clnTelcel"/></div>
        </div>
    </div>
    <div class="form-group col-sm-12"> 
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.email"/>:</span>
            <div style="width:100%;" id="fieldDis" id="email"><bean:write name="busquedaCln" property="clnEMail"/></div>
        </div>
    </div>
    <div class="form-group col-sm-12">     
       <div class="form-group col-sm-4">
        <logic:notEmpty name="busquedaCln" property="clnName">
        <html:checkbox onclick="actDireccion(this.form)" property="cmbDirFis" value="1"/>
    </logic:notEmpty>
    <logic:empty name="busquedaCln" property="clnName">
    <html:checkbox onclick="" disabled="true" property="cmbDirFis" value="1"/>
</logic:empty>
<span><bean:message  key="servicios.direccionfiscal"/>:</span>
</div>
<div align="left" style="width:50%;" id="dirfis"><html:text disabled="true" onblur="cambiarMayuscula(event, this);"  maxlength="50" styleClass="inputDis" style="width:99%" property="clnDirFis"/>
</div>
</div>                                  
</div>                                                             

<div class="form-group col-sm-12" align="right">
    <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnAltaCliente(this.form); return false;"  data-toggle="tooltip" title="Alta de Clientes" ><span class="glyphicon glyphicon-plus"></span></button>
    <logic:notEmpty name="busquedaCln" property="clnName">
    <button name="botonGuardar1" class="boton" onclick="return fBtnGuardarSolicitud(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar" ><span class="glyphicon glyphicon-floppy-disk"></span></button>
</logic:notEmpty>
<logic:empty name="busquedaCln" property="clnName">
<button disabled="true" name="botonGuardar1" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
</logic:empty>
<logic:present name="regresarGenCon" scope="request">
<button class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild)" onclick="this.form.action=actionRetAltaContrato.value;this.form.axn.value=this.form.axnRetAltaContrato.value; this.form.submit();"  data-toggle="tooltip" title="Regresar" ><span class="glyphicon glyphicon-arrow-left"></span>
</button>
</logic:present>
</div>

    <%--    </td><td class="mrb"></td></tr><tr><td><img border="0" src="img/bl.gif" alt=""></td><td class="mbb"></td><td><img border="0" src="img/br.gif" alt=""></td></tr>
</table>--%>



<logic:present name="Folio" scope="request">
<script type="text/javascript"> 
    fAlertaFolio('<bean:write name="Folio"/>',document.forms[0]);
</script>
</logic:present>
</div>
<!--termina primer pestaña-->

<!--inicia segunda pestaña-->  

<div class="tabbertab" id="tab2">
   <h2>Datos Predio</h2>
   <div class="box-header">
       <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.irregular"/>:</span>
            <html:checkbox property="irregular" value="1"/>
        </div>
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.colonia"/>:</span>
            <html:select styleClass="input" property="colonia" style="width:100%" onchange="fBuscaColonia(this.form); return false;">
            <html:options collection="catcolonias" property="rznId" labelProperty="rznName"/>
            </html:select>
        </div>
        <div class="form-group col-sm-4">
            <span><bean:message key="servicios.cp"/>:</span>
            <div id="codp" ><html:text readonly="true"  maxlength="50" styleClass="input" style="width:100%" property="codigoPostal"/> </div>
        </div>
    </div>
    <div class="form-group col-sm-12">
        <div class="form-group col-sm-4">
           <span><bean:message key="servicios.subsistema"/>:</span>
           <div id="subs" ><html:select styleClass="input" style="width:100%" property="subsistema" onchange="fBuscaColoniaSubId(this.form); return false;">
               <html:options collection="residentialZone.SUB_ID" property="subId" labelProperty="subName"/>
               </html:select></div>
           </div>
           <div class="form-group col-sm-4">
               <span><bean:message key="servicios.sector"/>:</span>
               <div id="sect" ><html:select styleClass="input" style="width:100%" property="sector">
                   <html:options collection="residentialZone.SEC_ID" property="secId" labelProperty="secName"/>
                   </html:select></div>
               </div>
               <div class="form-group col-sm-4">
                <div class="input-group" style="width: 100%;">
                    <div class="col-xs-4"><span><bean:message key="servicios.numero"/>:</span></div>
                    <div class="col-xs-8"><span><bean:message key="servicios.numInterior"/>:</span></div>
                </div>
                
                <div class="input-group " style="width: 100%; height: 27px;">
                  <html:text style="width:32%" maxlength="15" styleClass="input" property="lote"/>
                  <html:select styleClass="input" property="tipoInterior" style="margin-left: 2%;width: 32%;margin-right: 2%;" onchange="habilitaNum(this.form); return false;">
                  <html:options collection="tipointerior.CIT" property="citId" labelProperty="citName"/>
                  </html:select>
                  <logic:equal name="altaContratoForm" value="-1" property="tipoInterior">
                  <html:text disabled="true" maxlength="20" styleClass="inputDis" style="width:32%" property="num"/>
              </logic:equal>
              <logic:notEqual name="altaContratoForm" value="-1" property="tipoInterior">
              <html:text maxlength="20" styleClass="input" style="width:32%" property="num"/>
          </logic:notEqual>
      </div>     	
  </div>
</div>       
<div class="form-group col-sm-12">
    <div class="form-group col-sm-4">
        <span><bean:message key="servicios.domicilio"/>:</span>
        <html:select styleClass="input" property="tipoCalle" style="width:100%">
        <html:options collection="tipocalle.STT" property="sttId" labelProperty="sttDescription"/>
        </html:select>
    </div>
    <div class="form-group col-sm-4">
        <span>Calle:</span>
        <html:text  onblur="cambiarMayuscula(event, this)" maxlength="50" styleClass="input" style="width:99%" property="calle"/>
    </div>
    <div class="form-group col-sm-4">
        <span>Orientaci&oacute;n:</span>
        <html:select styleClass="input" property="orientacion" style="width:100%">
        <html:options collection="altacontrato.orientacion" property="key" labelProperty="value"/>
        </html:select>
    </div>
</div>
<div class="form-group col-sm-12">
    <div class="form-group col-sm-4">
       <span> <bean:message key="servicios.catastro"/>:</span>
       <html:text style="width:100%" maxlength="15" styleClass="input" property="claveCatastral"/>
   </div>
   <div class="form-group col-sm-4">
       <span><bean:message key="servicios.ciudad"/>:</span>
       <html:text onblur="cambiarMayuscula(event, this);" style="width:100%" styleClass="input" property="ciudad" maxlength="20"/>
   </div>
</div>
<div class="form-group col-sm-12" align="center">
    <span><bean:message key="servicios.colindancia"/></span>
</div>
<div class="form-group col-sm-12">
    <div class="form-group col-sm-4">
       <span><bean:message key="servicios.cNorte"/>:</span>
       <html:text onblur="cambiarMayuscula(event, this)" maxlength="50" style="width:100%" styleClass="input" property="colindanciaNorte"/>
   </div>
   <div class="form-group col-sm-4">
       <span><bean:message key="servicios.cSur"/>:</span>
       <html:text onblur="cambiarMayuscula(event, this)" maxlength="50" style="width:100%" styleClass="input" property="colindanciaSur"/>
   </div>
   <div class="form-group col-sm-4">
       <span><bean:message key="servicios.cOeste"/>:</span>
       <html:text onblur="cambiarMayuscula(event, this)" maxlength="50" style="width:100%" styleClass="input" property="colindanciaOeste"/>
   </div>
</div>
<div class="form-group col-sm-12">
    <div class="form-group col-sm-4">
       <span><bean:message key="servicios.cEste"/>:</span>
       <html:text onblur="cambiarMayuscula(event, this)" maxlength="50" style="width:100%" styleClass="input" property="colindanciaEste"/>
   </div>
   <div class="form-group col-sm-12" align="right">
       <logic:notEmpty name="busquedaCln" property="clnName">
       <button name="botonGuardar2" class="boton" onclick="return fBtnGuardarSolicitud(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"  data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
   </logic:notEmpty>
   <logic:empty name="busquedaCln" property="clnName">
   <button disabled="true" name="botonGuardar2" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
</logic:empty>
</div>
</div>


</div>

</div>
<!--termina segunda pestaña-->

<!--inicia tercer pestaña-->

<div class="tabbertab" id="tab3">
   <h2>Datos Comerciales</h2>
   <div class="box-header">
      <div class="panel panel-default" >
       <div class="panel-heading" align="center" style="font-weight:bold">
           <span><bean:message key="servicios.concepto"/></span>
       </div>
       <div class="panel-body">
           <div class="form-group col-sm-4">
               <span><bean:message key="servicios.tarifa"/></span>
               <html:select property="tarifa" styleClass="input" style="width:100%" onchange="fChangeComboTarifa(this.form); return false;"><%--fDoGet('getSelect.do?axn=getTARID&trg=giro&rteId='+this.value);--%>
               <html:options collection="tarifa.TARID" property="rteId" labelProperty="rteDescription"/>
               </html:select>
           </div>
           <div class="form-group col-sm-4">
               <span><bean:message key="servicios.giro"/></span>
               <html:select property="giro" styleClass="input" style="width:100%">
               <html:options collection="giro.GIRID" property="indId" labelProperty="indDescription"/>
               </html:select>
           </div>
           <div class="col-sm-6 col-sm-offset-3" align="center">
               <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%" id="gridTable1">
                   <thead>
                      <tr class="headerGrid">
                        <th><input type="checkbox" name="cbAll" onclick="fCheckAllAltaContrato(this.form.elements,this.checked)"/></th>
                        <th><bean:message key="servicios.idconcepto"/></th>
                        <th><bean:message key="servicios.concepto"/></th>
                    </tr>
                </thead>
                <%boolean toogle = false;%>
                <tbody>
                    <logic:present name="conceptos" scope="session"><logic:iterate name="conceptos" id="con" type="com.tecmty.db.bean.CatConceptsDO">
                    <%toogle = !toogle;%>
                    <tr class="tableResults<%=toogle?0:1%>">
                        <td><html:multibox property="cbId"  onclick="checkIt(this.form.cbAll,this.checked);"><bean:write name="con" property="pk"/></html:multibox></td>
                        <td><bean:write name="con" property="conId"/></td>
                        <td><bean:write name="con" property="conDescription"/></td>
                    </tr>
                </logic:iterate></logic:present>
            </tbody>
        </table>
    </div>
</div>
</div>
<div class="form-group col-sm-12" align="right">
  <logic:notEmpty name="busquedaCln" property="clnName">
  <button name="botonGuardar3" class="boton" onclick="return fBtnGuardarSolicitud(this.form);return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);" data-toggle="tooltip" title="Guardar"><span class="glyphicon glyphicon-floppy-disk"></span></button>
</logic:notEmpty>
<logic:empty name="busquedaCln" property="clnName">
<button disabled="true" name="botonGuardar3" class="boton" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);"><span class="glyphicon glyphicon-floppy-disk"></span></button>
</logic:empty>
</div>
</div>
</div>
<!--termina tercer pestaña-->

</div>
</div>

</div>
</div>



<logic:present name="servicioscontrato.error" scope="request">
<tr>
   <td align="center"><html:errors property="servicioscontrato.error"/>
   </td>
</tr>
</logic:present>
<logic:present name="clientes.clienteserror" scope="request">
<tr>
   <td align="center"><html:errors property="clientes.clienteserror"/>
   </td>
</tr>
</logic:present>
<script type="text/javascript">
    function fLoad(){
        
        if(document.forms[0].cmbDirFis.checked==true){
            document.forms[0].clnDirFis.disabled=false;
            document.forms[0].clnDirFis.className="input";
        }
        else{
            document.forms[0].clnDirFis.disabled=true;
            document.forms[0].clnDirFis.className="inputDis";
        }
        
    /*if(document.forms[0].cmbDirEnt.checked==true)
    {
        document.forms[0].botonBuscar.disabled=false;
        document.forms[0].imgBtn.src="img/botonencontrar1.gif";
        document.forms[0].imgBtn.alt="Encontrar";
    }
    else
    {
        document.forms[0].botonBuscar.disabled=true;
        document.forms[0].imgBtn.src="img/botonencontrar3.gif";
        document.forms[0].imgBtn.alt="";
    }*/
    
    if(document.forms[0].indexPos=="[object]"){
        bandTab=1;
        pos = parseInt(document.forms[0].indexPos.value);
    }
    //alert('asd');
}
carga();
    //tabberAutomatic();
</script>
</html:form>
</table>
