package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.HisCanceledTicketDO;
import com.tecmty.db.bean.HisTicketDO;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.bean.PaysDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.HisCanceledTicketDAO;
import com.tecmty.db.dao.HisTicketDAO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.CancelaCobroFolForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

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


public class CancelaCobroFolAction extends ActionBase {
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
        CancelaCobroFolForm cancelaCobroForm = 
            (CancelaCobroFolForm)forma; // Cast
        //------------------------------------------------------------------------------------------
        //-----------------------AXN QUE PERMITE CANCELAR UN COBRO HECHO----------------------------
        //------------------------------------------------------------------------------------------
        if ("cancelaCobro".equals(forma.getAxn())) {
            //----------------------OBTENERMOS LOS VALORES IMPORTANTES DEL USUARIO-----------------
            long folioCancelar = 
                Long.valueOf(cancelaCobroForm.getFolioCancelar()).longValue();
            long numeroCaja = 
                Long.valueOf(cancelaCobroForm.getNumeroCaja()).longValue();
            long idTransaccion = 
                Long.valueOf(cancelaCobroForm.getIdMaster()).longValue();

            try {
                //----VALIDAMOS QUE LA CAJA QUE COBRO EL FOLIO EN CUESTION NO ESTE CERRADA-----------------
                if (VentanillasMngr.validaCajaAbierta(numeroCaja) == 1) {
                    HisTicketDO hisTicketdoFilterDO = new HisTicketDO();
                    hisTicketdoFilterDO.setFolId(folioCancelar);
                    hisTicketdoFilterDO.setPaymentMasterId(idTransaccion);
                    hisTicketdoFilterDO.setCdskId(numeroCaja);
                    hisTicketdoFilterDO.setStatus(Constants.ACTIV);
                    if (HisTicketDAO.select(hisTicketdoFilterDO, 
                                            (HisTicketDO)null, null).size() > 
                        0) { //VALIDAMOS QUE EL TICKET HAYA SIDO COBRADO POR ESA CAJERA Y SEA DE ESE FOLIO
                        //CALCULAMOS LA CANTIDAD TOTAL DEL PAGO QUE SE CANCELARÁ
                        double cantidadAmover = 
                            VentanillasMngr.getPagoFolioCancelar(folioCancelar, 
                                                                 numeroCaja, 
                                                                 idTransaccion);
                        //SI LA CANTIDAD PAGADA ES MAYOR A 0 PROSEGUIMOS
                        if (cantidadAmover > 0) {
                            //**TRAEMOS LA INFORMACIÓN DEL FOLIO A CANCELAR EL PAGO
                            //ESTO SE HACE FUERA DE LA TRANSACCION
                            //Lista de payments a cancelar
                            List lPaysDOCancelar = 
                                VentanillasMngr.getPaymentsCancelarFolio(folioCancelar, 
                                                                         numeroCaja, 
                                                                         idTransaccion);
                            //obtengo lista de mov_id empresa a modificar
                            List lPayDetailsVOMovId = 
                                VentanillasMngr.getPayDetailsMovId(lPaysDOCancelar);
                            //Obtengo lista de Movimientos de EMPRESA a modificar
                            List lMovementsVOUpdate = 
                                VentanillasMngr.getMovementsVOUpdated(lPayDetailsVOMovId);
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
                                    int contadorUpdatesPayments = 
                                        0; //PARA VERIFICAR DATOS VALIDOS
                                    //cambio estatus a cancelado de payments
                                    PaysDO paydoNewVal = new PaysDO();
                                    paydoNewVal.setPayStatus(Constants.CANCELADO);
                                    for (Iterator i = 
                                         lPaysDOCancelar.iterator(); 
                                         i.hasNext(); ) {
                                        PaysDO paydoFilter = new PaysDO();
                                        PaysDO paydoFiltertmp = 
                                            (PaysDO)i.next();
                                        paydoFilter.setFolId(paydoFiltertmp.getFolId());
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
                                            movdoFilter.setFolId(folioCancelar);
                                            movdoFilter.setMovAmountPaid(movtmp.getMovAmountPaid());
                                            movdoFilter.setMovsId(movtmp.getMovsId());
                                            contadorUpdates = 
                                                    contadorUpdates + MovementsDAO.update(movdoRow, 
                                                                                          movdoFilter, 
                                                                                          con);
                                        }
                                        if (contadorUpdates == 
                                            lMovementsVOUpdate.size()) {

                                            //--------------------------------------------------------
                                            //----------------INSERTO EN HIS_CANCELED_TICKET----------
                                            //--------------------------------------------------------
                                            HisCanceledTicketDO hisCanceledTicketDO = 
                                                new HisCanceledTicketDO();
                                            hisCanceledTicketDO.setCanceledFolId(folioCancelar);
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
                                            hisTicUpdFilDO.setFolId(folioCancelar);
                                            hisTicUpdFilDO.setPaymentMasterId(idTransaccion);
                                            HisTicketDAO.update(hisTicUpdNewValDO, 
                                                                hisTicUpdFilDO, 
                                                                con);
                                            request.setAttribute("cancelado", 
                                                                 new Double(cantidadAmover));
                                            con.commit();
                                            //SI LLEGA ACA LA TRANSACCION FUE COMPLETADA SATISFACTORIAMENTE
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
                aes.add("mensajeDeError", new ActionMessage("cancelar.error"));
                saveErrors(request, aes);
                log.error(e.getStackTrace());
            }
            sRet = "popUp";
        } //CIERRA IF DE AXN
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
