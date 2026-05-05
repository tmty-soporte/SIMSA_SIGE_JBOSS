<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>iframe oculto</title>
<script language="JavaScript" >
    function fOnLoad(){
        var tipoRegistroPago = "<%=request.getAttribute("tipoRegistroPago")%>";
        var error = "<%=session.getAttribute("error")%>";
        if(error != "ok" ){
            //Esta ventana no se deberá abrir cuando la impresión del ticket sea automatica
            //Requerirá recodificación
            //Opc 1 Deshabilitar las líneas del popup
            //Opc 2 Utilizar iFrame oculto (ver iFrame 'function SaldarCuenta(forma)' cobros.js)
            var w=380;  
            var h=700;
            var LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
            var TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
            var win_opt = "screenX=0,screenY=0,left=" + LeftPosition + ",top=" + TopPosition+",";
            window.open('','_detailPM',win_opt +'resizable=yes,scrollbars=no,toolbar=no,width='+w+',height='+h);
            parent.opener.document.forms[0].target = '_detailPM';
            parent.opener.document.forms[0].axn.value='doForward.printTicket';
            parent.opener.document.forms[0].submit();
            parent.opener.document.forms[0].target = '_self';
        }
        if( tipoRegistroPago == 'cuenta' ){
            parent.opener.document.forms[0].axn.value='findAccount';
        }
        else{
            parent.opener.document.forms[0].axn.value='findFolio';
        }
        //Desabilitar la siguiente linea (imprimiendoTicket) cuando necesiten el focus despues de imprimir ticket
        parent.opener.document.forms[0].imprimiendoTicket.value = "true";
        parent.opener.document.forms[0].submit();
        parent.close();
    }
</script>
</head>
<body onload="fOnLoad()"></body>
</html>
