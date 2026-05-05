function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}

function fvalidaCamposInsert(forma){
    if(forma.INSYS_ID4E.value == "")
        return false;
    if(forma.USER_SERVICE4E.value == "")
        return false;
    if(forma.PASSWORD_SERVICE4E.value == "")
        return false;
    if(forma.URL_WEBSERVICE4E.value == "")
        return false;
    if(forma.URI_SERVER4E.value == "")
        return false;
    return true;
}

function fOpenWin(){
    try{
        if (vent != null)
            vent.close();
    }catch(e){}
    vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=600,height=320');
    return vent;
}

function limpiar4E(forma){
    forma.INSYS_ID4E.value = "";
    forma.USER_SERVICE4E.value = "";
    forma.PASSWORD_SERVICE4E.value = "";
    forma.URL_WEBSERVICE4E.value =  "";
    forma.URI_SERVER4E.value =  "";
}