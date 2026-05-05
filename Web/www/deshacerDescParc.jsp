<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>
<html:form method="post" action="/deshacerDiscParc.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>
<!--aqui empiezan los filtros-->
<div class="col-sm-12 col-centered ">
    <h2 class="text-center"><strong></strong></h2>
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
        <div class="box-body"   >
            <logic:present name="msjDisc" scope="request">
            <logic:equal name="msjDisc" value="ok" scope="request">
                <div  align="center" class="error">Descuento deshecho correctamente</div>
            </logic:equal>
            <logic:equal name="msjDisc" value="error" scope="request">
                <div  align="center" class="error">Error al deshacer el Descuento</div>
            </logic:equal>
            <logic:equal name="msjDisc" value="noexiste" scope="request">
                <div align="center" class="error">El id. del descuento a deshacer no existe, favor de verificar</div>
            </logic:equal>
            <logic:equal name="msjDisc" value="pagoParcial" scope="request">
                <div  align="center" class="error">Imposible deshacer el Descuento, esta pagado Parcial o Totalmente, favor de verificar</div>
            </logic:equal>
            <logic:equal name="msjDisc" value="noExisteCuenta" scope="request">
                <div align="center" class="error">La cuenta a la que pertenece el descuento que intenta deshacer esta inactiva</div>
            </logic:equal>
        </logic:present>

        <logic:present name="msjParc" scope="request">
            <logic:equal name="msjParc" value="ok" scope="request">
                <div style="color:red" align="center" class="error">Convenio deshecho correctamente</div>
            </logic:equal>
            <logic:equal name="msjParc" value="error" scope="request">
                <div style="color:red" align="center" class="error">Error al deshacer el convenio</div>
            </logic:equal>
            <logic:equal name="msjParc" value="advertencia" scope="request">
                <div style="color:red" align="center" class="error">Convenio NO deshecho, No se puede deshacer el convenio sobre un convenio</div>
            </logic:equal>
            <logic:equal name="msjParc" value="noexiste" scope="request">
                <div style="color:red" align="center" class="error">El id. del convenio a deshacer no existe, favor de verificar</div>
            </logic:equal>
            <logic:equal name="msjParc" value="noExisteCuenta" scope="request">
                <div style="color:red" align="center" class="error">La cuenta a la que pertenece el convenio que intenta deshacer esta inactiva</div>
            </logic:equal>
        </logic:present>
            <div class="form-group col-sm-12">
                <div class="form-group col-sm-4">
                    <div style="width:100%" align="center"><span><h3>Deshacer Descuento</h3></span></div>
                    </br>
                    <span>Id Descuento:</span>
                    <html:text styleClass="input" style="width:100%" property="discId" onkeypress="return fOnEnter( this.form,event,this); "/>
                    
                    <div align="right"> 
                        </br>
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fUndoDiscount(this.form); return false;" data-toggle="tooltip" title="Deshacer Descuento"><span class="glyphicon glyphicon-arrow-left"></span></button>
                    </div>
                </div>
                <div class="form-group col-sm-4 col-sm-offset-4">
                    <div style="width:100%" align="center"><span><h3>Deshacer Convenio</h3></span></div>
                    </br>
                    <span>Id Convenio:</span>
                    <html:text styleClass="input" style="width:100%" property="hparId" onkeypress="return fOnEnter( this.form,event,this ); "/>
                    
                     <div align="right">
                        </br>
                        <button class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fUndoParciality(this.form); return false;" data-toggle="tooltip" title="Deshacer Convenio"><span class="glyphicon glyphicon-arrow-left"></span></button>
                     </div>
                </div>
            </div>
        </div>
    </div>
</div>
<!--aqui terminan los filtros-->
</html:form>