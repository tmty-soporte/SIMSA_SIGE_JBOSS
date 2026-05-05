function statusTimbrado(sub, sec, forma){
    //console.log('sub:' + sub + ' sec:' + sec);
    var statusTimbre = 
        $.get( 'subsecClose.do',{
            axn : 'statusTimbradoAjax',
            subId : sub,
            secId : sec,
        },
        function(response) {
            if (response.result == null || !response.result) {
                setTimeout(function(){ statusTimbrado(sub, sec, forma)}, 11000);
                return true;
            }
            porcentajeTimbrado = response.porcentaje;
            
            var color = '#65a0f2'; //Azul
            if(porcentajeTimbrado == '100')
                color = '#06aa35' //Verde
            
            //alert( 'Valor de %: ' + $('.demo-1').attr( 'data-percent') );
            if( porcentajeTimbrado != $('.demo-1').attr( 'data-percent') ){
                
                $(document).ready(function() {
                    document.title = porcentajeTimbrado + '% Cierre de Estados';
                });
                
                $('.demo-1').empty();
                
                $('.demo-1').attr( 'data-percent',response.porcentaje);
                
                $('.demo-1').percentcircle({
                    animate : false,
                    diameter : 100,
                    guage: 10,
                    coverBg: '#fff',
                    bgColor: '#efefef',
                    fillColor: color,
                    percentSize: '10px',
                    percentWeight: 'normal'
                });
            }
            if (response.sxsStatus == 'EMISION DE TIMBRADO EN EJECUCION' || response.msj == "ERROR") {
                setTimeout(function(){ statusTimbrado(response.subId, response.secId, forma)}, 11000);
            }
            else{
                //alert('Emisión de timbrado finalizado');
                forma.subId.value = response.subId;
                forma.secId.value = response.secId;
                forma.axn.value = 'findSubSec';
                forma.submit();
                //fDoGet( 'subsecClose.do?axn=findSubSec&subId=' + response.subId + '&secId=' + response.secId ); // FIXME Enviar a servidor
            }
        }
        );
}
    //});