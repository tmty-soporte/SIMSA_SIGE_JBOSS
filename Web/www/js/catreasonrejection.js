function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.rsnrId4e.value==""){band=false;cad+="*Id (No debe ser Vacio)\n\n";}
if(forma.rsnrDescription4e.value==""){band=false;cad+="*Descripcion (No debe ser Vacio)\n\n";}

forma.rsnrId4e.value=forma.rsnrId4e.value.toUpperCase();

if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else        
       
        
	return true;
}

function fBtnAlta(forma){
        if(forma.axn.value=='validaEditId'){
            forma.submit()}
        else {forma.axn.value='validaId';
            forma.submit();}
}

function fBtnEdit(forma){
forma.axn.value='validaEditId';
forma.submit();
}

//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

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
