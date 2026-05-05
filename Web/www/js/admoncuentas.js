function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

/*function fBtnDatosCons(forma){
	forma.axn.value = 'datosCons';
	forma.submit();
}*/

/*function fdeshabilita(forma){
	forma.botonGuardar.disabled=true;
    forma.imgBtn.src="img/botoneditar3.gif";
	forma.imgBtn.alt="";
}*/

function onEnterCuenta(forma,control){
    forma.botonGuardar.disabled = true;
    forma.imgBtn.src="img/botoneditar3.gif";
    if(window.event.keyCode=='13'){
        if(control=="accId" && forma.accId.value.length > 0) {
             if(fvalNumericInt(forma.accId)!= true){
                ALERTAGENERAL("El dato tiene que ser numérico");
             }else
                fBtnSubmit(forma,'findAccount');
        }else{ 
            forma.botonGuardar.disabled=true;
            
        }
    }else{
        forma.botonGuardar.disabled = true;
      
        return true;
    }
    return false;
}

/*function valCorregirCliente(forma){
	if(forma.cambiarCliente.checked){
		forma.clnId.disabled=false;
		forma.clnId.className="input";
	}
	else{
		forma.clnId.disabled=true;
		forma.clnId.className="input"
	}
}*/

/*function valCorregirLote(forma){
	if(forma.cambiarLote.checked){
		forma.lotId.disabled=false;
		forma.lotId.className="input";
	}
	else{
		forma.lotId.disabled=true;
		forma.lotId.className="input"
	}
}*/
/*function valCorregirCuentaAgrupada(forma){
	if(forma.cambiarAccIdGrouped.checked){
		forma.accIdGrouped.disabled=false;
		forma.accIdGrouped.className="input";
	}
	else{
		forma.accIdGrouped.disabled=true;
		forma.accIdGrouped.className="input"
	}
}*/
/*function valCorregirTipoCuenta(forma){
	if(forma.cambiarTipoCuenta.checked){
		forma.tipoCuenta.disabled=false;
		forma.tipoCuenta.className="input";
	}
	else{
		forma.tipoCuenta.disabled=true;
		forma.tipoCuenta.className="input"
	}
}*/
/*function valCorregirFechaGracia(forma){ NO BORRAR
	if(forma.tipoCuenta4e.value=="1"){
		if(forma.cambiarFechaGracia.checked){
			forma.cambiarFechaGracia.value="1";
			//forma.fechaGracia4e.disabled=false;
			//forma.fechaGracia4e.className="input";
			
			document.forms[0].calendario.disabled=false;
			forma.fechaGracia4e.value=fechaAux;
			
			
		}
		else{
			forma.cambiarFechaGracia.value="0";
			fechaAux = forma.fechaGracia4e.value;
			forma.fechaGracia4e.value="";
			//forma.fechaGracia4e.disabled=true;
			//forma.fechaGracia4e.className="inputDis";
			document.forms[0].calendario.disabled=true;
		}
	}
	else{
		forma.cambiarFechaGracia.checked=false;
		ALERTAGENERAL("El tipo de cuenta debe ser EMPLEADO para tener Fecha de Gracia");
	}
	//forma.fechaGracia4e.value="";
}*/
/*
var fechaAux="";
function limpiaFecha(forma){
if(!isEmployeeId(forma.tipoCuenta4e.value)){
	//forma.cambiarFechaGracia.disabled=true;
	document.forms[0].calendario.disabled=true;
	fechaAux = forma.fechaGracia4e.value;
	forma.fechaGracia4e.value="";
	forma.userId4e.value="";
}
else{
	forma.fechaGracia4e.value=fechaAux;
	//forma.cambiarFechaGracia.disabled=false;
	document.forms[0].calendario.disabled=false;
}
}
*/

function isEmployeeId(num){
    var idsEmp = document.getElementById("tiposEmpleado").value;
    var idsEmpArr = idsEmp.split(",");
    for (i = 0; i<idsEmpArr.length ; i++)
        if(idsEmpArr[i] == num)
            return true;
}

function valCorregirNomina(forma){
    if(isEmployeeId(forma.tipoCuenta4e.value)){
        if(forma.cambiarNomina.checked==true && forma.userId4e.disabled==true){
            forma.userId4e.disabled=false;
            forma.userId4e.className="input";
            forma.cambiarNomina.value="marked";
        }else if(forma.cambiarNomina.checked==false && forma.userId4e.disabled==false){
            forma.userId4e.value = "";
            forma.userId4e.disabled=true;
            forma.userId4e.className="inputDis";
            forma.cambiarNomina.value="unmarked";
        }
    }
    else{
        forma.cambiarNomina.checked=false;
        ALERTAGENERAL("El tipo de cuenta debe ser EMPLEADO para ingresar una Nomina");
    }
}

function verifyNominaField(forma){
    if(isEmployeeId(forma.tipoCuenta4e.value)){
        forma.cambiarNomina.disabled = false;
        forma.cambiarNomina.value="unmarked";
    }else{
        forma.userId4e.value = "";
        forma.userId4e.disabled=true;
        forma.cambiarNomina.checked=false;
        forma.userId4e.className="inputDis";
        forma.cambiarNomina.value="unmarked";
    }
}

function fBtnEncuentraCliente(forma){
	fBtnSubmit(forma,'guardaForma');
    forma.clnId.value="";
        addNewField(forma,"fieldRet","clnId");
        addNewField(forma,"axnRet","cargaForma");
        addNewField(forma,"actionRet","admoncuentas.do");
    forma.action='clnLookUp.do';
    forma.axn.value='';
    forma.submit();
}



/*function fBtnEncuentraLote(forma){ NO BORRAR
	fBtnSubmit(forma,'guardaForma');
    forma.clnId.value="";
        addNewField(forma,"fieldRet","localizacion");
        addNewField(forma,"axnRet","cargaForma");
        addNewField(forma,"actionRet","admoncuentas.do");
    forma.action='ligarLotes.do';
    forma.axn.value='';
    forma.submit();
}*/

function fBtnEncuentraMedidor(forma){
	fBtnSubmit(forma,'guardaForma');
    forma.metId.value="";
        addNewField(forma,"fieldRetMetId","metId");
        addNewField(forma,"axnRet","cargaForma");
        addNewField(forma,"actionRet","admoncuentas.do");
    forma.action='metLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraMedidor4e(forma){
	forma.llamaLupaMedidor.value="1";
	forma.llamaLupaCuentaEntrega.value="0";
	fBtnSubmit(forma,'guardaForma4e');
    forma.meterId4e.value="";
        addNewField(forma,"fieldRetMetId","meterId4e");
		addNewField(forma,"fieldRetMbrId","marca4e");
        addNewField(forma,"axnRet","cargaForma4e");
        addNewField(forma,"actionRet","admoncuentas.do");
    forma.action='metLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraCuenta4e(forma){
	forma.llamaLupaMedidor.value="0";
	forma.llamaLupaCuentaEntrega.value="1";
	fBtnSubmit(forma,'guardaForma4e');
	forma.accIdGrouped.value="";
	addNewField(forma,"fieldRet","accIdGrouped");
	addNewField(forma,"axnRet","cargaForma4e");
	addNewField(forma,"actionRet","admoncuentas.do");
	forma.action='accLookUp.do';
	forma.axn.value='';
	forma.submit();
}


function validaBusqueda(forma){
band=true;
cad="";
if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
var accId = parseInt(forma.accId.value);
if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)<br>";}
if(fvalNumericInt(forma.clnId)!=true){band=false;cad+="*Cliente (Debe ser numérico)<br>";}
var clnId = parseInt(forma.clnId.value);
if(clnId==0){band=false;cad+="*Cliente (Debe ser mayor que 0)<br>";}
if(fvalNumericInt(forma.manzana)!=true){band=false;cad+="*Manzana (Debe ser numérico)<br>";}
if(fvalNumericInt(forma.lote)!=true){band=false;cad+="*Lote (Debe ser numérico)<br>";}
if(fvalNumericInt(forma.fraccion)!=true){band=false;cad+="*Fracción (Debe ser numérico)<br>";}
if(fvalNumericInt(forma.ctohdr)!=true){band=false;cad+="*Circuito Hidraulico (Debe ser numérico)<br>";}
if(fvalNumericInt(forma.numero)!=true){band=false;cad+="*Número (Debe ser numérico)<br>";}
if(band==false)
{
	ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
	return false;
}
else
       {
        forma.botonejecutar.disabled=true;
	return true;}
}

function fBtnEdita(forma){
var iFlag = 0;

	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){ 
				var sTmp = elems[i].value;
				var sSepara = sTmp.split("_")[1];
				iFlag++;
			
			}
		}
	}
	if(iFlag == 1){
		if(sSepara=="ACTIVO"){
			forma.axn.value = 'self.edit';
			forma.target = '_self';
			forma.submit();
		}
		else
			ALERTAGENERAL("Edición imposible,la cuenta se encuentra INACTIVA, favor de verificar");
	}else{  
		ALERTAGENERAL("Seleccione solamente un registro.");
	}
}

function fvalidaGuardar(forma,cuenta){
band=true; 
cad="";

if(fvalNumericInt(forma.accIdGrouped)!=true){band=false;cad+="*Cuenta de Entrega (Debe ser numérico)<br>";}
if(forma.diametroToma4e.value=="-1"){band=false;cad+="*Diametro de Toma (No debe ser vacío)<br>";}
//if(forma.accIdGrouped.value==""){band=false;cad+="*Cuenta de Entrega (No debe ser vacío)<br>";}
if(forma.accIdGrouped.value==cuenta){band=false;cad+="*Cuenta de Entrega(No puede ser la de propia cuenta)<br>";}
if(forma.direccionEntrega4e.value=="" && forma.accIdGrouped.value!=""){band=false;cad+="*Direccion de Entrega (No debe ser vacío)<br>";}
	if(!isEmployeeId(forma.tipoCuenta4e.value)){
            if(forma.userId4e.value!=""){
                band=false;cad+="*Nomina (Debe ser vacío ya que el tipo de cuenta no es EMPLEADO)<br>";
            }
	}
	else{
	 //if(fvalNumericInt(forma.userId4e)!=true){band=false;cad+="*Nomina (Debe ser numérico)<br>";}
             if(forma.cambiarNomina.checked==true && forma.userId4e.value==""){
                band=false;cad+="*Nomina (No Debe ser vacío)<br>";
            }
	}
	if(band==false)
	{
		ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
		return false;
	}
	else{
            forma.axn.value='self.update';
            forma.submit();
            return true;
        }	
}

function fCuentaAsignada(userId,accId){
		ALERTAGENERAL("La prestacion del empleado "+userId+" ya esta asignada a la cuenta "+accId+ " Favor de verificar");
}
function fEmpleadoInexistente(empleado){
ALERTAGENERAL(empleado);
}

function fCuentaInexistente(cuenta){
ALERTAGENERAL(cuenta);
}

function fMedidorAsignado(cadena){
		ALERTAGENERAL(cadena);
}

function fLimp(forma){
forma.fechaGracia4e.value="";
}

function fBtnCancelar(forma){
forma.axn.value='find';
forma.submit();
}

function fBtnEncuentraCuenta(forma){
fBtnSubmit(forma,'guardaForma');
forma.accId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","cargaForma");
addNewField(forma,"actionRet","admoncuentas.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnPopUp( forma ){
	var w=997;  
	var h=524;
	var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
	var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
	var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
    window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
    forma.target = '_detail';
    forma.axn.value = 'cambiarServicios';
    forma.submit();
    forma.target = '_self';
}

function fChangeComboTarifa(forma){       
    forma.axn.value = 'cambiarServicios';
    forma.submit();
    forma.target = '_self';
}


function HabilitaCheck(valor,forma){
var elems = forma.elements;
    for(var j = 0; j<elems.length; j++ ){
		if(elems[j].type == 'checkbox' && elems[j].name != 'cbAll'){
			var cbIdTmp = elems[j].value;
			var sSepara = cbIdTmp.split("=")[1];
			sSepara = sSepara.split("}")[0];
			if(valor == sSepara){
				elems[j].checked=true;		
			}		
		}
	}	

   /* for(var j = 0; j<document.forms[0].cbId.length; j++ ){
		var cbIdTmp = document.forms[0].cbId[j].value;
		var sSepara = cbIdTmp.split("=")[1];
		sSepara = sSepara.split("}")[0];
		if(valor == sSepara){
			document.forms[0].cbId[j].checked=true;		
		}
	}	*/

}

function fBtnGuardarServicios(forma){

if(forma.tarifa4e.value=="-1")
		ALERTAGENERAL("*Tarifa (Debe seleccionar al menos una tarifa)");
	else{

			var iFlag = 0;
			var imprime=0;
			
				var elems = forma.elements;
				for(var i = 0; i < elems.length; i++){
					if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
						if(elems[i].checked) iFlag++;
						
					}
				}
				if(iFlag >= 1){
						forma.axn.value = 'guardarServicios';
						forma.submit();
				}
				else
					ALERTAGENERAL("*Servicios (Debe seleccionar al menos un servicio)");	

				}
	//forma.target = window.opener.name = "_winMain";

	/*if(forma.tarifa4e.value=="-1")
		ALERTAGENERAL("*Tarifa (Debe seleccionar al menos una tarifa)");
	else{
			var conElems = 0;
			for(var j = 0; j<document.forms[0].cbId.length; j++ ){
				if(document.forms[0].cbId[j].checked==true)
					conElems++;
			}
			if(conElems>0){
				forma.axn.value = 'guardarServicios';
				forma.submit();
			}
			else
				ALERTAGENERAL("*Servicios (Debe seleccionar al menos un servicio)");
	}*/
	
	//window.close();
	
}

function cerrarPopUp(){
 window.close();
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
if(forma.tarifa.value==-1){
		forma.giro.disabled=true;
		forma.giro.className="inputDis";
		forma.giro.value="-1";
	}
	else{
		//fDoGet('getSelect.do?axn=getTARID&trg=giro&rteInd='+forma.tarifa.value);
		//var vGiro = forma.giro.value;
		forma.giro.disabled=false;
		forma.giro.className="input";
		//ALERTAGENERAL(vGiro);
	}
}

function fDeshabilitaLocalizacion(forma){
	if(forma.subsistema.value == "-1" || forma.sector.value == "-1"){
	 forma.manzana.disabled=true;
	 forma.manzana.className="inputDis";
	 forma.manzana.value="";
	 forma.lote.disabled=true;
	 forma.lote.className="inputDis";
	 forma.lote.value="";
	 forma.fraccion.disabled=true;
	 forma.fraccion.className="inputDis";
	 forma.fraccion.value="";
	}
	else{
		 forma.manzana.disabled=false;
		 forma.manzana.className="input";
		 if(forma.manzana.value==""){
		   forma.lote.disabled=true;
		   forma.lote.className="inputDis";
		   forma.lote.value="";
		   forma.fraccion.disabled=true;
		   forma.fraccion.className="inputDis";
		   forma.fraccion.value="";		
		 }
		 else{
			forma.lote.disabled=false;
		    forma.lote.className="input";
			if(forma.lote.value==""){
			   forma.fraccion.disabled=true;
			   forma.fraccion.className="inputDis";
			   forma.fraccion.value="";					
			}
			else{
			   forma.fraccion.disabled=false;
			   forma.fraccion.className="input";			
			}
		  }
	}
}
function fNoVacio(forma){
if(forma.accId.value == "" && forma.clnId.value == "" && forma.estatus.value == ' ' && forma.tipoCuenta.value == "-1" && 
   forma.claseCuenta.value == "-1" && forma.tarifa.value == "-1" /*&& forma.userId.value == ""*/ && forma.metId.value == "" && 
   forma.direccionEntrega.value == "" && forma.nombre.value == "" && forma.rfc.value == "" && forma.apPaterno.value == "" && 
   forma.curp.value == "" && forma.apMaterno.value == "" && forma.tipoCliente.value == ' ' && forma.subsistema.value == "-1" &&
   forma.sector.value == "-1" && forma.ctohdr.value == "" && forma.calle.value == "" && forma.numero.value == "" && 
   forma.numCatastral.value == "" && forma.colonia.value == "-1" && forma.tieneMedidor.value == ' ' && forma.ultimoPeriodo.value == ' '  ){
   ALERTAGENERAL('Debe de ingresar por lo menos un filtro para realizar la búsqueda');
   return false;}
else
   return true;
}
function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        if(fNoVacio(forma)){
            if(validaBusqueda(forma))
                fBtnSubmit(forma,'find')
                         }
       return false
    }
   return true
}

$(document).ready(function() {
	var table = $('#gridTable1').DataTable({
		 "paging": false,
		 "searching": false
	}).columns.adjust();
});
