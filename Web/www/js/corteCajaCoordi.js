function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnBuscaCorte(forma){
    if(forma.hcdskId.value != ""){
        forma.axn.value='self.find';
        forma.submit();
    }
}
function fBtnEliminaCorte(forma){
var aut = confirm("Desea eliminar el Corte.");		
    if(aut){
        forma.axn.value = 'self.deleteM';
	forma.submit();		
    }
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

function fReporteCorteCaja(forma){
fOpenWindow();
forma.target = '_detail';
forma.axn.value='findReporteCorteCaja';
forma.submit();
forma.target = '_self';
}