function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fvalidaCamposInsert(forma){
    if(window.event.keyCode=='13'){
        var cad="";
        var band=true;
    
        if(!fvalidarCaracter(forma.montoMonedas, 'flotante')){band=false; cad += "* Monto Monedas (Debe ser flotante)\n\n";}
        if(!fvalidarCaracter(forma.montoBilletes, 'flotante')){band=false; cad += "* Monto Billetes (Debe ser flotante)\n\n";}
        //if(!fvalidarCaracter(forma.montoVales, 'flotante')){band=false; cad += "* Monto Vales (Debe ser flotante)\n\n";}
        if(!fvalidarCaracter(forma.montoVouchers, 'flotante')){band=false; cad += "* Monto Voucher (Debe ser flotante)\n\n";}
        if(!fvalidarCaracter(forma.montoCheques, 'flotante')){band=false; cad += "* Monto Cheques (Debe ser flotante)\n\n";}
        //if(!fvalidarCaracter(forma.cantidadVales, 'numerico')){band=false; cad += "* Cantidad Vales (Debe ser numerico)\n\n";}
        if(!fvalidarCaracter(forma.cantidadVouchers, 'numerico')){band=false; cad += "* Cantidad Voucher (Debe ser numerico)\n\n";}
        if(!fvalidarCaracter(forma.cantidadCheques, 'numerico')){band=false; cad += "* Cantidad Cheques (Debe ser numerico)\n\n";}
        /*
        if( (forma.montoVales.value != "" && forma.cantidadVales.value == "") || (forma.montoVales.value == "" && forma.cantidadVales.value != "") ){
            band=false; cad += "* Vales (Debe contener cantidad y monto)\n\n";    
        }*/
        if( (forma.montoVouchers.value != "" && forma.cantidadVouchers.value == "") || (forma.montoVouchers.value == "" && forma.cantidadVouchers.value != "") ){
            band=false; cad += "* Vouchers (Debe contener cantidad y monto)\n\n";    
        }
        if( (forma.montoCheques.value != "" && forma.cantidadCheques.value == "") || (forma.montoCheques.value == "" && forma.cantidadCheques.value != "") ){
            band=false; cad += "* Cheques (Debe contener cantidad y monto)\n\n";    
        }
        
        if(!band){
            alert("Verifique los siguientes campos:\n\n"+cad);
            return false;
        }
        fsuma(forma);
        return true;
    }
}

function fsuma(forma){
        var m = 0;
	var b = 0;
	//var va = 0;
        var vo = 0;
        var c = 0;
        
	if(!isNaN(forma.montoMonedas.value) && forma.montoMonedas.value!="")
		m = parseFloat(forma.montoMonedas.value);
	if(!isNaN(parseFloat(forma.montoBilletes.value)))	
		b = parseFloat(forma.montoBilletes.value);
        /*
        if(!isNaN(parseFloat(forma.montoVales.value)))	
		va = parseFloat(forma.montoVales.value);
        */
	if(!isNaN(parseFloat(forma.montoVouchers.value)))	
		vo = parseFloat(forma.montoVouchers.value);
        if(!isNaN(parseFloat(forma.montoCheques.value)))	
		c = parseFloat(forma.montoCheques.value);
        //forma.total.value= "$" + fFormatoCantidad(m+b+va+vo+c);
        //Se quitó el vale en las sumas "va"
        forma.total.value= "$" + fFormatoCantidad(m+b+vo+c);
        if( m+b+vo+c > 0){
            forma.btnGuardar.disabled = false;
            forma.imgGuardar.src = forma.imgGuardar.src.replace(/3.gif/,'1.gif');
        }
}

function fDeshabilitaBtn( forma ){
    forma.total.value = "";
    forma.btnGuardar.disabled = true;
    forma.imgGuardar.src = forma.imgGuardar.src.replace(/1.gif/,'3.gif');
}

function fFormatoCantidad( dato ){
    var cantidad = "" + dato, entero = "", decimal = "", fentero = "";
    cantidad = "" + Math.round(( parseFloat(cantidad)  )*100)/100 ;
    var punto = false;
    fTrim(cantidad);
    for(var i=0; i<cantidad.length; i++){
        if( cantidad.charAt(i)!='.' ){
            if( !punto ) entero += cantidad.charAt(i);
            else decimal += cantidad.charAt(i);
        }
        else punto = true;
    }
    for(var i=entero.length, j=-2 ; i>=0 ; i--){
        j++;
        fentero = entero.charAt(i) + fentero;
        if( j == 2 && i != 0){
            fentero = "," + fentero;
            j=-1;
        }
    }
    if( decimal.length == 0 )
        decimal += "00";
    else if( decimal.length == 1 )
        decimal += "0";
    return fentero + "." + decimal;
}

function fBtnCancelar( forma ){
    forma.action='inicio.do';
    forma.axn.value='';
    forma.submit();
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
        var w=290;  
        var h=660;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,titlebar=no,toolbar=no,width=" + w + ",height=" + h); 
	return vent;
}

function imprimir(forma){
    fOpenWindow();
    forma.target = '_detail';
    forma.axn.value = 'imprimeCorte.popup';
    forma.submit();
    forma.target = '_self';
}