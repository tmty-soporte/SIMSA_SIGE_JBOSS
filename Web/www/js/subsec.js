function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}
function cerrarPeriodo(forma,sub,sec,sxsBP){
       
    var msj = "Desea cerrar el periodo de "+sxsBP+" para el Subsistema:"+sub+" Sector:"+sec;
    if(sxsBP == 'VALIDACION DE LECTURAS'){
        msj += "\n\nSe actualizarón los promedios de consumo de las cuentas pertenecientes a este Subsistema-Sector.\nEste proceso puede demorar un poco.";
    }
    var aut = confirm(msj);
    if(aut){
        //if(sxsBP == 'GENERACION DE ORDENES PARA MICROMEDICION' || sxsBP == 'GENERACION DE CARGOS DE FACTURACION' || sxsBP == 'GENERACION DE CARGOS DE LIMPIEZA' || sxsBP == 'GENERACION DE ARCHIVOS A DOMICILIAR' || sxsBP == "EMISION EN EJECUCION"){
        if(sxsBP == 'GENERACION DE ORDENES PARA MICROMEDICION' || sxsBP == 'GENERACION DE CARGOS DE FACTURACION' || sxsBP == 'GENERACION DE ARCHIVOS A DOMICILIAR' || sxsBP == "EMISION EN EJECUCION" || sxsBP == 'EMISION DE TIMBRADO EN EJECUCION' || sxsBP == 'ENVIANDO CORREOS' ){
            alert("Imposible cerrar el periodo "+sxsBP+", " +
            "se cerrará automaticamente al correr el proceso");
        }else{
            
            
            if( sxsBP == 'EMITIR TIMBRADO CFDI' ) {
                //Llama a imagen de CARGANDO
                muestraMsg();
                
                //Primero lanza el llamado al timbrado
                var sURLClose = "subsecClose.do?axn=closeStatus&subId4e=" + sub + "&secId4e=" + sec + 
                                "&subId=" + sub + 
                                "&secId=" + sec +
                                "&sxsBillPeriod4e=" + sxsBP;
                setTimeout('fDoGet("' + sURLClose + '")',10);
                
                //Después lanza el llamado a búsqueda
                setTimeout(
                    function(){
                        forma.subId4e.value = sub;
                        forma.secId4e.value = sec;
                        forma.sxsBillPeriod4e.value = sxsBP;
                        forma.axn.value = 'findSubSec';
                        forma.submit();
                    }
                , 5000);
                
                return false;
            
            }
            else {
                forma.subId4e.value = sub;
                forma.secId4e.value = sec;
                forma.sxsBillPeriod4e.value = sxsBP;
                forma.axn.value = 'closeStatus';
                forma.submit();
            }
        }
        
    }
    return false;
}

function cerrarPeriodoEF(forma,sub,sec,sxsBP){
		var aut = confirm("Desea cerrar el periodo de "+sxsBP+" para el Subsistema:"+sub+" Sector:"+sec);
		if(aut){
                        forma.subId4e.value = sub;
                        forma.secId4e.value = sec;
                        forma.sxsBillPeriod4e.value = sxsBP;
			forma.axn.value = 'closeStatus';
			forma.submit();	
                        forma.axn.value='findSubSec';
                        //setTimeout("document.forms[0].submit()",5000)
                     
                  }
      return false;
}
function fBtnSendadd(forma){
        forma.axn.value='add';
        if(this.fValida){
		if(fValida(forma)){
			forma.target = window.opener.name = "_winMain";
			forma.submit();
			window.close();
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}



function fBtnBorrarm(forma){
	var bFlag = false;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
        var aut = confirm("Desea que se eliminen los datos.");		
		if(aut){
			forma.axn.value = 'deleteM';
                        forma.submit();
                        forma.axn.value='borra';
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
        if(forma.axn.value=='borra'){
        forma.submit();}
}

function valCamposUsuario(forma,axn){
forma.axn.value = axn;fBtnSend(forma);
}

function fInsertar(forma){
		/*var w=350;  
		var h=250;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); */
                fOpenWin();
		forma.target = '_detail';
		forma.axn.value = 'self.insert';
		forma.submit();
		forma.target = '_self';
                return false;
}

function fEditar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
	var w=350;  
		var h=250;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
		forma.target = '_detail';
		forma.axn.value = 'self.edit';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
        return false;
}


function fBuscar(forma){
    band=true;
    cad="";
    if(band!=false){
        fBtnSubmit(forma,'findSubSec');
    }
    else alert(cad);  
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){
            fBuscar(forma);
            return false
        }
     return true  
}