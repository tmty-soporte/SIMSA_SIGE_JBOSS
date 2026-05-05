function fvalBuscar(forma){
    return true;
}
function fValida(forma){
    return true;
}
function fBtnEncuentra(forma){
        fBtnEncuentraCuenta(forma)
}

function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findAccount");
    addNewField(forma,"actionRet","descuentos.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraFolio(forma){
    addNewField(forma,"fieldRet","folId");
    addNewField(forma,"axnRet","findFolio");
    addNewField(forma,"actionRet","descuentos.do");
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
function fRegresaJuridico( forma , axn , cuenta ){
    forma.action='juridico.do?axn='+ axn +'&accId=' + cuenta + '&ldeptId=-1&cactId=-1' ;
    forma.axn.value='';
    forma.submit();    
}
function fvalidaCamposFilter(forma){
    var cad="";
    var band=true;
    if(forma.pdiscDescription.value=="-1"){band=false; cad += "*Motivo (Debe elegir una opción)<br>";}
    if(forma.hdiscComments.value==""){band=false; cad += "*Comentario (Debe a&ntilde;adir un comentario)<br>";}
    if(!fValidaCeros(forma)){band=false; cad += "*Descuento (La cantidad descuento debe ser menor o igual a la cantidad adeudada)";}
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        return false;
    }
    return true;
}

function fOpenWinDialog( forma ){
    try{
        if (vent != null) vent.close();
    }catch(e){
//      ALERTAGENERAL(e.name +"<br>"+ e.message);
    }
        var x = "";
        var w=412;  
        var h=212;  
     
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
    return vent;
}

function fCancelar(forma){
    fVistaVacia(forma);
}

function fDescuentosInfo(forma){
//    fOpenWinDialog();
//    forma.target = '_detail';
//    forma.axn.value = 'descuentosInfo';
//    forma.submit();
//    forma.target = '_self';
    console.log("looking for div");
    if(document.getElementById('descInfo')){
        console.log("foundDiv");
        let div = document.createElement("div");
        div.setAttribute('id','testingModal2');
        div.style.visibility = "visible";
        div.innerHTML = document.getElementById('descInfo').innerHTML;
        bootbox.dialog({
		title : "",
		message : div,
		buttons : {
			success : {
				label : "Aceptar",
				className : "btn-primary principal",
			}
		}
	});
    }
}

function fDoDiscount(forma){
    if(fvalidaCamposFilter(forma)){
        /*forma.axn.value = 'doDiscount';
        forma.submit();
        window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
        forma.target = '_detail';
        forma.axn.value = 'printaccDisc';
        forma.submit(); 
        forma.target = '_self';
        setTimeout("document.forms[0].submit()",1000);*/
        /* window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_self';
         forma.axn.value = 'doDiscount';
         forma.submit();    
         forma.target = '_detail';
         forma.axn.value='printaccDisc';
         setTimeout("document.forms[0].submit()",1000)*/
        forma.btnDesc.disabled=true;
        /*forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
        forma.axn.value = 'doDiscount';
        forma.submit();
        forma.target = '_self';
        
    }
    else{
        forma.btnDesc.disabled=true;
        /*forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
    }
}

function fImprimirCuenta(forma){
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'printaccDisc';
         forma.submit();    
         forma.target = '_self';
         forma.axn.value='';
}

function fOnEnter(event, forma ){
    if(obtenTecla(event)=='13'){
        var band = true; 
        if( forma.tipoId.value=="" ){ 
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
                forma.tipoId.disabled=true;
                if(forma.tipoDescuento.value=="cuenta"){
                    fBtnSubmit(forma,'findAccount');
                }
                else if (forma.tipoDescuento.value=="folio"){
                    fBtnSubmit(forma,'findFolio'); 
                }  
                
        }
        else if(!band){
            fVistaVacia(forma);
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
    document.onkeydown = function(){ return hotkeyDesc( event, document.forms[0] ); } ;
}

function fLoadOthers( event ){
    document.onkeydown = function(event){ return hotkeyDesc( event, document.forms[0] ); } ;
}

function hotkeyDesc(event, forma)
{
    switch ( obtenTecla(event) ){
        case 27 :   //window.event.keyCode = 36;                  //Tecla ESC
                    fVistaVacia(forma);
                    return false;
                    break;
        default:
            return true;
    }
}


function shcdp(obj){
    var s = "";
    for(var x in obj){
        s += x + "='" + obj[x] +"', ";
    }
    ALERTAGENERAL(s);
}

function fCaculate(event, forma){
    if(obtenTecla(event) == 13){
    var elems = forma.elements;
        var totalDesc = 0;
        var subtotal = document.getElementById("subtotalImporte").innerHTML.replace(/,/,''); 
            subtotal = subtotal.replace(/,/,'');
        var bandNeg = false, bandFlot = false;
        var taxes = 0;
    for(var i = 0; i < elems.length; i++){
            var campo = elems[i];
            if(campo.name.indexOf("sub_") == 0){
                var sub = campo.value;
                sub = sub.replace(/,/,'');
                sub = sub.replace(/,/,'');
                var elementNum = campo.name.substr(4);
                if ( document.getElementById("cong_" + elementNum) ) 
                    var desc = elems["cong_" + elementNum];
                else
                    var desc = elems["mov_" + elementNum];
                var tot = parseFloat(sub) - parseFloat(desc.value);
                var tax = parseFloat(elems["percTax_" + elementNum].value);
                if(!fvalidarCaracter(desc, 'flotante') || desc.value == ""){
                    desc.value = "0.00";
                    tot = sub;
                    bandFlot = true;
                }
                if(parseFloat(tot) < 0){
                    desc.value = "0.00";
                    tot = sub;
                    bandNeg = true;
                }
                totalDesc += parseFloat(desc.value);
                document.getElementById("tot_"+elementNum).value =  fFormatoCantidad( tot );
                tax = tot * (tax/100);
                taxes += parseFloat(tax);
                document.getElementById("tax_"+elementNum).value =  fFormatoCantidad( tax );
                document.getElementById("total_"+elementNum).value =  fFormatoCantidad( tot + parseFloat(tax) );
            }
    }
        if(bandFlot){
            ALERTAGENERAL("Cantidad de descuento incorrecta<br>La cantidad descuento debe ser flotante");
        }
        if(bandNeg){
            ALERTAGENERAL("Cantidad de descuento incorrecta<br>La cantidad descuento debe ser menor o igual a la cantidad adeudada");
        }
        document.getElementById("subtotalDisc").innerHTML =  fFormatoCantidad( totalDesc );
        forma.amountDiscount.value = totalDesc ;
        if(parseFloat(subtotal) != 0)
            document.getElementById("percentDescuento").innerHTML =  fFormatoCantidad( (totalDesc*100) / parseFloat(subtotal) ) + " %";
        forma.percentDiscount.value = (totalDesc / parseFloat(subtotal))*100;
        document.getElementById("subtotalSubtotal").innerHTML =  fFormatoCantidad( parseFloat(subtotal) - totalDesc  );
        document.getElementById("subtotalTaxes").innerHTML =  fFormatoCantidad( taxes );
        document.getElementById("subtotalTotal").innerHTML =  fFormatoCantidad( (parseFloat(subtotal) - totalDesc) + taxes  );
        forma.btnDesc.disabled=false;
        /*forma.imgDesc.src = forma.imgDesc.src.replace(/3.gif/,'1.gif');*/
        totalDesc = Math.round( totalDesc *100)/100;
        forma.totalAmount.value = Math.round( forma.totalAmount.value *100)/100;
        //ALERTAGENERAL(totalDesc+" <-> "+forma.totalAmount.value);
        //ALERTAGENERAL((Math.round( totalDesc *100)/100)+" <-> "+(Math.round( totalDesc *100)/100));
        if(parseFloat(totalDesc) > parseFloat(forma.totalAmount.value)){
            //fdisabledButon(forma);
            forma.btnDesc.disabled=true;
           /* forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
            ALERTAGENERAL("Se a superado el límite de Cantidad permitida para un Descuento");
        }
        if(parseFloat(totalDesc)==0){
            //fdisabledButon(forma);
            forma.btnDesc.disabled=true;
            /*forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
        }
        if(parseFloat(totalDesc) == parseFloat(forma.totalAmount.value)){
            forma.isTotalDiscount.value = "true";
        }
    return false;
    }
    return true;
}

function fCaculateGroups(event, forma){
    if(obtenTecla(event) == 13){
        var ultimoMov = "";
        var dif = 0;
    var elems = forma.elements;
        var grupoNum = 0;
        var totalDesc = 0;
        var subtotal = document.getElementById("subtotalImporte").innerHTML.replace(/,/,''); 
            subtotal = subtotal.replace(/,/,'');
        var bandNeg = false, bandFlot = false;
        //var taxes = 0;
    for(var i = 0; i < elems.length; i++){
            var campo = elems[i];
            if(campo.name.indexOf("subG_") == 0){
                var sub = campo.value;
                sub = sub.replace(/,/,'');
                sub = sub.replace(/,/,'');
                var elementNum = parseInt(campo.name.substr(5));
                var desc = elems["congG_" + elementNum];
                var tot = parseFloat(sub) - parseFloat(desc.value);
                dif = 0;
                //var tax = parseFloat(elems["percTax_" + elementNum].value);
                if(!fvalidarCaracter(desc, 'flotante')){
                    desc.value = "0.00";
                    //tot = sub;
                    bandFlot = true;
                }
                if(parseFloat(tot) < 0){
                    desc.value = 0;
                    //tot = sub;
                    elems["congG_" + elementNum].value = "0";
                    bandNeg = true;
                }
                totalDesc += parseFloat(desc.value);
                if(parseFloat(totalDesc) > parseFloat(forma.totalAmount.value)){
                    //fdisabledButon(forma);
                    forma.btnDesc.disabled=true;
                   /* forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
                    ALERTAGENERAL("Se a superado el límite de Cantidad permitida para un Descuento");
                    return false;
                }
                var numConcepts = elems["numConceptsG_" + elementNum];
                for(var j = 0; j < elems.length && parseFloat(desc.value) > 0 ; j++){
                    var campoMov = elems[j];
                    if(campoMov.name.indexOf("mov_") == 0){
                        var movimiento = campoMov.name.substr(4);
                        var e=document.getElementById("movGroup_" + movimiento + "_" + elementNum);
                        if(e) {
                            var subtotalMov = elems["sub_" + movimiento].value;
                            subtotalMov = subtotalMov.replace(/,/,'');
                            subtotalMov = subtotalMov.replace(/,/,'');
                            var descuento = (parseFloat(subtotalMov)*100) / parseFloat(sub) ;
                            descuento = (parseFloat(descuento) * parseFloat(desc.value))/100;
                            descuento = fFormatoCantidad( descuento );
                            descuento = descuento.replace(/,/,'');
                            descuento = descuento.replace(/,/,'');
                            document.getElementById("mov_"+movimiento).value = descuento;//fFormatoCantidad(Math.round(descuento*100)/100);
                            dif +=  parseFloat((descuento));
                        }
                    }
                } 
                //Validar diferencias de concepto
                if( (parseFloat(desc.value) > 0) && ( parseFloat(desc.value) != (Math.round(dif*100)/100) ) ) {
                    var diferencia = parseFloat(desc.value) - (Math.round(dif*100)/100);
                    //Se vuelve a iterar para validar cual sera el elemento a restar
                    forJ:
                    for(var j = 0; j < elems.length && parseFloat(desc.value) > 0 ; j++){
                        var campoMov = elems[j];
                        if(campoMov.name.indexOf("mov_") == 0){
                            var movimiento = campoMov.name.substr(4);
                            var e=document.getElementById("movGroup_" + movimiento + "_" + elementNum);
                            if(e) {
                                var subtotalMov = elems["sub_" + movimiento].value;
                            
                                subtotalMov = subtotalMov.replace(/,/,'');
                                subtotalMov = subtotalMov.replace(/,/,'');
                                
                                if(diferencia > 0){
                                    //Valido si el movimiento despues de una supuesta suma tendra valor menor a subtotal 
                                    if( (document.getElementById("mov_"+movimiento).value + (diferencia*-1) ) <= subtotalMov){
                                        document.getElementById("mov_"+movimiento).value = fFormatoCantidad(Math.round((parseFloat(document.getElementById("mov_"+movimiento).value) + parseFloat(diferencia))*100)/100);
                                        break forJ;
                                    }
                                } else if (diferencia < 0){
                                    //Valido si el movimiento despues de una supuesta resta tendra valor mayor a cero 
                                    if( (document.getElementById("mov_"+movimiento).value - (diferencia*-1) ) > 0){
                                        document.getElementById("mov_"+movimiento).value = fFormatoCantidad(Math.round((parseFloat(document.getElementById("mov_"+movimiento).value) + parseFloat(diferencia*1))*100)/100);
                                        break forJ;
                                    }
                                }
                            }
                        }
                    }   
                }
                
                //Fin de for
                desc.value = "0.00";
            }
    }
        if(bandFlot){
            ALERTAGENERAL("Cantidad de descuento incorrecta<br>La cantidad descuento debe ser flotante");
            return false;
        }
        if(bandNeg){
            ALERTAGENERAL("Cantidad de descuento incorrecta<br>La cantidad descuento debe ser menor o igual a la cantidad adeudada");
            return false;
        }
        totalDesc = Math.round( totalDesc *100)/100;
        forma.totalAmount.value = Math.round( forma.totalAmount.value *100)/100;
        //ALERTAGENERAL(totalDesc+" <-> "+forma.totalAmount.value);
        //ALERTAGENERAL((Math.round( totalDesc *100)/100)+" <-> "+(Math.round( totalDesc *100)/100));
        if(parseFloat(totalDesc) > parseFloat(forma.totalAmount.value)){
            //fdisabledButon(forma);
            forma.btnDesc.disabled=true;
            /*forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
            ALERTAGENERAL("Se a superado el límite de Cantidad permitida para un Descuento");
            return false;
        }
        if(parseFloat(totalDesc) == parseFloat(forma.totalAmount.value)){
            forma.isTotalDiscount.value = "true";
        }
        fCaculate(event, forma);
    return false;
    }
    return true;
}

function fdisabledButon(forma){
    forma.isTotalDiscount.value="";
    forma.btnDesc.disabled=true;
   /* forma.imgDesc.src = forma.imgDesc.src.replace(/1.gif/,'3.gif');*/
}

function fsetTipoDescuento(forma,valor){
    forma.tipoDescuento.value=valor;
    fVistaVacia(forma);
}

function fValidaCeros(forma){
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        var campo = elems[i];
        if(campo.name.indexOf("mov_") == 0){
            if(campo.value == ""){
                campo.value = "0.00"
                return false;
            }
            else if(!fvalidarCaracter(campo, 'flotante')){
                return false;
            }
            
        }
    }
    return true;
}
$(function() {
    $('#toggle-event').change(function() {
      if($(this).prop('checked')){
          $('#toggle-group').val("folio");
          //alert("folio");
          this.form.tipoDescuento.value = "folio";
          this.form.radioDescuento.value = "folio";
          fsetTipoDescuento(this.form, "folio");
                  
      }
      else{
          $('#toggle-group').val("cuenta");
          // alert("cuenta");
           this.form.tipoDescuento.value = "cuenta";
           this.form.radioDescuento.value = "cuenta";
           fsetTipoDescuento(this.form, "cuenta");
      }
    })
   
  });
