function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    //if(forma.dmtDescription4e.value=="" || !fvalidarCaracter(forma.dmtDescription4e, 'diametro')){band=false; cad += "*Descripción (Debe ser alfanumerico)\n\n";}
	forma.dmtDescription4e.value=fTrim(forma.dmtDescription4e.value);
	if(forma.dmtDescription4e.value==""){band=false;cad+="*Descripcion (No debe ser vacio)\n\n";}
	if(forma.dmtDes24e.value==""){band=false;cad+="*Desc2 (No debe ser vacío)\n\n";}
        if(forma.dmtValue4e.value==""){band=false;cad+="*Valor (No debe ser vacío)\n\n";}
        if(fvalidarCaracter(forma.dmtValue4e,'flotante')!=true){band=false;cad+="*Valor (Debe ser numérico)\n\n";}
	
    var value = forma.dmtValue4e.value
        valor=value.split(".")
        if(valor[0].length>6){band=false;cad+="*Valor (No deben ser mas de seis números enteros)\n\n";}
        
        else{
            
            forma.dmtValue4e.value=value
        }
        
        
        if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }	

    //if(forma.dmtDes24e.value=="" || !fvalidarCaracter(forma.dmtDes24e, 'alfanumerico')){band=false; cad += "*Descripción 2 (Debe ser alfanumerico)\n\n";}
    //if(forma.dmtDes34e.value=="" || !fvalidarCaracter(forma.dmtDes34e, 'diametro')){band=false; cad += "*Descripción 3 (Debe ser alfanumerico)\n\n";}
    //if(!band){
      //  alert("Verifique los siguientes campos:\n\n"+cad);
        //return false;
    //}
    //return true;
	return true;
}

//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES2
/*function fvalidarCaracter(text, tipo) {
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
        var var5="(text.value.charAt(i)!='\"')";
        var var6="(text.value.charAt(i)!='½' && text.value.charAt(i)!='¼' && text.value.charAt(i)!='¾')";
        //Estos son los filtros
        if(tipo=='numerico' && eval(var1))
            band=true;
        if(tipo=='alfabetico' && eval(var2) && eval(varacento) && eval(varpunto))
            band=true;
        if(tipo=='alfanumerico' && eval(var1) && eval(var2))
            band=true;
        if(tipo=='email' && eval(var1) && eval(var2) && eval(var3))
            band=true;
        if(tipo=='diametro' && eval(var1) && eval(var2) && eval(var5) && eval(var6))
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
}*/


//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}