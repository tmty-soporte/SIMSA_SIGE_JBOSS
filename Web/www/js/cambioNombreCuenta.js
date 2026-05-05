function fBtnEncuentraCuenta(forma){
    forma.accId.value="";
    forma.clnId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","validateAccount");
    addNewField(forma,"actionRet","cambioNombreCuenta.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fvalBuscar(forma){
	return true;
}

function fCheck(forma){
    forma.submit();
}

function fBtnPopup(forma){
        fOpenWin();
        //forma.target = '_detail';
        //forma.axn.value = 'popup.edit';
        //forma.submit();
        //forma.target = '_self';*/
	//var w=800;
	//var h=400;
	//var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
	//var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
	//var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        //window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
    forma.target = '_detail';
    forma.axn.value = 'popup.edit';
    forma.submit();
    forma.target = '_self';
}
window.name = "_mainWin";
var vent = null;

function fOpenWin(){
	try{
            if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
           vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=800,height=400');
            return vent;
       /* var w=800;
	var h=400;
	var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
	var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
	var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        var vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
	return vent;*/
}





function fBtnInsert(forma){
    //forma.cuenta.value = forma.accId.value;
			forma.axn.value = 'insertRequest';
			forma.submit();
		
}

function fBtnBuscar( forma ){
    //forma.cuenta.value = forma.accId.value;
	var accId = parseInt(forma.accId.value);
	if(accId==0){alert("*Cuenta (Debe ser mayor que 0)\n\n");}
	else{
		if (forma.accId.value.length <= 0){
			alert("Debes teclear un número valido");
		}else{
			if (fvalidaCampos(forma.accId)){
				forma.axn.value = 'validateAccount';
				forma.submit();
			}
		}
	}
}

function fBtnBuscarCln( forma ){
    //forma.cliente.value = forma.clnId.value;
    if (forma.clnId.value.length <= 0){
        alert("Debes teclear un número valido");
    }else{
        if (fvalidaCampos(forma.clnId)){
            forma.axn.value = 'findClient';
            forma.submit();
        }
    }
}

function fBtnEncuentraCliente(forma){
forma.clnId.value="";
addNewField(forma,"fieldRet","clnId");
addNewField(forma,"axnRet","findClient");
addNewField(forma,"actionRet","cambioNombreCuenta.do");
forma.action='clnLookUp.do';
forma.axn.value='';
forma.submit();
}

function fvalidaCampos(text) {
    var cValido=true;
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        if(eval(var1))
            band=true;       
        if(band){
            cValido=false;
        }
    }
    if(!cValido){
        alert("El dato a buscar debe ser númerico");
        text.focus();
        return false;
    }
    return true;
}

function fLoad(){
     var Check = document.getElementById('ck');
        if(Check.checked){
            document.getElementById('clientesTabla').style["display"] = "";
        }else{
            if(document.getElementById('accId').value != ""){
               document.getElementById('accId').value = "" 
            }
        }
     var folio=document.getElementById('folio').value;
       if (folio != ""){
            alert("El numero de Folio de su operacion es: " + folio);
            document.getElementById('folio').value = "";
            Check.checked = false;
        }
}

function fLoadOthers(event){
    var Check = document.getElementById('ck');
        if(Check.checked){
            document.getElementById('clientesTabla').style["display"] = "";
        }else{
            if(document.forms[0].accId.value != ""){
               document.forms[0].accId.value = "" 
            }
        }
       var folio=document.forms[0].folio.value;
       if (folio != ""){
            alert("El numero de Folio de su operacion es: " + folio);
            folio=document.forms[0].folio.value = "";
            Check.checked = false;
        }
}

function fBtnView(){
        if(document.getElementById('ck').checked){
                document.getElementById('clientesTabla').style["display"] = "";
        }else{
                document.getElementById('clientesTabla').style["display"] = "none";
        }
}

function ShowHide(text,id) {
    if (text=="off"){
    //if(document.getElementById(id).style["display"] != "none"){
        document.getElementById(id).style["display"] = "none";
    } 
    if (text=="on"){
        document.getElementById(id).style["display"] = "";
    }
}

function fDeshabilita(forma){
	//alert(forma.botGuardar);
	if(forma.botGuardar=="[object]"){
	forma.botGuardar.disabled=true;
	forma.imgbotGuardar.src="img/botonguardar3.gif";
	forma.imgbotGuardar.alt="";
	}
}

function fDeshabilita2(forma){
	//alert(forma.botGuardar);
	if(forma.botGuardar=="[object]"){
	forma.botGuardar.disabled=true;
	forma.imgbotGuardar.src="img/botonguardar3.gif";
	forma.imgbotGuardar.alt="";
	}

	if(forma.botBuscar=="[object]"){
	forma.botBuscar.disabled=true;
	forma.imgbotBuscar.src="img/botonencontrar3.gif";
	forma.imgbotBuscar.alt="";
	forma.clnId.disabled=true;
	}

	if(forma.botBuscar2=="[object]"){
	forma.botBuscar2.disabled=true;
	forma.imgbotBuscar2.src="img/botonejecutar3.gif";
	forma.imgbotBuscar2.alt="";
	forma.clnId.disabled=true;
	}
}


function submitUser(event, forma)
{
         if(obtenTecla(event)==13)
           { 
              fBtnBuscar( forma );
               return false;
            } 
         return true;
}
