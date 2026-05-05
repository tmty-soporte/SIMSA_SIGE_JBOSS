function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function deshabilitagiro(forma){
        if(forma.tarifa.value==-1){
		forma.giro.disabled=true;
		forma.giro.className="inputDis";
		forma.giro.value="-1";
                cuenta=forma.giro.disabled;
	}
	else{
		forma.giro.disabled=false;
		forma.giro.className="input";
	}

}

function fHabilitaCombos(forma){
if(forma.tarifa.value=="-1"){
		forma.giro.disabled=true;
		forma.giro.className="inputDis";
		forma.giro.value="-1";
	}
	else{
		//fDoGet('getSelect.do?axn=getTARID&trg=giro&rteInd='+forma.tarifa.value);
		//var vGiro = forma.giro.value;
		forma.giro.disabled=false;
		forma.giro.className="input";
		//alert(vGiro);
	}
}

function fHabilitaTipoEmpleado(forma){

	if(forma.tipoCuenta.value=="1"){
	    forma.tipoEmpleado.disabled=false;
	}
	else{
		forma.tipoEmpleado.disabled=true;
		forma.tipoEmpleado.value="-1";
	}
	
}

function validaImprimir(forma){
cad="";
band=true;

if(forma.tipoCuenta.value=="1"){
	    forma.tipoEmpleado.disabled=false;
	}
	else{
		forma.tipoEmpleado.disabled=true;
		forma.tipoEmpleado.value="-1";
	}

if(fvalNumericInt(forma.cicuitoHidraulico)!=true){band=false;cad+="*Circuito Hidraulico (Debe ser numérico)\n\n";}

if(forma.mesesAdeudoInicial.value=="" && forma.mesesAdeudoFinal.value==""){band=false;cad+="*Meses de Adeudo Inicial y Meses de Adeudo Final (Deben ser ingresados)\n\n";}
if(forma.mesesAdeudoInicial.value=="" && forma.mesesAdeudoFinal.value!=""){band=false;cad+="*Meses de Adeudo Inicial (No debe ser vacio)\n\n";}
if(forma.mesesAdeudoInicial.value!="" && forma.mesesAdeudoFinal.value==""){band=false;cad+="*Meses de Adeudo Final (No debe ser vacio)\n\n";}
if(fvalNumericInt(forma.mesesAdeudoInicial)!=true){band=false;cad+="*Meses de Adeudo Inicial (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.mesesAdeudoFinal)!=true){band=false;cad+="*Meses de Adeudo Final (Debe ser numérico)\n\n";}

if(forma.manzanaInicial.value=="" && forma.manzanaFinal.value!=""){band=false;cad+="*Manzana Inicial (No debe ser vacio)\n\n";}
if(forma.manzanaInicial.value!="" && forma.manzanaFinal.value==""){band=false;cad+="*Manzana Final (No debe ser vacio)\n\n";}
if(fvalNumericInt(forma.manzanaInicial)!=true){band=false;cad+="*Manzana Inicial (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.manzanaFinal)!=true){band=false;cad+="*Manzana Final (Debe ser numérico)\n\n";}

if(forma.consumoInicial.value=="" && forma.consumoFinal.value!=""){band=false;cad+="*Consumo Inicial (No debe ser vacio)\n\n";}
if(forma.consumoInicial.value!="" && forma.consumoFinal.value==""){band=false;cad+="*Consumo Final (No debe ser vacio)\n\n";}
if(fvalNumericInt(forma.consumoInicial)!=true){band=false;cad+="*Consumo Inicial (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.consumoFinal)!=true){band=false;cad+="*Consumo Final (Debe ser numérico)\n\n";}

if(forma.importeInicial.value=="" && forma.importeFinal.value!=""){band=false;cad+="*Importe Inicial (No debe ser vacio)\n\n";}
if(forma.importeInicial.value!="" && forma.importeFinal.value==""){band=false;cad+="*Importe Final (No debe ser vacio)\n\n";}
if(fvalNumericInt(forma.importeInicial)!=true){band=false;cad+="*Importe Inicial (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.importeFinal)!=true){band=false;cad+="*Importe Final (Debe ser numérico)\n\n";}


    if(parseInt(forma.mesesAdeudoInicial.value)>parseInt(forma.mesesAdeudoFinal.value)){band=false;cad+="*Meses de Adeudo Inicial debe ser menor o igual que Meses de Adeudo Final\n\n";}
	if(parseInt(forma.manzanaInicial.value)>parseInt(forma.manzanaFinal.value)){band=false;cad+="*Manzana Inicial debe ser menor o igual que Manzana Final\n\n";}
	if(parseInt(forma.consumoInicial.value)>parseInt(forma.consumoFinal.value)){band=false;cad+="*Consumo Inicial debe ser menor o igual que el Consumo Final\n\n";}
	if(parseInt(forma.importeInicial.value)>parseInt(forma.importeFinal.value)){band=false;cad+="*Importe Inicial debe ser menor o igual que el Importe Final\n\n";}
	if(forma.pdf[0].checked == false && forma.pdf[0].checked == false  ) {band=false;cad+="*Debe elegir un formato de Reporte\n\n";}
        if(band==true){
            
               if(forma.pdf[0].checked == true  ){       
                 fBtnPopUp( forma );}
               if(forma.pdf[1].checked == true ){
                 fReporteExcel(forma);}
}
if(band==false)
{alert("Verifique los siguientes campos:\n\n"+cad);}

//return band;
}

function fBtnPopUp( forma ){
            fOpenWinDialog(forma);
            forma.target = '_detail';
            forma.axn.value='self.find'; 
            forma.submit();
            forma.target = '_self';
}

function fOpenWinDialog( forma ){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var w=1200;  
        var h=1000;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
	return vent;
}

function fReporteExcel(forma){
        forma.target = '_blank';
        forma.axn.value = 'self.find';
        forma.submit();
        forma.target = '_self';
}

function fSeleccionAutomatica(forma){
forma.pdf[0].checked=true;
}

function fValidacionExtra(forma){
var band = true;
if(forma.tarifa.value == "-1"  && forma.sector.value == "-1" && forma.subsistema.value =="-1" && (forma.giro.value =="-1" || forma.giro.value == null))
{alert('Debe de seleccionar por lo menos un sector');band= false;}
if(forma.tarifa.value != "-1" && forma.subsistema.value == "-1")
{alert('Debe de seleccionar por lo menos un subsistema');band= false;}
return band;
}