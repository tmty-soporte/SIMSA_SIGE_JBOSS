$(document).ready(function(){
	/*$("#prp").click(function(){
		console.log($("#prp").val())
		console.log($("#trf").val())
	})*/

	$('#pdf').attr('checked', true);
})

function validaImprimir(forma){
cad="";
band=true;
if(forma.pdf.checked == false  ) {band=false;cad+="*Debe elegir un formato de Reporte\n\n";}
    if(band==true){
    	if(forma.pdf.checked == true  ){      
    		fReporteExcel( forma );
    	}
    }
    if(band==false)
    	{alert("Verifique los siguientes campos:\n\n"+cad);}

//return band;
}

function fBtnPopUp( forma ){
	fOpenWinDialog(forma);
	forma.target = '_detail';
	forma.axn.value='self.find'; 
	forma.submit();
	forma.target = '_self';
}

function fReporteExcel(forma){
        forma.target = '_blank';
        forma.axn.value = 'self.find';
        forma.submit();
        forma.target = '_self';
}

function fOpenWinDialog( forma ){
	try{
		if (vent != null) vent.close();
	}catch(e){
//		alert(e.name +"\n"+ e.message);
	}
        var w=1200;  
        var h=1000;  
        var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
        var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
        
        var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
        vent = window.open('','_detail', win_opt + "resizable=no,scrollbars=no,toolbar=no,width=" + w + ",height=" + h); 
	return vent;
}

function fValida(forma){
	return true;
}
