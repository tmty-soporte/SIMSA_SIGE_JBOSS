package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CashDeskDO;
import com.tecmty.db.bean.CashDeskVO;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.bean.HisCashDeskDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.dao.CashDeskDAO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.db.dao.HisCashDeskDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.ReporteCorteCajeraForm;
import com.tecmty.util.Pager;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.util.Collections;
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


public class ReporteCorteCajeraAction extends ActionBase {
    private static Log log = LogFactory.getLog(ReporteCorteCajeraAction.class);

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
        Date dNow = 
            new Timestamp(System.currentTimeMillis()); //Obtenemos fecha
        //if (pager != null)
        //   pager.setPager(null);// lo borro porque despues de mi axn se perdian mis registros

        if ("showreport".equals(forma.getAxn())) {
            try {
                ReporteCorteCajeraForm reporteForm = 
                    (ReporteCorteCajeraForm)forma; //obtengo Forma
                HisCashDeskDO hisDO = new HisCashDeskDO(); //Creo DO
                hisDO.buildPk(reporteForm.getPk()); // le paso el PK en cuestion
                HisCashDeskDO doOrder = new HisCashDeskDO(); //Creo doOrder
                doOrder.setHcdskDate(dNow); //Ordeno por fecha
                HisCashDeskDO doFilter = new HisCashDeskDO(); //Creo Filtro
                doFilter.setHcdskId(hisDO.getHcdskId()); //Filtro por HcdskId
                List temp = 
                    HisCashDeskDAO.select(doFilter, doOrder, null); //Trae 2 registros apertura y cierre
                if (temp.size() > 1) { //Verifico que no venga lista vacia
                    HisCashDeskDO aperturaDO = (HisCashDeskDO)temp.get(0);
                    HisCashDeskDO cierreDO = (HisCashDeskDO)temp.get(1);
                    //--Usamos un StringBuffer para generar la descripcion a insertar--
                    StringBuffer sbDtrDescription = 
                        new StringBuffer("user_id=");
                    sbDtrDescription.append(user.getUserId());
                    sbDtrDescription.append("&p_fec_ini=");
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(aperturaDO.getHcdskDate())); //fecha de inicio
                    sbDtrDescription.append("&p_fec_fin=");
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(cierreDO.getHcdskDate())); //fecha del cierre
                    sbDtrDescription.append("&p_cdsk_id=");
                    sbDtrDescription.append(aperturaDO.getCdskId()); //puedo usar cualquiera el cdsk_id debe ser el mismo
                    //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                    DtReportsDO dtRepDO = new DtReportsDO();
                    dtRepDO.setDtrDescription(sbDtrDescription.toString());
                    dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                    DtReportsDAO.insert(dtRepDO, null);
                    String REPORTE_CORTE_CAJERA_PATH = "?" + session.getAttribute("DBUSR_REPORTS") + "&report=" + session.getAttribute("REP_PREFIX_NAME") + "REP07_CORTE_DET.rdf";
                    REPORTE_CORTE_CAJERA_PATH += "&destype=CACHE&desformat=PDF&p_dtr_id=";
                    StringBuffer sbuffer = 
                        new StringBuffer(ConstantsMngr.getServiceReportsPath(null)+REPORTE_CORTE_CAJERA_PATH);
                    sbuffer.append(dtRepDO.getDtrId());
                    response.setStatus(301);
                    response.setHeader("Location", sbuffer.toString());
                    response.setHeader("Connection", "close");

                } else { //si viene vacia algo esta mal aviso al usuario
                    aes.add("mensajeDeError", 
                            new ActionMessage("corteC.errorfalla"));
                    saveErrors(request, aes);
                }


            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }

        }
        if ("showreportcaratula".equals(forma.getAxn())) {
            try {
                ReporteCorteCajeraForm reporteForm = 
                    (ReporteCorteCajeraForm)forma; //obtengo Forma
                HisCashDeskDO hisDO = new HisCashDeskDO(); //Creo DO
                hisDO.buildPk(reporteForm.getPk()); // le paso el PK en cuestion
                HisCashDeskDO doOrder = new HisCashDeskDO(); //Creo doOrder
                doOrder.setHcdskDate(dNow); //Ordeno por fecha
                HisCashDeskDO doFilter = new HisCashDeskDO(); //Creo Filtro
                doFilter.setHcdskId(hisDO.getHcdskId()); //Filtro por HcdskId
                List temp = 
                    HisCashDeskDAO.select(doFilter, doOrder, null); //Trae 2 registros apertura y cierre
                if (temp.size() > 1) { //Verifico que no venga lista vacia
                    HisCashDeskDO aperturaDO = (HisCashDeskDO)temp.get(0);
                    HisCashDeskDO cierreDO = (HisCashDeskDO)temp.get(1);
                    //--Usamos un StringBuffer para generar la descripcion a insertar--
                    StringBuffer sbDtrDescription = 
                        new StringBuffer("user_id=");
                    sbDtrDescription.append(user.getUserId());
                    sbDtrDescription.append("&p_fec_ini=");
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(aperturaDO.getHcdskDate())); //fecha de inicio
                    sbDtrDescription.append("&p_fec_fin=");
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(cierreDO.getHcdskDate())); //fecha del cierre
                    sbDtrDescription.append("&p_cdsk_id=");
                    sbDtrDescription.append(aperturaDO.getCdskId()); //puedo usar cualquiera el cdsk_id debe ser el mismo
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

                } else { //si viene vacia algo esta mal aviso al usuario
                    aes.add("mensajeDeError", 
                            new ActionMessage("corteC.errorfalla"));
                    saveErrors(request, aes);
                }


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
        ReporteCorteCajeraForm forma = (ReporteCorteCajeraForm)form;
        HisCashDeskDO hisCashDeskDO = new HisCashDeskDO();
        hisCashDeskDO.setHcdskStatus(Constants.CERRADO);
        HttpSession sesion = request.getSession();
        long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
        PayLocalizationsDO doPAYLOC = 
            (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
        if (doPAYLOC.getPaylocId() != 
            Constants.PAY_LOC_ID_MATRIZ) //aqui se verifica si no es de matriz
            hisCashDeskDO.setPaylocId(doPAYLOC.getPaylocId());
        log.debug(Long.toString(doPAYLOC.getPaylocId()));
        if (Long.parseLong(forma.getCdskId()) > -1)
            hisCashDeskDO.setCdskId(Long.parseLong(forma.getCdskId()));
        if (forma.getFechaCorte() != null && 
            !forma.getFechaCorte().equals("")) {
            try {
                hisCashDeskDO.setHcdskDate(Constants.DATE_FORMAT.parse(forma.getFechaCorte()));
            } catch (ParseException e) {
                throw new SCAException(e);
            }
        }
        return hisCashDeskDO;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("cajera.CDSKID") == null) {
                CashDeskDO doFilter = new CashDeskDO();
                List lTmp = CashDeskDAO.getUsuario2(doFilter, "CD.CDSK_ID");
                CashDeskVO dotmp = new CashDeskVO();
                dotmp.setCdskId(-1);
                dotmp.setUsuario("TODAS");
                lTmp.add(0, dotmp);
                sesion.setAttribute("cajera.CDSKID", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }
}
