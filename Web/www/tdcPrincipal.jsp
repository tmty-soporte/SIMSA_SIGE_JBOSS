<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->
    <html:form method="post" action="/tdcTarjetaCredito.do">
        <html:hidden property="axn"/>
        <html:hidden property="j2p"/>
        <html:hidden property="pgs"/>
        <div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="tdcPagAut.titulo"/></strong></h2>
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
					<div class="box-body" >
						<div class="form-group col-sm-12" align="center">
	                        <%--     <tr><td><a href="tdcTarjetaCredito.do?axn=reporte"><bean:message key="tdcPagAut.reporte"/></a></td></tr> --%>
	                    	<div><a href="tdcTarjetaCredito.do?axn=generacion"><bean:message key="tdcPagAut.generacion"/></a></div>
	                        <%--        <tr><td><a href="tdcTarjetaCredito.do?axn=renombrar"><bean:message key="tdcPagAut.renombrar"/></a></td></tr> --%>
	                        <div><a href="tdcTarjetaCredito.do?axn=aplicar"><bean:message key="tdcPagAut.aplicar"/></a></div>
                                <div><a href="tdcTarjetaCredito.do?axn=reactivar"><bean:message key="tdcPagAut.reactivar"/></a></div>
                       </div>
                   </div>
              </div>
         </div>
        <div align="center" class="error"><html:errors property="mensajeDeError"/></div>
    </html:form>
<!--aqui termina el contenido de la pagina-->