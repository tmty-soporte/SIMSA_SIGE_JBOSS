 $(document).on("ready", function(){
 
  $('#input-custom').keydown(function(event) {
        if (event.ctrlKey==true && (event.which == '118' || event.which == '86')) {
            //alert('thou. shalt. not. PASTE!');
            event.preventDefault();
         }
    });
    //document.getElementById("input-custom").placeholder = "________-____-____-____-____________";
    
    //$('#input-custom').mask("********-****-****-****-************", {placeholder:"________-____-____-____-____________"});
    $('#input-custom').on('keyup', function(){
    this.value = this.value.toUpperCase();
    });
    $('#input-custom').on('keypress', function(e){
    key = e.keyCode || e.which;
        tecla = String.fromCharCode(key).toLowerCase();
        letras = "abcdefghijklmnñopqrstuvwxyz0123456789";
        especiales = "8-37-39-46";
        tecla_especial = false
            for(var i in especiales){
                if(key == especiales[i]){
                    tecla_especial = true;
                break;
            }
        }if(letras.indexOf(tecla)==-1 && !tecla_especial){ //Validación de numeros y letras
           return false;
        }   
            dato = this.value;
            if(dato.length == 8){
                $('#input-custom').val(dato + "-");
            }
            if(dato.length == 13){
                $('#input-custom').val(dato + "-");
            }
            if(dato.length == 18){
                $('#input-custom').val(dato + "-");
            }
            if(dato.length == 23){
                $('#input-custom').val(dato + "-");
            }
         });
                           
                      
});
function validaFecha(fechaIni, fechaFin){
    if(fechaIni>fechaFin){
                    return false;
                }else{
                    return true;
                }
}

function validaUUID(uuid){ 

var elements = uuid.split("-");
var cad="";
var band=true, band1=true, band2=true, band3=true, band4=true, band5=true;
for(i = 0; i < elements.length; i++){
//console.log("str: " + "posición: " + i + " Longitud: " + elements[i].length + " texto: " + elements[i]);
if(i == 0){if(elements[0].length > 8){band1=false;}}
if(i == 1){if(elements[0].length > 8){band1=false;}else if(elements[0].length < 8){band1=false;}
if(elements[1].length > 4){band2=false;}else if(elements[1].length < 4){band2=false;}} 
if(i == 2){if(elements[0].length > 8){band1=false;}else if(elements[0].length < 8){band1=false;}
if(elements[1].length > 4){band2=false;}else if(elements[1].length < 4){band2=false;}
if(elements[2].length > 4){band3=false;}else if(elements[2].length < 4){band3=false;}}
if(i == 3){if(elements[0].length > 8){band1=false;}else if(elements[0].length < 8){band1=false;}
if(elements[1].length > 4){band2=false;}else if(elements[1].length < 4){band2=false;}
if(elements[2].length > 4){band3=false;}else if(elements[2].length < 4){band3=false;}
if(elements[3].length > 4){band4=false;}else if(elements[3].length < 4){band4=false;}}
if(i == 4){if(elements[0].length > 8){band1=false;}else if(elements[0].length < 8){band1=false;}
if(elements[1].length > 4){band2=false;}else if(elements[1].length < 4){band2=false;}
if(elements[2].length > 4){band3=false;}else if(elements[2].length < 4){band3=false;}
if(elements[3].length > 4){band4=false;}else if(elements[3].length < 4){band4=false;}
if(elements[4].length > 12){band5=false;}else if(elements[4].length < 12){band5=false;}}
}
if(!band1){cad += "*Bloque 1: El número de caracteres validos en el 1er bloque son 8. <br>";band = false;}
if(!band2){cad += "*Bloque 2: El número de caracteres validos en el 2do bloque son 4. <br>";band = false;}
if(!band3){cad += "*Bloque 3: El número de caracteres validos en el 3er bloque son 4. <br>";band = false;}
if(!band4){cad += "*Bloque 4: El número de caracteres validos en el 4to bloque son 4. <br>";band = false;}
if(!band5){cad += "*Bloque 5: El número de caracteres validos en el 5to bloque son 12. <br>";band = false;}

if(!band){
    uuid = "<br>*UUID (Error en el formato ingresado).<br>"+cad+"Ejemplo: <em>XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX</em><br>"
    return uuid;
    }    
    return true;
}

function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}
function fLimpiarResponseDateI(forma){
forma.responseDateI.value="";
}
function fLimpiarResponseDateF(forma){
forma.responseDateF.value="";
}

function fvalidaCampos(forma){
    var cad="";
    var band=true;
    var uuid = forma.uuId.value;
    if(
    fTrim(forma.uuId.value) == "" &&
    fTrim(forma.accId.value) == "" &&
    fTrim(forma.folioId.value) == "" &&
    fTrim(forma.cancelledStatus.value) == "-1" &&
    fTrim(forma.responseDateI.value) == "" &&
    fTrim(forma.responseDateF.value) == "" &&
    fTrim(forma.paymentId.value) == "" &&
    fTrim(forma.invoiceId.value) == "" &&
    fTrim(forma.noteId.value) == "" &&
    fTrim(forma.tipo.value) == "-1" 
    ){ALERTAGENERAL("Debe de especificar al menos un parámetro de búsqueda.");return false;}
    if( !fvalidarCaracter(forma.accId, 'numerico')){band=false; cad += "*Cuenta (Debe ser número entero).<br>"; console.log("false");}
    if( !fvalidarCaracter(forma.folioId, 'numerico')){band=false; cad += "*Folio (Debe ser número entero).<br>"; console.log("false");}
    if( !fvalidarCaracter(forma.paymentId, 'numerico')){band=false; cad += "*Pago (Debe ser número entero).<br>"; console.log("false");}
    if( !fvalidarCaracter(forma.invoiceId, 'numerico')){band=false; cad += "*Factura (Debe ser número entero).<br>"; console.log("false");}
    if( !fvalidarCaracter(forma.noteId, 'numerico')){band=false; cad += "*Nota de Credito (Debe ser número entero).<br>"; console.log("false");}
    if(forma.responseDateI.value == "" && forma.responseDateF.value != ""){band=false;cad+="*Fecha de Respuesta Final (Para buscar resultados entre dos fechas tienes que llenar ambos campos). <br>";}
    if(forma.responseDateI.value != "" && forma.responseDateF.value != ""){
                var sDia0 = "";
                var sMes0 = "";
                var sAno0 = "";
                
                var sDia1 = "";
                var sMes1 = "";
                var sAno1 = "";
                
                sDia0 = forma.responseDateI.value;
                sMes0 = forma.responseDateI.value;
                sAno0 = forma.responseDateI.value;
                sDia0 = sDia0.substr(0,2);
                sMes0 = sMes0.substr(3,2);
                sAno0 = sAno0.substr(6,4);
                
                inicio = sAno0+sMes0+sDia0; //fecha inicial
                
                sDia1 = forma.responseDateF.value;
                sMes1 = forma.responseDateF.value;
                sAno1 = forma.responseDateF.value;
                sDia1 = sDia1.substr(0,2);
                sMes1 = sMes1.substr(3,2);
                sAno1 = sAno1.substr(6,4);
                
                fin = sAno1+sMes1+sDia1; //fecha final
                
                   if(!validaFecha(inicio,fin)){
                     band=false;
                     cad+="Fecha de Respuesta(*La fecha inicial no debe de ser mayor a la fecha final).<br>";
                }
       }
    if( validaUUID(uuid) != true){band=false; cad += validaUUID(uuid); console.log("false");}
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:<br><br>"+cad);
        return false;
    }
    return true;
}
