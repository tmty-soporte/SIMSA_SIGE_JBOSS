function fValida(forma){
    return true;
}

function fvalBuscar(forma){
      return true;
}

function fBtnSendActIns(forma){
    if(fValida(forma)){
        forma.axn.value = forma.axn.value == 'update' ? 'updateBuilder' : 'insertBuilder';
        forma.submit();
    }else{
        ALERTAGENERAL('falta definir la funcion fValida!!!');
    }
}

function doIt(){
    window.opener.document.forms[0].target = "_mainWin";
    window.opener.document.forms[0].axn.value='find';
    window.opener.document.forms[0].submit();
    window.close();
}

function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.bldDescription4e.value=="" || !fvalidarCaracter(forma.bldDescription4e, 'alfanumerico')){band=false; cad += "*Descripci&oacuten (Debe ser alfanumerico)<br>";}
    if(forma.bldId4e.value=="" || !fvalNumericInt(forma.bldId4e)){band=false; cad += "*Identificador (Debe ser un número entero)<br>";}
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        return false;
    }
    return true;
}

//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES2
function fvalidarCaracter(text, tipo) {
    var cValido=true;
    var cad="";
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        var var2="(text.value.charAt(i)<'a' || text.value.charAt(i)>'z') && (text.value.charAt(i)<'A' || text.value.charAt(i)>'Z') && (text.value.charAt(i)!='�' && (text.value.charAt(i)!='�') && (text.value.charAt(i)!=' '))";
        var varpunto="(text.value.charAt(i)!='.')";
        var varacento="(text.value.charAt(i)!='�' && text.value.charAt(i)!='�' && text.value.charAt(i)!='�' && text.value.charAt(i)!='�' && text.value.charAt(i)!='�')";
        var var3="(text.value.charAt(i)!='.' && text.value.charAt(i)!='_' && text.value.charAt(i)!='-' && text.value.charAt(i)!='@')";
        var var4="(text.value.charAt(i)!='.' && text.value.charAt(i)!=',' && text.value.charAt(i)!='#')"; 
        //Estos son los filtros
        if(tipo=='numerico' && eval(var1))
            band=true;
        if(tipo=='alfabético' && eval(var2) && eval(varacento) && eval(varpunto))
            band=true;
        if(tipo=='alfanumerico' && eval(var1) && eval(var2))
            band=true;
        if(tipo=='email' && eval(var1) && eval(var2) && eval(var3))
            band=true;
        if(tipo=='direccion' && eval(var1) && eval(var2) && eval(varacento) && eval(var4))
            band=true;
        //Aqui entra si el dato es invalido    
        if(band){
            cValido=false;
        }
    }
    //Aqui despliega los caracteres invalidos en el dato que se intento capturar
    if(!cValido){
     ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        return false;
    }
    return true;
}