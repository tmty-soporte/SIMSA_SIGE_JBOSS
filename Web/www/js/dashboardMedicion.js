// Load the Visualization API and the piechart package.
google.charts.load('current', {'packages':['table','corechart']});
google.charts.setOnLoadCallback(setUpUIMap);

var tagify = null;
var layerGroupMetStatus = null;
var layerGroupMetVariation = null;
var layerGroupRdr = null;
var blackPoint = null;
var metVariationPoint = null;
var rdrPoint = null; 

var infoObj = {};
var markerGroupSelected = null;
var openedMarker = '';
var iTime = 0;

var porcentajeTimbrado = 0;
var numAccs = 0;
var numLects = 0;

var infoLecturasRdr = null;
var infoLecturasTomadasAnm = null;
var infoLecturasTomadasType = null;
var filLecturista = null;

var chartAnm = null;
var optionsAnm = null;
var dataChartAnm = null;

var dataChartLectH = null;
var optionsLectH = null;
var chartLectH = null;

var chartCircuito = null;
var optionsCircuit = null;
var dataCircuit = null;

var chart3 = null;
var options3 = null;
var dataChart3 = null;

var chartAcc = null;
var optionsAcc = null;
var dataAcc = null;

$( document ).ready(function() {

});
  
function fvalBuscar(forma){
    return true;
}
function fValida(forma){
    return true;
}

function setUpUIMap(){
    layerGroupMetStatus = L.layerGroup().addTo(map);
    layerGroupMetVariation = L.layerGroup().addTo(map);
    layerGroupRdr = L.layerGroup().addTo(map);
    markerGroupSelected = L.layerGroup().addTo(map);
    
    drawMedicion();
    
    //En modo fullscreen se añaden paneles laterales a mapa y al salir se regresan a su lugar
    map.on('fullscreenchange', function () {
        var mapDiv = document.getElementById('map');
        var sbi = document.getElementById('sidebarInfo');
        var load = document.getElementById('modalLoader');
        var tdSideInfo = document.getElementById('tdSideInfo');
        sbi.style.zIndex = 99999;
        load.style.zIndex = 99999;
		

        sbi.onmouseover = function(){disableMap()};
        sbi.onmouseout = function(){enableMap()};
        
        if (map.isFullscreen()) {
            //console.log('entered fullscreen');
            mapDiv.appendChild(sbi);
            mapDiv.appendChild(load);
        } else {
            //console.log('exited fullscreen');
			sbi.style.zIndex = 1200;
            tdSideInfo.appendChild(sbi);
        }
    });
    
    map.on({
        overlayadd: function(e) {
            //console.log(e.layer.name);
        },
        overlayremove: function(e) {            
            //se remueve capa de estatus medidor y marcador abierto es de estatus medidor
            if(e.layer.name == 'l-s' && openedMarker.startsWith("m-s")){
                closeSidebarInfo();
                console.log('clean status');
            //se remueve capa de variacion medidor y marcador abierto es de variacion medidor
            }else if(e.layer.name == 'l-v' && openedMarker.startsWith("m-v")){
                closeSidebarInfo();
                console.log('clean variation');
            //se remueve capa de lecturista y marcador abierto es de lecturista
            }else if(e.layer.name == 'l-r' && openedMarker.startsWith("m-r")){
                closeSidebarInfo();
                console.log('clean readers');
            }
            //if (e.name === 'Cities') alert('removed');
        }
    });
}


function drawMedicion() {
    //return true;
    
    // generate random whilist items (for the demo)
    // The DOM element you wish to replace with Tagify
    var inputTagFil = document.getElementsByName('filControl')[0];
    //inputTagFil.addEventListener('removeTag', onRemove);
    
    // initialize Tagify on the above input node reference
    if( tagify == null ){
        tagify = new Tagify( inputTagFil,
                            {
                                delimiters : "#",
                                editTags : false,
                                maxTags: 1
                            }
                           );
    
        tagify.on('remove', function(e){
            var filters = tagify.getTagElms();
            //alert(filters);
            //console.log("onRemoveTag:", e.detail, "tagify instance value:", tagify.value);
            //reloadFilters(filters);
            closeSidebarInfo();
        });
    }

    var statusTimbre = 
        $.get( 'dashboard.do',{
            axn : 'infoDashboardAjax',
        },
        function(response) {
            if (response.result == null || !response.result) {
                setTimeout(function(){ drawMedicion() }, 60000);
                return true;
            }
            
            if(response.dashboardName == "MEDICION"){
				//ALERTAGENERAL("Información Actualizada");
				console.log("Dashboard Correcto");
			} else {
				ALERTAGENERAL("Información en curso: " + response.dashboardName);
				console.log("Dashboard INCORRECTO: " + response.dashboardName);
				drawMedicion();
				return;
			}
            console.log("Realiza creación/actualización de Dashboard");
            
            
            iTime = response.interval != null ? response.interval : 15000;
            //Aqui se realiza la respues del ajax
            
            //var infoObject = document.getElementsByName('info')[0].value;
            
            document.getElementById('updateInfo').innerHTML = "( Última actualización " + response.fecha + " )";
            
            //*****************************   INICIA EL CHART LECT 1   *****************************//
            ocultaMsgDashboard();
            document.getElementById("skeletonChartsMed").style.display = "none";
            /*
            var jsonObj3 = response.infoLecturasTomadas;
            porcentajeTimbrado = response.infoLecturasTomadasPorcentaje;
            
            
            var numLects = response.infoLecturasTomadas;
            */
            
            
            
            infoLecturasRdr = response.infoLecturasRdr;
            //drawChartPercent();
			drawChartPercentDonut();
            
            //************************************************************************************//
            
            //*****************************   INICIA EL CHART LECT 2   *****************************//
            
            infoLecturasTomadasType = response.infoLecturasTomadas2;
            drawChartType();
            
            //************************************************************************************//
            
            //*****************************   INICIA EL CHART LECT 3   *****************************//
            infoLecturasTomadasAnm = response.infoLecturasTomadasAnm
            drawChartAnomalies();
            //************************************************************************************//
            

			//DEMO TELEMETRICOS MOSTRAR OCULTAR
			var demoActive = true;
			
			if(demoActive){
			
            //*****************************   INICIA EL CHART LECT HORA   *****************************//
            var dataTmpLectH = [];
            var jsonObjLectH = response.infoLecturasHora;
        
            for(i = 0 ; i < jsonObjLectH.length; i++){
                var lecs = 0;
                
                if(jsonObjLectH[i].lecturas == null)
                    lecs = null;
                else
                    lecs = parseInt( jsonObjLectH[i].lecturas );
                    
                dataTmpLectH.push( [jsonObjLectH[i].hora + " hrs.", lecs, 10 ]);
            }
            
            dataChartLectH = new google.visualization.DataTable();
            dataChartLectH.addColumn('string', 'Horas');
            dataChartLectH.addColumn('number', 'Lecturas');
            dataChartLectH.addColumn('number', 'Base');
            dataChartLectH.addRows(dataTmpLectH, {'className': 'large-font'});
            
            
            optionsLectH = {
                title: 'TELEMETRÍA: Lecturas por Hora',
                //hAxis: {title: 'HORA',  titleTextStyle: {color: '#333'}},
                vAxis: {title: 'LECTURAS', minValue: 0, maxValue: 15},
                'width':'100%',
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'},
                 series: {1: {type: 'line', color: '#257C72'}}
            };
            
            /*
            // Set chart options
            var options4 = {
                'title':'Pagos por Hora',
                'width':450,
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'}
            };*/
            
            // Instantiate and draw our chart, passing in some options.

            chartLectH = new google.visualization.AreaChart(document.getElementsByName('chartLecturasHora')[0]);
            chartLectH.draw(dataChartLectH, optionsLectH);
            
            //************************************************************************************//
            //*****************************   INICIA EL CHART LECT 1 demo   *****************************//
            
            var dataDonut = [];
            porcentajeTimbrado = 91;
           	dataDonut.push( ['Completado', porcentajeTimbrado-0] );
           	dataDonut.push( ['Pendiente', 100-porcentajeTimbrado] );

			//console.log(dataDonut);
            
            var donut = new google.visualization.DataTable();
            donut.addColumn('string', 'Tipo');
            donut.addColumn('number', 'Lecturas');
            donut.addRows(dataDonut, {'className': 'large-font'});

			/*var dataDonut = new google.visualization.arrayToDataTable([
			          ['data-percent', 'Percentage'],
			          ['', porcentajeTimbrado],
			          ['', 100-porcentajeTimbrado]
			        ]);
*/
            var color = '#65a0f2'; //Azul
            if(porcentajeTimbrado > '98')
                color = '#06aa35' //Verde
			// MINIMO 8%, SLICE FONT SIZE
			var sfs = 15;
            var donutOptions = {
                'title':'EFICIENCIA TELEMÉTRICA',
                pieHole: 0.9,
				legend: 'none',
				//legend: {position: 'right', alignment: 'start', maxLines:1, textStyle: {color: 'black'}},
          		//tooltip: { text: 'both', showColorCode: true, trigger: 'none' },
                //pieSliceTextStyle: { color: 'black', fontSize: 14},
          		pieStartAngle: 180,
				slices: { 
					0: { color: color, textStyle: { color: 'transparent'} },
            		1: { color: '#e5e7e7', textStyle: { color: 'transparent'}}
				},
                'width':400,
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                //'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'}
            };
            
            // Instantiate and draw our chart, passing in some options.
			var dataDivElement = document.getElementsByName('chartLect4')[0];
            var chartDonut = new google.visualization.PieChart(dataDivElement);
            chartDonut.draw(donut, donutOptions);

			jQuery('#cnt2').text(porcentajeTimbrado+'%');
       		$('#cnt2').css('color', color);
			$('#cnt2').css('margin-left', '125px');
			$('#cnt2').css('margin-right', '125px');
			// width: 140px;
    		// margin-left: 130px;
    		// margin-right: 130px;

			// After chart is drawn, add chart title
		    /*const node = document.createElement('div');
		    node.className = 'googleChartTitle';
		    node.innerHTML = porcentajeTimbrado+'%';
		
		    // Insert the node inside the chart divs
		    dataDivElement.childNodes[0].childNodes[0].append(node);*/
            
            //************************************************************************************//    
            
            //*****************************   INICIA EL CHART LECT 1   *****************************//
            
            porcentajeTimbrado = 91;
            
            //document.getElementById('lectPercentLabel').innerHTML = "EFICIENCIA";
            //document.getElementById('lectPercentLabel2').innerHTML = "TELEMÉTRICA";
            
            var color = '#65a0f2'; //Azul
            if(porcentajeTimbrado > '98')
                color = '#06aa35' //Verde
            
            if( porcentajeTimbrado != $('.demo-2').attr( 'data-percent') ){
            
                /* No cambiar el title de la pagina
                $(document).ready(function() {
                    document.title = porcentajeTimbrado + '% Cierre de Estados';
                });
                */
                
                $('.demo-2').empty();
                
                $('.demo-2').attr( 'data-percent',porcentajeTimbrado);
                
                $('.demo-2').percentcircle({
                    animate : false,
                    diameter : 100,
                    guage: 25,
                    coverBg: '#fff',
                    bgColor: '#efefef',
                    fillColor: color,
                    percentSize: '24px',
                    percentWeight: 'normal'
                });
            }
            
            //************************************************************************************//
            
            //*****************************   INICIA EL CHART LECT HORA   *****************************//
            
            dataCircuit = google.visualization.arrayToDataTable([
              ['Circuito',          'Circuito', 'Medicion'  ],
              ['C. Medanos',        1413,       1212         ],
              ['Independencia',     1378,       1120        ],
              ['Central',           1223,       1192        ],
              ['Salvarcar',         948,        940         ]
            ]);
            
            
            optionsCircuit = {
                title : 'PÉRDIDAS: Circuito vs Consumo Medido',
                'width':'100%',
                'height':300,
                vAxis: {title: 'M3'},
                hAxis: {title: 'Circuito'},
                seriesType: 'bars',
                //series: {5: {type: 'line'}}
            };
            
            
            // Instantiate and draw our chart, passing in some options.
            chartCircuito = new google.visualization.ComboChart(document.getElementsByName('chartCicuit')[0]);
            chartCircuito.draw(dataCircuit, optionsCircuit);
            
            //************************************************************************************//
            
            document.getElementById('lectAlarm').innerHTML = "12 <i class='fas fa-bell'></i>";
            document.getElementById('lectAlarmLabel').innerHTML = "Incidencias";
            
			} else {
				response.infoMetStatus = [];
				response.infoMetVariation = [];
			}

            reloadMarkersAjax(response.infoMetStatus, response.infoMetVariation, response.infoRdrStatus );
            
            
            /*******    nuevo llamado   *********/
            setTimeout(function(){ drawMedicion() }, iTime);
            
        }
    );
}

function drawChartPercentDonut(){
//*****************************   INICIA EL CHART LECT 1 demo   *****************************//
    numAccs = 0;
    numLects = 0;
    for(i = 0 ; i < infoLecturasRdr.length; i++){
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filLecturista != null){
            if(infoLecturasRdr[i].rdrId != filLecturista){
                continue;
            }
        }
        
        numAccs += infoLecturasRdr[i].cuentas;
        numLects += infoLecturasRdr[i].lecturas;
    }
    
    porcentajeTimbrado = Math.round( (numLects * 100) / numAccs );
    
    var numberFormat = new Intl.NumberFormat('es-MX');
    var numLectsFormatted = numberFormat.format(numLects);
    var dataDonut = [];

   	dataDonut.push( [numLectsFormatted+' Lecturas Capturadas', porcentajeTimbrado-0] );
   	dataDonut.push( ['Pendiente', 100-porcentajeTimbrado] );

    var donut = new google.visualization.DataTable();
    donut.addColumn('string', 'Tipo');
    donut.addColumn('number', 'Lecturas');
    donut.addRows(dataDonut, {'className': 'large-font'});

    var color = '#65a0f2'; //Azul
    if(porcentajeTimbrado > '98')
        color = '#06aa35' //Verde
    // Set chart options
    var donutOptions = {
        'title':'Lecturas Integradas',
        pieHole: 0.9,
		legend: {position: 'right', alignment: 'start', maxLines:1, textStyle: {color: 'black', fontSize: 12}},
		
  		//tooltip: { text: 'both', showColorCode: true, trigger: 'none' },
        //pieSliceTextStyle: { color: 'black', fontSize: 14},
  		pieStartAngle: 180,
		slices: {
            0: { color: color, textStyle: { color: 'transparent'} },
            1: { color: '#e5e7e7', textStyle: { color: 'transparent'}}	
      	},
        'width':400,
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        //'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'}
    };
    
    // Instantiate and draw our chart, passing in some options.
	var dataDivElement = document.getElementsByName('chartLect1')[0];
    var chartDonut = new google.visualization.PieChart(dataDivElement);
    chartDonut.draw(donut, donutOptions);
	jQuery('#cnt1').text(porcentajeTimbrado+'%');
	$('#cnt1').css('color', color);
	// After chart is drawn, add chart title
    /*const node = document.createElement('div');
    node.className = 'googleChartTitle';
    node.innerHTML = porcentajeTimbrado+'%';

    // Insert the node inside the chart divs
    dataDivElement.childNodes[0].childNodes[0].append(node);*/
    
    //************************************************************************************//    
}
function drawChartPercent(){
	
	//TODO
    numAccs = 0;
    numLects = 0;
    for(i = 0 ; i < infoLecturasRdr.length; i++){
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filLecturista != null){
            if(infoLecturasRdr[i].rdrId != filLecturista){
                continue;
            }
        }
        
        numAccs += infoLecturasRdr[i].cuentas;
        numLects += infoLecturasRdr[i].lecturas;
    }
    

    porcentajeTimbrado = Math.round( (numLects * 100) / numAccs );
    
    var numberFormat = new Intl.NumberFormat('es-MX');
    var numLectsFormatted = numberFormat.format(numLects);
    //console.log(formatted);
    
    document.getElementById('lectNums').innerHTML = numLectsFormatted;
    document.getElementById('lectLabel').innerHTML = "LECTURAS INTEGRADAS";
    
    var color = '#65a0f2'; //Azul
    if(porcentajeTimbrado > '98')
        color = '#06aa35' //Verde
    
    if( porcentajeTimbrado != $('.demo-1').attr( 'data-percent') ){
    
        /* No cambiar el title de la pagina
        $(document).ready(function() {
            document.title = porcentajeTimbrado + '% Cierre de Estados';
        });
        */
        
        $('.demo-1').empty();
        
        $('.demo-1').attr( 'data-percent',porcentajeTimbrado);
        
        $('.demo-1').percentcircle({
            animate : false,
            diameter : 100,
            guage: 25,
            coverBg: '#fff',
            bgColor: '#efefef',
            fillColor: color,
            percentSize: '24px',
            percentWeight: 'normal'
        });
    }
}

function drawChartAnomalies(){
    
    var dataTmpAnm = [];
    
    //Se debe sumarizar la información, omitiendo el filtro en caso de estar elegido
    for(i = 0 ; i < infoLecturasTomadasAnm.length; i++){
        //dataTmpAnm.push( [jsonObjAnm[i].anomalia, jsonObjAnm[i].lecturas]);
        
        //Se omiten las fuentes que no coinciden con el filtro
        if(filLecturista != null){
            if(infoLecturasTomadasAnm[i].rdrId != filLecturista){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < dataTmpAnm.length; j++ ){
        
            if(  dataTmpAnm[j][0] == infoLecturasTomadasAnm[i].anomalia ){
                
                dataTmpAnm[j][1] = dataTmpAnm[j][1] + infoLecturasTomadasAnm[i].lecturas;
                found = true;
                break;
            }
        }
        if(!found){
            dataTmpAnm.push( [ infoLecturasTomadasAnm[i].anomalia,  infoLecturasTomadasAnm[i].lecturas ] );
        } 
    }

    dataChartAnm = new google.visualization.DataTable();
    dataChartAnm.addColumn('string', 'Anomalia');
    dataChartAnm.addColumn('number', 'Lecturas');
    dataChartAnm.addRows(dataTmpAnm, {'className': 'large-font'});
    
    // Set chart options
    optionsAnm = {
        'title':'Anomalias en Captura',
        'width':'100%',
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'}
    };
    
    // Instantiate and draw our chart, passing in some options.
    chartAnm = new google.visualization.PieChart(document.getElementsByName('chartLect3')[0]);
    chartAnm.draw(dataChartAnm, optionsAnm);
}

function drawChartType(){

    var dataTmp3 = [];

    for(i = 0 ; i < infoLecturasTomadasType.length; i++){
        //dataTmp3.push( [jsonObj3[i].tipo, jsonObj3[i].lecturas]);
        
        //Se omiten las fuentes que no coinciden con el filtro
        if(filLecturista != null){
            if(infoLecturasTomadasType[i].rdrId != filLecturista){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < dataTmp3.length; j++ ){
        
            if(  dataTmp3[j][0] == infoLecturasTomadasType[i].tipo ){
                
                dataTmp3[j][1] = dataTmp3[j][1] + infoLecturasTomadasType[i].lecturas;
                found = true;
                break;
            }
        }
        if(!found){
            dataTmp3.push( [ infoLecturasTomadasType[i].tipo,  infoLecturasTomadasType[i].lecturas ] );
        } 
        
        
    }

    dataChart3 = new google.visualization.DataTable();
    dataChart3.addColumn('string', 'Tipo');
    dataChart3.addColumn('number', 'Lecturas');
    dataChart3.addRows(dataTmp3, {'className': 'large-font'});
    
    // Set chart options
    options3 = {
        'title':'Tipo de Captura',
        'width':'100%',
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'}
    };
    
    // Instantiate and draw our chart, passing in some options.
    chart3 = new google.visualization.PieChart(document.getElementsByName('chartLect2')[0]);
    chart3.draw(dataChart3, options3);
    
}

function chartAccConsumption(){
    //*****************************   INICIA EL CHART LECT HORA   *****************************//
            var min = 0.0100;
            var max = 0.0400;
            
            dataAcc = google.visualization.arrayToDataTable([
              ['HORA',      'CONSUMO'],
              ['00 hrs',    0.001],
              ['01 hrs',    0.002],
              ['02 hrs',    0.001],
              ['03 hrs',    0.000],
              ['04 hrs',    0.001],
              ['05 hrs',    0.002],
              ['06 hrs',    0.011],
              ['07 hrs',    0.010 + Math.random() * (max - min )],
              ['08 hrs',    0.010 + Math.random() * (max - min )],
              ['09 hrs',    0.010 + Math.random() * (max - min )],
              ['10 hrs',    0.010 + Math.random() * (max - min )],
              ['11 hrs',    0.010 + Math.random() * (max - min )],
              ['12 hrs',    0.010 + Math.random() * (max - min )],
              ['13 hrs',    0.010 + Math.random() * (max - min )],
              ['14 hrs',    0.010 + Math.random() * (max - min )],
              ['15 hrs',    0.010 + Math.random() * (max - min )],
              ['16 hrs',    0.010 + Math.random() * (max - min )],
              ['17 hrs',    0.010 + Math.random() * (max - min )],
              ['18 hrs',    0.010 + Math.random() * (max - min )],
              ['19 hrs',    0.010 + Math.random() * (max - min )],
              ['20 hrs',    0.010 + Math.random() * (max - min )],
              ['21 hrs',    0.010 + Math.random() * (max - min )],
              ['22 hrs',    0.010 + Math.random() * (max - min )],
              ['23 hrs',    0.010 + Math.random() * (max - min )],
            ]);
            
            
            optionsAcc = {
                title : 'Consumo Diario Promedio',
                'width':'100%',
                'height':150,
                vAxis: {title: 'M3'},
                hAxis: {title: 'HORA'},
                seriesType: 'bars',
                //series: {5: {type: 'line'}}
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'},
            };
            
            
            // Instantiate and draw our chart, passing in some options.
            chartAcc = new google.visualization.ColumnChart(document.getElementsByName('chartAccConsumption')[0]);
            chartAcc.draw(dataAcc, optionsAcc);
            
            //************************************************************************************//
}

/***************************************************************/
function reloadMarkersAjax(jsonMarkers, jsonMarkersVariation, jsonRdrMarkers){
    
    //Se borran los marcadores existentes
    layerGroupMetStatus.clearLayers();
    layerGroupMetVariation.clearLayers();
    layerGroupRdr.clearLayers();
    
    //Se comienza la creación de nuevos marcadores    
    for(i=0; i<jsonMarkers.length; i++){
        obj = [jsonMarkers[i].latitude, jsonMarkers[i].longitude];
        
        var icon = "";
        var metMsg = "";
        var color = "";
        if(jsonMarkers[i].color == "VERDE"){
            //icon = "meterMarkerGreen.png";
            icon = "tachometer-alt";
            color = "#16A05D"
            metMsg = "Medidor correcto";
        }
        if(jsonMarkers[i].color == "AMARILLO"){
            //icon = "meterMarkerYellow.png";
            icon = "tachometer-alt";
            color = "#FECD42"
            metMsg = "Medidor sin lectura actual";
        }
        if(jsonMarkers[i].color == "ROJO"){
            //icon = "meterMarkerRed.png";
            icon = "tachometer-alt";
            color = "#FF5252"
            metMsg = "Medidor con falla";
        }
            
        /*blackPoint = L.icon({
            iconUrl: 'img/'+ icon,
            iconSize: [50, 60], // size of the icon
            iconAnchor: [5, 10], // point of the icon which will correspond to marker's location
            popupAnchor: [5, -6] // point from which the popup should open relative to the iconAnchor
         });*/
         
        var metConsumptionMarker = '<div class="marker"><span style="background: '+ color +' !important;"><b><i class="fas fa-'+ icon +'" style="color: #fff; font-size:16px;"></i></b></span></div>';
        
        metConsumptionPoint = L.divIcon({
            html: metConsumptionMarker,
            iconSize: [0, 0],
            iconAnchor: [0, 0],
            popupAnchor: [0, -30],
            className: 'my-icon',
        });
                
        var selectedConsumptionMarker = '<div class="selectedMarker"><span><b></b></span></div>';
            
        var selectedConsumptionPoint = L.divIcon({
            html: selectedConsumptionMarker,
            iconSize: [0, 0],
            iconAnchor: [0, 0],
            popupAnchor: [0, -30],
            className: 'myIcon'
        });         
            
        var marker = new L.Marker(obj, {icon:metConsumptionPoint, draggable: false})/*.bindPopup(
            '<div><h3>Cuenta: '+jsonMarkers[i].accId+'</h3></div>' +
            ' <h2>'+metMsg+'</h2>' +
            //'<button style="padding:10px; font-size: 14px;" class="btn" id="info" onclick="chartAccConsumption(); return false;"><i class="fa fa-bar-chart"></i>Consumos</button>' +
            '<div class"container" class="" style="height: 150px;width: 300px;">' +
            //'<button style="padding:10px; font-size: 14px;" class="btn" id="info"><i class="fas fa-trash"></i> Informaci?n</button>' +
            '   <div id="chartAccConsumption" name="chartAccConsumption"></div>' +
            //'   <script>chartAccConsumption()</script>' + 
            '   <a href="aclaraciones.do?axn=findAccount&ACC_ID=' + jsonMarkers[i].accId + '" class="button">Informaci?n de cuenta</a>' +
            '</div>'
        )*/.on('click', function (e) {                            
            map.panTo(e.sourceTarget._latlng);
            closeSidebarInfo();
            var currentMarker = new L.Marker(e.sourceTarget._latlng, {icon:selectedConsumptionPoint, draggable: false}).addTo(markerGroupSelected).on('click', function(){ closeSidebarInfo(); });
            openedMarker = "m-s" + e.sourceTarget._infoObj.Cuenta;
            showInfoSidebar(e.sourceTarget);
        }).addTo(layerGroupMetStatus);
    
        infoObj = {};
        infoObj[""] = metMsg;
        infoObj["Cuenta"] = jsonMarkers[i].accId;
        //infoObj["Nombre"] = jsonMarkersVariation[i].name;
        //infoObj["Direcci?n"] = jsonMarkersVariation[i].cliDir;
        //infoObj["Localizaci?n"] = jsonMarkersVariation[i].loc;
        //infoObj["Fecha de Lectura"] = jsonMarkersVariation[i].lecDate; 
               
        marker["_infoObj"] = infoObj;
        marker["_color"] = color;
        marker["_id"] = "m-s" + jsonMarkers[i].accId;
    
    }
    
    if(jsonMarkers.length <= 0){
        layerGroupMetStatus.remove(map)
    }
    
    
    //Se comienza la creaci?n de nuevos marcadores    
    for(i=0; i<jsonMarkersVariation.length; i++){
        obj = [jsonMarkersVariation[i].latitude, jsonMarkersVariation[i].longitude];
        
        var icon = "";
        var metMsg = "";
        var color = "";
        if(jsonMarkersVariation[i].variacion == 0){
            //icon = "meterMarkerGreenOK.png";
            icon = "check";
            color = "#16A05D"
            metMsg = "Consumo en rango";
        }
        if(jsonMarkersVariation[i].variacion < 0){
            //icon = "meterMarkerBlueLow.png";
            icon = "long-arrow-alt-down";
            color = "#4C87E6"
            metMsg = "Consumo menor: " + jsonMarkersVariation[i].variacion + "%";
        }
        if(jsonMarkersVariation[i].variacion > 0 ){
            //icon = "meterMarkerRedHigh.png";
            icon = "long-arrow-alt-up";
            color = "#FF5252"
            metMsg = "Consumo mayor: " + jsonMarkersVariation[i].variacion + "%";
        }
            
        /*metVariationPoint = L.icon({
            iconUrl: 'img/'+ icon,
            iconSize: [50, 60], // size of the icon
            iconAnchor: [5, 10], // point of the icon which will correspond to marker's location
            popupAnchor: [5, -6] // point from which the popup should open relative to the iconAnchor
         });*/
         
        var metVariationMarker = '<div class="marker"><span style="background: '+ color +' !important;"><b><i class="fas fa-'+ icon +'" style="color: #fff; font-size:16px;"></i></b></span></div>';
        
        metVariationPoint = L.divIcon({
            html: metVariationMarker,
            iconSize: [0, 0],
            iconAnchor: [0, 0],
            popupAnchor: [0, -30],
            className: 'my-icon',
        });
                
        var selectedMetVariationMarker = '<div class="selectedMarker"><span><b></b></span></div>';
            
        var selectedVariationPoint = L.divIcon({
            html: selectedMetVariationMarker,
            iconSize: [0, 0],
            iconAnchor: [0, 0],
            popupAnchor: [0, -30],
            className: 'myIcon'
        });
            
        var marker = new L.Marker(obj, {icon:metVariationPoint, draggable: false})/*.bindPopup(
            '<div><h3>Cuenta: '+jsonMarkersVariation[i].accId+'</h3></div>' +
            ' <h2>'+metMsg+'</h2>' +
            //'<button style="padding:10px; font-size: 14px;" class="btn" id="info" onclick="chartAccConsumption(); return false;"><i class="fa fa-bar-chart"></i>Consumos</button>' +
            '<div class"container" class="" style="height: 190px;width: 300px;">' +
            //'<button style="padding:10px; font-size: 14px;" class="btn" id="info"><i class="fas fa-trash"></i> Informaci?n</button>' +
            '   <div id="chartAccConsumption" name="chartAccConsumption"></div>' +
            //'   <script>chartAccConsumption()</script>' + 
            '   <a href="aclaraciones.do?axn=findAccount&ACC_ID=' + jsonMarkersVariation[i].accId + '" class="button">Informaci?n de cuenta</a>' +
            '<br/><button title="Informaci?n" style="padding:10px; font-size: 9px;" class="btn" id="info" onclick="; return false;" type="button"><i class="fas fa-info-circle"></i></button>' +
            '</div>'
        )*/.on('click', function (e) {                           
            map.panTo(e.sourceTarget._latlng);
            closeSidebarInfo();
            var currentMarker = new L.Marker(e.sourceTarget._latlng, {icon:selectedVariationPoint, draggable: false}).addTo(markerGroupSelected).on('click', function(){ closeSidebarInfo(); });
            openedMarker = "m-v" + e.sourceTarget._infoObj.Cuenta;
            showInfoSidebar(e.sourceTarget);
        }).addTo(layerGroupMetVariation);
        
            infoObj = {};
            infoObj[""] = metMsg;
            infoObj["Cuenta"] = jsonMarkersVariation[i].accId;
            infoObj["Nombre"] = jsonMarkersVariation[i].name;
            infoObj["Dirección"] = jsonMarkersVariation[i].cliDir;
            infoObj["Localización"] = jsonMarkersVariation[i].loc;
            infoObj["Fecha de Lectura"] = jsonMarkersVariation[i].lecDate; 
               
            marker["_infoObj"] = infoObj;
            marker["_color"] = color;
            marker["_id"] = "m-v" + jsonMarkersVariation[i].accId;    
    }
    
    if(jsonMarkersVariation.length <= 0){
        layerGroupMetVariation.remove(map)
    }
            
    
    //Se comienza la creaci?n de nuevos marcadores de lecturistas   
    for(i=0; i<jsonRdrMarkers.length; i++){
        obj = [jsonRdrMarkers[i].latitude, jsonRdrMarkers[i].longitude];
        
        //var icon = "captureLecture.gif";
        var icon = "img/captureLecture.gif";
        
        /*rdrPoint = L.icon({
            iconUrl: 'img/'+ icon,
            iconSize: [60, 60], // size of the icon
            iconAnchor: [0, 0], // point of the icon which will correspond to marker's location
            popupAnchor: [5, -6] // point from which the popup should open relative to the iconAnchor
         });*/
         
        var rdrMarker = '<div class="marker"><span style="background: transparent !important;"><b><img src="' + icon + '" title="" alt="" style="width:60px; height:auto;"/></b></span></div>';
            
        var rdrPoint = L.divIcon({
            html: rdrMarker,
            iconSize: [0, 0],
            iconAnchor: [0, 0],
            popupAnchor: [0, -30],
            className: 'myIcon'
        });
         
         var selectedMarkerRdr = '<div class="selectedMarkerRdr"><span><b></b></span></div>';
            
        var selectedRdrPoint = L.divIcon({
            html: selectedMarkerRdr,
            iconSize: [0, 0],
            iconAnchor: [0, 0],
            popupAnchor: [0, -30],
            className: 'myIcon'
        });
         
         
        var marker = new L.Marker(obj, {icon:rdrPoint, draggable: false})/*.bindPopup(
            '<div class=""><h3>Lecturista: '+jsonRdrMarkers[i].rdrId+'</h3></div>' +
            '   <h2>'+jsonRdrMarkers[i].nombre+'</h2>'+
            '   <h4>?ltima integraci?n: '+jsonRdrMarkers[i].fechaLectura+'</h4>'+
            '<div class"container">' +
            //'<button style="padding:10px; font-size: 14px;" class="btn" id="info"><i class="fas fa-trash"></i> Informaci?n</button>' +
            //'   <a href="aclaraciones.do?axn=findAccount&ACC_ID=' + jsonMarkers[i].accId + '" class="button">Informaci?n de cuenta</a>' +
            '   <h3> Cuenta: '+jsonRdrMarkers[i].accId+'</h3>'+
            '   <h4> Direcci?n: '+jsonRdrMarkers[i].direccion+'</h4>'+
            '</div>'
        )*/
        .on('click', function (e) {
                map.panTo(e.sourceTarget._latlng); //posiciona vista de mapa tomando como centro el marcador
                closeSidebarInfo();
                //alert("LECTURISTA: " + e.sourceTarget._infoObj.Lecturista + "    CUENTA: " + e.sourceTarget._infoObj.Cuenta);
                var currentMarker = new L.Marker(e.sourceTarget._latlng, {icon:selectedRdrPoint, draggable: false}).addTo(markerGroupSelected).on('click', function(){ closeSidebarInfo(); }); // añade nuevo marcador con fondo transparente en la misma posicion del seleccionado
                //Invocar el filtrado de gr�ficos por lecturista seleccionado
                openedMarker = "m-r" + e.sourceTarget._infoObj.LecturistaID;
                showInfoSidebar(e.sourceTarget);
                filLecturista = e.sourceTarget._infoObj.LecturistaID;
                tagify.addTags(["LECTURISTA: " + filLecturista + ' ' + e.sourceTarget._infoObj.Lecturista]);
                //drawChartPercent();
				drawChartPercentDonut();
                drawChartAnomalies();
                drawChartType();
            }
        );
        //.addTo(layerGroupRdr);
        /*  
        var marker = new L.Marker(obj, {icon:rdrPoint, draggable: false}).bindPopup(
            '<div class=""><h3>Lecturista: '+jsonRdrMarkers[i].rdrId+'</h3></div>' +
            '   <h2>'+jsonRdrMarkers[i].nombre+'</h2>'+
            '<div class"container">' +
            //'<button style="padding:10px; font-size: 14px;" class="btn" id="info"><i class="fas fa-trash"></i> Información</button>' +
            //'   <a href="aclaraciones.do?axn=findAccount&ACC_ID=' + jsonMarkers[i].accId + '" class="button">Informaci?n de cuenta</a>' +
            '</div>'
        ).addTo(layerGroupRdr);
        */
        
        infoObj = {};
        infoObj["LecturistaID"] = jsonRdrMarkers[i].rdrId;
        infoObj["Lecturista"] = jsonRdrMarkers[i].nombre;
        infoObj["Cuenta"] = jsonRdrMarkers[i].accId;
        infoObj["Fecha de Integración"] = jsonRdrMarkers[i].fechaLectura;
        infoObj["Dirección"] = jsonRdrMarkers[i].direccion;
        infoObj["Periodo"] = jsonRdrMarkers[i].periodo;
        infoObj["Lectura"] = jsonRdrMarkers[i].lectura;
        infoObj["Anomalía"] = jsonRdrMarkers[i].anomalia;
        infoObj["URLImage"] = jsonRdrMarkers[i].urlImage;
        
        marker["_infoObj"] = infoObj;
        marker["_color"] = '#BDBDBD';
        marker["_id"] = "m-r" + jsonRdrMarkers[i].rdrId;
        marker.addTo(layerGroupRdr);
    }
    
    if(jsonRdrMarkers.length <= 0){
        //layerGroupRdr.remove(map)
    }
    
    //
    overlaysDinamic = {};
    
    
    layerGroupMetStatus.name = "l-s";
    layerGroupMetVariation.name = "l-v";
    layerGroupRdr.name = "l-r";
    
    overlaysDinamic["<i class='fas fa-satellite-dish' style='font-size:12px;color:#99A893'></i> Medidor Estatus"] = layerGroupMetStatus;
    overlaysDinamic["<i class='fas fa-traffic-light' style='font-size:12px;color:#99A893'></i> Medidor Consumo"] = layerGroupMetVariation;
    overlaysDinamic["<i class='fas fa-mobile-alt' style='font-size:12px;color:#99A893'></i> Lecturista (" + jsonRdrMarkers.length + ")"] = layerGroupRdr;
    
    /*overlays = {
        "<i class='fas fa-satellite-dish' style='font-size:12px;color:#99A893'></i> Medidor Estatus": layerGroupMetStatus,
        "<i class='fas fa-traffic-light' style='font-size:12px;color:#99A893'></i> Medidor Consumo": layerGroupMetVariation,
        "<i class='fas fa-mobile-alt' style='font-size:12px;color:#99A893'></i> Lecturista": layerGroupRdr,
    };*/
    
    if(openedMarker.startsWith("m-")){
         var marker = map.getMarkerById(openedMarker);
         closeSidebarInfo();
         if(marker!=null){
            marker.fire('click');
         }
    }
    changeControl();
   
}
function listMenuMedicion(fiels,titles){

    document.getElementById('contenidoInfo').innerHTML = '';
    var bloque = '';
    for(i=0; i<fiels.length; i++){
        bloque += '<div class="text" style="color: black;font-size: 28px;"> '+titles[i]+': '+fiels[i]+'</div>';
    }
  $('#contenidoInfo').append(bloque); 
}

var currentBgColor = null;
function showInfoSidebar(target){
    document.getElementById('contenidoInfo').innerHTML = '';
    var bloque = '';
    var classBgColor = target._color.slice(1) + '66';
    
    var svgURL = `url('data:image/svg+xml,%3Csvg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 800 88.7"%3E%3Cpath d="M800 56.9c-155.5 0-204.9-50-405.5-49.9-200 0-250 49.9-394.5 49.9v31.8h800v-.2-31.6z" fill="%23`+classBgColor+`"/%3E%3C/svg%3E')`;
    
    document.getElementById("wave1").style.background  = svgURL;
    document.getElementById("wave2").style.background  = svgURL;
    document.getElementById("wave3").style.background  = svgURL;
    
    /*if(currentBgColor != null){
        document.getElementById("sideInfoHeader").classList.remove(currentBgColor);
    }
    document.getElementById("sideInfoHeader").classList.add(classBgColor);*/
    
    //currentBgColor = classBgColor;
    for(i=0; i < Object.keys(target._infoObj).length; i++){
        if(Object.keys(target._infoObj)[i].startsWith("URL")){
            //Evita pintar valores de URL
            continue;
        }
        if(Object.keys(target._infoObj)[i] == ""){
            bloque += '<span style="font-size:14px; font-weight: bold; text-transform: uppercase;">'+target._infoObj[Object.keys(target._infoObj)[i]]+'</span></div>';
        }else{
            bloque += '<div><span style="font-size:14px; font-weight: bold; text-transform: uppercase;"> '+
                        Object.keys(target._infoObj)[i] +
                        ':</span> <span style="font-size:14px; font-weight: normal; text-transform: uppercase;">'+
                        target._infoObj[Object.keys(target._infoObj)[i]] +
                        '</span></div>';
        }
        bloque += '<br>';
    }
        //bloque += '<div class="skeleton skeleton-image" style="--i-w: 300px; --c-bg: #f8f7fc;"></div>';
        //solo marcadores de lecturistas
        if(openedMarker.startsWith("m-r")){
            if(target._infoObj.URLImage != null){
                bloque += '<div id="skeletonImgRDR" style="display:block" align="center"><div class="skeleton skeleton-rect imgRdr" style="--rect-h: 250px; --lines: 0; --bg: #e5e5e6; --shine: #d3d3d4;"></div></div>';
                bloque += '<div id="originalImgRDR" style="display:none" align="center"><img src="' + target._infoObj.URLImage + '"title="" alt="" class="imgRdr" onload="hideSkeletonImgRDR()" onclick="divHideShow('+target._infoObj.Cuenta+","+target._infoObj.LecturistaID+","+ "'" + target._infoObj.URLImage+ "'" + ')" onerror="showErrorLoadImg()"/></div>';
                bloque += '<div id="errorImgRDR" style="display:none" align="center"><img src="img/inf.png" title="" alt="" class="imgRdr"/></div>';
            }else{
                bloque += '<div id="errorImgRDR" style="display:block" align="center"><img src="img/inf.png" title="" alt="" class="imgRdr"/></div>';
            }
        }
        
        bloque += '<div id="chartAccConsumption" name="chartAccConsumption"></div>';
        bloque += '<div><h5><a href="aclaraciones.do?axn=findAccount&ACC_ID=' + target._infoObj.Cuenta + '" class="button" target="_blank">Ver más información de cuenta</a></h5></div>'
        
    $('#contenidoInfo').append(bloque);
    toggleSidebarInfo();
    chartAccConsumption();
	
}

function divHideShow(cuenta,lecturistaId,urlImage){
    //ALERTAGENERAL("entra a " + div);
    if (document.getElementById){ 
  
        fOpenModalImg(cuenta,lecturistaId,urlImage);
    }
    return false;
}

function fOpenModalImg(cuenta,lecturistaId,urlImage) {
	
	var modalImg = null;
	var containerImg = null;
	var spanCloseImg = null;
	if (map.isFullscreen()) {
        //Coloca el div sobre el #map en caso de estar en FULLSCREEN
		modalImg = document.getElementById("modalImgFS");
		containerImg = document.getElementById("containerImgFS");
		spanCloseImg = document.getElementById("closeImgFS"); // Get the <span> element that closes the modal
    } else {
        modalImg = document.getElementById("modalImgNFS");
		containerImg = document.getElementById("containerImgNFS");
		spanCloseImg = document.getElementById("closeImgNFS"); // Get the <span> element that closes the modal
    }
    
    containerImg.innerHTML = "";
    containerImg.innerHTML = '<img style="margin: auto; max-width: 100%; max-height: 100%;" src="'+urlImage+'" title="" alt="" class="img-responsive" />';
	
    modalImg.style.display = "block";
    
    // When the user clicks on <span> (x), close the modal
    spanCloseImg.onclick = function() {
		modalImg.style.display = "none";
    }

    // When the user clicks anywhere outside of the modal, close it
    window.onclick = function(event) {
		if (event.target == modalImg) {
        	modalImg.style.display = "none";
      	}
    }
}

function fOpenModalImgBck(cuenta,lecturistaId,urlImage) {
	
	var divModal = '';
	divModal += '<div id="modalImg" class="modal-custom">';
	divModal += '	<!-- Modal content -->';
	divModal += '	<div class="modal-content-custom">';
	divModal += '		<span class="close">&times;</span>';
	divModal += '			<div class="wrapper-custom" id="imgContainer">';       
	divModal += '			</div>';
	divModal += '	</div>';
	divModal += '</div>';
	
	if (map.isFullscreen()) {
        //Coloca el div sobre el #map en caso de estar en FULLSCREEN
		$("#map").append(divModal);
		
    } else {
        //Coloca el div sobre el #myCont en caso de NO estar en FULLSCREEN
        var sbi = document.getElementById('sidebarInfo');
        sbi.style.zIndex = 1200;
		var tdSideInfo = document.getElementById('tdSideInfo');
		
		$("#myCont").append(divModal);
    }
	
    var percentHeight = 0.65;
    var heightModal = screen.height*percentHeight;
    
	var modal = null;
    document.getElementById("imgContainer").innerHTML = "";
    document.getElementById('imgContainer').innerHTML = '<img  src="'+urlImage+'" title="" alt="" class="img-responsive" />';
	
    modal = document.getElementById("modalImg");
    // Get the <span> element that closes the modal
    var span = document.getElementsByClassName("close")[0];
    modal.style.display = "block";
    
    // When the user clicks on <span> (x), close the modal
    span.onclick = function() {
		modal.style.display = "none";
    }

    // When the user clicks anywhere outside of the modal, close it
    window.onclick = function(event) {
		if (event.target == modal) {
        	modal.style.display = "none";
      	}
    }
}


//ID //PATH = URLImagen //fecha = fecha de integración, descripcion = anomalia
function ALERTAIMAGEN(cuenta,lecturistaId,urlImage) { // recibo target? y dentro uso 
	bootbox.dialog({
	/*title : '',*/
	message: '<div class="form-group col-md-12"><div class="form-group col-md-4"><span>CUENTA: </span>'+cuenta+' </div> <div class="form-group col-md-8"><span>LECTURISTAID: </span>'+lecturistaId+'</div></div> <img  src="'+urlImage+'" title="" alt="" class="img-responsive" />',  
	backdrop:false,
	buttons : {
		success : {
	    label : "Aceptar",
	    className : "btn-primary principal",
	   }
	  }
	 });
}



function hideSkeletonImgRDR(){
    document.getElementById("skeletonImgRDR").style.display = "none";
    document.getElementById("errorImgRDR").style.display = "none";
    document.getElementById("originalImgRDR").style.display = "block"
}

function showErrorLoadImg(){
    document.getElementById("skeletonImgRDR").style.display = "none";
    document.getElementById("errorImgRDR").style.display = "block";
    document.getElementById("originalImgRDR").style.display = "none";
}

function toggleSidebarInfo() {
    if(document.getElementById("sidebar").classList.contains('active')){
        document.getElementById("sidebar").classList.remove('active');
        document.getElementById("hamMenu").classList.remove('change');
    }
    document.getElementById("sidebarInfo").classList.add('active');
    document.getElementById('titleDashInfo').innerHTML = 'INFORMACIÓN'//title;
}

function closeSidebarInfo(){
    markerGroupSelected.clearLayers();
    openedMarker = '';
    document.getElementById("hamMenu").classList.remove('change');
    document.getElementById("sidebarInfo").classList.remove('active');
    
    tagify.removeAllTags();
    filLecturista = null;
    //drawChartPercent();
	drawChartPercentDonut();
    drawChartAnomalies();
    drawChartType();
}

function resize(){
		
	if(dataChartLectH != null && optionsLectH != null)
		chartLectH.draw(dataChartLectH, optionsLectH);
		
	if(dataCircuit != null && optionsCircuit != null)
		chartCircuito.draw(dataCircuit, optionsCircuit);
		
	if(dataChartAnm != null && optionsAnm != null)
	chartAnm.draw(dataChartAnm, optionsAnm);
	
	if(dataChart3 != null && options3 != null)
		chart3.draw(dataChart3, options3);
		
	if(dataAcc != null && optionsAcc != null)
		chartAcc.draw(dataAcc, optionsAcc);
}

var mediaqueryList1580 = window.matchMedia("(max-width: 1580px)");
mediaqueryList1580.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 1580px");
	resize();
});

var mediaqueryList1280 = window.matchMedia("(max-width: 1280px)");
mediaqueryList1280.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 1280px");
	resize();
});

var mediaqueryList1024 = window.matchMedia("(max-width: 1024px)");
mediaqueryList1024.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 1024px");
	resize();
});

var mediaqueryList992 = window.matchMedia("(max-width: 992px)");
mediaqueryList992.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 992px");
	resize();
});

var mediaqueryList768 = window.matchMedia("(max-width: 768px)");
mediaqueryList768.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 768px");
	resize();
});

var mediaqueryList600 = window.matchMedia("(max-width: 600px)");
mediaqueryList600.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 600px");
	resize();
});

var mediaqueryList550 = window.matchMedia("(max-width: 550px)");
mediaqueryList550.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 550px");
	resize();
});

var mediaqueryList320 = window.matchMedia("(max-width: 320px)");
mediaqueryList320.addListener( function(EventoMediaQueryList) {
	console.log("entrando a 320px");
	resize();
});

