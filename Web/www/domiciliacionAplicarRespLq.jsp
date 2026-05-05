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
				<div class="box-body"  >
					<div class="form-group col-sm-4" >
						<span><bean:message key="domiciliacion.archivoAplicado"/></span>
						<div style="width:100%"><bean:write name="archivo" scope="request"/></div>
	                </div>
	                <div class="form-group col-sm-4">
						<span><bean:message key="domiciliacion.fileCobrado"/></span>
	                    <div style="width:100%"><bean:write name="fileCobrado" scope="request"/></div>
	                </div>
	                <div class="form-group col-sm-4" >
						<span><bean:message key="domiciliacion.cuentaCobrado"/></span>
	                    <div style="width:100%"><bean:write name="cuentaCobrado" scope="request"/></div>
	                </div>
	                <div class="form-group col-sm-4">
						<span><bean:message key="domiciliacion.fileNoCobrado"/></span>
	                    <div style="width:100%"><bean:write name="fileNoCobrado" scope="request"/></div>
	                </div>
	                <div class="form-group col-sm-4">
						<span><bean:message key="domiciliacion.cuentaNoCobrado"/></span>
	                    <div style="width:100%"><bean:write name="cuentaNoCobrado" scope="request"/></div>
	               	</div>
	                <div class="form-group col-sm-4">
						<span><bean:message key="domiciliacion.totalArchivo"/></span>
	                    <div style="width:100%"><bean:write name="totalArchivo" scope="request"/></div>
	               	</div>
	                <div class="form-group col-sm-4">
						<span><bean:message key="domiciliacion.totalSistema"/></span>       
	                    <div style="width:100%"><bean:write name="totalSistema" scope="request"/></div>
	                </div>
	            </div>
	        </div>
	     </div>
                   
        <div align="center" class="error"><span><html:errors property="mensajeDeError"/></span></div>
    </html:form>