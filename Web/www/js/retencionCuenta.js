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
if(!fvalNumericInt(forma.cuenta)){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
if(forma.cuenta.value == ""){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
if(band==true){
forma.axn.value='retener';
forma.submit();
}
else alert("Verifique el campo:\n\n"+cad);
}

function fBtnValCuentasLiberar(forma){
cad="";
band=true;
forma.cuenta.value = fTrim(forma.cuenta.value);
if(!fvalNumericInt(forma.cuenta)){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
if(forma.cuenta.value == ""){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
if(band==true){
forma.axn.value='liberar';
forma.submit();
}
else alert("Verifique el campo:\n\n"+cad);
}
function fBtnEncuentraCuentaI(forma){
forma.cuenta.value="";
addNewField(forma,"fieldRet","cuenta");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","retencionCuenta.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fBtnValCuentasLiberar(forma);
    return false
    }
     return true  
}