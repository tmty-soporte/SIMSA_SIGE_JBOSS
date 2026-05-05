var canUpdateChartsGral = true;
var customControlAnm = null;

var overlaysDefault = null;
var overlaysDinamic = null;

var baseLayers = null;
var map = null;
var googleStreets = null;
var dark = null;
var calles = null;
var layerscontrol = null;
var wtLast = null;
var bRedraw = null;
var bValidateRedraw = null;
var wtGlobal = 0.5;

var oPozos = null;

var lineasAP = []; pozosAP = []; sectoresAP = [];
var lineasAguaTJ = [];
var baseTree = {};
var overlaysTree = {};

var lay = null;
var objOverlaysTarifas = {};
var objOverlaysAnm = {};
var markerGroupSectorSelected = null;
var layerGroupSectorSelected = null;

window.addEventListener('click', function(e){
  if (!document.getElementById('sidebar').contains(e.target) && document.getElementById("sidebar").classList.contains('active') && !document.getElementById('hamMenu').contains(e.target)){
    closeSidebar();
  }
});

$(document).ready(function(){
    /*$('#myTable').DataTable({
        "language": {
            "sProcessing": "Procesando...",
            "sLengthMenu": "Mostrar _MENU_ registros",
            "sZeroRecords": "No se encontraron resultados",
            "sEmptyTable": "Ning�n dato disponible en esta tabla",
            "sInfo": "Mostrando registros del _START_ al _END_ de un total de _TOTAL_ registros",
            "sInfoEmpty": "Mostrando registros del 0 al 0 de un total de 0 registros",
            "sInfoFiltered": "(filtrado de un total de _MAX_ registros)",
            "sInfoPostFix": "",
            "sSearch": "Buscar:",
            "sUrl": "",
            "sInfoThousands": ",",
            "sLoadingRecords": "Cargando...",
            "oPaginate": {
                "sFirst": "Primero",
                "sLast": "Ultimo",
                "sNext": "Siguiente",
                "sPrevious": "Anterior"
            },
            "oAria": {
                "sSortAscending": ": Activar para ordenar la columna de manera ascendente",
                "sSortDescending": ": Activar para ordenar la columna de manera descendente"
            }
        },
        ordering: true,
        responsive: {
            details: {
                type: 'column'
            }
        },
        columnDefs: [{
            className: 'control',
            orderable: false,
            targets: 0
        }],
        order: [1, 'asc'],
    });

    $('.dataTable-pag').DataTable();*/
});

function toggleSidebar(title) {

    if(document.getElementById("sidebar").classList.contains('active')){
        closeSidebar();
        return true;
    }
    document.getElementById("hamMenu").classList.add('change');
    document.getElementById("sidebar").classList.add('active');
    document.getElementById('titleDashSB').innerHTML = title;
    //document.getElementById('contenido').innerHTML = contenidoHTML;
}

function closeSidebar(){
    document.getElementById("hamMenu").classList.remove('change');
    document.getElementById("sidebar").classList.remove('active');
}


/*function controlDash(opt) {
    document.getElementById("dashGral").style.visibility = "collapse";
    document.getElementById("dashAnm").style.visibility = "collapse";
    document.getElementById("dashDue").style.visibility = "collapse";
    document.getElementById("dashCom").style.visibility = "collapse";

    if(opt == "dashGral"){
        cleanMarkers();
        canUpdateChartsGral = true;
    }else if(opt == "dashAnm"){
        cleanMarkers();
        canUpdateChartsGral = false;
        drawAnomalies();
    }else if(opt == "dashDue"){
        cleanMarkers();
        canUpdateChartsGral = false;
        drawAdeudos();
    }else if(opt == "dashCom"){
    
    }
    document.getElementById(opt).style.visibility = "visible";
    toggleSidebar();
}*/

function ocultaMsg() {
    /*
    if(isGk){ msg = document.getElementById('msg'); menuDiv = document.getElementById('menuDiv'); }
    if (typeof (msg) != 'undefined') {
        menuDiv.style.visibility = 'hidden';
        msg.style.visibility = 'hidden';
    }
    if (typeof (menuDiv) != 'undefined') {
        menuDiv.style.visibility = 'hidden';
    }*/
    //muestraMsg();
}

function ocultaMsgDashboard() {
    if (isGk) { msg = document.getElementById('msg'); menuDiv = document.getElementById('menuDiv'); }
    if (typeof (msg) != 'undefined') {
        menuDiv.style.visibility = 'hidden';
        msg.style.visibility = 'hidden';
    }
    if (typeof (menuDiv) != 'undefined') {
        menuDiv.style.visibility = 'hidden';
    }
}

function drawMap() {
    
    muestraMsg();

    //lineasAP = $.getJSON("./json/LineasAP.js");
    pozosAP = $.getJSON("./json/PozosAP.json");
    sectoresAP = $.getJSON("./json/SectoresPagoOriginal.json");
    overlaysDefault = {};
    overlaysDinamic = {};

    var topografia = L.layerGroup();
    var wiki = L.tileLayer('https://maps.wikimedia.org/osm-intl/{z}/{x}/{y}{r}.png');
    var natural = L.tileLayer('https://{s}.tile.openstreetmap.se/hydda/full/{z}/{x}/{y}.png');
    //dark = L.layerGroup({ maxZoom: 16 });
    var gray = L.layerGroup({ maxZoom: 16 });
    var earth = L.layerGroup();
    //calles = L.esri.basemapLayer("Streets");
	calles = L.tileLayer('https://{s}.tile.openstreetmap.de/{z}/{x}/{y}.png', {
		maxZoom: 18,
		attribution: '&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
	});


    googleStreets = L.tileLayer('http://{s}.google.com/vt/lyrs=m&x={x}&y={y}&z={z}', {
        maxZoom: 22,
        subdomains: ['mt0', 'mt1', 'mt2', 'mt3']
    });

    var googleHybrid = L.tileLayer('http://{s}.google.com/vt/lyrs=s,h&x={x}&y={y}&z={z}', {
        maxZoom: 22,
        subdomains: ['mt0', 'mt1', 'mt2', 'mt3']
    });

    var googleSat = L.tileLayer('http://{s}.google.com/vt/lyrs=s&x={x}&y={y}&z={z}', {
        maxZoom: 22,
        subdomains: ['mt0', 'mt1', 'mt2', 'mt3']
    });

    var googleTerrain = L.tileLayer('http://{s}.google.com/vt/lyrs=p&x={x}&y={y}&z={z}', {
        maxZoom: 22,
        subdomains: ['mt0', 'mt1', 'mt2', 'mt3']
    });

    var bounds = {};
    var distance = 10;
    var contceros = 0;

    // Estilo de mapas
    //L.esri.basemapLayer("DarkGray").addTo(dark);
    //L.esri.basemapLayer("GrayLabels").addTo(dark);

	dark = L.tileLayer('https://tiles.stadiamaps.com/tiles/alidade_smooth_dark/{z}/{x}/{y}{r}.png', {
		maxZoom: 20
	});

    L.esri.basemapLayer("Gray").addTo(gray);
    L.esri.basemapLayer("GrayLabels").addTo(gray);
    L.esri.basemapLayer('Imagery').addTo(earth);
    L.esri.basemapLayer('ImageryLabels').addTo(earth);
    L.esri.basemapLayer('Topographic').addTo(topografia);

    L.Map.include({
        getMarkerById: function (id) {
            var marker = null;
            this.eachLayer(function (layer) {
                if (layer instanceof L.Marker) {
                    if (layer._id === id) {
                        marker = layer;
                    }
                }
            });
            return marker;
        }
    }); 

    map = L.map('map', {
        center: [lat, lng],
        zoom: 12,
        minZoom: 5,
        maxBounds: [[32.843448, -117.641669], [13.394022, -83.002867]],
        //zoomControl: false,
        fullscreenControl: true,
        attributionControl: false,
        layers: [googleStreets],
        fullscreenControl: {
            pseudoFullscreen: false // if true, fullscreen to page width and height
        }
    });


    // `fullscreenchange` Event that's fired when entering or exiting fullscreen.
    map.on('fullscreenchange', function () {
        if (map.isFullscreen()) {
            //console.log('entered fullscreen');
        } else {
            //console.log('exited fullscreen');
        }
    });

    L.TopoJSON = L.GeoJSON.extend({
        addData: function (jsonData) {
            if (jsonData.type === 'Topology') {
                for (key in jsonData.objects) {
                    geojson = topojson.feature(jsonData, jsonData.objects[key]);
                    L.GeoJSON.prototype.addData.call(this, geojson);
                }
            } else {
                L.GeoJSON.prototype.addData.call(this, jsonData);
            }
        }
    });
    
    markerGroupSectorSelected = L.layerGroup().addTo(map);
    layerGroupSectorSelected = L.layerGroup().addTo(map);

    //lineasAguaTJ = new L.TopoJSON();
    //$.getJSON("./json/Lineas.json").done(addLineas);

    /*baseLayers = {
        "<i class='fas fa-sun' style='font-size:12px;color:#FFF000'></i> Mapa Google": googleStreets,
        "<i class='fas fa-moon' style='font-size:12px;color:#C1C1C1'></i> Mapa Nocturno": dark,
        //"<i class='fas fa-globe-americas' style='font-size:12px;color:#61A900'></i> Mapa Satelital": earth,
        "<i class='fa fa-road' style='font-size:12px;color:gray;'></i> Mapa Calles": calles,
        //"<i class='fas fa-mountain' style='font-size:12px;color:#78520F'></i> Mapa Topografia": topografia,
    };*/

    //layerscontrol = L.control.layers(baseLayers, overlays, {collapsed: true}).addTo(map);

    var baseTree = [
        {
            label: 'Estilos',
            children: [
                { label: ' <i class="fas fa-sun" style="font-size:12px;color:#FFF000"></i> Mapa Google', layer: googleStreets },
                { label: ' <i class="fas fa-moon" style="font-size:12px;color:#C1C1C1"></i> Mapa Nocturno', layer: dark },
                { label: ' <i class="fa fa-road" style="font-size:12px;color:gray;"></i> Mapa Calles', layer: calles },
            ]
        }
    ];

    lay = L.control.layers.tree(baseTree, overlaysTree);
    lay.addTo(map).collapseTree().expandSelected().collapseTree(true);

    var customControl = L.Control.extend({
        options: {
            position: 'topleft'
        },

        onAdd: function (map) {
            var container = L.DomUtil.create('div', 'leaflet-bar leaflet-control leaflet-control-custom');

            container.id = 'filterMapAnmBtn';
            container.style.backgroundColor = 'white';
            container.style.width = '120px';
            container.style.height = '30px';
            container.style.cursor = 'pointer';
            container.innerHTML = '<div style="padding:3px; cursor:pointer"><label style="text-align: center; cursor:pointer">Buscar &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <i class="fas fa-filter" style="color:#D1D3D2; font-size:12px"></i></label></div>';

            container.onclick = function () {
                openFilterModal();
            }

            return container;
        }
    });

    //new customControl().addTo(map);

    var pozoAguaIcon = L.divIcon({
        html: '<i class="fas fa-water" style="color: #0916E8; font-size:16px;"></i>',
        iconSize: [20, 20],
        iconAnchor: [0, 0],
        popupAnchor: [10, 0],
        className: 'myDivIcon'
    });
    var numberFormat = new Intl.NumberFormat('es-MX');

    /*pozosAP.then(function (data) {
        var pozos = L.geoJson(data, {
            filter: function (feature, layer) {
                return feature.properties.underConstruction !== undefined ? !feature.properties.underConstruction : true;
            },
            pointToLayer: function (feature, latlng) {
                return L.marker(latlng, {
                    icon: pozoAguaIcon
                }).bindPopup(
                    '<div><h4><i class="fas fa-water" style="color: #fff; font-size:18px;"></i>&nbsp;POZO ' + feature.properties.NOMBRE_1 + '</h4></div>' +
                    '<div class"container" class="" style="height: 100px;width: 200px;" align="center">' +
                    '<h5>Volumen: ' + numberFormat.format(feature.properties.VOLUMEN_M3) + '</h5>' +
                    '<h5>LPS: ' + numberFormat.format(feature.properties.LPS) + '</h5>' +
                    '<h5>Horas: ' + numberFormat.format(feature.properties.HORAS) + '</h5>' +
                    '</div>'
                ).on('click', function (e) {
                    //closeAll()
                    //map.setView(e.latlng, 16);
                    $('.leaflet-popup-content-wrapper').css({"background-color": "#323E6A",  "color": "#fff"});
                    $('.leaflet-popup-tip').css({"background-color": "#323E6A"});
                });
            }//,
            //onEachFeature: onEachFeature
        });
        
        map.on('zoomend', function () {

            //console.log(map.getZoom());
            
            if (map.getZoom() <= 11) {
                //map.removeLayer(pozos);
            }
            
            });
            
        overlaysDefault["<i class='fas fa-water' style='color: #323E6A; font-size:12px;'></i> Pozos AP"] = pozos;
        map.addLayer(pozos);
        changeControl();
    });*/


    function styleMap(wt) {

        return {
            weight: wt,
            color: '#12B494',
            opacity: 1
        };
    }

    /*map.createPane('LineasAP');
    map.getPane('LineasAP').style.zIndex = 650;

    fetch('./json/Lineas.json').then(function (response) {
        return response.json();
    }).then(function (json) {
        //console.log(json);
        var vectorGrid = L.vectorGrid.slicer(json, {
            rendererFactory: L.canvas.tile,
            vectorTileLayerStyles: {
                'LineasAP': function (properties, zoom) {
                    //console.log(properties);
                    return styleMap(wtGlobal)
                }
            },
            maxZoom: 22,
            interactive: true,
            //pane: 'LineasAP'
        })
            .on('click', function (e) {

                var properties = e.layer.properties;
                L.popup()
                    .setContent(
                        '<div><h2><i class="fa fa-faucet" style="color: #12B494; font-size:18px;"></i>&nbsp;Diámetro ' + properties.DIAMETRO + '</div>' +
                        '<div class"container" class="" style="height: 30px;width: 100px;">' +
                        '</div>'
                    )
                    .setLatLng(e.latlng)
                    .openOn(map);


                //closeAll()
                //map.setView(e.latlng, 16);
            }).on('mouseover', function (e) {
                //console.log("sobre");
            }).addTo(map);



        map.on('zoomend', function () {

            // the weight is a function of the current map scale
            var wtValue = 0.5;

            if (wtLast == null) {
                wtLast = wtValue;
            }

            if (map.getZoom() <= 13) {
                wtValue = 0.5;
            } else if (map.getZoom() >= 14 && map.getZoom() <= 17) {
                wtValue = 1.5;
            } else {
                wtValue = 3;
            }

            if (bRedraw == null) {
                if (wtLast != wtValue) {
                    bRedraw = true;
                } else {
                    bRedraw = false;
                }
                wtLast = wtValue;
                wtGlobal = wtValue;
            }

            //alert("Zoom: " + map.getZoom() + "   Last wt: " + wtLast + "   bReDraw: " + bRedraw);
            if (bRedraw) {
                //alert("Repintar!");
                styleMap(wtGlobal);
                vectorGrid.redraw();
            }
            bRedraw = null;

        });

        overlaysDefault["<i class='fas fa-faucet' style='color: #12B494; font-size:12px;'></i> LineasAP"] = vectorGrid;
        changeControl();
    });*/

    /*function addLineas(topoData) {
    lineasAguaTJ.addData(topoData);
    lineasAguaTJ.eachLayer(lineasAguaTJStyle);
            lineasAguaTJ.bindPopup("agua");
            lineasAguaTJ.addTo(map);
            overlays["<i class='fa fa-minus' style='color: blue; font-size:12px;'></i> LineasAP"] = lineasAguaTJ;
}*/

    /*function lineasAguaTJStyle(layer) {
        layer.setStyle({
            color: '#4F6B31',
            weight: 3,
            opacity: 1
        });
    }

    map.createPane('LineasAP');
    map.getPane('LineasAP').style.zIndex = 650;*/

    sectoresAP.then(function (data) {
        var sectores = L.geoJson(data, {
            filter: function (feature, layer) {
                return feature.properties.underConstruction !== undefined ? !feature.properties.underConstruction : true;
            },
            /*pointToLayer: function (feature, latlng) {
                return L.marker(latlng, {
                    icon: pozoAguaIcon
                }).on('click', function (e) {
                    closeAll()
                    map.setView(e.latlng, 16);
                });
            }//,*/
            onEachFeature: function(feature, layer) {
            },
            style: {
                radius: 8,
                fillColor: "#F2CCAA",
                color: "#9E6129",
                weight: 1,
                opacity: 0.4,
                fillOpacity: 0.4
            }

        }).on('click', function (e) {
            markerGroupSectorSelected.clearLayers()
            var properties = e.layer.feature.properties;
            /*L.popup()
                .setContent(
                    '<div><h2><i class="fa fa-cube" style="color: #F2CCAA; font-size:18px;"></i>&nbsp;Sector ' + properties.Name + '</div>' +
                    '<div class"container" class="" style="height: 20px;width: 50px;">' +
                    '</div>'
                )
                .setLatLng(e.latlng)
                .openOn(map);*/
                
                var contentMarker = '<div class="markerSector"><span><b>'+ properties.Name +'</b></span></div>';
            
                var labelMarker = L.divIcon({
                    html: contentMarker,
                    iconSize: [0, 0],
                    iconAnchor: [0, 0],
                    popupAnchor: [0, 0],
                    className: 'myIcon'
                });
                
                new L.Marker(e.latlng, {
                        icon:labelMarker,
                        draggable: false
                    }).on("click", function(e){
                        layerGroupSectorSelected.clearLayers();
                        markerGroupSectorSelected.clearLayers()
                    }).addTo(markerGroupSectorSelected);
                //console.log(layer.getBounds().getCenter());
                
            /*
            sectores.setStyle(
                style = {
                    radius: 8,
                    fillColor: "#F2CCAA",
                    color: "#9E6129",
                    weight: 1,
                    opacity: 0.8,
                    fillOpacity: 0.8
                }
            );*/
            
            layerGroupSectorSelected.clearLayers();

            var feature = e.layer.feature;
            var polygon = L.geoJson(feature, {
                style: {
                    radius: 8,
                    fillColor: "#F2CCAA",
                    //fillColor: "transparent",
                    color: "#9E6129",
                    weight: 3,
                    opacity: 0.4,
                    fillOpacity: 0.6
                }
            }).on("click", function(e){
                polygon.eachLayer(function (layer) {
                    if (layer.feature.properties.Name == e.layer.feature.properties.Name) {
                        layerGroupSectorSelected.clearLayers();
                        markerGroupSectorSelected.clearLayers();
                    }
                });
            }).addTo(layerGroupSectorSelected);

            /*sectores.eachLayer(function (layer) {
                if (layer.feature.properties.Name == properties.Name) {
                    layer.setStyle({ fillOpacity: 0.6, opacity: 1, weight: 2 })
                } else {
                    layer.setStyle({ fillOpacity: 0.4, opacity: 0.4, weight: 1 })
                }
            });*/

        });
        overlaysDefault["<i class='fa fa-cube' style='color: #F2CCAA; font-size:12px;'></i> Sectores Pago"] = sectores;
        //map.addLayer(sectores);
        changeControl();
    });
}

function changeControl() {
    //map.removeControl(layerscontrol);
    //layerscontrol.remove(map);
    lay.remove(map);

    baseLayers = {
        "<i class='fas fa-sun' style='font-size:12px;color:#FFF000'></i> Mapa Google": googleStreets,
        "<i class='fas fa-moon' style='font-size:12px;color:#C1C1C1'></i> Mapa Nocturno": dark,
        //"<i class='fas fa-globe-americas' style='font-size:12px;color:#61A900'></i> Mapa Satelital": earth,
        "<i class='fa fa-road' style='font-size:12px;color:gray;'></i> Mapa Calles": calles,
        //"<i class='fas fa-mountain' style='font-size:12px;color:#78520F'></i> Mapa Topografia": topografia,
    };

    var baseTree = [
        {
            label: 'Estilos',
            children: [
                { label: ' <i class="fas fa-sun" style="font-size:12px;color:#FFF000"></i> Mapa Google', layer: googleStreets },
                { label: ' <i class="fas fa-moon" style="font-size:12px;color:#C1C1C1"></i> Mapa Nocturno', layer: dark },
                { label: ' <i class="fa fa-road" style="font-size:12px;color:gray;"></i> Mapa Calles', layer: calles },
            ],
            collapsed: false
        }
    ];

    var overlaysTree = {
        label: ' Capas',
        selectAllCheckbox: 'Un/select all',
        children: [],
        collapsed: false
    }

    var currentTarifa = "";
    var total = 0;
    /*for(let key in objOverlaysTarifas){
        var objTarifa = {};
       currentTarifa = key;
       
       for(let i=0; i<objOverlaysTarifas[key].length; i++){
            objShape = objOverlaysTarifas[key][i];
           
            arrChildrenEdoSort = [];
            
            var currentAnomalia = "";
            arrChildrenAnomalia = [];
            
            for (let j in objShape){ //Obtiene etiquetas y capas
                var objCapa = {};
                anomalia = " " + j;
                currentAnomalia = j;
                
                var arrAnomalia = objShape[j];
                    
                for(let i=0; i<objShape[j].length; i++){
                    objShapeAccount = objShape[j][i];
                    for (let k in objShapeAccount){
                        var objCurrentAnomalie = {};
                        var label = k;
                        var labelParts = label.split('@');
                        var nomShape = labelParts[0];
                        var iconShape = labelParts[1];
                        var shape = objShapeAccount[k];
                        
                        objCurrentAnomalie["label"] = " " + iconShape + " " + nomShape + "   ";
                        objCurrentAnomalie["layer"] = shape

                        arrChildrenAnomalia.push(objCurrentAnomalie);
                    }
                    
                    var objCapaSort = {};
                    objCapaSort["label"] = " " + currentAnomalia + " (" + objShape[j].length + ")";
                    objCapaSort["selectAllCheckbox"] = true
                    objCapaSort["collapsed"] = true
                    objCapaSort["openedSymbol"] = "i"
                    objCapaSort["closedSymbol"] = "o"
                    objCapaSort["children"] = arrChildrenAnomalia;
                    
                }                    
                arrChildrenEdoSort.push(objCapaSort); 
                arrChildrenAnomalia = [];
            }
        
        var icon4Tarifa = "";
        if(currentTarifa=="Casa"){
            icon4Tarifa = " <i class='fas fa-home' style='font-size:12px;color:#1A4C7C;'></i>";
            total = totalHome;
        }else if(currentTarifa=="Comercio"){
            icon4Tarifa = " <i class='fas fa-store' style='font-size:12px;color:#1A4C7C;'></i>";
            total = totalStore;
        }else if(currentTarifa=="Industria"){
            icon4Tarifa = " <i class='fas fa-industry' style='font-size:12px;color:#1A4C7C;'></i>";
            total = totalIndustry;
        }else if(currentTarifa=="Escuela"){
            icon4Tarifa = " <i class='fas fa-graduation-cap' style='font-size:12px;color:#1A4C7C;'></i>";
            total = totalSchool;
        }else if(currentTarifa=="Gobierno"){
            icon4Tarifa = " <i class='fas fa-university' style='font-size:12px;color:#1A4C7C;'></i>";
            total = totalGovernment;
        }else if(currentTarifa=="General"){
            icon4Tarifa = " <i class='fas fa-info' style='font-size:12px;color:#1A4C7C;'></i>";
            total = totalGeneral;
        }
        objTarifa["label"] = icon4Tarifa + " " + currentTarifa + " ("+ total +")";
        objTarifa["selectAllCheckbox"] = true;
        objTarifa["collapsed"] = true;
        objTarifa["children"] = arrChildrenEdoSort;
            
       }
       
        overlaysTree["children"].push(objTarifa);
    }*/

    /*var arrChildrenDefault = [];
    for (let i in overlaysDefault) {
        var objOverlays = [];
        objOverlays["label"] = i;
        objOverlays["layer"] = overlaysDefault[i];
        arrChildrenDefault.push(objOverlays); 
    }
    
    var objDefaultLayers = {};
    objDefaultLayers["label"] = "Generales";
    objDefaultLayers["selectAllCheckbox"] = true;
    objDefaultLayers["collapsed"] = false;
    objDefaultLayers["children"] = arrChildrenDefault;

    overlaysTree["children"].push(objDefaultLayers);*/
    
    var arrChildrenDinamic = [];
    for (let i in overlaysDinamic) {
        var objOverlays = [];
        objOverlays["label"] = i;
        objOverlays["layer"] = overlaysDinamic[i];
        arrChildrenDinamic.push(objOverlays); 
    }
    
    var objDinamicLayers = {};
    objDinamicLayers["label"] = "Información";
    objDinamicLayers["selectAllCheckbox"] = true;
    objDinamicLayers["collapsed"] = false;
    objDinamicLayers["children"] = arrChildrenDinamic;

    overlaysTree["children"].push(objDinamicLayers);
    //layerscontrol = L.control.layers(baseLayers, overlays, {collapsed: true}).addTo(map);
    //overlays = {};

    lay = L.control.layers.tree(baseTree, overlaysTree,
        {
            namedToggle: true,
            closedSymbol: '<i class="fa fa-chevron-right" aria-hidden="true"></i>',
            openedSymbol: '<i class="fa fa-chevron-down" aria-hidden="true"></i>',
            collapsed: false,
        });

    lay.addTo(map).collapseTree().expandSelected();

    document.getElementsByClassName("leaflet-control-layers-list")[0].style.marginLeft = "15px";

    document.getElementsByClassName("leaflet-control-layers-overlays")[0].style.height = "80%";
    document.getElementsByClassName("leaflet-control-layers-overlays")[0].style.overflowY = "auto";
    document.getElementsByClassName("leaflet-control-layers-overlays")[0].style.paddingRight = "20px";
    document.getElementsByClassName("leaflet-control-layers-overlays")[0].style.marginLeft = "-13px";
};

function openFilterModal() {
    var modal = document.getElementById("modalFilterAnm");
    var btn = document.getElementById("filterMapAnmBtn");
    var span = document.getElementsByClassName("close")[0];

    btn.onclick = function () {
        modal.style.display = "block";
    }

    span.onclick = function () {
        modal.style.display = "none";
    }

    window.onclick = function (event) {
        if (event.target == modal) {
            modal.style.display = "none";
        }
    }
}

function showDash(value){
        var forma = document.getElementById("dashboard");
	forma.axn.value = value;
	forma.submit();
}

/*function cleanMarkers() {
    overlaysDinamic = {};
    changeControl();
    
    if(layerGroupAnm!=null){
        layerGroupAnm.clearLayers();
    }
    if(markerClusterBlue!=null){
        markerClusterBlue.clearLayers();
    }
    if(markerClusterGreen!=null){
        markerClusterGreen.clearLayers();
    }
    if(markerClusterYellow!=null){
        markerClusterYellow.clearLayers();
    }
    if(markerClusterOrange!=null){
        markerClusterOrange.clearLayers();
    }
    if(markerClusterRed!=null){
        markerClusterRed.clearLayers();
    }
    
}*/

function listMenu(){
    let contenido = /*html*/
    ``;
    
    return contenido;
}

function filtersAnm(){
    let contenido = /*html*/
    ``;
    
    return contenido;
}

function disableMap(){
    map.scrollWheelZoom.disable();
    map.doubleClickZoom.disable();
    map.dragging.disable(); 
}
        
function enableMap(){
    map.scrollWheelZoom.enable();
    map.doubleClickZoom.enable();
    map.dragging.enable();
}