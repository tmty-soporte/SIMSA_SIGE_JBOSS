package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.Payments2DO;
import com.tecmty.db.bean.Payments2VO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.CFDI33PaymentsMngr;
import com.tecmty.mngr.CajaExternaMngr;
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

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CancelaCobroAction extends ActionBase {
    private static Log log = LogFactory.getLog(CancelaCobroAction.class);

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
        CancelaCobroForm cancelaCobroForm = (CancelaCobroForm)forma; // Cast
        //-----------------------------------------------------------------------------------------------
        //--------------------AXN PARA TRASPASAR UN PAGO DE UNA CUENTA A OTRA----------------------------
        //-----------------------------------------------------------------------------------------------
        if ("traspasaCobro".equals(forma.getAxn())) {
            //----------------------OBTENERMOS LOS VALORES IMPORTANTES DEL USUARIO------------------------
            long cuentaCancelar = 
                Long.valueOf(cancelaCobroForm.getCuentaCancelar()).longValue();
                
            List lTmp = new ArrayList();
            try {
                lTmp = PaysDAO.validaReconexion(cuentaCancelar);
            }
            catch (SQLException e) {
                throw new SCAException(e);
            }
           
            if(lTmp.size()>0){
                aes.add("mensajeDeError", 
                        new ActionMessage("cancelar.pendienteAltaReconexion"));
                saveErrors(request, aes);
                
            }else{
                
          
            
            
            long cuentaPagar = 
                Long.valueOf(cancelaCobroForm.getCuentaPagar()).longValue();
            long numeroCaja = 0; //Long.valueOf(cancelaCobroForm.getNumeroCaja()).longValue();
            long idTransaccion = 
                Long.valueOf(cancelaCobroForm.getIdMaster()).longValue();
            //--------SI LA CUENTA A PAGAR ES 0 LO MANDO A EL AXN cancelaCobro------------------
            if (cuentaPagar == 0) {
                forma.setAxn("cancelaCobro");
            } else {
                //SI LA CUENTA ES DIFERENTE DE 0 ENTONCES QUIEREN HACER UN TRASPASO
                Payments2VO pay2vo = new Payments2VO();
                pay2vo.setCuenta(cuentaPagar); // guardo cuentaPagar en vo
                List regSaldo = 
                    CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuentaPagar 
                //VERIFICO SI LA CUENTA A PAGAR NO EXITE, MANDO ERROR
                if (regSaldo.size() == 0) {
                    aes.add("mensajeDeError", 
                            new ActionMessage("cancelar.errorPagar"));
                    saveErrors(request, aes);
                } else{ // SI EXISTE ENTONCES PROCEDO A VERFICAR SI EXISTE LA CUENTACANCELAR
                    pay2vo.setCuenta(cuentaCancelar); // guardo cuentaCancelar en vo
                    List regSaldo2 = 
                        CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuentaCancelar 
                    if (regSaldo2.size() == 
                        0) { // No existe Saldo no existe la cuentaCancela
                        aes.add("mensajeDeError", 
                                new ActionMessage("cancelar.errorCancelar"));
                        saveErrors(request, aes);
                    } else // EXISTEN LAS DOS CUENTAS ENTONCES PROCEDO A VERIFICAR SI CAJA QUE COBRO NO ESTA CERRADA 
                    {
                        try {
                            
                            //----VALIDAMOS QUE LA CAJA QUE COBRO LA CUENTA EN CUESTION NO ESTE CERRADA-----------------
                            // if (VentanillasMngr.validaCajaAbierta(numeroCaja) == 1) {
                            // Se omite la validación de la caja cerrada
                            if(1==1){
                                /* En caja externa no se crean tickets, se quitara esta validación
                                HisTicketDO hisTicketdoFilterDO = 
                                    new HisTicketDO();
                                hisTicketdoFilterDO.setAccId(cuentaCancelar);
                                hisTicketdoFilterDO.setPaymentMasterId(idTransaccion);
                                hisTicketdoFilterDO.setCdskId(numeroCaja);
                                hisTicketdoFilterDO.setStatus(Constants.ACTIV);
                                List lTicket = 
                                    HisTicketDAO.select(hisTicketdoFilterDO, 
                                                        (HisTicketDO)null, 
                                                        null);
                                */
                                //VALIDAMOS QUE EL TICKET HAYA SIDO COBRADO POR ESA CAJERA Y SEA DE ESA CUENTA
                                //if (lTicket.size() > 0) { 
                                // En caja externa no se crean tickets, se quitara esta validación
                                if(1==1){
                                    //CALCULAMOS LA CANTIDAD TOTAL DEL PAGO QUE SE CANCELARÁ
                                    double cantidadAmover = 
                                        VentanillasMngr.getPagoCuentaCancelar(cuentaCancelar, 
                                                                              numeroCaja, 
                                                                              idTransaccion);
                                    //SI LA CANTIDAD PAGADA ES MAYOR A 0 PROSEGUIMOS
                                    if (cantidadAmover > 0) {
                                        //**TRAEMOS LA INFORMACIÓN DE LA CUENTA A CANCELAR EL PAGO; ESTO SE HACE FUERA DE LA TRANSACCION
                                        //Lista de payments a cancelar
                                        List lPaysDOCancelar = 
                                            VentanillasMngr.getPaymentsCancelar(cuentaCancelar, 
                                                                                numeroCaja, 
                                                                                idTransaccion);

                                        //obtengo lista de mov_id empresa a modificar
                                        List lPayDetailsVOMovId = 
                                            VentanillasMngr.getPayDetailsMovId(lPaysDOCancelar);
                                        //Obtengo lista de Movimientos de EMPRESA a modificar
                                        List lMovementsVOUpdate = 
                                            VentanillasMngr.getMovementsVOUpdated(lPayDetailsVOMovId);
                                        //obtengo lista de pagos a limpieza a cancelar
                                        List lPayments2DOCancelar = new ArrayList();
                                        /*List lPayments2DOCancelar = 
                                            VentanillasMngr.getPayments2Cancelar(cuentaCancelar, 
                                                                                 numeroCaja, 
                                                                                 idTransaccion);*/ //YA NO HAY LIMPIEZA
                                        /* Si existen movimientos de limpieza pagados los agrego a la lista de movimientos a modificar  
                                        if (lPayments2DOCancelar.size() > 0) {
                                            //lista de mov_id limpieza a modificar
                                            List lPayments2VOMovId = 
                                                VentanillasMngr.getPayments2MovId(lPayments2DOCancelar);
                                            lMovementsVOUpdate = 
                                                    VentanillasMngr.getMovementsVOUpdatedLimpieza(lPayments2VOMovId, 
                                                                                                  lMovementsVOUpdate);
                                        }*/
                                        //VARIABLES PARA GUARDAR LA INFORMACIÓN QUE ESTA DIVIDIDA EN N PAGOS DE EMPRESA Y DE 
                                        //LIMPIEZA
                                        double montoCE = 0;
                                        double montoEfectivo = 0;
                                        double montoTarjeta = 0;
                                        double montoCheque = 0;
                                        long bankIdCheque = 0;
                                        long bankIdTarjeta = 0;
                                        String checkAccountNumber = null;
                                        String voucherNumber = null;
                                        
                                         //-----------------------------------------------------------------------
                                         //Aqui Cancelamos los timbres de los pagos realizados por cada PAYMENT_ID normales
                                         //
                                         
                                         long lCancelar = 0;
                                         long lACancelar = 0;
                                          for (Iterator i = 
                                               lPaysDOCancelar.iterator(); 
                                               i.hasNext(); ) {
                                               PaysDO dotmp = (PaysDO)i.next();  
                                               if(CFDI33PaymentsMngr.getPaymentId(dotmp.getPayId(), "P")!=0) {
                                                   lACancelar++;
                                                     try {
                                                         lCancelar+=CFDI33PaymentsMngr.undoPayment(dotmp.getPayId(), user.getUserId(),"P",request);
                                                     } catch (Exception e) {
                                                          request.setAttribute("Interrumpido","Interrumpido");
                                                          throw e;
                                                    
                                                     }
                                                }
                                           }
                                           
                                         //-----------------------------------------------------------------------
                                         //Aqui Cancelamos los timbres de los pagos realizados por cada PAYMENT_ID como adelanto tabla HIS_INVOICE_X_XML
                                         //
                                         
                                         long lCancelarAdelanto = 0;
                                         long lACancelarAdelanto = 0;
                                          for (Iterator i = 
                                               lPaysDOCancelar.iterator(); 
                                               i.hasNext(); ) {
                                               PaysDO dotmp = (PaysDO)i.next();  
                                               if(CFDI33PaymentsMngr.getPaymentId(dotmp.getPayId(), "A")!=0) {
                                                   lACancelarAdelanto++;
                                                     try {
                                                         lCancelarAdelanto+=CFDI33PaymentsMngr.undoPaymentAdelantado(dotmp.getPayId(), user.getUserId(),"A",request);
                                                     } catch (Exception e) {
                                                         request.setAttribute("Interrumpido","Interrumpido");
                                                         throw e;
                                                     }
                                                }
                                           }
                                        
                                        //-----------------------------------------------------------------------------
                                        //ACA VAMOS A REGRESAR EL DINERO Y LA INFORMACION A VARIABLES PARA SU POSTERIOR
                                        //-----------INSERCION EN LOS NUEVOS PAGOS DE LA NUEVA CUENTA------------------
                                        //-----------------------------------------------------------------------------
                                        for (Iterator i = 
                                             lPaysDOCancelar.iterator(); 
                                             i.hasNext(); ) {
                                            PaysDO dotmp = (PaysDO)i.next();
                                            if (dotmp.getPaymentType() == 0) { //TODO falta id era carga  de archivo
                                                montoCE = montoCE + dotmp.getPayAmount();
                                                
                                            }
                                            else if (dotmp.getPaymentType() == 1) { //TODO falta id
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
                                                    if (dotmp.getPaymentType()== 28) { //TODO falta id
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
                                        /*for (Iterator i = 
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
                                        }*/
                                        //----verifico que mis cantidades sean correctas----
                                        if (montoCE + montoEfectivo + montoTarjeta + 
                                            montoCheque == cantidadAmover) {
                                            //-----------------------------------------------------------------------------
                                            //----------Regla de negocio para repartir pago entre Empresa y Limpieza---------
                                            //-----------------------------------------------------------------------------
                                            pay2vo = 
                                                    (Payments2VO)regSaldo.get(0);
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
                                            //TODO de donde scar de EMPRESA o Limpieza
                                            PaysDO paysDOTemp = new PaysDO();
                                            UsersVO usuario = new UsersVO();
                                            List paysInsertarDO = 
                                                new ArrayList();
                                            Date dPay = null;
                                            String sCurrentPeriod = AplicaPagosMngr.getCurrentPeriod(cuentaPagar, null);
                                            if (lPaysDOCancelar.size() > 0) {
                                                //Obtiene los datos del Pago de EMPRESA
                                                paysDOTemp = new PaysDO();
                                                paysDOTemp = 
                                                        (PaysDO)lPaysDOCancelar.get(0); //Lo usamos para obtener datos persistentes
                                            } else {
                                                //Obtiene los datos del pago de Limpieza YA NO HAY LIMPIEZA
                                                //paysDOTemp.setUserId(((Payments2DO)lPayments2DOCancelar.get(0)).getUserId());
                                                //paysDOTemp.setPayDate(((Payments2DO)lPayments2DOCancelar.get(0)).getPaymentDate());
                                                //paysDOTemp.setPaylocId(((Payments2DO)lPayments2DOCancelar.get(0)).getPaymentlocId());
                                                //paysDOTemp.setStoreId(((Payments2DO)lPayments2DOCancelar.get(0)).getStoreId());
                                            }
                                            // creamos voUser
                                            usuario.setUserId(paysDOTemp.getUserId()); // poners UserId en voUser
                                            dPay = paysDOTemp.getPayDate();
                                            //------------------------------------------------------
                                            //------------Generamos lista de pagos a Empresa----------
                                            //------------------------------------------------------
                                            if (montoCE > 0 && 
                                                 pay2vo.getPagoEmpresa() > 0) {
                                                 PaysDO payDO = new PaysDO();
                                                 payDO.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                                 payDO.setAccId(cuentaPagar);
                                                 payDO.setUserId(paysDOTemp.getUserId());
                                                 payDO.setPaylocId(paysDOTemp.getPaylocId());
                                                 payDO.setPayDate(paysDOTemp.getPayDate());
                                                 payDO.setPayStatus(Constants.POR_APLICAR);
                                                 payDO.setStoreId(paysDOTemp.getStoreId());
                                                 payDO.setPaymentSource(Constants.CARGA_ARCHIVO);
                                                 
                                                 if (montoCE >= pay2vo.getPagoEmpresa()) {
                                                     payDO.setPayAmount(pay2vo.getPagoEmpresa());
                                                     montoCE = montoCE - pay2vo.getPagoEmpresa();
                                                     pay2vo.setPagoEmpresa(0);
                                                 } else {
                                                     payDO.setPayAmount(montoCE);
                                                     pay2vo.setPagoEmpresa(pay2vo.getPagoEmpresa() - montoCE);
                                                     montoCE = 0;
                                                 }
                                                 payDO.setCccPeriod(sCurrentPeriod);
                                                 paysInsertarDO.add(payDO);
                                            }
                                            if (montoEfectivo > 0 && 
                                                pay2vo.getPagoEmpresa() > 0) {
                                                PaysDO payDO = new PaysDO();
                                                payDO.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                                payDO.setAccId(cuentaPagar);
                                                payDO.setUserId(paysDOTemp.getUserId());
                                                payDO.setPaylocId(paysDOTemp.getPaylocId());
                                                payDO.setPayDate(paysDOTemp.getPayDate());
                                                payDO.setPayStatus(Constants.POR_APLICAR);
                                                payDO.setStoreId(paysDOTemp.getStoreId());
                                                payDO.setPaymentType(1);
                                                if (montoEfectivo >= 
                                                    pay2vo.getPagoEmpresa()) {
                                                    payDO.setPayAmount(pay2vo.getPagoEmpresa());
                                                    montoEfectivo = 
                                                            montoEfectivo - 
                                                            pay2vo.getPagoEmpresa();
                                                    pay2vo.setPagoEmpresa(0);
                                                } else {
                                                    payDO.setPayAmount(montoEfectivo);
                                                    pay2vo.setPagoEmpresa(pay2vo.getPagoEmpresa() - 
                                                                        montoEfectivo);
                                                    montoEfectivo = 0;
                                                }
                                                payDO.setCccPeriod(sCurrentPeriod);
                                                paysInsertarDO.add(payDO);
                                            }
                                            if (montoCheque > 0 && 
                                                pay2vo.getPagoEmpresa() > 0) {
                                                PaysDO payDO = new PaysDO();
                                                payDO.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                                payDO.setAccId(cuentaPagar);
                                                payDO.setUserId(paysDOTemp.getUserId());
                                                payDO.setPaylocId(paysDOTemp.getPaylocId());
                                                payDO.setPayDate(paysDOTemp.getPayDate());
                                                payDO.setPayStatus(Constants.POR_APLICAR);
                                                payDO.setStoreId(paysDOTemp.getStoreId());
                                                payDO.setPaymentType(2);
                                                payDO.setCheckAccountNumber(checkAccountNumber);
                                                payDO.setBankId(bankIdCheque);
                                                if (montoCheque >= 
                                                    pay2vo.getPagoEmpresa()) {
                                                    payDO.setPayAmount(pay2vo.getPagoEmpresa());
                                                    montoCheque = 
                                                            montoCheque - pay2vo.getPagoEmpresa();
                                                    pay2vo.setPagoEmpresa(0);
                                                } else {
                                                    payDO.setPayAmount(montoCheque);
                                                    pay2vo.setPagoEmpresa(pay2vo.getPagoEmpresa() - 
                                                                        montoCheque);
                                                    montoCheque = 0;
                                                }
                                                payDO.setCccPeriod(sCurrentPeriod);
                                                paysInsertarDO.add(payDO);
                                            }

                                            if (montoTarjeta > 0 && 
                                                pay2vo.getPagoEmpresa() > 0) {
                                                PaysDO payDO = new PaysDO();
                                                payDO.setPayId(AplicaPagosMngr.getSecuenciaPago(null));
                                                payDO.setAccId(cuentaPagar);
                                                payDO.setUserId(paysDOTemp.getUserId());
                                                payDO.setPaylocId(paysDOTemp.getPaylocId());
                                                payDO.setPayDate(paysDOTemp.getPayDate());
                                                payDO.setPayStatus(Constants.POR_APLICAR);
                                                payDO.setStoreId(paysDOTemp.getStoreId());
                                                payDO.setPaymentType(28);
                                                payDO.setVoucherNumber(voucherNumber);
                                                payDO.setBankId(bankIdTarjeta);
                                                if (montoTarjeta >= 
                                                    pay2vo.getPagoEmpresa()) {
                                                    payDO.setPayAmount(pay2vo.getPagoEmpresa());
                                                    montoTarjeta = 
                                                            montoTarjeta - 
                                                            pay2vo.getPagoEmpresa();
                                                    pay2vo.setPagoEmpresa(0);
                                                } else {
                                                    payDO.setPayAmount(montoTarjeta);
                                                    pay2vo.setPagoEmpresa(pay2vo.getPagoEmpresa() - 
                                                                        montoTarjeta);
                                                    montoTarjeta = 0;
                                                }
                                                payDO.setCccPeriod(sCurrentPeriod);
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
                                                pay2DO.setUserId(paysDOTemp.getUserId());
                                                pay2DO.setPaymentlocId(paysDOTemp.getPaylocId());
                                                pay2DO.setPaymentDate(paysDOTemp.getPayDate());
                                                pay2DO.setPaymentStatus(Constants.POR_APLICAR);
                                                pay2DO.setStoreId(paysDOTemp.getStoreId());
                                                pay2DO.setPaymentType(Constants.EFECTIVO);
                                                if (montoEfectivo >= 
                                                    pay2vo.getPagoLimpieza()) {
                                                    pay2DO.setPaymentAmount(pay2vo.getPagoLimpieza());
                                                    montoEfectivo = 
                                                            montoEfectivo - 
                                                            pay2vo.getPagoLimpieza();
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
                                                pay2DO.setUserId(paysDOTemp.getUserId());
                                                pay2DO.setPaymentlocId(paysDOTemp.getPaylocId());
                                                pay2DO.setPaymentDate(paysDOTemp.getPayDate());
                                                pay2DO.setPaymentStatus(Constants.POR_APLICAR);
                                                pay2DO.setStoreId(paysDOTemp.getStoreId());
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
                                                pay2DO.setUserId(paysDOTemp.getUserId());
                                                pay2DO.setPaymentlocId(paysDOTemp.getPaylocId());
                                                pay2DO.setPaymentDate(paysDOTemp.getPayDate());
                                                pay2DO.setPaymentStatus(Constants.POR_APLICAR);
                                                pay2DO.setStoreId(paysDOTemp.getStoreId());
                                                pay2DO.setPaymentType(Constants.TARJETA);
                                                pay2DO.setVoucherNumber(voucherNumber);
                                                pay2DO.setBankId(bankIdTarjeta);
                                                if (montoTarjeta >= 
                                                    pay2vo.getPagoLimpieza()) {
                                                    pay2DO.setPaymentAmount(pay2vo.getPagoLimpieza());
                                                    montoTarjeta = 
                                                            montoTarjeta - 
                                                            pay2vo.getPagoLimpieza();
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
                                                    AplicaPagosMngr.deleteReferencia( con, cuentaCancelar,idTransaccion );
                                                    int contadorUpdatesPayments = 
                                                        0; //PARA VERIFICAR DATOS VALIDOS
                                                    //cambio estatus a cancelado de payments
                                                    PaysDO paydoNewVal = 
                                                        new PaysDO();
                                                    paydoNewVal.setPayStatus(Constants.CANCELADO);
                                                    for (Iterator i = 
                                                         lPaysDOCancelar.iterator(); 
                                                         i.hasNext(); ) {
                                                        PaysDO paydoFilter = 
                                                            new PaysDO();
                                                        PaysDO paydoFiltertmp = 
                                                            (PaysDO)i.next();
                                                        paydoFilter.setAccId(paydoFiltertmp.getAccId());
                                                        paydoFilter.setPayAmount(paydoFiltertmp.getPayAmount());
                                                        paydoFilter.setPayAmountApplied(paydoFiltertmp.getPayAmountApplied());
                                                        paydoFilter.setPayDate(paydoFiltertmp.getPayDate());
                                                        paydoFilter.setPayId(paydoFiltertmp.getPayId());
                                                        paydoFilter.setPaylocId(paydoFiltertmp.getPaylocId());
                                                        paydoFilter.setUserId(paydoFiltertmp.getUserId());
                                                        paydoFilter.setPayStatus(paydoFiltertmp.getPayStatus());
                                                        log.debug( paydoFiltertmp.getPayDate().toString() );
                                                        contadorUpdatesPayments = 
                                                                contadorUpdatesPayments + 
                                                                PaysDAO.update(paydoNewVal, 
                                                                               paydoFilter, 
                                                                               con);
                                                    }
                                                    if (contadorUpdatesPayments == 
                                                        lPaysDOCancelar.size()) {
                                                        //CON ESTE IF COMPROBAMOS QUE LOS DATOS CON LOS QUE TRABAJAMOS
                                                        //DE LA TABLA PAYMENTS TODAVIA SON VALIDOS
                                                        int contadorUpdatesPayments2 = 
                                                            0; //PARA VERIFICAR DATOS VALIDOS
                                                        //------------------------------------------
                                                        //--cambio estatus a cancelado de payments2-
                                                        //------------------------------------------
                                                        /*Payments2DO payments2doNewVal = 
                                                            new Payments2DO();
                                                        payments2doNewVal.setPaymentStatus(Constants.CANCELADO);
                                                        for (Iterator i = 
                                                             lPayments2DOCancelar.iterator(); 
                                                             i.hasNext(); ) {
                                                            Payments2DO payments2doFiltertmp = 
                                                                (Payments2DO)i.next();
                                                            Payments2DO payments2doFilter = 
                                                                new Payments2DO();
                                                            payments2doFilter.setAccId(payments2doFiltertmp.getAccId());
                                                            payments2doFilter.setMovId(payments2doFiltertmp.getMovId());
                                                            payments2doFilter.setPaymentAmount(payments2doFiltertmp.getPaymentAmount());
                                                            payments2doFilter.setPaymentAmountApplied(payments2doFiltertmp.getPaymentAmountApplied());
                                                            payments2doFilter.setPaymentDate(payments2doFiltertmp.getPaymentDate());
                                                            payments2doFilter.setPaymentId(payments2doFiltertmp.getPaymentId());
                                                            payments2doFilter.setPaymentlocId(payments2doFiltertmp.getPaymentlocId());
                                                            payments2doFilter.setPaymentStatus(payments2doFiltertmp.getPaymentStatus());
                                                            payments2doFilter.setUserId(payments2doFiltertmp.getUserId());
                                                            contadorUpdatesPayments2 = 
                                                                    contadorUpdatesPayments2 + 
                                                                    Payments2DAO.update(payments2doNewVal, 
                                                                                        payments2doFilter, 
                                                                                        con);
                                                        }*/
                                                        if (contadorUpdatesPayments2 == 
                                                            lPayments2DOCancelar.size()) {
                                                            //CON ESTE IF COMPROBAMOS QUE LOS DATOS CON LOS QUE TRABAJAMOS
                                                            //DE LA TABLA PAYMENTS2 TODAVIA SON VALIDOS

                                                            MovementsDO movdoRow = 
                                                                new MovementsDO();
                                                            MovementsDO movdoFilter = 
                                                                new MovementsDO();
                                                            //----------------------------------------------------
                                                            //UPDATE DE TODOS LOS MOVIMIENTOS QUE SE HABIAN PAGADO
                                                            //----------------------------------------------------
                                                            int contadorUpdates = 
                                                                0;
                                                            for (Iterator i = 
                                                                 lMovementsVOUpdate.iterator(); 
                                                                 i.hasNext(); 
                                                            ) {
                                                                MovementsVO movtmp = 
                                                                    (MovementsVO)i.next();
                                                                movdoRow.setMovAmountPaid(movtmp.getNuevoMovAmountPaid());
                                                                movdoRow.setMovsId(movtmp.getNuevoMovsId());
                                                                movdoRow.setLastUpdateDateTime(dNow);
                                                                movdoFilter.setAccId(cuentaCancelar);
                                                                movdoFilter.setMovAmountPaid(movtmp.getMovAmountPaid());
                                                                movdoFilter.setMovId(movtmp.getMovId());
                                                                contadorUpdates = 
                                                                        contadorUpdates + 
                                                                        MovementsDAO.update(movdoRow, 
                                                                                            movdoFilter, 
                                                                                            con);
                                                            }
                                                            if (contadorUpdates == 
                                                                lMovementsVOUpdate.size()) {
                                                                //CON IF VERIFICAMOS QUE LOS DATOS QUE LEIMOS DE MOVEMENTS
                                                                //TODAVIA SON VALIDOS
                                                                //---------------------------------------------------------
                                                                // YA ESTA LO QUE CORRESPONDE A BORRAR AHORA VAMOS A PAGAR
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
                                                                                               dPay);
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
                                                                                            dPay);
                                                                AplicaPagosMngr.updateMovements(listMovs, 
                                                                                                con);
                                                                insertarPagosEMPRESA(payment_master_id, 
                                                                                   paysInsertarDO, 
                                                                                   listDetails, 
                                                                                   con);
                                                                //--------------------------------------------------------
                                                                //----------------INSERTO EN HIS_TICKET-------------------
                                                                //--------------------------------------------------------
                                                                /*
                                                                HisTicketDO htTmp = 
                                                                    (HisTicketDO)lTicket.get(0);
                                                                HisTicketDO hisTicketDO = 
                                                                    new HisTicketDO();
                                                                hisTicketDO.setAccId(cuentaPagar);
                                                                hisTicketDO.setCdskId(numeroCaja);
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
                                                                hisTicketDO.setPaylocId(paysDOTemp.getPaylocId());
                                                                hisTicketDO.setPaymentAmount(cantidadAmover);
                                                                hisTicketDO.setPaymentAmountApplied(cantidadAmover);
                                                                hisTicketDO.setPaymentDate(dNow);
                                                                hisTicketDO.setPaymentMasterId(payment_master_id);
                                                                
                                                                hisTicketDO.setTotalAmount(pay2vo.getSaldoEmpresa() + 
                                                                                           pay2vo.getSaldoLimpieza());
                                                                
                                                                hisTicketDO.setTotalAmount(pay2vo.getSaldoEmpresa());
                                                                hisTicketDO.setUserId(paysDOTemp.getUserId());
                                                                hisTicketDO.setStatus(Constants.ACTIV);
                                                                HisTicketVO hisTicketVOTmp = 
                                                                    VentanillasMngr.getDateLimits(String.valueOf(cuentaPagar));
                                                                hisTicketDO.setPeriodBegin(hisTicketVOTmp.getLimInf());
                                                                hisTicketDO.setPeriodEnd(hisTicketVOTmp.getLimSup());
                                                                if (htTmp.getCashAmount() > 
                                                                    0)
                                                                    hisTicketDO.setCashAmount(htTmp.getCashAmount());
                                                                if (htTmp.getCardAmount() > 
                                                                    0)
                                                                    hisTicketDO.setCardAmount(htTmp.getCardAmount());
                                                                if (htTmp.getCheckAmount() > 
                                                                    0)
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
                                                                hisCanceledTicketDO.setCanceledTypeFlag(0);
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
                                                                */
                                                                AccountsDO accTmp = RezagoMngr.getPipeStatus(cuentaPagar, con);
                                                                if(accTmp != null){
                                                                    //Si el estado de la toma de la cuenta esta limitado, procede un Alta de reconexión
                                                                    if(accTmp.getPipeStatus() == Constants.STATUS_DISPOSITIVO_LIMITADOR_LIMITADO){
                                                                        RezagoMngr.altaOrdenReconexionVentanillas(accTmp.getAccId(), voUser.getUserId(), paysDOTemp.getPaylocId(), dNow,Constants.WO_CANCELACION, con);
                                                                    }
                                                                }
                                                                //Si la cuenta tiene una orden de Corte, se cancela.
                                                                RezagoMngr.cancelaOrdenCorteVentanillas(cuentaPagar, voUser.getUserId(), dNow, con);
                                                                request.setAttribute("traspasado", 
                                                                                     new Double(cantidadAmover));
                                                                ///eliminamos los payments_details asociados al payment (idTransaccion)
                                                                deletePaymentDetails(idTransaccion,con);
                                                                con.commit();
                                                                //-----------------------------------------------------------------
                                                                //--Genera la descripcion a insertar--
                                                                //-----------------------------------------------------------------
                                                                /*
                                                                List lTickets = new ArrayList();
                                                                lTickets.add(new Long(payment_master_id));
                                                                long dtrId = AplicaPagosMngr.insertForTicket(user.getUserId(), lTickets);
                                                                StringBuffer sbuffer = 
                                                                    new StringBuffer(ConstantsMngr.getServiceReportsPath(null)+Constants.REPORTE_TICKET_PATH);
                                                                sbuffer.append(dtrId);
                                                                response.setStatus(301);
                                                                response.setHeader("Location", 
                                                                                   sbuffer.toString());
                                                                response.setHeader("Connection", 
                                                                                   "close");
                                                                */
                                                                //-------------------------------------------------------
                                                            } else {
                                                                aes.add("mensajeDeError", 
                                                                        new ActionMessage("cancelar.errorDatos"));
                                                                saveErrors(request, 
                                                                           aes);
                                                                con.rollback();
                                                            }
                                                        } else {
                                                            aes.add("mensajeDeError", 
                                                                    new ActionMessage("cancelar.errorDatos"));
                                                            saveErrors(request, 
                                                                       aes);
                                                            con.rollback();
                                                        }
                                                    } else {
                                                        aes.add("mensajeDeError", 
                                                                new ActionMessage("cancelar.errorDatos"));
                                                        saveErrors(request, 
                                                                   aes);
                                                        con.rollback();
                                                    }
                                                } catch (Exception e) {
                                                    aes.add("mensajeDeError", 
                                                            new ActionMessage("cancelar.error"));
                                                    saveErrors(request, aes);
                                                    log.error(e.getStackTrace());
                                                    con.rollback();
                                                } finally {
                                                    if (con != null)
                                                        con.close();
                                                }

                                            } catch (SQLException e) {
                                                log.error(e.getStackTrace());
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


                            } else {
                                // LA CAJA QUE COBRO ESTA CUENTA SE ENCUENTRA CERRADA
                                aes.add("mensajeDeError", 
                                        new ActionMessage("cancelar.errorCerrada"));
                                saveErrors(request, aes);
                            }

                        } catch (Exception e) {
                            //LO QUE INTENTA HACER EL USUARIO O LA INFRAESTRUCTURA CAUSA FALLA
                             if(request.getAttribute("Interrumpido")!=null ){
                                 aes.add("mensajeDeError", 
                                         new ActionMessage("cancelar.errorInterrumpida"));
                             }
                             else{
                                 aes.add("mensajeDeError", 
                                         new ActionMessage("cancelar.error"));
                             }
                            saveErrors(request, aes);
                            log.error(e.getStackTrace());
                        }
                    } //LO MANDO ACA SI LA CAJA ESTA CERRADA
                } //LO MANDO ACA SI LA CUENTA NO EXISTE
            } // LO MANDO ACA PORQUE LA CUENTA A PAGAR FUE 0
        
             } sRet = "popUp";
        } //CIERRA IF DE AXN
        //------------------------------------------------------------------------------------------
        //-----------------------AXN QUE PERMITE CANCELAR UN COBRO HECHO----------------------------
        //------------------------------------------------------------------------------------------
        if ("cancelaCobro".equals(forma.getAxn())) {
            //----------------------OBTENERMOS LOS VALORES IMPORTANTES DEL USUARIO-----------------
            long cuentaCancelar = 
                Long.valueOf(cancelaCobroForm.getCuentaCancelar()).longValue();
            long cuentaPagar = 
                Long.valueOf(cancelaCobroForm.getCuentaPagar()).longValue();
            long numeroCaja = 0; //Long.valueOf(cancelaCobroForm.getNumeroCaja()).longValue();
            long idTransaccion = 
                Long.valueOf(cancelaCobroForm.getIdMaster()).longValue();
            //VERIFICO SI LA CUENTA A PAGAR ES 0 CONTINUO SI NO ME SALGO
            if (cuentaPagar == 0) {
                Payments2VO pay2vo = new Payments2VO();
                pay2vo.setCuenta(cuentaCancelar); // guardo cuentaCancelar en vo
                List regSaldo = 
                    CajaExternaMngr.findSaldo(pay2vo); // Busco Saldos de cuentaCancelar 
                if (regSaldo.size() == 
                    0) { // No existe Saldo no existe la cuentaCancela
                    aes.add("mensajeDeError", 
                            new ActionMessage("cancelar.errorCancelar"));
                    saveErrors(request, aes);
                } else // EXISTEN LA CUENTA ENTONCES PROCEDO A VERIFICAR SI CAJA QUE COBRO NO ESTA CERRADA
                {
                    try {
                        //----VALIDAMOS QUE LA CAJA QUE COBRO LA CUENTA EN CUESTION NO ESTE CERRADA-----------------
                        //if (VentanillasMngr.validaCajaAbierta(numeroCaja) == 1) {
                        // Se omite la validación de la caja cerrada
                        if(1==1){
                            /* En caja externa no se crean tickets, se quitara esta validación
                            HisTicketDO hisTicketdoFilterDO = 
                                new HisTicketDO();
                            hisTicketdoFilterDO.setAccId(cuentaCancelar);
                            hisTicketdoFilterDO.setPaymentMasterId(idTransaccion);
                            hisTicketdoFilterDO.setCdskId(numeroCaja);
                            hisTicketdoFilterDO.setStatus(Constants.ACTIV);
                            
                            if (HisTicketDAO.select(hisTicketdoFilterDO, 
                                                    (HisTicketDO)null, 
                                                    null).size() > 
                                0) { //VALIDAMOS QUE EL TICKET HAYA SIDO COBRADO POR ESA CAJERA Y SEA DE ESA CUENTA
                            */
                            if(1==1){
                                //CALCULAMOS LA CANTIDAD TOTAL DEL PAGO QUE SE CANCELARÁ
                                double cantidadAmover = 
                                    VentanillasMngr.getPagoCuentaCancelar(cuentaCancelar, 
                                                                          numeroCaja, 
                                                                          idTransaccion);
                                //SI LA CANTIDAD PAGADA ES MAYOR A 0 PROSEGUIMOS
                                if (cantidadAmover > 0) {
                                    //**TRAEMOS LA INFORMACIÓN DE LA CUENTA A CANCELAR EL PAGO
                                    //ESTO SE HACE FUERA DE LA TRANSACCION
                                    //Lista de payments a cancelar
                                    List lPaysDOCancelar = 
                                        VentanillasMngr.getPaymentsCancelar(cuentaCancelar, 
                                                                            numeroCaja, 
                                                                            idTransaccion);
                                    //obtengo lista de mov_id empresa a modificar
                                    List lPayDetailsVOMovId = 
                                        VentanillasMngr.getPayDetailsMovId(lPaysDOCancelar);
                                    //Obtengo lista de Movimientos de EMPRESA a modificar
                                    List lMovementsVOUpdate = 
                                        VentanillasMngr.getMovementsVOUpdated(lPayDetailsVOMovId);
                                    //obtengo lista de pagos a limpieza a cancelar
                                    List lPayments2DOCancelar = new ArrayList();
                                    /*List lPayments2DOCancelar = 
                                        VentanillasMngr.getPayments2Cancelar(cuentaCancelar, 
                                                                             numeroCaja, 
                                                                             idTransaccion);*/
                                    /*
                                    // Si existen movimientos de limpieza pagados los agrego a la lista de movimientos a modificar  
                                    if (lPayments2DOCancelar.size() > 0) {
                                        //lista de mov_id limpieza a modificar
                                        List lPayments2VOMovId = 
                                            VentanillasMngr.getPayments2MovId(lPayments2DOCancelar);
                                        lMovementsVOUpdate = 
                                                VentanillasMngr.getMovementsVOUpdatedLimpieza(lPayments2VOMovId, 
                                                                                              lMovementsVOUpdate);
                                    }*/
                                    //--------------------------------------------------------------
                                    //---------AHORA PROCEDEMOS A COMENZAR LA TRANSACCIÓN-----------
                                    //--------------------------------------------------------------
                                    try {
                                        Connection con;
                                        con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                                        try {
                                            AplicaPagosMngr.deleteReferencia( con, cuentaCancelar,idTransaccion );
                                            int contadorUpdatesPayments = 
                                                0; //PARA VERIFICAR DATOS VALIDOS
                                            //cambio estatus a cancelado de payments
                                            PaysDO paydoNewVal = new PaysDO();
                                            paydoNewVal.setPayStatus(Constants.CANCELADO);
                                            
                                            //-----------------------------------------------------------------------
                                            //Aqui Cancelamos los timbres de los pagos realizados por cada PAYMENT_ID normales
                                            //
                                            
                                            long lCancelar = 0;
                                            long lACancelar = 0;
                                             for (Iterator i = 
                                                  lPaysDOCancelar.iterator(); 
                                                  i.hasNext(); ) {
                                                  PaysDO dotmp = (PaysDO)i.next();  
                                                  if(CFDI33PaymentsMngr.getPaymentId(dotmp.getPayId(), "P")!=0) {
                                                      lACancelar++;
                                                        try {
                                                            lCancelar+=CFDI33PaymentsMngr.undoPayment(dotmp.getPayId(), user.getUserId(),"P",request);
                                                        } catch (Exception e) {
                                                            request.setAttribute("Interrumpido","Interrumpido");
                                                            throw e;
                                                        }
                                                    }
                                              }

                                            //-----------------------------------------------------------------------
                                            //Aqui Cancelamos los timbres de los pagos realizados por cada PAYMENT_ID como adelanto tabla HIS_INVOICE_X_XML
                                            //
                                            
                                            long lCancelarAdelanto = 0;
                                            long lACancelarAdelanto = 0;
                                             for (Iterator i = 
                                                  lPaysDOCancelar.iterator(); 
                                                  i.hasNext(); ) {
                                                  PaysDO dotmp = (PaysDO)i.next();  
                                                  if(CFDI33PaymentsMngr.getPaymentId(dotmp.getPayId(), "A")!=0) {
                                                      lACancelarAdelanto++;
                                                        try {
                                                            lCancelarAdelanto+=CFDI33PaymentsMngr.undoPaymentAdelantado(dotmp.getPayId(), user.getUserId(),"A",request);
                                                        } catch (Exception e) {
                                                            request.setAttribute("Interrumpido","Interrumpido");
                                                            throw e;
                                                        }
                                                    }
                                              }
                                              
                                              
                                            for (Iterator i = 
                                                 lPaysDOCancelar.iterator(); 
                                                 i.hasNext(); ) {
                                                PaysDO paydoFilter = 
                                                    new PaysDO();
                                                PaysDO paydoFiltertmp = 
                                                    (PaysDO)i.next();
                                                paydoFilter.setAccId(paydoFiltertmp.getAccId());
                                                paydoFilter.setPayAmount(paydoFiltertmp.getPayAmount());
                                                paydoFilter.setPayAmountApplied(paydoFiltertmp.getPayAmountApplied());
                                                paydoFilter.setPayDate(paydoFiltertmp.getPayDate());
                                                paydoFilter.setPayId(paydoFiltertmp.getPayId());
                                                paydoFilter.setPaylocId(paydoFiltertmp.getPaylocId());
                                                paydoFilter.setUserId(paydoFiltertmp.getUserId());
                                                paydoFilter.setPayStatus(paydoFiltertmp.getPayStatus());
                                                contadorUpdatesPayments = 
                                                        contadorUpdatesPayments + 
                                                        PaysDAO.update(paydoNewVal, 
                                                                       paydoFilter, 
                                                                       con);
                                            }
                                            if (contadorUpdatesPayments == 
                                                lPaysDOCancelar.size()) {
                                                //CON ESTE IF COMPROBAMOS QUE LOS DATOS CON LOS QUE TRABAJAMOS
                                                //DE LA TABLA PAYMENTS TODAVIA SON VALIDOS
                                                int contadorUpdatesPayments2 = 
                                                    0; //PARA VERIFICAR DATOS VALIDOS
                                                // cambio estatus a cancelado de payments2
                                                Payments2DO payments2doNewVal = 
                                                    new Payments2DO();
                                                payments2doNewVal.setPaymentStatus(Constants.CANCELADO);
                                               /* for (Iterator i = 
                                                     lPayments2DOCancelar.iterator(); 
                                                     i.hasNext(); ) {
                                                    Payments2DO payments2doFiltertmp = 
                                                        (Payments2DO)i.next();
                                                    Payments2DO payments2doFilter = 
                                                        new Payments2DO();
                                                    payments2doFilter.setAccId(payments2doFiltertmp.getAccId());
                                                    payments2doFilter.setMovId(payments2doFiltertmp.getMovId());
                                                    payments2doFilter.setPaymentAmount(payments2doFiltertmp.getPaymentAmount());
                                                    payments2doFilter.setPaymentAmountApplied(payments2doFiltertmp.getPaymentAmountApplied());
                                                    payments2doFilter.setPaymentDate(payments2doFiltertmp.getPaymentDate());
                                                    payments2doFilter.setPaymentId(payments2doFiltertmp.getPaymentId());
                                                    payments2doFilter.setPaymentlocId(payments2doFiltertmp.getPaymentlocId());
                                                    payments2doFilter.setPaymentStatus(payments2doFiltertmp.getPaymentStatus());
                                                    payments2doFilter.setUserId(payments2doFiltertmp.getUserId());
                                                    contadorUpdatesPayments2 = 
                                                            contadorUpdatesPayments2 + 
                                                            Payments2DAO.update(payments2doNewVal, 
                                                                                payments2doFilter, 
                                                                                con);
                                                }*/
                                                if (contadorUpdatesPayments2 == 
                                                    lPayments2DOCancelar.size()) {
                                                    //CON ESTE IF COMPROBAMOS QUE LOS DATOS CON LOS QUE TRABAJAMOS
                                                    //DE LA TABLA PAYMENTS2 TODAVIA SON VALIDOS
                                                    MovementsDO movdoRow = 
                                                        new MovementsDO();
                                                    MovementsDO movdoFilter = 
                                                        new MovementsDO();
                                                    //----------------------------------------------------
                                                    //UPDATE DE TODOS LOS MOVIMIENTOS QUE SE HABIAN PAGADO
                                                    //----------------------------------------------------
                                                    int contadorUpdates = 0;
                                                    for (Iterator i = 
                                                         lMovementsVOUpdate.iterator(); 
                                                         i.hasNext(); ) {
                                                        MovementsVO movtmp = 
                                                            (MovementsVO)i.next();
                                                        movdoRow.setMovAmountPaid(movtmp.getNuevoMovAmountPaid());
                                                        movdoRow.setMovsId(movtmp.getNuevoMovsId());
                                                        movdoRow.setLastUpdateDateTime(dNow);
                                                        movdoFilter.setAccId(cuentaCancelar);
                                                        movdoFilter.setMovAmountPaid(movtmp.getMovAmountPaid());
                                                        movdoFilter.setMovsId(movtmp.getMovsId());
                                                        movdoFilter.setMovId(movtmp.getMovId());
                                                        contadorUpdates = 
                                                                contadorUpdates + 
                                                                MovementsDAO.update(movdoRow, 
                                                                                    movdoFilter, 
                                                                                    con);
                                                    }
                                                    if (contadorUpdates == 
                                                        lMovementsVOUpdate.size()) {

                                                        //--------------------------------------------------------
                                                        //----------------INSERTO EN HIS_CANCELED_TICKET----------
                                                        //--------------------------------------------------------
                                                        /*
                                                        HisCanceledTicketDO hisCanceledTicketDO = 
                                                            new HisCanceledTicketDO();
                                                        hisCanceledTicketDO.setCanceledAccId(cuentaCancelar);
                                                        hisCanceledTicketDO.setCanceledPaymentMasterId(idTransaccion);
                                                        hisCanceledTicketDO.setCreatedDatetime(dNow);
                                                        hisCanceledTicketDO.setCreatedUser(user.getUserId());
                                                        hisCanceledTicketDO.setLastUpdateDatetime(dNow);
                                                        hisCanceledTicketDO.setLastUpdateUser(user.getUserId());
                                                        hisCanceledTicketDO.setCanceledTypeFlag(0);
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
                                                        */
                                                        request.setAttribute("cancelado", 
                                                                             new Double(cantidadAmover));
                                                        ///eliminamos los payments_details asociados al payment (idTransaccion)
                                                        deletePaymentDetails(idTransaccion,con);           
                                                        con.commit();
                                                        //SI LLEGA ACA LA TRANSACCION FUE COMPLETADA SATISFACTORIAMENTE
                                                    } else {
                                                        aes.add("mensajeDeError", 
                                                                new ActionMessage("cancelar.errorDatos"));
                                                        saveErrors(request, 
                                                                   aes);
                                                        con.rollback();
                                                    }
                                                } else {
                                                    aes.add("mensajeDeError", 
                                                            new ActionMessage("cancelar.errorDatos"));
                                                    saveErrors(request, aes);
                                                    con.rollback();
                                                }
                                            } else {
                                                aes.add("mensajeDeError", 
                                                        new ActionMessage("cancelar.errorDatos"));
                                                saveErrors(request, aes);
                                                con.rollback();
                                            }
                                        } catch (Exception e) {
                                            if(request.getAttribute("Interrumpido")!=null ){
                                                aes.add("mensajeDeError", 
                                                        new ActionMessage("cancelar.errorInterrumpida"));
                                            }
                                            else{
                                                aes.add("mensajeDeError", 
                                                        new ActionMessage("cancelar.error"));
                                            }
                                            saveErrors(request, aes);
                                            log.error(e.getStackTrace());
                                            con.rollback();
                                        } finally {
                                            if (con != null)
                                                con.close();
                                        }
                                    } catch (SQLException e) {
                                        aes.add("mensajeDeError", 
                                                new ActionMessage("cancelar.error"));
                                        saveErrors(request, aes);
                                        log.error(e.getStackTrace());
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
                        } else // LA CAJA QUE COBRO ESTA CUENTA SE ENCUENTRA CERRADA
                        {
                            aes.add("mensajeDeError", 
                                    new ActionMessage("cancelar.errorCerrada"));
                            saveErrors(request, aes);
                        }

                    } catch (SQLException e) { //LO QUE INTENTA HACER EL USUARIO O LA INFRAESTRUCTURA CAUSA FALLA
                        if(request.getAttribute("Interrumpido")!=null ){
                            aes.add("mensajeDeError", 
                                    new ActionMessage("cancelar.errorInterrumpida"));
                        }
                        else{
                            aes.add("mensajeDeError", 
                                    new ActionMessage("cancelar.error"));
                        }
                        saveErrors(request, aes);
                        log.error(e.getStackTrace());
                    }
                } //LO MANDO ACA SI LA CAJA ESTA CERRADA
                sRet = "popUp";
            }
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
    
    private static final String DELETE_PAYMENT_DETAILS = 
        "DELETE FROM PAYMENT_DETAILS " +
        "WHERE PAYMENT_ID IN (SELECT PAYMENT_ID FROM PAYMENT_MASTER WHERE PAYMENT_MASTER_ID = ? )";

    public static void deletePaymentDetails(long idTransaccion, Connection con) throws SQLException {
        List lParams = new ArrayList();
        lParams.add(new Long(idTransaccion));
        DataAccessObject.executeUpdate(DELETE_PAYMENT_DETAILS, lParams, con, new ConnectorVO());
    }
}
