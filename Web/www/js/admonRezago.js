function fLimpiarFecha(forma,dato){
    document.getElementById(dato).value="";
}

function hideTextBox(forma) {
    if(forma.otherCommentsF4e.checked){
        $('#comments4eTr').show(true);
        }
    else{
        $('#comments4eTr').hide(true);
        }
    }
function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnEditarSelf(forma){
    forma.axn.value = 'self.edit';
    forma.target='_self';
    forma.submit();
}

function fBtnGuardarOrdenRezago(forma){
    
    if(forma.closedValve4e.checked){
        forma.closedValve4e.value="1";
    } else{
       forma.closedValve4e.value='';
    }
    if(forma.padLocked4e.checked){
        forma.padLocked4e.value="1";
    } else {
        forma.padLocked4e.value='';
    }
    if(forma.meterRemoval4e.checked){
        forma.meterRemoval4e.value="1";
    } else{
         forma.meterRemoval4e.value='';
    }
    if(forma.otherCommentsF4e.checked){
        forma.otherCommentsF4e.value="1";
    } else{
        forma.otherCommentsF4e.value='';
    }
    
    band=true;
    cad="";
    if(forma.tipoOrden4e.value>0){ 
    if(!fvalidarCaracter(forma.lectura4e,'flotante')){band=false;cad+="*Lectura (Debe ser numérico)\n\n"};
    if(forma.otherCommentsF4e.checked && forma.otherComments.value==""){
        band=false;
        cad+="Escriba un comentario opcional";
    }
    if(band==true){
        forma.botonGuardar.disabled=true;
        //forma.imgBtn.src="img/botonguardar3.gif";
	//forma.imgBtn.alt="";
        forma.axn.value = 'self.update';
        forma.target='_self';
        forma.submit();
    }
    else
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
    }
    else{
        if(forma.otherCommentsF4e.checked && forma.otherComments.value==""){
            band=false;
            cad+="Escriba un comentario opcional";
        }
        
        if(band==true){
            forma.botonGuardar.disabled=true;
            //forma.imgBtn.src="img/botonguardar3.gif";
            //forma.imgBtn.alt="";
            forma.axn.value = 'self.update';
            forma.target='_self';
            forma.submit();
        }
        else
            ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
    }
}

function fLimpiarFecha(forma,dato){
    document.getElementById(dato).value="";
}

function fBtnEncuentraCuentaM(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","");
    addNewField(forma,"actionRet","admonRezago.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnValBuscarOrden(forma){
    band=true;
    cad="";
    if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
    var accId = parseInt(forma.accId.value);
    if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
    if(fvalNumericInt(forma.norInicial)!=true){band=false;cad+="*NO Inicial (Debe ser numérico)\n\n";}
    var norInicial = parseInt(forma.norInicial.value);
    if(norInicial==0){band=false;cad+="*NO Inicial (Debe ser mayor que 0)\n\n";}
    if(fvalNumericInt(forma.norFinal)!=true){band=false;cad+="*NO Final (Debe ser numérico)\n\n";}
    var norFinal = parseInt(forma.norFinal.value);
    if(norFinal==0){band=false;cad+="*NO Final (Debe ser mayor que 0)\n\n";}
    if(forma.norFinal.value != ""){
        var v1 = parseInt(forma.norInicial.value);
        var v2 = parseInt(forma.norFinal.value);
        if(v1 > v2){band=false;cad+="*NO Inicial debe ser menor a NO Final\n\n";}}
    if(fvalNumericInt(forma.mesesAdeudoInicial)!=true){band=false;cad+="*Meses de Adeudo Inicial (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.mesesAdeudoFinal)!=true){band=false;cad+="*Meses de Adeudo Final (Debe ser numérico)\n\n";}
    if(forma.mesesAdeudoFinal.value != ""){
        var v1 = parseInt(forma.mesesAdeudoInicial.value);
        var v2 = parseInt(forma.mesesAdeudoFinal.value);
        if(v1 > v2){band=false;cad+="*Meses de Adeudo Inicial debe ser menor a Meses de Adeudo Final";}}
    if( forma.norInicial.value == "" && forma.norFinal.value != "" ||
    forma.fechaRealizacionInicial.value == "" && forma.fechaRealizacionFinal.value != "" ||
    forma.fechaImpInicial.value == "" && forma.fechaImpFinal.value != "")
    {band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos\n\n";}
    
    if(band!=false){
        var band1fecha;var band2fecha;var band3fecha;
        if(forma.fechaRealizacionInicial.value != ""){
            var b4 = fvalidarFecha(forma.fechaRealizacionInicial);
            if(forma.fechaRealizacionFinal.value != ""){
            var b5 = fvalidarFecha(forma.fechaRealizacionFinal);}
            if(b4 != false &&  b5 != false ){
            band2fecha=true;
            //  fBtnSubmit(forma,'find');
            }else band2fecha=false;
        }
        if(forma.fechaImpInicial.value != ""){
            var b6 = fvalidarFecha(forma.fechaImpInicial);
            if(forma.fechaImpFinal.value != ""){
                var b7 = fvalidarFecha(forma.fechaImpFinal);
            }
            if(b6 != false &&  b7 != false ){
                band3fecha=true;
            //  fBtnSubmit(forma,'find');
            }
                else band3fecha=false;
        }
        if(band1fecha==false || band2fecha==false || band3fecha==false){} else
        {
            if(forma.accId.value=="" && forma.norInicial.value=="" && forma.norFinal.value=="" && forma.fechaImpInicial.value=="" && forma.fechaImpFinal.value=="" && forma.fechaRealizacionInicial.value==""
            && forma.fechaRealizacionFinal.value=="" && forma.mesesAdeudoInicial.value==""  && forma.mesesAdeudoFinal.value==""
            && forma.colonia.value=="-1" && forma.subsistema.value == "-1" && forma.sector.value == "-1"
            && forma.sucursalId.value=="-1" && forma.devId.value=="-1" && forma.tipoOrden.value=="-1"
            && forma.status.value==" " && forma.tarifa.value=="-1"){
                ALERTAGENERAL("Debe de especificar al menos un parámetro de búsqueda");
            }
            else{
                forma.botBuscar.disabled=true;
                /*forma.imgBuscar.src="img/botonejecutar3.gif";
                forma.imgBuscar.alt="";*/
                fBtnSubmit(forma,'find');
            }
        }
    }
    else ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);  
    return true;
}

function fTipoOrden(forma){
    if(forma.tipoOrden.value == 1){
        forma.devId.disabled=true;
        forma.devId.value=-1;
    }
    if(forma.tipoOrden.value == 2){
        forma.devId.disabled=true;
        forma.devId.value=-1;
    }
    if(forma.tipoOrden.value == 3){
        forma.devId.disabled=false;
    }
}

function fLoad( ){
    if(document.forms[0].axn.value == ''){
        if(document.forms[0].tipoOrden.value == 3)
            document.forms[0].devId.disabled=false;
    }
}

function checkCancelada(control,check,forma){
    if(control.value=='CANCELADA'){
        return 0;
    }
    return 1;
}

function checkTerminada(control,check,forma){
    if(control.value=='CANCELADA' || control.value=='TERMINADA' || control.value=='POR IMPRIMIR'){
        return 0;
    }
    return 1;
}

function fBtnImprimirOrden(forma){
    var bFlag = false;
    var numElements = 0;
    var bCan2 = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked){
                var bCan = checkCancelada(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
                if(bCan == 0)
                    bCan2++;
                bFlag = true;
                numElements++;
            }
        }
    }
    if(!bFlag){
        ALERTAGENERAL("Seleccione uno o mas registros.");
    }
    else{
        if(bCan2==0){
            window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
            forma.target = '_detail';
            forma.axn.value = 'printWorkOrder';
            forma.submit();	
            forma.target = '_self';
            forma.axn.value='find';
            setTimeout("document.forms[0].submit()",1000)
        }
        else{
            ALERTAGENERAL("Impresión imposible, uno o mas registros se encuentra en estatus CANCELADA");
        }
    }
    return false
}

function fBtnTerminar(forma){
	var bFlag = false;
	var numElements=0;
	var bCan2=0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
                
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
              
			if(elems[i].checked){
                      
				var bCan = checkTerminada(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
				if(bCan == 0)
                    			bCan2++;
				bFlag = true;
				numElements++;
			}
		}
	}
	if(!bFlag){ 
             ALERTAGENERAL("Seleccione uno o mas registros.");
	}else{
		if(bCan2==0){
        	var aut = confirm("Desea terminar la orden.");		
		if(aut){
			forma.axn.value = 'DeleteTerm';
			forma.submit();		
		}}
	else
	{
		ALERTAGENERAL("No se puede terminar la orden, uno o mas registros no se encuentra en estatus EN CAMPO");
	}
	}
}
function fBtnBorrarOne(forma){
	var iFlag = 0;
	var elems = forma.elements;
        var woId  = "";
        var accId = "";
        var status = "";
        var regex = /(\d+)/g;
        var cad = "";
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
                                accId = elems[i].nextSibling.nextSibling;
                                
                                status = elems[i].nextSibling.nextSibling.nextSibling.nextSibling.nextSibling.nextSibling.value;
                                woId = elems[i].value;
                              iFlag++;
			}
		}
	}
        if(status == "CANCELADA"){iFlag=0;cad+="*CANCELADA\n\n";}
        if(status == "TERMINADA"){iFlag=0;cad+="*TERMINADA\n\n";}
        if(status == "CANCELADA" || status == "TERMINADA"){
            ALERTAGENERAL("No se puede terminar una orden en estatus:\n\n"+cad);
            return false;
        }
        if(iFlag == 1){  
        var aut = confirm("Desea cancelar la siguiente OT.");		
		if(aut){
                    fOpenWinCancel();
                    forma.target = '_detail';
                    forma.axn.value = 'cancelVOne';
                    forma.NOrden4e.value = woId.match(regex);
                    forma.accId4e.value = accId.value;
                    forma.submit();
                    forma.target = '_self';
		}
	}else if (iFlag == 0){
            ALERTAGENERAL("Seleccione un registro.");
	}  
        else{
            ALERTAGENERAL("Seleccione solamente un registro.");
        }
        return false;
}
function fdeshabilitar(forma){
    forma.botonGuardar.disabled="false";
    /*forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";*/
}

function onEnterOrder(forma,control){
    forma.botonGuardar.disabled="false";
    /*forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";*/
    if(window.event.keyCode=='13'){
        if(control=="NOrden4e" && forma.NOrden4e.value!=""){
            if(fvalNumericInt(forma.NOrden4e)!=true)
                alert("El dato tiene que ser numérico");
            else{ 
                forma.botonGuardar.disabled="true";
                //forma.imgBtn.src="img/botonguardar1.gif";
                fBtnSubmit(forma,'findOrder');
            }
        }
    }
}

function fBtnCancelar(forma){
forma.axn.value='cancelar';
forma.submit();
}



function fBtnRegresaAclaracionesAccount(forma,valor){
    forma.action='aclaraciones.do?axn=ordenView&accId='+valor;  
    forma.submit();
}
/*Funcion para validar que el usuario dio un enter sobre alguno 
de los objetos del form y asi detonar el submit de la pagina.
*/
function submitUser(event, forma){
    if(event.keyCode == "13"){
        if(fBtnValBuscarOrden(forma))
            return false;
    }
    return true;
}

function fBEliminarView(forma){
        fOpenWinCancel();
        forma.target = '_detail';
        forma.axn.value = 'cancelView';
        forma.submit();
        forma.target = '_self';
}
function fBEliminar(forma){
	//fOpenWin(); Original
	forma.target = window.opener.name = "_winMain";
	forma.axn.value = 'deleteOne';
	forma.submit();
        window.close();
	forma.target = '_self';
        return true;
}
function fOpenWinCancel(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var w=530;  
        var h=360;
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h);
	return vent;
}
function fBtnValCancela(forma){
    band=true;
    cad="";
   if(forma.rcanWOId.value == "-1" ){
        band=false;
        cad+="*La razón de cancelación no debe ir vacia.";
    }
    if(forma.cancelComment.value != "" && forma.cancelComment.value.length > 500){
        band=false;
        cad+="*El motivo de la cancelación excede los 500 caracteres.";
    }
    if(band!=false){ 
        return true;
    }
    else { 
        alert("Verifique los siguientes campos:\n\n"+cad);  
        return false;
    }
}
