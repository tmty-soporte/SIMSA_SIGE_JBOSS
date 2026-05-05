function fBtnFind(forma){
    forma.axn.value='consulta';
    forma.submit();
}
function fBtnEditar(forma){
    forma.axn.value='generar';
    forma.submit();
}
function fValida(forma){
	return true;
}

function fvalBuscar(forma){
    return true;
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
		    message : "<h5 class='text-center'><strong> Desea generar los Archivos Seleccionados </strong></h5>",
		    buttons : {
		    	confirm: {
		            label: "Aceptar",
		            className: 'bootbox-close-button principal' ,
		            callback: function(result){
		            	 if (result) {
		            		forma.axn.value = 'generar';
		         			forma.submit();		
		            	 }
					  }
		        },
		        cancel: {
		            label: "Cancelar",
		            className: 'bootbox-close-button principal'
		        }
		    }
		   });
       /* var aut = confirm("Cofirme que desea generar los Archivos Seleccionados.");		
		if(aut){
			forma.axn.value = 'generar';
			forma.submit();		
		}*/
	}else{
		ALERTAGENERAL("Seleccione uno o mas registros.");
	}
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}

function fBtnSubmitR(forma,axn,val){
        var axnSelf = 'consulta';
	if('pager.first' == axn || 'pager.prev' == axn || 'pager.next' == axn || 'pager.last' == axn){
		forma.axnPager.value = axn;
                forma.axn.value = axnSelf;
		forma.submit();
	}else if('pager.jump' == axn){
		forma.j2p.value = val;
		forma.axnPager.value = axn;
                forma.axn.value = axnSelf;
		forma.submit();
	}else if('pager.setPg' == axn){
		forma.pgs.value = val;
		forma.axnPager.value = axn;
                forma.axn.value = axnSelf;
		forma.submit();
	}else if('consulta' == axn){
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
function fQuitaCuenta(selSource,selTarget,all,forma){

forma.a.disabled=true;
//	forma.aimg.src="img/botonultimo3.gif";
//	forma.aimg.alt="";
	
	forma.b.disabled=true;
//	forma.bimg.src="img/botonsiguiente3.gif";
//	forma.bimg.alt="";
	
	forma.c.disabled=true;
//	forma.cimg.src="img/botonprevio3.gif";
//	forma.cimg.alt="";

	forma.d.disabled=true;
//	forma.dimg.src="img/botonprimero3.gif";
//	forma.dimg.alt="";

	forma.e.disabled=true;
//	forma.eimg.src="img/botonTop3.gif";
//	forma.eimg.alt="";

	forma.f.disabled=true;
//	forma.fimg.src="img/botonUp3.gif";
//	forma.fimg.alt="";

	forma.g.disabled=true;
//	forma.gimg.src="img/botonDown3.gif";
//	forma.gimg.alt="";

	forma.h.disabled=true;
//	forma.himg.src="img/botonBottom3.gif";
//	forma.himg.alt="";
	ALERTAGENERAL("Este proceso puede demorar un poco. Espere por favor.");
	
	var i = 0;
	while(i<selSource.length){
		if(all || selSource.options[i].selected){
			selTarget.options[selTarget.length] = new Option(selSource.options[i].text,selSource.options[i].value);
			selSource.options[i] = null;
		}else i++;
	}
	
	
	forma.a.disabled=false;
//	forma.aimg.src="img/botonultimo1.gif";
//	forma.aimg.alt="Agregar Todos";
	
	forma.b.disabled=false;
//	forma.bimg.src="img/botonsiguiente1.gif";
//	forma.bimg.alt="Agregar";
	
	forma.c.disabled=false;
//	forma.cimg.src="img/botonprevio1.gif";
//	forma.cimg.alt="Quitar";

	forma.d.disabled=false;
//	forma.dimg.src="img/botonprimero1.gif";
//	forma.dimg.alt="Quitar Todos";

	forma.e.disabled=false;
//	forma.eimg.src="img/botonTop1.gif";
//	forma.eimg.alt="";

	forma.f.disabled=false;
//	forma.fimg.src="img/botonUp1.gif";
//	forma.fimg.alt="";

	forma.g.disabled=false;
//	forma.gimg.src="img/botonDown1.gif";
//	forma.gimg.alt="";

	forma.h.disabled=false;
//	forma.himg.src="img/botonBottom1.gif";
//	forma.himg.alt="";
}
function fBtnRuta(forma){
                forma.target = '_self'
	        forma.axn.value = 'muestraRutas';
		forma.submit();
}
function fAgregaCuenta(selSource,selTarget,all,forma){
	
	forma.a.disabled=true;
//	forma.aimg.src="img/botonultimo3.gif";
//	forma.aimg.alt="";
	
	forma.b.disabled=true;
//	forma.bimg.src="img/botonsiguiente3.gif";
//	forma.bimg.alt="";
	
	forma.c.disabled=true;
//	forma.cimg.src="img/botonprevio3.gif";
//	forma.cimg.alt="";

	forma.d.disabled=true;
//	forma.dimg.src="img/botonprimero3.gif";
//	forma.dimg.alt="";

	forma.e.disabled=true;
//	forma.eimg.src="img/botonTop3.gif";
//	forma.eimg.alt="";

	forma.f.disabled=true;
//	forma.fimg.src="img/botonUp3.gif";
//	forma.fimg.alt="";

	forma.g.disabled=true;
//	forma.gimg.src="img/botonDown3.gif";
//	forma.gimg.alt="";

	forma.h.disabled=true;
//	forma.himg.src="img/botonBottom3.gif";
//	forma.himg.alt="";

			
			//AQUI EMPIEZA PARA TENER LA O LAS CUENTAS SELECCIONADAS EN SIN ASIGNAR
						var cuentaTarget = "";
						var cuentaTarget2 = "";
						var banderaCadena = 1;
						var banderaEncontroCuenta = 0;
						var cadenaCuenta = "";
						//var m = 37;
						var j = 0;
						var k = 0;
                                                var z = 0;
						var cuentasSource="";
                                                var listaSource="";
                                                var elemSeleccionadosTarget="";
						while(j<selSource.length){
                                                    var mSource = 0;
                                                    var cadSource=selSource.options[j].text;
                                                    var encontroPipe="f";
                                                    z=cadSource.length-1;
                                                    while(encontroPipe=="f"){
                                                     if(cadSource.charAt(z)!='|')
                                                        mSource++;
                                                     else
                                                        encontroPipe="t";
                                                     z--;
                                                    }
                                                    mSource+=3;
                                                    var mSourceAux=mSource;
                                                    listaSource+=selSource.options[j].text+"/";
							if(all || selSource.options[j].selected){
                                                                        
									cuentaTarget = selSource.options[j].text;
                                                                        elemSeleccionadosTarget += cuentaTarget+"/";
									while(banderaCadena==1){
									  
									  cuentaTarget2 = cuentaTarget.substr(selSource.options[j].text.length-mSource,1);
									
									  if(cuentaTarget2>='0' && cuentaTarget2<='9'){
										cadenaCuenta+=cuentaTarget2;
									  }
									  else{
									   var cadenaCuentaFinal="";
									   for(k=0;k<cadenaCuenta.length;k++){
										 cadenaCuentaFinal+=cadenaCuenta.substr(cadenaCuenta.length-(k+1),1);
									   }
									   
									   banderaCadena=0;
									  }
									  mSource++;
									}
									cuentasSource+=cadenaCuentaFinal+"/";
									cadenaCuenta="";
									banderaCadena=1;
									mSource=mSourceAux;
								}
								j++;
						}
						var cuentasSourceAux = cuentasSource;
						cuentasSourceAux = cuentasSource.substr(0,cuentasSource.length-(1));// <-cuentas seleccionadas a pasar al lado derecho
                                                forma.cuentasSource.value=cuentasSourceAux;
                                                var listaSourceAux = listaSource;
                                                listaSourceAux = listaSource.substr(0,listaSource.length-(1));//lista completa del source
                                                forma.listaSource.value=listaSourceAux;
                                                var elemSeleccionadosTargetAux = elemSeleccionadosTarget;
                                                elemSeleccionadosTargetAux = elemSeleccionadosTarget.substr(0,elemSeleccionadosTarget.length-(1));//elementos seleccionados target
                                                forma.elementosSeleccionadosSource.value=elemSeleccionadosTargetAux;
			
			//AQUI TERMINA PARA TENER LA O LAS CUENTAS SELECCIONADAS EN SIN ASIGNAR
			
			
			//AQUI EMPIEZA PARA ENCONTRAR EL PRIMER ELEMENTO QUE ENCUENTRE SELECCIONADO PARA PONER EN ESA POSICION LA O LAS CUENTAS SELECCIONADAS EN EL TARGET
			
						var cuentaTarget = "";
						var cuentaTarget2 = "";
						var banderaCadena = 1;
						var banderaEncontroCuenta = 0;
						var cadenaCuenta = "";
						//var m = 37;
						var j = 0;
						var k = 0;
						var cuentasTarget="";
						var encontroSeleccionada=0;
                                                
						while(j<selTarget.length){
                                                    var mTarget = 0;
                                                    var cadTarget=selTarget.options[j].text;
                                                    var encontroPipe="f";
                                                    z=cadTarget.length-1;
                                                    while(encontroPipe=="f"){
                                                     if(cadTarget.charAt(z)!='|')
                                                        mTarget++;
                                                     else
                                                        encontroPipe="t";
                                                     z--;
                                                    }
                                                    mTarget+=3;
                                                    var mTargetAux=mTarget;
							if(all || selTarget.options[j].selected){
                                                                        
									encontroSeleccionada=1;
									cuentaTarget = selTarget.options[j].text;
									while(banderaCadena==1){
									  cuentaTarget2 = cuentaTarget.substr(selTarget.options[j].text.length-mTarget,1);
									  if(cuentaTarget2>='0' && cuentaTarget2<='9'){
										cadenaCuenta+=cuentaTarget2;
									  }
									  else{
									   var cadenaCuentaFinal="";
									   for(k=0;k<cadenaCuenta.length;k++){
										 cadenaCuentaFinal+=cadenaCuenta.substr(cadenaCuenta.length-(k+1),1);
									   }
									   
									   banderaCadena=0;
									  }
									  mTarget++;
									}
									cuentasTarget+=cadenaCuentaFinal;
									cadenaCuenta="";
									banderaCadena=1;
                                                                        mTarget=mTargetAux;
									//m=37;
								}
								j++;
								if(encontroSeleccionada==1)
									break;
						}
                                                
                                                var l = 0;
                                                var listaTarget="";
                                                
                                                while(l<selTarget.length){
                                                 listaTarget+=selTarget.options[l].text+"/";
                                                 l++;
                                                }
                                                
						var cuentasTargetAux = cuentasTarget;
						//ALERTAGENERAL("primer cuenta target->"+cuentasTargetAux); //<-esta variable es la primer cuenta que encontro seleccionada para pasar al lado derecho
                                                forma.cuentaTarget.value=cuentasTargetAux;
                                                var listaTargetAux = listaTarget;
                                                listaTargetAux = listaTarget.substr(0,listaTarget.length-(1));//lista completa del target
                                                forma.listaTarget.value=listaTargetAux;
						if(cuentasTargetAux==""){
                                                    fAgregaCuenta2(selSource,selTarget,all,forma);
                                                }
                                                else
                                                    {
                                                       if(forma.elementosSeleccionadosSource.value=="")
                                                        ALERTAGENERAL("Seleccione al menos una cuenta sin asignar");
                                                       else{                                                       
                                                           forma.axn.value = 'acomodaRutas';
                                                           forma.submit();
                                                       }
                                                    }
							
	forma.a.disabled=false;
//	forma.aimg.src="img/botonultimo1.gif";
//	forma.aimg.alt="Agregar Todos";
	
	forma.b.disabled=false;
//	forma.bimg.src="img/botonsiguiente1.gif";
//	forma.bimg.alt="Agregar";
	
	forma.c.disabled=false;
//	forma.cimg.src="img/botonprevio1.gif";
//	forma.cimg.alt="Quitar";

	forma.d.disabled=false;
//	forma.dimg.src="img/botonprimero1.gif";
//	forma.dimg.alt="Quitar Todos";

	forma.e.disabled=false;
//	forma.eimg.src="img/botonTop1.gif";
//	forma.eimg.alt="";

	forma.f.disabled=false;
//	forma.fimg.src="img/botonUp1.gif";
//	forma.fimg.alt="";

	forma.g.disabled=false;
//	forma.gimg.src="img/botonDown1.gif";
//	forma.gimg.alt="";

	forma.h.disabled=false;
//	forma.himg.src="img/botonBottom1.gif";
//	forma.himg.alt="";
}

function fAgregaCuenta2(selSource,selTarget,all,forma){
	
	forma.a.disabled=true;
//	forma.aimg.src="img/botonultimo3.gif";
//	forma.aimg.alt="";
	
	forma.b.disabled=true;
//	forma.bimg.src="img/botonsiguiente3.gif";
//	forma.bimg.alt="";
	
	forma.c.disabled=true;
//	forma.cimg.src="img/botonprevio3.gif";
//	forma.cimg.alt="";

	forma.d.disabled=true;
//	forma.dimg.src="img/botonprimero3.gif";
//	forma.dimg.alt="";

	forma.e.disabled=true;
//	forma.eimg.src="img/botonTop3.gif";
//	forma.eimg.alt="";

	forma.f.disabled=true;
//	forma.fimg.src="img/botonUp3.gif";
//	forma.fimg.alt="";

	forma.g.disabled=true;
//	forma.gimg.src="img/botonDown3.gif";
//	forma.gimg.alt="";

	forma.h.disabled=true;
//	forma.himg.src="img/botonBottom3.gif";
//	forma.himg.alt="";
	ALERTAGENERAL("Este proceso puede demorar un poco. Espere por favor.");
                    var j = 0;
                    while(j<selTarget.length)
                        if(selTarget.options[j++].selected)
                            break;
	var i = 0;
	
	while(i<selSource.length){
		if(all || selSource.options[i].selected){
                            var k = selTarget.length;
                            while(k>j){
                            selTarget.options[k] = new Option(selTarget.options[k-1].text,selTarget.options[k-1].value);
                            k--;
                            }
                            selTarget.options[j] = new Option(selSource.options[i].text,selSource.options[i].value);
                            selTarget.options[j].selected=true;
                            selSource.options[i] = null;
                            i--;
                            j++;
		}
                i++;
	}
	
	forma.a.disabled=false;
//	forma.aimg.src="img/botonultimo1.gif";
//	forma.aimg.alt="Agregar Todos";
	
	forma.b.disabled=false;
//	forma.bimg.src="img/botonsiguiente1.gif";
//	forma.bimg.alt="Agregar";
	
	forma.c.disabled=false;
//	forma.cimg.src="img/botonprevio1.gif";
//	forma.cimg.alt="Quitar";

	forma.d.disabled=false;
//	forma.dimg.src="img/botonprimero1.gif";
//	forma.dimg.alt="Quitar Todos";

	forma.e.disabled=false;
//	forma.eimg.src="img/botonTop1.gif";
//	forma.eimg.alt="";

	forma.f.disabled=false;
//	forma.fimg.src="img/botonUp1.gif";
//	forma.fimg.alt="";

	forma.g.disabled=false;
//	forma.gimg.src="img/botonDown1.gif";
//	forma.gimg.alt="";

	forma.h.disabled=false;
//	forma.himg.src="img/botonBottom1.gif";
//	forma.himg.alt="";
}

function fBuscamanzana(selSource,selTarget,all){
var manzana = "";
var manzanaTarget = "";
var i = 0;
var j = 0;

while(i<selSource.length){
		if(selSource.options[i].selected){
						manzana = selSource.options[i].text;
						manzana = manzana.substr(selSource.options[i].text.length-11,4);
						while(j<selTarget.length){
							manzanaTarget = selTarget.options[j].text;
							manzanaTarget = manzanaTarget.substr(selTarget.options[j].text.length-11,4);
							if(manzana==manzanaTarget)
								selTarget.options[j].selected=true;
							j++;	
						}
                            
		}
				j=0;
                i++;
	}

}

function fBtnSubmitOrdena(forma){

        forma.axn.value = 'ordenaRuta';
        forma.target = '_self';
        forma.submit();

}
function fBtnDefineRangos(forma){
 
        for(var i = 0; i < forma.asignados.length;i++)
           forma.asignados.options[i].selected = true;
        if(forma.asignados.length != 0){
              forma.axn.value = 'muestraSubRutas';
              forma.submit();
        }else{
             ALERTAGENERAL('Imposible Continuar: La ruta principal esta vacía.')
         }
        

}
function fBtnAgregarSubRuta(forma){
        forma.axn.value = 'agregaSubRutas';
        forma.submit();

}
function fBtnBorrarSubRuta(forma){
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
		    message : "<h5 class='text-center'><strong> &#191;Desea que se eliminen la(s) subruta(s) seleccionadas&#63;</strong></h5>",
		    buttons : {
		    	confirm: {
		            label: "Aceptar",
		            className: 'bootbox-close-button principal' ,
		            callback: function(result){
		            	 if (result) {
		            		 forma.axn.value = 'borraSubRutas';
		         			forma.submit();		
		            	 }
					  }
		        },
		        cancel: {
		            label: "Cancelar",
		            className: 'bootbox-close-button principal'
		        }
		    }
		   });
       /* var aut = confirm("Desea que se eliminen la(s) subruta(s) seleccionadas.");		
		if(aut){
			forma.axn.value = 'borraSubRutas';
			forma.submit();		
		}*/
	}else{
		ALERTAGENERAL("Seleccione uno o mas registros.");
	}
}

function validaRangos(forma){
    var total = 0;
    for (var i = 0; i < forma.elements.length; i++) {
        var elem = forma.elements[i];
        if (elem.type == "text" && elem.name.indexOf("rango_")!=-1) { 
            if( elem.value == "" ){
            ALERTAGENERAL("El Rango no debe ir vacío");
            elem.focus(); 
            return false;
            }else{
              if(fvalidarCaracter(elem,'numerico')!=true){
                ALERTAGENERAL("El Rango debe ser un número entero");
                elem.focus();
                return false;
                } 
            } 
        }
          if (elem.type == "select-one" && elem.name.indexOf("lecturista_")!=-1) { 
            if( elem.value == "" ){
            ALERTAGENERAL("Seleccione el lecturista correspondiente a cada SubRuta");
            elem.focus(); 
            return false;
            }
        }
         if (elem.type == "select-one" && elem.name.indexOf("notificador_")!=-1) { 
            if( elem.value == "" ){
            ALERTAGENERAL("Seleccione el notificador correspondiente a cada SubRuta");
            elem.focus(); 
            return false;
            }
        }
    }
    
    for (var i = 0; i < forma.elements.length; i++) {
        var elem = forma.elements[i];
        if (elem.type == "text" && elem.name.indexOf("rango_")!=-1) { 
            total+=parseFloat(elem.value);
        }
    }
    
    if(parseFloat(total) == parseFloat(forma.numCuentas.value))
    return true;
    else
    ALERTAGENERAL("Los suma de los rangos debe ser igual al No. de Cuentas");
}
function sumaRangos(event, forma){
    if(obtenTecla(event)=='13')
        return false;
    var total = 0;
    
    for (var i = 0; i < forma.elements.length; i++) {
          var elem = forma.elements[i];
           if (elem.type == "text" && elem.name.indexOf("rango_")!=-1) { 
                if( elem.value == "" ){
                elem.value = 0;
                }else{
                  if(fvalidarCaracter(elem,'numerico')!=true){
                    ALERTAGENERAL("El Rango debe ser un número entero");
                    elem.focus();
                    return false;
                    } 
                } 
                total+=parseFloat(elem.value);
                forma.restaRangos = parseFloat(forma.numCuentas.value)-parseFloat(total);
                if( elem.value == 0 ){
                elem.value = "";
                }
            }
        }
      
        if(forma.totalRangos != null)
        forma.totalRangos.value = total;
        if(forma.cuentasFaltantes != null){
          if(parseFloat(forma.numCuentas.value)-parseFloat(total) != 0){
            if(parseFloat(forma.numCuentas.value)-parseFloat(total) > 0)
               forma.cuentasFaltantes.value = parseFloat(forma.numCuentas.value)-parseFloat(total);
            else
               forma.cuentasFaltantes.value = "X";
          }
          else
            forma.cuentasFaltantes.value = "OK";
        
        }

}
function calculaRangos(event, forma){
var total = 0;
var numCuentas = forma.numCuentas.value;
for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text" && elem.name.indexOf("rango_")!=-1) { 
          total++;
        }
    }
    var value = parseInt(numCuentas/total);
    var mod = parseInt(numCuentas%total);
    for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text" && elem.name.indexOf("rango_")!=-1) { 
          if(value > mod && mod > 0){
                elem.value = value + 1;
                mod--;
          }else{
                elem.value = value;
          }
        }
    }
    
    sumaRangos(event, forma);
    
}
function fBtnEntrega(forma){
                forma.target = '_self'
	        forma.axn.value = 'muestraSubRutas';
		forma.submit();
}

function fBtnImprimirSubRutas(forma){
var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		bootbox.dialog({
		    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
		    message : "<h5 class='text-center'><strong> &#191;Desea imprimir la SubRuta seleccionada&#63;</strong></h5>",
		    buttons : {
		    	confirm: {
		            label: "Aceptar",
		            className: 'bootbox-close-button principal' ,
		            callback: function(result){
		            	 if (result) {
		            		 window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=600,height=600');
		            		 forma.target = '_detail';
		            		 forma.axn.value = 'imprimirSubRuta';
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
		/*var aut = confirm('Confirme que desea imprimir la SubRuta seleccionada.');
if(aut){
                        window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=600,height=600');
		        forma.target = '_detail';
			forma.axn.value = 'imprimirSubRuta';
			forma.submit();	
                        forma.target = '_self';
                  }*/
	}else{  
		ALERTAGENERAL("Seleccione solamente un registro.");
	}

}

function fVerificaActualizarLecturista(forma){
	var iFlag = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked) iFlag++;
		}
	}
	if(iFlag == 1){  
		document.forms[0].bLecturista.style.visibility='visible';
		document.forms[0].lecturista.style.visibility='visible';
	}else{  
		document.forms[0].bLecturista.style.visibility='hidden';
		document.forms[0].lecturista.style.visibility='hidden';
	}
	
}

function fActualizarLecturista(forma){
			forma.axn.value = 'updateLecturista';
			forma.submit();	

}

function onEnterCuenta(event, forma,selTarget,all){
    var band=0;
    var cuenta = "";
    var cadenaCuenta = "";
    if( obtenTecla(event) =='13'){
    
        for (var i = 0; i < forma.elements.length; i++) {
            var elem = forma.elements[i];
            if (elem.type == "text") {
                if(elem.name == "cuentaAux"){
                    if( elem.value != "" ){
                        if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0){
                            ALERTAGENERAL("*Cuenta (Debe Ser Numérica y mayor que 0)");
                            //return false;
                        }else{ 
                            //////////////////////////////////////////////////////////
                            band=1;
                            cuenta = elem.value;
                            /////////////////////////////////////////////////////////
                        }
                    }
                }
            }
        }
        if(band==1){
            var cuentaTarget = "";
            var cuentaTarget2 = "";
            var banderaCadena = 1;
            var banderaEncontroCuenta = 0;
            var i = 37;
            var j = 0;
            var k = 0;
            var aux = 0;
            //cuenta = elem.value;
            while(j<selTarget.length){
                //cuentaTarget = selTarget.options[j].text;
                cadenaCuentaFinal = selTarget.options[j].value ;
                if(cuenta==cadenaCuentaFinal){
                    selTarget.options[j].selected=true;
                    banderaEncontroCuenta=1;
                }
                else
                    selTarget.options[j].selected=false;
                j++;
                cadenaCuenta="";
                banderaCadena=1;
            }	   
        }
        if(banderaEncontroCuenta==0)
            ALERTAGENERAL("Cuenta no Encontrada");
        return false;
    }
    return true;
}

function onEnterCuenta2(event, forma,selSource,selTarget,all){
var band=0;
var cuenta = "";
var cadenaCuenta = "";
if( obtenTecla(event) =='13'){


for (var i = 0; i < forma.elements.length; i++) {
      var elem = forma.elements[i];
       if (elem.type == "text") {
           if(elem.name == "cuentaAux2"){
            if( elem.value != "" ){
                if(fvalidarCaracter(elem,'numerico')!=true || elem.value == 0){
                   ALERTAGENERAL("*Cuenta (Debe Ser Numúrica y mayor que 0)");
                   //return false;
                }else{ 
//////////////////////////////////////////////////////////
						band=1;
						cuenta = elem.value;
						elem.value="";
						
/////////////////////////////////////////////////////////
                }
            }
          }
		  }
	   }
	   if(band==1){
						var cuentaTarget = "";
						var cuentaTarget2 = "";
						var banderaCadena = 1;
						var banderaEncontroCuenta = 0;
						var i = 37;
						var j = 0;
						var k = 0;
						var posCuenta = 0;
						//cuenta = elem.value;
						while(j<selSource.length){
							//cuentaTarget = selSource.options[j].text;
							cadenaCuentaFinal = selSource.options[j].value;
                                                        if(cuenta==cadenaCuentaFinal){
								selSource.options[j].selected=true;
								banderaEncontroCuenta=1;
								
								posCuenta = j;
							}
							else
								selSource.options[j].selected=false;
							j++;
							cadenaCuenta="";
							banderaCadena=1;
							i=37;
						}
						//ALERTAGENERAL("sin asignar "+selSource.length);
						//ALERTAGENERAL("posicion "+posCuenta);
						if(forma.pasaAsignar.checked && banderaEncontroCuenta==1){
							selTarget.options[selTarget.length] = new Option(selSource.options[posCuenta].text,selSource.options[posCuenta].value);
							selSource.options[posCuenta] = null;
						}
	   
	   }
	   if(banderaEncontroCuenta==0)
		ALERTAGENERAL("Cuenta no Encontrada");
            return false;
  }
  return true;
}

		  
function fBtnTransfer(forma){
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
        //forma.axn.value = 'transfer';   
        forma.axn.value = 'checkLectSumm';
        forma.transfer.disabled = true;
        forma.submit();
    }
}
function fBtnSincronizarMDB (forma) {
	bootbox.dialog({
	    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
	    message : "<h5 class='text-center'><strong> &#191;Deseas sincronizar los catalogos&#63;</strong></h5>",
	    buttons : {
	    	confirm: {
	            label: "Aceptar",
	            className: 'bootbox-close-button principal' ,
	            callback: function(result){
	            	 if (result) {
	            		 forma.axn.value = 'sincronizarMDB';
	            	     forma.sincronizarMDB.disabled = false;
	            	     forma.submit();
	            	 }
				  }
	        },
	        cancel: {
	            label: "Cancelar",
	            className: 'bootbox-close-button principal'
	        }
	    }
	   });
   /* var r = confirm("?Deseas sincronizar los catalogos?");
    if (r == true) {
        forma.axn.value = 'sincronizarMDB';
        forma.sincronizarMDB.disabled = false;
        forma.submit();
    }*/
}