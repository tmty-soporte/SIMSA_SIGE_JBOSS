package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CatPaymentStoresDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.Payment2MasterDO;
import com.tecmty.db.bean.PaymentMasterDO;
import com.tecmty.db.bean.Payments2DO;
import com.tecmty.db.bean.Payments2VO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.CatPaymentStoresDAO;
import com.tecmty.db.dao.Payment2MasterDAO;
import com.tecmty.db.dao.PaymentMasterDAO;
import com.tecmty.db.dao.Payments2DAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.CajaExternaMngr;
import com.tecmty.mngr.RezagoMngr;
import com.tecmty.struts.form.CajaExternaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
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


public class CajaexternaAction extends ActionBase {
    private static Log log = LogFactory.getLog(CajaexternaAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
        ActionErrors aes = getErrors(request);
        String sRet = "success";
        int banderaimporte = 0;
        if (pager != null)
            pager.setPager(null);
        HttpSession session = request.getSession();
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        UsersVO voUser = new UsersVO(); // creamos voUser
        UserSession us = (UserSession)session.getAttribute("session.user");
        UserSession user = getUser(request); // creamos UserSession
        voUser.setUserId(user.getUserId()); // poners UserId en voUser
        session.setAttribute("javaFace", "");
        Date dNow = new Timestamp(System.currentTimeMillis());
        int pgSize;
        FormBase forma = (FormBase)form;
        List regs = 
            null; //Lista que usamos para los registros que traemos de las busquedas
        String vienedestop = 
            "NO"; //Bandera para indicar si al entrar a findCaptura venimos de un stop
        try {
            voUser = (UsersVO)PaysDAO.getUserCashier((UsersVO)voUser);
            if (voUser != null) {
                voUser.setHcdskDate(dNow);
                PayLocalizationsDO doPAYLOC = 
                    (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                if (doPAYLOC.getPaylocId() == 0) {
                    aes.add("mensajeDeError", 
                            new ActionMessage("login.noLocalization"));
                    saveErrors(request, aes);
                    forma.setAxn("VACIO");
                    sRet = "toIndex";
                } else {
                    voUser.setHcdskDate(dNow);
                    voUser.setPaylocId(doPAYLOC.getPaylocId());
                }
            } else {
                aes.add("mensajeDeError", new ActionMessage("login.noCaja"));
                saveErrors(request, aes);
                forma.reset(mapping, request);
                sRet = "toIndex";
            }

        } catch (SCAException e) {
            throw new SCAException(e);
        }
        if ("".equals(forma.getAxn())) {
            session.removeAttribute("totalempresa");
            //session.removeAttribute("totallimpieza");
            session.removeAttribute("totalgeneral");
            session.removeAttribute("recibocobrado");
        }
        //--------------------------------------------------------------------------------------------------
        //-----------------------AXN PARA ABRIR VERSION IMPRIMIBLE EN POPUP---------------------------------
        //--------------------------------------------------------------------------------------------------
        if ("imprimeReporte.popup".equals(forma.getAxn())) {
            request.setAttribute("cajaexternatalones.regimprimir", 
                                 session.getAttribute("cajaexternatalones.regimprimir"));
            sRet = "printRow";
        }
        //AXN QUE SE UTILIZA CUANDO EL IMPORTE QUE SE COBRO CON EL TALON INGRESADO NO ES EL TOTAL
        //ES DECIR QUE SOLO SE PAGO LA PARTE QUE CORRESPONDE A EMPRESA.
        //POR LO QUE ABRIMOS UN POPUP PARA QUE EL USUARIO PUEDA INGRESAR EL IMPORTE QUE SE PAGO
        if ("importe.popup".equals(forma.getAxn())) {
            CajaExternaForm cajaforma = (CajaExternaForm)forma;
            int valida = CajaExternaMngr.verificaBarCode(cajaforma);
            if (valida == 1) {
                String barCode = cajaforma.getPaymentBarCode();
                request.setAttribute("cuenta", barCode.substring(4, 11));

            } else {
                request.setAttribute("BarCodeError", "BarCodeError");
                cajaforma.setPaymentBarCode("");
            }
            sRet = "editRow";
        }

        if ("importe.activa".equals(forma.getAxn())) {
            banderaimporte = 1;
            forma.setAxn("valInsertStatus");
        }
        //--------------------------------AXN integraCapturas------------------------------------   
        //AXN QUE MANEJA TODA LA TRANSACCION QUE IMPLICA LA INTEGRACIÓN DE LOS PAGOS QUE SE CAPTURARON
        //POR MEDIO DE LA CAPTURA DE TALONES.
        if ("integraCapturas".equals(forma.getAxn())) { 
            //FIXME (Sin Limpieza 20090819)
            CajaExternaForm cajaexterna = (CajaExternaForm)forma;
            PaysDO payDoFilter = new PaysDO();
            payDoFilter.setPayStatus(Constants.CAPTURA);
            payDoFilter.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            Payments2DO payment2DOFilter = new Payments2DO();
            payment2DOFilter.setPaymentStatus(Constants.CAPTURA);
            payment2DOFilter.setStoreId(Long.parseLong(cajaexterna.getStoreId()));
            List list = new ArrayList();
            list.add(Constants.CAPTURA);
            list.add(new Long(Long.parseLong(cajaexterna.getStoreId())));
            List regsCapturaStore = null;
            regsCapturaStore = CajaExternaMngr.findCapturaStore(list);
            int recibocobrado = regsCapturaStore.size();
            session.setAttribute("recibocobrado", 
                                 Integer.toString(recibocobrado));
            int i = 0;
            double totalempresa = 0;
            //double totallimpieza = 0;
            double totalgeneral = 0;
            Payments2VO votmp;
            if (recibocobrado != 0) {
                votmp = (Payments2VO)regsCapturaStore.get(0);
                cajaexterna.setStoreId(Long.toString(votmp.getStoreId()));
            }
            while (i < regsCapturaStore.size()) {
                votmp = (Payments2VO)regsCapturaStore.get(i);
                totalempresa = totalempresa + votmp.getPagoEmpresa();
                //totallimpieza = totallimpieza + votmp.getPagoLimpieza();
                i++;
            }
            totalgeneral = totalempresa;// + totallimpieza;
            session.setAttribute("totalempresa", new Double(totalempresa));
            //session.setAttribute("totallimpieza", new Double(totallimpieza));
            session.setAttribute("totalgeneral", new Double(totalgeneral));

            pgSize = us.getPageSize();
            pager.setPager(regsCapturaStore);
            pager.setPageSize(pgSize);
            try {
                List lpaysDO;
                List lpayments2DO = new ArrayList();
                lpaysDO = PaysDAO.select(payDoFilter, null, null);
                //lpayments2DO = Payments2DAO.select(payment2DOFilter, null, null);
                if (lpaysDO.size() > 0 || lpayments2DO.size() > 0) {
                    Connection con;
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    try {
                        dNow = new Timestamp(System.currentTimeMillis());
                        for (Iterator j = lpayments2DO.iterator(); j.hasNext(); 
                        ) {
                            Payments2DO payments2DO = (Payments2DO)j.next();
                            if (payments2DO.getPaymentAmount() == 0.00) {
                                Payments2DO doFilter = new Payments2DO();
                                doFilter.setAccId(payments2DO.getAccId());
                                doFilter.setPaymentStatus(payments2DO.getPaymentStatus());
                                Payment2MasterDO master2doFilter = 
                                    new Payment2MasterDO();
                                master2doFilter.setPaymentId(((Payments2DO)(Payments2DAO.select(doFilter, 
                                                                                                null, 
                                                                                                null)).get(0)).getPaymentId());
                                Payment2MasterDAO.delete(master2doFilter, con);
                                Payments2DAO.delete(doFilter, con);
                            } else {
                                /*
                                payments2DO.setPaymentDate(dNow);
                                payments2DO.setPaymentStatus(Constants.POR_APLICAR);
                                List listPaysLimpieza = new ArrayList();
                                listPaysLimpieza.add(payments2DO);
                                List listMovsLimpieza = new ArrayList();
                                listMovsLimpieza = 
                                        AplicaPagosMngr.findMovements(String.valueOf(payments2DO.getAccId()), 
                                                                      2);
                                AplicaPagosMngr.SaldarLimpieza(listMovsLimpieza, 
                                                               String.valueOf(payments2DO.getAccId()), 
                                                               voUser, con);
                                AplicaPagosMngr.SaldarLimpieza(listPaysLimpieza, 
                                                               listMovsLimpieza, 
                                                               voUser, dNow);
                                updatePagosLimpieza(listPaysLimpieza, 
                                                    listMovsLimpieza, con);
                                */

                            }
                        }

                        //List listDetails = new ArrayList();
                        //List listMovs = new ArrayList();
                        //List listPays = new ArrayList();
                        dNow = new Timestamp(System.currentTimeMillis());
                        for (Iterator j = lpaysDO.iterator(); j.hasNext(); ) {
                            List listDetails = new ArrayList();
                            List listMovs = new ArrayList();
                            List listPays = new ArrayList();
                            PaysDO paysDO = (PaysDO)j.next();
                            if (paysDO.getPayAmount() == 0.00) {

                                PaysDO doFilter = new PaysDO();
                                doFilter.setAccId(paysDO.getAccId());
                                doFilter.setPayStatus(paysDO.getPayStatus());
                                PaymentMasterDO masterdoFilter = 
                                    new PaymentMasterDO();
                                masterdoFilter.setPaymentId(((PaysDO)(PaysDAO.select(doFilter, 
                                                                                     null, 
                                                                                     null)).get(0)).getPayId());
                                PaymentMasterDAO.delete(masterdoFilter, con);
                                PaysDAO.delete(doFilter, con);
                            } else {
                                paysDO.setPayDate(dNow);
                                paysDO.setPayStatus(Constants.POR_APLICAR);
                                listPays.add(paysDO);

                                listMovs = 
                                        AplicaPagosMngr.findMovements(String.valueOf(paysDO.getAccId()), 
                                                                      1);
                                AplicaPagosMngr.SaldarEMPRESA(listMovs, 
                                                            String.valueOf(paysDO.getAccId()), 
                                                            voUser, con,dNow);
                                AplicaPagosMngr.SaldarEMPRESA(listPays, 
                                                            listDetails, 
                                                            listMovs, voUser, 
                                                            dNow);
                                AplicaPagosMngr.updateMovements(listMovs, con);
                                updatePagosEMPRESA(listPays, listDetails, con);
                            }
                        }
                        //updatePagosEMPRESA(listPays, listDetails, con);

                        //--------------------------------------------------------------------------------------------------
                        //-----------------------VALIDACION Y REGLA DE NEGOCIO DE JURIDICO---------------------------------
                        //--------------------------------------------------------------------------------------------------
                        List lista = lpaysDO;
                        for (Iterator it = lista.iterator(); it.hasNext(); ) {
                            List lParams = new ArrayList();
                            PaysDO pTmp = (PaysDO)it.next();
                            lParams.add(new Long(pTmp.getAccId()));
                            if (PaysDAO.getLegalExiste(pTmp.getAccId())) { //Aqui verifica si existe esa cuenta en Juridico
                                CajaExternaMngr.CajaExternaRemoveofLegal(pTmp.getAccId(), 
                                                                         user.getUserId(), 
                                                                         con); //Para Insertar en la tabla LEGAL_LOG
                            }
                        }
                          ////aqui comienza la insercion en la tabla temporal para el caso de las mas de 1000 cuentas
                          ////obtenemos secuencia de proceso
                          long lNumberProcess = 0;
                          lNumberProcess = RezagoMngr.getProcessInvoiceCashExternWorkOrder(con);
                          ////insertamos en la tabla temporal
                          RezagoMngr.insertsCashExternWorkOrder(lpaysDO,cajaexterna.getArchivo(),lNumberProcess,con);
                          ////termina de insertar los registros de la tabla
                        //Busca el estatus de la toma de las cuentas que realizaron el pago 
                        for(Iterator it = RezagoMngr.getPipeStatusAcc(cajaexterna.getArchivo(),lNumberProcess, con).iterator(); it.hasNext();){
                            AccountsDO accTmp = (AccountsDO)it.next();
                            //Si el estado de la toma de la cuenta esta limitado, procede un Alta de reconexión
                            if(accTmp.getPipeStatus() == Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO){
                                RezagoMngr.altaOrdenReconexionVentanillas(accTmp.getAccId(), voUser.getUserId(), voUser.getPaylocId(), dNow,Constants.WO_CAJA_EXTERNA_PAGO, con);
                            }
                            //Si la cuenta tiene una orden de Corte, se cancela.
                            RezagoMngr.cancelaOrdenCorteVentanillas(accTmp.getAccId(), voUser.getUserId(), dNow, con);
                        }
                        //eliminamos de la tabla temporal los registros que se insertaron para ese archivo y esa secuencia
                        RezagoMngr.deleteCashExternWorkOrder(cajaexterna.getArchivo(),lNumberProcess,con);
                        //----------------------------HACEMOS COMMIT DE LA TRANSACCION.
                        con.commit();
                        //con.rollback(); //FIXME
                        session.setAttribute("javaFace", "talonesIntegrados");

                    } catch (Exception e) {
                        log.error(e.getMessage());
                        request.setAttribute("errorDB", "errorDB");
                        con.rollback();
                    } finally {
                        if (con != null)
                            con.close();
                    }
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                request.setAttribute("msjError", "OK");
            }
            vienedestop = "SI";
            sRet = "success";
        }
        //------------------------------------AXN ValInsertStatus----------------------------------------
        if ("valInsertStatus".equals(forma.getAxn())) {
            CajaExternaForm cajaforma = (CajaExternaForm)forma;
            int valida = CajaExternaMngr.verificaBarCode(cajaforma);
            if (valida == 1) {
                String barCode = cajaforma.getPaymentBarCode();
                cajaforma.setCuenta(barCode.substring(4, 11));
                double importe = 0;
                if (banderaimporte == 0)
                    importe = 
                            Double.parseDouble(barCode.substring(12, 21)) / 100;
                else
                    importe = Double.parseDouble(cajaforma.getImporte());
                cajaforma.setImporte("");
                regs = 
CajaExternaMngr.findCaptura(CajaExternaMngr.buildFilterForFindAccountEstatusC(forma));
                if (regs.size() == 0) {
                    List regs2 = 
                        CajaExternaMngr.findSaldo(CajaExternaMngr.buildFilterForFindSaldo(forma));
                    if (regs2.size() == 0)
                        request.setAttribute("NoExiste", "NoExiste");
                    else {
                        Payments2VO votmp = (Payments2VO)regs2.get(0);
                        PaysDO dotmp = new PaysDO();
                        dotmp.setAccId(votmp.getCuenta());
                        PayLocalizationsDO doPAYLOC = 
                            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                        dotmp.setPaylocId(doPAYLOC.getPaylocId());
                        dotmp.setPayStatus(Constants.CAPTURA);
                        dotmp.setPaymentType(01); //TODO colocar el id de opcion de pago
                        dotmp.setPaymentSource(Constants.CAPTURA_TALON);
                        dotmp.setStoreId(Long.parseLong(cajaforma.getStoreId()));
                        dotmp.setUserId(user.getUserId());
                        dNow = new Timestamp(System.currentTimeMillis());
                        dotmp.setPayDate(dNow);
                        Payments2DO dotmp2 = new Payments2DO();
                        dotmp2.setAccId(votmp.getCuenta());
                        dotmp2.setPaymentDate(dNow);
                        dotmp2.setPaymentlocId(doPAYLOC.getPaylocId());
                        dotmp2.setPaymentStatus(Constants.CAPTURA);
                        dotmp2.setPaymentType(Constants.CAPTURA_TALON);
                        dotmp2.setStoreId(Long.parseLong(cajaforma.getStoreId()));
                        dotmp2.setUserId(user.getUserId());
                        /*
                        if (importe >= 
                            (votmp.getSaldoEmpresa() + votmp.getSaldoLimpieza())) {
                            dotmp2.setPaymentAmount(votmp.getSaldoLimpieza());
                            dotmp.setPayAmount(importe - 
                                               votmp.getSaldoLimpieza());
                        } else {
                            if (importe >= votmp.getSaldoEmpresa()) {
                                dotmp.setPayAmount(votmp.getSaldoEmpresa());
                                dotmp2.setPaymentAmount(importe - 
                                                        votmp.getSaldoEmpresa());
                            } else {
                                dotmp.setPayAmount(importe);
                                dotmp2.setPaymentAmount(0.00);
                            }
                        }
                        */
                        dotmp.setPayAmount(importe);
                        try {
                            Connection con;
                            con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                            try {
                                //obtengo valor de secuencia           
                                long payment_master_id = 
                                    AplicaPagosMngr.getSecuenciaPagMaster(null);
                                dotmp.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                dotmp2.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                                //inserto en payments
                                CajaExternaMngr.insertpay(dotmp, con);
                                //Esto es para insertar en la tabla Master
                                PaymentMasterDO paymentMasterDO = 
                                    new PaymentMasterDO();
                                paymentMasterDO.setPaymentId(dotmp.getPayId());
                                paymentMasterDO.setPaymentMasterId(payment_master_id);
                                PaymentMasterDAO.insert(paymentMasterDO, con);
                                /*
                                // inserto en payments2
                                CajaExternaMngr.insertpay2(dotmp2, con);
                                //Esto es para insertar en la tabla Master 2
                                Payment2MasterDO payment2MasterDO = 
                                    new Payment2MasterDO();
                                payment2MasterDO.setPaymentId(dotmp2.getPaymentId());
                                payment2MasterDO.setPayment2MasterId(payment_master_id);
                                Payment2MasterDAO.insert(payment2MasterDO, 
                                                         con);
                                */
                                con.commit();
                            } catch (Exception e) {
                                con.rollback();
                                log.error(e.getMessage());
                                request.setAttribute("msjError","OK");
                            } finally {
                                if (con != null)
                                    con.close();
                            }
                        } catch (SQLException e) {
                            log.error(e.getMessage());
                        }
                    }
                } else
                    request.setAttribute("repetido", "repetido");

            } else
                request.setAttribute("BarCodeError", "BarCodeError");
            cajaforma.setPaymentBarCode("");
            forma.setAxn("findCaptura");
            sRet = "success";
        }
        //-------------------------------------AXN deleteCaptura----------------------------------------------
        if ("deleteCaptura".equals(forma.getAxn())) {
            try {
                Connection con;
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                try {
                    deleteManyMaster(buildRowsForDelete(forma), con);
                    deleteMany(buildRowsForDelete(forma, request), con);
                    //deleteManyMaster2(buildRowsForDeleteMaster2(forma), con);
                    //deleteManyPays2(buildRowsForDeletePays2(forma), con);
                    con.commit();
                } catch (Exception e) {
                    con.rollback();
                    log.error(e.getMessage());
                    request.setAttribute("msjError","OK");
                } finally {
                    if (con != null)
                        con.close();
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            forma.reset(mapping, request);
            forma.setAxn("findCaptura");
            sRet = "success";
        }
        //----------------------AXN stop---------------------------------------------------------------------
        if ("stop".equals(forma.getAxn())) {
            vienedestop = "SI";
            forma.setAxn("findCaptura");
            sRet = "success";
        }
        //-------------------------------AXN findCaptura-----------------------------------------------------
        // Este Axn se llama directamente con el play, e indirectamente por los Axn=stop y Axn=valInsertStatus
        if ("findCaptura".equals(forma.getAxn())) {

            if ("SI".equals(vienedestop)) {
                session.setAttribute("player", "stop");
                forma.setAxn("stop");
            } else
                session.setAttribute("player", "play");
            List list = new ArrayList();
            List ltmp = null;
            CajaExternaForm cajaforma = (CajaExternaForm)forma;
            Long storeid = new Long(Long.parseLong(cajaforma.getStoreId()));
            list.add(storeid);
            CatPaymentStoresDO doFilter = new CatPaymentStoresDO();
            doFilter.setStoreId(Long.parseLong(cajaforma.getStoreId()));
            try {
                ltmp = 
CatPaymentStoresDAO.select(doFilter, (String)null, null);
            } catch (SQLException e) {
                log.error(e.getMessage());
            }
            doFilter = (CatPaymentStoresDO)ltmp.get(0);
            session.setAttribute("descripcion", 
                                 doFilter.getStoreDescription());
            List regsCapturaStore = null;
            //Añade al list (parametros de busqueda) el estatus captura
            list.add(0,Constants.CAPTURA);
            regsCapturaStore = CajaExternaMngr.findCapturaStore(list);
            int recibocobrado = regsCapturaStore.size();
            HttpSession sesion = request.getSession();
            sesion.setAttribute("recibocobrado", 
                                Integer.toString(recibocobrado));
            int i = 0;
            double totalempresa = 0;
            //double totallimpieza = 0;
            double totalgeneral = 0;
            Payments2VO votmp;
            if (recibocobrado != 0) {
                votmp = (Payments2VO)regsCapturaStore.get(0);
                cajaforma.setStoreId(Long.toString(votmp.getStoreId()));
            }
            while (i < regsCapturaStore.size()) {
                votmp = (Payments2VO)regsCapturaStore.get(i);
                totalempresa = totalempresa + votmp.getPagoEmpresa();
                //totallimpieza = totallimpieza + votmp.getPagoLimpieza();
                i++;
            }
            totalgeneral = totalempresa;// + totallimpieza;
            sesion.setAttribute("totalempresa", new Double(totalempresa));
            //sesion.setAttribute("totallimpieza", new Double(totallimpieza));
            sesion.setAttribute("totalgeneral", new Double(totalgeneral));

            sesion.setAttribute("cajaexternatalones.regimprimir", 
                                (Object)regsCapturaStore);
            pgSize = us.getPageSize();
            pager.setPager(regsCapturaStore);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }

    /* FUNCION ENCARGADA DE HACER UPDATE DE LA TABLA DE MOVIMIENTOS Y DE LA TABLA
     * PAYMENTS2 LA CUAL CORRESPONDE A PAGOS DE LIMPIEZA
     * @param listPays2
     * @param listMovs
     * @param conGlobal
     * @throws SCAException
     
    private void updatePagosLimpieza(List listPays2, List listMovs, 
                                     Connection conGlobal) throws SCAException {
        CajaExternaMngr.updatePayments2(listPays2, conGlobal);
        AplicaPagosMngr.updateMovements(listMovs, conGlobal);
    }
     */

    /**FUNCION QUE DA UN UPDATE A LA TABLA PAYMENTS, Y TAMBIEN INSERTA EN LA TABLA
     * PAYMENTS_DETAILS.
     * @param listPays
     * @param listDetails
     * @param conGlobal
     * @throws com.tecmty.SCAException
     */
    private void updatePagosEMPRESA(List listPays, List listDetails, 
                                  Connection conGlobal) throws SCAException {
        CajaExternaMngr.updatePayments(listPays, conGlobal);
        AplicaPagosMngr.insertPaymentsDetails(listDetails, conGlobal);

    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) {
        int iRet = 0;
        try {

            iRet = PaysDAO.update((PaysDO)doRow, (PaysDO)doFilter, conGlobal);

        } catch (SQLException e) {
            log.error(e.getMessage());

        }

        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        PaysDO doRow = new PaysDO();
        doRow.setPayStatus(Constants.POR_APLICAR);
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        PaysDO doRow = new PaysDO();
        doRow.setPayStatus(Constants.CAPTURA);
        return doRow;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = PaysDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    private int deleteManyMaster(List doList, 
                                 Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = PaymentMasterDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    private int deleteManyMaster2(List doList, 
                                  Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = Payment2MasterDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    private int deleteManyPays2(List doList, 
                                Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = Payments2DAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            PaysDO doFilter = new PaysDO();
            try {
                doFilter.setAccId(Long.parseLong(ids[i]));
                doFilter.setPayStatus(Constants.CAPTURA);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    private List buildRowsForDelete(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {

            PaysDO doFilter = new PaysDO();
            PaymentMasterDO masterFilter = new PaymentMasterDO();
            try {
                doFilter.setAccId(Long.parseLong(ids[i]));
                doFilter.setPayStatus(Constants.CAPTURA);
                masterFilter.setPaymentId(((PaysDO)(PaysDAO.select(doFilter, 
                                                                   null, 
                                                                   null)).get(0)).getPayId());
            } catch (Exception e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(masterFilter);
        }
        return lRet;
    }

    private List buildRowsForDeletePays2(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            Payments2DO doFilter = new Payments2DO();
            try {
                doFilter.setAccId(Long.parseLong(ids[i]));
                doFilter.setPaymentStatus(Constants.CAPTURA);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    private List buildRowsForDeleteMaster2(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            Payments2DO doFilter = new Payments2DO();
            Payment2MasterDO master2Filter = new Payment2MasterDO();
            try {
                doFilter.setAccId(Long.parseLong(ids[i]));
                doFilter.setPaymentStatus(Constants.CAPTURA);
                master2Filter.setPaymentId(((Payments2DO)(Payments2DAO.select(doFilter, 
                                                                              null, 
                                                                              null)).get(0)).getPaymentId());
            } catch (Exception e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(master2Filter);
        }
        return lRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = Payments2DAO.Payments2VO();
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }


    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("catstore.storeDescription") == null) {
                CatPaymentStoresDO doOrder = new CatPaymentStoresDO();
                CatPaymentStoresDO doFilter = new CatPaymentStoresDO();
                doFilter.setStoreStatus("ACTIVO");
                doOrder.setStoreDescription("");
                List lTmp = 
                    CatPaymentStoresDAO.select(doFilter, doOrder, null);
                CatPaymentStoresDO dotmp = new CatPaymentStoresDO();
                dotmp.setStoreDescription("");
                dotmp.setStoreId(-1);
                lTmp.add(0, dotmp);
                sesion.setAttribute("catstore.storeDescription", (Object)lTmp);
            }

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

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

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }
}
