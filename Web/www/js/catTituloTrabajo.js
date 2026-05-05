function fValida(forma){
	return true;
}
function fvalBuscar(forma){
	return true;
}
function fBtnValidaGuardar(forma){
        cad="";
        band=true;
        if(forma.jobTitleName4e.value==""){band=false; cad+="*Titulo de Empleo (No debe ser Vacio)\n\n";}
        
        if(band==false){
                ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        }
        else{
                fBtnAltaTrabajo(forma);
        }
}
function fBtnAltaTrabajo(forma){
forma.axn.value='insertTrabajo';
forma.submit();

}

function fBtnEditTrabajo(forma){
forma.axn.value='editTrabajo';
forma.submit();
}

function fBuscar(forma){
      
      
      forma.target = window.opener.name = "_winMain";
      forma.axn.value='find';
			forma.submit();
			window.close();
}

function fBtnBorrarTrabajo(forma){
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
			forma.axn.value = 'deleteTrabajo';
			forma.submit();	
                        return true;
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

function fBtnAgregarTrabajo(forma){
       //fOpenWin();
       var w=375;  
        var h=400;
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h);
        forma.target = '_detail';
		forma.axn.value = 'popup.insert';
		forma.submit();
		forma.target = '_self';
	/*forma.target = '_detail';
	forma.axn.value = 'popup.insert';
	forma.submit();
	forma.target = '_self';*/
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