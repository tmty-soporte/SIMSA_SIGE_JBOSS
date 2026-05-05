function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}

function fBuscar(forma){
 if(forma.bankId.value != 0)
    {
        /*if(forma.subId.value!=-1 && forma.secId.value!=-1){*/
            forma.axn.value='findReporte';
            forma.submit();
        /*}
        if (forma.subId.value ==-1 && forma.secId.value ==-1){
            forma.axn.value='findReporteNoF';
            forma.submit();
        }
        if(forma.subId.value == -1 && forma.secId.value !=-1){
            forma.axn.value='findReporteSector';
            forma.submit();
        }
        if(forma.subId.value != -1 && forma.secId.value ==-1){
            forma.axn.value='findReporteSubsis';
            forma.submit();
        }*/
    }else{
        forma.axn.value='reporte';
        alert('Seleccione un banco de domiciliación.');
    }
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=530,height=400');
	return vent;
}

function imprimir(forma){
fOpenWindow();
forma.target = '_detail';
forma.axn.value = 'imprimeReporte.popup';
forma.submit();
forma.target = '_self';
}


