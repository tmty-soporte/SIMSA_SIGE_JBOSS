function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function buscar(forma)
{
	forma.axn.value='buscar';
	forma.submit();
}

function fInsertar(forma){
	var w=375;  
	var h=350;
	var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
	var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
	var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
	window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
	forma.target = '_detail';
	forma.axn.value = 'self.insert';
	forma.submit();
	forma.target = '_self';
}

function fEditar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		var w=385;  
		var h=300;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
		forma.target = '_detail';
		forma.axn.value = 'self.edit';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
}

function fAsignar(forma){
	
       /*	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}*/
	if(forma.rolId.value != -1){  
		var w=400;  
		var h=600;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=none,scrollbars=none,toolbar=no,width=" + w + ",height=" + h); 
		forma.target = '_detail';
		forma.axn.value = 'self.asign';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Selecciona un Rol.");
	}
}

function fEliminar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){
		forma.axn.value = 'eliminar';
		forma.submit();
	}
	else{  
		alert("Seleccione un registro.");
	}
	return false;
}

function fBtnInsert(forma){
//forma.target = window.opener.name = "_winMain";
forma.axn.value='valida';
forma.submit();
//window.close();
}

function fBtnEdit(forma){
//forma.target = window.opener.name = "_winMain";
forma.axn.value='edita';
forma.submit();
//window.close();
}

function fBtnAsign(forma){
//alert("Esta es la funcion de asigna permisos");
//forma.target = window.opener.name = "_winMain";
forma.botonAsign.disabled=true;
//forma.imgAsign.src = forma.imgAsign.src.replace(/1.gif/,'3.gif');
forma.axn.value='asignaPermisos';
forma.submit();
//window.close();
}


function fAlertCorrecto(forma){
	alert("¡Datos capturados correctamente!");
	forma.target = window.opener.name = "_winMain";
	forma.axn.value='';
	forma.submit();
	window.close();
//alert(forma.modId4e.value);
}