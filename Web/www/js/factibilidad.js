function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnValBuscarCliente(forma){
	if(window.event.keyCode=='13'){
	band=true;
	cad="";
		if(fvalNumericInt(forma.clnId)!=true){band=false;cad+="*Cliente (Debe ser numérico)\n\n";}
		if(forma.clnId.value==""){band=false;cad+="*Cliente (No debe ser vacio)\n\n";}
		if(band==true)
			fBtnSubmit(forma,'factRow');
		else 
			{alert("Verifique los siguientes campos:\n\n"+cad);fBtnSubmit(forma,'regresaPantallaFactibilidad');}
	}
}

function fBtnEncuentraCliente(forma){
forma.clnId.value="";
	addNewField(forma,"fieldRet","clnId");
	addNewField(forma,"axnRet","");
	addNewField(forma,"actionRet","factibilidad.do");
forma.action='clnLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnGenMensualidad(forma){
fBtnSubmit(forma,'cmenRow');
}

function fBtnGenFactibilidad(forma,total){

var sAnticipo = total;
	sAnticipo = sAnticipo.replace(/$/,'');
	sAnticipo = sAnticipo.replace(/,/,''); 
	sAnticipo = sAnticipo.replace(/,/,'');
	sAnticipo = sAnticipo.replace('$','');
	sAnticipo = parseFloat(sAnticipo);


var sAnticipo2 = forma.enganche.value;
	sAnticipo2 = sAnticipo2.replace(/$/,'');
	sAnticipo2 = sAnticipo2.replace(/,/,''); 
	sAnticipo2 = sAnticipo2.replace(/,/,'');
	sAnticipo2 = sAnticipo2.replace('$','');
	sAnticipo2 = parseFloat(sAnticipo2);

cad="";
band=true;

	if(forma.enganche.value==""){band=false;cad+="*Anticipo (No debe ser vacio)\n\n";}
	if(fvalidarCaracter(forma.enganche,'flotante')!=true){band=false;cad+="*Anticipo (Debe ser numerico)\n\n";}
	if(forma.numMensualidad.value==""){band=false;cad+="*N° de Documentos (No debe ser vacio)\n\n";}
	var numMen = parseInt(forma.numMensualidad.value);
	if(parseFloat(sAnticipo)== parseFloat(sAnticipo2) && numMen!=0)
		{band=false;cad+="*N° de Documentos (Debe ser 0)";}
	else{
		if(numMen<=0 && sAnticipo != sAnticipo2){band=false;cad+="*Numero de Documentos (Debe ser mayor que 0)\n\n";}
		else
		if(fvalNumericInt(forma.numMensualidad)!=true){band=false;cad+="*N° de Mensualidades (Debe ser numerico)\n\n";}
	}
	//if(forma.enganche.value==""){band=false;cad+="*Anticipo (No debe ser vacio)\n\n";}
	
	var sTotal = "" + document.getElementById("totalConceptos").innerHTML;
	sTotal = sTotal.replace(/$/,'');
	sTotal = sTotal.replace(/,/,''); 
	sTotal = sTotal.replace(/,/,'');
	sTotal = sTotal.replace('$','');
	sTotal = parseFloat(sTotal);
	if(forma.enganche.value > sTotal){band=false;cad+="*Anticipo (No debe ser mayor que el Total)"}
	//if(forma.intMensual.value==""){band=false;cad+="*Intereses Mensuales (No debe ser vacio)\n\n";}
	//if(fvalidarCaracter(forma.intMensual,'flotante')!=true){
//band=false;
//cad+="*Intereses Mensuales (Debe ser numerico)\n\n";
//}
//else{
//	if(forma.intMensual.value>99.9){
//		band=false;cad+="*El interes no puede superar el 99.9%\n\n";}
//}
	//if(forma.monMensual.value==""){band=false;cad+="*Monto Mensual (No debe ser vacio)\n\n";}
	//if(fvalidarCaracter(forma.monMensual,'flotante')!=true){band=false;cad+="*Monto mensual (Debe ser numerico)\n\n";}
	if(band==true){
		forma.botonRecalcular.disabled=false;
		forma.imgRec.src="img/botoncalculonuevo1.gif";
		forma.imgRec.alt="Recalcular";
		fBtnSubmit(forma,'genFact');
}
 else 
	alert("Verifique los siguientes campos:\n\n"+cad);
}

function fBtnGuardar(forma){
	
/////////
band=true;
for(var i = 1; i <= forma.numMensualidad.value; i++){
		cadena="monto"+i;
			if(fvalidarCaracter(document.getElementById(cadena),'flotante')!=true){band=false;cad+="*Documento "+i+" (Debe ser numerico)\n\n";}
			var monto = parseFloat(document.getElementById(cadena).value);
			if (monto == 0)
				{band=false;cad+="*Documento "+i+" (Debe ser mayor que 0)\n\n";}
			if(document.getElementById(cadena).value==""){band=false;cad+="*Documento "+i+" (No debe ser vacio)\n\n";}
		cadena="";
	}
if(band==true){
/////////
	var sTotal = "" + document.getElementById("totalConceptos").innerHTML;
	sTotal = sTotal.replace(/$/,'');
	sTotal = sTotal.replace(/,/,''); 
	sTotal = sTotal.replace(/,/,'');
	sTotal = sTotal.replace('$','');
	
	var sTotal2 = "" + forma.total.value;//document.getElementById("total").innerHTML;
	sTotal2 = sTotal2.replace(/$/,'');
	sTotal2 = sTotal2.replace(/,/,''); 
	sTotal2 = sTotal2.replace(/,/,'');
	sTotal2 = sTotal2.replace('$','');
	sTotal = parseFloat(sTotal);
	sTotal2 = parseFloat(sTotal2);

	if(sTotal == sTotal2)
	{
		var fecha=new Date();
		var sDia0 = ""; sDia0 =""+fecha.getDate();
		var mesActual = 0; mesActual =fecha.getMonth()+1;
		var sMes0 = ""; sMes0 = ""+mesActual;
		var sAno0 = ""; sAno0 =""+fecha.getFullYear();
		var sDia1 = "";
		var sMes1 = "";
		var sAno1 = "";

		if(sDia0.length==1) sDia0="0"+sDia0;
		if(sMes0.length==1)	sMes0="0"+sMes0;

		var cadena="";
		cad="";
		band=true;
		var bRes = 0;
		for(var i = 1; i <= forma.numMensualidad.value; i++){
		cadena="fecha"+i;
		sDia1 = "";
		sMes1 = "";
		sAno1 = "";
		sDia1 = document.getElementById(cadena).value;
		sMes1 = document.getElementById(cadena).value;
		sAno1 = document.getElementById(cadena).value;
		sDia1 = sDia1.substr(0,2);
		sMes1 = sMes1.substr(3,2);
		sAno1 = sAno1.substr(6,4);
		
		if (sAno0 > sAno1) bRes++;  
		else {  
		 if (sAno0 == sAno1){  
		  if (sMes0 > sMes1) bRes++;  
		  else {  
		   if (sMes0 == sMes1)  
			if (sDia0 > sDia1) bRes++;  
		  }  
		 }  
		}  
		cadena="";
		}
		if(bRes>0){
			var acepta=false;
			acepta=(confirm("Existen fechas de factibilidad anteriores a la fecha actual\n\n¿Desea Continuar?"));
			if(acepta){
						forma.btnGuardar.disabled=true;
						forma.imgBtnG.src="img/botonguardar3.gif"
						forma.imgBtnG.alt="";
						fBtnSendSelf(forma);
				}
		}
		else{
				forma.btnGuardar.disabled=true;
				forma.imgBtnG.src="img/botonguardar3.gif"
				forma.imgBtnG.alt="";
				fBtnSendSelf(forma);
		  }
	}
	else
		alert("El total de la factibilidad debe ser igual al total de los conceptos");
	}
	else
		alert("Verifique los siguientes campos:\n\n"+cad);
}

function fBtnSendSelf(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value='self.insert';
			forma.submit();
		}
	}else{
		alert('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
	}
	return false;
}

function fBtnRecalcular(forma){
var monto=0;
var subtotal=0;
var cadena="";
cad="";
band=true;


	for(var i = 1; i <= forma.numMensualidad.value; i++){
		cadena="monto"+i;
			if(fvalidarCaracter(document.getElementById(cadena),'flotante')!=true){band=false;cad+="*Documento "+i+" (Debe ser numerico)\n\n";}
			var monto2 = parseFloat(document.getElementById(cadena).value);
			if (monto2 == 0)
				{band=false;cad+="*Documento "+i+" (Debe ser mayor que 0)\n\n";}
			if(document.getElementById(cadena).value==""){band=false;cad+="*Documento "+i+" (No debe ser vacio)\n\n";}
		cadena="";
	}
		if(fvalidarCaracter(forma.enganche,'flotante')!=true){band=false;cad+="*Enganche (Debe ser numérico)\n\n";}
		if(forma.enganche.value==""){band=false;cad+="*Enganche (No debe ser vacio)\n\n";}
		var sTotal = "" + document.getElementById("totalConceptos").innerHTML;
		sTotal = sTotal.replace(/$/,'');
		sTotal = sTotal.replace(/,/,''); 
		sTotal = sTotal.replace(/,/,'');
		sTotal = sTotal.replace('$','');
		sTotal = parseFloat(sTotal);
		if(forma.enganche.value > sTotal){band=false;cad+="*Anticipo (No debe ser mayor que el Total)"}
		if(band==true){
			for(var i = 1; i <= forma.numMensualidad.value; i++){
				cadena="monto"+i;
				subtotal+= parseFloat(document.getElementById(cadena).value);
				monto+= parseFloat(document.getElementById(cadena).value);
				cadena="";
			}	
	monto+= parseFloat(forma.enganche.value);			




	 
	var datomon = monto;
    var cantidad = "" + datomon, entero = "", decimal = "", fentero = "";
    cantidad = "" + Math.round((parseFloat(cantidad))*100)/100 ;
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
	 forma.total.value="$"+fentero + "." + decimal;	 
	 
/////
	
	var dato = forma.enganche.value;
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
	 forma.engancheD.value="$"+fentero + "." + decimal;
	 
	 ////
	var datosub = subtotal;
    var cantidad = "" + datosub, entero = "", decimal = "", fentero = "";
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
	 forma.subtotal.value="$"+fentero + "." + decimal;	 
	 ////
	 forma.imgBtnG.src="img/botonguardar1.gif";
	 forma.imgBtnG.alt="Guardar";
	 forma.btnGuardar.disabled=false;
	}
	else alert("Verifique los siguientes campos:\n\n"+cad);
}

function fNogenera(forma){
alert("Para recalcular debe de generar la factibilidad primero");
}

function fdeshabilitaCM(forma){
forma.btnGuardar.disabled=true;
forma.imgBtnG.src="img/botonguardar3.gif";
forma.imgBtnG.alt="";
}

function fdeshabilitaR(forma){
forma.botonRecalcular.disabled=true;
forma.imgRec.src="img/botoncalculonuevo3.gif";
forma.imgRec.alt="";
}

function fBtnValBuscarCuenta(forma){
	if(window.event.keyCode=='13'){
	band=true;
	cad="";
	if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)\n\n";}
	if(forma.accId.value==""){band=false;cad+=" La Cuenta (No debe ser vacio)\n\n";}
	if(band==true)
		fBtnSubmit(forma,'findAccount');
	else 
		{alert("Verifique los siguientes campos:\n\n"+cad);fBtnSubmit(forma,'nada');}
    }
}

function fBtnEncuentraNumCliente(forma){
    forma.clnId.value="";
        addNewField(forma,"fieldRet","clnId");
        addNewField(forma,"axnRet","findClient");
        addNewField(forma,"actionRet","factibilidad.do");
    forma.action='clnLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function onEnterCliente(forma,control){
    forma.botonGuardar.disabled = true;
    forma.imgBtn.src="img/botonultimo3.gif";
    if(window.event.keyCode=='13'){
        if(control=="clnId" && forma.clnId.value.length > 0) {
             if((fvalNumericInt(forma.clnId)!= true) || (forma.clnId.value=="0") ){
                alert("El dato tiene que ser numérico y mayor que cero");
             }else
                fBtnSubmit(forma,'findClient');
        }else{ 
            forma.botonGuardar.disabled=true;
            forma.imgBtn.src="img/botonultimo3.gif";
        }
    }else{
        forma.botonGuardar.disabled = true;
        forma.imgBtn.src="img/botonultimo3.gif";
        return true;
    }
    return false;
}

function fBtnEncuentraCuentaDirEntrega(forma){
    forma.cuenta.value="";
        addNewField(forma,"fieldRet","cuenta");
        addNewField(forma,"axnRet","findAccDirEntrega");
        addNewField(forma,"actionRet","factibilidad.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnValBuscarCuentaDirEntrega(forma){
    if(window.event.keyCode=='13'){
        band=true;
        cad="";
            if(fvalNumericInt(forma.cuenta)!=true){
                    band=false;
                    cad+=" La Cuenta (Debe ser numérico)\n\n";
             } if(forma.cuenta.value==""){
                    band=false;
                    cad+=" La Cuenta (No debe ser vacio)\n\n";
                 } if(band==true)
                      fBtnSubmit(forma,'findAccDirEntrega');
    else {
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
   }
 }
}

function actDireccion(forma){
        if(forma.cmbDirFis.checked){
	   forma.clnDirFis.disabled=false;
           forma.clnDirFis.className="input";	
	}else{
           forma.clnDirFis.disabled=true;
           forma.clnDirFis.className="inputDis";	
	}
}

function actDirEnvio(forma){
        if(forma.cmbDirEnt.checked){
           forma.cuenta.disabled=false;
           forma.botonBuscar.disabled=false;
           forma.imgBtn.src="img/botonencontrar1.gif";
           forma.clnDirFis.className="input";
	}else{
           forma.cuenta.disabled=true;
           forma.botonBuscar.disabled=true;
           forma.imgBtn.src="img/botonencontrar1.gif";
           forma.cuenta.className="input";	
	}
}

function fdeshabilita(forma){
	forma.botonGuardar.disabled=true;
    forma.imgBtn.src="img/botonultimo3.gif";
	forma.imgBtn.alt="";
}

function fBtnValidaDatosCons(forma){
 band=true;
 cad="";
 if(forma.direccion.value==""){band=false;cad+="*Direccion (No debe ser vacio)\n\n";}
 if(forma.colonia.value=="-1"){band=false;cad+="*Colonia (Debe seleccionar una)\n\n";}
 if(band==true){
        forma.axn.value = 'datosCons';
        forma.submit();
  }else alert("Verifique los siguientes campos:\n\n"+cad);
}

function fBtnValConFac(forma){ 
 band=true;
 cad="";
	 if(forma.ubicacionObra.value==""){band=false;cad+="*Ubicacion Obra (No debe ser vacio)\n\n";}
	 if(forma.descripcionObra.value==""){band=false;cad+="*Descripcion Obra (No debe ser vacio)\n\n";}
	 if(forma.constructor.value==""){band=false;cad+="*Constructor (No debe ser vacio)\n\n";}
	 if(fvalidarCaracter(forma.superficieTerreno,'flotante')!=true){band=false;cad+="*Superficie del Terreno (Debe ser numerico)\n\n";}
	 if(forma.superficieTerreno.value==""){band=false;cad+="*Superficie del Terreno (No debe ser vacio)\n\n";}
	 if(fvalNumericInt(forma.totalLotes)!=true){band=false;cad+="*Total de Lotes (Debe ser numérico)\n\n";}
	 if(forma.totalLotes.value==""){band=false;cad+="*Total de Lotes (No debe ser vacio)\n\n";}
	 if(fvalNumericInt(forma.totalViviendas)!=true){band=false;cad+="*Total de Viviendas (Debe ser numérico)\n\n";}
	 if(forma.totalViviendas.value==""){band=false;cad+="*Total de Viviendas (No debe ser vacio)\n\n";}
	 if(forma.condicionespago.value==""){band=false;cad+="*Condiciones de Pago (No debe ser vacio)\n\n";}
	 if(forma.lotesIncluidos.value==""){band=false;cad+="*Lotes Incluidos en Factibilidad (No debe ser vacio)\n\n";}
	 if(forma.manzana.value==""){band=false;cad+="*Manzana (No debe ser vacio)\n\n";}
	 if(forma.requisito.checked==false){band=false;cad+="*Requisito (Debe estar habilitado)\n\n";}
         if(forma.interes.value==""){band=false;cad+="*Interés (No debe ser vacio)\n\n";}
         var value = forma.superficieTerreno.value
         superficie=value.split(".")
         if(superficie[0].length>34){band=false;cad+="*Superficie del Terreno (No deben ser mas de treinta y cuatro números enteros)\n\n";}
         else{       
            forma.superficieTerreno.value=value}
         var valor = forma.metrosConstruir.value
         cons=valor.split(".")   
         if(cons[0].length>34){band=false;cad+="*Mts de Construción (No deben ser mas de treinta y cuatro números enteros)\n\n";}
         else{       
            forma.metrosConstruir.value=valor}
         if(fvalNumericInt(forma.interes)!=true){band=false;cad+="*Interés (Debe ser numérico)\n\n";}
         else
            if(parseInt(forma.interes.value)>100){
                band=false;cad+="*Interés (debe tener un valor de 0 a 100)";
            }
                
	 if(band==true){
		fBtnSubmit(forma,'almHeader');
  }else alert("Verifique los siguientes campos:\n\n"+cad);
}

function calcular(forma){
	
	forma.botonAgregar.disabled=true;
	forma.imgAgregar.src="img/botonanadir3.gif";
	forma.imgAgregar.alt="";
	if(window.event.keyCode=='13'){
		window.event.keyCode = 27; 
		var band=true;
		var cad="";
		if(!fvalNumericInt(forma.codigo)){band=false; cad+="*Codigo (Debe ser numérico)\n\n";}
		if(forma.codigo.value==""){band=false; cad+="*Codigo (No debe ser vacio)\n\n";}
		if(band){
			fBtnSubmit(forma,'calcular');
		}
		else{
			alert("Verifique los siguientes campos:\n\n"+cad);
			return false;
		}
	}
}

function borraCalcular(forma){
	forma.botonAgregar.disabled=true;
	forma.imgAgregar.src="img/botonanadir3.gif";
	forma.imgAgregar.alt="";
}

function fBtnAgregarItem(forma){

band=true;
	cad="";
	
	var a = parseFloat(document.getElementById("precioBand").innerHTML);
	var b = parseFloat(document.getElementById("cantidadBand").innerHTML);
	
	if(isNaN(a)){
			forma.preBand.value=0;
			if(fvalidarCaracter(forma.precio,'flotante')!=true){band=false;cad+="*Precio (Debe ser numerico)\n\n";}
			var valPrecio = parseFloat(forma.valPrecioAbajo.value);
			if(parseFloat(forma.precio.value)<valPrecio && parseFloat(forma.precio.value)>=0)
			{band=false;cad+="*Precio (No puede ingresar un precio menor a su precio actual, favor de verificar)\n\n";}
			if(forma.precio.value==""){band=false;cad+="*Precio (No debe ser vacio)\n\n";}
		}
	else{
		forma.preBand.value=1;
		}
	if(isNaN(b)){
		forma.canBand.value=0;
			if(fvalNumericInt(forma.cantidad)!=true){band=false;cad+="*Cantidad (Debe ser numérico)\n\n";}
			var cantidad = parseInt(forma.cantidad.value);
			if(cantidad==0){band=false;cad+="*Cantidad (Debe ser mayor que 0)\n\n";}
			if(forma.cantidad.value==""){band=false;cad+="*Cantidad (No debe ser vacio)\n\n";}
	}	
	else
		forma.canBand.value=1;

if(band==true)
		fBtnSubmit(forma,'addConcept');
	else 
		{alert("Verifique los siguientes campos:\n\n"+cad);}
	
	}

function fBtnEncuentraConcepto(forma){
forma.codigo.value="";
addNewField(forma,"congTypeFilter","FACTIBILIDADES");
addNewField(forma,"fieldRet","codigo");
addNewField(forma,"axnRet","regresaConFac");
addNewField(forma,"actionRet","factibilidad.do");
forma.action='conLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnBorrar(forma){
	fBtnSubmit(forma,'deleteRegs');
}

function fgeneraLista(forma){
	forma.botonGuardar.disabled=true;
	forma.imgBtn.src="img/botonultimo3.gif";
	forma.imgBtn.alt="";
	fBtnSubmit(forma,'listaFinal');
}

function fCancelar(forma){
fBtnSubmit(forma,'');
}

function fcargoAplicadoFolio(folio){
		alert("Cargo aplicado al Folio: "+folio);
}

function fError(error){
		alert(error);
}

function imprimir(forma){
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printFactibilidad';
         forma.submit();	
         forma.target = '_self';
         //forma.axn.value='resimpRow';
         //setTimeout("document.forms[0].submit()",1000)
}

function imprimirDocumento(forma){
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printFactibilidadDoc';
         forma.submit();	
         forma.target = '_self';
         //forma.axn.value='resimpRow';
         //setTimeout("document.forms[0].submit()",1000)
}

