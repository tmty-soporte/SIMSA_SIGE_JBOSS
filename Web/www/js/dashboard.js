// Load the Visualization API and the piechart package.
google.charts.load('current', {'packages':['table','corechart']});
google.charts.setOnLoadCallback(drawOT1);

var tagify = null;

//Filtros
var filHora = null;
var filEstablecimiento= null;
var filFuente = null;
var filHoraRow = null;
var filEstablecimientoRow = null;
var filFuenteRow = null;

// Informaci�n de pagos
var infoPagos = null;

// Charts
var chartPagosHoraTran = null;
var chartPagosHoraMonto = null;
var chartPagosEstablecimientoTran = null;
var chartPagosEstablecimientoMonto = null;
var chartPagosFuentaTran = null;
var chartPagosFuenteMonto = null;
var iTime = 0;

function fvalBuscar(forma){
    return true;
}
function fValida(forma){
    return true;
}

function drawOT12() {
}

function drawOT1() {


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
            reloadFilters(filters);
        });
    }
    
    drawFilters();

    if(!canUpdateChartsGral){
        return true;
    }
    //return true;
    var statusTimbre = 
        $.get( 'dashboard.do',{
            axn : 'infoDashboardGralAjax',
        },
        function(response) {
            if (response.result == null || !response.result) {
                setTimeout(function(){ drawOT1() }, 60000);
                return true;
            }
            
            iTime = response.interval != null ? response.interval : 15000;
            //Aqui se realiza la respues del ajax
            
            //var infoObject = document.getElementsByName('info')[0].value;
            
            document.getElementById('updateInfo').innerHTML = "( Última actualización " + response.fecha + " )";
    
    
            //*****************************   INICIA EL CHART OT 1   *****************************//
            ocultaMsgDashboard();
            document.getElementById("skeletonChartsGral").style.display = "none";
            
            var dataTmp = [];
            //var jsonObj = JSON.parse(infoObject).infoOT1;
            var jsonObj = response.infoOT1;
        
            for(i = 0 ; i < jsonObj.length; i++){
                dataTmp.push( [jsonObj[i].tipo, jsonObj[i].num]);
            }
            
            //console.log(dataTmp);
            var dataChart = new google.visualization.DataTable();
            dataChart.addColumn('string', 'Tipo Orden');
            dataChart.addColumn('number', 'N�mero');
            dataChart.addRows(dataTmp, {'className': 'large-font'});
            
            // Set chart options
            var options = {
                'title':'OT En Curso (Tipo)',
                'width':400,
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'}
            };
            
            // Instantiate and draw our chart, passing in some options.
            var chart = new google.visualization.PieChart(document.getElementsByName('chartOT1')[0]);
            chart.draw(dataChart, options);
        
            //************************************************************************************//         
            
            //*****************************   INICIA EL CHART OT 2   *****************************//
        
            var dataTmp2 = [];
            var jsonObj2 = response.infoOT2;
        
            for(i = 0 ; i < jsonObj2.length; i++){
                dataTmp2.push( [jsonObj2[i].subsistema, jsonObj2[i].num]);
            }
            
            var dataChart2 = new google.visualization.DataTable();
            dataChart2.addColumn('string', 'Subsistema');
            dataChart2.addColumn('number', 'N�mero');
            dataChart2.addRows(dataTmp2, {'className': 'large-font'});
            
            // Set chart options
            var options2 = {
                'title':'OT En Curso (Oficinas)',
                'width':400,
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'}
            };
            
            // Instantiate and draw our chart, passing in some options.
            var chart2 = new google.visualization.PieChart(document.getElementsByName('chartOT2')[0]);
            chart2.draw(dataChart2, options2);
            
            //************************************************************************************//
            
            //*****************************   INICIA EL CHART OT 3   *****************************//
        
            var dataTmpAtend = [];
            var jsonObjAtend = response.infoOTAtendida;
        
            for(i = 0 ; i < jsonObjAtend.length; i++){
                dataTmpAtend.push( [jsonObjAtend[i].tipo, jsonObjAtend[i].num]);
            }
            var dataChartAtend = new google.visualization.DataTable();
            dataChartAtend.addColumn('string', 'Tipo');
            dataChartAtend.addColumn('number', 'N�mero');
            dataChartAtend.addRows(dataTmpAtend, {'className': 'large-font'});
            
            // Set chart options
            var optionsAtend = {
                'title':'OT Atendidas (hoy)',
                'width':400,
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'}
            };
            
            // Instantiate and draw our chart, passing in some options.
            var chartAtend = new google.visualization.PieChart(document.getElementsByName('chartOT3')[0]);
            chartAtend.draw(dataChartAtend, optionsAtend);
            
            //************************************************************************************//
            
            //*****************************   INICIA EL CHART LECT 1   *****************************//
            /*
            var jsonObj3 = response.infoLecturasTomadas;
            porcentajeTimbrado = response.infoLecturasTomadasPorcentaje;
            
            
            var numLects = response.infoLecturasTomadas;
            
            var numberFormat = new Intl.NumberFormat('es-MX');
            var numLectsFormatted = numberFormat.format(numLects);
            //console.log(formatted);
            
            document.getElementById('lectNums').innerHTML = numLectsFormatted;
            document.getElementById('lectLabel').innerHTML = "LECTURAS INTEGRADAS";
            
            var color = '#65a0f2'; //Azul
            if(porcentajeTimbrado > '98')
                color = '#06aa35' //Verde
            
            if( porcentajeTimbrado != $('.demo-1').attr( 'data-percent') ){
            
                // No cambiar el title de la pagina
                $(document).ready(function() {
                    document.title = porcentajeTimbrado + '% Cierre de Estados';
                });
                
                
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
            }*/
            //console.log(porcentajeTimbrado);
            //************************************************************************************//
 			//*****************************   INICIA EL CHART LECT 1 demo   *****************************//
            
            var dataDonut = [];
            porcentajeTimbrado = response.infoLecturasTomadasPorcentaje;
			//porcentajeTimbrado = 8;
            var numLects = response.infoLecturasTomadas;
            var numberFormat = new Intl.NumberFormat('es-MX');
            var numLectsFormatted = numberFormat.format(numLects);

            /*for(i = 0 ; i < jsonRes.length; i++){
                dataDonut.push( [jsonRes[i].tipo, jsonRes[i].lecturas]);
            }*/

           	dataDonut.push( [numLectsFormatted+' Lecturas Capturadas', porcentajeTimbrado-0] );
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
			let pt = porcentajeTimbrado;
			if(pt > 10 && pt < 18)
				sfs = pt + 5;
			else if(pt == 18)
				sfsf = 22
			else if(pt == 19 || pt == 20)
				sfsf = 23
			else if(pt > 20 && pt < 24)
				sfsf = 24
			else if(pt > 23 && pt < 27)
				sfsf = 25
			else if(pt > 26 && pt < 32)
				sfs = 26 
			else if(pt > 31 && pt < 46)
				sfs = 27
			else if(pt > 45)
				sfs = 28
            // Set chart options
            var donutOptions = {
                'title':'Lecturas Integradas',
                pieHole: 0.9,
				legend: {position: 'right', alignment: 'start', maxLines:1, textStyle: {color: 'black', fontSize: 12}},
				
          		//tooltip: { text: 'both', showColorCode: true, trigger: 'none' },
                //pieSliceTextStyle: { color: 'black'},
          		pieStartAngle: 180,
				slices: {
		            0: { color: color, textStyle: { color: 'transparent', fontSize: sfs, bold: true} },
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

			jQuery('#cnt').text(porcentajeTimbrado+'%');
       		$('#cnt').css('color', color);
			//JQuery('#cnt').css({ 'color': color});
			// After chart is drawn, add chart title
		    /*const node = document.createElement('div');
		    node.className = 'googleChartTitle';
		    node.innerHTML = porcentajeTimbrado+'%';
		
		    // Insert the node inside the chart divs
		    dataDivElement.childNodes[0].childNodes[0].append(node);*/
            
            //************************************************************************************//            

            //*****************************   INICIA EL CHART LECT 2   *****************************//
            
            var dataTmp3 = [];
            var jsonObj3 = response.infoLecturasTomadas2;
            for(i = 0 ; i < jsonObj3.length; i++){
                dataTmp3.push( [jsonObj3[i].tipo, jsonObj3[i].lecturas]);
            }
            
            var dataChart3 = new google.visualization.DataTable();
            dataChart3.addColumn('string', 'Tipo');
            dataChart3.addColumn('number', 'Lecturas');
            dataChart3.addRows(dataTmp3, {'className': 'large-font'});
            
            // Set chart options
            var options3 = {
                'title':'Tipo de Captura',
                'width':400,
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'}
            };
            
            // Instantiate and draw our chart, passing in some options.
            var chart3 = new google.visualization.PieChart(document.getElementsByName('chartLect2')[0]);
            chart3.draw(dataChart3, options3);
            //************************************************************************************//
            
            //*****************************   INICIA EL CHART LECT 3   *****************************//
            
            var dataTmpAnm = [];
            var jsonObjAnm = response.infoLecturasTomadasAnm;
        
            for(i = 0 ; i < jsonObjAnm.length; i++){
                dataTmpAnm.push( [jsonObjAnm[i].anomalia, jsonObjAnm[i].lecturas]);
            }
            
            var dataChartAnm = new google.visualization.DataTable();
            dataChartAnm.addColumn('string', 'Anomalia');
            dataChartAnm.addColumn('number', 'Lecturas');
            dataChartAnm.addRows(dataTmpAnm, {'className': 'large-font'});
            
            // Set chart options
            var optionsAnm = {
                'title':'Anomalías en Captura',
                'width':400,
                'height':300,
                //'legend': { position: 'top', maxLines: 8 },
                'legend': { width:"100%" },
                'chartArea':{width:"100%", heigt:'100%'}
            };
            
            // Instantiate and draw our chart, passing in some options.
            var chartAnm = new google.visualization.PieChart(document.getElementsByName('chartLect3')[0]);
            chartAnm.draw(dataChartAnm, optionsAnm);
            
            //************************************************************************************//
            
            infoPagos = response.infoPagoGeneral;
            
            //*****************************   INICIA EL CHART PAGOS  *****************************//
            drawTranPagoHora();
            drawTranPagoEstablecimiento();
            drawTranPagoFuente();
            
            drawTranPagoHoraMonto();
            drawTranPagoEstablecimientoMonto();
            drawTranPagoFuenteMonto();
            //************************************************************************************//
            
            setTimeout(function(){ drawOT1() }, iTime);
            
        }
    );
    

    
}

function drawTranPagoHora(){

    var dataTmp4 = [];
    var jsonObj4 = infoPagos;
    
    //Se identifican las distintas horas
    var horas = [  
                    ["01 HR",0],
                    ["02 HR",0],
                    ["03 HR",0],
                    ["04 HR",0],
                    ["05 HR",0],
                    ["06 HR",0],
                    ["07 HR",0],
                    ["08 HR",0],
                    ["09 HR",0],
                    ["10 HR",0],
                    ["11 HR",0],
                    ["12 HR",0],
                    ["13 HR",0],
                    ["14 HR",0],
                    ["15 HR",0],
                    ["16 HR",0],
                    ["17 HR",0],
                    ["18 HR",0],
                    ["19 HR",0],
                    ["20 HR",0],
                    ["21 HR",0],
                    ["22 HR",0],
                    ["23 HR",0],
                    ["24 HR",0]
                ];
    
    
    //Se realiza la sumatoria de PAGOS POR HORA
    for(i = 0 ; i < jsonObj4.length; i++){
    
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filFuente != null){
            if(jsonObj4[i].fuente != filFuente){
                continue;
            }
        }
        
        //Se omiten las fuentes que no coinciden con el filtro
        if(filEstablecimiento != null){
            if(jsonObj4[i].establecimiento != filEstablecimiento){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < horas.length; j++ ){
        
            if(  horas[j][0] == jsonObj4[i].hora + " HR" ){
                
                var pagosVal = 0;
                if(horas[j][1] != null)
                    pagosVal = parseInt( horas[j][1] )
                
                horas[j][1] = pagosVal + jsonObj4[i].pagos;
                found = true;
                break;
            }
        }
        if(!found){
            horas.push( [ jsonObj4[i].hora + " HR",  jsonObj4[i].pagos ] );
        }
        
    }
    /*
    for(i = 0 ; i < jsonObj4.length; i++){
        var pagos = 0;
        
        if(jsonObj4[i].pagos == null)
            pagos = null;
        else
            pagos = parseInt( jsonObj4[i].pagos );
            
        dataTmp4.push( [jsonObj4[i].hora + " hrs.", pagos ]);
    }
    */
    dataTmp4 = horas;
    dataTmp4.sort();
    
    var dataChart4 = new google.visualization.DataTable();
    dataChart4.addColumn('string', 'Horas');
    dataChart4.addColumn('number', 'Transacciones');
    dataChart4.addRows(dataTmp4, {'className': 'large-font'});
    
    
    var options4 = {
        title: 'Transacciones por Hora',
        hAxis: {title: 'HORA',  titleTextStyle: {color: '#333'}},
        vAxis: {minValue: 0},
        'width':400,
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'},
        animation: {
            duration: 1000,
            easing: 'out',
            startup: true
        }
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
    chartPagosHoraTran = new google.visualization.AreaChart(document.getElementsByName('chartPagosHora')[0]);
    
    //Disparador al dar Click
    function selectHandler() {
        //$("#titleTema").val("");
        
        
        filHora = null;
        filEstablecimiento = null;
        filFuente = null;
        
        var selectedItem = chartPagosHoraTran.getSelection()[0];
        if (selectedItem) {
            filHora = dataChart4.getValue(selectedItem.row, 0);
            filHoraRow = selectedItem.row;
            
            chartPagosHoraMonto.setSelection([{
                                                    row:selectedItem.row,
                                                    column:1
                                            }]);
            
            //$("#titleTema").val(tema);
            //Se quita el posfijo de HR
            filHora = filHora.replace(" HR", "");
        }
        drawFilters();
        drawTranPagoEstablecimiento();
        drawTranPagoEstablecimientoMonto();
        drawTranPagoFuente();
        drawTranPagoFuenteMonto();
    }
    
    google.visualization.events.addListener(chartPagosHoraTran, 'select', selectHandler);    
    chartPagosHoraTran.draw(dataChart4, options4);

    //En caso de que haya un filtro seleccionado, lo selecciona despu�s de haber pintado el gr�fico
    if(filHora != null){
        chartPagosHoraTran.setSelection([{
                                            row:filHoraRow,
                                            column:1
                                        }]);
    }
}

function drawTranPagoEstablecimiento(){

    var dataTmp5 = [];
    var jsonObj5 = infoPagos;
    //var establecimiento = [];

    //Se realiza la sumatoria de PAGOS POR ESTABLECIMIENTO
    for(i = 0 ; i < jsonObj5.length; i++){
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filFuente != null){
            if(jsonObj5[i].fuente != filFuente){
                continue;
            }
        }
    
        //Se omiten las horas que no coinciden con el filtro
        if(filHora != null){
            if(jsonObj5[i].hora != filHora){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < dataTmp5.length; j++ ){
        
            if(  dataTmp5[j][0] == jsonObj5[i].establecimiento ){
                
                
                dataTmp5[j][1] = dataTmp5[j][1] + jsonObj5[i].pagos;
                found = true;
                break;
            }
        }
        if(!found){
            dataTmp5.push( [ jsonObj5[i].establecimiento,  jsonObj5[i].pagos ] );
        }
        
    }

    /*
    for(i = 0 ; i < jsonObj5.length; i++){
        dataTmp5.push( [jsonObj5[i].establecimiento, jsonObj5[i].pagos]);
    } */
    
    var dataChart5 = new google.visualization.DataTable();
    dataChart5.addColumn('string', 'Establecimiento');
    dataChart5.addColumn('number', 'Transacciones');
    dataChart5.addRows(dataTmp5, {'className': 'large-font'});
    
    // Set chart options
    var options5 = {
        'title':'Transacciones por Establecimiento',
        'width':400,
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'},
        animation: {
            duration: 1000,
            easing: 'out',
            startup: true
        }
    };
    
    // Instantiate and draw our chart, passing in some options.
    chartPagosEstablecimientoTran = new google.visualization.PieChart(document.getElementsByName('chartPagosEstablecimiento')[0]);
    
    
    //Disparador al dar Click
    function selectHandler() {
        //$("#titleTema").val("");
        
        filHora = null;
        filEstablecimiento = null;
        filFuente = null;
        
        var selectedItem = chartPagosEstablecimientoTran.getSelection()[0];
        if (selectedItem) {
            filEstablecimiento = dataChart5.getValue(selectedItem.row, 0);
            filEstablecimientoRow = selectedItem.row;
            chartPagosEstablecimientoMonto.setSelection([{
                                                    row:selectedItem.row,
                                                    column:null
                                            }]);
        }
        drawFilters();
        drawTranPagoHora();
        drawTranPagoHoraMonto();
        drawTranPagoFuente();
        drawTranPagoFuenteMonto();
    }
    
    google.visualization.events.addListener(chartPagosEstablecimientoTran, 'select', selectHandler);  
    chartPagosEstablecimientoTran.draw(dataChart5, options5);

    //En caso de que haya un filtro seleccionado, lo selecciona despu�s de haber pintado el gr�fico
    if(filEstablecimiento != null){
        chartPagosEstablecimientoTran.setSelection([{
                                            row:filEstablecimientoRow,
                                            column:null
                                        }]);
    }
}

function drawTranPagoFuente(){
    var dataTmpLectTipo = [];
    var jsonObjLectTipo = infoPagos;

    //Se realiza la sumatoria de PAGOS POR FUENTE
    for(i = 0 ; i < jsonObjLectTipo.length; i++){
    
    
        //Se omiten las horas que no coinciden con el filtro
        if(filHora != null){
            if(jsonObjLectTipo[i].hora != filHora){
                continue;
            }
        }
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filEstablecimiento != null){
            if(jsonObjLectTipo[i].establecimiento != filEstablecimiento){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < dataTmpLectTipo.length; j++ ){
        
            if(  dataTmpLectTipo[j][0] == jsonObjLectTipo[i].fuente ){
                
                
                dataTmpLectTipo[j][1] = dataTmpLectTipo[j][1] + jsonObjLectTipo[i].pagos;
                found = true;
                break;
            }
        }
        if(!found){
            dataTmpLectTipo.push( [ jsonObjLectTipo[i].fuente,  jsonObjLectTipo[i].pagos ] );
        }
        
    }

    /*
    for(i = 0 ; i < jsonObjLectTipo.length; i++){
        dataTmpLectTipo.push( [jsonObjLectTipo[i].fuente, jsonObjLectTipo[i].pagos]);
    }
    */
    
    var dataChartLectTipo = new google.visualization.DataTable();
    dataChartLectTipo.addColumn('string', 'Fuente');
    dataChartLectTipo.addColumn('number', 'Transacciones');
    dataChartLectTipo.addRows(dataTmpLectTipo, {'className': 'large-font'});
    
    // Set chart options
    var optionsLectTipo = {
        animation: {
            duration: 1000,
            easing: 'out',
            startup: true
        },
        'title':'Transacciones por Fuente de Pagos',
        'width':400,
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'}
    };
    
    // Instantiate and draw our chart, passing in some options.
    chartPagosFuenteTran = new google.visualization.ColumnChart(document.getElementsByName('chartPagosTipo')[0]);
    
    //Disparador al dar Click
    function selectHandler() {
        //$("#titleTema").val("");
        filHora = null;
        filEstablecimiento = null;
        filFuente = null;
        
        var selectedItem = chartPagosFuenteTran.getSelection()[0];
        if (selectedItem) {
            filFuente = dataChartLectTipo.getValue(selectedItem.row, 0);
            filFuenteRow = selectedItem.row;
            chartPagosFuenteMonto.setSelection([{
                                                    row:selectedItem.row,
                                                    column:1
                                            }]);
        }
        drawFilters();
        drawTranPagoHora();
        drawTranPagoHoraMonto();
        drawTranPagoEstablecimiento();
        drawTranPagoEstablecimientoMonto();
    }
    
    google.visualization.events.addListener(chartPagosFuenteTran, 'select', selectHandler);  
    chartPagosFuenteTran.draw(dataChartLectTipo, optionsLectTipo);
    
    //En caso de que haya un filtro seleccionado, lo selecciona despu�s de haber pintado el gr�fico
    if(filFuente != null){
        chartPagosFuenteTran.setSelection([{
                                            row:filFuenteRow,
                                            column:1
                                        }]);
    }
}

function reloadFilters(filters){
    
    filHora = null;
    filEstablecimiento = null;
    filFuente = null;
    
    for(i = 0; i<filters.length; i++){
        //alert(filters[i].__tagifyTagData.value);
        
        if(filters[i].__tagifyTagData.value.startsWith("HORA")){
            filHora = filters[i].__tagifyTagData.value;
        }
        
        if(filters[i].__tagifyTagData.value.startsWith("ESTABLECIMIENTO")){
            filEstablecimiento = filters[i].__tagifyTagData.value;
        }
        
        if(filters[i].__tagifyTagData.value.startsWith("FUENTE")){
            filFuente = filters[i].__tagifyTagData.value;
        }
    }
    
    
    drawTranPagoHora();
    drawTranPagoEstablecimiento();
    drawTranPagoFuente();
    drawTranPagoHoraMonto();
    drawTranPagoEstablecimientoMonto();
    drawTranPagoFuenteMonto();
}

function drawFilters(){
    tagify.removeAllTags();
    
    if(filHora != null)
        tagify.addTags(["HORA: " + filHora]);
    if(filEstablecimiento != null)
        tagify.addTags(["ESTABLECIMIENTO: " + filEstablecimiento]);
    if(filFuente != null)
        tagify.addTags(["FUENTE: " + filFuente]);
}

///**************************************************************************************************///

function drawTranPagoHoraMonto(){

    var dataTmp4 = [];
    var jsonObj4 = infoPagos;
    
    //Se identifican las distintas horas
    var horas = [  
                    ["01 HR",0],
                    ["02 HR",0],
                    ["03 HR",0],
                    ["04 HR",0],
                    ["05 HR",0],
                    ["06 HR",0],
                    ["07 HR",0],
                    ["08 HR",0],
                    ["09 HR",0],
                    ["10 HR",0],
                    ["11 HR",0],
                    ["12 HR",0],
                    ["13 HR",0],
                    ["14 HR",0],
                    ["15 HR",0],
                    ["16 HR",0],
                    ["17 HR",0],
                    ["18 HR",0],
                    ["19 HR",0],
                    ["20 HR",0],
                    ["21 HR",0],
                    ["22 HR",0],
                    ["23 HR",0],
                    ["24 HR",0]
                ];
    
    
    //Se realiza la sumatoria de PAGOS POR HORA
    for(i = 0 ; i < jsonObj4.length; i++){
    
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filFuente != null){
            if(jsonObj4[i].fuente != filFuente){
                continue;
            }
        }
        
        //Se omiten las fuentes que no coinciden con el filtro
        if(filEstablecimiento != null){
            if(jsonObj4[i].establecimiento != filEstablecimiento){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < horas.length; j++ ){
        
            if(  horas[j][0] == jsonObj4[i].hora + " HR" ){
                
                var pagosVal = 0;
                if(horas[j][1] != null)
                    pagosVal = parseInt( horas[j][1] )
                
                horas[j][1] = pagosVal + jsonObj4[i].monto;
                found = true;
                break;
            }
        }
        if(!found){
            horas.push( [ jsonObj4[i].hora + " HR",  jsonObj4[i].monto ] );
        }
        
    }
    /*
    for(i = 0 ; i < jsonObj4.length; i++){
        var pagos = 0;
        
        if(jsonObj4[i].pagos == null)
            pagos = null;
        else
            pagos = parseInt( jsonObj4[i].pagos );
            
        dataTmp4.push( [jsonObj4[i].hora + " hrs.", pagos ]);
    }
    */
    dataTmp4 = horas;
    dataTmp4.sort();
    
    var dataChart4 = new google.visualization.DataTable();
    dataChart4.addColumn('string', 'Horas');
    dataChart4.addColumn('number', 'Monto');
    dataChart4.addRows(dataTmp4, {'className': 'large-font'});
    
    
    var options4 = {
        title: 'Monto por Hora',
        hAxis: {title: 'HORA',  titleTextStyle: {color: '#333'}},
        vAxis: {minValue: 0},
        'width':400,
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'},
        animation: {
            duration: 1000,
            easing: 'out',
            startup: true
        }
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
    chartPagosHoraMonto = new google.visualization.AreaChart(document.getElementsByName('chartPagosHoraMonto')[0]);
    
    //Disparador al dar Click
    function selectHandler() {
        //$("#titleTema").val("");
        
        
        filHora = null;
        filEstablecimiento = null;
        filFuente = null;
        
        var selectedItem = chartPagosHoraMonto.getSelection()[0];
        if (selectedItem) {
            filHora = dataChart4.getValue(selectedItem.row, 0);
            filHoraRow = selectedItem.row;
            chartPagosHoraTran.setSelection([{
                                                    row:selectedItem.row,
                                                    column:1
                                            }]);
            
            //$("#titleTema").val(tema);
            //Se quita el posfijo de HR
            filHora = filHora.replace(" HR", "");
        }
        drawFilters();
        drawTranPagoEstablecimiento();
        drawTranPagoFuente();
        drawTranPagoEstablecimientoMonto();
        drawTranPagoFuenteMonto();
    }
    
    google.visualization.events.addListener(chartPagosHoraMonto, 'select', selectHandler);    
    chartPagosHoraMonto.draw(dataChart4, options4);

    //En caso de que haya un filtro seleccionado, lo selecciona despu�s de haber pintado el gr�fico
    if(filHora != null){
        chartPagosHoraMonto.setSelection([{
                                            row:filHoraRow,
                                            column:1
                                        }]);
    }
}

function drawTranPagoEstablecimientoMonto(){

    var dataTmp5 = [];
    var jsonObj5 = infoPagos;
    //var establecimiento = [];

    //Se realiza la sumatoria de PAGOS POR ESTABLECIMIENTO
    for(i = 0 ; i < jsonObj5.length; i++){
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filFuente != null){
            if(jsonObj5[i].fuente != filFuente){
                continue;
            }
        }
    
        //Se omiten las horas que no coinciden con el filtro
        if(filHora != null){
            if(jsonObj5[i].hora != filHora){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < dataTmp5.length; j++ ){
        
            if(  dataTmp5[j][0] == jsonObj5[i].establecimiento ){
                dataTmp5[j][1] = dataTmp5[j][1] + jsonObj5[i].monto;
                found = true;
                break;
            }
        }
        if(!found){
            dataTmp5.push( [ jsonObj5[i].establecimiento,  jsonObj5[i].monto ] );
        }
        
    }

    /*
    for(i = 0 ; i < jsonObj5.length; i++){
        dataTmp5.push( [jsonObj5[i].establecimiento, jsonObj5[i].pagos]);
    } */
    
    var dataChart5 = new google.visualization.DataTable();
    dataChart5.addColumn('string', 'Establecimiento');
    dataChart5.addColumn('number', 'Monto');
    dataChart5.addRows(dataTmp5, {'className': 'large-font'});
    
    // Set chart options
    var options5 = {
        'title':'Monto por Establecimiento',
        'width':400,
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'},
        animation: {
            duration: 1000,
            easing: 'out',
            startup: true
        }
    };
    
    // Instantiate and draw our chart, passing in some options.
    chartPagosEstablecimientoMonto = new google.visualization.PieChart(document.getElementsByName('chartPagosEstablecimientoMonto')[0]);
    
    
    //Disparador al dar Click
    function selectHandler() {
        //$("#titleTema").val("");
        
        filHora = null;
        filEstablecimiento = null;
        filFuente = null;
        
        var selectedItem = chartPagosEstablecimientoMonto.getSelection()[0];
        if (selectedItem) {
            filEstablecimiento = dataChart5.getValue(selectedItem.row, 0); 
            filEstablecimientoRow = selectedItem.row;
            chartPagosEstablecimientoTran.setSelection([{
                                                    row:selectedItem.row,
                                                    column:null
                                            }]);
        }
        drawFilters();
        drawTranPagoHora();
        drawTranPagoFuente();
        drawTranPagoHoraMonto();
        drawTranPagoFuenteMonto();
    }
    
    google.visualization.events.addListener(chartPagosEstablecimientoMonto, 'select', selectHandler);  
    chartPagosEstablecimientoMonto.draw(dataChart5, options5);

    //En caso de que haya un filtro seleccionado, lo selecciona despu�s de haber pintado el gr�fico
    if(filEstablecimiento != null){
        chartPagosEstablecimientoMonto.setSelection([{
                                            row:filEstablecimientoRow,
                                            column:null
                                        }]);
    }
}

function drawTranPagoFuenteMonto(){
    var dataTmpLectTipo = [];
    var jsonObjLectTipo = infoPagos;

    //Se realiza la sumatoria de PAGOS POR FUENTE
    for(i = 0 ; i < jsonObjLectTipo.length; i++){
    
    
        //Se omiten las horas que no coinciden con el filtro
        if(filHora != null){
            if(jsonObjLectTipo[i].hora != filHora){
                continue;
            }
        }
    
        //Se omiten las fuentes que no coinciden con el filtro
        if(filEstablecimiento != null){
            if(jsonObjLectTipo[i].establecimiento != filEstablecimiento){
                continue;
            }
        }
        
        var found = false;
        for( j = 0; j < dataTmpLectTipo.length; j++ ){
        
            if(  dataTmpLectTipo[j][0] == jsonObjLectTipo[i].fuente ){
                dataTmpLectTipo[j][1] = dataTmpLectTipo[j][1] + jsonObjLectTipo[i].monto;
                found = true;
                break;
            }
        }
        if(!found){
            dataTmpLectTipo.push( [ jsonObjLectTipo[i].fuente,  jsonObjLectTipo[i].monto ] );
        }
        
    }

    /*
    for(i = 0 ; i < jsonObjLectTipo.length; i++){
        dataTmpLectTipo.push( [jsonObjLectTipo[i].fuente, jsonObjLectTipo[i].pagos]);
    }
    */
    
    var dataChartLectTipo = new google.visualization.DataTable();
    dataChartLectTipo.addColumn('string', 'Fuente');
    dataChartLectTipo.addColumn('number', 'Monto');
    dataChartLectTipo.addRows(dataTmpLectTipo, {'className': 'large-font'});
    
    // Set chart options
    var optionsLectTipo = {
        animation: {
            duration: 1000,
            easing: 'out',
            startup: true
        },
        'title':'Monto por Fuente de Pagos',
        'width':400,
        'height':300,
        //'legend': { position: 'top', maxLines: 8 },
        'legend': { width:"100%" },
        'chartArea':{width:"100%", heigt:'100%'}
    };
    
    // Instantiate and draw our chart, passing in some options.
    chartPagosFuenteMonto = new google.visualization.ColumnChart(document.getElementsByName('chartPagosTipoMonto')[0]);
    
    //Disparador al dar Click
    function selectHandler() {
        //$("#titleTema").val("");
        filHora = null;
        filEstablecimiento = null;
        filFuente = null;
        
        var selectedItem = chartPagosFuenteMonto.getSelection()[0];
        if (selectedItem) {
            filFuente = dataChartLectTipo.getValue(selectedItem.row, 0);
            filFuenteRow = selectedItem.row;
            chartPagosFuenteTran.setSelection([{
                                                    row:selectedItem.row,
                                                    column:1
                                            }]);
        }
        drawFilters();
        drawTranPagoHora();
        drawTranPagoEstablecimiento();
        drawTranPagoHoraMonto();
        drawTranPagoEstablecimientoMonto();
    }
    
    google.visualization.events.addListener(chartPagosFuenteMonto, 'select', selectHandler);  
    chartPagosFuenteMonto.draw(dataChartLectTipo, optionsLectTipo);
    
    //En caso de que haya un filtro seleccionado, lo selecciona despu�s de haber pintado el gr�fico
    if(filFuente != null){
        chartPagosFuenteMonto.setSelection([{
                                            row:filFuenteRow,
                                            column:1
                                        }]);
    }
}