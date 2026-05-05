function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}

function fBtnValidaGuardar(forma){
    cad="";
    band=true;
    if((forma.ranMinVal4e.value=="") || !fvalidarCaracter(forma.ranMinVal4e, 'flotante')){band=false; cad += "*Valor Minimo (Debe ser numérico)\n\n";}
    if((forma.ranMaxVal4e.value=="") || !fvalidarCaracter(forma.ranMaxVal4e, 'flotante')){band=false; cad += "*Valor Maximo (Debe ser numérico)\n\n";}
    if(forma.ranDescription4e.value==""){band=false;cad+="*Descripcion (No debe ser Vacio)\n\n";}
    if(parseFloat(forma.ranMinVal4e.value) > parseFloat(forma.ranMaxVal4e.value)){band=false; cad +="*Valor Minimo (Debe ser menor que Valor maximo)\n\n";}
    if(forma.ranStatus4e.value==" "){band=false;cad+="*Estatus (No debe ser Vacio)\n\n";}
    if(forma.billingTypeId4e.value==" "){band=false;cad+="*Tipo de Facturacion (No debe ser Vacio)\n\n";}
    //if(forma.ranMinVal4e.value == forma.ranMaxVal4e.value){band=false; cad+="*Valores(No deben de ser iguales)\n\n";}
    if(band==false){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    else
       return true;
}
function submitUser(event, forma){
    if(obtenTecla(event) == "13"){
      fBtnSubmit(forma,'find');
    }
}
function fBtnValida(forma){
cad="";
band=true;
if( !fvalidarCaracter(forma.ranMinVal, 'flotante')){band=false; cad += "*Valor Minimo (Debe ser numérico)\n\n";}
if( !fvalidarCaracter(forma.ranMaxVal, 'flotante')){band=false; cad += "*Valor Maximo (Debe ser numérico)\n\n";}
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}

function fGuardar(forma){
    if(fBtnValidaGuardar(forma)){
        fBtnSend(forma);
    }
    return false;
}