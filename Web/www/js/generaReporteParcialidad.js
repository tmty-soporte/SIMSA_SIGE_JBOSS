function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function fBtnEncuentraCuentaFind(forma){
	forma.cuenta.value="";
	addNewField(forma,"fieldRet","cuenta");
	addNewField(forma,"actionRet","generaReporteParcialidad.do");
	forma.action='accLookUp.do';
	forma.axn.value='';
	forma.submit(); 
}


function fParcialidad(forma){
	cad="";
	band=true;
	forma.cuenta.value=fTrim(forma.cuenta.value);
	forma.parcialidad.value=fTrim(forma.parcialidad.value);
	if(fvalNumericInt(forma.cuenta)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
	if(forma.cuenta.value==""){band=false;cad+="*Debe ingresar una cuenta(Debe ser numérico)\n\n";}
	if(fvalNumericInt(forma.parcialidad)!=true){band=false;cad+="*Número de Parcialidad (Debe ser numérico)\n\n";}
	if(band==true)
	{
		fOpenWindow();
		forma.target = '_detail';
		forma.axn.value = 'showreport';
		forma.submit();
		forma.target = '_self';
	}
	else alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){

	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=800,height=600');
	return vent;
}

function submitUser(event, forma){
	if(obtenTecla(event) == "13"){ 
		fParcialidad(forma);
		return false
	}
	return true  
}
