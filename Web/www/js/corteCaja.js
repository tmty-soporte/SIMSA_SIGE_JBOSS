function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}
function buscacorte(forma)
{
forma.axn.value='resumen.cajera';
forma.submit();
}
function cierracaja(forma){
forma.axn.value='cierracaja';
forma.submit();
}

function fReporteCajero(forma){
fOpenWindow();
forma.target = '_detail';
forma.axn.value='findReporteCajera';
forma.submit();
forma.target = '_self';
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=800,height=600');
	return vent;
}