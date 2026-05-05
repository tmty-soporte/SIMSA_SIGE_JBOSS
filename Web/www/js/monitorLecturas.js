
function contains(array, item) {
    for (var i = 0, I = array.length; i < I; ++i) {
        if (array[i] == item) return true;
    }
    return false;
}

function fBtnFind(forma){
    forma.axn.value='consulta';
    if(fValidaConsulta(forma)){
        forma.submit();
    }else{
        forma.axn.value='';
        return false;
    }
}

function fValidaConsulta(forma){
        // No hay nada que validar por ahora... estas lineas eran para tomar los valores de los selects con jQuery
        var subsistema = $('#subsistema').val();
        var sector = $('#sector').val();
        var subRuta = $('#subRuta').val();
        var periodo = $('#periodo').val();
        if(forma.axn.value && subRuta != -1 && periodo != -1){
            return true;
        }else{
        	ALERTAGENERAL('Por favor seleccione una subruta y un periodo para visualizar.');
            return false;
        }
}

function fValida(forma){
    return true;
}

function fBtnSubmitR(forma,axn,val){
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
			ALERTAGENERAL('falta definir la funcion fvalBuscar!!!');
		}
	}else if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = axn;
			forma.submit();
		}
	}else{
		ALERTAGENERAL('falta definir la funcion fValida!!!');
	}
}

function fBtnCagarSubRuta(forma)
{
        fBtnSubmit(forma,'cagarSubRuta');
}