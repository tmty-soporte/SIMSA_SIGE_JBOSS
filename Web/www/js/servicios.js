function fvalBuscar(forma){
 return true;
 
}
function fValida(forma){
	return true;
}

function fBtnEditarSolicitud(forma){
    forma.subsistema.value = document.forms[0].subsistema.value;
    forma.sector.value = document.forms[0].sector.value;
    forma.codigoPostal.value = document.forms[0].codigoPostal.value;
    forma.clnDirFisAux.value=forma.clnDirFis.value;
    if(forma.irregular.checked){forma.irregular.value = 1;}
    band=true;
    var cad="";
    if(forma.colonia.value=="-1"){band=false;cad+="*Colonia (No debe ser vacío)<br>";}
    if(forma.calle.value==""){band=false;cad+="*Calle (No debe ser vacío)<br>";}
    if(toNumber(document.getElementById(objName.FlagName()).value) == 0){band=false;cad+="*Calle (No es correcto)<br>";}
    if(document.getElementById(objName.FlagName()).value == 0){cad+="*El nombre de la calle no es valido<br>";}
    if(forma.lote.value==""){band=false;cad+="*Número (No debe ser vacío)<br>";}
    if(forma.colonia.value==""){band=false;cad+="*Colonia (No debe ser vacío)<br>";}
    //if(fvalidarCaracter(forma.calle,         'direccion') !=true){band=false;cad+="*Calle (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.claveCatastral,    'numerico') !=true){band=false;cad+="*No  Catastro (Debe ser numérico)<br>";}
    if(fvalidarCaracter(forma.lote,              'numerico') !=true){band=false;cad+="*Número (Debe ser numérico)<br>";}
    if(fvalidarCaracter(forma.colindanciaNorte,'direccion') !=true){band=false;cad+="*Colindancia Norte (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaSur,  'direccion') !=true){band=false;cad+="*Colindancia Sur (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaOeste,'direccion') !=true){band=false;cad+="*Colindancia Oeste (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaEste, 'direccion') !=true){band=false;cad+="*Colindancia Este (Debe ser alfabético)<br>";}
    isAlfaNum(forma.num);
    if(forma.tipoInterior.value!="-1" && forma.num.value!="" && !isAlfaNum(forma.num)){band=false;cad+="*Numero Interior (Debe ser alfanumérico)";}
    if(forma.colonia.value!="-1")
    {
        if(forma.subsistema.value == ""  || forma.subsistema.value == "-1"){band=false;cad+="*Oficina (No debe ser vacío)<br>";}
        if(forma.sector.value == ""  || forma.sector.value == "-1"){band=false;cad+="*Sector (No debe ser vacío)<br>";}
    }
    /*else
    {
        if(forma.subsistema.value != ""){band=false;cad+="*Subsistema (Debe ser vacío)<br>";}
        if(forma.sector.value != ""){band=false;cad+="*Sector (Debe ser vacío)<br>";}
    }*/
    if(band==true){
        if(forma.tarifa.value=="-1")ALERTAGENERAL("*Tarifa (Debe seleccionar al menos una tarifa)");
        if(forma.contType.value=="-1")ALERTAGENERAL("*Tipo Contrato (Debe seleccionar al menos un Tipo de contrato)");
        if(forma.metConstruidos.value=="-1")ALERTAGENERAL("*Rango Construccion (Debe seleccionar al menos un rango)");
        if(forma.metTuberia.value=="-1")ALERTAGENERAL("*Rango Tuberia (Debe seleccionar al menos un rango)");
        else
        {
            var iFlag = 0;    
            var elems = forma.elements;
            for(var i = 0; i < elems.length; i++)
            {
                
                if(elems[i].type == 'checkbox' && elems[i].name == 'cbId')
                {
                    if(elems[i].checked) iFlag++;
                }
            }
            if(iFlag >= 1){
                forma.axn.value = 'updteReq';
                forma.submit();
                forma.target = '_self';
                return true;
            }
            else
                ALERTAGENERAL("*Servicios (Debe seleccionar por lo menos UN CONCEPTO)");	
        }
    }
    else 
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
    return false;
}

function fBtnValBuscarCuenta(event, forma){
	if( obtenTecla(event) =='13'){
     band=true;
     cad="";
     if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
     if(forma.accId.value==""){band=false;cad+=" La Cuenta (No debe ser vacío)<br>";}
     if(band==true)
      fBtnSubmit(forma,'findAccount');
  else 
      {ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);fBtnSubmit(forma,'nada');}
}
}

function fBtnValBuscarCliente(event, forma){
	if( obtenTecla(event) =='13'){
     band=true;
     cad="";
     if(fvalNumericInt(forma.clnId)!=true){band=false;cad+="*Cliente (Debe ser numérico)<br>";}
     if(forma.clnId.value==""){band=false;cad+="*Cliente (No debe ser vacío)<br>";}
     if(band==true)
      fBtnSubmit(forma,'factRow');
  else 
      {ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);fBtnSubmit(forma,'nada');}
}
}

function fBtnEncuentraCuenta(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findAccount");
    addNewField(forma,"actionRet","servicios.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraCliente2(forma){
    forma.clnId.value="";
    forma.cbanonimo.checked=false;
    addNewField(forma,"fieldRet","clnId");
    addNewField(forma,"axnRet","factibilidad");
    addNewField(forma,"actionRet","servicios.do");
    addNewField(forma,"check","1");
    forma.action='clnLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnGenMensualidad(forma){

	fBtnSubmit(forma,'cmenRow');
}

function fBtnGenFactibilidad(forma){
    cad="";
    band=true;
    if(forma.enganche.value==""){band=false;cad+="*Enganche (No debe ser vacío)<br>";}
    if(fvalidarCaracter(forma.enganche,'flotante')!=true){band=false;cad+="*Enganche (Debe ser flotante)<br>";}
    if(forma.numMensualidad.value==""){band=false;cad+="*No de Mensualidades (No debe ser vacío)<br>";}
    if(fvalNumericInt(forma.numMensualidad)!=true){band=false;cad+="*No de Mensualidades (Debe ser numérico)<br>";}
    if(forma.intMensual.value==""){band=false;cad+="*Intereses Mensuales (No debe ser vacío)<br>";}
    if(fvalidarCaracter(forma.intMensual,'flotante')!=true){
        band=false;
        cad+="*Intereses Mensuales (Debe ser flotante)<br>";
    }
    else{
     if(forma.intMensual.value>100){
      band=false;cad+="*El interes no puede superar el 100%<br>";}
  }
  if(forma.monMensual.value==""){band=false;cad+="*Monto Mensual (No debe ser vacío)<br>";}
  if(fvalidarCaracter(forma.monMensual,'flotante')!=true){band=false;cad+="*Monto mensual (Debe ser flotante)<br>";}
  if(band==true){fBtnSubmit(forma,'genFact');}
  else 
     ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);

}

function fBtnGuardar(forma){
    fBtnSendSelf(forma);

}

function fBtnSendSelf(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.axn.value='self.insert';
			forma.submit();
		}
	}else{
		ALERTAGENERAL('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
	}
	return false;
}

function fBtnRecalcular(forma){
    var monto=0;
    var cadena="";
    cad="";
    band=true;

    for(var i = 1; i <= forma.numMensualidad.value; i++){
     cadena="monto"+i;
     if(fvalidarCaracter(document.getElementById(cadena),'flotante')!=true){band=false;cad+="*Monto mensual "+i+" (Debe ser flotante)<br>";}
     if(document.getElementById(cadena).value==""){band=false;cad+="*Monto mensual "+i+" (No debe ser vacío)<br>";}
     cadena="";
 }

 if(band==true){
     for(var i = 1; i <= forma.numMensualidad.value; i++){
      cadena="monto"+i;
      monto+= parseFloat(document.getElementById(cadena).value);
      cadena="";
  }	
  monto+= parseFloat(forma.enganche.value);
  
  var lenghtDecimales = 0;
  var sMonto = "";
  sMonto = ""+monto;
  var entero = "";
  var decimales = "";
  var lenghtMonto = sMonto.length;
  var totalFinal = Math.round(monto * Math.pow(10, 2)) / Math.pow(10, 2);
  var residuo = ((totalFinal/100));
  var mod = totalFinal%100;
  var cadmod="";
  cadmod=""+mod;
  var band3=0;
  var lenghtMod = cadmod.length;
  
  for(var i=0;i<lenghtMod;i++){
     if(cadmod.charAt(i)==".")
      band3=1;
}		
var res="";
res=""+totalFinal;
var residuo2="";
residuo2=""+residuo;
var punto2=0;
var band2=0;
var lenghtResiduo2 = residuo2.length;
for(var i=0;i<lenghtResiduo2;i++){
 if(residuo2.charAt(i)==".")
  band2=1;
}		
var punto = 0;
for(var k=0;k<lenghtMonto;k++){
 if(res.charAt(k)=='.')
  punto++;
}
for(var k=0;k<lenghtMonto;k++){
 if(res.charAt(k)=='.' || punto==0 && lenghtDecimales<3){
  decimales=""+(decimales+(res.charAt(k)));
  lenghtDecimales++;
  punto=0;
}
else
  if(punto==1)
   entero=""+(entero+sMonto.charAt(k));

}
var p=0;
for(var k=0;k<decimales.length;k++)
 p++;

var cont = 0;
var numDig=entero.length;
var nuevoEntero="";
var invEnt=""
for(var i=numDig-1;i>=0;i--){
  if(cont==3){
   nuevoEntero=""+(nuevoEntero)+","+entero.charAt(i);
   cont=0;
}	
else
   nuevoEntero=""+(nuevoEntero)+entero.charAt(i);
cont++;
}
for(var i=nuevoEntero.length;i>=0;i--){
  invEnt=""+(invEnt)+nuevoEntero.charAt(i);
}
if(band3==0){
 var cont = 0;
 var nuevoEntero="";
 var invEnt=""
 for(var i=res.length-1;i>=0;i--){
  if(cont==3){
   nuevoEntero=""+(nuevoEntero)+","+res.charAt(i);
   cont=0;
}	
else
   nuevoEntero=""+(nuevoEntero)+res.charAt(i);
cont++;
}
for(var i=nuevoEntero.length;i>=0;i--){
  invEnt=""+(invEnt)+nuevoEntero.charAt(i);
}
forma.total.value="$"+(invEnt)+".00";
}
else
   if(p==2)
     forma.total.value="$"+(invEnt+decimales)+"0";
 else	
    forma.total.value="$"+(invEnt+decimales);
}
else ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);	
}
//////Funciones para Alta de Contrato Selene Olvera/////////////////////////
function fBtnEncuentraCliente(forma){
    forma.numcliente.value="";
    addNewField(forma,"fieldRet","numcliente");
    addNewField(forma,"axnRet","findClient");
    addNewField(forma,"actionRet","servicios.do");
    addNewField(forma,"checkCuenta",forma.anonimo.value);
    forma.action='clnLookUp.do';
    forma.axn.value='';
    forma.submit();
}
function onEnterCliente(event, forma,control){
    //forma.botonGuardar.disabled = true;
    //forma.imgBtn.src="img/botonguardar3.gif";
    if( obtenTecla(event) =='13'){
        if(control=="numcliente" && forma.numcliente.value.length > 0) {
         if((fvalNumericInt(forma.numcliente)!= true) || (forma.numcliente.value == "0")){
            ALERTAGENERAL("El dato tiene que ser numérico y mayor que cero");
        }else
        fBtnSubmit(forma,'findClient');
    }else{ 
            //forma.botonGuardar.disabled=true;
            //forma.imgBtn.src="img/botonguardar3.gif";
        }
    }else{
        //forma.botonGuardar.disabled = true;
        //forma.imgBtn.src="img/botonguardar3.gif";
        return true;
    }
    return false;
} 

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){
        fBtnValBuscarCuenta(forma);
        return false
    }
    return true  
}

function fBtnEncuentraCuentaDirEntrega(forma){
    forma.clnDirFisAux.value=forma.clnDirFis.value;
    if(forma.irregular.checked==true)
        forma.checkIrregular.value="1";
    else
        forma.checkIrregular.value="0";
    fBtnSubmit(forma,'guardaForma');
    forma.cuenta.value="";
    addNewField(forma,"fieldRet","cuenta");
    addNewField(forma,"axnRet","findAccDirEntrega");
    addNewField(forma,"actionRet","servicios.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}
function fBtnValBuscarCuentaDirEntrega(event, forma){ //esta funci?n se dej? de usar
    if( obtenTecla(event) =='13'){
        band=true;
        cad="";
        if(fvalNumericInt(forma.cuenta)!=true){
            band=false;
            cad+=" La Cuenta (Debe ser numérico)<br>";
        } if(forma.cuenta.value==""){
            band=false;
            cad+=" La Cuenta (No debe ser vacío)<br>";
        } if(band==true)
        fBtnSubmit(forma,'findAccDirEntrega');
        else {
            ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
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

        /*if(forma.cmbDirEnt.checked){
            forma.botonBuscar.disabled=false;
            forma.imgBtn.src="img/botonencontrar1.gif";
            forma.imgBtn.alt="Encontrar";	
	}else{
            forma.botonBuscar.disabled=true;
            forma.imgBtn.src="img/botonencontrar3.gif";
            forma.imgBtn.alt="";
        }*/
   /* if(forma.cmbDirEnt.checked){
        forma.cuenta.disabled=false;
        forma.cuenta.readOnly=false;
        forma.cuenta.className="input";
        forma.botonBuscar.disabled=false;
        forma.imgBtn.src="img/botonencontrar1.gif";
        forma.clnDirFis.className="input";
    }else{
        forma.cuenta.className="inputDis";
        forma.cuenta.disabled=true;
        forma.cuenta.readOnly=true;
        forma.botonBuscar.disabled=true;
        forma.imgBtn.src="img/botonencontrar1.gif";
        forma.cuenta.className="input";	
    }*/
}
function fBtnGuardarDtsPred(forma){  

  forma.subsistema.value = document.forms[0].subsistema.value;
  forma.sector.value = document.forms[0].sector.value;
  forma.codigoPostal.value = document.forms[0].codigoPostal.value;
  
  if(forma.irregular.checked){forma.irregular.value = 1;}
  
  band=true;
  var cad="";
  if(forma.colonia.value=="-1")									{band=false;cad+="*Colonia (No debe ser vacío)<br>";}
  if(forma.calle.value=="")                                       {band=false;cad+="*Calle                 (No debe ser vacío)<br>";}
  //  if(forma.codigoPostal.value== "")                               {band=false;cad+="*Codigo Postal              (No debe ser vacío)<br>";}
   // if(forma.num.value=="")                                         {band=false;cad+="*Número Interior                (No debe ser vacío)<br>";}
    //if(forma.claveCatastral.value=="")                              {band=false;cad+="*No de Catastro           (No debe ser vacío)<br>";}
    if(forma.lote.value=="")                                        {band=false;cad+="*Número                (No debe ser vacío)<br>";}
    if(forma.colonia.value=="")                                     {band=false;cad+="*Colonia               (No debe ser vacío)<br>";}
    //if(forma.colindanciaNorte.value=="")                            {band=false;cad+="*Colindancia Norte       (No debe ser vacío)<br>";}
    //if(forma.colindanciaSur.value=="")                              {band=false;cad+="*Colindancia Sur          (No debe ser vacío)<br>";}
    //if(forma.colindanciaOeste.value=="")                            {band=false;cad+="*Colindancia Oeste      (No debe ser vacío)<br>";}
    //if(forma.colindanciaEste.value=="")                             {band=false;cad+="*Colindancia Este         (No debe ser vacío)<br>";}
    if(fvalidarCaracter(forma.calle,         'direccion') !=true){band=false;cad+="*Calle                    (Debe ser alfabético)<br>";}
  //  if(fvalidarCaracter(forma.codigoPostal,      'numerico') !=true){band=false;cad+="Código Postal              (Debe ser numérico)<br>";}
    //if(fvalidarCaracter(forma.num,               'numerico') !=true){band=false;cad+="*Número Interior       (Debe ser numérico)<br>";}
    if(fvalidarCaracter(forma.claveCatastral,    'numerico') !=true){band=false;cad+="*No  Catastro          (Debe ser numérico)<br>";}
    if(fvalidarCaracter(forma.lote,              'numerico') !=true){band=false;cad+="*Número                (Debe ser numérico)<br>";}
    if(fvalidarCaracter(forma.colindanciaNorte,'direccion') !=true){band=false;cad+="*Colindancia Norte      (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaSur,  'direccion') !=true){band=false;cad+="*Colindancia Sur        (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaOeste,'direccion') !=true){band=false;cad+="*Colindancia Oeste      (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaEste, 'direccion') !=true){band=false;cad+="*Colindancia Este       (Debe ser alfabético)<br>";}
    if(fTrim(forma.calle.value) != true){band=false;cad+="*Calle (No debe ser vacío)<br>";}
    if(forma.tipoInterior.value!="-1" && forma.num.value==""){band=false;cad+="*Numero Interior (Debe de Ingresar un número)";}
    if(forma.colonia.value!="-1"){
      if(forma.subsistema.value == "" || forma.subsistema.value == "-1"){band=false;cad+="*Oficina (No debe ser vacío)<br>";}
      if(forma.sector.value == "" || forma.sector.value == "-1"){band=false;cad+="*Sector (No debe ser vacío)<br>;"}
  }
	/*else{
		if(forma.subsistema.value != ""){band=false;cad+="*Subsistema (Debe ser vacío)<br>";}
		if(forma.sector.value != ""){band=false;cad+="*Sector (Debe ser vacío)<br>";}
	}*/
    if(band==true){
        forma.axn.value = 'direccionPred';
        forma.submit();
    }else ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);    
}      


function fBtnGuardarDirPred(forma){       
    forma.numcliente.value = document.getElementById("clnid").innerHTML;
    forma.axn.value = 'direccionPred';
    forma.submit();
    forma.target = '_self';
}

function fChangeComboTarifa(forma){
    if(forma.irregular.checked==true)
        forma.checkIrregular.value="1";
    else
        forma.checkIrregular.value="0";
    forma.clnDirFisAux.value=forma.clnDirFis.value;
    forma.axn.value = 'conceptosContrato';
    forma.submit();
    forma.target = '_self';
}

function fBtnGuardarSolicitud(forma){
//////////
forma.subsistema.value = document.forms[0].subsistema.value;
forma.sector.value = document.forms[0].sector.value;
forma.codigoPostal.value = document.forms[0].codigoPostal.value;
forma.clnDirFisAux.value=forma.clnDirFis.value;
if(forma.irregular.checked){forma.irregular.value = 1;}
band=true;
var cad="";
if(forma.colonia.value=="-1"){band=false;cad+="*Colonia (No debe ser vacío)<br>";}
if(forma.calle.value==""){band=false;cad+="*Calle (No debe ser vacío)<br>";}
if(toNumber(document.getElementById(objName.FlagName()).value) == 0){band=false;cad+="*Calle (No es correcto)<br>";}
if(document.getElementById(objName.FlagName()).value == 0){cad+="*El nombre de la calle no es valido<br>";}
if(forma.lote.value==""){band=false;cad+="*Número (No debe ser vacío)<br>";}
if(forma.colonia.value==""){band=false;cad+="*Colonia (No debe ser vacío)<br>";}
    //if(fvalidarCaracter(forma.calle,         'direccion') !=true){band=false;cad+="*Calle (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.claveCatastral,   'numerico') !=true){band=false;cad+="*No  Catastro (Debe ser numérico)<br>";}
    if(fvalidarCaracter(forma.lote,             'numerico') !=true){band=false;cad+="*Número (Debe ser numérico)<br>";}
    if(fvalidarCaracter(forma.colindanciaNorte,'direccion') !=true){band=false;cad+="*Colindancia Norte (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaSur,  'direccion') !=true){band=false;cad+="*Colindancia Sur (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaOeste,'direccion') !=true){band=false;cad+="*Colindancia Oeste (Debe ser alfabético)<br>";}
    if(fvalidarCaracter(forma.colindanciaEste, 'direccion') !=true){band=false;cad+="*Colindancia Este (Debe ser alfabético)<br>";}
    isAlfaNum(forma.num);
    if(forma.tipoInterior.value!="-1" && forma.num.value!="" && !isAlfaNum(forma.num)){band=false;cad+="*Numero Interior (Debe ser alfanumérico)";}
    if(forma.colonia.value!="-1")
    {
        if(forma.subsistema.value == ""  || forma.subsistema.value == "-1"){band=false;cad+="*Oficina (No debe ser vacío)<br>";}
        if(forma.sector.value == ""  || forma.sector.value == "-1"){band=false;cad+="*Sector (No debe ser vacío)<br>";}
    }
    /*else
    {
        if(forma.subsistema.value != ""){band=false;cad+="*Subsistema (Debe ser vacío)<br>";}
        if(forma.sector.value != ""){band=false;cad+="*Sector (Debe ser vacío)<br>";}
    }*/
    if(band==true){
        if(forma.tarifa.value=="-1")ALERTAGENERAL("*Tarifa (Debe seleccionar al menos una tarifa)");
        if(forma.contType.value=="-1")ALERTAGENERAL("*Tipo Contrato (Debe seleccionar al menos un Tipo de contrato)");
        if(forma.metConstruidos.value=="-1")ALERTAGENERAL("*Rango Construccion (Debe seleccionar al menos un rango)");
        if(forma.metTuberia.value=="-1")ALERTAGENERAL("*Rango Tuberia (Debe seleccionar al menos un rango)");
        else
        {
            var iFlag = 0;    
            var elems = forma.elements;
            for(var i = 0; i < elems.length; i++)
            {
                
                if(elems[i].type == 'checkbox' && elems[i].name == 'cbId')
                {
                    if(elems[i].checked) iFlag++;
                }
            }
            if(iFlag >= 1){
                forma.axn.value = 'inserReq';
                forma.submit();
                forma.target = '_self';
                return true;
            }
            else
                ALERTAGENERAL("*Servicios (Debe seleccionar por lo menos UN CONCEPTO)");	
        }
    }
    else 
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
    return false;
}

function fBtnAnonimo(forma){  
    if(forma.cbanonimo.checked){
        forma.anonimo.value = "true";
        //if(forma.axn.value != 'anonimo'){
            /*forma.axn.value = 'anonimo'; 2
            forma.submit();
            forma.target = '_self';*/
        //}
        /*else{
            forma.botonGuardar.disabled = false;
            forma.imgBtn.src="img/botonguardar1.gif";
            forma.numcliente.value = forma.numclienteAnon.value;
            document.getElementById("nombre").innerHTML = "Anonimo " + forma.numclienteAnon.value;
        }*/
    }
    else{
        forma.anonimo.value = "false";
       /* forma.botonGuardar.disabled = true; 2
        forma.imgBtn.src="img/botonguardar3.gif";
        forma.numclienteAnon.value = forma.numcliente.value;
        forma.numcliente.value = "";
        document.getElementById("nombre").innerHTML = "";*/
    }
}

function HabilitaCheck(forma,agua,drenaje,saneamiento){

	for(var j = 0; j<document.forms[0].cbId.length; j++ ){
		var cbIdTmp = document.forms[0].cbId[j].value;
		if(cbIdTmp == agua || cbIdTmp == drenaje || cbIdTmp == saneamiento)
			document.forms[0].cbId[j].checked=true;		
	}
}

function saveDirPredio(forma){
    if(validaDirPredio(forma)){
        forma.direccionFiscal.value = forma.clnDirFis.value; 
        forma.axn.value = 'conceptosContrato';
        forma.submit();
    }
}

function validaDirPredio(forma){
    band=true;
    cad="";
    if(fvalidarCaracter(forma.cuenta,  'numerico') !=true){band=false;cad+="*Cuenta Direccion de Entrega  (Debe ser numérico)<br>";}
    if(!band){
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
    }
    return band;
}

function cambiarMayuscula(event, dato){
	if( obtenTecla(event) != 37 && obtenTecla(event) != 38 && obtenTecla(event) != 39 && obtenTecla(event) != 40)
		dato.value=dato.value.toUpperCase();
}

function habilitaNum(forma){
 if(forma.tipoInterior.value == -1){
     forma.num.disabled=true;
     forma.num.className="inputDis";
     forma.num.value="";
 }
 else{
     forma.num.disabled=false;
     forma.num.className="input";
 }
}

function habilitaCampos(forma){
/*if(forma.botonGuardar2=='[object]'){
  if(forma.clnDirFis.value!=""){
	forma.botonGuardar2.disabled=false;
	forma.imgBtn2.src="img/botonguardar1.gif";
	forma.imgBtn2.alt="Guardar";
  }
}*/
}

function fDeshabilita(forma){
    forma.botonGuardar1.disabled=true;
   /* forma.imgBtn1.src="img/botonguardar3.gif";
   forma.imgBtn1.alt="";*/
   
   forma.botonGuardar2.disabled=true;
    /*forma.imgBtn2.src="img/botonguardar3.gif";
    forma.imgBtn2.alt="";*/
    
    forma.botonGuardar3.disabled=true;
    /*forma.imgBtn3.src="img/botonguardar3.gif";
    forma.imgBtn3.alt="";*/
    
    /*forma.botonBuscar.disabled=true;
    forma.imgBtn.src="img/botonencontrar3.gif";
    forma.imgBtn.alt="";*/
    
    forma.cmbDirFis.disabled=true;
    forma.cmbDirFis.checked=false;
    forma.clnDirFis.value="";
    //forma.cmbDirEnt.disabled=true;
    //forma.cmbDirEnt.checked=false;
    //forma.cuenta.value="";
    

    document.getElementById("nombre").innerHTML="";
    document.getElementById("curp").innerHTML="";
    document.getElementById("rfc").innerHTML="";
    document.getElementById("tel1").innerHTML="";
    document.getElementById("tel2").innerHTML="";
    document.getElementById("telcel").innerHTML="";
    document.getElementById("email").innerHTML="";
}

function fBtnAltaCliente(forma){
    fOpenWin();
    forma.target = '_detail';
    forma.axn.value = 'self.insert';
    forma.submit();
    forma.target = '_self';
}

function fOpenWin(){
    try{
        if (vent != null) vent.close();
    }catch(e){
    //		ALERTAGENERAL(e.name +"<br>"+ e.message);
}
vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=850,height=480');
return vent;
}

function fvalidaCamposInsert(forma){
    var cad="";
    var band=true;
    forma.clnName4e.value = fTrim(forma.clnName4e.value);
    forma.clnApPat4e.value = fTrim(forma.clnApPat4e.value);
    forma.clnApMat4e.value = fTrim(forma.clnApMat4e.value);
    forma.clnRFC4e.value = fTrim(forma.clnRFC4e.value);
    forma.clnCURP4e.value = fTrim(forma.clnCURP4e.value);
    //forma.clnDirFis4e.value = fTrim(forma.clnDirFis4e.value);
    forma.clnCalleFis4e.value =fTrim(forma.clnCalleFis4e.value) 
    forma.clnNumExtFis4e.value =fTrim(forma.clnNumExtFis4e.value) 
    forma.clnNumIntFis4e.value =fTrim(forma.clnNumIntFis4e.value) 
    forma.clnColoniaFis4e.value =fTrim(forma.clnColoniaFis4e.value) 
    forma.clnCPFis4e.value =fTrim(forma.clnCPFis4e.value) 
    forma.clnCiudadFis4e.value =fTrim(forma.clnCiudadFis4e.value) 
    forma.clnEstadoFis4e.value =fTrim(forma.clnEstadoFis4e.value) 
    forma.clnEMail4e.value = fTrim(forma.clnEMail4e.value);
    
    if(forma.clnName4e.value=="" || !fvalidarCaracter(forma.clnName4e, 'alfabético')){
        band=false; cad += "Nombre (Debe ser alfabético)<br>";
    }
    if(forma.clnType4e.value=="FISIC"){
        if(forma.clnRFC4e.value!=""){
            if(!RFC(forma.clnRFC4e) || forma.clnRFC4e.value.length!=13){band=false; cad += "RFC (El formato de RFC es LLLL999999XXX) <br>";}
        }
        if(forma.clnApPat4e.value=="" || !fvalidarCaracter(forma.clnApPat4e, 'alfabético')){
            band=false; cad += "Apellido Paterno (Debe ser alfabético)<br>";
        }
        if(forma.clnApMat4e.value=="" || !fvalidarCaracter(forma.clnApMat4e, 'alfabético')){
            band=false; cad += "Apellido Materno (Debe ser alfabético)<br>";
        }
    }
    else{
        if(forma.clnRFC4e.value=="" || !fvalidarCaracter(forma.clnRFC4e, 'alfanumerico')){
            band=false; cad += "RFC (Debe ser alfanumerico)<br>";
        }
        //if(forma.clnCURP4e.value=="" || !fvalidarCaracter(forma.clnCURP4e, 'alfanumerico')){band=false; cad += "CURP (Debe ser alfanumerico)<br>";}    
    }
    //if(forma.clnDirFis4e.value=="" || !fvalidarCaracter(forma.clnDirFis4e, 'direccion')){band=false; cad += "Direcci?n (Debe ser alfabético)<br>";}
    if(forma.clnCalleFis4e.value=="" || !fvalidarCaracter(forma.clnCalleFis4e, 'direccion')){band=false; cad += "Calle (No debe ser vacío o contiene un \|)<br>";}
    if(forma.clnNumExtFis4e.value==""){band=false; cad += "Número Exterior (No debe ser vacío)<br>";}
    if(forma.clnCPFis4e.value=="" || !fvalidarCaracter(forma.clnCPFis4e, 'numerico')){band=false; cad += "Código Postal (Debe ser numérico)<br>";}
    if(forma.clnCiudadFis4e.value=="" || !fvalidarCaracter(forma.clnCiudadFis4e, 'alfanumerico')){band=false; cad += "Ciudad (No debe ser vacío o contiene un \|)<br>";}
    if(forma.clnEstadoFis4e.value=="" || !fvalidarCaracter(forma.clnEstadoFis4e, 'alfanumerico')){
        band=false; cad += "Estado (No debe ser vacío o contiene un \|)<br>";
    }
    
    if(forma.clnNumIntFis4e.value != "" && !isAlfaNum(forma.clnNumIntFis4e)){band=false; cad += " Num. Int. (Debe ser alfanumérico)<br>";}
    if(!fvalidarCaracter(forma.clnNumExtFis4e, 'numerico')){band=false; cad += " Num. Ext. (Debe numérico)<br>";}
    if(!fvalidarCaracter(forma.clnEMail4e, 'email')){band=false; cad += "Email (Debe ser alfanumérico)<br>";}
    if(!fvalidarCaracter(forma.clnTel4e, 'numerico')){band=false; cad += "Teléfono (Debe ser numérico)<br>";}
    if(!fvalidarCaracter(forma.clnTel24e, 'numerico')){band=false; cad += "Teléfono 2 (Debe ser numérico)<br>";}
    if(!fvalidarCaracter(forma.clnTelcel4e, 'numerico')){band=false; cad += "Celular (Debe ser numérico)<br>";}
    if(forma.checkclnFactibilidad4e.checked)
      forma.clnFactibilidad4e.value="1";
  else
      forma.clnFactibilidad4e.value="0";
  if(!band){
    ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
    return false;
}
return true;
}

function AltaCliente(forma){
    forma.target = window.opener.name = "_winMain";
    forma.axn.value = 'insertCliente';
    forma.submit();
    window.close();
}

function ActualizaCliente(forma){
    forma.target = window.opener.name = "_winMain";
    forma.axn.value = 'actualizaCliente';
    forma.submit();
    window.close();
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}

function ftipoCliente(tipoper, app, apm, curp){
  if(tipoper.value!="MORAL"){
     app.disabled=false;
     apm.disabled=false;
     curp.disabled=false;
     app.className="input";
     apm.className="input";
     curp.className="input";
 }
 else{
     app.disabled=true;
     apm.disabled=true;
     curp.disabled=true;
     app.className="inputDis";
     apm.className="inputDis";
     curp.className="inputDis";
     app.value="";
     apm.value="";
     curp.value="";
 }
 return true;
}

function fCheckAllAltaContrato(controles,estado,nameLike){
	for(var i = 0; i < controles.length; i++)
		if(controles[i].type == 'checkbox' && controles[i].name=="cbId")
			if(nameLike){
				if(controles[i].name.indexOf(nameLike) != -1) controles[i].checked=estado;
			}else controles[i].checked=estado;
        }

        function fAlertaFolio(mensaje,forma){
            ALERTAGENERAL(mensaje);
            if(forma.actionRetAltaContrato.value == "generacionContrato.do")
            {
                forma.action='generacionContrato.do';
                forma.axn.value=forma.axnRetAltaContrato.value;
                forma.submit(); 
            }
            
        }

        function fBuscaColonia(forma){
            if(forma.irregular.checked==true)
                forma.checkIrregular.value="1";
            else
                forma.checkIrregular.value="0";
            forma.clnDirFisAux.value=forma.clnDirFis.value;
            forma.axn.value='datosPred';
            forma.submit(); 
        }
        function fBuscaColoniaSubId(forma){
            forma.clnDirFisAux.value=forma.clnDirFis.value;
            forma.axn.value='datosPredSubId';
            forma.submit(); 
        }
/*==================================================
  $Id: tabber.js,v 1.9 2006/04/27 20:51:51 pat Exp $
  tabber.js by Patrick Fitzgerald pat@barelyfitz.com

  Documentation can be found at the following URL:
  http://www.barelyfitz.com/projects/tabber/

  License (http://www.opensource.org/licenses/mit-license.php)

  Copyright (c) 2006 Patrick Fitzgerald

  Permission is hereby granted, free of charge, to any person
  obtaining a copy of this software and associated documentation files
  (the "Software"), to deal in the Software without restriction,
  including without limitation the rights to use, copy, modify, merge,
  publish, distribute, sublicense, and/or sell copies of the Software,
  and to permit persons to whom the Software is furnished to do so,
  subject to the following conditions:

  The above copyright notice and this permission notice shall be
  included in all copies or substantial portions of the Software.

  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
  EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
  MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
  NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS
  BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN
  ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN
  CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
  SOFTWARE.
  ==================================================*/

  function tabberObj(argsObj)
  { 
  //ALERTAGENERAL("1");
  var arg; /* name of an argument to override */

  /* Element for the main tabber div. If you supply this in argsObj,
     then the init() method will be called.
     */
     this.div = null;

     /* Class of the main tabber div */
     this.classMain = "tabber";

  /* Rename classMain to classMainLive after tabifying
     (so a different style can be applied)
     */
     this.classMainLive = "tabberlive";

     /* Class of each DIV that contains a tab */
     this.classTab = "tabbertab";

     /* Class to indicate which tab should be active on startup */
     this.classTabDefault = "tabbertabdefault";

     /* Class for the navigation UL */
     this.classNav = "tabbernav";

  /* When a tab is to be hidden, instead of setting display='none', we
     set the class of the div to classTabHide. In your screen
     stylesheet you should set classTabHide to display:none.  In your
     print stylesheet you should set display:block to ensure that all
     the information is printed.
     */
     this.classTabHide = "tabbertabhide";

  /* Class to set the navigation LI when the tab is active, so you can
     use a different style on the active tab.
     */
     this.classNavActive = "tabberactive";

  /* Elements that might contain the title for the tab, only used if a
     title is not specified in the TITLE attribute of DIV classTab.
     */
     this.titleElements = ['h2','h3','h4','h5','h6'];

  /* Should we strip out the HTML from the innerHTML of the title elements?
     This should usually be true.
     */
     this.titleElementsStripHTML = true;

  /* If the user specified the tab names using a TITLE attribute on
     the DIV, then the browser will display a tooltip whenever the
     mouse is over the DIV. To prevent this tooltip, we can remove the
     TITLE attribute after getting the tab name.
     */
     this.removeTitle = true;

     /* If you want to add an id to each link set this to true */
     this.addLinkId = false;

  /* If addIds==true, then you can set a format for the ids.
     <tabberid> will be replaced with the id of the main tabber div.
     <tabnumberzero> will be replaced with the tab number
       (tab numbers starting at zero)
     <tabnumberone> will be replaced with the tab number
       (tab numbers starting at one)
     <tabtitle> will be replaced by the tab title
       (with all non-alphanumeric characters removed)
       */
       this.linkIdFormat = '<tabberid>nav<tabnumberone>';

  /* You can override the defaults listed above by passing in an object:
     var mytab = new tabber({property:value,property:value});
     */
     for (arg in argsObj) { this[arg] = argsObj[arg]; }

  /* Create regular expressions for the class names; Note: if you
     change the class names after a new object is created you must
     also change these regular expressions.
     */
     this.REclassMain = new RegExp('\\b' + this.classMain + '\\b', 'gi');
     this.REclassMainLive = new RegExp('\\b' + this.classMainLive + '\\b', 'gi');
     this.REclassTab = new RegExp('\\b' + this.classTab + '\\b', 'gi');
     this.REclassTabDefault = new RegExp('\\b' + this.classTabDefault + '\\b', 'gi');
     this.REclassTabHide = new RegExp('\\b' + this.classTabHide + '\\b', 'gi');

     /* Array of objects holding info about each tab */
     this.tabs = new Array();

     /* If the main tabber div was specified, call init() now */
     if (this.div) {

        this.init(this.div);

    /* We don't need the main div anymore, and to prevent a memory leak
       in IE, we must remove the circular reference between the div
       and the tabber object. */
       this.div = null;
   }
}


/*--------------------------------------------------
  Methods for tabberObj
  --------------------------------------------------*/


  tabberObj.prototype.init = function(e)
  {
  //ALERTAGENERAL("2");
  /* Set up the tabber interface.

     e = element (the main containing div)

     Example:
     init(document.getElementById('mytabberdiv'))
     */

     var
     childNodes, /* child nodes of the tabber div */
     i, i2, /* loop indices */
     t, /* object to store info about a single tab */
     defaultTab=0, /* which tab to select by default */
     DOM_ul, /* tabbernav list */
     DOM_li, /* tabbernav list item */
     DOM_a, /* tabbernav link */
     aId, /* A unique id for DOM_a */
     headingElement; /* searching for text to use in the tab */

     /* Verify that the browser supports DOM scripting */
     if (!document.getElementsByTagName) { return false; }

     /* If the main DIV has an ID then save it. */
     if (e.id) {
        this.id = e.id;
    }

    /* Clear the tabs array (but it should normally be empty) */
    this.tabs.length = 0;

    /* Loop through an array of all the child nodes within our tabber element. */
    childNodes = e.childNodes;
    for(i=0; i < childNodes.length; i++) {

        /* Find the nodes where class="tabbertab" */
        if(childNodes[i].className &&
           childNodes[i].className.match(this.REclassTab)) {
          
          /* Create a new object to save info about this tab */
      t = new Object();
      
      /* Save a pointer to the div for this tab */
      t.div = childNodes[i];
      
      /* Add the new object to the array of tabs */
      this.tabs[this.tabs.length] = t;

      /* If the class name contains classTabDefault,
	 then select this tab by default.
  */
  if (childNodes[i].className.match(this.REclassTabDefault)) {
     defaultTab = this.tabs.length-1;
 }
}
}

/* Create a new UL list to hold the tab headings */
DOM_ul = document.createElement("ul");
DOM_ul.className = this.classNav;

/* Loop through each tab we found */
for (i=0; i < this.tabs.length; i++) {

    t = this.tabs[i];

    /* Get the label to use for this tab:
       From the title attribute on the DIV,
       Or from one of the this.titleElements[] elements,
       Or use an automatically generated number.
       */
       t.headingText = t.div.title;

       /* Remove the title attribute to prevent a tooltip from appearing */
       if (this.removeTitle) { t.div.title = ''; }

       if (!t.headingText) {

      /* Title was not defined in the title of the DIV,
	 So try to get the title from an element within the DIV.
	 Go through the list of elements in this.titleElements
	 (typically heading elements ['h2','h3','h4'])
  */
  for (i2=0; i2<this.titleElements.length; i2++) {
     headingElement = t.div.getElementsByTagName(this.titleElements[i2])[0];
     if (headingElement) {
       t.headingText = headingElement.innerHTML;
       if (this.titleElementsStripHTML) {
         t.headingText.replace(/<br>/gi," ");
         t.headingText = t.headingText.replace(/<[^>]+>/g,"");
     }
     break;
 }
}
}

if (!t.headingText) {
      /* Title was not found (or is blank) so automatically generate a
         number for the tab.
         */
         t.headingText = i + 1;
     }

     /* Create a list element for the tab */
     DOM_li = document.createElement("li");

    /* Save a reference to this list item so we can later change it to
    the "active" class */
    t.li = DOM_li;

    /* Create a link to activate the tab */
    DOM_a = document.createElement("a");
    DOM_a.appendChild(document.createTextNode(t.headingText));
    DOM_a.href = "javascript:void(null);";
    DOM_a.title = t.headingText;
    DOM_a.onclick = this.navClick;

    /* Add some properties to the link so we can identify which tab
       was clicked. Later the navClick method will need this.
       */
       DOM_a.tabber = this;
       DOM_a.tabberIndex = i;

       /* Do we need to add an id to DOM_a? */
       if (this.addLinkId && this.linkIdFormat) {

          /* Determine the id name */
          aId = this.linkIdFormat;
          aId = aId.replace(/<tabberid>/gi, this.id);
          aId = aId.replace(/<tabnumberzero>/gi, i);
          aId = aId.replace(/<tabnumberone>/gi, i+1);
          aId = aId.replace(/<tabtitle>/gi, t.headingText.replace(/[^a-zA-Z0-9\-]/gi, ''));

          DOM_a.id = aId;
      }

      /* Add the link to the list element */
      DOM_li.appendChild(DOM_a);

      /* Add the list element to the list */
      DOM_ul.appendChild(DOM_li);
  }

  /* Add the UL list to the beginning of the tabber div */
  e.insertBefore(DOM_ul, e.firstChild);

  /* Make the tabber div "live" so different CSS can be applied */
  e.className = e.className.replace(this.REclassMain, this.classMainLive);

  /* Activate the default tab, and do not call the onclick handler */
  if(document.forms[0].indexPos != null && document.forms[0].indexPos.value != 0)
    this.tabShow(document.forms[0].indexPos.value);
else
    this.tabShow(defaultTab);

/* If the user specified an onLoad function, call it now. */
if (typeof this.onLoad == 'function') {
    this.onLoad({tabber:this});
}

return this;
};

tabberObj.prototype.navClick = function(event)
{
 //ALERTAGENERAL("3");
  /* This method should only be called by the onClick event of an <A>
     element, in which case we will determine which tab was clicked by
     examining a property that we previously attached to the <A>
     element.

     Since this was triggered from an onClick event, the variable
     "this" refers to the <A> element that triggered the onClick
     event (and not to the tabberObj).

     When tabberObj was initialized, we added some extra properties
     to the <A> element, for the purpose of retrieving them now. Get
     the tabberObj object, plus the tab number that was clicked.
     */

     var
     rVal, /* Return value from the user onclick function */
     a, /* element that triggered the onclick event */
     self, /* the tabber object */
     tabberIndex, /* index of the tab that triggered the event */
     onClickArgs; /* args to send the onclick function */
     a = this;
     if (!a.tabber) { return false; }
     
     
     
     var nombre = document.getElementById("nombre").innerHTML;
     self = a.tabber;

  //ALERTAGENERAL("entre");
  if(!(nombre=="" || nombre=="  ")){
  //ALERTAGENERAL(bandTab + "  " + pos + "  " + tabberIndex);
  if(bandTab==0)
    tabberIndex = a.tabberIndex;
else
    tabberIndex = pos;

  /* Remove focus from the link because it looks ugly.
     I don't know if this is a good idea...
     */
     a.blur();

  /* If the user specified an onClick function, call it now.
     If the function returns false then do not continue.
     */
     if (typeof self.onClick == 'function') {

        onClickArgs = {'tabber':self, 'index':tabberIndex, 'event':event};

        /* IE uses a different way to access the event object */
        if (!event) { onClickArgs.event = window.event; }

        rVal = self.onClick(onClickArgs);
        if (rVal === false) { return false; }
    }
    self.tabShow(tabberIndex);
}
else
{
   if(tabberIndex!=0)
    ALERTAGENERAL("Imposible accesar a este apartado, ingrese primero un número de cliente válido");
}
bandTab=0;
return false;
};


tabberObj.prototype.tabHideAll = function()
{
  //ALERTAGENERAL("4");
  var i; /* counter */

  /* Hide all tabs and make all navigation links inactive */
  for (i = 0; i < this.tabs.length; i++) {
    this.tabHide(i);
}
};


tabberObj.prototype.tabHide = function(tabberIndex)
{
  //ALERTAGENERAL("5");
  var div;

  if (!this.tabs[tabberIndex]) { return false; }

  /* Hide a single tab and make its navigation link inactive */
  div = this.tabs[tabberIndex].div;

  /* Hide the tab contents by adding classTabHide to the div */
  if (!div.className.match(this.REclassTabHide)) {
    div.className += ' ' + this.classTabHide;
}
this.navClearActive(tabberIndex);

return this;
};


tabberObj.prototype.tabShow = function(tabberIndex)
{
  //ALERTAGENERAL("6");
  /* Show the tabberIndex tab and hide all the other tabs */

  var div;
  if(bandTab==1)
    if (!this.tabs[pos]) { return false; }
else
    if (!this.tabs[tabberIndex]) { return false; }
/* Hide all the tabs first */
this.tabHideAll();

/* Get the div that holds this tab */
if(bandTab==1)
    div = this.tabs[pos].div;
else
    div = this.tabs[tabberIndex].div;

/* Remove classTabHide from the div */
div.className = div.className.replace(this.REclassTabHide, '');

/* Mark this tab navigation link as "active" */
if(bandTab==1)
    this.navSetActive(/*tabberIndex*/pos);
else
    this.navSetActive(tabberIndex);

/* If the user specified an onTabDisplay function, call it now. */
if (typeof this.onTabDisplay == 'function') {
    if(bandTab==1)
        this.onTabDisplay({'tabber':this, 'index':pos});
    else
        this.onTabDisplay({'tabber':this, 'index':tabberIndex});
}
bandTab=0;
return this;
};

tabberObj.prototype.navSetActive = function(tabberIndex)
{
 //ALERTAGENERAL("7");
  /* Note: this method does *not* enforce the rule
     that only one nav item can be active at a time.
     */

     /* Set classNavActive for the navigation list item */
     this.tabs[tabberIndex].li.className = this.classNavActive;

     return this;
 };


 tabberObj.prototype.navClearActive = function(tabberIndex)
 {
 //ALERTAGENERAL("8");
  /* Note: this method does *not* enforce the rule
     that one nav should always be active.
     */

     /* Remove classNavActive from the navigation list item */
     this.tabs[tabberIndex].li.className = '';

     return this;
 };


 /*==================================================*/


 function tabberAutomatic(tabberArgs)
 {
 //ALERTAGENERAL("9");
  /* This function finds all DIV elements in the document where
     class=tabber.classMain, then converts them to use the tabber
     interface.

     tabberArgs = an object to send to "new tabber()"
     */
     var
     tempObj, /* Temporary tabber object */
     divs, /* Array of all divs on the page */
     i; /* Loop index */

     if (!tabberArgs) { tabberArgs = {}; }

     /* Create a tabber object so we can get the value of classMain */
     tempObj = new tabberObj(tabberArgs);

     /* Find all DIV elements in the document that have class=tabber */

     /* First get an array of all DIV elements and loop through them */
     divs = document.getElementsByTagName("div");
     
     for (i=0; i < divs.length; i++) {
        
        /* Is this DIV the correct class? */
        if (divs[i].className &&
         divs[i].className.match(tempObj.REclassMain)) {
          
          /* Now tabify the DIV */
      tabberArgs.div = divs[i];
      divs[i].tabber = new tabberObj(tabberArgs);
  }
}
return this;
}


/*==================================================*/

var tabberArgsAux = {}; 
function tabberAutomaticOnLoad(tabberArgs)
{
 //ALERTAGENERAL("10");
  /* This function adds tabberAutomatic to the window.onload event,
     so it will run after the document has finished loading.
     */
     var oldOnLoad;
     
     if (!tabberArgs) { tabberArgs = {}; }

     /* Taken from: http://simon.incutio.com/archive/2004/05/26/addLoadEvent */

     oldOnLoad = window.onload;
     
     if (typeof window.onload  != 'function') {
      
        tabberArgsAux = tabberArgs;
        setTimeout("carga()",0); 
        
        tabberAutomatic(tabberArgs);
        
    } else {
     
        window.onload = function() {
          oldOnLoad();
          tabberAutomatic(tabberArgs);
      };
  }
}

function carga(){
    tabberAutomatic(tabberArgsAux);
}
var pos = 0;
var bandTab = 0;


/*==================================================*/


/* Run tabberAutomaticOnload() unless the "manualStartup" option was specified */

if (typeof tabberOptions == 'undefined') {
  tabberAutomatic();

} else {

  if (!tabberOptions['manualStartup']) {
    tabberAutomaticOnLoad(tabberOptions);
}

}
function submitUser(event,forma){
   if(obtenTecla(event) == "13"){ 
    fBtnSubmit(forma);
    return false
}
return true
}

function fLoadOthers(){
    
    if(document.forms[0].cmbDirFis.checked==true){
        document.forms[0].clnDirFis.disabled=false;
        document.forms[0].clnDirFis.className="input";
    }
    else{
        document.forms[0].clnDirFis.disabled=true;
        document.forms[0].clnDirFis.className="inputDis";
    }
    
    //ALERTAGENERAL("OnLOad pos:" + document.forms[0].indexPos.value);
    if(document.forms[0].indexPos=="[object]" || document.forms[0].indexPos=="[object HTMLInputElement]"){
        //bandTab=1; Se comenta la asgnacion a 1
        pos = parseInt(document.forms[0].indexPos.value);
        //Posicion del tab
        //self.tabShow(tabberIndex);
        tabberAutomatic();
    }
}
function isAlfaNum(campo) {
    var patron=/^[A-Za-z0-9_]+$/;
    if(campo.value.match(patron)){   
        return true;
    }
    return false;  
}

function espacios(text)
{
    var CharArray=text.value.split(' ');
    var cadenita="";
    for(var i=0;i<CharArray.length;i++)
    {
        var cadena2=fTrim(CharArray[i]);
        if(cadena2!="")
            cadenita=cadenita+cadena2+" ";
    }
    text.value=fTrim(cadenita);
    return true;
}

function RFC(text)
{       if(text!= null)
    {
        if ( text.value.match(/^[a-zA-Z]{4,4}[0-9]{6,6}[a-zA-Z0-9]*$/) ) 
            { return true;
            }
        }
        return false;
    }

function RFC2(text){
    if(text!= null)
    {
        if ( text.value.match(/^[a-zA-Z]{3,3}[0-9]{6,6}[a-zA-Z0-9]*$/) ) 
        { return true;
        }
    }
    return false;
}
function fGetCP(forma){
    fBtnSubmit(forma,'findCP');
}
        