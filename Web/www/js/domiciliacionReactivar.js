function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}

function fBuscar(forma){
    if(forma.bankId.value != 0 && forma.bankId.value != null && forma.bankIdr.value != '' && forma.bankIdr.value != null)
    {
        /*if(forma.subId.value!=-1 && forma.secId.value!=-1){*/
            forma.axn.value='findReactivarCta';
            forma.submit();
        /*}
        if (forma.subId.value ==-1 && forma.secId.value ==-1){
            forma.axn.value='findGeneracionNoF';
            forma.submit();
        }
        if(forma.subId.value == -1 && forma.secId.value !=-1){
            forma.axn.value='findGeneracionSector';
            forma.submit();
        }
        if(forma.subId.value != -1 && forma.secId.value ==-1){
            forma.axn.value='findGeneracionSubsis';
            forma.submit();
        }  */     
    }else{
        alert('Selecciona un banco de domiciliación.');
         forma.axn.value='reactivar';
        }
}
function fBtnReactivaCuentas(forma){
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
        var aut = confirm("Desea reactivar la(s) cuenta(s) seleccionada(s)?");		
		if(aut){
			forma.axn.value = 'ReactivaCuentas';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}