function fvalBuscar(forma){
    return true;
}
function fValida(forma){
    return true;
}

function fBtnEncuentra(forma){
        fBtnEncuentraCuenta(forma)
}

function fllave(radio, forma){
    var mov="";
    for(var i=0;i<radio.value.length;i++)
        if(radio.value.charAt(i)>='0' && radio.value.charAt(i)<='9')
            mov += radio.value.charAt(i);
    forma.movId.value = mov;
}

function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findAccount");
    addNewField(forma,"actionRet","fixDue.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraFolio(forma){
    addNewField(forma,"fieldRet","folId");
    addNewField(forma,"axnRet","findFolio");
    addNewField(forma,"actionRet","fixDue.do");
    forma.action='folLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentra(forma){
    forma.accId.value="";
    forma.folId.value="";
    forma.tipoId.value="";
    if(forma.tipoFix.value=="cuenta")
        fBtnEncuentraCuenta(forma)
    else if(forma.tipoFix.value=="folio")
        fBtnEncuentraFolio(forma)
}

function fVistaVacia(forma){
    forma.tipoId.value='';
    forma.axn.value = 'viewEmpty';
    forma.submit();
}


function fCancelar(forma){
    fVistaVacia(forma);
}

function fCorregirSaldo(forma){
    if(forma.movId.value == "")
    {
        ALERTAGENERAL("Debe selccionar al menos un Movimiento");
        return false;
    } 
    bootbox.dialog({ 
        title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
        message : "<h5 class='text-center'><strong> &#191;Desea Dividir el Movimiento&#63;</strong></h5>",
        buttons : {
            confirm: {
                label: "Aceptar",
               className: 'bootbox-close-button principal',
                callback: function(result){
                     if (result) {
                        forma.axn.value = 'corrigeSaldo';
                       forma.submit();
                       forma.target = '_self';  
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
   /* var aut = confirm("Desea Dividir el Movimiento?");
    if(aut){
        forma.axn.value = 'corrigeSaldo';
        forma.submit();
        forma.target = '_self';
    }*/
}

function fOnEnter(event,forma ){
    if(obtenTecla(event)==13){
        var band = true; 
        if( forma.tipoId.value==""){
            return false;
        }
        if( !fvalidarCaracter(forma.tipoId,"numerico") ){
            band = false;
            ALERTAGENERAL("El dato tiene que ser numérico");
            return false;
        }  
        if(band) { 
            forma.accId.value=forma.tipoId.value;
            forma.folId.value=forma.tipoId.value;
            forma.tipoId.value="";
            if(forma.tipoFix.value=="cuenta"){
                fBtnSubmit(forma,'findAccount');
                return false;
            }
            else if (forma.tipoFix.value=="folio"){
                fBtnSubmit(forma,'findFolio'); 
                return false;
            }  
        }
        else if(!band){
            fVistaVacia(forma);
            return true;
        }
        return false;
    }
    return true;
}

function fBuscaCuenta( forma ){
    forma.axn.value = 'findAccount';
    forma.submit();
    forma.target = '_self';
}

function fLoad( ){
    document.onkeydown = function(){ return hotkeyDesc( event, document.forms[0] ) } ;
}

function fLoadOthers(event){
    document.onkeydown = function(event){ return hotkeyDesc( event, document.forms[0] ) } ;
}

function hotkeyDesc(event, forma)
{
    switch ( obtenTecla(event) ){
        case 27 :                              //Tecla ESC
                    fVistaVacia(forma); 
                    return false;
                    break;
        default: 
           return true;
    }
    
}


function fsetTipoFix(forma,valor){
    forma.tipoFix.value=valor;
    fVistaVacia(forma);
}

$(function() {
    $('#toggle-event').change(function() {
      if($(this).prop('checked')){
          $('#toggle-group').val("folio");
          //alert("clientte");
          this.form.tipoFix.value = "folio";
          this.form.radioFix.value = "folio";
          fsetTipoFix(this.form, "folio");
                  
      }
      else{
          $('#toggle-group').val("cuenta");
           //alert("cuenta");
           this.form.tipoFix.value = "cuenta";
           this.form.radioFix.value = "cuenta";
           fsetTipoFix(this.form, "cuenta");
      }
    })
   
  });