function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function fBtnEncuentra(forma){
    forma.accId.value="";
    forma.folId.value="";
    forma.tipoId.value="";
    if(forma.tipoCobro.value=="cuenta"){
        fBtnEncuentraCuenta(forma);
    }
    else if(forma.tipoCobro.value=="folio"){
        fBtnEncuentraFolio(forma);
    }
}


function fbtnImprimeComprobante(forma)
{       
    	var iFlag = 0;
    	var elems = forma.elements;
        for(var i = 0; i < elems.length; i++){
        	if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){ 
                        var bAnonimos = checkAnonimos(elems[i].nextSibling.nextSibling,elems[i].checked,forma);       
                        var payID = bAnonimos.split("/")[0];
                        var status = bAnonimos.split("/")[1];
                        if(status=="CANCELADO")
                        {
                            ALERTAGENERAL("El pago "+payID+" fue cancelado.");
                            return false;
                        }
                        iFlag++;
                        }
                }
        }
        if(iFlag==1)
        {   
            fOpenWindow();
            forma.target = '_detail';
            forma.masterID.value=payID;
            forma.axn.value="imprimirComprobante";
            forma.submit();
            forma.target = '_self';
        }
        else{
            ALERTAGENERAL("Seleccione solo una casilla");
            return false;
        }
}

function fOpenWindow(){
	try{
		if (vent != null) vent.close();
	}catch(e){
        
	}
	vent = window.open('','_detail','resizable=no,scrollbars=yes,toolbar=no,width=800,height=600');
	return vent;
}

function checkAnonimos(control,check,forma){
	return control.value;
}

function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findAccount");
    addNewField(forma,"actionRet","aclaraciones.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraFolio(forma){
    addNewField(forma,"fieldRet","folId");
    addNewField(forma,"axnRet","findFolio");
    addNewField(forma,"actionRet","aclaraciones.do");
    forma.action='folLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fsetTipoCobro(forma,valor){
    forma.tipoCobro.value=valor;
    if(valor=="cuenta")
        fVistaVacia(forma);
    else if(valor=="folio")
        fVistaVaciaFolio(forma);
}

function fVistaVacia(forma){
    forma.accId.value='';
    forma.axn.value = '';
    forma.submit();
}

function fVistaVaciaFolio(forma){
    forma.folId.value='';
    forma.axn.value = 'viewEmptyFolio';
    forma.submit();
}

function fBtnInspecciones(forma){
    forma.axn.value = 'inspeccionesView';
    forma.submit();
}

function fBtnEmergencies(forma){
    forma.axn.value = 'emergenciesView';
    forma.submit();
}
function fBtnQuejas(forma){
    forma.axn.value = 'quejasView';
    forma.submit();
}


function fBtnLecturas(forma){
    forma.hostName.value = getHostName();
    forma.axn.value = 'lecturasView';
    forma.submit();
}

function fBtnPagos(forma){
    forma.axn.value = 'pagosView';
    forma.submit();
}

function fBtnJuridico(forma){
    forma.axn.value = 'juridicoView';
    forma.submit();
}

function fBtnDescuentos(forma){
    forma.axn.value = 'descuentosView';
    forma.submit();
}

function fBtnParcialidades(forma){
    forma.axn.value = 'parcialidadesView';
    forma.submit();
}
function fBtnDescuentosFolio(forma){
    forma.axn.value = 'descuentosViewFolio';
    forma.submit();
}
function fBtnCargosFolio(forma){
    forma.axn.value = 'viewCargosFolio';
    forma.submit();
}

function fBtnRetenciones(forma){
    forma.axn.value = 'retencionesView';
    forma.submit();
}
function fBtnObservaciones(forma){
    forma.hostName.value = getHostName();
    forma.axn.value = 'observacionesView';
    forma.submit();
}

function fBtnInspeccionesFolio(forma){
    forma.axn.value = 'viewInspeccionesFolio';
    forma.submit();
}
function fBtnCondicionamiento(forma){
    forma.axn.value = 'condicionarView';
    forma.submit();
}
/*
function fGoToInspections( forma ){
    var cuenta = fTrim(document.getElementById('valorId').innerHTML);
    if((forma.tipoCobro.value=="cuenta") && (cuenta != "")){
        var aut = confirm("Desea dar de Alta una Inspecci?n.");
        if(aut){
            forma.action='inspections.do?axn=findAccount&accId=' + cuenta + "&source=cobros.do" ;
            forma.axn.value='';
            forma.submit();
        }
    }
}*/
function fGoToInspections( forma, cuenta ){
    forma.action='inspections.do?axn=findAccount&accId=' + cuenta + "&source=aclaraciones.do" ;
    forma.axn.value='';
    forma.submit();
}
function fGoToEmergencies(forma, cuenta){
    forma.action='emergencias.do?axn=self.insert&accIdEmergencias=' + cuenta + "&source=aclaraciones.do";
    forma.axn.value='';
    forma.bandera.value='SI';
    forma.submit();
}
function fGoToComplaints(forma, cuenta){
    forma.action='quejas.do?axn=self.insert&accIdAclaraciones=' + cuenta + "&source=aclaraciones.do";
    forma.axn.value='';
    forma.bandera.value='SI';
    forma.submit();
}


function fBtnPagosFolio(forma){
    forma.axn.value = 'viewPaymentsFolio';
    forma.submit();
}

function fBtnFactibilidades(forma){
    forma.axn.value = 'factibilidadesView';
    forma.submit();
}


function fBtnTarifas(forma){
    forma.axn.value = 'tarifasView';
    forma.submit();
}
function fBtnCargos(forma){
    forma.axn.value = 'cargosView';
    forma.submit();
}
function fBtnSanciones(forma){
    forma.axn.value = 'sancionesView';
    forma.submit();
}
function fBtnFacturaciones(forma){
    forma.axn.value = 'facturacionesView';
    forma.submit();
}

function fBtnOrdenes(forma){
    forma.axn.value = 'ordenView';
    forma.submit();
}

function fBtnEntregas(forma) {
    forma.axn.value = 'entregas';
    forma.submit();
}

function fBtnRegresaCobrosAccount(forma){
    forma.action='cobros.do?axn=findAccountToAclara&accId=' + forma.accId.value;
    forma.axn.value='';
    forma.submit();
}

function fBtnRegresaCobrosFolio(forma){
    forma.action='cobros.do?axn=findFolioToAclara&folId=' + forma.folId.value;
    forma.axn.value='';
    forma.submit();
    return true;
}

function fOnEnter(event, forma ){
    if(obtenTecla(event)==13){
        //Desenfoca el text input
        document.activeElement.blur();
        var band = true;
        var bandera = false;
        if( forma.tipoId.value==""){
            if (isIE) { // Valida Explorer /Mozilla functionality
                window.event.keyCode = 17; 
            } else {
                event.which = 17;
            }
            return false;
        }
        if (isIE) { // Valida Explorer /Mozilla functionality
          window.event.keyCode = 17;   
        } else {
          event.which = 17;
        }
        forma.tipoId.value=forma.tipoId.value.toUpperCase();
        if(forma.tipoId.value.indexOf("G")==0 && forma.tipoId.value.length > 9 ){
            if(forma.tipoId.value.length > 1){
                if( forma.tipoId.value.indexOf("T")==1){
                    bandera =true;
                }
            }
        }
        if(bandera)
            forma.tipoId.value=forma.tipoId.value.replace("GT","");
        if( !fvalidarCaracter(forma.tipoId,"numerico") ){
            band = false;
            ALERTAGENERAL("El dato tiene que ser numérico");
            return false;
        }  

        if(band) {
                forma.accId.value=forma.tipoId.value;
                forma.folId.value=forma.tipoId.value;
                forma.tipoId.value="";
                if(forma.tipoCobro.value=="cuenta"){
                    fBtnSubmit(forma,'findAccount');
                    return false;
                }
                else if (forma.tipoCobro.value=="folio"){
                    fBtnSubmit(forma,'findFolio'); 
                }  
                
        }
        else if(!band){
            fVistaVacia(forma);
        }
        return false;
    }
    return true;
}


function fBuscaCuenta( forma ){
    forma.axn.value = 'findAccount';
    forma.submit();
    forma.target = '_self';
}

function fBuscaFolio( forma ){
    forma.axn.value = 'findFolio';
    forma.submit();
    forma.target = '_self';
}

function fLoad(){
    document.onkeydown = function(){ return  hotkeyAclara( event, document.forms[0] ) ; } ;
    //if(document.forms[0].focus.value == "true")
    //   document.forms[0].tipoId.focus();
}

function fLoadOthers(event){
    document.onkeydown = function(event){ return hotkeyAclara( event, document.forms[0] ) } ;
}


function hotkeyAclara(event, forma)
{
    switch ( obtenTecla(event) ){
        case 27 :   //ESC
                    if(forma.tipoCobro.value=="folio")
                        fVistaVaciaFolio(forma);
                    else
                        fVistaVacia(forma); 
                    return false;
                    break;
        default: 
           return true;
    }
}

function fBtnSubmitPager(forma,axnPager,axn,val){
	if('pager.first' == axnPager || 'pager.prev' == axnPager || 'pager.next' == axnPager || 'pager.last' == axnPager){
		forma.axnPager.value = axnPager;
                forma.axn.value = axn;
		forma.submit();
	}else if('pager.jump' == axnPager){
		forma.j2p.value = val;
		forma.axnPager.value = axnPager;
                forma.axn.value = axn;
		forma.submit();
	}else if('pager.setPg' == axnPager){
		forma.pgs.value = val;
		forma.axnPager.value = axnPager;
                forma.axn.value = axn;
		forma.submit();
	}else if('find' == axn){
		if(this.fvalBuscar){
			if(fvalBuscar(forma)){
				forma.axn.value = axn;
				forma.submit();
			}
		}else{
			ALERTAGENERAL('falta definir la funcion fvalBuscar!!!');
		}
	}else if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = axn;
			forma.submit();
		}
	}else{
		ALERTAGENERAL('falta definir la funcion fValida!!!');
	}
}

function fBtnMostrarSel(forma){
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
            forma.lecturaAnterior.value;
            forma.factorCorrecion.value;
            forma.poderCalorifico.value;
            forma.axn.value = 'mostrarTarifas';
            forma.submit();
        }
        else{
            ALERTAGENERAL("Debe selccionar al menos un Servicio");
        }
}
function fvalidaCampos(forma){
    var cad="";  
    var band=true;	
    if( (forma.lectura.value=="") || !fvalidarCaracter(forma.lectura, 'flotante')){band=false; cad += "*Lectura (Debe ser numérico)<br>";}
    
    if(!band){  
        ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
        return false;
    }
    return true;
}
function fBtnBitacoraPadron(forma){
    forma.axn.value = 'BitacoraPadronView';
    forma.submit();
}
function fBtnCalendarioFacturacion(forma){
    forma.bandera.value =true;
    forma.axn.value = 'CalendarioFacturacionView';
    forma.submit();
}
function fBuscafecha(forma)
{forma.bandera.value =false;
 forma.axn.value = 'CalendarioFacturacionView';
    forma.submit();
}
function fCambio(forma)
{
    forma.axn.value = 'CalendarioFacturacionView';
    forma.submit();   
}

function fLoadImage(t){
    //Esta funcion es llamada por el boton "Ver", crea u modal bootbox para mostrar la imagen en cuestion
    let imgDiv = document.getElementById('imgId');
    let imgSrc = imgDiv.getElementsByTagName('img')[0].src;

    let message = `
        <div>
            <img style="height:100%; width: 100%;" src="${imgSrc}"/>
        </div>
    `;

    bootbox.alert({
        title : "</div> <h3 class='text-center'>Ver Imagen</h3>",
        message : message,
     
       });
    
}

function fAddImage(forma){
    fOpenWin();     
    forma.target = '_detail';
    forma.axn.value = 'observacionesAdd';
    forma.submit();
    forma.target = '_self';
}

function fOpenWin(){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		ALERTAGENERAL(e.name +"<br>"+ e.message);
	}
	vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=720,height=350');
	return vent;
}


function fGuardarArchivo(forma) {
    //forma.userImage.click();
    var filePath = forma.userImage.value;
    if(filePath != ""){
        if(forma.imlaComments.value == ""){
        	ALERTAGENERAL("Debe Ingresar un comentario para esta Observación");
            return false;
        }
        var extention = "";
        for(var i=filePath.length; i>0; i--){
            if(filePath.charAt(i) != '.')
                extention = filePath.charAt(i) + extention;
            else
                i=0;
        }
        extention = extention.toLowerCase();
        if(extention == 'jpg' || extention == 'jpeg' || extention == 'bmp'){
            //AQUI DEBO DESPLEGAR LA IMAGEN QUE HA SIDO CARGADA, ANTES DE INSERTAR
           // var aut = confirm("Desea dar de alta la imagen?<br>Asegurese de haber elegido la imagen correcta.");
        	bootbox.dialog({
    		    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
    		    message : "<h5 class='text-center'><strong> &#191;Desea dar de alta la imagen&#63; <br>Asegurese de haber elegido la imagen correcta. </strong></h5>",
    		    buttons : {
    		    	confirm: {
    		            label: "Aceptar",
    		            className: 'bootbox-close-button principal' ,
    		            callback: function(result){
    		            	 if (result) {
    		            		 forma.target = window.opener.name = "_winMain";
    		                     forma.axn.value = 'observacionesAddImage';
    		                     forma.submit();
    		                     window.close();
    		            	 }
    					  }
    		        },
    		        cancel: {
    		            label: "Cancelar",
    		            className: 'bootbox-close-button principal'
    		        }
    		    }
    		   });
           /* if(aut){
                forma.target = window.opener.name = "_winMain";
                forma.axn.value = 'observacionesAddImage';
                forma.submit();
                window.close();
            }*/
        }
        else
        	ALERTAGENERAL("El archivo que eligió no es una imagen válida <br> Asegúrese de elegir un archivo con extensión .jpeg, .jpg o .bmp");
    }
    else{
    	ALERTAGENERAL("Aun no se selecciona alguna imagen <br> Asegúrese de elegir un archivo con extensión .jpeg, .jpg o .bmp");
    }
}

var contador = 1;

function ShowImageInContainer( hRef, id ){
    //ALERTAGENERAL(document.getElementById("imgId"));
    //ALERTAGENERAL(document.getElementById("imgId"));
    //imgId = document.getElementById('imgId');
    // imgId.innerHTML= '<img name="imgCentral" style="width: 300px; height: 400px;" src="'+hRef+'"/>';

    //re-wrote to avoid replacing html everytime, only replaces url.
    let imgCentral = document.getElementById('imgCentral');
    imgCentral.src = hRef;

    
    // var imgCont = document.getElementById('imgCont');

    //Removed selection of entire div. Now only selects and replaces the necessary spans
    let infoClase = document.getElementById('infoClase');
    let infoFecha = document.getElementById('infoFecha');
    let infoCom = document.getElementById('infoCom');

    infoClase.innerHTML = document.getElementById(id+'_clase').value;
    infoFecha.innerHTML = document.getElementById(id+'_fecha').value;
    infoCom.innerHTML = document.getElementById(id+'_com').value;

    // imgCont.innerHTML=
    //     //replaced table structure with divs to fit flexbox container div
    //     '<div class="form-group col-sm-4">'
    //     +       '<span>Clase: </span>'
    //     +       '<span>' + document.getElementById(id+'_clase').value + '</span>'
    //     +   '</div><div class="form-group col-sm-4">'
    //     +       '<span>Fecha: </span>'
    //     +       '<span">' + document.getElementById(id+'_fecha').value + '</span>'
    //     +   '</div><div class="form-group col-sm-4">'
    //     +       '<span>Comentarios: </span>'
    //     +       '<span">' + document.getElementById(id+'_com').value +'</span>'
    //     +'</div>';

    contador = 1 ;
    //ImageOpacity();
}

function ImageOpacity() {
    if (contador <= 80) {
        let imgCentral = document.getElementById('imgCentral');
        // imgCentral.src = hRef;
        imgCentral.style += 'filter:alpha(opacity=" + contador + ")'
        
        // imgId.innerHTML="<img name='imgCentral' style='width: 300px; height: 400px;' src='" + document.forms[0].imgCentral.src + "' style='filter:alpha(opacity=" + contador + ")'  alt=''>";
        //imgId.innerHTML="<img name='imgCentral' src='" + document.forms[0].imgCentral.src + "' style='filter:alpha(opacity=" + contador + "); width: "+ contador*2 +"; height: "+ contador*2 + ";' alt=''>";
        contador += 10;
        var timer = setTimeout("ImageOpacity()",40)
    }
    else {
        clearTimeout(timer);
        // imgId.innerHTML="<img name='imgCentral' style='width: 300px; height: 400px;' src='"+document.forms[0].imgCentral.src+"'  alt='' >";
    }
}

function fClearImagePath ( forma ) {
    forma.userImage.disabled=true;
    forma.userImage.disabled=false;
}

function fImprimeReporte(forma,datos){
    var sDatos = datos.replace('CUENTA INACTIVA','TRUE');
    if(sDatos.indexOf("TRUE") != -1)
        sDatos = "TRUE";
    if(sDatos!="TRUE"){
        window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=640,height=380');
        forma.target = '_detail';
        forma.axn.value = 'imprimeReporte';
        forma.submit();	
        forma.target = '_self';        
    }
    else{
        ALERTAGENERAL("La cuenta se encuentra INACTIVA, no es posible imprimir historias automaticas");
    }
}
/*
function fBtnPagosLimpieza(forma) {
    forma.axn.value = 'limpiezaView';
    forma.submit();
}
*/
function fBtnPagosFoliosCuenta(forma) {
    forma.axn.value = 'pagosFolioAccountView';
    forma.submit();
}

function fBtnPagosAnticipados(forma) {
    forma.axn.value = 'pagosAnticipadosView';
    forma.submit();
}
function fBtnPopUpReimpresion(forma){
    var id = fTrim(document.getElementById('valorId').innerHTML);
    //ALERTAGENERAL("Folio " + id)
    if(id != ""){
    	bootbox.dialog({
    		title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
		    message : "<h5 class='text-center'><strong> Desea Reimprimir un ticket. </strong></h5>",
		    buttons : {
		    	confirm: {
		            label: "Aceptar",
		            className: 'bootbox-close-button principal',
		            callback: function(result){
		            	 if (result) {fOpenWinTicket();
		                 forma.target = '_detail';
		                 forma.axn.value='toRePrint';
		                 forma.submit();
		                 forma.target = '_self';
		            	 }
					  }
		        },
		        cancel: {
		            label: "Cancelar",
		            className: 'bootbox-close-button principal'
		            	
		        }
		    }
		   });
        /*var aut = confirm("Desea Reimprimir un ticket.");
        if(aut){ //AKI ARREGLO PARA EL FOLIO
            fOpenWinTicket();
            forma.target = '_detail';
            forma.axn.value='toRePrint';
            forma.submit();
            forma.target = '_self';
        }*/
    }
    
}
function fOpenWinTicket( forma ){
  	var falla = false;  
	try{
		if (vent != null) vent.close();
	}catch(e){
//		ALERTAGENERAL(e.name +"<br>"+ e.message);
     	falla = true;
	}
  	if (!falla) {
        var w=380;  
        var h=400;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,titlebar=no,toolbar=no,width=" + w + ",height=" + h); 
  	}      
	return vent;
}
function fPrintTicket(forma){
    //var tipoRegistroPago = "<%=request.getAttribute("tipoRegistroPago")%>";
    if(fTicketId() == ""){
        ALERTAGENERAL("Debe elegir un número de Ticket a imprimir");
        return false;
    }
    
    window.name = 'popup';
    forma.target = window.opener.name;
    window.close();
    formaName = window.opener.name;
    ALERTAGENERAL(formaName);
    var w=380;  
    var h=700;
    var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
    var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
    var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
    window.open('','_detail',win_opt +'resizable=yes,scrollbars=no,toolbar=no,width='+w+',height='+h);
    forma.payMasterId.value=fTicketId();
    forma.target = '_detail';
    forma.axn.value='doForward.printTicket';
    forma.submit();
    return true;
} 
function ALERTAIMAGEN(id, path, fecha, desc) {
 bootbox.dialog({
  /*title : '',*/
  message: '<div class="form-group col-md-12"> <div class="form-group col-md-4"><span>Periodo: </span>'+id+' </div> <div class="form-group col-md-8"><span>Descripci&oacute;n: </span>'+desc+'</div></div> <div class="form-group col-md-12" id="div_'+id+'" style="display:block"><img id="img_'+id+'" src="'+path+'" title="" alt="" class="img-responsive" /></div>',
  
 
		
		
  buttons : {
   success : {
    label : "Aceptar",
    className : "btn-primary principal",
   }
  }
 });
}
function divHideShow(id, path, fecha, desc){
    //ALERTAGENERAL("entra a " + div);
    if (document.getElementById){ 
    	/*var el = document.getElementById('div_' + id); 
        var fl = document.getElementById('img_' + id);
        //ALERTAGENERAL( document.getElementById('img_' + id));
        if(el.style.display == 'none') {
            //ALERTAGENERAL("show - " + path);
            el.style.display = 'inline';
            //ALERTAGENERAL("a" + document.getElementById('img_' + id).src + "");
            if( document.getElementById('img_' + id).src != path){
                document.getElementById('img_' + id).src = path;
                ALERTAIMAGEN(id,path);
                
            }
            ALERTAIMAGEN(id,path);
        }else {
            //ALERTAGENERAL("hide");
            el.style.display = 'none';
            //document.getElementById('img_' + id).src = "";
        } */
        ALERTAIMAGEN(id,path, fecha, desc);
    }
    return false;
}
function setZoomed(t){
    console.log(t);
    $(t).toggleClass('zoomed');
}
$(function() {
    $('#toggle-event').change(function() {
      if($(this).prop('checked')){
    	  $('#toggle-group').val("folio");
       //   alert("folio");
          this.form.tipoCobro.value = "folio";
          this.form.radioCobro.value = "folio";
          fsetTipoCobro(this.form, "folio");
        		  
      }
      else{
    	  $('#toggle-group').val("cuenta");
	    //   alert("cuenta");
	       this.form.tipoCobro.value = "cuenta";
		   this.form.radioCobro.value = "cuenta";
		   fsetTipoCobro(this.form, "cuenta");
      }
    })
   
  });

function fOpenWinAlta(){
        try{
            if (vent != null) vent.close();
        }catch(e){
    //      alert(e.name +"\n"+ e.message);
        }
        vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=750,height=550');
        return vent;
    }

    function ubicacion(forma, Longitud, Latitud){
        fOpenWinAlta();
        forma.target = '_detail';
        forma.axn.value = 'ubicacionEntregas';
        forma.deliveryLongitud.value = Longitud;
        forma.deliveryLatitud.value = Latitud;
        forma.submit();
        console.log(Longitud)
        console.log(Latitud)
    }

$(document).ready(function(){
    $("#QR").removeAttr("src");

    if($("#rutaQRS").val() == "No Fue psible Generar el Codigo QR de informacion general, por que no tiene asignado un medidor.")
        {
            $("#infos").append('<em><br>"No fue posible generar el QR de informacion general, por que no tiene asignado un medidor."</em>');
        }else {
            $("#QR").attr("src", 'aclaraciones.do?axn=mostrarQR&accId='+$("#accId").val()+'&rutaQR='+$("#rutaQRS").val())
        }
    $("#link").on("click", function() {
        //$("#link").attr("href", 'aclaraciones.do?axn=mostrarQR&accId='+$("#accId").val()+'&rutaQR='+$("#rutaQRS").val())
        var qrs = $("#rutaQRS").val()
        var nombre = qrs.split("/");
        /*$("#link").attr("download", nombre[5])*/
        var res =  confirm("¿Deseas Descargar El QR de Informacion General?");
        if(res == true){
            downloadCanvas('CQR', nombre[5]);
        }else{
            
        }
        
    })

    function downloadCanvas(canvasId, filename) {
                // Obteniendo la etiqueta la cual se desea convertir en imagen
                var s = $('img')
                var domElement = document.getElementById(canvasId);
                var body = document.getElementsByTagName("html")[0];
                console.log(body)
                // Utilizando la función html2canvas para hacer la conversi�n
                html2canvas(domElement, {
                    onrendered: function(domElementCanvas) {
                        // Obteniendo el contexto del canvas ya generado
                        var context = domElementCanvas.getContext('2d');

                        // Creando enlace para descargar la imagen generada
                        var link = document.createElement('a');
                        link.href = domElementCanvas.toDataURL("image/png");
                        link.download = filename;

                        // Chequeando para browsers más viejos
                        if (document.createEvent) {
                            var event = document.createEvent('MouseEvents');
                            // Simulando clic para descargar
                            event.initMouseEvent("click", true, true, window, 0,
                                0, 0, 0, 0,
                                false, false, false, false,
                                0, null);
                            link.dispatchEvent(event);
                        } else {
                            // Simulando clic para descargar
                            link.click();
                        }
                    }
                });
            }
})