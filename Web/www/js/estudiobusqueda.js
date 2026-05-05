function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}
function fBtnAlta(forma){
forma.accId.value="";
forma.sesStatus.value="";
fBtnAgregarSelf(forma);
}
function fBtnEncuentraCuentaI(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","catestudiosocec.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnValBuscarESC(forma){
cad="";
band=true;
forma.accId.value = fTrim(forma.accId.value);
if(!fvalNumericInt(forma.accId)){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
if(band==true)fBtnSubmit(forma,'find');
else alert("Verifique el campo:\n\n"+cad);
}