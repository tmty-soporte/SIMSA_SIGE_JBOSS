function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}
var metId="";
var mbrId="";

function fllave(radio){
    metId="";
    mbrId="";
    var coma = true;
    var carValido = false;
    //ALERTAGENERAL(radio.value);
    for(var i=0;i<radio.value.length;i++){
        if(coma){
            if(radio.value.charAt(i)>='0' && radio.value.charAt(i)<='9')
                mbrId += radio.value.charAt(i);
        }
        else{
            if(carValido && radio.value.charAt(i)!='}')
                metId += radio.value.charAt(i);
            if(radio.value.charAt(i)=='=')
                carValido = true
        }
        if(radio.value.charAt(i)==',')
            coma = false;
    }
    //ALERTAGENERAL('mbr='+mbrId+'  met='+metId)
}

function fmetId(){
    return metId;
}

function fmbrId(){
    return mbrId;
}


/*function fvalidaCamposFilter(forma){
    var cad="";
    var band=true;
    if (!fvalidarCaracter(forma.metId4e, 'numerico')){band=false; cad += "*Serie de Medidor (Debe ser numerico)\n\n";}
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}*/


//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES
function fvalidarCaracter(text, tipo) {
    var cValido=true;
    var cad="";
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        var var2="(text.value.charAt(i)<'a' || text.value.charAt(i)>'z') && (text.value.charAt(i)<'A' || text.value.charAt(i)>'Z') && (text.value.charAt(i)!='ñ' && (text.value.charAt(i)!='Ñ') && (text.value.charAt(i)!=' '))";
        var varpunto="(text.value.charAt(i)!='.')";
        var varporciento="(text.value.charAt(i)!='%')";
        var varacento="(text.value.charAt(i)!='á' && text.value.charAt(i)!='é' && text.value.charAt(i)!='í' && text.value.charAt(i)!='ó' && text.value.charAt(i)!='ú')";
        var var3="(text.value.charAt(i)!='.' && text.value.charAt(i)!='_' && text.value.charAt(i)!='-' && text.value.charAt(i)!='@')";
        var var4="(text.value.charAt(i)!='.' && text.value.charAt(i)!=',' && text.value.charAt(i)!='#')"; 
        //Estos son los filtros
        if(tipo=='numerico' && eval(var1))
            band=true;
        if(tipo=='alfabetico' && eval(var2) && eval(varacento) && eval(varpunto))
            band=true;
        if(tipo=='alfanumerico' && eval(var1) && eval(var2))
            band=true;
        if(tipo=='email' && eval(var1) && eval(var2) && eval(var3))
            band=true;
        if(tipo=='direccion' && eval(var1) && eval(var2) && eval(varacento) && eval(var4))
            band=true;
        //Aqui entra si el dato es invalido    
        if(band){
            cad += text.value.charAt(i)+" "; //Concatenación de caracteres especiales no validos 
            cValido=false;
        }

    }
    //Aqui despliega los caracteres invalidos en el dato que se intento capturar
    if(!cValido){
        //ALERTAGENERAL("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
        text.value="";
        text.focus();
        return false;
    }
    return true;
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}


function validacion(forma){
 var band=true;
    if(forma.metId4e.value=="" && forma.dmtId4e.value=="-1"  && forma.mbrId4e.value=="-1" && forma.mtypId4e.value=="-1" && forma.estatus4e.value=="-1"){
       ALERTAGENERAL('Debe de especificar al menos un parámetro de búsqueda');
       band=false;
    }
    return band;
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){
      if(validacion(forma)){
        fBtnSubmit(forma,'find');
      }else{
        event.keyCode = "17";
      }
      return false
    }
    return true
}

