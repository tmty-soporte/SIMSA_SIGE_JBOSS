function fLoad(){
     var Check = document.getElementsByName('cbId');
      if (Check.length == 1){
            for(var i = 0; i < Check.length; i++){                
                Check[i].checked = true;
            }
        }
       var mnsj=document.getElementById('accept').value;
       if (mnsj == "1"){
            ALERTAGENERAL("La asignacion del número de localización fue existosa");
            document.getElementById('accept').value = "";
            document.getElementById('reqId').value = ""; 
            document.getElementById('locationNum').value = "";
        }else if (mnsj == "2"){
            ALERTAGENERAL("El estatus fue actualizado correctamente");
            document.getElementById('accept').value = "";
            document.getElementById('reqId').value = ""; 
            document.getElementById('locationNum').value = "";
        }else if (mnsj == "3"){
            ALERTAGENERAL("La solicitud fue asignada a inspeccion");
            document.getElementById('accept').value = "";
            document.getElementById('reqId').value = ""; 
            document.getElementById('locationNum').value = "";
        }else if (mnsj == "4"){
            ALERTAGENERAL("No se puede realizar su petición. Comuníquese con la administración del sistema.");
            document.getElementById('accept').value = "";
            document.getElementById('reqId').value = ""; 
            document.getElementById('locationNum').value = "";
        }
        else if (document.getElementById('accept').value == ''){
            document.getElementById('reqId').value = ""; 
            document.getElementById('locationNum').value = "" ;
            document.getElementById('accept').value = "";
        }
        
}
                    

function fValida(){
    return true;$$$$$
}
function fvalBuscar(forma){
    return true;
}

function fValidaCheck(forma){
        var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
        if (iFlag == 1){
            return true;
        }else{
            return false;
        }
}

function fBtnViewLocation(forma){
    if(fValidaCheck(forma)){  
        ShowHide('locationTabla');
    }else{  
        ALERTAGENERAL("Seleccione solamente un registro.");
    }
}
function fBtnSubmit(forma,axn,val){
	if('pager.first' == axn || 'pager.prev' == axn || 'pager.next' == axn || 'pager.last' == axn){
		forma.axn.value = axn;
		forma.submit();
	}else if('pager.jump' == axn){
		forma.j2p.value = val;
		forma.axn.value = axn;
		forma.submit();
	}else if('pager.setPg' == axn){
		forma.pgs.value = val;
		forma.axn.value = axn;
		forma.submit();
	}else if('find' == axn){
		if(this.fvalBuscar){
			if(fvalBuscar(forma)){
				forma.axn.value = axn;
				forma.submit();
			}
		}else{
			ALERTAGENERAL('falta definir la funcion fvalBuscar!!!');
		}
	}else if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = axn;
			forma.submit();
		}
	}else{
		ALERTAGENERAL('falta definir la funcion fValida!!!');
	}
}

function fBtnInsert(forma){
    if(fValidaCheck(forma)){  
        forma.axn.value = 'assignLocation';
        forma.submit();
    }else{  
        ALERTAGENERAL("Seleccione solamente un registro.");
    }
   
}
function fBtnInspection(forma){
        var iFlag = 0;
        var row=null;
        var rSlt = null;
		var bAnonimos2 = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				var bAnonimos = checkAnonimos(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
				if(bAnonimos==0)
					bAnonimos2++;
				iFlag++;
				row = elems[i].value;
				rSlt = row.substring(8, elems[i].value.length -1);
			}
		}
	}
    if(iFlag == 1)
	{ 
		if(bAnonimos2>0){
			forma.reqId.value=rSlt;
			forma.axn.value = 'assignInspection';
			forma.submit();
		}
		else
			ALERTAGENERAL("El registro seleccionado no puede pasar a POSIBLE INSPECCION ya que pertenece a un contrato con cargo a la cuenta");
    }else{  
        ALERTAGENERAL("Seleccione solamente un registro.");
    }

}
function fBtnProblems(forma){
        var iFlag = 0;
        var row=null;
        var rSlt = null;
        var elems = forma.elements;
		var bAnonimos2 = 0;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				var bAnonimos = checkAnonimos(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
				if(bAnonimos==0)
					bAnonimos2++;
				iFlag++;
				row = elems[i].value;
				rSlt = row.substring(8, elems[i].value.length -1);
				
			}
		}
	}
    if(iFlag == 1){ 
		if(bAnonimos2>0){
			forma.reqId.value=rSlt;
			forma.axn.value = 'assignProblems';
			forma.submit();
		}
		else
			ALERTAGENERAL("El registro seleccionado no puede pasar a CON PROBLEMAS ya que pertenece a un contrato con cargo a la cuenta");
    }else{  
        ALERTAGENERAL("Seleccione solamente un registro.");
    }
  
}


function fBtnEncuentraLocations(forma){
        var iFlag = 0;
	var row=null;
        var rSlt = null;
        var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
                                iFlag++;
				row = elems[i].value;
                                rSlt = row.substring(8, elems[i].value.length -1);
			}
		}
	}
    if(iFlag == 1){  
        forma.reqId.value=rSlt;
        forma.locationNum.value='';
        addNewField(forma,"fieldRet","lotId");
        addNewField(forma,"axnRet","findLot");
        addNewField(forma,"actionRet","ligarCuentasLotes.do");
        forma.action='ligarLotes.do';
        forma.axn.value='';
        //if(forma.ck.checked);
        forma.submit();
    }else{  
        ALERTAGENERAL("Seleccione solamente un registro.");
    }
}

function ShowHide(id) {
    if(document.getElementById(id).style["display"] == "none"){
        document.getElementById(id).style["display"] = "";
    }
    if(document.getElementById(id).style["display"] == ""){
        document.getElementById(id).style["display"] = "";
    } 
}

function fBtnValBuscarRequest(forma){


	band=true;
	cad="";
	if(fvalNumericInt(forma.reqId)!=true){band=false;cad+="*No. de Solicitud (Debe ser numérico)\n\n";}
	if(band==true)
		fBtnSubmit(forma,'findRequests');
	else
		ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
	


}

var anonimos=1;

function checkAnonimos(control,check,forma){

	if(control.value>0){
		return 0;
    }
	return 1;
    
}

function fCambio(forma){
ALERTAGENERAL('cambio');
ALERTAGENERAL(forma.reqId.value);

ALERTAGENERAL(forma.retLigarCuentasLaxn.value);
 forma.action='generacionContrato.do?axn='+forma.retLigarCuentasLaxn.value+'&reqId='+forma.reqId.value;
 forma.submit();
}
function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fBtnValBuscarRequest(forma);
        return false
    }
    return true
}