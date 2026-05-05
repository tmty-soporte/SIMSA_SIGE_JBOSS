function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function sendvalInsertStatusImport(forma)
{

 if(!fvalidarCaracter(forma.importe, "flotante"))
            {
                alert("El dato tiene que ser numérico");
                forma.importe.value ="";
            }
            else
            {
            if(forma.importe.value=="")
            alert("Debes ingresar el importe, recuerda debe ser numérico");
            else{ window.opener.name = "_winMain";
                forma.target = "_winMain";
                forma.axn.value = 'importe.activa';
                forma.submit();
                window.close();}
               
            }

}