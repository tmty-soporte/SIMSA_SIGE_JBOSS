package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CorteCajaVO;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.bean.HisCashDeskDO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.CashDeskDAO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.db.dao.HisCashDeskDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.CorteCajaForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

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
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CorteCajaCoordiAction extends ActionBase {
    private static Log log = LogFactory.getLog(CorteCajaAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws ServletException, 
                                                  SCAException {
        String sTmp;
        FormBase forma = (FormBase)form; //Tomamos forma
        CorteCajaForm cortecajaForm = (CorteCajaForm)forma; // Obtengo Forma
        CorteCajaVO tempVO = new CorteCajaVO(); // creamos temporal
        ActionErrors aes = getErrors(request); //Para manejo errores
        int pgSize; // para los pagers
        List regs = null; // Lista que llenamos con registros segun sea el caso
        List lTmp = null; // lista temporal sirve en todo el do
        String sRet = "success"; // de entrada forward a success
        if (pager != null)
            pager.setPager(null);
        Double vacio = new Double(0);
        double totalSistema = 0;
        double montoInicial = 0;
        double totalCobrado = 0;
        double totalEntregado = 0;
        HttpSession session = request.getSession(); // obtenemos session
        session.setAttribute("saldo", "0");
        session.setAttribute("saldoImp", vacio);
        //session.setAttribute("limpieza", "0");
        //session.setAttribute("limpiezaImp", vacio);
        session.setAttribute("totalCobrado", vacio);
        session.setAttribute("montoInicial", vacio);
        session.setAttribute("totalSistema", vacio);
        session.setAttribute("totalEntregado", vacio);
        session.setAttribute("RevisaCorteFace", "");
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        UsersVO voUser = new UsersVO(); // creamos voUser
        UserSession us = (UserSession)session.getAttribute("session.user");
        UserSession user = getUser(request); // creamos UserSession
        voUser.setUserId(user.getUserId()); // poners UserId en voUser  
        Date dNow = 
            new Timestamp(System.currentTimeMillis()); //Obtenemos fecha
        Date fechainicio = null;
        Date fecharevision = null;
        String userid;
        long HcdskId;
        try {
            voUser = 
                    (UsersVO)PaysDAO.getUserCashier(voUser); //obtengo la caja del usuario

        } catch (SCAException e) {
            voUser = null;
            log.error(e);
        }
        PayLocalizationsDO doPAYLOC = null;
        if (voUser != null) { //si tiene caja asignada procedo
            doPAYLOC = 
                    (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
            if (doPAYLOC.getPaylocId() == 0) {
                aes.add("mensajeDeError", 
                        new ActionMessage("login.noLocalization"));
                forma.setAxn("VACIO");
                sRet = "toIndex";
            } else {
                voUser.setHcdskDate(dNow);
                voUser.setPaylocId(doPAYLOC.getPaylocId());
                voUser.setPaylocDescription(doPAYLOC.getPaylocDescription());
            }
        } else { //si no tiene entonces le aviso que no tiene caja asignada
            aes.add("mensajeDeError", new ActionMessage("login.noCaja"));
            saveErrors(request, aes);
            forma.reset(mapping, request);
            sRet = "toIndex";
        }
        session.setAttribute("aperturaCaja", voUser);

        if ("findReporteCajera".equals(forma.getAxn())) {
            if (session.getAttribute("HcdskId") != null) {
                HcdskId = ((Long)session.getAttribute("HcdskId")).longValue();
                try {

                    //--Usamos un StringBuffer para generar la descripcion a insertar--
                    StringBuffer sbDtrDescription = 
                        new StringBuffer("user_id=");
                    sbDtrDescription.append(user.getUserId());
                    sbDtrDescription.append("&p_fec_ini=");
                    UsersVO voTMP = 
                        VentanillasMngr.getFechaCajero(HcdskId, Constants.ABIERTO);
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(voTMP.getHcdskDate()));
                    sbDtrDescription.append("&p_fec_fin=");
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(dNow));
                    sbDtrDescription.append("&p_cdsk_id=");
                    sbDtrDescription.append(voTMP.getCdskId());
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
                    forma.setAxn("self.find");
                    session.setAttribute("banderareporte", "banderareporte");
                } catch (SQLException e) {
                    aes.add("mensajeDeError", 
                            new ActionMessage("corteC.errorfalla"));
                    saveErrors(request, aes);
                    log.error(e.getMessage());
                    sRet = "reports";
                }
            } else {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errornovalido"));
                saveErrors(request, aes);
                session.setAttribute("RevisaCorteFace", "");
                sRet = "reports";
            }


        }

        //-------------------------------------------------------------------------
        if ("findReporteCorteCaja".equals(forma.getAxn())) {
            if (session.getAttribute("HcdskId") != null) {
                HcdskId = ((Long)session.getAttribute("HcdskId")).longValue();
                try {

                    //--Usamos un StringBuffer para generar la descripcion a insertar--
                    StringBuffer sbDtrDescription = 
                        new StringBuffer("user_id=");
                    sbDtrDescription.append(user.getUserId());
                    sbDtrDescription.append("&p_fec_ini=");
                    UsersVO voTMP = 
                        VentanillasMngr.getFechaCajero(HcdskId, Constants.ABIERTO);
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(voTMP.getHcdskDate()));
                    sbDtrDescription.append("&p_fec_fin=");
                    sbDtrDescription.append(Constants.REPORTS_FORMAT.format(dNow));
                    sbDtrDescription.append("&p_cdsk_id=");
                    sbDtrDescription.append(voTMP.getCdskId());
                    //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                    DtReportsDO dtRepDO = new DtReportsDO();
                    dtRepDO.setDtrDescription(sbDtrDescription.toString());
                    dtRepDO.setDtrId(VentanillasMngr.getSecuenciaDtResports());
                    DtReportsDAO.insert(dtRepDO, null);
                    String REPORTE_CORTE_UBICACION_PATH = "?" + session.getAttribute("DBUSR_REPORTS") + "&report=" + session.getAttribute("REP_PREFIX_NAME") + "REP12_CORTECAJA.rdf";
                    REPORTE_CORTE_UBICACION_PATH += "&destype=CACHE&desformat=PDF&p_dtr_id=";
                    StringBuffer sbuffer = 
                        new StringBuffer(ConstantsMngr.getServiceReportsPath(null) + REPORTE_CORTE_UBICACION_PATH);
                    sbuffer.append(dtRepDO.getDtrId());
                    response.setStatus(301);
                    response.setHeader("Location", sbuffer.toString());
                    response.setHeader("Connection", "close");
                    forma.setAxn("self.find");
                    session.setAttribute("banderareporte", "banderareporte");
                } catch (SQLException e) {
                    aes.add("mensajeDeError", 
                            new ActionMessage("corteC.errorfalla"));
                    saveErrors(request, aes);
                    log.error(e.getMessage());
                    sRet = "reports";
                }
            } else {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errornovalido"));
                saveErrors(request, aes);
                session.setAttribute("RevisaCorteFace", "");
                sRet = "reports";
            }


        }
        //-------------------------------------------------------------------------


        if ("self.find".equals(forma.getAxn())) {
            try {
                if (session.getAttribute("banderareporte") != null) {
                    sTmp = ((Long)session.getAttribute("HcdskId")).toString();
                    session.removeAttribute("banderareporte");
                } else
                    sTmp = cortecajaForm.getHcdskId();

                if (sTmp != null && 
                    !sTmp.equals("-1")) { //Verifico si selecciono algo
                    HcdskId = Long.parseLong(sTmp);
                    UsersVO temp = new UsersVO();
                    temp = 
VentanillasMngr.getFechaCajero(HcdskId, Constants.ABIERTO);
                    fechainicio = temp.getHcdskDate();
                    userid = temp.getUserId();
                    montoInicial = temp.getHcdskAmount();
                    temp = 
VentanillasMngr.getFechaCajero(HcdskId, Constants.POR_REVISAR);
                    fecharevision = temp.getHcdskDate();
                    regs = 
VentanillasMngr.getConceptosBetween(userid, fechainicio, fecharevision);
                    /*
                    lTmp = 
VentanillasMngr.getCorteLimpiezaBetween(userid, fechainicio, fecharevision);
                    if (lTmp.size() != 0) {
                        tempVO = (CorteCajaVO)lTmp.get(0);
                        session.setAttribute("limpieza", 
                                             new Long(tempVO.getCantidad()));
                        session.setAttribute("limpiezaImp", 
                                             new Double(tempVO.getTotalCajeraLimpieza()));
                        totalCobrado = 
                                totalCobrado + tempVO.getTotalCajeraLimpieza();
                    }*/
                    lTmp = 
VentanillasMngr.getCorteSaldoFavorBetween(userid, fechainicio, fecharevision);
                    if (lTmp.size() != 0) {
                        tempVO = (CorteCajaVO)lTmp.get(0);
                        session.setAttribute("saldo", 
                                             new Long(tempVO.getCantidad()));
                        session.setAttribute("saldoImp", 
                                             new Double(tempVO.getSaldoFavor()));
                        totalCobrado = totalCobrado + tempVO.getSaldoFavor();
                    }
                    for (Iterator i = regs.iterator(); i.hasNext(); ) {
                        tempVO = (CorteCajaVO)i.next();
                        totalCobrado = totalCobrado + tempVO.getImporte();
                    }
                    lTmp = 
VentanillasMngr.getTotalParciales(userid, fechainicio, fecharevision);
                    if (lTmp.size() != 0) {
                        tempVO = (CorteCajaVO)lTmp.get(0);
                        totalEntregado = tempVO.getTotalParciales();
                    }
                    temp = 
(UsersVO)PaysDAO.getUserCashier(temp); //obtengo datos de a quien reviso caja

                    totalSistema = totalCobrado + montoInicial;
                    session.setAttribute("usuario", temp.getUsuarioName());
                    session.setAttribute("totalCobrado", 
                                         new Double(totalCobrado));
                    session.setAttribute("montoInicial", 
                                         new Double(montoInicial));
                    session.setAttribute("totalSistema", 
                                         new Double(totalSistema));
                    session.setAttribute("totalEntregado", 
                                         new Double(totalEntregado));
                    session.setAttribute("RevisaCorteFace", 
                                         "muestraCorte"); //Indico mascara a mostrar
                    session.setAttribute("HcdskId", new Long(HcdskId));
                }

            } catch (Exception e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorcerrada"));
                saveErrors(request, aes);
                log.error(e);
            }
            pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }

        if ("self.update".equals(forma.getAxn())) {
            if (session.getAttribute("HcdskId") != null) {
                try {
                    HcdskId = 
                            ((Long)session.getAttribute("HcdskId")).longValue();
                    session.removeAttribute("HcdskId");
                    HisCashDeskDO doRow = new HisCashDeskDO();
                    HisCashDeskDO doFilter = new HisCashDeskDO();
                    UsersVO temp = new UsersVO();
                    temp = 
VentanillasMngr.getFechaCajero(HcdskId, Constants.ABIERTO);
                    fechainicio = temp.getHcdskDate();
                    userid = temp.getUserId();
                    temp = 
VentanillasMngr.getFechaCajero(HcdskId, Constants.POR_REVISAR);
                    fecharevision = temp.getHcdskDate();
                    lTmp = 
VentanillasMngr.getTotalParciales(userid, fechainicio, fecharevision);
                    if (lTmp.size() != 0) {
                        tempVO = (CorteCajaVO)lTmp.get(0);
                        totalEntregado = tempVO.getTotalParciales();

                    }
                    doRow.setHcdskAmount(totalEntregado);
                    doRow.setHcdskStatus(Constants.CERRADO);
                    doFilter.setHcdskId(HcdskId);
                    doFilter.setHcdskStatus(Constants.POR_REVISAR);
                    HisCashDeskDAO.update(doRow, doFilter, null);
                    session.setAttribute("RevisaCorteFace", "");
                    forma.setAxn("");
                } catch (SQLException e) {
                    aes.add("mensajeDeError", 
                            new ActionMessage("corteC.errornovalido"));
                    saveErrors(request, aes);
                    log.debug(e);
                }
            } else {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errornovalido"));
                saveErrors(request, aes);
                session.setAttribute("RevisaCorteFace", "");
            }
        }

        if ("self.deleteM".equals(forma.getAxn())) {
            if (session.getAttribute("HcdskId") != null) {
                HcdskId = ((Long)session.getAttribute("HcdskId")).longValue();
                session.removeAttribute("HcdskId");
                HisCashDeskDO doFilter = new HisCashDeskDO();
                doFilter.setHcdskId(HcdskId);
                doFilter.setHcdskStatus(Constants.POR_REVISAR);
                try {
                    HisCashDeskDAO.delete(doFilter, null);
                } catch (SQLException e) {
                    log.debug(e);
                    aes.add("mensajeDeError", 
                            new ActionMessage("corteC.errorFalla"));
                    saveErrors(request, aes);
                    session.setAttribute("RevisaCorteFace", "");
                }
                forma.setAxn("");
            } else {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errornovalido"));
                saveErrors(request, aes);
                session.setAttribute("RevisaCorteFace", "");
            }

        }
        setCombos(session, request, forma);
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
            if (sesion.getAttribute("Cajeras.CDSKID") == null) {
                long validaIp = ((Long)sesion.getAttribute("NET_VERIFIER_VALID")).longValue();
                PayLocalizationsDO doPAYLOC = 
                    (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), validaIp);
                List lTmp = 
                    CashDeskDAO.getCajeraCorteGeneralPorRevisar(Constants.POR_REVISAR, 
                                                                doPAYLOC.getPaylocId());
                request.setAttribute("Cajeras.CDSKID", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        } catch (SCAException e) {
            log.error("Error al obtener los combos", e);
        }
    }

}
