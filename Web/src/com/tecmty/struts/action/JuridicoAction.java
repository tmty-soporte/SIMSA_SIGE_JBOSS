package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.LegalDO;
import com.tecmty.db.bean.LegalVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatRatesDAO;
import com.tecmty.db.dao.LegalDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.JuridicoMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.JuridicoForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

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


public class JuridicoAction extends ActionBase {
    private static Log log = LogFactory.getLog(JuridicoAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * findLegal                    Busca en la Base de Datos las cuentas de juridico con los filtros de la forma
     * borrarLegal                  Busca en Base de Datos uno o mas registros y borra
     * juridicoLookUp:              Muestra la lupa de ayuda para buscar un numero de cuenta   
     * 
     * 
     * @param mapping El ActionMapping usado para obtener esta instancia
     * @param form el           FormBase que contiene a la accion para saber que haccer.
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

        boolean paginacion = false;
        List regs = null;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        int pgSize = us.getPageSize();
        if (JuridicoMngr.isDespacho(us.getUserId())) {
            request.setAttribute(Constants.DESPACHO_DE_JURIDICO, "true");
        } else {
            request.setAttribute(Constants.DESPACHO_DE_JURIDICO, "false");
        }
        request.setAttribute("prueba", us.getJobTitleName());
        FormBase forma = (FormBase)form;
        JuridicoForm formas = (JuridicoForm)forma;
        JuridicoForm jForm = (JuridicoForm)forma;

        String axn = forma.getAxn();
        if ("first".equals(axn) || "last".equals(axn) || "jump".equals(axn) || 
            "prev".equals(axn) || "next".equals(axn) || "setPg".equals(axn)) {
            forma.setAxn("pager." + axn);
            sRet = navigate(pager, forma, sesion, request, us);
        }
        if ("borrarLegal".equals(forma.getAxn())) { // elimina los registros especificados

            try {
                JuridicoMngr.borrarMany(buildRowsForDelete(forma, request), 
                                        us.getUserId(), null);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
            forma.reset(mapping, request);
            List lRegs = find(buildFilterForFind(forma, request), null);
            pager.setPager(lRegs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }

        if ("findLegal".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
            sesion.removeAttribute("DescuentosJuridico"); //Quitar Boton de Regresar de descuentos.jsp
            sesion.removeAttribute("vistaVaciaDescuentosJuridico"); //Quitar Boton de Regresar de descuentos.jsp
            sesion.removeAttribute("ParcialidadesJuridico"); //Quitar Boton de Regresar de descuentos.jsp
            sesion.removeAttribute("ParcializarJuridico"); //Quitar Boton de Regresar de descuentos.jsp
            List lRegs = find(buildFilterForFind(forma, request), null);
            pager.setPager(lRegs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        if ("deleteLegal".equals(forma.getAxn())) { // elimina los registros especificados no se usa por cambios de definicion
            deleteMany(buildRowsForDelete(forma, request), null);
            forma.reset(mapping, request);
            List lRegs = find(buildFilterForFind(forma, request), null);
            pager.setPager(lRegs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        if ("juridicoLookUp".equals(forma.getAxn())) {
            sRet = "success";
        }
        if ("asigna".equals(forma.getAxn())) {
            forma.setAxn("");
            JuridicoMngr.asignarMany(JuridicoMngr.buildFilterForAsignar(forma), 
                                     formas, us);
            List lRegs = find(buildFilterForFind(forma, request), null);
            pager.setPager(lRegs);
            pager.setPageSize(pgSize);
            sRet = "success";

        }
        if ("reasignar".equals(forma.getAxn())) {
            forma.setAxn("");
            String[] cbid = formas.getCbId();
            String sTmp = cbid[0];
            String accId = sTmp.split("_")[0];
            formas.setAccId(accId);
            LegalVO voTmp = new LegalVO();
            try {
                if (JuridicoMngr.getaccionesString((long)Double.parseDouble(accId)) != 
                    null && 
                    !("0.0".equals(JuridicoMngr.getaccionesString((long)Double.parseDouble(accId))))) {

                    voTmp = 
                            JuridicoMngr.getdespachosString((long)Double.parseDouble(accId));
                    request.setAttribute("despacho", voTmp);
                } else {

                    voTmp = 
                            JuridicoMngr.getdespachosString((long)Double.parseDouble(accId));
                    request.setAttribute("No_edit", 
                                         Constants.IMPOSIBLE_EDITAR_DESPACHO);
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            } finally {
                request.setAttribute("despacho", voTmp);
                paginacion = true;
                sRet = "reasignar"; //este es el forward
            }
        }
        if ("savereasignacion".equals(forma.getAxn())) {
            String despacho = formas.getLdeptDescription();
            String comentario = formas.getMotivo();
            String cuenta = formas.getAccId();
            LegalVO voTmp = new LegalVO();
            try {

                JuridicoMngr.actualizaciondespacho(despacho, comentario, 
                                                   cuenta, us);
                request.setAttribute("find", "find");
                formas.setMotivo(null);
                formas.setLdeptDescription(null);
                voTmp = 
                        JuridicoMngr.getdespachosString((long)Double.parseDouble(formas.getAccId()));
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            } finally {
                request.setAttribute("despacho", voTmp);
                paginacion = true;
                sRet = "reasignar";
            }

        }
        if ("juridicoAcciones".equals(forma.getAxn())) {
            LegalVO voTmp = new LegalVO();
            voTmp = 
                    JuridicoMngr.getDetalleCta(Long.parseLong(jForm.getAccId4e()));
            request.setAttribute("detalle", voTmp);
            do2form4edit(voTmp, jForm);
            forma.setAxn("");
            sRet = "follow";
        }
        if ("actualizaAcciones".equals(forma.getAxn())) {
            if (JuridicoMngr.validateUpdate(jForm.getAccId4e(), 
                                            jForm.getAccion4e())) {
                LegalDO doRow = new LegalDO();
                LegalDO doFilter = new LegalDO();
                doFilter.setAccId(Long.parseLong(jForm.getAccId4e()));
                doRow.setComments(jForm.getComments4e());
                doRow.setCactId(Long.parseLong(jForm.getAccion4e()));
                Date dNow = new Timestamp(System.currentTimeMillis());
                doRow.setLastUpdateUser(us.getUserId());
                doRow.setLastUpdateDateTime(dNow);
                update(doRow, doFilter, null);
                request.setAttribute("find", "find");
            } else {
                request.setAttribute("error", 
                                     Constants.ERROR_ACTUALIZACION_ACCION_JURIDICO);
                LegalVO voTmp = new LegalVO();
                voTmp = 
                        JuridicoMngr.getDetalleCta(Long.parseLong(jForm.getAccId4e()));
                request.setAttribute("detalle", voTmp);
                do2form4edit(voTmp, jForm);
            }
            sRet = "follow";
        }
        if (forma.getAxn() != null && 
            forma.getAxn().indexOf("imprimir") != -1) {
            Connection con = null;
            String reportName = "";
            List accounts = null;
            if ("imprimirAviso".equals(forma.getAxn())) {
                accounts = JuridicoMngr.buildRowsForPrint(jForm);
                reportName = "REP24_AVISO.rdf";
            }
            if ("imprimirNotificacion".equals(forma.getAxn())) {
                reportName = "REP26_NOTIFICACION.rdf";
            }
            if ("imprimirRequerimiento".equals(forma.getAxn())) {
                accounts = JuridicoMngr.buildRowsForPrint(jForm);
                reportName = "REP25_REQUERIMIENTO.rdf";
            }

            try {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                String sTmp = JuridicoMngr.imprimeReportes(accounts, us, con, jForm);
                con.commit();

                if (sTmp != null) {
                    ReportCaller rc = new ReportCaller(reportName, "CACHE", "", "PDF", (String)sesion.getAttribute("REP_PREFIX_NAME"), (String)sesion.getAttribute("DBUSR_REPORTS"));
                    request.setAttribute(FORWARD_RET,
                        rc.runReport(Long.parseLong(sTmp)));
                    sRet = null;
                }
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
            } finally {
                try {
                    con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }

        if (paginacion) {
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }
        return sRet;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        UserSession us = (UserSession)sesion.getAttribute("session.user");

        try {
            if (sesion.getAttribute("juridico.accion") == null) {
                List lTmp = JuridicoMngr.getAccion();
                ComboBean cb = new ComboBean("-1", "");
                lTmp.add(0, cb);
                sesion.setAttribute("juridico.accion", (Object)lTmp);
            }
            if (sesion.getAttribute("subsistema.SUBID") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistema.SUBID", (Object)lTmp);
            }
            if (sesion.getAttribute("sectores.SECID") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectores.SECID", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifas.RTEID") == null) {
                CatRatesDO doOrder = new CatRatesDO();
                doOrder.setRteId(0);
                List lTmp = CatRatesDAO.select((CatRatesDO)null, doOrder, null);
                CatRatesDO dotmp = new CatRatesDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifas.RTEID", (Object)lTmp);
            }
            if (sesion.getAttribute("juridico.accionTwo") == null) {
                List lTmp = JuridicoMngr.getAccion();
                ComboBean cbTmp = new ComboBean("0", Constants.SIN_ACCION);
                lTmp.add(0, cbTmp);
                ComboBean cb = new ComboBean("-1", "");
                lTmp.add(0, cb);
                sesion.setAttribute("juridico.accionTwo", (Object)lTmp);
            }
            if (sesion.getAttribute("juridico.despachoTwo") == null) {
                List lTmp = JuridicoMngr.getDespacho();
                ComboBean cbTmp = new ComboBean("0", Constants.SIN_DESPACHO);
                lTmp.add(0, cbTmp);
                ComboBean cb = new ComboBean("-1", "");
                lTmp.add(0, cb);
                sesion.setAttribute("juridico.despachoTwo", (Object)lTmp);
            }
            if (sesion.getAttribute("juridico.despacho") == null) {
                List lTmp = JuridicoMngr.getDespacho();
                ComboBean cb = new ComboBean("-1", "");
                lTmp.add(0, cb);
                sesion.setAttribute("juridico.despacho", (Object)lTmp);
            }
            if (sesion.getAttribute("juridico.despacho_asigna") == null) {
                List lTmp = JuridicoMngr.getDespacho();
                sesion.setAttribute("juridico.despacho_asigna", (Object)lTmp);
            }
            if (sesion.getAttribute("juridico.cambiaAccion") == null) {
                List lTmp = JuridicoMngr.getAccion();
                //ComboBean cb = new ComboBean("-1","");
                //lTmp.add(0,cb);
                sesion.setAttribute("juridico.cambiaAccion", (Object)lTmp);
            }
            List lTemporal = JuridicoMngr.getUsuarioDespacho(us.getUserId());
            sesion.setAttribute("juridico.usuarioDespacho", (Object)lTemporal);
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        lRet = JuridicoMngr.getCuentasJuridico((LegalVO)doFilter);
        return lRet;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
        JuridicoForm jForm = (JuridicoForm)targetForm;
        LegalVO voTmp = (LegalVO)sourceDO;
        jForm.setAccion4e(Long.toString(voTmp.getCactId()));
        jForm.setComments4e(voTmp.getComments());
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
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
LegalDAO.update((LegalDO)doRow, (LegalDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {
        return null;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                LegalDO doFilter = (LegalDO)it.next();
                iRet = LegalDAO.delete(doFilter, conGlobal);
            }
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
            LegalDO doFilter = new LegalDO();
            try {
                doFilter.setAccId(Long.parseLong(ids[i]));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        JuridicoForm forma = (JuridicoForm)form;
        LegalVO doRow = new LegalVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRteId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));            
        if ((sTmp = forma.getAccion()) != null && sTmp.length() != 0)
            doRow.setCactId(Long.parseLong(sTmp));
        if ((sTmp = forma.getLdeptId()) != null && sTmp.length() != 0)
            doRow.setLdeptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFechaIngreso()) != null && sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setCreatedDateTime(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getFechaIngresoFinal()) != null && 
            sTmp.length() != 0) {
            try {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setCreatedDateTimeFinal(fdateComp);
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        if ((sTmp = forma.getMesesAdeudo()) != null && sTmp.length() != 0)
            doRow.setDueMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getMesesAdeudoFinal()) != null && sTmp.length() != 0)
            doRow.setDueMonthsFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getSaldo()) != null && sTmp.length() != 0)
            doRow.setTotalDue(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSaldoFinal()) != null && sTmp.length() != 0)
            doRow.setSaldoFinal(Double.parseDouble(sTmp));
        doRow.setStatus(Constants.ACTIV);
        return doRow;
    }
}

