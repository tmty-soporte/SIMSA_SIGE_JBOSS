function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function fBtnValidaBusqueda(forma){
cad="";
band=true;
if(fvalidarCaracter(forma.nombre,'alfabetico')!=true){band=false;cad+="*Nombre (Debe ser Cadena)";}
if(fvalidarCaracter(forma.lastName1,'alfabetico')!=true){band=false;cad+="*Apellido Paterno (Debe ser Cadena)";}
if(fvalidarCaracter(forma.lastName2,'alfabetico')!=true){band=false;cad+="*Apellido Materno (Debe ser Cadena)";}
if(band==false)

{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}

function fBtnSent(forma){
if(forma.axn.value=="insert"){

forma.axn.value='insert.tecnicos';

}

fBtnSend(forma);

}



/*function fBtnEditarTecnico(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		fOpenWin();
		forma.target = '_detail';
		forma.axn.value = 'editTecnico';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
}
*/
function fBtnValidaGuardar(forma){
cad="";
band=true;

if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}