function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}


function fInsertar(forma){
		var w=375;  
		var h=300;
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
	var w=375;  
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

function fEliminar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	forma.axn.value = 'eliminar';
	forma.submit();
		
	
}

function fBtnInsert(forma){
//forma.target = window.opener.name = "_winMain";
forma.axn.value='valida';
forma.submit();
//window.close();
}

function fBtnEdit(forma){
forma.target = window.opener.name = "_winMain";
forma.axn.value='edita';
forma.submit();
window.close();
}