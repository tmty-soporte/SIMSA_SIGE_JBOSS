<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<!--aqui empiezan los taglibs requeridos -->
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<!--aqui terminan los taglibs requeridos -->
<html>
   <head>
      <meta http-equiv="Content-Type" content="text/html; charset=windows-1252"/>
      <meta http-equiv="X-UA-Compatible" content="IE=7.5">
      <title>
         <bean:message key="aclara.titleEntrega"/>
      </title>
      <link rel="stylesheet" type="text/css" href="css/styles.css">
      <script type="text/javascript" src="js/jquery.js"></script>
      <script language="javaScript" src="js/general.js" type="text/javascript"></script>
      <script language="javaScript" src="js/aclaraciones.js" type="text/javascript"></script>

      <script src=https://unpkg.com/leaflet@1.4.0/dist/leaflet.js integrity=""crossorigin=""></script>
      <link rel="stylesheet" href=https://unpkg.com/leaflet@1.4.0/dist/leaflet.css integrity=""crossorigin=""/>

      <link rel="stylesheet" href=https://use.fontawesome.com/releases/v5.7.2/css/all.css integrity="" crossorigin="anonymous">
      <link rel="stylesheet" type="text/css" href="css/leaflet.awesome-markers.css">
      <script type="text/javascript" src="js/leaflet.awesome-markers.min.js"></script>
      <script type="text/javascript" src="js/leaflet.awesome-markers.js"></script>

      <script src=https://unpkg.com/esri-leaflet@2.2.3/dist/esri-leaflet.js integrity=""crossorigin=""></script>
      <style>
       /* Set the size of the div element that contains the map */
      #map_canvas {
        height: 400px;  /* The height is 400 pixels */
        width: 100%;  /* The width is the width of the web page */
       }
    </style>
   </head>
   <body class="popup" onload="fOnLoadPopUp()">
      <!--aqui empieza el contenido de la pagina-->

               <html:form method="post" action="/aclaraciones.do" onreset="tipoCliente(this.form)">
		            <html:hidden property="axn"/>
		            <html:hidden property="j2p"/>
		            <html:hidden property="pgs"/>
		            <html:hidden property="accId"/>
		            <html:hidden property="folId"/>
		            <html:hidden property="tipoCobro"/>
		            <html:hidden property="axnPager"/>
                  <!--aqui empiezan los campos-->
                  <html:hidden styleId="Longi" styleClass="text" property="deliveryLongitud"/>
                  <html:hidden styleId="Lati" styleClass="text" property="deliveryLatitud"/>
                  <br>
                  <div class="col-sm-12 col-centered">
                    <div class="box box-default">
                      <!--aqui empiezan los filtros-->
                      <div class="box-header with-border" >
                        <h3 class="box-title"></h3>
                        <div class="box-tools pull-right">
                          <button type="button" class="btn btn-box-tool" data-widget="collapse" data-toggle="tooltip" title="Minimizar">
                            <i class="fa fa-minus"></i>
                          </button>
                        </div>
                      </div>
                      <div class="box-body">
                     		<div id="map" style="height: 450px; width: 100%;/*width:950px; height:400px; z-index:0"></div>
                      </div>
                    </div>
                  </div>
               </html:form>
               <script>
                  var topografia = L.layerGroup();
                  var natural =  L.tileLayer('https://{s}.tile.openstreetmap.se/hydda/full/{z}/{x}/{y}.png');
                  var dark = L.layerGroup();
                  var gray = L.layerGroup();
                  var earth = L.layerGroup();
                  var calles = L.esri.basemapLayer("Streets");

                  L.esri.basemapLayer("DarkGray").addTo(dark);
                  L.esri.basemapLayer("GrayLabels").addTo(dark);
                  L.esri.basemapLayer("Gray").addTo(gray);
                  L.esri.basemapLayer("GrayLabels").addTo(gray);
                  L.esri.basemapLayer('Imagery').addTo(earth);
                  L.esri.basemapLayer('ImageryLabels').addTo(earth);
                  L.esri.basemapLayer('Topographic').addTo(topografia);

                  var lat = document.getElementById('Lati').value;
                  var lng = document.getElementById('Longi').value;

                  console.log(lat)
                  console.log(lng) 

                  var mark = L.marker([lat, lng]);

                     var map = L.map('map', {
                        center: [lat, lng],
                        zoom: 16,
                        maxZoom: 16,
                        minZoom: 5,
                        maxBounds: [[32.843448, -117.641669],[13.394022, -83.002867]],
                        attributionControl: true,
                        layers: [natural, mark]
                    });

                  var baseLayers = {
                      "<i class='fas fa-leaf' style='font-size:12px;color:#A3E100'></i> Mapa Natural": natural,
                      "<i class='fas fa-sun' style='font-size:12px;color:#FFF000'></i> Mapa Claro": gray,
                      "<i class='fas fa-moon' style='font-size:12px;color:#C1C1C1'></i> Mapa Nocturno": dark,
                      "<i class='fas fa-globe-americas' style='font-size:12px;color:#61A900'></i> Mapa Satelital": earth,
                      "<i class='fa fa-road' style='font-size:12px;color:gray;'></i> Mapa Calles": calles,
                      "<i class='fas fa-mountain' style='font-size:12px;color:#78520F'></i> Mapa Topografía": topografia
                  };
                  var overlays = {
                          "<i class='fas fa-toolbox' style='font-size:12px;color:#1573ba'></i> Punto de Enrega": mark
                      };
                 L.control.layers(baseLayers, overlays).addTo(map);


                </script>
      <!--aqui termina el contenido de la pagina-->
   </body>
</html>
<!--INDNJC :D-->