function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fLimpiarFechaFinal(forma){
forma.fechaCorte.value="";
}

function fReporteCajaExterna(forma){
if(forma.fechaCorte.value != "" && forma.fechaCorte.value!=null){
fOpenWindow();
forma.target = '_detail';
forma.axn.value = 'showreport';
forma.submit();
forma.target = '_self';
}
else
alert("Debes seleccionar una fecha de la cual requieres generar el reporte");
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=800,height=600');
	return vent;
}