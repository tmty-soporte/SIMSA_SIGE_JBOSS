function fValida(forma){
	return true;
}
function fvalBuscar(forma){
	return true;
}
function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.deptName4e.value==""){band=false; cad+="*Departamento (No debe ser Vacio)\n\n";}

if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}
function fBtnAltaDepartamento(forma){
forma.axn.value='insertDepartamento';
forma.submit();
}

function fBtnEditDepartamento(forma){
forma.axn.value='editDepartamento';
forma.submit();
}

function fBuscar(forma){
      
      
      forma.target = window.opener.name = "_winMain";
      forma.axn.value='find';
			forma.submit();
			window.close();
}

function fBtnBorrarDepartamento(forma){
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
			forma.axn.value = 'deleteDepartamento';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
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

function fBtnAgregarDepartamento(forma){
fOpenWin();
	forma.target = '_detail';
	forma.axn.value = 'self.insert';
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