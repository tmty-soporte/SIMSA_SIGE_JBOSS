function fvalBuscar(forma){

         return true;
}
function fValida(forma){
	return true;
}
function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.girDescription4e.value==""){band=false; cad +="*Descripción (No debe ir vacío)";}
    
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}