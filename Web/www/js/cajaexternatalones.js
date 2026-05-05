function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fbtnIniciar(forma)
{
if(forma.storeId.value!=-1){
forma.axn.value='findCaptura';
forma.submit();
}
else
alert("Selecciona un Establecimiento");
}
function Integra(forma)
{
var aut = confirm("Desea que se integren los talones. *Una vez iniciado no se detiene y puede tomar más de 10 minutos");		
            if(aut)
            {
                forma.axn.value='integraCapturas';
                forma.submit();	
            }

}
function fbtnArchivo(forma)
{
forma.action='cajaexternafile.do';
    forma.axn.value='';
    forma.submit();
    
}
function fbtnDetener(forma)
{
forma.axn.value='stop';
forma.submit();
}

function onEnter(forma, player)
{   forma.paymentBarCode.value=fTrim(forma.paymentBarCode.value);
      if(forma.paymentBarCode.value!="")
        {
           //forma.paymentBarCode.value=fTrim(forma.paymentBarCode.value);
            if(!fvalNumericInt(forma.paymentBarCode))
            {
                alert("El dato tiene que ser numérico");
                forma.paymentBarCode.value ="";
            }
            else
            {
                if (player=="stop" || player=="null")
                {
                    alert("Para poder agregar un pago necesitas dar click en comenzar");
                    forma.paymentBarCode.value ="";
                }
                else{
                    if (forma.cbAll.checked)
                        fBtnGetImporte(forma);
                    else
                        fBtnSendvalInsertStatus(forma);    
                }
            }
            
        }
     
}
function fBtnGetImporte(forma){
fOpenWin();
forma.target = '_detail';
forma.axn.value = 'importe.popup';
forma.submit();
forma.target = '_self';
}

function fLoad()
{
 if(document.forms[0].paymentBarCode != null)
{document.forms[0].paymentBarCode.focus();}
///
document.onkeyup = function(){ hotkeyInspecciones( document.forms[0] ) }
///
}

function hotkeyInspecciones(forma)
{
switch ( window.event.keyCode ){
		case 76 :
				  if(forma.checkbox=="[object]")
					forma.checkbox.checked = !forma.checkbox.checked;break;
  
  
  }
  
}

function fBtnSendvalInsertStatus(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = 'valInsertStatus';
			forma.submit();
		}
	}else{
		alert( 'falta definir la funcion fValida!!!');
	}
	return false;
}
function fBtnBorrarCaptura(forma,player)
{

    if (player =='play')
    {
        var bFlag = false;
        var elems = forma.elements;
        for(var i = 0; i < elems.length; i++)
        {
            if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll')
            {
                if(elems[i].checked)
                {
                    bFlag = true;
                    break;
                }
            }
        }
    
        if(bFlag)
        {  
            var aut = confirm("Desea que se eliminen los datos.");		
            if(aut)
            {
                forma.axn.value = 'deleteCaptura';
                forma.submit();		
            }
	}
        else
        {
            alert("Seleccione uno o mas registros.");
	}
    }
    else
    {
        alert("Para poder borrar un pago necesitas dar click en comenzar");
    }
        
	return false;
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


function submitUser(event, forma)
{
         if(obtenTecla(event)==13)
           { 
              onEnter(forma, player);
               return false;
            } 
         return true;
}
