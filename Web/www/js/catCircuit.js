function fvalBuscar(forma){
    return true;
}

function fValida(forma){
    return true;
}

function fBuscar(forma){
    forma.axn.value='find';
    forma.submit();
}

function validaCampos(forma){
    cad="";
    band=true;
    if(forma.circInfoEquiv4e.value==""){band=false;cad+="*Abreviación (No puede ir vacio)\n\n";}
    if(forma.circInfoDescripcion4e.value==""){band=false;cad+="*Descripción (No puede ir vacio)\n\n";}
    if(band==false)
        alert(cad);
    return band;
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}