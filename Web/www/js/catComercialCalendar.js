function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fInsertar(forma){
	var w=450;  
	var h=700;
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
		var w=450;  
		var h=500;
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

function fLimpiarFecha(forma,dato){
	document.getElementById(dato).value="";
}

function fBtnValidaGuardar(forma){

	var cad="";
	band=true;
	if(forma.periodo4e.value.charAt(5)==0)
		forma.periodo24e.value="";
	if(forma.periodo4e.value.charAt(4)==1 && forma.periodo4e.value.charAt(5) < 3 )
		forma.periodo24e.value=forma.periodo4e.value-1;
	if(forma.periodo4e.value.charAt(4)==0 && forma.periodo4e.value.charAt(5) > 0 )
		forma.periodo24e.value=forma.periodo4e.value-1;
	if(forma.periodo4e.value.charAt(4)==0 && forma.periodo4e.value.charAt(5)==1 )
		forma.periodo24e.value=forma.periodo4e.value-89;
	if(forma.periodo4e.value==""){band=false;cad+="*Periodo (No debe ser vacio)\n\n";}
	if(forma.lectura4e.value==""){band=false;cad+="*Lectura (No debe ser vacio)\n\n";}
	if(forma.validacion4e.value==""){band=false;cad+="*Validación (No debe ser vacio)\n\n";}
	if(forma.facturacion4e.value==""){band=false;cad+="*Facturación (No debe ser vacio)\n\n";}
	if(forma.emision4e.value==""){band=false;cad+="*Emisión (No debe ser vacio)\n\n";}
	if(forma.entrega4e.value==""){band=false;cad+="*Entrega (No debe ser vacio)\n\n";}
	if(forma.vencimiento4e.value==""){band=false;cad+="*Vencimiento (No debe ser vacio)\n\n";}
	if(forma.suspension4e.value==""){band=false;cad+="*Suspensión (No debe ser vacio)\n\n";}
	if(forma.domicializacion4e.value==""){band=false;cad+="*Domicialización (No debe ser vacio)\n\n";}
	if(band==true){
		forma.axn.value = 'insertCalendario';
		forma.submit();
	}
	else alert("Verifique los siguientes campos:\n\n"+cad);
}

function fBuscar(forma){
	forma.target = window.opener.name = "_winMain";
	forma.axn.value='find';
	forma.submit();
	window.close();
}

function fBtnActualizar(forma){

	forma.target = window.opener.name = "_winMain";
	forma.axn.value = 'self.update';
	forma.submit();
	window.close();
}
