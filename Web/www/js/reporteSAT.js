function fGenerar(forma){ 
            forma.axn.value='generaArchivo';
            forma.submit();  
}

function submitUser(event, forma){
    if(obtenTecla(event) == "13"){ 
        fGenerar(forma);
    return false
    }
     return true  
}