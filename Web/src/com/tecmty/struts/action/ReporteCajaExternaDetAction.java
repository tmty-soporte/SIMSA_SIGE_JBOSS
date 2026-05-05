package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatPaymentStoresDO;
import com.tecmty.db.bean.CatRatesDO;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.dao.CatPaymentStoresDAO;
import com.tecmty.db.dao.CatRatesDAO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ReporteCajaExternaDetForm;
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


public class ReporteCajaExternaDetAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(ReporteCajaExternaDetAction.class);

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
                ReporteCajaExternaDetForm reporteForm = 
                    (ReporteCajaExternaDetForm)forma; //obtengo Forma
                StringBuffer fechaInicio = 
                    new StringBuffer(reporteForm.getFechaInicio());
                fechaInicio.append(" 00:00:00");
                StringBuffer fechaFinal = 
                    new StringBuffer(reporteForm.getFechaFinal());
                fechaFinal.append(" 23:59:59");
                //--Usamos un StringBuffer para generar la descripcion a insertar--
                StringBuffer sbDtrDescription = new StringBuffer("USER_ID=");
                sbDtrDescription.append(user.getUserId());
                sbDtrDescription.append("&P_STORE_ID=");
                sbDtrDescription.append(reporteForm.getStoreId());
                sbDtrDescription.append("&P_FEC_INI=");
                sbDtrDescription.append(fechaInicio.toString()); //fecha de inicio
                sbDtrDescription.append("&P_FEC_FIN=");
                sbDtrDescription.append(fechaFinal.toString()); //fecha del cierre
                 sbDtrDescription.append("&P_RTE_ID=");
                 sbDtrDescription.append(reporteForm.getRteId());
                 sbDtrDescription.append("&P_TIPO_PAGO=");
                 sbDtrDescription.append(reporteForm.getTipoPago());
                //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                DtReportsDO dtRepDO = new DtReportsDO();
                dtRepDO.setDtrDescription(sbDtrDescription.toString());
                dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                DtReportsDAO.insert(dtRepDO, null);
                String REPORTE_CORTE_EXTERNA_DETALLE_PATH = "?" + session.getAttribute("DBUSR_REPORTS") + "&report=" + session.getAttribute("REP_PREFIX_NAME") + "REP21_CORTE_DET_CE.rdf";
                REPORTE_CORTE_EXTERNA_DETALLE_PATH += "&destype=CACHE&desformat=PDF&p_dtr_id=";
                StringBuffer sbuffer = 
                    new StringBuffer(ConstantsMngr.getServiceReportsPath(null)+REPORTE_CORTE_EXTERNA_DETALLE_PATH);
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

    protected List find(DataObject doFilter, Connection conGlobal) {
        return Collections.EMPTY_LIST;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("cajaExternaDet.STOREID") == null) {

                CatPaymentStoresDO doFilter = new CatPaymentStoresDO();
                doFilter.setStoreStatus("ACTIVO%");
                List lTmp = 
                    CatPaymentStoresDAO.select(doFilter, (CatPaymentStoresDO)null, 
                                               null);
                sesion.setAttribute("cajaExternaDet.STOREID", (Object)lTmp);
            }
            if (sesion.getAttribute("cajaExternaDet.RTEID") == null) {

                CatRatesDO doFilter = new CatRatesDO();
                doFilter.setRteStatus("ACTIVO%");
                List lTmp = 
                    CatRatesDAO.select(doFilter, (CatRatesDO)null, 
                                               null);
                sesion.setAttribute("cajaExternaDet.RTEID", (Object)lTmp);
            }
            
            if (sesion.getAttribute("tipoPago") == null) {
                sesion.setAttribute("tipoPago", 
                                    (Object)Constants.getTipoPago());
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }
}
