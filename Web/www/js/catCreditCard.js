function fBtnAlta(forma){
forma.accId.value="";
fBtnAgregarAlta(forma);
}
function fBtnAgregarAlta(forma){
	forma.axn.value = 'self.insert';
	forma.submit();
	forma.target = '_self';
}

function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}
function lengthObs(text){
    var a = text.value;
    var aux = a.length;
    if(aux == 200){
       return false;
    }
    else
        return true;
}
function fBtnValBuscarTarjeta(forma){
    band=true;
    cad="";
    
    if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
        var accId = parseInt(forma.accId.value);
        if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
        if(fvalNumericInt(forma.ccClavSeg)!=true){band=false;cad+="*Numero de Tarjeta (Debe ser numérico)\n\n";}
        var ccClavSeg = parseInt(forma.ccClavSeg.value);
        if(ccClavSeg==0){band=false;cad+="*Numero de Tarjeta (Debe ser mayor que 0)\n\n";}
        if(band!=false){
        fBtnSubmit(forma,'findTarjeta');
    }
    else 
        alert("Verifique los siguientes campos:\n\n"+cad);  

}
function fBtnEncuentraCuentaFind(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","success");
    addNewField(forma,"actionRet","catCreditCard.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraCuenta(forma){
forma.accId4e.value="";
addNewField(forma,"fieldRet","accId4e");
addNewField(forma,"axnRet","findAccount");
addNewField(forma,"actionRet","catCreditCard.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function submitUser(event, forma){
     if(obtenTecla(event)==13){
       fBtnValBuscarTarjeta(forma);
       return false;
    }
 return true;
}

function fBtnBorrarCredito(forma){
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
			forma.axn.value = 'deleteMCredito';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}
function valCampos(forma,accion,cuenta){
    cad="";
    band=true;
    if(forma.accId4e=="[object]"){
        if(fvalNumericInt(forma.accId4e)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
        var accId = parseInt(forma.accId4e.value);
        if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
    }
    if(forma.bankIdService4e.value==" "){band=false;cad+="*Banco Domiciliación (No puede ir vacío)\n\n";}
    if(forma.bankId.value==""){band=false;cad+="*Banco Receptor (No puede ir vacío)\n\n";}
    if(forma.ccBankAccOwner4e.value==""){band=false;cad+="*Titular (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccBankAccOwner4e, 'alfabetico'))
    {band=false; cad += "*Titular (Debe ser alfabético)\n\n";} }
    if(forma.ccBankAccount4e.value==""){band=false;cad+="*Cuenta Bancaria (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccBankAccount4e, 'numerico'))
    {band=false; cad += "*Cuenta Bancaria (Debe ser numerico)\n\n";} }
    if(forma.ccClavSeg4e.value==""){band=false;cad+="*Clave de Seguridad (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccClavSeg4e, 'numerico'))
    {band=false; cad += "*Clave de Seguridad (Debe ser numerico)\n\n";} }
    if(forma.ccReferenceNum4e.value==""){band=false;cad+="*Num. de Referencia (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccReferenceNum4e, 'numerico'))
    {band=false; cad += "*Num. de Referencia (Debe ser numerico)\n\n";} }
    if(forma.expirationYear4e.value==""){band=false;cad+="*Año de Vencimiento (No puede ir vacío)\n\n";}
     else{if(!isNumber(forma.expirationYear4e)){band=false;cad+="*Año de Vencimiento debe contenener 2 numeros";}}
    
   
    
    if(band==true){
        if(accion==1)
            forma.axn.value='insert.tarjeta';
        forma.accId.value=cuenta;
        if(accion==2)
            forma.axn.value='self.update';
        forma.submit();
    }else alert("Verifique los siguientes campos:\n\n"+cad);
}

function valCampos2(forma,accion,cuenta){
    cad="";
    band=true;
    if(forma.accId4e=="[object]"){
        if(fvalNumericInt(forma.accId4e)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
        var accId = parseInt(forma.accId4e.value);
        if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)\n\n";}
    }
   if(forma.bankIdService4e.value==" "){band=false;cad+="*Banco Domiciliación (No puede ir vacío)\n\n";}
   if(forma.ccBankAccOwner4e.value==""){band=false;cad+="*Titular (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccBankAccOwner4e, 'alfabetico'))
    {band=false; cad += "*Titular (Debe ser alfabético)\n\n";} }
    if(forma.ccBankAccount4e.value==""){band=false;cad+="*Cuenta Bancaria (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccBankAccount4e, 'numerico'))
    {band=false; cad += "*Cuenta Bancaria (Debe ser numerico)\n\n";} }
    if(forma.ccClavSeg4e.value==""){band=false;cad+="*Clave de Seguridad (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccClavSeg4e, 'numerico'))
    {band=false; cad += "*Clave de Seguridad (Debe ser numerico)\n\n";} }
    if(forma.ccReferenceNum4e.value==""){band=false;cad+="*Num. de Referencia (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccReferenceNum4e, 'numerico'))
    {band=false; cad += "*Num. de Referencia (Debe ser numerico)\n\n";} }
    if(forma.ccConsumptionLimit4e.value==""){band=false;cad+="*Limite de Consumo (No puede ir vacío)\n\n";}
    else{if(!fvalidarCaracter(forma.ccConsumptionLimit4e, 'flotante'))
    {band=false; cad += "*Limite de Consumo (Debe contener numero con decimal)\n\n";} }
     if(forma.ccOrigin4e.value=="-1"){band=false;cad+="*Origen de Cambio (No puede ir vacío)\n\n";}
     if(forma.bankId.value==""){band=false;cad+="*Banco Receptor (No puede ir vacío)\n\n";}
     if(forma.expirationYear.value==""){band=false;cad+="*Año de Vencimiento (No puede ir vacío)\n\n";}
     else{if(!isNumber(forma.expirationYear)){band=false;cad+="*Año de Vencimiento debe contenener 2 numeros";}}
    
    if(band==true){
        if(accion==1)
            forma.axn.value='insert.tarjeta';
        forma.accId.value=cuenta;
        if(accion==2)
            forma.axn.value='self.update';
        forma.submit();
    }else alert("Verifique los siguientes campos:\n\n"+cad);
}

function fdeshabilitaAlta(forma){
 forma.botonGuardar.disabled="false";
 forma.imgBtn.src="img/botonguardar3.gif";
 forma.imgBtn.alt="";
}

function onEnter(event, forma,control){
    band=true;
    cad="";
    forma.botonGuardar.disabled="false";
    forma.imgBtn.src="img/botonguardar3.gif";
    forma.imgBtn.alt="";
    if(obtenTecla(event)=='13'){
        forma.botonGuardar.disabled="true";
        forma.imgBtn.src="img/botonguardar1.gif";
        if(control=="accId4e" && forma.accId4e.value!=""){
                         var accId = parseInt(forma.accId4e.value);
                         if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)";}
                         if(fvalNumericInt(forma.accId4e)!=true){band=false;cad+="*Cuenta (Debe ser numérico)"};
                         if(band==true) fBtnSubmit(forma,'findAccount');
                }else{  
                        forma.botonGuardar.disabled="false";
                        forma.imgBtn.src="img/botonguardar3.gif";
                        forma.imgBtn.alt="";
                }
        if(band==false){
            forma.botonGuardar.disabled="false";
            forma.imgBtn.src="img/botonguardar3.gif";
            forma.imgBtn.alt="";
            alert("Verifique los siguientes campos:\n\n"+cad);}
        return false;
    }
    return true;
}

function fImprimir(forma){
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
    if(!bFlag){  
        alert("Seleccione uno o mas registros.");
    }else{
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printCC';
         forma.submit();	
         forma.target = '_self';
    }
}

function showMonths(monthSelected){
    var monthArray = ['Enero','Febrero','Marzo','April','Mayo','Junio','Julio','Agosto','Septiembre','Octubre','Noviembre','Diciembre'];
    if(monthSelected != null){
        var selectMonth=document.getElementById("expirationMonth4e");
        addOptions(selectMonth,monthArray,monthSelected.value);
    }
    else{
        var selectMonth=document.getElementById("expirationMonth");
        addOptions(selectMonth,monthArray);
    }
}

function addOptions(mySelect,list,beSelected){
    for(var i=0;i<list.length;i++){
        try{
            mySelect.add(new Option(list[i],i),null);
            if(beSelected!= null && i== (parseInt(beSelected)-1)){
                mySelect.options[i].selected = true;
            }
        }
        catch(e){ //IE
            mySelect.add(new Option(list[i],i));
            if(beSelected!= null && i == (parseInt(beSelected)-1)){ 
                mySelect.options[i].selected = true;
            }
        }
    }
}
function isNumber(num) {
    var patron=/^[0-9]+[0-9]+$/;
    if(num.value.match(patron)){        
        return true;
       }
    return false;  
}
