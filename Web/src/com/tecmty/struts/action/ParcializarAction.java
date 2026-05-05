package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsVO;
import com.tecmty.db.bean.CatLevelsDiscountsVO;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.bean.HisPartialityDO;
import com.tecmty.db.bean.LegalDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.RetentionDO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.db.dao.HisPartialityDAO;
import com.tecmty.db.dao.LegalDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PayLocalizationsDAO;
import com.tecmty.db.dao.RetentionDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.ParcializarMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ParcializarForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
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
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class ParcializarAction extends ActionBase {
    private static Log log = LogFactory.getLog(ParcializarAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
        ActionErrors aes = getErrors(request);
        Date dNow = new Timestamp(System.currentTimeMillis());
        String sRet = "success";
        List regs = null;
        HttpSession sesion = 
            request.getSession(); //Obtenemos sesion del request
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        if (pager != null) {
            pager.setPager(null);
        }

        FormBase forma = (FormBase)form;
        UserSession user = getUser(request); // creamos UserSession

        if (forma.getAxn() == null) {
            sesion.setAttribute("parcialidad.cuentaparcializar", "NO");
        }

        if ("integraParcialidad".equals(forma.getAxn())) {
            try {
                ParcializarForm parForm = 
                    (ParcializarForm)forma; //traigo forma
                double sumaTotal = 0.00; //sumarizar pagos de forma
                int aux = 0;
                if(parForm.getPorcentaje().equals("0"))
                    aux = 1;
                for (int i = aux; i <= Long.parseLong(parForm.getPlazo()); i++) {
                    sumaTotal += 
                            Math.rint(Double.parseDouble(request.getParameter("cantidad" + 
                                                                              Long.toString(i))) * 
                                      100) / 100;
                }
                regs = 
HisPartialityDAO.getData(Long.parseLong(parForm.getAccId())); //obtengo cantidad adeudada
                if (regs.size() != 0) {
                    AccountsVO voRet = (AccountsVO)regs.get(0);
                    double cantredon = 
                        Math.rint(voRet.getCantidadPagar() * 100) / 100;
                    if (cantredon == 
                        Math.rint(sumaTotal * 100) / 100) //Valido si cantidad en pantalla es igual a la cantidad en base de datos
                    {
                        List nivelList = 
                            ParcializarMngr.getNivelUsuario(user.getUserId());
                        if (nivelList.size() != 0) {
                            CatLevelsDiscountsVO lDoTmp = 
                                (CatLevelsDiscountsVO)nivelList.get(0);
                            if (Long.parseLong(parForm.getPlazo()) <= 
                                lDoTmp.getLdiscMaximumPartial()) { //Verifico que no me paso de mi plazoMaximo
                                /* if (Double.parseDouble(parForm.getPorcentaje()) >=
                                    lDoTmp.getLdiscPercentPartial() &&
                                    Double.parseDouble(request.getParameter("cantidad0")) >=
                                    cantredon *
                                    (lDoTmp.getLdiscPercentPartial() /
                                     100))*/
                                //FIXME Validar este tema de cantidad0
                                double cantidadCero = 0;
                                if(request.getParameter("cantidad0") != null)
                                    cantidadCero = Double.parseDouble(request.getParameter("cantidad0"));
                                if (Double.parseDouble(parForm.getPorcentaje()) >= 
                                    cantredon * 
                                    (lDoTmp.getLdiscPercentPartial() / 100) && 
                                    cantidadCero >= 
                                    cantredon * 
                                    (lDoTmp.getLdiscPercentPartial() / 
                                     100)) { //Verifico si usuario no asigna % de enganche menor al permitido
                                    PayLocalizationsDO doPAYLOC = 
                                        (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                                    if (doPAYLOC.getPaylocId() != 
                                        0) { //VERIFICO SI LA LOCALIDAD ES VALIDA
                                        //----------VERIFICAMOS QUE LAS FECHAS NO SEAN ANTERIORES AL DIA ACTUAL
                                        boolean bFecha = true;
                                        try {
                                            Calendar calendar = 
                                                Calendar.getInstance();
                                            String fechaDeHoy = 
                                                String.valueOf(calendar.get(Calendar.DATE)) + 
                                                "/" + 
                                                String.valueOf(calendar.get(Calendar.MONTH) + 
                                                               1) + "/" + 
                                                String.valueOf(calendar.get(Calendar.YEAR));
                                            Date today = 
                                                Constants.DATE_FORMAT.parse(fechaDeHoy);
                                            for (int i = aux; 
                                                 i <= Long.parseLong(parForm.getPlazo()); 
                                                 i++) {
                                                Date dtmp = 
                                                    Constants.DATE_FORMAT.parse(request.getParameter("fechaVen" + 
                                                                                                     Long.toString(i)));
                                                if (today.after(dtmp)) {
                                                    bFecha = false;
                                                }
                                            }
                                        } catch (ParseException e) {
                                            log.error(e);
                                            aes.add("mensajeDeError", 
                                                    new ActionMessage("parcializar.error"));
                                            saveErrors(request, aes);
                                            sRet = "error";
                                            bFecha = false;
                                        }

                                        if (bFecha) {
                                            //---lleno DO PARA INSERTAR EN HIS_PARTIALITY---
                                            HisPartialityDO hpDO = 
                                                new HisPartialityDO();
                                            if (parForm.getComentarios() != 
                                                null && 
                                                parForm.getComentarios() != "")
                                                hpDO.setHparComments(parForm.getComentarios());
                                            hpDO.setHparApplyPeriod(voRet.getMesFacturado());
                                            hpDO.setAccId(Long.parseLong(parForm.getAccId()));
                                            hpDO.setCreatedDatetime(dNow);
                                            hpDO.setCreatedUser(user.getUserId());
                                            hpDO.setHparComments(parForm.getComentarios());
                                            hpDO.setHparId(ParcializarMngr.getHparIdSeq());
                                            hpDO.setHparStatus(Constants.ACTIV);
                                            hpDO.setLastUpdateDatetime(dNow);
                                            hpDO.setLastUpdateUser(user.getUserId());
                                            hpDO.setPaymentLocId(doPAYLOC.getPaylocId());
                                            hpDO.setHparHitch( cantidadCero );
                                            hpDO.setHparTotal(Math.rint(sumaTotal * 
                                                                        100) / 
                                                              100);
                                            String periodo = 
                                                ParcializarMngr.getCurrentPeriod(hpDO.getAccId());
                                            //---Generamos lista de movimientos a insertar----
                                            List lMovsInsertar = 
                                                new ArrayList();
                                            for (int i = aux; 
                                                 i <= Long.parseLong(parForm.getPlazo()); 
                                                 i++) {
                                                MovementsDO movDO = 
                                                    new MovementsDO();
                                                movDO.setAccId(Long.parseLong(parForm.getAccId()));
                                                movDO.setConId(Constants.CON_ID_PARCIALIDAD);
                                                movDO.setCreatedDateTime(dNow);
                                                movDO.setCreatedUser(user.getUserId());
                                                //movDO.setHparId(hpDO.getHparId());
                                                movDO.setLastUpdateDateTime(dNow);
                                                movDO.setLastUpdateUser(user.getUserId());
                                                movDO.setMovAmountDiscount(0);
                                                movDO.setMovAmountPaid(0);
                                                movDO.setMovAmountTax1(0);
                                                movDO.setMovAmountTax2(0);
                                                movDO.setMovAmountTax3(0);
                                                movDO.setMovApplyPeriod(periodo);
                                                long mesPeriodo = 
                                                    Long.parseLong(periodo.substring(4));
                                                long añoPeriodo = 
                                                    Long.parseLong(periodo.substring(0, 
                                                                                     4));
                                                if (mesPeriodo == 12) {
                                                    mesPeriodo = 1;
                                                    añoPeriodo++;
                                                } else
                                                    mesPeriodo++;
                                                if (mesPeriodo < 10)
                                                    periodo = 
                                                            Long.toString(añoPeriodo) + 
                                                            "0" + 
                                                            Long.toString(mesPeriodo);
                                                else
                                                    periodo = 
                                                            Long.toString(añoPeriodo) + 
                                                            Long.toString(mesPeriodo);
                                                try {
                                                    movDO.setMovDate(Constants.DATE_FORMAT.parse(request.getParameter("fechaVen" + 
                                                                                                                      Long.toString(i))));
                                                } catch (ParseException e) {
                                                    log.error(e);
                                                    aes.add("mensajeDeError", 
                                                            new ActionMessage("parcializar.error"));
                                                    saveErrors(request, aes);
                                                    sRet = "error";
                                                }
                                                movDO.setMovDescription("P " + 
                                                                        String.valueOf(hpDO.getHparId()) + 
                                                                        " " + 
                                                                        String.valueOf(i) + 
                                                                        "/" + 
                                                                        parForm.getPlazo());
                                                movDO.setMovId(MovementsDAO.getMovementID());
                                                /**INICIO** Se Agrego para Desglozar Parcialidad ******/ //FIXME
                                                List lTaxes = 
                                                    (List)sesion.getAttribute("parcializar.Porcentaje");
                                                String s = 
                                                    (lTaxes.get(0)).toString();
                                                movDO.setSeqParent(i);
                                                movDO.setHparIdParent(hpDO.getHparId());
                                                movDO.setMovPercentTax1(Long.parseLong(s));
                                                movDO.setMovPercentTax2(0);
                                                movDO.setMovPercentTax3(0);
                                                movDO.setMovTotal(Math.rint(Double.parseDouble(request.getParameter("cantidad" + 
                                                                                                                    Long.toString(i))) * 
                                                                            100) / 
                                                                  100);
                                                List lMovDesglosado = 
                                                    ParcializarMngr.getCantidadDesglosada(movDO.getMovTotal(), 
                                                                                          movDO.getMovPercentTax1());
                                                movDO.setMovPrice(Double.parseDouble(Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lMovDesglosado.get(0))));
                                                movDO.setMovAmountTax1(Double.parseDouble(Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lMovDesglosado.get(1))));
                                                movDO.setMovQuantity(1);
                                                movDO.setMovSubtotal(movDO.getMovPrice());
                                                /**FIN** Se Agrego para Desglozar Parcialidad ******/
                                                if (movDO.getMovTotal() == 0)
                                                    movDO.setMovsId(Constants.STATUS_PAGADO);
                                                else
                                                    movDO.setMovsId(Constants.STATUS_SALDO_PENDIENTE);

                                                lMovsInsertar.add(movDO);
                                            }
                                            //---Generamos lista de movimientos a hacer update---
                                            List lMovsAgua = 
                                                ParcializarMngr.getMovsAgua(hpDO.getAccId());
                                            // List lMovsLimpieza = 
                                            //     ParcializarMngr.getMovsLimpieza(hpDO.getAccId());

                                            try {
                                                Connection con;
                                                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                                                try {
                                                    HisPartialityDAO.insert(hpDO, 
                                                                            con);
                                                    for (Iterator i = 
                                                         lMovsInsertar.iterator(); 
                                                         i.hasNext(); ) {
                                                        MovementsDO movNewDO = 
                                                            (MovementsDO)i.next();
                                                        MovementsDAO.insert(movNewDO, 
                                                                            con);
                                                    }
                                                    long contadorUpdates = 0;
                                                    for (Iterator i = 
                                                         lMovsAgua.iterator(); 
                                                         i.hasNext(); ) {
                                                        MovementsDO doMovsFilter = 
                                                            (MovementsDO)i.next();
                                                        MovementsDO doMovsNewVal = 
                                                            new MovementsDO();
                                                        doMovsNewVal.setMovsId(Constants.STATUS_MONTO_CANCELADO_PARCIALIDAD);
                                                        doMovsNewVal.setHparId(hpDO.getHparId());
                                                        doMovsNewVal.setLastUpdateDateTime(dNow);
                                                        doMovsNewVal.setLastUpdateUser(user.getUserId());
                                                        contadorUpdates = 
                                                                contadorUpdates + 
                                                                MovementsDAO.update(doMovsNewVal, 
                                                                                    doMovsFilter, 
                                                                                    con);
                                                    }
                                                    //   for (Iterator i = 
                                                    //        lMovsLimpieza.iterator(); 
                                                    //        i.hasNext(); ) {
                                                    //       MovementsDO doMovsFilter = 
                                                    //           (MovementsDO)i.next();
                                                    //       MovementsDO doMovsNewVal = 
                                                    //           new MovementsDO();
                                                    //       doMovsNewVal.setMovsId(Constants.STATUS_MONTO_CANCELADO_PARCIALIDAD);
                                                    //       doMovsNewVal.setHparIdId(hpDO.getHparId());
                                                    //       doMovsNewVal.setLastUpdateDateTime(dNow);
                                                    //       doMovsNewVal.setLastUpdateUser(user.getUserId());
                                                    //       contadorUpdates = 
                                                    //               contadorUpdates + 
                                                    //               MovementsDAO.update(doMovsNewVal, 
                                                    //                                   doMovsFilter, 
                                                    //                                   con);
                                                    //  }
                                                    // if (contadorUpdates == (lMovsLimpieza.size() + lMovsAgua.size())) {
                                                    if (contadorUpdates == 
                                                        lMovsAgua.size()) {
                                                        con.commit();
                                                        //---------------------------------------------------       
                                                        //--Usamos un StringBuffer para generar la descripcion a insertar--
                                                        StringBuffer sbDtrDescription = 
                                                            new StringBuffer("USER_ID=");
                                                        sbDtrDescription.append(user.getUserId());
                                                        sbDtrDescription.append("&P_ACC_ID=");
                                                        sbDtrDescription.append(hpDO.getAccId()); //fecha de inicio
                                                        sbDtrDescription.append("&P_CON_ID=");
                                                        sbDtrDescription.append(Constants.CON_ID_PARCIALIDAD); //fecha del cierre
                                                        sbDtrDescription.append("&P_PAGADO=");
                                                        sbDtrDescription.append(Constants.PAGADO_0); //puedo usar cualquiera el cdsk_id debe ser el mismo
                                                        sbDtrDescription.append("&P_HPAR_ID=");
                                                        sbDtrDescription.append(hpDO.getHparId());
                                                        sbDtrDescription.append("&P_MOVS_ID=");
                                                        sbDtrDescription.append(Constants.STATUS_MONTO_CANCELADO_PARCIALIDAD);
                                                        //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                                                        DtReportsDO dtRepDO = 
                                                            new DtReportsDO();
                                                        log.debug("dtrDescripcion->"+sbDtrDescription.toString());
                                                        dtRepDO.setDtrDescription(sbDtrDescription.toString());
                                                        dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                                                        log.debug(String.valueOf(dtRepDO.getDtrId()));
                                                        DtReportsDAO.insert(dtRepDO, 
                                                                            null);
                                                        String REPORTE_PARCIALIDADES_PATH = "?" + sesion.getAttribute("DBUSR_REPORTS") + "&report=" + sesion.getAttribute("REP_PREFIX_NAME")  + "REP14_PARCIALIDADES.rdf";
                                                        REPORTE_PARCIALIDADES_PATH += "&destype=CACHE&desformat=PDF&p_dtr_id=";
                                                        StringBuffer sbuffer = 
                                                            new StringBuffer(ConstantsMngr.getServiceReportsPath(null)+REPORTE_PARCIALIDADES_PATH);
                                                        sbuffer.append(dtRepDO.getDtrId());
                                                        response.setStatus(301);
                                                        response.setHeader("Location", 
                                                                           sbuffer.toString());
                                                        response.setHeader("Connection", 
                                                                           "close");
                                                        //-------------------------------------------------------        
                                                    } else {
                                                        aes.add("mensajeDeError", 
                                                                new ActionMessage("parcializar.cambioDatos"));
                                                        saveErrors(request, 
                                                                   aes);
                                                        request.removeAttribute("lista.parcialidades");
                                                        con.rollback();
                                                        sRet = "error";
                                                    }

                                                } catch (Exception e) {
                                                    aes.add("mensajeDeError", 
                                                            new ActionMessage("parcializar.error"));
                                                    saveErrors(request, aes);
                                                    request.removeAttribute("lista.parcialidades");
                                                    con.rollback();
                                                    sRet = "error";
                                                    log.error(e.getMessage());
                                                } finally {
                                                    if (con != null)
                                                        con.close();
                                                    sesion.removeAttribute("parcializar.Porcentaje");
                                                }
                                            } catch (SQLException e) {
                                                log.error(e.getMessage());
                                                aes.add("mensajeDeError", 
                                                        new ActionMessage("parcializar.error"));
                                                saveErrors(request, aes);
                                                sRet = "error";
                                            }
                                        } else {
                                            aes.add("mensajeDeError", 
                                                    new ActionMessage("parcializar.fechaInvalida"));
                                            saveErrors(request, aes);
                                            sRet = "error";
                                        }

                                    } else {
                                        aes.add("mensajeDeError", 
                                                new ActionMessage("parcializar.locInvalida"));
                                        saveErrors(request, aes);
                                        request.removeAttribute("lista.parcialidades");
                                        sRet = "error";
                                    }
                                } //cierra if que verifica si usuario no asigna % de enganche menor al permitido
                                else {
                                    aes.add("mensajeDeError", 
                                            new ActionMessage("parcializar.minimoenganche"));
                                    saveErrors(request, aes);
                                    request.removeAttribute("lista.parcialidades");
                                    sRet = "error";
                                }
                            } //cierro if que verifica que no me paso de Plazo Maximo
                            else {
                                aes.add("mensajeDeError", 
                                        new ActionMessage("parcializar.maximoplazo"));
                                saveErrors(request, aes);
                                request.removeAttribute("lista.parcialidades");
                                sRet = "error";
                            }
                        } //cierro if que verficia si tengo nivel asignado
                        else {
                            aes.add("mensajeDeError", 
                                    new ActionMessage("parcializar.sinnivel"));
                            saveErrors(request, aes);
                            request.removeAttribute("lista.parcialidades");
                            sRet = "error";
                        }
                    } else {
                        aes.add("mensajeDeError", 
                                new ActionMessage("parcializar.malcantidad"));
                        saveErrors(request, aes);
                        request.removeAttribute("lista.parcialidades");
                        sRet = "error";
                    }

                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("parcializar.error"));
                saveErrors(request, aes);
                sRet = "error";
            }

        }

        if ("generaPagos".equals(forma.getAxn())) {
            List lTmp = new ArrayList();
            ParcializarForm parForm = (ParcializarForm)forma;
            try {

                regs = 
HisPartialityDAO.getData(Long.parseLong(parForm.getAccId())); //obtengo cantidad adeudada
                if (regs.size() != 0) {
                    AccountsVO voRet = (AccountsVO)regs.get(0);
                    if (voRet.getCantidadPagar() > 0) {
                        //if (Double.parseDouble(parForm.getPorcentaje())<100)
                        //{} YA NO VALIDO QUE EL PORCENTAJE SEA MENOR A 100 PORQUE LO VALIDAMOS DESDE SCRIPT
                        //double enganche = Double.parseDouble(parForm.getPorcentaje()) / 100; //obtengo % de enganche
                        double enganche = 
                            Double.parseDouble(parForm.getPorcentaje());
                        /**INICIO** Se Agrego para Desglozar Parcialidad ******/
                        long lPorcentaje = 
                            Math.round((voRet.getTotalAmount1TaxLastPeriod() / 
                                        voRet.getTotalAmount1LastPeriod()) * 
                                       100);
                        List lTax = new ArrayList();
                        lTax.add(new Long(lPorcentaje));
                        sesion.setAttribute("parcializar.Porcentaje", 
                                            (Object)lTax);
                        /**FIN** Se Agrego para Desglozar Parcialidad ******/
                        //enganche = enganche * voRet.getCantidadPagar(); //obtengo la cantidad de enganche
                        double cantidadmensual = 
                            (voRet.getCantidadPagar() - enganche) / 
                            Long.parseLong(parForm.getPlazo());
                        String decimales = 
                            String.valueOf(cantidadmensual); //paso a string la cantidad mensual
                        decimales = 
                                decimales.substring(decimales.indexOf(".")); //me quedo con los decimales
                        String enteros = 
                            String.valueOf(cantidadmensual); //paso a string la cantidad mensual
                        enteros = 
                                enteros.substring(0, enteros.indexOf(".")); //me quedo con los enteros
                        //enganche = enganche + (Double.parseDouble(decimales) * Long.parseLong(parForm.getPlazo())); //sumamos decimales a enganche
                        cantidadmensual = Double.parseDouble(enteros);
                        Calendar cal = Calendar.getInstance();
                        long lInicial = cal.get(Calendar.DATE);
                        long lMes = cal.get(Calendar.MONTH) + 1;
                        long lAno = cal.get(Calendar.YEAR);
                        if (lMes > 12) { //Verifico si salto año
                            lMes = lMes - 12;
                            lAno++;
                        }
                        String dia = Long.toString(lInicial);
                        String mes = Long.toString(lMes);
                        String ano = Long.toString(lAno);
                        //Generamos primer elemento de lista que es el enganche con fecha de hoy
                        //Se genera solo si el enganche es diferente de 0
                        if(enganche != 0){
                            //Agrega valor a request para indicar que tiene abono
                            request.setAttribute("conAbono","OK");
                            HashMap hmITmp = 
                                new HashMap(); //Hasmap para guardar datos enganche
                            if (lInicial < 10)
                                dia = "0" + dia;
                            if (lMes < 10)
                                mes = "0" + mes;
                            hmITmp.put("fechaVen", dia + "/" + mes + "/" + ano);
                            hmITmp.put("cantidad", 
                                       Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(enganche));
                            /**INICIO** Se Agrego para Desglozar Parcialidad ******/
                            List lEngancheDesglosado = 
                                ParcializarMngr.getCantidadDesglosada(enganche, 
                                                                      lPorcentaje);
                            hmITmp.put("subtotal", 
                                       Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lEngancheDesglosado.get(0)));
                            hmITmp.put("taxes", 
                                       Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lEngancheDesglosado.get(1)));
                            hmITmp.put("porcentajeIva", 
                                       Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lPorcentaje));
                            /**FIN** Se Agrego para Desglozar Parcialidad ******/
                            lTmp.add((Object)hmITmp);
                        }
                        //Ahora generamos N elementos de pagos dependiendo del plazo, todos postfechados
                        long var = 1;
                        for (long i = 0; 
                             i < Long.parseLong(parForm.getPlazo()); i++) {
                            long lDia = lInicial;
                            lMes++;
                            if (lMes > 12) { //Verifico si salto año
                                lMes = lMes - 12;
                                lAno++;
                            }
                            if (lMes == 2 && lDia > 28)
                                if (lAno % 4 == 0 && 
                                    ((lAno % 100 != 0) || (lAno % 400 == 0)))
                                    lDia = 29;
                                else
                                    lDia = 28;
                            if (lDia == 31 && 
                                (lMes == 4 || lMes == 6 || lMes == 9 || 
                                 lMes == 11))
                                lDia = 30;
                            dia = Long.toString(lDia);
                            mes = Long.toString(lMes);
                            ano = Long.toString(lAno);
                            if (lDia < 10)
                                dia = "0" + dia;
                            if (lMes < 10)
                                mes = "0" + mes;
                            HashMap hmTmp = new HashMap();
                            hmTmp.put("fechaVen", dia + "/" + mes + "/" + ano);
                            if (var == 1) {
                                hmTmp.put("cantidad", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(cantidadmensual + 
                                                                                              (Double.parseDouble(decimales) * 
                                                                                               Long.parseLong(parForm.getPlazo()))));
                                /**INICIO** Se Agrego para Desglozar Parcialidad ******/
                                List lParcialidadDesglosada = 
                                    ParcializarMngr.getCantidadDesglosada(cantidadmensual + 
                                                                          (Double.parseDouble(decimales) * 
                                                                           Long.parseLong(parForm.getPlazo())), 
                                                                          lPorcentaje);
                                //ParcializarMngr.getCantidadDesglosada(Double.parseDouble(Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(cantidadmensual + (Double.parseDouble(decimales) * Long.parseLong(parForm.getPlazo())))), lPorcentaje);                            
                                hmTmp.put("subtotal", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lParcialidadDesglosada.get(0)));
                                hmTmp.put("taxes", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lParcialidadDesglosada.get(1)));
                                hmTmp.put("porcentajeIva", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lPorcentaje));
                                /**FIN** Se Agrego para Desglozar Parcialidad ******/
                                var = 2;
                            } else {
                                hmTmp.put("cantidad", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(cantidadmensual));
                                /**INICIO** Se Agrego para Desglozar Parcialidad ******/
                                List lParcialidadDesglosada = 
                                    ParcializarMngr.getCantidadDesglosada(cantidadmensual, 
                                                                          lPorcentaje);
                                hmTmp.put("subtotal", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lParcialidadDesglosada.get(0)));
                                hmTmp.put("taxes", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lParcialidadDesglosada.get(1)));
                                hmTmp.put("porcentajeIva", 
                                          Constants.CURRENCY_FORMAT_WITHOUT_SIGN_COMMA.format(lPorcentaje));
                                /**FIN** Se Agrego para Desglozar Parcialidad ******/
                            }
                            lTmp.add((Object)hmTmp);
                        }
                        request.setAttribute("lista.parcialidades", 
                                             (Object)lTmp);
                        if (sesion.getAttribute("ParcializarJuridico").equals("true"))
                            forma.setAxn("findAccountJuridico");
                        else
                            forma.setAxn("findAccount");
                    } else {
                        aes.add("mensajeDeError", 
                                new ActionMessage("parcializar.malcantidad"));
                        saveErrors(request, aes);
                        request.removeAttribute("lista.parcialidades");
                    }
                }

            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("parcializar.error"));
                saveErrors(request, aes);
            }
        }
        if ("findAccountJuridico".equals(forma.getAxn())) {
            sesion.setAttribute("ParcializarJuridico", "true");
            ParcializarForm parForm = (ParcializarForm)forma;
            try {
                long contador = 
                    HisPartialityDAO.getParcialidadPendiente(Long.parseLong(parForm.getAccId()));
                if (contador > 0) {
                    //request.setAttribute("parcialidad.parcialidadExistente",Constants.PARCIDALIDAD_PENDIENTE);
                    aes.add("parcializar.cuentaparcialidad", 
                            new ActionMessage("parcializar.cuentaparcialidad"));
                    saveErrors(request, aes);
                    sesion.setAttribute("parcializar.cuentaparcialidad", "OK");
                } else
                    sesion.setAttribute("parcializar.cuentaparcialidad", "NO");
                RetentionDO retentionFilter = new RetentionDO();
                retentionFilter.setAccId(Long.parseLong(parForm.getAccId()));
                retentionFilter.setRetnStatus(Constants.RETENIDA);
                List regsRetention = 
                    RetentionDAO.select(retentionFilter, (RetentionDO)null, 
                                        null);
                if (regsRetention.size() == 0) {
                    regs = 
HisPartialityDAO.getData(Long.parseLong(parForm.getAccId()));
                    if (regs.size() != 0) {
                        AccountsVO voRet = (AccountsVO)regs.get(0);
                        if (voRet.getMesFacturado().substring(4).equals("01"))
                            voRet.setMesFacturado("Enero");
                        else if (voRet.getMesFacturado().substring(4).equals("02"))
                            voRet.setMesFacturado("Febrero");
                        else if (voRet.getMesFacturado().substring(4).equals("03"))
                            voRet.setMesFacturado("Marzo");
                        else if (voRet.getMesFacturado().substring(4).equals("04"))
                            voRet.setMesFacturado("Abril");
                        else if (voRet.getMesFacturado().substring(4).equals("05"))
                            voRet.setMesFacturado("Mayo");
                        else if (voRet.getMesFacturado().substring(4).equals("06"))
                            voRet.setMesFacturado("Junio");
                        else if (voRet.getMesFacturado().substring(4).equals("07"))
                            voRet.setMesFacturado("Julio");
                        else if (voRet.getMesFacturado().substring(4).equals("08"))
                            voRet.setMesFacturado("Agosto");
                        else if (voRet.getMesFacturado().substring(4).equals("09"))
                            voRet.setMesFacturado("Septiembre");
                        else if (voRet.getMesFacturado().substring(4).equals("10"))
                            voRet.setMesFacturado("Octubre");
                        else if (voRet.getMesFacturado().substring(4).equals("11"))
                            voRet.setMesFacturado("Noviembre");
                        else
                            voRet.setMesFacturado("Diciembre");
                        voRet.setMes(Constants.MONTH_DATE_FORMAT.format(dNow));
                        request.setAttribute("busquedaAccount", voRet);
                    }
                } else {
                    { //LA CUENTA ESTA RETENIDA 
                        PayLocalizationsDO payLocalizationDO = 
                            new PayLocalizationsDO();
                        payLocalizationDO.setPaylocId(((RetentionDO)regsRetention.get(0)).getPaymentLocId());
                        UsersDO usersDO = new UsersDO();
                        usersDO.setUserId(((RetentionDO)regsRetention.get(0)).getUserId());
                        UsersDO usersTmpoDO = 
                            (UsersDO)UsersDAO.select(usersDO, null, 
                                                     null).get(0);
                        String nombreCompleto = "";
                        if (usersTmpoDO.getName() != null)
                            nombreCompleto = 
                                    nombreCompleto + usersTmpoDO.getName();
                        if (usersTmpoDO.getLastName1() != null)
                            nombreCompleto = 
                                    nombreCompleto + " " + usersTmpoDO.getLastName1();
                        if (usersTmpoDO.getLastName2() != null)
                            nombreCompleto = 
                                    nombreCompleto + " " + usersTmpoDO.getLastName2();
                        aes.add("mensajeDeError", 
                                new ActionMessage("retencionCuenta.retenida", 
                                                ((PayLocalizationsDO)PayLocalizationsDAO.select(payLocalizationDO, 
                                                                                                null, 
                                                                                                null).get(0)).getPaylocDescription(), 
                                                nombreCompleto));
                        saveErrors(request, aes);
                        sRet = "toIndex";
                    }
                }
                regs = 
HisPartialityDAO.getData(Long.parseLong(parForm.getAccId()));
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("parcializar.error"));
                saveErrors(request, aes);
            }
        }
        if ("findAccount".equals(forma.getAxn())) {
            sesion.setAttribute("ParcializarJuridico", "false");
            ParcializarForm parForm = (ParcializarForm)forma;

            try {
                RetentionDO retentionFilter = new RetentionDO();
                retentionFilter.setAccId(Long.parseLong(parForm.getAccId()));
                retentionFilter.setRetnStatus(Constants.RETENIDA);
                List regsRetention = 
                    RetentionDAO.select(retentionFilter, (RetentionDO)null, 
                                        null);
                LegalDO doFilterJur = new LegalDO();
                doFilterJur.setAccId(Long.parseLong(parForm.getAccId()));
                doFilterJur.setStatus(Constants.ACTIV);
                List regsJuridico = LegalDAO.select(doFilterJur, null, null);
                if (regsJuridico.size() == 0) { //La cuenta no esta en juridico
                    if (regsRetention.size() == 0) {
                        regs = 
HisPartialityDAO.getData(Long.parseLong(parForm.getAccId()));
                        if (regs.size() != 0) {
                            AccountsVO voRet = (AccountsVO)regs.get(0);
                            if (voRet.getMesFacturado().substring(4).equals("01"))
                                voRet.setMesFacturado("Enero");
                            else if (voRet.getMesFacturado().substring(4).equals("02"))
                                voRet.setMesFacturado("Febrero");
                            else if (voRet.getMesFacturado().substring(4).equals("03"))
                                voRet.setMesFacturado("Marzo");
                            else if (voRet.getMesFacturado().substring(4).equals("04"))
                                voRet.setMesFacturado("Abril");
                            else if (voRet.getMesFacturado().substring(4).equals("05"))
                                voRet.setMesFacturado("Mayo");
                            else if (voRet.getMesFacturado().substring(4).equals("06"))
                                voRet.setMesFacturado("Junio");
                            else if (voRet.getMesFacturado().substring(4).equals("07"))
                                voRet.setMesFacturado("Julio");
                            else if (voRet.getMesFacturado().substring(4).equals("08"))
                                voRet.setMesFacturado("Agosto");
                            else if (voRet.getMesFacturado().substring(4).equals("09"))
                                voRet.setMesFacturado("Septiembre");
                            else if (voRet.getMesFacturado().substring(4).equals("10"))
                                voRet.setMesFacturado("Octubre");
                            else if (voRet.getMesFacturado().substring(4).equals("11"))
                                voRet.setMesFacturado("Noviembre");
                            else
                                voRet.setMesFacturado("Diciembre");
                            voRet.setMes(Constants.MONTH_DATE_FORMAT.format(dNow));
                            request.setAttribute("busquedaAccount", voRet);
                            /////////////////////// validamos que la cuenta ya tenga una parcialidad
                            //if (!"iniciaflujo.otroscargos".equals(sesion.getAttribute("flujo.otroscargos"))){
                            sesion.setAttribute("flujo.otroscargos", 
                                                "iniciaflujo.otroscargos");
                            long contador = 
                                HisPartialityDAO.getParcialidadPendiente(Long.parseLong(parForm.getAccId()));
                            if (contador > 0) {
                                //request.setAttribute("parcialidad.parcialidadExistente",Constants.PARCIDALIDAD_PENDIENTE);
                                aes.add("parcializar.cuentaparcialidad", 
                                        new ActionMessage("parcializar.cuentaparcialidad"));
                                saveErrors(request, aes);
                                sesion.setAttribute("parcializar.cuentaparcialidad", 
                                                    "OK");
                            } else
                                sesion.setAttribute("parcializar.cuentaparcialidad", 
                                                    "NO");


                            // }
                            ////////////////////////

                        }
                    } else { //LA CUENTA ESTA RETENIDA 
                        PayLocalizationsDO payLocalizationDO = 
                            new PayLocalizationsDO();
                        payLocalizationDO.setPaylocId(((RetentionDO)regsRetention.get(0)).getPaymentLocId());
                        UsersDO usersDO = new UsersDO();
                        usersDO.setUserId(((RetentionDO)regsRetention.get(0)).getUserId());
                        UsersDO usersTmpoDO = 
                            (UsersDO)UsersDAO.select(usersDO, null, 
                                                     null).get(0);
                        String nombreCompleto = "";
                        if (usersTmpoDO.getName() != null)
                            nombreCompleto = 
                                    nombreCompleto + usersTmpoDO.getName();
                        if (usersTmpoDO.getLastName1() != null)
                            nombreCompleto = 
                                    nombreCompleto + " " + usersTmpoDO.getLastName1();
                        if (usersTmpoDO.getLastName2() != null)
                            nombreCompleto = 
                                    nombreCompleto + " " + usersTmpoDO.getLastName2();
                        aes.add("mensajeDeError", 
                                new ActionMessage("retencionCuenta.retenida", 
                                                ((PayLocalizationsDO)PayLocalizationsDAO.select(payLocalizationDO, 
                                                                                                null, 
                                                                                                null).get(0)).getPaylocDescription(), 
                                                nombreCompleto));
                        saveErrors(request, aes);
                        sRet = "toIndex";
                    }
                } else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("aclnJuridico.ceuntaJuridico"));
                    saveErrors(request, aes);
                    sRet = "toIndex";

                }

                regs = 
HisPartialityDAO.getData(Long.parseLong(parForm.getAccId()));
            } catch (SQLException e) {
                log.error(e.getMessage());
                aes.add("mensajeDeError", 
                        new ActionMessage("parcializar.error"));
                saveErrors(request, aes);
            }

        }
        return sRet;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
    }

    protected DataObject edit(DataObject doFilter, Connection conGlobal) {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) {
        return null;
    }

    protected int insert(DataObject doRow, Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) {
        return 0;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        return null;
    }

    protected int deleteMany(List doList, Connection conGlobal) {
        return 0;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) {
        return Collections.EMPTY_LIST;
    }

    protected List find(DataObject doFilter, Connection conGlobal) {
        return Collections.EMPTY_LIST;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }
}
