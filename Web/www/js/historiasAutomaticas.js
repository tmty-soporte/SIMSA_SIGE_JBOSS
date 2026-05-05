function fvalBuscar(forma){
    return true;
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
	}else if('findHistory' == axn){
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
			forma.axn.value = axn;
			forma.submit();
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}
function fBtnEncuentraCuentaI(forma){
forma.cuenta.value="";
addNewField(forma,"fieldRet","cuenta");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","historiasAutomaticas.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnEncuentraCuentaF(forma){
//forma.cuentaFinal.value="";
addNewField(forma,"fieldRet","cuentaFinal");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","historiasAutomaticas.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnEncuentraCuentaA(forma){
forma.agrupacion.value="";
addNewField(forma,"fieldRet","agrupacion");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","historiasAutomaticas.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}
function fBtnValBuscar(forma){
band=true;
cad="";
var x;var y;
if(fvalNumericInt(forma.cuenta)!=true /*|| fvalNumericInt(forma.cuentaFinal)!=true*/){band=false;cad+="*Cuenta (Debe ser un número entero)\n\n";}
 x = parseInt(forma.cuenta.value);
// y = parseInt(forma.cuentaFinal.value);
if(x==0 /*|| y==0*/){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
if(fvalNumericInt(forma.mesesAdeudo)!=true || fvalNumericInt(forma.mesesAdeudoFinal)!=true){band=false;cad+="*Meses Adeudo (Debe ser un número entero)\n\n";}
 x = parseInt(forma.mesesAdeudo.value);
 y = parseInt(forma.mesesAdeudoFinal.value);
//if(x==0 || y==0){band=false;cad+="*Meses Adeudo (Debe ser mayor que 0)\n\n";}
if(fvalidarCaracter(forma.consumo,'flotante')!=true || fvalidarCaracter(forma.consumoFinal,'flotante')!=true){band=false;cad+="*Consumo (Debe ser numérico)\n\n";}
 x = parseFloat(forma.consumo.value);
 y = parseFloat(forma.consumoFinal.value);
if(x==0 || y==0){band=false;cad+="*Consumo (Debe ser mayor que 0)\n\n";}
if(fvalNumericInt(forma.importe)!=true || fvalNumericInt(forma.importeFinal)!=true){band=false;cad+="*Importe (Debe ser un número entero)\n\n";}
 x = parseInt(forma.importe.value);
 y = parseInt(forma.importeFinal.value);
if(x==0 || y==0){band=false;cad+="*Importe (Debe ser mayor que 0)\n\n";}
if(fvalNumericInt(forma.agrupacion)!=true){band=false;cad+="*Agrupación (Debe ser un número entero)\n\n";}
 x = parseInt(forma.agrupacion.value);
if(x==0){band=false;cad+="*Agrupación (Debe ser mayor que 0)\n\n";}
if( /*forma.cuenta.value == "" && forma.cuentaFinal.value != "" ||*/ 
    forma.colonia.value == "-1" && forma.coloniaFinal.value != "-1" ||
    forma.mesesAdeudo.value == "" && forma.mesesAdeudoFinal.value != "" ||
    forma.consumo.value == "" && forma.consumoFinal.value != "" ||
    forma.importe.value == "" && forma.importeFinal.value != ""
   )
{band=false;cad+="*Si deseas buscar resultados entre un valor Inicial y un valor Final tienes que llenar ambos campos\n\n";}

if(band){
   if(forma.cuenta.value=="" && forma.colonia.value=="-1" && forma.coloniaFinal.value=="-1" && forma.mesesAdeudo.value==""
      && forma.mesesAdeudoFinal.value=="" && forma.consumo.value==""  && forma.consumoFinal.value=="" && forma.importe.value==""
	  && forma.importeFinal.value=="" && forma.medidor.value=="" && forma.diametroToma.value=="-1"
	  && forma.marcaMedidor.value=="-1" && forma.tipoMedidor.value=="-1" && forma.subsistema.value=="-1"
	  && forma.sector.value=="-1" && forma.manzana.value=="" && forma.lote.value=="" && forma.fraccion.value==""
	  && forma.tarifa.value=="-1" && forma.giro.value=="-1" && forma.tipoUsuario.value=="-1" && forma.claseUsuario.value=="-1"
	  && forma.agrupacion.value=="" && forma.anomalia.value=="-1"){
	  alert("Debe de especificar al menos un parámetro de búsqueda");
   }
   else{
        forma.botBuscar.disabled=true;
        forma.imgBuscar.src="img/botonejecutar3.gif";
        forma.imgBuscar.alt="";
        fBtnSubmit(forma,'findHistory');
        return true;
   }
}
else 
   alert("Verifique los siguientes campos:\n\n"+cad);  
return false;
}
function fBtnOTM(forma){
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
        var aut = confirm("¿Desea generar las ordenes de Micromedición?");		
		if(aut){
			forma.axn.value = 'otmMasivas';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
	return false;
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
      if(forma.trabajo != null && forma.btnOTM != null){
        if(bFlag){  
                
                 forma.trabajo.style.visibility='visible';
                 forma.btnOTM.style.visibility='visible';
                 
	}else{
		 forma.trabajo.style.visibility='hidden';
                 forma.btnOTM.style.visibility='hidden';
	}
      }
}

function fImprimeReporte(forma){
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
        var aut = confirm("¿Desea imprimir los reportes?");		
		if(aut){
                   window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=640,height=380');
		        forma.target = '_detail';
                        forma.axn.value = 'imprimeReporte';
			forma.submit();	
                        forma.target = '_self';
                        return false;
                }
	}else{
		alert("Seleccione uno o mas registros.");
	}
	return false;
}
function fCheckAll(controles,estado,nameLike){     
var checked = -1;
	for(var i = 0; i < controles.length; i++)
		if(controles[i].type == 'checkbox')
			if(nameLike){
				if(controles[i].name.indexOf(nameLike) != -1) {controles[i].checked=estado;alert('x');}
			}else {
                        controles[i].checked=estado;
                        if(controles[i].checked == true)
                           checked++;
                        }      
        
        if(document.forms[0].trabajo != null && document.forms[0].btnOTM != null){
                            if(estado && checked > 0){  
                                  document.forms[0].trabajo.style.visibility='visible';
                                  document.forms[0].btnOTM.style.visibility='visible';
                            }else{
		                  document.forms[0].trabajo.style.visibility='hidden';
                                  document.forms[0].btnOTM.style.visibility='hidden';
	                    }
 }
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fBtnValBuscar(forma);
    return false
    }
     return true  
}
