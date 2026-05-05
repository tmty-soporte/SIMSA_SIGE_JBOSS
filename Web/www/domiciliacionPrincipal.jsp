<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->
<!--aqui empieza el contenido de la pagina-->

    <html:form method="post" action="/domiciliacion.do">
        <html:hidden property="axn"/>
        <html:hidden property="j2p"/>
        <html:hidden property="pgs"/>
        <!DOCTYPE html>
		
			<div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="domiciliacion.titulo"/></strong></h2>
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
								<div class="form-group col-sm-12" align="center">
                                <div><a href="domiciliacion.do?axn=reporte"><bean:message key="domiciliacion.reporte"/></a></div>
                                <div><a href="domiciliacion.do?axn=generacion"><bean:message key="domiciliacion.generacion"/></a></div>
                                <div><a href="domiciliacion.do?axn=renombrar"><bean:message key="domiciliacion.renombrar"/></a></div>
                                <div><a href="domiciliacion.do?axn=aplicar"><bean:message key="domiciliacion.aplicar"/></a></div>
								</div>
							</div>
					</div>
			</div>
    </html:form>

<!--aqui termina el contenido de la pagina-->