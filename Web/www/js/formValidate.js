var oRowHidden;
var bMutex = false;
var bIsUpdate = false;

function valNumerico(oCtrl, NameField) {
 var sMsg="No ingreso correctamente el campo "+NameField+" porque [ "+oCtrl.value+" ]  no es Numérico<br>"+       
          "Favor de ingresarlo nuevamente.<br>";
  if (valText(oCtrl,NameField)) {
    if (valInteger(oCtrl,sMsg))
       return true;  
  }
  return false; 
}

function valNumeric(oCtrl, NameField) {
 var sMsg="No ingreso correctamente el campo "+NameField+" porque [ "+oCtrl.value+" ]  no es Numérico<br>"+       
          "Favor de ingresarlo nuevamente.<br>";
  return (valInteger(oCtrl,sMsg));       
}

function valVoid(oField, sMsg) {
  var espacios = true;
  var cont = 0;
  var fld1 = oField.value;
  
  if (fld1.length == 0) {
    ALERTAGENERAL("El campo "+sMsg+" No puede estar vacío.");
    oField.focus();
    return false;
  }
  return true;
}

function valText(oField, sMsg) {
  var espacios = true;
  var cont = 0;
  var fld1 = oField.value;
  
  if (fld1.length == 0) {
   ALERTAGENERAL("El campo "+sMsg+" No puede estar vacío.");
    oField.focus();
    return false;
   }
  // Este bucle recorre la cadena para comprobar que no todo son espacios
  while (espacios && (cont < fld1.length)) {
    if (fld1.charAt(cont) != " ") {
      espacios = false; break;
    }
    cont++;
  }
  if (espacios) {
    alert ("El campo "+sMsg+" No puede tener Espacios.");
    oField.focus();
    return false;
  }
    
  return true;
}

function valLong(oField, sMsg, sLong) {
  var fld1 = oField.value;

  if (fld1.length > sLong) {
   ALERTAGENERAL("El campo "+sMsg+" acepta máximo "+sLong+" Caracteres.");
    oField.focus();
    return false;
   }    
  return true;
}

function valInteger(oField, sMsg) {
  var sValue = oField.value;
  var nLength = sValue.length;
  
  for(var i=0; i < nLength; i++) {
      if (sValue.charAt(i) < '0' || sValue.charAt(i) > '9') 
      {
        ALERTAGENERAL(sMsg);
        oField.focus();
        return false;
      }
  }
  return true;
}

function valOnlyInteger(oField, sMsg) {
  var sValue = oField.value;
  var nLength = sValue.length;
  var intOnly =1;
  for(var i=0; i < nLength; i++) {
      if (sValue.charAt(i) < '0' || sValue.charAt(i) > '9') 
            intOnly = 0;  
  }
  if (intOnly){
        ALERTAGENERAL("El campo "+sMsg+" no puede ser Numérico");
        oField.focus();
        return false;
  }else
     return true;
}

function ValMayusc(oField,sMsg){ 
  var checkOK = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ _-";
  var checkStr = oField.value; //formulario.nombre.value;
  var allValid = true;
  for (i = 0; i < checkStr.length; i++) {
     ch = checkStr.charAt(i);
       for (j = 0; j < checkOK.length; j++)
          if (ch == checkOK.charAt(j))
               break;
          if (j == checkOK.length) {
              allValid = false;
              break;
          }
      }
      if (!allValid) {
        ALERTAGENERAL("Escriba sólo Letras y en Mayúsculas en el campo "+sMsg+".");
        formulario.nombre.focus();
        return false;
      }
  return true;  
}


   function esDigito(sChr){ 
    var sCod = sChr.charCodeAt(0); 
     return  ((sCod > 47) && (sCod < 58)); 
   } 

   function valSep(oField){ 
    var bOk = false; 
    bOk = bOk || (oField.value.charAt(2) == "/"); 
    return bOk; 
   } 

   function finMes(oField){ 
    var nMes = parseInt(oField.value.substr(0, 2), 10); 
    var nAno = parseInt(oField.value.substr(3), 10); 
    var nRes = 0; 
    switch (nMes){ 
     case 1: nRes = 31; break; 
     case 2: nRes = 28; break; 
     case 3: nRes = 31; break; 
     case 4: nRes = 30; break; 
     case 5: nRes = 31; break; 
     case 6: nRes = 30; break; 
     case 7: nRes = 31; break; 
     case 8: nRes = 31; break; 
     case 9: nRes = 30; break; 
     case 10: nRes = 31; break; 
     case 11: nRes = 30; break; 
     case 12: nRes = 31; break; 
    } 
    return nRes + (((nMes == 2) && (nAno % 4) == 0)? 1: 0); 
   } 


   function valMes(oField){ 
    var bOk = false; 
    var nMes = parseInt(oField.value.substr(0, 2), 10); 
    bOk = bOk || ((nMes >= 1) && (nMes <= 12)); 
    return bOk; 
   } 

   function valAno(oField){ 
    var bOk = true; 
    var nAno = oField.value.substr(3); 
    bOk = bOk && ((nAno.length == 2) || (nAno.length == 4)); 
    if (bOk){ 
     for (var i = 0; i < nAno.length; i++){ 
      bOk = bOk && esDigito(nAno.charAt(i)); 
     } 
    } 
    return bOk; 
   } 

   function valFecha(oField){ 
    var bOk = true;   
     //bOk = bOk && (valSep(oField)); 
     //bOk = bOk && (valAno(oField)); 
     //bOk = bOk && (valMes(oField));      
     return valSep(oField) && valAno(oField) && valMes(oField) ;     
   } 

   function fechaMayorOIgualQue(fec0, fec1){ 
    var bRes = false; 
    var sDia0 = fec0.value.substr(0, 2); 
    var sMes0 = fec0.value.substr(3, 2); 
    var sAno0 = fec0.value.substr(6, 4); 
    var sDia1 = fec1.value.substr(0, 2); 
    var sMes1 = fec1.value.substr(3, 2); 
    var sAno1 = fec1.value.substr(6, 4); 
    if (sAno0 > sAno1) bRes = true; 
    else { 
     if (sAno0 == sAno1){ 
      if (sMes0 > sMes1) bRes = true; 
      else { 
       if (sMes0 == sMes1) 
        if (sDia0 >= sDia1) bRes = true; 
      } 
     } 
    } 
    return bRes; 
   } 


function valFechaMes(oField,sMsg){ 
  if (valText(oField,sMsg)) {
    if (valFecha(oField)){
         return true;  
    }else{  
          ALERTAGENERAL("El campo "+sMsg+" no tiene el formato [mm/aaaa] de fecha requerido");  
          oField.focus();
          return false;
     }
  }
  return false;
}

function valFechaSearch(oField,sMsg){   
    if (valFecha(oField)){
         return true;  
    }else{  
          ALERTAGENERAL("El campo "+sMsg+" no tiene el formato [mm/aaaa] de fecha requerido");  
          oField.focus();
          return false;
     }    
}
//ESTA FUNCION SIRVE PARA IMPEDIR QUE SE TECLEEN CARACTERES QUE NO SEAN NUMEROS
function soloNumeros(event){
    var evento_key = obtenTecla(event);
    if (evento_key>57||evento_key<48){
        return false;
    }  
    return true;
}   

//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES AL SALIR DE LA CAJA DE TEXT
function caractEsp(text) {
      band=true;
      cad="";
      for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
         //Este es el filtro
         if((text.value.charAt(i)<'0'||text.value.charAt(i)>'9')&&(text.value.charAt(i)<'a'||text.value.charAt(i)>'z')&&(text.value.charAt(i)<'A'||text.value.charAt(i)>'Z')&&text.value.charAt(i)!=' '){
           cad += text.value.charAt(i)+" "; //Concatenaci�n de caracteres especiales no validos 
           band=false;
         }
      }
      if(!band){
         ALERTAGENERAL("Este campo no permite caracteres especiales<br>Por Ejemplo: "+cad+"<br>En su dato : "+text.value);
         text.value="";
         text.focus();
         return false;
      }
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
                            cad+="El mes no tiene mas de 31 días<br>";
                            cValido=false;
                        }
                        break;
            case "04":
            case "06":
            case "09":
            case "11":  if(dia>30){
                            cad+="El mes no tiene mas de 30 días<br>";
                            cValido=false;
                        }
                        break;
            case "02":  if(dia>29){
                            cad+="El mes no tiene mas de 28 días<br>";
                            cValido=false;
                        }
                        break;
            default:    cad+="El mes no existe<br>";
                        cValido=false; break;
        }
        today = new Date();
        if( (ano<1900 || ano>today.getFullYear()) && cValido){
            cValido=false;
            cad+="El a&ntilde;o es inválido<br>";
        }
        if (cValido && (!((ano % 4 == 0) && ((ano % 100 != 0) || (ano % 400 == 0)))) && dia==29 && mes==02){
            cad+="El a&ntilde;o no es bisiesto<br>";
            cValido=false;
        }
     if(!cValido){
        ALERTAGENERAL(cad + text.value + " es una fecha no válida");    
        text.focus();
        return false;
    }
  }
    if(!cValido){
        ALERTAGENERAL(text.value + " es una fecha no válida<br> Intente con el formato:<br> dd/mm/aaaa");    
       
        text.focus();
        return false;
    }
    return true;
}

function fvalidarFecha2(text) {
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
                            cad+="El mes no tiene mas de 31 días<br>";
                            cValido=false;
                        }
                        break;
            case "04":
            case "06":
            case "09":
            case "11":  if(dia>30){
                            cad+="El mes no tiene mas de 30 días<br>";
                            cValido=false;
                        }
                        break;
            case "02":  if(dia>29){
                            cad+="El mes no tiene mas de 28 días<br>";
                            cValido=false;
                        }
                        break;
            default:    cad+="El mes no existe<br>";
                        cValido=false; break;
        }
        today = new Date();
        if( (ano<1900 && cValido)){
            cValido=false;
            cad+="El a&ntilde;o es inválido<br>";
        }
        if (cValido && (!((ano % 4 == 0) && ((ano % 100 != 0) || (ano % 400 == 0)))) && dia==29 && mes==02){
            cad+="El a&ntilde;o no es bisiesto<br>";
            cValido=false;
        }
     if(!cValido){
        //ALERTAGENERAL(cad + text.value + " es una fecha no v�lida");    
        //text.focus();
        return false;
    }
  }
    if(!cValido){
        //ALERTAGENERAL(text.value + " es una fecha no v�lida<br> Intente con el formato:<br> dd/mm/aaaa");    
       
        //text.focus();
        return false;
    }
    return true;
}

function fvalNumericInt(text){
    for(i=0;i<text.value.length;i++){
    //intento convertir a entero. 
    //si era un entero no le afecta, si no lo era lo intenta convertir 
    valor = parseInt(text.value.charAt(i)); 
    //Compruebo si es un valor num�rico 
    if (isNaN(valor)){ //entonces (no es numero) 
        return false;  
        } 
        }
        //En caso contrario (Si era un n�mero) 
         return true;
}
function fvalNumericFloat(text){
    
    //intento convertir a flotante. 
    //si era un entero no le afecta, si no lo era lo intenta convertir 
    valor = parseFloat(text.value); 
    //Compruebo si es un valor num�rico 
    if (isNaN(valor)){ //entonces (no es numero) 
        return i;  
        } 

        //En caso contrario (Si era un n�mero) 
        else return true;
}
//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES
function fvalidarCaracter(text, tipo) {
    var cValido=true;
    var cad="";
  var numpunto=0;
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        var var2="(text.value.charAt(i)<'a' || text.value.charAt(i)>'z') && (text.value.charAt(i)<'A' || text.value.charAt(i)>'Z') && (text.value.charAt(i)!='�' && (text.value.charAt(i)!='�') && (text.value.charAt(i)!=' '))";
        var varpunto="(text.value.charAt(i)!='.')";
        var varacento="(text.value.charAt(i)!='�' && text.value.charAt(i)!='�' && text.value.charAt(i)!='�' && text.value.charAt(i)!='�' && text.value.charAt(i)!='�')";
        var var3="(text.value.charAt(i)!='.' && text.value.charAt(i)!='_' && text.value.charAt(i)!='-' && text.value.charAt(i)!='@')";
        var var4="(text.value.charAt(i)!='.' && text.value.charAt(i)!=',' && text.value.charAt(i)!='#')"; 
        //Estos son los filtros
        if(tipo=='numerico' && eval(var1))
            band=true;
        if(tipo=='alfabético' && eval(var2) && eval(varacento) && eval(varpunto))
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
        //ALERTAGENERAL("Este campo no permite caracteres especiales<br>Por Ejemplo: "+cad+"<br>En su dato : "+text.value);
        return false;
    }
    return true;
}


function fLimpiarFechaFinal(fecha){
fecha.value="";
}
function fLimpiarDate(id){
    objForm = document.getElementById(id);
    objForm.value="";
}