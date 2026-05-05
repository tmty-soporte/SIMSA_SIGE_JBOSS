function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fBtnCancelaron(forma){
forma.axn.value='';
forma.submit();
}
function fBtnEditarSelf(forma){
	    forma.axn.value = 'self.edit';
		forma.target='_self';
		forma.submit();
}

function fBtnGuardarResultado(forma){
cad="";
band=true;
forma.sesOcupants4e.value=fTrim(forma.sesOcupants4e.value);
forma.sesWorkngo4e.value=fTrim(forma.sesWorkngo4e.value);          
forma.sesHhold4e.value=fTrim(forma.sesHhold4e.value);      
forma.sesOcupants4e.value=fTrim(forma.sesOcupants4e.value);
forma.sesWorkngo4e.value=fTrim(forma.sesWorkngo4e.value);
forma.sesHtOther4e.value=fTrim(forma.sesHtOther4e.value);
forma.sesRoomQty4e.value=fTrim(forma.sesRoomQty4e.value);
forma.sesBathqty4e.value=fTrim(forma.sesBathqty4e.value);
forma.sesWall4e.value=fTrim(forma.sesWall4e.value);
forma.sesFloor4e.value=fTrim(forma.sesFloor4e.value);
forma.sesRoof4e.value=fTrim(forma.sesRoof4e.value);
forma.sesFacade4e.value=fTrim(forma.sesFacade4e.value);
forma.sesGencond4e.value=fTrim(forma.sesGencond4e.value);
forma.sesLect4e.value=fTrim(forma.sesLect4e.value);
forma.sesWintake4e.value=fTrim(forma.sesWintake4e.value);
forma.sesAircond4e.value=fTrim(forma.sesAircond4e.value);
forma.sesTecobs4e.value=fTrim(forma.sesTecobs4e.value);
forma.sesFcincome4e.value=fTrim(forma.sesFcincome4e.value);
forma.sesOtherincome14e.value=fTrim(forma.sesOtherincome14e.value);
forma.sesOtherincome24e.value=fTrim(forma.sesOtherincome24e.value);
forma.sesFoodSpend4e.value=fTrim(forma.sesFoodSpend4e.value);
forma.sesRentSpend4e.value=fTrim(forma.sesRentSpend4e.value);
forma.sesLightSpend4e.value=fTrim(forma.sesLightSpend4e.value);
forma.sesClothSpend4e.value=fTrim(forma.sesClothSpend4e.value);
forma.sesGasSpend4e.value=fTrim(forma.sesGasSpend4e.value);
forma.sesPhoneSpend4e.value=fTrim(forma.sesPhoneSpend4e.value);
forma.sesCarSpend4e.value=fTrim(forma.sesCarSpend4e.value);
forma.sesTvSpend4e.value=fTrim(forma.sesTvSpend4e.value);
forma.sesTransSpend4e.value=fTrim(forma.sesTransSpend4e.value);
forma.sesOther_Spend4e.value=fTrim(forma.sesOther_Spend4e.value);
forma.sesEconobs.value=fTrim(forma.sesEconobs.value);
forma.sesWashmachine4e.value=fTrim(forma.sesWashmachine4e.value);
if(forma.sesResolution != null)
forma.sesResolution.value=fTrim(forma.sesResolution.value);

if(fvalNumericInt(forma.sesOcupants4e)!=true){band=false;cad+="*No. de personas que habitan (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.sesWorkngo4e)!=true){band=false;cad+="*No. de personas que trabajan (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.sesRoomQty4e)!=true){band=false;cad+="*Recamara (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.sesBathqty4e)!=true){band=false;cad+="*Baño (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.sesLect4e)!=true){band=false;cad+="*Lectura (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.sesWintake4e)!=true){band=false;cad+="*Llaves (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.sesAircond4e)!=true){band=false;cad+="*Ap. de Aire (Debe ser numérico)\n\n";}
if(fvalNumericInt(forma.sesWashmachine4e)!=true){band=false;cad+="*Lavadora Automática (Debe ser numérico)\n\n";}

if(!fvalidarCaracter(forma.sesFcincome4e, "flotante")){band=false;cad+="*Ingreso Jefe Familiar (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesOtherincome14e, "flotante")){band=false;cad+="*Otro ingreso (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesOtherincome24e, "flotante")){band=false;cad+="*Otro ingreso (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesFoodSpend4e, "flotante")){band=false;cad+="*Alimentos (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesRentSpend4e, "flotante")){band=false;cad+="*Mensualidad Renta (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesLightSpend4e, "flotante")){band=false;cad+="*Luz (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesClothSpend4e, "flotante")){band=false;cad+="*Ropa y calzado (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesGasSpend4e, "flotante")){band=false;cad+="*Gas (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesPhoneSpend4e, "flotante")){band=false;cad+="*Tel. (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesCarSpend4e, "flotante")){band=false;cad+="*Auto (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesTvSpend4e, "flotante")){band=false;cad+="*Tv de paga (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesTransSpend4e, "flotante")){band=false;cad+="*Pasajes (Debe ser numérico)\n\n";}
if(!fvalidarCaracter(forma.sesOther_Spend4e, "flotante")){band=false;cad+="*Otros egresos (Debe ser numérico)\n\n";}

if(forma.sesGencond4e.value.length==0){forma.sesGencond4e.value= " ";}
if(forma.sesTecobs4e.value.length==0){forma.sesTecobs4e.value= " ";}
if(forma.sesEconobs.value.length==0){forma.sesEconobs.value= " ";}

if(band==true)
{
 fBtnSendEsc(forma)
}
else alert("Verifique los siguientes campos:\n\n"+cad);

}
function fBtnSendEsc(forma)
{
 if(this.fValida)
 {
  if(fValida(forma))
  {
	forma.axn.value="self.update";
	forma.submit();
  }
  else
  {
	alert('no manches!!! no has terminado!!!???... te falta definir la funcion fValida!!!');
  }
 } 
}

function fLimpiarFecha(forma,dato){
  forma.sesCaptureDate4e.value="";
}


var entra = false;

function submitUser(event, forma){

      
          if(obtenTecla(event)==13 && entra==false)
           {   
              return false;
           }else
                {
                    entra=false;
                    return true;
                }
        
}

function ClicTxt(aux, forma, obj){
entra=aux;
var num_caracteres_permitidos = 350; 
var  num_caracteres = obj.value.length;

    
   if (num_caracteres >= num_caracteres_permitidos){ 
           obj.value=obj.value.substring(0, 350);
   }

}
