<div id="sidebar">
	<div class="panel-header">
        <div class="panel-header-container"> 
            <span onclick="showDash('n')" aria-label="Inicio" id="panelbutton" class="panel-close-button" data-toggle="tooltip" data-placement="bottom" title="Inicio">
            	<i class="fas fa-home"></i>
            </span> 
            <span class="panel-header-title" id="titleDashSB"></span> 
            <span onclick="closeSidebar()" aria-label="Menu" id="panelbutton" class="panel-close-button" data-toggle="tooltip" data-placement="bottom" title="Cerrar">
            	<i class="fas fa-chevron-left"></i>
            </span> 
        </div>
    </div>
    <div style="height: 95%; overflow: auto;">
        <div class="contenedor">
            <div class="contenedor-dashboards">
                <%@ include file = "/common/itemMenuDash.jsp" %>
            </div>
        </div> 
    </div>
</div>