function shcdp(obj){
	var s = "";
	for(var x in obj) s += x + ":'" + obj[x] + "'\n";
	alert(s);
	if(obj != null && obj.length){
		s = "";
		for(var x = 0; x < obj.length; x++) s += x + ":'" + obj[x] + "'\n";
		alert(s);
	}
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
//		alert(e.name +"\n"+ e.message);
	}
	vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=380,height=320');
	return vent;
}

function fSetOptions(arrOpciones,selName){
	var ctrSelect = document.forms[0].elements[selName];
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
        var aut = confirm("Desea que se eliminen los datos.");		
		if(aut){
			forma.axn.value = 'deleteM';
			forma.submit();		
		}
	}else{
		alert("Seleccione uno o mas registros.");
	}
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
}
function fOnLoad(){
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
 img.src = img.src.replace(/1.gif/,'2.gif');
}
function fInactivo(img){
 img.src = img.src.replace(/2.gif/,'1.gif');
}

var isOp = window.opera;
var isIE = window.attachEvent && !isOp;
var isGk = navigator.userAgent.indexOf('Gecko') > -1 && navigator.userAgent.indexOf('KHTML') == -1;
function addNewField(forma,fieldName,fieldValue){
	// si no es IE o FF que se salga...
	if(!isIE && !isGk){
		alert("Solo estan soportados IE6+ o FF");
		return false;
	}
	var eNvo = null;
	if(isIE){
		eNvo = document.createElement("<input type='hidden' name='" + fieldName + "'>");
	}else if(isGk){
		eNvo = document.createElement("<input>");
		eNvo.setAttribute("type","hidden");
		eNvo.setAttribute("name",fieldName);
	}
	eNvo.setAttribute("value",fieldValue);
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
function muestraMsg(){
	msg.style.left		 = document.body.scrollLeft+(document.body.offsetWidth-msg.clientWidth)/2;
	msg.style.top		 = document.body.scrollTop+(document.body.offsetWidth-msg.clientWidth)/2;;
	msg.style.visibility = '';
}
function ocultaMsg(){
	//msg.style.visibility = 'hidden';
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
