function fvalBuscar(forma){
    return true;
}

function fdespliega(forma,valor)
{
    forma.axn.value='self.view';
    forma.archivo.value=valor;
    forma.submit();
}

function fBtnFindFiles(forma)
{
    forma.axn.value='self.find';
    forma.submit();
}

function fBtnCargarFile(forma)
{
    var aut = confirm("Desea cargar el archivo?\n\nAsegurese de haber elegido el archivo correcto.\n\nSolo se cargaran los registros con identificados como 'VALIDO'");
    if(aut){
        forma.btnCargar.disabled=true;
        forma.axn.value='self.update';
        forma.submit();
    }
}
