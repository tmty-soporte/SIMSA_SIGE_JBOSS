<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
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
        <html:hidden property="archivo"/>
        <!DOCTYPE html>		
			<div class="col-sm-12 col-centered ">
					<h2 class="text-center"><strong><bean:message key="domiciliacion.renombrar"/></strong></h2>
	        </div> 
	        <div class="col-sm-12 col-centered">
	        	<div class="box box-default">
	        	<!--aqui empiezan los filtros-->
					<div class="box-header with-border" >
						
					</div>
					
					<div class="box-body">
						<div class="form-group col-xs-6" align="right">
							 <span><bean:message key="domiciliacion.nombreOriginal"/></span><br>
							 <bean:write name="archivo" scope="request"/>
						</div>
						<div class="form-group col-xs-6" align="left">
							 <span><bean:message key="domiciliacion.nombreSugerido"/></span><br>
							 <html:text styleClass="input" property="newArchivo" onkeydown="return onEnter(event, this.form);"/>
						</div>
					</div>
				</div>
			</div>
				
    </html:form>
