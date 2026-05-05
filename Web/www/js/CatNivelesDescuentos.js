function fValida(forma){
	return true;
}
function fvalBuscar(forma){
	return true;
}
function fBtnValidaGuardarDescuento(forma){
	cad="";
	band=true;
	if(fvalNumericInt(forma.ldiscPermittedPercent)!=true){band=false;cad+="*Porcentaje Maximo Descuento (Debe ser numérico )\n\n";}
	if(fvalNumericInt(forma.ldiscPermittedAmount)!=true){band=false;cad+="*Monto Maximo Descuento (Debe ser numérico )\n\n";}
	if(fvalNumericInt(forma.ldiscMaximumPartial)!=true){band=false;cad+="*Maximo de Parcialidades a Otrogar(Debe ser numérico )\n\n";}
	if(fvalNumericInt(forma.ldiscPercentPartial)!=true){band=false;cad+="*Porcentaje de Abono a Parcialidad  (Debe ser numérico )\n\n";}
	if(fvalNumericInt(forma.ldiscMwd)!=true){band=false;cad+="*Meses Trascurridos sin Descuento para un Descuento Nuevo (Debe ser numérico )\n\n";}
	if(fvalNumericInt(forma.ldiscCondMonths)!=true){band=false;cad+="*Meses Permitidos para Condicionar un Descuento (Debe ser numérico )\n\n";}

	if(band==false)
	{
		alert("Verifique los siguientes campos:\n\n"+cad);
		return false;
	}
	else
		return true;
}





function fBtnValidaGuardar(forma){
	cad="";
	band=true;

	if(forma.ldiscDescription4e.value==""){band=false; cad+="*Descuento (No debe ser Vacio)\n\n";}
	if(fvalNumericInt(forma.ldiscPermittedPercent4e)!=true){band=false;cad+="*Porcentaje Maximo Descuento (Debe ser numérico )\n\n";}
	if(forma.ldiscPermittedPercent4e.value=="") {band=false; cad+="*Porcentaje Maximo Descuento (No debe ser Vacio)\n\n";}
	if(fvalNumericInt(forma.ldiscPermittedAmount4e)!=true){band=false;cad+="*Monto Maximo Descuento (Debe ser numérico )\n\n";}
	if(forma.ldiscPermittedAmount4e.value==""){band=false; cad+="*Monto Maximo Descuento (No debe ser Vacio)\n\n";}
	if(fvalNumericInt(forma.ldiscMaximumPartial4e)!=true){band=false;cad+="*Maximo de Parcialidades a Otrogar(Debe ser numérico )\n\n";}
	if(forma.ldiscMaximumPartial4e.value==""){band=false; cad+="*Maximo de Parcialidades a Otrogar (No debe ser Vacio)\n\n";}
	if(fvalNumericInt(forma.ldiscPercentPartial4e)!=true){band=false;cad+="*Porcentaje de Abono a Parcialidad  (Debe ser numérico )\n\n";}
	if(forma.ldiscPercentPartial4e.value==""){band=false; cad+="*Porcentaje de Abono a Parcialidad (No debe ser Vacio)\n\n";}
	if(fvalNumericInt(forma.ldiscMwd4e)!=true){band=false;cad+="*Meses Trascurridos sin Descuento para un Descuento Nuevo (Debe ser numérico )\n\n";}
	if(forma.ldiscMwd4e.value==""){band=false; cad+="*Meses Trascurridos sin Descuento para un Descuento Nuevo (No debe ser Vacio)\n\n";}
	if(forma.ldiscStatus4e.value == " "){band=false; cad+="*Estatus (No debe ser Vacio)\n\n";}
	if(forma.ldiscFreeAll4e.value == -1){band=false; cad+="*Liberar Cuentas Retenidas (No debe ser Vacio)\n\n";}
	if(fvalNumericInt(forma.ldiscCondMonths4e)!=true){band=false;cad+="*Meses Permitidos para Condicionar un Descuento (Debe ser numérico )\n\n";}
	if(forma.ldiscCondMonths4e.value==""){band=false; cad+="*Meses Permitidos para Condicionar un Descuento (No debe ser Vacio)\n\n";}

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
function fBtnAgregarDescuento(forma){
	fOpenWin();
	forma.target = '_detail';
	forma.axn.value = 'popup.insert';
	forma.submit();
	forma.target = '_self';
}
function fOpenWin(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
}
vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=380,height=660');
return vent;
}
function submitUser(event, forma){
	if(event.keyCode == "13"){
		fBtnSubmit(forma,'find');
	}
}