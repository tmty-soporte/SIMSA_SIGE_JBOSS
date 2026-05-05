function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}
function fBtnEncuentraCuentaFind(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","success");
addNewField(forma,"actionRet","reImpresionCreditNote.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit(); 
}
function fBtnEncuentraFolioFind(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","folId");
addNewField(forma,"axnRet","success");
addNewField(forma,"actionRet","reImpresionCreditNote.do");
forma.action='folLookUp.do';
forma.axn.value='';
forma.submit(); 
}
function fBuscarCreditNote(forma){
band=true;
cad="";
if(forma.accId.value=="" && forma.folId.value==""){
    band=false;cad+="*Cuenta y Folio (Ambos no deben ir vacío)\n\n";
}
else{
    if(forma.accId.value!="" && forma.folId.value!=""){
        band=false;cad+="*Cuenta y Folio (Ambos no deben de ser ingresados)\n\n";
    }
    else{
        if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser un número entero).\n\n";}
        if(fvalNumericInt(forma.folId)!=true){band=false;cad+="*Folio (Debe ser un número entero).\n\n";}
        if(fvalNumericInt(forma.creditNoteId)!=true){band=false;cad+="*Nota de Crédito (Debe ser un número entero).\n\n";}
    }
}
if(!band){
    alert(cad);
}else{
    forma.valAux.value="1";
    forma.axn.value = 'consulta';
    forma.submit();
    return true;
}
    return false;
}

function emitirCreditNote(forma){
var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
	    window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
            forma.target = '_detail';
            forma.axn.value = 'doForward.reImprimirCreditNote';
            forma.submit();	
            forma.target = '_self';
            /*
            forma.valAux.value="2";
            forma.axn.value='consulta';
            setTimeout("document.forms[0].submit()",1000)
            */
	}else{  
		alert("Seleccione uno o solamente un registro.");
	}

            
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fBuscarCreditNote(forma);
    return false
    }
     return true  
}