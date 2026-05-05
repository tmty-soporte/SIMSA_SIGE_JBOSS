function fvalBuscar(forma){
 return true;
}
function fValida(forma){
	return true;
}
function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.resDescription4e.value==""){band=false; cad +="*Descripción (No debe ir vacío)\n\n";}
    if(forma.resEquiv4e.value==""){band=false; cad +="*Equivalencia (No debe ir vacío)\n\n";}
    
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