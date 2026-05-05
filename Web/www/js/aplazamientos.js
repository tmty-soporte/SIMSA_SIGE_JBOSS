function fBtnFindDatAplaza(forma){
    forma.axn.value = 'findDatAplaza';
    forma.submit();
}

function fCancelar(forma){
    fVistaVacia(forma);
}

function fOnEnter(event, forma ){
    if(obtenTecla(event) == '13' ){
        var band = true; 
        if( !fvalidarCaracter(forma.accId,"numerico") ){
            band = false;
            alert("El dato tiene que ser numérico");
        }  
        if(band) {
            fBtnFindDatAplaza(forma);
            forma.accId.disabled=true;
        }
        else if(!band){
            fVistaVacia(forma);
        }
        return false;
    }
    return true;
}

function fVistaVacia(forma){
    forma.accId.value='';
    forma.axn.value = 'viewEmpty';
    forma.submit();
}

function fBtnEncuentraCuenta(forma){
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"axnRet","findDatAplaza");
    addNewField(forma,"actionRet","aplazamientos.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit();
}

function fAplazaPago(forma){
    if(forma.fechaAplazamiento.value == ""){
        alert("Debe elegir una fecha de Aplazamiento");
        return false;
    }
    if(validaFechas(forma.fechaVenc.value, forma.fechaAplazamiento.value)){
        if(validaFechas(forma.fechaAplazamiento.value, forma.fechaMax.value)){
            forma.diasAplazo.value = document.getElementById("tDiasAplazo").innerHTML;
            forma.axn.value = 'insertAplaza';
            forma.submit();
            //alert("submit");
        }
        else{
            sMsj = "La Fecha de Aplazamiento no debe ser mayor a " + forma.maxDias.value;
            sMsj += " días (" + forma.fechaMax.value + ").";
            alert(sMsj);
        }
    }
    else
        alert("La Fecha Inicial no puede ser Mayor que la Fecha Final");
}

function validaFechas(fechaInicio, fechaFinal){
    var sDia1 = "";
    var sMes1 = "";
    var sAno1 = "";
    
    var sDia2 = "";
    var sMes2 = "";
    var sAno2 = "";
    
    sDia1 = fechaInicio;
    sMes1 = fechaInicio;
    sAno1 = fechaInicio;
    sDia1 = sDia1.substr(0,2);
    sMes1 = sMes1.substr(3,2);
    sAno1 = sAno1.substr(6,4);
    
    inicio = sAno1+sMes1+sDia1; 
    
    sDia2 = fechaFinal;
    sMes2 = fechaFinal;
    sAno2 = fechaFinal;
    sDia2 = sDia2.substr(0,2);
    sMes2 = sMes2.substr(3,2);
    sAno2 = sAno2.substr(6,4);
    
    fin = sAno2+sMes2+sDia2;

    if(validaFecha(inicio,fin))
	return true;
    else
        return false;
}


function validaFecha(fechaIni, fechaFin){
    if(fechaIni>fechaFin){
        return false;
    }else{
        return true;
    }
}

function fCalculaDias(forma){
    //--------Fecha de Vencimiento------------
    var sFechaVenc = forma.fechaVenc.value;
    var dia = sFechaVenc.substr(6,4);
    var mes = sFechaVenc.substr(3,2);
    mes = (mes*1)-1;
    var anio = sFechaVenc.substr(0,2);
    var fechaVenc = new Date(dia,mes,anio); 
    dia = fechaVenc.getDate();      //obtenemos dia vencimiento
    mes = fechaVenc.getMonth()+1;   //obtenemos mes vencimiento
    anio = fechaVenc.getFullYear();     //obtenemos el año vencimiento
    //alert(dia + "/" + mes + "/" + anio);    //mostramos la fecha vencimiento en alert.
    
    //--------Fecha de Aplazamiento------------
    var sFechaAplaza = forma.fechaAplazamiento.value;
    dia = sFechaAplaza.substr(6,4);
    mes = sFechaAplaza.substr(3,2);
    mes = (mes*1)-1;
    anio = sFechaAplaza.substr(0,2);
    var fechaAplaza = new Date(dia,mes,anio); 
    dia = fechaAplaza.getDate();      //obtenemos dia vencimiento
    mes = fechaAplaza.getMonth()+1;   //obtenemos mes vencimiento
    anio = fechaAplaza.getFullYear();     //obtenemos el año vencimiento
    //alert(dia + "/" + mes + "/" + anio);    //mostramos la fecha aplazamiento en alert.
    
    var milisegundos = fechaAplaza.getTime() - fechaVenc.getTime();
    milisegundos /= 1000;
    milisegundos /= 60;
    milisegundos /= 60;
    milisegundos /= 24;
    milisegundos = parseInt(milisegundos);
    
    if(milisegundos < 0){
        document.getElementById("tDiasAplazo").innerHTML = "";
    }
    else{
        //alert(milisegundos);
        document.getElementById("tDiasAplazo").innerHTML = milisegundos;
    }
}

function fImprimeAplazo(forma){
         window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=500,height=400');
         forma.target = '_detail';
         forma.axn.value = 'doForward.printAplaza';
         forma.submit();	
         forma.target = '_self';
         forma.axn.value='';
}