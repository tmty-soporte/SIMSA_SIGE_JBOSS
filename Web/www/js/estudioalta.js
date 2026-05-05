function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function valCamposAltaInsp(forma){
cad="";
band=true;
forma.accId.value = fTrim(forma.accId.value);
if(!fvalNumericInt(forma.accId)){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
if(band==true)fBtnSendvalInsertStatus(forma)
else alert("Verifique el campo:\n\n"+cad);
}

function fBtnCancelaron(forma){
forma.axn.value='';
forma.submit();
}
function fBtnSendvalInsertStatus(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = 'valInsertStatus';
			forma.submit();
		}
	}else{
		alert('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
	}
	return false;
}

function fBtnEncuentraCuentaI(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","self.insert");
addNewField(forma,"actionRet","catestudiosocec.do");
forma.action='accLookUp.do';

forma.axn.value='';
forma.submit();
}



function onEnter(forma, event){
    forma.accId.value=fTrim(forma.accId.value);
    forma.botonGuardar.disabled=false;
    forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";
    if(obtenTecla(event)==13){  
        if(forma.accId.value!=""){
            if(!fvalNumericInt(forma.accId))
                alert("El dato tiene que ser numérico");
            else {
                fBtnSubmit(forma,'findAccount');
                forma.botonGuardar.disabled="true";
                forma.imgBtn.src="img/botonguardar1.gif";
                }
        }
        return false;
    }
    return true;
}