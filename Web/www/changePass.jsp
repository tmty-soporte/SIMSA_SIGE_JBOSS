<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->

          <html:form method="post" action="/changepass">
          <html:hidden property="axn" value="cambiopass"/>
          <div id="error">
            <div align="center" class="error"><html:errors/></div>
          </div>
		<!DOCTYPE html>
			<div class="col-sm-12 col-centered ">
				<h2 class="text-center"><strong><bean:message key="changepass.title"/></strong></h2>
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
						<div class="form-group col-sm-offset-2 col-sm-3">
							<span><bean:message key="changepass.passwd"/></span>
						</div>
						<div class="form-group col-sm-7">
							<html:text style="width: 210px" styleClass="input" property="passwd"/>
						</div>
						
						<div class="form-group col-sm-offset-2 col-sm-3">
							<span><bean:message key="changepass.newpasswd"/></span>
						</div>
						<div class="form-group col-sm-7">
							<html:text style="width: 210px" styleClass="input" property="newpasswd"/>
						</div>
						
						<div class="form-group col-sm-offset-2 col-sm-3">
							<span><bean:message key="changepass.confirmpasswd"/></span>
						</div>
						<div class="form-group col-sm-7">
							<html:text style="width: 210px" styleClass="input" property="confirmpasswd"/>
						</div>
						
						<div class="form-group col-sm-10" align="right">
							<button data-toggle="tooltip" title="Cambiar Contraseña" class="boton" onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fValida(this.form)">
							<span class="fa fa-upload"></span></button>
						</div>
					</div>
				</div>
			</div>
		</html:form>