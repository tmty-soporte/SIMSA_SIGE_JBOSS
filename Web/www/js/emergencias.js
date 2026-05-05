$(document).ready(function() {
    /*-----------------------------------------------*/
    $("#hora1").hide(); 
    $("#minuto1").hide();
    $("#ampm1").hide(); 
    $(".2p").hide(); 
    var hra1 = $("#hora1").val(); /*------------------------*/
    var min1 = $("#minuto1").val(); //se recolecta la info de los inputs ocultos
    var ampm1 = $("#ampm1").val(); /*------------------------*/
    var horadb1 = hra1 + ":" + min1 + " " + ampm1; //Se concatena el contenido, Ej. 05:01 pm
    if(hra1 == ""){ //si la hora viene vacia, así se queda
    $("#hhmm1").val("");
    }
    else{ //si no, llenamos el inputo con formato TimePicker con la hora de la DB
    $("#hhmm1").val(horadb1);
    }
    /*-----------------------------------------------*/
    $("#hora2").hide(); 
    $("#minuto2").hide();
    $("#ampm2").hide(); 
    $(".2p").hide();
    var hra2 = $("#hora2").val(); /*------------------------*/
    var min2 = $("#minuto2").val(); //se recolecta la info de los inputs ocultos
    var ampm2 = $("#ampm2").val(); /*------------------------*/
    var horadb2 = hra2 + ":" + min2 + " " + ampm2; //Se concatena el contenido, Ej. 05:01 pm
    if(hra2 == ""){ //si la hora viene vacia, así se queda
    $("#hhmm2").val("");
    }
    else{ //si no, llenamos el inputo con formato TimePicker con la hora de la DB
    $("#hhmm2").val(horadb2);
    }
    /*-----------------------------------------------*/
    $("#hora3").hide(); 
    $("#minuto3").hide();
    $("#ampm3").hide(); 
    $(".2p").hide();
    var hra3 = $("#hora3").val(); /*------------------------*/
    var min3 = $("#minuto3").val(); //se recolecta la info de los inputs ocultos
    var ampm3 = $("#ampm3").val(); /*------------------------*/
    var horadb3 = hra3 + ":" + min3 + " " + ampm3; //Se concatena el contenido, Ej. 05:01 pm
    if(hra3 == ""){ //si la hora viene vacia, así se queda
    $("#hhmm3").val("");
    }
    else{ //si no, llenamos el inputo con formato TimePicker con la hora de la DB
    $("#hhmm3").val(horadb3);
    }
    /*-----------------------------------------------*/
    $("#hora4").hide(); 
    $("#minuto4").hide();
    $("#ampm4").hide(); 
    $(".2p").hide();
    var hra4 = $("#hora4").val(); /*------------------------*/
    var min4 = $("#minuto4").val(); //se recolecta la info de los inputs ocultos
    var ampm4 = $("#ampm4").val(); /*------------------------*/
    var horadb4 = hra4 + ":" + min4 + " " + ampm4; //Se concatena el contenido, Ej. 05:01 pm
    if(hra4 == ""){ //si la hora viene vacia, así se queda
    $("#hhmm4").val("");
    }
    else{ //si no, llenamos el inputo con formato TimePicker con la hora de la DB
    $("#hhmm4").val(horadb4);
    }
     /*-----------------------------------------------*/
    $("#hora5").hide(); 
    $("#minuto5").hide();
    $("#ampm5").hide(); 
    $(".2p").hide();
    var hra5 = $("#hora5").val(); /*------------------------*/
    var min5 = $("#minuto5").val(); //se recolecta la info de los inputs ocultos
    var ampm5 = $("#ampm5").val(); /*------------------------*/
    var horadb5 = hra5 + ":" + min5 + " " + ampm5; //Se concatena el contenido, Ej. 05:01 pm
    if(hra5 == ""){ //si la hora viene vacia, así se queda
    $("#hhmm5").val("");
    }
    else{ //si no, llenamos el inputo con formato TimePicker con la hora de la DB
    $("#hhmm5").val(horadb5);
    }
});

$(function () {
$('.timepicker1').datetimepicker({
		            format:'hh:mm A', 
		            ignoreReadonly:true
		        });

$('.timepicker2').datetimepicker({
		            format:'hh:mm A', 
		            ignoreReadonly:true
		        });  

$('.timepicker3').datetimepicker({
		            format:'hh:mm A', 
		            ignoreReadonly:true
		        });
$('.timepicker4').datetimepicker({
		            format:'hh:mm A', 
		            ignoreReadonly:true
		        });   
$('.timepicker5').datetimepicker({
		            format:'hh:mm A', 
		            ignoreReadonly:true
		        });  
                        
$('.timepicker1').on("dp.change", function(e){
                                var cadena = $("#hhmm1").val();
                                var hora = cadena.split(":");
                                var cadena2 = hora[1];
                                var minuto = cadena2.split(" ");
                                $("#hora1").val(hora[0]);
                                 $("#minuto1").val(minuto[0]);
                                 if(minuto[1] == "AM"){
                                 $("#ampm1").val("AM");
                                 }else{
                                  $("#ampm1").val("PM");
                                 }
                                
                        });
                        
$('.timepicker2').on("dp.change", function(e){
                                var cadena = $("#hhmm2").val();
                                var hora = cadena.split(":");
                                var cadena2 = hora[1];
                                var minuto = cadena2.split(" ");
                                $("#hora2").val(hora[0]);
                                 $("#minuto2").val(minuto[0]);
                                 if(minuto[1] == "AM"){
                                 $("#ampm2").val("AM");
                                 }else{
                                  $("#ampm2").val("PM");
                                 }
                                
                        });

$('.timepicker3').on("dp.change", function(e){
                                var cadena = $("#hhmm3").val();
                                var hora = cadena.split(":");
                                var cadena2 = hora[1];
                                var minuto = cadena2.split(" ");
                                $("#hora3").val(hora[0]);
                                 $("#minuto3").val(minuto[0]);
                                 if(minuto[1] == "AM"){
                                 $("#ampm3").val("AM");
                                 }else{
                                  $("#ampm3").val("PM");
                                 }
                                
                        });
                        
$('.timepicker4').on("dp.change", function(e){
                                var cadena = $("#hhmm4").val();
                                var hora = cadena.split(":");
                                var cadena2 = hora[1];
                                var minuto = cadena2.split(" ");
                                $("#hora4").val(hora[0]);
                                 $("#minuto4").val(minuto[0]);
                                 if(minuto[1] == "AM"){
                                 $("#ampm4").val("AM");
                                 }else{
                                  $("#ampm4").val("PM");
                                 }
                                
                        });     
$('.timepicker5').on("dp.change", function(e){
                                var cadena = $("#hhmm5").val();
                                var hora = cadena.split(":");
                                var cadena2 = hora[1];
                                var minuto = cadena2.split(" ");
                                $("#hora5").val(hora[0]);
                                 $("#minuto5").val(minuto[0]);
                                 if(minuto[1] == "AM"){
                                 $("#ampm5").val("AM");
                                 }else{
                                  $("#ampm5").val("PM");
                                 }
                                
                        }); 
            });


function fValida(forma){
	return true;
}
function fvalBuscar(forma){
         return true;
}
function fBtnEncuentraCuenta(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","self.insert");
addNewField(forma,"actionRet","emergencias.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit(); 
}

function fBtnEncuentraCuentaFind(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","success");
addNewField(forma,"actionRet","emergencias.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit(); 
}

function fSubmitActualizaEmergencias(forma,cuenta){
    cad="";
    band=true;
    if(fvalNumericInt(forma.emrPhone4e)!=true){band=false;cad+="*Telefono (Debe ser numérico)"};
    if(forma.emrAdress4e.value==""){band=false;cad+="*Direccion (No puede ir vacío)<br>";}
    if(forma.emrDate4e.value==""){band=false;cad+="*Fecha (No puede ir vacío)<br>";}
    if(forma.hora4e.value==0){band=false;cad+="*Hora (No puede ser 00)<br>";}
    else{
    if(fvalNumericInt(forma.hora4e)!=true || fvalNumericInt(forma.minuto4e)!=true){band=false;cad+="*Hora (Debe ser numérico)<br>";}else
    forma.emrHour4e.value = forma.hora4e.value+":"+forma.minuto4e.value+" "+forma.amPm4e.value;}
    if(forma.emrCaller4e.value==""){band=false;cad+="*Reporto (No puede ir vacío)<br>";}
    if(forma.lcId4e.value== -1){band=false;cad+="*Dirigido a (No puede ir vacío)<br>";}
    if(forma.tchnId4e.value== -1){band=false;cad+="*Técnico (No puede ir vacío)<br>";}
    if(forma.createdUser4e.value==-1){band=false;cad+="*Usuario de creación (No puede ir vacío)<br>";}
    //ALERTAGENERAL(forma.emrDate4e.value);
    //ALERTAGENERAL(forma.emrHour4e.value);
    if(forma.arrHour4e.value==0||forma.arrHour4e.value==""){band=false;cad+="*Hora de Arribo(No puede ser 00)<br>";}
    else{
        if(fvalNumericInt(forma.arrHour4e)!=true || fvalNumericInt(forma.arrMin4e)!=true){band=false;cad+="*Hora de Arribo(Debe ser numérico)<br>";}else
        forma.arrHour4e.value = forma.arrHour4e.value+":"+forma.arrMin4e.value+" "+forma.arrMerid4e.value;
    }
    if(forma.detHour4e.value==0||forma.detHour4e.value==""){band=false;cad+="*Hora de Detección(No puede ser 00)<br>";}
    else{
        if(fvalNumericInt(forma.detHour4e)!=true || fvalNumericInt(forma.detMin4e)!=true){band=false;cad+="*Hora de Detección(Debe ser numérico)<br>";}else
        forma.detHour4e.value = forma.detHour4e.value+":"+forma.detMin4e.value+" "+forma.detMerid4e.value;
    }
    if(forma.finHour4e.value==0||forma.finHour4e.value==""){band=false;cad+="*Hora de Termino(No puede ser 00)<br>";}
    else{
        if(fvalNumericInt(forma.finHour4e)!=true || fvalNumericInt(forma.finMin4e)!=true){band=false;cad+="*Hora de Termino(Debe ser numérico)<br>";}else
        forma.finHour4e.value = forma.finHour4e.value+":"+forma.finMin4e.value+" "+forma.finMerid4e.value;
    }
    if(band==true){
        forma.axn.value='self.update';
        forma.accId.value=cuenta;
        forma.submit();
        return true;
    }
    else{
        ALERTAGENERAL(cad);
        return false;
    }
}

function fBtnSendSelfUpdate(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value='self.update';
			forma.submit();
		}
	}else{
		ALERTAGENERAL('!!!');
	}
	return false;
}


function valCamposAltaInsp(forma){
    //Deshabilita Boton
    forma.botonGuardar.disabled=true;
    /*forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";
    */
    cad="";
    band=true;
    
    if(fvalNumericInt(forma.hora4e)!=true){band=false;}
    if(fvalNumericInt(forma.minuto4e)!=true){band=false;}
    if(band == false) cad+="*Hora de emergencia (Debe ser numérico)<br>";
    forma.emrHour4e.value = forma.hora4e.value+":"+forma.minuto4e.value+" "+forma.amPm4e.value;
    
    if(forma.accId.value==""){band=false;cad+="*Cuenta (No puede ir vacío)<br>";}
    if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
    if(forma.emrAdress4e.value==""){band=false;cad+="*Direccion (No puede ir vacío)<br>";}
    if(forma.emrDate4e.value==""){band=false;cad+="*Fecha (No puede ir vacío)<br>";}
    if(fvalNumericInt(forma.emrPhone4e)!=true){band=false;cad+="*Telefono (Debe ser numérico)<br>";}
    if(forma.emrHour4e.value==""){band=false;cad+="*Hora (No puede ir vacío)<br>";}
    if(forma.emrHour4e.value== 0){band=false;cad+="*Hora (No puede ser 00)<br>";}
    if(forma.lcId4e.value== -1){band=false;cad+="*Dirigido a (No puede ir vacío)<br>";}
    if(forma.emrCaller4e.value==""){band=false;cad+="*Reporto (No puede ir vacío)<br>";}
    if(forma.tchnId4e.value== -1){band=false;cad+="*Técnico (No puede ir vacío)<br>";}

    if(band==true){
        fBtnSendSelf(forma);
        return false;
    }
    else {
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        //Habilita Boton
        forma.botonGuardar.disabled=false;
        /*forma.imgBtn.src="img/botonguardar1.gif";
        forma.imgBtn.alt="Guardar";*/
        return false;
    }
}

function fBtnSendSelf(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value='insertEmergency';
			forma.submit();
		}
	}else{
		ALERTAGENERAL('!!!');
	}
	return false;
}
function fValidaHora(forma){
        var tmp = "";
        if(forma.hora.value.length == 2){
            if(parseInt(forma.hora.value) > 12 ){
                forma.hora.value = 12;
            }
        }else{
            if(forma.hora.value.length == 1){
                    forma.hora.value = "0"+forma.hora.value;
            }
        }
             return true;
}

function fValidaMinuto(forma){
        var tmp = "";
        if(forma.minuto.value.length == 2){
            if(parseInt(forma.minuto.value) > 59 ){
                forma.minuto.value = 59;
            }
        }else{
            if(forma.minuto.value.length == 1){
                    forma.minuto.value = "0"+forma.minuto.value;
            }
        }
             return true;
}

function fValidaHoraActualizada(forma){
        var tmp = "";
        if(forma.hora4e.value.length == 2){
            if(parseInt(forma.hora4e.value) > 12 ){
                forma.hora4e.value = 12;
            }
            
        }else{
            if(forma.hora4e.value.length == 1){
                    forma.hora4e.value = "0" + forma.hora4e.value;
            }else{
                    forma.hora4e.value = "00";
            }
        }
             return true;
}

function fValidaMinutoActualizada(forma){
        var tmp = "";
        if(forma.minuto4e.value.length == 2){
            if(parseInt(forma.minuto4e.value) > 59 ){
                forma.minuto4e.value = 59;
            }
        }else{
            if(forma.minuto4e.value.length == 1){
                    forma.minuto4e.value = "0" + forma.minuto4e.value;
            }else{
                    forma.minuto4e.value = "00";
            }
        }
             return true;
}

function fValidaHoraActualizada2(campoHora){
        var tmp = "";
        if(campoHora.value.length == 2){
            if(parseInt(campoHora.value) > 12 ){
                campoHora.value = 12;
            }
            
        }else{
            if(campoHora.value.length == 1){
                    campoHora.value = "0" + campoHora.value;
            }else{
                    campoHora.value = "00";
            }
        }
             return true;
}

function fValidaMinutoActualizada2(campoMin){
        var tmp = "";
        if(campoMin.value.length == 2){
            if(parseInt(campoMin.value) > 59 ){
                campoMin.value = 59;
            }
        }else{
            if(campoMin.value.length == 1){
                    campoMin.value = "0" + campoMin.value;
            }else{
                    campoMin.value = "00";
            }
        }
             return true;
}

function onEnter(event, forma,control){
    band=true;
    cad="";
    if( obtenTecla(event) =='13'){
        forma.botonGuardar.disabled="true";
//        forma.imgBtn.src="img/botonguardar1.gif";
        if(control=="accId" && forma.accId.value!=""){
            var accId = parseInt(forma.accId.value);
            if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)";}
            if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)"};
            if(band==true) fBtnSubmit(forma,'findAccount');
        }else{
            forma.botonGuardar.disabled="false";
//            forma.imgBtn.src="img/botonguardar3.gif";
//            forma.imgBtn.alt="";
        }
        
        if(band==false){ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);;}
        return false;
    }
    return true;
}

function fLimpiarFecha(forma){
forma.emrDate4e.value="";
}

function valCampos(forma){
cad="";
band=true;
forma.emrHour4e.value = forma.hora4e.value+":"+forma.minuto4e.value+" "+forma.amPm4e.value;
ALERTAGENERAL(forma.emrHour4e.value)
if(band==true){
    forma.axn.value='insert.emergencia';
    forma.submit();
}else ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
}

function fDeshabilita(forma){

if(document.getElementById("nombreTitular")=="[object]"){
if(document.getElementById("nombreTitular").style["display"]== "")
    document.getElementById("nombreTitular").style["display"]= "none";

}
if(document.getElementById("direccionTitular")=="[object]"){
if(document.getElementById("direccionTitular").style["display"]== "")
    document.getElementById("direccionTitular").style["display"]= "none";

}    
if(document.getElementById("telefonoTitular")=="[object]"){
if(document.getElementById("telefonoTitular").style["display"]== "")
    document.getElementById("telefonoTitular").style["display"]= "none";

}

    
 if(document.getElementById("nombre")=="[object]")
 document.getElementById("nombre").innerHTML="";
 if(document.getElementById("telefono")=="[object]")
 document.getElementById("telefono").innerHTML="";
 if(document.getElementById("direccion")=="[object]")
  document.getElementById("direccion").innerHTML="";
   forma.emrAdress4e.value="";
   forma.emrPhone4e.value="";
   forma.emrCaller4e.value="";
  }

function fBtnValBuscarEmr(forma){
band=true;
cad="";
if(fvalNumericInt(forma.emrId)!=true){band=false;cad+="*No de Emergencia (Debe ser numérico)<br>";}
var emrId = parseInt(forma.emrId.value);
if(emrId==0){band=false;cad+="*No de Emergencia Inicial (Debe ser mayor que 0)<br>";}
if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
var accId = parseInt(forma.accId.value);
if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)<br>";}
if(forma.fechaInicial.value == "" && forma.fechaFinal.value != ""){band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos<br>";}
var emrFinal = parseInt(forma.emrFinal.value);
if(emrFinal==0){band=false;cad+="*No de Emergencia Final (Debe ser mayor que 0)<br>";}
if(fvalNumericInt(forma.emrFinal)!=true){band=false;cad+="*No de Emergencia (Debe ser numérico)<br>";}
if(forma.emrId.value == "" && forma.emrFinal.value != ""){band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos<br>";}
if(forma.emrFinal.value != ""){
    var a = parseInt(forma.emrId.value);
    var b = parseInt(forma.emrFinal.value);
    if(a > b)
            {band=false;cad+="No de emergencia incial debe ser menor al No de emergencia final<br>"}}
var emrFinal = parseInt(forma.emrFinal.value);


if((forma.hora.value==  "" && forma.minuto.value==  "" && forma.amPm.value!= "-1" ) 
||(forma.hora.value==  "" && forma.minuto.value!=  "" && forma.amPm.value== "-1") 
||(forma.hora.value==  "" && forma.minuto.value!=  "" && forma.amPm.value!= "-1")
||(forma.hora.value!=  "" && forma.minuto.value==  "" && forma.amPm.value== "-1")
||(forma.hora.value!=  "" && forma.minuto.value==  "" && forma.amPm.value!= "-1")
||(forma.hora.value!=  "" && forma.minuto.value!=  "" && forma.amPm.value== "-1")) 
{band=false;cad+="*Si deseas buscar resultados por una hora especifica tienes que llenar los tres campos(Hora,Minuto y Meridiano)<br>";}

if(band!=false){
if(forma.fechaInicial.value != ""){
  var b2 = fvalidarFecha(forma.fechaInicial);
   if(forma.fechaFinal.value != ""){
  var b3 = fvalidarFecha(forma.fechaFinal);}
  if(b2 != false &&  b3 != false ){
   fBtnSubmit(forma,'find');
}
 
}else{
     if(forma.emrId.value== "" && forma.accId.value=="" && forma.lcId.value=="-1" && forma.loId.value=="-1" && forma.createdUser.value == "-1"
	    && forma.techniciansName.value=="-1" && forma.emrCaller.value=="" && forma.emrPhone.value=="" && forma.ptId.value=="-1"
		&& forma.ntId.value=="-1" && forma.amPm.value=="-1" && forma.emrStatus.value==" "
                && forma.hora.value=="" && forma.minuto.value=="" && forma.emrTruth.value=="-1"){
                    ALERTAGENERAL("Debe de especificar al menos un parámetro de búsqueda");   
                    return false;
                }
                else{
		    forma.botBuscar.disabled=true;
			/*forma.imgBuscar.src="img/botonejecutar3.gif";
			forma.imgBuscar.alt="";*/
			fBtnSubmit(forma,'find');
		}
           }
}
else{ ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);  return false; }
} 

function submitUser(event, forma)
{
         if(obtenTecla(event)==13)
           { 
              fBtnValBuscarEmr(forma);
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

function fBtnAgregar(forma){
	fOpenWin();
	forma.target = '_detail';
	forma.axn.value = 'popup.insert';
	forma.submit();
	forma.target = '_self';
}
function fLimpiarFechaInicial(forma){
forma.fechaInicial.value="";
}
function fLimpiarFechaFinal(forma){
forma.fechaFinal.value="";
}
function fLimpiarHora(forma){
forma.horaTP.value="";
forma.hora.value="";
forma.minuto.value="";
forma.amPm.value=-1;
}
function fBtnAlta(forma){
forma.accId.value="";
fBtnAgregarAlta(forma);
}
function fBtnAgregarAlta(forma){
	forma.axn.value = 'self.insert';
	forma.submit();
	forma.target = '_self';
}

function imprimir(forma){
    var bFlag = false;
    var numElements = 0;
    var bCan2 = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
            if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked){
                        bFlag = true;
                    }
            }
    }
    if(!bFlag){
            ALERTAGENERAL("Seleccione uno o mas registros.");
    }else{        
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printEmergencia';
         forma.submit();	
         forma.target = '_self';
    }
}

function horasTrabajadas(horaIni, minIni,merIni, horaFin, minFin, merFin, campo){
    if(parseFloat(horaIni) == 0 || parseFloat(horaFin) == 0){
        (document.getElementById(campo).innerHTML) = "";
        return true;
    }
    if(parseFloat(horaIni) == 12 )
        horaIni = 0;
    if(parseFloat(horaFin) == 12 )
        horaFin = 0;
    var hIni, hFin, hTra, mTra, hora, minutos;
    hIni = parseFloat( horaIni ) + (parseFloat( minIni ))/60;
    if(merIni == 'AM')
        hIni += 0;
    else
        hIni += 12;
    hFin = parseFloat( horaFin ) + (parseFloat( minFin ))/60;
    if(merFin == 'AM')
        hFin += 0;
    else
        hFin += 12;
    hTra = hFin - hIni;
    if(hTra < 0)
        hTra += 24;
    mTra = parseFloat( hTra ) % 1;
    hTra = parseFloat( hTra ) - parseFloat( mTra );
    hora = hTra+'';
    minutos = Math.round(parseFloat(mTra)*60)+'';
    if(hora.length == 1)
        hora = "0" + hora;
    if(minutos.length == 1)
        minutos = "0" + minutos;
    (document.getElementById(campo).innerHTML) = hora + ':' + minutos;
    return true;
}
function fBtnRegresaAclaracionesAccount(forma){
    forma.action='aclaraciones.do?axn=emergenciesView&accId=' + forma.accId.value;
    forma.submit();
    }
function fBtnRegresaAclaracionesAccountEdit(forma,valor){
   
    forma.action='aclaraciones.do?axn=emergenciesView&accId=' + valor;
  
    forma.submit();
    }

function textAreaMaxLength(forma){
    
    var maxLength = 499;        //max length of the string
    var situationComment = 0;
    if(forma.sitComment4e.value != null)
        situationComment = forma.sitComment4e.value.length;     
    var workComment = 0;
    if(forma.workComment4e.value != null)
        workComment = forma.workComment4e.value.length;
    var observationComment = 0;
    if(forma.obsComment4e.value != null)
        observationComment = forma.obsComment4e.value.length;
    var fstring = "Los siguientes campos rebasan el limite permitido de caracteres (500): <br>";
    var lengthFail = fstring.length;
    
    if( situationComment > maxLength){
        fstring += failString('Situacion que encontro',situationComment);
    }
    if( workComment > maxLength){
        fstring += failString('Trabajo Realizado',workComment);
    }
    if( observationComment > maxLength){
        fstring += failString('Observaciones',observationComment);
    }
    if(fstring.length >lengthFail){
        ALERTAGENERAL(fstring);
        return false;
    }
    else
        return true;
}

function failString(name,length){
    return ("'"+name+"' cuenta con: "+length+" letras<br>");
}