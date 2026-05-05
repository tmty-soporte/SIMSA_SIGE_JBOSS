package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.DtReportsDO;
import com.tecmty.db.bean.HisTicketVO;
import com.tecmty.db.bean.PayLocalizationsDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.DtReportsDAO;
import com.tecmty.db.dao.PaysDAO;
import com.tecmty.mngr.AplicaPagosMngr;
import com.tecmty.mngr.ConstantsMngr;
import com.tecmty.mngr.VentanillasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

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


public class CorteCajaAction extends ActionBase {
    private static Log log = LogFactory.getLog(CorteCajaAction.class);

    protected String doAction(ActionMapping mapping, ActionForm form, 
                              HttpServletRequest request, 
                              HttpServletResponse response, 
                              Pager pager) throws ServletException, 
                                                  SCAException {

        FormBase forma = (FormBase)form; //Tomamos forma
        ActionErrors aes = getErrors(request); //Para manejo errores
        List lTmp = null; // lista temporal sirve en todo el do
        String sRet = "success"; // de entrada forward a success
        if (pager != null)
            pager.setPager(null);
        HttpSession session = request.getSession(); // obtenemos session
        session.setAttribute("CorteCajaAction.ticket", new Long(0)); // 
        session.setAttribute("corteFace", "");
        long validaIp = ((Long)session.getAttribute("NET_VERIFIER_VALID")).longValue();
        UsersVO voUser = new UsersVO(); // creamos voUser
        UserSession user = getUser(request); // creamos UserSession
        voUser.setUserId(user.getUserId()); // poners UserId en voUser  
        Date dNow = 
            new Timestamp(System.currentTimeMillis()); //Obtenemos fecha
        try {
            voUser = 
                    (UsersVO)PaysDAO.getUserCashier((UsersVO)voUser); //obtengo la caja del usuario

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
            try {

                if (VentanillasMngr.getCajaAbierta(voUser.getCdskId(), 
                                                   request.getRemoteAddr()) != 
                    0L) {
                    voUser.setHcdskStatus(Constants.ABIERTO);
                } else {
                    if (VentanillasMngr.getCajaAbiertaOtroEquipo(voUser.getCdskId(), 
                                                                 request.getRemoteAddr()) != 
                        0L) {
                        lTmp = 
VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                        aes.add("mensajeDeError", 
                                new ActionMessage("corteC.error", lTmp.get(0), 
                                                lTmp.get(1), lTmp.get(2)));
                        saveErrors(request, aes);
                        forma.reset(mapping, request);
                        sRet = "toIndex";
                    } else {
                        voUser.setHcdskStatus(Constants.CERRADO);
                    }
                }

                session.setAttribute("aperturaCaja", voUser);

            } catch (SQLException e) {
                log.error(e);
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);
            }
        } else { //si no tiene entonces le aviso que no tiene caja asignada
            aes.add("mensajeDeError", new ActionMessage("login.noCaja"));
            saveErrors(request, aes);
            forma.reset(mapping, request);
            sRet = "toIndex";
        }
        //------------------------------------------------------------------------
        //----------AXN PARA ABRIR EL REPORTE DE CAJA DETALLADO-------------------
        //------------------------------------------------------------------------
        if ("findReporteCajera".equals(forma.getAxn())) {
            try {
                //-----------------------------------------------------------------
                //--Usamos un StringBuffer para generar la descripcion a insertar--
                //-----------------------------------------------------------------
                StringBuffer sbDtrDescription = new StringBuffer("user_id=");
                sbDtrDescription.append(user.getUserId());
                sbDtrDescription.append("&p_fec_ini=");
                sbDtrDescription.append(Constants.REPORTS_FORMAT.format(VentanillasMngr.getFechaAbierta(voUser.getCdskId(), 
                                                                                                        request.getRemoteAddr())));
                sbDtrDescription.append("&p_fec_fin=");
                sbDtrDescription.append(Constants.REPORTS_FORMAT.format(dNow));
                sbDtrDescription.append("&p_cdsk_id=");
                sbDtrDescription.append(voUser.getCdskId());
                //-----------------------------------------------------------------
                //--Insertamos en DT_REPORTS la Descripcion generada anteriormente.
                //-----------------------------------------------------------------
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
                forma.setAxn("resumen.cajera");
            } catch (SQLException e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }
        //-----------------------------------------------------------------
        //--AXN QUE MUESTRA TICKETS COBRADOS DESDE LA APERTURA DE CAJA-----
        //-----------------------------------------------------------------
        if ("resumen.cajera".equals(forma.getAxn())) {
            try {
                HisTicketVO hisTicketVO = 
                    VentanillasMngr.getNumTickets(voUser.getCdskId(), 
                                                  VentanillasMngr.getFechaAbierta(voUser.getCdskId(), 
                                                                                  request.getRemoteAddr()));
                session.setAttribute("CorteCajaAction.ticket", 
                                     new Long(hisTicketVO.getNumTickets()));
                session.setAttribute("corteFace", "yabusco");
            } catch (Exception e) {
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorcerrada"));
                saveErrors(request, aes);
                log.error(e.getMessage());
            }
        }

        if ("cierracaja".equals(forma.getAxn())) {
            try {
                lTmp = 
VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                if (lTmp.size() == 4)
                    voUser.setHcdskId(((Double)lTmp.get(3)).longValue());
                else {
                    aes.add("mensajeDeError", 
                            new ActionMessage("corteC.errorcerrada2"));
                    saveErrors(request, aes);
                }

            } catch (SQLException e) {
                log.error(e);
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);

            }
            voUser.setIpAddr(request.getRemoteAddr());
            VentanillasMngr.RegistroHISCASHDESK("cerrarCaja", voUser, doPAYLOC, 
                                                null);
            //-------------------
            try {

                if (VentanillasMngr.getCajaAbierta(voUser.getCdskId(), 
                                                   request.getRemoteAddr()) != 
                    0L) {
                    voUser.setHcdskStatus(Constants.ABIERTO);
                } else {
                    if (VentanillasMngr.getCajaAbiertaOtroEquipo(voUser.getCdskId(), 
                                                                 request.getRemoteAddr()) != 
                        0L) {
                        lTmp = 
VentanillasMngr.getDescripcionCajaAbierta(voUser.getCdskId());
                        aes.add("mensajeDeError", 
                                new ActionMessage("corteC.error", lTmp.get(0), 
                                                lTmp.get(1), lTmp.get(2)));
                        saveErrors(request, aes);
                        forma.reset(mapping, request);
                        sRet = "toIndex";
                    } else {
                        voUser.setHcdskStatus(Constants.CERRADO);
                    }
                }
                session.setAttribute("aperturaCaja", voUser);

            } catch (SQLException e) {
                log.error(e);
                aes.add("mensajeDeError", 
                        new ActionMessage("corteC.errorfalla"));
                saveErrors(request, aes);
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
}
