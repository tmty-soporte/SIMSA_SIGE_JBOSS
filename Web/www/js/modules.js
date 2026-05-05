function fvalBuscar(forma){
   /* for(i=0;i<forma.modId.value.length;i++){
    //intento convertir a entero. 
    //si era un entero no le afecta, si no lo era lo intenta convertir 
    valor = parseInt(forma.modId.value.charAt(i)); 
    //Compruebo si es un valor numérico 
    if (isNaN(valor)){ //entonces (no es numero) 
        alert("El Id de Módulo debe ser un número entero"); 
        return false;  
        } 
        }
        //En caso contrario (Si era un número)  */
         return true;
}
function fValida(forma){
	return true;
}
function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.modName4e.value==""){band=false; cad +="El nombre del módulo no debe ir vacío";}
    
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}