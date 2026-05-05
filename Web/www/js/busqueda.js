function fsetTipoBusqueda(forma,valor){
    forma.opcion.value = valor;
    forma.axn.value = 'cambioBusqueda';
    forma.submit();
}


function fvalidaCamposFilterCliente(forma){

    var cad = "";
    var band = true;
    /* Deshabilitado debido a que algunas veces era necesario que se pudiera escribir algun numero y/o caracter en el nombre*/
    //if(!fvalidarCaracter(forma.clnName, 'alfabetico')){band=false; cad += "Nombre (Debe ser alfabï¿½tico)\n\n";}
    //if(!fvalidarCaracter(forma.clnApPat, 'alfabetico')){band=false; cad += "Apellido Paterno (Debe ser alfabï¿½tico)\n\n";}
    //if(!fvalidarCaracter(forma.clnApMat, 'alfabetico')){band=false; cad += "Apellido Materno (Debe ser alfabï¿½tico)\n\n";}
    if(!fvalidarCaracter(forma.clnRFC, 'alfanumerico')){band=false; cad += "RFC (Debe ser alfanumerico)\n\n";}
    if(!fvalidarCaracter(forma.clnCURP, 'alfanumerico')){band=false; cad += "CURP (Debe ser alfanumerico)\n\n";}
    if(!fvalidarCaracter(forma.clnDirFis, 'direccion')){band=false; cad += "Direcciï¿½n (Debe ser alfabï¿½tico)\n\n";}
    if(!fvalidarCaracter(forma.clnEMail, 'email')){band=false; cad += "Email (Debe ser alfanumï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.clnTel, 'numerico')){band=false; cad += "Telï¿½fono (Debe ser numï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.clnTel2, 'numerico')){band=false; cad += "Telï¿½fono 2 (Debe ser numï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.clnTelCel, 'numerico')){band=false; cad += "Celular (Debe ser numï¿½rico)\n\n";}
     if(!band){
       ALERTAGENERAL(forma.clnName.value());
    
  
    }
    else{

    if(forma.clnName.value == "" && forma.clnApPat.value == "" && forma.clnApMat.value == "" && forma.clnRFC.value == "" && forma.clnCURP.value == "" &&
       forma.clnDirFis.value == "" && forma.clnEMail.value == "" && forma.clnTel.value == "" && forma.clnTel2.value == "" && forma.clnTelCel.value == ""){
                 ALERTAGENERAL('Debe de ingresar al menos un filtro para realizar la búsqueda');
    return false;

    }else{
        forma.botBuscar.disabled=true;
        forma.axn.value='findCliente';
        forma.submit();
     }
   }
   return false;
}

function fvalidaCamposFilterCuenta(forma){
    var cad="";
    var band=true;
    //if(!fvalidarCaracter(forma.clnName, 'alfabetico')){band=false; cad += "Nombre (Debe ser alfabï¿½tico)\n\n";}
    //if(!fvalidarCaracter(forma.clnApPat, 'alfabetico')){band=false; cad += "Apellido Paterno (Debe ser alfabï¿½tico)\n\n";}
    //if(!fvalidarCaracter(forma.clnApMat, 'alfabetico')){band=false; cad += "Apellido Materno (Debe ser alfabï¿½tico)\n\n";}
    if(!fvalidarCaracter(forma.clnRFC, 'alfanumerico')){band=false; cad += "RFC (Debe ser alfanumerico)\n\n";}
    if(!fvalidarCaracter(forma.clnCURP, 'alfanumerico')){band=false; cad += "CURP (Debe ser alfanumerico)\n\n";}
    if(!fvalidarCaracter(forma.clnDirFis, 'direccion')){band=false; cad += "Direcciï¿½n (Debe ser alfabï¿½tico)\n\n";}
    if(!fvalidarCaracter(forma.clnEMail, 'email')){band=false; cad += "Email (Debe ser alfanumï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.clnTel, 'Stringnumerico')){band=false; cad += "Telï¿½fono (Debe ser numï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.clnTel2, 'Stringnumerico')){band=false; cad += "Telï¿½fono 2 (Debe ser numï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.clnTelCel, 'Stringnumerico')){band=false; cad += "Celular (Debe ser numï¿½rico)\n\n";}
    //if(!fvalidarCaracter(forma.lotLocationNum, 'numerico')){band=false; cad += "Loc. Nï¿½mero (Debe ser numï¿½rico)\n\n";}
    //if(!fvalidarCaracter(forma.lotStreet, 'alfanumerico')){band=false; cad += "Loc. Calle (Debe ser alfanumï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.lotStreetNum, 'numerico')){band=false; cad += "Numero Exterior (Debe ser numï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.lotZipCode, 'Stringnumerico')){band=false; cad += "Zip Code (Debe ser numï¿½rico)\n\n";}
    if(!fvalidarCaracter(forma.lotMeter, 'numerico')){band=false; cad += "Medidor (Debe ser numï¿½rico)\n\n";}
	if(!fvalidarCaracter(forma.manzanalupacuenta, 'numerico')){band=false; cad += "Manzana (Debe ser numï¿½rico)\n\n";}
	if(!fvalidarCaracter(forma.lotelupacuenta, 'numerico')){band=false; cad += "Lote (Debe ser numï¿½rico)\n\n";}
	if(!fvalidarCaracter(forma.fraccionlupacuenta, 'numerico')){band=false; cad += "Fracciï¿½n (Debe ser numérico)\n\n";}

    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
    }
    else{
        if(forma.clnName.value =="" && forma.clnApPat.value=="" && forma.clnApMat.value=="" && forma.clnRFC.value == "" && forma.clnCURP.value == "" && forma.clnDirFis.value == "" &&
           forma.clnEMail.value == "" && forma.clnTel.value == "" && forma.clnTel2.value == "" && forma.clnTelCel.value == "" && forma.lotStreet.value == ""  &&
           forma.lotStreetNum.value == "" && forma.lotZipCode.value == "" && forma.lotMeter.value == "" && forma.manzanalupacuenta.value == "" &&
           forma.lotelupacuenta.value == "" &&  forma.fraccionlupacuenta.value == "" && forma.subsistemalupacuenta.value=="" && forma.sectorlupacuenta.value==""){
    ALERTAGENERAL('Debe de ingresar al menos un filtro para realizar la búsqueda');
    return false;}else{
        forma.botBuscar.disabled=true;
    
        forma.axn.value='findCuenta';
        forma.submit();
        }
    }
}
function fvalidaCamposFilterMedidor(forma){
       if(forma.metId4e.value == "" && forma.dmtId4e.value == "-1"  && forma.mbrId4e.value == "-1" &&
          forma.mtypId4e.value == "-1" && forma.estatus4e.value == "-1" ){
          ALERTAGENERAL('Debe de ingresar al menos un filtro para realizar la búsqueda');
          return false;
          }
          else{
        forma.botBuscar.disabled=true;
     
        forma.axn.value='findMedidor';
        forma.submit();
        return true;
 }
 return false;
}

function fvalidaConcepto(forma){
    var cad="";
    var band=true;
    if(!fvalidarCaracter(forma.conDescription, 'alfabetico')){band=false; cad += "Descripción (Debe ser alfabético)\n\n";}

    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    forma.axn.value='findConcepto';
    forma.submit();
}


function fvalidaCamposFilterConcepto(forma){
        forma.axn.value='findConcepto';
        forma.submit();
}

function SubmitCliente(e, ID){

    if(e.keyCode == "13"){
    if(ID == "Cliente"){
        fvalidaCamposFilterCliente(busquedaForm);
    }
    if(ID == "Cuenta"){
        fvalidaCamposFilterCuenta(busquedaForm);
    }

    if(ID == "Medidor"){
       fvalidaCamposFilterMedidor(busquedaForm);
      e.keyCode="17";
    }
    if(ID == "Concepto"){

        if(fvalidaConcepto(busquedaForm)){
            fvalidaCamposFilterConcepto(busquedaForm)
        }
    }
    }
}
