$(document).ready(function() {
    $("#hora1").hide();
    $("#minuto1").hide(); 
    $("#ampm").hide(); 
    $("#2p").hide(); 
    var hra = $("#hora1").val();
    var min = $("#minuto1").val();
    var ampm = $("#ampm").val();
    var horadb = hra + ":" + min + " " + ampm;
    $("#hhmm1").val(horadb);

});

$(function () {

$('.timepicker1').datetimepicker({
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
                                 $("#ampm").val("AM");
                                 }else{
                                  $("#ampm").val("PM");
                                 }
                                
                        });
            });
function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}
function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        return false;
    }
    return true;
}
function fBtnCaptura(forma){
fBtnAgregar(forma);
}
function fBtnAgregar(forma){
	forma.axn.value = 'self.insert';
	forma.submit();
	forma.target = '_self';
}

function fBtnEncuentraCuenta(forma){
forma.accId4e.value="";
addNewField(forma,"fieldRet","accId4e");
addNewField(forma,"axnRet","findAccount");
addNewField(forma,"actionRet","quejas.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function fdeshabilitaAlta(forma){
 forma.botonGuardar.disabled="false";
 /*forma.imgBtn.src="img/botonguardar3.gif";
 forma.imgBtn.alt="";*/
}
function onEnter(event,forma,control){
    band=true;
    cad="";
    forma.botonGuardar.disabled="false";
//    forma.imgBtn.src="img/botonguardar3.gif";
//    forma.imgBtn.alt="";
    if(obtenTecla(event)=='13'){
        forma.botonGuardar.disabled="true";
//        forma.imgBtn.src="img/botonguardar1.gif";
        if(control=="accId4e" && forma.accId4e.value!=""){
                         var accId = parseInt(forma.accId4e.value);
                         if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)";}
                         if(fvalNumericInt(forma.accId4e)!=true){band=false;cad+="*Cuenta (Debe ser numérico)"};
                         if(band==true) fBtnSubmit(forma,'findAccount');
                }else{  
                        forma.botonGuardar.disabled="false";
//                        forma.imgBtn.src="img/botonguardar3.gif";
//                        forma.imgBtn.alt="";
                }
        if(band==false){
            forma.botonGuardar.disabled="false";
//            forma.imgBtn.src="img/botonguardar3.gif";
//            forma.imgBtn.alt="";
            ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        }
        return false;
    }
    return true;
}
function fLimpiarFecha(forma){
forma.visitDate4e.value="";
}
function fValidaHora(forma){
        var tmp = "";
        if(forma.hora4e.value.length == 2){
            if(parseInt(forma.hora4e.value) > 12 ){
                forma.hora4e.value = 12;
            }
        }else{
            if(forma.hora4e.value.length == 1){
                    forma.hora4e.value = "0"+forma.hora4e.value;
            }else{
                    forma.hora4e.value = "00";
            }
        }
             return true;
}
function fValidaMinuto(forma){
        var tmp = "";
        if(forma.minuto4e.value.length == 2){
            if(parseInt(forma.minuto4e.value) > 59 ){
                forma.minuto4e.value = 59;
            }
        }else{
            if(forma.minuto4e.value.length == 1){
                    forma.minuto4e.value = "0"+forma.minuto4e.value;
            }else{
                    forma.minuto4e.value = "00";
            }
        }
             return true;
}

function valCampos(forma,accion,cuenta){
    cad="";
    band=true;
    //Deshabilita Boton
    forma.botonGuardar.disabled=true;
    /*forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";*/
    if(forma.level4e.checked)
        forma.level4e.value="1";
    else
        forma.level4e.value="0";
    forma.visitHour4e.value = forma.hora4e.value+":"+forma.minuto4e.value+" "+forma.amPm4e.value;
    if(forma.accId4e=="[object]"){
        if(fvalNumericInt(forma.accId4e)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
        var accId = parseInt(forma.accId4e.value);
        if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)<br>";}
    }
    if(forma.caller4e.value==""){band=false;cad+="*Quejoso (No puede ir vacío)<br>";}else{if(!fvalidarCaracter(forma.caller4e, 'alfabético')){band=false; cad += "*Quejoso (Debe ser alfabético)<br>";} }
    if(forma.address4e.value==""){band=false;cad+="*Direccion (No puede ir vacío)<br>";}
    if(forma.visitDate4e.value==""){band=false;cad+="*Visitar (No puede ir vacío)<br>";}
    if(forma.cmptId4e.value=="-1" || forma.cmptId4e.value==""){band=false;cad+="*Tipo de Llamada (No puede ir vacío)<br>";}
    //if(forma.tchnId4e.value=="-1" || forma.tchnId4e.value==""){band=false;cad+="*T?cnico (No puede ir vac?o)<br>";}
    if(band==true){
        if(accion==1){
            forma.axn.value='insert.queja';
            forma.accId.value=cuenta;}
        if(accion==2){
            forma.accId.value=cuenta;
            forma.axn.value='self.update';}
        //forma.accId.value=cuenta;
        forma.submit();
        return true;
    }else{
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        //Habilita Boton
        forma.botonGuardar.disabled=false;
//        forma.imgBtn.src="img/botonguardar1.gif";
//        forma.imgBtn.alt="Guardar";
        return false;
    }
}

function fBtnEncuentraCuentaQ(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","");
    addNewField(forma,"actionRet","quejas.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}


function validaFecha(fechaIni, fechaFin){
    if(fechaIni>fechaFin){
                    return false;
                }else{
                    return true;
                }
}

function fBtnValBuscarQuejas(forma){
    band=true;
    var  band1="";
    cad="";
    if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
    var accId = parseInt(forma.accId.value);
    if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)<br>";}
    if(fvalNumericInt(forma.quejaInicial)!=true){band=false;cad+="*No. de Solicitud de Servicio Inicial (Debe ser numérico)<br>";}
    var quejaInicial = parseInt(forma.quejaInicial.value);
    if(quejaInicial==0){band=false;cad+="*No. de Solicitud de Servicio Inicial (Debe ser mayor que 0)<br>";}
    if(fvalNumericInt(forma.quejaFinal)!=true){band=false;cad+="*No. de Solicitud de Servicio Final (Debe ser numérico)<br>";}
    var quejaFinal = parseInt(forma.quejaFinal.value);
    if(quejaFinal==0){band=false;cad+="*No. de Solicitud de Servicio Final (Debe ser mayor que 0)<br>";}
    if(forma.quejaInicial.value == "" && forma.quejaFinal.value != "" || forma.fechaInicial.value == "" && forma.fechaFinal.value != "" || forma.fechaInicialV.value == "" && forma.fechaFinalV.value != ""){band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos<br>";}
    if(forma.quejaFinal.value != ""){
    var q1 = parseInt(forma.quejaInicial.value);
    var q2 = parseInt(forma.quejaFinal.value);
    if(q1 > q2)
            {band=false;cad+="No. de Solicitud de Servicio Incial debe ser menor al No. de Solicitud de Servicio Final<br>"}}
    if(forma.fechaInicial.value != "" && forma.fechaFinal.value != ""){
                var sDia0 = "";
                var sMes0 = "";
                var sAno0 = "";
                
                var sDia1 = "";
                var sMes1 = "";
                var sAno1 = "";
                
                sDia0 = forma.fechaInicial.value;
                sMes0 = forma.fechaInicial.value;
                sAno0 = forma.fechaInicial.value;
                sDia0 = sDia0.substr(0,2);
                sMes0 = sMes0.substr(3,2);
                sAno0 = sAno0.substr(6,4);
                
                inicio = sAno0+sMes0+sDia0; //fecha inicial
                
                sDia1 = forma.fechaFinal.value;
                sMes1 = forma.fechaFinal.value;
                sAno1 = forma.fechaFinal.value;
                sDia1 = sDia1.substr(0,2);
                sMes1 = sMes1.substr(3,2);
                sAno1 = sAno1.substr(6,4);
                
                fin = sAno1+sMes1+sDia1; //fecha final
                
                   if(!validaFecha(inicio,fin)){
                     band=false;
                     cad+="Fecha de Realización(*La fecha inicial no debe de ser mayor a la fecha final)<br>";
                }
       }
       
        if(forma.fechaInicialV.value != "" && forma.fechaFinalV.value != ""){
                var sDia0 = "";
                var sMes0 = "";
                var sAno0 = "";
                
                var sDia1 = "";
                var sMes1 = "";
                var sAno1 = "";
                
                sDia0 = forma.fechaInicialV.value;
                sMes0 = forma.fechaInicialV.value;
                sAno0 = forma.fechaInicialV.value;
                sDia0 = sDia0.substr(0,2);
                sMes0 = sMes0.substr(3,2);
                sAno0 = sAno0.substr(6,4);
                
                inicio = sAno0+sMes0+sDia0; //fecha inicial
                
                sDia1 = forma.fechaFinalV.value;
                sMes1 = forma.fechaFinalV.value;
                sAno1 = forma.fechaFinalV.value;
                sDia1 = sDia1.substr(0,2);
                sMes1 = sMes1.substr(3,2);
                sAno1 = sAno1.substr(6,4);
                
                fin = sAno1+sMes1+sDia1; //fecha final
                
                if(!validaFecha(inicio,fin)){
                     band=false;
                     cad+="Fecha de Visita(*La fecha inicial no debe de ser mayor a la fecha final)<br>";
                }
                
       }
       
    if(band!=false){
       if(forma.accId.value=="" && forma.quejaInicial.value=="" && forma.quejaFinal.value=="" && forma.status.value==" "
            && forma.fechaInicial.value=="" && forma.fechaFinal.value=="" && forma.fechaInicialV.value=="" && forma.fechaFinalV.value=="" && forma.level.value == " "
            && forma.subId.value=="-1" && forma.secId.value=="-1" && forma.deptId.value=="-1"
            && forma.techniciansName.value=="" && forma.createdUser=="-1"
            && (forma.ctId.value=="-1" || forma.ctId.value=="") && (forma.cmptId.value=="-1" || forma.cmptId.value=="") && (forma.cmpt2Id.value=="-1" || forma.cmpt2Id.value=="")
           ){
            ALERTAGENERAL("Debe de especificar al menos un parámetro de búsqueda");
         }
         else{
            forma.afterInsert.value="0";
            forma.botBuscar.disabled=true;
           /* forma.imgBuscar.src="img/botonejecutar3.gif";
            forma.imgBuscar.alt="";*/
            fBtnSubmit(forma,'findComplaint');
        }
    }else{ 		
          ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
    }
}

function submitUser(event, forma){
     if(obtenTecla(event)==13)
    { 
        fBtnValBuscarQuejas(forma);
    return false;
    }
    return true;
}

function fLimpiarFechaInicial(forma){
    forma.fechaInicial.value="";
}
function fLimpiarFechaFinal(forma){
    forma.fechaFinal.value="";
}

function fLimpiarFechaInicialV(forma){
    forma.fechaInicialV.value="";
}
function fLimpiarFechaFinalV(forma){
    forma.fechaFinalV.value="";
}

function fBtnSubmitPager(forma,axnPager,axn,val){
    if('pager.first' == axnPager || 'pager.prev' == axnPager || 'pager.next' == axnPager || 'pager.last' == axnPager){
            forma.axnPager.value = axnPager;
            forma.axn.value = axn;
            forma.submit();
    }else if('pager.jump' == axnPager){
            forma.j2p.value = val;
            forma.axnPager.value = axnPager;
            forma.axn.value = axn;
            forma.submit();
    }else if('pager.setPg' == axnPager){
            forma.pgs.value = val;
            forma.axnPager.value = axnPager;
            forma.axn.value = axn;
            forma.submit();
    }else if('find' == axn){
            if(this.fvalBuscar){
                    if(fvalBuscar(forma)){
                            forma.axn.value = axn;
                            forma.submit();
                    }
            }else{
                    ALERTAGENERAL('falta definir la funcion fvalBuscar!!!');
            }
    }else if(this.fValida){
            if(fValida(forma)){
                    forma.axn.value = axn;
                    forma.submit();
            }
    }else{
            ALERTAGENERAL('falta definir la funcion fValida!!!');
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
                        bFlag = true;
                    }
            }
    }
    if(!bFlag){
            ALERTAGENERAL("Seleccione uno o mas registros.");
    }else{        
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printQueja';
         forma.submit();	
         forma.target = '_self';
    }
    return false
}
function imprimirRaiser(forma){
    var bFlag = false;
    var numElements = 0;
    var bCan2 = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            //ALERTAGENERAL(elems[i].value);
            if(elems[i].checked){
                bFlag = true;
                //ALERTAGENERAL(document.getElementById("band_"+elems[i].value).value);
                if( document.getElementById("band_"+elems[i].value).value =='TRUE'){    
                }
                else{ 
                    ALERTAGENERAL("Imposible imprimir la Solicitud de Servicio No. "+ elems[i].value+ "<br> El tipo de llamada debe ser CANCELACION DE RAISER, REUBICACION Ó TOMA NUEVA ");
                    return false;
                }
            }
        }
    }
    if(!bFlag){
            ALERTAGENERAL("Seleccione uno o mas registros.");
    }else{        
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printRaiser';
         forma.submit();	
         forma.target = '_self';
    }
    return false;
}

function fBtnRegresaAclaracionesAccount(forma){
    forma.action='aclaraciones.do?axn=quejasView&accId=' + forma.accId4e.value;
    forma.axn.value='';
    forma.submit();
    }
function fBtnRegresaAclaracionesAccountEdit(forma,valor){
   
    forma.action='aclaraciones.do?axn=quejasView&accId=' + valor;
  
    forma.submit();
    }
