function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.description4e.value==""){band=false;cad+="*Descripcion (No debe ser Vacio)\n\n";}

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