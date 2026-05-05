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
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.RevisionCorteParcialForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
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


public class RevisionCorteParcialAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(RevisionCorteParcialAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * (NULL):          Acción por default que se encarga de mostrar en pantalla los nombres de quienes han realizado 
     * Cortes Parciales y tienen estatus de POR REVISAR. Si quien intenta ingresar a la revisión no
     * cuenta con una caja asignada, le desplegará en pantalla error y redireccionará al menu.
     * self.update:     Cambia el estatus a REVISADO el Corte Parcial que esta siendo procesado.
     * self.deleteM:    Borra aquel Corte Parcial que se considere no cumpla con los parámetros fijados (que las
     * cantidades físicas no coincidan).
     * self.find:       Busca en Base de Datos el detalle del Corte Parcial realizado, para dar opción a eliminar el 
     * Corte Parcial o darlo como REVISADO.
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
        ActionErrors aes = getErrors(request);
        FormBase forma = (FormBase)form;
        PartialCashDeskBalanceVO voTmp = new PartialCashDeskBalanceVO();
        voTmp.setPcdskbDate(new Timestamp(System.currentTimeMillis()));
        voTmp.setPcdskbStatus(Constants.POR_REVISAR);
        request.setAttribute("corteCajera", voTmp);
        if ("self.update".equals(forma.getAxn())) {
            update(buildRowForUpdate(forma, request), 
                   buildFilterForUpdate(forma, request), null);
            forma.setAxn("");
        }
        if ("self.deleteM".equals(forma.getAxn())) {
            deleteMany(buildRowsForDelete(forma, request), null);
            forma.setAxn("");
        }
        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
            UsersVO voUser = new UsersVO();
            HttpSession sesion = request.getSession();
            long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
            UserSession user = getUser(request);
            voUser.setUserId(user.getUserId());
            if ((UsersVO)UsersDAO.getUserCashier((UsersVO)voUser) == null) {
                aes.add("mensajeDeError", new ActionMessage("login.noCaja"));
                sRet = "toIndex";
            } else {
                voUser = (UsersVO)UsersDAO.getUserCashier((UsersVO)voUser);
                sesion.setAttribute("datosCajera", voUser);
                ((RevisionCorteParcialForm)forma).setCorteId("");
                ((RevisionCorteParcialForm)forma).setPcdskbId("");
                //FIXME enviar PaylocId
                PayLocalizationsDO doPAYLOC;
                try {
                    doPAYLOC = 
                            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                } catch (SCAException e) {
                    throw new SCAException(e);
                }
                //doCorte.setPaymentLocId(doPAYLOC.getPaylocId());
                comboRevision(doPAYLOC.getPaylocId(), sesion, request, forma);
            }
        }
        if ("self.find".equals(forma.getAxn())) {
            PartialCashDeskBalanceVO doCorte = new PartialCashDeskBalanceVO();
            doCorte = 
                    (PartialCashDeskBalanceVO)DataObject.buildFromDO(findCorte((DataObject)buildFilterForFind(forma, 
                                                                                                              request), 
                                                                               null), 
                                                                     new PartialCashDeskBalanceVO());
            ((RevisionCorteParcialForm)forma).setCorteId(String.valueOf(doCorte.getPcdskbId()));
            request.setAttribute("corte", doCorte);
            request.setAttribute("corteCajera", voTmp);
            forma.setAxn("");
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
        return 0;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                PartialCashDeskBalanceDO doFilter = 
                    (PartialCashDeskBalanceDO)it.next();
                iRet = PartialCashDeskBalanceDAO.delete(doFilter, conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
PartialCashDeskBalanceDAO.update((PartialCashDeskBalanceDO)doRow, 
                                 (PartialCashDeskBalanceDO)doFilter, 
                                 conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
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

    /**
     * Función que busca los detalles de un Corte Parcial realizado.
     * 
     * @param doFilter Filtro que contiene el Corte Parcial a ser Revisado
     * @param conGlobal tipo de conexión a usar
     * @return regresa el detalle del Corte Parcial
     * @throws com.tecmty.SCAException lanza excepción en caso de un error en la lógica
     */
    public PartialCashDeskBalanceDO findCorte(DataObject doFilter, 
                                              Connection conGlobal) throws SCAException {
        PartialCashDeskBalanceDO doRet = null;
        try {
            PartialCashDeskBalanceDO doOrder = new PartialCashDeskBalanceDO();
            doOrder.setCdskId(0);
            doRet = 
                    (PartialCashDeskBalanceDO)(PartialCashDeskBalanceDAO.select((PartialCashDeskBalanceDO)doFilter, 
                                                                                doOrder, 
                                                                                conGlobal)).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        PartialCashDeskBalanceDO doFilter = new PartialCashDeskBalanceDO();
        doFilter.setPcdskbId(Long.parseLong(((RevisionCorteParcialForm)form).getCorteId()));
        lRet.add(doFilter);
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        PartialCashDeskBalanceDO doRow = new PartialCashDeskBalanceDO();
        doRow.setPcdskbStatus(Constants.REVISADO);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        PartialCashDeskBalanceDO doRow = new PartialCashDeskBalanceDO();
        doRow.setPcdskbId(Long.parseLong(((RevisionCorteParcialForm)form).getCorteId()));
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
        RevisionCorteParcialForm forma = (RevisionCorteParcialForm)form;
        PartialCashDeskBalanceDO doRow = new PartialCashDeskBalanceDO();
        String sTmp = null;
        if ((sTmp = forma.getPcdskbId()) != null && !sTmp.equals("-1")) {
            doRow.setPcdskbId(Long.parseLong(sTmp));
        }
        return doRow;
    }

    private void comboRevision(long payloc, HttpSession sesion, 
                               HttpServletRequest request, FormBase form) {
        try {
            List lTmp = CashDeskDAO.getCajeraCorteParcialPorRevisar(payloc);
            request.setAttribute("Cajeras.CDSKID", (Object)lTmp);
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }
}
