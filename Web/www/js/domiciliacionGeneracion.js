function fvalBuscar(forma){
         return true;
}

function fValida(forma){
	return true;
}

function fBuscar(forma){

    if(forma.bankId.value != 0 && forma.bankId.value != null && forma.bankIdr.value != '' && forma.bankIdr.value != null)
    {
        /*if(forma.subId.value!=-1 && forma.secId.value!=-1){*/
            forma.axn.value='findGeneracion';
            forma.submit();
        /*}
        if (forma.subId.value ==-1 && forma.secId.value ==-1){
            forma.axn.value='findGeneracionNoF';
            forma.submit();
        }
        if(forma.subId.value == -1 && forma.secId.value !=-1){
            forma.axn.value='findGeneracionSector';
            forma.submit();
        }
        if(forma.subId.value != -1 && forma.secId.value ==-1){
            forma.axn.value='findGeneracionSubsis';
            forma.submit();
        }  */     
    }else{
        ALERTAGENERAL('Selecciona un banco de domiciliación.');
         forma.axn.value='generacion';
        }
}
function fGenerar(forma){        
    forma.axn.value='generaArchivo';
    forma.submit();
}