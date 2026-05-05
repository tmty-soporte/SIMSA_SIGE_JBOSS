function fvalBuscar(forma){
 return true;
}
function fValida(forma){
	return true;
}
function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.trbDescription4e.value==""){band=false; cad +="*Descripción (No debe ir vacío)<br>";}
  
    if(!band){
    	ALERTAGENERALTRABAJO("Verifique los siguientes campos:<br>"+cad);
        return false;
    }
    return true;
}