function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}


function fvalidaCamposInsert(forma){
    return true;
}

function fvalidarFecha(text) {
    if(text.value=="")
        return true;
    dia="";
    mes="";
    ano="";
    cad="";
    var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
    cValido=true;
    if(text.value.length!=10)
        cValido=false;
    for(var i=0;i<text.value.length && cValido;i++){// El for recorre el contenido de la cadena caracter por caracter
        if(((i>=0 && i<=1) || (i>=3 && i<=4) || (i>=6 && i<=9)) && (text.value.charAt(i)<'0' || text.value.charAt(i)>'9'))
            cValido=false;
        if((i==2 || i==5) && text.value.charAt(i)!='/')
            cValido=false;  
    }
    for(var i=0;i<text.value.length && cValido;i++){
        if(i>=0 && i<=1)
            dia += text.value.charAt(i);
        if(i>=3 && i<=4)
            mes += text.value.charAt(i);
        if(i>=6 && i<=9)
            ano += text.value.charAt(i); 
    }
    if(cValido){
        switch(mes){
            case "01":
            case "03":
            case "05":
            case "07":
            case "08":
            case "10":
            case "12":  if(dia>31){
                            cad+="El mes no tiene mas de 31 días\n\n";
                            cValido=false;
                        }
                        break;
            case "04":
            case "06":
            case "09":
            case "11":  if(dia>30){
                            cad+="El mes no tiene mas de 30 días\n\n";
                            cValido=false;
                        }
                        break;
            case "02":  if(dia>29){
                            cad+="El mes no tiene mas de 28 días\n\n";
                            cValido=false;
                        }
                        break;
            default:    cad+="El mes no existe\n\n";
                        cValido=false; break;
        }/*
        today = new Date();
        if( (ano < today.getFullYear()) && cValido){
            cValido=false;
            cad+="El año es inválido\n\n";
        }*/
        if (cValido && (!((ano % 4 == 0) && ((ano % 100 != 0) || (ano % 400 == 0)))) && dia==29 && mes==02){
            cad+="El año no es bisiesto\n\n";
            cValido=false;
        }
        if(!cValido){
            alert(cad + text.value + " es una fecha no válida");    
            text.focus();
            return false;
        }
    }
    if(!cValido){
        alert(text.value + " es una fecha no válida\n\n Intente con el formato:\n\n dd/mm/aaaa");    
       
        text.focus();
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
        return false;
    }
    return true;
}

function fvalidaCamposEdit(forma){
    var cad="";
    var band=true;
    if( (forma.inseIfeFolio4e.value=="") || !fvalidarCaracter(forma.inseIfeFolio4e, 'numerico')){band=false; cad += "*Folio de IFE (Debe ser numérico)\n\n";}
	if(forma.inseIfeFolio4e.value.length!=18){band=false; cad += "*Folio de IFE debe ser de 18 numeros\n\n";}
    if( (forma.inseInsenFolio4e.value=="" ) /*|| !fvalidarCaracter(forma.inseInsenFolio4e, 'numerico')*/){band=false; cad += "*Folio de INSEN (Debe ser numérico)\n\n";}
    if( (forma.inseExpireDate4e.value=="") || !fvalidarFecha(forma.inseExpireDate4e)){band=false; cad += "*Fecha de Vencimiento (Debe ser fecha)\n\n";}
    var dia = "";
    var mes= "";
    var ano= "";

    for(var i=0;i<forma.inseVerificationDate4e.value.length && band;i++){
        if(i>=0 && i<=1)
            dia += forma.inseVerificationDate4e.value.charAt(i);
        if(i>=3 && i<=4)
            mes += forma.inseVerificationDate4e.value.charAt(i);
        if(i>=6 && i<=9)
            ano += forma.inseVerificationDate4e.value.charAt(i); 
    }
    var fecha1 = new Date(ano,mes,dia);
    
    dia = "";
    mes= "";
    ano= "";
    
    for(var i=0;i<forma.inseExpireDate4e.value.length && band;i++){
        if(i>=0 && i<=1)
            dia += forma.inseExpireDate4e.value.charAt(i);
        if(i>=3 && i<=4)
            mes += forma.inseExpireDate4e.value.charAt(i);
        if(i>=6 && i<=9)
            ano += forma.inseExpireDate4e.value.charAt(i); 
    }
    var fecha2 = new Date(ano,mes,dia)

    if(fecha2 <= fecha1){
        cad += "*Fecha de Vencimiento debe ser mayor a Fecha de Verificación)\n\n"; 
        band=false;
    }
    
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}

function fvalidaCampos(forma){
    var cad="";
    var band=true;
    if(!fvalidarCaracter(forma.accId, 'numerico')){band=false; cad += "*Numero de Cuenta (Debe ser numérico)\n\n";}
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}

function fBtnEncuentraCuenta(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","find");
    addNewField(forma,"actionRet","catinsen.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraCuentaEdit(forma){
    forma.accId4e.value="";
    addNewField(forma,"fieldRet","accId4e");
    addNewField(forma,"axnRet","self.view");
    addNewField(forma,"actionRet","catinsen.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function onEnter2(forma){
	// accId4e!=true   ¿para que es esto?
	if(forma.accId.value=="" || fvalNumericInt(forma.accId)!=true){
		alert("El dato tiene que ser numérico");
	}else {
		fBtnBusqueda(forma);
	}
}

function onEnter(event,forma,control){
    if(obtenTecla(event)=='13'){
        if(control=="accId4e" && forma.accId4e.value!=""){
            if(fvalNumericInt(forma.accId4e)!=true){
				alert("El dato tiene que ser numérico");
			}else{
				fBtnSubmit(forma,'findAccount');
			}
        }
		return false;
    }
}

function fBtnAgregarSelf(forma){
	if(!fvalidaCamposEdit(forma))
		return false;
	forma.axn.value = 'self.insert';
	forma.target = '_self';
	forma.submit();
}

function fBtnActualizarSelf(forma){
    if(!fvalidaCamposEdit(forma))
        return false;
    forma.axn.value = 'self.update';
    forma.target = '_self';
    forma.submit();
    return true;
}

function fBtnAlta(forma){
    forma.accId.value="";
    forma.inseInsenFolio.value="";
    forma.inseIfeFolio.value="";
    forma.buscaActualizado.value=" ";
    fBtnMostrarSelf(forma);
}

function fBtnCancelar(forma){
    forma.axn.value='find';
    forma.accId4e.value="";
    forma.submit();
}

function fBtnEditarVista(forma){
    forma.axn.value='find.view'
    forma.submit();
}

function fBtnEditarSelf(forma){
    if(forma.accId4e.value == "")
    {
        alert("Imposible Editar\n\nDebe Ingresar un Numero de Cuenta");
        return false;
    }
    forma.axn.value = 'self.edit';
    forma.target='_self';
    forma.submit();          
}

function fBtnBusqueda( forma ) {
    if(!fvalidaCampos(forma))
        return false;
    if(forma.buscaActualizado.value == 'S' || forma.buscaActualizado.value == 'N' ) {
        forma.axn.value = 'find.Actualizado';
        forma.target='_self';
        forma.submit(); 
    }
    else{
         fBtnSubmit(forma,'find'); 
    }
}

function fBtnEditar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 0){
		 fBtnAlta(forma);
	}
	if(iFlag == 1){  
            fBtnEditarVista(forma);
	}
        if(iFlag > 1){  
            alert("Seleccione solamente un registro.");
	}
}

function fBtnAhorradores(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
        if(iFlag == 0){
         //  fBtnOtrosCargos(forma);
		  addNewField(forma,"axnRetOtrosCargos","");
		  addNewField(forma,"actionRetOtrosCargos","catinsen.do");
		  forma.action='otroscargos.do?axn=findAccount';
		  forma.axn.value='';
		  forma.submit();
        }
	if(iFlag == 1){  
		  forma.action='otroscargos.do?axn=findAccount&accId='+fcuenta()+'&axnRetOtrosCargos='+''+'&actionRetOtrosCargos=catinsen.do';
		  forma.axn.value='';
		  forma.submit();
	}
        if(iFlag > 1){  
            alert("Seleccione solamente un registro.");
	}
}

var cuenta="";

function fllave(cb){
    cuenta="";
    for(var i=0;i<cb.value.length;i++)
        if(cb.value.charAt(i)>='0' && cb.value.charAt(i)<='9')
            cuenta += cb.value.charAt(i);
}

function fcuenta(){
    return cuenta;
}

function fBtnEditarDis(forma){
    forma.btnEditar.disabled = 'true';
    forma.imgEditar.src = forma.imgEditar.src.replace(/1.gif/,'3.gif');
}

function fBtnGuardarDis(forma){
    forma.btnGuardar.disabled = 'true';
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/1.gif/,'3.gif');
}

function fLimpiarFecha(forma,dato){
	document.getElementById(dato).value="";
}

function submitUser(event, forma){
    if(obtenTecla(event)==13){ 
        onEnter2(forma);
    }else{
		return true;
	}
	return false;
}
