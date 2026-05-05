function fvalBuscar(forma)
{  
  return true;
} 
function fValida(forma){
	return true;
}


function fInsertar(forma){
		var w=375;  
		var h=300;
		var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
		var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
		var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
		window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
		forma.target = '_detail';
		forma.axn.value = 'self.insert';
		forma.submit();
		forma.target = '_self';
}

function fBtnInsert(forma){
//forma.target = window.opener.name = "_winMain";
forma.axn.value='valida';
forma.submit();
//window.close();
}