function fValida(forma){
	return true;
}
function fvalBuscar(forma){
	return true;
}
function fBtnValidaGuardar(forma){
        cad="";
        band=true;
        if(forma.citName4e.value==""){band=false; cad+="*Interior (No debe ser Vacio)\n\n";}
        
        if(band==false){
                ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        }
        else
                fBtnAltaInterior(forma);
        return false;
}
function fBtnAltaInterior(forma){
forma.axn.value='insertInterior';
forma.submit();
}

function fBtnEditInterior(forma){
forma.axn.value='editInterior';
forma.submit();
}

function fBuscar(forma){
      
      
      forma.target = window.opener.name = "_winMain";
      forma.axn.value='find';
			forma.submit();
			window.close();
}

function fBtnBorrarInterior(forma){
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
			forma.axn.value = 'deleteInterior';
			forma.submit();		
		}
	}else{
		ALERTAGENERAL("Seleccione uno o mas registros.");
	}
        return false;
}

function fOpenWin(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
	vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=380,height=320');
	return vent;
}

function fBtnAgregarInterior(forma){
        fOpenWin();
	forma.target = '_detail';
	forma.axn.value = 'popup.insert';
	forma.submit();
	forma.target = '_self';
}
function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}
function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}