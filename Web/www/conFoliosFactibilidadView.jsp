<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://java.sun.com/jstl/fmt" prefix = "fmt" %>

<!--aqui terminan los taglibs requeridos -->
<logic:notPresent name="session.user" scope="session"><logic:redirect forward="noSession"/></logic:notPresent>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>         <meta http-equiv="X-UA-Compatible" content="IE=7.5">
<title><bean:message key="factibilidad.consultafoliosfactibilidad"/></title>
	 <link rel="shortcut icon" href="favicon.ico" type="image/x-icon"/>
    <link rel="icon" href="favicon.ico" type="image/x-icon"/>
        <!-- Bootstrap 3.3.6 -->
<link rel="stylesheet"
	href="bootstrap/bootstrap/css/bootstrap.min.css">
<!-- Font Awesome -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.5.0/css/font-awesome.min.css">
<!-- Ionicons -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/ionicons/2.0.1/css/ionicons.min.css">
<!-- Theme style -->
<link rel="stylesheet" href="bootstrap/dist/css/AdminLTE.min.css">
<link rel="stylesheet" href="bootstrap/bootstrap/css/general2.css">
<link rel="stylesheet" href="bootstrap/bootstrap/css/lightbox.css">
<link rel="stylesheet"
	href="bootstrap/plugins/daterangepicker/daterangepicker.css">
<!-- Bootstrap Color Picker -->
<link rel="stylesheet"
	href="bootstrap/plugins/colorpicker/bootstrap-colorpicker.min.css">
<link rel="stylesheet"
	href="bootstrap/plugins/timepicker/bootstrap-timepicker.min.css">
<link rel="stylesheet"
	href="bootstrap/plugins/select2/select2.min.css">
<link rel="stylesheet"
	href="bootstrap/dist/css/skins/_all-skins.min.css">
<link rel="stylesheet" href="bootstrap/plugins/iCheck/all.css">

 <link href="bootstrap/plugins/GRID/CSS/familyRoboto.min.css" rel="stylesheet">
		<!-- Website Font style -->
		
		<!-- DataTable CSS -->
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/font-awesome.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/dataTables.bootstrap.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/responsive.bootstrap.min.css">
		
		<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-toggle.min.css">
		<link rel="stylesheet" href="bootstrap/plugins/switch/CSS/bootstrap-switch.min.css">
		<!-- Google Fonts -->
		<!-- <link href="https://fonts.googleapis.com/css?family=Raleway:100,100i,200,200i,300,300i,400,400i,500,500i,600,600i,700,700i,800,800i,900,900i&subset=latin-ext" rel="stylesheet"> -->
		<link href="bootstrap/plugins/GRID/CSS/familyRaleway.min.css" rel="stylesheet">
	    <link rel="stylesheet" href="bootstrap/plugins/GRID/CSS/buttons.dataTables.min.css">	
	    
	
	<script src="bootstrap/plugins/jQuery/jquery-2.2.3.min.js"></script>
<!-- Bootstrap 3.3.6 -->
<script src="bootstrap/bootstrap/js/bootstrap.min.js"></script>
<!-- SlimScroll -->
<script src="bootstrap/plugins/slimScroll/jquery.slimscroll.min.js"></script>
<!-- iCheck 1.0.1 -->
<script src="bootstrap/plugins/iCheck/icheck.min.js"></script>
<!-- FastClick -->
<script src="bootstrap/plugins/fastclick/fastclick.js"></script>
<!-- AdminLTE App -->
<script src="bootstrap/dist/js/app.min.js"></script>
<!-- AdminLTE for demo purposes -->
<script src="bootstrap/dist/js/demo.js"></script>
<!-- InputMask -->
<script src="bootstrap/plugins/input-mask/jquery.inputmask.js"></script>
<script
	src="bootstrap/plugins/input-mask/jquery.inputmask.date.extensions.js"></script>
<script
	src="bootstrap/plugins/input-mask/jquery.inputmask.extensions.js"></script>
<!-- date-range-picker -->
<script
	src="https://cdnjs.cloudflare.com/ajax/libs/moment.js/2.11.2/moment.min.js"></script>
	<!-- bootbox -->
<script src="bootbox/bootbox.min.js"></script>
	<!-- 			librerias GRID    JS    -->
	 <script src="bootstrap/plugins/GRID/JS/jquery.dataTables.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/dataTables.bootstrap.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/dataTables.responsive.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/responsive.bootstrap.min.js"></script>
     
     <script src="bootstrap/plugins/GRID/JS/dataTables.buttons.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/buttons.flash.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/jszip.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/pdfmake.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/vfs_fonts.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/buttons.html5.min.js"></script>
	 <script src="bootstrap/plugins/GRID/JS/buttons.print.min.js"></script>

	
		<!-- Google Fonts -->
		<script type="text/javascript" src="js/general.js"></script>
		<script language="javaScript" src="js/formValidate.js" type="text/javascript"></script>
<script language="javaScript" src="js/conFoliosFactibilidad.js" type="text/javascript"></script>

</head>
<!-- <body class="skin-TecnoMTY-light popupCobros"> -->
<body class="skin-TecnoMTY-light popup">
<!--aqui empieza el contenido de la pagina-->

<html:form method="post" action="/conFoliosFact.do">
<html:hidden property="axn"/>
<div class="col-sm-12 col-centered ">
	<h2 class="text-center"><strong><bean:message key="aclara.detallefactibilidad"/></strong></h2>
</div> 
<div class="col-sm-12 col-centered ">
	<div class="box box-default">
		<div class="col-sm-12 col-centered ">
					<div class="box-body">
					<!--aqui empieza el grid de resultados-->
					<!--  <div class="container" style="margin: 25px auto;">-->
					<!-- <div id="buttons" class="buttonsAtr" style="padding: 40px; margin-left: -41px; margin-top: -40px;" ></div> -->
							<table border="0" class="table table-striped table-bordered dt-responsive nowrap" cellspacing="0" width="100%"  id="gridTable1">
								<thead>
									<tr>
                                        <th><bean:message key="factibilidad.documento"/></th>
							            <th><bean:message key="factibilidad.fechacreacion"/></th>
							            <th><bean:message key="factibilidad.fechavencimiento"/></th>
							            <th><bean:message key="factibilidad.importe"/></th>
							            <th><bean:message key="factibilidad.descuento"/></th>
							            <th><bean:message key="factibilidad.subtotal"/></th>
							            <th><bean:message key="factibilidad.iva"/></th>
							            <th><bean:message key="factibilidad.total"/></th>
							            <th ><bean:message key="factibilidad.fechapago"/></th>
							            <th><bean:message key="factibilidad.estatus"/></th>
									</tr>
								</thead>
										 <%	boolean toogle = false;int i = 0;
        									%> 
        									<%-- <%	boolean toogle = false;
										%> --%>
										<tbody>
												<%-- <logic:present name="aclara.factibilidades" scope="request"> --%>
												<logic:iterate  name="aclara.factibilidades" id="factibilidades" type="com.tecmty.db.bean.MovementsVO">
											        <logic:equal value="0" name="factibilidades" property="isInterest">
											        <%i++;
											        %>
											        </logic:equal>
												<%	toogle = !toogle;
												%>
												            <logic:equal value="0"  name="factibilidades" property="isInterest">
													            <tr class="tableResults<%=toogle?0:1%>">    
													                <td ><%=i%></td>                    
													                <td><bean:write name="factibilidades" property="createdDataTimeString" /></td>
													                <td><bean:write name="factibilidades" property="movDateString" /></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movPrice"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movAmountDiscount"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movSubtotal"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="taxes"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movTotal"/></fmt:formatNumber></td>
													                <td><bean:write name="factibilidades" property="paymentDetDateString"/></td>
													                <td><bean:write name="factibilidades" property="movsDescription"/></td>
													            </tr>
													        </logic:equal>
													        <logic:equal value="1" name="factibilidades" property="isInterest">
													            <tr class="tableResults<%=toogle?0:1%>">    
													                <td>INTERES</td>                    
													                <td><bean:write name="factibilidades" property="createdDataTimeString" /></td>
													                <td><bean:write name="factibilidades" property="movDateString" /></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movPrice"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movAmountDiscount"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movSubtotal"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="taxes"/></fmt:formatNumber></td>
													                <td><fmt:setLocale value="es_MX"/><fmt:formatNumber type="currency"   pattern="$#,##0.00" ><bean:write  name="factibilidades" property="movTotal"/></fmt:formatNumber></td>
													                <td><bean:write name="factibilidades" property="paymentDetDateString"/></td>
													                <td><bean:write name="factibilidades" property="movsDescription"/></td>
													            </tr>
													            
													        </logic:equal>
												 </logic:iterate>
												<%--  </logic:present> --%>
										</tbody>
								</table>
							</div>
                 	</div>
              </div>
		</div>
	

</html:form>

<!--aqui termina el contenido de la pagina-->
</body>
</html>

