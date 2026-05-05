function fLoad()
{
    
    if(document.getElementById('accept')=="[object]")
    {
        var mnsj=document.getElementById("accept").value;
        if (mnsj == "1")
        {
            ALERTAGENERAL("La asignacion del número de localización fue existosa");
            document.getElementById('accept').value = "";
            //document.getElementById('reqId').value = ""; 
        }
        else
        {
            if (mnsj == "4")
            {
                ALERTAGENERAL("No se puede realizar su petición. Comuníquese con la administración del sistema.");
                document.getElementById('accept').value = "";
                //document.getElementById('reqId').value = ""; 
            }
        }
    }
}


function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fvalidaCampos(forma){
        var band = true;
        var cad = "";
        if( !fvalidarCaracter(forma.folId, 'numerico') ) {band=false; cad += "*Folio (Debe ser numérico)<br>";} //CONTRATO CARGADO CUENTA
        if( !fvalidarCaracter(forma.clnId, 'numerico') ) {band=false; cad += "*Cliente (Debe ser numérico)<br>";}
        if( forma.clnId.value == "0" ) {band=false; cad += "*Cliente (Debe ser mayor de cero)<br>";}
        if( forma.reqId.value == "0" ) {band=false; cad += "*Solicitud (Debe ser mayor de cero)<br>";}
        if( !fvalidarCaracter(forma.reqId, 'numerico') ) {band=false; cad += "*Solicitud (Debe ser numérico)<br>";}
        if(!band){
            ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
            return false;
        }
        else{
            fBtnBuscar( forma );
            return false;
        }
}

function fBtnBuscar( forma ){
    forma.axn.value = 'findRequest';
    forma.submit();
    forma.target = '_self';
}

function fBtnEncuentraCliente(forma){
    forma.clnId.value = "";
    addNewField(forma,"fieldRet","clnId");
    addNewField(forma,"axnRet","find");
    addNewField(forma,"actionRet","generacionContrato.do");
    forma.action='clnLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnEncuentraFolio(forma){
    forma.folId.value = "";
    addNewField(forma,"fieldRet","folId");
    addNewField(forma,"axnRet","find");
    addNewField(forma,"actionRet","generacionContrato.do");
    forma.action='folLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnAcciones(forma, axn, varios, accion,contratoPagado,contratoEntregado ){
	var bFlag = false;
        var numChecks = 0;
        var ccp=0;
        var flagImprime = 0;
	var elems = forma.elements;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){
				var bAnonimos = checkAnonimos(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
				var folio = bAnonimos.split("/")[0];
				var cuenta = bAnonimos.split("/")[1];
				var estatus = bAnonimos.split("/")[2];
                                var metId = bAnonimos.split("/")[3];
                                var anonymousFlag = bAnonimos.split("/")[4];
				ccp=bAnonimos.split("/")[5];
                                flagImprime = bAnonimos.split("/")[7];
                                bFlag = true;
				numChecks++;
			}
		}
	}
	if(bFlag){
                if(((varios == 'false') && (parseInt(numChecks) == 1)) ||  ((varios == 'true') && (parseInt(numChecks) >= 1))){
				//->
                                         if(estatus == "POR ASIGNAR LOCALIZACION" && anonymousFlag == 1 && axn == "genera.Contrato")
                                         {
                                            ALERTAGENERAL("No se puede generar contrato sin antes asignar localizacion");
                                            return false;
                                         }
                                        
					if(folio==0 && cuenta ==0 && axn == "genera.Contrato"){
						if(estatus=="LOCALIZACION ASIGNADA"){
							bootbox.dialog({ 
						 	    title : "</div> <h3 class='text-center'>ADVERTENCIA</h3>",
						 	    message : "<h5 class='text-center'><strong> El proceso siguiente generará la creación de una nueva cuenta <br> &#191;Esta seguro que desea ejecutar el proceso&#63;</strong></h5>",
						 	    buttons : {
						 	    	confirm: {
						 	            label: "Aceptar",
						 	           className: 'bootbox-close-button principal',
						 	            callback: function(result){
						 	            	 if (result) {
						 	            		forma.axn.value = axn ;
												forma.submit();				  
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
					}
							//var aut = confirm("ADVERTENCIA: El proceso siguiente generará la creación de una nueva cuenta, ¿Esta seguro que desea ejecutar el proceso?");
						else{
							ALERTAGENERAL("No se puede generar la creación de la cuenta, el estatus de la solicitud debe de estar en LOCALIZACION ASIGNADA");
							var aut = false;
						}
					}
					else{
						if(folio>0 && cuenta>0 && axn == "genera.Contrato" && (estatus == "CONTRATO CARGADO A LA CUENTA" || estatus==contratoPagado || estatus==contratoEntregado)){
							 ALERTAGENERAL("La solicitud por contrato con cargo a la cuenta ya tiene una cuenta creada, imposible volver a generar");
							 var aut = false;
						}
                                                    else if(folio>0 && cuenta>0 && accion=="cancelar"){
                                                        ALERTAGENERAL("La solicitud de cancelar el contrato ya tiene una cuenta asignada.<br> Favor de cancelar la cuenta");
                                                        var aut = false;
                                                        }
						else{
							if(accion=="imprimir la factura"){
								bootbox.dialog({
					    		    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
					    		    message : "<h5 class='text-center'><strong> &#191;Desea " + accion + " del Contrato &#63;</strong></h5>",
					    		    buttons : {
					    		    	confirm: {
					    		            label: "Aceptar",
					    		            className: 'bootbox-close-button principal' ,
					    		            callback: function(result){
					    		            	 if (result) {
//					    		            		 /////////////////////////////////
					    		            		 
					    		            		 var iFlag = 0;
					    								var imprime=0;
					    								if(document.forms[0].cbId.length==undefined){
					    									var sTmp = document.forms[0].cbId.value;
					    		                                                        
					    									var sSepara = sTmp.split("/")[1];
					    		                                                        //var sSeparaFolio = parseInt(sTmp.split("/")[2]);
					    		                                                        
					    									if(sSepara==contratoPagado || sSepara == contratoEntregado && folio >0){
					    									}
					    									else
					    										{imprime++;}
					    								}
					    								else{
					    										for(var j = 0; j<document.forms[0].cbId.length; j++ ){
					    											if(document.forms[0].cbId[j].checked){
					    											var sTmp = document.forms[0].cbId[j].value;
					    		                                                                        
					    											var sSepara = sTmp.split("/")[1];
					    		                                                                        //var sSeparaFolio = parseInt(sTmp.split("/")[2]);
					    		                                                                        
					    											if(sSepara==contratoPagado || sSepara ==contratoEntregado && folio >0){
					    				
					    											}
					    											else
					    												{imprime++;     
					    		                                                                               }
					    											}
					    										}
					    									}					
					    								 if(imprime == 0){	
					    								////////////////
					    									window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
					    									forma.target = '_detail';
					    									forma.axn.value = axn;
					    									forma.submit();	
					    									forma.target = '_self';
					    									forma.axn.value='find';
					    									setTimeout("document.forms[0].submit()",1000)							
					    								}else{
					    								ALERTAGENERAL("Para imprimir la factura del contrato el estatus de la solicitud debe de estar en los siguientes estatus:<br>CONTRATO PAGADO<br>CONTRATO ENTREGADO<br>y no debe pertenecer a un contrato cargado a la cuenta");
					    			
					    								}
					    		            		 
//					    		            		 /////////////////////////////////
					    		            	 }
					    					  }
					    		        },
					    		        cancel: {
					    		            label: "Cancelar",
					    		            className: 'bootbox-close-button principal',
					    		            callback: function(result){
					    		            	var aut = false;
					    		            }
					    		        }
					    		    }
					    		   });
								// var aut = confirm("Desea " + accion + " del Contrato");
							}
							else{
								bootbox.dialog({
					    		    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
					    		    message : "<h5 class='text-center'><strong> &#191;Desea " + accion + " el Contrato &#63;</strong></h5>",
					    		    buttons : {
					    		    	confirm: {
					    		            label: "Aceptar",
					    		            className: 'bootbox-close-button principal' ,
					    		            callback: function(result){
					    		            	 if (result) {
//					    		            		 ///////////////////////////////////////////
					    		            		 
					    		            		 if(flagImprime==0){
					                                        ALERTAGENERAL("No puede imprimir el contrato.");
					                                        }else{
											var iFlag = 0;
											var imprime=0;
											if(document.forms[0].cbId.length==undefined){
												var sTmp = document.forms[0].cbId.value;
												var sSepara = sTmp.split("/")[1];                                                        
												if(sSepara==contratoPagado || sSepara == contratoEntregado || sSepara == "CONTRATO CARGADO A LA CUENTA"){
												}
												else
													{ imprime++;}
											}
											else{
													for(var j = 0; j<document.forms[0].cbId.length; j++ ){
														if(document.forms[0].cbId[j].checked){
														var sTmp = document.forms[0].cbId[j].value;
														var sSepara = sTmp.split("/")[1];
														if(sSepara==contratoPagado || sSepara ==contratoEntregado || sSepara == "CONTRATO CARGADO A LA CUENTA"){
														}
														else
															{imprime++;}
														}
													}
												}	
					                                                        
											 if(imprime == 0){
					                                                    if(ccp == 1){
					                                                        //if(metId!="null"){//validamos que la cuenta tenga un medidor asociado   
					                                                            ////////////////
					                                                            window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
					                                                            forma.target = '_detail';
					                                                            forma.axn.value = axn;
					                                                            forma.submit();	
					                                                            forma.target = '_self';
					                                                            forma.axn.value='find';
					                                                            setTimeout("document.forms[0].submit()",1000);
					                                                            return true;
					                                                        /*}
					                                                        else
					                                                        {
					                                                            ALERTAGENERAL("Para imprimir el contrato la cuenta tiene que tener asignado un medidor");
					                                                        }*/
					                                                    }
					                                                    else
					                                                      {     
					                                                            if(ccp==0)
					                                                            { 
					                                                                ALERTAGENERAL("Para imprimir el contrato la cuenta no debe presentar cargos por pagar");
					                                                                return false;
					                                                            }
					                                                            if(ccp==-1)
					                                                            {
					                                                                ALERTAGENERAL("Para imprimir el contrato la cuenta debe tener asignados los cargos correspondientes");
					                                                                return false;
					                                                            }
					                                                      }
											}else{
											ALERTAGENERAL("Para imprimir el contrato el estatus de la solicitud debe de estar en cualquiera de los siguientes estatus:<br>CONTRATO PAGADO<br>CONTRATO ENTREGADO<br>CONTRATO CARGADO A LA CUENTA");
						
											}
										  }
					    		            		 
//					    		            		 ///////////////////////////////////////////
					    		            	 }
					    					  }
					    		        },
					    		        cancel: {
					    		            label: "Cancelar",
					    		            className: 'bootbox-close-button principal',
					    		            callback: function(result){
					    		            	var aut = false;
					    		            }
					    		        }
					    		    }
					    		   });
								//var aut = confirm("Desea " + accion + " el Contrato");
							}
                                                       
                                                    }
					}
					if(aut){
                                        
					if(accion=="imprimir"){
                                        
					/////////////////   
                                        /*if(flagImprime==0){
                                        ALERTAGENERAL("No puede imprimir el contrato.");
                                        }else{
						var iFlag = 0;
						var imprime=0;
						if(document.forms[0].cbId.length==undefined){
							var sTmp = document.forms[0].cbId.value;
							var sSepara = sTmp.split("/")[1];                                                        
							if(sSepara==contratoPagado || sSepara == contratoEntregado || sSepara == "CONTRATO CARGADO A LA CUENTA"){
							}
							else
								{ imprime++;}
						}
						else{
								for(var j = 0; j<document.forms[0].cbId.length; j++ ){
									if(document.forms[0].cbId[j].checked){
									var sTmp = document.forms[0].cbId[j].value;
									var sSepara = sTmp.split("/")[1];
									if(sSepara==contratoPagado || sSepara ==contratoEntregado || sSepara == "CONTRATO CARGADO A LA CUENTA"){
									}
									else
										{imprime++;}
									}
								}
							}	
                                                        
						 if(imprime == 0){
                                                    if(ccp == 1){
                                                        //if(metId!="null"){//validamos que la cuenta tenga un medidor asociado   
                                                            ////////////////
                                                            window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
                                                            forma.target = '_detail';
                                                            forma.axn.value = axn;
                                                            forma.submit();	
                                                            forma.target = '_self';
                                                            forma.axn.value='find';
                                                            setTimeout("document.forms[0].submit()",1000);
                                                            return true;
                                                        }
                                                        else
                                                        {
                                                            ALERTAGENERAL("Para imprimir el contrato la cuenta tiene que tener asignado un medidor");
                                                        }
                                                    }
                                                    else
                                                      {     
                                                            if(ccp==0)
                                                            { 
                                                                ALERTAGENERAL("Para imprimir el contrato la cuenta no debe presentar cargos por pagar");
                                                                return false;
                                                            }
                                                            if(ccp==-1)
                                                            {
                                                                ALERTAGENERAL("Para imprimir el contrato la cuenta debe tener asignados los cargos correspondientes");
                                                                return false;
                                                            }
                                                      }
						}else{
						ALERTAGENERAL("Para imprimir el contrato el estatus de la solicitud debe de estar en cualquiera de los siguientes estatus:<br>CONTRATO PAGADO<br>CONTRATO ENTREGADO<br>CONTRATO CARGADO A LA CUENTA");
	
						}
					  }*/}
					  else{
                                                if(accion=="imprimir la factura"){
					/////////////////
						/*var iFlag = 0;
						var imprime=0;
						if(document.forms[0].cbId.length==undefined){
							var sTmp = document.forms[0].cbId.value;
                                                        
							var sSepara = sTmp.split("/")[1];
                                                        //var sSeparaFolio = parseInt(sTmp.split("/")[2]);
                                                        
							if(sSepara==contratoPagado || sSepara == contratoEntregado && folio >0){
							}
							else
								{imprime++;}
						}
						else{
								for(var j = 0; j<document.forms[0].cbId.length; j++ ){
									if(document.forms[0].cbId[j].checked){
									var sTmp = document.forms[0].cbId[j].value;
                                                                        
									var sSepara = sTmp.split("/")[1];
                                                                        //var sSeparaFolio = parseInt(sTmp.split("/")[2]);
                                                                        
									if(sSepara==contratoPagado || sSepara ==contratoEntregado && folio >0){
		
									}
									else
										{imprime++;     
                                                                               }
									}
								}
							}					
						 if(imprime == 0){	
						////////////////
							window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
							forma.target = '_detail';
							forma.axn.value = axn;
							forma.submit();	
							forma.target = '_self';
							forma.axn.value='find';
							setTimeout("document.forms[0].submit()",1000)							
						}else{
						ALERTAGENERAL("Para imprimir la factura del contrato el estatus de la solicitud debe de estar en los siguientes estatus:<br>CONTRATO PAGADO<br>CONTRATO ENTREGADO<br>y no debe pertenecer a un contrato cargado a la cuenta");
	
						}*/
					  }
                                          else{
							/*forma.axn.value = axn ;
							forma.submit();				  
							return true;*/
                                                        }
                                              }
                }//<-
            }
			else
                    ALERTAGENERAL("Seleccione solamente un registro.");
		
	}
	else
	  ALERTAGENERAL("Seleccione uno o mas registros.");
          
    return false;
}

function fBtnOtrosCargos(forma){
	var iFlag = 0;
        var sol;
        var anonymousFlag
	var elems = forma.elements;
	var bAnonimos2 = 0;
        var folio;
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){ 
                                                      //var bAnonimos = checkAnonimos(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
							var bAnonimos = checkAnonimos(elems[i].nextSibling.nextSibling,elems[i].checked,forma);                                                        
							sol=bAnonimos.split("/")[6];
                                                        folio = bAnonimos.split("/")[0];
							var cuenta = bAnonimos.split("/")[1];
							var estatus = bAnonimos.split("/")[2];
                                                        anonymousFlag = bAnonimos.split("/")[4];
                        if(estatus == "POR ASIGNAR LOCALIZACION" && anonymousFlag == 0)
                        {
                            ALERTAGENERAL("No se puede generar contrato sin antes asignar localizacion");
                            return false;
                        }
							//ALERTAGENERAL("folio = "+folio+" cuenta="+cuenta+" estatus="+estatus+" Con Cargo a la Cuenta= "+anonymousFlag);
							if(folio > 0 && cuenta == 0 && (estatus == "LOCALIZACION ASIGNADA" || estatus == "CON RESULTADO")){
                                                                 if(anonymousFlag=="1" && cuenta > 0 && folio>0)
                                                                         bAnonimos2=2;
                                                                 if(anonymousFlag=="1" && cuenta == 0)
                                                                    {    
                                                                        ALERTAGENERAL("SOLICITUD CON CARGO A LA CUENTA, Se debe generar la cuenta para aplicar cargos");
                                                                        return false;
                                                                    }
                                                                 if(anonymousFlag=="0" && folio > 0)
                                                                        bAnonimos2=1;   
								//bAnonimos2=1;
							}
							else{
								if(cuenta >= 0 && estatus == "CONTRATO CARGADO A LA CUENTA"){
                                                                    if(anonymousFlag=="1" && cuenta > 0 && folio>0)
                                                                         bAnonimos2=2;
                                                                    if(anonymousFlag=="1" && cuenta == 0)
                                                                    {    
                                                                        ALERTAGENERAL("SOLICITUD CON CARGO A LA CUENTA, Se debe generar la cuenta para aplicar cargos");
                                                                        return false;
                                                                    }
                                                                    if(anonymousFlag=="0" && folio > 0)
                                                                        bAnonimos2=1;
                                                                    if(anonymousFlag=="0" && folio==0)
                                                                        {
                                                                            ALERTAGENERAL("No se pueden hacer cargos a la solicitud, Se debe generar la cuenta");
                                                                            return false;
                                                                        }
								}
								
							}
                                                        if(folio > 0 && cuenta == 0 && estatus == "POR ASIGNAR LOCALIZACION"){
                                                                 if(anonymousFlag=="1" && cuenta > 0 && folio>0)
                                                                         bAnonimos2=2;
                                                                 if(anonymousFlag=="1" && cuenta == 0)
                                                                    {    
                                                                        ALERTAGENERAL("SOLICITUD CON CARGO A LA CUENTA, Se debe generar la cuenta para aplicar cargos");
                                                                        return false;
                                                                    }
                                                                 if(anonymousFlag=="0" && folio > 0)
                                                                        bAnonimos2=4;   
                                                                    //bAnonimos2=4;
                                                        }
                                                        /*if(bAnonimos==1) //se cumpio la condicion, puede pasar a otros cargos
							   bAnonimos2=1;
							else{
								if(bAnonimos==2){
									bAnonimos2=2;
								}
								else
									bAnonimos2=3
							}*/
								
                            iFlag++;
                            fllave(elems[i]);
                        }
		}
	}
	if(iFlag == 1){
                  if(bAnonimos2==4){
                          forma.action='otroscargos.do?axn=findRequest&reqId='+cuenta+'&axnRetOtrosCargos='+''+'&actionRetOtrosCargos=ligarCuentasLotes.do.do?folId=';
			  forma.axn.value='';
			  forma.submit();
                  }else{
                          if(bAnonimos2==1){
                                  forma.action='otroscargos.do?axn=findRequest&flagFromGC=true&reqId='+fsolicitud()+'&axnRetOtrosCargos='+'findRequest'+'&actionRetOtrosCargos=generacionContrato.do?reqId='+fsolicitud();
                                  forma.axn.value='';
                                  forma.submit();
                          }
                          else{
                                  if(bAnonimos2==2){
                                  var accion=
                                          forma.action='otroscargos.do?axn=findAccount&accId='+cuenta+'&flagFromGC=true&solicitud='+sol+'&folId='+folio+'&axnRetOtrosCargos='+'findAccount'+'&actionRetOtrosCargos=generacionContrato.do?axn=findRequest&folId='+folio;
                                          forma.axn.value='';
                                          forma.submit();
                                  }
                                  else
                                        ALERTAGENERAL("No puedes hacer cargos a esa solicitud, verifica el estatus");
                          }
		}	
	}
    else{  
            ALERTAGENERAL("Seleccione solamente un registro.");
	}
}


var solicitud="";

function fllave(cb){ 
    solicitud="";
    for(var i=0;i<cb.value.length;i++)
        if(cb.value.charAt(i)>='0' && cb.value.charAt(i)<='9')
            solicitud += cb.value.charAt(i);
}

function fsolicitud(){
    return solicitud;
}

function checkAnonimos(control,check,forma){
	return control.value;
}

function fBtnEditContract(forma){
    var bFlag = false;
    var numChecks = 0;
    var ccp=0;
    var flagImprime = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked){
                var bAnonimos = checkAnonimos(elems[i].nextSibling.nextSibling,elems[i].checked,forma);
                var folio = bAnonimos.split("/")[0];
                var cuenta = bAnonimos.split("/")[1];
                var estatus = bAnonimos.split("/")[2];
                var metId = bAnonimos.split("/")[3];
                var anonymousFlag = bAnonimos.split("/")[4];
                ccp=bAnonimos.split("/")[5];
                var reqId=bAnonimos.split("/")[6];
                flagImprime = bAnonimos.split("/")[7];
                bFlag = true;
                numChecks++;
            }
        }
    }
    if(bFlag && numChecks == 1){
        if(cuenta == 0){
            forma.action='servicios.do?axn='+'editContract'+'&axnRetAltaContrato='+'findRequest'+'&actionRetAltaContrato=generacionContrato.do&reqId='+reqId;
            forma.axn.value='';
            forma.submit();
            return false;
        } else {
            ALERTAGENERAL('Es imposble editar el contrato.<br>El contrato ya tiene una cuenta generada.');
            return false;
        }
    } else {
        ALERTAGENERAL('Seleccione solamente un registro.');
        return false;
    }
}

function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","altaAdicion");
    addNewField(forma,"actionRet","aclaraciones.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fBtnFlagImprimeContrato(forma){

        var iFlag = 0;
	var elems = forma.elements;
        
	//var bAnonimos2 = "NO";
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){ 
                                           var bAnonimos = elems[i].nextSibling.nextSibling.name.split('d')[1];
                                               var bestatus = elems[i].nextSibling.nextSibling.value;
                                                        var estatusContrato = bestatus.split("/")[7];
                            iFlag++;
                            //fllave(elems[i]);
                        }
		}
	}
        if(iFlag > 1){  // forma.axn.value
            ALERTAGENERAL("Seleccione solamente un registro.");
	}else
        {
	  if(iFlag == 1 )
          {
             //forma.action='ligarLotes.do?axn=findRequests&reqId='+bAnonimos+'&retLigarCuentasLaxn='+'findRequest'+'&retLigarCuentasLdo=generacionContrato.do';
             forma.axn.value='banderaImprimeContrato';
             forma.banderaImprime.value = estatusContrato;
	     forma.submit();    	
          }
          else
          {
            if(iFlag == 0)
                ALERTAGENERAL("Seleccione solamente un registro.");
           
          }
                
        }
}

function fBtnAsignarLot(forma){
	var iFlag = 0;
	var elems = forma.elements;
	var bAnonimos2 = "NO";
	for(var i = 0; i < elems.length; i++){
		if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
			if(elems[i].checked){ 
                                               var bAnonimos = elems[i].nextSibling.nextSibling.name.split('d')[1];
                                               var bestatus = elems[i].nextSibling.nextSibling.value;
                                                        var estatus = bestatus.split("/")[2];
                                                        if(estatus == "POR ASIGNAR LOCALIZACION"){
                                                                bAnonimos2="OK";
                                                        }
                            iFlag++;
                            fllave(elems[i]);
                        }
		}
	}
        if(iFlag > 1){  
            ALERTAGENERAL("Seleccione solamente un registro.");
	}else
        {
	  if(iFlag == 1 &&  bAnonimos2 == "OK")
          {
             forma.action='ligarLotes.do?axn=findRequests&reqId='+bAnonimos+'&retLigarCuentasLaxn='+'findRequest'+'&retLigarCuentasLdo=generacionContrato.do';
             forma.axn.value='';
	     forma.submit();    	
          }
          else
          {
            if(iFlag == 0)
                ALERTAGENERAL("Seleccione solamente un registro.");
            else
                ALERTAGENERAL("No puedes asignar lotes esa solicitud, verifica el estatus");
          }
                
        }
}

function fBtnAltaContrato(forma){
     forma.action='servicios.do?axn='+'null'+'&axnRetAltaContrato='+'findRequest'+'&actionRetAltaContrato=generacionContrato.do';
     forma.axn.value='';
     forma.submit();  
}



function submitUser(event, forma)
{
         if(obtenTecla(event)==13)
           { 
              fvalidaCampos(document.forms[0]);
               return false;
            } 
         return true;
}