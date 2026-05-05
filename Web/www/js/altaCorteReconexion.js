function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnValBuscar(forma){
    band=true;
    cad="";
    var x;var y;
    if(fvalNumericInt(forma.cuenta)!=true /*|| fvalNumericInt(forma.cuentaFinal)!=true*/){band=false;cad+="*Cuenta (Debe ser un número entero)\n\n";}
        x = parseInt(forma.cuenta.value);
    // y = parseInt(forma.cuentaFinal.value);
    if(x==0 /*|| y==0*/){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
    if(fvalNumericInt(forma.mesesAdeudo)!=true || fvalNumericInt(forma.mesesAdeudoFinal)!=true){band=false;cad+="*Meses Adeudo (Debe ser un número entero)\n\n";}
     x = parseInt(forma.mesesAdeudo.value);
     y = parseInt(forma.mesesAdeudoFinal.value);
    //if(x==0 || y==0){band=false;cad+="*Meses Adeudo (Debe ser mayor que 0)\n\n";}
    if(x>y){band=false;cad+="*Meses Adeudo Inicial debe ser menor a Meses Adeudo Final\n\n";}
    if(fvalidarCaracter(forma.consumo,'flotante')!=true || fvalidarCaracter(forma.consumoFinal,'flotante')!=true){band=false;cad+="*Consumo (Debe ser numérico)\n\n";}
     x = parseFloat(forma.consumo.value);
     y = parseFloat(forma.consumoFinal.value);
    if(x==0 || y==0){band=false;cad+="*Consumo (Debe ser mayor que 0)\n\n";}
    if(x>y){band=false;cad+="*Consumo Inicial debe ser menor a Consumo Final\n\n";}
    if(fvalNumericInt(forma.importe)!=true || fvalNumericInt(forma.importeFinal)!=true){band=false;cad+="*Importe (Debe ser un número entero)\n\n";}
     x = parseInt(forma.importe.value);
     y = parseInt(forma.importeFinal.value);
    if(x==0 || y==0){band=false;cad+="*Importe (Debe ser mayor que 0)\n\n";}
    if(x>y){band=false;cad+="*Importe Inicial debe ser menor al Importe Final\n\n";}
    if(fvalNumericInt(forma.agrupacion)!=true){band=false;cad+="*Agrupación (Debe ser un número entero)\n\n";}
     x = parseInt(forma.agrupacion.value);
    if(x==0){band=false;cad+="*Agrupación (Debe ser mayor que 0)\n\n";}
    if( /*forma.cuenta.value == "" && forma.cuentaFinal.value != "" ||*/ 
        forma.colonia.value == "-1" && forma.coloniaFinal.value != "-1" ||
        forma.mesesAdeudo.value == "" && forma.mesesAdeudoFinal.value != "" ||
        forma.consumo.value == "" && forma.consumoFinal.value != "" ||
        forma.importe.value == "" && forma.importeFinal.value != ""
       )
    {band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos\n\n";}
    
    if(band){
       if(forma.cuenta.value=="" && forma.colonia.value=="-1" && forma.coloniaFinal.value=="-1" && forma.mesesAdeudo.value==""
          && forma.mesesAdeudoFinal.value=="" && forma.consumo.value==""  && forma.consumoFinal.value=="" && forma.importe.value==""
              && forma.importeFinal.value=="" && forma.medidor.value=="" && forma.diametroToma.value=="-1"
              && forma.marcaMedidor.value=="-1" && forma.tipoMedidor.value=="-1" && forma.subsistema.value=="-1"
              && forma.sector.value=="-1" && forma.manzana.value=="" && forma.lote.value=="" && forma.fraccion.value==""
              && forma.tarifa.value=="-1" && forma.giro.value=="-1" && forma.tipoUsuario.value=="-1" && forma.claseUsuario.value=="-1"
              && forma.agrupacion.value=="" && forma.anomalia.value=="-1" && forma.cactId.value=="-1"){
              alert("Debe de especificar al menos un parámetro de búsqueda");
       }
       else{
            forma.botBuscar.disabled=true;
            fBtnSubmit(forma,'self.find');
            return true;
       }
    
    }
    else 
       alert("Verifique los siguientes campos:\n\n"+cad);  
    return false;
}

function fBtnAltaOrdenTrabajo(forma) {
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked) iFlag++;
        }
    }
    if(iFlag >= 1){  
        forma.axn.value = 'alta.OT';
        forma.submit();
        forma.target = '_self';
    }else{  
        alert("Seleccione uno o mas registros.");
    }
}

function fBtnEncuentraCuenta(forma){
forma.cuenta.value="";
addNewField(forma,"fieldRet","cuenta");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","altaCorteReconexion.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnEncuentraCuentaA(forma){
forma.agrupacion.value="";
addNewField(forma,"fieldRet","agrupacion");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","altaCorteReconexion.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

/*Funcion para validar que el usuario dio un enter sobre alguno 
de los objetos del form y asi detonar el submit de la pagina. (no se copia exactamente igual, hay que checar las funciones del botón submit)
*/
function submitUser(event, forma){
    if(event.keyCode == "13"){
        if(fBtnValBuscar(forma))
            return false;
    }
    return true;
}
