function fvalBuscar(forma){
  return true;
}
function fValida(forma){
	return true;
}
function fOpenWinSerie(){
	try{
		if (vent != null) vent.close();
	}catch(e){
	}
	vent = window.open('','_detail','scrollbars=yes,toolbar=no,width=400,height=650');
	return vent;
}
var sfId = "";
function fllave(combo){
    sfId="";
    for(var i=0;i<combo.value.length;i++){
        if(combo.value.charAt(i)>='0' && combo.value.charAt(i)<='9')
            sfId += combo.value.charAt(i);
    }
}

function frznId(){
    return sfId;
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
    forma.sfNomSerie4e.value     = fTrim(forma.sfNomSerie4e.value);
    forma.sfIniFolio4e.value     = fTrim(forma.sfIniFolio4e.value);
    forma.sfFinFolio4e.value     = fTrim(forma.sfFinFolio4e.value);
    forma.sfAñoAprobacion4e.value= fTrim(forma.sfAñoAprobacion4e.value);
    forma.sfNumAprobacion4e.value= fTrim(forma.sfNumAprobacion4e.value);
    forma.sfNumCertificado4e.value= fTrim(forma.sfNumCertificado4e.value);  
    forma.sfPwdKey4e.value           = fTrim(forma.sfPwdKey4e.value);

    
    if(forma.sfNomSerie4e.value==""){band=false; cad += "Nombre de Serie (Debe ser alfabético)\n\n"}
    if(forma.sfFinFolio4e.value==""  || !fvalidarCaracter(forma.sfFinFolio4e, 'numerico'    )){
        band=false; 
        cad += "Fin del Folio (Debe ser numerico)\n\n";  
    }
    if(forma.sfIniFolio4e.value==""  || !fvalidarCaracter(forma.sfIniFolio4e, 'numerico')) {
        band=false; 
        cad += "Inicio del Folio (Debe ser numerico) \n\n"
    }else {
        
        if (forma.sfIniFolio4e.value == 0){
            band=false; 
            cad += "Inicio del Folio deve de ser mayor a 0 \n\n";
        }else if(parseInt(forma.sfIniFolio4e.value) > parseInt(forma.sfFinFolio4e.value)){
           band=false; 
           cad += "Inicio del Folio deve de ser menor a Fin de Folio.\n\n";
       }
   }
   if(forma.sfAñoAprobacion4e.value==""  || !fvalidarCaracter(forma.sfAñoAprobacion4e, 'numerico'    )){band=false; cad += "Año de Aprobacion (Debe ser numerico)  \n\n"}
   if(forma.sfNumAprobacion4e.value==""  || !fvalidarCaracter(forma.sfNumAprobacion4e, 'numerico'    )){band=false; cad += "Numero de Aprobacion(Debe ser numerico)  \n\n"}
   if(forma.sfNumCertificado4e.value==""  || !fvalidarCaracter(forma.sfNumCertificado4e, 'numerico'    )){band=false; cad += "Numero de Certificado(Debe ser numerico)  \n\n"}        
   if(forma.sfPathKey4e.value==""){band=false; cad += "Ubicacion de la llave no deve de estar vacio\n\n"}
   if(forma.sfPathCert4e.value==""){band=false; cad += "Ubicacion del certificado no debe de estar vacio\n\n"}
   if(!band){
    alert("Verifique los siguientes campos:\n\n"+cad);
    return false;
} 
if(forma.axn.value == 'update'){
    if (forma.sfEstatus4e.value=="INACTIVO"){
        var aut =confirm("La Serie se Inactivara y no podra ser activada de nuevo");
        if(aut){
            forma.axn.value = 'updateSerieFolio';	
        }else{
            return false;
        }
    }else{
        forma.axn.value = 'updateSerieFolio';	
    }
}
if(forma.axn.value == 'insert'){
    forma.axn.value = 'insertSerieFolio';
}
fBtnSend(forma);
return false;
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
        alert("submitUser");
        fBtnSubmit(forma,'find',0);
    }
}
function fBtnAgregar(forma){
	fOpenWinSerie();
	forma.target = '_detail';
	forma.axn.value = 'agregaSerieFolio';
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
		fOpenWinSerie();
		forma.target = '_detail';
		forma.axn.value = 'editaSerieFolio';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
    
    function fcambiaMayuscula(text){
        text.value=text.value.toUpperCase();
        return true;
    }
}