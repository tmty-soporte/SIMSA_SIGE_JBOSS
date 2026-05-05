// La funcionalidad de este JS se applica en acInObservaciones.jsp, solo se utiliza para la funcionalidad relacionada 
// a la grabacion de imagenes nuevas. Para otra funcionalidad, el jsp importa aclaraciones.js
console.log('hello from js');

$( document ).ready(function() {
    console.log( "ready!" );
    $("#upload-window *").attr("disabled", "disabled");
    // .off('click');

    let inp2 = document.getElementById('fileStrutsInput');
    let inp = document.querySelector('#fileStrutsInput');
    console.log(inp, inp2);
    inp.onchange = function(e){
        console.log(e);
        // C:\fakepath\R012001_10.xml 
        let fileName = e.path[0].value.split("\\")[2];
        
        let txt = document.getElementById('inputBgTxt');
        console.log(fileName, txt);
        if(fileName != ""){
            console.log(fileName)
            txt.innerHTML = fileName + " seleccionado."
        }
    };    
});

function openUpload(forma){
    // let dropArea =  document.getElementById('drop-area');
    // let uploadAreas = document.getElementsByClassName('upload-window');
    let uploadArea = document.getElementById('upload-window');
    let dropArea = document.getElementById('drop-area');
    let inp = document.getElementById('fileStrutsInput');


    toggleArea(uploadArea);
 
    inp.onchange = function(e){
        console.log(e);
        // C:\fakepath\R012001_10.xml 
        let fileName = e.path[0].value.split("\\")[2];
        
        let txt = document.getElementById('inputBgTxt');
        console.log(fileName, txt);
        if(fileName != ""){
            console.log(fileName)
            txt.innerHTML = fileName + " seleccionado."
        }
    };
    // fAddImage(forma)

}
function toggleArea(uploadArea = document.getElementById('upload-window')){
    let isInvis = uploadArea.style.opacity == '0';
    //toggle visibility of upload window, and disable/enable the children of upload-window;
    if(isInvis){
        uploadArea.style.opacity = '100';
        $("#upload-window *").removeAttr("disabled");
    }else{
        uploadArea.style.opacity = '0';
        $("#upload-window *").attr("disabled", "disabled");
    }
    console.log(isInvis, uploadArea.style.opacity);
    
}

function saveImg(forma) {
    console.log("called saveImg");
    var filePath = forma.userImage.value;
    if(filePath != ""){
        if(forma.imlaComments.value == ""){
        	ALERTAGENERAL("Debe Ingresar un comentario para esta Observación");
            return false;
        }
        var extention = "";
        for(var i=filePath.length; i>0; i--){
            if(filePath.charAt(i) != '.')
                extention = filePath.charAt(i) + extention;
            else
                i=0;
        }
        extention = extention.toLowerCase();
        if(extention == 'jpg' || extention == 'jpeg' || extention == 'bmp'){
            //AQUI DEBO DESPLEGAR LA IMAGEN QUE HA SIDO CARGADA, ANTES DE INSERTAR
           // var aut = confirm("Desea dar de alta la imagen?<br>Asegurese de haber elegido la imagen correcta.");
        	bootbox.dialog({
    		    title : "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
    		    message : "<h5 class='text-center'><strong> &#191;Desea dar de alta la imagen&#63; <br>Asegurese de haber elegido la imagen correcta. </strong></h5>",
    		    buttons : {
    		    	confirm: {
    		            label: "Aceptar",
    		            className: 'bootbox-close-button principal' ,
    		            callback: function(result){
    		            	 if (result) {
                                forma.target = "_self";
                                // console.log(forma.axn.value);
                                forma.axn.value = 'observacionesAddImage';
                                // console.log(forma.axn.value, forma);
                                forma.submit();
                                
                                // let a  = document.getElementsByName('imlaComments')["0"];
                                // a.value='';
                                // console.log(a);
                                // toggleArea();
    		            	 }
    					  }
    		        },
    		        cancel: {
    		            label: "Cancelar",
    		            className: 'bootbox-close-button principal'
    		        }
    		    }
    		   });
           /* if(aut){
                forma.target = window.opener.name = "_winMain";
                forma.axn.value = 'observacionesAddImage';
                forma.submit();
                window.close();
            }*/
        }
        else
        	ALERTAGENERAL("El archivo que eligió no es una imagen válida <br> Asegúrese de elegir un archivo con extensión .jpeg, .jpg o .bmp");
    }
    else{
    	ALERTAGENERAL("Aun no se selecciona alguna imagen <br> Asegúrese de elegir un archivo con extensión .jpeg, .jpg o .bmp");
    }
}

