package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.CatTipoCalleDO;
import com.tecmty.db.bean.CatTipoDeInteriorDO;
import com.tecmty.db.bean.CatTowersDO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatSectorxResidentialZoneDAO;
import com.tecmty.db.dao.CatTipoCalleDAO;
import com.tecmty.db.dao.CatTipoDeInteriorDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LotesListForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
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


public class LotesListAction extends ActionBase {
    private static Log log = LogFactory.getLog(CambioNombreCuentaAction.class);

    public LotesListAction() {
    }

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        LotesListForm formaLotesList = (LotesListForm)forma;
        HttpSession sesion = request.getSession();
        sesion.setAttribute("flujogeneracontratoasigloc",null);
        sesion.removeAttribute("flujogeneracontratoasigloc");
        if(pager != null){
                pager.setPager(null);
                pager.setPageSize(1);
        }
        
        if("self.insert".equals(forma.getAxn())){
            limpiarPantallaAltaLote(forma);
            sRet="altaLote";
        }
        
        if ("insertLote".equals(forma.getAxn())) {
            LotesDO doRow = (LotesDO)buildRowForInsert(forma, request);
            long lotId = 0;
            int iRet = 0;
            try {
                lotId = 
                        LotesDAO.getLotId(doRow.getSubId(), doRow.getSecId(), doRow.getLotBlock(), 
                                          doRow.getLotLot(), 
                                          doRow.getLotFraction());
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            if (lotId == 
                0) { //el numero de localización a insertar no existe por lo tanto procedemos a agregarlo
                iRet = insertLote(doRow, null, request);
               
                if (iRet == 0)
                    sRet = "success";
                else
               //     sRet = "find";
                    
                request.setAttribute("lotes.loteInsertado", 
                                     "dummy");
                forma.setAxn("findSubSec");
                sRet = "altaLote";
                                     
            } else { //si no el numero de localizacion ya existe y mandamos el alerta
                request.setAttribute("lotes.loteexistente", 
                                     Constants.LOTES_LOCALIZACION_EXISTENTE);
                forma.setAxn("findSubSec");
                sRet = "altaLote";
            }

        }
        
        if ("findSubSec".equals(forma.getAxn())) {
            try {
                if ((formaLotesList.getColonia4e() != null)) {
                    String codigoPostal = CatResidentialZoneDAO.getCodigoPostal(formaLotesList.getColonia4e());
                    formaLotesList.setCodigoPostal4e(codigoPostal);
                    List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(formaLotesList.getColonia4e()));
                    if(lSubSec.size() > 0){
                        SubsystemDO doOrder = new SubsystemDO();
                        doOrder.setSubId(0);
                        List lSubTmp = new ArrayList();
                        List lSecTmp = new ArrayList();
                        long subActual = ((SubsystemDO)((List)lSubSec.get(0)).get(0)).getSubId();
                        long secActual = ((SectorsDO)((List)lSubSec.get(0)).get(1)).getSecId();
                        for(int i = 0;i < lSubSec.size();i++){
                            SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                            SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                            if(i == 0){
                               lSubTmp.add(subsystem);
                            }else{
                                SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                                if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                    lSubTmp.add(subsystem);
                                }
                            }
                            if(subsystem.getSubId() == subActual){
                                lSecTmp.add(sector);
                            }
                            
                        }
                        sesion.setAttribute("lotesContrato.SUBSISTEMAALTA", (Object)lSubTmp);
                        sesion.setAttribute("lotesContrato.SECTORALTA", (Object)lSecTmp);
                        formaLotesList.setSubsistema4e(Long.toString(subActual));
                        formaLotesList.setSector4e(Long.toString(secActual));
                    }
                    List lTowers = CatSectorxResidentialZoneDAO.getTowersXRzn(Long.parseLong(formaLotesList.getColonia4e()));
                    if(lTowers.size() > 0){
                        CatTowersDO doOrder = new CatTowersDO();
                        doOrder.setToId(0);
                        List lTowerTmp = new ArrayList();
                        for(int i = 0;i < lTowers.size();i++){
                            CatTowersDO tower = (CatTowersDO)((List)lTowers.get(i)).get(0);
                            if(i == 0){
                               lTowerTmp.add(tower);
                            }else{
                                CatTowersDO towerTmp = (CatTowersDO)((List)lTowers.get(i-1)).get(0);
                                if(tower.getToId() != towerTmp.getToId()){
                                    lTowerTmp.add(tower);
                                }
                            }
                            
                        }
                        CatTowersDO doTowerTmp = new CatTowersDO();
                        doTowerTmp.setToId(-1);
                        doTowerTmp.setToName("");
                        lTowerTmp.add(0, doTowerTmp);
                        sesion.setAttribute("lotes.TO_ID", (Object)lTowerTmp);
                    }
                }
            } catch (SCAException e) {
                throw new SCAException(e);
            }
            sRet = "altaLote";
        }
        if ("findSectors".equals(forma.getAxn())) {
            try {
                if ((formaLotesList.getColonia4e() != null)) {
                    List lSubSec = CatSectorxResidentialZoneDAO.getSubsistemaSector(Long.parseLong(formaLotesList.getColonia4e()));
                    if(lSubSec.size() > 0){
                        SubsystemDO doOrder = new SubsystemDO();
                        doOrder.setSubId(0);
                        List lSubTmp = new ArrayList();
                        List lSecTmp = new ArrayList();
                        for(int i = 0;i < lSubSec.size();i++){
                            SubsystemDO subsystem = (SubsystemDO)((List)lSubSec.get(i)).get(0);
                            SectorsDO sector = (SectorsDO)((List)lSubSec.get(i)).get(1);
                            if(i == 0){
                               lSubTmp.add(subsystem);
                            }else{
                                SubsystemDO subsystemTmp = (SubsystemDO)((List)lSubSec.get(i-1)).get(0);
                                if(subsystem.getSubId() != subsystemTmp.getSubId()){
                                    lSubTmp.add(subsystem);
                                }
                            }
                            if(subsystem.getSubId() == Long.parseLong(formaLotesList.getSubsistema4e())){
                                lSecTmp.add(sector);
                            }
                            
                        }
                        sesion.setAttribute("lotesContrato.SUBSISTEMAALTA", (Object)lSubTmp);
                        sesion.setAttribute("lotesContrato.SECTORALTA", (Object)lSecTmp);
                        formaLotesList.setSector4e(Long.toString(((SectorsDO)lSecTmp.get(0)).getSecId()));
                    }
                    List lTowers = CatSectorxResidentialZoneDAO.getTowersXRzn(Long.parseLong(formaLotesList.getColonia4e()));
                    if(lTowers.size() > 0){
                        CatTowersDO doOrder = new CatTowersDO();
                        doOrder.setToId(0);
                        List lTowerTmp = new ArrayList();
                        for(int i = 0;i < lTowers.size();i++){
                            CatTowersDO tower = (CatTowersDO)((List)lTowers.get(i)).get(0);
                            if(i == 0){
                               lTowerTmp.add(tower);
                            }else{
                                CatTowersDO towerTmp = (CatTowersDO)((List)lTowers.get(i-1)).get(0);
                                if(tower.getToId() != towerTmp.getToId()){
                                    lTowerTmp.add(tower);
                                }
                            }
                            
                        }
                        CatTowersDO doTowerTmp = new CatTowersDO();
                        doTowerTmp.setToId(-1);
                        doTowerTmp.setToName("");
                        lTowerTmp.add(0, doTowerTmp);
                        sesion.setAttribute("lotes.TO_ID", (Object)lTowerTmp);
                    }
                }
            } catch (SCAException e) {
                throw new SCAException(e);
            }
            sRet = "altaLote";
        }
        if ("find".equals(sRet)) {
            List regs = find(buildFilterForFindAfterUpdate(forma), null);
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }
    
    /**Funcion encargada de realizar un filtrado despues de insertar o editar un lote
     * esto con el fin de que el usuario unicamente visualize el registro que inserto o
     * editó
     * @param form es el objeto del cual se toman los datos para realizar el filtrado
     * @return regresa un DataObject con el filtrado requerido
     */
    protected DataObject buildFilterForFindAfterUpdate(FormBase form) {
        LotesListForm forma = (LotesListForm)form;
        LotesVO doRow = new LotesVO();

        doRow.setSubId(Long.parseLong(forma.getSubsistema4e()));
        doRow.setSecId(Long.parseLong(forma.getSector4e()));
        return doRow;
    }
    
    /**Es la funcion encargada de construir un objeto con el filtrado para la busqueda de sectores y subsitema
     * @param form Es el objeto que contiene la unformacion con lo que se realiza el filtrado
     * @return regresa un objeto del tipo DataObject con el filtrado que se va realizar
     */
    public static DataObject buildFilterForFindSubSec(FormBase form) {
        LotesListForm forma = (LotesListForm)form;
        LotesVO doRow = new LotesVO();
        String sTmp = null;
        if ((sTmp = forma.getColonia4e()) != null)
            doRow.setRznId(Long.parseLong(sTmp));

        return doRow;
    }
    
    private void limpiarPantallaAltaLote(FormBase form){
        LotesListForm formaLotesList = (LotesListForm)form;
        formaLotesList.setSubsistema4e(null);
        formaLotesList.setSector4e(null);
        formaLotesList.setManzana4e(null);
        formaLotesList.setLote4e(null);
        formaLotesList.setFraccion4e(null);
        formaLotesList.setCircHidraulico4e(null);
        formaLotesList.setEstatus4e(null);
        formaLotesList.setOrientacion4e(null);
        formaLotesList.setTipoCalle4e(null);
        formaLotesList.setCalle4e(null);
        formaLotesList.setNumExt4e(null);
        formaLotesList.setTipoInt4e(null);
        formaLotesList.setNumInt4e(null);
        formaLotesList.setColonia4e(null);
        formaLotesList.setCiudad4e(null);
        formaLotesList.setNumCatastral4e(null);
        formaLotesList.setCodigoPostal4e(null);
        formaLotesList.setLotCircuitNum(null);
        formaLotesList.setBetweenStreets4e(null);
    }
    
    /**Es la función encargada de Insertar un registro en la tabla de lotes
     * @param doRow es el objeto que contiene la informacion que se va a insertar
     * @param conGlobal
     * @return regresa un 1 si se realizó la inserción si no regresa un 0
     * @throws com.tecmty.SCAException si algun dato viene incorrecto, se manda una excepción
     */
    private int insertLote(DataObject doRow, Connection conGlobal, 
                           HttpServletRequest request) throws SCAException {
        ActionErrors aes = getErrors(request);
        int iRet = 0;
        try {
            iRet = LotesDAO.insert((LotesDO)doRow, conGlobal);
        } catch (SQLException e) {
            aes.add("lotes.insercionerror", 
                    new ActionMessage("lotes.insercionerror"));
            saveErrors(request, aes);
            request.setAttribute("lotes.insercionerror", "OK");
            log.error(e.getMessage());
        }
        return iRet;
    }

    /**Este Metodo es cargado cuando se hace la peticion el request, en este metodo se crea una lista de datos
     * que se obtienen de una tabla de la base de datos, esta lista se usa para cargar las opciones de los combobox
     * @param form el ActionForm o bean que va a compañando a la soicitud.
     * @param request La solicitud que se esta procesando.
     * @param sesion La session que esta activa en este momento.
     */
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {

            if (sesion.getAttribute("lotesList.SUBID") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("lotesList.SUBID", (Object)lTmp);
            }
            if (sesion.getAttribute("lotesList.SECID") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("lotesList.SECID", (Object)lTmp);
            }
                
            List lSubTmp = new ArrayList();
            SubsystemDO doSubTmp = new SubsystemDO();
            doSubTmp.setSubId(-1);
            doSubTmp.setSubName("");
            lSubTmp.add(0, doSubTmp);
            sesion.setAttribute("lotesContrato.SUBSISTEMAALTA", (Object)lSubTmp);
            
            List lSecTmp = new ArrayList();
            SectorsDO doSecTmp = new SectorsDO();
            doSecTmp.setSecId(-1);
            doSecTmp.setSecName("");
            lSecTmp.add(0, doSecTmp);
            sesion.setAttribute("lotesContrato.SECTORALTA", (Object)lSecTmp);
            
            if (sesion.getAttribute("lotesContrato.ESTATUSALTA") == null) {
                sesion.setAttribute("lotesContrato.ESTATUSALTA", 
                                    (Object)Constants.getEstadosACIN());
            }
            if (sesion.getAttribute("lotesContrato.ORIENTACION") == null) {
                sesion.setAttribute("lotesContrato.ORIENTACION", 
                                    (Object)Constants.getOrientacionAlta());
            }
            if (sesion.getAttribute("lotesContrato.TIPOCALLEALTA") == null) {
                CatTipoCalleDO doOrder = new CatTipoCalleDO();
                doOrder.setSttDescription("");
                List lTmp = 
                    CatTipoCalleDAO.select((CatTipoCalleDO)null, doOrder, 
                                           null);
                sesion.setAttribute("lotesContrato.TIPOCALLEALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotesContrato.COLONIAALTA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneDO)null, 
                                                 doOrder, null);
                CatResidentialZoneDO doTmp = new CatResidentialZoneDO();
                doTmp.setRznId(-1);
                doTmp.setRznName("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotesContrato.COLONIAALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotesContrato.TIPOINTERIOR") == null) {
                //List lTmp = LotesDAO.getTipoInterior();
                CatTipoDeInteriorDO doOrder = new CatTipoDeInteriorDO();
                doOrder.setCitId(-1);
                List lTmp = 
                    CatTipoDeInteriorDAO.select((CatTipoDeInteriorDO)null, 
                                                doOrder, null);
                CatTipoDeInteriorDO dotmp = new CatTipoDeInteriorDO();
                dotmp.setCitId(-1);
                dotmp.setCitName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotesContrato.TIPOINTERIOR", (Object)lTmp);
            }
            if (sesion.getAttribute("lotesContrato.TIPOCOLONIAALTA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneVO)null, 
                                                 doOrder, null);
                sesion.setAttribute("lotesContrato.TIPOCOLONIAALTA", (Object)lTmp);
            }
            if(sesion.getAttribute("lotesContrato.Circuit")==null){
                List lTmp = LotesDAO.getCircuit(null);
                LotesVO doTmp = new LotesVO();
                //doTmp.setUnitId(-1);
                //doTmp.setConDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotesContrato.Circuit", lTmp);
            }
            
            List lTowerTmp = new ArrayList();
            CatTowersDO doTowerTmp = new CatTowersDO();
            doTowerTmp.setToId(-1);
            doTowerTmp.setToName("");
            lTowerTmp.add(0, doTowerTmp);
            sesion.setAttribute("lotes.TO_ID", (Object)lTowerTmp);
            
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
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
        LotesListForm forma = (LotesListForm)form;
        LotesDO doRow = new LotesDO();

        long lTmp = 0;
        String sTmp = null;

        if ((sTmp = forma.getSubsistema4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSector4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getManzana4e()) != null && sTmp.length() != 0) {
            lTmp = forma.getManzana4e().length();
            if (lTmp == 1)
                sTmp = "00" + sTmp;
            if (lTmp == 2)
                sTmp = "0" + sTmp;
            doRow.setLotBlock(sTmp);
        }
        if ((sTmp = forma.getLote4e()) != null && sTmp.length() != 0) {
            lTmp = forma.getLote4e().length();
            if (lTmp == 1)
                sTmp = "00" + sTmp;
            if (lTmp == 2)
                sTmp = "0" + sTmp;
            doRow.setLotLot(sTmp);
        }
        if ((sTmp = forma.getFraccion4e()) != null && sTmp.length() != 0) {
            lTmp = forma.getFraccion4e().length();
            if (lTmp == 1)
                sTmp = "0" + sTmp;
            doRow.setLotFraction(sTmp);
        }
        if ((sTmp = forma.getLotCircuitNum()) != null && !sTmp.equals("-1"))
            doRow.setLotCircuitNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getTipoCalle4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSttId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCalle4e()) != null && sTmp.length() != 0)
            doRow.setLotStreet(sTmp);
        if ((sTmp = forma.getNumExt4e()) != null && sTmp.length() != 0)
            doRow.setLotStreetNum(Long.parseLong(sTmp));
        if ((sTmp = forma.getBetweenStreets4e()) != null && sTmp.length() != 0)
            doRow.setBetweenStreets(sTmp);
        if ((sTmp = forma.getTipoInt4e()) != null && sTmp.length() != 0 && 
            !"-1".equals(sTmp))
            doRow.setCitId(Long.parseLong(sTmp));
        if ((sTmp = forma.getNumInt4e()) != null && sTmp.length() != 0)
            doRow.setLotIntNum(sTmp);
        if ((sTmp = forma.getOrientacion4e()) != null && sTmp.length() != 0)
            doRow.setLotOrient(sTmp);
        if ((sTmp = forma.getCodigoPostal4e()) != null && sTmp.length() != 0)
            doRow.setLotZipCode(sTmp);
        if ((sTmp = forma.getNumCatastral4e()) != null && sTmp.length() != 0)
            doRow.setLotCatNum(sTmp);
        if ((sTmp = forma.getColonia4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setRznId(Long.parseLong(sTmp));
        if ((sTmp = forma.getEstatus4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setLotStatus(sTmp);
        if ((sTmp = forma.getTorre()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setToId(Long.parseLong(sTmp));

        Date userNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);
        doRow.setLastUpdateDateTime(userNow);
        doRow.setCreatedDateTime(userNow);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateUser(user.getUserId());

        return doRow;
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
        List lTmp = new ArrayList();
        List lRet = new ArrayList();

        try {
            lTmp = 
LotesDAO.getSelectLotesAsignarLocalizacion(doFilter, "L.LOT_ID DESC");
            //RequestDAO.select((RequestDO)doFilter, (RequestDO)doFilter, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        /*        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add((LotesVO)i.next());
        }
        return lRet;*/
        if (lTmp != null)
            return lTmp;
        else
            return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        LotesListForm forma = (LotesListForm)form;
        LotesVO doRow = new LotesVO();

        String sTmp = null;
        if ((sTmp = forma.getSector()) != null && sTmp.length() > 0)
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSubsistema()) != null && sTmp.length() > 0)
            doRow.setSubId(Long.parseLong(sTmp));

        return doRow;
    }
}
