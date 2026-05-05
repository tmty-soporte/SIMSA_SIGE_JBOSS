function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
           
function fBtnValidaGuardar(forma){
    
   if(forma.axn.value=="insert"){
                forma.axn.value='add';
                }      
       if(forma.axn.value=="update"){
                forma.axn.value='actu';
        }
    return true;
}

//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}