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
if(fvalidarCaracter(forma.descripcion,'alfabético')!=true){band=false;cad+="*Descripcion (Debe ser Cadena)";}
if(band==false)
{
	ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
	return false;
}
else
	return true;
}

function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.descripcion4e.value==""){band=false;cad+="*Descripcion (No debe ser vacío)<br>";}
if(fvalidarCaracter(forma.descripcion4e,'alfabético')!=true){band=false;cad+="*Descripcion (Debe ser Cadena)";}
if(band==false)
{
	ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
	return false;
}
else
	return true;
}