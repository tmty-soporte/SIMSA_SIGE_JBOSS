function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.mtypDescription4e.value==""){band=false;cad+="*Descripcion (No debe ser Vacio)\n\n";}
if(band==false)
{
	ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}
//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}
function fBtnBorrarm(forma){
	var bFlag = false;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
        var aut = confirm("Desea que se eliminen los datos.");		
		if(aut){
			forma.axn.value = 'deleteM';
			forma.submit();	
                        forma.axn.value='borra';
		}
	}else{
		ALERTAGENERAL("Seleccione uno o mas registros.");
	}
        if(forma.axn.value=='borra'){
            forma.submit();
            return true;}
        return false;
}