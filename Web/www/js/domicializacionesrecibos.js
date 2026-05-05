function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}
function fvalNumeric(forma){
band=true;
cad="";
if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico )\n\n";}
if(!band){
    alert("Verifique los siguientes campos:\n\n"+cad);
    return false;
    }
else
    return true;
}
function fBtnEncuentraCuentaCNA(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","domicializacionrecibo.do");
forma.action='domicializacionrecibo.do';
forma.axn.value='';
forma.submit();
}
function fvalidaCamposInsert(forma){
    if(forma.accId.value!=""){   
        if(fvalNumericInt(forma.accId)!=true)
        {
            alert("Asegurese que  el campo: Cuenta tenga solo numeros");  
            return false;
        }
        else
        {
            return true;
        }
    }
    {
        alert("Asegurese que  el campo: Cuenta no este vacio");
        return false;
    }
}
function fvalidacampospagedos(forma){
    bandera=true;
    msj="";
    if(forma.bankIdService4e.value==0){bandera=false; msj="Debe elegir un banco de domiciliación."}
    if(!bandera){
        alert("Verifique los siguientes campos:\n\n"+msj);
        return false;
    }
    if(forma.bankId4e.value==-1){bandera=false; msj="Debe elegir un banco receptor."}
    if(!bandera){
        alert("Verifique los siguientes campos:\n\n"+msj);
        return false;
    }  
    
    if(forma.bdBankAccount4e.value!= "" && forma.bdConsumptionLimit4e.value!= "" && forma.bdBankAccOwner4e.value!= "" ){
        if((fvalNumericInt(forma.bdBankAccount4e)!=true) || (fvalNumericInt(forma.bdConsumptionLimit4e)!=true))
        {
            alert("Asegurese que  los campos: \n   No. de Cuenta Bancaria \n   y Limite de consumo \nsean numéricos");
            return false;
        }
        else
        {  
            /*for(var i = 0; i < forma.bankIdService4e.length; i++){
                if(forma.bankIdService4e[i].hasAttribute("selected") == true)
                    forma.bankIdService4e[i].removeAttribute("selected");
            }*//*
            for(var i = 0; i < forma.bankId4e.length; i++){
                if(forma.bankId4e[i].hasAttribute("selected") == true)
                    forma.bankId4e[i].removeAttribute("selected");
            }*/
            for(var i = 0; i < forma.batId4e.length; i++){
                if(forma.batId4e[i].hasAttribute("selected") == true)
                    forma.batId4e[i].removeAttribute("selected");
            }
            // 3 es debito
            if( forma.batId4e.value == 3 && forma.bdBankAccount4e.value.length == 16 ){
                return true;
            } // 40 debito
            else if( forma.batId4e.value == 40 && forma.bdBankAccount4e.value.length == 18 ) {
                return true;
            }// 10 para cheque
            if( forma.batId4e.value == 1 && forma.bdBankAccount4e.value.length == 10 ){
                return true;
            }
            else{
                alert("Asegurese que el campo No. de Cuenta Bancaria debe tener una longitud de:\n "
                                          + " 16 digitos para Debito \n"
                                          + " 18 digitos para una CLABE \n"
                                          + " 10 para cheques" );
                return false;
            }
        }
    }
    
    
    
    
    {
        alert("Asegurese que los campos: \n   Titular de cuenta bancaria\n    Limite de Consumo \n    No. de cuenta Bancaria  \n no esten vacios  ");
        return false;
    }
}
function fBtnCambio(forma){
 forma.axn.value='findAccount';
 forma.submit();
}
function Editar(forma){
    
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked) iFlag++;
        }
    }
    if(iFlag == 1){  
        forma.axn.value='domiEdit';
        forma.submit();
    }else{  
        alert("Seleccione solamente un registro.");
    }
}
function fCancelar(forma)
{
    forma.axn.value = 'domiCancel';
    forma.submit();
}
function fBtnInactivar(forma){
	var bFlag = false;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
        var aut = confirm("Desea Inactivar la Domiciliacion de esta(s) cuenta(s).");		
		if(aut){
			forma.axn.value = 'desactivateM';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}
function fBtnActivar(forma){
	var bFlag = false;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
        var aut = confirm("Desea Activar la Domiciliacion de esta(s) cuenta(s).");		
		if(aut){
			forma.axn.value = 'activateM';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}
function fBtnEncuentraCuenta(forma){
    forma.accId.value = "";
    addNewField(forma,"fieldRet","accId");///Campo al cual regresara
    addNewField(forma,"axnRet","domiLookUp"); //axn al cual regresara 
    addNewField(forma,"actionRet","domicializacionrecibo.do"); //do al cual regresara
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function submitUser(event, forma){
    if(event.keyCode == "13"){ 
        if(fvalNumeric(forma)){
            fBtnSubmit(forma,'find');
        }
        return false
    }
    return true;
}

function fButtonsDes(forma){
    forma.btnGuardar.disabled=true;
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/1.gif/,'3.gif');
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/2.gif/,'3.gif');
}

function fImprimir(forma){
    var bFlag = false;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked){
                bFlag = true;
                break;
            }
        }
    }
    if(!bFlag){  
        alert("Seleccione uno o mas registros.");
    }else{
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printDC';
         forma.submit();	
         forma.target = '_self';
    }
}

 function fGetBankReceptor(forma){
        //alert("Has cambiado de banco");
        //fBtnSubmit(forma,'findBankReceptor');
        //fOpenWinSerie();
      
        forma.axn.value = 'findSubSec';
        forma.submit();
       
}