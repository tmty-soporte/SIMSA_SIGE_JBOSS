function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function removeSpaces(sTmp){
    var res = new String(sTmp).split(" ");
    var sRet = '';
    for(var i = 0; i < res.length; i++){
        if(!(res[i] == '')){
            sRet += res[i] + ' ';
        }
    }
    return sRet.substring(0,sRet.length-1);
}
function fBtnAsignar(forma){
var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){   
                fOpenWinS();
		forma.target = '_detail';
		forma.axn.value = 'asignar.popup';
		forma.submit();
		forma.target = '_self';
                }else{  
		alert("Seleccione solamente un registro.");
	}
	return false;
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


var rznId = "";
function fllave(combo){
    rznId="";
    for(var i=0;i<combo.value.length;i++){
        if(combo.value.charAt(i)>='0' && combo.value.charAt(i)<='9')
                rznId += combo.value.charAt(i);
    }
}

function frznId(){
    return rznId;
}
function fBtnAsignasxs(forma){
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
			forma.axn.value = 'guardar.asignacion';
			forma.submit();		
		
	}else{
		alert("Seleccione uno o mas registros.");
	}
	return false;
}

function fBtnCancelar(forma){
         forma.axn.value='find';
         forma.submit();
}

function fTrim(str){
	return str.replace(/^\s\s*/, '').replace(/\s\s*$/, '');
}

function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    
    forma.rznCardinal4e.value = fTrim(forma.rznCardinal4e.value)
    forma.rznName4e.value     = fTrim(forma.rznName4e.value)
    forma.rznZipCode4e.value  = fTrim(forma.rznZipCode4e.value)
    
    if(forma.rznName4e.value==""){band=false; cad += "Colonia (Debe ser alfabético)\n\n"}
    if(!fvalidarCaracter(forma.rznCardinal4e,'alfabetico')){band=false; cad += "Carinalidad (Debe ser alfabético)\n\n"}
    if(forma.rznZipCode4e.value==""  || !fvalidarCaracter(forma.rznZipCode4e, 'numerico'    )){band=false; cad += "Código Postal (Debe ser numerico)  \n\n"}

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
        if(!bFlag){
            band=false; cad += "Seleccione al menos un Subsistema - Sector  \n\n"
        }
        
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
       return false;
    } 
    if(forma.axn.value == 'update'){
        forma.axn.value = 'updateColonia';
    }
    if(forma.axn.value == 'insert'){
        forma.axn.value = 'insertColonia';
    }
    forma.rznName4e.value = removeSpaces(forma.rznName4e.value);
     fBtnSend(forma);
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

function submitUser(event, forma){
    if(event.keyCode == "13"){ 
        fBtnSubmit(forma,'find');
    }
}
function fBtnAgregar(forma){
	fOpenWinS();
	forma.target = '_detail';
	forma.axn.value = 'agregaColonia';
	forma.submit();
	forma.target = '_self';
}
function fBtnEditar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		fOpenWin();
		forma.target = '_detail';
		forma.axn.value = 'editaColonia';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
}