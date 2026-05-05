function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
/*
function onEnter(forma){

}*/
function onEnter(forma)
{
    
    if(window.event.keyCode=='190' || window.event.keyCode=='110'){
       ALERTAGENERAL("El nombre no debe llevar '.' ");
       return false;
       }

        if(window.event.keyCode=='13')
        {  
            if(forma.newArchivo.value!="")
            {   forma.newArchivo.value=fTrim(forma.newArchivo.value);
                forma.axn.value='renombrar.aceptar';
                forma.submit();
            }
            return false;
        }
    return true;
}