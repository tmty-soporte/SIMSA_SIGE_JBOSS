package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountStatusDO;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.CatPayTypeDO;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.CatPaymentStoresDO;
import com.tecmty.db.bean.HisTicketDO;
import com.tecmty.db.bean.HisTicketVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.CatPayTypeDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.FacturacionVO;
import com.tecmty.db.bean.HisErrorDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PaymentsOuterDO;
import com.tecmty.db.bean.PaysVO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.AccountStatusDAO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CatBanksDAO;
import com.tecmty.db.dao.CatPayTypeDAO;
import com.tecmty.db.dao.CatPaymentStoresDAO;
import com.tecmty.db.dao.HisErrorDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.mngr.MovementsMngr;
import com.tecmty.mngr.RezagoMngr;
import com.tecmty.mngr.ServiciosMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.CobrosForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import java.text.SimpleDateFormat;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class CobrosAction extends ActionBase {
    private static Log log = LogFactory.getLog(CobrosAction.class);
    public static String sStep = "";

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * doForward.printTicket : Acción que lleva a cabo la impresión o reimpresion de un ticket.
     * doForward.printTicketMultiple
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginación de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepción en caso de un error en la lógica
     * @throws ServletException lanza excepción en caso de un error en la lógica
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       ServletException, 
                                                       SCAException {
        FormBase forma = (FormBase)form;
        CobrosForm formaCobros = (CobrosForm)forma;
        UserSession user = getUser(request);
        HttpSession sesion = request.getSession();
        ActionForward afRet = null;
        if ("doForward.printTicket".equals(forma.getAxn())) {
            long rdtId = 0;
            try {
                if (formaCobros.getPayMasterId() == null || 
                    "".equals(formaCobros.getPayMasterId()) || 
                    "null".equals(formaCobros.getPayMasterId())) {
                    HisTicketDO doTicket = 
                        (HisTicketDO)sesion.getAttribute("ticket");
                    formaCobros.setPayMasterId(String.valueOf(doTicket.getPaymentMasterId()));
                }
                /*
                HisTicketDO doTicket = null;
                if((doTicket = (HisTicketDO)sesion.getAttribute("ticket"))!=null){
                    formaCobros.setPayMasterId(String.valueOf(doTicket.getPaymentMasterId()));
                }*/
                List lTickets = new ArrayList();
                lTickets.add(formaCobros.getPayMasterId());
                rdtId = 
                        AplicaPagosMngr.insertForTicket(user.getUserId(), lTickets);
                //Cambio para la impresión automática
                ReportCaller rc = 
                    new ReportCaller("REP11_RECIBO_VENT.rdf", "CACHE", 
                                     "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        if ("doForward.printTicketMultiple".equals(forma.getAxn())) {
            long rdtId = 0;
            try {
                rdtId = 
                        AplicaPagosMngr.insertForTicket(user.getUserId(), (List)sesion.getAttribute("ticketsPagosMasivos"));
                ReportCaller rc = 
                    new ReportCaller("REP11_RECIBO_VENT.rdf", "CACHE", 
                                     "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        return afRet;
    }

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * ""                   :   Valor inicial del axn, muestra la pantalla para abrir una Caja. Si esta cerrada permite 
     *                          abrir la caja, de lo contrario asigna directamente al axn "viewCashDeskEmpty" y se 
     *                          visualiza una Caja Vacía. Si la caja se encuentra abierta en un equipo distinto a donde 
     *                          se esta requiriendo la apertura, despliga mensaje para que acuda a cerrar la caja al 
     *                          equipo correspondiente.
     * openCashDesk         :   Se lleva a cabo la apertura de la caja y se registra en la tabla Histórica de Cajas
     * viewCashDeskEmpty    :   Se construye la Vista Vacía para mostrar en la pantalla de cobros    
     * currentView          :   Ingresa un atributo al Request que será usado a la pantalla de cobros para indicar que
     *                          se mostrarán los saldos al dia de la consulta, y no a la ultima Facturación.
     * calculatorView       :   Despliega PopUp en la pantalla para hacer el cálculo total en caso de que la Cajera 
     *                          requiera saber el total a pagar de 2 o más facturas (sólo es informativo).
     * multiplePaymentsView :   Lleva a cabo la carga en pantalla de las cuentas que serán pagadas de manera múltiple.
     * doMultiplePayments   :   LLeva a cabo el registro de los pagos hechos a las "n" cuetnas pagadas de forma múltiple
     * findAccountToAclara  :   Busca una cuenta según el número ingresado, y remueve de la sesion el atributo que 
     *                          indica que llegó a aclaraciones por medio la pagina de cobros
     * findAccount          :   Busca una cuenta según el número ingresado
     * findFolioToAclara    :   Busca un folio según el número ingresado, y remueve de la sesion el atributo que indica
     *                          que llegó a aclaraciones por medio la pagina de cobros
     * findFolio            :   Busca un folio según el número ingresado  
     * Paying               :   Ingresa un atributo al Request que será usado a la pantalla de cobros para indicar los 
     *                          datos de la Cajera        
     * registrarPago        :   Se lleva a cabo el registro en la Base de Datos de todos los Pagos, Detalles de Pago, y 
     *                          actualizaciones de Movimientos EMPRESA. Lleva a cabo toda la lógica y operaciones a 
     *                          procesar.
     * registrarPagoFolio   :   Se lleva a cabo el registro en la Base de Datos de todos los Pagos, Detalles de Pago, y 
     *                          actualizaciones de Movimientos Limpieza. Lleva a cabo toda la lógica y operaciones a 
     *                          procesar.
     * toCloseCashDesk      :   Intenta cerrar una caja, si está abierta la cierra. En caso de que se encuentre cerrada
     *                          en un equipo distinto a donde se está intentando realizar la acción no se permite 
     *                          cerrar, muestra mensaje de en que localización y en que equipo se encuentra cerrado.
     * payType              :   Despliega PopUp en la pantalla para indicar como desea pagar el cliente a la Cajera, 
     *                          cantidad, si es que genero un cambio (diferencia a favor del cliente), si se sigue adeudando
     *                          saldo o si es que se ingresó una cantidad ABONO.
     * toRePrint            :   Manda a reimprimir un ticket.
     * 
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @param request El HTTP Request que estamos procesando.
     * @param response La HTTP Response que estamos procesando.
     * @param pager La paginación de los datos obtenidos que en un momento se vallan a imprimir
     * @return Regresa una cadena que sera el Fordward del Strut
     * @throws IOException lanza excepción en caso de un error en la lógica
     * @throws ServletException lanza excepción en caso de un error en la lógica
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        UsersVO voUser = new UsersVO();
        UserSession user = getUser(request);
        voUser.setUserId(user.getUserId());
        FormBase forma = (FormBase)form;
        CobrosForm formaCobros = (CobrosForm)forma;
        Date dNow = new Timestamp(System.currentTimeMillis());
        HttpSession sesion = request.getSession();
        boolean bError = false;
        boolean bFolError = false;
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        boolean registrarApertura = true;
        boolean quitAccPM = false;
        ActionErrors aes = getErrors(request);
        try {
            Connection conBusq = null;
            try {
                conBusq = 
                        DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                               Constants.DO_SCHEMA, 
                                                               Constants.PASSWORD, 
                                                               Constants.DATASOURCE_NAME, 
                                                               Constants.DATA_SOURCE_CONNECTION, 
                                                               Constants.DRIVER);
                //Busca el Numero de cajero según el usuario que esta intentando entrar en Cobros
                //Si no existe manda a pagina de error (usuario no tiene caja asignada)
                if ((voUser = (UsersVO)PaysDAO.getUserCashier((UsersVO)voUser, conBusq)) == null) {
                    aes.add("mensajeDeError", new ActionMessage("login.noCaja"));
                    forma.setAxn("VACIO");
                    sRet = "toIndex";
                }
                //Si el usuario tiene caja, busca su localizacion segú su IP, en caso de que no exista manda a pagina de 
                //error, si existe lo asigana.
                else {
                    PayLocalizationsDO doPAYLOC = 
                        (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp,
                                                                                 conBusq);
                    if (doPAYLOC.getPaylocId() == 0) {
                        aes.add("mensajeDeError", 
                                new ActionMessage("login.noLocalization"));
                        forma.setAxn("VACIO");
                        sRet = "toIndex";
                    } else {
                        voUser.setHcdskDate(dNow);
                        voUser.setPaylocId(doPAYLOC.getPaylocId());
                    }
                }
            } catch (Exception e) {
                if (conBusq != null)
                    conBusq.close();
                throw new SCAException(e);
            } finally {
                if (conBusq != null)
                    conBusq.close();
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        //Empiezan los AXN´s
        if (forma.getAxn() == 
            null) { //Pagina Principal de la pantalla de COBROS
            /* Se deshabilito el Open Cash
            try {
                //Si el usuario tiene caja abierta, lo deja pasar.
                if (VentanillasMngr.getCajaAbierta(voUser.getCdskId(), 
                                                   request.getRemoteAddr()) != 
                    0L) {
                    forma.setAxn("openCashDesk");
                    registrarApertura = false;
                }
                //Si la caja esta abierta en otro equipo manda a pagina de error
                else if (VentanillasMngr.getCajaAbiertaOtroEquipo(voUser.getCdskId(), 
                                                                  request.getRemoteAddr()) != 
                         0L) {
                    List lTmp = 
                        VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                    aes.add("mensajeDeError", 
                            new ActionMessage("cobros.cajaAbierta.error", 
                                            lTmp.get(0), lTmp.get(1), 
                                            lTmp.get(2)));
                    sRet = "toIndex";
                }
                //Si tiene un corte por revisar manda a pagina de error
                else if (VentanillasMngr.getCajaPorRevisar(voUser.getCdskId(), 
                                                           request.getRemoteAddr()) != 
                         0L) {
                    List lTmp = 
                        VentanillasMngr.getDescripcionPorRevisar(voUser.getCdskId());
                    aes.add("mensajeDeError", 
                            new ActionMessage("cobros.cajaPorRevisar.error", 
                                            lTmp.get(0), lTmp.get(1), 
                                            lTmp.get(2)));
                    sRet = "toIndex";
                }
                //Si el AXN en NULL significa que la caja esta cerrada, manda a "abrir caja"
                if (forma.getAxn() == null) {
                    PayLocalizationsDO doPAYLOC = 
                        (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                    voUser.setPaylocDescription(doPAYLOC.getPaylocDescription());
                    request.setAttribute("aperturaCaja", voUser);
                    //La siguiente linea es de prueba para validar 2 intentos de apertura de caja a la vez
                    //sesion.setAttribute("cashDeskInfo", (Object)VentanillasMngr.getLastHisCashDeskInfo(voUser.getCdskId()));
                    registrarApertura = true;
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            //En caso de que la caja este abierta o cerrada manda a pagina de cobros a la acción correspondiente
            if ("success".equals(sRet))
                sRet = "openCashDesk";
            */
            setViewEmpty(form, request, sesion, voUser, "cuenta");
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : '' --- " + forma.getAxn());
        if ("openCashDesk".equals(forma.getAxn())) {
            sRet = "success";
            //Solo registrara la apertura cuando la caja no halla sido abierta.
            if (registrarApertura) {
                try { /* Las siguientes lines es de prueba para validar 2 intentos de apertura de caja a la vez
                    try {
                        String sTmp = String.valueOf(System.currentTimeMillis());
                        long millies = 0;
                        for(int i = 0; i < sTmp.length() ; i++){
                            millies += Long.parseLong( String.valueOf( sTmp.charAt(i) ) );
                        }
                        millies *= millies;
                        millies *= 2;
                        Thread.sleep(millies);
                        log.debug("<<< Tiempo Espera : " + millies);
                    } catch (InterruptedException e) {
                        throw new SQLException ("dobleInsercion");
                    }*/
                    //HashMap hmTmp = null;
                    //Si la caja esta abierta manda a pagina de error
                    if (VentanillasMngr.getCajaAbierta(voUser.getCdskId(), 
                                                       request.getRemoteAddr()) != 
                        0L) {
                        List lTmp = 
                            VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                        aes.add("mensajeDeError", 
                                new ActionMessage("login.cajaAbierta", 
                                                lTmp.get(0), lTmp.get(1), 
                                                lTmp.get(2)));
                        sRet = "toIndex";
                    }
                    //Si la caja esta abierta en otro equipo manda a pagina de error
                    else if (VentanillasMngr.getCajaAbiertaOtroEquipo(voUser.getCdskId(), 
                                                                      request.getRemoteAddr()) != 
                             0L) {
                        List lTmp = 
                            VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                        aes.add("mensajeDeError", 
                                new ActionMessage("cobros.cajaAbierta.error", 
                                                lTmp.get(0), lTmp.get(1), 
                                                lTmp.get(2)));
                        sRet = "toIndex";
                    }
                    //Si tiene un corte por revisar manda a pagina de error
                    else if (VentanillasMngr.getCajaPorRevisar(voUser.getCdskId(), 
                                                               request.getRemoteAddr()) != 
                             0L) {
                        List lTmp = 
                            VentanillasMngr.getDescripcionPorRevisar(voUser.getCdskId());
                        aes.add("mensajeDeError", 
                                new ActionMessage("cobros.cajaPorRevisar.error", 
                                                lTmp.get(0), lTmp.get(1), 
                                                lTmp.get(2)));
                        sRet = "toIndex";
                    }
                    //Si la caja no esta abierta ni tiene corte por revisar, registra la apertura
                    else {
                        PayLocalizationsDO doPAYLOC = 
                            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                        voUser.setPaylocDescription(doPAYLOC.getPaylocDescription());
                        voUser.setHcdskAmount(Double.parseDouble(((CobrosForm)forma).getMontoInicial()));
                        voUser.setIpAddr(request.getRemoteAddr());
                        VentanillasMngr.RegistroHISCASHDESK("abrirCaja", 
                                                            voUser, doPAYLOC, 
                                                            null);
                    }
                } catch (SQLException e) {
                    throw new SCAException(e);
                } /*
                PayLocalizationsDO doPAYLOC =
                    (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr());
                voUser.setPaylocDescription(doPAYLOC.getPaylocDescription());
                voUser.setHcdskAmount(Double.parseDouble(((CobrosForm)forma).getMontoInicial()));
                voUser.setIpAddr(request.getRemoteAddr());
                VentanillasMngr.RegistroHISCASHDESK("abrirCaja", voUser, doPAYLOC, null);*/
            }
            setViewEmpty(form, request, sesion, voUser, "cuenta");
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : openCashDesk --- " + forma.getAxn());
        if ("viewCashDeskEmpty".equals(forma.getAxn())) {
            setViewEmpty(form, request, sesion, voUser, 
                         formaCobros.getTipoCobro());
            if ("true".equals(formaCobros.getImprimiendoTicket())) {
                formaCobros.setImprimiendoTicket("");
                forma.setAxn("");
            }
            sRet = "success";
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : viewCashDeskEmpty --- " + forma.getAxn());
        if ("currentView".equals(forma.getAxn())) {
            request.setAttribute("currentView", "OK");
            forma.setAxn("findAccount");
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : currentView --- " + forma.getAxn());
        if ("calculatorView".equals(forma.getAxn())) {
            formaCobros.setAccId(formaCobros.getAccId4suma());
            DataObject doTmp = null;
            if (!"".equals(formaCobros.getAccId4suma())) {
                try {
                    //Busca la cuenta
                    doTmp = findCuenta(buildFilterForFindCuenta(forma), null);
                    if (doTmp != null) {
                        doTmp = Calculo((PaysVO)doTmp, form);
                        PaysVO voPay = new PaysVO();
                        voPay.setAccId(((PaysVO)doTmp).getAccId());
                        voPay.setTotalEmpresa(((PaysVO)doTmp).getTotalEmpresa());
                        //voPay.setTotalLimpieza(((PaysVO)doTmp).getTotalLimpieza());
                        voPay.setTotal(((PaysVO)doTmp).getTotal());
                        //Si la lista de Sumas no esta vacia, agrega el dato a la lista
                        if (formaCobros.getSumaCuentas() != null) {
                            //formaCobros.getSumaCuentas().add(voPay);
                            formaCobros.getSumaCuentas().add(0, voPay);
                        }
                        //Si esta vacia, asigna el valor de otra lista
                        else {
                            List lTmp = new ArrayList();
                            lTmp.add(voPay);
                            formaCobros.setSumaCuentas(lTmp);
                        }
                    }

                } catch (SCAException e) {
                    throw new SCAException(e);
                }
            }
            if ("true".equals(formaCobros.getSumaReset())) {
                //Resetea la lista de Sumas
                formaCobros.setSumaReset("false");
                formaCobros.setSumaCuentasReset();
            } else if (formaCobros.getSumaCuentas() != null) {
                //double tempresa = 0, tlimpieza = 0, total = 0;
                double tempresa = 0, total = 0;
                //Lleva a cabo la suma de los valores almacenados en la Lista de Sumas
                for (Iterator i = formaCobros.getSumaCuentas().iterator(); 
                     i.hasNext(); ) {
                    PaysVO voTmp = (PaysVO)i.next();
                    tempresa += voTmp.getTotalEmpresa();
                    //tlimpieza += voTmp.getTotalLimpieza();
                    total += voTmp.getTotal();
                }
                //Almacena los valores y los agrega como atributo al Request
                PaysVO voTmp = new PaysVO();
                voTmp.setTotalEmpresa(tempresa);
                //voTmp.setTotalLimpieza(tlimpieza);
                voTmp.setTotal(total);
                request.setAttribute("sumaTOTAL", voTmp);
                request.setAttribute("sumaCuentas", 
                                     (Object)formaCobros.getSumaCuentas());
            }
            formaCobros.setAccId4suma("");
            sRet = "calculatorAccount";
        }
        if ("quitAccountPM".equals(forma.getAxn())) {
            formaCobros.quitAccSumaCuentas(Long.parseLong(formaCobros.getAccId4suma()));
            forma.setAxn("multiplePaymentsView");
            quitAccPM = true;
            formaCobros.setAccId4suma("");
        }
        if ("multiplePaymentsView".equals(forma.getAxn())) {
            String fecha = Constants.DATE_FORMAT.format(dNow);
                formaCobros.setFecha(fecha);
            formaCobros.setAccId(formaCobros.getAccId4suma());
            DataObject doTmp = null;
            if ((!"true".equals(formaCobros.getSumaReset()) && !quitAccPM) || 
                (!"".equals(formaCobros.getAccId4suma()) && 
                 !"null".equals(formaCobros.getAccId4suma()) && 
                 formaCobros.getAccId4suma() != null)) {
                try {
                    if (formaCobros.getSumaCuentas() == null || 
                        formaCobros.getSumaCuentas().size() < 1 || 
                        AplicaPagosMngr.validaCuentaPagoMultiple(formaCobros.getSumaCuentas(), 
                                                                 formaCobros.getAccId())) {
                        //Busca la cuenta
                        doTmp = 
                                findCuentaPM(buildFilterForFindCuenta(forma), null);
                    }
                    if (doTmp != null) {
                        doTmp = Calculo((PaysVO)doTmp, form);
                        PaysVO voPay = new PaysVO();
                        voPay.setAccId(((PaysVO)doTmp).getAccId());
                        voPay.setTotalEmpresa(((PaysVO)doTmp).getTotalEmpresa());
                        //voPay.setTotalLimpieza(((PaysVO)doTmp).getTotalLimpieza());
                        voPay.setTotal(((PaysVO)doTmp).getTotal());
                        voPay.setClnId(((PaysVO)doTmp).getClnId());
                        voPay.setPeriodBegin(((PaysVO)doTmp).getPeriodBegin());
                        voPay.setPeriodEnd(((PaysVO)doTmp).getPeriodEnd());
                        voPay.setInLegal(((PaysVO)doTmp).getInLegal());
                        voPay.setCactId(((PaysVO)doTmp).getCactId());
                        voPay.setLdeptId(((PaysVO)doTmp).getLdeptId());
                        voPay.setComments(((PaysVO)doTmp).getComments());
                        voPay.setDiasGracia(((PaysVO)doTmp).getDiasGracia());
                        voPay.setClienteName(((PaysVO)doTmp).getClienteName());
                        voPay.setClienteDireccion(((PaysVO)doTmp).getClienteDireccion());
                        voPay.setPipeStatus(((PaysVO)doTmp).getPipeStatus());
                        //Si la lista de Sumas no esta vacia, agrega el dato a la lista
                        if (formaCobros.getSumaCuentas() != null) {
                            //formaCobros.getSumaCuentas().add(voPay);
                            //Agrega la nueva cuenta al principio de la lista.
                            formaCobros.getSumaCuentas().add(0, voPay);
                        }
                        //Si esta vacia, asigna el valor de otra lista
                        else {
                            List lTmp = new ArrayList();
                            lTmp.add(voPay);
                            formaCobros.setSumaCuentas(lTmp);
                        }
                    }

                } catch (SCAException e) {
                    throw new SCAException(e);
                }
            }
            if ("true".equals(formaCobros.getSumaReset())) {
                //Resetea la lista de Sumas
                formaCobros.setSumaReset("false");
                formaCobros.setSumaCuentasReset();
                formaCobros.setSumaTOTAL("");
                sesion.removeAttribute("inicioPagoMultiple");
            } else if (formaCobros.getSumaCuentas() != null) {
                sesion.setAttribute("inicioPagoMultiple", "OK");
                //double tempresa = 0, tlimpieza = 0, total = 0;
                 double tempresa = 0, total = 0;
                //Lleva a cabo la suma de los valores almacenados en la Lista de Sumas
                for (Iterator i = formaCobros.getSumaCuentas().iterator(); 
                     i.hasNext(); ) {
                    PaysVO voTmp = (PaysVO)i.next();
                    tempresa += voTmp.getTotalEmpresa();
                    //tlimpieza += voTmp.getTotalLimpieza();
                    total += voTmp.getTotal();
                }
                //Almacena los valores y los agrega como atributo al Request
                PaysVO voTmp = new PaysVO();
                voTmp.setTotalEmpresa(tempresa);
                //voTmp.setTotalLimpieza(tlimpieza);
                voTmp.setTotal(total);
                request.setAttribute("sumaTOTAL", voTmp);
                request.setAttribute("sumaCuentas", 
                                     (Object)formaCobros.getSumaCuentas());
                formaCobros.setSumaTOTAL(String.valueOf(voTmp.getTotal()));
            }
            formaCobros.setAccId4suma("");
            sRet = "multiplePayments";
        }
        if ("doMultiplePayments".equals(forma.getAxn())) {
            
            if (sesion.getAttribute("inicioPagoMultiple") != null) {
                try {
                
                    Connection con;
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    try {
                        PaysDO pay = new PaysDO();
                        pay.setPayDate(Constants.DATE_FORMAT.parse(formaCobros.getFecha()));
                        List lPays = new ArrayList();
                        //List lPays2 = new ArrayList();
                        List lAccounts = new ArrayList();
                        List lMovsEMPRESA = new ArrayList();
                        //List lMovsLimpieza = new ArrayList();
                        //String sTicketsIds = "";
                        List lTicketsIds = new ArrayList();
                        //Crea los Pagos Multiples
                        getValues(formaCobros, lAccounts, lPays, 
                                  voUser, request, dNow);
                        //Obtiene los Movimientos EMPRESA de todas las cuentas a pagar
                        lMovsEMPRESA = 
                                AplicaPagosMngr.findMovements(lAccounts, Constants.SISTEMA_EMPRESA, 
                                                              con);
                        //Obtiene los Movimientos Limpieza de todas las cuentas a pagar
                        /*
                        lMovsLimpieza = 
                                AplicaPagosMngr.findMovements(lAccounts, 
                                                              Constants.SISTEMA_LIMPIEZA, 
                                                              con);
                        */
                         double due=findMinAdeudo();
                        //Itera lista de Cuentas que recibirán pagos
                        for (Iterator it = lAccounts.iterator(); it.hasNext(); 
                        ) {
                            List lPayAcc = new ArrayList();
                            List lPayDetAcc = new ArrayList();
                            List lMovAcc = new ArrayList();
                            //List lMov2Acc = new ArrayList();
                            //List lPay2Acc = new ArrayList();
                            //List applyDiscounts = new ArrayList();
                            long cuenta = ((Long)it.next()).longValue();
                            //Copia el pago del sistema EMPRESA de la cuenta en turno
                            for (int i = 0; i < lPays.size(); i++) {
                                if (((PaysDO)lPays.get(i)).getAccId() == cuenta){
                                    lPayAcc.add(lPays.get(i));
                                    //FIXME Se obtiene la fecha y hora que se usará en la iteración
                                    pay.setPayDate( ((PaysDO)lPays.get(i)).getPayDate() );
                                    log.debug("Fecha: " + Constants.REPORTS_FORMAT.format(pay.getPayDate()));
                                }
                                    
                            }
                            //Copia el pago del sistema Limpieza de la cuenta en turno
                            /*
                            for (int i = 0; i < lPays2.size(); i++) {
                                if (i < lPays2.size() && 
                                    ((Payments2DO)lPays2.get(i)).getAccId() == 
                                    cuenta)
                                    lPay2Acc.add(lPays2.get(i));
                            }
                            */
                            //Si no hay pagos para esta cuenta, continua con el siguiente valor del for
                            if(lPayAcc.size() == 0)
                                continue;
                            long payment_master_id = 
                                AplicaPagosMngr.getSecuenciaPagMaster(con);
                            //Se concatenan los ids de Tickets a insertar para su impresión posterior
                            /*sTicketsIds += String.valueOf(payment_master_id);
                            if (it.hasNext())
                                sTicketsIds += ",";*/
                            lTicketsIds.add(String.valueOf(payment_master_id));
                            double pagoRecibido = 0;
                            double amountRecargo = 0;
                            //En caso de que exista un pago para el sistema EMPRESA de la cuenta en turno, copia los 
                            //Movimientos EMPRESA a saldar de dicha cuenta y realiza los pagos.
                            if (lPayAcc.size() > 0) {
                                for (int i = 0; i < lMovsEMPRESA.size(); i++) {
                                    if (((MovementsDO)lMovsEMPRESA.get(i)).getAccId() == 
                                        cuenta)
                                        lMovAcc.add(lMovsEMPRESA.get(i));
                                }
                                pagoRecibido += 
                                        ((PaysDO)lPayAcc.get(0)).getPayAmount();
                                amountRecargo += 
                                        ((PaysDO)lPayAcc.get(0)).getPayAmount();
                                AplicaPagosMngr.SaldarEMPRESA(lMovAcc, 
                                                            String.valueOf(cuenta), 
                                                            voUser, con,pay.getPayDate());
                                AplicaPagosMngr.SaldarEMPRESA(lPayAcc, 
                                                            lPayDetAcc, 
                                                            lMovAcc, voUser 
                                                            ,pay.getPayDate());
                                insertarPagosEMPRESA(payment_master_id, lPayAcc, 
                                                   lPayDetAcc, lMovAcc, con);
                            }
                            //En caso de que exista un pago para el sistema Limpieza de la cuenta en turno, copia los 
                            //Movimientos Limpieza a saldar de dicha cuenta y realiza los pagos.
                            /*
                            if (lPay2Acc.size() > 0) {
                                for (int i = 0; i < lMovsLimpieza.size(); 
                                     i++) {
                                    if (((MovementsDO)lMovsLimpieza.get(i)).getAccId() == 
                                        cuenta)
                                        lMov2Acc.add(lMovsLimpieza.get(i));
                                }
                                pagoRecibido += 
                                        ((Payments2DO)lPay2Acc.get(0)).getPaymentAmount();
                                AplicaPagosMngr.SaldarLimpieza(lMov2Acc, 
                                                               String.valueOf(cuenta), 
                                                               voUser, con);
                                AplicaPagosMngr.SaldarLimpieza(lPay2Acc, 
                                                               lMov2Acc, 
                                                               voUser, dNow);
                                insertarPagosLimpieza(payment_master_id, 
                                                      lPay2Acc, lMov2Acc, con);
                            }
                            */
                            //Valida que exista por lo menos un pago para EMPRESA o para Limpieza
                            //if (lPayAcc.size() < 1 && lPay2Acc.size() < 1) {
                            if (lPayAcc.size() < 1 ) {
                                log.debug("Error al generar pagos de la cuenta: " + 
                                          cuenta);
                                throw new Exception("Error al generar los pagos");
                            }
                            /*
                            //Valida existencia de Descuentos a Aplicar
                            if(applyDiscounts.size() > 0){
                                if( DiscountsMngr.applyDiscountsVentanillas(applyDiscounts, dNow, con))
                                    log.debug("Descuento Aplicado a la cuenta");
                            }*/
                            PaysVO voTmpPays = null;
                            //Busca en la lista de cuentas a pagar la cuenta en turno para obtener sus datos
                            for (Iterator i =  formaCobros.getSumaCuentas().iterator(); i.hasNext(); ) {
                                PaysVO voTmp = (PaysVO)i.next();
                                if (voTmp.getAccId() == cuenta) {
                                    voTmpPays = voTmp;
                                    sesion.setAttribute("datosCliente", 
                                                        (DataObject)voTmp);
                                }
                            }
                            //Setea valores para insertar el Ticket
                            formaCobros.setAccId(String.valueOf(cuenta));
                            formaCobros.setTotalPagar(String.valueOf(pagoRecibido));
                            formaCobros.setAmount(String.valueOf(pagoRecibido));
                            formaCobros.setMontoTotal(String.valueOf(pagoRecibido));
                            formaCobros.setClnId(String.valueOf(voTmpPays.getClnId()));
                            //Asigna cantidad de pago según sea el caso
                            formaCobros.setEfectivo("");
                            formaCobros.setCheque("");
                            formaCobros.setTarjeta("");
                            if ("efectivo".equals(request.getParameter("tipoPagoMultiple"))) {
                                formaCobros.setEfectivo(String.valueOf(pagoRecibido));
                            } else if ("tarjeta".equals(request.getParameter("tipoPagoMultiple"))) {
                                formaCobros.setCheque(String.valueOf(pagoRecibido));
                            } else if ("cheque".equals(request.getParameter("tipoPagoMultiple"))) {
                                formaCobros.setTarjeta(String.valueOf(pagoRecibido));
                            }
                            insertarTicketPago(payment_master_id, formaCobros, 
                                               voUser,pay.getPayDate(), "cuenta", sesion, 
                                               con);
                            if ("YES".equals(voTmpPays.getInLegal()))
                                VentanillasMngr.accountInLegal(voTmpPays, 
                                                               voUser.getUserId(), 
                                                               con);
                        
                        long diasGracia = 0;
                        diasGracia = AplicaPagosMngr.getDiasGracia(voTmpPays.getAccId(),pay.getPayDate());
                        //   log.debug("DIASGRACIA "+diasGracia );
                        if (diasGracia < 0 && amountRecargo > 0) {
                            //Contruye el movimiento a insertar y lo inserta.
                            //-> Manda la conexión nula porque busca los saldos sin aplicar los pagos.
                            CatCommercialCalendarVO  voFilter = new CatCommercialCalendarVO();  
                            CatCommercialCalendarVO   voTemp = new CatCommercialCalendarVO();
                            
                            voFilter = AplicaPagosMngr.getDatos(Long.parseLong(formaCobros.getAccId()));
                            voTemp = AplicaPagosMngr.getDiasAtraso(voFilter);
                            voTemp.setRetardo(diasGracia*-1);
                            
                            MovementsMngr.insertMovments(AplicaPagosMngr.buildRecargoMovement(Long.parseLong(formaCobros.getAccId()), 
                                                                                                  amountRecargo, 
                                                                                                  voUser.getUserId(),
                                                                                                  "VENTANILLA",
                                                                                                  payment_master_id,
                                                                                                  con,voTemp), 
                                                             true, con);
                            }
                            String pay2="varios";
                            //Si el estado de la toma de la cuenta esta limitado, procede un Alta de reconexión
                            if(voTmpPays.getPipeStatus() == Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO){
                               RezagoMngr.altaOrdenReconexionVentanillas(voTmpPays.getAccId(), voUser.getUserId(), voUser.getPaylocId(), pay.getPayDate(),pay2, con);
                                
                            }
                            double saldo = 0;
                            long pipeEstatus = 0;
                            PaysVO voFilter = new PaysVO();
                            voFilter.setAccId(cuenta);
                            List lTmp = findAdeudo(voFilter,con);
                            
                            for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
                                saldo = 0;
                                pipeEstatus = 0;
                                PaysVO doRow = (PaysVO)i.next();
                                saldo = doRow.getAdeudo();
                               
                                //log.debug("saldo"+saldo );
                                pipeEstatus = doRow.getPipeStatus();
                                //log.debug("pipe status"+ pipeEstatus);
                            }
                            
                            
                            if(pipeEstatus == Constants.STATUS_DISPOSITIVO_CORTADO && saldo <= due){
                                RezagoMngr.altaOrdenReconexion(cuenta, voUser.getUserId(), voUser.getPaylocId(), pay.getPayDate(),pay2, con);
                            }
                            //Si la cuenta tiene una orden de Corte, se cancela.
                            RezagoMngr.cancelaOrdenCorteVentanillas(voTmpPays.getAccId(), voUser.getUserId(),dNow, con);
                        }
                        sesion.removeAttribute("inicioPagoMultiple");
                        sesion.setAttribute("successPagoMultiple", "OK");
                        con.commit();
                        //con.rollback();
                        //sesion.setAttribute("ticketsPagosMasivos", sTicketsIds);
                        sesion.setAttribute("ticketsPagosMasivos", 
                                            (Object)lTicketsIds);
                    } catch (Exception e) {
                        log.error("<<< ERROR PAGOS MASIVOS : " + 
                                  e.getMessage());
                        log.debug("<<< ERROR PAGOS MASIVOS : " + 
                                  e.getMessage());
                        sesion.setAttribute("errorPagoMultiple", "OK");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
            //setViewEmpty(form, request, sesion, voUser, formaCobros.getTipoCobro());
            sRet = "doPayMultiple";
        }
        if ("findAccountToAclara".equals(forma.getAxn())) {
            sesion.removeAttribute("backToPayAccount");
            formaCobros.setTipoCobro("cuenta");
            forma.setAxn("findAccount");
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : calculatorView --- " + forma.getAxn());
        if ("findAccount".equals(forma.getAxn())) {
            DataObject doTmp = null;
            if (!"".equals(formaCobros.getAccId())) {
                try {
                    //Busca la cuenta
                    doTmp = findCuenta(buildFilterForFindCuenta(forma), null);
                } catch (SCAException e) {
                    throw new SCAException(e);
                }
            }
            if (doTmp == null) {
                setViewEmpty(form, request, sesion, voUser, "cuenta");
            } else {
                ((PaysDO)doTmp).setLinkAclaracion();
                //Si es consulta al dia de hoy, lleva a cabo los calculos correspondientes
                if (request.getAttribute("currentView") == null) {
                    doTmp = Calculo((PaysVO)doTmp, form);
                    formaCobros.setPeriodoPago("ULTIMO");
                }
                //Si es consulta a la ultima facturación, lleva a cabo los calculos correspondientes
                else {
                    doTmp = Calculo2((PaysVO)doTmp, form);
                    formaCobros.setPeriodoPago("ACTUAL");
                }
                //Si un error ha sido lanzado anteriormente, los agrega sesion y request para ser tratados
                if ("ok".equals(sesion.getAttribute("error"))) {
                    sesion.setAttribute("error", null);
                    request.setAttribute("error", 
                                         "cuenta: " + formaCobros.getAccId());
                }
                /*
                formaCobros.setLimpieza1("1");
                formaCobros.setLimpieza2("1");
                formaCobros.setCobroLimpieza("true");
                */
                if(((PaysVO)doTmp).getAplazamientoVencido() != null)
                    formaCobros.setAplazoVencido(String.valueOf( ((PaysVO)doTmp).getAplazamientoVencido()) );
                else
                    formaCobros.setAplazoVencido("");
                formaCobros.setTipoId("");
                formaCobros.setClnId(String.valueOf(((PaysVO)doTmp).getClnId()));
                //Almacena en sesion y request los datos del cliente
                request.setAttribute("datosCliente", doTmp);
                sesion.setAttribute("datosCliente", doTmp);
                if (request.getAttribute("currentView") == null)
                    request.setAttribute("lastView", "OK");
            }
            forma.setAxn("Paying");
        }
        if ("findFolioToAclara".equals(forma.getAxn())) {
            sesion.removeAttribute("backToPayFolio");
            formaCobros.setTipoCobro("folio");
            forma.setAxn("findFolio");
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : findAccount --- " + forma.getAxn());
        if ("findFolio".equals(forma.getAxn())) {
            formaCobros.setTipoCobro("folio");
            formaCobros.setRadioCobro("folio");
            PaysVO voPays = null;
            if (!"".equals(formaCobros.getFolId())) {
                try {
                    //Busca Folio
                    voPays = findFolio(buildFilterForFindFolio(forma));
                } catch (SCAException e) {
                    throw new SCAException(e);
                }
            }
            if (voPays == null) {
                //Si un error ha sido lanzado anteriormente, los agrega sesion y request para ser tratados
                if ("ok".equals(sesion.getAttribute("error"))) {
                    sesion.setAttribute("error", null);
                    request.setAttribute("error", 
                                         "folio: " + formaCobros.getFolId());
                }
                //En caso de que el folio no exista o el folio no tenga deuda, se mostrara la Vista vacía
                setViewEmpty(form, request, sesion, voUser, "folio");
            } else {
                //Deshabilita los datos que no existen para un folio ( Consumos de limpieza, pago al día de hoy... )
                voPays.setLinkAclaracionFolio();
                voPays.setRteId(-1);
                voPays.setDueMonths(-1);
                voPays.setTotalAmount1LastPeriod(-1);
                voPays.setTotalAmount1TaxLastPeriod(-1);
                voPays.setTotalAmount2LastPeriod(-1);
                voPays.setTotalAmount2TaxLastPeriod(-1);
                voPays.setTotalAmount1CurrPeriod(-1);
                voPays.setTotalAmount1TaxCurrPeriod(-1);
                voPays.setTotalAmount2CurrPeriod(-1);
                voPays.setTotalAmount2TaxCurrPeriod(-1);
                voPays.setTotalEmpresa(-1);
                voPays.setTotalOuter(-1);
                formaCobros.setPeriodoPago("FOLIO");
                formaCobros.setClnId(String.valueOf(voPays.getClnId()));
                voPays.setSubtotal(voPays.getSubtotalFolio());
                voPays.setIva(voPays.getTaxesFolio());
                voPays.setTotal(voPays.getSubtotalFolio() + 
                                voPays.getTaxesFolio());
                formaCobros.setTotalPagar(String.valueOf(voPays.getTotal()));
                String cadena = null;
                cadena = AclaracionesMngr.getCadenaFolio();
                voPays.setNumReferencia(AclaracionesMngr.calcReferenciaFolio(String.valueOf(voPays.getFolId()),cadena));
                //Si un error ha sido lanzado anteriormente, los agrega sesion y request para ser tratados
                if ("ok".equals(sesion.getAttribute("error"))) {
                    sesion.setAttribute("error", null);
                    request.setAttribute("error", 
                                         "folio: " + formaCobros.getFolId());
                }
                //Agrega a sesion y request los datos del cliente
                request.setAttribute("folioView", "OK");
                request.setAttribute("datosCliente", voPays);
            }
            forma.setAxn("Paying");
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : findFolio --- " + forma.getAxn());
        if ("Paying".equals(forma.getAxn())) {
            request.setAttribute("aperturaCaja", voUser);
            if ("true".equals(formaCobros.getImprimiendoTicket())) {
                formaCobros.setImprimiendoTicket("");
                forma.setAxn("");
            }
            sRet = "success";
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : Paying --- " + forma.getAxn());
        if ("registrarPago".equals(forma.getAxn())) {
            try {
                Connection con;
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                try {
                    List listMovs = new ArrayList();
                    listMovs = 
                                AplicaPagosMngr.findMovements(formaCobros.getAccId(), 
                                                              Constants.SISTEMA_EMPRESA, 
                                                              con);
                                                              
                    long paymentMasterId = 0;
                    String sMovIds = ""; 
                    String sFacturas = "";
                    //TODO Validar que no se pueda realizar pago a facturas en proceso de cancelación.
                    for(int l=0;l<listMovs.size();l++){//Obtiene los movimientos a los que se aplicará el pago.
                        MovementsVO voTmpmovs = (MovementsVO)listMovs.get(l);
                        sMovIds += voTmpmovs.getMovId()+ ",";   
                    }
                    
                    List CancelledStatus = DiscountsMngr.ValidaInvoiceDisc(sMovIds,"cuenta");//Se reutiliza la función de valida estatus de factura que esta en descuentos.
                    
                    for(int l=0;l<CancelledStatus.size();l++){//Recupera facturas en proceso de facturación ´para mostrarlas en el mensaje.
                        FacturacionVO voTmpmovs = (FacturacionVO)CancelledStatus.get(l);
                        sFacturas += voTmpmovs.getInvoiceId()+ ",";   
                    }
                    
                    if(!sFacturas.equals("")){
                        sFacturas = sFacturas.substring(0, sFacturas.length() - 1 ); 
                    }
                         
                if(CancelledStatus.size()==0){//Si no existe facturas en proceso de cancelación avanza realizando el pago correspondiente de la cuenta.
                        DataObject doTmp = (DataObject)sesion.getAttribute("datosCliente");
                        
                        paymentMasterId = applyPayment(formaCobros, voUser, dNow, forma, con, sesion, (PaysVO)doTmp, Constants.VENTANILLA);
                        log.debug("Master Payment Id: "+paymentMasterId);
                        con.commit();
                    }else{
                        String sError = 
                            "No se puede realizar el pago a la cuenta ("+formaCobros.getAccId()+") debido a que la(s) siguente(s) factura(s): " + sFacturas + " se encuentra(n) en proceso de cancelación";
                        //sesion.setAttribute("errorStatus", sError);
                        bError= true;
                        throw new Exception(sError);
                    }
                    //con.rollback();
                } catch (Exception e) {
                    if(bError ==true){
                        sesion.setAttribute("errorStatus", e.getMessage()); 
                    }else{
                        sesion.setAttribute("error", "ok");
                        log.error(e.getMessage());
                        log.debug(e.getMessage());
                        con.rollback(); 
                    }
                    
                }
                
                finally {
//                    if(request.getAttribute("errorDateCurrent")!=null ){
//                        sRet = "PayType";
//                        request.getAttribute("errorDateCurrent");
//                    }
//                    else{
                    if (con != null)
                        con.close();
                    sRet = "doPay";
                    request.setAttribute("tipoRegistroPago", "cuenta");
//                    }
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : registrarPago --- " + forma.getAxn());
        if ("registrarPagoFolio".equals(forma.getAxn())) {
            try {
                //Obtiene la deuda de un Folio
                HashMap hmTmp = 
                    AplicaPagosMngr.getDueToPayFolios(formaCobros.getFolId());
                if (hmTmp != null) {
                    Connection con;
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    try {
                        List listMovs = new ArrayList();
                        listMovs = 
                                AplicaPagosMngr.findFoliosMovements(formaCobros.getFolId(), 
                                                                    con);
                                                                    
                         String sMovIds = ""; 
                         String sFacturas = "";
                         //TODO Validar que no se pueda realizar pago a facturas en proceso de cancelación.
                         for(int l=0;l<listMovs.size();l++){//Obtiene los movimientos a los que se aplicará el pago.
                              MovementsDO voTmpmovs = (MovementsDO)listMovs.get(l);
                              sMovIds += voTmpmovs.getMovId()+ ",";   
                         }
                         
                        List CancelledStatus = DiscountsMngr.ValidaInvoiceDisc(sMovIds,"folio");//Se reutiliza la función de valida estatus de factura que esta en descuentos.
                           
                         for(int l=0;l<CancelledStatus.size();l++){//Recupera facturas en proceso de facturación ´para mostrarlas en el mensaje.
                             FacturacionVO voTmpmovs = (FacturacionVO)CancelledStatus.get(l);
                             sFacturas += voTmpmovs.getInvoiceId()+ ",";   
                         }
                        if(!sFacturas.equals("")){
                            sFacturas = sFacturas.substring(0, sFacturas.length() - 1 ); 
                        }
                         
                        if(CancelledStatus.size()==0){//Si no existe facturas en proceso de cancelación avanza realizando el pago correspondiente del Folio.
                                String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                                List listPays = new ArrayList();
                                List listDetails = new ArrayList();
                                
                                ////Llena los datos generales a insertar para un pago a un Folio
                                PaysDO doTmp = new PaysDO();
                                doTmp.setFolId(Long.parseLong(formaCobros.getFolId()));
                                doTmp.setUserId(voUser.getUserId());
                                doTmp.setPayAmountApplied(0);
                                doTmp.setPayStatus(Constants.POR_APLICAR);
                                doTmp.setPaymentSource(Constants.VENTANILLA);
                                //FIXME Aqui se almacenan los nuevos campos de tabla payments
                                 if(formaCobros.getPayingAccount() != null && !formaCobros.getPayingAccount().equals("")){
                                     doTmp.setPayingAccount(formaCobros.getPayingAccount());
                                 }
                                 if(formaCobros.getOperationNumber() != null && !formaCobros.getOperationNumber().equals("")){
                                     doTmp.setOperationNumber(Long.parseLong(formaCobros.getOperationNumber()));
                                 }
                                //doTmp.setPayDate(dNow); Se cambia para que el cliente pueda elegir cualquier fecha de pago que elija
                                doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
                                 
                                Date dTmp = Constants.REPORTS_FORMAT .parse(formaCobros.getFecha()+ " " + sHourNow);
                                Date dPayment = new Timestamp( dTmp.getTime() );
                                //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                                Date dValidPayment = AplicaPagosMngr.validateHourPayment( 0L, Long.parseLong(formaCobros.getFolId()), dPayment);
                                //log.debug("Fecha a validar: " + dPayment);
                                //log.debug("Fecha validada: " + dValidPayment);
                                
                                doTmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                                doTmp.setPaylocId(voUser.getPaylocId());
                                doTmp.setStoreId(Long.parseLong( formaCobros.getStoreId() ));
                                //doTmp.setPaymentType(Constants.CARGA_ARCHIVO);
                                doTmp.setCccPeriod( Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow) );
                                
                                double amountEMPRESA = 
                                    Double.parseDouble(formaCobros.getAmount());
                                listPays = 
                                        crearPagos(doTmp, forma, amountEMPRESA, false);
                                
                                 
                                AplicaPagosMngr.SaldarFolio(listMovs, 
                                                            formaCobros.getFolId(), 
                                                            voUser, con, doTmp.getPayDate() );
                                AplicaPagosMngr.SaldarFolio(listPays, listDetails, 
                                                            listMovs, voUser, doTmp.getPayDate());
                                long payment_master_id = 
                                    AplicaPagosMngr.getSecuenciaPagMaster(con);
                                insertarPagosEMPRESA(payment_master_id, listPays, 
                                                   listDetails, listMovs, con);
                                long tipoFolio = 
                                    VentanillasMngr.getFolioType(formaCobros.getFolId(), 
                                                                 con);
                                //Valida el tipo de folio que esta siendo pagado (Contrato, Cambio de nombre , ...) para llevar a
                                //cabo las validaciones y acciones correspondientes.
                                if (tipoFolio == Constants.REQ_TYPE_CONTRATO)
                                    VentanillasMngr.liberarContrato(formaCobros.getFolId(), 
                                                                    listMovs, voUser, 
                                                                    con,doTmp.getPayDate() );
                                else if (tipoFolio == 
                                         Constants.REQ_TYPE_CANCELA_CONTRATO)
                                    VentanillasMngr.cancelacionCuenta(formaCobros.getFolId(), 
                                                                      Long.parseLong(formaCobros.getClnId()), 
                                                                      listMovs, voUser, 
                                                                      con);
                                else if (tipoFolio == Constants.REQ_TYPE_CAMBIO_NOMBRE)
                                    VentanillasMngr.cambioNombreCuenta(formaCobros.getFolId(), 
                                                                       listMovs, 
                                                                       voUser, con);
                                else if (tipoFolio == Constants.REQ_TYPE_CNA)
                                    VentanillasMngr.pagoCNA(formaCobros.getFolId(), 
                                                            listMovs, voUser, con);
                                else if (tipoFolio == Constants.REQ_TYPE_INSPECTION)
                                    VentanillasMngr.pagoInspeccion(formaCobros.getFolId(), 
                                                                   listMovs, voUser, 
                                                                   con);
                                insertarTicketPago(payment_master_id, formaCobros, 
                                                   voUser, doTmp.getPayDate(), "folio", sesion, con);
                                con.commit();
                        }else{
                            String sError = 
                                "No se puede realizar el pago al folio ("+formaCobros.getFolId()+") debido a que la(s) siguente(s) factura(s): " + sFacturas + " se encuentra(n) en proceso de cancelación";
                            bFolError= true;
                            throw new Exception(sError);
                        }
                        //con.rollback();
                    } catch (Exception e) {
                        if(bFolError ==true){
                            sesion.setAttribute("errorStatus", e.getMessage()); 
                        }else{
                            log.debug("*** FAAALLLLLLLLOOOOOOO ***");
                            log.error(e.getMessage());
                            sesion.setAttribute("error", "ok");
                            con.rollback();
                        }
                        
                    } finally {
                        if (con != null)
                            con.close();
                        sRet = "doPay";
                        request.setAttribute("tipoRegistroPago", "folio");
                    }
                } else {
                    //En caso de que no tenga deuda guarda en request error para ser tratado posteriormente
                    sRet = "doPay";
                    request.setAttribute("tipoRegistroPago", "folio");
                    sesion.setAttribute("error", "ok");
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : registrarPagoFolio --- " + forma.getAxn());
        /*
        if ("toCloseCashDesk".equals(forma.getAxn())) {
            try {

                PayLocalizationsDO doPAYLOC =
                    (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr());
                voUser.setPaylocDescription(doPAYLOC.getPaylocDescription());
                voUser.setHcdskDate(dNow);
                request.setAttribute("aperturaCaja", voUser);
                request.setAttribute("botonGuardar", "SI");
                sRet = "closedCashDesk";
                if (VentanillasMngr.getCajaCerrada(voUser.getCdskId()) != 0L) {
                    request.setAttribute("botonGuardar", "NO");
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
        }
        log.debug(">>>>>>>>>> PASO POR AXN : toCloseCashDesk --- " + forma.getAxn());
        if ("closedCashDesk".equals(forma.getAxn())) {
            sRet = "openCashDesk";
            PayLocalizationsDO doPAYLOC =
                (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr());
            voUser.setPaylocDescription(doPAYLOC.getPaylocDescription());
            voUser.setIpAddr(request.getRemoteAddr());
            forma.setAxn(null);
            if (VentanillasMngr.RegistroHISCASHDESK("cerrarCaja", voUser, doPAYLOC, null) == 0) {
                try {
                    List lTmp = VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                    String sTmp =
                        "Imposible cerrar la caja:\\n\\nN° Caja : " + lTmp.get(0) + "\\nDirección IP : " +
                        lTmp.get(1) + "\\nSucursal : " + lTmp.get(2) +
                        "\\n\\nAsegurese de encontrarse en el equipo correspondiente";
                    request.setAttribute("invalidoCerrarCaja", sTmp);
                    forma.setAxn("toCloseCashDesk");
                    sRet = "closedCashDesk";
                } catch (SQLException e) {
                    throw new SCAException(e);
                }
            }
            request.setAttribute("aperturaCaja", voUser);
        }
        log.debug(">>>>>>>>>> PASO POR AXN : closeCashDesk --- " + forma.getAxn());
        */
        if ("payType".equals(forma.getAxn())) {
            try {
            String fecha = Constants.DATE_FORMAT.format(dNow);
                formaCobros.setFecha(fecha);
            
                double totalPagar = 0, totalTicket = 0;
                //if (!"".equals(formaCobros.getAccId())) {
                if ("cuenta".equals(formaCobros.getTipoCobro())) {
                    //Busca la deuda de una cuenta y la despliega en un solo dato, con los taxes incluidos.
                    //El monto a mostrar incluye o no Limpieza
                    //HashMap hmTmp = AplicaPagosMngr.getDueToPay(formaCobros.getAccId());
                    HashMap hmTmp = new HashMap();
                    AplicaPagosMngr.getTotalDue(Long.parseLong(formaCobros.getAccId()), 
                                                hmTmp, null);
                    formaCobros.setPagoParcial(AplicaPagosMngr.getPermisoPagoParcial());
                    totalTicket += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT1_LAST_PERIOD")).doubleValue();
                    totalTicket += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_LAST_PERIOD")).doubleValue();
                    totalTicket += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT2_LAST_PERIOD")).doubleValue();
                    totalTicket += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT2_TAX_LAST_PERIOD")).doubleValue();
                    /*
                    if ("true".equals(formaCobros.getCobroLimpieza())) {
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_LAST_PERIOD")).doubleValue();
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_LAST_PERIOD")).doubleValue();
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT2_LAST_PERIOD")).doubleValue();
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT2_TAX_LAST_PERIOD")).doubleValue();
                    } else {
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_LAST_PERIOD")).doubleValue();
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_LAST_PERIOD")).doubleValue();
                    }
                    */
                    totalPagar += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT1_LAST_PERIOD")).doubleValue();
                    totalPagar += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_LAST_PERIOD")).doubleValue();
                    totalPagar += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT2_LAST_PERIOD")).doubleValue();
                    totalPagar += 
                            ((Double)hmTmp.get("TOTAL_AMOUNT2_TAX_LAST_PERIOD")).doubleValue();
                    if ("ULTIMO".equals(formaCobros.getPeriodoPago()) && 
                        "".equals(formaCobros.getFolId())) {
                        //EL mínimo a pagar es 0 cuando se está pagando la Ultima Facturación
                        formaCobros.setMinimoPagar("0");
                        formaCobros.setTotalPagar(String.valueOf((((double)Math.round((totalPagar) * 
                                                                                      100)) / 
                                                                  100)));
                        formaCobros.setTotalTicket(String.valueOf((((double)Math.round((totalTicket) * 
                                                                                       100)) / 
                                                                   100)));
                    } else if ("ACTUAL".equals(formaCobros.getPeriodoPago()) && 
                               "".equals(formaCobros.getFolId())) {
                        //El mínimo a pagar es el total de la ultima facturación cuando se está pagando al dia de Hoy
                        formaCobros.setMinimoPagar(String.valueOf((((double)Math.round((totalPagar) * 
                                                                                       100)) / 
                                                                   100)));
                        totalPagar = 0;
                        totalTicket = 0;
                        totalTicket += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_CURR_PERIOD")).doubleValue();
                        totalTicket += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_CURR_PERIOD")).doubleValue();
                        totalTicket += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT2_CURR_PERIOD")).doubleValue();
                        totalTicket += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT2_TAX_CURR_PERIOD")).doubleValue();
                        /*
                        if ("true".equals(formaCobros.getCobroLimpieza())) {
                            totalPagar += 
                                    ((Double)hmTmp.get("TOTAL_AMOUNT1_CURR_PERIOD")).doubleValue();
                            totalPagar += 
                                    ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_CURR_PERIOD")).doubleValue();
                            totalPagar += 
                                    ((Double)hmTmp.get("TOTAL_AMOUNT2_CURR_PERIOD")).doubleValue();
                            totalPagar += 
                                    ((Double)hmTmp.get("TOTAL_AMOUNT2_TAX_CURR_PERIOD")).doubleValue();
                        } else {
                            totalPagar += 
                                    ((Double)hmTmp.get("TOTAL_AMOUNT1_CURR_PERIOD")).doubleValue();
                            totalPagar += 
                                    ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_CURR_PERIOD")).doubleValue();
                        }*/
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_CURR_PERIOD")).doubleValue();
                        totalPagar += 
                                ((Double)hmTmp.get("TOTAL_AMOUNT1_TAX_CURR_PERIOD")).doubleValue();
                        formaCobros.setTotalPagar(String.valueOf((((double)Math.round((totalPagar) * 
                                                                                      100)) / 
                                                                  100)));
                        formaCobros.setTotalTicket(String.valueOf((((double)Math.round((totalTicket) * 
                                                                                       100)) / 
                                                                   100)));
                    }
                }
                //if (!"".equals(formaCobros.getFolId())) {
                if ("folio".equals(formaCobros.getTipoCobro())) {
                    HashMap hmTmp = 
                        AplicaPagosMngr.getDueToPayFolios(formaCobros.getFolId());
                    long tipoFolio = 
                        VentanillasMngr.getFolioType(formaCobros.getFolId(), 
                                                     null);
                    //Unicamente se pagará parcialmente un folio cuando corresponda a una Factibilidad
                    if (tipoFolio == Constants.FOL_TYPE_FACTIBILIDADES)
                        formaCobros.setPagoParcial("TRUE");
                    else
                        formaCobros.setPagoParcial("FALSE");
                    if (hmTmp != null) {
                        totalPagar += 
                                ((Double)hmTmp.get("SUBTOTAL")).doubleValue();
                        totalPagar += 
                                ((Double)hmTmp.get("TAXES")).doubleValue();
                        formaCobros.setMinimoPagar("0");
                        formaCobros.setTotalPagar(String.valueOf((((double)Math.round((totalPagar) * 
                                                                                      100)) / 
                                                                  100)));
                        formaCobros.setTotalTicket(String.valueOf((((double)Math.round((totalPagar) * 
                                                                                       100)) / 
                                                                   100)));
                    } else {
                        //Despliega error cuando el Folio no tiene saldo
                        sRet = "doPay";
                        request.setAttribute("tipoRegistroPago", "folio");
                        sesion.setAttribute("error", "ok");
                    }
                }
                request.setAttribute("totalPagar", new Double(totalPagar));
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (!"doPay".equals(sRet))
                sRet = "payType";
        }
        //log.debug(">>>>>>>>>> PASO POR AXN : payType --- " + forma.getAxn());
        if ("toRePrint".equals(forma.getAxn())) {
            try {
                String id = "";
                if ("cuenta".equals(formaCobros.getTipoCobro())) {
                    id = formaCobros.getAccId();
                } else if ("folio".equals(formaCobros.getTipoCobro())) {
                    id = formaCobros.getFolId();
                }
                //Busca y agrega como a atributo a request los ultimo "n" tickets de una cuenta.
                request.setAttribute("ultimosTickets", 
                                     (Object)AplicaPagosMngr.getReimpresionTicket(id, 
                                                                                  formaCobros.getTipoCobro()));
                sRet = "toRePrint";
            } catch (SQLException e) {
                log.debug("ERROR DE TICKET : " + e.getMessage());
                request.setAttribute("errorHisTicket", "OK");
            }
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        saveErrors(request, aes);
        return sRet;
    }

    /**
     * Función que crea los pagos EMPRESA que se deberán insertar como registros.
     * Se crean según las cantidades ingresadas por el usuario ( EFECTIVO, TARJETA, CHEQUE )
     * Checa si el usuario ingresó una cantidad ABONO
     * 
     * @param doPay Parámetro con los valores generales que tendra cualquier pago
     * @param forma el CobrosForm que contiene a la accion para saber que hacer
     * @param amountEMPRESA Monto total que se debe cubrir al EMPRESA
     * @param abono Indica si existe o no una cantidad ABONO
     * @return Regresa Lista con todos los pagos a Procesar para cubrir los Movimientos
     * @throws com.tecmty.SCAException Lanza excépcion en caso de error en la lógica
     */
   
     
    protected static List crearPagos(PaysDO doPay, FormBase forma, double amountEMPRESA, 
                              boolean abono, String localidad) throws SCAException {
        CobrosForm formaCobros = (CobrosForm)forma;
        boolean anticipado = false;
        if (amountEMPRESA == 0)
            anticipado = true;
        List lRet = new ArrayList();
        try {
            //Dinero para EMPRESA y pago con EFECTIVO
            if (((amountEMPRESA > 0) || anticipado) && 
                Double.parseDouble(formaCobros.getMontoEfectivo()) > 0) {
                PaysDO doTmp = 
                    (PaysDO)DataObject.buildFromDO(doPay, new PaysDO());
                double saldoEfectivo = 0, amountEfectivo = 
                    Double.parseDouble(formaCobros.getMontoEfectivo());
                if (amountEMPRESA - amountEfectivo > 0 || abono) {
                    saldoEfectivo = amountEfectivo;
                    amountEMPRESA -= amountEfectivo;
                } else {
                    saldoEfectivo = amountEMPRESA;
                    amountEMPRESA = 0;
                }
                formaCobros.setMontoEfectivo(String.valueOf(amountEfectivo - 
                                                            saldoEfectivo));
                doTmp.setPayAmount((((double)Math.round((saldoEfectivo) * 
                                                        100)) / 100));
                doTmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null, localidad));
                doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
                //doTmp.setPaymentType(Constants.EFECTIVO); TOD
                lRet.add(doTmp);
            }

            //Dinero para EMPRESA y pago con TARJETA
            if (((amountEMPRESA > 0) || anticipado) && 
                Double.parseDouble(formaCobros.getMontoTarjeta()) > 0) {
                PaysDO doTmp = 
                    (PaysDO)DataObject.buildFromDO(doPay, new PaysDO());
                double saldoTarjeta = 0, amountTarjeta = 
                    Double.parseDouble(formaCobros.getMontoTarjeta());
                if (amountEMPRESA - amountTarjeta > 0 || abono) {
                    saldoTarjeta = amountTarjeta;
                    amountEMPRESA -= amountTarjeta;
                } else {
                    saldoTarjeta = amountEMPRESA;
                    amountEMPRESA = 0;
                }
                formaCobros.setMontoTarjeta(String.valueOf(amountTarjeta - 
                                                           saldoTarjeta));
                doTmp.setVoucherNumber(formaCobros.getVoucher());
                doTmp.setPayAmount((((double)Math.round((saldoTarjeta) * 
                                                        100)) / 100));
                doTmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null, localidad));
                doTmp.setBankId(Long.parseLong(formaCobros.getBankIdTarjeta()));
                doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
               // doTmp.setPaymentType(Constants.TARJETA); TODO aqui
                lRet.add(doTmp);
            }


            //Dinero para EMPRESA y pago con CHEQUE
            if (((amountEMPRESA > 0) || anticipado) && 
                Double.parseDouble(formaCobros.getMontoCheque()) > 0) {
                PaysDO doTmp = 
                    (PaysDO)DataObject.buildFromDO(doPay, new PaysDO());
                double saldoCheque = 0, amountCheque = 
                    Double.parseDouble(formaCobros.getMontoCheque());
                if (amountEMPRESA - amountCheque > 0 || abono) {
                    saldoCheque = amountCheque;
                    amountEMPRESA -= amountCheque;
                } else {
                    saldoCheque = amountEMPRESA;
                    amountEMPRESA = 0;
                }
                formaCobros.setMontoCheque(String.valueOf(amountCheque - 
                                                          saldoCheque));
                doTmp.setCheckAccountNumber(formaCobros.getCcheques());
                doTmp.setPayAmount((((double)Math.round((saldoCheque) * 100)) / 
                                    100));
                doTmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null, localidad));
                doTmp.setBankId(Long.parseLong(formaCobros.getBankIdCheque()));
                doTmp.setVoucherNumber("");
                doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
               // doTmp.setPaymentType(Constants.CHEQUE);
                lRet.add(doTmp);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        log.debug(">>>>>>>>>> Pagos Creados EMPRESA --- ");
        return lRet;
    }
    protected static List findAdeudo(DataObject doFilter, Connection conn, String localidad) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
    ServiciosMngr.getServiciosCuenta((PaysVO)doFilter, "acc_id",conn, localidad);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(PaysVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }


    protected static double findMinAdeudo(String localidad) throws SCAException {
        //double lRet=0;
        double lTmp=0;
        try {
            lTmp = 
    ServiciosMngr.getMinAdeu(localidad);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        
        return lTmp;
    }
  
   
    /*
     * Función que crea los pagos Limpieza que se deberán insertar como registros.
     * Se crean según las cantidades ingresadas por el usuario ( EFECTIVO, TARJETA, CHEQUE )
     * 
     * @param doPay Parámetro con los valores generales que tendra cualquier pago
     * @param  forma el CobrosForm que contiene a la accion para saber que hacer
     * @param amountLimpieza Monto total que se debe cubrir a Limpieza
     * @return Regresa Lista con todos los pagos a Procesar para cubrir los Movimientos
     * @throws SCAException Lanza excepción en caso de error en la lógica
     
    protected List crearPagosLimpieza(Payments2DO doPay, FormBase forma, 
                                      double amountLimpieza) throws SCAException {
        CobrosForm formaCobros = (CobrosForm)forma;
        List lRet = new ArrayList();

        try {
            //Dinero para EMPRESA y pago con EFECTIVO
            if (amountLimpieza > 0 && 
                Double.parseDouble(formaCobros.getMontoEfectivo()) > 0) {
                Payments2DO doTmp = 
                    (Payments2DO)DataObject.buildFromDO(doPay, new Payments2DO());
                double saldoEfectivo = 0, amountEfectivo = 
                    Double.parseDouble(formaCobros.getMontoEfectivo());
                if (amountLimpieza - amountEfectivo > 0) {
                    saldoEfectivo = amountEfectivo;
                    amountLimpieza -= amountEfectivo;
                } else {
                    saldoEfectivo = amountLimpieza;
                    amountLimpieza = 0;
                }
                formaCobros.setMontoEfectivo(String.valueOf(amountEfectivo - 
                                                            saldoEfectivo));
                doTmp.setPaymentAmount((((double)Math.round((saldoEfectivo) * 
                                                            100)) / 100));
                doTmp.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                doTmp.setPaymentType(Constants.EFECTIVO);
                lRet.add(doTmp);
            }

            //Dinero para Limpieza y pago con TARJETA
            if (amountLimpieza > 0 && 
                Double.parseDouble(formaCobros.getMontoTarjeta()) > 0) {
                Payments2DO doTmp = 
                    (Payments2DO)DataObject.buildFromDO(doPay, new Payments2DO());
                double saldoTarjeta = 0, amountTarjeta = 
                    Double.parseDouble(formaCobros.getMontoTarjeta());
                if (amountLimpieza - amountTarjeta > 0) {
                    saldoTarjeta = amountTarjeta;
                    amountLimpieza -= amountTarjeta;
                } else {
                    saldoTarjeta = amountLimpieza;
                    amountLimpieza = 0;
                }
                formaCobros.setMontoTarjeta(String.valueOf(amountTarjeta - 
                                                           saldoTarjeta));
                doTmp.setVoucherNumber(formaCobros.getVoucher());
                doTmp.setPaymentAmount((((double)Math.round((saldoTarjeta) * 
                                                            100)) / 100));
                doTmp.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                doTmp.setBankId(Long.parseLong(formaCobros.getBankIdTarjeta()));
                doTmp.setPaymentType(Constants.TARJETA);
                lRet.add(doTmp);
            }

            //Dinero para EMPRESA y pago con TARJETA
            if (amountLimpieza > 0 && 
                Double.parseDouble(formaCobros.getMontoCheque()) > 0) {
                Payments2DO doTmp = 
                    (Payments2DO)DataObject.buildFromDO(doPay, new Payments2DO());
                double saldoCheque = 0, amountCheque = 
                    Double.parseDouble(formaCobros.getMontoCheque());
                if (amountLimpieza - amountCheque > 0) {
                    saldoCheque = amountCheque;
                    amountLimpieza -= amountCheque;
                } else {
                    saldoCheque = amountLimpieza;
                    amountLimpieza = 0;
                }
                formaCobros.setMontoCheque(String.valueOf(amountCheque - 
                                                          saldoCheque));
                doTmp.setCheckAccountNumber(formaCobros.getCcheques());
                doTmp.setPaymentAmount((((double)Math.round((saldoCheque) * 
                                                            100)) / 100));
                doTmp.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                doTmp.setBankId(Long.parseLong(formaCobros.getBankIdCheque()));
                doTmp.setVoucherNumber("");
                doTmp.setPaymentType(Constants.CHEQUE);
                lRet.add(doTmp);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        log.debug(">>>>>>>>>> Pagos creados Limpieza --- ");
        return lRet;
    }
     */

    /**
     * Función que manda insertar a las tablas correspondientes los Pagos y Detalles de Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos EMPRESA
     * 
     * @param listPays Lista con Pagos a insertar
     * @param listDetails Lista con Detalles de Pagos a insertar
     * @param listMovs Lista con movimientos a actualizar
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected static void insertarPagosEMPRESA(long paymentMasterId, List listPays, 
                                      List listDetails, List listMovs, 
                                      Connection conGlobal) throws SCAException {
        AplicaPagosMngr.insertPayments(paymentMasterId, listPays, conGlobal);
        AplicaPagosMngr.insertPaymentsDetails(listDetails, conGlobal);
        AplicaPagosMngr.updateMovements(listMovs, conGlobal);
    }

    /*
     * Función que manda insertar a las tablas correspondientes los Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos Limpieza
     * 
     * @param listPays2 Lista con Pagos a insertar
     * @param listMovs Lista con movimientos a actualizar
     * @param conGlobal tipo de Conexión a usar
     * @throws SCAException lanza excepción en caso de error en la lógica
     
    protected void insertarPagosLimpieza(long paymentMasterId, List listPays2, 
                                         List listMovs, 
                                         Connection conGlobal) throws SCAException {
        AplicaPagosMngr.insertPayments2(paymentMasterId, listPays2, conGlobal);
        AplicaPagosMngr.updateMovements(listMovs, conGlobal);
    }
     */

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        form.getAxn();
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
                                            
      
        
       return null;
    }

    /**
     * Obtiene los datos de la tabla de BANCOS para ser usados en los combos a mostrar
     * 
     * @param sesion    Session que estamos procesando.
     * @param request   Request que estamos procesando
     * @param form el   FormBase que contiene a la accion para saber que haccer.
     */
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("Bancos.BANKID") == null) {
                CatBanksDO doTmp = new CatBanksDO();
                CatBanksDO doFilter = new CatBanksDO();
                doTmp.setBankDescription("");
                doFilter.setBankStatus(Constants.ACTIV);
                List lTmp = CatBanksDAO.select(doFilter, doTmp, null);
                sesion.setAttribute("Bancos.BANKID", (Object)lTmp);
            }
             if (sesion.getAttribute("Pay.PAYTYPE") == null) {
                  sesion.setAttribute("Pay.PAYTYPE", 
                  (Object)CatPayTypeDAO.getCargaFileCombo());
             }
            if (sesion.getAttribute("StoresCE.STOREID") == null) {
                CatPaymentStoresDO doFilter = new CatPaymentStoresDO();
                CatPaymentStoresDO doOrd = new CatPaymentStoresDO();
                doOrd.setStoreDescription("");
                doFilter.setStoreStatus("ACTIVOFILE");
                List lTmp = CatPaymentStoresDAO.select(doFilter, doOrd, null);
                sesion.setAttribute("StoresCE.STOREID", (Object)lTmp);
            }
             if (sesion.getAttribute("pay.Payt") == null) {
                   sesion.setAttribute("pay.Payt", (Object)CatPayTypeDAO.getPayingAccount());
             }
                CobrosForm formaCobros = (CobrosForm)form;
                formaCobros.setPayingAccountOption((String)sesion.getAttribute("pay.Payt"));
                log.debug("");
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }
    

    /**
     * Crea filtro para buscar una Cuenta
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindCuenta(FormBase form) {
        CobrosForm forma = (CobrosForm)form;
        PaysVO doRow = new PaysVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        return doRow;
    }

    /**
     * Crea filtro para buscar un Folio
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer.
     * @return regresa DataObject con el filtro
     */
    public static DataObject buildFilterForFindFolio(FormBase form) {
        CobrosForm forma = (CobrosForm)form;
        PaysVO doRow = new PaysVO();
        String sTmp = null;
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        return doRow;
    }

    /**
     * Función que busca una cuenta y trae la descripción a mostrar.
     * 
     * @param doFilter filtro con la cuenta a buscar
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static PaysVO findCuenta(DataObject doFilter, 
                                Connection con, String localidad) throws SCAException {
        PaysVO voRet = null;
        try {
            voRet = AplicaPagosMngr.getCobrosCuentaVO((PaysVO)doFilter, con, localidad);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    /**
     * Función que busca una cuenta y trae la descripción a mostrar.
     * 
     * @param doFilter filtro con la cuenta a buscar
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    private PaysVO findCuentaPM(DataObject doFilter, 
                                Connection con) throws SCAException {
        PaysVO voRet = null;
        try {
            voRet = AplicaPagosMngr.getCobrosCuentaPM((PaysVO)doFilter, con);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    /**
     * Función que busca un folio y trae la descripción a mostrar.
     * 
     * @param doFilter filtro con el folio a buscar
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected static PaysVO findFolio(DataObject doFilter) throws SCAException {
        PaysVO voRet = null;
        try {
            voRet = PaysDAO.getCobrosFolioVO((PaysVO)doFilter, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return voRet;
    }

    /**
     * Función que realiza las sumas de los datos obtenidos de la Vista de DEUDAS TOTALES según
     * la cuenta que esta siendo consultada hasta la ULTIMA Facturación.
     * Guarda en PaysVO los datos procesados para la impresion en la pantalla de Cobros
     * 
     * @param doTmp Parámetro con los valores generales que tendrá el detalle
     * @param form el FormBase que contiene a la accion para saber que haccer
     * @return regresa PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    public static PaysVO Calculo(PaysVO doTmp, 
                             ActionForm form, String localidad) throws SCAException {
        //double tempresa = 0, tlimpieza = 0, stotal = 0, tiva = 0, total = 0;
        double tempresa = 0, stotal = 0, tiva = 0, total = 0, tlimpieza = 0;
        //Crea totales
        tempresa = 
                doTmp.getTotalAmount1LastPeriod() + doTmp.getTotalAmount1TaxLastPeriod();
        
        tlimpieza = 
                doTmp.getTotalAmount2LastPeriod() + doTmp.getTotalAmount2TaxLastPeriod();
                
        stotal = doTmp.getTotalAmount1LastPeriod() + doTmp.getTotalAmount2LastPeriod();
        tiva = doTmp.getTotalAmount1TaxLastPeriod() + doTmp.getTotalAmount2TaxLastPeriod();
        total = tempresa + tlimpieza;
        //Almacena totales
        doTmp.setTotalEmpresa(tempresa);
        doTmp.setTotalOuter(tlimpieza);
        doTmp.setSubtotal(stotal);
        doTmp.setIva(tiva);
        doTmp.setTotal(total);
        doTmp.setMsjFechaCobro("Mes Facturado : " + 
                               AplicaPagosMngr.formatoPeriodo(doTmp.getLastDuePeriod()));
        AplicaPagosMngr.setTicketPeriod(doTmp, "ULTIMO", localidad);
        ((CobrosForm)form).setTotalPagar(String.valueOf(total));
        return doTmp;
    }

    /**
     * Función que realiza las sumas de los datos obtenidos de la Vista de DEUDAS TOTALES según
     * la cuenta que esta siendo consultada hasta la fecha ACTUAL.
     * Guarda en PaysVO los datos procesados para la impresion en la pantalla de Cobros
     * 
     * @param doTmp Parámetro con los valores generales que tendrá el detalle
     * @param form el       FormBase que contiene a la accion para saber que haccer
     * @return regresa      PaysVO con los datos
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    protected PaysVO Calculo2(PaysVO doTmp, 
                              ActionForm form) throws SCAException {
        //double tempresa2 = 0, tlimpieza2 = 0, stotal2 = 0, tiva2 = 0, total2 = 0;
        double tempresa2 = 0, stotal2 = 0, tiva2 = 0, total2 = 0, tlimpieza2;
        //Crea totales
        tempresa2 = 
                doTmp.getTotalAmount1CurrPeriod() + doTmp.getTotalAmount1TaxCurrPeriod();
        
        tlimpieza2 = 
                doTmp.getTotalAmount2CurrPeriod() + doTmp.getTotalAmount2TaxCurrPeriod();
        
        stotal2 = doTmp.getTotalAmount1CurrPeriod() + doTmp.getTotalAmount2CurrPeriod();
        tiva2 = doTmp.getTotalAmount1TaxCurrPeriod() + doTmp.getTotalAmount2TaxCurrPeriod();
        total2 = tempresa2+ tlimpieza2;
        //Almacena totales
        doTmp.setTotalEmpresa2(tempresa2);
        //doTmp.setTotalLimpieza2(tlimpieza2);
        doTmp.setSubtotal2(stotal2);
        doTmp.setIva2(tiva2);
        doTmp.setTotal2(total2);
        doTmp.setMsjFechaCobro("Saldo con Cargos al día de Hoy");
        AplicaPagosMngr.setTicketPeriod(doTmp, "ACTUAL");
        ((CobrosForm)form).setTotalPagar2(String.valueOf(total2));
        return doTmp;
    }

    /**
     * Función que contruye la Vista Vacía a mostrar cuadno sea necesario en la pantalla de cobros.
     * Muestra vacío cualquier tipo de información que se despliegue en la pantalla de cobros, además de incluir
     * atributos en el Request que deshabilitan vistas y opciones es la pantalla de cobros.
     * 
     * @param form el FormBase que contiene a la accion para saber que haccer
     * @param request Request que estamos procesando
     * @param voUser contiene los datos de la Cajera 
     * @param tipo Valor que nos indica si estamos trabajando con una Cuenta o con un Folio
     */
    protected void setViewEmpty(ActionForm form, HttpServletRequest request, 
                                HttpSession sesion, UsersVO voUser, 
                                String tipo) {
        CobrosForm formaCobros = (CobrosForm)form;
        if ("cuenta".equals(tipo)) {
            formaCobros.setTipoCobro("cuenta");
            formaCobros.setRadioCobro("cuenta");
            formaCobros.setAplazoVencido("");
        } else {
            formaCobros.setTipoCobro("folio");
            formaCobros.setRadioCobro("folio");
        }
        request.setAttribute("aperturaCaja", voUser);
        //Se llena un PayVO y se agrega como atributo al request para mostrar la Vista Vacía
        PaysVO voPays = new PaysVO();
        voPays.setClienteName("");
        voPays.setRteId(-1);
        voPays.setDueMonths(-1);
        voPays.setClnFiscalAddr("");
        voPays.setClienteDireccion("VACIO");
        voPays.setTotalEmpresa(-1);
        voPays.setTotalOuter(-1);
        voPays.setSubtotal(-1);
        voPays.setIva(-1);
        voPays.setTotal(-1);
        voPays.setTotalAmount1LastPeriod(-1);
        voPays.setTotalAmount1TaxLastPeriod(-1);
        voPays.setTotalAmount2LastPeriod(-1);
        voPays.setTotalAmount2TaxLastPeriod(-1);
        formaCobros.setTipoId("");
        formaCobros.setPeriodoPago("NINGUNO");
        request.setAttribute("introView", "OK");
        request.setAttribute("datosCliente", voPays);
        if (sesion.getAttribute("successPagoMultiple") != null) {
            request.setAttribute("successPagoMultiple", 
                                 sesion.getAttribute("successPagoMultiple"));
            sesion.removeAttribute("successPagoMultiple");
        }
        if (sesion.getAttribute("errorPagoMultiple") != null) {
            request.setAttribute("errorPagoMultiple", 
                                 sesion.getAttribute("errorPagoMultiple"));
            sesion.removeAttribute("errorPagoMultiple");
        }
    }

    /**
     * Función que inserta el en la tabla Historica de Tickets, el ticket que acaba de ser insertado por el pago, además
     * de poner en un atributo de la sesión el numero de ticket para su impresión posterior.
     * 
     * @param payment_master_id numero de pago padre
     * @param formaCobros forma que contiene datos
     * @param voUser Objetio que contiene los atributos de usuario
     * @param fecha Fecha a insertar
     * @param tipo tipo de pago efectuado (a una cuenta o a un folio)
     * @param sesion Session que estamos procesando.
     * @param conGlobal Tipo de conexion a utilizar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    private static void insertarTicketPago(long payment_master_id, 
                                    CobrosForm formaCobros, UsersVO voUser, 
                                    Date fecha, String tipo, HttpSession sesion, 
                                    Connection conGlobal) throws SCAException {
        HisTicketDO doTicket = new HisTicketDO();
        DataObject doTmp = (DataObject)sesion.getAttribute("datosCliente");
        doTicket.setPaymentMasterId(payment_master_id);
        if ("cuenta".equals(tipo)) {
            doTicket.setAccId(Long.parseLong(formaCobros.getAccId()));
            doTicket.setPeriodBegin(((PaysVO)doTmp).getPeriodBegin());
            doTicket.setPeriodEnd(((PaysVO)doTmp).getPeriodEnd());
        } else if ("folio".equals(tipo)) {
            doTicket.setFolId(Long.parseLong(formaCobros.getFolId()));
            //se cambia para que el cliente pueda elegir su propia fecha y se anade la variable fecha
            doTicket.setPeriodBegin(fecha);
            doTicket.setPeriodEnd(fecha);
        }
        doTicket.setTotalAmount(Double.parseDouble(formaCobros.getTotalPagar()));
        doTicket.setPaymentAmountApplied(Double.parseDouble(formaCobros.getAmount()));
        doTicket.setPaymentAmount(Double.parseDouble(formaCobros.getMontoTotal()));
        //doTicket.setPaymentDate(dNow);
        doTicket.setPaymentDate(fecha);//se cambia para que el cliente pueda elegir su propia fecha y se anade la variable fecha
        doTicket.setClnId(Long.parseLong(formaCobros.getClnId()));
        doTicket.setCdskId(voUser.getCdskId());
        doTicket.setUserId(voUser.getUserId());
        doTicket.setPaylocId(voUser.getPaylocId());
        doTicket.setStatus(Constants.ACTIV);
        //TODO
        doTicket.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
        doTicket.setAmount(Double.parseDouble(formaCobros.getEfectivo()));
        
        //doTicket.setCashAmount(Double.parseDouble(formaCobros.getEfectivo()));
      /*  if (!"".equals(formaCobros.getEfectivo()) && 
            formaCobros.getEfectivo() != null)
            doTicket.setCashAmount(Double.parseDouble(formaCobros.getEfectivo()));
        if (!"".equals(formaCobros.getTarjeta()) && 
            formaCobros.getTarjeta() != null)
            doTicket.setCardAmount(Double.parseDouble(formaCobros.getTarjeta()));
        if (!"".equals(formaCobros.getCheque()) && 
            formaCobros.getCheque() != null)
            doTicket.setCheckAmount(Double.parseDouble(formaCobros.getCheque()));*/
        AplicaPagosMngr.insertHisTicket(doTicket, conGlobal);
        sesion.setAttribute("ticket", doTicket);
    }
    
    /**METODO 2.0
     * Función que inserta el en la tabla Historica de Tickets, el ticket que acaba de ser insertado por el pago, además
     * de poner en un atributo de la sesión el numero de ticket para su impresión posterior.
     * 
     * @param payment_master_id numero de pago padre
     * @param formaCobros forma que contiene datos
     * @param voUser Objetio que contiene los atributos de usuario
     * @param fecha Fecha a insertar
     * @param tipo tipo de pago efectuado (a una cuenta o a un folio)
     * @param sesion Session que estamos procesando.
     * @param conGlobal Tipo de conexion a utilizar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    private static void insertarTicketPago2(long payment_master_id, 
                                    CobrosForm formaCobros, UsersVO voUser, 
                                    Date fecha, String tipo, HttpSession sesion, 
                                    Connection conGlobal, PaysVO paysVO) throws SCAException {
        HisTicketDO doTicket = new HisTicketDO();
        DataObject doTmp = null;
        doTmp = paysVO;
        doTicket.setPaymentMasterId(payment_master_id);
        if ("cuenta".equals(tipo)) {
            doTicket.setAccId(Long.parseLong(formaCobros.getAccId()));
            doTicket.setPeriodBegin(((PaysVO)doTmp).getPeriodBegin());
            doTicket.setPeriodEnd(((PaysVO)doTmp).getPeriodEnd());
        } else if ("folio".equals(tipo)) {
            doTicket.setFolId(Long.parseLong(formaCobros.getFolId()));
            //se cambia para que el cliente pueda elegir su propia fecha y se anade la variable fecha
            doTicket.setPeriodBegin(fecha);
            doTicket.setPeriodEnd(fecha);
        }
        doTicket.setTotalAmount(Double.parseDouble(formaCobros.getTotalPagar()));
        doTicket.setPaymentAmountApplied(Double.parseDouble(formaCobros.getAmount()));
        doTicket.setPaymentAmount(Double.parseDouble(formaCobros.getMontoTotal()));
        //doTicket.setPaymentDate(dNow);
        doTicket.setPaymentDate(fecha);//se cambia para que el cliente pueda elegir su propia fecha y se anade la variable fecha
        doTicket.setClnId(Long.parseLong(formaCobros.getClnId()));
        doTicket.setCdskId(voUser.getCdskId());
        doTicket.setUserId(voUser.getUserId());
        doTicket.setPaylocId(voUser.getPaylocId());
        doTicket.setStatus(Constants.ACTIV);
        //TODO
        doTicket.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
        doTicket.setAmount(Double.parseDouble(formaCobros.getEfectivo()));
        
        //doTicket.setCashAmount(Double.parseDouble(formaCobros.getEfectivo()));
      /*  if (!"".equals(formaCobros.getEfectivo()) && 
            formaCobros.getEfectivo() != null)
            doTicket.setCashAmount(Double.parseDouble(formaCobros.getEfectivo()));
        if (!"".equals(formaCobros.getTarjeta()) && 
            formaCobros.getTarjeta() != null)
            doTicket.setCardAmount(Double.parseDouble(formaCobros.getTarjeta()));
        if (!"".equals(formaCobros.getCheque()) && 
            formaCobros.getCheque() != null)
            doTicket.setCheckAmount(Double.parseDouble(formaCobros.getCheque()));*/
        AplicaPagosMngr.insertHisTicket(doTicket, conGlobal);
        //sesion.setAttribute("ticket", doTicket);
    }


    /**
     * Función que obtienen los valores a pagar para cada una de las cuentas que serán pagadas de forma Múltiple
     * 
     * @param fCobros       forma que contiene datos
     * @param lAccounts     Lisa de cuentas a pagar
     * @param lPays         Lista con los pagos EMPRESA creados
     * @param voUser        Datos de usuario que esta realizando los pagos
     * @param request       Request que estamos procesando
     * @throws SQLException Lanza una excepcion en caso de error en la lógica
     */
    private void getValues(CobrosForm fCobros, List lAccounts, List lPays, UsersVO voUser, 
                           HttpServletRequest request, Date dNow
                          ) throws SQLException {
        for (Enumeration en = request.getParameterNames(); 
             en.hasMoreElements(); ) {
          try{ 
            // Obtenemos el nombre de los objetos que contiene descuentos.jsp
            String sTemp = en.nextElement().toString();
            if (sTemp.startsWith("empresa_")) {
                long cuenta = Long.parseLong(sTemp.replaceFirst("empresa_", ""));
                lAccounts.add(new Long(cuenta));
                String sValorEMPRESA = request.getParameter(sTemp);
                sValorEMPRESA = sValorEMPRESA.replaceFirst(",", "");
                sValorEMPRESA = sValorEMPRESA.replaceFirst(",", "");
                if (Double.parseDouble(sValorEMPRESA) != 0) {
                    PaysDO tempPay = new PaysDO();
                    tempPay.setUserId(voUser.getUserId());
                    tempPay.setPaylocId(voUser.getPaylocId());
                    //tempPay.setPayDate(dNow); Se cambia para que el cliente pueda elegir la fecha que el quiera
                    //tempPay.setPayDate(Constants.DATE_FORMAT.parse(fCobros.getFecha()));
                    String sHourNow = Constants.HOUR_FORMAT.format(dNow);
                    Date dTmp = Constants.REPORTS_FORMAT .parse(fCobros.getFecha()+ " " + sHourNow);
                    Date dPayment = new Timestamp( dTmp.getTime() );
                    //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
                    Date dValidPayment = AplicaPagosMngr.validateHourPayment( cuenta, 0L, dPayment);
                    log.debug("Fecha a validar: " + dPayment);
                    log.debug("Fecha validada: " + dValidPayment);
                    tempPay.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
                    tempPay.setPayAmountApplied(0);
                    tempPay.setPayStatus(Constants.POR_APLICAR);
                    tempPay.setStoreId(Constants.STORE_EMPRESA);
                    tempPay.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                    tempPay.setAccId(cuenta);
                    tempPay.setPayAmount(Double.parseDouble(sValorEMPRESA));
                   //tempPay.setPaymentType(fCobros.getPayTypeId());
                    tempPay.setPaymentSource(Constants.VENTANILLA);
                    if ("efectivo".equals(request.getParameter("tipoPagoMultiple"))) {
                        tempPay.setPaymentType(1);
                      
                    } else if ("tarjeta".equals(request.getParameter("tipoPagoMultiple"))) {
                        tempPay.setPaymentType(28);
                        tempPay.setVoucherNumber(request.getParameter("voucher"));
                        tempPay.setBankId(Long.parseLong(fCobros.getBankIdTarjeta()));
                    } else if ("cheque".equals(request.getParameter("tipoPagoMultiple"))) {
                        tempPay.setPaymentType(2);
                        tempPay.setCheckAccountNumber(request.getParameter("ccheque"));
                        tempPay.setBankId(Long.parseLong(fCobros.getBankIdCheque()));
                    }
                    //FIXME Obtener el periodo actual de la cuenta
                    tempPay.setCccPeriod( AplicaPagosMngr.getCurrentPeriod(cuenta, null) );
                    
                    lPays.add(tempPay);
                }
            }
        }catch (Exception e) {
        log.debug("*** FAAALLLLLLLLOOOOOOO ***");
        log.error(e.getMessage());
                       
                    }
        }
    }
    
    public static void hisError(String sErrorNum, String sError, Date dNow,String sOperacion, String sDescOper)throws SQLException, 
                                                         SCAException {
        //Inserta el error en la tabla historia<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
        HisErrorDO doError = new HisErrorDO();
        Connection con = null;
        try{
            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                   Constants.DO_SCHEMA, 
                                                   Constants.PASSWORD, 
                                                   Constants.DATASOURCE_NAME, 
                                                   Constants.DATA_SOURCE_CONNECTION, 
                                                   Constants.DRIVER);
        doError.setErrorNum(Long.parseLong(sErrorNum));
        doError.setErrorTxt(sError);
        doError.setFechaOperacion(dNow);
        doError.setOperacion(sOperacion);
        doError.setDescripcionOperacion(sDescOper);
        HisErrorDAO.insert(doError, con);
        con.commit();
        //
         } catch (SQLException e) {
             try {
                 con.rollback();
             } catch (SQLException f) {
                 throw new SCAException(f);
             }
             if(con!=null){
                 con.close();
             }
             throw new SCAException(e);
         }finally{
             if(con!=null){
                 con.close();
             }
         }
    }    
    
    public static void hisError(String sErrorNum, String sError, Date dNow,String sOperacion, String sDescOper, String localidad)throws SQLException, 
                                                         SCAException {
        //Inserta el error en la tabla historia<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
        HisErrorDO doError = new HisErrorDO();
        Connection con = null;
        try{
        	ConnectorVO conector = new ConnectorVO(localidad);
            con = DBConnector.getConnectionReadCommitted(conector.getUrl_Str(),
            		conector.getDoSchema(),
            		conector.getPassword(),
            		conector.getDataSourceName(),
            		conector.getDataSourceConnection(),
            		Constants.DRIVER);
        doError.setErrorNum(Long.parseLong(sErrorNum));
        doError.setErrorTxt(sError);
        doError.setFechaOperacion(dNow);
        doError.setOperacion(sOperacion);
        doError.setDescripcionOperacion(sDescOper);
        HisErrorDAO.insert(doError, con);
        con.commit();
        //
         } catch (SQLException e) {
             try {
                 con.rollback();
             } catch (SQLException f) {
                 throw new SCAException(f);
             }
             if(con!=null){
                 con.close();
             }
             throw new SCAException(e);
         }finally{
             if(con!=null){
                 con.close();
             }
         }
    }
    
    
  //FIXME
    public static long insertStatus(String accId, String userId, String folId, String localidad) throws SCAException, SQLException,
                                                         Exception{
        Date dNow=new Timestamp(System.currentTimeMillis());
        AccountStatusDO doRow = new AccountStatusDO();
        Connection con = null;
        long idAccProc= 0;
        try {
        	ConnectorVO conector = new ConnectorVO(localidad);
            con = DBConnector.getConnectionReadCommitted(conector.getUrl_Str(),
            		conector.getDoSchema(),
            		conector.getPassword(),
            		conector.getDataSourceName(),
            		conector.getDataSourceConnection(),
            		Constants.DRIVER);
            
            doRow.setAccId(accId == "" ? -1 : Long.parseLong(accId));
            doRow.setStatus(Constants.PAGO_ACTIVO);
            doRow.setDate(dNow);
            doRow.setAccUser(userId);
            doRow.setFolId(folId == "" ? -1 : Long.parseLong(folId));
            idAccProc = VentanillasMngr.getAccProcId(con);
            doRow.setId(idAccProc);
            AccountStatusDAO.insert( doRow, con);
            con.commit();
            
        } catch (Exception e) {
            log.error( "Error al insertar ACC_PROC_STATUS: " + e.getMessage() );
            try {
                con.rollback();
            } catch (SQLException f) {
                throw new SCAException(f);
            }
            if(con!=null){
                con.close();
            }
            throw e;
        }finally{
            if(con!=null){
                con.close();
            }
        }
        return idAccProc;
    }
    
    //FIXME
    public static long insertStatus(String accId, String userId, String folId) throws SCAException, SQLException,
                                                         Exception{
        Date dNow=new Timestamp(System.currentTimeMillis());
        AccountStatusDO doRow = new AccountStatusDO();
        Connection con = null;
        long idAccProc= 0;
        try {
            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR,
                                                   Constants.DO_SCHEMA,
                                                   Constants.PASSWORD,
                                                   Constants.DATASOURCE_NAME,
                                                   Constants.DATA_SOURCE_CONNECTION,
                                                   Constants.DRIVER);
            
            doRow.setAccId(accId == "" ? -1 : Long.parseLong(accId));
            doRow.setStatus(Constants.PAGO_ACTIVO);
            doRow.setDate(dNow);
            doRow.setAccUser(userId);
            doRow.setFolId(folId == "" ? -1 : Long.parseLong(folId));
            idAccProc = VentanillasMngr.getAccProcId(con);
            doRow.setId(idAccProc);
            AccountStatusDAO.insert( doRow, con);
            con.commit();
            
        } catch (Exception e) {
            log.error( "Error al insertar ACC_PROC_STATUS: " + e.getMessage() );
            try {
                con.rollback();
            } catch (SQLException f) {
                throw new SCAException(f);
            }
            if(con!=null){
                con.close();
            }
            throw e;
        }finally{
            if(con!=null){
                con.close();
            }
        }
        return idAccProc;
    }
    
    
    
    public static void updateStatus(String userId, String status, long payment_master_id, long id) throws Exception{
        AccountStatusDO doRow = new AccountStatusDO();
        AccountStatusDO doFilter = new AccountStatusDO();
        Connection con = null;
        try{
            con = DBConnector.getConnectionReadCommitted(Constants.URL_STR, 
                                                   Constants.DO_SCHEMA, 
                                                   Constants.PASSWORD, 
                                                   Constants.DATASOURCE_NAME, 
                                                   Constants.DATA_SOURCE_CONNECTION, 
                                                   Constants.DRIVER); 
            doRow.setPaymentMasterId(payment_master_id);
            doRow.setStatus(status);
            doFilter.setId(id);
            doFilter.setAccUser(userId);
            AccountStatusDAO.update(doRow, doFilter, con);  
            con.commit();
        } catch (Exception e) {
            log.error( "Error al actualizar ACC_PROC_STATUS: " + e.getMessage() );
            try {
                con.rollback();
            } catch (SQLException f) {
                throw new SCAException(f);
            }
            if(con!=null){
                con.close();
            }
            throw e;
        }finally{
            if(con!=null){
                con.close();
            }
        }
    }
    
    private static void printLog(String sLog, boolean bPrint){
        if(bPrint)
        log.debug("*****************"+sLog+"*******************");
    }
    
    
    //FIXME
    public static long applyPayment(CobrosForm formaCobros, UsersVO voUser, Date dNow, FormBase forma, Connection con, HttpSession sesion, PaysVO paysVO, String sSource
    		, String localidad, String userId, String extTransactionId) throws Exception {
        
        String sHourNow = Constants.HOUR_FORMAT.format(dNow);
        List listPays = new ArrayList();
        List listDetails = new ArrayList();
        List listMovs = new ArrayList();
        List listDetailsOuter = new ArrayList();
        UserSession us = new UserSession();
        us.setUserId(userId);
        
        //Llena los datos generales a insertar para un pago EMPRESA
        
        //Variable para almacenar el AccId y Cln_Id original que tiene la formaCobros en caso de que se cambie para PAYMENT_NOT_APPLIED
        String sFormAccId = formaCobros.getAccId();
        sStep = "3.1";
        PaysDO doTmp = new PaysDO();
        doTmp.setAccId(Long.parseLong(formaCobros.getAccId()));
        doTmp.setUserId(voUser.getUserId());
        doTmp.setPayAmountApplied(0);
        doTmp.setPaymentSource(sSource);
        doTmp.setPayStatus(Constants.POR_APLICAR);
        
        if(extTransactionId != null) {
        	doTmp.setExternalTransactionId(extTransactionId);
        }
        
        //FIXME Aqui se almacenan los nuevos campos de tabla payments
        
         if(formaCobros.getPayingAccount() != null && !formaCobros.getPayingAccount().equals("")){
             doTmp.setPayingAccount(formaCobros.getPayingAccount());
         }
         if(formaCobros.getOperationNumber() != null && !formaCobros.getOperationNumber().equals("")){
             doTmp.setOperationNumber(Long.parseLong(formaCobros.getOperationNumber()));
         }
        //doTmp.setPayDate(dNow); //Se cambia para que el cliente pueda elegir cualquier fecha de pago que elija
        
        doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
        Date dTmp = Constants.REPORTS_FORMAT .parse(formaCobros.getFecha()+ " " + sHourNow);
        Date dPayment = new Timestamp( dTmp.getTime() );
        //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
        Date dValidPayment = AplicaPagosMngr.validateHourPayment( Long.parseLong(formaCobros.getAccId()), 0L, dPayment, localidad);
              
        //log.debug("Fecha a validar: " + dPayment);
        //log.debug("Fecha validada: " + dValidPayment);
        
        doTmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
        doTmp.setPaylocId(voUser.getPaylocId());
        doTmp.setStoreId(Long.parseLong( formaCobros.getStoreId() ));
        //doTmp.setPaymentType(Constants.CARGA_ARCHIVO);
        PaysVO doView = findCuenta(buildFilterForFindCuenta(forma), con, localidad);
        
        doTmp.setCccPeriod( doView.getCccPeriod() );
         //Esta variable será considerada como deuda EMPRESA
         double amountEMPRESA_Last = doView.getTotalAmount1LastPeriod() + doView.getTotalAmount1TaxLastPeriod();
         double amountEMPRESA_Current = doView.getTotalAmount1CurrPeriod() + doView.getTotalAmount1TaxCurrPeriod();
        //Esta variable será £onsiderada como deuda Limpieza FIXME
        
        double amountOuter = doView.getTotalAmount2CurrPeriod() + doView.getTotalAmount2TaxCurrPeriod();
        
        double amount = Double.parseDouble(formaCobros.getAmount());
        double amountRecargo = 0;
        //boolean CobrarLimpieza = true;
        boolean pagoLimpieza = false;
        long payment_master_id = AplicaPagosMngr.getSecuenciaPagMaster(con, localidad);
        long lPaymentIdOuter = 0;        
        
        /*
        if ("false".equals(formaCobros.getCobroLimpieza()))
                CobrarLimpieza = false;
        */
         //Si el monto es menor, o igual a la deuda EMPRESA crea pagos unicamente para EMPRESA
         //En caso de que el monto mayor pero no se va a cobrar Limpieza, crea pagos unicamente para empresa
         if (amount < amountEMPRESA_Last) {
             listPays = crearPagos(doTmp, forma, amountEMPRESA_Last, false, localidad);
             amountRecargo = amount;
         } else if (amount == amountEMPRESA_Last) {
             listPays = crearPagos(doTmp, formaCobros, amountEMPRESA_Last, false, localidad);
             amountRecargo = amount;
         //} else if (amount > amountEMPRESA_Last && !CobrarLimpieza) {
          } else if (amount > amountEMPRESA_Last && amountOuter <= 0.0) {
             listPays =  crearPagos(doTmp, forma, amountEMPRESA_Current, true, localidad);
             amountRecargo = amountEMPRESA_Last;
         } else if (amount > amountEMPRESA_Last) { //Habilita Pagos Externo
                boolean createPaymentMaster = false;
                amountRecargo = amountEMPRESA_Last;
                //Si el monto es mayor a la deuda  EMPRESA y si se va a cobrar Limpieza, valida los posibles
                //escenarios que se puedan presentar, es decir, lleva a cabo la repartici?e dinero seg?n
                //las reglas de negocio
                List listPaysOuter = new ArrayList();
                List listMovsOuter = new ArrayList();
                //Llena los datos generales a insertar para un pago Limpieza
                PaymentsOuterDO dotTmpOuter = new PaymentsOuterDO();
                dotTmpOuter.setAccId(Long.parseLong(formaCobros.getAccId()));
                dotTmpOuter.setUserId(voUser.getUserId());
                dotTmpOuter.setStoreId(Long.parseLong(formaCobros.getStoreId()));
                dotTmpOuter.setPayDate( dValidPayment );
                dotTmpOuter.setPayAmountApplied(0);
                dotTmpOuter.setPayStatus(Constants.POR_APLICAR);
                dotTmpOuter.setStoreId(Long.parseLong( formaCobros.getStoreId()));
                dotTmpOuter.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
                dotTmpOuter.setPaylocId(voUser.getPaylocId());
                dotTmpOuter.setPaymentSource(sSource);
                dotTmpOuter.setCccPeriod( doView.getCccPeriod() );
                
                //Si no tiene deuda EMPRESA a la ultima facturaci?su saldo es 0) y ademá³ el monto es igual a 
                //la deuda Limpieza, el monto recibido se aplicará µnicamente a Limpieza.
                //será ¡plicado a Limpieza
                if ((amount <= (amountEMPRESA_Last + amountOuter)) && amountEMPRESA_Last == 0) {
                    listPaysOuter = crearPagosOuter(dotTmpOuter, formaCobros, amountOuter, localidad);
                    createPaymentMaster = true;
                }
                //Si el monto es igual a deuda EMPRESA + deuda Limpieza, reparte el monto correspondiente a cada
                //Sistema
                else if (amount == (amountEMPRESA_Last + amountOuter)) {
                    listPays = crearPagos(doTmp, formaCobros, amountEMPRESA_Last, false, localidad);
                    listPaysOuter = crearPagosOuter(dotTmpOuter, formaCobros, amountOuter, localidad);
                }
                //Si el monto es menor a deuda EMPRESA + deuda Limpieza, cubre primeramente a la deuda EMPRESA y el
                //monto restante se aplicará ¡ la deuda Limpieza
                else if (amount <  (amountEMPRESA_Last + amountOuter)) {
                    amountOuter = amount - amountEMPRESA_Last;
                    listPays = crearPagos(doTmp, formaCobros, amountEMPRESA_Last, false, localidad);
                    listPaysOuter = crearPagosOuter(dotTmpOuter, formaCobros, amountOuter, localidad);
                }
                //Si el monto es mayor a deuda EMPRESA + deuda Limpieza, cubre primeramente a la deuda Limpieza y
                //monto restante se aplicará ¡l Sistema EMPRESA, pues el monto restante  es mayor a la deuda EMPRESA
                else if (amount > (amountEMPRESA_Last + amountOuter)) {
                    amountEMPRESA_Last = amount - amountOuter;
                    listPaysOuter = crearPagosOuter(dotTmpOuter, formaCobros, amountOuter, localidad);
                    listPays = crearPagos(doTmp, formaCobros, amountEMPRESA_Last,  true, localidad);
                }
                listMovsOuter = AplicaPagosMngr.findMovements(formaCobros.getAccId(), Constants.SISTEMA_OUTER, con, localidad);
                AplicaPagosMngr.SaldarOuter(listMovsOuter, formaCobros.getAccId(), voUser, con, doTmp.getPayDate(), localidad);
                AplicaPagosMngr.SaldarOuter(listPaysOuter, listDetailsOuter, listMovsOuter, voUser, doTmp.getPayDate());
                lPaymentIdOuter = insertarPagosOuter(payment_master_id, listPaysOuter, listMovsOuter, listDetailsOuter, createPaymentMaster, con);
                if (listPaysOuter.size() > 0)
                        pagoLimpieza = true;
        }
        
        //Termina Pagos a externo
        
        listMovs = AplicaPagosMngr.findMovements(formaCobros.getAccId(), Constants.SISTEMA_EMPRESA, con, localidad);
        AplicaPagosMngr.SaldarEMPRESA(listMovs, formaCobros.getAccId(), voUser, con, doTmp.getPayDate(), localidad);
        AplicaPagosMngr.SaldarEMPRESA(listPays, listDetails, listMovs, voUser,doTmp.getPayDate());
        insertarPagosEMPRESA(payment_master_id, listPays, listDetails, listMovs, lPaymentIdOuter, con, localidad);
        insertarTicketPago(payment_master_id, formaCobros, voUser, doTmp.getPayDate(), "cuenta", sesion, con, paysVO, localidad);
        int iRet=0;
        /*
        //Valida existencia de Descuentos a Aplicar
        if(applyDiscounts.size() > 0){
                if( DiscountsMngr.applyDiscountsVentanillas(applyDiscounts, dNow, con))
                        log.debug("Descuento Aplicado a la cuenta");
        }*/
        //Valida que exista por lo menos un pago para EMPRESA o para Limpieza
        if (listPays.size() < 1 && !pagoLimpieza) {
        //if (listPays.size() < 1) {
            log.debug("Error al generar pagos de la cuenta: " + 
                      formaCobros.getAccId());
            throw new Exception("Error al generar los pagos");
        }
         //Obtiene de la sesion los datoas del cliente, en caso de que la cuenta se encuentre en Jurídico,
         //valida si puede o no quitarla.  
         PaysVO voTmp = paysVO ;         
         if (voTmp.getCacId() == 
             Constants.CAC_ID_CUENTAS_CONGELADAS || 
             voTmp.getCacId() == 
             Constants.CAC_ID_CUENTAS_DE_ORDEN) {
             // pago solo a EMPRESA, pago minimo en cantidad, pago minimo en porcentaje, saldo pendiente minimo
             AccountsDO doRow = new AccountsDO();
             AccountsDO doFilter = new AccountsDO();
             doRow.setCacId(Constants.CAC_ID_NORMAL);
             doRow.setLastUpdateDateTime(dNow);
             doRow.setLastUpdateUser(us.getUserId());
             doFilter.setAccId(voTmp.getAccId());
             AccountsDAO.update(doRow, doFilter, con, localidad);
         }
       
        if ("YES".equals(voTmp.getInLegal()))
            VentanillasMngr.accountInLegal(voTmp, voUser.getUserId(), con, localidad);
            
         //Entra si han terminado sus dias de gracia
         long diasGracia = 0;
         diasGracia = AplicaPagosMngr.getDiasGracia(voTmp.getAccId(),doTmp.getPayDate(), localidad);
         //log.debug("DIASGRACIA "+diasGracia );
         if (diasGracia < 0 && amountRecargo > 0) {
             //Contruye el movimiento a insertar y lo inserta.
             //-> Manda la conexión nula porque busca los saldos sin aplicar los pagos.
             CatCommercialCalendarVO  voFilter = new CatCommercialCalendarVO();  
             CatCommercialCalendarVO   voTemp = new CatCommercialCalendarVO();
                 
             voFilter = AplicaPagosMngr.getDatos(Long.parseLong(formaCobros.getAccId()), localidad);
             voTemp = AplicaPagosMngr.getDiasAtraso(voFilter, localidad);
             voTemp.setRetardo(diasGracia*-1);
              
             MovementsMngr.insertMovments(AplicaPagosMngr.buildRecargoMovement(Long.parseLong(formaCobros.getAccId()), 
                                                                               amountRecargo, 
                                                                               voUser.getUserId(),
                                                                               "VENTANILLA",
                                                                               payment_master_id,
                                                                               con,voTemp, localidad), true, con, localidad);
         }
       
        String pay="uno";
        //Si el estado de la toma de la cuenta esta limitado
        if(voTmp.getPipeStatus() == Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO){
            RezagoMngr.altaOrdenReconexionVentanillas(voTmp.getAccId(), voUser.getUserId(), voUser.getPaylocId(), doTmp.getPayDate(),pay, con, localidad);
        }
        double saldo = 0;
        PaysVO voFilter = new PaysVO();
        voFilter.setAccId(voTmp.getAccId());
        List lTmp = findAdeudo(voFilter,con,localidad);
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            PaysVO doRow = (PaysVO)i.next();
            saldo = doRow.getAdeudo();
           
        }
        
        double due=findMinAdeudo(localidad);
        //Omar Si la cuenta esta cortada y su saldo hasta last period es 0, se genera una orden de reconexión.
        if(voTmp.getPipeStatus() == Constants.STATUS_DISPOSITIVO_CORTADO && saldo <= due){
            RezagoMngr.altaOrdenReconexion(voTmp.getAccId(), voUser.getUserId(), voUser.getPaylocId(), doTmp.getPayDate(),pay, con, localidad);
        }
        //Si la cuenta tiene una orden de Corte, se cancela.
        RezagoMngr.cancelaOrdenCorteVentanillas(voTmp.getAccId(), voUser.getUserId(), dNow, con, localidad);
        return payment_master_id;
    }
    
    
    protected static List crearPagosOuter(PaymentsOuterDO doPay, FormBase forma, 
                                          double amountLimpieza, String localidad) throws SCAException {
            CobrosForm formaCobros = (CobrosForm)forma;
            List lRet = new ArrayList();

            try {
                //Dinero para EMPRESA y pago con EFECTIVO
                if (amountLimpieza > 0 && Double.parseDouble(formaCobros.getMontoEfectivo()) > 0) {
                    PaymentsOuterDO doTmp = (PaymentsOuterDO)DataObject.buildFromDO(doPay, new PaymentsOuterDO());
                    double saldoEfectivo = 0, amountEfectivo = 
                        Double.parseDouble(formaCobros.getMontoEfectivo());
                    if (amountLimpieza - amountEfectivo > 0) {
                        saldoEfectivo = amountEfectivo;
                        amountLimpieza -= amountEfectivo;
                    } else {
                        saldoEfectivo = amountLimpieza;
                        amountLimpieza = 0;
                    }
                    formaCobros.setMontoEfectivo(String.valueOf(amountEfectivo - saldoEfectivo));
                    doTmp.setPayAmount((((double)Math.round((saldoEfectivo) * 
                                                                            100)) / 100));
                    doTmp.setPayId(AplicaPagosMngr.getSecuenciaPagoOuter(null, localidad));
                    doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
                    //doTmp.setPaymentType(Constants.EFECTIVO); TOD
                    lRet.add(doTmp);
                }
                //Dinero para Limpieza y pago con TARJETA
                if (amountLimpieza > 0 && Double.parseDouble(formaCobros.getMontoTarjeta()) > 0) {
                    PaymentsOuterDO doTmp = (PaymentsOuterDO)DataObject.buildFromDO(doPay, new PaymentsOuterDO());
                    double saldoTarjeta = 0, amountTarjeta = 
                        Double.parseDouble(formaCobros.getMontoTarjeta());
                    if (amountLimpieza - amountTarjeta > 0) {
                        saldoTarjeta = amountTarjeta;
                        amountLimpieza -= amountTarjeta;
                    } else {
                        saldoTarjeta = amountLimpieza;
                        amountLimpieza = 0;
                    }
                    formaCobros.setMontoTarjeta(String.valueOf(amountTarjeta - 
                                                               saldoTarjeta));
                    doTmp.setVoucherNumber(formaCobros.getVoucher());
                    doTmp.setPayAmount((((double)Math.round((saldoTarjeta) * 
                                                            100)) / 100));
                    doTmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null, localidad));
                    doTmp.setBankId(Long.parseLong(formaCobros.getBankIdTarjeta()));
                    doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
                   // doTmp.setPaymentType(Constants.TARJETA); TODO aqui
                    lRet.add(doTmp);
                }

                //Dinero para EMPRESA y pago con cheque
                if (amountLimpieza > 0 && Double.parseDouble(formaCobros.getMontoCheque()) > 0) {
                    PaymentsOuterDO doTmp = 
                        (PaymentsOuterDO)DataObject.buildFromDO(doPay, new PaymentsOuterDO());
                    double saldoCheque = 0, amountCheque = 
                        Double.parseDouble(formaCobros.getMontoCheque());
                    if (amountLimpieza - amountCheque > 0) {
                        saldoCheque = amountCheque;
                        amountLimpieza -= amountCheque;
                    } else {
                        saldoCheque = amountLimpieza;
                        amountLimpieza = 0;
                    }
                    formaCobros.setMontoCheque(String.valueOf(amountCheque - 
                                                              saldoCheque));
                    doTmp.setCheckAccountNumber(formaCobros.getCcheques());
                    doTmp.setPayAmount((((double)Math.round((saldoCheque) * 100)) / 
                                        100));
                    doTmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null, localidad));
                    doTmp.setBankId(Long.parseLong(formaCobros.getBankIdCheque()));
                    doTmp.setVoucherNumber("");
                    doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
                   // doTmp.setPaymentType(Constants.CHEQUE);
                    lRet.add(doTmp);
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            log.debug(">>>>>>>>>> Pagos creados Limpieza --- ");
            return lRet;
        }
  
    /*
     * Función que manda insertar a las tablas correspondientes los Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos Limpieza
     * 
     * @param listPays2 Lista con Pagos a insertar
     * @param listMovs Lista con movimientos a actualizar
     * @param conGlobal tipo de Conexión a usar
     * @throws SCAException lanza excepción en caso de error en la lógica*/
     
    protected static long insertarPagosOuter(long paymentMasterId, List listPays2, 
                                         List listMovs, List listDetailsOuter, boolean createPaymentMaster,
                                         Connection conGlobal) throws SCAException {
        long lPaymentId = 0;
        lPaymentId = AplicaPagosMngr.insertPaymentsOuter(paymentMasterId, listPays2, createPaymentMaster, conGlobal);
        AplicaPagosMngr.insertPaymentsDetailsOuter(listDetailsOuter, conGlobal);
        AplicaPagosMngr.updateMovements(listMovs, conGlobal);
        return lPaymentId;
    }
    
    private static void insertarTicketPago(long payment_master_id, 
                                    CobrosForm formaCobros, UsersVO voUser, 
                                    Date fecha, String tipo, HttpSession sesion, 
                                    Connection conGlobal, PaysVO paysVO, String localidad) throws SCAException {
        HisTicketDO doTicket = new HisTicketDO();
        DataObject doTmp = null;
        doTmp = paysVO;
        
        doTicket.setPaymentMasterId(payment_master_id);
        if ("cuenta".equals(tipo)) {
            doTicket.setAccId(Long.parseLong(formaCobros.getAccId()));
            doTicket.setPeriodBegin(((PaysVO)doTmp).getPeriodBegin());
            doTicket.setPeriodEnd(((PaysVO)doTmp).getPeriodEnd());
        } else if ("folio".equals(tipo)) {
            doTicket.setFolId(Long.parseLong(formaCobros.getFolId()));
            //se cambia para que el cliente pueda elegir su propia fecha y se anade la variable fecha
            doTicket.setPeriodBegin(fecha);
            doTicket.setPeriodEnd(fecha);
        }
        doTicket.setTotalAmount(Double.parseDouble(formaCobros.getTotalPagar()));
        doTicket.setPaymentAmountApplied(Double.parseDouble(formaCobros.getAmount()));
        doTicket.setPaymentAmount(Double.parseDouble(formaCobros.getMontoTotal()));
        //doTicket.setPaymentDate(dNow);
        doTicket.setPaymentDate(fecha);//se cambia para que el cliente pueda elegir su propia fecha y se anade la variable fecha
        doTicket.setClnId(Long.parseLong(formaCobros.getClnId()));
        doTicket.setCdskId(voUser.getCdskId());
        doTicket.setUserId(voUser.getUserId());
        doTicket.setPaylocId(voUser.getPaylocId());
        doTicket.setStatus(Constants.ACTIV);
        //TODO
        doTicket.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
        doTicket.setAmount(Double.parseDouble(formaCobros.getEfectivo()));
        
        //doTicket.setCashAmount(Double.parseDouble(formaCobros.getEfectivo()));
      /*  if (!"".equals(formaCobros.getEfectivo()) && 
            formaCobros.getEfectivo() != null)
            doTicket.setCashAmount(Double.parseDouble(formaCobros.getEfectivo()));
        if (!"".equals(formaCobros.getTarjeta()) && 
            formaCobros.getTarjeta() != null)
            doTicket.setCardAmount(Double.parseDouble(formaCobros.getTarjeta()));
        if (!"".equals(formaCobros.getCheque()) && 
            formaCobros.getCheque() != null)
            doTicket.setCheckAmount(Double.parseDouble(formaCobros.getCheque()));*/
        AplicaPagosMngr.insertHisTicket(doTicket, conGlobal, localidad);
        if(sesion != null ){
            sesion.setAttribute("ticket", doTicket);
        }
    }
    
    protected static void insertarPagosEMPRESA(long paymentMasterId, List listPays, 
                                      List listDetails, List listMovs, long idPaymentOuter,
                                      Connection conGlobal, String localidad) throws SCAException {
        AplicaPagosMngr.insertPayments(paymentMasterId, listPays, idPaymentOuter, conGlobal, localidad);
        AplicaPagosMngr.insertPaymentsDetails(listDetails, conGlobal, localidad);
        AplicaPagosMngr.updateMovements(listMovs, conGlobal, localidad);
    }
    
    //metodo obtencion de Payment_Id
    public static String getPayment_Id(long payment_master, Connection con) throws SCAException, SQLException,
                                                         Exception {
        long paymid = AplicaPagosMngr.getPaymentID(con,payment_master);
        return String.valueOf(paymid);
        //return "";
    }
    
    public static long applyPaymentFolio(CobrosForm formaCobros, UsersVO voUser, Date dNow, FormBase forma, Connection con, HttpSession sesion, String sSourse) throws Exception {
        String sHourNow = Constants.HOUR_FORMAT.format(dNow);
        List listPays = new ArrayList();
        List listDetails = new ArrayList();
        List listMovs = new ArrayList();
        
        listMovs = AplicaPagosMngr.findFoliosMovements(formaCobros.getFolId(), con);
        ////Llena los datos generales a insertar para un pago a un Folio
        PaysDO doTmp = new PaysDO();
        doTmp.setFolId(Long.parseLong(formaCobros.getFolId()));
        doTmp.setUserId(voUser.getUserId());
        doTmp.setPayAmountApplied(0);
        doTmp.setPayStatus(sSourse);
        doTmp.setPaymentSource(Constants.VENTANILLA);
        //FIXME Aqui se almacenan los nuevos campos de tabla payments
         if(formaCobros.getPayingAccount() != null && !formaCobros.getPayingAccount().equals("")){
             doTmp.setPayingAccount(formaCobros.getPayingAccount());
         }
         if(formaCobros.getOperationNumber() != null && !formaCobros.getOperationNumber().equals("")){
             doTmp.setOperationNumber(Long.parseLong(formaCobros.getOperationNumber()));
         }
        //doTmp.setPayDate(dNow); Se cambia para que el cliente pueda elegir cualquier fecha de pago que elija
        doTmp.setPaymentType(Long.parseLong(formaCobros.getPayTypeId()));
         
        Date dTmp = Constants.REPORTS_FORMAT .parse(formaCobros.getFecha()+ " " + sHourNow);
        Date dPayment = new Timestamp( dTmp.getTime() );
        //Se valida que la hora que se va a ingresar sea mayor apagos que pudieran existir
        Date dValidPayment = AplicaPagosMngr.validateHourPayment( 0L, Long.parseLong(formaCobros.getFolId()), dPayment);
        //log.debug("Fecha a validar: " + dPayment);
        //log.debug("Fecha validada: " + dValidPayment);
        
        doTmp.setPayDate( dValidPayment ); //FIXME Agregar la hora al pago
        doTmp.setPaylocId(voUser.getPaylocId());
        doTmp.setStoreId(Long.parseLong( formaCobros.getStoreId() ));
        //doTmp.setPaymentType(Constants.CARGA_ARCHIVO);
        doTmp.setCccPeriod( Constants.COMERCIAL_CALENDAR_FORMAT.format(dNow) );
        //doTmp.setPaymentType(Constants.CARGA_ARCHIVO);
        
         double amountEMPRESA = Double.parseDouble(formaCobros.getAmount());
         listPays = crearPagos(doTmp, forma, amountEMPRESA, false);
          
         AplicaPagosMngr.SaldarFolio(listMovs, formaCobros.getFolId(), voUser, con, doTmp.getPayDate() );
         AplicaPagosMngr.SaldarFolio(listPays, listDetails, listMovs, voUser, doTmp.getPayDate());
         long payment_master_id = AplicaPagosMngr.getSecuenciaPagMaster(con);
         insertarPagosEMPRESA(payment_master_id, listPays, listDetails, listMovs, con);
         long tipoFolio = VentanillasMngr.getFolioType(formaCobros.getFolId(), con);
       
        if (tipoFolio == Constants.REQ_TYPE_CONTRATO)
            VentanillasMngr.liberarContrato(formaCobros.getFolId(), 
                                            listMovs, voUser, 
                                            con,doTmp.getPayDate() );
        else if (tipoFolio == Constants.REQ_TYPE_CANCELA_CONTRATO)
            VentanillasMngr.cancelacionCuenta(formaCobros.getFolId(), 
                                              Long.parseLong(formaCobros.getClnId()), 
                                              listMovs, voUser, 
                                              con);
        else if (tipoFolio == Constants.REQ_TYPE_CAMBIO_NOMBRE)
            VentanillasMngr.cambioNombreCuenta(formaCobros.getFolId(), 
                                               listMovs, 
                                               voUser, con);
        else if (tipoFolio == Constants.REQ_TYPE_CNA)
            VentanillasMngr.pagoCNA(formaCobros.getFolId(), 
                                    listMovs, voUser, con);
        else if (tipoFolio == Constants.REQ_TYPE_INSPECTION)
            VentanillasMngr.pagoInspeccion(formaCobros.getFolId(), 
                                           listMovs, voUser, 
                                           con);
        insertarTicketPago(payment_master_id, formaCobros, voUser, doTmp.getPayDate(), "folio", sesion, con);
        return payment_master_id;
    }
    
    
}
