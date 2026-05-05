package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.CashDeskDO;
import com.tecmty.db.bean.HisCanceledTicketDO;
import com.tecmty.db.bean.HisTicketDO;
import com.tecmty.db.bean.HisTicketVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.Payments2VO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.CashDeskDAO;
import com.tecmty.db.dao.HisCanceledTicketDAO;
import com.tecmty.db.dao.HisTicketDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.CajaExternaMngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.RezagoMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.CancelaCobroForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Collections;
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


public class CancelaCobroSiempreAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(CancelaCobroSiempreAction.class);

    /**
     * @AUTOR: SALVADOR MORENO
     * FUNCION QUE MANEJA EL FLUJO DE LA APLICACION, ACA SE DECLARA QUE SE DEBE HACER CON 
     * CADA UNO DE LOS AXN QUE SE RECIBEN DEL CLIENTE
     * @param mapping
     * @param form
     * @param request
     * @param response
     * @param pager
     * @return
     * @throws IOException
     * @throws ServletException
     * @throws com.tecmty.SCAException
     */
    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws IOException, 
                                                  ServletException, 
                                                  SCAException {
                                                  
        ActionErrors aes = getErrors(request);
        String sRet = "success"; // String que regresamos en esta función
        UsersVO voUser = new UsersVO(); // creamos voUser
        UserSession user = getUser(request); // creamos UserSession
        voUser.setUserId(user.getUserId()); // poners UserId en voUser
        Date dNow = new Timestamp(System.currentTimeMillis());
        if (pager != null)
            pager.setPager(null);
        FormBase forma = (FormBase)form; // Cast a FormBase
        CancelaCobroForm cancelaCobroForm = (CancelaCobroForm)forma;
        HttpSession sesion = 
            request.getSession(); //Obtenemos sesion del request
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        //--------------------------------------------------------------------------
        //--------------------VERIFICAMOS QUE ESTEMOS EN IP VALIDA------------------
        //--------------------------------------------------------------------------
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        if (doPAYLOC.getPaylocId() == 0) {
            aes.add("mensajeDeError", new ActionMessage("login.noLocalization"));
            saveErrors(request, aes);
            forma.setAxn("VACIO");
        }

        //--------------------------------------------------------------------------
        //--------------------VERIFICAMOS QUE USUARIO TENGA CAJA------------------
        //--------------------------------------------------------------------------
        CashDeskDO miCaja = new CashDeskDO();
        try {
            CashDeskDO cashFilterDO = new CashDeskDO();
            cashFilterDO.setUserId(user.getUserId());
            List tieneCaja = 
                CashDeskDAO.select(cashFilterDO, (CashDeskDO)null, null);


            if (tieneCaja.size() == 0) {
                aes.add("mensajeDeError", new ActionMessage("cancelar.noCaja"));
                saveErrors(request, aes);
                forma.setAxn("VACIO");
            } else {
                miCaja = (CashDeskDO)tieneCaja.get(0);
            }
        } catch (SQLException e) {
            log.error(e);
            aes.add("mensajeDeError", new ActionMessage("cancelaCobro.noCaja"));
            saveErrors(request, aes);
        }

        //-----------------------------------------------------------------------------------------------
        //--------------------AXN PARA TRASPASAR UN PAGO DE UNA CUENTA A OTRA----------------------------
        //-----------------------------------------------------------------------------------------------
        if ("traspasaCobro".equals(forma.getAxn())) {
            //----------------------OBTENERMOS LOS VALORES IMPORTANTES DEL USUARIO------------------------
            long cuentaCancelar = 
                Long.valueOf(cancelaCobroForm.getCuentaCancelar()).longValue();
            long cuentaPagar = 
                Long.valueOf(cancelaCobroForm.getCuentaPagar()).longValue();
            long numeroCaja = 
                Long.valueOf(cancelaCobroForm.getNumeroCaja()).longValue();
            long idTransaccion = 
                Long.valueOf(cancelaCobroForm.getIdMaster()).longValue();

            Payments2VO pay2vo = new Payments2VO();
            pay2vo.setCuenta(cuentaPagar); // guardo cuentaPagar en vo
            List regSaldo = 
                CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuentaPagar 
            //verificamos si se quiere cancelar un pago de limpieza, si se encuentra al menos un pago se manda la exepción
            /*
            List lTmp = 
                VentanillasMngr.getPaymentsLimpieza(idTransaccion, cuentaCancelar, 
                                                    numeroCaja);
            */
            //FIXME (Sin Limpieza 20090819)
            //VERIFICO SI LA CUENTA A PAGAR NO EXITE, MANDO ERROR
            if (regSaldo.size() == 0) {
                aes.add("mensajeDeError", 
                        new ActionMessage("cancelar.errorPagar"));
                saveErrors(request, aes);
            } else // SI EXISTE ENTONCES PROCEDO A VERFICAR SI EXISTE LA CUENTACANCELAR
            {
                pay2vo.setCuenta(cuentaCancelar); // guardo cuentaCancelar en vo
                List regSaldo2 = 
                    CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuentaCancelar 
                if (regSaldo2.size() == 
                    0) { // No existe Saldo no existe la cuentaCancela
                    aes.add("mensajeDeError", 
                            new ActionMessage("cancelar.errorCancelar"));
                    saveErrors(request, aes);
                } else // EXISTEN LAS DOS CUENTAS
                {
                    try {
                        HisTicketDO hisTicketdoFilterDO = 
                            new HisTicketDO();
                        hisTicketdoFilterDO.setAccId(cuentaCancelar);
                        hisTicketdoFilterDO.setPaymentMasterId(idTransaccion);
                        hisTicketdoFilterDO.setCdskId(numeroCaja);
                        hisTicketdoFilterDO.setStatus(Constants.ACTIV);
                        List lTicket = 
                            HisTicketDAO.select(hisTicketdoFilterDO, 
                                                (HisTicketDO)null, null);
                        if (lTicket.size() > 
                            0) { //VALIDAMOS QUE EL TICKET HAYA SIDO COBRADO POR ESA CAJERA Y SEA DE ESA CUENTA
                            //CALCULAMOS LA CANTIDAD TOTAL DEL PAGO QUE SE CANCELARÁ
                            double cantidadAmover = 
                                VentanillasMngr.getPagoCuentaCancelarSiempre(cuentaCancelar, 
                                                                             idTransaccion);
                            //SI LA CANTIDAD PAGADA ES MAYOR A 0 PROSEGUIMOS
                            if (cantidadAmover > 0) {
                                //**INFO DE LA CUENTA PAGO INDEBIDO; FUERA DE LA TRANSACCION
                                //LISTA DE PAGOS A EMPRESA INDEBIDOS
                                List lPaysDOCancelar = 
                                    VentanillasMngr.getPaymentsCancelarSiempre(cuentaCancelar, 
                                                                               idTransaccion);
                                /*LISTA DE PAGOS A LIMPIEZA INDEBIDOS
                                List lPayments2DOCancelar = 
                                    VentanillasMngr.getPayments2CancelarSiempre(cuentaCancelar, 
                                                                                idTransaccion);
                                */
                                //VARIABLES PARA GUARDAR LA INFORMACIÓN QUE ESTA DIVIDIDA EN N PAGOS DE EMPRESA Y DE 
                                //LIMPIEZA
                                double montoEfectivo = 0;
                                double montoTarjeta = 0;
                                double montoCheque = 0;
                                long bankIdCheque = 0;
                                long bankIdTarjeta = 0;
                                String checkAccountNumber = null;
                                String voucherNumber = null;
                                //-----------------------------------------------------------------------------
                                //ACA VAMOS A REGRESAR EL DINERO Y LA INFORMACION A VARIABLES PARA SU POSTERIOR
                                //-----------INSERCION EN LOS NUEVOS PAGOS DE LA NUEVA CUENTA------------------
                                //-----------------------------------------------------------------------------
                                for (Iterator i = 
                                     lPaysDOCancelar.iterator(); 
                                     i.hasNext(); ) {
                                    PaysDO dotmp = (PaysDO)i.next();
                                    if (dotmp.getPaymentType() == 1) { //TODO falta id
                                        montoEfectivo = 
                                                montoEfectivo + dotmp.getPayAmount();
                                    } else {
                                        if (dotmp.getPaymentType() == 2) { //TODO falta id
                                            montoCheque = 
                                                    montoCheque + dotmp.getPayAmount();
                                            bankIdCheque = 
                                                    dotmp.getBankId();
                                            checkAccountNumber = 
                                                    dotmp.getCheckAccountNumber();
                                        } else {
                                            if (dotmp.getPaymentType() == 28) { //TODO falta id
                                                montoTarjeta = 
                                                        montoTarjeta + 
                                                        dotmp.getPayAmount();
                                                bankIdTarjeta = 
                                                        dotmp.getBankId();
                                                voucherNumber = 
                                                        dotmp.getVoucherNumber();
                                            }
                                        }
                                    }
                                }
                                //----------------------------------------------------------------------
                                //YA TENEMOS LA INFORMACIÓN DE PAYMENTS, AHORA VAMOS POR LA DE PAYMENTS2
                                //----------------------------------------------------------------------
                                /*
                                for (Iterator i = 
                                     lPayments2DOCancelar.iterator(); 
                                     i.hasNext(); ) {
                                    Payments2DO dotmp = 
                                        (Payments2DO)i.next();
                                    if (dotmp.getPaymentType().equals(Constants.EFECTIVO)) {
                                        montoEfectivo = 
                                                montoEfectivo + dotmp.getPaymentAmount();
                                    } else {
                                        if (dotmp.getPaymentType().equals(Constants.CHEQUE)) {
                                            montoCheque = 
                                                    montoCheque + dotmp.getPaymentAmount();
                                            bankIdCheque = 
                                                    dotmp.getBankId();
                                            checkAccountNumber = 
                                                    dotmp.getCheckAccountNumber();
                                        } else {
                                            if (dotmp.getPaymentType().equals(Constants.TARJETA)) {
                                                montoTarjeta = 
                                                        montoTarjeta + 
                                                        dotmp.getPaymentAmount();
                                                bankIdTarjeta = 
                                                        dotmp.getBankId();
                                                voucherNumber = 
                                                        dotmp.getVoucherNumber();
                                            }
                                        }
                                    }
                                }
                                */
                                //----verifico que mis cantidades sean correctas----
                                if (montoEfectivo + montoTarjeta + 
                                    montoCheque == cantidadAmover) {
                                    //-----------------------------------------------------------------------------
                                    //----------Regla de negocio para repartir pago entre Empresa y Limpieza---------
                                    //-----------------------------------------------------------------------------
                                    pay2vo = (Payments2VO)regSaldo.get(0);
                                    /*
                                    if (cantidadAmover >= 
                                        (pay2vo.getSaldoEmpresa() + 
                                         pay2vo.getSaldoLimpieza())) {
                                        pay2vo.setPagoEmpresa(cantidadAmover - 
                                                            pay2vo.getSaldoLimpieza());
                                        pay2vo.setPagoLimpieza(pay2vo.getSaldoLimpieza());
                                    } else {
                                        if (cantidadAmover >= 
                                            pay2vo.getSaldoEmpresa()) {
                                            pay2vo.setPagoEmpresa(pay2vo.getSaldoEmpresa());
                                            pay2vo.setPagoLimpieza(cantidadAmover - 
                                                                   pay2vo.getSaldoEmpresa());
                                        } else {
                                            pay2vo.setPagoEmpresa(cantidadAmover);
                                            pay2vo.setPagoLimpieza(0.00);
                                        }
                                    }
                                    */
                                     pay2vo.setPagoEmpresa(cantidadAmover);
                                    //----------------TERMINA REGLA NEGOCIO-----------------
                                    PaysDO paysDOTemp = 
                                        (PaysDO)lPaysDOCancelar.get(0); //Lo usamos para obtener datos persistentes
                                    UsersVO usuario = 
                                        new UsersVO(); // creamos voUser
                                    usuario.setUserId(paysDOTemp.getUserId()); // poners UserId en voUser
                                    List paysInsertarDO = new ArrayList();
                                    //------------------------------------------------------
                                    //------------Generamos lista de pagos a Empresa----------
                                    //------------------------------------------------------
                                    if (montoEfectivo > 0 && 
                                        pay2vo.getPagoEmpresa() > 0) {
                                        PaysDO payDO = new PaysDO();
                                        payDO.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                        payDO.setAccId(cuentaPagar);
                                        payDO.setUserId(user.getUserId()); //USUARIO QUE CANCELA
                                        payDO.setPaylocId(doPAYLOC.getPaylocId());
                                        payDO.setPayDate(dNow);
                                        payDO.setPayStatus(Constants.POR_APLICAR);
                                        payDO.setStoreId(Constants.STORE_EMPRESA);
                                        payDO.setPaymentType(1);
                                        if (montoEfectivo >= 
                                            pay2vo.getPagoEmpresa()) {
                                            payDO.setPayAmount(pay2vo.getPagoEmpresa());
                                            payDO.setPayAmountApplied(0);
                                            montoEfectivo = 
                                                    montoEfectivo - pay2vo.getPagoEmpresa();

                                            pay2vo.setPagoEmpresa(0);
                                        } else {
                                            payDO.setPayAmount(montoEfectivo);
                                            payDO.setPayAmountApplied(0);
                                            pay2vo.setPagoEmpresa(pay2vo.getPagoEmpresa() - 
                                                                montoEfectivo);
                                            montoEfectivo = 0;
                                        }
                                        paysInsertarDO.add(payDO);
                                    }
                                    if (montoCheque > 0 && 
                                        pay2vo.getPagoEmpresa() > 0) {
                                        PaysDO payDO = new PaysDO();
                                        payDO.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                        payDO.setAccId(cuentaPagar);
                                        payDO.setUserId(user.getUserId());
                                        payDO.setPaylocId(doPAYLOC.getPaylocId());
                                        payDO.setPayDate(dNow);
                                        payDO.setPayStatus(Constants.POR_APLICAR);
                                        payDO.setStoreId(Constants.STORE_EMPRESA);
                                        payDO.setPaymentType(2);
                                        payDO.setCheckAccountNumber(checkAccountNumber);
                                        payDO.setBankId(bankIdCheque);
                                        if (montoCheque >= 
                                            pay2vo.getPagoEmpresa()) {
                                            payDO.setPayAmount(pay2vo.getPagoEmpresa());
                                            payDO.setPayAmountApplied(0);
                                            montoCheque = 
                                                    montoCheque - pay2vo.getPagoEmpresa();
                                            pay2vo.setPagoEmpresa(0);
                                        } else {
                                            payDO.setPayAmount(montoCheque);
                                            payDO.setPayAmountApplied(0);
                                            pay2vo.setPagoEmpresa(pay2vo.getPagoEmpresa() - 
                                                                montoCheque);
                                            montoCheque = 0;
                                        }
                                        paysInsertarDO.add(payDO);
                                    }

                                    if (montoTarjeta > 0 && 
                                        pay2vo.getPagoEmpresa() > 0) {
                                        PaysDO payDO = new PaysDO();
                                        payDO.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                        payDO.setAccId(cuentaPagar);
                                        payDO.setUserId(user.getUserId());
                                        payDO.setPaylocId(doPAYLOC.getPaylocId());
                                        payDO.setPayDate(dNow);
                                        payDO.setPayStatus(Constants.POR_APLICAR);
                                        payDO.setStoreId(Constants.STORE_EMPRESA);
                                        payDO.setPaymentType(28);
                                        payDO.setVoucherNumber(voucherNumber);
                                        payDO.setBankId(bankIdTarjeta);
                                        if (montoTarjeta >= 
                                            pay2vo.getPagoEmpresa()) {
                                            payDO.setPayAmount(pay2vo.getPagoEmpresa());
                                            payDO.setPayAmountApplied(0);
                                            montoTarjeta = 
                                                    montoTarjeta - pay2vo.getPagoEmpresa();
                                            pay2vo.setPagoEmpresa(0);
                                        } else {
                                            payDO.setPayAmount(montoTarjeta);
                                            payDO.setPayAmountApplied(0);
                                            pay2vo.setPagoEmpresa(pay2vo.getPagoEmpresa() - 
                                                                montoTarjeta);
                                            montoTarjeta = 0;
                                        }
                                        paysInsertarDO.add(payDO);
                                    }
                                    //List pays2InsertarDO = new ArrayList();
                                    //------------------------------------------------------   
                                    //---------Generamos lista de pagos a Limpieza----------
                                    //------------------------------------------------------
                                    /*
                                    if (montoEfectivo > 0 && 
                                        pay2vo.getPagoLimpieza() > 0) {
                                        Payments2DO pay2DO = 
                                            new Payments2DO();
                                        pay2DO.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                                        pay2DO.setAccId(cuentaPagar);
                                        pay2DO.setUserId(user.getUserId());
                                        pay2DO.setPaymentlocId(doPAYLOC.getPaylocId());
                                        pay2DO.setPaymentDate(dNow);
                                        pay2DO.setPaymentStatus(Constants.POR_APLICAR);
                                        pay2DO.setStoreId(Constants.STORE_EMPRESA);
                                        pay2DO.setPaymentType(Constants.EFECTIVO);
                                        if (montoEfectivo >= 
                                            pay2vo.getPagoLimpieza()) {
                                            pay2DO.setPaymentAmount(pay2vo.getPagoLimpieza());
                                            montoEfectivo = 
                                                    montoEfectivo - pay2vo.getPagoLimpieza();
                                            pay2vo.setPagoLimpieza(0);
                                        } else {
                                            pay2DO.setPaymentAmount(montoEfectivo);
                                            pay2vo.setPagoLimpieza(pay2vo.getPagoLimpieza() - 
                                                                   montoEfectivo);
                                            montoEfectivo = 0;
                                        }
                                        pays2InsertarDO.add(pay2DO);
                                    }
                                    if (montoCheque > 0 && 
                                        pay2vo.getPagoLimpieza() > 0) {
                                        Payments2DO pay2DO = 
                                            new Payments2DO();
                                        pay2DO.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                                        pay2DO.setAccId(cuentaPagar);
                                        pay2DO.setUserId(user.getUserId());
                                        pay2DO.setPaymentlocId(doPAYLOC.getPaylocId());
                                        pay2DO.setPaymentDate(dNow);
                                        pay2DO.setPaymentStatus(Constants.POR_APLICAR);
                                        pay2DO.setStoreId(Constants.STORE_EMPRESA);
                                        pay2DO.setPaymentType(Constants.CHEQUE);
                                        pay2DO.setCheckAccountNumber(checkAccountNumber);
                                        pay2DO.setBankId(bankIdCheque);
                                        if (montoCheque >= 
                                            pay2vo.getPagoLimpieza()) {
                                            pay2DO.setPaymentAmount(pay2vo.getPagoLimpieza());
                                            montoCheque = 
                                                    montoCheque - pay2vo.getPagoLimpieza();
                                            pay2vo.setPagoLimpieza(0);
                                        } else {
                                            pay2DO.setPaymentAmount(montoCheque);
                                            pay2vo.setPagoLimpieza(pay2vo.getPagoLimpieza() - 
                                                                   montoCheque);
                                            montoCheque = 0;
                                        }
                                        pays2InsertarDO.add(pay2DO);
                                    }

                                    if (montoTarjeta > 0 && 
                                        pay2vo.getPagoLimpieza() > 0) {
                                        Payments2DO pay2DO = 
                                            new Payments2DO();
                                        pay2DO.setPaymentId(AplicaPagosMngr.getSecuenciaPago(null));
                                        pay2DO.setAccId(cuentaPagar);
                                        pay2DO.setUserId(user.getUserId());
                                        pay2DO.setPaymentlocId(doPAYLOC.getPaylocId());
                                        pay2DO.setPaymentDate(dNow);
                                        pay2DO.setPaymentStatus(Constants.POR_APLICAR);
                                        pay2DO.setStoreId(Constants.STORE_EMPRESA);
                                        pay2DO.setPaymentType(Constants.TARJETA);
                                        pay2DO.setVoucherNumber(voucherNumber);
                                        pay2DO.setBankId(bankIdTarjeta);
                                        if (montoTarjeta >= 
                                            pay2vo.getPagoLimpieza()) {
                                            pay2DO.setPaymentAmount(pay2vo.getPagoLimpieza());
                                            montoTarjeta = 
                                                    montoTarjeta - pay2vo.getPagoLimpieza();
                                            pay2vo.setPagoLimpieza(0);
                                        } else {
                                            pay2DO.setPaymentAmount(montoTarjeta);
                                            pay2vo.setPagoLimpieza(pay2vo.getPagoLimpieza() - 
                                                                   montoTarjeta);
                                            montoTarjeta = 0;
                                        }
                                        pays2InsertarDO.add(pay2DO);
                                    }
                                    */
                                    //---------------------------------------------------------
                                    //-----LLENAMOS MOVEMENTSDO PARA CARGO POR PAGO INDEBIDO---
                                    //---------------------------------------------------------
                                    MovementsDO movDO = new MovementsDO();
                                    movDO.setAccId(cuentaCancelar);
                                    movDO.setConId(Constants.CARGO_PAG_IND_CON_ID);
                                    movDO.setCreatedDateTime(dNow);
                                    movDO.setCreatedUser(user.getUserId());
                                    movDO.setLastUpdateDateTime(dNow);
                                    movDO.setLastUpdateUser(user.getUserId());
                                    movDO.setMovAmountDiscount(0);
                                    movDO.setMovAmountPaid(0);
                                    movDO.setMovAmountTax1(0);
                                    movDO.setMovAmountTax2(0);
                                    movDO.setMovAmountTax3(0);
                                    HisTicketVO hisVOTmp = 
                                        VentanillasMngr.getDateLimits(String.valueOf(cuentaCancelar));
                                    movDO.setMovApplyPeriod(hisVOTmp.getCccPeriod());
                                    movDO.setMovDate(dNow);
                                    movDO.setMovId(MovementsDAO.getMovementID());
                                    movDO.setMovPercentTax1(0);
                                    movDO.setMovPercentTax2(0);
                                    movDO.setMovPercentTax3(0);
                                    movDO.setMovPrice(cantidadAmover);
                                    movDO.setMovQuantity(1);
                                    movDO.setMovsId(Constants.STATUS_SALDO_PENDIENTE);
                                    movDO.setMovSubsidyAmount(0);
                                    movDO.setMovSubtotal(cantidadAmover);
                                    movDO.setMovTotal(cantidadAmover);
                                    //----------------------------------------------------------------------------
                                    //**AHORA PROCEDEMOS A COMENZAR LA TRANSACCIÓN "LA PARTE MAS CRITICA DEL CASO"
                                    //----------------------------------------------------------------------------
                                    try {
                                        Connection con;
                                        con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                   Constants.PASSWORD, 
                                   Constants.DATASOURCE_NAME, 
                                   Constants.DATA_SOURCE_CONNECTION, 
                                   Constants.DRIVER);
                                        try {
                                            //---------------------------------------------------------
                                            //----------INSERTAMOS CARGO POR PAGO INDEBIDO-------------
                                            //---------------------------------------------------------
                                            MovementsDAO.insert(movDO, 
                                                                con);
                                            //---------------------------------------------------------
                                            // YA GENERAMOS EL CARGO AHORA VAMOS A PAGAR LA NUEVA CUENTA
                                            //---------------PAGAMOS PRIMERO LIMPIEZA------------------
                                            //---------------------------------------------------------
                                            //obtengo valor de secuencia           
                                            long payment_master_id = 
                                                AplicaPagosMngr.getSecuenciaPagMaster(null);
                                            /*
                                            List listMovsLimpieza = 
                                                new ArrayList();
                                            listMovsLimpieza = 
                                                    AplicaPagosMngr.findMovements(String.valueOf(cuentaPagar), 
                                                                                  2);
                                            AplicaPagosMngr.SaldarLimpieza(listMovsLimpieza, 
                                                                           String.valueOf(cuentaPagar), 
                                                                           usuario, 
                                                                           con);
                                            AplicaPagosMngr.SaldarLimpieza(pays2InsertarDO, 
                                                                           listMovsLimpieza, 
                                                                           usuario, 
                                                                           dNow);
                                            insertarPagosLimpieza(payment_master_id, 
                                                                  pays2InsertarDO, 
                                                                  listMovsLimpieza, 
                                                                  con);
                                            */
                                            //----------------------------------------------------------
                                            //--------------------PAGAMOS EMPRESA-------------------------
                                            //----------------------------------------------------------
                                            List listDetails = 
                                                new ArrayList();
                                            List listMovs = 
                                                new ArrayList();
                                            listMovs = 
                                                    AplicaPagosMngr.findMovements(String.valueOf(cuentaPagar), 
                                                                                  1);
                                            AplicaPagosMngr.SaldarEMPRESA(listMovs, 
                                                                        String.valueOf(cuentaPagar), 
                                                                        usuario, 
                                                                        con,dNow);
                                            AplicaPagosMngr.SaldarEMPRESA(paysInsertarDO, 
                                                                        listDetails, 
                                                                        listMovs, 
                                                                        usuario, 
                                                                        dNow);
                                            AplicaPagosMngr.updateMovements(listMovs, 
                                                                            con);
                                            insertarPagosEMPRESA(payment_master_id, 
                                                               paysInsertarDO, 
                                                               listDetails, 
                                                               con);
                                            //--------------------------------------------------------
                                            //----------------INSERTO EN HIS_TICKET-------------------
                                            //--------------------------------------------------------
                                            HisTicketDO htTmp = 
                                                (HisTicketDO)lTicket.get(0);
                                            HisTicketDO hisTicketDO = 
                                                new HisTicketDO();
                                            hisTicketDO.setAccId(cuentaPagar);
                                            hisTicketDO.setCdskId(miCaja.getCdskId());
                                            AccountsDO accountsDOFilter = 
                                                new AccountsDO();
                                            accountsDOFilter.setAccId(cuentaPagar);
                                            List laccountstmp = 
                                                AccountsDAO.select(accountsDOFilter, 
                                                                   (AccountsDO)null, 
                                                                   null);
                                            accountsDOFilter = 
                                                    (AccountsDO)laccountstmp.get(0);
                                            hisTicketDO.setClnId(accountsDOFilter.getClnId());
                                            hisTicketDO.setPaylocId(doPAYLOC.getPaylocId());
                                            hisTicketDO.setPaymentAmount(cantidadAmover);
                                            hisTicketDO.setPaymentAmountApplied(cantidadAmover);
                                            hisTicketDO.setPaymentDate(dNow);
                                            hisTicketDO.setPaymentMasterId(payment_master_id);
                                            /*
                                            hisTicketDO.setTotalAmount(pay2vo.getSaldoEmpresa() + 
                                                                       pay2vo.getSaldoLimpieza());
                                            */
                                            hisTicketDO.setTotalAmount(pay2vo.getSaldoEmpresa());
                                            hisTicketDO.setUserId(user.getUserId());
                                            hisTicketDO.setStatus(Constants.ACTIV);
                                            // HisTicketVO hisTicketVOTmp = 
                                            //     VentanillasMngr.getDateLimits(String.valueOf(cuentaPagar));
                                            // hisTicketDO.setPeriodBegin(hisTicketVOTmp.getLimInf());
                                            // hisTicketDO.setPeriodEnd(hisTicketVOTmp.getLimSup());
                                            hisTicketDO.setPeriodBegin(dNow);
                                            hisTicketDO.setPeriodEnd(dNow);
                                            //FIXME
                                            if (htTmp.getCashAmount() > 0)
                                                hisTicketDO.setCashAmount(htTmp.getCashAmount());
                                            if (htTmp.getCardAmount() > 0)
                                                hisTicketDO.setCardAmount(htTmp.getCardAmount());
                                            if (htTmp.getCheckAmount() > 0)
                                                hisTicketDO.setCheckAmount(htTmp.getCheckAmount());
                                            HisTicketDAO.insert(hisTicketDO, 
                                                                con);
                                            //--------------------------------------------------------
                                            //----------------INSERTO EN HIS_CANCELED_TICKET----------
                                            //--------------------------------------------------------
                                            HisCanceledTicketDO hisCanceledTicketDO = 
                                                new HisCanceledTicketDO();
                                            hisCanceledTicketDO.setCanceledAccId(cuentaCancelar);
                                            hisCanceledTicketDO.setCanceledPaymentMasterId(idTransaccion);
                                            hisCanceledTicketDO.setCreatedDatetime(dNow);
                                            hisCanceledTicketDO.setCreatedUser(user.getUserId());
                                            hisCanceledTicketDO.setLastUpdateDatetime(dNow);
                                            hisCanceledTicketDO.setLastUpdateUser(user.getUserId());
                                            hisCanceledTicketDO.setPaidAccId(cuentaPagar);
                                            hisCanceledTicketDO.setPaidPaymentMasterId(payment_master_id);
                                            hisCanceledTicketDO.setCanceledTypeFlag(1);
                                            HisCanceledTicketDAO.insert(hisCanceledTicketDO, 
                                                                        con);
                                            //--------------------------------------------------------
                                            //---------------------UPDATE HIS_TICKET------------------
                                            //--------------------------------------------------------
                                            HisTicketDO hisTicUpdFilDO = 
                                                new HisTicketDO();
                                            HisTicketDO hisTicUpdNewValDO = 
                                                new HisTicketDO();
                                            hisTicUpdNewValDO.setStatus(Constants.CANCELADO);
                                            hisTicUpdFilDO.setAccId(cuentaCancelar);
                                            hisTicUpdFilDO.setPaymentMasterId(idTransaccion);
                                            HisTicketDAO.update(hisTicUpdNewValDO, 
                                                                hisTicUpdFilDO, 
                                                                con);
                                            AccountsDO accTmp = RezagoMngr.getPipeStatus(cuentaPagar, con);
                                            if(accTmp != null){
                                                //Si el estado de la toma de la cuenta esta limitado, procede un Alta de reconexión
                                                if(accTmp.getPipeStatus() == Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO){
                                                    RezagoMngr.altaOrdenReconexionVentanillas(accTmp.getAccId(), voUser.getUserId(), doPAYLOC.getPaylocId(), dNow,Constants.WO_CANCELACION, con);
                                                }
                                            }
                                            //Si la cuenta tiene una orden de Corte, se cancela.
                                            RezagoMngr.cancelaOrdenCorteVentanillas(cuentaPagar, voUser.getUserId(), dNow, con);
                                            request.setAttribute("traspasado", 
                                                                 new Double(cantidadAmover));
                                            con.commit();
                                            //con.rollback();
                                            //-----------------------------------------------------------------
                                            //--Genera la descripcion a insertar--
                                            //-----------------------------------------------------------------
                                            List lTickets = new ArrayList();
                                            lTickets.add(new Long(payment_master_id));
                                            long dtrId = AplicaPagosMngr.insertForTicket(user.getUserId(), lTickets);
                                            String REPORTE_TICKET_PATH = "?" + sesion.getAttribute("DBUSR_REPORTS") + "&report=" + sesion.getAttribute("REP_PREFIX_NAME") + "REP11_RECIBO_VENT.rdf";
                                            REPORTE_TICKET_PATH +="&destype=CACHE&desformat=PDF&p_dtr_id=";
                                            StringBuffer sbuffer = 
                                                new StringBuffer(ConstantsMngr.getServiceReportsPath(null)+REPORTE_TICKET_PATH);
                                            sbuffer.append(dtrId);
                                            response.setStatus(301);
                                            response.setHeader("Location", 
                                                               sbuffer.toString());
                                            response.setHeader("Connection", 
                                                               "close");
                                        } catch (Exception e) {
                                            aes.add("mensajeDeError", 
                                                    new ActionMessage("cancelar.error"));
                                            saveErrors(request, aes);
                                            log.error(e);
                                            con.rollback();
                                        } finally {
                                            if (con != null)
                                                con.close();
                                        }

                                    } catch (SQLException e) {
                                        log.error(e);
                                        aes.add("mensajeDeError", 
                                                new ActionMessage("cancelar.error"));
                                        saveErrors(request, aes);
                                    }

                                } else {
                                    //LOS MONTOS CALCULADOS NO SON IGUALES ALGO ANDA MAL
                                    aes.add("mensajeDeError", 
                                            new ActionMessage("cancelar.errorCantidades"));
                                    saveErrors(request, aes);
                                }
                            } else {
                                //EL PAGO QUE SE QUIERE CANCELAR ES DE 0 SUGERIMOS RECTIFICAR DATOS
                                aes.add("mensajeDeError", 
                                        new ActionMessage("cancelar.nopago"));
                                saveErrors(request, aes);
                            }

                        } else {
                            //LOS COMBINACION DE DATOS DE CAJERO, TICKET Y CUENTA NO ES VALIDA
                            aes.add("mensajeDeError", 
                                    new ActionMessage("cancelar.nopago"));
                            saveErrors(request, aes);
                        }
                    } catch (SQLException e) {
                        //LO QUE INTENTA HACER EL USUARIO O LA INFRAESTRUCTURA CAUSA FALLA
                        aes.add("mensajeDeError", 
                                new ActionMessage("cancelar.error"));
                        saveErrors(request, aes);
                        log.error(e);
                    }
                } //LO MANDO ACA SI LA CAJA ESTA CERRADA
            } //LO MANDO ACA SI LA CUENTA NO EXISTE
            sRet = "popUp";
        } //CIERRA IF DE AXN
        return sRet;
    }

    /*
     * Función que manda insertar a las tablas correspondientes los Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos Limpieza
     * 
     * @param listPays2 Lista con Pagos a insertar
     * @param listMovs Lista con movimientos a actualizar
     * @param conGlobal tipo de Conexión a usar
     * @throws SCAException lanza excepción en caso de error en la lógica
    private void insertarPagosLimpieza(long payment_master_id, List listPays2, 
                                       List listMovs, 
                                       Connection conGlobal) throws SCAException {
        AplicaPagosMngr.insertPayments2(payment_master_id, listPays2, 
                                        conGlobal);
        AplicaPagosMngr.updateMovements(listMovs, conGlobal);
    }
    */

    /**
     * Función que manda insertar a las tablas correspondientes los Pagos y Detalles de Pagos, además de
     * las actualizaciones a los Movimientos procesados en la transacción de pagos EMPRESA
     * 
     * @param listPays Lista con Pagos a insertar
     * @param listDetails Lista con Detalles de Pagos a insertar
     * @param conGlobal tipo de Conexión a usar
     * @throws com.tecmty.SCAException lanza excepción en caso de error en la lógica
     */
    private void insertarPagosEMPRESA(long payment_master_id, List listPays, 
                                    List listDetails,

        Connection conGlobal) throws SCAException {
        AplicaPagosMngr.insertPayments(payment_master_id, listPays, conGlobal);
        AplicaPagosMngr.insertPaymentsDetails(listDetails, conGlobal);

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
