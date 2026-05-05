function fBtnAlta(forma){
    fBtnAgregarAlta(forma);
}

function fBtnAgregarAlta(forma){
    forma.axn.value = 'self.insert';
    forma.submit();
    forma.target = '_self';
}

function fvalBuscar(forma){
    return true;
}

function fValida(forma){
    return true;
}

function fBtnValBuscarMedidor(forma){
    band=true;
    cad="";
    if(!fvalidarCaracter(forma.metId, 'numerico')){
        band=false;
        cad += "*Número de Serie (Debe ser numérico)\n\n";
    }
    if(!fvalidarCaracter(forma.metInvoice, 'alfanumerico')){
        band=false;
        cad += "*Número de Factura (Debe ser alfanumérico)\n\n";
    }
    if(fvalNumericInt(forma.metPo)!=true){
        band=false;
        cad+="*Orden de Compra (Debe ser numérico)\n\n";
    } else if(parseInt(forma.metPo.value)<=0){
        band=false;
        cad+="*Orden de Compra  (Debe ser mayor que 0)\n\n";
    }
    if(fvalNumericInt(forma.metCapMax)!=true){
        band=false;
        cad+="*Limite (Debe ser numérico)\n\n";
    }else if(parseInt(forma.metCapMax.value)<=0){
        band=false;
        cad+="*Limite (Debe ser mayor que 0)\n\n";
    }
    if(band!=false){
        fBtnSubmit(forma,'findMedidor');
        return true;
    }
    else{
        alert("Verifique los siguientes campos:\n\n"+cad); 
        return false;
    } 
}


function submitUser(event, forma){
    if(obtenTecla(event) == 13){ 
        fBtnValBuscarMedidor(forma);
        return false;
    }
}

function fBtnBorrarMedidor(forma){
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
        var aut = confirm("¿Desea que se eliminen los datos?");		
        if(aut){
                forma.axn.value = 'deleteMedidor';
                forma.submit();	
                return true;
        }else{
            return false;
        }
    }else{
        alert("Seleccione uno o mas registros.");
        return false;
    }
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}

function valCampos(forma,serie){
    cad="";
    band=true;
    if(!fvalidarCaracter(forma.metInvoice4e, 'alfanumerico')){
        band=false;
        cad += "*Número de Factura (Debe ser alfanumérico)\n\n";
    }
    if(!fvalidarCaracter(forma.metPo4e, 'numerico')){
        band=false; 
        cad += "*Número de Orden de Compra (Debe ser numérico)\n\n";
    }else if(forma.metPo4e.value <= 0){
        band=false; 
        cad += "*Número de Orden de Compra (Debe ser numérico)\n\n";
    }
    if(!fvalidarCaracter(forma.metCapMax4e, 'numerico')){
        band=false;
        cad += "*Limite (Debe ser numerico)\n\n";
    }  
    if(band==true){
        forma.axn.value='self.update';
        forma.metId.value=serie;
        forma.submit();
    }else 
        alert("Verifique los siguientes campos:\n\n"+cad);
    return false;
}

function valCampos2(forma,accion){
    cad="";
    band=true;
    if(forma.metId4e.value==""){
        band=false;
        cad+="*No. de Serie (No puede ir vacío)\n\n";
    } else if(!fvalidarCaracter(forma.metId4e, 'numerico')){
        band=false;
        cad+="*No. de Serie (Debe ser numérico)\n\n";
    }
    if(!fvalidarCaracter(forma.metInvoice4e, 'alfanumerico')){
        band=false;
        cad += "*Número de Factura (Debe ser alfanumérico)\n\n";
    }
    if(!fvalidarCaracter(forma.metPo4e, 'numerico')){
        band=false; 
        cad += "*Número de Orden de Compra (Debe ser numérico)\n\n";
    }else if(forma.metPo4e.value <= 0){
        band=false; 
        cad += "*Número de Orden de Compra (Debe ser numérico)\n\n";
    }
    if(!fvalidarCaracter(forma.metCapMax4e, 'numerico')){
        band=false;
        cad += "*Limite (Debe ser numerico)\n\n";
    }  
    if(band==true){
        if(accion==1)
            forma.axn.value='insert.medidor';
        if(accion==2)
            forma.axn.value='self.update';
        forma.submit();
    }else 
        alert("Verifique los siguientes campos:\n\n"+cad);
    return false;
}

function fdeshabilitaAlta(forma){
    forma.botonGuardar.disabled="false";
    forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";
}


function fLimpiarFecha(forma,dato){
    document.getElementById(dato).value="";
}