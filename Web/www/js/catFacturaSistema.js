function fvalBuscar(forma){
	return true;
}
function fValida(forma){
	return true;
}

function fcambiaMayuscula(text){
    text.value=text.value.toUpperCase();
    return true;
}

function fInsertar(forma){
    var w=800;  
    var h=650;
    var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
    var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
    var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
    window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,toolbar=no,width=" + w + ",height=" + h); 
    forma.target = '_detail';
    forma.axn.value = 'self.insert';
    forma.submit();
    forma.target = '_self';
    return false;
}

function valCamposUsuario(forma,axn){
    forma.axn.value = axn;
    fBtnSend(forma);
    return false;
}

function valCamposUsuario1(forma,axn){
    forma.axn.value = axn;
    fBtnSend(forma);
    return false;
}


function fEditar(forma){
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
            if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked) iFlag++;
            }
    }
    if(iFlag == 1){  
        var w=800;  
        var h=650;
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        window.open('','_detail', win_opt + "resizable=no,scrollbars=yes,toolbar=no,width=" + w + ",height=" + h); 
        forma.target = '_detail';
        forma.axn.value = 'self.edit';
        forma.submit();
        forma.target = '_self';
    }else{  
        alert("Seleccione solamente un registro.");
    }
    return false;
}

function fBorrar(forma){
    var iFlag = 0;
    var elems = forma.elements;
    for(var i = 0; i < elems.length; i++){
            if(elems[i].type == 'checkbox' && elems[i].name != 'cbAll'){
                    if(elems[i].checked) iFlag++;
            }
    }
    if(iFlag == 1){
	forma.axn.value = 'borrar';
	forma.submit();
        }
        else{  
		alert("Seleccione un registro.");
	}	
    return false;
}

function fOpenWinDialog( forma ){
    try{
            if (vent != null) vent.close();
    }catch(e){
//		alert(e.name +"\n"+ e.message);
    }
    var x = "";
    var w=400;  
    var h=200;  
 
    var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
    var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
    
    var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
    vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
    return vent;
}

function fInfo(forma){
    fOpenWinDialog();
    forma.target = '_detail';
    forma.axn.value = 'info';
    forma.submit();
    forma.target = '_self';
}