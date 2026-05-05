<%@ page contentType="text/html;charset=UTF-8" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<!--aqui terminan los taglibs requeridos -->

<html:form method="post" action="/dashboard.do" styleId="dashboard">
	<html:hidden property="axn"/>
	<html:hidden property="j2p"/>
	<html:hidden property="pgs"/>
	<html:hidden property="info"/>
	
	<div>
   		<%@ include file = "/common/sidebarMenuDash.jsp" %>
	</div>

    <div id="tdSideInfo">                
        <%@ include file = "/common/sidebarInfoDash.jsp" %>
    </div>  
	
	<div class="col-sm-12 col-centered ">
		<h2 class="text-center">
			<strong>
            	<bean:message key="dashboard.title"/> Medición <div id="updateInfo" name="updateInfo"></div>
            </strong>
        </h2>
	</div> 
	
	<div class="col-sm-12 col-centered" align="left">
        <div class="toggle-btn" id="hamMenu" onclick="toggleSidebar('medición')">
            <div class="bar1"></div>
            <div class="bar2"></div>
            <div class="bar3"></div>
        </div>
    </div>

    <div class="col-sm-12 col-centered">
		<div id="map" style="height:400px; z-index:0">
			<!-- Se declara un DIV vacío para mostar la imagen de lectura -->
			<div id="modalImgFS" class="modal-custom">
			    <!-- Modal content -->
			    <div class="modal-content-custom">
			        <span id="closeImgFS" class="close">&times;</span>
			        <div class="wrapper-custom" id="containerImgFS"></div>
			    </div>
			</div>
		</div>
		
		<script>
			//var boolrutas = <%=session.getAttribute("banderaRutas")%>;
			//var json_monitoreoLecBlue = <%=request.getAttribute("geojsonBlue")%>;
			//var latLngBlue = <%=request.getAttribute("latLngBlue")%>;
			//var json_monitoreoLecRed = <%=request.getAttribute("geojsonRed")%>;
			//var latLngRed = <%=request.getAttribute("latLngRed")%>;
			var lat = '25.537129162308805';
			var lng = '-103.38990456448379';
			drawMap();                
        </script>
	</div> 
		    
    <!--aqui empiezan los filtros-->
	<div class="col-sm-12 col-centered">
		<div class="box box-default">
			<div class="box-header with-border" >
				<div class="box-body">
                    <div class="form-group col-sm-12">
						FILTRO DE LECTURISTA: <input id="filControl" name='filControl'>
                    </div>

                    <div id="skeletonChartsMed" class="form-group col-sm-12">
                        <%@ include file = "/common/skeletonCharts.jsp" %>
                    </div>

                    <div id="lect" class="form-group col-sm-12"> 
                        <div class="form-group col-sm-4">
	                        <div id="JSFiddle">
								<div id="chartLect1" name="chartLect1"></div>
								<div id="cnt1" class="overlay-chart"></div>
							</div>
                        </div>
                        
                        <div class="form-group col-sm-4">
                            <div id="chartLect2" name="chartLect2"></div>
                        </div>
                        
                        <div class="form-group col-sm-4">
                            <div id="chartLect3" name="chartLect3"></div>
                        </div>
                    </div>
                    
                	<div class="form-group col-sm-12">
                        <div class="form-group col-sm-8">
                            <div id="chartLecturasHora" name="chartLecturasHora"></div>
                        </div>
                        
                        <div class="form-group col-sm-4">
                        	<div id="JSFiddle">
								<div id="chartLect4" name="chartLect4"></div>
								<div id="cnt2" class="overlay-chart"></div>
							</div>
                        </div>
                    </div>

                    <div id="lect3" class="form-group col-sm-12">
                        <div class="form-group col-sm-8">
                            <div id="chartCicuit" name="chartCicuit"></div>
                     	</div>
                     	
                        <div class="form-group col-sm-4">
                            <table>
                                <tr>
                                    <td valign="middle"  align="center" style="font-size: 52px; font-weight: bolder;" >
                                        <div id="lectAlarm" name="lectAlarm"></div>
                                    </td>
                                </tr>
                                
                                <tr>
                                    <td align="center" style="font-size: 16px;">
                                        <div id="lectAlarmLabel" name="lectAlarmLabel"></div>
                                    </td>
                                </tr>
                            </table>
                        </div>                    
                    </div>
				</div>
				</div>
			</div>
		</div>
	</div>

	<!--aqui terminan los resultados-->
</html:form>

<div id="modalImgNFS" class="modal-custom-2">
    <!-- Modal content -->
    <div class="modal-content-custom-2">
        <span  id="closeImgNFS" class="close">&times;</span>
        <div class="wrapper-custom" id="containerImgNFS"></div>
    </div>
</div> 
