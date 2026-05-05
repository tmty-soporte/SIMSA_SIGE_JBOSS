function fValida(forma){
	return true;
}
function fvalBuscar(forma){
	return true;
}
function fBtnValidaGuardar(forma){
cad="";
band=true;
//if(forma.sttDescription4e.value==""){band=false; cad+="*Descripcion (No debe ser Vacio)\n\n";}
//if(forma.sttEquiv4e.value==""){band=false; cad+="*Equivalencia (No debe ser Vacio)\n\n";}

if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}
function fBtnSendAlta(forma){
forma.axn.value='inserta';
forma.submit();

}
/*function fBtnSendUpdate(forma){
forma.axn.value='actualiza';
forma.submit();
}*/
function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}
function fBuscar(forma){
      
      
      forma.target = window.opener.name = "_winMain";
      forma.axn.value='find';
			forma.submit();
			window.close();
}