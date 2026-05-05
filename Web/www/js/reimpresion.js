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
   forma.submit();
   forma.target = '_self';
            /*
            forma.axn.value='consulta';
            setTimeout("document.forms[0].submit()",1000);
            forma.submit();
            */
        }else{  
          ALERTAGENERAL("Seleccione uno o solamente un registro.");
      }


  }
  function fBtnEncuentraCuentaFind(forma){
    forma.accId.value="";
    addNewField(forma,"fieldRet","accId");
    addNewField(forma,"actionRet","reImpresion.do");
    forma.action='accLookUp.do';
    forma.axn.value='';
    forma.submit(); 
}

function fBuscarHis(forma){
    band=true;
    cad="";
    if(forma.accId.value==""){
        band=false;cad+="*Cuenta (No debe ir vacío)<br>";
    }else{
        if(fvalNumericInt(forma.accId)!=true){band=false;cad+="*Cuenta (Debe ser un número entero).<br>";}
    }
//if(forma.periodo.value=="-1"){band=false;cad+="*Seleccione un periodo.<br>";}

if(!band){
    ALERTAGENERAL(cad);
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