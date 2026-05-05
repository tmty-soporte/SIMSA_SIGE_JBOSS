function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fOpenWinS(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
	vent = window.open('','_detail','scrollbars=yes,toolbar=no,width=580,height=520');
	return vent;
}


function fBtnCancelar(forma){
         forma.axn.value='find';
         forma.submit();
}

function fTrim(str){
	return str.replace(/^\s\s*/, '').replace(/\s\s*$/, '');
}
/*
function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    
    forma.rdrId4e.value = fTrim(forma.rdrId4e.value)
    if(forma.rdrId4e.value==""|| !fvalidarCaracter(forma.rdrId4e,'numerico')){band=false; cad += "La Colonia        (Debe ser Numerico)\n\n"};
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
       return false;
    } 
     fBtnSend(forma);
 }*/


//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES
function fvalidarCaracter(text, tipo) {
    var cValido=true;
    var cad="";
    var numpunto=0;
   
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        var var2="(text.value.charAt(i)<'a' || text.value.charAt(i)>'z') && (text.value.charAt(i)<'A' || text.value.charAt(i)>'Z') && (text.value.charAt(i)!='ñ' && (text.value.charAt(i)!='Ñ') && (text.value.charAt(i)!=' '))";
        var varpunto="(text.value.charAt(i)!='.')";
        var varacento="(text.value.charAt(i)!='á' && text.value.charAt(i)!='é' && text.value.charAt(i)!='í' && text.value.charAt(i)!='ó' && text.value.charAt(i)!='ú')";
        var var3="(text.value.charAt(i)!='.' && text.value.charAt(i)!='_' && text.value.charAt(i)!='-' && text.value.charAt(i)!='@')";
        var var4="(text.value.charAt(i)!='.' && text.value.charAt(i)!=',' && text.value.charAt(i)!='#')"; 
        var var5="(text.value.charAt(i)!='#')";
        var var5="(text.value.charAt(i)!=' ')";
        //Estos son los filtros
        if(tipo=='numerico' && eval(var1))
            band=true;
        if(tipo=='alfabetico' && eval(var2) && eval(varacento) && eval(varpunto) && !eval(var5))
            band=true;
        if(tipo=='alfanumerico' && eval(var1) && eval(var2))
            band=true;
        if(tipo=='email' && eval(var1) && eval(var2) && eval(var3))
            band=true;
        if(tipo=='direccion' && eval(var1) && eval(var2) && eval(varacento) && eval(var4))
            band=true;
        if(tipo=='diametro' && eval(var1) && eval(var2) && eval(var5))
            band=true;
        if(tipo=='flotante'){
            if(!eval(varpunto)){
                numpunto++;
                if(numpunto>1)
                    band=true;
            }
            if(eval(var1) && eval(varpunto))
                band=true
            if(i+1 == text.value.length){
                if(text.value.charAt(i)=='.')
                    band=true;
            }
        }
        //Aqui entra si el dato es invalido    
        if(band){
            cad += text.value.charAt(i)+" "; //Concatenación de caracteres especiales no validos 
            cValido=false;
        }

    }
    //Aqui despliega los caracteres invalidos en el dato que se intento capturar
    if(!cValido){
       // alert("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
       // text.value="";
      //  text.focus();
        return false;
    }
    return true;
}

//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      submitNow(forma,'findReaders');
    }
}
function submitNow(forma, axn){
    var band = true;
    if(!fvalidarCaracter(forma.rdrId,'numerico')){
     band=false; 
    }
    if(!band){
        alert("El campo Id debe ser Númerico");
    }else{ 
        fBtnSubmit(forma,axn);
    }
}

function fvalidaCamposUpdate(forma){
    if (forma.axn.value != "update")
    	forma.axn.value="insertReaders";
    fBtnSend(forma);
 }
 
function fBtnBorrar(forma){
         var bFlag = false;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
        var aut = confirm("Desea que se eliminen los datos.");		
		if(aut){
			forma.axn.value = 'deleteM';
			forma.submit();	
                        forma.axn.value='deleteReaders';
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
        if(forma.axn.value=='deleteReaders'){
        forma.submit();}
}

function fBtnSend(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.target = window.opener.name = "_winMain";
			forma.submit();
			window.close();
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}