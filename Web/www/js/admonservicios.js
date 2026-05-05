function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fvalidaCampos(forma){
        var band = true;
        var cad = "";
        window.event.keyCode = 8;
        if( !fvalidarCaracter(forma.accId, 'numerico') ) {band=false; cad += "*Cuenta (Debe ser numérico)\n\n";}
        if(!band){
            alert("Verifique los siguientes campos:\n\n"+cad);
            forma.cuenta.value = "";
            forma.accId.value = "";
        }
        else
            fBtnBuscar( forma );
}

function fClickBtn(selSource,selTarget,all){
	var i = 0;
	while(i<selSource.length){
		if(all || selSource.options[i].selected){
			selTarget.options[selTarget.length] = new Option(selSource.options[i].text,selSource.options[i].value);
			selSource.options[i] = null;
		}else i++;
	}
}

function fSubmit(forma,axn){
	if('default' == axn){
                forma.cuenta.value = "";
                forma.accId.value = "";
                forma.axn.value='findAccxCon';
		forma.submit();
	}else if(forma.incluidos.length<1){
		forma.axn.value = 'deleteConcepts';
	}else{
		for(var i=0;i<forma.incluidos.length;i++) forma.incluidos.options[i].selected=true;
		forma.axn.value=axn;
	}
	forma.submit();
}

function fBtnBuscar( forma ){
    forma.cuenta.value = forma.accId.value;
    forma.axn.value = 'findAccxCon';
    forma.submit();
    forma.target = '_self';
}

function fBtnEncuentraCuenta(forma){
    forma.accId.value = "";
    forma.cuenta.value = "";
    addNewField(forma,"fieldRet","cuenta");
    addNewField(forma,"axnRet","findAccxCon");
    addNewField(forma,"actionRet","admonServicios.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnTest1( forma ){
    forma.axn.value = 'test1';
    forma.submit();
    forma.target = '_self';
}

function fBtnTest2( forma ){
    forma.axn.value = 'test2';
    forma.submit();
    forma.target = '_self';
}

function fBtnTest3( forma ){
    forma.axn.value = 'test3';
    forma.submit();
    forma.target = '_self';
}

function fBtnTest4( forma ){
    forma.axn.value = 'test4';
    forma.submit();
    forma.target = '_self';
}




function submitUser(event, forma)
{
         if(obtenTecla(event)==13)
           { 
              fvalidaCampos(document.forms[0]);
               return false;
            } 
         return true;
}
