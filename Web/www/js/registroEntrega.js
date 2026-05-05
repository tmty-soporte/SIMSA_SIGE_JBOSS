function fvalBuscar(forma) {
    return true;
}

function fBtnEncuentraCuentaI(forma) {
    forma.cuenta.value = "";
    addNewField(forma, "fieldRet", "cuenta");
    addNewField(forma, "axnRet", "");
    addNewField(forma, "actionRet", "registroEntrega.do");
    forma.action = 'accLookUp.do';
    forma.axn.value = '';
    forma.submit();
}

function fBtnValBuscar(forma) {

    band = true;
    cad = "";
    var x;
    var y;
    if(forma.estatusEntregas.value != "Si" && forma.estatusEntregas.value != " " && forma.estatusEntregas.value != "No"){
        forma.estatusEntrega.value = "FALSE";
    }else if(forma.estatusEntregas.value != "No" && forma.estatusEntregas.value != "Si" && forma.estatusEntregas.value != "Cancelado"){
        forma.estatusEntrega.value = "";
    }else if(forma.estatusEntregas.value != "Si" && forma.estatusEntregas.value != "Cancelado" && forma.estatusEntregas.value != " "){
        forma.estatusEntrega.value = "NULL";
    }else{
        forma.estatusEntrega.value = "TRUE";
    }
    /*if(forma.estatusEntregas.value == "Si"){
        forma.estatusEntrega.value = "TRUE";
        console.log(forma.estatusEntrega.value)
    }else{
        forma.estatusEntregas.value = "FALSE";
        console.log(forma.estatusEntrega.value)
    }*/
    if (fvalNumericInt(forma.cuenta) != true /*|| fvalNumericInt(forma.cuentaFinal)!=true*/ ) {
        band = false;
        cad += "*Cuenta (Debe ser un número entero)\n\n";
    }
    x = parseInt(forma.cuenta.value);
    // y = parseInt(forma.cuentaFinal.value);
    if (x == 0 /*|| y==0*/ ) {
        band = false;
        cad += "*Cuenta (Debe ser mayor que 0)\n\n";
    }
    if (band) {
        if (forma.cuenta.value == "" && forma.subsistema.value == "-1" && forma.sector.value == "-1"  
            && forma.tarifa.value == "-1" && forma.periodoEntrega.value == "-1" && forma.usuarioEntrega.value == "" 
            && forma.fechaEntregaInicial.value == "" && forma.fechaEntregaFinal.value == "" && forma.estatusEntregas.value == " ") {
            alert("Debe de especificar al menos un parámetro de búsqueda");
        } else {
            forma.botBuscar.disabled = true;
            fBtnSubmit(forma, 'find');
            return true;
        }
    } else
        alert("Verifique los siguientes campos:\n\n" + cad);
    return false;
}

function fBtnCheck(forma) {
    var bFlag = false;
    var elems = forma.elements;
    for (var i = 0; i < elems.length; i++) {
        if (elems[i].type == 'checkbox') {
            if (elems[i].checked) {
                bFlag = true;
                break;
            }
        }
    }
    if (forma.trabajo != null && forma.btnOTM != null) {
        if (bFlag) {

            forma.trabajo.style.visibility = 'visible';
            forma.btnOTM.style.visibility = 'visible';

        } else {
            forma.trabajo.style.visibility = 'hidden';
            forma.btnOTM.style.visibility = 'hidden';
        }
    }
}

function fCheckAll(controles, estado, nameLike) {
    var checked = -1;
    for (var i = 0; i < controles.length; i++)
        if (controles[i].type == 'checkbox')
            if (nameLike) {
                if (controles[i].name.indexOf(nameLike) != -1) {
                    controles[i].checked = estado;
                    alert('x');
                }
            } else {
                controles[i].checked = estado;
                if (controles[i].checked == true)
                    checked++;
            }

    if (document.forms[0].trabajo != null && document.forms[0].btnOTM != null) {
        if (estado && checked > 0) {
            document.forms[0].trabajo.style.visibility = 'visible';
            document.forms[0].btnOTM.style.visibility = 'visible';
        } else {
            document.forms[0].trabajo.style.visibility = 'hidden';
            document.forms[0].btnOTM.style.visibility = 'hidden';
        }
    }
}

function submitUser(event, forma) {
    if (obtenTecla(event) == "13") {
        fBtnValBuscar(forma);
        return false
    }
    return true
}

function fOpenWinAlta(){
    try{
        if (vent != null) vent.close();
    }catch(e){
    //      alert(e.name +"\n"+ e.message);
    }
    vent = window.open('','_detail','resizable=no,scrollbars=no,toolbar=no,width=750,height=550');
    return vent;
}
function fValida(forma) {
    return true;
}
function ubicacion(forma, Latitud, Longitud){
    console.log(Latitud)
    console.log(Longitud)
    fOpenWinAlta();
    forma.target = '_detail';
    forma.axn.value = 'ubicacion';
    forma.deliveryLongitud.value = Longitud;
    forma.deliveryLatitud.value = Latitud;
    forma.submit();
    forma.target = "_self";
}