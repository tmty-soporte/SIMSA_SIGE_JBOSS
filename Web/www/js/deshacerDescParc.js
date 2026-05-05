function fValida(forma){
	return true;
}

function fvalBuscar(forma){
      return true;
}

function fUndoDiscount(forma){
	band=true;
	cad="";
    if(fvalNumericInt(forma.discId)!=true){band=false;cad+="*Id de Descuento (Debe ser numérico)\n\n";}
	if(forma.discId.value==""){band=false;cad+="*Id de Descuento (No debe ser vacio)\n\n";}
	if(band==true){
		forma.axn.value = 'unDoDiscount';
		forma.submit();
	}
	else {
        alert("Verifique los siguientes campos:\n\n"+cad);
    }
  
}

function fUndoParciality(forma){
	band=true;
	cad="";
    if(fvalNumericInt(forma.hparId)!=true){band=false;cad+="*Id de Parcialidad (Debe ser numérico)\n\n";}
	if(forma.hparId.value==""){band=false;cad+="*Id de Parcialidad (No debe ser vacio)\n\n";}
	if(band==true){
		forma.axn.value = 'undoPartiality';
		forma.submit();
	}else {
        alert("Verifique los siguientes campos:\n\n"+cad);
    }
}
function fOnEnter(forma,event,input){
    if(obtenTecla(event)=='13'){
           if(input.name == 'hparId'){
                fUndoParciality(forma);
                return false;
            }
            if(input.name == 'discId'){
             fUndoDiscount(forma);
                return false;
            }
    }
}

function submitUserParciality(event, forma){
    if(obtenTecla(event) == "13"){ 
        fUndoParciality(forma);
    return false
    }
     return true  
}

function submitUserParciality(event, forma){
    if(obtenTecla(event) == "13"){ 
        fUndoParciality(forma);
    return false
    }
     return true  
}

function submitUserParciality(event, forma){
    if(obtenTecla(event) == "13"){ 
        fUndoDiscount(forma);
    return false
    }
     return true  
}
