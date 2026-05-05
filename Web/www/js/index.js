function fvalBuscar(forma){
	alert('en fvalBuscar va la validacion de la forma de busqueda');
	return true;
}
function fValida(forma){
	var sTmp = forma.userid.value;
	if(sTmp == ''){
		alert('el campo Usuario no puede ser nulo');
		forma.userid.focus();
		return false;
	}
	sTmp = forma.passwd.value;
	if(sTmp == ''){
		alert('el campo Contraseña no puede ser nulo');
		forma.passwd.focus();
		return false;
	}
	return true;
}
function fOnEnter(forma,event){
    if(obtenTecla(event)=='13'){
        if(fValida(forma)){
            forma.axn.value = 'login';
            forma.submit();
        }
        return false;
    }
    else
        return true;
}