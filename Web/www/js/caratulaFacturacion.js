function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}

function fImprimirCaratula(forma){
	band=true;
	cad="";
	if(forma.periodo.value == ""){band=false;cad+="*Periodo (No debe ser vacío) ";}
    if(fvalNumericInt(forma.periodo)!=true){band=false;cad+="*Periodo (Debe ser numérico)";}
	if(band==true){
	    forma.botCar.disabled=true;
//        forma.imgCar.src="img/botonimprimir3.gif";
//        forma.imgCar.alt="";
        forma.botDet.disabled=true;
//        forma.imgDet.src="img/botonimprimir3.gif";
//        forma.imgDet.alt="";
		fBtnSubmit(forma,'self.find');
	}
	else{
	ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
	}
	
}

function fImprimirDetalle(forma){
	band=true;
	cad="";
	if(forma.periodo.value == ""){band=false;cad+="*Periodo (No debe ser vacío) ";}
    if(fvalNumericInt(forma.periodo)!=true){band=false;cad+="*Periodo (Debe ser numérico)";}
	if(band==true){
                forma.botCar.disabled=true;
//                forma.imgCar.src="img/botonimprimir3.gif";
//                forma.imgCar.alt="";
                forma.botDet.disabled=true;
//                forma.imgDet.src="img/botonimprimir3.gif";
//                forma.imgDet.alt="";
		fBtnSubmit(forma,'imprimirDetalle');
        }
	else{
	ALERTAGENERAL("Verifique los siguientes campos:<br>"+cad);
	}
	
}