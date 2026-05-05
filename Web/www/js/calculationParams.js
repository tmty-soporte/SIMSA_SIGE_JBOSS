function fvalBuscar(forma){
         return true;
}
function fValida(forma){
         return true;
}
function fBuscar(forma){
    band=true;
    cad="";
    if(forma.periodoComercial.value == "-1"){band=false;cad+="*Seleccione un periodo.<br>";}
    if(forma.inSys.value == "-1"){band=false;cad+="*Seleccione una empresa.<br>";}
    if(band!=false){
        fBtnSubmit(forma,'findParameters');
    }
    else ALERTAGENERAL(cad);  
}
function valNumeros(event, value){
    if( obtenTecla(event) != 46){
        return soloNumeros(event);
    }else{
        if(value != null && fTrim(value).length != 0){
            if(value.indexOf(".") == -1)
                return true;
            else
                return false;
        }
    }  
    return false;
} 

function fBtnGuardar(forma,axn){
valBand=true;
valCad="";
fValidaFactorCorreccion(forma);
fValidaPoderCalorifico(forma);
if(valBand != false){
//    var aut;
    if(axn == "insertParameters"){
//        aut = confirm("Se insertaran los par?metros.<br>Periodo:"+forma.periodoComercial4e.value+"<br>Factor Correcci?n Total: "+forma.factorCorreccion4e.value+"<br>Valor Balance: "+forma.poderCalorifico4e.value);
        bootbox.dialog({
    	    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
    	    message : "<h5 class='text-center'><strong> Se insertaran los par&aacute;metros. <br> Periodo:"+forma.periodoComercial4e.value+"<br>Factor Correcci&oacute;n Total: "+forma.factorCorreccion4e.value+"<br>Valor Balance: "+forma.poderCalorifico4e.value +"</strong></h5>",
    	    buttons : {
    	    	confirm: {
    	            label: "Aceptar",
    	            className: 'bootbox-close-button principal',
    	            callback: function(result){
    	            	 if (result) {
    	            		 forma.axn.value = axn;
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
    }
    if(axn == "updateParameters"){
//        aut = confirm("Esta seguro de actualizar los par?metros para el Periodo:"+forma.periodoComercial.value+"?<br>Factor Correcci?n Total: "+forma.factorCorreccion4e.value+"<br>Valor Balance: "+forma.poderCalorifico4e.value);
        bootbox.dialog({
    	    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
    	    message : "<h5 class='text-center'><strong>&#191;Esta seguro de actualizar los par&aacute;metros para el Periodo:"+forma.periodoComercial.value+"?<br> Factor Correcci&oacute;n Total: "+forma.factorCorreccion4e.value+"<br>  Valor Balance: "+forma.poderCalorifico4e.value +"&#63;</strong></h5>",
    	    buttons : {
    	    	confirm: {
    	            label: "Aceptar",
    	            className: 'bootbox-close-button principal',
    	            callback: function(result){
    	            	 if (result) {
    	            		 forma.axn.value = axn;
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
    }
    /*if(aut){
            forma.axn.value = axn;
            forma.submit();		
        }*/
}else{
    ALERTAGENERAL("Verifique los campos:<br>"+valCad); 
}
}
function fValidaFactorCorreccion(forma){
    if(forma.factorCorreccion4e.value.length != 0){
                    if(parseFloat(forma.factorCorreccion4e.value) >= 2 ){
                        valCad+="*Factor de Correción Total (Debe ser menor a 2).<br>";
                        valBand=false;
                    }else{
                        if(forma.factorCorreccion4e.value.length < 6){
                            valCad+="*Factor de Correción Total (Debe tener un entero y 4 decimales).<br>";
                            valBand=false;
                        }
                    }
            }/*else{
                            valCad+="*Factor de Correci?n Total (No debe ser vac?o).<br>";
                            valBand=false;
            }*/
}
function fValidaPoderCalorifico(forma){
            if(forma.poderCalorifico4e.value.length != 0){
                    if(parseFloat(forma.poderCalorifico4e.value) >= 1 ){
                        valCad+="*Valor Balance (Debe ser menor a 1).<br>";
                        valBand=false;
                    }else{
                        if(forma.poderCalorifico4e.value.length < 9){
                            valCad+="*Valor Balance (Debe tener 8 decimales).<br>";
                            valBand=false;
                        }
                    }
            }else{
                            valCad+="*Valor Balance (No debe ser vacío).<br>";
                            valBand=false;
            }             
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){
            fBuscar(forma);
            return false
        }
     return true  
}
