function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fvalidaCamposInsert(forma){
    return true;
}
//FUNCION PARA VALIDAR FECHA NO MENOR A 10 DIAS
function fvalidaFecha (){
}
//FUNCION PARA NO ACEPTAR CARACTERES ESPECIALES
function fvalidarCaracter(text, tipo) {
    var cValido=true;
    var cad="";
	var numpunto=0;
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
        if(tipo=='flotante'){
            if(!eval(varpunto)){
                numpunto++;
                if(numpunto>1)
                    band=true;
            }
            if(eval(var1) && eval(varpunto))
                band=true
            if(i+1 == text.value.length){
                if(text.value.charAt(i)=='.')
                    band=true;
            }
        }		
        //Aqui entra si el dato es invalido    
        if(band){
            cValido=false;
        }

    }
    //Aqui despliega los caracteres invalidos en el dato que se intento capturar
    if(!cValido){
        //alert("Este campo no permite caracteres especiales\n\nPor Ejemplo: "+cad+"\n\nEn su dato : "+text.value);
        return false;
    }
    return true;
}

function fsetTipoCobro(forma,valor){
    forma.tipoCobro.value=valor;
    fVistaVacia(forma);
}

function fgetTipoCobro(forma){
    return forma.TipoCobro.value;
}

function fBtnCancelar( forma ){
    forma.action='inicio.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentra(forma){
    forma.accId.value="";
    forma.folId.value="";
    forma.tipoId.value="";
    if(forma.tipoCobro.value=="cuenta")
        fBtnEncuentraCuenta(forma)
    else if(forma.tipoCobro.value=="folio")
        fBtnEncuentraFolio(forma)
}

function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findAccount");
    addNewField(forma,"actionRet","cobros.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraFolio(forma){
    addNewField(forma,"fieldRet","folId");
    addNewField(forma,"axnRet","findFolio");
    addNewField(forma,"actionRet","cobros.do");
    forma.action='folLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnPopUp( forma ){
    forma.focusPago.value = "false" ;
    fOpenWinDialog( forma );
    forma.target = '_detail';
    forma.axn.value = 'payType';
    forma.submit();
    forma.target = '_self';
}

function fBtnPopUpCalculator( forma ){
    if( forma.tipoCobro.value == 'cuenta' ){
        fOpenWinCalculator( forma );
        forma.target = '_detail';
        forma.axn.value = 'calculatorView';
        forma.submit();
        forma.target = '_self';
    }
}

function fBtnPopUpPagosMultiples( forma ){
    if( forma.tipoCobro.value == 'cuenta' ){
        fOpenWinCalculatorPM( forma );
        forma.target = '_detail';
        forma.axn.value = 'multiplePaymentsView';
        forma.submit();
        forma.target = '_self';
    }
}

function fCalculatorPagosMultiples( forma ){
    forma.axn.value = 'multiplePaymentsView';
    forma.submit();
    forma.target = '_self';
}

function fEliminaPagosMultiples( forma ){
    forma.sumaElimina.value = "true";
    fCalculatorPagosMultiples(forma);
}

function fReCalculatorPagosMultiples( forma ){
    if(msg.style.visibility != "hidden"){
        window.event.keyCode = 36;
        return true;
    }
    forma.sumaReset.value = "true";
    forma.accId4suma.value= "";
    fCalculatorPagosMultiples(forma);                 
}

function fDoMultiplePayments( event, forma ){
    if(fvalidaCamposAntesPagarPM(event, forma) && fValidaCeros(forma)){
        //fDisabledcbLimpieza(forma);
        window.name = 'popup';
        forma.target = 'popup';
        forma.axn.value = 'doMultiplePayments';
        forma.submit();
        //alert("submit");
        forma.btnPagar.disabled=true;
        /*forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
        forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');*/
    }
}

function fCalculator( forma ){
    forma.axn.value = 'calculatorView';
    forma.submit();
    forma.target = '_self';
}

function fReCalculator( forma ){
    forma.sumaReset.value = "true";
    forma.accId4suma.value= "";
    forma.axn.value = 'calculatorView';
    forma.submit();
    forma.target = '_self';
}

function fGoToInspections( forma ){
    var cuenta = fTrim(document.getElementById('valorId').innerHTML);
    if((forma.tipoCobro.value=="cuenta") && (cuenta != "")){
        var aut = confirm("Desea dar de Alta una Inspección.");
        if(aut){
            forma.action='inspections.do?axn=findAccount&accId=' + cuenta + "&source=cobros.do" ;
            forma.axn.value='';
            forma.submit();
        }
    }
}

function fGoToRePrint( forma ){
    var id = fTrim(document.getElementById('valorId').innerHTML);
    if(id != ""){
        var aut = confirm("Desea Reimprimir un ticket.");
        if(aut){ //AKI ARREGLO PARA EL FOLIO
            forma.focusPago.value = "false" ;
            fOpenWinTicket();
            forma.target = '_detail';
            forma.axn.value='toRePrint';
            forma.submit();
            forma.target = '_self';
        }
    }
}

function fOpenWinDialog( forma ){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var x = "";
        if( forma.periodoPago.value=='ULTIMO' || forma.periodoPago.value=='FOLIO' )
            x = document.getElementById("totResult").innerHTML;
        else
            x = document.getElementById("totResult2").innerHTML;
        var w=0;  
        var h=515;  
        
        if(x.length > 12)
            w = 460;
        else
            w = 600;
     
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
        //window.showModalDialog("cobros.do?axn=payType","name","dialogWidth:600px;dialogHeight:400px");
	return vent;
}


function fOpenWinCalculator( forma ){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var w=600;  
        var h=365;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,toolbar=no,width=" + w + ",height=" + h); 
	return vent;
}

function fOpenWinCalculatorPM( forma ){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var w=970;  
        var h=500;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,toolbar=no,width=" + w + ",height=" + h); 
	return vent;
}

function fBtnSaldosActuales(forma){
    forma.tipoId.value = forma.accId.value;
    forma.axn.value = 'currentView';
    forma.submit();
    forma.target = '_self';
}

function fBtnSaldosAnteriores(forma){
    forma.tipoId.value = forma.accId.value;
    forma.axn.value = 'findAccount';
    forma.submit();
    forma.target = '_self';
}

var total = 0;
var total2 =0;

function fsuma(isChecked, forma){
    total = 0;
    var subS = "" + document.getElementById("subS").innerHTML ;
    var ivaS = "" + document.getElementById("ivaS").innerHTML ;
    var totS = "" + document.getElementById("totS").innerHTML ;
    subS = subS.replace(/,/,''); subS = subS.replace(/,/,'');
    ivaS = ivaS.replace(/,/,''); ivaS = ivaS.replace(/,/,'');
    totS = totS.replace(/,/,''); totS = totS.replace(/,/,'');
    subS = parseFloat( subS );
    ivaS = parseFloat( ivaS );
    totS = parseFloat( totS );
    var subL = 0;
    var ivaL = 0;
    var totL = 0;
    //forma.cobroLimpieza.value = false;
    if(isChecked) {
        subL = document.getElementById("subL").innerHTML.replace(/,/,''); subL = subL.replace(/,/,'');
        ivaL = document.getElementById("ivaL").innerHTML.replace(/,/,''); ivaL = ivaL.replace(/,/,''); 
        totL = document.getElementById("totL").innerHTML.replace(/,/,''); totL = totL.replace(/,/,'');
        subL = parseFloat( subL );
        ivaL = parseFloat( ivaL );
        totL = parseFloat( totL );
        //forma.cobroLimpieza.value = true;
    }
    document.getElementById("subF").innerHTML = fFormatoCantidad( subS + subL );
    document.getElementById("ivaF").innerHTML = fFormatoCantidad( ivaS + ivaL );
    total = totS + totL;
    document.getElementById("totF").innerHTML = fFormatoCantidad( total );
    var totalFinal = "$" + fFormatoCantidad( total );
    document.getElementById("totResult").innerHTML = totalFinal;
    forma.totalPagar.value = total;
    forma.tipoId.focus();
}

function fsuma2(isChecked, forma){
    total2 = 0;
    var subS2 = "" + document.getElementById("subS2").innerHTML ;
    var ivaS2 = "" + document.getElementById("ivaS2").innerHTML ;
    var totS2 = "" + document.getElementById("totS2").innerHTML ;
    subS2 = subS2.replace(/,/,''); subS2 = subS2.replace(/,/,'');
    ivaS2 = ivaS2.replace(/,/,''); ivaS2 = ivaS2.replace(/,/,'');
    totS2 = totS2.replace(/,/,''); totS2 = totS2.replace(/,/,'');
    subS2 = parseFloat( subS2 );
    ivaS2 = parseFloat( ivaS2 );
    totS2 = parseFloat( totS2 );
    var subL2 = 0;
    var ivaL2 = 0;
    var totL2 = 0;
    //forma.cobroLimpieza.value = false;
    if(isChecked){ 
        subL2 = document.getElementById("subL2").innerHTML.replace(/,/,''); subL2 = subL2.replace(/,/,'');
        ivaL2 = document.getElementById("ivaL2").innerHTML.replace(/,/,''); ivaL2 = ivaL2.replace(/,/,''); 
        totL2 = document.getElementById("totL2").innerHTML.replace(/,/,''); totL2 = totL2.replace(/,/,'');
        subL2 = parseFloat( subL2 );
        ivaL2 = parseFloat( ivaL2 );
        totL2 = parseFloat( totL2 );
        //forma.cobroLimpieza.value = true;
    }
    document.getElementById("subF2").innerHTML = fFormatoCantidad( subS2 + subL2 );
    document.getElementById("ivaF2").innerHTML = fFormatoCantidad( ivaS2 + ivaL2 );
    total2 = totS2 + totL2;
    document.getElementById("totF2").innerHTML = fFormatoCantidad( total2 );
    var totalFinal = "$" + fFormatoCantidad( total2 );
    document.getElementById("totResult2").innerHTML = totalFinal;
    forma.totalPagar2.value = total2;
    forma.tipoId.focus();
}

function fsumaPago(forma){
        
        forma.efectivo.disabled=false;
        forma.efectivo.className="input";
        forma.montoEfectivo.value=0;
        forma.montoTarjeta.value=0;
        forma.montoCheque.value=0;
        
        var bandDesabilita = false;
        var e = 0;
        var t = 0;
        var c = 0;
        var a = 0;
        
	if(!isNaN(forma.efectivo.value) && forma.efectivo.value!="")
		e = parseFloat(forma.efectivo.value);
	if(!isNaN(parseFloat(forma.tarjeta.value)))	
		t = parseFloat(forma.tarjeta.value);
	if(!isNaN(parseFloat(forma.cheque.value)))	
		c = parseFloat(forma.cheque.value);
	if(!isNaN(parseFloat(forma.abono.value)))	
		a = parseFloat(forma.abono.value);
                
        if( (e+t+c) == parseFloat(0) || (e+t+c) > parseFloat(999999999.90)){
            return false;
        }
	var camb = "";
        var saldo = parseFloat(forma.totalPagar.value) + a;
	if((e+t+c)<saldo.toFixed(2)){
		//MENSAJE FONDOS INSUFICIENTES
		(document.getElementById("camb").innerHTML) = "Usted Debe: ";
		(document.getElementById("camb").innerHTML) =fFormatoCantidad(  Math.round((  (saldo-(e+t+c)) )*100)/100  ); 
		camb = "Usted Debe: "+ document.getElementById("camb").innerHTML;
		if( ((e+t+c)<a) || ( a > 0 ) ){
			bandDesabilita = true;
		}	
	}	
	else{
		//MENSAJE CAMBIO
                if( (t+c) > saldo){
                    e = 0;
                    forma.efectivo.value="";
                    forma.efectivo.disabled=true;
                    forma.efectivo.className="inputDis";
                    forma.abono.value="";
                    forma.abono.disabled=true;
                }
                else{
                    forma.efectivo.disabled=false;
                    forma.efectivo.className="input";
                    forma.abono.disabled=false;
                    forma.abono.className="input";
                    //forma.abono.value="";
                }
		(document.getElementById("camb").innerHTML) = fFormatoCantidad(  Math.round((  (e+t+c)-saldo )*100)/100  );
		if( parseFloat(document.getElementById("camb").innerHTML) <= e )
                    camb = "Su Cambio es: "+ document.getElementById("camb").innerHTML;
                else{
                    forma.abono.value = document.getElementById("camb").innerHTML ;
                    camb = "Su Abono es: "+ document.getElementById("camb").innerHTML;
                }
	}
        forma.montoCheque.value= c;
        forma.montoTarjeta.value= t;
        if( e > saldo || ( ( (t+c)<saldo ) && ( (t+c+e) > saldo ) ) )
            forma.montoEfectivo.value = parseFloat (saldo) - ( parseFloat (c) + parseFloat (t) ) ;
        else
            forma.montoEfectivo.value = e;
        //alert("EFECTIVO : " + forma.montoEfectivo.value + "\n\nTARJETA : "+forma.montoTarjeta.value+"\n\nCheque: "+forma.montoCheque.value);
        
        (document.getElementById("camb").innerHTML) = camb;
        forma.btnPagar.disabled=false;
        //forma.imgPagar.src = forma.imgPagar.src.replace(/3.gif/,'1.gif');
        forma.abono.disabled=true;
        forma.abono.className="inputDis";
        if( e > saldo || ( ( (t+c)<saldo ) && ( (t+c+e) > saldo ) ) ){
            forma.abono.disabled=false;
            forma.abono.className="input";
        }
        
        if(forma.tipoCobro.value=="folio" ){
            forma.abono.disabled=true;
            forma.abono.className="inputDis"; 
            if( forma.abono.value != "") {
                bandDesabilita = true;
                ALERTAGENERAL("Es imposible Abonar a un Folio\n\nFavor de Ingresar una cantidad exacta");
            }
            if( ( (e+t+c) < saldo  ) && forma.pagoParcial.value != 'TRUE'){  //Se Agregó bandera de pago Parcial
                bandDesabilita = true;
                ALERTAGENERAL("El Pago a un Folio debe ser por la cantidad completa");
            }
        }
        
        if( saldo == 0 && ( ( parseFloat( forma.montoCheque.value ) +  parseFloat( forma.montoTarjeta.value ) + parseFloat( forma.montoEfectivo.value ) ) == 0 )  ){
            bandDesabilita = true;
        }
        if(forma.tipoCobro.value=="cuenta" ){
            if((forma.pagoParcial.value == "FALSE") && (forma.periodoPago.value == "ACTUAL") &&  (( parseFloat( forma.montoCheque.value ) +  parseFloat( forma.montoTarjeta.value ) + parseFloat( forma.montoEfectivo.value ) ) < parseFloat( forma.minimoPagar.value ) )){
                bandDesabilita = true;
                ALERTAGENERAL("Imposible realizar el Pago\n\nDebe ingresar un monto mayor a $" + forma.minimoPagar.value);
            }
            else if((forma.pagoParcial.value == "FALSE") && (forma.periodoPago.value == "ULTIMO") &&  (( parseFloat( forma.montoCheque.value ) +  parseFloat( forma.montoTarjeta.value ) + parseFloat( forma.montoEfectivo.value ) ) < parseFloat( forma.totalPagar.value ) )){
                bandDesabilita = true;
                ALERTAGENERAL("Imposible realizar el Pago\n\nDebe ingresar el monto total del Adeudo");
            }
        }
        if(forma.aplazoVencido.value=="SI" ){
            //alert("aplazo vencido")
            if( ( parseFloat( forma.montoCheque.value ) +  parseFloat( forma.montoTarjeta.value ) + parseFloat( forma.montoEfectivo.value ) ) < parseFloat( forma.totalPagar.value ) ){
                bandDesabilita = true;
                ALERTAGENERAL("Imposible realizar el Pago\n\nSe ha identificado un aplazamiento de pago vencido.\n\nDebe ingresar el monto total del Adeudo");
            }
        }
        if(bandDesabilita){
            forma.btnPagar.disabled=true;
            /*forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
            forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');*/
        }
}

function fLoad( ){
    document.onkeydown = function(){ return hotkeyCobros( event, document.forms[0] ); } ;
    if(document.forms[0].axn.value == "")
        return false;
    document.forms[0].tipoId.value="";
    document.forms[0].tipoId.focus();
}

function fLoadOthers( ){
    document.onkeydown = function(event){ return hotkeyCobros( event, document.forms[0] ); } ;
    if(document.forms[0].axn.value == "")
        return false;
    document.forms[0].tipoId.value="";
    document.forms[0].tipoId.focus();
}

function fLoadTipoPago( forma ){
    forma.efectivo.focus();
}

function fLoadCalculadoraCuenta( forma ){
    forma.accId4suma.focus();
}

function fvalidaCampos(event, forma){
    if( obtenTecla(event) =='13'){
        if(forma.efectivo.value=="" && forma.tarjeta.value=="" && forma.cheque.value=="")
            return false;
        
        var cad="";
        var band=true;
        //if( !validaDecimales(forma.abono) && forma.abono.value!=""){band=false; cad += "*Abono ( No puede tener más de 2 decimales) \n\n";}
        if( !validaDecimales(forma.efectivo) && forma.efectivo.value!=""){band=false; cad += "*Efectivo ( No puede tener más de 2 decimales) \n\n";}
        if( !validaDecimales(forma.tarjeta) && forma.tarjeta.value!=""){band=false; cad += "*Tarjeta ( No puede tener más de 2 decimales) \n\n";}
        if( !validaDecimales(forma.cheque) && forma.cheque.value!=""){band=false; cad += "*Cheque ( No puede tener más de 2 decimales) \n\n";}
        if( !fvalidarCaracter(forma.efectivo, 'flotante') ) {band=false; cad += "*Efectivo (Debe ser numérico)\n\n";}
        if( !fvalidarCaracter(forma.tarjeta, 'flotante') ){band=false;  cad += "*Tarjeta (Debe ser numérico)\n\n";}
        if( !fvalidarCaracter(forma.cheque, 'flotante') ){band=false; cad += "*Cheque (Debe ser numérico)\n\n";}
        if( !fvalidarCaracter(forma.abono, 'flotante') ){band=false; cad += "*Abono (Debe ser numérico)\n\n";}
        if( !fvalidarCaracter(forma.operationNumber, 'flotante') ){band=false; cad += "*Número de operación (Debe ser numérico)\n\n";}
        if( !fvalidarCaracter(forma.payingAccount, 'flotante') ){band=false; cad += "*Cuenta Ordenante (Debe ser numérico)\n\n";}
        if(!band){
            fResetCambio( event, forma );
            ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
            return false;
        }
        
        cad="";
        if( forma.tarjeta.value!="" && ( forma.voucher.value=="" || !fvalidarCaracter(forma.voucher, 'numerico') ) ) {
            band=false;  
            cad += "*N° Voucher (Debe ser numérico)\n\n";
        }
        if( forma.cheque.value!="" && ( forma.ccheques.value=="" || !fvalidarCaracter(forma.ccheques, 'numerico') ) ){
            band=false;  
            cad += "*N° Cta de Cheques (Debe ser numérico)\n\n";
        }
        if(!band){
            ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
            fResetCambio( event, forma );
            return false;
        }
        else
            fsumaPago(forma);
            return false;
    }
    return true;
}

function fvalidaCamposAntesPagar(event, forma){
    if(forma.efectivo.value=="" && forma.tarjeta.value=="" && forma.cheque.value=="")
        return false;
    
    var cad="";
    var band=true;
    if( !fvalidarCaracter(forma.efectivo, 'flotante') ) {band=false; cad += "*Efectivo (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.tarjeta, 'flotante') ){band=false;  cad += "*Tarjeta (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.cheque, 'flotante') ){band=false; cad += "*Cheque (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.abono, 'flotante') ){band=false; cad += "*Abono (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.operationNumber, 'flotante') ){band=false; cad += "*Número de operación (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.payingAccount, 'flotante') ){band=false; cad += "*Cuenta Ordenante (Debe ser numérico)\n\n";}
    if(!band){
        fResetCambio( event, forma );
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    
    cad="";
    if( forma.tarjeta.value!="" && ( forma.voucher.value=="" || !fvalidarCaracter(forma.voucher, 'numerico') ) ) {
        band=false;  
        cad += "*N° Voucher (Debe ser numérico)\n\n";
    }
    if( forma.cheque.value!="" && ( forma.ccheques.value=="" || !fvalidarCaracter(forma.ccheques, 'numerico') ) ){
        band=false;  
        cad += "*N° Cta de Cheques (Debe ser numérico)\n\n";
    }
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        fResetCambio( event, forma );
        return false;
    }
    else
        return true;
}
function fCalculaDias(forma){

    var sFechaVenc = forma.fecha.value;
    var dia = sFechaVenc.substr(6,4);
    var mes = sFechaVenc.substr(3,2);
    mes = (mes*1)-1;
    var anio = sFechaVenc.substr(0,2);
    var fechaFormulario = new Date(dia,mes,anio); 
    var fechaActual = new Date();
    
    var fechaVenc = new Date(dia,mes,anio); 
    dia = fechaVenc.getDate();      //obtenemos dia vencimiento
    mes = fechaVenc.getMonth()+1;   //obtenemos mes vencimiento
    anio = fechaVenc.getFullYear(); 
    
    var fechaFin    = new Date();
    
    var dia2 = fechaFin.getDate();      //obtenemos dia vencimiento
   var mes2 = fechaFin.getMonth()+1;   //obtenemos mes vencimiento
   var anio2 = fechaFin.getFullYear();     //obtenemos el a?o vencimiento
  
    var diff = fechaFin.getTime() - fechaVenc.getTime();  
     var dias = Math.trunc(diff/(10000 * 60 * 60 * 24));
  // alert ("dias"+dias);
   if(dias>10)
   {
      ALERTAGENERAL ("La fecha de pago no debe ser mayor a 30 días");
      forma.fecha.value="";
   }
   //aqui se valida que no permita ingresar fecha posterior a la de hoy
   if (fechaFormulario > fechaActual) {
        ALERTAGENERAL ("La fecha de pago no puede ser mayor a la fecha actual");
        forma.fecha.value="";
    }
}
function fResetCambio( event, forma ){
    switch ( obtenTecla(event) ){
        case 9  :  
        case 65 :  
        case 80 :  return true; break;
    }
    if(msg.style.visibility != "hidden"){
        //window.event.keyCode = 36;
        return true;
    }    
    //Reseteo el Resultado y Desabilito el Boton de Pagar
    (document.getElementById("camb").innerHTML) = "";
    forma.abono.disabled=true;
    forma.abono.className="inputDis";
    forma.abono.value="";
    forma.btnPagar.disabled=true;
    /*forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
    forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');*/
}

function fResetAbono( event, forma ){
    switch ( obtenTecla(event) ){
        case 9  :  
        case 65 :  
        case 80 :  return true; break;
    }
    //Reseteo el Resultado y Desabilito el Boton de Pagar
    forma.btnPagar.disabled=true;
    /*forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
    forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');*/
}

function totpagar(forma){
    (document.getElementById("totF").innerHTML) = forma.totalPagar.value;
}

function fHabilitaT(event, forma){
        var band=false;
        if( obtenTecla(event) !='13'){
            forma.abono.value = "";
            forma.abono.className="inputDis";
            forma.abono.disabled=true;
        }
        for(var i=0;i<forma.tarjeta.value.length;i++){
            if(forma.tarjeta.value.charAt(i)==" ")
		band=true;
        }		

	if(band==true || forma.tarjeta.value==""){
                forma.efectivo.disabled=false;
		forma.efectivo.className="input";
		forma.voucher.disabled=true;
		forma.voucher.className="inputDis";
		forma.voucher.value="";
		forma.bankIdTarjeta.disabled=true;
		forma.bankIdTarjeta.className="inputDis";
	}
	else{
		forma.voucher.disabled=false;
		forma.voucher.className="input";
		forma.bankIdTarjeta.disabled=false;
		forma.bankIdTarjeta.className="input";
	}
}
function fHabilitaC(event, forma){
        var band=false;
        if( obtenTecla(event) !='13'){
            forma.abono.value = "";
            forma.abono.className="inputDis";
            forma.abono.disabled=true;
        }
        for(var i=0;i<forma.cheque.value.length;i++){
            if(forma.cheque.value.charAt(i)==" ")
		band=true;
        }		
	if(band==true || forma.cheque.value==""){
                forma.efectivo.disabled=false;
		forma.efectivo.className="input";
		forma.ccheques.disabled=true;
		forma.ccheques.className="inputDis";
		forma.ccheques.value="";
		forma.bankIdCheque.disabled=true;
		forma.bankIdCheque.className="inputDis";
	}
	else{
		forma.ccheques.disabled=false;
		forma.ccheques.className="input";
		forma.bankIdCheque.disabled=false;
		forma.bankIdCheque.className="input";
	}	
}

function fBtnValidaSaldarCuenta(event, forma){
    if(!fvalidaCamposAntesPagar(event, forma))
        return false;
        
    var E = parseFloat(forma.montoEfectivo.value);
    var C = parseFloat(forma.montoCheque.value); 
    var T = parseFloat(forma.montoTarjeta.value);
    
    var pagoE = 0;
    var pagoC = 0; 
    var pagoT = 0;
    
    if(!isNaN(parseFloat(forma.efectivo.value)))
        pagoE = parseFloat( forma.efectivo.value );
    if(!isNaN(parseFloat(forma.tarjeta.value)))
        pagoC = parseFloat( forma.tarjeta.value );
    if(!isNaN(parseFloat(forma.cheque.value)))
        pagoT = parseFloat( forma.cheque.value );
    
    forma.abono.value = forma.abono.value.replace(/,/,''); 
    forma.abono.value = forma.abono.value.replace(/,/,'');
    
    forma.amount.value = parseFloat(E)+parseFloat(C)+parseFloat(T);
    forma.montoTotal.value = pagoE + pagoC + pagoT;
    
        
    if(parseFloat(forma.amount.value) > parseFloat(forma.totalPagar.value))
        forma.amount.value = forma.totalPagar.value;
    
    if(forma.abono.value!=""){
        forma.amount.value = parseFloat(forma.amount.value) + parseFloat(forma.abono.value);
    }
    
    forma.btnPagar.disabled=true;
    /*forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
    forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');*/
    if(forma.accId.value!="")
        SaldarCuenta(forma);
    else
        SaldarFolio(forma);
}

function SaldarCuenta(forma){
    window.name = 'popup';
    forma.target = window.opener.name;
    muestraMsgTP(); 
    fDoGet( 'cobros.do?axn=registrarPago&acc_Id=' + forma.accId.value + '&amount=' + forma.amount.value + 
            '&periodoPago=' + forma.periodoPago.value + 
            '&montoEfectivo=' + forma.montoEfectivo.value + '&montoTarjeta=' + forma.montoTarjeta.value + 
            '&voucher=' + forma.voucher.value + '&bankIdTarjeta=' + forma.bankIdTarjeta.value + 
            '&montoCheque=' + forma.montoCheque.value + '&ccheques=' + forma.ccheques.value + 
            '&bankIdCheque=' + forma.bankIdCheque.value + '&montoTotal=' + forma.montoTotal.value +
            '&efectivo=' + forma.efectivo.value + '&tarjeta=' + forma.tarjeta.value + '&cheque' + forma.cheque.value +
            '&storeId=' + forma.storeId.value +  '&fecha=' + forma.fecha.value + '&operationNumber=' + forma.operationNumber.value +  '&payingAccount=' + forma.payingAccount.value +  '&payTypeId=' + forma.payTypeId.value); // FIXME Enviar a servidor
    muestraMsgPopUp();
}

function SaldarFolio(forma){
    window.name = 'popup';
    forma.target = window.opener.name;
    muestraMsgTP();
    fDoGet( 'cobros.do?axn=registrarPagoFolio&folId=' + forma.folId.value + '&amount=' + forma.amount.value +  
            '&montoEfectivo=' + forma.montoEfectivo.value + '&montoTarjeta=' + forma.montoTarjeta.value + 
            '&voucher=' + forma.voucher.value + '&bankIdTarjeta=' + forma.bankIdTarjeta.value + 
            '&montoCheque=' + forma.montoCheque.value + '&ccheques=' + forma.ccheques.value + 
            '&bankIdCheque=' + forma.bankIdCheque.value + '&montoTotal=' + forma.montoTotal.value +
            '&efectivo=' + forma.efectivo.value + '&tarjeta=' + forma.tarjeta.value + '&cheque' + forma.cheque.value +
            '&storeId=' + forma.storeId.value + '&fecha=' + forma.fecha.value + '&operationNumber=' + forma.operationNumber.value +  '&payingAccount=' + forma.payingAccount.value +  '&payTypeId=' + forma.payTypeId.value); // FIXME Enviar a servidor
    muestraMsgPopUp();
}


function fOnEnter( event, forma ){
    if( obtenTecla(event) =='13'){
        var band = true; 
        if( forma.tipoId.value=="" ){
            //window.event.keyCode = 17; 
            return false;
        }
          
        if( !fvalidarCaracter(forma.tipoId,"numerico") ){
            band = false;
            ALERTAGENERAL("El dato tiene que ser numérico");
        }  
        if(forma.tipoId.value.length > 10){
            if(!fCodBarToAccount(forma.tipoId))
                band=false;
        }
        if(band) {
                forma.accId.value=forma.tipoId.value;
                forma.folId.value=forma.tipoId.value;
                forma.focusPago.value="false";
                forma.tipoId.disabled=true;
                if(forma.tipoCobro.value=="cuenta"){
                    fBtnSubmit(forma,'findAccount');
                }
                else if (forma.tipoCobro.value=="folio"){
                    fBtnSubmit(forma,'findFolio'); 
                } 
                //alert("KO")
                return false;
        }
        else if(!band){
            fVistaVacia(forma);
            return false;
        }
    }
    return true;
}

function fBtnCalculadoraCuenta(forma ){
    if( !fvalidarCaracter(forma.accId4suma,"numerico") ){
        ALERTAGENERAL("El dato tiene que ser numérico");
        return false;
    }
    if(forma.accId4suma.value.length > 10){
        if(!fCodBarToAccount(forma.accId4suma))
            return false;
    }
    fCalculator( forma );
    return false;
}

function fOnEnterCalculadoraCuenta(event, forma ){
    if( obtenTecla(event)=='13'){
        if( !fvalidarCaracter(forma.accId4suma,"numerico") ){
            ALERTAGENERAL("El dato tiene que ser numérico");
            return false;
        }
        if(forma.accId4suma.value.length > 10){
            if(!fCodBarToAccount(forma.accId4suma))
                return false;
        }
        fCalculator( forma );
        return false;
    }
    return true;
}

function fOnEnterPagosMultiples( event, forma ){
    if( obtenTecla(event)=='13'){
        var band = true;
        if( !fvalidarCaracter(forma.accId4suma,"numerico") || forma.accId4suma.value == "" ){
            band = false;
        }
        if(forma.accId4suma.value.length > 10){
            if(!fCodBarToAccount(forma.accId4suma))
                band=false;
        }
        if( !band ){
            ALERTAGENERAL("El dato tiene que ser numérico");
            return false;
        }
        fCalculatorPagosMultiples( forma );
        return false;
    }
    return true;
}

function fBtnPagosMultiples(forma ){
    if(msg.style.visibility != "hidden"){
        window.event.keyCode = 36;
        return true;
    }    
    
    var band = true;
    if( !fvalidarCaracter(forma.accId4suma,"numerico") || forma.accId4suma.value == "" ){
        band = false;
    }
    if( !band ){
        ALERTAGENERAL("El dato tiene que ser numérico");
        return false;
    }
    fCalculatorPagosMultiples( forma );
    return false;
}

function fVistaVacia(forma){
    forma.accId.value= 0;
    forma.axn.value = 'viewCashDeskEmpty';
    forma.submit();
}

function fCodBarToAccount( barCode ){
    if(fValidaCodigoBarras( barCode ) == 0){
        ALERTAGENERAL("Código de Barras Inválido");
        return false;
    }
    else{
        barCode.value = barCode.value.substring(4, 11);
        return true;
    }
}

function fValidaCodigoBarras( barCode ) {
        if (barCode.value.length != 22)
            return 0;
        var i = 0;
        var digito = 0;
        var acum = 0;
        while (i < 21) {
            digito = parseInt( barCode.value.charAt(i++) );
            acum = acum + digito * 1;
            digito = parseInt( barCode.value.charAt(i++) );
            acum = acum + digito * 3;
            digito = parseInt( barCode.value.charAt(i++) );
            acum = acum + digito * 7;
        }
        acum = (acum % 9) + 1;
        if (acum == parseInt( barCode.value.charAt(21) ))
            return 1;
        else
            return 0;
}

function hotkeyRePrint(eventname, forma, numTickets)
{
    switch ( eventname.keyCode ){
        case 27 :   var vent = window.opener;                   //Tecla ESC     Cerrar la ventana de pago
                    vent.document.forms[0].focusPago.value = "true" ;
                    vent.document.forms[0].tipoId.focus();
                    window.close();
                    break;
        case 40 :   if( numTickets > 1 ){                        //Tecla Abajo   Seleccionar Ticket
                        var band = false;
                        for(var i=0; i<numTickets; i++){
                            if(document.forms[0].cbId[i].checked == true)
                                band = true;
                        }
                        if(!band){
                            document.forms[0].cbId[0].checked = true;
                            document.forms[0].cbId[0].focus();
                            fStringLlave(document.forms[0].cbId[0].value);
                            eventname.keyCode = 36; 
                        }
                    }
                    if( numTickets == 1 ){                        
                        document.forms[0].cbId.checked = true;
                        document.forms[0].cbId.focus();
                        fStringLlave(document.forms[0].cbId[0].value);
                    }
                    break;
        case 9  :   if( numTickets > 1 ){                        //Tecla Tab     Seleccionar Ticket
                        document.forms[0].cbId[0].checked = true;
                        document.forms[0].cbId[0].focus();
                        fStringLlave(document.forms[0].cbId[0].value);
                        eventname.keyCode = 36; 
                    }
                    if( numTickets == 1 ){                       
                        document.forms[0].cbId.checked = true;
                        document.forms[0].cbId.focus();
                        fStringLlave(document.forms[0].cbId[0].value);
                    }
                    break;
    }
}

function hotkeyTipoPago(eventname, forma)
{
    var band = true;
    switch ( obtenTecla(eventname) ){
        case 27 :   var vent = window.opener;                   //Tecla ESC     Cerrar la ventana de pago
                    vent.document.forms[0].focusPago.value = "true" ;
                    vent.document.forms[0].tipoId.focus();
                    window.close();
                    break;
        case 80 :   if( forma.btnPagar.disabled==false ){       //Tecla P       Realizar el Pago
                        //eventname.keyCode = 36; 
                        fBtnValidaSaldarCuenta(eventname, forma);
                    }
                    band = false;
                    break;
        case 65  :  if(forma.abono.disabled==false){            //Tecla A       Agregar abono
                        forma.abono.focus();
                    }
                    //window.event.keyCode = 36; 
                    band = false;
                    break;
    }
    if(!band)
        return false;
    else
        return true;
}

function hotkeyCobros(event, forma)
{
    //if(forma.tipoId.focus());
    if(forma.tipoId.focus() == true)
        ALERTAGENERAL("ok");
    var band = true;
    switch ( obtenTecla(event) ){
        case 27 :   //window.event.keyCode = 36;                  //Tecla ESC     Limpiar Pantalla
                    band = false;
                    fVistaVacia(forma); 
                    break;
        case 66 :   //window.event.keyCode = 36;                  //Tecla B       Buscar Cliente 
                    band = false;
                    fBtnEncuentra(forma); 
                    break;
        case 67 :   forma.sumaReset.value = "true";             //Tecla C       Calculadora
                    //window.event.keyCode = 36; 
                    band = false;
                    forma.focusPago.value = "false" ;
                    fBtnPopUpCalculator(forma);
                    break;
//        case 77 :   forma.sumaReset.value = "true";             //Tecla M       Pagos Multiples
//                    //window.event.keyCode = 36; 
//                    band = false;
//                    forma.focusPago.value = "false" ;
//                    fBtnPopUpPagosMultiples(forma);
//                    break;
        case 80 :   if(forma.periodoPago.value=='FOLIO')        //Tecla P       Ventana de Pago
                        fPopUpFolio(forma)
                    else if(forma.periodoPago.value=='ULTIMO')
                        fPopUpUltimo(forma)
                    else if(forma.periodoPago.value=='ACTUAL')
                        fPopUpActual(forma)
                    //window.event.keyCode = 36;
                    band = false;
                    break;
        case 116 :  //window.event.keyCode = 36;                //Tecla F5      Refrescar
                    band = false;
                    break;
        case 73  :  //fGoToInspections( forma );                  //Tecla I       Alta Inspeccion
                    //window.event.keyCode = 36; 
                    band = false;
                    break;
        case 82  :  fGoToRePrint( forma );                      //Tecla R       Reimprimir Ticket
                    //window.event.keyCode = 36; 
                    band = false;
                    break;
        /*            
        case 76  :  var enabled;                                //Tecla L       Pagar con/sin Limpieza
                    if(forma.periodoPago.value=='ULTIMO'){
                        enabled = !forma.limpieza1.checked;
                        forma.limpieza1.checked = enabled
                        fsuma(enabled, forma);
                    } else if(forma.periodoPago.value=='ACTUAL'){
                        enabled = !forma.limpieza2.checked;
                        forma.limpieza2.checked = enabled
                        fsuma2(enabled, forma);
                    }
                    window.event.keyCode = 36; 
                    break;
        */
        case 96 :
        case 97 :
        case 98 :
        case 99 :
        case 100:
        case 101:
        case 102:
        case 103:
        case 104:
        case 105:   forma.tipoId.focus(); band = true; break; 
    }
    if(!band)
        return false;
    else
        return true;
}

function hotkeyCalculadoraCuentas( event, forma )
{
    switch ( obtenTecla(event) ){
        case 27 :   var vent = window.opener;                   //Tecla ESC     Cerrar la ventana
                    vent.document.forms[0].focusPago.value = "true" ;
                    vent.document.forms[0].tipoId.focus();
                    window.close();
                    break;
    }
}

function hotkeyPagosMultiples( event, forma )
{
    if(msg.style.visibility != "hidden"){
        return false;
    }
    var band = true;
    switch ( obtenTecla(event) ){
        case 27 :   var vent = window.opener;                   //Tecla ESC     Cerrar la ventana
                    vent.document.forms[0].focusPago.value = "true" ;
                    vent.document.forms[0].tipoId.focus();
                    window.close();
                    break;
        case 80 :   //window.event.keyCode = 36;                  //Tecla P       Realizar el Pago
                    band = false;
                    if(document.forms[0].btnPagar.disabled == false){
                        fDoMultiplePayments(event, document.forms[0]);
                    }
                    break;
        case 69 :   //window.event.keyCode = 36;                  //Tecla E       Pago Efectivo
                    band = false;
                    if(document.forms[0].sumaTOTAL.value != ""){
                        document.forms[0].tipoPagoMultiple.value = 'efectivo';
                        document.forms[0].tipoPagoMultiple[0].checked = true;
                        fsetTipoCobroPM(event, document.forms[0], "efectivo");
                    }
                    break;
        case 84 :   //window.event.keyCode = 36;                  //Tecla T       Pago Tarjeta
                    band = false;
                    if(document.forms[0].sumaTOTAL.value != ""){
                        document.forms[0].tipoPagoMultiple.value = 'tarjeta';
                        document.forms[0].tipoPagoMultiple[1].checked = true;
                        fsetTipoCobroPM(event, document.forms[0], "tarjeta");
                    }
                    break;
        case 67 :   //window.event.keyCode = 36;                  //Tecla C       Pago Cheque
                    band = false;
                    if(document.forms[0].sumaTOTAL.value != ""){
                        document.forms[0].tipoPagoMultiple.value = 'cheque';
                        document.forms[0].tipoPagoMultiple[2].checked = true;
                        fsetTipoCobroPM(event, document.forms[0], "cheque");
                    }
                    break;
        case 116 :  //window.event.keyCode = 36; 
                    band = false;
                    break;
    }
    if(!band)
        return false
    else
        return true;
}

function fPopUpActual(forma){
    forma.accId.value = fTrim(document.getElementById('valorId').innerHTML); 
    forma.folId.value='';
    fBtnPopUp(forma); 
}

function fPopUpFolio(forma){
    forma.folId.value = fTrim(document.getElementById('valorId').innerHTML); 
    forma.accId.value=''; 
    fBtnPopUp(forma); 
}

function fPopUpUltimo(forma){
    forma.accId.value = fTrim(document.getElementById('valorId').innerHTML); 
    forma.folId.value=''; 
    fBtnPopUp(forma); 
}

var ticketId="";

function fllave(radio){
    ticketId="";
    for(var i=0;i<radio.value.length;i++)
        if(radio.value.charAt(i)>='0' && radio.value.charAt(i)<='9')
            ticketId += radio.value.charAt(i);
}

function fStringLlave(valor){
    ticketId="";
    for(var i=0;i<valor.length;i++)
        if(valor.charAt(i)>='0' && valor.charAt(i)<='9')
            ticketId += valor.charAt(i);
}

function fTicketId(){
    return ticketId;
}

var formaName = "";

function fPrintTicket(forma){
    //var tipoRegistroPago = "<%=request.getAttribute("tipoRegistroPago")%>";
    if(fTicketId() == ""){
        ALERTAGENERAL("Debe elegir un numero de Ticket a imprimir");
        return false;
    }
    //alert("id " + fTicketId());
    window.name = 'popup';
    forma.target = window.opener.name;
    //window.close();
    formaName = window.opener.name;
    var w=450;  
    var h=700;
    var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
    var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
    var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
    var ticket = window.open('','_detail2',win_opt +'resizable=yes,scrollbars=no,toolbar=no,width='+w+',height='+h);
    forma.payMasterId.value=fTicketId();
    forma.target = '_detail2';
    forma.axn.value='doForward.printTicket';
    forma.submit();
    forma.target = '_detail';
    setTimeout(function(){ ticket.close(); window.close();}, 10000);     
    return false;
}

function fOpenWinTicket( forma ){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var w=380;  
        var h=400;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,titlebar=no,toolbar=no,width=" + w + ",height=" + h); 
	return vent;
}

/*
function fPagosMultiplesLimpieza(cbName, isChecked, forma){
    if(msg.style.visibility != "hidden"){
        window.event.keyCode = 36;
        //alert(document.getElementById(cbName).checked);
        document.getElementById(cbName).checked=!document.getElementById(cbName).checked;
        return false;
    }
    
    forma.btnPagar.disabled=true;
    forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
    forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');
    //Esta parte es para la actualización del Row en caso de que quiera o no Limpieza
    var cuenta = cbName.substr(3);
    document.getElementById("limp_" + cuenta).value = fFormatoCantidad(document.getElementById("limpieza_" + cuenta).value);
    var empresaRow = document.getElementById("empresa_" + cuenta).value.replace(/,/,''); 
    empresaRow = empresaRow.replace(/,/,'');
    var limpiezaRow = document.getElementById("limp_" + cuenta).value.replace(/,/,''); 
    limpiezaRow = limpiezaRow.replace(/,/,'');
    if(isChecked){
        document.getElementById("tot_" + cuenta).value = fFormatoCantidad(parseFloat(empresaRow) + parseFloat(limpiezaRow));
    }
    else{
        document.getElementById("limp_" + cuenta).value = fFormatoCantidad(0);
        document.getElementById("tot_" + cuenta).value = fFormatoCantidad(parseFloat(empresaRow));
    }
    
    //Esta parte lleva a cabo la suma de los nuevos valores
    var totLimpieza = 0;
    var TOTAL = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
            var campo = elems[i];
            if(campo.name.indexOf("limp_") == 0){
                var limpieza = campo.value;
                limpieza = limpieza.replace(/,/,'');
                limpieza = limpieza.replace(/,/,'');
                
                var elementNum = campo.name.substr(5);
                
                var tot = elems["tot_" + elementNum].value ;
                tot = tot.replace(/,/,'');
                tot = tot.replace(/,/,'');
                
                totLimpieza += parseFloat(limpieza);
                TOTAL += parseFloat(tot);
            }
    }
    document.getElementById("Limpieza").innerHTML =  "$" + fFormatoCantidad( totLimpieza );
    document.getElementById("Total").innerHTML =  "$" + fFormatoCantidad( TOTAL );
    forma.sumaTOTAL.value = TOTAL;
}
*/
function selectComboPayType(form) {
    if(form.payingAccountOption.value != "") {
        var arrPayingAccount = form.payingAccountOption.value.split(",");
        for(var i=0; i < arrPayingAccount.length; i++){
               if(form.payTypeId.value == arrPayingAccount[i])
              {
                     form.payingAccount.disabled=false;
                    form.payingAccount.className="input";
                    break;
                }
              else
                {
                    form.payingAccount.disabled=true;
                   form.payingAccount.className="inputDis";
               }
        }
    }
}
function fsetTipoCobroPM(event, forma,valor){
    forma.payTypeId.value=""; //combo tipo de pag

    forma.efectivo.value="";
    forma.tarjeta.value="";
    forma.cheque.value="";
    forma.voucher.value="";
    forma.ccheques.value="";
    fHabilitaTPM(event, forma);
    fHabilitaCPM(event, forma);
    forma.tipoCobroPM.value=valor;
    forma.btnPagar.disabled=true;
    /*forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
    forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');*/
    if(forma.payTypeId.value == 1){
        forma.efectivo.disabled=false;
        forma.tarjeta.disabled=true;
        forma.cheque.disabled=true;
        forma.efectivo.className="input";
        forma.tarjeta.className="inputDis";
        forma.cheque.className="inputDis";
        forma.efectivo.focus();
    }
    else if(forma.payTypeId.value ==3){
        forma.efectivo.disabled=true;
        forma.tarjeta.disabled=false;
        forma.cheque.disabled=true;
        forma.efectivo.className="inputDis";
        forma.tarjeta.className="input";
        forma.cheque.className="inputDis";
        forma.tarjeta.focus();
    }
    else if(forma.payTypeId.value==2){
        forma.efectivo.disabled=true;
        forma.tarjeta.disabled=true;
        forma.cheque.disabled=false;
        forma.efectivo.className="inputDis";
        forma.tarjeta.className="inputDis";
        forma.cheque.className="input";
        forma.cheque.focus();
    }
}

function fResetPM( event, forma ){
    switch ( obtenTecla(event) ){
        case 80 :  return true; break;
    }
    if(msg.style.visibility != "hidden"){
        //FIXME validar esta linea
        //window.event.keyCode = 36;
        return true;
    }
    forma.btnPagar.disabled=true;
    /*forma.imgPagar.src = forma.imgPagar.src.replace(/1.gif/,'3.gif');
    forma.imgPagar.src = forma.imgPagar.src.replace(/2.gif/,'3.gif');*/
    (document.getElementById("cambio").innerHTML) = "&nbsp;";
}

function fHabilitaTPM(event, forma){
        var band=false;
        for(var i=0;i<forma.tarjeta.value.length;i++){
            if(forma.tarjeta.value.charAt(i)==" ")
		band=true;
        }		
	if(band==true || forma.tarjeta.value==""){
                forma.tarjeta.disabled=false;
		forma.tarjeta.className="input";
		forma.voucher.disabled=true;
		forma.voucher.className="inputDis";
		forma.voucher.value="";
		forma.bankIdTarjeta.disabled=true;
		forma.bankIdTarjeta.className="inputDis";
	}
	else{
		forma.voucher.disabled=false;
		forma.voucher.className="input";
		forma.bankIdTarjeta.disabled=false;
		forma.bankIdTarjeta.className="input";
	}
}
function fHabilitaCPM(event, forma){
        var band=false;
        for(var i=0;i<forma.cheque.value.length;i++){
            if(forma.cheque.value.charAt(i)==" ")
		band=true;
        }		
	if(band==true || forma.cheque.value==""){
                forma.cheque.disabled=false;
		forma.cheque.className="input";
		forma.ccheques.disabled=true;
		forma.ccheques.className="inputDis";
		forma.ccheques.value="";
		forma.bankIdCheque.disabled=true;
		forma.bankIdCheque.className="inputDis";
	}
	else{
		forma.ccheques.disabled=false;
		forma.ccheques.className="input";
		forma.bankIdCheque.disabled=false;
		forma.bankIdCheque.className="input";
	}	
}

function fvalidaCamposPM(event, forma){
    if( obtenTecla(event) =='13'){
        if(forma.efectivo.value=="" && forma.tarjeta.value=="" && forma.cheque.value=="")
            return false;
        
        var cad="";
        var band=true;
        
        if( !validaDecimales(forma.efectivo) && forma.efectivo.value!=""){band=false; cad += "*Efectivo ( No puede tener más de 2 decimales) \n\n";}
        if( !validaDecimales(forma.tarjeta) && forma.tarjeta.value!=""){band=false; cad += "*Tarjeta ( No puede tener más de 2 decimales) \n\n";}
        if( !validaDecimales(forma.cheque) && forma.cheque.value!=""){band=false; cad += "*Cheque ( No puede tener más de 2 decimales) \n\n";}
        //if( !validaDecimales(forma.abono) && forma.abono.value!=""){band=false; cad += "*Abono ( No puede tener más de 2 decimales) \n\n";}
        if( !fvalidarCaracter(forma.efectivo, 'flotante') ) {band=false; cad += "*Efectivo (Debe ser numérico)\n\n";}
        if( !fvalidarCaracter(forma.tarjeta, 'flotante') ){band=false;  cad += "*Tarjeta (Debe ser numérico)\n\n";}
        if( !fvalidarCaracter(forma.cheque, 'flotante') ){band=false; cad += "*Cheque (Debe ser numérico)\n\n";}
        if(!band){
            fResetPM( event, forma );
            ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
            return false;
        }
        
        cad="";
        if( forma.tarjeta.value!="" && ( forma.voucher.value=="" || !fvalidarCaracter(forma.voucher, 'numerico') ) ) {
            band=false;  
            cad += "*N° Voucher (Debe ser numérico)\n\n";
        }
        if( forma.cheque.value!="" && ( forma.ccheques.value=="" || !fvalidarCaracter(forma.ccheques, 'numerico') ) ){
            band=false;  
            cad += "*N° Cta de Cheques (Debe ser numérico)\n\n";
        }
        if(!band){
            ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
            fResetPM( event, forma );
            return false;
        }
        else{
            fValidaPagoMasivo(forma);
            return false;
        }
    }
    return true;
}

function fvalidaCamposAntesPagarPM(event, forma){
    if(forma.efectivo.value=="" && forma.tarjeta.value=="" && forma.cheque.value=="")
        return false;
    
    var cad="";
    var band=true;
    if( !fvalidarCaracter(forma.efectivo, 'flotante') ) {band=false; cad += "*Efectivo (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.tarjeta, 'flotante') ){band=false;  cad += "*Tarjeta (Debe ser numérico)\n\n";}
    if( !fvalidarCaracter(forma.cheque, 'flotante') ){band=false; cad += "*Cheque (Debe ser numérico)\n\n";}
    if(!band){
        fResetPM( event, forma );
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    
    cad="";
    if( forma.tarjeta.value!="" && ( forma.voucher.value=="" || !fvalidarCaracter(forma.voucher, 'numerico') ) ) {
        band=false;  
        cad += "*N° Voucher (Debe ser numérico)\n\n";
    }
    if( forma.cheque.value!="" && ( forma.ccheques.value=="" || !fvalidarCaracter(forma.ccheques, 'numerico') ) ){
        band=false;  
        cad += "*N° Cta de Cheques (Debe ser numérico)\n\n";
    }
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:\n\n"+cad);
        fResetPM( event, forma );
        return false;
    }
    else
        return true;
}

function fValidaPagoMasivo(forma){
    var e = 0;
    var t = 0;
    var c = 0;
    
    if(!isNaN(forma.efectivo.value) && forma.efectivo.value!="")
            e = parseFloat(forma.efectivo.value);
    if(!isNaN(parseFloat(forma.tarjeta.value)))	
            t = parseFloat(forma.tarjeta.value);
    if(!isNaN(parseFloat(forma.cheque.value)))	
            c = parseFloat(forma.cheque.value);

    forma.sumaTOTAL.value=Math.round(forma.sumaTOTAL.value*100)/100 ;
    //alert(e+t+c + " = " + forma.sumaTOTAL.value);
    
    if(parseFloat(forma.sumaTOTAL.value) == 0)
        return false;
    
    if(e+t+c == parseFloat(forma.sumaTOTAL.value)){
        forma.btnPagar.disabled=false;
        //forma.imgPagar.src = forma.imgPagar.src.replace(/3.gif/,'1.gif');
    }
    else if((e+t+c > parseFloat(forma.sumaTOTAL.value)) && forma.tipoCobroPM.value == 'efectivo'){
        (document.getElementById("cambio").innerHTML) = "Su Cambio es: " + fFormatoCantidad( parseFloat((e+t+c) - parseFloat(forma.sumaTOTAL.value)) );
        forma.btnPagar.disabled=false;
        //forma.imgPagar.src = forma.imgPagar.src.replace(/3.gif/,'1.gif');
    }
    else{
        ALERTAGENERAL("Debe ingresar cantidad exacta de la deuda total");
    }
}

function muestraMsgTP(){
	msg.style.left		 = document.body.scrollLeft+(document.body.offsetWidth-msg.clientWidth)/2;
	msg.style.top		 = document.body.scrollTop+(document.body.offsetWidth-msg.clientWidth)/2;;
	msg.style.visibility = '';
}

/*
function fDisabledcbLimpieza(forma){
    var elems = forma.elements;
    for(var j = 0; j < elems.length; j++){
        var cbLimpieza = elems[j];
        if(cbLimpieza.name.indexOf("cb_") == 0){
            cbLimpieza.readOnly = "true";
            alert(cbLimpieza.name);
        }
            
    }
}
*/

function fNoAction(forma){
    if(msg.style.visibility != "hidden"){
        window.event.keyCode = 36;
        ALERTAGENERAL("El Pago esta siendo aplicado, favor de esperar.");
        return false;
    }
}

function fValidaCeros(forma){
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		var campo = elems[i];
		if(campo.name.indexOf("tot_") == 0){
			if(campo.value == "0.00"){
				ALERTAGENERAL("Imposible realizar el pago múltiple.\n\nSe ha identificado uno o más pagos con $0 pesos.\n\nFavor de revisar su captura.");
				return false;
			}
		}
	}
	return true;
}
function fLimpiarFechaInicial(forma){
forma.fecha.value="";
}

function validaDecimales(text) {
    if(text!= null) {
        if ( text.value.match(/^\d+(\.\d{1,2})?$/) ) { 
            return true;
        }
    }
    return false;
}