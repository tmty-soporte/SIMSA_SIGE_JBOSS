function fvalBuscar(forma)
{
  return true
} 
function fValida(forma){
	return true;
}
function fBtnValidaBusqueda(forma){
cad="";
band=true;
if(fvalNumericInt(forma.prioridad)!=true){band=false;cad+="*Prioridad (Debe ser númerico)\n\n";}
if(fvalidarCaracter(forma.descripcion,'alfabetico')!=true){band=false;cad+="*Descripcion (Debe ser Cadena)";}
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}
function fOpenWinS(){
    try{
        if (vent != null) vent.close();
    }catch(e){
//      alert(e.name +"\n"+ e.message);
    }
    vent = window.open('','_detail','scrollbars=yes,toolbar=no,width=580,height=450');
    return vent;
}
function fBtnAgregar(forma){
    fOpenWinS();
    forma.target = '_detail';
    forma.axn.value = 'popup.insert';
    forma.submit();
    forma.target = '_self';
}
function fBtnValidaGuardar(forma){
cad="";
band=true;
if(fvalNumericInt(forma.prioridad4e)!=true){band=false;cad+="*Prioridad (Debe ser númerico)\n\n";}
if(forma.prioridad4e.value==""){band=false;cad+="*Prioridad (No debe ser vacio)\n\n";}
if(forma.descripcion4e.value==""){band=false;cad+="*Descripcion (No debe ser vacio)\n\n";}
if(fvalidarCaracter(forma.descripcion4e,'alfabetico')!=true){band=false;cad+="*Descripcion (Debe ser Cadena)";}
if(fvalidarCaracter(forma.ordenpresentacion4e,'flotante')!=true){band=false;cad+="*Orden de Presentación (Debe ser numérico)\n\n";}
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}

//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      if(fBtnValidaBusqueda(forma))
      fBtnSubmit(forma,'find');
    }
}
