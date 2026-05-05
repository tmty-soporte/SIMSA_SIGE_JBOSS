function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnToIndex( forma ){
    forma.action='inicio.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnCancelar( forma ){
    forma.axn.value='';
    forma.submit();
}

function fBtnBuscaCorte( forma ){
    if(forma.pcdskbId.value != ""){
        forma.axn.value='self.find';
        forma.submit();
    }
}

function fBtnEliminaCorte( forma ){
    var aut = confirm("Desea Eliminar La Entrega Parcial.");		
    if(aut){
        forma.axn.value = 'self.deleteM';
	forma.submit();		
    }
}