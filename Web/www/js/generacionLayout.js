function fLimpiarFecha(forma,dato){
    document.getElementById(dato).value="";
}

function fvalBuscar(forma){
         return true;
}
function fValida(forma){
	return true;
}
function fValidaEjecutar(forma){
    var cad="";
    var band=true;
    if (forma.tipoLayout.value=="0"){
            if(forma.tipoLayout.value==""){band=false; cad +="* Tipo de Archovo a Generar (No debe ir vacío) \n";}
            if(forma.fechaInicial.value==""){band=false; cad +="* Fecha Inicial (No debe ir vacío)\n";}
            if(forma.fechaFin.value==""){band=false; cad +="* Fecha Final (No debe ir vacío)\n";}
            if(!band){
                alert("Verifique los siguientes campos:\n\n"+cad);
                return false;
            }else{
                forma.axn.value = 'ejecutarLayout';
                forma.submit();	
                return true;
            }
    }else{
        forma.btnCalFin.disabled=true;
        forma.btnCalIni.disabled=true;
        forma.btnEjec.dasabled=true;
        forma.axn.value = 'ejecutarLayout';
           forma.submit();	
            return true;
    }
}