function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function cargarArchivo(forma)
{
forma.axn.value='findArchivo';
forma.submit();
}
function fbtnSalir(forma)
{
forma.action='cajaexterna.do';
    forma.axn.value='';
    forma.submit();
}

function Integra(forma)
{
var aut = confirm("¿Desea integrar el archivo? \n*Una vez iniciado no se detiene y puede tomar más de 10 minutos. \n*Asegúrese de que el tipo de pago sea el correcto.");		
            if(aut)
            {
				forma.btnIntegrar.disabled=true;
				forma.imgIntegrar.src="img/botonresultado3.gif";
				forma.imgIntegrar.alt="";
                forma.axn.value='integrarArchivo';
                forma.submit();
            }
}

function fdespliega(forma,valor)
{
if(forma.storeId.value!=-1){
forma.axn.value='self.view';
forma.archivo.value=valor;
forma.submit();
forma.target='_self';
}
else
alert("Selecciona un Establecimiento");
}
function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=530,height=400');
	return vent;
}

function imprimir(forma){
fOpenWindow();
forma.target = '_detail';
forma.axn.value = 'imprimeReporte.popup';
forma.submit();
forma.target = '_self';
}

function fAddFile(forma){
    fOpenWin();     
    forma.target = '_detail';
    forma.axn.value = 'AgregaFiles';
    forma.submit();
    forma.target = '_self';
}

function fClearFilePath(forma){
    forma.userFile.disabled=true;
    forma.userFile.disabled=false;
}

function fOpenWin( forma ){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var w=700;  
        var h=200;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
	return vent;
}

function fGuardarArchivo(forma) {
    var filePath = forma.userFile.value;
    if(filePath != ""){
        var extention = "";
        for(var i=filePath.length; i>0; i--){
            if(filePath.charAt(i) != '.')
                extention = filePath.charAt(i) + extention;
            else
                i=0;
        }
        extention = extention.toLowerCase();
        if(extention == 'txt'){
            var aut = confirm("Desea dar de alta el archivo?\n\nAsegurese de haber elegido el archivo correcto.");
            if(aut){
                forma.target = window.opener.name = "_winMain";
                forma.axn.value = 'cargarArchivo';
                forma.submit();
                window.close();
            }
        }
        else
            alert("El archivo que eligió no es un archivo válido\n\nAsegúrese de elegir un archivo con extensión .txt");
    }
}

function fFileFounded(val){
    alert(val);
}

function fFileSuccess(val){
    alert(val);
}

function fErrorCreateFile(val){
    alert(val);
}

function fBtnEliminaArchivo(forma){
    var bFlag = false;
    var numElements = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
            if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked){
                        bFlag = true;
                    }
            }
    }
    if(!bFlag){
            alert("Seleccione uno o mas registros.");
    }else{
        var aut = confirm("Desea eliminar los archivos seleccionados?\n\nAsegurese de haber elegido los archivos correctos.");
            if(aut){
                forma.axn.value = 'deleteFile';
                forma.submit();
         }
    }

}

function fCuentaRepetida(cuentasRepetidas){
alert(cuentasRepetidas);
}

