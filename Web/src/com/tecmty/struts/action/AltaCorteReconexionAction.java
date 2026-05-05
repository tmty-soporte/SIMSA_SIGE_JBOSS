package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatActionDO;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatGirosDO;
import com.tecmty.db.bean.CatMeterTypesDO;
import com.tecmty.db.bean.CatMetersBrandsDO;
import com.tecmty.db.bean.CatTarifasDO;
import com.tecmty.db.bean.CatTrabajoDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.bean.WorkOrderDO;
import com.tecmty.db.bean.WorkOrderVO;
import com.tecmty.db.dao.CatActionDAO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatGirosDAO;
import com.tecmty.db.dao.CatMeterTypesDAO;
import com.tecmty.db.dao.CatMetersBrandDAO;
import com.tecmty.db.dao.CatTarifasDAO;
import com.tecmty.db.dao.CatTrabajoDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.db.dao.WorkOrderDAO;
import com.tecmty.mngr.HistoriasAutomaticasMngr;
import com.tecmty.mngr.MicromedicionMngr;
import com.tecmty.mngr.RezagoMngr;
import com.tecmty.struts.form.AltaCorteReconexionForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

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


public class AltaCorteReconexionAction extends ActionBase {
    private static Log log = LogFactory.getLog(AltaCorteReconexionAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException,
                                               SCAException{
        String sRet = "success";
        FormBase forma = (FormBase)form;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        int pgSize = us.getPageSize();
        AltaCorteReconexionForm altaCR = (AltaCorteReconexionForm)form;
        ActionErrors aes = getErrors(request);
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if(forma.getAxn() == null ){
            fLimpiarPantalla(altaCR);
        }
        if ("alta.OT".equals(forma.getAxn())) {
            String sMensaje = "";
            try {
                Connection con;
                con = 
        DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                try {
                    long locId = 0;
                    /*PayLocalizationsDO doPAYLOC = 
                        (PayLocalizationsDO)AplicaPagosMngr.getPaylocDescription(request.getRemoteAddr(), 
                                                                                 con);
                    if (doPAYLOC.getPaylocId() == 0) {
                        aes.add("mensajeDeError", 
                                new ActionMessage("login.noLocalizationDesc"));
                        forma.setAxn("VACIO");
                        sRet = "toIndex";
                    } else {
                        locId = doPAYLOC.getPaylocId();*/
                        List lAcc4Val = getAcc4Valid(altaCR);
                        List lNoValMismoTipo = new ArrayList();
                        List lNoValOtroTipo = new ArrayList();
                        List lNoCorte = new ArrayList();
                        List lCortada = new ArrayList();
                        List lConectada = new ArrayList();
                        List lAplazada = new ArrayList();
                        if(altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_CORTE) || altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_RECONEXION)){
                            RezagoMngr.validaAltaCortesReconexiones(lAcc4Val,lNoValMismoTipo,lNoValOtroTipo,altaCR.getTipoOrden(),con);
                            if(lAcc4Val.size() > 0 && altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_CORTE)){
                                RezagoMngr.validaAccCortes(lAcc4Val, lNoCorte, lCortada, con);
                                //Valida que no halla aplazamientos en las cuentas a cortar
                                if(lAcc4Val.size() > 0)
                                    RezagoMngr.validaAccAplazadas(lAcc4Val, lAplazada, con);
                            }
                            else if (lAcc4Val.size() > 0 && altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_RECONEXION )){
                                RezagoMngr.validaAccReconexiones(lAcc4Val, lConectada, con);
                            }
                        }
                        else{
                            RezagoMngr.validaAltaInstalacionDL(lAcc4Val,lNoValMismoTipo,con);
                        }
                        insertAltaOTs(lAcc4Val, us.getUserId(), altaCR.getTipoOrden(), locId, con);
                        
                        //Mensaje a desplegar en caso que no puedan generarse ordenes de corte debido que estan cortadas
                        if(lCortada.size() > 0){
                            sMensaje += "Las siguientes cuentas ya se encuentran Cortadas<br>";
                            for(Iterator it = lCortada.iterator(); it.hasNext();){
                                sMensaje += (String)it.next() + "<br>";
                            }
                        }
                        //Mensaje a desplegar en caso que no puedan generarse ordenes de corte debido que estan aplazadas
                        if(lAplazada.size() > 0){
                            sMensaje += "Las siguientes cuentas se encuentran Aplazadas<br>";
                            for(Iterator it = lAplazada.iterator(); it.hasNext();){
                                sMensaje += (String)it.next() + "<br>";
                            }
                        }
                        //Mensaje a desplegar en caso que no puedan generarse ordenes de corte debido que estan cortadas
                        if(lConectada.size() > 0){
                            sMensaje += "Las siguientes cuentas ya se encuentran Conectadas<br>";
                            for(Iterator it = lConectada.iterator(); it.hasNext();){
                                sMensaje += (String)it.next() + "<br>";
                            }
                        }
                        //Mensaje a desplegar en caso que no puedan generarse ordenes de corte debido a su estatus
                        //o que estan condicionadas
                        if(lNoCorte.size() > 0){
                            sMensaje += "Las siguientes cuentas no pueden ser cortadas debido a su clase de cuenta";
                            sMensaje += " o a que estan Condicionadas.<br>";
                            for(Iterator it = lNoCorte.iterator(); it.hasNext();){
                                sMensaje += (String)it.next() + "<br>";
                            }
                        }
                        //Mensaje a desplegar en caso que no puedan generarse ordenes de corte debido a que tienen 
                        //pendiente una orden del mismo tipo
                        if(lNoValMismoTipo.size() > 0){
                            sMensaje += "Las siguientes cuentas tienen una orden de ";
                            if(altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_CORTE))
                                sMensaje += Constants.CORTE;
                            else if(altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_RECONEXION))
                                sMensaje += Constants.RECONEXION;
                            else if(altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_INSTALACION_DL))
                                sMensaje += Constants.INSTALACION_DL;
                            sMensaje += " pendiente de terminar<br>";
                            for(Iterator it = lNoValMismoTipo.iterator(); it.hasNext();){
                                sMensaje += (String)it.next() + "<br>";
                            }
                        }
                        //Mensaje a desplegar en caso que no puedan generarse ordenes de corte debido a que tienen 
                        //pendiente una orden del tipo contrario
                        if(lNoValOtroTipo.size() > 0){
                            sMensaje += "Las siguientes cuentas tienen una orden de ";
                            if(altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_CORTE))
                                sMensaje += Constants.RECONEXION;
                            else if(altaCR.getTipoOrden().equals(Constants.ORDEN_TRABAJO_RECONEXION))
                                sMensaje += Constants.CORTE;
                            sMensaje += " pendiente de terminar<br>";
                            for(Iterator it = lNoValOtroTipo.iterator(); it.hasNext();){
                                sMensaje += (String)it.next() + "<br>";
                            }
                        }                        
                        
                        if(sMensaje.equals("")){
                            sMensaje += "*** Alta de Ordenes generada satisfactoriamente ***";
                        }
                        else{
                            if(lNoValMismoTipo.size() > 0 || lNoValOtroTipo.size() > 0)
                                sMensaje += "Favor de terminar las ordenes pendientes<br><br>";
                            if(lAcc4Val.size() > 0)
                                sMensaje += "*** Se ha generado Alta de Ordenes satisfactoriamente para las cuentas restantes ***";
                            else
                                sMensaje += "*** No se ha generado Alta de Ordenes ***";
                        }
                    //}
                    con.commit();
                    //con.rollback();
                } catch (Exception e) {
                    log.error(e.getMessage());
                    log.debug(e.getMessage());
                    sMensaje = "Error al generar las Altas de Ordenes";
                    con.rollback();
                } finally {
                    if (con != null)
                        con.close();
                }
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            request.setAttribute("mensaje", sMensaje);
            pager.setPageSize(1);
        }
        if ("self.find".equals(forma.getAxn())) {
            List lRegs = new ArrayList();
            try {

                lRegs = find(buildFilterForFind(forma, request), null);
            } catch (SCAException e) {
                log.error(e.getMessage());
                
                aes.add("errorBD", new ActionMessage("BD.error"));
            }
            pager.setPager(lRegs);
            if (pgSize > 0)
                pager.setPageSize(pgSize);
            else
                pager.setPageSize(1);
        }
        saveErrors(request, aes);
        return sRet;
    }
    
    private List getAcc4Valid(AltaCorteReconexionForm form)throws SCAException{
        String[] ids = form.getCbId();
        List lRet = new ArrayList();
        for (int i = 0; i < ids.length; i++) {
            try {
                lRet.add(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return lRet;
    }

    private void insertAltaOTs(List lAcc, 
                                       String userId, String tipoOrden,
                                       long locId, Connection con) throws SCAException, 
                                                          SQLException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        for (Iterator it = lAcc.iterator(); it.hasNext();) {
            WorkOrderDO doRow = new WorkOrderDO();
            doRow.setAccId(Long.parseLong((String)it.next()));
            doRow.setCreatedUser(userId);
            doRow.setCreatedDateTime(dNow);
            doRow.setLastUpdateUser(userId);
            doRow.setLastUpdateDateTime(dNow);
            doRow.setWoDate(dNow);
            doRow.setWoStatus(Constants.POR_IMPRIMIR);
            doRow.setWoType(Long.parseLong(tipoOrden));
            doRow.setWoOrigin(locId);
            WorkOrderDAO.insert(doRow, con);
        }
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
        List lRet = new ArrayList();
        lRet = RezagoMngr.getCuentas((WorkOrderVO)doFilter);
        return lRet;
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
        AltaCorteReconexionForm forma = (AltaCorteReconexionForm)form;
        WorkOrderVO doRow = new WorkOrderVO();
        String sTmp = null;
        if ((sTmp = forma.getCuenta()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        /*if ((sTmp = forma.getCuentaFinal()) != null && sTmp.length() != 0)
            doRow.setCuentaFinal(Long.parseLong(sTmp));*/
        if ((sTmp = forma.getColonia()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getColoniaFinal()) != null && sTmp.length() != 0)
            doRow.setColoniaFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getMesesAdeudo()) != null && sTmp.length() != 0)
            doRow.setDueMonths(Long.parseLong(sTmp));
        if ((sTmp = forma.getMesesAdeudoFinal()) != null && sTmp.length() != 0)
            doRow.setMesesAdeudoFinal(Long.parseLong(sTmp));
        if ((sTmp = forma.getConsumo()) != null && sTmp.length() != 0)
            doRow.setTotalEnergy(Double.parseDouble(sTmp));
        if ((sTmp = forma.getConsumoFinal()) != null && sTmp.length() != 0)
            doRow.setConsumoFinal(Double.parseDouble(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getManzana()) != null && sTmp.length() != 0)
            doRow.setLotBlock(sTmp);
        if ((sTmp = forma.getLote()) != null && sTmp.length() != 0)
            doRow.setLotLot(sTmp);
        if ((sTmp = forma.getFraccion()) != null && sTmp.length() != 0)
            doRow.setLotFraction(sTmp);
        if ((sTmp = forma.getMedidor()) != null && sTmp.length() != 0)
            doRow.setMetId(sTmp);
        if ((sTmp = forma.getMarcaMedidor()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setMbrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDiametroToma()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAccDiameter(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoMedidor()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setMtypId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTarifa()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRteId(Long.parseLong(sTmp));
        if ((sTmp = forma.getGiro()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setIndId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAgrupacion()) != null && sTmp.length() != 0)
            doRow.setAccIdDeliveryAddress(Long.parseLong(sTmp));
        if ((sTmp = forma.getImporte()) != null && sTmp.length() != 0)
            doRow.setImporte(Long.parseLong(sTmp));
        if ((sTmp = forma.getImporteFinal()) != null && sTmp.length() != 0)
            doRow.setImporteFinal(Double.parseDouble(sTmp));
        if ((sTmp = forma.getTipoUsuario()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setPaymentFreqId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClaseUsuario()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setCacId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnomalia()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setAnmId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCactId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setCactId(Long.parseLong(sTmp));
        /*if ((sTmp = forma.getServicios()) != null && sTmp.length() != 0 &&
            !sTmp.equals("-1"))
            doRow.setConId(Long.parseLong(sTmp));*/

        return doRow;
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
    
    private void fLimpiarPantalla(AltaCorteReconexionForm forma){
        forma.setCuenta("");
        forma.setMesesAdeudo("");
        forma.setMesesAdeudoFinal("");
        forma.setColonia("");
        forma.setColoniaFinal("");
        forma.setConsumo("");
        forma.setConsumoFinal("");
        forma.setImporte("");
        forma.setImporteFinal("");
        forma.setDiametroToma("");
        forma.setMedidor("");
        forma.setMarcaMedidor("");
        forma.setTipoMedidor("");
        forma.setSubsistema("");
        forma.setSector("");
        forma.setManzana("");
        forma.setLote("");
        forma.setFraccion("");
        forma.setTarifa("");
        forma.setGiro("");
        forma.setTipoUsuario("");
        forma.setClaseUsuario("");
        forma.setAgrupacion("");
        forma.setAnomalia("");
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        form.getAxn();
        user.getPermisos("");
        return true;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        try {
            if (sesion.getAttribute("coloniasCombo") == null) {
                sesion.setAttribute("coloniasCombo", 
                                    (Object)HistoriasAutomaticasMngr.getRznName());
            }
            if (sesion.getAttribute("tipoUsuario") == null) {
                sesion.setAttribute("tipoUsuario", 
                                    (Object)HistoriasAutomaticasMngr.getTypeEmp());
            }
            if (sesion.getAttribute("claseUsuario") == null) {
                sesion.setAttribute("claseUsuario", 
                                    (Object)HistoriasAutomaticasMngr.getClassAccount());
            }
            if (sesion.getAttribute("servicios") == null) {
                sesion.setAttribute("servicios", 
                                    (Object)HistoriasAutomaticasMngr.getServicesConcepts());
            }
            if (sesion.getAttribute("marcaMedidor") == null) {
                CatMetersBrandsDO doOrder = new CatMetersBrandsDO();
                CatMetersBrandsDO doFilter = new CatMetersBrandsDO();
                doOrder.setMbrDescription("");
                doFilter.setMbrStatus(Constants.ACTIV);
                List lTmp = CatMetersBrandDAO.select(doFilter, doOrder, null);
                CatMetersBrandsDO dotmp = new CatMetersBrandsDO();
                dotmp.setMbrId(-1);
                dotmp.setMbrDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("marcaMedidor", (Object)lTmp);
            }
            if (sesion.getAttribute("diametroMedidor") == null) {
                CatDiameterDO doOrder = new CatDiameterDO();
                CatDiameterDO doFilter = new CatDiameterDO();
                doOrder.setDmtValue(0);
                doFilter.setDmtStatus(Constants.ACTIV);
                List lTmp = CatDiameterDAO.select(doFilter, doOrder, null);
                CatDiameterDO dotmp = new CatDiameterDO();
                dotmp.setDmtId(-1);
                dotmp.setDmtDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("diametroMedidor", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoMedidor") == null) {
                CatMeterTypesDO doOrder = new CatMeterTypesDO();
                CatMeterTypesDO doFilter = new CatMeterTypesDO();
                doOrder.setMtypDescription("");
                List lTmp = CatMeterTypesDAO.select(doFilter, doOrder, null);
                CatMeterTypesDO dotmp = new CatMeterTypesDO();
                dotmp.setMtypId(-1);
                dotmp.setMtypDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tipoMedidor", (Object)lTmp);
            }
            if (sesion.getAttribute("subsistemaCR") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistemaCR", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresCR") == null) {

                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectoresCR", (Object)lTmp);
            }
            if (sesion.getAttribute("girosCR") == null) {
                CatGirosDO doOrder = new CatGirosDO();
                doOrder.setIndDescription("");
                List lTmp = 
                    CatGirosDAO.select((CatGirosDO)null, doOrder, null);
                CatGirosDO dotmp = new CatGirosDO();
                dotmp.setIndId(-1);
                dotmp.setIndDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("girosCR", (Object)lTmp);
            }
            if (sesion.getAttribute("tarifasCR") == null) {
                CatTarifasDO doOrder = new CatTarifasDO();
                doOrder.setRteDescription("");
                List lTmp = 
                    CatTarifasDAO.select((CatTarifasDO)null, doOrder, null);
                CatTarifasDO dotmp = new CatTarifasDO();
                dotmp.setRteId(-1);
                dotmp.setRteDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("tarifasCR", (Object)lTmp);
            }
            if (sesion.getAttribute("trabajoCR") == null) {
                CatTrabajoDO doOrder = new CatTrabajoDO();
                doOrder.setJobDescription("");
                List lTmp = 
                    CatTrabajoDAO.select((CatTrabajoDO)null, doOrder, null);
                sesion.setAttribute("trabajoCR", (Object)lTmp);
            }
            if (sesion.getAttribute("anomalias.CR") == null) {
                CatAnomaliasDO doOrder = new CatAnomaliasDO();
                doOrder.setAnmId(0);
                CatAnomaliasDO doTmp = new CatAnomaliasDO();
                doTmp.setModId(MicromedicionMngr.buildFilterForFindModulo());
                List lTmp = 
                    CatAnomaliasDAO.select((CatAnomaliasDO)doTmp, doOrder, 
                                           null);
                doTmp.setAnmId(-1);
                doTmp.setAnmDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("anomalias.CR", (Object)lTmp);
            }
            if (sesion.getAttribute("cobranzaCorte") == null) {
                CatActionDO doOrder = new CatActionDO();
                doOrder.setCactDescription(""); ;
                CatActionDO doTmp = new CatActionDO();
                doTmp.setCactCorte( Constants.CACT_CORTE );
                List lTmp = CatActionDAO.select(doTmp, doOrder, null);
                doTmp.setCactId(-1);
                doTmp.setCactDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("cobranzaCorte", (Object)lTmp);
            }
            if (sesion.getAttribute("tipoOrdenes") == null)
                sesion.setAttribute("tipoOrdenes", 
                                    (Object)Constants.getTipoOrdenesTrabajo() );
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }
}
