function updateTheme(forma, skinStr, active){
        console.log(forma,skinStr,active);
	if(active == skinStr){
		alert("El tema " + skinStr + " ya esta seleccionado.")
	}else{
		forma.axn.value='settheme';
		//alert("Se ha seleccionado el tema " + skinStr + ", este sera disponible en cuanto vuelva a iniciar session.");
		forma.theme.value = skinStr;
		forma.target = '_self';
		forma.submit();	
	}
}

function togglePwdVis(){
	let a,b,c;
	a = document.getElementById('passA');
	b = document.getElementById('passB');
	c = document.getElementById('passC');
	
	if (a.type === "password" && b.type === "password" && c.type === "password") {
		a.type = "text";
		b.type = "text";
		c.type = "text";
	} else {
		a.type = "password";
		b.type = "password";
		c.type = "password";
	}
}