function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnEncuentraFolio(forma){
forma.folId.value="";
forma.clnId.value="";
addNewField(forma,"fieldRet","folId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","facturaCliente.do");
forma.action='folLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnEncuentraCliente(forma){
forma.clnId.value="";
addNewField(forma,"fieldRet","clnId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","facturaCliente.do");
forma.action='clnLookUp.do';
forma.axn.value='';
forma.submit();
}
/*
function fImprimirFactura(forma){
	band=true;
	cad="";
	if(forma.folId.value == ""){band=false;cad+="*Folio (No debe ser vac�o) ";}
    if(fvalNumericInt(forma.folId)!=true){band=false;cad+="*Folio (Debe ser num�rico)";}
	if(band==true){
	    forma.botImp.disabled=true;
        forma.imgImp.src="img/botonimprimir3.gif";
        forma.imgImp.alt="";
            fBtnSubmit(forma,'imprimirFactura');
         
	}
	else{
	alert("Verifique los siguientes campos:\n\n"+cad);
	}
	
}
*/

function fvalida(forma){
band=true;
cad="";
if(fvalNumericInt(forma.folId)!=true){band=false;cad+="*Folio (Debe ser num�rico)\n\n";}
var folId = parseInt(forma.folId.value);
if(folId==0){band=false;cad+="*Folio (Debe ser mayor que 0)\n\n"; }
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else{
		if(forma.folId.value==""){
		    alert("No ha capturado el folio a facturar.");
			return false;
		   }else{
				forma.botBuscar.disabled=true;
				/*forma.imgBuscar.src="img/botonejecutar3.gif";
				forma.imgBuscar.alt="";*/
				return true;
			}
	}
}

function verificaStatusFolio(forma)
{
        fBtnSubmit(forma,'verificaStatusFolio');
}

function valCampos(forma){
    cad="";
    
    window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
    forma.target = '_detail';
    forma.axn.value = 'doForward.imprimirFactura';
    forma.submit();	
    forma.target = '_self';
    //forma.axn.value='findfolio';
    //setTimeout("document.forms[0].submit()",1000);
}

function valCamposC(forma){
       forma.botImp.disabled=true;
        forma.imgImp.src="img/botonquitarhoja1.gif";
        forma.imgImp.alt="";
            fBtnSubmit(forma,'cancelarFactura');

}

function fBtnCancelar(forma){
    //forma.axn.value='cancelar';
	forma.axn.value = "cancelarFactura";
    forma.submit();
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}
function submitUser(event, forma){
if(obtenTecla(event) == "13"){ 
    if(fvalida(forma))
        fBtnSubmit(forma,'findfolio');
        return false
}
return true
}