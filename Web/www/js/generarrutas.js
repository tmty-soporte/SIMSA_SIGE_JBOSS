function fBtnFind(forma){
    forma.axn.value='consulta';
    forma.submit();
}
function fBtnEditar(forma){
    forma.axn.value='generar';
    forma.submit();
}
function fBtnTransfer(forma){
    forma.axn.value = 'transfer';
    forma.transfer.disabled = false;
    forma.submit();
}
function fValida(forma){
	return true;
}

function fvalBuscar(forma){
    return true;
}
function fBtnBorrar(forma){
	var bFlag = false;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
        var aut = confirm("Cofirme que desea generar los Archivos Seleccionados.");		
		if(aut){
			forma.axn.value = 'generar';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}

function fBtnSubmit(forma,axn,val){
        var axnSelf = 'consulta';
	if('pager.first' == axn || 'pager.prev' == axn || 'pager.next' == axn || 'pager.last' == axn){
		forma.axnPager.value = axn;
                forma.axn.value = axnSelf;
		forma.submit();
	}else if('pager.jump' == axn){
		forma.j2p.value = val;
		forma.axnPager.value = axn;
                forma.axn.value = axnSelf;
		forma.submit();
	}else if('pager.setPg' == axn){
		forma.pgs.value = val;
		forma.axnPager.value = axn;
                forma.axn.value = axnSelf;
		forma.submit();
	}else if('consulta' == axn){
		if(this.fvalBuscar){
			if(fvalBuscar(forma)){
				forma.axn.value = axn;
				forma.submit();
			}
		}else{
			alert('falta definir la funcion fvalBuscar!!!');
		}
	}else if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = axn;
			forma.submit();
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}


