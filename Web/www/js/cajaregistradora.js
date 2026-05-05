function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.cdskId4e.value==""){band=false;cad+="*Caja (No debe ser Vacio)\n\n";}
if(fvalNumericInt(forma.cdskId4e)!=true){band=false;cad+="*Caja (Debe ser Numerico)";}
if(forma.cdskId4e.value<=0){band=false;cad+="*Caja (Debe ser mayor que 0)\n\n";}


if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
    forma.axn.value='validaId';
    forma.submit();
    return true;        
}

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}
function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}
function fBtnAlta(forma,val){
    if(val==0){
        forma.axn.value='validaId';
        forma.submit();
    }
    else{
        forma.axn.value='self.edit';
        forma.submit();
    }
}
function fBuscar(forma){
      
      
      forma.target = window.opener.name = "_winMain";
      forma.axn.value='find';
			forma.submit();
			window.close();
}
