function fvalBuscar(forma){
	return true;
}

function fValida(forma){
    var cad="";
    var band=true;
    if(forma.name4e.value==""){band=false; cad +="*Nombre (No debe ir vacío)\n\n";}
    if(forma.total_area4e.value==0){band=false; cad +="*Area total (No debe ser cero)\n\n";}
    if(forma.rzntypeid4e.value==""){band=false; cad +="*Tipo (No debe ir vacío)\n\n";}
    if(forma.rznid4e.value==0){band=false; cad +="*Rznid (No debe ser cero)\n\n";}
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}

