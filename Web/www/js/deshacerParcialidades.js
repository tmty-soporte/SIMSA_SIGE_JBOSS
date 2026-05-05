function fOnEnter(forma ){

    if(window.event.keyCode=='13'){
        var band = true; 
        if( forma.accId.value=="" ){ 
            return false;
        }
        window.event.keyCode = 17;  
        if( !fvalidarCaracter(forma.accId,"numerico") ){
            band = false;
            alert("El dato tiene que ser numérico");
        }  
        if(band) {
            forma.axn.value = 'findAccount';
            forma.submit();
        }
        else if(!band){
            fVistaVacia(forma);
        }
    }
}
function fUndoParcialityAccount(forma){
    
    band=true;
    cad="";
    alert(forma.accId.value);
    if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuneta (Debe ser numérico)\n\n";}
    if(forma.accId.value==""){band=false;cad+="*Cuenta (No debe ser vacio)\n\n";}
    if(band==true){
        forma.axn.value = 'undoPartialityAccount';
        forma.submit();
    }else {
        alert("Verifique los siguientes campos:\n\n"+cad);
    }
}
function fCancelar(forma){
    fVistaVacia(forma);
}
 function fVistaVacia(forma){
   // forma.tipoId.value='';
    forma.axn.value = 'viewEmpty';
    forma.submit();
}
 function fRegresaJuridico( forma , axn , cuenta ){
    forma.action='juridico.do?axn='+ axn +'&accId=' + cuenta + '&ldeptId=-1&cactId=-1' ;
    forma.axn.value='';
    forma.submit();    
}

function fCancelarParcialidad(forma){
 
    var aut = confirm("Desea cancelar la Parcialidad?");
    if(aut){
        forma.axn.value = 'undoPartialityAccount';
        forma.submit();
        //forma.target = '_self';
    }
}
function fBtnEncuentra(forma){
        fBtnEncuentraCuenta(forma)
}
function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findAccount");
    addNewField(forma,"actionRet","deshacerParcialidadCuenta.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}