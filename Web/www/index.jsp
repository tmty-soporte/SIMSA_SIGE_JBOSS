<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ page import="com.tecmty.Constants"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%@ page import="com.tecmty.db.DataAccessObject"%>
<%@ page import="com.tecmty.mngr.VentanillasMngr"%>
<%@ page import="com.tecmty.db.bean.ConnectorVO"%>
<%@ page import="java.util.HashMap"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>

<%

        String GET_TITLE_APPLICATION = "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ? ";
        List lParams = new ArrayList();
        lParams.add(new String(Constants.TITLE_HEADER));
        List lTmp = DataAccessObject.select(GET_TITLE_APPLICATION, lParams, null, new ConnectorVO());
        String title = "";
        List lRet = new ArrayList();

        if (lTmp.size() != 0) {
            HashMap hmRow = (HashMap)lTmp.get(0);
            title = ((String)(hmRow).get("VALUE"))==null?"":((String)(hmRow).get("VALUE"));
        }

        session.setAttribute("applicationTitle",title);

        /*
        session.removeAttribute("applet");

        String applet = VentanillasMngr.geta .getAppFlag(null);
        if(!applet.equals("") && !applet.equals("0"))
            session.setAttribute("applet", applet);
        */
%>
<!--aqui terminan los taglibs requeridos -->
<html class="k-webkit k-webkit60">
<!--aqui empieza el header de la pagina-->
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
    <meta http-equiv="X-UA-Compatible" content="IE=7.5">
    <meta name="viewport" content="width=device-width, height=device-height, initial-scale=1, maximum-scale=1">
    <link rel="shortcut icon" href="favicon.ico" type="image/x-icon">
    <link rel="icon" href="favicon.ico" type="image/x-icon">
    <title><bean:message key="login.title"/></title>
        <script	  src="https://code.jquery.com/jquery-1.12.4.min.js"
			  integrity="sha256-ZosEbRLbNQzLpnKIkEdrPv7lOy9C27hHQ+Xp8a4MxAQ="
			  crossorigin="anonymous"></script>
			  
    <!-- <link rel="stylesheet" href="./css/styles.css"> -->
    <link rel="stylesheet" href="bootstrap/bootstrap/css/bootstrap.min.css">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
    <!-- Ionicons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/ionicons/2.0.1/css/ionicons.min.css">
    <!-- Theme style -->
    <link rel="stylesheet" href="bootstrap/dist/css/AdminLTE.min.css">
    <link rel="stylesheet" href="bootstrap/bootstrap/css/general2.css">
    <script src="https://oss.maxcdn.com/html5shiv/3.7.3/html5shiv.min.js"></script>
    <script type="text/javascript" src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
    <link rel="stylesheet" href="http://cdn.kendostatic.com/2014.2.903/styles/kendo.common.min.css">
    <link rel="stylesheet" href="http://cdn.kendostatic.com/2014.2.903/styles/kendo.bootstrap.min.css">
    <script src="http://cdn.kendostatic.com/2014.2.903/js/kendo.all.min.js"></script>
    <script src="js/general.js" type="text/javascript"></script>
    <script src="js/index.js" type="text/javascript"></script>
   <script src="js/general.js" type="text/javascript"></script>
    <script src="js/index.js" type="text/javascript"></script>
    <script type="text/javascript" src="js/reloj.js"></script>
<script >
function ESPERE_SOBREMODAL(mostrar) {
	if (mostrar == 1)
		$('#modalLoader').modal('show');
	if (mostrar == 0)
		$('#modalLoader').modal('hide');

	$('#modalLoader').on('hidden.bs.modal', function(e) {
		$('body').addClass("modal-open");
	});
}
</script>
    <!-- AdminLTE Skins. Choose a skin from the css/skins
         folder instead of downloading all of them to reduce the load. -->
    <link rel="stylesheet" href="bootstrap/dist/css/skins/_all-skins.min.css">
    <style type="text/css">
        body {
            background-image: url(img/pipe_bg_2.jpg);
			background-position: center center;			  
			background-repeat: no-repeat;			  
			background-attachment: fixed;			 
			background-size: cover;		  
			background-color: #23527c /*ColorPrincipal*/;           
        }
        .errors {
            background-color:#FFCCCC;
            border:1px solid #CC0000;
            width:400px;
            margin-bottom:8px;
        }
        .errors li{
            list-style: none;
        }
    </style>
    <script src="js/general.js" type="text/javascript"></script>
    <script src="js/index.js" type="text/javascript"></script>
    <script type="text/javascript" src="js/reloj.js"></script>
</head>
<!--aqui termina el header de la pagina-->
<body class="skin-TecnoMTY-light" background="img/pipe_bg_2.jpg" onbeforeunload="ESPERE_SOBREMODAL(1)" onload="ESPERE_SOBREMODAL(0); getHostName();"  >
    <!--aqui empieza el menu-->
    <!--aqui termina el menu-->
    <!--aqui empieza el contenido de la pagina-->
    <table width="100%" style="height:500px"><tr><td align="center">
    <html:form action="/login" method="post" >
    <html:hidden property="axn" value="default"/>
    

    <!--aqui empiezan los filtros-->

     <div class="login">
        <div class="login-screen">

            <div class="login-form">
                 <div class="thumbnail">
                 <img class="marginLoginImage"    style="height:80px; margin-bottom:-10px;" src="img/TecnoMTYpng.png">
                 </div>   
                 <div class="col-sm-12 col-lg-12">
                 	<h4 class="text-center"><strong class="titleShadow" style="color: #79B905; font-family: Helvetica; font-weight: bold; text-shadow: 2px 2px 2px #000;"><%=title%></strong></h4>
                 </div>
                 <div>
                 	<br>
                 </div>           
                <div class="input-group col-sm-12 col-lg-12">                 
                      <span class="input-group-addon gray">                        
                         <span class="glyphicon glyphicon-user gray-black"></span>
                      </span>
                      
                      <html:text property="userid" styleClass="form-control" onkeypress="return fOnEnter( this.form, event );"/>
           				<html:errors property="errLoginUserID"/> 
                </div>
                </br>
                 <div class="input-group col-sm-12 col-lg-12">                 
	                      <span class="input-group-addon gray">                        
	                         <span class="glyphicon glyphicon-lock gray-black"></span>
	                      </span><%-- 
	                      <input id="passwd" name="passwd" type="password" class="form-control" placeholder="<s:text name='login.passwd'/>"  required>  --%>
	                      <html:password onkeypress="return fOnEnter( this.form, event );" property="passwd" styleClass="form-control"/>
            				<html:errors property="errLoginPasswd"/>
                </div>   
				<div><center><html:errors property="login.error"/></center></div>
                <div class="input-group col-xs-12 col-sm-12 nopadding">               
                    <button class="btn btn-default btn-block principal" style="padding:6px 12px; border-radius: 4px"  onmouseover="fActivo(this.firstChild)" onmouseout="fInactivo(this.firstChild)" onclick="fBtnSubmit(this.form,'login');ESPERE_SOBREMODAL(1); return false;"><span class="glyphicon glyphicon-log-in"></span> <s:text name='login.ingresar'/></button>              
                </div>
                </br>
            </div>
        </div>
    </div>
    
    </html:form>
    </td></tr></table>
    <!--aqui termina el contenido de la pagina-->
    <!--aqui empieza el pie de pagina-->

<table class="footer" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr>
            <td style="color:white;">powered by 
                <a class="otro" href="http://www.tecnomty.com" style="border: 0px">
                    <img class="img-responsive" src="img/tecnoWebSmall.png" alt="TecnoMTY Innovando...">
                </a>
            </td>
        </tr>
    </table>

<div class="modal fade" id="modalLoader"  role="dialog" aria-labelledby="myModalLabel" aria-hidden="true" data-backdrop="static">
  <div class="modal-dialog" style="background: none;">
      <div class="modal-content" style="background: none;">
        <div class="modal-body" style="background: none;">
        <div class="row">
          <div class="col-sm-12">
           <div align="center" class="cssload-fond" style="margin-top: 100px;">
            <div class="cssload-container-general">
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_1"></div></div>
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_2"></div></div>
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_3"></div></div>
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_4"></div></div>
            </div>
          </div>
        </div>
        </div>
        </div>
        <div class="row">
          <div class="col-xs-12" style="margin-top: 25px;" >
            <h1 class="text-center" style="color: #fff  /*ColorSecundario*/;">Espere un momento...</h1>
          </div>
        </div>
      </div>
    </div>      
 </div>
    
    <!--aqui termina el pie de pagina-->
</body>
</html>
