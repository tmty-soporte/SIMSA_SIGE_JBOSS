function fvalBuscar(forma){
	ALERTAGENERAL('en fvalBuscar va la validacion de la forma de busqueda');
	return true;
}


function fValida(forma){
        var rSult;
        if(!valVoid(forma.passwd,'campo contrase&ntilde;a')){
            forma.passwd.value="";
            return false;
        }else{
            if(!valVoid(forma.newpasswd,'campo nueva contrase&ntilde;a')){      
                forma.newpasswd.value="";
                return false;
            }else{
                if(!valVoid(forma.confirmpasswd,' campo confirmacion de contrase&ntilde;`a')){
                    forma.confirmpasswd.value="";
                    return false;
                }else{
                     rSult = fCompara(forma.newpasswd.value, forma.confirmpasswd.value);
                     if(rSult != true){
                        return false;
                     }else{    
                        forma.axn.value='cambiopass';
                        forma.submit();
                    }
                }
            }
        }
}

function valVoid(oField, sMsg) {
	var espacios = true;
	var cont = 0;
	var fld1 = oField.value;
	if (fld1.length == 0) {
		document.getElementById( 'error' ).innerHTML=''+
                '<table border="0" cellpadding="0" cellspacing="0" align="center">'+
                '<tr class="error">'+
                '<td>'+
                'El '+ sMsg +' no puede ser nulo'+
                '</td>'+
                '</tr>'+
                '</table>';
		oField.focus();
		return false;
	}
	return true;
}


function fCompara(passwd, passwd2){
    if (passwd != passwd2){
        document.getElementById( 'error' ).innerHTML=''+
                '<table border="0" cellpadding="0" cellspacing="0" align="center">'+
                '<tr class="error">'+
                '<td>'+
                'La nueva contrase&ntilde;a no coincide, verifiquela'+
                '</td>'+
                '</tr>'+
                '</table>';
        return false;
    }else{
        return true;
    }
}