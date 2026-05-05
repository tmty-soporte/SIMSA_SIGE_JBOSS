package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.PartialCashDeskBalanceDO;
import com.tecmty.db.bean.PartialCashDeskBalanceVO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.CashDeskDAO;
import com.tecmty.db.dao.PartialCashDeskBalanceDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.CorteParcialForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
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


public class CorteParcialAction extends ActionBase {
    private static Log log = LogFactory.getLog(CorteParcialAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * (null):             Presenta a la cajera pantalla con datos cargados por default, como son, el nombre de la 
     * cajera, la caja que tiene a su cargo, la fecha en la que esta realizando el corte y estatus 
     * por default de POR REVISAR
     * self.insert:        Hace una inserción del corte que realizó y manda al menu principal (index).
     * imprimeCorte.popup: Accion que muestra Pop Up con el detalle del Corte Parcial listo para imprimir en formato
     * de impresora de tickets.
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
                           Pager pager) throws SCAException, IOException, 
                                               ServletException {
        String sRet = "success";
        ActionErrors aes = getErrors(request);
        FormBase forma = (FormBase)form;
        HttpSession sesion = request.getSession();
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        boolean CorteRealizado = false, impresion = false;
        if ("self.insert".equals(forma.getAxn())) {
            if (!"terminado".equals(sesion.getAttribute("insertCorteParcial"))) {
                PartialCashDeskBalanceDO doCorte = 
                    new PartialCashDeskBalanceDO();
                doCorte = 
                        (PartialCashDeskBalanceDO)buildRowForInsert(forma, request);
                //FIXME añadir el payloc
                PayLocalizationsDO doPAYLOC;
                try {
                    doPAYLOC = 
                            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                } catch (SCAException e) {
                    throw new SCAException(e);
                }
                doCorte.setPaymentLocId(doPAYLOC.getPaylocId());
                insert(doCorte, null);
                //forma.reset(mapping, request);
                sesion.setAttribute("total", 
                                    ((CorteParcialForm)forma).getTotal());
                sesion.setAttribute("corteInsertado", doCorte);
                sesion.setAttribute("insertCorteParcial", "terminado");
            }
            request.setAttribute("total", sesion.getAttribute("total"));
            request.setAttribute("corteInsertado", 
                                 sesion.getAttribute("corteInsertado"));
            CorteRealizado = true;
        }
        if ("imprimeCorte.popup".equals(forma.getAxn())) {
            request.setAttribute("regsImprimir", 
                                 sesion.getAttribute("regsImprimir"));
            impresion = true;
            request.setAttribute("total", sesion.getAttribute("total"));
            request.setAttribute("corteInsertado", 
                                 sesion.getAttribute("corteInsertado"));
            sRet = "editRow";
        }
        if (forma.getAxn() == null || 
            "".equals(forma.getAxn())) { //Pagina Principal de la pantalla de COBROS
            try {
                UsersVO voUser = new UsersVO();
                UserSession user = getUser(request);
                voUser.setUserId(user.getUserId());
                sesion.removeAttribute("total");
                sesion.removeAttribute("corteInsertado");
                if ((UsersVO)UsersDAO.getUserCashier((UsersVO)voUser) == 
                    null) {
                    aes.add("mensajeDeError", new ActionMessage("login.noCaja"));
                    sRet = "toIndex";
                } else {
                    voUser = (UsersVO)UsersDAO.getUserCashier((UsersVO)voUser);
                    boolean cajaValidada = true;
                    try {
                        //Valida que la Caja no este Cerrada. Si esta cerrada entra.
                        if (VentanillasMngr.getCajaCerrada(voUser.getCdskId()) != 
                            0L) {
                            aes.add("mensajeDeError", 
                                    new ActionMessage("corteP.cajaCerrada.error"));
                            sRet = "toIndex";
                            cajaValidada = false;
                        }
                        //Valida que la Caja no este Abierta en otro Equipo. Si esta abierta en otro equipo entra.
                        else if (VentanillasMngr.getCajaAbiertaOtroEquipo(voUser.getCdskId(), 
                                                                          request.getRemoteAddr()) != 
                                 0L) {
                            List lTmp = 
                                VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                            aes.add("mensajeDeError", 
                                    new ActionMessage("corteP.cajaAbierta.error", 
                                                    lTmp.get(0), lTmp.get(1), 
                                                    lTmp.get(2)));
                            sRet = "toIndex";
                            cajaValidada = false;
                        }
                        //Valida que no exita un corte de la cajera pendiente de Revisar
                        else if (!CorteRealizado && 
                                 !CashDeskDAO.ValidaRealizarCorteParcial(voUser.getCdskId()) && 
                                 !impresion) {
                            aes.add("mensajeDeError", 
                                    new ActionMessage("corteP.cortePorRevisar.error"));
                            sRet = "toIndex";
                            cajaValidada = false;
                        }
                    } catch (SQLException e) {
                        throw new SCAException(e);
                    }
                    if (cajaValidada) {
                        PartialCashDeskBalanceVO voTmp = 
                            new PartialCashDeskBalanceVO();
                        voTmp.setPcdskbDate(new Timestamp(System.currentTimeMillis()));
                        voTmp.setPcdskbStatus(Constants.POR_REVISAR);
                        sesion.setAttribute("datosCajera", voUser);
                        sesion.setAttribute("corteCajera", voTmp);
                        sesion.setAttribute("insertCorteParcial", "iniciado");
                    }
                }
            } catch (SCAException e) {
                throw new SCAException(e);
            }
        }
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        saveErrors(request, aes);
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
PartialCashDeskBalanceDAO.insert((PartialCashDeskBalanceDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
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
        DataObject doRet = null;
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            PartialCashDeskBalanceDO doOrder = new PartialCashDeskBalanceDO();
            doOrder.setCdskId(0);
            lRet = 
PartialCashDeskBalanceDAO.select((PartialCashDeskBalanceDO)doFilter, doOrder, 
                                 null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        PartialCashDeskBalanceDO doRow = new PartialCashDeskBalanceDO();
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        PartialCashDeskBalanceDO doRow = null;
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        PartialCashDeskBalanceDO doRow = new PartialCashDeskBalanceDO();
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        PartialCashDeskBalanceDO doRow = new PartialCashDeskBalanceDO();
        return doRow;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CorteParcialForm forma = (CorteParcialForm)form;
        PartialCashDeskBalanceDO doRow = new PartialCashDeskBalanceDO();
        HttpSession sesion = request.getSession();
        Date dNow = new Timestamp(System.currentTimeMillis());
        doRow.setPcdskbDate(dNow);
        doRow.setPcdskbStatus(Constants.POR_REVISAR);
        doRow.setCdskId(((UsersVO)sesion.getAttribute("datosCajera")).getCdskId());
        String sTmp = null;
        if ((sTmp = forma.getMontoMonedas()) != null && sTmp.length() != 0)
            doRow.setPcdskbCoinsAmount(Double.parseDouble(sTmp));
        if ((sTmp = forma.getMontoBilletes()) != null && sTmp.length() != 0)
            doRow.setPcdskbBillsAmount(Double.parseDouble(sTmp));
        /*
        if ((sTmp = forma.getMontoVales()) != null && sTmp.length() != 0)
            doRow.setPcdskbBondsAmount(Double.parseDouble(sTmp));
        if ((sTmp = forma.getCantidadVales()) != null && sTmp.length() != 0)
            doRow.setPcdskbBondsQuantity(Long.parseLong(sTmp));
        */
        if ((sTmp = forma.getMontoVouchers()) != null && sTmp.length() != 0)
            doRow.setPcdskbVoucherAmount(Double.parseDouble(sTmp));
        if ((sTmp = forma.getCantidadVouchers()) != null && sTmp.length() != 0)
            doRow.setPcdskbVoucherQuantity(Long.parseLong(sTmp));
        if ((sTmp = forma.getMontoCheques()) != null && sTmp.length() != 0)
            doRow.setPcdskbCheckAmount(Double.parseDouble(sTmp));
        if ((sTmp = forma.getCantidadCheques()) != null && sTmp.length() != 0)
            doRow.setPcdskbCheckQuantity(Long.parseLong(sTmp));
        return doRow;
    }
}
