function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}
function fBtnEncuentraCuentaM(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","micromedicion.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnAlta(forma){
//forma.accId.value="";
//forma.folId.value="";
fBtnAgregarSelf(forma);
}


function checkCancelada(control,check,forma){
	
    if(control.value=='CANCELADA'){
    return 0;
    }
	return 1;

}
function fBtnAltasMasivas(forma){
	
    var bFlag = false;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				checkPreorden(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
                        if(notPreorden==0){
			forma.axn.value = 'altaMasiva';
			forma.submit();	
                        }else{alert("Seleccione registros con Estatus de PREORDEN o ACLARACIONES únicamente"); 
                         
                         }
	}else{
		alert("Seleccione uno o mas registros.");
	}
	return false;
}
function fBtnEncuentraCuenta(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","automaticFind");
addNewField(forma,"actionRet","micromedicion.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function onEnter(forma,control){
band=true;
cad="";
forma.botonGuardar.disabled="false";
/*forma.imgBtn.src="img/botonguardar3.gif";
forma.imgBtn.alt="";*/
if(window.event.keyCode=='13'){
forma.botonGuardar.disabled="true";
//forma.imgBtn.src="img/botonguardar1.gif";
if(control=="accId" && forma.accId.value!=""){
		 var accId = parseInt(forma.accId.value);
		 if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)";}
		 if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)"};
         if(band==true) fBtnSubmit(forma,'findAccount');
        }else{  forma.botonGuardar.disabled="false";
                /*forma.imgBtn.src="img/botonguardar3.gif";
                forma.imgBtn.alt="";*/
             }
		if(band==false){
		forma.botonGuardar.disabled="false";
                /*forma.imgBtn.src="img/botonguardar3.gif";
		forma.imgBtn.alt="";*/
		alert("Verifique los siguientes campos:\n\n"+cad);
		}
    }
}
function findAutomatic(forma){
band=true;
cad="";
forma.botonGuardar.disabled="false";
/*forma.imgBtn.src="img/botonguardar3.gif";
forma.imgBtn.alt="";*/
forma.botonGuardar.disabled="true";
//forma.imgBtn.src="img/botonguardar1.gif";
if(forma.accId.value!=""){
		 var accId = parseInt(forma.accId.value);
		 if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)";}
		 if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)"};
         if(band==true) fBtnSubmit(forma,'findAccount');
        }else{  forma.botonGuardar.disabled="false";
                forma.imgBtn.src="img/botonguardar3.gif";
                forma.imgBtn.alt="";
             }
		if(band==false){
		forma.botonGuardar.disabled="false";
        forma.imgBtn.src="img/botonguardar3.gif";
		forma.imgBtn.alt="";
		alert("Verifique los siguientes campos:\n\n"+cad);
		}
}
function deshabilitaAlta(forma){
 forma.botonGuardar.disabled="false";
/*forma.imgBtn.src="img/botonguardar3.gif";
 forma.imgBtn.alt="";*/
}

function fBtnValBuscarMicro(forma){
band=true;
cad="";
if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
var accId = parseInt(forma.accId.value);
if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
if(fvalNumericInt(forma.notmInicial)!=true){band=false;cad+="*NOTM Inicial (Debe ser numérico)\n\n";}
var notmInicial = parseInt(forma.notmInicial.value);
if(notmInicial==0){band=false;cad+="*NOTM Inicial (Debe ser mayor que 0)\n\n";}
if(fvalNumericInt(forma.notmFinal)!=true){band=false;cad+="*NOTM Final (Debe ser numérico)\n\n";}
var notmFinal = parseInt(forma.notmFinal.value);
if(notmFinal==0){band=false;cad+="*NOTM Final (Debe ser mayor que 0)\n\n";}
if(fvalNumericInt(forma.mesesAdeudoInicial)!=true){band=false;cad+="*Meses de Adeudo Inicial (Debe ser numérico)\n\n";}
if(forma.mesesAdeudoFinal.value != ""){
var a = parseInt(forma.mesesAdeudoInicial.value);
var b = parseInt(forma.mesesAdeudoFinal.value);
if(a>b){band=false;cad+="Meses de Adeudo Inicial debe ser menor que Meses de Adeudo Final"}}
if(fvalNumericInt(forma.mesesAdeudoFinal)!=true){band=false;cad+="*Meses de Adeudo Final (Debe ser numérico)\n\n";}
if( forma.notmInicial.value == "" && forma.notmFinal.value != "" || forma.fechaAltaInicial.value == "" && forma.fechaAltaFinal.value != "" ||
    forma.fechaRealizacionInicial.value == "" && forma.fechaRealizacionFinal.value != "" ||
    forma.fechaInstInicial.value == "" && forma.fechaInstFinal.value != "")
{band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos\n\n";}
if(forma.notmFinal.value != ""){
    var no1 = parseInt(forma.notmInicial.value);
    var no2 = parseInt(forma.notmFinal.value);
    if(no1 > no2)
            {band=false;cad+="NOTM Incial debe ser menor a NOTM Final\n\n"}}
if(band!=false){
var band1fecha;var band2fecha;var band3fecha;
if(forma.fechaAltaInicial.value != ""){
  var b2 = fvalidarFecha(forma.fechaAltaInicial);
   if(forma.fechaAltaFinal.value != ""){
  var b3 = fvalidarFecha(forma.fechaAltaFinal);}
  if(b2 != false &&  b3 != false ){
   band1fecha=true;
 //  fBtnSubmit(forma,'find');
  }else band1fecha=false;
}
if(forma.fechaRealizacionInicial.value != ""){
  var b4 = fvalidarFecha(forma.fechaRealizacionInicial);
   if(forma.fechaRealizacionFinal.value != ""){
  var b5 = fvalidarFecha(forma.fechaRealizacionFinal);}
  if(b4 != false &&  b5 != false ){
   band2fecha=true;
 //  fBtnSubmit(forma,'find');
  }else band2fecha=false;
}
if(forma.fechaInstInicial.value != ""){
  var b6 = fvalidarFecha(forma.fechaInstInicial);
   if(forma.fechaInstFinal.value != ""){
  var b7 = fvalidarFecha(forma.fechaInstFinal);}
  if(b6 != false &&  b7 != false ){
    band3fecha=true;
 //  fBtnSubmit(forma,'find');
  }else band3fecha=false;
}
if(band1fecha==false || band2fecha==false || band3fecha==false){} else
  {
  
   if(forma.accId.value=="" && forma.notmInicial.value=="" && forma.notmFinal.value=="" && forma.fechaAltaInicial.value==""
      && forma.fechaAltaFinal.value=="" && forma.fechaInstInicial.value=="" && forma.fechaInstFinal.value=="" && forma.fechaRealizacionInicial.value==""
	  && forma.fechaRealizacionFinal.value=="" && forma.mesesAdeudoInicial.value==""  && forma.mesesAdeudoFinal.value==""
	  && forma.meter.value=="" && forma.diametro.value=="-1" && forma.tipoMedidor.value=="-1"  && forma.originDep.value=="-1"
	  && forma.colonia.value=="-1" && forma.subsistema.value == "-1" && forma.sector.value == "-1" && forma.anomaly.value=="-1"
	  && forma.trabajo.value=="-1" && forma.motivo.value=="-1" && forma.fontanero.value=="-1" && forma.result.value=="-1"
	  && forma.condicionamiento.value==" " && forma.status.value==" " && forma.tarifa.value=="-1"){
		alert("Debe de especificar al menos un parámetro de búsqueda");
	  }
	  else{
		forma.botBuscar.disabled=true;
		forma.imgBuscar.src="img/botonejecutar3.gif";
		forma.imgBuscar.alt="";
		fBtnSubmit(forma,'find');
	  }
  }
}
else alert("Verifique los siguientes campos:\n\n"+cad);  
}

function valCamposAltaMicro(forma,valAnomaly,valTrabajo){
cad="";
band=true;
//if(forma.anomaly4e.value==valAnomaly && forma.trabajo4e.value !=valTrabajo){band=false;cad+="*Trabajo (Debe seleccionar cambio de medidor)\n\n";}
if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
var accId = parseInt(forma.accId.value);
if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)";}
if(forma.accId.value==""){band=false;cad+="*Cuenta (No puede ir vacío)\n  Haga su búsqueda nuevamente por favor";}
if(band==true)fBtnSendSelf(forma)
else alert("Verifique los siguientes campos:\n\n"+cad);
}

function fBtnCancelarAlta(forma){
forma.axn.value='cancelar';
forma.submit();
}

function actMotivo(forma){
	if(forma.condicionamiento4e.checked){
		forma.checkcondicionamiento4e.value="1";
		forma.motivo4e.disabled=false;
	}
	else{
		forma.checkcondicionamiento4e.value="0";
		forma.motivo4e.disabled=true;
	}
}

function actConversion(forma){
	if(forma.conversionEquipo.checked){
		forma.checkConversionEquipo.value="1";
		forma.equipoConversion.disabled=false;
	}
	else{
		forma.checkConversionEquipo.value="0";
		forma.equipoConversion.disabled=true;
	}
}

function fBtnGuardarResultadoMicromedicion(forma,c,estatus,pruebas,instalado,valReinstalacion,baja,reparacion,jobObservaciones){
    cad="";
    band=true;
    var jobFlag = forma.trabajo4e2.value;
    var trabajo = jobFlag;
    trabajo = trabajo.split("_")[0];
    jobFlag = jobFlag.split("_")[1];
    c=(document.getElementById("estatusactualmedidorinstalado").innerHTML);
    if((c==pruebas || c==instalado) && forma.estatusInsCombo4e.value!=valReinstalacion)
            {band=false;cad+="*Estatus Destino Medidor Instalado  (Debe estar en estatus REINSTALACION)\n\n";}
    if((c==baja))
            {band=false;cad+="*El medidor seleccionado esta dado de baja, no se puede instalar, favor de verificar\n\n";}
    //if((c==reparacion))
    //	{band=false;cad+="*El medidor seleccionado esta en reparación, no se puede instalar, favor de verificar\n\n";}
    if(c!=''){
            if(forma.fechaInstalacion4e.value=="" && estatus=="EN CAMPO"){band=false;cad+="*Fecha de Instalacion (No debe de ser vacio)\n\n";}
    }
    var a = (document.getElementById("marcamedidorretirado").innerHTML);
    var b = (document.getElementById("marcamedidorinstalado").innerHTML);
    
    if(a != ""){
            if(forma.lecturaRet4e.value=="" && estatus=="EN CAMPO" && (jobFlag == 0 || jobFlag == 1) ){band=false;cad+="*Lectura del Medidor Retirado (No debe ser vacio)\n\n";}
    }
    else
    {
            if(forma.lecturaRet4e.value!="" && estatus=="EN CAMPO" /*&& jobFlag == 1*/){band=false;cad+="*Lectura del Medidor Retirado (Debe ser vacio)\n\n";}
    }
    if(b!=""){
            if(forma.lecturaIns4e.value=="" && estatus=="EN CAMPO" /*&& jobFlag == 1*/){band=false;cad+="*Lectura del Medidor Instalado (No debe ser vacio)\n\n";}
    }
    else
    {
            if(forma.lecturaIns4e.value!="" && estatus=="EN CAMPO" /*&& jobFlag == 1*/){band=false;cad+="*Lectura del Medidor Instalado (Debe ser vacio)\n\n";}
    }
    
    //if(forma.job4e.value=="CAMBIO DE MEDIDOR"){alert("ABRIR EL POP UP PARA GENERAR CARGOS");}
    if(jobFlag == 1 && estatus=="EN CAMPO" && b==""){band=false;cad+="*El Medidor Instalado no puede ir vacío\n\n";}
    if(fvalNumericInt(forma.micId4e)!=true){band=false;cad+="*NOTM (Debe ser numérico)\n\n";}
    if(forma.micId4e.value==""){band=false;cad+="*NOTM (No debe ser vacio)\n\n";}
    if(fvalNumericInt(forma.promsug4e)!=true){band=false;cad+="*Promedio Sugerido (Debe ser númerico)\n\n";}
    if(fvalNumericInt(forma.promfijo4e)!=true){band=false;cad+="*Consumo Sugerido (Debe ser númerico)\n\n";}
    //if(fvalNumericInt(forma.lecturaRet4e)!=true){band=false;cad+="*Lectura del Medidor Retirado (Debe ser númerico)\n\n";}
    //if(fvalNumericInt(forma.lecturaIns4e)!=true){band=false;cad+="*Lectura del Medidor Instalado (Debe ser númerico)\n\n";}
    if(forma.otro4e.checked){
            if(forma.nomina4e.value==""){band=false;cad+="Nómina (No debe ser vacio)\n\n";}
    }
    if(band==true)
    {
     if(fvalidarFecha(forma.fechaRealizacion4e)!=true){}
     else{
            //if(c==""){
            //	forma.fechaInstalacion4e.value="";
            //	alert("La fecha de instalacion no sera guardada. No se ha seleccionado un medidor.");
            //}
            //if(trabajo==jobObservaciones)
                //alert("El trabajo es una observación, no se retirará y/o  instalará ningun medidor");
            if(jobFlag==2)
                    alert("Advertencia, no se retirará y/o  instalará ningun medidor");
            if(estatus=="TERMINADA"){
                forma.bandTerminada.value=1;
                forma.result4e2.value=forma.result4e.value;
                alert("La órden de trabajo tiene estatus TERMINADA, unicamente se actualizará el campo Observaciones");
            }
            else
                forma.bandTerminada.value=0;
            var sTmp = (document.getElementById("medidorinstalado").innerHTML);
            sTmp = sTmp.replace(/\s*[\r\n][\r\n \t]*/g, "");
            sTmp = sTmp.replace(' ','');
            if(sTmp=="")
                forma.bandBorraIns.value=0;
            else
                forma.bandBorraIns.value=1;
            forma.botonGuardar.disabled=true;
            forma.imgBtn.src="img/botonguardar3.gif";
            forma.imgBtn.alt="";
            if(estatus!="TERMINADA"){//ya esta deshabilitada
                forma.botonOtrosCargos.disabled=true;
                forma.imgOtrosCargos.src="img/botonahorrar3.gif";
                forma.imgOtrosCargos.alt="";
            }
        var inptConversion = forma.conversionEquipo;
        if (inptConversion != null) {
            if (inptConversion.checked) {
                inptConversion.value = "1";
            } else {
                inptConversion.value = "0";
            }
        }
        fBtnSendMicromedicion(forma)
     }
    }
    else alert("Verifique los siguientes campos:\n\n"+cad);
    return false;
}


function fBtnSendMicromedicion(forma)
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
function onEnterNomina(event, forma,control){
    if( obtenTecla(event) =='13'){
        forma.nomina4e.disabled=false;
        if(forma.nomina4e.value!=""){
            var sTmp = (document.getElementById("medidorinstalado").innerHTML);
            sTmp = sTmp.replace(/\s*[\r\n][\r\n \t]*/g, "");
            sTmp = sTmp.replace(' ','');
            if(sTmp=="")
                forma.bandBorraIns.value=0;
            else
                forma.bandBorraIns.value=1;
            fBtnSubmit(forma,'findEmpleado');
        }
        return false;
    }
    return true;
}
function borraNomEmp(forma){
(document.getElementById("empview").innerHTML)="";
}

function actNomina(forma){
var a = (document.getElementById("empview").innerHTML);
//alert(a);

	if(forma.otro4e.checked){
		//forma.otro4e.value="1";
		forma.checkotro4e.value="1";
		forma.nomina4e.disabled=false;
		forma.nomina4e.className="input"
		//forma.fontanero4e.className="input"
		forma.fontanero4e.disabled=true;
	}
	else{
		//forma.otro4e.value="0";
		forma.checkotro4e.value="0";
		forma.nomina4e.disabled=true;
		forma.nomina4e.value="";
		forma.nomina4e.className="inputDis"
		//forma.fontanero4e.className="inputDis"
		forma.fontanero4e.disabled=false;
		(document.getElementById("empview").innerHTML)="";
		//fBtnSubmit(forma,'borraEmpleado')
	}
}


function fBtnEncuentraMedidorR(forma){
        forma.medidorRet4e.value="";
		forma.marcaRet4e.value="";
        forma.diametroRet4e.value="";
		forma.tipoRet4e.value="";
        /*var sTmp = (document.getElementById("medidorinstalado").innerHTML);
        if(sTmp=="")
            forma.bandBorraIns.value=0;
        else
            forma.bandBorraIns.value=1;*/
        forma.axn.value='doForward.bMedR';
        forma.submit();
}
function fBtnEncuentraMedidorI(forma){
        forma.medidorIns4e.value="";
		forma.marcaIns4e.value="";
        forma.diametroIns4e.value="";
		forma.tipoIns4e.value="";
        /*var sTmp = (document.getElementById("medidorinstalado").innerHTML);
        if(sTmp=="")
            forma.bandBorraIns.value=0;
        else
            forma.bandBorraIns.value=1;*/
        forma.axn.value='doForward.bMedI';
        forma.submit();
    }

function fBtnEditarSelf(forma){
	    forma.axn.value = 'self.edit';
		forma.target='_self';
		forma.submit();
}
function fBtnCancelar(forma){
//forma.otro4e.value="0";
//document.forms[0].empleadoview.disabled=true;



forma.axn.value='find';
forma.submit();
}

function onEnterMicromedicion(event, forma,control){
    forma.botonGuardar.disabled="false";
    forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";
    if( obtenTecla(event) =='13'){
        forma.botonGuardar.disabled="true";
        forma.imgBtn.src="img/botonguardar1.gif";
        if(control=="micId4e" && forma.micId4e.value!=""){
                if(fvalNumericInt(forma.micId4e)!=true)alert("El dato tiene que ser numérico");
                else fBtnSubmit(forma,'self.edit');//fBtnSubmit(forma,'findNotm');
        }
        return false
    }
    return true;
}
function fBtnCancelarRM(forma){
    fBtnCancelarAlta(forma);
}

var notPreorden=0;

function checkPreorden(control,check,forma){
if(check){
	
    if(control.value!='PREORDEN' && control.value!='ACLARACIONES'){
    notPreorden++;
    }

}else{
    
    if(control.value!='PREORDEN' && control.value!='ACLARACIONES'){
    notPreorden--;
    }
 }
}


function imprimirDetalle(forma,status){
if(status=="CANCELADA"){
alert("Imposible Imprimir, la orden se encuentra en estatus CANCELADA");
}
else{
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printOTI';
         forma.submit();	
         forma.target = '_self';
         forma.axn.value='regresaimprimir';
         setTimeout("document.forms[0].submit()",1000)
	}
}

function fBtnSendSelf(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value='insertMicro';
			forma.submit();
		}
	}else{
		alert('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
	}
	return false;
}

function fBtnAhorradores(forma,valor){
    fBtnSubmit(forma,'guardaForma');
/*
forma.action='otroscargos.do?axn=findAccount&accId='+valor+'&axnRetOtrosCargos='+'takeMeter'+'&actionRetOtrosCargos=micromedicion.do';
//forma.action='otroscargos.do?axn=findAccount&accId='+valor+'&axnRetOtrosCargos='+'cargaForma'+'&actionRetOtrosCargos=micromedicion.do';
forma.axn.value='';
forma.submit();*/
}

function fBtnAhorradores2(forma,valor){
    forma.action='otroscargos.do?axn=findAccount&accId='+valor+'&axnRetOtrosCargos='+'takeMeter'+'&actionRetOtrosCargos=micromedicion.do';
    //forma.action='otroscargos.do?axn=findAccount&accId='+valor+'&axnRetOtrosCargos='+'cargaForma'+'&actionRetOtrosCargos=micromedicion.do';
    forma.axn.value='';
    forma.submit();
}

function fLimpiarFechaAltaI(forma){
forma.fechaAltaInicial.value="";
}
function fLimpiarFechaAltaF(forma){
forma.fechaAltaFinal.value="";
}
function fLimpiarFechaInstI(forma){
forma.fechaInstInicial.value="";
}
function fLimpiarFechaInstF(forma){
forma.fechaInstFinal.value="";
}
function fLimpiarFechaRealizacionI(forma){
forma.fechaRealizacionInicial.value="";
}
function fLimpiarFechaRealizacionF(forma){
forma.fechaRealizacionFinal.value="";
}

function fdeshabilita(forma){
forma.botonGuardar.disabled="false";
                forma.imgBtn.src="img/botonguardar3.gif";
                forma.imgBtn.alt="";
}

function imprimirDetalle(forma,status){
    if(status == 'CANCELADA'){
    alert("No se pueden imprimir ordenes con estatus CANCELADA");
    }
    else{window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'printOTM';
         forma.submit();	
         forma.target = '_self';
         forma.axn.value='regresaimprimir';
         setTimeout("document.forms[0].submit()",1000)}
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
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'printOTM';
         forma.submit();	
         forma.target = '_self';
		 forma.axn.value='';
         //forma.action='micromedicion.do?axn=';
         setTimeout("document.forms[0].submit()",1000)
        }else{
             alert("Impresión imposible,uno o mas registros se encuentra en estatus CANCELADA");
	    }
	 

}
}
function verificaBajaExtravio(forma){

	/*if(forma.anomaly4e.value==241){
		forma.trabajo4e.value=2;
		forma.trabajo4e.className="inputDis";
		forma.trabajo4e.disabled=true;
	}
	else{
		forma.trabajo4e.disabled=false;
		forma.trabajo4eclassName="input";
	}*/

}


var bandInit=0;
var EstatusOrden="";

function validaJobFlag(forma){

    var jobFlag = forma.trabajo4e2.value;
    ///
    var idFlag = jobFlag.split("_")[0];
    var sTmp = (document.getElementById("medidorretirado").innerHTML);
    //Retira los saltos de línea que algunos navegadores generan
    sTmp = sTmp.replace(/\s*[\r\n][\r\n \t]*/g, "");
    sTmp = sTmp.replace(' ','');
    //alert("sTmp: c" + sTmp + "c");
    
    if (idFlag == 3 && EstatusOrden=="EN CAMPO") {
        var inptConversion = document.querySelector('input[name=conversionEquipo]');
        var inptEquipo  = document.querySelector('select[name=equipoConversion]');
        if (inptConversion != null)
            inptConversion.disabled = false;
        if (inptEquipo != null)
            inptEquipo.disabled = false;
    } else {
        var inptConversion = document.querySelector('input[name=conversionEquipo]');
        var inptEquipo  = document.querySelector('select[name=equipoConversion]');
        if (inptConversion != null)
            inptConversion.disabled = true;
        if (inptEquipo != null)
            inptEquipo.disabled = true;
    }
    
    if (forma.conversionEquipo != null) {
        if (forma.checkConversionEquipo.value == 0) {
            forma.conversionEquipo.checked = false;
        } else {
            forma.conversionEquipo.checked = true;
        }
    }
    
    var statusActual = (document.getElementById("estatusactualmedidorretirado").innerHTML);
    if(sTmp=="" || statusActual == "PRUEBAS"){
        forma.estatusRetCombo4e.disabled=true;
    }
    else{
        if(idFlag==8){
         forma.estatusRetCombo4e.value=4;
         forma.estatusRetCombo4e.disabled=true;
        }
        else
            forma.estatusRetCombo4e.disabled=false;
    }
    ///
    jobFlag = jobFlag.split("_")[1];
    //alert("jobFlag="+jobFlag + "   statusActual=" + statusActual + "   sTmp=c" + sTmp + "c" );
    //alert("Estatus Disabled de botRetMed: " + forma.botRetMed.disabled);
    if(jobFlag==0 && EstatusOrden=="EN CAMPO"){
        if(sTmp!=""){
            //Habilita el retiro
            forma.botRetMed.disabled=false;
            forma.imgBotRetMed.src="img/botonencontrar1.gif";
            forma.imgBotRetMed.alt="Encontrar";
            if(statusActual != "PRUEBAS")
                forma.estatusRetCombo4e.disabled=false;
        }
        
        //Deshabilita la instalacion
        forma.botInsMed.disabled=true;
        forma.imgBotInsMed.src="img/botonencontrar3.gif";
        forma.imgBotInsMed.alt="";
        forma.fechaInstalacion4e.value="";
        forma.btnFechaInstalacion.disabled=true;
        (document.getElementById("medidorinstalado").innerHTML)="";
        (document.getElementById("marcamedidorinstalado").innerHTML)="";
        (document.getElementById("diametromedidorinstalado").innerHTML)="";
        (document.getElementById("tipomedidorinstalado").innerHTML)="";
        (document.getElementById("estatusactualmedidorinstalado").innerHTML)="";
        forma.estatusInsCombo4e.disabled=true;
    }
    if(jobFlag==1 && EstatusOrden=="EN CAMPO"){
        
        if(sTmp!=""){
            //alert("???");
            //alert("sTmp: c" + sTmp + "c");
            //Habilita el retiro
            forma.botRetMed.disabled=false;
            forma.imgBotRetMed.src="img/botonencontrar1.gif";
            forma.imgBotRetMed.alt="Encontrar";
            if(statusActual != "PRUEBAS")
                forma.estatusRetCombo4e.disabled=false;
        }
        
        //Habilita la instalacion
        forma.botInsMed.disabled=false;
        forma.imgBotInsMed.src="img/botonencontrar1.gif";
        forma.imgBotInsMed.alt="Encontrar";
        forma.btnFechaInstalacion.disabled=false;
        //Se comenta para cambio el 2015-11-20
        //forma.fechaInstalacion4e.value=forma.fechaRealizacion4e.value;
    }
    if(jobFlag==2 && EstatusOrden=="EN CAMPO"){
        if(sTmp!=""){
            //Deshabilita el retiro
            forma.botRetMed.disabled=true;
            forma.imgBotRetMed.src="img/botonencontrar3.gif";
            forma.imgBotRetMed.alt="";
            forma.estatusRetCombo4e.disabled=true;
            //No se limpian los datos obtenidos
            /*
            (document.getElementById("medidorretirado").innerHTML)="";
            (document.getElementById("marcamedidorretirado").innerHTML)="";
            (document.getElementById("diametromedidorretirado").innerHTML)="";
            (document.getElementById("tipomedidorretirado").innerHTML)="";
            (document.getElementById("estatusactualmedidorretirado").innerHTML)="";
            */
        }
    
        //Deshabilita la instalacion
        forma.botInsMed.disabled=true;
        forma.imgBotInsMed.src="img/botonencontrar3.gif";
        forma.imgBotInsMed.alt="";
        forma.fechaInstalacion4e.value="";
        forma.btnFechaInstalacion.disabled=true;
        (document.getElementById("medidorinstalado").innerHTML)="";
        (document.getElementById("marcamedidorinstalado").innerHTML)="";
        (document.getElementById("diametromedidorinstalado").innerHTML)="";
        (document.getElementById("tipomedidorinstalado").innerHTML)="";
        (document.getElementById("estatusactualmedidorinstalado").innerHTML)="";
        forma.estatusInsCombo4e.disabled=true;
    }
    //alert("Estatus Disabled de botRetMed: " + forma.botRetMed.disabled);
}

function fLoad(){
    if(document.forms[0].trabajo4e2=="[object]"){
        var jobFlag =  document.forms[0].trabajo4e2.value;
    ///
        var idFlag = jobFlag.split("_")[0];
        var sTmp = (document.getElementById("medidorretirado").innerHTML);
        sTmp = sTmp.replace(/\s*[\r\n][\r\n \t]*/g, "");
        sTmp = sTmp.replace(' ','');
        if(sTmp==""){
            document.forms[0].estatusRetCombo4e.disabled=true;
        }
        else{
            if(idFlag==8){
             document.forms[0].estatusRetCombo4e.value=4;
             document.forms[0].estatusRetCombo4e.disabled=true;
            }
            else{
                document.forms[0].estatusRetCombo4e.disabled=false;
            }
        }
    ///
        jobFlag = jobFlag.split("_")[1];
        
    if(jobFlag==1 && EstatusOrden=="EN CAMPO")
        bandInit=1;
    else
        bandInit=0;
    
    if(jobFlag==0){
        (document.getElementById("medidorinstalado").innerHTML)="";
        (document.getElementById("marcamedidorinstalado").innerHTML)="";
        (document.getElementById("diametromedidorinstalado").innerHTML)="";
        (document.getElementById("tipomedidorinstalado").innerHTML)="";
        (document.getElementById("estatusactualmedidorinstalado").innerHTML)="";
        document.forms[0].estatusInsCombo4e.disabled=true;
        document.forms[0].botInsMed.disabled=true;
        document.forms[0].imgBotInsMed.src="img/botonencontrar3.gif";
        document.forms[0].imgBotInsMed.alt="";
        document.forms[0].fechaInstalacion4e.value="";
        document.forms[0].btnFechaInstalacion.disabled=true;
    }
    if(jobFlag==1){
        if(EstatusOrden=="TERMINADA"){
            document.forms[0].estatusInsCombo4e.disabled=true;
            document.forms[0].botInsMed.disabled=true;
            document.forms[0].imgBotInsMed.src="img/botonencontrar3.gif";
            document.forms[0].imgBotInsMed.alt="";
            document.forms[0].estatusRetCombo4e.disabled=true;
        }
        else{
            if(EstatusOrden!="EN CAMPO"){
                (document.getElementById("medidorinstalado").innerHTML)="";
                (document.getElementById("marcamedidorinstalado").innerHTML)="";
                (document.getElementById("diametromedidorinstalado").innerHTML)="";
                (document.getElementById("tipomedidorinstalado").innerHTML)="";
                (document.getElementById("estatusactualmedidorinstalado").innerHTML)="";
                document.forms[0].estatusInsCombo4e.disabled=true;
                document.forms[0].botInsMed.disabled=true;
                document.forms[0].imgBotInsMed.src="img/botonencontrar3.gif";
                document.forms[0].imgBotInsMed.alt="";
                //document.forms[0].fechaInstalacion4e.value="";
                document.forms[0].estatusRetCombo4e.disabled=true;
            }
            else{
                document.forms[0].botInsMed.disabled=false;
                document.forms[0].imgBotInsMed.src="img/botonencontrar1.gif";
                document.forms[0].imgBotInsMed.alt="Encontrar";
            }
        }
    }
    if(jobFlag==2){
        if(EstatusOrden!="TERMINADA"){
            document.forms[0].botRetMed.disabled=true;
            document.forms[0].imgBotRetMed.src="img/botonencontrar3.gif";
            document.forms[0].imgBotRetMed.alt="";
            //document.forms[0].estatusRetCombo4e.disabled=true;
        }
        document.forms[0].estatusRetCombo4e.disabled=true;
        //Deshabilita la instalacion
        document.forms[0].botInsMed.disabled=true;
        document.forms[0].imgBotInsMed.src="img/botonencontrar3.gif";
        document.forms[0].imgBotInsMed.alt="";
        document.forms[0].fechaInstalacion4e.value="";
        document.forms[0].btnFechaInstalacion.disabled=true;
        (document.getElementById("medidorinstalado").innerHTML)="";
        (document.getElementById("marcamedidorinstalado").innerHTML)="";
        (document.getElementById("diametromedidorinstalado").innerHTML)="";
        (document.getElementById("tipomedidorinstalado").innerHTML)="";
        (document.getElementById("estatusactualmedidorinstalado").innerHTML)="";
        document.forms[0].estatusInsCombo4e.disabled=true;
    }
       
    }

}
function fBtnCancelaOrden(forma){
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
			forma.axn.value = 'cancelaOrden';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}
function ObtieneStatus(forma,estatus){
EstatusOrden=estatus;
//alert(document.getElementById("job4e2").innerHTML);
/*var jobFlag = document.forms[0].trabajo4e2.value;
jobFlag = jobFlag.split("_")[1];
if(jobFlag==1){
    (document.getElementById("medidorinstalado").innerHTML)="";
    (document.getElementById("marcamedidorinstalado").innerHTML)="";
    (document.getElementById("diametromedidorinstalado").innerHTML)="";
    (document.getElementById("tipomedidorinstalado").innerHTML)="";
    (document.getElementById("estatusactualmedidorinstalado").innerHTML)="";
}*/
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
    forma.axn.value = 'cancelaMic';
    forma.submit();		
	
	}else{  
		alert("No hay Registros Seleccionados");
	}
}
function valNumeros(event, value){
    if( obtenTecla(event) != 46){
        return soloNumeros(event);
    }else{
        if(value != null && fTrim(value).length != 0){
            if(value.indexOf(".") != -1){
                return soloNumeros(event);
            }
        }
    }  
} 
/*Funcion para validar que el usuario dio un enter sobre alguno 
de los objetos del form y asi detonar el submit de la pagina.
*/
function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fBtnValBuscarMicro(forma);
         return false
    }
     return true   
}

function falseEnter(event){
    if(obtenTecla(event) == "13")
    { 
        return false; 
    }
    return true;
}

function validaFechas(obj,forma){
    var jobFlag = forma.trabajo4e2.value;
    jobFlag = jobFlag.split("_")[1];
    if(jobFlag==1 && EstatusOrden=="EN CAMPO"){
        bandInit=1;
        //displayCalendarTwoBoxes(forma.fechaRealizacion4e, forma.fechaInstalacion4e, 'dd/mm/yyyy',obj);
        displayCalendar(forma.fechaRealizacion4e, 'dd/mm/yyyy',obj);
    }
    else{
        bandInit=0;
        displayCalendar(forma.fechaRealizacion4e, 'dd/mm/yyyy',obj);
    }
    return false;
}

function validaFechasInstalacion(obj,forma){
    var jobFlag = forma.trabajo4e2.value;
    jobFlag = jobFlag.split("_")[1];
    if(jobFlag==1 && EstatusOrden=="EN CAMPO"){
        bandInit=1;
        displayCalendar(forma.fechaInstalacion4e, 'dd/mm/yyyy',obj);
    }
    else{
        bandInit=0;
        displayCalendar(forma.fechaInstalacion4e, 'dd/mm/yyyy',obj);
    }
    return false;
}

var inputCal2 = "document.forms[0].fechaInstalacion4e";

function validaFechasOTM (forma){
    var jobFlag = forma.trabajo4e2.value;
    jobFlag = jobFlag.split("_")[1];
    if(jobFlag == 1 && EstatusOrden=="EN CAMPO"){
        if(forma.fechaRealizacion4e.value != "" && forma.fechaInstalacion4e.value != "" ){
            var sFI = forma.fechaInstalacion4e.value.substring(3, 10);
            var sFR = forma.fechaRealizacion4e.value.substring(3, 10);
            if(sFI != sFR){
                alert("Se ha identificado que las fechas de Instalación y Realización no pertenecen al mismo mes.\n\nSi las fechas capturadas son correctas, haga caso omiso de este mensaje");
            }
        }
    }
}