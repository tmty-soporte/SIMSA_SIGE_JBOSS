function fvalBuscar(forma) {
    return true;
}
function fValida(forma) {
    return true;
}
function createfDoGet(site, goTo, accId, forma) {
    var lect_lecture = '';
    if (document.getElementsByName('lect_' + accId)[0] === undefined) { } else
        lect_lecture = '&lect_' + accId + '=' + document.getElementsByName('lect_' + accId)[0].value;
    var lect_prom = '';
    if (document.getElementsByName('prom_' + accId)[0] === undefined) { } else
        lect_prom = '&prom_' + accId + '=' + document.getElementsByName('prom_' + accId)[0].value;
    var las_lecture = '';
    if (document.getElementsByName('last_' + accId)[0] === undefined) { } else
        las_lecture = '&last_' + accId + '=' + document.getElementsByName('last_' + accId)[0].value;
    var axn = 'axn=' + goTo;
    var acc = '&accId=' + accId;
    var cb = '';
    var elems = document.getElementsByName('cbId');
    for (var i = 0; i < elems.length; i++) {
        if (elems[i].type == 'checkbox' && elems[i].name != 'cbAll') {
            if (elems[i].checked && elems[i].value.indexOf('ACC_ID=' + accId) > 0) {
                cb = '&cbId=' + elems[i].value;
            }
        }
    }
    site += '?';
    document.getElementById('aValidate_' + accId).innerHTML = 'Validando';

    fDoGet(site + axn + acc + lect_lecture + lect_prom + las_lecture + cb);
}
function valLectAnm(forma) {
    if (forma.checkAnomalia.checked) {
        forma.lectura.disabled = true;
        forma.anomalia.disabled = false;
    }
    else {
        forma.lectura.disabled = false;
        forma.anomalia.disabled = true;
    }
}

function valCamposLecturaManual(forma) {
    cad = "";
    band = true;
    if (forma.cuenta.value == "") { band = false; cad += "*Cuenta (No debe ir vac�o)<br>"; }
    else {
        if (fvalNumericInt(forma.cuenta) != true) { band = false; cad += "*Cuenta (Debe ser num�rico)<br>"; }
    }
    if (forma.lectura.value == "" && forma.anomalia.value == -1) { band = false; cad += "*Lectura (No debe ir vac�o)<br>"; }
    else {
        if (fvalidarCaracter(forma.lectura, "flotante") != true) { band = false; cad += "*Lectura (Debe ser num�rico)<br>"; } else {
            var iTmp = forma.lectura.value.indexOf(".");
            var tmp = forma.lectura.value.substring(parseInt(iTmp) + 1, forma.lectura.value.length).length;
            if (iTmp != "-1" && tmp > 3) {
                cad += "*Lectura (Solo puede contener 3 decimales.)<br>"; band = false;
            }

        }

    }
    if (forma.fecha.value == "") { band = false; cad += "*Fecha de Lectura (No debe ir vac�o)<br>"; }
    if (band == true) {
        fBtnSubmit(forma, 'captureLectures');
        return true;
    }
    else {
        ALERTAGENERAL("Verifique los siguientes campos:<br>" + cad);
        forma.cuenta.focus();
    }
}
function fBtnBorrarLecturas(forma) {
    var bFlag = false;
    var elems = forma.elements;
    for (var i = 0; i < elems.length; i++) {
        if (elems[i].type == 'checkbox' && elems[i].name != 'cbAll') {
            if (elems[i].checked) {
                bFlag = true;
                break;
            }
        }
    }
    if (bFlag) {
        bootbox.dialog({
            title: "</div> <h3 class='text-center'>CONFIRMACI&Oacute;N</h3>",
            message: "<h5 class='text-center'><strong> &#191;Desea que se eliminen los datos&#63; </strong></h5>",
            buttons: {
                confirm: {
                    label: "Aceptar",
                    className: 'bootbox-close-button principal',
                    callback: function (result) {
                        if (result) {
                            forma.axn.value = 'deleteLectures';
                            forma.submit();
                        }
                    }
                },
                cancel: {
                    label: "Cancelar",
                    className: 'bootbox-close-button principal'
                }
            }
        });
        /* var aut = confirm("Desea que se eliminen los datos.");		
         if(aut){
             forma.axn.value = 'deleteLectures';
             forma.submit();		
         }*/
    } else {
        ALERTAGENERAL("Seleccione uno o mas registros.");
    }
    return false;
}
function validaInputLectLectures(forma) {
    forma.btnValidate.disabled = 'true';
    /*  forma.imgBtn.src='img/botonelegir3.gif';*/
    muestraMsg();
    for (var i = 0; i < forma.elements.length; i++) {
        var elem = forma.elements[i];
        if (elem.type == "text" && elem.name.indexOf("lect_") != -1) {
            if (elem.value == "") {
                ALERTAGENERAL("El campo de Lectura no debe ir vac�o.<br>Cuenta: " + elem.name.replace("lect_", ""));
                elem.focus();
                return false;
            } else {
                if (fvalidarCaracter(elem, 'flotante') != true) {
                    ALERTAGENERAL("El campo de Lectura debe ser num�rico.<br>Cuenta: " + elem.name.replace("lect_", ""));
                    elem.focus();
                    return false;
                }
            }
        }
        if (elem.type == "text" && elem.name.indexOf("last_") != -1) {
            if (elem.value == "") {
                ALERTAGENERAL("El campo de Lectura no debe ir vac�o.<br>Cuenta: " + elem.name.replace("last_", ""));
                elem.focus();
                return false;
            } else {
                if (fvalidarCaracter(elem, 'flotante') != true) {
                    ALERTAGENERAL("El campo de Lectura debe ser num�rico.<br>Cuenta: " + elem.name.replace("last_", ""));
                    elem.focus();
                    return false;
                }
            }
        }
        if (elem.type == "text" && elem.name.indexOf("prom_") != -1) {
            if (elem.value == "") {
                ALERTAGENERAL("El campo de Lectura no debe ir vac�o.<br>Cuenta: " + elem.name.replace("prom_", ""));
                elem.focus();
                return false;
            } else {
                if (fvalidarCaracter(elem, 'flotante') != true) {
                    ALERTAGENERAL("El campo de Promedio debe ser num�rico.<br>Cuenta: " + elem.name.replace("prom_", ""));
                    elem.focus();
                    return false;
                }
            }
        }
        if (elem.type == "text" && elem.name.indexOf("CF_") != -1) {
            if (elem.value == "") {
                ALERTAGENERAL("El campo de Factor de correci�n no debe ir vac�o.<br>Cuenta: " + elem.name.replace("CF_", ""));
                elem.focus();
                return false;
            } else {
                if (fvalidarCaracter(elem, 'flotante') != true) {
                    ALERTAGENERAL("El campo de Factor de correci�n debe ser num�rico.<br>Cuenta: " + elem.name.replace("CF_", ""));
                    elem.focus();
                    return false;
                }
            }
        }
    }

    return true;
}
function fBtnCerrarRegistroLecturas(forma) {

    var aut = confirm("Se cerrara el registro de lecturas para la Oficina " + forma.subsistema.value + " Sector " + forma.sector.value + " &#191;Desea Continuar?");
    if (aut) {
        forma.axn.value = 'cerrarLecturas';
        forma.submit();
    }

    return false;
}
function fBtnCerrarValidacionLecturas(forma) {

    var aut = confirm("Se cerrara la validaci&oacute;n de lecturas para la Oficina " + forma.subsistema.value + " Sector " + forma.sector.value + " &#191;Desea Continuar&#63;??");
    if (aut) {
        forma.axn.value = 'cerrarLecturas';
        forma.submit();
    }

    return false;
}
function fBtnHistorial(forma) {
    window.open('', '_detail', 'resizable=no,scrollbars=no,toolbar=no,width=750,height=250');
    forma.target = '_detail';
    forma.axn.value = 'historyLectures';
    forma.submit();
    forma.target = '_self';
}
function fBtnValida(forma) {
    /*if(forma.consumoReferencia.value=="") {
    ALERTAGENERAL("*Consumo (No debe ir vac�o)");
    forma.consumoReferencia.focus();
    return false;
    }
       if(fvalidarCaracter(forma.consumoReferencia,'numerico') != true){
         ALERTAGENERAL("*Consumo (Debe ser n�mero entero)");
         forma.consumoReferencia.focus();
         forma.consumoReferencia.value="";
         return false;
      }
      else */
    return true;
}
function validateInsert(forma) {
    var cont = 0;
    forma.botonSubir.disabled = true;
    /*forma.imgBtn.src='img/botonelegir3.gif';
    forma.imgIns.src='img/botonguardar3.gif';*/
    forma.botonInsertar.disabled = true;
    for (var i = 0; i < forma.elements.length; i++) {
        var elem = forma.elements[i];
        if (elem.type == "select-one" && elem.name.indexOf("lecturistaError_") != -1) {
            if (elem.value == "") {

                cont++;
            } else {

            }
        }
    }
    if (cont == 0)
        return true;
    else {
        ALERTAGENERAL("Lecturistas Incorrectos: Seleccione los lecturistas correctos");
        forma.botonSubir.disabled = false;
        /* forma.imgBtn.src='img/botonelegir1.gif';
         forma.imgIns.src='img/botonguardar1.gif';*/
        forma.botonInsertar.disabled = false;
        return false;
    }
}

function onEnter(forma, name) {
    if (window.event.keyCode == '13') {
        if (name == 'cuenta') {
            forma.lectura.focus();
        }
        if (name == 'lectura') {
            forma.anomalia.focus();
        }
        if (name == 'anomalia') {
            forma.anomaliaInfo1.focus();
        }
        if (name == 'anomaliaInfo1') {
            forma.btnGuardar.focus();
        }
        if (name == 'btnGuardar') {
            forma.cuenta.focus();
        }
    }
}

function fBtnValBuscarLecture(forma) {
    forma.axn.value = 'findLecturesManual';
    forma.submit();
}

function fBtnDetail(forma) {
    var bFlag = false;
    var elems = forma.elements;
    for (var i = 0; i < elems.length; i++) {
        if (elems[i].type == 'checkbox' && elems[i].name != 'cbAll') {
            if (elems[i].checked) {
                bFlag = true;
                break;
            }
        }
    }
    if (bFlag) {
        fOpenWin();
        forma.target = '_detail';
        forma.axn.value = 'showDetails';
        forma.submit();
        forma.target = '_self';
    } else {
        ALERTAGENERAL("Seleccione uno o mas registros.");
    }
}

function fOpenWin(forma) {
    try {
        if (vent != null) vent.close();
    } catch (e) {
        //		ALERTAGENERAL(e.name +"<br>"+ e.message);
    }
    var w = 780;
    var h = 400;
    var LeftPosition = (screen.width) ? (screen.width - w) / 2 : 0;
    var TopPosition = (screen.height) ? (screen.height - h) / 2 : 0;
    var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition + ",";
    vent = window.open('', '_detail', win_opt + "resizable=no,scrollbars=yes,titlebar=no,toolbar=no,width=" + w + ",height=" + h);
    return vent;
}

function fBuscar(forma) {
    band = true;
    cad = "";
    if (band != false) {
        fBtnSubmit(forma, 'findSummary');
    }
    else ALERTAGENERAL(cad);
}

function submitUser(event, forma) {
    if (obtenTecla(event) == "13") {
        fBuscar(forma);
        return false
    }
    return true
}

function fBtnImprimirLecturas(forma) {
    var iFlag = 0;
    var elems = forma.elements;
    for (var i = 0; i < elems.length; i++) {
        if (elems[i].type == 'checkbox' && elems[i].name != 'cbAll') {
            if (elems[i].checked) iFlag++;
        }
    }
    if (iFlag != 0) {


        window.open('', '_detail', 'resizable=yes,scrollbars=no,toolbar=no,width=600,height=600');
        forma.target = '_detail';
        forma.axn.value = 'imprimirLecturas';
        forma.submit();
        forma.target = '_self';

    } else {
        ALERTAGENERAL("Seleccione al menos un registro.");
    }

}

function fMessageALERTAGENERAL(message, forma) {
    var sMsg = "";
    if (forma.sobreescribir.checked == true) {
        sMsg = " Se sobrescribiran las lecturas de las cuentas contenidas en estos archivos";
        forma.sobreescribirChecked.value = "1";
    } else {
        sMsg = " No se sobrescribiran las lecturas de las cuentas contenidas en estos archivos";
        forma.sobreescribirChecked.value = "0";
    }
    ALERTAGENERAL(message + sMsg);
}

function validaLibros(forma) {
    var lib1 = forma.subruta.value;
    var lib2 = forma.subruta2.value;

    if (lib1 == "") {
        if (lib2 == "")
            return true;
        else
            ALERTAGENERAL('Para buscar por rango de libros es necesario seleccionar en ambas listas, para un solo libro solo la primer lista.')
    }
    else if (lib2 == "")
        return true;
    else if (Number(lib1) <= Number(lib2))
        return true;
    else
        ALERTAGENERAL('El primer libro del rango debe ser menor que el segundo.')
    return false;

}

/*
DROP AREA LOGIC 
*/

function openUpload() {
    let uploadAreas = document.getElementsByClassName('upload-window');
    let dropArea = document.getElementById('drop-area');
    let inp = document.getElementById('fileStrutsInput');

    console.log(uploadAreas);
    for (let uploadArea of uploadAreas) {
        let isInvis = uploadArea.style.display == 'none' || uploadArea.style.display == '';
        //toggle visibility of upload window
        isInvis ? uploadArea.style.display = 'block' : uploadArea.style.display = 'none';

        console.log(isInvis, uploadArea.style.display);
    }

    inp.onchange = function (e) {
        console.log(e);
        // C:\fakepath\R012001_10.xml 
        let fileName = e.path[0].value.split("\\")[2];

        let txt = document.getElementById('inputBgTxt');
        console.log(fileName, txt);
        if (fileName != "") {
            console.log(fileName)
            txt.innerHTML = fileName + " seleccionado."
        }
    };

}
function updateUploadText(t) {
    let file = t.dataTransfer.files["0"];
    let txt = document.getElementById('inputBgTxt');

    if (file.name != "") {

        txt.innerHTML = file.name + " seleccionado."
    }
}

function highlight(e) {
    document.getElementById('drop-area').classList.add('highlight')
}

function unhighlight(e) {
    document.getElementById('drop-area').classList.remove('highlight')
}