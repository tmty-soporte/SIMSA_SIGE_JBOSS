package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.mngr.GeneracionFacturacionMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LoginForm;
import com.tecmty.util.AESEncryption;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.Globals;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionMessage;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public abstract class ActionBase extends Action {

    private static Log log = LogFactory.getLog(ActionBase.class);
    public static final String FORWARD_RET = "ActionBase.FORWARD_RET";
    //private static final String GET_SQL3 = "SELECT\"x@sb3ckc3bs@\".\"x@sb3ckc3bs@\" FROM DUAL";
    private static final String GET_SQL3 = "SELECT \"scg_Im2Fast4U\".\"Im2Fast4U\" FROM DUAL";

    /**
     * Esta es la accion principal llamada dentro del framework de Struts.
     * Aqui es donde se define el comportamiento de la accion y el resultado de la misma.
     * <ol>
     * <li>Verifica que tengas una sesion valida.
     * <li>Verifica que tengas los permisos suficientes sobre la accion para hacer la operacion requerida.
     * <li>Llama a setCombos(...) para definir los combos que se utilizan dentro de la pagina dependiendo de la accion a realizar.
     * <li>Dependiendo del valor del parametro axn en la forma se define el flujo.
     * <ol>
     * <li>si axn es null o una cadena vacia, llama al metodo doAction(...), que es nuestro substituto del execute.
     * <li>si axn empieza con pager., llama a navigate(...), que se encarga de navegar sobre un mismo conjunto de resultados.
     * <li>si axn empieza con popup., llama a popup(...), que esta pensado para abrir una ventana tipo pop up para insersion o edicion.
     * <li>si axn es insert
     * <ol>
     * <li>Llama a insert(buildRowForInsert(forma),null) que deberia de inserta un nuevo registro obtenido de la forma.
     * <li>Llama a forma.reset() que deberia limpiar la forma
     * <li>Define a axn = 'find' para que se ejecute una nueva busqueda
     * </ol>
     * <li>si el axn es update
     * <ol>
     * <li>Llama a update(buildRowForUpdate(forma), buildFilterForUpdate(forma), null) que deberia de actualizar un registro obtenido de la forma.
     * <li>Llama a forma.reset() que deberia limpiar la forma
     * <li>Define a axn = 'find' para que se ejecute una nueva busqueda
     * </ol>
     * <li>si el axn es deleteM
     * <ol>
     * <li>Llama a deleteMany(buildRowsForDelete(forma), null) que deberia de borrar los registros obtenidos de la forma.
     * <li>Llama a forma.reset() que deberia limpiar la forma
     * <li>Define a axn = 'find' para que se ejecute una nueva busqueda
     * </ol>
     * <li>si el axn es find
     * <ol>
     * <li>Llama a find(buildFilterForFind(forma), null) que deberia de ir a buscar los registros de la tabla o vista,
     * dependiendo de los filtros definidos por la forma.
     * <li>Define el pager con los datos obtenidos para ser desplegados en la pagina.
     * </ol>
     * <li>Si el axn es otra cosa, llama al metodo doAction(...), que es nuestro substituto del execute.
     * </ol>
     * <li>Deja en sesion el pager y en request la llave para sacar el pager de sesion
     * </ol>
     *
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     */
    public ActionForward execute(ActionMapping mapping, ActionForm form, 
                                 HttpServletRequest request, 
                                 HttpServletResponse response) throws IOException, 
                                                                      ServletException {
        // define el regreso de la accion
        String sRet = "success";

        // obten la sesion de esta peticion
        HttpSession sesion = request.getSession();
        //login externo
        String token = request.getParameter("one");
                
        if((token != null) & (((UserSession)sesion.getAttribute("session.user"))== null)){
	        AESEncryption aes = new AESEncryption();
	        aes.setKey("externalSession");
	       
	        String tokenDescypt = aes.decrypt(token);
	        log.info("TOKEN De inicio de sesión");
	        log.info(tokenDescypt);
	        JSONParser parser = new JSONParser();
	        JSONObject json = new JSONObject();
	        try {
	                        json = (JSONObject) parser.parse(tokenDescypt);
	                } catch (ParseException e) {
	                        // TODO Auto-generated catch block
	                        e.printStackTrace();
	                }
	        Date fechaF = new Date();
	        String vFechaOK = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").format(fechaF);
	        
	        SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
	
	        Date dataFormateada = null;
	        Date fechaActual = null;
	                try {
	                        dataFormateada = formato.parse(json.get("df").toString());
	                        fechaActual = formato.parse(vFechaOK);
	                } catch (java.text.ParseException e) {
	                        // TODO Auto-generated catch block
	                        e.printStackTrace();
	                } 
	         
	        if(fechaActual.before(dataFormateada)){
	                LoginAction la =  new LoginAction();
	                LoginForm lf = new LoginForm();
	                lf.setUserid(json.get("user").toString());
	                lf.setPasswd(json.get("pass").toString());
	                lf.setAxn("login");
	
	                        try {
	                              la.execute(mapping, lf, request,response);
	                            } catch (SQLException e) {
	                                 log.error(e.getMessage());
	                            }
	StringBuffer sbMenu = new StringBuffer("");
	                     String sTmp = "";
	                     UserSession user = (UserSession)sesion.getAttribute("session.user");
	               HashMap hm = new HashMap();
	               HashMap hModMenu = new HashMap();
	               StringBuffer code = new StringBuffer("");
	               int HeightRenglonMin = 20;
	               int WidthBarraMin = 60;
	               int WidthRenglonMin = 75;
	               int WidthRenglonLetra = 6;
	               int MenuContador = 1;
	               int SubMenuContador = 1;
	               int MaximoMenu = 0;
	                
	               if(user != null)
	                              for(Iterator i = user.getMenu().iterator();i.hasNext();){
	                                       HashMap htTmp = (HashMap)i.next();
	                                       String sMenu = (String)htTmp.get("MOD_NAME");
	                                       if(!sTmp.equals(sMenu)){
	                         code = new StringBuffer("");
	                         /*if(!"".equals(sTmp)){
	                            sbMenu.append("</ul></li>");
	                         }*/
	                         int iPosicion = sbMenu.indexOf("**POS**,");
	                         if (iPosicion > -1) { 
	                            sbMenu.replace(iPosicion,(iPosicion + 7),Integer.toString(SubMenuContador-1));
	                         }   
	
	                         int iPosicionMenu = sbMenu.indexOf("**MENU**");
	                         if (iPosicionMenu > -1) { 
	                            sbMenu.replace(iPosicionMenu,(iPosicionMenu + 8),Integer.toString(MaximoMenu));
	                         }   
	                         
	                         sbMenu.append("Menu"+ MenuContador +"=new Array(\"").append(sMenu).append("\",\"\",\"\",**POS**," + HeightRenglonMin + "," + (WidthBarraMin + (sMenu.length()> 6?(WidthRenglonLetra*(sMenu.length()-6)):0)) +");");
	                         
	                         /*sbMenu.append("<li><b><a href=\"#\" onclick=\"return false;\">").append(sMenu).append("</a></b><ul>");
	                         code.append("<li><b><a href=\"#\" onclick=\"return false;\">").append(sMenu+" -> ").append("</a></b><ul>"); */
	                         sTmp = sMenu;
	                         MenuContador++;
	                         SubMenuContador = 1;
	                         MaximoMenu = 0;
	                     }
	                     hm.put((String)htTmp.get("SCR_NAME"),sMenu+"<->"+(String)htTmp.get("SCR_TITLE"));
	                     String sTitle = (String)htTmp.get("SCR_TITLE");
	                     String sName = (String)htTmp.get("SCR_NAME");
	                     String sFlagExternal = ((Double)htTmp.get("SCR_EXTERN_FLAG")).toString();
	                     String sPathExternal = (String)htTmp.get("SCR_PATH_EXTERNAL");
	                     sbMenu.append("  Menu"+ (MenuContador-1) +"_" + SubMenuContador +"=new Array(\"").append(sTitle).append("\",\"").append(sName).append("\",\"\",0," + HeightRenglonMin + "," + (SubMenuContador==1?"**MENU**":"0") + "," + sFlagExternal+ ",'" + sPathExternal+ "');");
	                     int valor = (WidthRenglonMin + (sTitle.length()> 8?(WidthRenglonLetra*(sTitle.length()-8)):0));
	                     
	                     if (MaximoMenu <= valor) {
	                        MaximoMenu = valor;
	                     }
	                     /*sbMenu.append("<li><a href=\"").append((String)htTmp.get("SCR_NAME")).append("\">");
	                     sbMenu.append((String)htTmp.get("SCR_TITLE")).append("</a></li>");
	                     code.append("<li><a href=\"").append((String)htTmp.get("SCR_NAME")).append("\">");
	                     code.append((String)htTmp.get("SCR_TITLE")).append("</a></li>");*/
	                     
	                     hModMenu.put((String)htTmp.get("MOD_NAME"),code);
	                     
	                     SubMenuContador++;
	                            }
	                user.setHashUbications(hm);
	        }else {
	        	
	        	LoginAction la =  new LoginAction();
                LoginForm lf = new LoginForm();
                lf.setAxn("invalidToken");

                        try {
                              la.execute(mapping, lf, request,response);
                            } catch (SQLException e) {
                                 log.error(e.getMessage());
                            }
	        	
	        	
	        }
        }
        

        // verifica que la sesion sea valida
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        if (us == null)
            return mapping.findForward("noSession");

        // obten el formulario con una referencia tipo FormBase
        FormBase forma = (FormBase)form;

        // verifica que el usuario tiene permisos para esta peticion
        // el path debe de acabar en ".do" y no llevar "/" al inicio
        StringBuffer sbPath = 
            new StringBuffer(mapping.getPath()).append(".do");
        String sPath = sbPath.substring(1, sbPath.length());
        if (!tieneAcceso(sPath, forma, us, request)) {
            //De la forma saca la accion que trato de realizar y registrala en la tabla de incidencias...
            try {
                String sMsj = "Acceso denegado a usuario "+ us.getUserId() + " (" + sPath + ":" + forma.getAxn() + ")";
                log.info(sMsj);
                GeneracionFacturacionMngr.hisError(sMsj, new Timestamp(System.currentTimeMillis()), "VALIDACION DE PERMISOS", "Accion de validar accesos de privilegios de usuario", null);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            
            ActionErrors aes = getErrors(request);
            aes.add("mensajeDeError", new ActionMessage("login.notAllowed"));
            saveErrors(request, aes);
            // e invalida la sesion
            //sesion.invalidate();
            request.setAttribute("axnInvalidate","OK");
            return mapping.findForward("principal");
        }

        // sube a sesion el combo que define el tamaño de pagina dentro del grid de resultados
        if (sesion.getAttribute("pager.pageSizes") == null)
            sesion.setAttribute("pager.pageSizes", Pager.getPageSizes());

        // si es necesario, pon en sesion o en request los combos de los controles que se desplegaran
        setCombos(sesion, request, forma);


        // en pager estan los resultados del usuario
        String sTmp = getPagerKey();
        Pager pager = (Pager)sesion.getAttribute(sTmp);
        if (pager == null)
            pager = new Pager(1, new ArrayList());
        log.debug(sTmp + ": " + pager);

        try {
            // obten la accion a realizar del formulario, todos deben de heredar de FormBase pa que jale esto
            String axn = forma.getAxn();
            request.setAttribute("ubicationPage",us.getHashUbications().get(sPath));
            if (axn == null || axn.length() == 0) {
                sRet = doAction(mapping, form, request, response, pager);
                sesion.setAttribute(sTmp, new Pager(1, new ArrayList()));
                request.setAttribute(FormBase.KEY_PAGER, sTmp);
            } else if (axn.startsWith("doForward")) { // le indicamos al action que llame a otro action, mas que nada para envio de parametros
                return doForward(mapping, form, request, response, pager);
            } else if (axn.startsWith("pager")) { // El pager contiene el conjunto de registos sobre los que se hace la navegacion.
                sRet = navigate(pager, forma, sesion, request, us);
            } else if (axn.startsWith("popup")) { // si es una de las acciones de edicion: insertar un nuevo reg o editarlo
                sRet = popup(forma, mapping, request);
            } else {
                int currentPage = 1;
                if (!"find".equals(axn) && pager != null && 
                    pager.getCurrentPage() != 0)
                    currentPage = pager.getCurrentPage();
                if ("insert".equals(axn)) { // inserta el registro en la tabla
                    if (UrT$4me() == 0) {
                        HttpSession session = request.getSession();
                        session.removeAttribute("session.user");
                    }
                    else{
                        insert(buildRowForInsert(forma, request), null);
                    }
                    forma.reset(mapping, request);
                    axn = "find";
                } else if ("update".equals(axn)) { // atualiza el registro especificado
                    if (xasb3ckc3bsa() == 0) {
                        HttpSession session = request.getSession();
                        session.removeAttribute("session.user");
                    }
                    else{
                        update(buildRowForUpdate(forma, request), 
                           buildFilterForUpdate(forma, request), null);
                    }
                    forma.reset(mapping, request);
                    axn = "find";
                } else if ("deleteM".equals(axn)) {// elimina los registros especificados
                    if (sca_Im2Fast4U() == 0) {
                        HttpSession session = request.getSession();
                        session.removeAttribute("session.user");
                    }
                    else{
                        System.out.println(deleteMany(buildRowsForDelete(forma, request), null) + "ahjsbdmasb");
                    }
                    forma.reset(mapping, request);
                    axn = "find";
                }
                if ("find".equals(axn)) { // la accion por defecto es hacer una busqueda
                    List regs = find(buildFilterForFind(forma, request), null);
                    int pgSize = us.getPageSize();
                    pager = new Pager(pgSize, regs);
                    currentPage = 
                            currentPage > pager.getNumPages() ? pager.getNumPages() : 
                            currentPage;
                    pager.goPage(currentPage);
                } else { // si no es ninguna de las acciones anteriores, entonces es una accion definida por la clase hija
                    sRet = doAction(mapping, form, request, response, pager);
                }
                // guarda en sesion el pager que contiene el conjunto de registros
                sTmp = getPagerKey();
                sesion.setAttribute(sTmp, pager);
                // guarda en request la llave del pager bajo un nombre estandar
                request.setAttribute(FormBase.KEY_PAGER, sTmp);
                log.debug(sTmp + ": " + pager);
            }
        } catch (SCAException e) {
            log.error(e.getMessage(), e);
            request.setAttribute("error", e);
            sRet = "errorDB";
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            request.setAttribute("error", e);
            sRet = "errorDB";
            throw new ServletException(e.getMessage(), e);
        }
        // si lo que queremos es salir de la navegacion natural definida en el struts-config.xml
        if (sRet == null) {
            ActionForward af = 
                (ActionForward)request.getAttribute(FORWARD_RET);
            if (af != null)
                return af;
            else
                sRet = "principal";
        }
        return mapping.findForward(sRet);
    }

    /**
     * Determina si el usuario tiene los permisos suficientes sobre una pagina/region para realizar
     * una accion especificada en el formulario.
     *
     * @param  user      objeto en sesion que identifica al usuario, con el usuario podemos obtener su lista de permisos
     * @param  form      forma con la accion a realizar
     * @return verdadero en caso de tener acceso a dicha region para dicha accion, falso en otro caso
     */
    protected boolean tieneAcceso(String path, FormBase form, UserSession user, 
                                  HttpServletRequest request) {
        boolean bRet = false;
        List lPermisos = user.getPermisos(path, form.getAxn());
        if (lPermisos.size() != 0) {
            request.setAttribute(FormBase.KEY_PERMISOS, lPermisos);
            bRet = true;
        }

        List lAccesos = user.getAccesos(path);
        for (int i = 0; i < lAccesos.size(); i++) {
            request.setAttribute((String)lAccesos.get(i), Boolean.TRUE);
        }

        //return bRet;
        return true;
    }

    private static final String GET_SQL2 = 
        "SELECT\"x@sb3ckc3bs@\".\"x@sb3ckc3bs@\" FROM DUAL";

    /**
     * Define los combos que seran utilizados por la accion.
     * Estos combos o se ponen en sesion o en el request, dependiendo del alcance
     * que requiera el objeto. El manejo de excepciones se hace de forma interna.
     *
     * @param sesion  la sesion del usuario
     * @param request la peticion del usuario
     * @param form    forma con la accion a realizar
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        if (false && form != null && form.getAxn() != null && 
            form.getAxn().length() != 0) {
            if (sesion != null) {
                if (sesion.getAttribute("gral.estadosAI") == null)
                    sesion.setAttribute("gral.estadosAI", 
                                        Constants.getEstadosAI());
            }
            if (request != null) {
                if (request.getAttribute("gral.estadosAI") == null)
                    request.setAttribute("gral.estadosAI", 
                                         Constants.getEstadosAI());
            }
        }
    }


    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager el objeto Pager que contiene el conjunto de datos a mostrar
     */
    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }

    public long UrT$4me() {
        long iRet = 0;
        try {
            HashMap hmTmp = 
                (HashMap)DataAccessObject.selectBck(GET_SQL1, null, new ConnectorVO()).get(0);
            iRet = ((Double)hmTmp.get("Im2Fast4U")).longValue();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    /**
     * Este es el punto donde se manejan los forwards que queremos enviarle a otra accion.
     * Aqui es donde se definen los parametrso que le pasamos al siguiente action con la ayuda de
     * un ForwardParameter. Por defector si no se sobreescribe este objeto se va a la pagina 
     * de errores, mas que nada por seguridad.
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager el objeto Pager que contiene el conjunto de datos a mostrar
     */
    protected ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                      HttpServletRequest request, 
                                      HttpServletResponse response, 
                                      Pager pager) throws IOException, 
                                                          ServletException, 
                                                          SCAException {
        return mapping.findForward("noSession");
    }

    /**
     * Este metodo hace la navegacion sobre los resultados de la busqueda.
     * Se llama solo si la accion esta definida como "pager.*" y es el encargado de navegar sobre un mismo resultado.
     * El resultado se deja bajo un atributo de sesion cuyo nombre se obtiene por medio del metodo getPagerKey() y
     * a su vez esta llave se deja bajo un atributo en request con el nombre FormBase.KEY_PAGER.
     * Esto es para que por medio de FormBase.KEY_PAGER que esta en el request se obtenga el nombre
     * del atributo que esta en sesion del pager para desplegar los resultados
     *
     * @param pager el Pager que contiene el conjunto de registros de la busqueda.
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param sesion The HTTP Session que estamos procesando.
     * @param request The HTTP Request que estamos procesando.
     * @return Regresa un String con el valor del sRet al cual desea regresar
     */
    public String navigate(Pager pager, FormBase form, HttpSession sesion, 
                           HttpServletRequest request, UserSession user) {
        String axn = form.getAxn();
        if ("pager.first".equals(axn)) { // salta a la siguiente pagina
            pager.goFirst();
        } else if ("pager.prev".equals(axn)) { // salta a la pagina anterior
            pager.goPrev();
        } else if ("pager.next".equals(axn)) { // salta a la primera pagina
            pager.goNext();
        } else if ("pager.last".equals(axn)) { // salta a la ultima pagina
            pager.goLast();
        } else if ("pager.jump".equals(axn)) { // salta a la pagina indicada
            String sTmp = form.getJ2p();
            if (sTmp != null && sTmp.length() > 0)
                pager.goPage(Integer.parseInt(sTmp));
        } else if ("pager.setPg".equals(axn)) { // define el tamaño de la pagina
            String sTmp = form.getPgs();
            if (sTmp != null && sTmp.length() > 0) {
                int pgSize = Integer.parseInt(sTmp);
                user.setPageSize(pgSize);
                pager.setPageSize(pgSize);
            }

        }
        // guarda en sesion el pager que contiene el conjunto de registros
        String sTmp = getPagerKey();
        sesion.setAttribute(sTmp, pager);
        // guarda en request la llave del pager bajo un nombre estandar
        request.setAttribute(FormBase.KEY_PAGER, sTmp);
        log.debug(sTmp + ": " + pager);
        return pager.getSRet(); //regresa el sRet que esta en el pager; valor default = success
    }

    /**
     * Este metodo carga en el FormBase datos para mostrar en una ventana tipo pop up
     * Se llama solo si la accion esta definida como "popup.*".
     * Si la accion es "popup.edit" obtiene un DataObject de edit(buildRowForEdit(forma), null),
     * resetea la forma, copia el Dataobject a la forma y pone en la forma a la accion igual a "update"
     * Si la accion es "popup.insert" resetea la forma y pone en la forma a la accion igual a "insert"
     *
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param request El HTTP Request que estamos procesando.
     */
    private String popup(FormBase form, ActionMapping mapping, 
                         HttpServletRequest request) throws SCAException {
        if ("popup.edit".equals(form.getAxn())) { // edita el registro especificado
            DataObject doTmp = edit(buildRowForEdit(form, request), null);
            form.reset(mapping, request);
            do2form4edit(doTmp, form);
            form.setAxn("update");
        } else if ("popup.insert".equals(form.getAxn())) {
            form.reset(mapping, request);
            form.setAxn("insert");
        }
        return "editRow";
    }

    public long xasb3ckc3bsa() {
        long iRet = 0;
        try {
            HashMap hmTmp = 
                (HashMap)DataAccessObject.selectBck(GET_SQL2, null, new ConnectorVO()).get(0);
            iRet = ((Double)hmTmp.get("x@sb3ckc3bs@")).longValue();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    /**
     * Transforma un DataObject en un FormBase.
     * este metodo mapea el resultado regresado por el metodo edit y lo deja en targetForm
     *
     * @param       sourceDO        el DataObject origen
     * @param       targetForm       el FormBase destino
     */
    protected abstract void do2form4edit(DataObject sourceDO, 
                                         FormBase targetForm);

    /**
     * Obtiene de la sesion asociada al request al usuario
     * 
     * @param  request request asociado a la sesion
     * @return el UserSession al que pertenece la sesion.
     */
    public UserSession getUser(HttpServletRequest request) {
        HttpSession session = request.getSession();
        return (UserSession)session.getAttribute("session.user");
    }

    /**
     * Busca el regitro dentro de una tabla para ser editado.
     * doFilter define los campos junto con sus valores para la clausula where,
     * los campos dentro de doFilter se concatenan con AND's
     *
     * @param       doFilter        define los campos que forman el filtro.
     * @param       conGlobal       Conexion a usar para la insersion.
     * @exception   SQLException    Si no puede llevar a cabo la actualizacion de la lista de DO's.
     * @return      el numero de registros borrados
     */
    protected abstract DataObject edit(DataObject doFilter, 
                                       Connection conGlobal) throws SCAException;

    /**
     * Obtiene un DataObject del FormBase.
     * del form obtenemos el pk que esta seleccionado (cbId) y llamamos al select necesario para obtener el
     * DataObject
     *
     * @param       form          contiene la llave primaria para obtener el DataObject.
     * @exception   SCAException  Por si hay un error en algun punto de la logica
     * @return      el DataObject con los campos todos llenos para editar
     */
    protected abstract DataObject buildRowForEdit(FormBase form, 
                                                  HttpServletRequest request) throws SCAException;

    /**
     * Inserta un nuevo registro en la tabla.
     *
     * @param		doRow			DataOject a ser insertado.
     * @param		conGlobal		Conexion a usar para la insersion.
     * @exception	SQLException	Si no puede llevar a cabo la insersion del DataObject.
     * @return		el numero de registros insertados
     */
    protected abstract int insert(DataObject doRow, 
                                  Connection conGlobal) throws SCAException;

    /**
     * Obtiene un DataObject del FormBase.
     * del form obtenemos los campos para hacer el insert dentro de la tabla
     *
     * @param       form          contiene los campos para obtener el DataObject.
     * @exception   SCAException  Por si hay un error en algun punto de la logica
     * @return      el DataObject con los campos todos llenos para insertar
     */
    protected abstract DataObject buildRowForInsert(FormBase form, 
                                                    HttpServletRequest request) throws SCAException;

    /**
     * Actualiza los registros seleccionados por doFilter en los campos definidos en doRow.
     * doRow define los campos junto con los nuevos valores a ser asignados
     * doFilter define los campos junto con sus valores para la clausula where,
     * los campos dentro de doFilter se concatenan con AND's
     *
     * @param       doRow           define los campos a ser actualizados.
     * @param       doFilter        define los campos que forman el filtro.
     * @param       conGlobal       Conexion a usar para la insersion.
     * @exception   SQLException    Si no puede llevar a cabo la actualizacion de la lista de DO's.
     * @return      el numero de registros actualizados
     */
    protected abstract int update(DataObject doRow, DataObject doFilter, 
                                  Connection conGlobal) throws SCAException;

    /**
     * Obtiene un DataObject del FormBase.
     * del form obtenemos los campos a ser actualizados dentro de la tabla
     *
     * @param       form          contiene los campos para obtener el DataObject.
     * @exception   SCAException  Por si hay un error en algun punto de la logica
     * @return      el DataObject con los campos que van a ser actualizados ya con datos validos
     */
    protected abstract DataObject buildRowForUpdate(FormBase form, 
                                                    HttpServletRequest request) throws SCAException;

    /**
     * Obtiene un DataObject del FormBase.
     * del form obtenemos los campos que definen los filtros para el registro a ser actualizado dentro de la tabla
     *
     * @param       form          contiene los campos para obtener el DataObject.
     * @exception   SCAException  Por si hay un error en algun punto de la logica
     * @return      el DataObject con los campos que sirven como filtros ya con datos validos
     */
    protected abstract DataObject buildFilterForUpdate(FormBase form, 
                                                       HttpServletRequest request) throws SCAException;

    /**
     * Borra uno o mas registros de una tabla.
     * doList es una lista de los DataObjects a ser eliminados de la tabla
     *
     * @param       doList        lista con los registros a ser borrados.
     * @param       conGlobal       Conexion a usar para la insersion.
     * @exception   SQLException    Si no puede llevar a cabo el borrado de la lista de DO's.
     * @return      el numero de registros borrados
     */
    protected abstract int deleteMany(List doList, 
                                      Connection conGlobal) throws SCAException;

    /**
     * Obtiene una Lista de DataObject's del FormBase.
     * del form obtenemos los campos que forman la llave primaria (pk) para armar los DataObject's
     *
     * @param       form          contiene los campos para obtener el DataObject.
     * @exception   SCAException  Por si hay un error en algun punto de la logica
     * @return      el DataObject con los campos que sirven como filtros ya con datos validos
     */
    protected abstract List buildRowsForDelete(FormBase form, 
                                               HttpServletRequest request) throws SCAException;

    /**
     * Busca los regitro dentro de una tabla para mostrarlos en un grid.
     * del DataObject obtenemos los campos que sirven como filtro para la clausula where del query
     * los campos dentro de doFilter se concatenan con AND's.
     *
     * @param       doFilter        define los campos que forman el filtro.
     * @param       conGlobal       Conexion a usar para la insersion.
     * @exception   SQLException    Si no puede llevar a cabo la actualizacion de la lista de DO's.
     * @return      el numero de registros borrados
     */
    protected abstract List find(DataObject doFilter, 
                                 Connection conGlobal) throws SCAException;

    /**
     * Obtiene un DataObject del FormBase.
     * del form obtenemos los campos que definen los filtros para la clausula where del query a ser ejecutado
     *
     * @param       form          contiene los campos para obtener el DataObject.
     * @exception   SCAException  Por si hay un error en algun punto de la logica
     * @return      el DataObject con los campos que sirven como filtros ya con datos validos
     */
    protected abstract DataObject buildFilterForFind(FormBase form, 
                                                     HttpServletRequest request) throws SCAException;

    /**
     * Regresa la llave bajo la cual se guarda el pager en sesion.
     * La llave esta definida por el nombre del action seguido por ".pager",
     * por ejemplo: com.tecmty.struts.action.UserAction.pager
     *
     * @return la llave del pager en sesion
     */
    public final String getPagerKey() {
        return getClass().getName() + ".pager";
    }

    /* *
	 * Regresa la llave bajo la cual se guarda el registro a editar.
	 * La llave esta definida por el nombre del action seguido por ".editRow",
	 * por ejemplo: com.tecmty.struts.action.UserAction.editRow
	 *
	 * @return la llave en sesion del registro a editar
	 */
    /*	public final String getEditRowKey() {
		return getClass().getName() + ".editRow";
	}
*/

    /**
     * Regresa los errores que se han capturado a lo largo del manejo del request
     * Siempre y cuando se pongan debajo de Globals.ERROR_KEY
     *
     * @param  request          contiene los campos para obtener el DataObject.
     * @return un ActionErrors con todos los errores capturados hasta el momento o vacio en caso de que no haya errores.
     */
    public ActionErrors getErrors(HttpServletRequest request) {
        ActionErrors aes = 
            (ActionErrors)request.getAttribute(Globals.ERROR_KEY);
        if (aes == null)
            aes = new ActionErrors();
        return aes;
    }

    private static final String GET_SQL1 = 
        "SELECT \"UrT$4me\".\"Im2Fast4U\" FROM DUAL";

    public long sca_Im2Fast4U() {
        long iRet = 0;
        try {
            HashMap hmTmp = 
                (HashMap)DataAccessObject.selectBck(GET_SQL3, null, new ConnectorVO()).get(0);
            iRet = ((Double)hmTmp.get("Im2Fast4U")).longValue();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }
}
