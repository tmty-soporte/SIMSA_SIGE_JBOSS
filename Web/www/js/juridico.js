function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}

function fGuardarReasignacion(forma){
 forma.axn.value = 'savereasignacion';
forma.submit();
}
function fBtnSeguimientoCta(forma){
    var iFlag = 0;
	var elems = forma.elements;
        var cuenta;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked) {
                        iFlag++; 
                        cuenta = elems[i].value;
                    }
		}
	}
	if(iFlag == 1){  
		window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=600,height=500');
                forma.accId4e.value = cuenta;
                forma.axn.value = 'juridicoAcciones';
                 forma.target = '_detail';
		forma.submit();
                forma.target = '_self';
		
	}else{  
		alert("Seleccione minimo un registro.");
	}
}
function fBtnAsingaDespacho(forma){
    forma.axn.value = 'asigna';
    forma.submit();
}
function fvalidaCampo(forma){
    var cad="";  
    var band=true;
if(forma.ldeptDescription.value == "-1"){band=false; cad += "*Despachos (Se encuentra vacio)\n\n";}
if(forma.motivo.value==""){band=false; cad += "*Motivo (Se encuentra vacio)\n\n";}
 if(!band){  
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}
function fBtnEncuentraCuenta(forma){
    forma.accId.value = "";
    addNewField(forma,"fieldRet","accId");///Campo al cual regresara
    addNewField(forma,"axnRet","juridicoLookUp"); //axn al cual regresara 
    addNewField(forma,"actionRet","juridico.do"); //do al cual regresara
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}
function fLimpiarFechaIngreso(forma){
forma.fechaIngreso.value="";
}
function fLimpiarFechaAviso(forma){
forma.fechaAviso.value="";
}

function Editar(forma){
  
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked) iFlag++;
        }
    }
    if(iFlag == 1){  
       window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=500,height=500');
	forma.target = '_detail';
        forma.axn.value = 'reasignar';
	forma.submit();
	forma.target = '_self';
    }else{  
        alert("Seleccione minimo un registro.");
    }
}
function fBtnCheck(forma){
var bFlag = false;
var elems = forma.elements;
for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
                  
		}
	}
        if(bFlag){  
                 forma.asigna.style.visibility='visible';
                 forma.ldeptId4e.style.visibility='visible';
              
	}else{
		 forma.asigna.style.visibility='hidden';
                 forma.ldeptId4e.style.visibility='hidden';
                 
	}
}
function fBtnDescuentos(forma){
    var iFlag = 0;
	var elems = forma.elements;
        var cuenta;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked) {
                        iFlag++; 
                        cuenta = elems[i].value;
                    }
		}
	}
	if(iFlag == 1){  
		 forma.action='descuentos.do?axn=findAccountFromLegal&accId=' + cuenta + '&tipoDescuento=cuenta' + "&source=juridico.do" ;
                 forma.axn.value='';
                 forma.submit();
	}else{  
		alert("Seleccione minimo un registro.");
	}
}

function fBtnCancelarDescuentos(forma){
    var iFlag = 0;
	var elems = forma.elements;
        var cuenta;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked) {
                        iFlag++; 
                        cuenta = elems[i].value;
                    }
		}
	}
	if(iFlag == 1){  
		 forma.action='cancelarDescuentos.do?axn=findAccountFromLegal&accId=' + cuenta + '&tipoDescuento=cuenta' + "&source=juridico.do" ;
                 forma.axn.value='';
                 forma.submit();
	}else{  
		alert("Seleccione minimo un registro.");
	}
}

function fBtnCancelarParcialidad(forma){
    var iFlag = 0;
	var elems = forma.elements;
        var cuenta;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked) {
                        iFlag++; 
                        cuenta = elems[i].value;
                    }
		}
	}
	if(iFlag == 1){  
		 forma.action='deshacerParcialidadCuenta.do?axn=findAccountFromLegal&accId='+ cuenta + "&source=juridico.do" ;
                 forma.axn.value='';
                 forma.submit();
	}else{  
		alert("Seleccione minimo un registro.");
	}
}
function fBtnParcializar(forma){
    var iFlag = 0;
	var elems = forma.elements;
        var cuenta;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked) {
                        iFlag++; 
                        cuenta = elems[i].value;
                    }
		}
	}
	if(iFlag == 1){  
		 forma.action='parcializar.do?axn=findAccountJuridico&accId=' + cuenta + "&source=juridico.do" ;
                 forma.axn.value='';
                 forma.submit();
	}else{  
		alert("Seleccione minimo un registro.");
	}
}
function fBtnAsignar(forma){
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
        var aut = confirm("Desea Asignar el Despacho a esta(s) cuenta(s).");		
		if(aut){
			forma.axn.value = 'asigna';
			forma.submit();	
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}
function fLimpiarFechaIngresoFinal(forma){
forma.fechaIngresoFinal.value="";
}
function fvalBuscar(forma){
      return true;
}
function fvalidaCampos(forma){
    var cad="";  
    var band=true;
    if( !fvalidarCaracter(forma.accId, 'numerico')){band=false; cad += "*Cuenta (Debe ser numéro entero)\n\n";}
    if( !fvalidarCaracter(forma.mesesAdeudo, 'numerico')){band=false; cad += "*Meses de Adeudo De (Debe ser numéro entero)\n\n";}
    if( !fvalidarCaracter(forma.mesesAdeudoFinal, 'numerico')){band=false; cad += "*Meses de Adeudo A (Debe ser numéro entero)\n\n";}
    if( !fvalidarCaracter(forma.saldo, 'flotante')){band=false; cad += "*Saldo De (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.saldoFinal, 'flotante')){band=false; cad += "*Saldo A (Debe ser numérico)\n\n";}
    if(  forma.saldo.value == "0"){band=false; cad += "*Saldo Inicial (Debe ser mayor que Cero)\n\n";}
    if(  forma.saldoFinal.value == "0"){band=false; cad += "*Saldo Final (Debe ser mayor que Cero)\n\n";}
    if(forma.saldoFinal.value != ""){
        var v1 = parseInt(forma.saldo.value);
        var v2 = parseInt(forma.saldoFinal.value);
        if(v1 > v2){band=false;cad+="*Saldo Inicial debe ser menor a Saldo Final\n\n";}}
    if(forma.mesesAdeudoFinal.value != ""){
        var v1 = parseInt(forma.mesesAdeudo.value);
        var v2 = parseInt(forma.mesesAdeudoFinal.value);
        if(v1 > v2){band=false;cad+="*Meses de Adeudo Inicial debe ser menor a Meses de Adeudo Final\n\n";}}    
    if( (forma.saldo.value == "" && forma.saldoFinal.value != "") || (forma.mesesAdeudo.value == "" && forma.mesesAdeudoFinal.value != "") 
    || (forma.fechaIngreso.value == "" && forma.fechaIngresoFinal.value != "") )
    {band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos\n\n";}
    if(!band){  
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
	if(band){
       if(forma.accId.value=="" && forma.ldeptId.value=="-1" && forma.accion.value=="-1" && forma.subId.value=="-1"
	      && forma.fechaIngreso.value=="" && forma.fechaIngresoFinal.value=="" && forma.mesesAdeudo.value=="" && forma.mesesAdeudoFinal.value==""
		  && forma.saldo.value=="" && forma.saldoFinal.value=="" && forma.secId.value=="-1"){
			alert("Debe de especificar al menos un parámetro de búsqueda");
                        return false;
		  }
		  else{
		 /* forma.botBuscar.disabled=true;
		  forma.imgBuscar.src="img/botonejecutar3.gif";
		  forma.imgBuscar.alt="";*/
			return true;
		}
	}
}
function actualizaAcciones(forma){
    forma.axn.value='actualizaAcciones';
    forma.submit();
}
function fBtnBorrarLegal(forma){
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
			forma.axn.value = 'borrarLegal';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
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
			alert('falta definir la funcion fvalBuscar!!!');
		}
	}else if(this.fValida){
		if(fValida(forma)){
			if((forma.accion.value=="0" && (forma.ldeptId.value=="-1" || forma.ldeptId.value=="0") && forma.secId.value == "-1")){
				alert("Para realizar la búsqueda debe de seleccionar un despacho o un sector");
                               
			}
			else{
				if(forma.ldeptId.value=="0" && forma.secId.value == "-1"){
					alert("Para realizar la búsqueda debe de seleccionar un sector");
                                        
				}
				else{
                                        forma.botBuscar.disabled=true;
                                        forma.axn.value = axn;
					forma.submit();
				}
			}
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}
function imprimirAviso(forma){
        cad="";
        band=true;
        var bFlag = false;
	var elems = forma.elements;
        if(forma.fechaAviso.value==""){band=false;cad+="*Fecha de Aviso (No puede ir vacio)\n\n";}
        if(band==true){
        
        for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				bFlag = true;
				break;
			}
		}
	}
	if(bFlag){  
        var aut = confirm("Desea imprimir los avisos para esta(s) cuenta(s).");		
		if(aut){
                 window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=640,height=380');
		        forma.target = '_detail';
			forma.axn.value = 'imprimirAviso';
			forma.submit();
                        forma.target = '_self';
				
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
 }else{
        alert("Verifique los siguientes campos:\n\n"+cad);
        }
}
function imprimirNotificacion(forma){
	
	 
        var aut = confirm("Al mandar imprimir la notificación necesitará indicar el número de copias que desea.");		
		if(aut){
                window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=640,height=380');
		        forma.target = '_detail';
			forma.axn.value = 'imprimirNotificacion';
			forma.submit();	
                        forma.target = '_self';
               }
	
}
function imprimirRequerimiento(forma){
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
        var aut = confirm("Desea imprimir los requerimientos para esta(s) cuenta(s).");		
		if(aut){
                 window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=640,height=380');
		        forma.target = '_detail';
			forma.axn.value = 'imprimirRequerimiento';
			forma.submit();	
                        forma.target = '_self';
			
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}
/*Funcion para validar que el usuario dio un enter sobre alguno 
de los objetos del form y asi detonar el submit de la pagina.
*/
function submitUser(event, forma){
    if( obtenTecla(event) == "13"){
        return false;
    }
    return true;
}