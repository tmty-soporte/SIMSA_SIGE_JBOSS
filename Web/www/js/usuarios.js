function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}



function valCamposUsuario(forma,axn){
	cad="";
	band=true;
	if(fTrim(forma.userId4e.value)==""){band=false;cad+="*Id de Usuario (No puede ir vacío)<br>";}
	if(fTrim(forma.pass4e.value)==""){band=false;cad+="*Password (No puede ir vacío)<br>";}
	if(forma.nombre4e.value==""){band=false;cad+="*Nombre (No puede ir vacío)<br>";}
	if(forma.apPaterno4e.value==""){band=false;cad+="*Apellido Paterno (No puede ir vacío)<br>";}
	if(forma.apMaterno4e.value==""){band=false;cad+="*Apellido Materno (No puede ir vacío)<br>";}
	if(band==true){forma.axn.value = axn;fBtnSend(forma);}
	else ALERTAGENERALUSUARIO("Verifique los siguientes campos:<br>"+cad);
}



function valCamposUsuario1(forma,axn){
	cad="";
	band=true;
	if(fTrim(forma.userId4e.value)==""){band=false;cad+="*Id de Usuario (No puede ir vacío)<br>";}
	if(forma.nombre4e.value==""){band=false;cad+="*Nombre (No puede ir vacío)<br>";}
	if(forma.apPaterno4e.value==""){band=false;cad+="*Apellido Paterno (No puede ir vacío)<br>";}
	if(forma.apMaterno4e.value==""){band=false;cad+="*Apellido Materno (No puede ir vacío)<br>";}
	if(band==true){forma.axn.value = axn;fBtnSend(forma);}
	else ALERTAGENERALUSUARIO("Verifique los siguientes campos:<br>"+cad);
}


function valCamposUsuario2(forma,axn){
	forma.axn.value = axn;
	fBtnSend(forma);
}


function fInsertar(forma){
	var w=375;  
	var h=700;
	var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
	var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
	var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
	window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
	forma.target = '_detail';
	forma.axn.value = 'self.insert';
	forma.submit();
	forma.target = '_self';
	return false;
}

function fBorrar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){
		forma.axn.value = 'borrar';
		forma.submit();
	}
	else{  
		ALERTAGENERAL("Seleccione un registro.");
	}
	return false;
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
		var h=400;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
		forma.target = '_detail';
		forma.axn.value = 'self.edit';
		forma.submit();
		forma.target = '_self';
	}else{  
		ALERTAGENERAL("Seleccione solamente un registro.");
	}
	return false;
}

function fAsignar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		var w=375;  
		var h=200;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
		forma.target = '_detail';
		forma.axn.value = 'self.asign';
		forma.submit();
		forma.target = '_self';
	}else{  
		ALERTAGENERAL("Seleccione solamente un registro.");
	}
}

function fBtnEdit(forma){
//forma.target = window.opener.name = "_winMain";
forma.axn.value='edita';
forma.submit();
//window.close();
}


function fAlertCorrecto(forma){
	ALERTAGENERAL("Datos capturados correctamente!");
}