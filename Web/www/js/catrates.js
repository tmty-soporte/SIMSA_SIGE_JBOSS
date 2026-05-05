function fvalBuscar(forma){
	return true;
}

function fValida(forma){
	if(forma.descripcion4e == ''){
		alert('La descripcion no puede ir vacia');
		forma.descripcion4e.focus();
		return false;
	}
	return true;
}

function validaCampos(forma){
    cad="";
    band=true;
    if(forma.descripcion4e.value==""){band=false;cad+="*Descripción (No debe ser vacio)\n\n";}
    if(forma.monthsJuridico4e.value==""){band=false;cad+="*Meses máximo entrar a jurídico (No debe ser vacio)\n\n";}
    if(fvalNumericInt(forma.monthsJuridico4e)!=true){band=false;cad+="*Meses máximo entrar a jurídico (Debe ser numérico)\n\n";}
    if(forma.porcentajeRecargos4e.value==""){band=false;cad+="*Porcentaje de recargos (No debe ser vacio)\n\n";}
    if(fvalNumericInt(forma.porcentajeRecargos4e)!=true){band=false;cad+="*Porcentaje de recargos (Debe ser numérico)\n\n";}
    if(parseInt(forma.porcentajeRecargos4e.value)<0 || parseInt(forma.porcentajeRecargos4e.value)>100){band=false;cad+="*Porcentaje de recargos (Debe tener un rango entre 0 y 100)\n\n";}
    if(forma.ivaPorcentajeRecargos4e.value==""){band=false;cad+="*IVA de porcentaje de recargos (No debe ser vacio)\n\n";}
    if(fvalNumericInt(forma.ivaPorcentajeRecargos4e)!=true){band=false;cad+="*IVA de porcentaje de recargos (Debe ser numérico)\n\n";}
    if(parseInt(forma.ivaPorcentajeRecargos4e.value)<0 || parseInt(forma.ivaPorcentajeRecargos4e.value)>100){band=false;cad+="*IVA de porcentaje de recargos (Debe tener un rango entre 0 y 100)\n\n";}
    if(forma.tarifaAplicableCuenta4e.checked)
        forma.checkTarifaAplicableCuenta4e.value="1";
    else
        forma.checkTarifaAplicableCuenta4e.value="0";
    if(forma.rteCorrFact4e.checked)
        forma.rteCorrFactCheck.value="1";
    else
        forma.rteCorrFactCheck.value="0";
    if(band){
        forma.botonGuardar.disabled=true;
        return true;
    }
    else{
        alert(cad);
        return false;
    }
}

function validaBusqueda(forma){
    cad="";
    band=true;
    if(fvalNumericInt(forma.monthsJuridico)!=true){band=false;cad+="*Meses máximo entrar a jurídico (Debe ser numérico)\n\n";}
    if(fvalNumericInt(forma.porcentajeRecargos)!=true){band=false;cad+="*Porcentaje de recargos (Debe ser numérico)\n\n";}
    if(parseInt(forma.porcentajeRecargos.value)<0 || parseInt(forma.porcentajeRecargos.value)>100){band=false;cad+="*Porcentaje de recargos (Debe tener un rango entre 0 y 100)\n\n";}
    if(fvalNumericInt(forma.ivaPorcentajeRecargos)!=true){band=false;cad+="*IVA de porcentaje de recargos (Debe ser numérico)\n\n";}
    if(parseInt(forma.ivaPorcentajeRecargos.value)<0 || parseInt(forma.ivaPorcentajeRecargos.value)>100){band=false;cad+="*IVA de porcentaje de recargos (Debe tener un rango entre 0 y 100)\n\n";}
    if(band){
        forma.axn.value='find';
        forma.submit();
    }
    else{
        alert(cad);
    }
}

function fEditar(forma){
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        
      if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll' && (elems[i].name!='tarifaAplicableCuenta' || elems[i].name!='rteCorrFact') ){
         if(elems[i].checked) iFlag++;
     }
 }
 if(iFlag == 1){  
  fOpenWinS();
  forma.target = '_detail';
  forma.axn.value = 'popup.edit';
  forma.submit();
  forma.target = '_self';
}else{  
  alert("Seleccione solamente un registro.");
}
}
function fOpenWinS(){
    try{
        if (vent != null) vent.close();
    }catch(e){
//      alert(e.name +"\n"+ e.message);
}
vent = window.open('','_detail','scrollbars=yes,toolbar=no,width=580,height=500');
return vent;
}