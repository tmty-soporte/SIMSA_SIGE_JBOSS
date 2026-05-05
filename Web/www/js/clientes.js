function fValida(forma){
	return true;
}

function fvalBuscar(forma){
  return true;
}

function fGetCP(forma){
    fBtnSubmit(forma,'findCP');
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}

function ftipoCliente(tipoper, app, apm, curp){
  if(tipoper.value!="MORAL"){
   app.disabled=false;
   apm.disabled=false;
   curp.disabled=false;
   app.className="input";
   apm.className="input";
   curp.className="input";
}
else{
   app.disabled=true;
   apm.disabled=true;
   curp.disabled=true;
   app.className="inputDis";
   apm.className="inputDis";
   curp.className="inputDis";
   app.value="";
   apm.value="";
   curp.value="";
}
return true;
}

function fOpenWin(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		ALERTAGENERAL(e.name +"<br>"+ e.message);
}
vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=850,height=300');
return vent;
}
function fOpenWinAlta(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		ALERTAGENERAL(e.name +"<br>"+ e.message);
}
vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=855,height=350');
return vent;
}
function fOpenWinEdita(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		ALERTAGENERAL(e.name +"<br>"+ e.message);
}
vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=855,height=350');
return vent;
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
            cad+="El año es inválido<br>";
        }
        if (cValido && (!((ano % 4 == 0) && ((ano % 100 != 0) || (ano % 400 == 0)))) && dia==29 && mes==02){
            cad+="El año no es bisiesto<br>";
            cValido=false;
        }
    }
    if(!cValido){
        ALERTAGENERAL(cad + text.value + " es una fecha no válida");    
        text.value="";
        text.focus();
        return false;
    }
    return true;
}

function isAlfaNum(campo) {
    var patron=/^[A-Za-z0-9_]+$/;
    if(campo.value.match(patron)){        
        return true;
    }
    return false;  
}

function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    forma.clnName4e.value = fTrim(forma.clnName4e.value);
    forma.clnApPat4e.value = fTrim(forma.clnApPat4e.value);
    forma.clnApMat4e.value = fTrim(forma.clnApMat4e.value);
    forma.clnRFC4e.value = fTrim(forma.clnRFC4e.value);
    forma.clnCURP4e.value = fTrim(forma.clnCURP4e.value);
	//forma.clnDirFis4e.value = fTrim(forma.clnDirFis4e.value);
    forma.clnCalleFis4e.value =fTrim(forma.clnCalleFis4e.value) 
    forma.clnNumExtFis4e.value =fTrim(forma.clnNumExtFis4e.value) 
    forma.clnNumIntFis4e.value =fTrim(forma.clnNumIntFis4e.value) 
    forma.clnColoniaFis4e.value =fTrim(forma.clnColoniaFis4e.value) 
    forma.clnCPFis4e.value =fTrim(forma.clnCPFis4e.value) 
    forma.clnCiudadFis4e.value =fTrim(forma.clnCiudadFis4e.value) 
    forma.clnEstadoFis4e.value =fTrim(forma.clnEstadoFis4e.value) 
    forma.clnEMail4e.value = fTrim(forma.clnEMail4e.value);
    
    
    if(forma.clnName4e.value=="" || !fvalidarCaracter(forma.clnName4e, 'alfabetico')){
        band=false; cad += "Nombre (Debe ser alfabético)<br>";
    }
    if(forma.clnType4e.value=="FISIC"){
        if(forma.clnRFC4e.value!=""){
            if(!RFC(forma.clnRFC4e) || forma.clnRFC4e.value.length!=13){band=false; cad += "RFC (El formato de RFC es LLLL999999XXX) <br>";}
        }
        if(forma.clnApPat4e.value=="" || !fvalidarCaracter(forma.clnApPat4e, 'alfabetico')){band=false; cad += "Apellido Paterno (Debe ser alfabético)<br>";}
        if(!fvalidarCaracter(forma.clnApMat4e, 'alfabetico')){band=false; cad += "Apellido Materno (Debe ser alfabético)<br>";}
    }
    else{
       
        if(!RFC2(forma.clnRFC4e) || forma.clnRFC4e.value.length!=12){band=false; cad += "RFC (El formato de RFC es LLL999999XXX) <br>";}
    }
    //if(forma.clnDirFis4e.value=="" || !fvalidarCaracter(forma.clnDirFis4e, 'direccion')){band=false; cad += "Dirección (Debe ser alfabético)<br>";}
    if(forma.clnCalleFis4e.value=="" || !fvalidarCaracter(forma.clnCalleFis4e, 'direccion')){band=false; cad += "Calle (No debe ser vacío o contiene un \|)<br>";}
    if(forma.clnNumExtFis4e.value==""){band=false; cad += "Número Exterior (No debe ser vacío)<br>";}
    if(forma.clnCPFis4e.value=="" || !fvalidarCaracter(forma.clnCPFis4e, 'numerico')){band=false; cad += "Código Postal (Debe ser numérico)<br>";}
    if(forma.clnCiudadFis4e.value=="" || !fvalidarCaracter(forma.clnCiudadFis4e, 'alfanumerico')){band=false; cad += "Ciudad (No debe ser vacío o contiene un \|)<br>";}
    if(forma.clnEstadoFis4e.value=="" || !fvalidarCaracter(forma.clnEstadoFis4e, 'alfanumerico')){
        band=false; cad += "Estado (No debe ser vacío o contiene un \|)<br>";
    }
    
    if(forma.clnNumIntFis4e.value != "" && !isAlfaNum(forma.clnNumIntFis4e)){band=false; cad += " Num. Int. (Debe ser alfanumérico)<br>";}
    if(!fvalidarCaracter(forma.clnNumExtFis4e, 'numerico')){band=false; cad += " Num. Ext. (Debe numérico)<br>";}
    if(!fvalidarCaracter(forma.clnEMail4e, 'email')){band=false; cad += "Email (Debe ser alfanumérico)<br>";}
    if(!fvalidarCaracter(forma.clnTel4e, 'numerico')){band=false; cad += "Teléfono (Debe ser numérico)<br>";}
    if(!fvalidarCaracter(forma.clnTel24e, 'numerico')){band=false; cad += "Teléfono 2 (Debe ser numérico)<br>";}
    if(!fvalidarCaracter(forma.clnTelcel4e, 'numerico')){band=false; cad += "Celular (Debe ser numérico)<br>";}
    if(forma.checkclnFactibilidad4e.checked)
      forma.clnFactibilidad4e.value="1";
  else
      forma.clnFactibilidad4e.value="0";
  if(!band){
    ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
    return false;
}
return true;
}

 
function fBtnEncuentraCliente2(forma){

forma.clnId.value="";
addNewField(forma,"fieldRet","clnId");
addNewField(forma,"actionRet","clientes.do");
forma.action='clnLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnGenMensualidad(forma){

	fBtnSubmit(forma,'cmenRow');
}

function RFC(text)
{       if(text!= null)
    {
        if ( text.value.match(/^[a-zA-Z]{4,4}[0-9]{6,6}[a-zA-Z0-9]*$/) ) 
            { return true;
            }
        }
        return false;
    }

    function RFC2(text)
    {       if(text!= null) 
        {
            if ( text.value.match(/^[a-zA-Z.&Ñ]{3,3}[0-9]{6,6}[a-zA-Z0-9]*$/) ) 
                { return true;
                }
            }
            return false;
        }


/*function espacios(text)
{
var oc=new String(text.value);
var nt=new String("");
var nc;
for(var q=0;q<oc.length;q++)
{
(oc.charAt(q)!=' ')?nt+=oc.charAt(q):''; 
nt+=nc;
}
text.value=nt;
delete oc,nt;
}*/

/*
function espacios(text)
{
    while (text.IndexOf(" ") != -1) text.value = text.Replace("  ", " "); 
    return true;
}*/

function espacios(text)
{

    var CharArray=text.value.split(' ');
    var cadenita="";
    for(var i=0;i<CharArray.length;i++)
    {
        var cadena2=fTrim(CharArray[i]);
        if(cadena2!="")
            cadenita=cadenita+cadena2+" ";
        
    }
    text.value=fTrim(cadenita);
    return true;
}

function fvalidarCaracter(text, tipo) {
    var cValido=true;
    var cad="";
    var numpunto=0;
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        var var2="(text.value.charAt(i)<'a' || text.value.charAt(i)>'z') && (text.value.charAt(i)<'A' || text.value.charAt(i)>'Z') && (text.value.charAt(i)!='ñ' && (text.value.charAt(i)!='Ñ') && (text.value.charAt(i)!=' '))";
        var varpunto="(text.value.charAt(i)!='.')";
        var pipe="(text.value.charAt(i)=='|')";
        var varacento="(text.value.charAt(i)!='á' && text.value.charAt(i)!='é' && text.value.charAt(i)!='í' && text.value.charAt(i)!='ó' && text.value.charAt(i)!='ú')";
        var var3="(text.value.charAt(i)!='.' && text.value.charAt(i)!='_' && text.value.charAt(i)!='-' && text.value.charAt(i)!='@')";
        var var4="(text.value.charAt(i)!='.' && text.value.charAt(i)!=',' && text.value.charAt(i)!='#')"; 
        var var5="(text.value.charAt(i)!='#')";
        //Estos son los filtros
        if(tipo=='numerico' && eval(var1))
            band=true;
        if(tipo=='alfabetico' && eval(var2) && eval(varacento) && eval(varpunto) && eval(pipe))
            band=true;
        if(tipo=='alfanumerico' && eval(var1) && eval(var2) && eval(pipe))
            band=true;
        if(tipo=='email' && eval(var1) && eval(var2) && eval(var3) && eval(pipe))
            band=true;
        if(tipo=='direccion' && eval(var1) && eval(var2) && eval(varacento) && eval(var4) && eval(pipe))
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
        //alert("Este campo no permite caracteres especiales<br>Por Ejemplo: "+cad+"<br>En su dato : "+text.value);
       // text.value="";
       text.focus();
       return false;
   }
   return true;
}

function fvalidaCamposFilter(forma){
    var cad="";
    var band=true;
    
    if(
        fTrim(forma.fechaBday.value) == "" &&
        fTrim(forma.clnId.value) == "" &&
        fTrim(forma.clnName.value) == "" &&
        fTrim(forma.clnApPat.value) == "" &&
        fTrim(forma.clnApMat.value) == "" &&
        fTrim(forma.clnRFC.value) == "" &&
        fTrim(forma.clnCURP.value) == "" && 
        fTrim(forma.clnDirFis.value) == "" &&
        fTrim(forma.clnCalleFis.value) == "" &&
        fTrim(forma.clnNumExtFis.value) == "" &&
        fTrim(forma.clnNumIntFis.value) == "" &&
        fTrim(forma.clnColoniaFis.value) == "" &&
        fTrim(forma.clnCPFis.value) == "" &&
        fTrim(forma.clnCiudadFis.value) == "" &&
        fTrim(forma.clnEstadoFis.value) == "" &&
        fTrim(forma.clnEMail.value) == "" &&
        fTrim(forma.clnTel.value) == "" &&
        fTrim(forma.clnTel2.value) == "" &&
        fTrim(forma.clnTelcel.value) == "" &&
        fTrim(forma.clnStatus.value) == "" &&
        fTrim(forma.clnType.value) == "" &&
        fTrim(forma.clnFactibilidad.value) == ""
        ){ALERTAGENERAL("Debe de especificar al menos un parámetro de búsqueda");return false;}
    /*if(!fvalidarCaracter(forma.clnName, 'alfabetico')){band=false; cad += "Nombre (Debe ser alfabético)<br>";}
    if(!fvalidarCaracter(forma.clnApPat, 'alfabetico')){band=false; cad += "Apellido Paterno (Debe ser alfabético)<br>";}
    if(!fvalidarCaracter(forma.clnApMat, 'alfabetico')){band=false; cad += "Apellido Materno (Debe ser alfabético)<br>";}
    if(!fvalidarCaracter(forma.clnRFC, 'alfanumerico')){band=false; cad += "RFC (Debe ser alfanumerico)<br>";}
    if(!fvalidarCaracter(forma.clnCURP, 'alfanumerico')){band=false; cad += "CURP (Debe ser alfanumerico)<br>";}    
    if(!fvalidarCaracter(forma.clnDirFis, 'direccion')){band=false; cad += "Dirección (Debe ser alfabético)<br>";}
    if(!fvalidarCaracter(forma.clnEMail, 'email')){band=false; cad += "Email (Debe ser alfanumérico)<br>";}*/
    if(!fvalidarCaracter(forma.clnId, 'numerico')){band=false; cad += "Cliente (Debe ser numérico)<br>";}
    if(!fvalidarCaracter(forma.clnTel, 'numerico')){band=false; cad += "Teléfono (Debe ser numérico)<br>";}
    if(!fvalidarCaracter(forma.clnTel2, 'numerico')){band=false; cad += "Teléfono 2 (Debe ser numérico)<br>";}
    if(!fvalidarCaracter(forma.clnTelcel, 'numerico')){band=false; cad += "Celular (Debe ser numérico)<br>";}
    /*if(forma.checkclnFactibilidad.checked)
		forma.clnFactibilidad.value="1";
	else
		forma.clnFactibilidad.value="0";*/
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        return false;
    }
    return true;
}

//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES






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
		bootbox.dialog({ 
          title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
          message : "<h5 class='text-center'><strong> &#191;Desea que se eliminen los datos&#63;</strong></h5>",
          buttons : {
             confirm: {
              label: "Aceptar",
              className: 'bootbox-close-button principal',
              callback: function(result){
                if (result) {
                    forma.axn.value = 'deleteClient';
                    forma.submit();		
                    return true;
                }
            }
        },
        cancel: {
          label: "Cancelar",
          className: 'bootbox-close-button principal',
          callback: function(result){
            if (!result) {
               return false;
           }
       } 
   }
}
});
        /*var aut = confirm("Desea que se eliminen los datos.");		
		if(aut){
			forma.axn.value = 'deleteClient';
			forma.submit();		
		}*/
	}else{
		ALERTAGENERAL("Seleccione uno o mas registros.");
		return false;
	}
}

function fBtnAlta(forma){
	fOpenWinAlta();
	forma.target = '_detail';
	forma.axn.value = 'self.insert';
    forma.auxAction.value = 'self.insert';
    forma.submit();
    forma.target = '_self';
}

function AltaCliente(forma){
  forma.target = window.opener.name = "_winMain";
  forma.axn.value = 'insertCliente';
  forma.submit();
  window.close();
}

function fBtnEdita(forma){
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
      if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
         if(elems[i].checked) iFlag++;
     }
 }
 if(iFlag == 1){  
  fOpenWinEdita();
  forma.target = '_detail';
  forma.axn.value = 'self.edit';
  forma.auxAction.value = 'self.edit';
  forma.submit();
  forma.target = '_self';
}else{  
  ALERTAGENERAL("Seleccione solamente un registro.");
}

}

function ActualizaCliente(forma){
    forma.axn.value='actualizaCliente';
    forma.submit();
}
function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        if(fvalidaCamposFilter(forma))
            fBtnSubmit(forma,'find');
        return false
    }
    return true
}
function fLimpiarFecha(forma){
forma.fechaBday.value="";
}