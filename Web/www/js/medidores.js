function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fllenaCeros(texto){
    var cad="";
    for (var i = 0; i < 15 - texto.value.length; i++)
        cad +="0";
    cad += texto.value;
    texto.value = cad;
}
function limpiafecha(forma){
    forma.metInvoiceDate4e.value="";
}
function fvalidaCampos(forma, tipo){
    var cad="";
    var band=true;
    if( (forma.metPO4e.value=="" && tipo=='inserta') || !fvalidarCaracter(forma.metPO4e, 'numerico')){band=false; cad += "*Número de Orden (Debe ser numérico)\n\n";}
    if( (forma.metInvoice4e.value=="" && tipo=='inserta') || !fvalidarCaracter(forma.metInvoice4e, 'alfanumerico')){band=false; cad += "*Número de Factura (Debe ser alfanumérico)\n\n";}
    if( (forma.metInvoiceDate4e.value=="" && tipo=='inserta') || !fvalidarFecha(forma.metInvoiceDate4e)){band=false; cad += "*Fecha de Factura (Debe ser fecha)\n\n";}
    if( (forma.inicialId.value=="" && tipo=='inserta') || !fvalidarCaracter(forma.inicialId, 'numerico')){band=false; cad += "*Serie de Medidor inicial (Debe ser numerico)\n\n";}
    if (!fvalidarCaracter(forma.finalId, 'numerico')){band=false; cad += "*Serie de Medidor final (Debe ser numérico)\n\n";}
    if(forma.dmtId4e.value=="-1" && tipo=='inserta'){band=false; cad += "*Diámetro (Debe elegir una opción)\n\n";}
    if(forma.mtypId4e.value=="-1" && tipo=='inserta'){band=false; cad += "*Tipo (Debe elegir una opción)\n\n";}
    if(forma.mbrId4e.value=="-1" && tipo=='inserta'){band=false; cad += "*Marca (Debe elegir una opción)\n\n";}
    if (!fvalidarCaracter(forma.maxTope, 'numerico') || (tipo=='inserta' && forma.maxTope.value=="")){band=false; cad += "*Tope Máximo (Debe ser numérico)\n\n";}
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    if( forma.finalId.value!="" ){
        var iniId = parseInt(forma.inicialId.value,10);
        var finId = parseInt(forma.finalId.value,10);
        if(forma.inicialId.value == "")
            band = false;
        if( parseInt(iniId) > parseInt(finId)  )
            band = false;
        if( forma.inicialId.value.length > forma.finalId.value.length )  
            band = false;
        if(!band){    
            ALERTAGENERAL("Verifique los siguientes datos:\n\nEl N° Serie de medidor inicial debe ser menor al N° Serie de medidor final");
            return false;
        }
    }/*
    if(forma.inicialId.value!="")
        fllenaCeros(forma.inicialId);
    if(forma.finalId.value!="")
        fllenaCeros(forma.finalId);*/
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
        //ALERTAGENERAL("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
       // text.value="";
        //text.focus();
        return false;
    }
    return true;
}

function fBtnSend(forma){
	if(this.fValida){
		if(fValida(forma)){
			//forma.target = window.opener.name = "_winMain";
			forma.submit();
		}
	}else{
		ALERTAGENERAL('Aún no has terminado... te falta definir la funcion fValida!!!');
	}
}

function fBtnGuardarCapturas(forma){
        var aut = confirm("Desea guardar los datos capturados.\n\nSe guardarán todos los datos que han sido capturados.");		
        if(aut){
            forma.axn.value = 'guardar.capturas';
            forma.submit();
            forma.target = '_self';
            return true;
        }
        else{
            fActivar(forma);
            return false;
        }
}

function fBtnInsertarMasivo(forma){
	forma.axn.value = 'insertar.masivo';
	forma.submit();
	forma.target = '_self';
}
/*
function fBtnBorrarCapturas(forma){
	forma.axn.value = 'borrar.capturas';
	forma.submit();
	forma.target = '_self';
}*/

function fBtnBuscar(forma){
        if(forma.inicialId.value.length == forma.finalId.value.length || (forma.inicialId.value.length != forma.finalId.value.length && forma.finalId.value.length == "") )
            forma.axn.value = 'find';
        else
            forma.axn.value = 'buscar.masivo'
	forma.submit();
	forma.target = '_self';
}

function fBtnBorrarCapturas(forma){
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
			forma.axn.value = 'borrar.capturas';
			forma.submit();	
                        forma.target = '_self';
                        return true;
		}else{
                    fActivar(forma);
                    return false;
                }
	}else{
		ALERTAGENERAL("Seleccione uno o mas registros.");
                fActivar(forma);
                return false;
	}
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}


//Funcion no reconocida por Miguel Aguilar
function fBtnEncuentraMedidorM(forma){
        forma.inicialId.value="";
        forma.mbrId4e.value=-1;
        forma.dmtId4e.value=-1;
        addNewField(forma,"fieldRetMetId","inicialId");
        addNewField(forma,"fieldRetMbrId","finalId");
        addNewField(forma,"axnRet","trae.medidor");
        addNewField(forma,"actionRet","medidores.do");
        forma.action='metLookUp.do';
        forma.axn.value='';
        forma.submit();
}   

function fActivar(forma){
    forma.btnPlay.disabled=false;
    forma.btnAnade.disabled=false;
    forma.btnBorrar.disabled=false;
    forma.btnGuardar.disabled=false;
    forma.imgPlay.src = forma.imgPlay.src.replace(/4.gif/,'1.gif');
    forma.imgAnade.src = forma.imgAnade.src.replace(/3.gif/,'1.gif');
    forma.imgBorrar.src = forma.imgBorrar.src.replace(/3.gif/,'1.gif');
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/3.gif/,'1.gif');
}

function fInactivar(forma){
    forma.btnPlay.disabled="true";
    forma.btnAnade.disabled="true";
    forma.btnBorrar.disabled="true";
    forma.btnGuardar.disabled="true";    
    /*forma.imgPlay.src = forma.imgPlay.src.replace(/1.gif/,'3.gif');
    forma.imgPlay.src = forma.imgPlay.src.replace(/2.gif/,'3.gif');
    forma.imgAnade.src = forma.imgAnade.src.replace(/1.gif/,'3.gif');
    forma.imgAnade.src = forma.imgAnade.src.replace(/2.gif/,'3.gif');
    forma.imgBorrar.src = forma.imgBorrar.src.replace(/1.gif/,'3.gif');
    forma.imgBorrar.src = forma.imgBorrar.src.replace(/2.gif/,'3.gif');
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/1.gif/,'3.gif');
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/2.gif/,'3.gif');*/
    return false;
}

function fInactivarDuplicado(forma){
    forma.btnBorrar.disabled="true";
    forma.btnGuardar.disabled="true";    
    /*forma.imgBorrar.src = forma.imgBorrar.src.replace(/1.gif/,'3.gif');
    forma.imgBorrar.src = forma.imgBorrar.src.replace(/2.gif/,'3.gif');
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/1.gif/,'3.gif');
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/2.gif/,'3.gif');*/
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        if(fvalidaCampos(forma,'busqueda')){ fInactivar(forma); fBtnBuscar(forma);}
        return false
    }
    return true
}
function fLimpiarFecha(forma){

forma.metInvoiceDate4e.value="";
}