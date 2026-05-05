<%@ page contentType="text/html;charset=windows-1252" errorPage="/error.jsp"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ page import="com.tecmty.bc.UserSession"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.LinkedHashMap"%>
<%@ page import="java.util.Map.Entry"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.tecmty.db.bean.ConnectorVO"%>
<%@ page import="com.tecmty.db.DataAccessObject"%>
<%@ page import="java.sql.SQLException"%>
<%@ page import="com.tecmty.Constants"%>

<!-- Correccion iconos -->
<link rel="stylesheet" type="text/css" href="css/all.css"> <!-- v5.15.4 -->

<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%	
	String title = "";
	String titleShort = "";
	if(session.getAttribute("applicationTitle") != null){
	    title = (String)session.getAttribute("applicationTitle");
	}else{
	   
	}
	String GET_TITLE_APPLICATION = "SELECT NAME, VALUE FROM GENERAL_PARAMETERS WHERE NAME IN ( ?, ? ) ";
	   List lParams = new ArrayList();
	   lParams.add(new String(Constants.TITLE_HEADER));
	   lParams.add(new String(Constants.TITLE_HEADER_SHORT));
	   List lTmp = DataAccessObject.select(GET_TITLE_APPLICATION, lParams, null, new ConnectorVO());
	   if (lTmp.size() > 0) {
		   for(int i = 0; i < lTmp.size(); i++)
		   {
		       HashMap hmRow = (HashMap)lTmp.get(i);
		       if( ((String)(hmRow).get("NAME")).equals("TITLE_HEADER") ){
		       		title = ((String)(hmRow).get("VALUE"))==null?"":((String)(hmRow).get("VALUE")); 
		       }
		       if (((String)(hmRow).get("NAME")).equals("TITLE_HEADER_SHORT") ){
		    	   titleShort = ((String)(hmRow).get("VALUE"))==null?"":((String)(hmRow).get("VALUE")); 
		       }
		   }
	   
	   }
	   session.setAttribute("applicationTitle",title); 
	   session.setAttribute("applicationTitle",titleShort);
        LinkedHashMap _menus = new LinkedHashMap();   
        HashMap hashMap = new HashMap();
	
	StringBuffer sbMenu = new StringBuffer("");
	String sTmp = "";
	UserSession user = (UserSession)session.getAttribute("session.user");
    
	String userId = user.getUserId();
	
	List menus = (List)user.getMenu();
	for(int i = 0; i < menus.size() ; i++ )  {
                HashMap menu = (HashMap)menus.get(i); 
		String _menuName = (String)menu.get("MOD_NAME");
		String _menuIcon = (String) menu.get("ICON");
		List _menu = (List)_menus.get(_menuName);
		List _mIcon = (List) _menus.get(_menuIcon);   
		if ( _menu == null) {
			_menu = new ArrayList();
			_menus.put(_menuName, _menu);
		}
		 if (_mIcon == null) {
			_mIcon = new ArrayList();
			_menus.put(_menuIcon, _mIcon);
		}   
		HashMap item = new HashMap();
		item.put("name", (String)menu.get("SCR_TITLE"));
		item.put("src",  (String)menu.get("SCR_NAME"));
		
		/*
		String sFlagExternal = ((Double)menu.get("SCR_EXTERN_FLAG")).toString();*/
		/*
		String sPathExternal = (String)menu.get("SCR_PATH_EXTERNAL");
		
		item.put("flag", sFlagExternal);
		item.put("path", sPathExternal);
		*/
		
		_menu.add(item);
		hashMap.put((String)menu.get("SCR_NAME"),_menuName+"<->"+(String)menu.get("SCR_TITLE"));
	}
	user.setHashUbications(hashMap);
%>
  <head>
       <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<meta http-equiv="X-UA-Compatible" content="IE=edge">
		<meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
		<title><tiles:getAsString name="title"/></title>
		
	

</head>
<body class="hold-transition  sidebar-mini">

	<!-- FUNCIONES GENERALES DE BOOTBOX JS -->
	<script>
	 function ALERTAGENERAL(mensaje) {
	      mensaje = mensaje.replace(/Ã¡/gi,"á");
	      mensaje = mensaje.replace(/Ã©/gi,"é");
	      mensaje = mensaje.replace(/Ã­/gi,"í");
	      mensaje = mensaje.replace(/Ã³/gi,"ó");
	      mensaje = mensaje.replace(/Ãº/gi,"ú");
	      mensaje = mensaje.replace(/Ã±/gi,"ñ");
	      
	   bootbox.dialog({
	    title : "</div> <h3 class='text-center'>AVISO</h3>",
	    message : "<h5 class='text-center'><strong>" + mensaje
	      + "</strong></h5>",
	    buttons : {
	     success : {
	      label : "Aceptar",
	      className : "btn-primary principal",
	     }
	    }
	   });
	  }

	 function ESPERE_SOBREMODAL(mostrar) {
		if (mostrar == 1)
			$('#modalLoader').modal('show');
		if (mostrar == 0)
			$('#modalLoader').modal('hide');

		$('#modalLoader').on('hidden.bs.modal', function(e) {
			$('body').addClass("modal-open");
		});
	}  
		function ALERTA(titulo, mensaje, textoBotonOK) {

			bootbox.dialog({
				title : "<h3 class='text-center'>" + titulo + "</h3>",
				message : "<h5 class='text-center'><strong>" + mensaje
						+ "</strong></h5>",
				buttons : {
					success : {
						label : textoBotonOK,
						className : "btn-primary principal",
					}
				}
			});
		}

		function REDIRECCIONAR(titulo, mensaje, textoBotonOK, functionRedirect) {

			bootbox.confirm({
				title : "<h3 class='text-center'>" + titulo + "</h3>",
				message : "<h5 class='text-center'><strong>" + mensaje
						+ "</strong></h5>",
				closeButton : false,
				buttons : {
					'cancel' : {
						label : "",
						className : 'hidden'
					},
					'confirm' : {
						label : textoBotonOK,
						className : 'btn-primary principal2'
					}
				},
				callback : function(result) {
					if (result) {
						functionRedirect()
					} else {
						functionRedirect()
					}
				}
			});

			// Siempre se regresa falso para no cerrar el Modal Anterior
			return false;
		}

		function ALERTA_SOBREMODAL(titulo, mensaje, textoBotonOK) {

			bootbox.confirm({
				title : "<h3 class='text-center'>" + titulo + "</h3>",
				message : "<h5 class='text-center'><strong>" + mensaje
						+ "</strong></h5>",
				buttons : {
					'cancel' : {
						label : "",
						className : 'hidden'
					},
					'confirm' : {
						label : textoBotonOK,
						className : 'btn-primary principal2'
					}
				},
				callback : function(result) {
					if (result) {
						$(this).on('hidden.bs.modal', function(e) {
							$('body').addClass("modal-open");
						});
					} else {
						$(this).on('hidden.bs.modal', function(e) {
							$('body').addClass("modal-open");
						});
					}
				}
			});

			// Siempre se regresa falso para no cerrar el Modal Anterior
			return false;
		}

		//modal,       boolean (1,0)
		function PREGUNTAR_CONTINUAR(modalAnterior, cerrarAnteriorTrue,
				cerrarAnteriorFalso, titulo, mensaje, textoBotonOK,
				textoBotonCancelar, funcionAceptar, funcionCancelar) {

			bootbox.confirm({
				title : "<h3 class='text-center'>" + titulo + "</h3>",
				message : "<h5 class='text-center'><strong>" + mensaje
						+ "</strong></h5>",
				buttons : {
					'cancel' : {
						label : textoBotonCancelar,
						className : 'btn-default pull-left'
					},
					'confirm' : {
						label : textoBotonOK,
						className : 'btn-primary principal2'
					}
				},
				callback : function(result) {
					if (result) {
						if (funcionAceptar != null)
							funcionAceptar();
						if (modalAnterior != null && cerrarAnteriorTrue)
							modalAnterior.modal('hide');
					} else {
						if (funcionCancelar != null)
							funcionCancelar();

						if (modalAnterior != null && cerrarAnteriorFalso)
							modalAnterior.modal('hide');
						else {
							if (modalAnterior != null) {
								$(this).on('hidden.bs.modal', function(e) {
									$('body').addClass("modal-show");
								});
							}
						}
					}
				}
			});
		}

		function logoutFuntion2(forma){
			forma.action='login?axn=logoff';
			forma.submit();
		}
		
		function logoutFuntion() {
			ESPERE(1);
			//SE ENVIA LA PETICION POR AJAX PARA EL CERRAR SESION
			var loadEditInfo = $.get('login', {
				axn : 'logoff',
			}, function() {
				//window.location.href = "login.action?axn=logoff";		
			});

			/* $.when( loadEditInfo ).done( function( ) {
			     redirectToLogin();
			 });     */
		}

		function redirectToLogin() {
			window.location.href = "login?axn=logoff";
		}

// 		function DateP(){
// 			   $(".datepicker").datepicker({
// 			      dateFormat: 'dd MM, yy',
// 			      changeMonth: true,
// 			      changeYear: true,
// 			      yearRange: "1960:2017"
// 			   });
// 			}	

	</script>
	<!-- FIN FUNCIONES -->



	<!-- Site wrapper -->
	<div class="wrapper">
		<header class="main-header">
			<!-- Logo -->
			<a href="" class="logo" > <!-- mini logo for sidebar mini 50x50 pixels -->
			
			<span class="logo-mini"> <img src="img/logoEmpresaSmall.png" alt="User Image"> </span> 
			<span class="logo-lg"> </span><img src="img/logoEmpresa.png" alt="User Image"> </span>
			</a>
		<!-- FORMA CIERRE DE SESION -->
		<s:form id="cierreSesion" namespace="/" action="login" theme="simple">
		<s:hidden name="axn"/>
		<s:hidden name="j2p"/>
		<s:hidden name="pgs"/>
			<!-- Header Navbar: style can be found in header.less -->
			<div class="navbar navbar-static-top">
			<div class="col-xs-12">
				<div class="row">
				<div class="col-xs-2" style="margin-left:-15px">
				<!-- Sidebar toggle button-->
				<a href="#" class="sidebar-toggle"  data-toggle="offcanvas" onclick="menuDesplegado(this.form)"
					role="button"> <span class="sr-only">Toggle navigation</span> <span
					class="icon-bar"></span> <span class="icon-bar"></span> <span
					class="icon-bar"></span>
				</a>
				</div>
				<div class="col-xs-9">
					<div class="hidden-xs " >
						<div align="center" style="font-size: 16px" ><h4 style="font-weight: bold; text-shadow: 3px 3px 5px #2b2b2b;"><%=title%></h4></div>
						<!-- #19ed02 -->
					</div>
					<div class="hidden-sm hidden-lg hidden-md">
								<div align="center"><h4><%=titleShort%></h4></div>
					</div>
				</div>
				<div class="col-xs-1">
				<div class="navbar-custom-menu pull-rigth" style="margin-right:-35px">
					<ul class="nav navbar-nav pull-right">
						 
						 <li class="dropdown user user-menu">
 				 			<a class="btn btn-primary dropdown-toggle" style="padding:14px 12px" type="button"  id="dropdownMenu1" data-toggle="dropdown" style="padding:14px;" aria-haspopup="true" aria-expanded="true">
   									 <%=userId%><span class="caret" style="margin-left: 5px;"></span>
  							</a>
                                                        <ul class="dropdown-menu"  aria-labelledby="dropdownMenu1" style="min-width:320px;">
						  		 <li class="user-header">
                                                                    </br>
                                                                            
                                                                    <div  align="center"><img class="marginLoginImage"    style="height:80px" src="img/usuario.png"></div>
                                                                    <div  align="center" style="font-size:16px; font-weight: bold; text-shadow: 3px 3px 5px #2b2b2b; font-family: Helvetica;"><bean:write name="session.userName" /></div>
                                                                    
                                                                    </br>
							    		
                                                                </li>

							
								<div style="display: flex; flex-direction: row;">
									<%
									UserSession permisos  = (UserSession)  session.getAttribute("session.user");
									session.setAttribute("permisoSettings", permisos.getPermisos("settings.do"));
                    
									%>
									<!-- Check user permissions before allowing settings button to be displayed -->
									<logic:iterate id="permiso" name="permisoSettings">
                                                                        
									<!-- Permission Check -->
									<logic:equal value="settings.do:viewSettings:settings.todo" name="permiso">
                                                                            <div style="flex: 1;">
                                                                                <a class="menuButton" href="settings.do?axn=loadsettings"><span data-toggle="tooltip" data-placement="bottom" title="Settings" class="glyphicon glyphicon-cog gl" style="font-size:40px; margin: 0 35%;"></span></a>		
                                                                            </div>
									</logic:equal>
									</logic:iterate>
                                                                        <!--
									<div style="flex: 1;">
										<a class="menuButton" href="changepass.do?axn=cambiopassini"><span data-toggle="tooltip" data-placement="bottom" title="Cambiar Contraseña" class="glyphicon glyphicon-cog gl" style="font-size:40px; margin: 0 35%;"></span></a>
										
									</div>
                                                                        -->
									<div style="flex: 1;">
										<a class="menuButton" href="login.do?axn=logoff"><span data-toggle="tooltip" data-placement="bottom" title="Cerrar Session" class="glyphicon glyphicon-log-in gl" style="font-size:40px; margin: 0 35%;"></span></a>
										
									</div>
								
								</div>
					
								    
						  	
						  	</ul>
						</li>
					</ul>
					</div>
				</div>
				</div>
			</div>
				</div>		
		</s:form>
		<!-- CIERRE DE FORMA DE SESSION-->
		</header>
		<!-- =============================================== -->
		<!-- Left side column. contains the sidebar -->
		<aside class="main-sidebar" id="men">
			<section class="sidebar" id="sec">
			<div align="center" style="z-index:  1030; visibility:hidden; position:absolute;" class="botonMenu">
				<button class="treeview" id="MenuArriba" onclick="menuArriba(this.form)" style="border:none; padding-left: 20px;padding-right: 20px; padding-top:9px; padding-bottom:9px;"><span class="fa fa-angle-double-up"></span></button>
			</div>
			<ul class="sidebar-menu"  >
                            <%
                            int aux = 1;      //nnumero de posicion del menu     
                            /*  sbMenu.append("<li class='treeview' id='arriba' > " +
                            "<a href='#'> " +
                            "<i  class='fa fa-angle-double-up'></i><span '></span></a>"); */
                            try{
                                Iterator iterator = _menus.keySet().iterator();
                                while (iterator.hasNext()) {
                                    
                                    /*   int a=0;
                                    int t= 0; */
                                    String menuName  = (String)iterator.next();
                                    String menuIcon  = (String)iterator.next();   
                                    
                                    List items = (List)_menus.get(menuName);
                                    /*   a =items.size(); //cantidad de submenu
                                    t = (a*30)+(aux*46); //suma de la posicion que tiene mas la cantidad de submenu, para multiplicarla x los pixeles que necesita
                                    */
                                    
                                    sbMenu.append("<li class='treeview si li"+aux+"' id='"+aux+"'> " +
                                        "<a href='#' style='padding-bottom: 7px; padding-top: 7px;' > " +
                                        "<i  class='" + menuIcon
                                        + "'></i><span '><strong> " + menuName + "</strong></span> " +
                                        "<span class='pull-right-container'> " +
                                        "<i class='fa fa-angle-left pull-right' ></i> " +
                                        "</span>"+
                                        "</a>");
                                    
                                    sbMenu.append("<ul class='treeview-menu '>");
                                    // ----------------- SubMenu ------------------------//
                                    
                                    if (items.size() > 26) {
                                        // ------------ Dividir Menus ---------------//
                                        LinkedHashMap subMenu = new LinkedHashMap();
                                        subMenu.put("A - C", new ArrayList());
                                        subMenu.put("D - L", new ArrayList());
                                        subMenu.put("M - R", new ArrayList());
                                        subMenu.put("S - Z", new ArrayList());
                                        
                                        for(int i = 0; i < items.size(); i++) {
                                            HashMap item = (HashMap)items.get(i);
                                            String name = item.get("name").toString();
                                            if (name.charAt(0) >= 65 && name.charAt(0) <= 67) {
                                                List sb = (List)subMenu.get("A - C");
                                                sb.add(item);
                                            } else if (name.charAt(0) >= 68 && name.charAt(0) <= 76) {
                                                List sb = (List)subMenu.get("D - L");
                                                sb.add(item);
                                            } else if (name.charAt(0) >= 77 && name.charAt(0) <= 82) {
                                                List sb = (List)subMenu.get("M - R");
                                                sb.add(item);
                                            } else if (name.charAt(0) >= 83 && name.charAt(0) <= 91) {
                                                List sb = (List)subMenu.get("S - Z");
                                                sb.add(item);
                                            }
                                        }
                                        Iterator iterator2 = subMenu.keySet().iterator();
                                        while (iterator2.hasNext()) {
                                            String key  = (String)iterator2.next();
                                            List  value = (List)subMenu.get(key);
                                            
                                            sbMenu.append(
                                                "<li class='m ' id='subMenu' onclick='submenuCollap(this.form)' ><a href='#'>" + key +
                                                "<span class='pull-right-container'> " +
                                                "<i class='fa fa-angle-left pull-right'></i> " +
                                                "</span>" +
                                                "</a>");
                                            if (!value.isEmpty()) {
                                                sbMenu.append("<ul id='men' class = 'treeview-menu'>");
                                                for( int j = 0; j < value.size() ; j++)	 {
                                                    HashMap i = (HashMap)value.get(j);
                                                    sbMenu.append("<li ><a href='" + i.get("src") + "'>" + i.get("name") + "</a></li>");
                                                }
                                                sbMenu.append("</ul>");
                                            }
                                        
                                        } 
                                        // ------------------------------------------//
                                    } else {
                                        for( int i = 0; i < items.size(); i++){
                                            HashMap item = (HashMap)items.get(i);
                                            sbMenu.append("<li><a href='" + item.get("src") + "'>" + item.get("name") + "</a></li>");
                                        }
                                    }
                                    sbMenu.append("</ul>");
                                    // ----------------- SubMenu ------------------------//
                                    sbMenu.append("</li>");
                                    aux++; 
                                }
                            }catch(Exception e){
                                System.out.println("Error en aun " + aux + " en MENU: " + e.getMessage());
                            }
                            
                            String sTmpX = "";
                            sTmpX = "E";
                            
                            %>
                            <%=sbMenu%>

				</ul>
				<div align="center" class="botonMenu" style=" position: absolute !important; bottom: 0px; visibility:hidden; position:absolute;"><button class="treeview" id="MenuAbajo" onclick="menuAbajo(this.form)" style="border:none; padding-left: 20px;padding-right: 20px; padding-top:9px; padding-bottom:9px;"><i class="fa fa-angle-double-down"></i></button></div>
			</section>
			<!-- /.sidebar -->
		</aside>
	<!-- 	<aside class="main-sidebar">
			<section class="sidebar">
				<ul class="sidebar-menu">
				
				</ul>
			</section>
		</aside>
		=============================================== -->
		<!-- Content Wrapper. Contains page content -->
		<div class="content-wrapper" id="myCont">

			<!-- /.content-wrapper -->
			<div class="control-sidebar-bg"></div>
			<!-- ./wrapper -->
			<section class="content">
			
			<div class="modal " id="modalLoader2"  role="dialog" aria-labelledby="myModalLabel" aria-hidden="true" data-backdrop="static" style="display: block;">
 
  <div class="modal-dialog" style="display: block; background: none;">
     <!--  <div class="modal-content" style="background: none;"> -->
        <!-- <div class="modal-body" style="background: none;">
        
        </div> 
         -->
        <div class="row">
          <div class="col-md-12">
           <div align="center" class="cssload-fond" style="margin-top: 100px;">
           <div class="cssload-container-general">
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_1"></div></div>
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_2"></div></div>
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_3"></div></div>
                <div class="cssload-internal"><div class="cssload-ballcolor cssload-ball_4"></div></div>
            </div>
          </div>
<!--         </div> -->
<!--         </div> -->
        </div>
        
        <div class="row">
          <div class="col-xs-12" style="margin-top: 25px;" >
            <h1 class="text-center" style="color: #fff  /*ColorSecundario*/;">Espere un momento...</h1>
          </div>
        </div>
      </div> 
 </div>
 </div>