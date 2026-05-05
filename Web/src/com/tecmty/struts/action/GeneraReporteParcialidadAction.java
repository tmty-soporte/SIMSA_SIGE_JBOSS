package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.bean.GeneraPacialidadDO;
import com.tecmty.db.bean.HisCashDeskDO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.db.dao.HisCashDeskDAO;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.GeneraReporteParcialidadForm;
import com.tecmty.util.Pager;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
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


public class GeneraReporteParcialidadAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(GeneraReporteParcialidadAction.class);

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
                GeneraReporteParcialidadForm reporteForm = 
                    (GeneraReporteParcialidadForm)forma; //obtengo Forma
                //--Usamos un StringBuffer para generar la descripcion a insertar--
                StringBuffer sbDtrDescription = new StringBuffer("USER_ID=");
                sbDtrDescription.append(user.getUserId());
                if (!reporteForm.getCuenta().equals("") && 
                    reporteForm.getCuenta() != null) {
                    sbDtrDescription.append("&P_ACC_ID=");
                    sbDtrDescription.append(reporteForm.getCuenta());
                }
                sbDtrDescription.append("&P_CON_ID=");
                sbDtrDescription.append(Constants.CON_ID_PARCIALIDAD);
                if (reporteForm.getEstatus().equals("0")) {
                    sbDtrDescription.append("&P_PAGADO=");
                    sbDtrDescription.append(Constants.PAGADO_0);
                }
                if (reporteForm.getEstatus().equals("1")) {
                    sbDtrDescription.append("&P_PAGADO=");
                    sbDtrDescription.append(Constants.PAGADO_1);
                }
                if (!reporteForm.getParcialidad().equals("") && 
                    reporteForm.getParcialidad() != null) {
                    sbDtrDescription.append("&P_HPAR_ID=");
                    sbDtrDescription.append(reporteForm.getParcialidad());
                }
                //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                DtReportsDO dtRepDO = new DtReportsDO();
                dtRepDO.setDtrDescription(sbDtrDescription.toString());
                dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                log.debug(String.valueOf(dtRepDO.getDtrId()));
                DtReportsDAO.insert(dtRepDO, null);
                String REPORTE_PARCIALIDADES_PATH = "?" + session.getAttribute("DBUSR_REPORTS") + "&report=" + session.getAttribute("REP_PREFIX_NAME")  + "REP14_PARCIALIDADES.rdf";
                REPORTE_PARCIALIDADES_PATH += "&destype=CACHE&desformat=PDF&p_dtr_id=";
                StringBuffer sbuffer = 
                    new StringBuffer(ConstantsMngr.getServiceReportsPath(null) + REPORTE_PARCIALIDADES_PATH);
                sbuffer.append(dtRepDO.getDtrId());
                response.setStatus(301);
                response.setHeader("Location", sbuffer.toString());
                response.setHeader("Connection", "close");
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
        if (sesion.getAttribute("generaReporteParcialidad.ESTATUS") == null) {
            List lTmp = new ArrayList();
            GeneraPacialidadDO dotmp = new GeneraPacialidadDO();
            GeneraPacialidadDO dotmp2 = new GeneraPacialidadDO();
            GeneraPacialidadDO dotmp3 = new GeneraPacialidadDO();
            dotmp.setDescripcion("TODOS");
            dotmp.setEstatus(-1);
            lTmp.add(dotmp);
            dotmp2.setDescripcion("NO PAGADOS");
            dotmp2.setEstatus(0);
            lTmp.add(dotmp2);
            dotmp3.setDescripcion("PAGADOS");
            dotmp3.setEstatus(1);
            lTmp.add(dotmp3);
            sesion.setAttribute("generaReporteParcialidad.ESTATUS", 
                                (Object)lTmp);
        }

    }
}
