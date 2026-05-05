function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}

function fBtnValCuentas(forma){
cad="";
band=true;
forma.idMaster.value = fTrim(forma.idMaster.value);
forma.cuentaCancelar.value = fTrim(forma.cuentaCancelar.value);
forma.cuentaPagar.value = fTrim(forma.cuentaPagar.value);
//forma.numeroCaja.value = fTrim(forma.numeroCaja.value);
forma.idMaster.value = fTrim(forma.idMaster.value);
if(!fvalNumericInt(forma.idMaster)){band=false;cad+="*Numero de Recibo (Debe ser numérico)\n\n";}
if(!fvalNumericInt(forma.cuentaCancelar)){band=false;cad+="*Cuenta a cancelar Pago (Debe ser numérico)\n\n";}
if(!fvalNumericInt(forma.cuentaPagar)){band=false;cad+="*Cuenta a abonar Pago (Debe ser numérico)\n\n";}
//if(!fvalNumericInt(forma.numeroCaja)){band=false;cad+="*No. de Caja (Debe ser numérico)\n\n";}
if(forma.cuentaCancelar.value == ""){band=false;cad+="*Cuenta a cancelar Pago (Debe ser numérico)\n\n";}
if(forma.cuentaPagar.value == ""){band=false;cad+="*Cuenta a abonar Pago (Debe ser numérico)\n\n";}
//if(forma.numeroCaja.value == ""){band=false;cad+="*No. de Caja (Debe ser numérico)\n\n";}
if(forma.idMaster.value == ""){band=false;cad+="*Numero de Recibo (Debe ser numérico)\n\n";}
if(forma.cuentaCancelar.value == forma.cuentaPagar.value){band=false;cad+="*Las cuentas deben ser diferentes\n\n";}

if(band==true){
//var aut = confirm("¿Desea cancelar el pago capturado?");
//if(aut){
    /*
    forma.btnBuscar.disabled=true;
    forma.img.src="img/botonejecutar3.gif";
    forma.img.alt="";
    forma.btnBuscar.disabled=true;
    forma.img.src="img/botonejecutar3.gif";
    forma.img.alt="";
    */
    fOpenWindow();
    forma.target = '_detail';
    forma.axn.value='traspasaCobro';
    forma.submit();
    forma.target = '_self';
//}
}
else {
        alert("Verifique el campo:\n\n"+cad);
     }
return false;
}
function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=yes,scrollbars=yes,toolbar=no,width=320,height=400');
	return vent;
}

function fBtnLimpiar(forma){
    forma.axn.value='';
    forma.submit();
}

function fBtnValCuentasFol(forma){
    cad="";
    band=true;
    forma.idMaster.value = fTrim(forma.idMaster.value);
    forma.folioCancelar.value = fTrim(forma.folioCancelar.value);
    forma.numeroCaja.value = fTrim(forma.numeroCaja.value);
    forma.idMaster.value = fTrim(forma.idMaster.value);
    if(!fvalNumericInt(forma.idMaster)){band=false;cad+="*Numero de Recibo (Debe ser numérico)\n\n";}
    if(!fvalNumericInt(forma.folioCancelar)){band=false;cad+="*Folio a cancelar Pago (Debe ser numérico)\n\n";}
    if(!fvalNumericInt(forma.numeroCaja)){band=false;cad+="*No. de Caja (Debe ser numérico)\n\n";}
    if(forma.folioCancelar.value == ""){band=false;cad+="*Folio a cancelar Pago (Debe ser numérico)\n\n";}
    if(forma.numeroCaja.value == ""){band=false;cad+="*No. de Caja (Debe ser numérico)\n\n";}
    if(forma.idMaster.value == ""){band=false;cad+="*Numero de Recibo (Debe ser numérico)\n\n";}
    if(band==true){
    fOpenWindow();
    forma.target = '_detail';
    forma.axn.value='cancelaCobro';
    forma.submit();
    forma.target = '_self';
    }
    else alert("Verifique el campo:\n\n"+cad);
}
function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=yes,scrollbars=yes,toolbar=no,width=320,height=400');
	return vent;
}