$(document).ready(function(){

var rznId = $(".colonia").val();
if(rznId >= -1){
buscarTower(rznId);
}
$(".colonia").on("change", function(){ 
   var colonia = $(".colonia").val();
    buscarTower(colonia);
   });
   
});

function buscarTower(dato){
 var rznId = dato;
    var buscar =
         $.get( 'lotes.do',
                 {
               colonia : rznId,
               axn : 'axnajax',
           },
          function(response) {
          var Cantidad = response.Cantidad;
          var hashMap = response.hashMap;
             $(".tower").html("");
             //if(Cantidad == "TODO" || hashMap == ""){
             $(".tower").append('<option value="-1"></option>');
             //}
                  $(response.hashMap).each(function(indice1, elemento1){
                            $(response.hashMap[indice1]).each(function(indice, elemento) {
                        $(".tower").append('<option value= "' + elemento.TO_ID + '" >' + elemento.TO_NAME + '</option>');
               
                       
                 });
                 
                 });
                 
                    });
}

function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnEncuentraCliente(forma){
forma.accId.value="";
forma.clnId.value="";
addNewField(forma,"fieldRet","clnId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","lotes.do");
forma.action='clnLookUp.do';
forma.axn.value='';
forma.submit();
}

function fBtnEncuentraCuenta(forma){
forma.accId.value="";
forma.clnId.value="";
addNewField(forma,"fieldRet","accId");
addNewField(forma,"axnRet","");
addNewField(forma,"actionRet","lotes.do");
forma.action='accLookUp.do';
forma.axn.value='';
forma.submit();
}

function fvalida(forma){
band=true;
cad="";
if(fvalNumericInt(forma.manzana)!=true){band=false;cad+="*Manzana (Debe ser numérico)<br>";}
if(fvalNumericInt(forma.lote)!=true){band=false;cad+="*Lote (Debe ser numérico)<br>";}
if(fvalNumericInt(forma.fraccion)!=true){band=false;cad+="*Fracción (Debe ser numérico)<br>";}
/*if(fvalNumericInt(forma.circHidraulico)!=true){band=false;cad+="*Circuito Hidraulico (Debe ser numérico)<br>";}*/
if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser numérico)<br>";}
var accId = parseInt(forma.accId.value);
if(accId==0){band=false;cad+="*Cuenta (Debe ser mayor que 0)<br>";}
if(fvalNumericInt(forma.clnId)!=true){band=false;cad+="*Cliente (Debe ser numérico)<br>";}
var clnId = parseInt(forma.clnId.value);
if(clnId==0){band=false;cad+="*Cliente (Debe ser mayor que 0)<br>";}
if(band==false)
{
	ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
	return false;
}
else{
		if(forma.clnId.value=="" && forma.accId.value=="" && forma.subsistema.value=="-1" && forma.sector.value=="-1" 
		   && forma.manzana.value=="" && forma.lote.value == "" && forma.fraccion.value=="" /*&& forma.circHidraulico.value==""*/
		   && forma.calle.value=="" && forma.codigoPostal.value=="" && forma.numCatastral.value=="" && forma.colonia.value=="-1" && forma.tower.value=="-1" ){
			ALERTAGENERAL("Debe de especificar al menos un parámetro de búsqueda");
			return false;
		   }else{
				/*forma.botBuscar.disabled=true;
				forma.imgBuscar.src="img/botonejecutar3.gif";
				forma.imgBuscar.alt="";*/
				return true;
			}
	}
}
function fBtnAlta(forma){
fBtnAgregarSelf(forma);
}

function fBtnEdita(forma){
var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
			//fBtnEditarSelf(forma);
			//forma.axn.value='self.edit&lotId4e=<%lotes.getPk()%>';
			//forma.submit();
			//forma.target = '_self';
			//ALERTAGENERAL(forma.lotId.value);
			forma.axn.value = 'self.edit';
			forma.target = '_self';
			forma.submit();
			
	}else{  
		ALERTAGENERAL("Seleccione solamente un registro.");
	}
}

function valCamposAltaLote(forma){
//fBtnSendSelf(forma);
forma.axn.value='insertLote';
forma.submit();
}
function valCamposActLote(forma){
//forma.axn.value='update';
forma.axn.value='self.update';
forma.submit();

}

function fBtnCancelar(forma){
forma.axn.value='cancelar';
forma.submit();
}
//Se buscan los elementos para Subsistema y Sector de la pantalla de Lotes
function fGetSubSecLots(forma){
    fBtnSubmit(forma,'findSubSecLots');
}
//Se buscan los sectores del Subsistema seleccionado
function fGetSectorsLots(forma){
    if(document.getElementById(objName.ResidentialZone()).value != '-1'){
        fBtnSubmit(forma,'findSecLots');
    }
}
function fGetSubSec(forma){
fBtnSubmit(forma,'findSubSec');
}
function fGetSectors(forma){
fBtnSubmit(forma,'findSectors');
}
function fvalidaGuardar(forma){
band=true; 
cad="";
if(fvalNumericInt(forma.manzana4e)!=true){band=false;cad+="*Manzana (Debe ser numérico)<br>";}else{if(forma.manzana4e.value.length != 4){band=false;cad+="*Manzana (Debe contener 4 caracteres)<br>";}}
if(fvalNumericInt(forma.lote4e)!=true){band=false;cad+="*Lote (Debe ser numérico)<br>";}else{if(forma.lote4e.value.length != 3){band=false;cad+="*Lote (Debe contener 3 caracteres)<br>";}}
if(fvalNumericInt(forma.fraccion4e)!=true){band=false;cad+="*Fracción (Debe ser numérico)<br>";}else{if(forma.fraccion4e.value.length != 2){band=false;cad+="*Fracción (Debe contener 2 caracteres)<br>";}}
/*if(fvalNumericInt(forma.circHidraulico4e)!=true){band=false;cad+="*Circuito Hidraulico (Debe ser numérico)<br>";}*/
if(fvalNumericInt(forma.numExt4e)!=true){band=false;cad+="*Numero Exterior (Debe ser numérico)<br>";}
if(forma.numInt4e.value != "" && !isAlfaNum(forma.numInt4e)){band=false;cad+="*Numero Interior (Debe de alfanumérico}<br>";}
if(fTrim(forma.calle4e.value) == ""){band=false;cad+="*Calle (No debe ser vacío)<br>";}
if(forma.colonia4e.value=="" || forma.colonia4e.value=="-1"){band=false;cad+="*Colonia (No debe ser vacío)<br>";}
if(forma.colonia4e.value!="-1"){
        if(forma.subsistema4e.value == ""  || forma.subsistema4e.value == "-1"){band=false;cad+="*Oficina (No debe ser vacío)<br>";}
        if(forma.sector4e.value == ""  || forma.sector4e.value == "-1"){band=false;cad+="*Sector (No debe ser vacío)<br>";}
}
if(band==false)
{
	ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
	return false;
}
else
	return true;
}


function fAlerta(){
	ALERTAGENERAL("El lote ya tiene una cuenta asignada, no puede pasar a Inactivo");
}

function fLoteExistente(alerta){
	ALERTAGENERAL(alerta);
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}
function submitUser(event, forma){
if(obtenTecla(event) == "13"){ 
    if(fvalida(forma))
        fBtnSubmit(forma,'find');
        return false
}
return true
}

function isAlfaNum(campo) {
    var patron=/^[A-Za-z0-9_]+$/;
    if(campo.value.match(patron)){        
        return true;
       }
    return false;  
}
