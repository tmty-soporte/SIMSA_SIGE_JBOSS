function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function cargarArchivo(forma)
{
forma.axn.value='aplicar.find';
forma.submit();
}

function fdespliega(forma,valor){
var aut = confirm("Deseas aplicar el archivo");		
    if(aut){
        forma.axn.value='aplicar.findtype';
        forma.archivo.value=valor;
        forma.submit();
        forma.target='_self';
    }   
}