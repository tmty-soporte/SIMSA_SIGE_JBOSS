function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function fBtnValidaBusqueda(forma){
cad="";
band=true;
//if(fvalidarCaracter(forma.conDescription,'alfabetico')!=true){band=false;cad+="*Descripcion (Debe ser Cadena)";}
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}
function fOpenWinS(){
    try{
        if (vent != null) vent.close();
    }catch(e){
//      alert(e.name +"\n"+ e.message);
    }
    vent = window.open('','_detail','scrollbars=yes,toolbar=no,width=580,height=530');
    return vent;
}
function fBtnAgregar(forma){
    fOpenWinS();
    forma.target = '_detail';
    forma.axn.value = 'popup.insert';
    forma.submit();
    forma.target = '_self';
}
function fBtnValidaGuardar(forma){
cad="";
band=true;
if(forma.conDescription4e.value==""){band=false;cad+="*Descripcion (No debe ser Vacio)\n\n";}
if(forma.unitCveName.value=="" || forma.unitCveName.value=="-1"){band=false;cad+="*Unidad (Seleccione una opción)\n\n";}
if(forma.serviceId4e.value=="" || forma.serviceId4e.value=="-1"){band=false;cad+="*Producto (Seleccione una opción)\n\n";}

if(forma.checkincrementalPrice4e.checked==true)
	forma.incrementalPrice4e.value="1";
else
	forma.incrementalPrice4e.value="0";
if(band==false)
{
	alert("Verifique los siguientes campos:\n\n"+cad);
	return false;
}
else
	return true;
}
/*function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    if(forma.cnpDescription4e.value=="" || !fvalidarCaracter(forma.cnpDescription4e, 'alfabetico')){band=false; cad += "*Descripción (Debe ser alfabetico)\n\n";}
    if(!band){
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    return true;
}

//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES2
function fvalidarCaracter(text, tipo) {
    var cValido=true;
    var cad="";
    for(var i=0;i<text.value.length;i++){// El for recorre el contenido de la cadena caracter por caracter
        var band=false;
        var var1="(text.value.charAt(i)<'0' || text.value.charAt(i)>'9')"; 
        var var2="(text.value.charAt(i)<'a' || text.value.charAt(i)>'z') && (text.value.charAt(i)<'A' || text.value.charAt(i)>'Z') && (text.value.charAt(i)!='ñ' && (text.value.charAt(i)!='Ñ') && (text.value.charAt(i)!=' '))";
        var varpunto="(text.value.charAt(i)!='.')";
        var varacento="(text.value.charAt(i)!='á' && text.value.charAt(i)!='é' && text.value.charAt(i)!='í' && text.value.charAt(i)!='ó' && text.value.charAt(i)!='ú')";
        var var3="(text.value.charAt(i)!='.' && text.value.charAt(i)!='_' && text.value.charAt(i)!='-' && text.value.charAt(i)!='@')";
        var var4="(text.value.charAt(i)!='.' && text.value.charAt(i)!=',' && text.value.charAt(i)!='#')"; 
        //Estos son los filtros
        if(tipo=='numerico' && eval(var1))
            band=true;
        if(tipo=='alfabetico' && eval(var2) && eval(varacento) && eval(varpunto))
            band=true;
        if(tipo=='alfanumerico' && eval(var1) && eval(var2))
            band=true;
        if(tipo=='email' && eval(var1) && eval(var2) && eval(var3))
            band=true;
        if(tipo=='direccion' && eval(var1) && eval(var2) && eval(varacento) && eval(var4))
            band=true;
        //Aqui entra si el dato es invalido    
        if(band){
            //cad += text.value.charAt(i)+" "; //Concatenación de caracteres especiales no validos 
            cValido=false;
        }
    }
    //Aqui despliega los caracteres invalidos en el dato que se intento capturar
    if(!cValido){
        //alert("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
       // text.value="";
        //text.focus();
        return false;
    }
    return true;
}*/
function fBtnPopUp(){
	if(window.showModalDialog){
		window.showModalDialog("tipopago.jsp","name","dialogWidth:600px;dialogHeight:400px");
	}
}

function fBtnReplicar(forma){
		var w=550;  
		var h=350;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
		forma.target = '_detail';
		forma.axn.value = 'self.edit';
		forma.submit();
		forma.target = '_self';
	
}
function fReplicar(forma){
		if(parseFloat(forma.precioReplicar.value) > 0){
			forma.target = window.opener.name = "_winMain";
			forma.axn.value = 'self.insert';
			forma.submit();
			window.close();	
		}
		else 
			alert ("*Precio (Debe ser Numerico)");
}

//A partir de Aqui se crearon funciones nuevas para realizar las consultas y las actualizaciones

function submitUser(event, forma){
    if(event.keyCode == "13"){
      fBtnSubmit(forma,'find');
    }
}
