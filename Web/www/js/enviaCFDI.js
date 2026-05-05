function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}
//doForward.printTicketMultiple

function fForwardEnviarCorreo(forma){
    if(forma.error.value != ""){
        ALERTAGENERAL("Imposible enviar el correo:\n" + forma.error.value);
        return false;
    }
    forma.axn.value = "doForward.doPDF";
    forma.submit(forma,'doForward.doPDF');
}

function fEnviarCorreo(forma){
    if(forma.error.value != ""){
        ALERTAGENERAL("Imposible enviar el correo:\n" + forma.error.value);
        return false;
    }
    forma.axn.value = "enviaCorreo";
    forma.submit(forma,'enviaCorreo');
}


function fBuscarCFDI(forma){
    if(fValidaCampos(forma))
        return fBtnSubmit(forma,'buscar');
    return false;
}

function fValidaCampos(forma){
    var cad="";  
    var band=true;
    if( forma.serie.value=="" || !fvalidarCaracter(forma.serie, 'alfanumerico')){band=false; cad += "*Serie (Debe ser alfanumérico)\n\n";}
    if( forma.folio.value=="" || !fvalidarCaracter(forma.folio, 'alfanumerico')){band=false; cad += "*Folio (Debe ser alfanumérico)\n\n";}
    if(!band){  
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    if(band){
	return true;
    }
}