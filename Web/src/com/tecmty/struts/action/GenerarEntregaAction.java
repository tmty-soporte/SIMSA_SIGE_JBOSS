package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.DeliveryRangeDO;
import com.tecmty.db.bean.DeliveryRoutesDO;
import com.tecmty.db.bean.RutasDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.DeliveryRangeDAO;
import com.tecmty.db.dao.DeliveryRoutesDAO;
import com.tecmty.db.dao.RutasDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.FacturacionMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.GenerarEntregaForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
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


/**
 */
public class GenerarEntregaAction extends ActionBase {
    private static Log log = LogFactory.getLog(GenerarEntregaAction.class);

    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     *     
     * borraSubRutas   : Elimina una o varias subrutas y reordena el numero de rutas 
     * 
     * agregaSubRutas  : Añade una subruta a la ruta principal del sector
     * 
     * muestraSubRutas : Despliega en pantalla las subrutas en las que se encuentra dividido determinado sector 
     * 
     * muestraRutas    : Despliega la ruta principal en una lista
     *     
     * @param mapping The ActionMapping used to select this instance.
     * @param form The optional ActionForm bean for this request.
     * @param request The HTTP Request we are processing.
     * @param response The HTTP Response we are processing.
     * @param pager el objeto Pager que contiene el conjunto de datos a mostrar
     * @throws IOException
     * @throws ServletException
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {

        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        FormBase forma = (FormBase)form;
        HttpSession sesion = request.getSession();
        GenerarEntregaForm rForm = (GenerarEntregaForm)form;
        request.setAttribute("disabled", "true");
        List lComboLect = new ArrayList();
        for (Iterator i = FacturacionMngr.getNotificadoresName().iterator(); 
             i.hasNext(); ) {
            HashMap hmTmp = (HashMap)i.next();
            String key = 
                Long.toString(((Double)hmTmp.get("DLV_ID")).longValue());
            ComboBean cbTmp = new ComboBean(key, (String)hmTmp.get("NAME"));
            lComboLect.add(cbTmp);
        }
        lComboLect.add(0, new ComboBean("", "Seleccione..."));
        request.setAttribute("comboNotificadores", (Object)lComboLect);
        if ("borraSubRutas".equals(forma.getAxn())) {
            request.setAttribute("disabled", "false");
            Connection con = null;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);

                deleteMany(buildRowsForDelete(rForm, request), con);

                List lTmp = 
                    FacturacionMngr.getDeliveryRanges(rForm.getSubsistema(), 
                                                      rForm.getSector());
                List lRegsUpdate = new ArrayList();
                for (int i = 0; i < lTmp.size(); i++) {
                    DeliveryRangeDO doTmp = (DeliveryRangeDO)lTmp.get(i);
                    DeliveryRangeDO doFilter = new DeliveryRangeDO();
                    doFilter.setSubId(doTmp.getSubId());
                    doFilter.setSecId(doTmp.getSecId());
                    doFilter.setSubRouteId(doTmp.getSubRouteId());
                    lRegsUpdate.add(doFilter);
                    DeliveryRangeDO doRow = new DeliveryRangeDO();
                    doRow.setSubRouteId(i + 1);
                    lRegsUpdate.add(doRow);
                }

                updateMany(lRegsUpdate, con);
                con.commit();
                forma.setCbId(null);
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            } finally {
                try {
                    con.close();
                } catch (SQLException ex) {
                    log.error(ex.getMessage());
                }
            }
            List lRegs = 
                FacturacionMngr.getDeliveryRanges(rForm.getSubsistema(), 
                                                  rForm.getSector());
            pager.setPager(lRegs);
            if (lRegs.size() > 0)
                pager.setPageSize(lRegs.size());
            else
                pager.setPageSize(1);

        }
        if ("agregaSubRutas".equals(forma.getAxn())) {
            DeliveryRangeDO doRow = new DeliveryRangeDO();
            doRow.setSubId(Long.parseLong(rForm.getSubsistema()));
            doRow.setSecId(Long.parseLong(rForm.getSector()));
            doRow.setSubRouteId(FacturacionMngr.getLastDeliverySubRoute(rForm.getSubsistema(), 
                                                                        rForm.getSector()) + 
                                1);
            doRow.setRange(-1);
            request.setAttribute("disabled", "false");
            try {
                DeliveryRangeDAO.insert(doRow, null);
            } catch (SQLException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
            List lRegs = 
                FacturacionMngr.getDeliveryRanges(rForm.getSubsistema(), 
                                                  rForm.getSector());
            pager.setPager(lRegs);
            if (lRegs.size() > 0)
                pager.setPageSize(lRegs.size());
            else
                pager.setPageSize(1);

        }
        if ("muestraSubRutas".equals(forma.getAxn())) {
            List lRegs = new ArrayList();
            List lTmp = 
                FacturacionMngr.getTotalCuentas(rForm.getSubsistema(), rForm.getSector());
            if (lTmp.size() == 0) {
                request.setAttribute("fueraPeriodo", 
                                     Constants.SUBSISTEMA + rForm.getSubsistema() + 
                                     Constants.SECTOR + rForm.getSector() + 
                                     Constants.SIN_FACTURACION);

            } else {
                rForm.setNumCuentas(lTmp.size());
                sesion.setAttribute("rutaEntrega", (Object)lTmp);
                request.setAttribute("disabled", "false");
                lRegs = 
                        FacturacionMngr.getDeliveryRanges(rForm.getSubsistema(), 
                                                          rForm.getSector());
                pager.setPager(lRegs);
            }
            if (lRegs.size() > 0)
                pager.setPageSize(lRegs.size());
            else {
                pager.setPageSize(1);
                //rForm.setNumCuentas(0);
            }
        }
        if ("ordenaRuta".equals(forma.getAxn())) {

            List lUpdate = new ArrayList();
            List lRutaEntrega = (List)sesion.getAttribute("rutaEntrega");

            for (Enumeration en = request.getParameterNames(); 
                 en.hasMoreElements(); ) {
                // Obtenemos el nombre de los objetos que contiene rangoRutas.jsp
                String sTemp = en.nextElement().toString();

                if (sTemp.indexOf("rango_") != -1) {
                    DeliveryRangeDO doRow = new DeliveryRangeDO();
                    DeliveryRangeDO doFilter = new DeliveryRangeDO();
                    String pk = 
                        sTemp.replaceFirst("rango_", ""); // Le quitamos el prefijo lect_ para obtener solamente la llave primaria 
                    doFilter.buildPk(pk);

                    doRow.setRange(Long.parseLong(request.getParameter(sTemp)));
                    doRow.setDlvId(Long.parseLong(request.getParameter("notificador_" + 
                                                                       pk)));

                    lUpdate.add(doFilter);
                    lUpdate.add(doRow);

                }
            }
            Connection con = null;
            try {


                updateMany(lUpdate, null);

                List lTmp = 
                    FacturacionMngr.getDeliveryRanges(rForm.getSubsistema(), 
                                                      rForm.getSector());

                long rango = 0;
                for (int i = 0; i < lTmp.size(); i++) {
                    DeliveryRangeDO doRow = (DeliveryRangeDO)lTmp.get(i);
                    rango = doRow.getRange();
                    if (i == 0) {
                        doRow.setBegin(1);
                        doRow.setEnd(rango);
                    } else {
                        DeliveryRangeDO doTmp = 
                            (DeliveryRangeDO)lTmp.get(i - 1);
                        doRow.setBegin(doTmp.getEnd() + 1);
                        doRow.setEnd(doTmp.getEnd() + rango);
                    }

                    lTmp.set(i, doRow);
                }

                long subsistema = Long.parseLong(rForm.getSubsistema());
                long sector = Long.parseLong(rForm.getSector());

                DeliveryRoutesDO doFilter = new DeliveryRoutesDO();
                doFilter.setSubId(subsistema);
                doFilter.setSecId(sector);

                DeliveryRoutesDAO.delete(doFilter, null);

                List lInsert = new ArrayList();

                int pos = 0;

                long subRuta = 0;
                long notificador = 0;
                for (Iterator i = lRutaEntrega.iterator(); i.hasNext(); ) {
                    DeliveryRoutesDO doTmp = (DeliveryRoutesDO)i.next();

                    rango = ((DeliveryRangeDO)lTmp.get(pos)).getEnd();
                    subRuta = ((DeliveryRangeDO)lTmp.get(pos)).getSubRouteId();
                    notificador = ((DeliveryRangeDO)lTmp.get(pos)).getDlvId();

                    DeliveryRoutesDO doRow = new DeliveryRoutesDO();
                    doRow.setSubId(subsistema);
                    doRow.setSecId(sector);
                    doRow.setSubRouteId(subRuta);
                    doRow.setLocalizacion(doTmp.getLocalizacion());
                    doRow.setDlvId(notificador);

                    if (doTmp.getOrderCol() == rango && pos < lTmp.size())
                        pos++;

                    lInsert.add(doRow);
                }

                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);

                FacturacionMngr.insertDeliveryRoutes(lInsert, con);

                con.commit();

                request.setAttribute("finalizado", 
                                     Constants.SUBSISTEMA + rForm.getSubsistema() + 
                                     Constants.SECTOR + rForm.getSector() + 
                                     Constants.RUTAS_GENERADAS + lTmp.size());
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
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

            pager.setPager(new ArrayList());
            pager.setPageSize(1);
        }

        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = RutasDAO.insert((RutasDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = DeliveryRangeDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }


    protected int delete(RutasDO doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = RutasDAO.delete(doFilter, conGlobal);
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
RutasDAO.update((RutasDO)doRow, (RutasDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int updateMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator i = doList.iterator(); i.hasNext(); ) {

                DeliveryRangeDO doFilter = (DeliveryRangeDO)i.next();
                DeliveryRangeDO doRow = (DeliveryRangeDO)i.next();

                iRet += DeliveryRangeDAO.update(doRow, doFilter, conGlobal);

            }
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
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            DeliveryRangeDO doFilter = new DeliveryRangeDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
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

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("subsistemaGE") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaGE", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresGE") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresGE", (Object)lTmp);
            }

        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }


}
