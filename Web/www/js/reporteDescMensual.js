function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fLimpiarFechaInicial(forma){
forma.fechaInicial.value="";
}

function fLimpiarFechaFinal(forma){
forma.fechaFinal.value="";
}

function fReporteDescMensual(forma){
    if(forma.fechaInicial.value != "" && forma.fechaInicial.value!=null &&
    forma.fechaFinal.value != "" && forma.fechaFinal.value != null){
    fOpenWindow();
    forma.target = '_detail';
    forma.axn.value = 'showreport';
    forma.submit();
    forma.target = '_self';
    }
    else
        alert("Debes seleccionar las fechas de la cual requieres generar el reporte");
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=800,height=600');
	return vent;
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fReporteDescMensual(forma);
    return false
    }
     return true  
}