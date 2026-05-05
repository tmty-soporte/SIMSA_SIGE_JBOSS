//$(document).ready(function(){
    //SE CARGAN TODOS LOS DATOS DE LA BRIGADA POR AJAX
    function findStatus(){
            var changeAreaContractor = 
             $.get( 'timbradoPagos.do',
                 {
               axn : 'axnajax',
           },
                    function(response) {
                      if (response.result == null || !response.result) {
                        setTimeout(function(){ findStatus()}, 3000);
                        return true;
                      }
                     $("#tablaAdentro").remove();
                     if (!$("#tablaAdentro").length) { 
                        var fechaFin;
                        if(response.hashMap.FECHA_FIN!=null)
                            fechaFin=response.hashMap.FECHA_FIN;
                        else
                            fechaFin=" ";  
                        $("#noData").remove();
                            $("#tablaAjax").html(
                                '<td width=20% align="center" id="process" valign="middle"><img src="img/loading_apple.gif" border="0" alt="Cargar" title="cargar" width=15px align="left" id="cargar">'+response.hashMap.PROCESS_PAYMENT_NUM+'</td>'+
                                '<td width=20% align="center" id="started" >'+response.hashMap.FECHA_INICIO+'</td>'+
                                '<td width=20% align="center" id="total">'+response.hashMap.TOTAL_PROCESS+'</td>'+
                                '<td width=20% align="center" id="payment">'+response.hashMap.PAYMENTS_PROCESED+'</td>'+
                                '<td width=20% align="center" id="paymentsF">'+response.hashMap.PAYMENTS_FAILED+'</td>'+
                                '<td width=20% align="center" id="finish">'+fechaFin+'</td>'+
                                '<td width=20% align="center" id="paymentS">'+response.hashMap.PAYMENT_STATUS+'</td>'
                                );
                    }
                    
                     if(response.hashError) {
                     //Agregar los errores en la tabla de errores
                        $("#idx").show();
                        $("#tablaErrores > tbody").html("");
                        $("#tablaErrores tbody").append(
                                    '<tr class="headerGrid">'+
                                        '<th>Proceso de Facturacion</th>'+
                                        '<th>Cuenta</th>'+
                                        '<th>Fecha de Error</th>'+
                                        '<th>Mensaje</th>'+
                                    '</tr>');
                        $(response.hashError).each(function(indice1, elemento1){
                            $(response.hashError[indice1]).each(function(indice, elemento) {
                             var clase="tableResults"; 
                             if((indice1%2)!=1)
                                clase+="0";
                            else 
                                clase+="1";
                                $("#tablaErrores tbody").append(
                                    '<tr align="center" class="'+clase+'" id="errorID">'+
                                        '<td width=13% align="center">'+elemento.PROCESS_PAYMENT_NUM+'</td>'+
                                        '<td width=13% align="center">'+elemento.ACC_FOL+'</td>'+
                                        '<td width=13% align="center">'+elemento.ERROR_DATE+'</td>'+
                                        '<td width=13% align="center">'+elemento.ERROR_MESSAGE+'</td>'+
                                    '</tr>');
                            });
                      });  
                    }
                    
                     if (response.hashMap.PAYMENT_STATUS=='EN PROCESO DE TIMBRADO') {
                         setTimeout(function(){ findStatus()}, 3000);
                     }
                     else
                     {
                        $("#cargar").remove();
                     }
            
                    }
                );
    }
 //});

function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnEnviar(forma,axn){
    if(this.fvalBuscar){
        if('find' == axn){        
            forma.axn.value = 'buscar';
            forma.submit();
            
	} else if('integrar' == axn){
            var sURLClose = "timbradoPagos.do?axn=integraPrn";
                setTimeout('fDoGet("' + sURLClose + '")',10);
        
            setTimeout(
                    function(){
                        forma.axn.value = 'buscar';
                        forma.submit();
                    }
                , 5000);
                
            return false;
        }
        else {/*
            forma.axn.value = axn;
            forma.submit();*/
        }
    }else{
            alert('falta definir la funcion fvalBuscar!!!');
    }
    return false;	
}

function hideshow (postid) {
      var post = document.getElementById(postid);
       
       if (post.className=="show"){
           post.className="hide";
           
                              
       } else if(post.className=="hide") {
             
             post.className="show";
         
        }
        return false; 
}



