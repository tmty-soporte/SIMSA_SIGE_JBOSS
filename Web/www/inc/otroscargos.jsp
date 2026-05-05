<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/otroscargos.js" type="text/javascript"></script>
<script language="javaScript" type="text/javascript">
function fLoad(){

    if(document.forms[0].camposHabilita.value == 'false' || document.forms[0].camposHabilita.value == ''){
    
    }else{
        document.forms[0].conId.focus();
    }
    if(document.forms[0].focusHabilita.value == 'false'){

    }else{	
	var a = parseFloat(document.getElementById("precioBand").innerHTML);
	var b = parseFloat(document.getElementById("cantidadBand").innerHTML);
	var c = parseFloat(document.getElementById("plazoBand").innerHTML);
	//var d = parseFloat(document.getElementById("descuentoBand").innerHTML); COMENTADO
	
	if(isNaN(a))
		document.forms[0].precio.focus();
	else{
		 if(isNaN(b))
			document.forms[0].cantidad.focus();
		 else
			if(isNaN(c))
				document.forms[0].plazos.focus();
			/*else
				if(isNaN(d))
					document.forms[0].descuento.focus();  COMENTADO*/ 
		}
	}	
    
    if (document.forms[0].validStatus.value == 'regresar'){
        alert('No puedes hacer cargos a esta solicitud verifica el estatus');
        document.forms[0].action='generacionContrato.do';
        document.forms[0].submit();
    }
}
</script>