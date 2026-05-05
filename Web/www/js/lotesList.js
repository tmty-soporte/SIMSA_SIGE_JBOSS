function fValida(forma){
	return true;
}
function fBtnFind(forma){
    forma.axn.value='find';
    forma.submit();
}

function fvalBuscar(forma){
      return true;
}

var lotId="";
function fllave(radio){
    lotId="";
    for(var i=0;i<radio.value.length;i++)
        if(radio.value.charAt(i)>='0' && radio.value.charAt(i)<='9')
            lotId += radio.value.charAt(i);
}

function fLote(){
    return lotId;
}

function fcambiaActivo(boton){
    if(lotId!="")
        return true;
    else
        return false;
}

function fBtnAltaLote(forma){
    var w=990;  
    var h=490;
    var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
    var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
    var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
    window.open('','_detail',win_opt +'resizable=yes,scrollbars=no,toolbar=no,width='+w+',height='+h);
    forma.target = '_detail';
    forma.axn.value = 'self.insert';
    forma.submit();
    forma.target = '_self';
}

function fBtnCancela(forma){
    window.close()
}

function fvalidaGuardar(forma){
band=true; 
cad="";
if(fvalNumericInt(forma.manzana4e)!=true){band=false;cad+="*Manzana (Debe ser numérico)\n\n";}
if(forma.manzana4e.value==""){band=false;cad+="*Manzana (No debe ser vacio)\n\n";}
if(fvalNumericInt(forma.lote4e)!=true){band=false;cad+="*Lote (Debe ser numérico)\n\n";}
if(forma.lote4e.value==""){band=false;cad+="*Lote (No debe ser vacio)\n\n";}
if(fvalNumericInt(forma.fraccion4e)!=true){band=false;cad+="*Fracción (Debe ser numérico)\n\n";}
if(forma.fraccion4e.value==""){band=false;cad+="*Fraccion (No debe ser vacio)\n\n";}
if(forma.lotCircuitNum.value=="-1"){band=false;cad+="*Circuito (Debe elegir un circuito)\n\n";}
if(fvalNumericInt(forma.numExt4e)!=true){band=false;cad+="*Numero Exterior (Debe ser numérico)\n\n";}
if(forma.numInt4e.value != "" && !isAlfaNum(forma.numInt4e)){band=false;cad+="*Numero Interior (Debe de alfanumérico}\n\n";}
if(fTrim(forma.calle4e.value) == ""){band=false;cad+="*Calle (No debe ser vacio)\n\n";}
if(forma.colonia4e.value=="" || forma.colonia4e.value=="-1"){band=false;cad+="*Colonia (No debe ser vacio)\n\n";}
if(forma.colonia4e.value!="-1"){
        if(forma.subsistema4e.value == ""  || forma.subsistema4e.value == "-1"){band=false;cad+="*Subsistema (No debe ser vacio)\n\n";}
        if(forma.sector4e.value == ""  || forma.sector4e.value == "-1"){band=false;cad+="*Sector (No debe ser vacio)\n\n";}
}
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}

function valCamposAltaLote(forma){
    //forma.target = window.opener.name = "_winMain"; Si inserto correctamente
    forma.target = window.opener.name = "_self"; // Si la insercion no se realizo
    forma.axn.value='insertLote';
    forma.submit();
    //window.close();
}

function fLoteExistente(alerta){
	alert(alerta);
}

function fGetSubSec(forma){
fBtnSubmit(forma,'findSubSec');
}
function fGetSectors(forma){
fBtnSubmit(forma,'findSectors');
}
function fRetorno(forma){
var cont =0;
var radio = document.getElementsByName('cbId');
if(radio != null)
 for(var i=0 ; i<radio.length ; i++){
           if(radio[i].checked==true)
              cont++
    }
if(cont > 0){
  if(forma.retLigarCuentasLdo.value == "generacionContrato.do"){
      forma.actionRet.value = "";
      forma.axnRet.value = "";
      forma.action='generacionContrato.do?axn=assignLocation&reqId='+forma.reqId.value+'&lotId='+fLote();
      forma.submit();
    }
  if(forma.actionRet.value == "ligarCuentasLotes.do"){
     addNewField(forma,forma.fieldRet.value,fLote()); 
     forma.action= forma.actionRet.value;
     forma.axn.value= forma.axnRet.value; 
     forma.retLigarCuentasLdo.value="";
     forma.retLigarCuentasLaxn.value="";
     forma.submit();
  } 
}
else{
alert('Debe de seleccionar una localización')
}
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}

function isAlfaNum(campo) {
    var patron=/^[A-Za-z0-9_]+$/;
    if(campo.value.match(patron)){        
        return true;
       }
    return false;  
}