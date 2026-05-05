
function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}
function fBtnAlta(forma){
forma.accId.value="";
forma.folId.value="";
fBtnAgregarSelf(forma);
}

function fBtnValBuscarInsp(event,forma){
    band=true;
    cad="";
    if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
    var accId = parseInt(forma.accId.value);
    if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
    if(fvalNumericInt(forma.folId)!=true){band=false;cad+="*Folio Solicitud (Debe ser numérico)\n\n";}
    var folId = parseInt(forma.folId.value);
    if(folId==0){band=false;cad+="*Folio Solicitud (Debe ser mayor que 0)\n\n";}
    if(fvalNumericInt(forma.notiInicial)!=true){band=false;cad+="*NoTI Inicial (Debe ser numérico)\n\n";}
    var notiInicial = parseInt(forma.notiInicial.value);
    if(notiInicial==0){band=false;cad+="*NoTI Inicial (Debe ser mayor que 0)\n\n";}
    if(fvalNumericInt(forma.notiFinal)!=true){band=false;cad+="*NoTI Final (Debe ser numérico)\n\n";}
    var notiFinal = parseInt(forma.notiFinal.value);
    if(notiFinal==0){band=false;cad+="*NoTI Final (Debe ser mayor que 0)\n\n";}
    if( forma.notiInicial.value == "" && forma.notiFinal.value != "" || forma.fechaInicial.value == "" && forma.fechaFinal.value != ""){band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos\n\n";}
    
    
    if(band!=false){
    if(forma.fechaInicial.value != ""){
        var b2 = fvalidarFecha(forma.fechaInicial);
        if(forma.fechaFinal.value != ""){
        var b3 = fvalidarFecha(forma.fechaFinal);}
        if(b2 != false &&  b3 != false ){
            fBtnSubmit(forma,'find');
            return true;
        }
    }else{ 
                    
         if(forma.accId.value=="" && forma.notiInicial.value=="" && forma.notiFinal.value=="" && forma.status.value==" "
                && forma.inspector.value=="-1" && forma.lotComments.value=="-1" && forma.fechaInicial.value=="" && forma.fechaFinal.value==""
                    && forma.folId.value=="" && forma.result.value=="-1" && forma.meter.value=="" && forma.anomaly.value=="-1"
                    && forma.subsistema.value=="-1" && forma.sector.value=="-1" && forma.originDep.value=="-1" && forma.folioContrato.value == " "){
                        alert("Debe de especificar al menos un parámetro de búsqueda");
                    }
                    else{
                        forma.botBuscar.disabled=true;
                        fBtnSubmit(forma,'find');
                        return true;
                    }
            }
    }
    else alert("Verifique los siguientes campos:\n\n"+cad); 
    return false;
}

function fBtnValBuscarInspEnter(event,forma){
    band=true;
    cad="";
    if(obtenTecla(event)=="13"){
        if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
        var accId = parseInt(forma.accId.value);
        if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
        if((forma.folId.value)!=true){band=false;cad+="*Folio Solicitud (Debe ser numérico)\n\n";}
        var folId = parseInt(forma.folId.value);
        if(folId==0){band=false;cad+="*Folio Solicitud (Debe ser mayor que 0)\n\n";}
        if(fvalNumericInt(forma.notiInicial)!=true){band=false;cad+="*NoTI Inicial (Debe ser numérico)\n\n";}
        var notiInicial = parseInt(forma.notiInicial.value);
        if(notiInicial==0){band=false;cad+="*NoTI Inicial (Debe ser mayor que 0)\n\n";}
        if(fvalNumericInt(forma.notiFinal)!=true){band=false;cad+="*NoTI Final (Debe ser numérico)\n\n";}
        var notiFinal = parseInt(forma.notiFinal.value);
        if(notiFinal==0){band=false;cad+="*NoTI Final (Debe ser mayor que 0)\n\n";}
        if( forma.notiInicial.value == "" && forma.notiFinal.value != "" || forma.fechaInicial.value == "" && forma.fechaFinal.value != ""){band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos\n\n";}
        
        
        if(band!=false){
            if(forma.fechaInicial.value != ""){
                var b2 = fvalidarFecha(forma.fechaInicial);
                if(forma.fechaFinal.value != ""){
                var b3 = fvalidarFecha(forma.fechaFinal);}
                if(b2 != false &&  b3 != false ){
                    fBtnSubmit(forma,'find');
                    return true;
                }
            }
            else{
                fBtnSubmit(forma,'find');
                return true;
            }
        }
        else alert("Verifique los siguientes campos:\n\n"+cad);  
        return false;
    }
    return true;
}


function onEnter(event,forma,control){
band=true;
cad="";
forma.botonGuardar.disabled="false";
forma.imgBtn.src="img/botonguardar3.gif";
forma.imgBtn.title="";
if(obtenTecla(event)=="13"){
forma.botonGuardar.disabled="true";
forma.imgBtn.src="img/botonguardar1.gif";
  forma.attendant4e.value="";
  forma.applicant4e.value="";
  forma.tel24e.value="";
   forma.telCel4e.value="";
if(control=="accId" && forma.accId.value!=""){
		 var accId = parseInt(forma.accId.value);
		 if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)";}
		 if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)"};
         if(band==true) fBtnSubmit(forma,'findAccount');
        }else{  forma.botonGuardar.disabled="false";
                forma.imgBtn.src="img/botonguardar3.gif";
                forma.imgBtn.title="";
             }
         if(control=="folId" && forma.folId.value!=""){
		 var folId = parseInt(forma.folId.value);
		 if(folId==0){band=false;cad+="*Folio (Debe ser mayor que 0)";}
         if(fvalNumericInt(forma.folId)!=true){band=false;cad+="*Folio (Debe ser numérico";}
         if(band==true) fBtnSubmit(forma,'findFolio');
        }else{  forma.botonGuardar.disabled="false";
                forma.imgBtn.src="img/botonguardar3.gif";
                forma.imgBtn.title="";
             }
if(band==false){alert("Verifique los siguientes campos:\n\n"+cad);;}
    return false;
    }
   return true;
}

function fdeshabilitaAlta(forma){
 forma.botonGuardar.disabled="false";
 forma.imgBtn.src="img/botonguardar3.gif";
 forma.imgBtn.title="";
}

//aqui empiezan mis funciones
function onEnterInspection(event,forma,control){
    forma.botonGuardar.disabled="false";
    forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.title="";
    if(obtenTecla(event)=='13'){
        if(control=="insId4e" && forma.insId4e.value!=""){
            if(fvalNumericInt(forma.insId4e)!=true)alert("El dato tiene que ser numérico");
            else{ 
                forma.botonGuardar.disabled="true";
                forma.imgBtn.src="img/botonguardar1.gif";
                fBtnSubmit(forma,'findNoti');
            }
        }
        return false
    }
    return true;
}

function fdeshabilitar(forma){
forma.botonGuardar.disabled="false";
forma.imgBtn.src="img/botonguardar3.gif";
forma.imgBtn.alt="";
}

function fBtnGuardarResultadoInspeccion(forma){
    cad="";
    band=true;
    if(fvalNumericInt(forma.insId4e)!=true){band=false;cad+="*Noti (Debe ser numérico)\n\n";}
    if(forma.insId4e==""){band=false;cad+="*Noti (No debe ser vacio)\n\n";}
    if(fvalNumericInt(forma.telefono24e)!=true){band=false;cad+="*Teléfono2 (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.celular4e)!=true){band=false;cad+="*Celular (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.adults4e)!=true){band=false;cad+="*Adultos (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.children4e)!=true){band=false;cad+="*Niños (Debe ser numérico)\n\n";}
    if(fvalidarCaracter(forma.jardin4e,'flotante')!=true){band=false;cad+="*Jardín (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.washingMachine4e)!=true){band=false;cad+="*Lavadoras (Debe ser numérico)\n\n";}
    if(fvalNumericFloat(forma.lectureMeter4e)!=true){band=false;cad+="*Lectura (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.promSug4e)!=true){band=false;cad+="*Promedio Sugerido (Debe ser numérico)\n\n";}
    if(forma.result4e.value=="-1"){band=false;cad+="*Resultado (Debe seleccionar uno)\n\n";}
    if(forma.inspector4e.value=="-1"){band=false;cad+="*Inspector (Debe seleccionar uno)\n\n";}
    if(band==true)
    {
     if(fvalidarFecha(forma.fecha4e)!=true){}
     else{
        forma.botonGuardar.disabled="false";
        forma.imgBtn.src="img/botonguardar3.gif";
        fBtnSendInspections(forma);
        return true;
     }
    }
    else alert("Verifique los siguientes campos:\n\n"+cad);
    return false;
}
//aqui terminan mis funciones

function valCamposAltaInsp(forma){
    cad="";
    band=true;
    if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.folId)!=true){band=false;cad+="*Folio Solicitud (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.tel24e)!=true){band=false;cad+="*Teléfono2 (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.telCel4e)!=true){band=false;cad+="*Celular (Debe ser numérico)\n\n";}
    //if(forma.attendant4e.value==""){band=false;cad+="*Atiende (No puede ir vacío)\n\n";}else{if(!fvalidarCaracter(forma.attendant4e, 'alfabetico')){band=false; cad += "*Atiende (Debe ser alfabético)\n\n";} }
    if(forma.applicant4e.value==""){band=false;cad+="*Solicitó (No puede ir vacío)\n\n";}else{if(!fvalidarCaracter(forma.applicant4e, 'alfanumerico')){band=false; cad += "*Solicitó (Debe ser alfabético)\n\n";} }
    if(forma.accId.value=="" && forma.folId.value==""){band=false;cad+="*Cuenta y Folio Solicitud (No pueden ir los dos vacíos)\n  Haga su búsqueda nuevamente por favor";}
    if(band==true)
    {
        fBtnSendSelf(forma);
        return true;
    }
    else alert("Verifique los siguientes campos:\n\n"+cad);
    return false;
}
function fBtnEncuentraCuenta(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","self.insert");
addNewField(forma,"actionRet","inspections.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnEncuentraFolio(forma){
forma.folId.value="";
addNewField(forma,"fieldRet","folId");
addNewField(forma,"axnRet","self.insert");
addNewField(forma,"actionRet","inspections.do");
forma.action='folLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnEncuentraCuentaI(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","inspections.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnEncuentraFolioI(forma){
forma.folId.value="";
addNewField(forma,"fieldRet","folId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","inspections.do");
forma.action='folLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnSendInspections(forma)
{
 if(this.fValida)
 {
  if(fValida(forma))
  {
	forma.axn.value="self.update";
	forma.submit();
  }
  else
  {
	alert('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
  }
 } 
}
function fBtnCancelar(forma){
forma.axn.value='cancelar';
forma.submit();
}
function fBtnEditarSelf(forma){
	    forma.axn.value = 'self.edit';
		forma.target='_self';
		forma.submit();
}
function fBtnAgregarSelf(forma){
	    forma.axn.value = 'self.insert';
		forma.target='_self';
		forma.submit();
}
function enviaTarifa(campo,campo2){
		campo2.value=campo.value;
	}
function valCorregirMedidor(forma){
if(forma.cambiarMedidor.checked){
forma.meter4e.disabled=false;
forma.marca4e.disabled=false;
if(forma.cambiarDiametro.checked)forma.cambiarDiametro.checked=false;
forma.cambiarDiametro.disabled=true;
forma.pipeDiameter4e.disabled=true;}
else{
forma.meter4e.disabled=true;
forma.marca4e.disabled=true;
forma.cambiarDiametro.disabled=false
}
}
function valCorregirDiametro(forma){
if(forma.cambiarDiametro.checked)
forma.pipeDiameter4e.disabled=false;
else
forma.pipeDiameter4e.disabled=true;
}
function valCorregirGiro(forma){
if(forma.cambiarGiro.checked){
forma.tarifaCombo.disabled=false;
forma.giro4e.disabled=false;
}
else{
forma.tarifaCombo.disabled=true;
forma.giro4e.disabled=true;
}
}
function fLimpiarFechaInicial(forma){
forma.fechaInicial.value="";
}
function fLimpiarFechaFinal(forma){
forma.fechaFinal.value="";
}

function fBtnSendSelf(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value='insertInspection';
			forma.submit();
		}
	}else{
		alert('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
	}
	return false;
}
function fBtnVerificados(forma){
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
        var aut = confirm("Se cambiara el Estatus de la Inspección a 'Verificado'");		
		if(aut){
			forma.axn.value = 'deleteM';
			forma.submit();	
                        return true;
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
        return false;
}

function imprimirDetalle(forma,status){
    if(status=="CANCELADA"){
        alert("Imposible Imprimir, la orden se encuentra en estatus CANCELADA");
    }
    else{
         window.open('','_detail','resizable=yes,scrollbars=none,toolbar=none,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printOTI';
         forma.submit();	
         forma.target = '_self';
         forma.axn.value='regresaimprimir';
         setTimeout("document.forms[0].submit()",1000)
    }
}


function imprimir(forma){
    var bFlag = false;
    var numElements = 0;
	var bCan2 = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				var bCan = checkCancelada(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
				if(bCan == 0)
					bCan2++;
				bFlag = true;
				//break;
                                numElements++;
			}
		}
	}
	if(!bFlag){  
        	alert("Seleccione uno o mas registros.");
	}else{
			if(bCan2==0){
				if(numElements > 100){
					alert("No se pueden imprimir mas de 100 documentos");
				}else{
					 window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
					 forma.target = '_detail';
					 forma.axn.value = 'doForward.printOTI';
					 forma.submit();	
					 forma.target = '_self';
					 //forma.axn.value='find';
					 
					 //setTimeout("document.forms[0].submit()",1000);			
				}
			}
			else{
				alert("Impresión imposible,uno o mas registros se encuentra en estatus CANCELADA");
			}
		
    }
}



function checkCancelada(control,check,forma){
	
    if(control.value=='CANCELADA'){
    return 0;
    }
	return 1;

}

var WC = '';
var PUMP = '';
var HIDRO = '';
var TANK = '';
var CISTERNA = '';
var APAIRE = '';
var WM = '';

function fCommentsWC(forma){
var NSP = '';
var NA = '';
var FV = '';
var FED = '';
var HNA = '';
var CT = '';
var O = '';
var N = '';
var cont = 0;
 for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text") {
           if(elem.name == "NA"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                   elem.value = "";
				   NA = "";
                   //return false;
                }else{ 
                      NA = ' ' + elem.value + ' WC NIVEL ALTO |';
                      cont++;
                }
            }
          }
          if(elem.name == "FV"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                   elem.value = "";
				   FV = "";
                   //return false;
                }else{ 
                      FV = ' ' + elem.value + ' WC FUGA POR VERTEDERO |';
                      cont++;
                }
            }
          }  
          if(elem.name == "FED"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                  elem.value = "";
				  FED = "";
                  //return false;
                }else{ 
                      FED = ' ' + elem.value + ' WC FUGA POR SAPITO |' ;
                      cont++;
                }
            }
          }
          if(elem.name == "HNA"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                   elem.value = "";
				   HNA = "";
                   //return false;
                }else{ 
                      HNA = ' ' + elem.value +' WC HUELLA NIVEL ALTO |' ;
                      cont++;
                 }
            }
          }
        if(elem.name == "CT"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                  elem.value = "";
				  CT = "";
                 //return false;
                }else{ 
                      CT =' ' +elem.value+  ' WC C/ TINA |';
                      cont++;
                 }
            }
          }
            if(elem.name == "NSP" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                   elem.value = "";
                   NSP = "";
                   //return false;
                }else{ 
                      NSP =' '+elem.value+ ' WC NO SE PUDO CHECAR |';
                      cont++;
                 }
           }
          }
            if(elem.name == "O" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                   elem.value = "";
				   O = "";
                   //return false;
                }else{ 
                      O =' ' + elem.value+ ' WC OCUPADO |';
                      cont++;
                 }
           }
          }
           if(elem.name == "N" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.wc4e.value)){
                   elem.value = "";
				   N = "";
                   //return false;
                }else{ 
                      N =' ' +elem.value+ ' WC NORMAL |' ;
                      cont++;
                 }
           }
          }
       }
       if(forma.wc4e.value > 0){
          WC = '*WC:' + ' { ' + FV + NA + HNA + CT + FED + NSP + O + N;
          WC = WC.substr(0,WC.length-1);
          WC = WC + ' } \n';
       }
       if(cont == 0 || forma.wc4e.value == 0 || forma.wc4e.value == "")
          WC = '';
 }
 forma.comments4e.value = WC + PUMP + HIDRO + TANK + CISTERNA + APAIRE + WM;
}
function fWC(forma){
   if(fvalNumericInt(forma.wc4e)!=true || forma.wc4e.value == ""){
         WC = '';
         forma.wc4e.value = '';
         forma.N.disabled = true; 
         forma.O.disabled = true; 
         forma.NA.disabled = true; 
         forma.HNA.disabled = true; 
         forma.FED.disabled = true; 
         forma.FV.disabled = true; 
         forma.CT.disabled = true; 
         forma.NSP.disabled = true;
   }else{
         forma.N.disabled = false; 
         forma.O.disabled = false; 
         forma.NA.disabled = false; 
         forma.HNA.disabled = false; 
         forma.FED.disabled = false; 
         forma.FV.disabled = false; 
         forma.CT.disabled = false; 
         forma.NSP.disabled = false; 
    }
    fCommentsWC(forma);
}
function fCommentsPUMP(forma){
var TA = '';
var Q = '';
var N = '';

var cont = 0;
 for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text") {
           if(elem.name == "TAP"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.bomba4e.value)){
                   elem.value = "";
				   TA = "";
                   //return false;
                }else{ 
                      TA = ' ' + elem.value+ ' BOMBA TIRANDO AGUA |' ;
                      cont++;
                }
            }
          }
          if(elem.name == "QP"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.bomba4e.value)){
                   elem.value = "";
				   Q = "";
                   //return false;
                }else{ 
                      Q = ' ' + elem.value+ ' BOMBA QUEMADA |' ;
                      cont++;
                }
            }
          }
          if(elem.name == "NP" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.bomba4e.value)){
                   elem.value = "";
				   N = "";
                   //return false;
                }else{ 
                      N = ' ' +elem.value+ ' BOMBA NORMAL |';
                      cont++;
                 }
           }
          }
       }
       if(forma.bomba4e.value > 0){
          PUMP = '*BOMBA:' + ' { ' + TA + Q + N;
          PUMP = PUMP.substr(0,PUMP.length-1);
          PUMP = PUMP + ' } \n';
        }
       if(cont == 0 || forma.bomba4e.value == 0 || forma.bomba4e.value == "")
          PUMP = '';
 }
 forma.comments4e.value = WC + PUMP + HIDRO + TANK + CISTERNA + APAIRE + WM;
}
function fPUMP(forma){
   if(fvalNumericInt(forma.bomba4e)!=true || forma.bomba4e.value == ""){
         PUMP = '';
         forma.bomba4e.value = '';
         forma.TAP.disabled = true; 
         forma.QP.disabled = true; 
         forma.NP.disabled = true; 
   }else{
         forma.TAP.disabled = false; 
         forma.QP.disabled = false;
         forma.NP.disabled = false;
    }
    fCommentsPUMP(forma);
}
function fCommentsHIDRO(forma){
var TA = '';
var Q = '';
var PP = '';
var MME = '';
var N = '';
var cont = 0;



 for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text") {
           if(elem.name == "TA"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.hidro4e.value)){
                   elem.value = "";
				   TA = "";
                   //return false;
                }else{ 
                      TA = ' '+elem.value+' HIDRO TIRANDO AGUA |';
                      cont++;
                }
            }
          }
          if(elem.name == "Q"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.hidro4e.value)){
                   elem.value = "";
				   Q = "";
                   //return false;
                }else{ 
                      Q =' ' +elem.value+ ' HIDRO QUEMADO |';
                      cont++;
                }
            }
          }  
         
           if(elem.name == "PP"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.hidro4e.value)){
                   elem.value = "";
				   PP = "";
                   //return false;
                }else{ 
                      PP = ' ' +elem.value+ ' HIDRO PIERDE PRESION |';
                      cont++;
                }
            }
          }
          if(elem.name == "MME"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.hidro4e.value)){
                   elem.value = "";
				   MME = "";
                   //return false;
                }else{ 
                      MME = ' ' + elem.value+' HIDRO MANOMETRO EN MAL ESTADO |';
                      cont++;
                }
            }
          }
          if(elem.name == "NH" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.hidro4e.value)){
                   elem.value = "";
				   N = "";
                   //return false;
                }else{ 
                      N = ' ' + elem.value+ ' HIDRO NORMAL |';
                      cont++;
                 }
           }
          }
       }
       if(forma.hidro4e.value > 0){
          HIDRO = '*HIDRO:' + ' { ' + TA + Q + PP + MME + N;
          HIDRO = HIDRO.substr(0,HIDRO.length-1);
          HIDRO = HIDRO + ' } \n';
       }
       if(cont == 0 || forma.hidro4e.value == 0 || forma.hidro4e.value == "")
          HIDRO = '';
 }
 forma.comments4e.value = WC + PUMP + HIDRO + TANK + CISTERNA + APAIRE + WM;
}
function fHIDRO(forma){
   if(fvalNumericInt(forma.hidro4e)!=true || forma.hidro4e.value == ""){
         PUMP = '';
         forma.hidro4e.value = '';
         forma.TA.disabled = true; 
         forma.Q.disabled = true; 
         forma.PP.disabled = true; 
         forma.MME.disabled = true; 
         forma.NH.disabled = true; 
   }else{
         forma.TA.disabled = false; 
         forma.Q.disabled = false;
         forma.PP.disabled = false; 
         forma.MME.disabled = false;
         forma.NH.disabled = false;
    }
    fCommentsHIDRO(forma);
}
function fCommentsTANK(forma){
var NSPS = '';
var NSPP = ''; 
var PME = '';
var VNS = '';
var VS = '';
var FANA = ''; 
var FS = '';
var DA = '';
var F = '';
var CHNS = '';
var CHRA = '';
var S = '';
var E = '';
var N = '';
var cont = 0;
 for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text") {
           if(elem.name == "NSPS"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   NSPS = "";
                   //return false;
                }else{ 
                      NSPS = ' ' +elem.value+ ' TINACO NSP/CHECAR POR TENER LA TAPA SELLADA |';
                      cont++;
                }
            }
          }
          if(elem.name == "NSPP"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   NSPP = "";
                   //return false;
                }else{ 
                      NSPP = ' ' +elem.value+ ' TINACO NSP/CHECAR TAPA MUY PESADA |';
                      cont++;
                }
            }
          }  
          if(elem.name == "PME"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                  elem.value = "";
				  PME = "";
                  //return false;
                }else{ 
                      PME = ' ' +elem.value+ ' TINACO PICHANCHA EN MAL ESTADO |'
                      cont++;
                }
            }
          }
          if(elem.name == "VNS"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   VNS = "";
                   //return false;
                }else{ 
                      VNS = ' ' + elem.value+ ' TINACO VALVULA NO SELLA |';
                      cont++;
                 }
            }
          }
        if(elem.name == "VS"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                  elem.value = "";
				  VS = "";
                 //return false;
                }else{ 
                      VS = ' ' + elem.value+ ' TINACO VALVULA SUELTA |';
                      cont++;
                 }
            }
          }
            if(elem.name == "FANA" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   FANA = "";
                   //return false;
                }else{ 
                      FANA = ' ' +elem.value+' TINACO FLOTADOR ABAJO DEL NIVEL DEL AGUA |';
                      cont++;
                 }
           }
          }
            if(elem.name == "FS" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   FS = "";
                   //return false;
                }else{ 
                      FS =' '+elem.value+' TINACO FLOTADOR SUELTO |';
                      cont++;
                 }
           }
          }
           if(elem.name == "DA" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   DA = "";
                   //return false;
                }else{ 
                      DA = ' ' +elem.value+' TINACO DERRAMANDOSE EL AGUA |';
                      cont++;
                 }
           }
          }
           if(elem.name == "F" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   F = "";
                   //return false;
                }else{ 
                      F = ' ' +elem.value+' TINACO FISURA EN TINACO O CISTERNA |';
                      cont++;
                 }
           }
          }
           if(elem.name == "CHNS" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   CHNS = "";
                   //return false;
                }else{ 
                      CHNS = ' ' + elem.value+' TINACO LLAVE SHECK NO SELLA |';
                      cont++;
                 }
           }
          }
           if(elem.name == "CHRA" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   CHRA = "";
                   //return false;
                }else{ 
                      CHRA = ' ' +elem.value+ ' TINACO LLAVE SHECK NO FUNCIONA SE REGRESA EL AGUA |';
                      cont++;
                 }
           }
          }
          if(elem.name == "S" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   S = "";
                   //return false;
                }else{ 
                      S = ' '+ elem.value+' TINACO EN SUPERFICIE |' ;
                      cont++;
                 }
           }
          }
            if(elem.name == "E" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   E = "";
                   //return false;
                }else{ 
                      E = ' '+ elem.value+' TINACO ENTERRADO |';
                      cont++;
                 }
           }
          }
            if(elem.name == "NT" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.tanque4e.value)){
                   elem.value = "";
				   N = "";
                   //return false;
                }else{ 
                      N = ' '+elem.value+' TINACO NORMAL |';
                      cont++;
                 }
           }
          }
       }
       if(forma.tanque4e.value > 0){
          TANK = '*TINACOS:' + ' { ' + NSPS + NSPP + PME + VNS + VS + FANA + FS + DA + F + CHNS + CHRA + S + E + N;
          TANK = TANK.substr(0,TANK.length-1);
          TANK = TANK + ' } \n';
       }
       if(cont == 0 || forma.tanque4e.value == 0 || forma.tanque4e.value == "")
          TANK = '';
 }
 forma.comments4e.value = WC + PUMP + HIDRO + TANK + CISTERNA + APAIRE + WM;
}
function fTANK(forma){
   if(fvalNumericInt(forma.tanque4e)!=true || forma.tanque4e.value == ""){
         TANK = '';
         forma.tanque4e.value = '';
         forma.NSPS.disabled = true; 
         forma.NSPP.disabled = true; 
         forma.PME.disabled = true; 
         forma.VNS.disabled = true; 
         forma.VS.disabled = true; 
         forma.FANA.disabled = true; 
         forma.FS.disabled = true; 
         forma.DA.disabled = true;
         forma.F.disabled = true;
         forma.CHNS.disabled = true;
         forma.CHRA.disabled = true;
         forma.E.disabled = true;
         forma.S.disabled = true;
         forma.NT.disabled = true;
   }else{
         forma.NSPS.disabled = false; 
         forma.NSPP.disabled = false; 
         forma.PME.disabled = false; 
         forma.VNS.disabled = false; 
         forma.VS.disabled = false; 
         forma.FANA.disabled = false; 
         forma.FS.disabled = false; 
         forma.DA.disabled = false; 
         forma.F.disabled = false;
         forma.CHNS.disabled = false;
         forma.CHRA.disabled = false; 
         forma.S.disabled = false;
         forma.E.disabled = false;
         forma.NT.disabled = false; 
    }
    fCommentsTANK(forma);
}
function fCommentsCISTERNA(forma){
var NSPS = '';
var NSPP = ''; 
var PME = '';
var VNS = '';
var VS = '';
var FANA = ''; 
var FS = '';
var DA = '';
var F = '';
var CHNS = '';
var CHRA = '';
var N = '';
var cont = 0;
 for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text") {
           if(elem.name == "NSPS2"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   NSPS = "";
                   //return false;
                }else{ 
                      NSPS =' '+elem.value+ ' CISTERNA NSP/CHECAR POR TENER LA TAPA SELLADA |';
                      cont++;
                }
            }
          }
          if(elem.name == "NSPP2"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   NSPP = "";
                   //return false;
                }else{ 
                      NSPP = ' ' + elem.value+' CISTERNA NSP/CHECAR TAPA MUY PESADA |' ;
                      cont++;
                }
            }
          }  
          if(elem.name == "PME2"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                  elem.value = "";
				  PME = "";
                  //return false;
                }else{ 
                      PME = ' ' + elem.value+' CISTERNA PICHANCHA EN MAL ESTADO |' ;
                      cont++;
                }
            }
          }
          if(elem.name == "VNS2"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   VNS = "";
                   //return false;
                }else{ 
                      VNS = ' ' +elem.value+' CISTERNA VALVULA NO SELLA |';
                      cont++;
                 }
            }
          }
        if(elem.name == "VS2"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                  elem.value = "";
				  VS = "";
                 //return false;
                }else{ 
                      VS = ' '+elem.value+' CISTERNA VALVULA SUELTA |';
                      cont++;
                 }
            }
          }
            if(elem.name == "FANA2" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   FANA = "";
                   //return false;
                }else{ 
                      FANA = ' ' +elem.value+' CISTERNA FLOTADOR ABAJO DEL NIVEL DEL AGUA |';
                      cont++;
                 }
           }
          }
            if(elem.name == "FS2" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   FS = "";
                   //return false;
                }else{ 
                      FS = ' '+ elem.value+' CISTERNA FLOTADOR SUELTO |' ;
                      cont++;
                 }
           }
          }
           if(elem.name == "DA2" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   DA = "";
                   //return false;
                }else{ 
                      DA =' '+ elem.value+' CISTERNA DERRAMANDOSE EL AGUA |';
                      cont++;
                 }
           }
          }
           if(elem.name == "F2" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   F = "";
                   //return false;
                }else{ 
                      F = ' ' + elem.value+' CISTERNA FISURA EN TINACO O CISTERNA |' ;
                      cont++;
                 }
           }
          }
           if(elem.name == "CHNS2" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   CHNS = "";
                   //return false;
                }else{ 
                      CHNS = ' '+ elem.value+' CISTERNA LLAVE SHECK NO SELLA |' ;
                      cont++;
                 }
           }
          }
           if(elem.name == "CHRA2" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   CHRA = "";
                   //return false;
                }else{ 
                      CHRA = ' '+ elem.value+' CISTERNA LLAVE SHECK NO FUNCIONA SE REGRESA EL AGUA |' ;
                      cont++;
                 }
           }
          }
           if(elem.name == "NC" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.cisterna4e.value)){
                   elem.value = "";
				   N = "";
                   //return false;
                }else{ 
                      N =' '+ elem.value+' CISTERNA NORMAL |' ;
                      cont++;
                 }
           }
          }
       }
       if(forma.cisterna4e.value > 0){
          CISTERNA = '*CISTERNAS:' + ' { ' + NSPS + NSPP + PME + VNS + VS + FANA + FS + DA + F + CHNS + CHRA + N;
          CISTERNA = CISTERNA.substr(0,CISTERNA.length-1);
          CISTERNA = CISTERNA + ' } \n';
        }
       if(cont == 0 || forma.cisterna4e.value == 0 || forma.cisterna4e.value == "")
          CISTERNA = '';
 }
 forma.comments4e.value = WC + PUMP + HIDRO + TANK + CISTERNA + APAIRE + WM;
}
function fCISTERNA(forma){
   if(fvalNumericInt(forma.cisterna4e)!=true || forma.cisterna4e.value == ""){
         CISTERNA = '';
         forma.cisterna4e.value = '';
         forma.NSPS2.disabled = true; 
         forma.NSPP2.disabled = true; 
         forma.PME2.disabled = true; 
         forma.VNS2.disabled = true; 
         forma.VS2.disabled = true; 
         forma.FANA2.disabled = true; 
         forma.FS2.disabled = true; 
         forma.DA2.disabled = true;
         forma.F2.disabled = true;
         forma.CHNS2.disabled = true;
         forma.CHRA2.disabled = true;
         forma.NC.disabled = true;
   }else{
         forma.NSPS2.disabled = false; 
         forma.NSPP2.disabled = false; 
         forma.PME2.disabled = false; 
         forma.VNS2.disabled = false; 
         forma.VS2.disabled = false; 
         forma.FANA2.disabled = false; 
         forma.FS2.disabled = false; 
         forma.DA2.disabled = false; 
         forma.F2.disabled = false;
         forma.CHNS2.disabled = false;
         forma.CHRA2.disabled = false; 
         forma.NC.disabled = false; 
    }
    fCommentsCISTERNA(forma);
}
function fTipoRiego(forma){
if(parseFloat(forma.jardin4e.value) > 0)
   forma.irrigationType4e.disabled=false;
else
   forma.irrigationType4e.disabled=true;
}

function fBtnPopUp( forma ){
	var w=800;  
	var h=400;
	var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
	var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
	var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
    window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
    forma.target = '_detail';
    forma.axn.value = 'cambiarServicios';
    forma.submit();
    forma.target = '_self';
}

function fChangeComboTarifa(forma){       
    forma.axn.value = 'cambiarServicios';
    forma.submit();
    forma.target = '_self';
}


function HabilitaCheck(valor,forma){
var elems = forma.elements;
    for(var j = 0; j<elems.length; j++ ){
		if(elems[j].type == 'checkbox' && elems[j].name != 'cbAll'){
			var cbIdTmp = elems[j].value;
			var sSepara = cbIdTmp.split("=")[1];
			sSepara = sSepara.split("}")[0];
			if(valor == sSepara){
				elems[j].checked=true;		
			}		
		}
	}	

}

function fBtnGuardarServicios(forma){
    forma.bandTarifa2.value="false";
	if(forma.tarifaCombo.value=="-1")
		alert("*Tarifa (Debe seleccionar al menos una tarifa)");
	else{
		if(forma.prioridadTemporal.value<forma.prioridadCuenta.value){
			//alert("*Prioridad (Debe de seleccionar una tarifa con mayor o igual prioridad que la que tiene actualmente la cuenta)");
			
			
						var iFlag = 0;
			var imprime=0;
			
				var elems = forma.elements;
				for(var i = 0; i < elems.length; i++){
					if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
						if(elems[i].checked) iFlag++;
						
					}
				}
				if(iFlag >= 1){
						alert("*Se recomienda reportar este cambio de tarifa a PADRÓN para el cambio correspondiente");
						forma.bandTarifa2.value="true";
						forma.axn.value = 'guardarServicios';
						forma.submit();
				}
				else
					alert("*Servicios (Debe seleccionar al menos un servicio)");				
		}
		else{
			var iFlag = 0;
			var imprime=0;
			
				var elems = forma.elements;
				for(var i = 0; i < elems.length; i++){
					if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
						if(elems[i].checked) iFlag++;
						
					}
				}
				if(iFlag >= 1){
						forma.axn.value = 'guardarServicios';
						forma.submit();
				}
				else
					alert("*Servicios (Debe seleccionar al menos un servicio)");				

			
			
		//	var conElems = 0;
			
			
			
		//	for(var j = 0; j<elems[i].forms[0].cbId.length; j++ ){
		//		if(elems.forms[0].cbId[j].checked==true)
			//		conElems++;
			//}
			//alert(conElems);
			//if(conElems>0){
			//	forma.axn.value = 'guardarServicios';
			//	forma.submit();
			//}
			//else
			//	alert("*Servicios (Debe seleccionar al menos un servicio)");
	}
	}
	
}

function cerrarPopUp(){
 window.close();
}


var bandCtrl = false;
function hotkeyInspecciones2(event,forma)
{	//alert(document.forms[0].botonGuardar);
	// alert(document.forms[0].axn.value);
    switch ( obtenTecla(event) ){
        case 17 :   bandCtrl = false;    //Tecla CTRL
                    break;
    }
}

function hotkeyInspecciones(event,forma)
{
    switch ( obtenTecla(event) ){
        case 17  :                       //Tecla CTRL      
                    bandCtrl = true;
                    break;
        case 71  :  if(bandCtrl){        //Tecla G
					if(forma.axn.value=="self.edit" || forma.axn.value=="cambiarServicios")
						if(forma.botonGuardar.disabled==false)
							fBtnGuardarResultadoInspeccion(forma);
                    bandCtrl = false;
                    }
                    //window.event.keyCode = 36;
                    break;
    }
}

function fCancelar(forma){
var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag >= 1){  
            forma.axn.value = 'cancelaIns';
            forma.submit();		
            return true;
	}else{  
		alert("No hay Registros Seleccionados");
	}
    return false;
}


function fAPAIRE(forma){
   if(fvalNumericInt(forma.apAire4e)!=true || forma.apAire4e.value == ""){
         APAIRE = '';
         forma.apAire4e.value = '';
         forma.D.disabled = true; 
         forma.SU.disabled = true; 
         forma.CF.disabled = true; 
		 forma.CTAA.disabled = true; 
		 forma.NAA.disabled = true; 
   }else{
         forma.D.disabled = false; 
         forma.SU.disabled = false;
         forma.CF.disabled = false;
		 forma.CTAA.disabled = false;
		 forma.NAA.disabled = false;
    }
    fCommentsAPAIRE(forma);
}

function fCommentsAPAIRE(forma){
var D = '';
var SU = '';
var CF = '';
var CT = '';
var N = '';
var cont = 0;
 for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text") {
           if(elem.name == "D"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.apAire4e.value)){
                   elem.value = "";
				   D = "";
                   //return false;
                }else{ 
                      D = ' '+ elem.value+' AP. AIRE DESCONECTADO |' ;
                      cont++;
                }
            }
          }
          if(elem.name == "SU"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.apAire4e.value)){
                   elem.value = "";
				   SU = "";
                   //return false;
                }else{ 
                      SU =' '+ elem.value+' AP. AIRE SIN USO |' ;
                      cont++;
                }
            }
          }
          if(elem.name == "CF" ){
            if( elem.value != "" ){
                 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.apAire4e.value)){
                   elem.value = "";
				   CF = "";
                   //return false;
                }else{ 
                      CF =' '+ elem.value+' AP. AIRE CON FUGA |' ;
                      cont++;
                 }
           }
          }
		if(elem.name == "CTAA" ){
					if( elem.value != "" ){
						 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.apAire4e.value)){
						   elem.value = "";
						   CT = "";
						   //return false;
						}else{ 
							  CT = ' ' + elem.value+' AP. AIRE C/TINA |' ;
							  cont++;
						 }
				   }
				  }
		if(elem.name == "NAA" ){
					if( elem.value != "" ){
						 if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0 || parseInt(elem.value) > parseInt(forma.apAire4e.value)){
						   elem.value = "";
						   N = "";
						   //return false;
						}else{ 
							  N =' '+ elem.value+' AP. AIRE NORMAL |' ;
							  cont++;
						 }
				   }
				  }
       }
       if(forma.apAire4e.value > 0){
          APAIRE = '*AP. DE AIRE:' + ' { ' + D + SU + CF + CT + N;
          APAIRE = APAIRE.substr(0,APAIRE.length-1);
          APAIRE = APAIRE + ' } \n';
       }
       if(cont == 0 || forma.apAire4e.value == 0 || forma.apAire4e.value == "")
          APAIRE = '';
 }
 forma.comments4e.value = WC + PUMP + HIDRO + TANK + CISTERNA + APAIRE + WM;
}


function fWM(forma){
	if(fvalNumericInt(forma.washingMachine4e)!=true || forma.washingMachine4e.value == "" || forma.washingMachine4e.value == 0){
		forma.combolavadoras4e.disabled=true;
		if(forma.washingMachine4e.value != 0)
			forma.washingMachine4e.value="";
		WM = '';
	}
	else{
		forma.combolavadoras4e.disabled=false;
	}
	fCommentsWM(forma);
}

function fCommentsWM(forma){

var cad="";


if (forma.combolavadoras4e.value==0)
	cad = forma.washingMachine4e.value+ " LAVADORA AUTOMATICA ";
if (forma.combolavadoras4e.value==1)
	cad = forma.washingMachine4e.value+ " LAVADORA DE 1 TINA ";
if (forma.combolavadoras4e.value==2)
	cad = forma.washingMachine4e.value+ " LAVADORA DE 2 TINAS " ;
	
	/*switch (forma.combolavadoras4e.value){
		case 0:{cad = "LAVADORA AUTOMATICA";break;}
		case 1:{cad = "LAVADORA DE 1 TINA";break;}
		case 2:{cad = "LAVADORA DE 2 TINAS";break;}
	}*/


	 if(forma.washingMachine4e.value > 0)
		WM = '*LAVADORAS:' + ' {  ' + cad + '  } \n';
	if(forma.washingMachine4e.value == 0 || forma.washingMachine4e.value == "")
		WM = '';
	
forma.comments4e.value = WC + PUMP + HIDRO + TANK + CISTERNA + APAIRE + WM;
}

/*Funcion para validar que el usuario dio un enter sobre alguno 
de los objetos del form y asi detonar el submit de la pagina.
*/
function submitUser(event, forma){
    if(obtenTecla(event)== "13"){ 
        fBtnValBuscarInsp(event,forma);
        return false;
    }
    return true;
}

function fCheckAll(controles,estado,nameLike){
	for(var i = 0; i < controles.length; i++)
		if(controles[i].type == 'checkbox')
			if(nameLike){
				if(controles[i].name.indexOf(nameLike) != -1) controles[i].checked=estado;
			}else controles[i].checked=estado;
}

function checkIt(cb,estado){
	if(!estado) cb.checked = estado;
}

function fActivo(img){
    if(img.src)
         img.src = img.src.replace(/1.gif/,'2.gif');
    return true;
}
function fInactivo(img){
    if(img.src)
        img.src = img.src.replace(/2.gif/,'1.gif');
    return true;
}