<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%--@ page import="com.tecmty.struts.form.FormBase"--%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->
<html:form method="post" action="/catestudiosocec.do" >
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

<table onkeypress=" return submitUser(event,document.forms[0]);">
<logic:notPresent name="sesview" scope="request">
    <jsp:useBean id="sesview" class="com.tecmty.db.bean.CatEstudioSocioEconVO" scope="request"/>
</logic:notPresent>
<logic:equal name="catestudiosocecForm" property="axn" value="self.edit">
    <html:hidden property="sesId"/>
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="estudio.resultadoESC"/></strong></h2>
    </div>
    <div class="col-sm-12 col-centered">
        <div class="box box-default">
        <!--aqui empiezan los filtros-->
            <div class="box-header with-border" >
                <h3 class="box-title"></h3>
                <div class="box-tools pull-right">
                </div>
            </div>
            <div class="box-body">
    <div class="panel-group">
        <div class="panel panel-default">
            <div class="panel-body">
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.cuenta"/></span>
                    <logic:notEqual value="0" name="sesview" property="accId">
                    <bean:write name="sesview" property="accId"/></logic:notEqual>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.fechaCaptura"/></span>
                    <div class="input-group date" id="datepicker1" style="width:100%">
                        <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" property="sesCaptureDate4e"/>
                        <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                    </div>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.ocupacion"/></span>
                    <html:text style="width:100%" styleClass="input" property="sesHhold4e" maxlength="30"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.nombre"/></span>
                    <bean:write name="sesview" property="nombre"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.nopersonashabitan"/></span>
                    <html:text style="width:100%" styleClass="input" property="sesOcupants4e" maxlength="5"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.direccion"/></span>
                    <bean:write name="sesview" property="direccion"/>
                </div>
                <div class="form-group col-sm-12"></div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.nopersonastrabajan"/></span>
                    <html:text style="width:100%" styleClass="input" property="sesWorkngo4e" maxlength="5"/>
                </div>
            </div>
        </div>
    </div>
    
    <div class="panel panel-default">
        <div class="panel-heading" align="center" style="font-weight:bold">
            <span><bean:message key="estudio.I"/></span>
        </div>
        <div class="panel-body">
                <div class="form-group col-sm-4">
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.tenencia"/></span>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.pertenencia"/></span>
                        <html:select property="ownId4e" styleClass="input" style="width:100%">
                        <html:options collection="catowntype.OWNID" property="ownId" labelProperty="ownDescription"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.tipovivienda"/></span>
                        <html:select property="htId4e" styleClass="input" style="width:100%">
                        <html:options collection="cathousetype.HTID" property="htId" labelProperty="htDescription"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.otro"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesHtOther4e" maxlength="30"/>
                    </div>
                </div>
                <div class="form-group col-sm-4">
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.distribucion"/></span>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.recamara"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesRoomQty4e" maxlength="5"/>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.salacomedor"/></span>
                        <html:select property="sesLivroom4e" styleClass="input" style="width:100%"><html:options name="estudio.sn"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.cocina"/></span>
                        <html:select property="sesKitchen4e" styleClass="input" style="width:100%">
                        <html:options name="estudio.sn"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.banio"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesBathqty4e" maxlength="5"/>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.fosa"/></span>
                        <html:select property="sesFossa4e" styleClass="input" style="width:100%">
                        <html:options name="estudio.sn"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.patio"/></span>
                        <html:select property="sesYarde4e" styleClass="input" style="width:100%"><html:options name="estudio.sn"/></html:select>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.jardin"/></span>
                        <html:select property="sesGarden4e" styleClass="input" style="width:100%"><html:options name="estudio.sn"/></html:select>
                    </div>
                </div>
                <div class="form-group col-sm-4">
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.construccion"/></span>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.paredes"/></span>
                        <html:text style="width:100%" styleClass= "input" property="sesWall4e" maxlength="50" /><!--CAMBIO-->
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.piso"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesFloor4e" maxlength="50"/>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.techos"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesRoof4e" maxlength="50"/>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.fachadas"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesFacade4e" maxlength="50"/>
                    </div>
                </div>
                <div class="form-group col-sm-12"></div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.condicionesg"/></span>
                    <%-- <div onKeyDown= "ClicTxt(true, document.forms[0],this.firstChild);" onKeyUp= "ClicTxt(true, document.forms[0],this.firstChild);" align="left">
                            <html:textarea  property="sesGencond4e" styleClass="input" style="width:100%" rows="3" onblur="ClicTxt(true, document.forms[0],this.firstChild)"/></div> --%>
                    <html:textarea property="sesGencond4e" styleClass="input lengtLetter" style="width:100%" rows="3"/>
                    <span id="charsLeft"></span>
                </div>
            </div>
        </div>
        <div class="panel panel-default">
            <div class="panel-heading" align="center" style="font-weight:bold">
                <span><bean:message key="estudio.II"/></span>
            </div>
            <div class="panel-body">
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.medidorinst"/></span>
                    <html:select property="sesMed4e" styleClass="input" style="width:100%">
                    <html:options name="estudio.sn"/></html:select>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.ubicacionmedidor"/></span>
                    <html:select property="sesMedLoc4e" styleClass="input" style="width:100%">
                    <html:options name="estudio.medloc"/></html:select>
                </div>
                <!-- SI SE USA ESTE FRAGMENTO COMENTADO EN VEZ DEL QUE LE SIGUE, NO VALIDA LA CANTIDAD MAXIMA. RAZON(?)
                     <td  align="right" class="headerTable"  width="80" rowspan="3"><bean:message key="estudio.observaciones"/>:</td>
                        <td   onKeyDown= "ClicTxt(true, document.forms[0],this.firstChild);" onKeyUp= " ClicTxt(true, document.forms[0],this.firstChild);" align="left" rowspan= "3">
                        <html:textarea  property="sesTecobs4e" styleClass="input" style="width:97%" rows="4" onblur="ClicTxt(false,document.forms[0],this.firstChild)"/>
                     </td>-->
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.observaciones"/></span>
                            <%-- <div onKeyDown= "ClicTxt(this.firstChild);" onKeyUp= "ClicTxt(this.firstChild);" align="left" >
                            <html:textarea  property="sesTecobs4e" styleClass="input" style="width:100%" rows="3" onblur="ClicTxt(this.firstChild)"/></div> --%>
                    <html:textarea  property="sesTecobs4e" styleClass="input lengtLetter1" style="width:97%" rows="2" /> <!-- onblur="ClicTxt(false,document.forms[0],this.firstChild)" </div> -->
                    <span id="charsLeft1"></span>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.lectura"/></span>
                    <html:text style="width:99%" styleClass="input" property="sesLect4e" maxlength="10"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.llaves"/></span>
                    <html:text style="width:97%" styleClass="input" property="sesWintake4e" maxlength="3"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.aire"/></span>
                    <html:text style="width:99%" styleClass="input" property="sesAircond4e" maxlength="3"/>
                </div>
                <div class="form-group col-sm-4">
                    <span><bean:message key="estudio.lavadora"/></span>
                    <html:text style="width:97%" styleClass="input" property="sesWashmachine4e" maxlength="3" />
                </div>
            </div>
        </div>
        <div class="panel panel-default">
            <div class="panel-heading" align="center" style="font-weight:bold">
                <span><bean:message key="estudio.III"/></span>
            </div>
            <div class="panel-body">
                <div class="form-group col-sm-3">
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.ingresos"/></span>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.jefefamiliar"/></span>
                        <html:text style="width:96%" styleClass="input" property="sesFcincome4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.otro"/></span>
                        <html:text style="width:96%" styleClass="input" property="sesOtherincome14e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.otro"/></span>
                        <html:text style="width:96%" styleClass="input" property="sesOtherincome24e" maxlength="15"/>
                    </div>
                </div>
                <div class="form-group col-sm-6">
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.egresos"/></span>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.alimentos"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesFoodSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.tel"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesPhoneSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.mensualidad"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesRentSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.tv"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesTvSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.luz"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesLightSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.auto"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesCarSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.ropacalzado"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesClothSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.pasajes"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesTransSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.gas"/></span>
                        <html:text style="width:100%" styleClass="input" property="sesGasSpend4e" maxlength="15"/>
                    </div>
                    <div class="form-group col-sm-6">
                        <span><bean:message key="estudio.otros"/></span>
                        <html:text style="width:94%" styleClass="input" property="sesOther_Spend4e" maxlength="15"/>
                    </div>
                </div>
                <div class="form-group col-sm-3">
                    <div class="form-group col-sm-12">
                        <span><bean:message key="estudio.observaciones"/></span>
                        <%-- <div onKeyDown= "ClicTxt(true, document.forms[0],this.firstChild);" onKeyUp= "ClicTxt(true, document.forms[0],this.firstChild);" align="left" >
                             <html:textarea  property="sesEconobs" styleClass="input" style="width:100%" rows="3" onblur="ClicTxt(true, document.forms[0],this.firstChild)"/></div> --%>
                        <html:textarea property="sesEconobs" styleClass="input lengtLetter2" style="width:100%" rows="4"/>
                        <span id="charsLeft2"></span> 
                    </div>
                    <logic:present name="catestudiosocec.do:catestudiosocec.dictamen">
                        <div class="form-group col-sm-12">
                            <span><bean:message key="estudio.dictamen"/></span>
                            <html:text style="width:99%" styleClass="input" property="sesResolution" maxlength="50"/>
                        </div>
                    </logic:present>
                </div>
            </div>
        </div>
                
        <!-- ÉSTE BOTÓN FUE COMENTADO POR NO TENER ACCIÓN
            <button  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="">
                <img src="img/botonimprimir1.gif" border="0" alt="Imprimir">
            </button>
        -->
                    <div class="form-group col-sm-12" align="right">
                        <logic:notEmpty name="sesview" property="accId">
                            <button  data-toggle="tooltip" title="Guardar" name="botonGuardar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnGuardarResultado(this.form);">
                            <span class="glyphicon glyphicon-floppy-disk"></span></button>
                        </logic:notEmpty>
                        <logic:empty name="sesview" property="accId">
                            <button name="botonGuardar" class="boton" disabled = "true">
                            <span class="glyphicon glyphicon-floppy-disk"></span></button>
                        </logic:empty>
                        <button  data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelaron(this.form)">
                        <span class="glyphicon glyphicon-remove"></span></button>
                    </div>
                </div>
            </div>
        </div>              
</logic:equal>
<logic:equal name="catestudiosocecForm" property="axn" value="self.view">
    <html:hidden property="sesId"/>
    <div class="col-sm-12 col-centered ">
        <h2 class="text-center"><strong><bean:message key="estudio.detalleESC"/></strong></h2>
    </div>
    <div class="col-sm-12 col-centered">
        <div class="box box-default">
        <!--aqui empiezan los filtros-->
            <div class="box-header with-border" >
                <h3 class="box-title"></h3>
                <div class="box-tools pull-right">
                </div>
            </div>
            <div class="box-body">
    <div class="panel-group">
        <div class="panel panel-default">
            <div class="panel-body">
            <div class="form-group col-sm-4">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.cuenta"/></span> 
                    <logic:notEqual value="0" name="sesview" property="accId">
                    <div style="width:100%"><bean:write name="sesview" property="accId"/></div></logic:notEqual>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.nombre"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="nombre"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.direccion"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="direccion"/></div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.fechaCaptura"/></span>
                    <logic:notEqual value="0" name="sesview" property="accId">
                    <div style="width:100%"><bean:write name="sesview" property="captureDateString"/></div></logic:notEqual>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.nopersonashabitan"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesOcupants"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.nopersonastrabajan"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesWorkngo"/></div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.ocupacion"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesHhold"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.fechaCreacion"/></span>
                    <logic:notEqual value="0" name="sesview" property="accId">
                        <div style="width:100%"><bean:write name="sesview" property="createdDateTimeString"/></div>
                    </logic:notEqual>
                </div>
            </div>
            </div>
        </div>
    </div>
    
    <div class="panel panel-default">
        <div class="panel-heading" align="center" style="font-weight:bold">
            <span><bean:message key="estudio.I"/></span>
        </div>
        <div class="panel-body">
            <div class="form-group col-sm-4">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.tenencia"/></span>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.pertenencia"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="ownDescription"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.tipovivienda"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="htDescription"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.otro"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesHtOther"/></div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.distribucion"/></span>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.recamara"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesRoomqty"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.salacomedor"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesLivroom"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.cocina"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesKitchen"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.banio"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesBathqty"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.fosa"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesFossa"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.patio"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesYard"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.jardin"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesGarden"/></div>
                </div>
            </div>
            <div class="form-group col-sm-4">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.construccion"/></span>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.paredes"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesWall"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.piso"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesFloor"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.techos"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesRoof"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.fachadas"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesFacade"/></div>
                </div>
            </div>
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.condicionesg"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesGencond"/></div>
            </div>
        </div>
    </div>
    <div class="panel panel-default">
        <div class="panel-heading" align="center" style="font-weight:bold">
            <span><bean:message key="estudio.II"/></span>
        </div>
        <div class="panel-body">
        <div class="form-group col-sm-4">
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.medidorinst"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesMed"/></div>
            </div>
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.lectura"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesLect" /></div>
            </div>
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.aire"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesAircond" /></div>
            </div>
        </div>
        <div class="form-group col-sm-4">
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.ubicacionmedidor"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesMedLoc"/></div>
            </div>
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.llaves"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesWintake"/></div>
            </div>
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.lavadora"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesWashmachine" /></div>
            </div>
        </div>
        <div class="form-group col-sm-4">
            <div class="form-group col-sm-12">
                <span><bean:message key="estudio.observaciones"/></span>
                <div style="width:100%"><bean:write name="sesview" property="sesTecobs"/></div>
            </div>
        </div>
        </div>
    </div>
    <div class="panel panel-default">
        <div class="panel-heading" align="center" style="font-weight:bold">
            <span><bean:message key="estudio.III"/></span>
        </div>
        <div class="panel-body">
            <div class="form-group col-sm-3">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.ingresos"/></span>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.jefefamiliar"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesFcincome" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.otro"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesOtherincome1" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.otro"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesOtherincome2" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.total"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalincome" /></fmt:formatNumber></div>
                </div>
            </div>
            <div class="form-group col-sm-6">
                <div class="form-group col-sm-8" align="center">
                    <span><bean:message key="estudio.egresos"/></span>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.alimentos"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesFoodSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.tel"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesPhoneSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.mensualidad"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesRentSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.tv"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesTvSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.luz"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesLightSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.auto"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesCarSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.ropacalzado"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesClothSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.pasajes"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesTransSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.gas"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesGasSpend" /></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.otros"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="sesview" property="sesOtherSpend"/></fmt:formatNumber></div>
                </div>
                <div class="form-group col-sm-6">
                    <span><bean:message key="estudio.total"/></span>
                    <div style="width:100%"><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write name="totalspend"/></fmt:formatNumber></div>
                </div>
            </div>
            <div class="form-group col-sm-3">
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.observaciones"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesEconobs"/></div>
                </div>
                <div class="form-group col-sm-12">
                    <span><bean:message key="estudio.dictamen"/></span>
                    <div style="width:100%"><bean:write name="sesview" property="sesResolution"/></div>
                </div>
            </div>
        </div>
    </div>
                <div class="form-group col-sm-12" align="right">
                    <logic:notEqual name="sesview" property="sesStatus" value="DICTAMINADO">
                        <button  data-toggle="tooltip" title="Editar ESC" class="boton" onclick="fBtnEditarSelf(this.form); return false;" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                        <span class="glyphicon glyphicon-edit"></span></button>
                    </logic:notEqual>
                <button  data-toggle="tooltip" title="Cancelar" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" class="boton" onclick="fBtnCancelaron(this.form)">
                    <span class="glyphicon glyphicon-remove"></span></button>
                </div>
            </div>
        </div>
    </div>
</logic:equal>
</table>
</html:form>

