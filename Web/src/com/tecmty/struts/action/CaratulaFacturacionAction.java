package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.struts.form.CaratulaFacturacionForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CaratulaFacturacionAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(CaratulaFacturacionAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";

        FormBase forma = (FormBase)form;
        CaratulaFacturacionForm cfForm = (CaratulaFacturacionForm)forma;
        UserSession user = getUser(request);
        Connection con = null;
        HttpSession session = request.getSession();
        if ("self.find".equals(forma.getAxn())) {

            long contador = 0;
            try {
                contador = 
                        FacturacionMngr.getCaratulaFacturacion(Long.parseLong(cfForm.getSubsistema()), 
                                                               Long.parseLong(cfForm.getSector()), 
                                                               cfForm.getPeriodo());
            } catch (SQLException e) {
                log.error(e.getMessage());
            }


            if (contador > 0) {
                try {

                    con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    String sTmp = 
                        FacturacionMngr.EmisionCaratulaFacturacion(cfForm.getSubsistema(), 
                                                                   cfForm.getSector(), 
                                                                   cfForm.getPeriodo(), 
                                                                   user, con);
                                                                   
                    ReportCaller rc = new ReportCaller("REP28_CARATULA_FACTURACION.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                    request.setAttribute(FORWARD_RET,
                                         rc.runReport(Long.parseLong(sTmp)));
                    sRet = null;
                    con.commit();

                } catch (SQLException e) {
                    log.error(e.getMessage());
                }

            }
            /*else{
		        request.setAttribute("carfac.alerta",Constants.CARATULA_FACTURACION_ALERTA);
		    }*/
        }

        if ("imprimirDetalle".equals(forma.getAxn())) {

            long contador = 0;
            try {
                contador = 
                        FacturacionMngr.getCaratulaFacturacion(Long.parseLong(cfForm.getSubsistema()), 
                                                               Long.parseLong(cfForm.getSector()), 
                                                               cfForm.getPeriodo());
            } catch (SQLException e) {
                log.error(e.getMessage());
            }

            if (contador > 0) {
                try {


                    con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                    String sTmp = 
                        FacturacionMngr.EmisionCaratulaFacturacion(cfForm.getSubsistema(), 
                                                                   cfForm.getSector(), 
                                                                   cfForm.getPeriodo(), 
                                                                   user, con);

                    ReportCaller rc = new ReportCaller("REP29_CF_DETALLE_INCIDENCIAS.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                    request.setAttribute(FORWARD_RET,
                                         rc.runReport(Long.parseLong(sTmp)));
                    sRet = null;
                    con.commit();

                } catch (SQLException e) {
                    log.error(e.getMessage());
                }


            }
            /*else{
				request.setAttribute("carfac.alerta",Constants.CARATULA_FACTURACION_ALERTA);
				
			}*/
        }

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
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
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        return null;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {

        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("subsistema.CARATULAFAC") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistema.CARATULAFAC", (Object)lTmp);
            }

            if (sesion.getAttribute("sectores.CARATULAFAC") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectores.CARATULAFAC", (Object)lTmp);
            }

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}
