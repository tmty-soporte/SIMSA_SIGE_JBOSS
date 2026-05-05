<%@ page contentType="text/html;charset=UTF-8" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!-- taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<html:form method="post" action="/dashboard.do" styleId="dashboard" >
	<html:hidden property="axn"/>
	<html:hidden property="j2p"/>
	<html:hidden property="pgs"/>
	<html:hidden property="info"/>

	<div>
   		<%@ include file = "/common/sidebarMenuDash.jsp" %>
	</div>
	
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center">
			<strong>
            	<bean:message key="dashboard.title"/> General <div id="updateInfo" name="updateInfo"></div>
        	</strong>
        </h2>
	</div> 
	
	<div class="col-sm-12 col-centered" align="left">
        <div class="toggle-btn" id="hamMenu" onclick="toggleSidebar('general')">
            <div class="bar1"></div>
            <div class="bar2"></div>
            <div class="bar3"></div>
        </div>
    </div>
		    
    <!-- filtos -->
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
			<div class="box-header with-border" >
				<div class="box-body">
                    <div id="skeletonChartsGral">
                        <%@ include file = "/common/skeletonCharts.jsp" %>
                    </div>

                    <div class="form-group col-sm-4">
                        <div id="chartOT1" name="chartOT1"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartOT2" name="chartOT2"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartOT3" name="chartOT3"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="JSFiddle">
							<div id="chartLect1" name="chartLect1"></div>
							<div id="cnt" class="overlay-chart"></div>
						</div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartLect2" name="chartLect2"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartLect3" name="chartLect3"></div>
                    </div>

                    <div class="form-group col-sm-12">
                        FILTRO DE PAGOS: <input id="filControl" name='filControl'>
                    </div>

                    <div class="form-group col-sm-4">
                        <div id="chartPagosHora" name="chartPagosHora"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartPagosEstablecimiento" name="chartPagosEstablecimiento"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartPagosTipo" name="chartPagosTipo"></div>
                    </div>

                    <div class="form-group col-sm-4">
                        <div id="chartPagosHoraMonto" name="chartPagosHoraMonto"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartPagosEstablecimientoMonto" name="chartPagosEstablecimientoMonto"></div>
                    </div>
                    
                    <div class="form-group col-sm-4">
                        <div id="chartPagosTipoMonto" name="chartPagosTipoMonto"></div>
                    </div>

				</div>
			</div>
		</div>
	</div>
</html:form>
