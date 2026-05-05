function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}
var cuenta="";
function fllave(radio){
    cuenta="";
    for(var i=0;i<radio.value.length;i++)
        if(radio.value.charAt(i)>='0' && radio.value.charAt(i)<='9')
            cuenta += radio.value.charAt(i);
}

function fcuenta(){
    return cuenta;
}

function fvalidaCamposFilter(forma){
    var cad="";
    var band=true;
    var fieldsNulls;
    fieldsNulls = fValidFields1(forma);
    if (fieldsNulls == true){    
        //if(!fvalidarCaracter(forma.clnName, 'alfabetico')){band=false; cad += "Nombre (Debe ser alfabético)\n\n";}
        //if(!fvalidarCaracter(forma.clnApPat, 'alfabetico')){band=false; cad += "Apellido Paterno (Debe ser alfabético)\n\n";}
        //if(!fvalidarCaracter(forma.clnApMat, 'alfabetico')){band=false; cad += "Apellido Materno (Debe ser alfabético)\n\n";}
        if(!fvalidarCaracter(forma.clnRFC, 'alfanumerico')){band=false; cad += "RFC (Debe ser alfanumerico)\n\n";}
        if(!fvalidarCaracter(forma.clnCURP, 'alfanumerico')){band=false; cad += "CURP (Debe ser alfanumerico)\n\n";}    
        if(!fvalidarCaracter(forma.clnDirFis, 'direccion')){band=false; cad += "Dirección (Debe ser alfabético)\n\n";}
        if(!fvalidarCaracter(forma.clnEMail, 'email')){band=false; cad += "Email (Debe ser alfanumérico)\n\n";}
        if(!fvalidarCaracter(forma.clnTel, 'Stringnumerico')){band=false; cad += "Teléfono (Debe ser numérico)\n\n";}
        if(!fvalidarCaracter(forma.clnTel2, 'Stringnumerico')){band=false; cad += "Teléfono 2 (Debe ser numérico)\n\n";}
        if(!fvalidarCaracter(forma.clnTelCel, 'Stringnumerico')){band=false; cad += "Celular (Debe ser numérico)\n\n";}
        //if(!fvalidarCaracter(forma.lotLocationNum, 'numerico')){band=false; cad += "Loc. Número (Debe ser numérico)\n\n";}
        if(!fvalidarCaracter(forma.lotStreet, 'alfanumerico')){band=false; cad += "Loc. Calle (Debe ser alfanumérico)\n\n";}
        if(!fvalidarCaracter(forma.lotStreetNum, 'numerico')){band=false; cad += "Numero Exterior (Debe ser numérico)\n\n";}
        if(!fvalidarCaracter(forma.lotZipCode, 'Stringnumerico')){band=false; cad += "Zip Code (Debe ser numérico)\n\n";}
        //if(!fvalidarCaracter(forma.lotMeter, 'numerico')){band=false; cad += "Medidor (Debe ser numérico)\n\n";}
        if(!fvalidarCaracter(forma.manzanalupacuenta, 'numerico')){band=false; cad += "Manzana (Debe ser numérico)\n\n";}
        if(!fvalidarCaracter(forma.lotelupacuenta, 'numerico')){band=false; cad += "Lote (Debe ser numérico)\n\n";}
        if(!fvalidarCaracter(forma.fraccionlupacuenta, 'numerico')){band=false; cad += "Fracción (Debe ser numérico)\n\n";}
        
        if(!band){
            alert("Verifique los siguientes campos:\n\n"+cad);
        }
        else{
            forma.botBuscar.disabled=true;
            /*forma.imgBuscar.src="img/botonejecutar3.gif";
            forma.imgBuscar.alt="";*/
            fBtnSubmit(forma,'find');
        }
    }else{
        alert("Debe de especificar al menos un parámetro de búsqueda");
    }
}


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
        if(tipo=='Stringnumerico' && eval(var1))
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
        //alert("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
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

function fcambiaActivo(boton){
    if(cuenta!="")
        return true;
    else
        return false;
}


//Esta funcion verifica que todos los elementos tipo texto no esten vacios
//en caso de que algun elemento no este vacio regresa true
function fValidFields1(forma){
	var bFlag = false;
        var elems = forma.elements;
        var noSelects = 0;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'text') {
			if(elems[i].value != ""  ){
				bFlag = true;
				break;
			}
                }
                if(elems[i].type == 'select-one'){
                    noSelects=noSelects+1;
                    if(noSelects <=2 ){
                        if(elems[i].value != -1 ){
				bFlag = true;
				break;
			}
                    }
		}
	}
    return bFlag;
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fvalidaCamposFilter(forma);
    return false
    }
     return true  
}