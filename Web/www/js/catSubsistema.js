function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}

function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.subName4e.value=="" || !fvalidarCaracter(forma.subName4e, 'alfanumerico')){band=false; cad += "*Nombre (Debe ser alfanumerico)\n\n";}
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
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
        var aut = confirm("Desea que se eliminen los datos.");		
		if(aut){
			forma.axn.value = 'borra';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}