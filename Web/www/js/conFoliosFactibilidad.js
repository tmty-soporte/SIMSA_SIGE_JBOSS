function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnBuscar(forma){
cad="";
band=true;
if(fvalNumericInt(forma.folio)!=true){band=false;cad+="*Folio (Debe ser numerico)\n\n";}
if(band==true){
    fBtnSubmit(forma,'findFolio');
}
else
    alert("Verifique los siguientes campos:\n\n"+cad);
}

function fBtnDetalle(forma){
var iFlag = 0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){ 
				iFlag++;
			}
		}
	}
	if(iFlag == 1){
                var w=980;  
                var h=650;
                var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
                var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
                var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
                window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,toolbar=no,width=" + w + ",height=" + h); 
                forma.target = '_detail';
                forma.axn.value = 'self.view';
                forma.submit();
                forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
}

function fBtnCancelar(forma){
window.close();
}

function fBtnEncuentraFolio(forma){
    forma.folio.value="";
    addNewField(forma,"fieldRet","folio");
    addNewField(forma,"axnRet","");
    addNewField(forma,"actionRet","conFoliosFact.do");
    forma.action='folLookUp.do';
    forma.axn.value='';
    forma.submit();
}


/*Funcion para validar que el usuario dio un enter sobre alguno 
de los objetos del form y asi detonar el submit de la pagina.
*/
function submitUser(event, forma){
    if(event.keyCode == "13"){ 
        fBtnBuscar(forma);
    }
}