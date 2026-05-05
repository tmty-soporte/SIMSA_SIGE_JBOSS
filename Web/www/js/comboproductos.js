$(document).ready(function() {
        
$('#verified').hide(); // img "correcto ?"
$('#wrong').hide(); // img "incorrecto X"
$('#combo2').hide(true);
condicion = "4i";
$("#combo1").chosen2({
            max_shown_results: 50,
            width: "100%"
        });
if($('#conId4e').val() > 0){ //Si el concepto 
    numero = $('#serviceId4e').val(); //se recolecta la clave del producto
    condicion = "4e";
    buscaProd(numero, condicion); //se envia a la funcion para buscar especificamente ese producto
    }  
        //document.getElementById("search").placeholder = "Buscar Producto";
        $('#search').keyup(function(e) { 
        key = e.keyCode || e.which;
        tecla = String.fromCharCode(key).toLowerCase();
        letras = " áéíóúabcdefghijklmnñopqrstuvwxyz0123456789";
        especiales = "8-37-39-46";
        tecla_especial = false
            for(var i in especiales){
                if(key == especiales[i]){
                    tecla_especial = true;
                break;
            }
        }
        if(letras.indexOf(tecla)==-1 && !tecla_especial){ //Validación de numeros y letras
           $("#combo2").html('');
                $("#combo2").append('<option value="-1" disabled >Por favor unicamente ingrese letras y/o números.</option>');
           return false;
        }else{
            var texto = this.value;
            condicion = "4i";
             if(texto.length > 0 && texto.length < 3){ //Comenzar la busqueda cuando se hayan ingresado 3 letras
                $("#combo2").html('');
                $("#combo2").append('<option value="-1" disabled >Ingrese por lo menos 3 letras</option>');
               //return false;
            }else{
                    if(key == 8 && $('#search').val() != ""){
                         //return false;
                    }else{
                    buscaProd(texto.toUpperCase(), condicion);
                    validar();
                    }
                }
             }
        }); /*------- Termina keyup(); -------*/
    }); /*------- Termina document $(document).ready(function(){}); -------*/
    $(function(){
     var count_click = 0;
    $('#search').bind('click', function(){ //Al dar click sobre el input
        if(count_click == 0){
    	$('#combo2').show(true); //se muestra el select
        $('#combo2').attr('multiple','multiple').attr('size', 6); //Despliegue del select
                count_click += 1;
        }else{ 
        if($('#search').val() == ""){ //cuando se vacie el input
            $('#combo2').hide(true); //se oculta el select
            $('#combo2').removeAttr('multiple size');
            count_click = 0;
            $('#search').css({"border":"1px solid #0f4471"}); //se aplica diseño original
             $('#verified').hide();                         //se ocultan las validaciones
            $('#wrong').hide();
        }
        if(count_click > 0 && $("#combo2 option:selected").text() != ""){ //Se oculta el select
            $('#combo2').hide(true);                                      //cuando se haya seleccionado una opción
            $('#combo2').removeAttr('multiple size');
            count_click = 0;
        }
    }
    }).bind('keyup', function(e){
        validar(); //validación del input para pintar
        if($('#search').val() == ""){ //Cuando se vacie borrando
            $('#combo2').hide(true); //se oculta el select
            $('#combo2').removeAttr('multiple size');
            buscaProd("", "4i"); //se manda a llamar la funcion para buscar todos los productos
            count_click = 0;
        }
        else if(count_click == 0){ //abrira siempre el select al pulsar una tecla
    	$('#combo2').show(true);
        $('#combo2').attr('multiple','multiple').attr('size', 6);
                count_click += 1;
        }
    });
    $('#combo2').bind('click', function(){
       if($("#combo2 option:selected" ).val() != ""){//cerramos y ocultamos al seleccionar una opcion
    				$('#search').val($("#combo2 option:selected" ).text()) ;//se asigna el texto al input de busqueda
                                $('#serviceId4e').val($('#combo2').val()); //se asigna el valor de lo seleccionado a un input diferente y oculto
    				$('#combo2').hide(true);
                                $('#combo2').removeAttr('multiple size');
                                count_click = 0;
                                validar(); //función para pintar, en este caso siempre en verde
                            }
    }).bind('focusout', function(){
    if($("#combo2 option:selected" ).text() != ""){ 
    				$('#search').val($("#combo2 option:selected" ).text()) ;
                                $('#serviceId4e').val($('#combo2').val());
    				$('#combo2').hide(true);
                                $('#combo2').removeAttr('multiple size');
                                count_click = 0;
        }
    });
}); //Termina función para mostrar y ocultar select
    function buscaProd(dato, condicion) {
     var cadena = dato; //almacena lo que haya sido lanzado en el input de busqueda
     var condicion = condicion; //almacena la condición '4i' si es insert, '4e' si es editar
         $.ajax({
                 url : 'catconceptos.do',
                 data : {cadena: cadena,
                         condicion: condicion,
                         axn: 'axnajax'},
                 type : 'GET',
            beforeSend: function(){ //antes de enviar mostramos modal, contiene imagen cargando y texto de espera
                if(cadena != "" && cadena.length == 3){ //unicamente se mostrara si en en el buscador hay 3 lestras despues de un keyup
                 var modal = document.getElementById('myModal');
                 var span = document.getElementsByClassName("close")[0];
                 modal.style.display = "block";
                 setTimeout(function(){ modal.style.display = "none"; }, 900); //se cierra automaticamente al pasar 1 seg.
                }
                },
            success : function(response) {
                 var tipo = response.tipo;
                 if(tipo == "edicion"){
                   $("#combo2").html('');
                    $("#combo2").append('<option value= "-1" ></option>');
                 $(response.hashMap).each(function(indice1, elemento1) {
                     $(response.hashMap[indice1]).each(function(indice, elemento) {
                         $("#combo2").append('<option value= "' + elemento.CVE_PROD_SERV + '" >' + elemento.DESCRIPTION + '</option>');
                            $('#combo2').val(elemento.CVE_PROD_SERV);
                        $('#search').val($("#combo2 option:selected").text());
                        
                     });
                 });
                 }else{
                 $("#combo2").html('');
                    $("#combo2").append('<option value= "-1" ></option>');
                 $(response.hashMap).each(function(indice1, elemento1) {
                     $(response.hashMap[indice1]).each(function(indice, elemento) {
                         $("#combo2").append('<option value= "' + elemento.CVE_PROD_SERV + '" >' + elemento.DESCRIPTION + '</option>');
                     });

                 });
                }
             }
            });
        }
function validar(e) {
if($("#search").val() == "" && $("#combo2 option:selected").text() == ""){
    $('#search').css({"border":"1px solid #0f4471"}); //regresa a color original de los inputs
    $('#verified').hide();
    $('#wrong').hide();
    buscaProd("", "4i");
}
    if($('#search').val() != $("#combo2 option:selected").text()){
        $('#serviceId4e').val("");
        //$("#combo2 option:selected").text("")
        $('#verified').hide();
        $('#wrong').show();
        $('#search').css({"border-color":"red"});
    }else{ 
    if($("#combo2 option:selected").text() != ""){
        $('#search').css({"border":"2px solid #3fae47"}); //pintar verde
        $('#verified').show();
        $('#wrong').hide();
        }
    }
}