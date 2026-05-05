function fvalBuscar(forma){
    /*for(i=0;i<forma.obsId.value.length;i++){
    //intento convertir a entero. 
    //si era un entero no le afecta, si no lo era lo intenta convertir 
    valor = parseInt(forma.obsId.value.charAt(i)); 
    //Compruebo si es un valor numérico 
    if (isNaN(valor)){ //entonces (no es numero) 
        alert("El Id de ObservacionPred debe ser un número entero"); 
        return false;  
        } 
        }
        //En caso contrario (Si era un número) */ 
         return true;
}
function fValida(forma){
	return true;
}
function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.obsDescription4e.value==""){band=false; cad +="*Descripción (No debe ir vacío)\n\n";}
    if(forma.obsEquiv4e.value==""){band=false; cad +="*Equivalencia (No debe ir vacío)\n\n";}
    
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}

//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}
