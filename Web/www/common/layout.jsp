<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%@ page contentType="text/html;charset=UTF-8" errorPage="/error.jsp"%>
<%@ page pageEncoding="UTF-8"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://jakarta.apache.org/struts/tags-tiles" prefix="tiles"%>
<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
<!--aqui empieza el header de la pagina-->
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
	<meta http-equiv="X-UA-Compatible" content="IE=edge">
	<meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
        <!-- jQuery 2.2.3 -->
	<script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
	<script type="text/javascript" src="js/jquery.js"></script>

	<script type="text/javsacript" src="js/general.js"></script>
	<link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
	<link rel="icon" href="favicon.ico" type="image/x-icon"/>

	<!-- Bootstrap 3.3.6 -->
	<link rel="stylesheet"
	href="bootstrap/bootstrap/css/bootstrap.min.css">
	<!-- Font Awesome -->
	<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
	<!-- Ionicons -->
	<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/ionicons/2.0.1/css/ionicons.min.css">
	<!-- Theme style -->
	<link rel="stylesheet" href="bootstrap/dist/css/AdminLTE.min.css">
	<link rel="stylesheet" href="bootstrap/bootstrap/css/general2.css">
	<link rel="stylesheet" href="bootstrap/bootstrap/css/lightbox.css">
	<link rel="stylesheet" type="text/css" href="https://cdn.jsdelivr.net/npm/css-toggle-switch@latest/dist/toggle-switch.css" />
	<!-- <link rel="stylesheet" href="bootstrap/plugins/daterangepicker/daterangepicker.css"> -->
	<!-- Bootstrap Color Picker -->
	<link rel="stylesheet" href="bootstrap/plugins/colorpicker/bootstrap-colorpicker.min.css">
	<!--<link rel="stylesheet" href="bootstrap/plugins/timepicker/bootstrap-timepicker.min.css">-->
	<link rel="stylesheet" href="bootstrap/plugins/select2/select2.min.css">
	<link rel="stylesheet" href="bootstrap/dist/css/skins/_all-skins.min.css" >
	<link rel="stylesheet" href="bootstrap/plugins/iCheck/all.css">

	<!-- bootstrap datepicker -->
	<!--<link rel="stylesheet" 	href="bootstrap/plugins/datepicker/bootstrap-datepicker3.css">-->
	<!-- <link rel="stylesheet"	href="bootstrap/bootstrap/css/bootstrap-datetimepicker.min.css"> -->

	    <!--link rel="stylesheet" href="css/bootstrap.min.css">
	    	<link rel="stylesheet" href="css/dataTables.bootstrap.min.css"-->   
	    	<!-- <link href="https://fonts.googleapis.com/css?family=Roboto:100,100i,300,300i,400,400i,500,500i,700,700i,900,900i" rel="stylesheet"> -->
	<link href="bootstrap/plugins/GRID/CSS/familyRoboto.min.css" rel="stylesheet">
	    	<!-- Website Font style -->

	    	<!-- Website Font style -->
	<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/font-awesome.min.css">
	<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/dataTables.bootstrap.min.css">
	<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/responsive.bootstrap.min.css">

	<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-toggle.min.css">
	<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-switch.min.css">


	    <!-- <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.6.1/css/font-awesome.min.css">
		<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
		<link rel="stylesheet" href="https://cdn.datatables.net/1.10.13/css/dataTables.bootstrap.min.css">
		<link rel="stylesheet" href="https://cdn.datatables.net/responsive/2.1.1/css/responsive.bootstrap.min.css"> -->
		<!-- Google Fonts -->
		<!-- <link href="https://fonts.googleapis.com/css?family=Raleway:100,100i,200,200i,300,300i,400,400i,500,500i,600,600i,700,700i,800,800i,900,900i&subset=latin-ext" rel="stylesheet"> -->
	<link href="bootstrap/plugins/GRID/CSS/familyRaleway.min.css" rel="stylesheet">

	<title><tiles:getAsString name="title"/></title>
	<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/buttons.dataTables.min.css">
		<!-- <link rel="stylesheet" href="https://cdn.datatables.net/buttons/1.3.1/css/buttons.dataTables.min.css"> -->     

		<!-- LIBRERIAS JS -->

		
		<!-- Bootstrap 3.3.6 -->
	<script src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
		<!-- bootstrap datepicker -->
	
	<script src="bootstrap/plugins/slimScroll/jquery.slimscroll.min.js"></script>
		<!-- iCheck 1.0.1 -->
	<script src="bootstrap/plugins/iCheck/icheck.min.js"></script>
		<!-- FastClick -->
	<script src="bootstrap/plugins/fastclick/fastclick.js"></script>
		<!-- AdminLTE App -->
	<script src="bootstrap/dist/js/app.min.js"></script>
		<!-- AdminLTE for demo purposes -->
	<script src="bootstrap/dist/js/demo.js"></script>
		<!-- InputMask -->
	<script src="bootstrap/plugins/input-mask/jquery.inputmask.js"></script>
	<script src="bootstrap/plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
	<script src="bootstrap/plugins/input-mask/jquery.inputmask.extensions.js"></script>
		<!-- date-range-picker -->
<!-- <script src="https://cdnjs.cloudflare.com/ajax/libs/moment.js/2.11.2/moment.min.js"></script>
	<script src="bootstrap/plugins/daterangepicker/daterangepicker.js"></script> -->

	<!-- datetimepicker -->
            <script src="js/moment.js"></script>
            <script type="text/javascript" src="js/es.js"></script>
	<script src="js/transition.js"></script>
        <script src="js/collapse.js"></script>
       
	<script src="js/bootstrap-datetimepicker.min.js"></script>
	<link rel="stylesheet" type="text/css" href="js/bootstrap/bootstrap-datetimepicker.min.css">
	
	<!-- bootbox -->
	<script src="bootbox/bootbox.min.js"></script>
	<!-- bootstrap color picker -->
	<script
	src="bootstrap/plugins/colorpicker/bootstrap-colorpicker.min.js"></script>
	<script type="text/javascript" src="js/general.js"></script>
	<script type="text/javascript" src="js/reloj.js"></script>
	<script src="bootstrap/bootstrap/js/lightbox.js"></script>
	<!-- 			librerias GRID    JS    -->
	<script src="bootstrap/plugins/GRID/JS/jquery.dataTables.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/dataTables.bootstrap.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/dataTables.responsive.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/responsive.bootstrap.min.js"></script>

	<script src="bootstrap/plugins/GRID/JS/dataTables.buttons.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/buttons.flash.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/jszip.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/pdfmake.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/vfs_fonts.js"></script>
	<script src="bootstrap/plugins/GRID/JS/buttons.html5.min.js"></script>
	<script src="bootstrap/plugins/GRID/JS/buttons.print.min.js"></script>
	<!-- bootstrap datepicker -->
	<!--<script src="bootstrap/plugins/datepicker/bootstrap-datepicker.js"></script>
	<script src="bootstrap/plugins/datepicker/bootstrap-datepicker.es.min.js"></script>-->

	<script src="bootstrap/plugins/switch/JS/bootstrap-switch.min.js"></script>
	<script src="bootstrap/plugins/switch/JS/bootstrap-toggle.min.js"></script>
	<script src="bootstrap/scripts/jquery.limit.js"></script>
        <script src="js/table2excel.js"></script>
	<style type="text/css">
		.bootstrap-datetimepicker-widget table
                    {
                        width: auto;
                      font-size: 13px;
                      color: black;
               
                        }
                        .bootstrap-datetimepicker-widget.dropdown-menu
                    {
                        width: auto;
                   
                        }
	</style>
	<script> 
		$(window).load(function(){
			ESPERE_SOBREMODAL(0);
		});
	</script>
</head>
<!--aqui termina el header de la pagina-->
<!--aqui empieza el cuerpo de la pagina-->
<!-- <%=session.getAttribute("ACTIVE_SKIN")%> skin-TecnoMTY-light -->
<body class="<%=session.getAttribute("ACTIVE_SKIN")%> sidebar-mini sidebar-collapse" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0); fOnLoad(event);" >
<!-- <script>$("#modalLoader").click(function(){
        $("p").fadeIn();
    });</script> -->


    <!--aqui empieza el encabezado-->
    <tiles:insert attribute="header"/>
    <!--aqui termina el encabezado-->
    <!--aqui empieza el menu-->
    <tiles:insert attribute="menu"/>
    <!--aqui termina el menu-->
    <tiles:insert attribute="inc"/>
    <!--aqui empieza el contenido de la pagina-->

    <tiles:insert attribute="contenido"/>
    <!--aqui termina el contenido de la pagina-->
    <!--aqui empieza el pie de pagina-->
    <tiles:insert attribute="footer"/>
    <!--aqui termina el pie de pagina-->	 
    <!--aqui empieza la funcion que bloquea las teclas f5,f11 y bckspace-->

    <!--<script src="bootstrap/plugins/datepicker/bootstrap-datepicker.js"></script>
    <script src="bootstrap/plugins/datepicker/bootstrap-datepicker.es.min.js"></script>-->
    <img src="img/cargando.png" id="loading-indicator" style="display:none" />




</body>

<script >
/* $(document).ajaxSend(function(event, request, settings) {
	  $('#loading-indicator').show();
	});

	$(document).ajaxComplete(function(event, request, settings) {
	  $('#loading-indicator').hide();
	}); */
	/* grid.store.fetch({onComplete : function (items) { // Do something
		  ALERTAGENERAL("ALERTA");
		   }});
		   */
		   function myFunctionCarga() {
		   	ALERTAGENERAL("ALERTA");
		   }
		   $(document).ready(function() {
		   	if ( $( "#gridTable" ).length ) {

		   		var table = $('#gridTable').DataTable({
		   			"order": [[ 1, "desc" ]]
		   		}).columns.adjust();
		var buttons = new $.fn.dataTable.Buttons(table, { // Invoca los botones de
            // copiar a
            // portapapeles, 
            // exportar a excel y
            // exportar a pdf

            buttons : [ {
            	extend : 'copyHtml5',
            	text : '<i class="fa fa-files-o"></i>',
            	titleAttr : 'Copiar a portapapeles'
            }, {
            	extend : 'excelHtml5',
            	title:  '<tiles:getAsString name="title"/>',
            	text : '<i class="fa fa-file-excel-o"></i>',
            	titleAttr : 'Exportar a Excel'

            }, {
            	extend : 'pdfHtml5',
            	orientation : 'landscape',
            	text : '<i class="fa fa-file-pdf-o"></i>',
            	pageSize : 'LEGAL',
            	title : '<tiles:getAsString name="title"/>',
            	titleAttr : 'Exportar a Pdf'
            } ]
        }).container().appendTo($('.buttonsAtr'));
	/*  var table = $('#gridTable').DataTable({}).columns.adjust();
	var buttons = new $.fn.dataTable.Buttons(table, { // Invoca los botones de
	             // copiar a
	             // portapapeles, 
	             // exportar a excel y
	             // exportar a pdf
	 
	 buttons : [ {
	  extend : 'copyHtml5',
	  text : '<i class="fa fa-files-o"></i>',
	  titleAttr : 'Copiar a portapapeles'
	 }, {
	  extend : 'excelHtml5',
	  title:  '<tiles:getAsString name="title"/>',
	  text : '<i class="fa fa-file-excel-o"></i>',
	  titleAttr : 'Exportar a Excel'
	
	 }, {
	  extend : 'pdfHtml5',
	  orientation : 'landscape',
	  text : '<i class="fa fa-file-pdf-o"></i>',
	  pageSize : 'LEGAL',
	  title : '<tiles:getAsString name="title"/>',
	  titleAttr : 'Exportar a Pdf'
	 } ]
	}).container().appendTo($('.buttonsAtr')); // los botones de copiar, excel y */
	          // pdf los muestra en el contenedor
	          // buttons.
	// table.fnDraw();// ajusta el ancho de las columnas después de realizar
	// acciones en la tabla.
}
if ( $( "#gridTable1" ).length ) {
	var table = $('#gridTable1').DataTable({
		"paging": false,
		"searching": false
	}).columns.adjust();
}
if ( $( "#gridTable2" ).length ) {
	var table = $('#gridTable2').DataTable({
		"paging": false,
		"searching": false
	}).columns.adjust();
}
if ( $( "#gridTable3" ).length ) {
	var table = $('#gridTable3').DataTable({
		"paging": false,
		"searching": false
	}).columns.adjust();
}
if ( $( "#gridTable4" ).length ) {
	var table = $('#gridTable4').DataTable({
		"paging": false,
		"searching": false
	}).columns.adjust();
}
	/* $(document).on( 'preInit.dt', function (e, settings) {
    	ALERTAGENERAL("inicias");
    } ); */
    if ( $( "#gridTable5" ).length ) {
    	var table = $('#gridTable5').DataTable({

    	}).columns.adjust();


    }

    if ( $( "#gridTable6" ).length ) {
    	/* var table = $('#gridTable').DataTable({}).columns.adjust(); */
    	var table = $('#gridTable6').DataTable({
    		"scrollY":        "200px",
    		"scrollCollapse": true,
    		"paging":         false
    	}).columns.adjust();

    }
    if ( $( "#gridTable7" ).length ) {
    	var table = $('#gridTable7').DataTable({
    		paging: false,
    		searching: false,
    		ordering:  false
    	}).columns.adjust();

    }
    $("select[name=gridTable5_length]").select(function(){

    	var table = $('#gridTable5').DataTable({}).columns.adjust();
    });
});

           $(function () {
		        $('.datetimepicker1').datetimepicker({
		            format:'DD/MM/YYYY', 
		            ignoreReadonly:true
		        });
		        $('.datetimepicker2').datetimepicker({
		            useCurrent: false, //Important! See issue #1075
		           format:'DD/MM/YYYY',
		           ignoreReadonly:true
		        });
		        $(".datetimepicker1").on("dp.change", function (e) {
		            $('.datetimepicker2').data("DateTimePicker").minDate(e.date);
		        });
		        $(".datetimepicker2").on("dp.change", function (e) {
		            $('.datetimepicker1').data("DateTimePicker").maxDate(e.date);
		        });
		         $('.datetimepicker3').datetimepicker({
		            format:'DD/MM/YYYY', 
		            ignoreReadonly:true
		        });
		        $('.datetimepicker4').datetimepicker({
		            useCurrent: false, //Important! See issue #1075
		           format:'DD/MM/YYYY',
		           ignoreReadonly:true
		        });
		        $(".datetimepicker3").on("dp.change", function (e) {
		            $('.datetimepicker4').data("DateTimePicker").minDate(e.date);
		        });
		        $(".datetimepicker4").on("dp.change", function (e) {
		            $('.datetimepicker3').data("DateTimePicker").maxDate(e.date);
		        });
		        $('.datetimepicker5').datetimepicker({
		            format:'DD/MM/YYYY', 
		            ignoreReadonly:true
		        });
		        $('.datetimepicker6').datetimepicker({
		            useCurrent: false, //Important! See issue #1075
		           format:'DD/MM/YYYY',
		           ignoreReadonly:true
		        });
		        $(".datetimepicker5").on("dp.change", function (e) {
		            $('.datetimepicker6').data("DateTimePicker").minDate(e.date);
		        });
		        $(".datetimepicker6").on("dp.change", function (e) {
		            $('.datetimepicker5').data("DateTimePicker").maxDate(e.date);
		        });
		        $('.datetimepicker').datetimepicker({
		            format:'DD/MM/YYYY', 
		            ignoreReadonly:true
				
		        });
         });      
         
			
                
		   /*$("#datepicker0").datepicker({
		   	format: 'dd/mm/yyyy',
		   	language: 'es',
		   	todayHighlight: true,
		   	daysOfWeekHighlighted: "0,6"
		   });
		   $(".datepicker").datepicker({
		   	format: 'dd/mm/yyyy',
		   	language: 'es',
		   	todayHighlight: true,
		   	daysOfWeekHighlighted: "0,6"
		   });

		   $("#datepicker4").datepicker({
		   	format: 'dd/mm/yyyy',
		   	language: 'es',
		   	todayHighlight: true,
		   	daysOfWeekHighlighted: "0,6"
		   });
		   $("#datepicker5").datepicker({
		   	format: 'dd/mm/yyyy',
		   	language: 'es',
		   	todayHighlight: true,
		   	daysOfWeekHighlighted: "0,6"
		   });


		   
		   $("#datepicker2").datepicker({
		   	format: 'dd/mm/yyyy',
		   	language: 'es',
		   	todayHighlight: true,
		   	daysOfWeekHighlighted: "0,6"
		   });
		   $("#datepicker3").datepicker({
		   	format: 'dd/mm/yyyy',
		   	language: 'es',
		   	todayHighlight: true,
		   	daysOfWeekHighlighted: "0,6"
		   });*/

//begin desabilitar teclas 
if(isIE){
	document.onkeydown = function(){
		if (window.event && (window.event.keyCode == 116)){ 
			window.event.keyCode = 505;  
		} 

		if (window.event.keyCode == 505){  
			return false;  
		}  

		if (window.event && (window.event.keyCode == 8)) 
		{
			valor = document.activeElement.value; 
            if (valor==undefined) { return false; } //Evita Back en página. 
            else 
            { 
            	if (document.activeElement.getAttribute('type')=='select-one') 
                   { return false; } //Evita Back en select. 
               if (document.activeElement.getAttribute('type')=='button') 
                    { return false; } //Evita Back en button. 
                if (document.activeElement.getAttribute('type')=='radio') 
                    { return false; } //Evita Back en radio. 
                if (document.activeElement.getAttribute('type')=='checkbox') 
                    { return false; } //Evita Back en checkbox. 
                if (document.activeElement.getAttribute('type')=='file') 
                    { return false; } //Evita Back en file. 
                if (document.activeElement.getAttribute('type')=='reset') 
                    { return false; } //Evita Back en reset. 
                if (document.activeElement.getAttribute('type')=='submit') 
                    { return false; } //Evita Back en submit. 
                if (document.activeElement.getAttribute('type')=='text') 
                    { if(document.activeElement.readOnly)return false; } //Evita Back en text de solo lectura. 
                else //Text, textarea o password 
                { 
                	if (document.activeElement.value.length==0) 
                        { return false; } //No realiza el backspace(largo igual a 0). 
                    else 
                        { document.activeElement.value.keyCode = 8; } //Realiza el backspace. 
                } 
            } 
        }
    }
}
else{
	document.onkeydown = function(event){
    //116->f5 
    //122->f11 
    if (event.keyCode == 116 || event.which == 116){ 

    	event.keyCode = 0;
    	event.which = 0;
    	event.returnValue = false;
    	return false;
    }
    
    if (event && (obtenTecla(event) == 8)) 
    { 
    	valor = document.activeElement.value; 
    if (valor==undefined) { return false; } //Evita Back en página. 
    else 
    { 
    	if (document.activeElement.getAttribute('type')=='select-one') 
       { return false; } //Evita Back en select. 
   if (document.activeElement.getAttribute('type')=='button') 
        { return false; } //Evita Back en button. 
    if (document.activeElement.getAttribute('type')=='radio') 
        { return false; } //Evita Back en radio. 
    if (document.activeElement.getAttribute('type')=='checkbox') 
        { return false; } //Evita Back en checkbox. 
    if (document.activeElement.getAttribute('type')=='file') 
        { return false; } //Evita Back en file. 
    if (document.activeElement.getAttribute('type')=='reset') 
        { return false; } //Evita Back en reset. 
    if (document.activeElement.getAttribute('type')=='submit') 
        { return false; } //Evita Back en submit. 
    if (document.activeElement.getAttribute('type')=='text') 
        { if(document.activeElement.readOnly)return false; } //Evita Back en text de solo lectura. 
    else //Text, textarea o password 
    { 
    	if (document.activeElement.value.length==0) 
            { return false; } //No realiza el backspace(largo igual a 0). 
        else 
            { document.activeElement.value.keyCode = 8; } //Realiza el backspace. 
    } 
} 
} 
} 
}
    //end desabilitar teclas 
    
   /*  $( "#modalLoader2" ).fadeOut( "slow", function() {
    // Animation complete.
  });
    $( "#modalLoader" ).fadeOut( "slow", function() {
        // Animation complete.
    }); */
    $( "#modalLoader2" ).fadeOut( "slow", function() {
  	    // Animation complete.
  	});
  </script>     
  <!--aqui termina la funcion que bloquea las teclas f5,f11 y bckspace-->

  </html>  


