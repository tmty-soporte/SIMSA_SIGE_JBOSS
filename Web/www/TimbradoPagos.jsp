<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/timbradoPagos.do">
<html:hidden property="axn"/>
<html:hidden property="j2p"/>
<html:hidden property="pgs"/>

<!--aqui empiezan los filtros-->

<!DOCTYPE html>

	<logic:present name="alertaInsercion" scope="request">
	<script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
	</logic:present>
	
	<div class="col-sm-12 col-centered ">
			<h2 class="text-center"><strong><bean:message key="timbradopagos.titulo"/></strong></h2>
	      </div> 
	      <div class="col-sm-12 col-centered">
	      	<div class="box box-default">
	      	<!--aqui empiezan los filtros-->
			<div class="box-header with-border" >
				<h3 class="box-title"></h3>
				<div class="box-tools pull-right">
					<button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar"><i class="fa fa-minus"></i></button>
				</div>
			</div>
				
		<div class="box-body">
			<div align="center" class="form-group col-sm-12">
                        <button data-toggle="tooltip" title="Buscar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEnviar(this.form,'find');">
                        <span class="glyphicon glyphicon-cog"></span></button>
                               
                                <button data-toggle="tooltip" title="Timbrar" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnEnviar(this.form,'integrar');">
                                <i class="glyphicon glyphicon-qrcode"></i></button>
                               	</div>
<!--aqui terminan los filtros-->
		</div>
	</div>
</div>

<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
                		

			<div class="box-body">
				<%	String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
			if(keyPage != null){
				Pager pager = (Pager)session.getAttribute(keyPage);
				if(pager != null && pager.getNumPages() > 0){
					request.setAttribute("tabla",pager.getPage());
				}
			}%>
		<div class="table-responsive">	
			
			<!--aqui empiezan los resultados-->
	<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
                <thead>
		    <tr class="headerGrid">
            <th ><bean:message key="timbradopagos.proces"/></th>
            <th ><bean:message key="timbradopagos.fechainicio"/></th>
            <th ><bean:message key="timbradopagos.pagos"/></th>
            <th ><bean:message key="timbradopagos.timbrados"/></th>
            <th ><bean:message key="timbradopagos.fallados"/></th>
            <th ><bean:message key="timbradopagos.fechafin"/></th>
            <th ><bean:message key="timbradopagos.estatus"/></th>
		    </tr>
		</thead>
                 
 
  <%boolean toogle = false; %>
    <tbody>
 
         <logic:present name="status" scope="request">
          <%toogle = !toogle;%>
            <tr align="center" class="tableResults0" id="tablaAdentro">
                <td width=20% align="center" id="process" valign="middle"><img src="img/loading_apple.gif" border="0" alt="Cargar" title="cargar" width=15px align="left" id="cargar"><a href="" onclick="return hideshow('idx');"><bean:write name="status" property="processPaymentNum"/></a></td>
                <td width=20% align="center" id="started" ><bean:write name="status" property="startedDateTimeString"/></td>
                <td width=20% align="center" id="total"><bean:write name="status" property="totalProcess"/></td>
                <td width=20% align="center" id="payment"><bean:write name="status" property="paymentProcesed"/></td>
                <td width=20% align="center" id="paymentsF"><bean:write name="status" property="paymentsFailed"/></td>
                <td width=20% align="center" id="finish"><bean:write name="status" property="finishDateString"/></td>
                <td width=20% align="center" id="paymentS"><bean:write name="status" property="paymentStatus"/></td>
            </tr>

        </logic:present>
       
         </tbody>
</table>
</div>
			</div>
		</div>
	</div>
</div>
<!--aqui termina el grid de resultados-->

<div class="hide" id="idx">
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="box-header with-border" >
                		

			<div class="box-body">
				<%	String keyPage2 = (String)request.getAttribute(FormBase.KEY_PAGER);
			if(keyPage2 != null){
				Pager pager = (Pager)session.getAttribute(keyPage2);
				if(pager != null && pager.getNumPages() > 0){
					request.setAttribute("tabla",pager.getPage());
				}
			}%>
			
			
<!--aqui empieza el grid de resultados-->

    <table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable">
             <thead>
		    <tr class="headerGrid">
		<th><bean:message key="subsec.proceso"/></th>
                <th><bean:message key="subsec.cuenta"/></th>
                <th><bean:message key="subsec.errorDateString"/></th>
                
	 </tr>
		</thead>
                 
        <%boolean toogle2 = false; %>
    <tbody>
 
      <logic:present name="lCfdiError" scope="request">
                      <logic:iterate name="lCfdiError" id="lCfdiError" type="com.tecmty.db.bean.CfdiLogErrorVO" >
                        <%toogle2 = !toogle2;%>
                       
                       <tr  align="center" class="tableResults<%=toogle2?0:1%>"> 
                          <td width=13% align="center"><bean:write name="lCfdiError" property="processPaymentNum"/></td>
                          <td width=13% align="center"><bean:write name="lCfdiError" property="accFol"/></td>
                          <td width=13% align="center"><bean:write name="lCfdiError" property="errorDateString"/></td>
                                
                        </tr>
                      </logic:iterate>
 </logic:present>  

 
         </tbody>
                                     </table>

                                </div>
			</div>
		</div>
	</div>
</div>
<!--aqui termina el grid de resultados-->

 <logic:present name="resumenCFDI"> 
                   <script type="text/javascript">
                    alert('<bean:write name="resumenCFDI"/>');
                    </script>
</logic:present>
<logic:present name="Timbrando"> 
               <script type="text/javascript">
                alert('Pagos en proceso de Timbrado');
                </script>
</logic:present>
 <logic:present name="Proceso"> 
               <script type="text/javascript">
                alert('Pagos en proceso de Timbrado');
                findStatus();
                </script>
</logic:present>
 <logic:present name="Timbrar"> 
               <script type="text/javascript">
                alert('Existen pagos pendientes de Timbrar.\n\nFavor de lanzar el proceso de Timbrado.');
                </script>
</logic:present>
 <logic:present name="NoTimbrar"> 
               <script type="text/javascript">
                alert('No existen pagos pendientes de Timbrar');
                </script>
</logic:present>
 <logic:present name="errorStatus"> 
        <script type="text/javascript">
            alert('<bean:write name="errorStatus"/>');
        </script>
</logic:present>
</html:form>


