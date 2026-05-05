<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/catMeters">
            <html:hidden property="axn"/>
            <html:hidden property="j2p"/>
            <html:hidden property="pgs"/>
            <html:hidden property="metId"/>
            <html:hidden property="mbrId"/>
            <!--aqui empiezan los filtros-->
<script type="text/javascript">
var band = false;
</script>

<!DOCTYPE html>
    <div class="col-sm-12 col-centered ">
      <h2 class="text-center"><strong><bean:message key="medidor.actualiza"/></strong></h2>
    </div> 
        <div class="col-sm-12 col-centered">
            <div class="box box-default">
            <!--aqui empiezan los filtros-->
          <div class="box-header with-border" >
            <h3 class="box-title"></h3>
            <div class="box-tools pull-right">
              <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
            </div>

                  <logic:notPresent name="actualizaMedidor" scope="request">
                           <jsp:useBean id="actualizaMedidor" class="com.tecmty.db.bean.CatMetersVO" scope="session"/>
                  </logic:notPresent>
      
            <div class="box-body">
              <div class="form-group col-sm-12">
                <span><bean:message key="medidor.NoSerie" /></span><br>
                <bean:write name="actualizaMedidor" property="metId"/>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.marca"/></span><br>
                <logic:present name="Deshabilita" scope="request">
                  <bean:write name="actualizaMedidor" property="mbrDescription"/>
                </logic:present>
                <logic:notPresent name="Deshabilita" scope="request">
                  <html:select property="mbrId4e" style="width:100%"  styleClass="input">
                  <html:options collection="marca.EDIT"style="width:100%" property="mbrId" labelProperty="mbrDescription"/></html:select>
                </logic:notPresent>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.diametro"/></span><br>
                <html:select property="dmtId4e" style="width:100%"  styleClass="input">
                <html:options collection="diametro.EDIT" style="width:100%" property="dmtId" labelProperty="dmtDescription"/></html:select>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.factura"/></span>
                <html:text  property="metInvoice4e" maxlength="20"  styleClass="input" style="width:100%"/>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.fechaEmision"/></span>
                <div class="input-group date datetimepicker" style="width:100%">
                  <html:text style="height: 25px; width:100%" styleClass="input-sm form-control" styleId="metInvoiceDate4e" property="metInvoiceDate4e" readonly="true"/>
                  <span style="padding: 3px 6px" class="input-group-addon"><i class="glyphicon glyphicon-calendar"></i></span>
                </div>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.estatus"/></span>
                <html:select property="mtsId4e"  styleClass="input"  style="width:100%">
                <html:options collection="status.EDIT" property="mtsId" style="width:100%" labelProperty="mtsDescription"/></html:select>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.orden"/></span>
                <html:text  property="metPo4e" maxlength="11" style="width:98%"  styleClass="input"  />
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidior.tipoMedidor"/></span>
                <html:select property="mtypId4e"  styleClass="input"  style="width:100%"  >
                <html:options collection="tipoMedidor.EDIT" property="mtypId" style="width:100%" labelProperty="mtypDescription"/></html:select>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.topeMaximo"/></span>
                <html:text style="width:98%;" maxlength="11"  property="metCapMax4e"  styleClass="input"/>
              </div>
              <div class="form-group col-sm-4">
                <span><bean:message key="medidor.comentarios"/></span>
                <html:textarea onblur="fcambiaMayuscula(metComments4e)"  property="metComments4e" styleClass="input"  style="width:100%" rows="6" />
              </div>
              <div class="form-group col-sm-12">
                <button  data-toggle="tooltip" title="Guardar"  name="botonGuardar" class="boton" onclick="return valCampos(this.form,'<bean:write name="actualizaMedidor" property="metId"/>');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                  <span class="glyphicon glyphicon-floppy-disk"></span></button>
                <button  data-toggle="tooltip" title="Cancelar" class="boton" onclick="fBtnSubmit(this.form,'cancelar');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
                  <span class="glyphicon glyphicon-arrow-left"></span></button>
              </div>
            </div>
          </div>
        </div>
      </div>
      


<!--aqui terminan los filtros-->
 <logic:present name="duplicacionNoSerie">
    <script type="text/javascript">
    ALERTAGENERAL('<bean:write name="duplicacionNoSerie"/>');
    </script>
</logic:present>
        <logic:present name="tarjetas.tarjetaserror" scope="request">
                <tr>
                     <td class="errorMessage" align="center"><bean:message key="tarjetas.error"/></td>
                </tr>
        </logic:present>
        </html:form>
