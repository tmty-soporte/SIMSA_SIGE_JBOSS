function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fLimpiarFechaFinal(fechaFinal){
fechaFinal.value="";
}

function fReporteCajaExternaDet(forma){
if(forma.fechaInicio.value != "" && forma.fechaInicio.value!=null && forma.fechaFinal.value != "" && forma.fechaFinal.value!=null && forma.storeId.value!="" && forma.storeId.value!=null){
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