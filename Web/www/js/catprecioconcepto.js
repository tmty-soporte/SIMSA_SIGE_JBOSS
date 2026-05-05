function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}
 var vent = null;
function fBtnEditarDuplica(forma){
 try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
  vent = window.open('','_detail','resizable=no,scrollbars=no,menubar=no,toolbar=no,width=400,height=320');
   forma.target = '_detail';
    forma.primera.value =true;
    forma.axn.value = 'duplica';
    forma.submit();
   forma.target = '_self';
}
function fCancelar(forma)
{
    forma.axn.value = 'Cancelar';
    forma.submit();
}
function fValidaDatos(forma){
	var elems = forma.elements;
        cad="";
        band=true;
        contPV=0;
        contIV=0;
        contPN=0;
        contIN=0;
	for(var i = 0; i < elems.length; i++){
		var campo = elems[i];
		if(campo.name.indexOf("precio_") != -1){
			if(campo.value == ""){
                                 if(contPV == 0){
                                    cad += "* %PV% Precio(s) vacío(s).\n";
				 }
                                 contPV++;
                                 band = false;
			}
			else if(!fvalidarCaracter(campo, 'flotante')){
                                if(contPN == 0){
                                    cad += "* %PN% Precio(s) no numérico(s).\n";
                                }
                                contPN++;
                                band = false;
			}
			
		}
                if(campo.name.indexOf("tax1_") != -1 || campo.name.indexOf("tax2_") != -1 || campo.name.indexOf("tax3_") != -1){
			if(campo.value == ""){
                                 if(contIV == 0){
                                    cad += "* %IV% Impuesto(s) vacío(s).\n";
                                 }
				 contIV++;
                                 band = false;
			}
			else if(!fvalidarCaracter(campo, 'flotante')){
                                if(contIN == 0){
                                    cad += "* %IN% Impuesto(s) no numérico(s).\n";
                                }
                                contIN++;
                                band = false;
			}
			
		}
	}
        if(!band){
            alert("Verifique los siguientes datos:\n\n"+cad.replace("%PV%",contPV).replace("%IV%",contIV).replace("%PN%",contPN).replace("%IN%",contIN));
        }else{
            return true;
        }
}

function fGuardar(forma){
    forma.target = window.opener.name = "_winMain";//refrescar las 2 paginas
    forma.axn.value='periodocorrecto';
    forma.submit();
    window.close();
}

function fGuardarCambios(forma){
 forma.axn.value='GuardarEdicion';
 forma.submit();
}
function fBtnBuscar(forma){
 forma.axn.value='busqueda';
 forma.submit();
}
function fPeriodoAnt(forma){
       if(forma.periodo4e.value != "-1"){
            forma.axn.value='periodosAnt';
            forma.periodo24e.disabled=false;
            forma.rteId4e.disabled=false;
            forma.submit();
       }else{
            forma.periodo24e.value="-1";
            forma.periodo24e.disabled=true;
            forma.rteId4e.value="-1";
            forma.rteId4e.disabled=true;
            if(document.getElementById("faltantes")=="[object]")
                document.getElementById("faltantes").style["display"]="none";
       }
}
function fTarifas(forma){
       if(forma.periodo24e.value != "-1"){
            forma.axn.value='buscaTarifas';
            forma.submit();
       }else{
            forma.rteId4e.value="-1";
            forma.rteId4e.disabled=true;
            document.getElementById("faltantes").style["display"]="none";
       }
}
function fConceptos(forma){
       if(forma.rteId4e.value != "-1"){
            forma.axn.value='buscaConceptos';
            forma.submit();
       }else{
            document.getElementById("faltantes").style["display"]="none";
       }
}

function fValidaGuardar(forma){
    var band=true;
    if(fTrim(forma.porciento4e.value) == "" || forma.periodo4e.disabled == true || forma.periodo24e.disabled == true || forma.rteId4e.disabled == true){
        band=false;
    }else{
        if(forma.rteId4e.value == "-1"){
            band=false;
        }
        if(forma.porciento4e.value == "."){
            forma.porciento4e.value == "0";
        }
        if(forma.porciento4e.value.substring(forma.porciento4e.value.length-1,forma.porciento4e.value.length) == "."){
            forma.porciento4e.value = forma.porciento4e.value.substring(0,forma.porciento4e.value.length-1);
        }
    }
     if(!band){
        alert("*Imposible continuar. Faltan datos de entrada.\n\n");
        return false;
    }
    return true;
}

function fValidaBuscar(forma){
    var cad="";
    var band=true;
    if(fTrim(forma.cccPeriod.value) == "-1"){
        band=false; cad += "*Introduzca un periodo.\n\n";
    }else{
    }
    if((forma.rteId.value == "-1")){band=false; cad += "*Seleccione una tarifa.\n\n";}   
    if((forma.conId.value == "-1")){band=false; cad += "*Seleccione un concepto.\n\n";}   
       if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}

function valNumeros(value){
    if(window.event.keyCode != 46){
        soloNumeros();
    }else{
        if(value != null && fTrim(value).length != 0){
            if(value.indexOf(".") != -1){
                soloNumeros();
            }
        }
    }  
}

function fBtnAltaPrecioConcepto(forma){
   vent = window.open('','_detail','resizable=no,scrollbars=no,menubar=no,toolbar=no,width=550,height=400');
   forma.target = '_detail';
    forma.primera.value =true;
    forma.axn.value = 'altaPrecioConcepto';
    forma.submit();
   forma.target = '_self';
}
function fValPrecioConcepto(forma){
    var cad="";
    var band=true;
    if(forma.conId4Alta.value == "-1"){band=false; cad += "*Seleccione un concepto\n\n";}
    if(forma.rteId4Alta.value == "-1"){band=false; cad += "*Seleccione una tarifa\n\n";}
    if(forma.precio4Alta.value == ""  || !fvalidarCaracter(forma.precio4Alta,'flotante')){band=false; cad += "*Precio (Debe ser numérico )\n\n";}
    if(forma.impuesto4Alta.value == "" || !fvalidarCaracter(forma.impuesto4Alta,'flotante')){band=false; cad += "*Impuesto (Debe ser numérico)\n\n";}
    if(forma.impuesto24Alta.value == "" || !fvalidarCaracter(forma.impuesto24Alta,'flotante')){band=false; cad += "*Impuesto 2 (Debe ser numérico)\n\n";}
    if(forma.impuesto34Alta.value == "" || !fvalidarCaracter(forma.impuesto34Alta,'flotante')){band=false; cad += "*Impuesto 3 (Debe ser numérico)\n\n";}
    if(forma.periodo4Alta.value == "" || !fvalidarCaracter(forma.periodo4Alta,'numerico') || forma.periodo4Alta.value.length < 6 ){band=false; cad += "*Periodo (Debe ser numérico y Valido)\n\n";}
    if(forma.ranId4Alta.value == "-1" ){band=false; cad += "*Rango (Debe seleccionar un rango Valido)\n\n";}
   
     if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    
    if(forma.modPlazo4Alta != undefined)
        check(forma,forma.modPlazo4Alta.name,forma.modPlazo4Alta.checked);
    if(forma.modPrecio4Alta != undefined)
        check(forma,forma.modPrecio4Alta.name,forma.modPrecio4Alta.checked);
    if(forma.modCantidad4Alta != undefined)
        check(forma,forma.modCantidad4Alta.name,forma.modCantidad4Alta.checked);
    if(forma.precioMin4Alta != undefined)
        check(forma,forma.precioMin4Alta.name,forma.precioMin4Alta.checked);
    
    return true;
}

function fBtnGuardar(forma){
forma.axn.value='guardaPrecioConcepto';
forma.submit();
}
function fTipoConcepto(forma,value){
if(value != '-1'){
    forma.ranId4Alta.disabled=false;
    forma.axn.value='buscaTipoConcepto';
    forma.submit();
    forma.target = '_self';
}else{
    forma.ranId4Alta.value=-1;
    forma.ranId4Alta.disabled=true;
    if(document.getElementById("precioMIn")=="[object]")
        document.getElementById("precioMIn").style["display"]="none";
    if(document.getElementById("banderas")=="[object]")
        document.getElementById("banderas").style["display"]="none";
}
}
function check(forma,name,checked){
    if(name == "modPlazo4Alta"){
        if(forma.modPlazo4Alta.checked){
            forma.modPlazo4Alta.value = "1";
        }else{
            forma.modPlazo4Alta.value = "0";
        }
    }
    if(name == "modPrecio4Alta"){
        if(forma.modPrecio4Alta.checked){
            forma.modPrecio4Alta.value = "1";
        }else{
            forma.modPrecio4Alta.value = "0";
        }
    }
    if(name == "modCantidad4Alta"){
        if(forma.modCantidad4Alta.checked){
            forma.modCantidad4Alta.value = "1";
        }else{
            forma.modCantidad4Alta.value = "0";
        }
    }
    if(name == "precioMin4Alta"){
        if(forma.precioMin4Alta.checked){
            forma.precioMin4Alta.value = "1";
        }else{
            forma.precioMin4Alta.value = "0";
        }
    }   
}