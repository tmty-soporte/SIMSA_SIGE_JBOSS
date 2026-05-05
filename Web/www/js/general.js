
function submenuCollap(forma){ //funcion que cierra el menu de admn en collapse
	$(document).ready(function(){
		if ($('li.m').hasClass("active")) {
			$('ul.menu-open').removeAttr("style");
			$("ul").removeClass( "menu-open" );
			$("ul li.m").removeClass( "active" );
			event.stopPropagation()
		}
		
	});
	
}
function menuDesplegado(forma){
	
	$(document).ready(function(){
		$( "#men" ).empty();
		$("#men").load('common/menu.jsp #sec');
   		/*$("ul li.no").each(function(){
   			
   			$('ul li.no:last').css("position", "relative");
   			$('ul li.no:last').css("visibility", "");
   			$( "ul li.no:last" ).removeClass( "no" ).addClass( "si" );
   		});
   		$('ul.sidebar-menu').reset();*/
   	});
}
function menuArriba(forma){
	
		/*$('ul li.si:first').css("position", "absolute");
		$('ul li.si:first').css("visibility", "hidden");
		$( "ul li.si:first" ).removeClass( "si" ).addClass( "no" );*/
		

		var el = $('ul.sidebar-menu li.si:first');
		$("ul.sidebar-menu").append(el);
		
	}
	function menuAbajo(forma) {
	/*$('ul li.no:last').css("position", "relative");
	$('ul li.no:last').css("visibility", "");
	$( "ul li.no:last" ).removeClass( "no" ).addClass( "si" );*/
	var el = $('ul.sidebar-menu li.si:last');
	$("ul.sidebar-menu").prepend(el);
	
}
function ESPERE_SOBREMODAL(mostrar) {
	if (mostrar == 1)
		$('#modalLoader').modal('show');
	if (mostrar == 0)
		$('#modalLoader').modal('hide');

	$('#modalLoader').on('hidden.bs.modal', function(e) {
		$('body').addClass("modal-open");
	});
} 
function alert(mensaje) {
	mensaje = mensaje.replace(/Ã¡/gi,"á");
	mensaje = mensaje.replace(/Ã©/gi,"é");
	mensaje = mensaje.replace(/Ã­/gi,"í");
	mensaje = mensaje.replace(/Ã³/gi,"ó");
	mensaje = mensaje.replace(/Ãº/gi,"ú");
	mensaje = mensaje.replace(/Ã±/gi,"ñ");
	
	bootbox.dialog({
		title : "</div> <h3 class='text-center'>AVISO</h3>",
		message : "<h5 class='text-center'><strong>" + mensaje
		+ "</strong></h5>",
		buttons : {
			success : {
				label : "Aceptar",
				className : "btn-primary principal",
			}
		}
	});
}


function shcdp(obj){
	var s = "";
	for(var x in obj) s += x + ":'" + obj[x] + "'<br>";
		alert(s);
	if(obj != null && obj.length){
		s = "";
		for(var x = 0; x < obj.length; x++) s += x + ":'" + obj[x] + "'<br>";
			alert(s);
	}
}

function objProp(obj){
	var s = "";
	for(var x in obj) s += x + ":'" + obj[x] + "'  *  ";
		alert(s);
	if(obj != null && obj.length){
		s = "";
		for(var x = 0; x < obj.length; x++) s += x + ":'" + obj[x] + "'  *  ";
			alert(s);
	}
}

function getHostName(){
	url = document.URL.split('//');
	dir = url[1].split('/');
	return url[0] + '//' + dir[0] + '/' + dir[1]
}

function fToogleButtons(edo){
	var elems = document.forms[0].elements;
	if(document.all){
		document.all.trSalvar.style.visibility = (edo ? 'visible' : 'hidden');
	}else{
		document.getElementById('trSalvar').style.visibility = (edo ? 'visible' : 'hidden');
	}
	elems.btnBuscar.disabled   =  edo;
	elems.btnBorrar.disabled   =  edo;
	elems.btnAgregar.disabled  =  edo;
	elems.btnSalvar.disabled   = !edo;
	elems.btnCancelar.disabled = !edo;
}
function fCheckAll(controles,estado,nameLike){
	for(var i = 0; i < controles.length; i++)
		if(controles[i].type == 'checkbox')
			if(nameLike){
				if(controles[i].name.indexOf(nameLike) != -1) controles[i].checked=estado;
			}else controles[i].checked=estado;
		}

		function checkIt(cb,estado){
			if(!estado) cb.checked = estado;
		}
		window.name = "_mainWin";
		var vent = null;

		function fOpenWin(){
			try{
				if (vent != null) vent.close();
			}catch(e){
//		alert(e.name +"<br>"+ e.message);
}
vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=420,height=640');
return vent;
}

function fInputSetValues(value,iptName){
	var input = document.forms[0].elements[iptName];
//	alert(ctrSelect.name + " : " + arrOpciones.length);
input.value=value;
}

function fASetHTML(value,iptName){
	var input = document.getElementById(iptName);
//	alert(ctrSelect.name + " : " + arrOpciones.length);
input.innerHTML=value;
}

function fSetOptions(arrOpciones,selName){
	var ctrSelect = document.forms[0].elements[selName];
	if((document.forms[0].name=='admoncuentasForm' && ctrSelect.name=='giro') || (document.forms[0].name=='areaComercialReportForm' && ctrSelect.name=='giro')){
		if(cuenta==false){  
			ctrSelect.focus();
		}
	}
	else{
		try{
			ctrSelect.focus();
		}catch(exception){
			
		}
	}
//	alert(ctrSelect.name + " : " + arrOpciones.length);
ctrSelect.options.length = 0;
for(var i = 0; i < arrOpciones.length; i++)
	ctrSelect.options[i] = new Option(arrOpciones[i][0],arrOpciones[i][1]);
if(this.fSetValues) fSetValues(ctrSelect);
}
var ifObj = null;


function fDoGet(sURL){
	if(!document.createElement) return true;
	if(!ifObj && document.createElement){
		try{
			var tempIFrame = document.createElement('iframe');
			tempIFrame.setAttribute('id','ifHdn');
			tempIFrame.style.border   = '0px';
			tempIFrame.style.width    = '0px';
			tempIFrame.style.height   = '0px';
//			tempIFrame.style.width    = '500px';
//			tempIFrame.style.height   = '200px';
tempIFrame.style.position = 'absolute';
tempIFrame.style.top      = '0px';
//			tempIFrame.style.top      = '200px';
tempIFrame.style.left     = '0px';
ifObj = document.body.appendChild(tempIFrame);
if(document.frames) ifObj = document.frames['ifHdn'];
}catch(exception){
	document.body.innerHTML+=
	'<iframe id="ifHdn" style="border:0px;position:absolute;top:0px;left:0px;width:0px;height:0px;"><\/iframe>';
//			'<iframe id="ifHdn" style="border:0px;position:absolute;top:200px;left:0px;width:300px;height:50px;"><\/iframe>';
ifObj = new Object();
ifObj.document = new Object();
ifObj.document.location = new Object();
ifObj.document.location.iframe = document.getElementById('ifHdn');
ifObj.document.location.replace = function(location){
	this.iframe.src = location;
}
}
}
	if(navigator.userAgent.indexOf('Gecko') != -1 && !ifObj.contentDocument){ // NS6
		setTimeout('fDoGet("' + sURL + '")',10);
		return false;
	}
	var ifDoc;
	if(ifObj.contentDocument) ifDoc = ifObj.contentDocument;			 // NS6
	else if(ifObj.contentWindow  ) ifDoc = ifObj.contentWindow.document; // >IE5
	else if(ifObj.document       ) ifDoc = ifObj.document;				 // <IE5
	else return true;
	ifDoc.location.replace(sURL);
	return false;
}
function fFlip(selOrdena,src,dst){
	var tTmp = selOrdena.options[dst].text;
	var vTmp = selOrdena.options[dst].value;
	selOrdena.options[dst].text  = selOrdena.options[src].text;
	selOrdena.options[dst].value = selOrdena.options[src].value;
	selOrdena.options[src].text  = tTmp;
	selOrdena.options[src].value = vTmp;
	selOrdena.options[src].selected = false;
	selOrdena.options[dst].selected = true;
}
function fOrdenaBtn(selOrdena,cmnd){
	if(cmnd == 'U'){
		var i = 1;
		while(i < selOrdena.length){
			if(selOrdena.options[i].selected){
				fFlip(selOrdena,i,i-1);
				break;
			}else i++;
		}
	}else if(cmnd == 'D'){
		var i = 0;
		while(i < selOrdena.length-1){
			if(selOrdena.options[i].selected){
				fFlip(selOrdena,i,i+1);
				break;
			}else i++;
		}
	}else if(cmnd == 'B'){
		var i = 0;
		while(i < selOrdena.length-1){
			if(selOrdena.options[i].selected){
				for(; i < selOrdena.length-1; i++) fFlip(selOrdena,i,i+1);
					break;
			}else i++;
		}
	}else if(cmnd == 'T'){
		var i = 1;
		while(i < selOrdena.length){
			if(selOrdena.options[i].selected){
				for(; i > 0; i--) fFlip(selOrdena,i,i-1);
					break;
			}else i++;
		}
	}
}
function fBtnCancelar(){
	fToogleButtons(false);
}
function fBtnSubmit(forma,axn,val){
	if('pager.first' == axn || 'pager.prev' == axn || 'pager.next' == axn || 'pager.last' == axn){
		forma.axn.value = axn;
		forma.submit();
	}else if('pager.jump' == axn){
		forma.j2p.value = val;
		forma.axn.value = axn;
		forma.submit();
	}else if('pager.setPg' == axn){
		forma.pgs.value = val;
		forma.axn.value = axn;
		forma.submit();
	}else if('find' == axn){
		if(this.fvalBuscar){
			if(fvalBuscar(forma)){
				forma.axn.value = axn;
				forma.submit();
			}
		}else{
			alert('falta definir la funcion fvalBuscar!!!');
		}
	}else if(this.fValida){
		if(fValida(forma)){
			forma.axn.value = axn;
			forma.submit();
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}
function fBtnSend(forma){
	if(this.fValida){
		if(fValida(forma)){
			forma.target = window.opener.name = "_winMain";
			forma.submit();
			window.close();
			forma.target="_self";
		}
	}else{
		alert('falta definir la funcion fValida!!!');
	}
}
function fBtnBorrar(forma){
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
		bootbox.dialog({ 
			title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
			message : "<h5 class='text-center'><strong> &#191;Desea que se eliminen los datos&#63;</strong></h5>",
			buttons : {
				confirm: {
					label: "Aceptar",
					className: 'bootbox-close-button principal',
					callback: function(result){
						if (result) {
							forma.axn.value = 'deleteM';
							forma.submit();
							forma.target = '_self';
							return true;
						}
					}
				},
				cancel: {
					label: "Cancelar",
					className: 'bootbox-close-button principal',
					callback: function(result){
						if (!result) {
							return false;
						}
					} 
				}
			}
		});
       /* var aut = confirm("Desea que se eliminen los datos.");		
		if(aut){
			forma.axn.value = 'deleteM';
			forma.submit();
                        forma.target = '_self';
                        return true;
                    }*/
                }else{
                	alert("Seleccione uno o mas registros.");
                }
                return false;
            }
            function fOpenWinS(){
            	try{
            		if (vent != null) vent.close();
            	}catch(e){
//      alert(e.name +"\n"+ e.message);
}
vent = window.open('','_detail','scrollbars=yes,toolbar=no,width=420,height=640');
return vent;
}
function fBtnAgregar(forma){
	fOpenWin();
	forma.target = '_detail';
	forma.axn.value = 'popup.insert';
	forma.submit();
	forma.target = '_self';
}
function fBtnEditar(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		fOpenWin();
		forma.target = '_detail';
		forma.axn.value = 'popup.edit';
		forma.submit();
		forma.target = '_self';
	}else{  
		alert("Seleccione solamente un registro.");
	}
	return false;
}
function fOnLoad(event){
       // actualizaReloj();
       if(document.all && document.all.trSalvar)
       	document.all.trSalvar.style.visibility = 'hidden';
       else if(document.getElementById('trSalvar'))
       	document.getElementById('trSalvar').style.visibility = 'hidden';
       setMenu();
       if(isIE){
       	if( this.fLoad )
       		fLoad();
       }
       if(!isIE){
       	if( this.fLoadOthers )
       		fLoadOthers(event);
       }
   }

   function fOnLoadPopUp(){
   	if(document.all && document.all.trSalvar)
   		document.all.trSalvar.style.visibility = 'hidden';
   	else if(document.getElementById('trSalvar'))
   		document.getElementById('trSalvar').style.visibility = 'hidden';
   	setMenu();
   	if( this.fLoad ) fLoad();
   }
   function imprimirPagina() {
   	if(window.print)
   		window.print();
   	else
   		alert("Lo sentimos, tu navegador no tiene soporte para impresion desde la web. Para imprimir la pagina consulta la ayuda de tu Navegador");
   }
//funciones para el menu
function setMenu(){
	if(!document.getElementById && !document.createTextNode) return;
	var menu = document.getElementById('menu');
	if(menu == null) return;
	var lisMnu = menu.getElementsByTagName('li');
	for(var i = 0; i < lisMnu.length; i++){
		var firstUL = lisMnu[i].getElementsByTagName('ul')[0];
		if(firstUL){
			lisMnu[i].childNodes[0].onclick = function(){return false;}
			lisMnu[i].className = 'isParent';
			var apply=true;
			if('current' == lisMnu[i].className) apply = false;
			if(apply)
				for(var j=0; j < firstUL.getElementsByTagName('li').length; j++)
					if('current' == firstUL.getElementsByTagName('li')[j].className){
						apply = false;
						break;
					}
					if(apply){
						firstUL.className     = 'hiddenChild';
						lisMnu[i].onclick     = function(){showMenu(menu,this);}
						lisMnu[i].onmouseover = function(){showMenu(menu,this);}
						lisMnu[i].onmouseout  = function(){showMenu(menu,null);}
					}else{
						lisMnu[i].open      = true;
						firstUL.className   = 'shownChild';
						lisMnu[i].className = lisMnu[i].className.replace('isParent','isActive');
					}
				}
			}
		}
		function showMenu(menu,obj){
			var lisSubMnu = menu.getElementsByTagName('li');
			for(var i=0; i < lisSubMnu.length; i++){
				var isObj = (lisSubMnu[i] == obj);
				if(!lisSubMnu[i].open){
					var childUL = lisSubMnu[i].getElementsByTagName('ul')[0];
					if(childUL){
						isObj ? toogleMenu(childUL,'hiddenChild','shownChild') : toogleMenu(childUL,'shownChild','hiddenChild');
						isObj ? toogleMenu(lisSubMnu[i],'isParent','isActive') : toogleMenu(lisSubMnu[i],'isActive','isParent');
					}
				}
			}
		}
		function toogleMenu(tmpobj,tmporg,tmprep){
			tmpobj.className = tmpobj.className.replace(tmporg,tmprep);
		}
		function fActivo(img){
			if(img.src)
				/* img.src = img.src.replace(/1.gif/,'2.gif');*/
			return true;
		}
		function fInactivo(img){
			if(img.src)
				/*img.src = img.src.replace(/2.gif/,'1.gif');*/
			return true;
		}

		var isOp = (window.opera);
		var isIE = (window.attachEvent && !isOp);
		var isGk = (navigator.userAgent.indexOf('Gecko') >  - 1 && navigator.userAgent.indexOf('KHTML') ==  - 1);
		var isSafari = (navigator.userAgent.indexOf('Safari') >  - 1);
		var isMozilla = (navigator.userAgent.indexOf('Mozilla') >  - 1) || (navigator.userAgent.indexOf('Firefox') >  - 1);
		var isOpera = (navigator.userAgent.indexOf('opera') >  - 1);
		var isNS = (navigator.userAgent.indexOf('netscape') >  - 1);
		var isChrome = (navigator.userAgent.indexOf('Chrome') > - 1);

		function addNewField(forma, fieldName, fieldValue){
    // si no es IE o FF que se salga...
    // !isGk
    if (!isIE && !isGk && !isSafari && !isChrome && !isMozilla) {
    	alert("Solo estan soportados IE6+, FF, Gecko, NS, Safari, Chome, Opera");
    	return false;
    }
    var eNvo = null;
    if (isIE) {
    	eNvo = document.createElement("<input type='hidden' name='" + fieldName + "'>");
    }
    else {
    	if (isMozilla || isChrome || isSafari) {
    		eNvo = document.createElement("input");
    		eNvo.setAttribute("type", "hidden");
    		eNvo.setAttribute("name", fieldName);
    	} else if (isGk) {
    		eNvo = document.createElement("<input>");
    		eNvo.setAttribute("type", "hidden");
    		eNvo.setAttribute("name", fieldName);
    	}
    }
    eNvo.setAttribute("value", fieldValue);
    forma.appendChild(eNvo);
    return true;
}

function addNewFieldSelect(forma,fieldName,fieldValue){
	// si no es IE o FF que se salga...
	if(!isIE && !isGk){
		alert("Solo estan soportados IE6+ o FF");
		return false;
	}
	var eNvo = null;
	if(isIE){
                //eNvo = document.createElement("<select property='mbrId4e' type='hidden' name='" + fieldName + "'>");
                eNvo = document.createElement("<select property='mbrId4e' type='hidden' name='" + fieldName + "' value='" + fieldValue + "'>");
            }else if(isGk){
            	eNvo = document.createElement("<input>");
            	eNvo.setAttribute("type","hidden");
            	eNvo.setAttribute("name",fieldName);
            }
            eNvo.setAttribute("value",fieldValue);
            forma.appendChild(eNvo);
            return true;
        }
/*
<html: styleClass="input" property="mbrId4e" style="width:240px">
                    <html:options collection="marcasInsert.MBRID" property="mbrId"
                    labelProperty="mbrDescription"/></html:select>*/

                    function fBtnAgregarSelf(forma){
                    	forma.axn.value = 'self.insert';
                    	forma.submit();
                    	forma.target = '_self';
                    }

                    function fBtnEditarSelf(forma){
                    	forma.axn.value = 'self.edit';
                    	forma.target = '_self';
                    	forma.submit();
                    }

                    function fBtnCancelar(forma){
                    	forma.axn.value='find';
                    	forma.accId.value="";
                    	forma.folId.value="";
                    	forma.submit();
                    }

                    function fBtnMostrarSelf(forma){
                    	forma.axn.value = 'self.view';
                    	forma.submit();
                    	forma.target = '_self';
                    }

                    function fTrim(str){
                    	return str.replace(/^\s\s*/, '').replace(/\s\s*$/, '');
                    }

                    function fBtnSendSelf(forma){
                    	if(this.fValida){
                    		if(fValida(forma)){
                    			forma.axn.value='insert';
                    			forma.submit();
                    		}
                    	}else{
                    		alert('falta definir la funcion fValida!!!');
                    	}
                    	return false;
                    }

/*function muestraMsg(){
    msg.style.left = (screen.width) ? (screen.width-msg.clientWidth)/2 : 0;
    msg.style.top = (screen.height) ? (screen.height-msg.offsetHeight)/2 : 0;
    //msg.style.left = document.body.scrollLeft+(document.body.offsetWidth-msg.clientWidth)/2;
    //msg.style.top = document.body.scrollTop+(document.body.offsetHeight-msg.offsetHeight)/2;
    msg.style.visibility = '';
    if(typeof (menuDiv) != 'undefined'){
    menuDiv.style.visibility = 'hidden';
    } 
}*/

/*function ocultaMsg(){
    msg.style.visibility = 'hidden';
    if(typeof (menuDiv) != 'undefined'){
    menuDiv.style.visibility = '';
    }
}*/
function muestraMsg() {
	
    // Codigo para proporcionar el codigo.
    var myWidth = 0, myHeight = 0;
    if( typeof( window.innerWidth ) == 'number' ) {
      //Non-IE
      myWidth = window.innerWidth;
      myHeight = window.innerHeight;
  } else if( document.documentElement && ( document.documentElement.clientWidth || document.documentElement.clientHeight ) ) {
      //IE 6+ in 'standards compliant mode'
      myWidth = document.documentElement.clientWidth;
      myHeight = document.documentElement.clientHeight;
  } else if( document.body && ( document.body.clientWidth || document.body.clientHeight ) ) {
      //IE 4 compatible
      myWidth = document.body.clientWidth;
      myHeight = document.body.clientHeight;
  }
    //JJQ window.alert( 'General Width = ' + myWidth + 'Height = ' + myHeight );
    if(isGk){msg = document.getElementById('msg'); menuDiv = document.getElementById('menuDiv');}
    if (typeof (msg) != 'undefined') {
    	msg.style.left = (myWidth) ? (myWidth - msg.clientWidth - 100) / 2 : 0;
    	msg.style.top = (myHeight) ? (myHeight - msg.offsetHeight - 50) / 2 : 0;
      //JJQmsg.style.left = (screen.width) ? (screen.width - msg.clientWidth) / 2 : 0;
      //JJQ msg.style.top = (screen.height) ? (screen.height - msg.offsetHeight) / 2 : 0;
      msg.style.visibility = 'visible';
  }  
  if (typeof (menuDiv) != 'undefined') {
  	menuDiv.style.visibility = 'visible';
  }
}

function muestraMsgPopUp() {
	
    // Codigo para proporcionar el codigo.
    var myWidth = 0, myHeight = 0;
    if( typeof( window.innerWidth ) == 'number' ) {
      //Non-IE
      myWidth = window.innerWidth;
      myHeight = window.innerHeight;
  } else if( document.documentElement && ( document.documentElement.clientWidth || document.documentElement.clientHeight ) ) {
      //IE 6+ in 'standards compliant mode'
      myWidth = document.documentElement.clientWidth;
      myHeight = document.documentElement.clientHeight;
  } else if( document.body && ( document.body.clientWidth || document.body.clientHeight ) ) {
      //IE 4 compatible
      myWidth = document.body.clientWidth;
      myHeight = document.body.clientHeight;
  }
    //JJQ window.alert( 'General Width = ' + myWidth + 'Height = ' + myHeight );
    if(isGk){msg = document.getElementById('msg'); }
    if (typeof (msg) != 'undefined') {
    	msg.style.left = (myWidth) ? (myWidth - msg.clientWidth - 100) / 2 : 0;
    	msg.style.top = (myHeight) ? (myHeight - msg.offsetHeight - 50) / 2 : 0;
      //JJQmsg.style.left = (screen.width) ? (screen.width - msg.clientWidth) / 2 : 0;
      //JJQ msg.style.top = (screen.height) ? (screen.height - msg.offsetHeight) / 2 : 0;
      msg.style.visibility = 'visible';
  }
}

function ocultaMsg() {
	if(isGk){ msg = document.getElementById('msg'); menuDiv = document.getElementById('menuDiv'); }
	if (typeof (msg) != 'undefined') {
		menuDiv.style.visibility = 'hidden';
		msg.style.visibility = 'hidden';
	}
	if (typeof (menuDiv) != 'undefined') {
		menuDiv.style.visibility = 'hidden';
	}
}

function ocultaMsgPopUp() {
	if(isGk){ 
		msg = document.getElementById('msg'); 
	}
	if (typeof (msg) != 'undefined') {
        //menuDiv.style.visibility = 'hidden';
        msg.style.visibility = 'hidden';
    }
}

function fBuscaCuentaAclaracion( forma , axn , cuenta ){
	forma.action='aclaraciones.do?axn='+ axn +'&accId=' + cuenta;
	forma.axn.value='';
	forma.submit();
}
function fBuscaFolioAclaracion( forma , axn , folio ){
	forma.action='aclaraciones.do?axn='+ axn +'&folId=' + folio;
	forma.axn.value='';
	forma.submit();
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

function actualizaReloj(){

	/* Capturamos la Hora, los minutos y los segundos */ 
	marcacion = new Date()  
	
	/* Capturamos la Hora */ 
	Hora = marcacion.getHours()  
	
	/* Capturamos los Minutos */ 
	Minutos = marcacion.getMinutes()  
	
	/* Capturamos los Segundos */ 
	Segundos = marcacion.getSeconds()  
	
    /* Si la Hora, los Minutos o los Segundos 
    Son Menores o igual a 9, le a?adimos un 0 */ 
    
    if (Hora<=9) 
    	Hora = "0" + Hora 
    
    if (Minutos<=9) 
    	Minutos = "0" + Minutos 
    
    if (Segundos<=9) 
    	Segundos = "0" + Segundos 
    
    /* Termina el Script del Reloj */ 
    
    
    /* Coemienza e? Script de la Fecha */ 
    
    var Dia = new Array("Domingo", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "S&aacute;bado", "Domingo"); 
    var Mes = new Array("Enero","Febrero","Marzo","Abril","Mayo","Junio","Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"); 
    var Hoy = new Date(); 
    var Anio = Hoy.getFullYear(); 
    var Fecha = Dia[Hoy.getDay()] + ", " + Hoy.getDate() + " de " + Mes[Hoy.getMonth()] + " de " + Anio + ",   "; 
    
    /* Termina el script de la Fecha */ 
    
    
    /* Creamos 4 variables para darle formato a nuestro Script */ 
    var Inicio, Script, Final, Total 
    
    /*En Inicio le indicamos un color de fuente  y un tama?o */ 
    Inicio = "<font size=2 color=white>" 
    
    /* En Reloj le indicamos la Hora, los Minutos y los Segundos */ 
    Script = Fecha + Hora + ":" + Minutos + ":" + Segundos 
    
    /* En final cerramos el tag de la fuente */ 
    Final = "</font>"
    
    /* En total Finalizamos el Reloj uniendo las variables */ 
    Total = Inicio + Script + Final 
    
    /* Capturamos una celda para mostrar el Reloj */ 
   // if(document.getElementById('Fecha_Reloj')=="[object]")
   document.getElementById('Fecha_Reloj').innerHTML = Total 
   
   /* Indicamos que nos refresque el Reloj cada 1 segundo */ 
   setTimeout("actualizaReloj()",1000);
} 

//Esta funcion verifica que todos los elementos tipo texto no esten vacios
//en caso de que algun elemento no este vacío regresa true
function fValidFields(forma){
	var bFlag = false;
	var noSelects = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'text') {
			if(elems[i].value != ""  ){
				bFlag = true;
				break;
			}
		}
	}
	return bFlag;
}

var menuids=new Array("moduleMenu") //Enter id(s) of UL menus, separated by commas
var submenuoffset=-2 //Offset of submenus from main menu. Default is -2 pixels.

function createcssmenu(){
	for (var i=0; i<menuids.length; i++){
		if(document.getElementById(menuids[i])!=null){
			var ultags=document.getElementById(menuids[i]).getElementsByTagName("ul")
			for (var t=0; t<ultags.length; t++){
				ultags[t].parentNode.onmouseover=function(){
					this.getElementsByTagName("ul")[0].style.left=this.parentNode.offsetWidth+submenuoffset+4+"px"
					this.getElementsByTagName("ul")[0].style.display="block"
				}
				ultags[t].parentNode.onmouseout=function(){
					this.getElementsByTagName("ul")[0].style.display="none"
				}
			}
		}
	}
}


if (window.addEventListener)
	window.addEventListener("load", createcssmenu, false)
else if (window.attachEvent)
	window.attachEvent("onload", createcssmenu)

function obtenTecla(event) {
	var valorTecla = null;
	valorTecla = (document.all) ? event.keyCode : event.which;
	return valorTecla;
}

var agente = navigator.userAgent.toLowerCase();

var esMovil = {
	Android: function() {
		return agente.match(/android/i);
	},
	BlackBerry: function() {
		return agente.match(/blackberry/i);
	},
        //iOS es utilizado por los dispositivos de Apple
        iOS: function() {
        	return agente.match(/iphone|ipad|ipod/i);
        },
        //podemos diferenciar dispositivos de Apple individuales
        iPhone: function() {
        	return agente.match(/iphone/i);
        },
        Opera: function() {
        	return agente.match(/opera mini/i);
        },
       //IEMovile es el navegador de Windows Mobile
       IEMobile: function() {
       	return agente.match(/iemobile/i);
       },
        //Dispositivo movil
        Mobile : function() {
        	return agente.match(/mobile/i);
        },
        OldAndroid: function(){
        	return agente.match(/android 2.3.5/i);
        },
        cualquiera: function() {
        	return (esMovil.Android() || esMovil.BlackBerry() || esMovil.iOS() || esMovil.Opera() || esMovil.IEMobile() || esMovil.Mobile());
        }
    };

    function fChangeColorText(option,ID_NAME,FLAG_NAME,WRONG_COLOR,CORRECT_COLOR){

    	var element = document.getElementById(ID_NAME);
    	switch(option){
    		case    0:  element.style.color = WRONG_COLOR;
    		document.getElementById(FLAG_NAME).value = 0;
    		break;
    		case    1:  element.style.color = CORRECT_COLOR;
    		document.getElementById(FLAG_NAME).value = 1;
    		break;
    	}
    }
    function changeColorText(option){    
    	fChangeColorText(option,objName.Street(),objName.FlagName(),streetTextColor.WrongColor(),streetTextColor.CorrectColor());
    }
    function cambiarMayuscula(event, dato){
    	if( obtenTecla(event) != 37 && obtenTecla(event) != 38 && obtenTecla(event) != 39 && obtenTecla(event) != 40)
    		dato.value=dato.value.toUpperCase();
    }

    function streetSelected(selectElement,form){
    	if( esMovil.cualquiera()){
    		var calle = form.elements[objName.Street()];        
    		calle.value = selectElement.options[selectElement.selectedIndex].text;
    		cerrarDiv(objName.StreetNameDiv());
    		changeColorText(1);    
    	}
    }

    function streetSelectedOnChange(selectElement,form){    
    	if(esMovil.OldAndroid()){
    		streetSelected(selectElement,form);
    	}
    } 
    var SCREEN = 'screen';
    var objName = {
    	FlagName: function(){
    		var screen = document.getElementById(SCREEN).value;
    		switch(toNumber(screen)){ case 0:     return 'stateStreet';break;
    		default:    return 'stateStreet4e';break;}
    	},
    	Street: function(){
    		var screen = document.getElementById(SCREEN).value;
    		switch(toNumber(screen)){ case 0:     return 'calle';break;
    		default:    return 'calle4e';break;}
    	},
    	ResidentialZone: function(){
    		var screen = document.getElementById(SCREEN).value;
    		switch(toNumber(screen)){ case 0:     return 'colonia';break;
    		default:    return 'colonia4e';break;}
    	},
    	Sector: function (){
    		var screen = document.getElementById(SCREEN).value;
    		switch(toNumber(screen)){ case 0:     return 'sector';break;
    		default:    return 'sector4e';break;}
    	},
    	Subsystem: function(){
    		var screen = document.getElementById(SCREEN).value;
    		switch(toNumber(screen)){ case 0:     return 'subsistema';break;
    		default:    return 'subsistema4e';break;}
    	},
    	StreetNameDiv: function(){
    		return 'divCalle';
    	},
    	StreetId: function(){
    		var screen = document.getElementById(SCREEN).value;
    		switch(toNumber(screen)){ case 0:     return 'streetId';break;
    		default:    return 'streetId4e';break;}
    	}
    };
    var streetTextColor = {
    	WrongColor: function (){
    		return 'red';
    	},
    	CorrectColor: function(){
    		return 'green';
    	}
    };
    function initStreetColor(){
    	if(stateDocument.Enable()){
    		var street = document.getElementById(objName.Street());
    		var stateStreet = toNumber(document.getElementById(objName.FlagName()).value);
    		switch(stateStreet){ case 0:    street.style.color = streetTextColor.WrongColor();      break;
    			case 1:    street.style.color = streetTextColor.CorrectColor();    break;}
    		}
    		else{
    			setTimeout(initStreetColor,500);}
    		}
    		function toNumber(object){
    			if(!isNaN(object)){
    				return (object*1);}
    				else{
    					return 0;}
    				}

//Funciones para el funcionamiento del campo 'Calle'
function mostrarDiv( nombreDiv ) {
	div = document.getElementById( nombreDiv );    
	div.style.display = '';
	changeColorText(0);
}

function cerrarDiv( nombreDiv ) {
	div = document.getElementById( nombreDiv );
	div.style.display='none';
}

var timeCalle;
var timeFocus;

function validaDiv( form,campo){
	var nombreDiv = objName.StreetNameDiv();
	var NON_SELECTED = "-1";
    var elementRzn = form.elements[objName.ResidentialZone()];   //document.getElementById(RESIDENTIAL_ZONE);
    var elementSec = form.elements[objName.Sector()];             //document.getElementById(SECTOR);
    var elementSub = form.elements[objName.Subsystem()];          //document.getElementById(SUBSYSTEM);
    var ERROR_SHOW_STREETS = "Los campos siguientes tienen que tener algun elemento seleccionado: <br>";
    
    if( campo.value.length == 0){
    	cerrarDiv(nombreDiv);}
    	else{
    		if(elementRzn.value != NON_SELECTED && elementSec.value !=  NON_SELECTED && elementSub.value != NON_SELECTED){
    			mostrarDiv(nombreDiv);
    			if(campo.value.length > 0 ){
    				window.clearTimeout(timeCalle);
    				window.clearTimeout(timeFocus);
    				timeCalle = setTimeout(function(){ fDoGet('getSelect.do?axn=getCalles&trg=calleAux&calle='+campo.value+
    					'&colonia='+elementRzn.value+'&sector='+elementSec.value+'&subsistema='+elementSub.value);}, 700);
    				timeFocus = setTimeout(function(){ campo.focus(); },1200);
    			}
    		}
    		else {
    			if(elementRzn.value == NON_SELECTED){ERROR_SHOW_STREETS+="Colonia<br>";}
    			if(elementSec.value ==  NON_SELECTED){ERROR_SHOW_STREETS+="Sector<br>";}
    			if(elementSub.value == NON_SELECTED){ERROR_SHOW_STREETS+="Oficina<br>";}
    			alert(ERROR_SHOW_STREETS);
    			campo.value = "";
    		}
    	}
    	return true;
    }

    function eligeCalle(campo, form){ 
    	
    	var campoTrg = form.elements[objName.Street()];
    	var nombreDiv = objName.StreetNameDiv();
    	
    	if(campo.selectedIndex == "-1" || campo.value == "-1"){
    		cerrarDiv( nombreDiv );
    		return false;
    	}
    	var selText = campo.options[campo.selectedIndex].text;
    	selText = selText.split(" [")[0];
    	campoTrg.value = selText;
    	cerrarDiv( nombreDiv );
    	changeColorText(1);
    	document.getElementById(objName.StreetId()).value = campo.options[campo.selectedIndex].value;
    }

    var wichBrowser = {
    	IE : function(){
    		return agente.match(/msie/i);
    	},
    	FireFox: function(){
    		return agente.match(/firefox/i);
    	},
    	Chrome: function(){
    		return agente.match(/chrome/i);
    	}
    };
    
    var stateDocument = {
    	Enable: function(){
    		state = document.readyState.toString();
    		if(state == "complete"){
    			return true;}
    			else{return false;}
    		}
    	};
    	
    	function formatoDivCalle(){
    		var SALTO_LINEA = '<br>';
    		
    		if(wichBrowser.IE()){
    			document.write(SALTO_LINEA+SALTO_LINEA);
    		}
    	}


    	function bindReady(handler){
    		var called = false     
    		function ready() {
    			if (called) return
    				called = true
    			handler()
    		}     
    		if ( document.addEventListener ) {
    			document.addEventListener( "DOMContentLoaded", function(){
    				ready()
    			}, false )
    		} else if ( document.attachEvent ) { 
    			if ( document.documentElement.doScroll && window == window.top ) {
    				function tryScroll(){
    					if (called) return
    						if (!document.body) return
    							try {
    								document.documentElement.doScroll("left")
    								ready()
    							} catch(e) {
    								setTimeout(tryScroll, 0)
    							}
    						}
    						tryScroll()
    					}
    					document.attachEvent("onreadystatechange", function(){     
    						if ( document.readyState === "complete" ) {
    							ready()
    						}
    					})
    				}
    				if (window.addEventListener)
    					window.addEventListener('load', ready, false)
    				else if (window.attachEvent)
    					window.attachEvent('onload', ready)
    /*  else  // use this 'else' statement for very old browsers :)
        window.onload=ready
        */
    }
    readyList = []      
    function onReady(handler) {
    	if (!readyList.length) { 
    		bindReady(function() { 
    			for(var i=0; i<readyList.length; i++) { 
    				readyList[i]() 
    			} 
    		}) 
    	}   
    	readyList.push(handler) 
    }
    function excelExp(nameTable, nameExcel){
    	var nRows = $('#'+nameTable+' tbody tr').length;
    	if(nRows <= 2){
    		if($('#'+nameTable+' tbody td').length<=2){
    			alert("No existe información que descargar.");
    			return true;
    		} 
    	}
    	event.preventDefault ? event.preventDefault() : (event.returnValue = false);

    	jQuery("#"+nameTable).table2excel({
    		name : nameExcel,
    		filemname : "newfile",
    	});
    }