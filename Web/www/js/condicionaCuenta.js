function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}

function fBtnValCuentas(forma){
cad="";
band=true;
forma.cuenta.value = fTrim(forma.cuenta.value);
forma.periodo.value = fTrim(forma.periodo.value);
forma.motivo.value = fTrim(forma.motivo.value);
if(!fvalNumericInt(forma.cuenta) ||(forma.cuenta.value== "0") ){band=false;cad+="*Cuenta (Debe ser numérico mayor a 0)\n\n";}
if(!fvalNumericInt(forma.periodo)){band=false;cad+="*Meses de condicionamiento (Debe ser numérico)\n\n";}
if(forma.cuenta.value == ""){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
if(forma.periodo.value == "" || forma.periodo.value == "0" ){band=false;cad+="*Meses de condicionamiento (Debe ser numérico mayor a 0)\n\n";}
if(band==true){
forma.axn.value='condicionar';
forma.submit();
}
else alert("Verifique el campo:\n\n"+cad);
}


function fBtnEncuentraCuentaI(forma){
forma.cuenta.value="";
addNewField(forma,"fieldRet","cuenta");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","condicionaCuenta.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fBtnValCuentas(forma);
    return false
    }
     return true  
}