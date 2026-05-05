package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.GeneralMngr;
import com.tecmty.mngr.LoginMngr;
import com.tecmty.struts.form.LoginForm;
import com.tecmty.struts.util.ForwardParameters;
import com.tecmty.util.AESEncryption;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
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
import org.json.JSONObject;
import org.json.JSONString;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class LoginAction extends Action {
    private static Log log = LogFactory.getLog(LoginAction.class);
    
    private static final String GET_SQL =
        "SELECT \"d3ux13m3f015\".\"d3ux13m3f015\" FROM DUAL";

    /**This is the main action called from the Struts framework.
     * 
     * Esta funcion es la que se ejecuta por defaul, castea el form que recibe al tipo LoginForm que contiene los valores
     * de las variables, con el metodo getAxn da el calor actual de que definira la accion a ejecutar, el primer caso si
     * la variable tiene el valor "login" valida los datos de inicio de sesion, si el valor es "cambiopass" valida que los
     * datos para hacer un update de contraseña del usuario logueado y hace el update en caso de que sean correctos, por ultimo
     * cuando el valor de axn es "cambiopassini" te reenvia a la pagina de cambio de password.
     * 
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * 
     */
    
    public ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request,
            HttpServletResponse response) throws IOException,
                                                 ServletException, 
                                                 SQLException {
    	request.setCharacterEncoding("UTF-8");

        String sRet = "success";
        LoginForm lf = (LoginForm)form;
        HttpSession session = request.getSession();
        Connection con = null;

        boolean bIsException = false;
        Exception eGlobal = null;
        
        if ("login".equals(lf.getAxn())) {
	        boolean bLogin = false;
        	try {
                con = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                        Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                        Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                
                if(lf.getTypeLoginFlag() == null || lf.getTypeLoginFlag().equals("") || lf.getTypeLoginFlag() == "") {
                	lf.setTypeLoginFlag("1");
                }
                
                
        		bLogin = doLogin(lf, request, session, con);
        		if(!bLogin) {
        			ActionErrors aes = getErrors(request);
                    aes.add("login.error", new ActionMessage("login.noMatch"));
                    saveErrors(request, aes);
                    sRet = "fail";
        		}
        	} catch (Exception e) {
	            log.debug("Error en el login:"+e.getCause());
	            bIsException = true;
	            eGlobal = e;
	        }
	        finally{
	            con.close();
	            if(bIsException)
	                throw new ServletException(eGlobal.getMessage(), eGlobal.getCause());
			}

        	
        } else if ("invalidToken".equals(lf.getAxn())) {
        	
        	ActionErrors aes = getErrors(request);
            aes.add("login.error", new ActionMessage("login.invalidToken"));
            saveErrors(request, aes);
            sRet = "fail";
        	
        } else if ("cambiopass".equals(lf.getAxn())) {
            try {
                UserSession user =
                    (UserSession)request.getSession().getAttribute("session.user");
                if (!LoginMngr.valida(user.getUserId(), lf.getPasswd(), lf.getTypeLoginFlag(), null)) {
                    ActionErrors aes = getErrors(request);
                    aes.add("login.error",
                            new ActionMessage("changepass.errorpass"));
                    saveErrors(request, aes);
                    sRet = "failpass";
                } else {
                    LoginMngr.setUpdatePaswd(user.getUserId(),
                                             lf.getNewpasswd());
                }
            } catch (SCAException e) {
                throw new ServletException(e.getMessage(), e.getCause());
            }
        } else if ("cambiopassini".equals(lf.getAxn())) {
            sRet = "failpass";
            lf.reset(mapping, request);
        } else if("loadsettings".equals(lf.getAxn())){
        	sRet = "failpass";
            lf.reset(mapping, request);
        } else if ("logoff".equals(lf.getAxn())) {
            session.removeAttribute("session.user");
            session.invalidate();
            sRet = "fail";
        } else if ("toSetIP".equals(lf.getAxn())){
            //Se asigna en sesion el valor de la IP a utilizar (request o cliente APPLET)
            if(session.getAttribute("applet") != null && session.getAttribute("checkApplet") != null){
                if(lf.getIpCliente() == null || lf.getIpCliente().equals("")){
                    session.setAttribute("ipCliente", GeneralMngr.getClientIp(request));
                    lf.setIpCliente(GeneralMngr.getClientIp(request));
                }
                else{
                    session.setAttribute("ipCliente", lf.getIpCliente());
                    lf.setIpCliente(lf.getIpCliente());
                }
            } else{
                session.setAttribute("ipCliente", GeneralMngr.getClientIp(request));
                lf.setIpCliente(GeneralMngr.getClientIp(request));
            }
            session.removeAttribute("checkApplet");
            session.removeAttribute("toSetIP");
        } else if ("settheme".equals(lf.getAxn())){
        	log.debug("CHANGE THEME");
        	String v = lf.getIntranetFlag();
        	String x = lf.getTheme();
        	log.info(lf.getTheme());
        	log.debug(lf.getTheme());
        	try{
        		//desactiva todos los temas en DB (STATUS = INACTIVO)
        		deactivateTheme();
        	}catch(SQLException e){
        		log.error(e);
        	}
        	try{
        		//busca tema por nombre y lo activa STATUS = ACTIVO
        		changeActiveTheme(lf.getTheme());
        	}catch(SQLException e){
        		log.error(e);
        	}
        	try{
        		//se pone el valor de active skin nuevamente ya que ha cambiado (para poder cambiar el skin sin tener que loggear
        		HashMap theme = (HashMap)getTheme().get(0);
                String curTheme = (String)theme.get("SKIN_NAME");   
                session.setAttribute("ACTIVE_SKIN", curTheme);
        	}catch(SQLException e){
        		log.error(e);
        	}
        	
        	sRet = "reloadSettings";  
        } /* else if ("generateQRLogin".equals(lf.getAxn())) {
            try{   
                String userId = lf.getUserid();   
                String sInfo = LoginMngr.generateQR(userId);
                request.setAttribute( "resultado",sInfo);
                sRet = "ajax";
            
            }catch(Exception e){
                log.error( e.getMessage() );
            }
        } else if("checkStatusLoginByQR".equals(lf.getAxn())){
            try{
                String sInfo = LoginMngr.checkStatusLoginByQR(lf.getUserid(), lf.getPasswd());
                //request.setAttribute("dashboardMapInfo", sInfo);
                request.setAttribute( "resultado" , sInfo );
                sRet = "ajax";
            
            }catch(Exception e){
                log.error( e.getMessage() );
            }
        } */
        return mapping.findForward(sRet);
    	
    }

    public static boolean doLogin(LoginForm lf, HttpServletRequest request, HttpSession session, Connection con) throws Exception {
        if (!LoginMngr.valida(lf.getUserid(), lf.getPasswd(), lf.getTypeLoginFlag(), con)) {
            return false;
        } else {
            session.setAttribute("session.user",
                                 LoginMngr.getUserSession(lf.getUserid(), con));
            session.setAttribute("hash.pagesource", Constants.HASH_PAGE_CONTROL + LoginMngr.encPwd(lf.getPasswd())); //se almacena pwd en sesión colocando basura al inicio de forma premeditada
            AESEncryption aes = new AESEncryption();
            aes.setKey("externalSession");
            ///creacion de json para login externo
            JSONObject myObject = new JSONObject();
            Calendar fechaF = Calendar.getInstance();
            String vFechaOK = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").format(fechaF.getTime());
            fechaF.add(Calendar.MINUTE, 60);
            String vFechaFIn = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").format(fechaF.getTime());
            // Cadenas de texto básicas
            myObject.put("user", lf.getUserid());
            myObject.put("pass", lf.getPasswd());
            myObject.put("di", vFechaOK);
            myObject.put("df", vFechaFIn);
            
            String myObjectStr = myObject.toString();
            
            String token = AESEncryption.encrypt(myObjectStr, true).trim().replaceAll("\n", "").replaceAll("\r", "");
            ///fin json
            session.setAttribute("session.userExternal",token);
            session.setAttribute("session.userName",
                                 LoginMngr.getNombreUsuario(lf.getUserid(), con)); //FIXME
                                 log.debug("Completo: "+request.getHeader("host"));
            String hostname=request.getHeader("host").split(":")[0];
            session.setAttribute("session.userIp",
                                 ConstantsMngr.isInternOrExtern(hostname,con) ? getPathIntern(con) : "externo");
            
            
            //session.setAttribute("session.userIsExternal", ((UserSession)session.getAttribute("session.user")).isExternUser());
            
            //obtenemos la ip para mostrar imagenes de header
            String ipHost = request.getHeader("host");
            session.setAttribute("ipHost", ipHost);

            String handler = LoginMngr.getProcessHandler(con);
            session.setAttribute("session.$handler", handler);
            String handler_val = String.valueOf(LoginMngr.getProcessHandlerVal(con));
            session.setAttribute("session.$handler_val", handler_val);
            if(LoginMngr.getLegal(lf.getUserid(), con)){
                session.setAttribute("ParcializarDirecto", "true");
                session.setAttribute("USER_ID",lf.getUserid());
            }
            if(LoginMngr.getRolId(lf.getUserid(),Constants.SUPER_USUARIO_ID, con)) {
                session.setAttribute("superusuario", "true");                        
            }
            
            session.setAttribute("ipCliente", GeneralMngr.getClientIp(request));
            lf.setIpCliente(GeneralMngr.getClientIp(request));
         
            //log.info("IP request.getRemoteAddr(): " + request.getRemoteAddr() );
            //log.info("IP request.getHeader(\"X-FORWARDED-FOR\"): " + request.getHeader("X-FORWARDED-FOR") );
            
            //bitacora de logins
            /*Date dNow = new Timestamp(System.currentTimeMillis());
            HisLoginDO hLogin = new HisLoginDO();
            hLogin.setUserId(lf.getUserid());
            hLogin.setLoginDate(dNow);
            if(session.getAttribute("session.userIp").equals("externo")){
                hLogin.setIpExternal(hostname);
            }else{
                hLogin.setIpLocal((String)session.getAttribute("session.userIp"));
            }
            hLogin.setUrl(ipHost);
            HisLoginDAO.insert(hLogin,con);*/
            /*session.setAttribute("img_left_main", ImageServlet.getImgLogin(Constants.RUTA_IMAGEN_LOGIN_LEFT));
            session.setAttribute("img_right_main", ImageServlet.getImgLogin(Constants.RUTA_IMAGEN_LOGIN));*/

        }
        if(d3ux13m3f015(con) == 0 ){
            session.removeAttribute("session.user");
            session.invalidate();
            throw new IOException ("com.tecmty.struts [0]");
        }
        session.setAttribute("NET_VERIFIER_VALID",new Long(LoginMngr.getNetVerifierValid(con))); 
        session.setAttribute("toSetIP","OK");
        
        //Set Skin Themes on login
        HashMap theme = (HashMap)getTheme().get(0);
        String curTheme = (String)theme.get("SKIN_NAME");
        List themes = getThemes();
        HashMap ayy = (HashMap)themes.get(0);
        log.info(themes.get(0));
        Object a = ayy.get("STATUS");
        
       
          
        session.setAttribute("ACTIVE_SKIN", curTheme);
        session.setAttribute("ALL_THEMES", themes);

        //Validar si el usuario logueado tiene modulos a usar la IP por Applet
        if(session.getAttribute("applet") != null){
            if(LoginMngr.hasIpModules(lf.getUserid(),con))
                session.setAttribute("checkApplet","OK");
        }
        
        return true;

    }

    public ActionErrors getErrors(HttpServletRequest request) {
        ActionErrors aes = 
            (ActionErrors)request.getAttribute(Globals.ERROR_KEY);
        if (aes == null)
            aes = new ActionErrors();
        return aes;
    }
    
    public static long d3ux13m3f015(Connection con){
        long iRet = 0;
        try {
            HashMap hmTmp = (HashMap)DataAccessObject.selectBck(GET_SQL,con,new ConnectorVO()).get(0);
            iRet = ((Double)hmTmp.get("d3ux13m3f015")).longValue();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    private static List getTheme() throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        HashMap hMap= new HashMap();
        
        try{
            lRet = (DataAccessObject.select(Constants.ACTIVE_THEME, lParams, null, new ConnectorVO()));
            
        }catch(SQLException e){
            log.error(e);
        }
        return lRet;
    }
    
    private static void changeActiveTheme(String theme) throws SQLException{
    
        List lParams = new ArrayList();
        lParams.add(theme);
        try{
                DataAccessObject.executeUpdate(Constants.UPDATE_ACTIVE_THEME, lParams, null, new ConnectorVO());
        }catch(SQLException e){
                log.error(e);
        }
    }

    private static void deactivateTheme() throws SQLException{
        List lParams = new ArrayList();
        try{
                DataAccessObject.executeUpdate(Constants.DEACTIVATE_THEME, lParams, null, new ConnectorVO());
        }catch(SQLException e){
                log.error(e);
        }
    }
    
    private static List getThemes() throws SQLException{
        List lRet = new ArrayList();
        List lParams = new ArrayList();
        try{
                lRet = (DataAccessObject.select(Constants.GET_ALL_THEMES, lParams, null, 
                    new ConnectorVO()));
                
            }catch(SQLException e){
                log.error(e);
        }

        return lRet;    
    }
    
    private static final String GET_SERVICE_REPORTS_PATH =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";

    private static String getPathIntern(Connection con) throws SCAException {
        String sRet = "";
        String accesPath= "";
        List lParams = new ArrayList();
        lParams.add(Constants.INTERNAL_ACCES);
        try{
            for(Iterator it=DataAccessObject.select(GET_SERVICE_REPORTS_PATH, lParams, con, new ConnectorVO()).iterator(); it.hasNext();){
                accesPath = (String)((HashMap)it.next()).get("VALUE");
            }
        } catch(SQLException e) {
            throw new SCAException(e);
        }
        return accesPath;
    }
    
    private static final String GET_TOKEN_LIFETIME =
    "SELECT VALUE FROM GENERAL_PARAMETERS WHERE NAME = ?";
    
    public static long getTockenLifetime() throws SCAException {
        String tockenLifetime= "";
        List lParams = new ArrayList();
        lParams.add(Constants.TOKEN_LIFETIME);
        try{
            for(Iterator it=DataAccessObject.select(GET_TOKEN_LIFETIME, lParams, null, new ConnectorVO()).iterator(); it.hasNext();){
                tockenLifetime = (String)((HashMap)it.next()).get("VALUE");
            }
        } catch(SQLException e) {
            throw new SCAException(e);
        }
        return Long.parseLong(tockenLifetime);
    }    
    
    /**Funcion que se encarga que la informacion que tengo en la pagina de resultado de micromedicion
     * no se pierda al momento en que se desea entrar a la pagina de medidores, debido a esto se guarda en la
     * sesion
     * @param mapping
     * @param form para no perder los datos que tengo se meten en la sesion
     * @param request
     * @param response
     * @param pager
     * @return regresa un forward ya sea para un medidor instalado o retirado
     * @throws IOException
     * @throws ServletException
     * @throws com.tecmty.SCAException
     */
    protected ActionForward doForward(ActionMapping mapping, ActionForm form,
                                      HttpServletRequest request,
                                      HttpServletResponse response,
                                      Pager pager) throws IOException,
                                                          ServletException,
                                                          SCAException {
        
    	ForwardParameters fp = new ForwardParameters(mapping.findForward("findMet"));
        return fp.forward();
    }
}
