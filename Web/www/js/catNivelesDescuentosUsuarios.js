function fValida(forma){
	return true;
}
function fvalBuscar(forma){
	return true;
}

function fBtnValidaGuardar(forma){
cad="";
band=true;
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}


function fBtnSent(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.target = window.opener.name = "_winMain";
			forma.submit();
			window.close();
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}

function fBtnEditarDescuento(forma){

	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		fOpenWin();
		forma.target = '_detail';
		forma.axn.value = 'edit.descuento';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
}

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}