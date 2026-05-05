function fvalBuscar(forma)
{
  return true
} 
function fValida(forma){
	return true;
}
function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.permisoName4e.value==""){band=false;cad+="*Nombre (No debe ser Vacio)\n\n";}
if(forma.permisoDescription4e.value==""){band=false;cad+="*Descripcion (No debe ser Vacio)\n\n";}

if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}