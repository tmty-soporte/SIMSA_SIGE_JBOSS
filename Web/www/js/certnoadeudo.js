function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}


function fBtnEncuentraCuenta(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","certnoadeudo");
addNewField(forma,"actionRet","certnoadeudo.do?axn=catcnaRow");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnEncuentraCuentaCNA(forma){
if(forma.tipoOpcion.value == "cuenta"){
	forma.accId.value="";
	addNewField(forma,"fieldRet","accId");
	addNewField(forma,"axnRet","");
	addNewField(forma,"actionRet","certnoadeudo.do");
	forma.action='accLookUp.do';
	forma.axn.value='';
	forma.submit();
	}
	else{
	forma.accId.value="";
	addNewField(forma,"fieldRet","accId");
	addNewField(forma,"axnRet","");
	addNewField(forma,"actionRet","certnoadeudo.do");
	forma.action='clnLookUp.do';
	forma.axn.value='';
	forma.submit();
	}
}

function fBtnEditarPagado(forma,porPagar,cnaPagado){
var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag >= 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==porPagar){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==porPagar){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = cnaPagado;
				fBtnSubmit(forma,'self.update');
		}
		else{
				 ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado PAGADO, favor de verificar");
		}
	}else{  
		ALERTAGENERAL("No hay Registros Seleccionados");
	}
}

function fBtnEditarPorPagar(forma,conResultado,porPagar){

var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag >= 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==conResultado){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==conResultado){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = porPagar;
				fBtnSubmit(forma,'self.update');
		}
		else{
				 ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado POR PAGAR, favor de verificar");
		}
	}else{  
		ALERTAGENERAL("No hay Registros Seleccionados");
	}

}

function fBtnEditarEnFirma(forma,cnaPagado,enFirma){

var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag >= 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==cnaPagado){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==cnaPagado){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = enFirma;
				fBtnSubmit(forma,'self.update');
		}
		else{
				 ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado EN FIRMA, favor de verificar");
		}
	}else{  
		ALERTAGENERAL("No hay Registros Seleccionados");
	}

}

function fBtnEditarFirmado(forma,enFirma,firmado){

var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'  && elems[i].id != "toggle-event"){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag >= 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==enFirma){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==enFirma){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = firmado;
				fBtnSubmit(forma,'self.update');
		}
		else{
				 ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado FIRMADO, favor de verificar");
		}
	}else{  
		ALERTAGENERAL("No hay Registros Seleccionados");
	}


}

function fBtnEditarEntregado(forma,firmado,entregado){

var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll' && elems[i].id != "toggle-event"){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag >= 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==firmado){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==firmado){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = entregado;
				fBtnSubmit(forma,'self.update');
		}
		else{
				 ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado ENTREGADO, favor de verificar");
		}
	}else{  
		ALERTAGENERAL("No hay Registros Seleccionados");
	}

}



function fBtnBuscar(forma){
cad="";
band=true;
if(forma.tipoOpcion.value=="cuenta")
	if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
if(forma.tipoOpcion.value=="cliente")
	if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cliente (Debe ser numérico)<br>";}
var accId = parseInt(forma.accId.value);
if(forma.tipoOpcion.value=="cuenta"){
	if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)<br>";}}
else
	if(accId==0){band=false;cad+="*Cliente (Debe ser mayor que 0)<br>";}
if(fvalNumericInt(forma.cnaId)!=true){band=false;cad+="*Certificado de No Adeudo (Debe ser numérico)<br>";}
var cnaId = parseInt(forma.cnaId.value);
if(cnaId==0){band=false;cad+="*CNA (Debe ser mayor que 0)<br>";}
if(band==false){ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);return false;}

if(band==true){
	if(forma.tipoOpcion.value=="cuenta")
		fBtnSubmit(forma,'findAccount');
	else
		fBtnSubmit(forma,'findClient');
}
return true;
}

function fBtnValidaGuardar(forma){
cad="";
band=true;
if(fvalNumericInt(forma.accId4e)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
if(forma.accId4e.value==""){band=false;cad+="*Cuenta (No debe ser vacío)<br>";}
if(band==false){ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);;}
return band;
}

function fBtnInserta(forma){
var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'  && elems[i].id != "toggle-event" ){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
			fBtnSubmit(forma,'self.insert');
	}else{  
		ALERTAGENERAL("Seleccione solamente un registro.");
	}
}
function fAlerta(estatus){
	ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado "+estatus+" favor de verificar");
}
function fdebeSaldo(saldo){
	ALERTAGENERAL("La cuenta que solicita el Certificado de No Adeudo tiene un saldo de "+saldo+" pendiente<br>		        favor de acudir a pagar");
}
function ftieneAnomalia(anom){
	ALERTAGENERAL("La cuenta que solicita el Certificado de No Adeudo tiene una anomalia por concepto de "+anom+" <br>	                              favor de arreglar su situacion");
}
function fcuentaInexistente(cuenta){
	ALERTAGENERAL("La cuenta "+cuenta+" que solicita el Certificado de No Adeudo no existe");
}
/*
function fImprimir(forma,cnaPagado,enFirma){
var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag >= 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==cnaPagado){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==cnaPagado){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = enFirma;
				fBtnSubmit(forma,'self.update');
				window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
				forma.target = '_detail';
				forma.axn.value = 'printCNA';
				forma.submit();	
				forma.target = '_self';
				forma.axn.value='findCNA';
				forma.submit();
				setTimeout("document.forms[0].submit()",1000);
		}
		else{
				 ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado EN FIRMA, favor de verificar");
		}
	}else{  
		ALERTAGENERAL("No hay Registros Seleccionados");
	}
}
*/
function fImprimir(forma,cnaPagado,enFirma,isAcc){
    var iFlag = 0;
    var imprime=0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'  && elems[i].id != "toggle-event"){
            if(elems[i].checked) iFlag++;
        }
    }
    if(iFlag == 1){ 
         //ALERTAGENERAL(document.forms[0].cbId.length);
        if(document.forms[0].cbId.length==undefined){
                var sTmp = document.forms[0].cbId.value;
                var sSepara = sTmp.split("_")[2];
                if(sSepara==cnaPagado){}else{imprime++;}
        }
        else{
            for(var j = 0; j<document.forms[0].cbId.length; j++ ){
                if(document.forms[0].cbId[j].checked){
                    var sTmp = document.forms[0].cbId[j].value;
                    var sSepara = sTmp.split("_")[2];
                    if(sSepara==cnaPagado){}else{imprime++;}
                }
            }
        }
        if(imprime == 0){
            forma.estatusCambiar.value = enFirma;
            fBtnSubmit(forma,'self.update');
        }
        else{
            ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado EN FIRMA, favor de verificar");
        }
    }else if(iFlag > 1){
        ALERTAGENERAL("Más de una casilla se encuentra seleccionada, favor de verificar");
    }
    else{
        ALERTAGENERAL("No hay Registros Seleccionados");
    }
}

//////////////////
function fImprimirCliente(forma,cnaPagado,enFirma){
if (fValidaCheck(forma,cnaPagado,enFirma)){
	ShowHide('locationTabla');
	}
	else{
		document.getElementById('locationTabla').style["display"] = "none";
	}
}

function fImprimirCliente2(forma,enFirma){
if(window.event.keyCode=='13'){
	if(forma.locProp.value==""){ALERTAGENERAL("*Localizaci�n de la Propiedad (No puede ir vac�o)<br>");}
	else{
				forma.estatusCambiar.value = "EN FIRMA";
				fBtnSubmit(forma,'self.update');
				window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
				forma.target = '_detail';
				forma.axn.value = 'printCNACliente';
				forma.submit();	
				forma.target = '_self';
				forma.axn.value='findCNA';
				forma.submit();
				setTimeout("document.forms[0].submit()",1000);
	}
}
}
/*
function fImprimirCliente3(forma)
{   
    forma.estatusCambiar.value = "EN FIRMA";
				fBtnSubmit(forma,'self.update');
				window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
				forma.target = '_detail';
				forma.axn.value = 'printCNACliente';
				forma.submit();	
				forma.target = '_self';
				forma.axn.value='findCNA';
				forma.submit();
				//setTimeout("document.forms[0].submit()",100);
                                //return false;
}
*/
function fOcultaLoc(forma){
	document.getElementById('locationTabla').style["display"] = "none";
}

function fValidaCheck(forma,cnaPagado,enFirma){
var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag == 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==cnaPagado){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==cnaPagado){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = enFirma;
				return true;
				/*fBtnSubmit(forma,'self.update');
				window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
				forma.target = '_detail';
				forma.axn.value = 'printCNA';
				forma.submit();	
				forma.target = '_self';
				forma.axn.value='findCNA';
				forma.submit();
				setTimeout("document.forms[0].submit()",1000);*/
		}
		else{
				 ALERTAGENERAL("El registro seleccionado no puede cambiar al estado EN FIRMA, favor de verificar");
				 return false;
		}
	}else{  
		ALERTAGENERAL("Seleccione solamente un registro");
		return false;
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

function fAlerta(estatus){
	ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado "+estatus+" favor de verificar");

}



/////////////////

function fBtnEditarErrorFirmado(forma,enFirma,cnaPagado){
var iFlag = 0;
var imprime=0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'  && elems[i].id != "toggle-event"){
			if(elems[i].checked) iFlag++;
			
		}
	}
	if(iFlag >= 1){ 
		 //ALERTAGENERAL(document.forms[0].cbId.length);
		 if(document.forms[0].cbId.length==undefined){
			var sTmp = document.forms[0].cbId.value;
			var sSepara = sTmp.split("_")[2];
			if(sSepara==enFirma){

			}
			else
			 {imprime++;}
		 }
		 else{
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked){
					var sTmp = document.forms[0].cbId[j].value;
					var sSepara = sTmp.split("_")[2];
					
					if(sSepara==enFirma){

					}
					else
						{imprime++;}
				}
			}
		 }
		 if(imprime == 0){
		 		forma.estatusCambiar.value = cnaPagado;
				fBtnSubmit(forma,'self.update');
		}
		else{
				 ALERTAGENERAL("Uno o mas casillas seleccionadas no pueden cambiar al estado PAGADO, favor de verificar");
		}
	}else{  
		ALERTAGENERAL("No hay Registros Seleccionados");
	}
}

function fsetTipoCobro(forma,valor){
fBtnSubmit(forma,"limpiar");
}

function fBtnSubmit(forma,axn,val){
	if('first' == axn || 'prev' == axn || 'next' == axn || 'last' == axn){
		forma.axn.value = axn;
		forma.submit();
	}else if('jump' == axn){
		forma.j2p.value = val;
		forma.axn.value = axn;
		forma.submit();
	}else if('setPg' == axn){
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

/*Funcion para validar que el usuario dio un enter sobre alguno 
de los objetos del form y asi detonar el submit de la pagina.
*/
function submitUser(event, forma){
    if(event.keyCode == "13"){
        if(!fBtnBuscar(forma))
            return false;
        else
            return false;
    }
    return true;
}

$(function() {
    $('#toggle-event').change(function() {
      if($(this).prop('checked')){
    	  $('#toggle-group').val("cliente");
          $('#console-event').html('Cliente')
          //alert("clientte");
          this.form.tipoOpcion.value = "cliente";
   	   	this.form.radioOpcion.value = "cliente";
          fsetTipoCobro(this.form,"cliente");
      }
      else{
    	  $('#toggle-group').val("cuenta");
	       $('#console-event').html('Cuenta')
	       //alert("cuenta");
	       this.form.tipoOpcion.value = "cuenta";
		   this.form.radioOpcion.value = "cuenta";
	       fsetTipoCobro(this.form,"cuenta");
      }
    })
   
  });//Mejorado