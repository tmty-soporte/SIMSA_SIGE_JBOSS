function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnFolioCuenta(forma,axn,val){
 if('axnCuenta' == axn){
if(this.fvalBuscar){
			if(fvalBuscar(forma)){
                                forma.actionRet="inspections.do";
                                forma.fieldRet="accId";
				forma.axn.value = axn;
				forma.submit();
			}
		}else{
			alert('no manches!!! no has terminado!!!???... te falta definir la funcion fvalBuscar!!!');
		}
	}else if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = axn;
			forma.submit();
		}
	}else{
		alert('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
	}
}

function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.anmEquiv4e.value=="" || !fvalidarCaracter(forma.anmEquiv4e, 'alfabetico')){band=false; cad += "*Abreviación (Debe ser alfabetico)\n\n";}
    if(forma.anmDescription4e.value=="" || !fvalidarCaracter(forma.anmDescription4e, 'alfabetico')){band=false; cad += "*Descripción (Debe ser alfabetico)\n\n";}
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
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
        var var2="(text.value.charAt(i)<'a' || text.value.charAt(i)>'z') && (text.value.charAt(i)<'A' || text.value.charAt(i)>'Z') && (text.value.charAt(i)!='ñ' && (text.value.charAt(i)!='Ñ') && (text.value.charAt(i)!=' '))";
        var varpunto="(text.value.charAt(i)!='.')";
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
            //cad += text.value.charAt(i)+" "; //Concatenación de caracteres especiales no validos 
            cValido=false;
        }
    }
    //Aqui despliega los caracteres invalidos en el dato que se intento capturar
    if(!cValido){
        //alert("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
       // text.value="";
        //text.focus();
        return false;
    }
    return true;
}

//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}