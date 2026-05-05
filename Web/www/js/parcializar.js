function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fBtnEncuentraCuentaI(forma){
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","parcializar.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function onEnter(event, forma){
    forma.accId.value=fTrim(forma.accId.value);
    forma.botonG.disabled=true;
    //forma.imgBtn.src="img/botonguardar3.gif";
    //forma.imgBtn.alt="";
    forma.btnGuardar.disabled=true;
    //forma.imgB.src="img/botonguardar3.gif";
    //forma.imgB.alt="";
    if( obtenTecla(event) =='13'){  
        if(forma.accId.value!=""){
            if(!fvalNumericInt(forma.accId))
                alert("El dato tiene que ser numérico");
            else {
                fBtnSubmit(forma,'findAccount');
                forma.botonG.disabled=false;
                forma.imgBtn.src="img/botonguardar1.gif";
                }
        }
        return false;
    }
    return true;
}
function validaCambioDatos(event, forma){
    forma.btnGuardar.disabled=true;
    forma.imgB.src="img/botonguardar3.gif";
    forma.imgB.alt="";
    if( obtenTecla(event) == '13')
        return false;
    else
        return true;
}
function fRegresaJuridico( forma , axn , cuenta ){
    forma.action='juridico.do?axn='+ axn +'&accId=' + cuenta + '&ldeptId=-1&cactId=-1' ;
    forma.axn.value='';
    forma.submit();    
}
function valCampos(forma){
    cad="";
    band=true;
    forma.accId.value = fTrim(forma.accId.value);
    forma.plazo.value = fTrim(forma.plazo.value);
    forma.porcentaje.value = fTrim(forma.porcentaje.value);
    if(!fvalNumericInt(forma.accId)){band=false;cad+="*Cuenta (Debe ser entero)\n\n";}
    if(!fvalNumericInt(forma.plazo) || forma.plazo.value =="" || forma.plazo.value=="0"){band=false;cad+="*Plazo (Debe ser entero > 0)\n\n";}
    if(!fvalidarCaracter(forma.porcentaje, "flotante") || forma.porcentaje.value==""){band=false;cad+="*Abono de Parcialidad (Debe ser númerico)\n\n";}
    if(band==true)fBtnGeneraPagos(forma)
    else alert("Verifique el campo:\n\n"+cad);
}

function fBtnGeneraPagos(forma){
forma.axn.value='generaPagos';
forma.submit();
}

function fBtnGuardar(forma,mensajeParcialidad){
    var aux = 0;
    if(forma.porcentaje.value==0)
        aux = 1;
    if(mensajeParcialidad == "OK"){
        var cantidad=0.00;
        var cadena="";
        cad="";
        band=true;
        for(var i = aux; i <= forma.plazo.value; i++){
            cadena="cantidad"+i;
            if(fvalidarCaracter(document.getElementById(cadena),'flotante')!=true){band=false;cad+="*Cantidad "+i+" (Debe ser numerico)\n\n";}
            if(document.getElementById(cadena).value==""){band=false;cad+="*Cantidad "+i+" (No debe ser vacio)\n\n";}
            cadena="";
        }
        if(band==true){
            for(var i = aux; i <= forma.plazo.value; i++){
                cadena="cantidad"+i;
                cantidad+= parseFloat(document.getElementById(cadena).value);
                cadena="";
            }
                    var aut = confirm("La cuenta ya esta parcializada, ¿Desea generarle otra parcialidad? ");
                    if(aut){	
                            var aut = confirm("Desea generar las parcialidades por un total de $"+ Math.round(cantidad*100)/100);		
                                    if(aut)
                                    {
                                            forma.btnGuardar.disabled=true;
                                            forma.imgB.src="img/botonguardar3.gif";
                                            forma.imgB.alt="";
                                            fOpenWindow();
                                            forma.target = '_detail';
                                            forma.axn.value='integraParcialidad';
                                            forma.submit();	
                                            forma.target = '_self';
                                            return true;
                                    }
                    }
            }
            else alert("Verifique los siguientes campos:\n\n"+cad);
    
    
    }
    else{
            var cantidad=0.00;
            var cadena="";
            cad="";
            band=true;
    
        for(var i = aux; i <= forma.plazo.value; i++){
            cadena="cantidad"+i;
            if(fvalidarCaracter(document.getElementById(cadena),'flotante')!=true){band=false;cad+="*Cantidad "+i+" (Debe ser numerico)\n\n";}
            if(document.getElementById(cadena).value==""){band=false;cad+="*Cantidad "+i+" (No debe ser vacio)\n\n";}
            cadena="";
        }
        if(band==true){
            for(var i = aux; i <= forma.plazo.value; i++){
                cadena="cantidad"+i;
                cantidad+= parseFloat(document.getElementById(cadena).value);
                cadena="";
            }
            var aut = confirm("Desea generar las parcialidades por un total de $"+ Math.round(cantidad*100)/100);		
                if(aut)
                {
                                    forma.btnGuardar.disabled=true;
                                    forma.imgB.src="img/botonguardar3.gif";
                                    forma.imgB.alt="";
                    fOpenWindow();
                    forma.target = '_detail';
                    forma.axn.value='integraParcialidad';
                    forma.submit();	
                    forma.target = '_self';
                    return true;
                }
            }
            else alert("Verifique los siguientes campos:\n\n"+cad);
    }
    return false;
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=800,height=600');
	return vent;
}