function fBtnEncuentraCuenta(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","validateAccount");
    addNewField(forma,"actionRet","cancelarCuenta.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fvalBuscar(forma){
    return true;
}

function fBtnConsumo(forma){
    if(forma.consumo.value != ""){
       if (fvalidarCaracter(forma.consumo,'flotante')){
                forma.axn.value='findConsumo';
                forma.submit();
       }
    }
}

function fBtnCancelAcc(forma,cliente){
    var band = true;
    var cad = "";
    if(!forma.precioMedidor.disabled){
        if(forma.precioMedidor.value == "SIN PRECIO"){
            band=false;
            cad+="Si el cliente no ha entregado el medidor se debe cobrar su precio\n\n"+
            "*El medidor no tiene un precio asignado\n(Comuníquese al Departamento de Sistemas Por Favor)";
        }
    }
    if(!band){
        alert(cad);
        return false;
    }
    var aut = confirm("¿Esta seguro que desea cancelar esta cuenta?");
    if(aut){
        if(!forma.cbId.checked /* forma.precioMedidor.disabled */){
           forma.precioMedidor.value = '0';
        }else{
           forma.precioMedidor.value = '1';
        }
        forma.clnId.value = cliente;
        forma.axn.value = 'cancelAccount';
        forma.submit();		
    }else{
        return false;
    }
    return false;
}

function fBtnBuscarAcc(forma){
    if(forma.accId.value != ""){
        if (fvalidaCampos(forma.accId)){
            forma.axn.value = 'validateAccount';
            forma.submit();
        }
    }
}



function fvalidaCampos(text) {
    var cValido=true;
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        if(eval(var1))
            band=true;       
        if(band){
            cValido=false;
        }
    }
    if(!cValido){
        alert("El dato a buscar debe ser un número entero");
        text.focus();
        return false;
    }
    return true;
}

function fBtnMd(forma){
        if(forma.cbId.checked){
            forma.precioMedidor.disabled=true;
        }else{
            forma.precioMedidor.disabled=false;
        }
        if(forma.totalConceptos != undefined && forma.total != undefined)
            sumaTotal(forma);
}

function fDeshabilita(forma){
    if(obtenTecla(event) != 13 ){
        if(forma.consumo != undefined){
            forma.consumo.disabled = true;
        }
        if(forma.botonGuardar != undefined && forma.imgBtn != undefined){
            forma.botonGuardar.disabled=true;
            forma.imgBtn.src="img/botonguardar3.gif";
            forma.imgBtn.alt="";
        }
    }  
}

function sumaTotal(forma){
    var precioMedidor = 0;
    var totalConceptos = parseFloat(forma.totalConceptos.value.split("$ ")[1]);
    if(!forma.precioMedidor.disabled && forma.precioMedidor.value != 'SIN PRECIO')
          precioMedidor = parseFloat(forma.precioMedidor.value.split("$ ")[1]);
    forma.total.value = '$ '+Math.round(parseFloat( precioMedidor + totalConceptos)*100)/100;
    //forma.total.value = '$ '+ ( precioMedidor + totalConceptos);
}


function submitUser(event, forma){
    if(obtenTecla(event) == 13){
        fBtnBuscarAcc(forma);
        return false;
    }
    return true;
}

function submitUserConsumo(event, forma){
    if(obtenTecla(event) == 13){
        fBtnConsumo(forma);
        return false;
    }
    return true;
}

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
            cValido=false;
        }
    }
    //Aqui despliega los caracteres invalidos en el dato que se intento capturar
    if(!cValido){
        //alert("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
        return false;
    }
    return true;
}