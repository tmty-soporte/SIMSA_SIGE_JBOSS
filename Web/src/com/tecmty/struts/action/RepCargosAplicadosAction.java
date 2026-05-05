package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.MovementsDO;
import com.tecmty.db.bean.MovementsVO;
import com.tecmty.db.dao.MovementsDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.struts.form.CatMovimientoForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class RepCargosAplicadosAction extends ActionBase {
    private static Log log = LogFactory.getLog(RepCargosAplicadosAction.class);

    /**
     * @param mapping            usado para obtener esta instancia
     * @param form               que contiene a la accion para saber que hacer
     * @param request            el HTTP REQUEST que estamos utilizando
     * @param response           el HTTP REPONSE que estamos utilizando
     * @param pager              la paginacion para los datos que vayamos a imprimir
     * @return                   lo que regresaremos para el forward del strut
     * @throws IOException       ecxepcion de entrada y salida cuando ocurre un error logico
     * @throws ServletException  ecxepción que ocurre cuando hay un error logico
     * 
     * axiones:
     * busqueda.- Es  la única acción que se ejecuta la cual nostrae información de los conceptos
     * que estan en los grupos de Pructos Ahorradores, Otros Cargos Ventanillas y Otros Cargos
     * 
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        boolean paginacion = false;
        List regs = null;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");

        if (pager != null) {
            pager.setPager(null);
        }
        List cargos = new ArrayList();
        FormBase forma = (FormBase)form;
        CatMovimientoForm formaCargos = (CatMovimientoForm)forma;
        String axn = formaCargos.getAxn();
        if (forma.getAxn() == null || forma.getAxn().equals("")) {
        }
        if ("busqueda".equals(axn)) {

            try { //Traemos la lista de movimientos con saldo pagado,pendiente y parcialmente pagados
                cargos = 
                        MovementsDAO.getCargos(Long.parseLong(formaCargos.getConId()), 
                                               formaCargos.getFechaInicial(), 
                                               formaCargos.getFechaFinal());
                long pagados = 0;
                long pagadoparcial = 0;
                long saldopendiente = 0;
                double monto = 0.0;
                String sCadenaFolio = AclaracionesMngr.getCadenaFolio();
                for (Iterator it = cargos.iterator(); it.hasNext(); ) {
                    MovementsVO voTmp = (MovementsVO)it.next();
                    if (voTmp.getMovsId() == Constants.STATUS_PAGADO)
                        pagados++; //se incrementa en uno a los movimientos Pagados
                    if (voTmp.getMovsId() == 
                        Constants.STATUS_PAGADO_PARCIALMENTE)
                        pagadoparcial++; //se incrementa en uno a los movimientos parcialmente pagados
                    if (voTmp.getMovsId() == Constants.STATUS_SALDO_PENDIENTE)
                        saldopendiente++; //se incrementa en uno a los movimientos con saldo pendiente
                    if (voTmp.getMovTotal() != 0)
                        monto += voTmp.getMovTotal();
                    String cadena = null;
                    cadena = sCadenaFolio;
                    voTmp.setNumReferencia(AclaracionesMngr.calcReferenciaFolio(String.valueOf(voTmp.getFolId()),cadena));
                    request.setAttribute("cargos.todos", voTmp);
                }
                regs = cargos;
                sesion.setAttribute("cargos.pagados", String.valueOf(pagados));
                sesion.setAttribute("cargos.pagadoparcial", 
                                    String.valueOf(pagadoparcial));
                sesion.setAttribute("cargos.saldopendiente", 
                                    String.valueOf(saldopendiente));
                sesion.setAttribute("cargos.total", 
                                    String.valueOf(Constants.CURRENCY_FORMAT.format(monto)));

                request.setAttribute("cargos.todos", (Object)cargos);
                
                paginacion = true;
            } catch (SQLException e) {
                log.error(e.getMessage());
            }

        }
        if (paginacion) {
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }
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
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        return iRet;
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
            MovementsDO doOrder = new MovementsDO();
            lRet = MovementsDAO.select((MovementsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        MovementsDO doRow = new MovementsDO();
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        MovementsDO doRow = new MovementsDO();
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        MovementsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new MovementsDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        MovementsDO doRow = new MovementsDO();
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (request.getAttribute("cargosaplicados.conceptos") == null)
            try { //formamos  el combobox con los conceptos de los gupos de
                List lTmp = 
                    MovementsDAO.getConceptos(); // productos ahorradores,otro cargos ventanillas y otros cargos
                sesion.setAttribute("cargosaplicados.conceptos", (Object)lTmp);
            } catch (SQLException e) {
                e.getMessage();
            }

    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        MovementsDO doRow = new MovementsDO();
        return doRow;
    }
}
