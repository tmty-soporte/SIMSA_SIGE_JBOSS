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
forma.numeroCaja.value = fTrim(forma.numeroCaja.value);
forma.idMaster.value = fTrim(forma.idMaster.value);
if(!fvalNumericInt(forma.idMaster)){band=false;cad+="*Numero de Recibo (Debe ser numérico)\n\n";}
if(!fvalNumericInt(forma.cuentaCancelar)){band=false;cad+="*Cuenta a cancelar Pago (Debe ser numérico)\n\n";}
if(!fvalNumericInt(forma.cuentaPagar)){band=false;cad+="*Cuenta a abonar Pago (Debe ser numérico)\n\n";}
if(!fvalNumericInt(forma.numeroCaja)){band=false;cad+="*No. de Caja (Debe ser numérico)\n\n";}
if(forma.cuentaCancelar.value == ""){band=false;cad+="*Cuenta a cancelar Pago (Debe ser numérico)\n\n";}
if(forma.cuentaPagar.value == ""){band=false;cad+="*Cuenta a abonar Pago (Debe ser numérico)\n\n";}
if(forma.numeroCaja.value == ""){band=false;cad+="*No. de Caja (Debe ser numérico)\n\n";}
if(forma.idMaster.value == ""){band=false;cad+="*Numero de Recibo (Debe ser numérico)\n\n";}
if(forma.cuentaCancelar.value == forma.cuentaPagar.value){band=false;cad+="*Las cuentas deben ser diferentes\n\n";}
if(band==true){
forma.axn.value='cancelaCobro';
forma.submit();
}
else alert("Verifique el campo:\n\n"+cad);
}