function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}
function cargarArchivo(forma)
{
forma.axn.value='aplicar.find';
forma.submit();
}

function fdespliega(forma,valor){
	bootbox.dialog({ 
 	    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
 	    message : "<h5 class='text-center'><strong> Deseas aplicar el archivo </strong></h5>",
 	    buttons : {
 	    	confirm: {
 	            label: "Aceptar",
 	           className: 'bootbox-close-button principal',
 	            callback: function(result){
 	            	 if (result) {
 	            		forma.axn.value='aplicar.findtype';
 	            		forma.archivo.value=valor;
 	            		forma.submit();
 	            		forma.target='_self';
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
/*var aut = confirm("Deseas aplicar el archivo");		
    if(aut){
        forma.axn.value='aplicar.findtype';
        forma.archivo.value=valor;
        forma.submit();
        forma.target='_self';
    }   */
}