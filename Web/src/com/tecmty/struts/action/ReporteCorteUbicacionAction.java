package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.bean.HisCashDeskDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.db.dao.HisCashDeskDAO;
import com.tecmty.db.dao.PayLocalizationsDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ReporteCorteUbicacionForm;
import com.tecmty.util.Pager;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.Collections;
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


public class ReporteCorteUbicacionAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(ReporteCorteUbicacionAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws ServletException, 
                                                  SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        ActionErrors aes = getErrors(request);
        UserSession user = getUser(request); // creamos UserSession
        HttpSession session = request.getSession();
        if (pager != null)
            pager.setPager(null);

        if ("showreport".equals(forma.getAxn())) {
            try {
                ReporteCorteUbicacionForm reporteForm = 
                    (ReporteCorteUbicacionForm)forma; //obtengo Forma
                StringBuffer fechaIncio = 
                    new StringBuffer(reporteForm.getFechaCorte());
                fechaIncio.append(" 00:00:00");
                StringBuffer fechaFinal = 
                    new StringBuffer(reporteForm.getFechaCorte());
                fechaFinal.append(" 23:59:59");
                //--Usamos un StringBuffer para generar la descripcion a insertar--
                StringBuffer sbDtrDescription = new StringBuffer("user_id=");
                sbDtrDescription.append(user.getUserId());
                sbDtrDescription.append("&p_fec_ini=");
                sbDtrDescription.append(fechaIncio.toString()); //fecha de inicio
                sbDtrDescription.append("&p_fec_fin=");
                sbDtrDescription.append(fechaFinal.toString()); //fecha del cierre
                sbDtrDescription.append("&p_payment_loc_id=");
                sbDtrDescription.append(reporteForm.getPaylocId());
                //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                DtReportsDO dtRepDO = new DtReportsDO();
                dtRepDO.setDtrDescription(sbDtrDescription.toString());
                dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                DtReportsDAO.insert(dtRepDO, null);
                String REPORTE_CORTE_UBICACION_PATH = "?" + session.getAttribute("DBUSR_REPORTS") + "&report=" + session.getAttribute("REP_PREFIX_NAME") + "REP12_CORTECAJA.rdf";
                REPORTE_CORTE_UBICACION_PATH += "&destype=CACHE&desformat=PDF&p_dtr_id=";
                StringBuffer sbuffer = 
                    new StringBuffer(ConstantsMngr.getServiceReportsPath(null)+REPORTE_CORTE_UBICACION_PATH);
                sbuffer.append(dtRepDO.getDtrId());
                response.setStatus(301);
                response.setHeader("Location", sbuffer.toString());
                response.setHeader("Connection", "close");
                forma.setAxn("resumen.cajera");
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }


        if ("showreportConcentrado".equals(forma.getAxn())) {
            try {
                ReporteCorteUbicacionForm reporteForm = 
                    (ReporteCorteUbicacionForm)forma; //obtengo Forma
                StringBuffer fechaIncio = 
                    new StringBuffer(reporteForm.getFechaCorte());
                fechaIncio.append(" 00:00:00");
                StringBuffer fechaFinal = 
                    new StringBuffer(reporteForm.getFechaCorte());
                fechaFinal.append(" 23:59:59");
                //--Usamos un StringBuffer para generar la descripcion a insertar--
                StringBuffer sbDtrDescription = new StringBuffer("user_id=");
                sbDtrDescription.append(user.getUserId());
                sbDtrDescription.append("&p_fec_ini=");
                sbDtrDescription.append(fechaIncio.toString()); //fecha de inicio
                sbDtrDescription.append("&p_fec_fin=");
                sbDtrDescription.append(fechaFinal.toString()); //fecha del cierre
                //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                DtReportsDO dtRepDO = new DtReportsDO();
                dtRepDO.setDtrDescription(sbDtrDescription.toString());
                dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                DtReportsDAO.insert(dtRepDO, null);
                String REPORTE_CORTE_UBICACION_PATH = "?" + session.getAttribute("DBUSR_REPORTS") + "&report=" + session.getAttribute("REP_PREFIX_NAME") + "REP12_CORTECAJA.rdf";
                REPORTE_CORTE_UBICACION_PATH += "&destype=CACHE&desformat=PDF&p_dtr_id=";
                StringBuffer sbuffer = 
                    new StringBuffer(ConstantsMngr.getServiceReportsPath(null)+REPORTE_CORTE_UBICACION_PATH);
                sbuffer.append(dtRepDO.getDtrId());
                response.setStatus(301);
                response.setHeader("Location", sbuffer.toString());
                response.setHeader("Connection", "close");
                forma.setAxn("resumen.cajera");
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);
                log.error(e.getMessage());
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

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = HisCashDeskDAO.getCajasCerradas((HisCashDeskDO)doFilter);
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {

        return null;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        try {
            PayLocalizationsDO doPAYLOC = 
                (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
            if (sesion.getAttribute("ubicacion.LOCID") == null) {
                PayLocalizationsDO doFilter = new PayLocalizationsDO();
                doFilter.setPaylocStatus(Constants.ACTIV);
                if (doPAYLOC.getPaylocId() != Constants.PAY_LOC_ID_MATRIZ)
                    doFilter.setPaylocId(doPAYLOC.getPaylocId());
                List lTmp = 
                    PayLocalizationsDAO.select(doFilter, (PayLocalizationsDO)null, 
                                               null);
                PayLocalizationsDO dotmp = new PayLocalizationsDO();
                dotmp.setPaylocId(-1);
                dotmp.setPaylocDescription("CONCENTRADO");
                if (doPAYLOC.getPaylocId() == Constants.PAY_LOC_ID_MATRIZ)
                    lTmp.add(0, dotmp);
                sesion.setAttribute("ubicacion.LOCID", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        } catch (SCAException e) {
            log.error("Error al obtener los combos", e);
        }
    }
}
