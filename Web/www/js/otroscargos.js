function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnEncuentraCuenta(forma){


band=true;
cad="";
if(forma.tipoOpcion.value == ""){band=false;cad+="Para la busqueda debe Eligir una opcion, cuenta o cliente<br> ";}

if(band==true){
	if(forma.tipoOpcion.value == "cuenta"){
	forma.accId.value="";
	addNewField(forma,"fieldRet","accId");
	addNewField(forma,"axnRet","findAccount");
	addNewField(forma,"actionRet","otroscargos.do");
	forma.action='accLookUp.do';
	forma.axn.value='';
	forma.submit();
	}
	else{
	forma.accId.value="";
	addNewField(forma,"fieldRet","accId");
	addNewField(forma,"axnRet","findClient");
	addNewField(forma,"actionRet","otroscargos.do");
	forma.action='clnLookUp.do';
	forma.axn.value='';
	forma.submit();
	}
}
else 
		{ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);}
}

function fBtnEncuentraConcepto(forma){
fBtnSubmit(forma,'guardaForma');
forma.conId.value="";
addNewField(forma,"congTypeFilter","OTROS_CARGOS");
addNewField(forma,"fieldRet","conId");
addNewField(forma,"axnRet","calcular");
addNewField(forma,"actionRet","otroscargos.do");
forma.action='conLookUp.do';
forma.axn.value='';
forma.submit();
}


function fBtnValBuscarCuenta(forma,key){
	if(key=='13'){
	
	band=true;
	cad="";
	if(forma.tipoOpcion.value == ""){band=false;cad+="Para la busqueda debe Eligir una opcion, cuenta o cliente<br> ";}
	if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
	if(forma.accId.value==""){band=false;cad+="*Cuenta (No debe ser vacío)<br>";}
	if(band==true){
		if(forma.tipoOpcion.value == "cuenta")
			fBtnSubmit(forma,'findAccount');
		else
			fBtnSubmit(forma,'findClient');
		}
	else 
		{ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);}
}
}



function plazoprecio(forma){
fBtnSubmit(forma,'verificaPlazoPrecio');
}

function calcular(forma,key){
if(key=='13'){

	band=true;
	cad="";
	if(fvalNumericInt(forma.conId)!=true){band=false;cad+="*Item (Debe ser numérico)<br>";}
	if(forma.conId.value==""){band=false;cad+="*Item (No debe ser vacío)<br>";}
	if(band==true){
		fBtnSubmit(forma,'calcular');
	}
	else
		{ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);}
}
}

function fLoad( ){


}

function fLimpiar(forma){

forma.botonGuardar.disabled=true;
/*forma.img.src="img/botonguardar3.gif";
forma.img.alt="";*/

forma.botonEliminar.disabled=true;
/*forma.imgEliminar.src="img/botonquitar3.gif";
forma.imgEliminar.alt="";*/


	var a = parseFloat(document.getElementById("precioBand").innerHTML);
	var b = parseFloat(document.getElementById("cantidadBand").innerHTML);
	var c = parseFloat(document.getElementById("plazoBand").innerHTML);
        var d = document.getElementById("comentariosBand").innerHTML;
	//var d = parseFloat(document.getElementById("descuentoBand").innerHTML); COMENTADO
	var e = parseFloat(document.getElementById("items").innerHTML);


if(isNaN(a)){
	forma.precio.value="";
	forma.precio.disabled = true;
	forma.precio.className="inputDis"
}
if(isNaN(b)){
	forma.cantidad.value="";
	forma.cantidad.disabled = true;
	forma.cantidad.className="inputDis"
}
if(isNaN(c)){
	forma.plazos.value="";
	forma.plazos.disabled = true;
	forma.plazos.className="inputDis"
}
/*if(isNaN(d)){
	forma.descuento.value="";
	forma.descuento.disabled = true;
	forma.descuento.className="inputDis"  
}COMENTADO*/
if(isNaN(e)){
	forma.conId.value="";
	forma.conId.disabled = true;
	forma.conId.className="inputDis"
	forma.botonConcepto.disabled=true;
	/*forma.imgConcepto.src="img/botonencontrar3.gif";
	forma.imgConcepto.alt="";*/
	
}



}




function fBtnAgregarItem(event, forma,valor){

    if( obtenTecla(event) =='13'){
	
	band=true;
	cad="";
	if(forma.conId.value==""){band=false;cad+="*Item (No debe ser vacío)<br>";}
	var a = parseFloat(document.getElementById("precioBand").innerHTML);
	var b = parseFloat(document.getElementById("cantidadBand").innerHTML);
	var c = parseFloat(document.getElementById("plazoBand").innerHTML);
	//var d = parseFloat(document.getElementById("descuentoBand").innerHTML); COMENTADO        	
        var e = document.getElementById("comentariosBand").innerHTML;


	if(isNaN(a)){
		forma.preBand.value=0;
		if(valor==1){
			if(fvalidarCaracter(forma.precio,'flotante')!=true){band=false;cad+="*Precio (Debe ser flotante)<br>";}
			var valPrecio = parseFloat(forma.valPrecioAbajo.value);
			if(parseFloat(forma.precio.value)<valPrecio && parseFloat(forma.precio.value)>=0)
			{band=false;cad+="*Precio (No puede ingresar un precio menor a su precio actual, favor de verificar)<br>";}
			if(forma.precio.value==""){band=false;cad+="*Precio (No debe ser vacío)<br>";}
		}
	}	
	else
		forma.preBand.value=1;
	if(isNaN(b)){
		forma.canBand.value=0;
		if(valor==2){
			if(fvalNumericInt(forma.cantidad)!=true){band=false;cad+="*Cantidad (Debe ser numérico)<br>";}
			if(forma.cantidad.value==""){band=false;cad+="*Cantidad (No debe ser vacío)<br>";}
		}	
	}	
	else
		forma.canBand.value=1;
	if(isNaN(c)){
		forma.plaBand.value=0;
		if(valor==3){
			if(fvalNumericInt(forma.plazos)!=true){band=false;cad+="*Plazos (Debe ser numérico)<br>";}
			if(forma.plazos.value==""){band=false;cad+="*Plazos (No debe ser vacío)<br>";}
			if(forma.plazos.value<1){band=false;cad+="*Plazos (Debe ser mayor que 0)<br>";}
		}
	}	
	else
		forma.plaBand.value=1;
	/*if(isNaN(d)){
		forma.desBand.value=0;
		if(valor==4){
			if(fvalidarCaracter(forma.descuento,'flotante')!=true){band=false;cad+="*Descuento (Debe ser flotante)<br>";}
			if(forma.descuento.value==""){band=false;cad+="*Descuento (No debe ser vacío)<br>";}
			if(forma.descuento.value>100){
			   band=false;cad+="*El descuento no puede superar el 100%<br>";}
		}
	}	
	else
		forma.desBand.value=1;  COMENTADO*/
	
	if(fvalNumericInt(forma.conId)!=true){band=false;cad+="*Item (Debe ser numérico)<br>";}
        if(forma.tipoOpcion.value == "folio"){
           // ALERTAGENERAL("opcion: "+forma.tipoOpcion.value);
            if(forma.folId.value==""){band=false;cad+="*Item (No debe ser vacío)<br>";}
        }else if(forma.tipoOpcion.value == "cuenta"){
	if(forma.accId.value==""){band=false;cad+="*Item (No debe ser vacío)<br>";}
	}else if(forma.tipoOpcion.value == "cliente"){
            if(forma.accId.value==""){band=false;cad+="*Item (No debe ser vacío)<br>";}
        }
	if(band==true)
		fBtnSubmit(forma,'addConcept');
	else 
		{ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);}
	return false;
    }
    return true;
}

function fBtnBorrar(forma){
	fBtnSubmit(forma,'deleteRegs');
}

function fgeneraLista(forma){
	forma.botonGuardar.disabled=true;
	/*forma.img.src="img/botonguardar3.gif";
	forma.img.alt="";*/
	fBtnSubmit(forma,'listaFinal');
}

function fDeshabilitaGuardar(forma){

	var a = parseFloat(document.getElementById("precioBand").innerHTML);
	var b = parseFloat(document.getElementById("cantidadBand").innerHTML);
	var c = parseFloat(document.getElementById("plazoBand").innerHTML);
	var d = document.getElementById("comentariosBand").innerHTML;
        
	if(isNaN(a)){
		forma.precio.disabled=true;
		forma.precio.className="inputDis"
	}
	if(isNaN(b)){
		forma.cantidad.disabled=true;
		forma.cantidad.className="inputDis"
	}
	
        
/*forma.botonGuardar.disabled=true;
forma.img.src="img/botonguardar3.gif";
forma.img.alt="";

forma.botonEliminar.disabled=true;
forma.imgEliminar.src="img/botonquitar3.gif";
forma.imgEliminar.alt="";*/


}

function fsetTipoCobro(forma,valor){
fBtnSubmit(forma,"limpiar");
/*forma.tipoOpcion.value=valor;
forma.botonGuardar.disabled=true;
forma.img.src="img/botonguardar3.gif";
forma.img.alt="";

forma.botonEliminar.disabled=true;
forma.imgEliminar.src="img/botonquitar3.gif";
forma.imgEliminar.alt="";

forma.accId.value = "";
	var a = parseFloat(document.getElementById("precioBand").innerHTML);
	var b = parseFloat(document.getElementById("cantidadBand").innerHTML);
	var c = parseFloat(document.getElementById("plazoBand").innerHTML);
	//var d = parseFloat(document.getElementById("descuentoBand").innerHTML); COMENTADO
	var e = parseFloat(document.getElementById("items").innerHTML);


if(isNaN(a)){
	forma.precio.value="";
	forma.precio.disabled = true;
	forma.precio.className="inputDis"
}
if(isNaN(b)){
	forma.cantidad.value="";
	forma.cantidad.disabled = true;
	forma.cantidad.className="inputDis"
}
if(isNaN(c)){
	forma.plazos.value="";
	forma.plazos.disabled = true;
	forma.plazos.className="inputDis"
}*/
/*if(isNaN(d)){
	forma.descuento.value="";
	forma.descuento.disabled = true;
	forma.descuento.className="inputDis"
} COMENTADO*/
/*if(isNaN(e)){
	forma.conId.value="";
	forma.conId.disabled = true;
	forma.conId.className="inputDis"
	forma.botonConcepto.disabled=true;
	forma.imgConcepto.src="img/botonencontrar3.gif";
	forma.imgConcepto.alt="";
}*/

}

function fgetTipoCobro(forma){
    return forma.tipoOpcion.value;
}

	function fcargoAplicadoCuenta(cuenta){
		ALERTAGENERAL("Cargo aplicado a la Cuenta: "+cuenta);
	}

	function fError(mensaje){
		ALERTAGENERAL(mensaje);
	}

	function fcargoAplicadoFolio(folio){
		ALERTAGENERAL("Cargo aplicado al Folio: "+folio);
                if (document.forms[0].tipoOpcion.value == 'folio'){
                    document.forms[0].action='generacionContrato.do?folId=';
                    document.forms[0].submit();
                }
	}
        
function submitUser(event, forma){
    var key = obtenTecla(event);
    if(key == "13"){
            fBtnValBuscarCuenta(forma,key);
            return false
        }
     return true  
}

function submitUserCalculo(event, forma){
    var key=obtenTecla(event);
    if(key == "13"){
            calcular(forma,key);
            return false
        }
     return true  
}

$(function() {
    $('#toggle-event').change(function() {
      if($(this).prop('checked')){
    	  $('#toggle-group').val("cliente");
          //alert("clientte");
          this.form.tipoOpcion.value = "cliente";
          this.form.radioOpcion.value = "cliente";
          fsetTipoCobro(this.form, "cliente");
        		  
      }
      else{
    	  $('#toggle-group').val("cuenta");
	       //alert("cuenta");
	       this.form.tipoOpcion.value = "cuenta";
		   this.form.radioOpcion.value = "cuenta";
	       fsetTipoCobro(this.form, "cuenta");
      }
    })
   
  });