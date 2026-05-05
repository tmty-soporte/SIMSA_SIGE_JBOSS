function cancelarFactura(forma){
    var aut = confirm("Desea cancelar la factura?\n\nUna vez cancelada la factura debera generarse una nueva.");
    if(aut){
        forma.invoiceId.value = document.getElementById("invoice").value;
        forma.ajusteLect.value = document.getElementById("ajuste").value;
        forma.lecturaAnt.value = document.getElementById("lAnt").value;
        forma.lecturaAct.value = document.getElementById("lAct").value;
        forma.anmId.value = document.getElementById("anomalia").value;
        forma.fechaMicExecution.value = document.getElementById("executionDate").value;
        forma.fechaLectDate.value = document.getElementById("lecturaActual").value;
        forma.fechaLastDate.value = document.getElementById("lecturaAnterior").value;
        forma.promedioConsumo.value = document.getElementById("promConsumo").value;
        forma.axn.value = 'cancelarFactura';
        forma.submit();    
    }    
    return false;
}
function fBtnEncuentraCuentaFind(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"actionRet","ajusteFactura.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit(); 
}

function ajustarFactura(forma){
    var cad = "";
    if(!fvalidarCaracter(document.getElementById("ajuste"),"flotante")){
        cad += "*Ajuste (Debe ser flotante)\n\n";
        alert("Verifique los siguientes campos:\n\n"+cad);
        return false;
    }
    /*if(document.getElementById("lAct").value == document.getElementById("ajuste").value){
        alert("Valor de ajuste inválido.\n\nLa lectura actual y la lectura ajustada contienen el mismo valor.");
        return false;
    }*/
    if(parseFloat(document.getElementById("ajuste").value) < parseFloat(document.getElementById("lAnt").value)){
        alert("Valor de ajuste inválido.\n\nLa lectura ajustada debe ser mayor a la lectura anterior.");
        return false;
    }
    
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked) iFlag++;
        }
    }
    if(iFlag == 1){
        forma.invoiceId.value = document.getElementById("invoice").value;
        forma.ajusteLect.value = document.getElementById("ajuste").value;
        forma.lecturaAnt.value = document.getElementById("lAnt").value;
        forma.lecturaAct.value = document.getElementById("lAct").value;
        forma.anmId.value = document.getElementById("anomalia").value;
        forma.fechaMicExecution.value = document.getElementById("executionDate").value;
        forma.fechaLectDate.value = document.getElementById("lecturaActual").value;
        forma.fechaLastDate.value = document.getElementById("lecturaAnterior").value;
        forma.promedioConsumo.value = document.getElementById("promConsumo").value;
        forma.axn.value = 'ajustaFactura';
        forma.submit();
    }else{  
        alert("Seleccione uno o solamente un registro.");
    }           
}

function emitirDuplicado(forma){
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
        if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
            if(elems[i].checked) iFlag++;
        }
    }
    if(iFlag == 1){  
        window.open('','_detail','resizable=yes,scrollbars=no,toolbar=no,width=380,height=320');
        forma.target = '_detail';
        forma.axn.value = 'doForward.emitirDuplicado';
        //shcdp(document.getElementById("cuenta"));
        forma.accId.value = document.getElementById('cuenta').innerHTML;
        forma.periodo.value = (document.getElementById('period').innerHTML).substring(0,6);
        //alert((document.getElementById('period').innerHTML).substring(0,6));
        forma.submit();
        forma.target = '_self';
        /*
        forma.axn.value='consulta';
        setTimeout("document.forms[0].submit()",1000)
        forma.submit();	
        */
    }else{  
        alert("Seleccione uno o solamente un registro.");
    }     
}

function fBuscarHis(forma){
    band=true;
    cad="";
    if(forma.accId.value==""){
        band=false;cad+="*Cuenta (No debe ir vacío)\n\n";
    }else{
        if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser un número entero).\n\n";}
    }
//if(forma.periodo.value=="-1"){band=false;cad+="*Seleccione un periodo.\n\n";}

if(!band){
    alert(cad);
}else{
    forma.axn.value = 'consulta';
    forma.submit();
}
}

var mov="";
/*function fllave(radio){
    mov="";
    for(var i=0;i<radio.value.length;i++){
        if(radio.value.charAt(i)>='0' && radio.value.charAt(i)<='9')
            mov += radio.value.charAt(i);
    }
    document.forms[0].movId.value = mov;
}*/

function fmov(){
    return mov;
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fBuscarHis(forma);
        return false
    }
    return true
}