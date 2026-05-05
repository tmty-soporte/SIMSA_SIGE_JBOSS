<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.struts.form.FormBase"%>
<%@ page import="com.tecmty.db.bean.LotesVO"%>
<%@ page import="com.tecmty.db.bean.LecturesVO"%>
<%@ page import="com.tecmty.util.Pager"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>

<style type="text/css">
    div#map_canvas { width:100%; height:420px; }
</style>

<script language="javaScript" src="js/geometa.js" type="text/javascript"></script>
<script language="javaScript" src="js/monitorLecturas.js" type="text/javascript"></script>

<link rel="stylesheet" href=https://unpkg.com/leaflet@1.4.0/dist/leaflet.css crossorigin=""/>
<link rel="stylesheet" href=https://use.fontawesome.com/releases/v5.7.2/css/all.css crossorigin="anonymous">
<link rel="stylesheet" type="text/css" href="css/leaflet.awesome-markers.css">

<script src=https://unpkg.com/leaflet@1.4.0/dist/leaflet.js crossorigin=""></script>
<script type="text/javascript" src="js/leaflet.awesome-markers.min.js"></script>
<script type="text/javascript" src="js/leaflet.awesome-markers.js"></script>

<script src=https://unpkg.com/esri-leaflet@2.2.3/dist/esri-leaflet.js crossorigin=""></script>

<script type="text/javascript" src="js/leaflet-routeboxer.js"></script>
<script type="text/javascript" src="js/Polyline.encoded.js"></script>

<style type="text/css">
  #map { 
    width: 100%;
    height: 580px;
    }
</style>

<html:form method="post" action="/monitorLecturas.do">
    <html:hidden property="axn"/>
    <html:hidden property="j2p"/>
    <html:hidden property="pgs"/>
    <html:hidden property="startLatitude" styleId="startLatitude"/>
    <html:hidden property="startLongitude" styleId="startLongitude"/>
    <html:hidden property="startZoom" styleId="startZoom"/>
    <!--<button id="boton-retroceso-mobile" class="boton" onclick="fBtnSubmit(this.form,'backToMenu');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">Inicio</button> -->
    <!DOCTYPE html>
    	<logic:present name="alertaInsercion" scope="request">		
    	   <script type="text/javascript">fAlerta("<bean:write name="alertaInsercion"/>");</script>
    	</logic:present>

        <div class="col-sm-12 col-centered ">
            <h2 class="text-center">
                <strong><bean:message key="monitorlecturas.MonitoreoLecturas"/></strong>
            </h2>
        </div> 
    	<div class="col-sm-12 col-centered">
            <div class="box box-default">
                <!--aqui empiezan los filtros-->
    			<div class="box-header with-border" >
                    <h3 class="box-title"></h3>
                    <div class="box-tools pull-right">
                        <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
                            <i class="fa fa-minus"></i>
                        </button>
                    </div>
                </div>
                <!--aqui empiezan los filtros-->
                <div class="box-body">
                    <div class="form-group col-sm-3">
                        <span><bean:message key="monitorlecturas.subsistema"/></span>
    					<html:select styleClass="input" property="subsistema" style="width:100%">
    						<html:options collection="subsistemaGR" property="subId" labelProperty="subName"/>
                        </html:select>
                    </div>
                    <div class="form-group col-sm-3">
    					<span><bean:message key="monitorlecturas.sector"/></span>
    					<html:select styleClass="input" onchange="fBtnCagarSubRuta(this.form);" property="sector" style="width:100%">
    						<html:options collection="sectoresGR" property="secId" labelProperty="secName"/>
    					</html:select>
    				</div>
    				<div class="form-group col-sm-3">
    					<span><bean:message key="monitorlecturas.subRuta"/></span>
    					<html:select styleClass="input" property="subRuta" style="width:100%">
    						<html:options collection="subRutas" property="key" labelProperty="value"/>
    					</html:select>
    				</div>
                    <div class="form-group col-sm-3">
    					<span><bean:message key="monitorlecturas.periodoLect"/></span>
    					<html:select styleClass="input" property="periodo" styleId="periodo" style="width:100%">
    						<html:options collection="periodos" property="key" labelProperty="value"/>
    					</html:select>
    				</div>
    				<div class="form-group col-sm-12" align="right">
    					<button  data-toggle="tooltip" title="Buscar" class="boton" onclick="fBtnFind(this.form);return false;return hideshow('idx');" onmouseover="fActivo(this.firstChild);" onmouseout="fInactivo(this.firstChild);">
    						<span class="glyphicon glyphicon-cog"></span>
                        </button>
    				</div>
    			</div>
    		</div>
    	</div>
        <div class="col-sm-12 col-centered ">
    		<div class="box box-default">
    			<div class="box-header with-border" >
    				<div class="box-body">
    					<%	
                            String keyPage = (String)request.getAttribute(FormBase.KEY_PAGER);
    						if(keyPage != null){
    							Pager pager = (Pager)session.getAttribute(keyPage);
    							if(pager != null && pager.getNumPages() > 0){
    								request.setAttribute("tabla",pager.getPage());
    							}
    						}
                        %>
                        <div class="table-responsive">
            				<!-- ===================================================================================================== -->
                            <!-- ===============================     LOGICA MAPA DE RASTREO DE LECTURAS     ========================== -->
                            <!-- ===================================================================================================== -->
                            <logic:present name="loadMap">
                                <div id="coorde" align="center"></div>
                                <div id="map" class="img-responsive" style="width:100%"></div>
                                <script>
                                    var boolrutas = <%=session.getAttribute("banderaRutas")%>;
                                    var json_monitoreoLecBlue = <%=request.getAttribute("geojsonBlue")%>;
                                    var latLngBlue = <%=request.getAttribute("latLngBlue")%>;
                                    var json_monitoreoLecRed = <%=request.getAttribute("geojsonRed")%>;
                                    var latLngRed = <%=request.getAttribute("latLngRed")%>;
                                    var lat = document.getElementById('startLatitude').value;
                                    var lng = document.getElementById('startLongitude').value;
                                    var routeBlue = [];
                                    var routeRed = [];
                                    var lineBlue = [];
                                    var lineRed = [];
                                    var lineBlueAux = [];
                                    var lineRedAux = [];
                                    var rutasBlue1 = []; 
                                    var rutasBlue2 = []; 
                                    var rutasRed1 = []; 
                                    var rutasRed2 = []; 

                                    var topografia = L.layerGroup();
                                    var wiki = L.tileLayer('https://maps.wikimedia.org/osm-intl/{z}/{x}/{y}{r}.png');
                                    var natural =  L.tileLayer('https://{s}.tile.openstreetmap.se/hydda/full/{z}/{x}/{y}.png');
                                    var dark = L.layerGroup();
                                    var gray = L.layerGroup();
                                    var earth = L.layerGroup();
                                    var calles = L.esri.basemapLayer("Streets");
                                    var bounds = {};
                                    var distance = 10;
                                    var contceros = 0;

                                    if(json_monitoreoLecBlue == 'NO_RESULT' && latLngBlue == 'NO_RESULT'){
                                        //alert("No hay registros azules");
                                    }else{
                                        //console.log(latLngBlue)
                                        lineBlue = latLngBlue.split(":");
                                        var blueIndex = lineBlue.length;
                                        if ( blueIndex >= 4 && boolrutas != false) {
                                            var bluePart1 = lineBlue.slice(0, blueIndex/2);
                                            var bluePart2 = lineBlue.slice(blueIndex/2,blueIndex);
                                            var vueltaBlue = 0;

                                            for(i=0; i<2; i++){
                                                if(i == 0){
                                                    vueltaBlue = 1;
                                                    routeBlue = loadRouteBlue(bluePart1,vueltaBlue);
                                                }else{
                                                    vueltaBlue = 2;
                                                    routeBlue = loadRouteBlue(bluePart2,vueltaBlue);
                                                }
                                            }
                                        } else if( blueIndex > 1 && boolrutas != false) {
                                            routeRed = loadRouteBlue(lineBlue,1);
                                        }
                                    }
                                    if(json_monitoreoLecRed == 'NO_RESULT' && latLngRed == 'NO_RESULT'){
                                        //alert("No hay registros rojos");
                                    }else{
                                        lineRed = latLngRed.split(":");
                                        //console.log(lineRed)

                                        for(n=0; n<lineRed.length; n++){
                                            if(lineRed[n] == "0.0,0.0"){
                                                contceros++;
                                                //console.log(contceros)
                                                //lineRed.splice(n,1)
                                            }else {
                                                lineRedAux.push(lineRed[n])
                                            }
                                        }
                                        if(contceros != 0) {
                                            $('#coorde').attr('class','error');
                                            $('#coorde').text('**** En ' + contceros + ' cuenta(s), no hay coordenadas ****');
                                        }
                                        lineRed = lineRedAux;
                                        //console.log(lineRed)
                                        var redIndex = lineRed.length;
                                        if (redIndex >= 4 && boolrutas != false) {
                                            var redPart1 = lineRed.slice(0, redIndex/2);
                                            var redPart2 = lineRed.slice(redIndex/2,redIndex);
                                            var vueltaRed = 0;

                                            for(i=0; i<2; i++){
                                                if(i == 0){
                                                    vueltaRed = 1;
                                                    routeRed = loadRouteRed(redPart1,vueltaRed);
                                                }else{
                                                    vueltaRed = 2;
                                                    routeRed = loadRouteRed(redPart2,vueltaRed);
                                                }
                                            }
                                        }
                                        else if( redIndex > 1 && boolrutas != false) {
                                            routeRed = loadRouteRed(lineRed,1);
                                        }
                                    }
                                    // Estilo de mapas
                                    L.esri.basemapLayer("DarkGray").addTo(dark);
                                    L.esri.basemapLayer("GrayLabels").addTo(dark);
                                    L.esri.basemapLayer("Gray").addTo(gray);
                                    L.esri.basemapLayer("GrayLabels").addTo(gray);
                                    L.esri.basemapLayer('Imagery').addTo(earth);
                                    L.esri.basemapLayer('ImageryLabels').addTo(earth);
                                    L.esri.basemapLayer('Topographic').addTo(topografia);
                                              
                                    //PopUp con click
                                    function onEachFeatureBlue(feature, layer) {
                                        var sInfo = "Sin Información";
                                        //console.log(feature);
                                        for (const prop in feature.properties) {
                                            order_id = String(feature.properties.ORDER_ID);
                                            acc_id = String(feature.properties.ACC_ID);
                                            client_name = String(feature.properties.CLIENT_NAME);
                                            lot_id = String(feature.properties.LOT_ID);
                                            rte_description = String(feature.properties.RTE_DESCRIPTION);
                                            ind_description = String(feature.properties.IND_DESCRIPTION);
                                            lot_street = String(feature.properties.LOT_STREET);
                                            lot_street_num = String(feature.properties.LOT_STREET_NUM); 
                                            lot_zip_code = String(feature.properties.LOT_ZIP_CODE);
                                        }
                                        var popupContent = 
                                        "<div class=''><h2>#" + order_id + "</h2></div>"+
                                        "<table id='content' class='table table-striped table-bordered table-hover'>"+
                                        "   <thead id='bodyContent'>"+
                                        "       <tr>"+
                                        "           <td colspan=''>"+
                                                        "<b>Cuenta: </b>"+
                                                    "</td>"+
                                                    "<td>"+
                                                        acc_id+", "+
                                                        "<i>"+client_name+"</i>"+
                                                    "</td>"+
                                                "</tr>"+
                                        "   </thead>"+
                                        "   <tbody>"+
                                        "       <tr><td width='40%'><b>Lote: </b></td><td>"+lot_id+"</td></tr>"+
                                        "       <tr><td width='40%'><b>Tarifa: </b></td><td>"+rte_description+"</td></tr>"+
                                        "       <tr><td width='40%'><b>Giro: </b></td><td>"+ind_description+"</td></tr>"+
                                        "       <tr><td width='40%'><b>Direccion: </b></td><td>"+lot_street+", "+lot_street_num+" </td></tr>"+
                                        "       <tr><td width='40%'><b>CP: </b></td><td>"+lot_zip_code+"</td></tr>"+
                                        "   </tbody>"+
                                        "</table>";


                                        if (feature.properties && feature.properties.popupContent) {
                                            popupContent += feature.properties.popupContent;
                                        }
                                        layer.bindPopup(popupContent);
                                    }
                                    function onEachFeatureRed(feature, layer) {
                                        var sInfo = "Sin Información";
                                        //console.log(feature);
                                        for (const prop in feature.properties) {
                                            order_id = String(feature.properties.ORDER_ID);
                                            acc_id = String(feature.properties.ACC_ID);
                                            amn_description = String(feature.properties.ANM_DESCRIPTION);
                                            lec_lecture = String(feature.properties.LECT_LECTURE);
                                            //client_name = String(feature.properties.CLIENT_NAME);
                                            /*lot_id = String(feature.properties.LOT_ID);
                                            rte_description = String(feature.properties.RTE_DESCRIPTION);
                                            ind_description = String(feature.properties.IND_DESCRIPTION);
                                            lot_street = String(feature.properties.LOT_STREET);
                                            lot_street_num = String(feature.properties.LOT_STREET_NUM); 
                                            lot_zip_code = String(feature.properties.LOT_ZIP_CODE);*/
                                        }
                                        var popupContent = 
                                        "<div class=''><h2>#" + order_id + "</h2></div>"+
                                        "<table id='content' class='table table-striped table-bordered table-hover'>"+
                                        "   <thead id='bodyContent'>"+
                                        "       <tr>"+
                                        "           <td colspan=''>"+
                                                        "<b>Cuenta: </b>"+
                                                    "</td>"+
                                                    "<td>"+
                                                        acc_id+
                                                    "</td>"+
                                                "</tr>"+
                                        "   </thead>"+
                                        "   <tbody>"+
                                        "       <tr><td width='40%'><b>Anomalia: </b></td><td>"+amn_description+"</td></tr>"+
                                        "       <tr><td width='40%'><b>Letura: </b></td><td>"+lec_lecture+"</td></tr>"+
                                        "   </tbody>"+
                                        "</table>";

                                        if (feature.properties && feature.properties.popupContent) {
                                            popupContent += feature.properties.popupContent;
                                        }
                                        layer.bindPopup(popupContent);
                                    }
                                    //marcador de imagen
                                    var lecturasBlueImg = L.icon({
                                        //iconUrl: 'img/lect_red.png',
                                        iconUrl: 'img/lect_blue.png',
                                        iconSize:     [38, 38], // size of the icon
                                        //shadowSize:   [38, 98], // size of the shadow
                                        iconAnchor:   [22, 35], // point of the icon which will correspond to marker's location
                                        //shadowAnchor: [4, 62],  // the same for the shadow
                                        popupAnchor:  [-2, -40] // point from which the popup should open relative to the iconAnchor
                                    });
                                                
                                    var lecturasRedImg = L.icon({
                                        iconUrl: 'img/lect_red.png',
                                        //iconUrl: 'img/lect_blue.png',
                                        iconSize:     [38, 38], // size of the icon
                                        //shadowSize:   [38, 98], // size of the shadow
                                        iconAnchor:   [22, 35], // point of the icon which will correspond to marker's location
                                        //shadowAnchor: [4, 62],  // the same for the shadow
                                        popupAnchor:  [-2, -40] // point from which the popup should open relative to the iconAnchor
                                    });
                                                
                                    // marcador con icono
                                    var lecturasGreenIcon = L.AwesomeMarkers.icon({
                                        prefix: 'fa', //font awesome rather than bootstrap
                                        markerColor: 'darkgreen', // 'red', 'darkred', 'lightred ', 'orange', 'beige ', 'green', 'darkgreen', 'lightgreen', 'blue', 'darkblue', 'lightblue', 'purple', 'darkpurple', 'pink', 'cadetblue', 'white', 'gray', 'lightgray', 'black'
                                        icon: 'home' //http://fortawesome.github.io/Font-Awesome/icons/
                                    });
                                                  
                                    var lecturasBlue = L.geoJson(json_monitoreoLecBlue, {
                                        filter: function (feature, layer) {
                                            if (feature.properties) {
                                                return feature.properties.underConstruction !== undefined ? !feature.properties.underConstruction : true;
                                            }
                                            return false;
                                        },
                                        pointToLayer: function(feature, latlng) {
                                            switch (feature.properties.POSITION) {
                                                case '1': return L.marker(latlng, { icon: lecturasGreenIcon });
                                                case '2': return L.marker(latlng, { icon: lecturasBlueImg });
                                            }            
                                        },
                                        onEachFeature: onEachFeatureBlue
                                    });
                                    
                                    var lecturasRed = L.geoJson(json_monitoreoLecRed, {
                                        filter: function (feature, layer) {
                                            if (feature.properties) {
                                            return feature.properties.underConstruction !== undefined ? !feature.properties.underConstruction : true;
                                            }
                                            return false;
                                        },
                                        pointToLayer: function(feature, latlng) {
                                            switch (feature.properties.POSITION) {
                                                case '1': return L.marker(latlng, { icon: lecturasGreenIcon });
                                                case '2': return L.marker(latlng, { icon: lecturasRedImg });
                                            }        
                                        },
                                        onEachFeature: onEachFeatureRed
                                    });  
                                    //console.log(lecturasRed)
                                    function loadRouteBlue(lineBlue,vueltaBlue) {
                                        var url = 'https://router.project-osrm.org/route/v1/driving/';
                                        url += lineBlue.join(';');

                                        var jqxhr = $.ajax({
                                            url: url,
                                            data: {
                                                overview: 'full',
                                                steps: false,
                                                //compression: true,
                                                alternatives: false
                                            },
                                            dataType: 'json'
                                        }).done(function(data) {
                                            drawRouteBlue(data.routes[0].geometry,vueltaBlue); 
                                        }).fail(function(data) {
                                            console.log(data);
                                        });
                                    };
                                    function loadRouteRed(lineRed,vueltaRed) {
                                        var url = 'https://router.project-osrm.org/route/v1/driving/';
                                        url += lineRed.join(';');
                                        var jqxhr = $.ajax({
                                            url: url,
                                            data: {
                                                overview: 'full',
                                                steps: false,
                                                //compression: true,
                                                alternatives: false
                                            },
                                            dataType: 'json'
                                        }).done(function(data) {
                                            drawRouteRed(data.routes[0].geometry,vueltaRed);
                                        }).fail(function(data) {
                                            console.log(data);
                                        });
                                    };

                                    function drawRouteBlue(routeBlue,vueltaBlue) {
                                        var routeBaseOptions = {
                                            color: '#1573ba',
                                            weight: 3,
                                            opacity: 0.9
                                        };
                                                         
                                        routeBlue = new L.Polyline(L.PolylineUtil.decode(routeBlue),routeBaseOptions);
                                        /*var boxes = L.RouteBoxer.box(routeBlue, this.distance);
                                        var bounds = new L.LatLngBounds([]);
                                        var boxpolys = new Array(boxes.length);

                                        for (var i = 0; i < boxes.length; i++) {
                                            //L.rectangle(boxes[i], {color: "#fff", weight: 1, opacity:0}).addTo(this.map);
                                            bounds.extend(boxes[i]);
                                        }*/
                                        if(vueltaBlue == 1){
                                            rutasBlue1 = routeBlue;
                                            map.addLayer(rutasBlue1);
                                            //console.log(rutasBlue1)
                                        }else{
                                            rutasBlue2 = routeBlue;
                                            map.addLayer(rutasBlue2);
                                            //console.log(rutasBlue2)
                                        }

                                        //return route;
                                    };

                                    function drawRouteRed(routeRed,vueltaRed) {
                                        var routeBaseOptions = {
                                            color: '#CE0D06',
                                            weight: 3,
                                            opacity: 0.9
                                        };
                                                         
                                        routeRed = new L.Polyline(L.PolylineUtil.decode(routeRed),routeBaseOptions);
                                        /*var boxes = L.RouteBoxer.box(routeRed, this.distance);
                                        var bounds = new L.LatLngBounds([]);
                                        var boxpolys = new Array(boxes.length);

                                        for (var i = 0; i < boxes.length; i++) {
                                            //L.rectangle(boxes[i], {color: "#fff", weight: 1, opacity:0}).addTo(this.map);
                                            bounds.extend(boxes[i]);
                                        }*/
                                        if(vueltaRed == 1){
                                            rutasRed1 = routeRed;
                                            map.addLayer(rutasRed1);
                                            //console.log(rutasRed1)
                                        }else{
                                            rutasRed2 = routeRed;
                                            map.addLayer(rutasRed2);
                                            //console.log(rutasRed2)
                                        }

                                        //return route;
                                    };
                                    /*console.log(lat)
                                    console.log(lng)
                                    console.log(lineBlue)
                                    console.log(lineRed)*/
                                    if (lat == "" && lng == ""){
                                        if(lineBlue.length != 0){
                                            var lats = lineBlue[0]
                                            var latlng = lats.split(",")
                                            lat = latlng[1]
                                            lng = latlng[0]
                                        }else if(lineRed.length != 0){
                                            var lats = lineRed[0]
                                            var latlng = lats.split(",")
                                            lat = latlng[1]
                                            lng = latlng[0]
                                        }
                                    }
                                    var map = L.map('map', {
                                        center: [lat, lng],
                                        zoom: 14,
                                        maxZoom: 18,
                                        minZoom: 5,
                                        maxBounds: [[32.843448, -117.641669],[13.394022, -83.002867]],
                                        //zoomControl: false,
                                        attributionControl: false,
                                        layers: [wiki, lecturasBlue, lecturasRed]
                                    });
                                              
                                                 
                                    setTimeout(function(){ 
                                        var baseLayers = {
                                            "<i class='fas fa-leaf' style='font-size:12px;color:#A3E100'></i> Mapa Natural": natural,
                                            "<i class='fas fa-sun' style='font-size:12px;color:#FFF000'></i> Mapa Claro": gray,
                                            "<i class='fas fa-moon' style='font-size:12px;color:#C1C1C1'></i> Mapa Nocturno":dark,
                                            "<i class='fas fa-globe-americas' style='font-size:12px;color:#61A900'></i> Mapa Satelital": earth,
                                            "<i class='fa fa-road' style='font-size:12px;color:gray;'></i> Mapa Calles": calles,
                                            "<i class='fas fa-mountain' style='font-size:12px;color:#78520F'></i> Mapa Topografía": topografia,
                                            "<i class='fas fa-mountain' style='font-size:12px;color:#78520F'></i> Mapa wiki": wiki
                                        };
                                                

                                        var overlays = {};
                                        /*console.log(rutasRed1)
                                        console.log(!rutasRed1.isEmpty)
                                        console.log(Object.keys(rutasRed1).length)
                                        console.log(Object.keys(rutasBlue1).length)*/
                                        if (json_monitoreoLecBlue != 'NO_RESULT') {
                                            overlays["<i class='fas fa-home' style='font-size:12px;color:#1573ba'></i> Lecturas Base"] = lecturasBlue;
                                            if (rutasBlue1.isEmpty && boolrutas != false){ 
                                                overlays["<i class='fa fa-road' style='font-size:12px;color:#1573ba'></i> Ruta Lecturas Base1"] = rutasBlue1;
                                            }
                                            if(rutasBlue2.isEmpty && boolrutas != false){
                                                overlays["<i class='fa fa-road' style='font-size:12px;color:#1573ba'></i> Ruta Lecturas Base2"] = rutasBlue2
                                            }
                                        }
                                        if(json_monitoreoLecRed != 'NO_RESULT'){
                                            overlays["<i class='fas fa-home' style='font-size:12px;color:#CE0D06'></i> Lecturas Base"] = lecturasRed;
                                            if( rutasRed1.isEmpty && boolrutas != false) {
                                                overlays["<i class='fa fa-road' style='font-size:12px;color:#CE0D06'></i> Ruta Lecturas Base1"] = rutasRed1;
                                            }
                                            if( rutasRed2.isEmpty && boolrutas != false ){
                                                overlays["<i class='fa fa-road' style='font-size:12px;color:#CE0D06'></i> Ruta Lecturas Base2"] = rutasRed2;
                                            }
                                        }
                                        L.control.layers(baseLayers, overlays).addTo(map);
                                        }, 1000);    
                                </script>
                            </logic:present>
                            <!-- ===================================================================================================== -->
                            <!-- ===================================================================================================== -->
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <logic:present name="fueraPeriodo">
            <script type="text/javascript">
                ALERTAGENERAL('FUERA DE PERIODO DE LECTURAS');
                //document.forms[0].axn.value = "limpiar";
                //document.forms[0].submit();
            </script>
        </logic:present>
        <logic:present name="fechaLectIncorrecta" scope="request">
            <script type="text/javascript">
                ALERTAGENERAL('<bean:write name="fechaLectIncorrecta"/><br><bean:write name="subsec"/><br><bean:write name="periodoLectura"/><br><bean:write name="fechaLectura"/>');
            </script>
        </logic:present>
</html:form>
<%--<tr>
        <td>
            <table border="0" cellpadding="0" cellspacing="0" align="center">
                <tr>
                    <td>
                        <div id="info">Detecting your location...</div>
                        <div id="map_canvas"></div>
                        <script type="text/javascript">
                            initialise();
                        </script>
                    </td>
                </tr>
            </table>
        </td>
    </tr>
</table>--%>