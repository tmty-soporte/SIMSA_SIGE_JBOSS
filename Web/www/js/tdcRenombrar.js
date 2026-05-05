function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function cargarArchivo(forma)
{
forma.axn.value='renombrar.find';
forma.submit();
}

function fdespliega(forma,valor){
    forma.axn.value='renombrar.changeName';
    forma.archivo.value=valor;
    forma.submit();
    forma.target='_self';
}