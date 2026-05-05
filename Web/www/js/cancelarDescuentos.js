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
    var descuento="";
    for(var i=0;i<radio.value.length;i++)
        if(radio.value.charAt(i)>='0' && radio.value.charAt(i)<='9')
            descuento += radio.value.charAt(i);
    forma.hdiscId.value = descuento;
}

function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findAccount");
    addNewField(forma,"actionRet","cancelarDescuentos.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraFolio(forma){
    addNewField(forma,"fieldRet","folId");
    addNewField(forma,"axnRet","findFolio");
    addNewField(forma,"actionRet","cancelarDescuentos.do");
    forma.action='folLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentra(forma){
    forma.accId.value="";
    forma.folId.value="";
    forma.tipoId.value="";
    if(forma.tipoDescuento.value=="cuenta")
        fBtnEncuentraCuenta(forma)
    else if(forma.tipoDescuento.value=="folio")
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

function fCancelarDescuento(forma){
    if(forma.hdiscId.value == "")
    {
        ALERTAGENERAL("Debe selccionar al menos un Descuento");
        return false;
    }
    bootbox.dialog({
        title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
        message : "<h5 class='text-center'><strong> &#191;Desea cancelar el Descuento&#63; </strong></h5>",
        buttons : {
            confirm: {
                label: "Aceptar",
                className: 'bootbox-close-button principal',
                callback: function(result){
                     if (result) {
                         forma.axn.value = 'cancelarDescuento';
                            forma.submit();
                            forma.target = '_self';
                     }
                  }
            },
            cancel: {
                label: "Cancelar",
                className: 'bootbox-close-button principal'
                    
            }
        }
       });
    /*var aut = confirm("Desea cancelar el Descuento?");
    if(aut){
        forma.axn.value = 'cancelarDescuento';
        forma.submit();
        forma.target = '_self';
    }*/
}

function fOnEnter(event, forma ){
    if( obtenTecla(event) =='13'){
        var band = true; 
        if( forma.tipoId.value=="" ){ 
            //return false;
            band = false;
        }
        if( !fvalidarCaracter(forma.tipoId,"numerico") ){
            band = false;
            ALERTAGENERAL("El dato tiene que ser numérico");
        }  
        if(band) {
                forma.accId.value=forma.tipoId.value;
                forma.folId.value=forma.tipoId.value;
                forma.tipoId.disabled=true;
                if(forma.tipoDescuento.value=="cuenta"){
                    fBtnSubmit(forma,'findAccount');
                }
                else if (forma.tipoDescuento.value=="folio"){
                    fBtnSubmit(forma,'findFolio'); 
                }  
                //return true;
                
        }
        else if(!band){
            fVistaVacia(forma);
            //return true;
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
    document.onkeydown = function(){ hotkeyDesc( document.forms[0] ) } ;
}

function hotkeyDesc(forma)
{
    switch ( window.event.keyCode ){
        case 27 :   window.event.keyCode = 36;                  //Tecla ESC
                    fVistaVacia(forma); 
                    break;
    }
}


function shcdp(obj){
    var s = "";
    for(var x in obj){
        s += x + "='" + obj[x] +"', ";
    }
    ALERTAGENERAL(s);
}

function fdisabledButon(forma){
    forma.isTotalDiscount.value = "";
    forma.btnDesc.disabled=true;
   /* forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
}

function fsetTipoDescuento(forma,valor){
    forma.tipoDescuento.value=valor;
    fVistaVacia(forma);
}

function fRegresaJuridico( forma , axn , cuenta ){
    forma.action='juridico.do?axn='+ axn +'&accId=' + cuenta + '&ldeptId=-1&cactId=-1' ;
    forma.axn.value='';
    forma.submit();    
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        return fOnEnter(event, forma);
    }
     return true  
}
$(function() {
    $('#toggle-event').change(function() {
      if($(this).prop('checked')){
          $('#toggle-group').val("folio");
        //  alert("folio");
          this.form.tipoDescuento.value = "folio";
          this.form.radioDescuento.value = "folio";
          fsetTipoDescuento(this.form, "folio");
                  
      }
      else{
          $('#toggle-group').val("cuenta");
         //  alert("cuenta");
           this.form.tipoDescuento.value = "cuenta";
           this.form.radioDescuento.value = "cuenta";
           fsetTipoDescuento(this.form, "cuenta");
      }
    })
   
  });
