package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatResidentialZoneDO;
import com.tecmty.db.bean.CatResidentialZoneVO;
import com.tecmty.db.bean.CatTipoCalleDO;
import com.tecmty.db.bean.CatTipoDeInteriorDO;
import com.tecmty.db.bean.InspectionsDO;
import com.tecmty.db.bean.LotesDO;
import com.tecmty.db.bean.LotesVO;
import com.tecmty.db.bean.RequestDO;
import com.tecmty.db.bean.RequestVO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.bean.UsersVO;
import com.tecmty.db.dao.CatResidentialZoneDAO;
import com.tecmty.db.dao.CatTipoCalleDAO;
import com.tecmty.db.dao.CatTipoDeInteriorDAO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.RequestDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LigarCuentasLotesForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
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


public class LigarCuentasLotesAction extends ActionBase {
    private static Log log = LogFactory.getLog(CambioNombreCuentaAction.class);

    public LigarCuentasLotesAction() {
    }

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        UsersVO voUser = new UsersVO();
        UserSession user = getUser(request);
        voUser.setUserId(user.getUserId());
        FormBase forma = (FormBase)form;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        LigarCuentasLotesForm fLigarCuentas = (LigarCuentasLotesForm)forma;
        List regs = null;
        boolean lotUse = false;
        boolean paginacion = false;
        fLigarCuentas.setAccept("");
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if ("assignLocation".equals(forma.getAxn())) {
            if(!fLigarCuentas.getRetLigarCuentasLaxn().equals("")){
                LotesDO doTmp = new LotesDO();
                doTmp.buildPk(forma.getCbId()[0]);
                String sLotId = Long.toString(doTmp.getLotId());
                fLigarCuentas.setLotId(sLotId);    
                request.setAttribute("retorno",fLigarCuentas.getReqId());
            }
            
            if(!"".equals(fLigarCuentas.getReqId()) && fLigarCuentas.getReqId()!=null && fLigarCuentas.getReqId().length()!=0)
            {            
                int lLots = update(buildRowForUpdate(forma, request), buildFilterForUpdate(forma, request), null);
                if (lLots == 1) {
                    setViewEmpty(sesion, "Solicitud");
                    fLigarCuentas.reset(mapping, request);
                    fLigarCuentas.setAccept("1");
                }
                else
                    fLigarCuentas.setAccept("4");
            }
                
            if(!fLigarCuentas.getActionRet().equals("")){
                fLigarCuentas.setReqId("");
                fLigarCuentas.setLocationNum("");
                
                forma.setAxn("findRequests");
            }
        }
        if ("assignProblems".equals(forma.getAxn())) {
            int lProb = 
                update(buildRowForUpdateProblems(forma, request), buildFilterForUpdate(forma, 
                                                                                       request), 
                       null);
         

            if (lProb == 1) {
                setViewEmpty(sesion, "Solicitud");
                fLigarCuentas.reset(mapping, request);
                fLigarCuentas.setAccept("2");
            } else
                fLigarCuentas.setAccept("");
            forma.setAxn("findRequests");
            fLigarCuentas.setReqId("");
            fLigarCuentas.setLocationNum("");
        }
        if ("assignInspection".equals(forma.getAxn())) {

            String[] cbid = fLigarCuentas.getCbId();
            String sTmp = cbid[0];
            int lIns = 
                update(buildRowForUpdateInspection(forma, request), buildFilterForUpdate(forma, 
                                                                                         request), 
                       null);
            if (lIns == 1) {
                setViewEmpty(sesion, "Solicitud");
                fLigarCuentas.reset(mapping, request);
                fLigarCuentas.setAccept("3");
            } else
                fLigarCuentas.setAccept("");
            fLigarCuentas.setLocationNum("");
            forma.setAxn("findRequests");
            fLigarCuentas.setReqId("");
        }
        if ("findLot".equals(forma.getAxn())) {
            if (!"".equals(fLigarCuentas.getLotId())) {
                List lLot = findLot(buildFilterForFindLot(forma));
                for (Iterator it = lLot.iterator(); it.hasNext(); ) {
                    LotesVO lots = (LotesVO)it.next();
                    fLigarCuentas.setLocationNum(String.valueOf(lots.getSubId()) + 
                                                 "-" + 
                                                 String.valueOf(lots.getSecName()) + 
                                                 "-" + 
                                                 String.valueOf(lots.getLotBlock()) + 
                                                 "-" + 
                                                 String.valueOf(lots.getLotLot()) + 
                                                 "-" + 
                                                 String.valueOf(lots.getLotFraction()));
                    fLigarCuentas.setAccId(String.valueOf(lots.getAccId()));
                }
                String req = fLigarCuentas.getReqId();

                fLigarCuentas.setReqId("");
                String reqSt = fLigarCuentas.getReqStatus();
                fLigarCuentas.setReqStatus("");
                List lReqs = find(buildFilterForFind(forma, request), null);
                for (Iterator it = lReqs.iterator(); it.hasNext(); ) {
                    RequestDO row = (RequestDO)it.next();
                    log.debug("mi mensaje de debug: " + 
                              fLigarCuentas.getLotId() + row.getLotId());
                    if (Long.toString(row.getLotId()).equals(fLigarCuentas.getLotId())) {
                        lotUse = true;
                    }
                }
                fLigarCuentas.setReqId(req);
                fLigarCuentas.setReqStatus(reqSt);
                String accTmp = 
                    fLigarCuentas.getAccId(); //AQUI ES LO QUE TENGO QUE CHECAR 
                //se valida de que la cuenta exista y el lote no este en la tabla de request
                if ((accTmp.length() == 1 && !"0".equals(accTmp)) || 
                    accTmp.length() > 1 || lotUse) {
                    ActionErrors aes = getErrors(request);
                    aes.add("cuentaslotes.asignada", 
                            new ActionMessage("ligarcuentas.localizacionasignada"));
                    saveErrors(request, aes);
                    request.setAttribute("locationError", "OK");
                }
                request.setAttribute("locationSave", "OK");
            } else {
                fLigarCuentas.setLocationNum("");
            }
            request.setAttribute("ligarcuentas.deshabilitaReqId", "0");
            request.setAttribute("locationView", "OK");
            forma.setAxn("findRequests");
            sRet = "lotes";
        }


        if ("findRequests".equals(forma.getAxn())) {
            String st = fLigarCuentas.getAccept();
            if (!"lotes".equals(sRet)) {
                setViewEmpty(sesion, "Solicitud");
                fLigarCuentas.reset(mapping, request);
                fLigarCuentas.setLocationNum("");
            }
            if ("".equals(st)) {
                fLigarCuentas.setAccept("5");
            }
            List lReqs = find(buildFilterForFind(forma, request), null);
            if (!(lReqs.size() > 1)) {
                for (Iterator it = lReqs.iterator(); it.hasNext(); ) {
                    RequestDO row = (RequestDO)it.next();
                    fLigarCuentas.setFolId(String.valueOf(row.getFolId()));
                }
            }
            request.setAttribute("solicitud", (Object)lReqs);
            regs = lReqs;
            paginacion = true;
            sRet = "success";
        }

        if (paginacion) {
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            fLigarCuentas.setAxn(fLigarCuentas.getAxnPager());
            navigate(pager, forma, sesion, request, us);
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

    /**
     * 
     * Inserta en la tabla de Inspecciones los datos necesarios para dar de alta una inspección 
     * Actualiza en la tabla de Clientes los teléfonos del cliente si es que fueron modifucados
     * 
     * @param doRow Contiene los datos a insertar en la tabla de Inspecciones
     * @param conGlobal
     * @return
     * @throws com.tecmty.SCAException Si no puede llevar a cabo la inserción de la lista de VO's.
     */
    protected int insertInspections(DataObject doRow, FormBase form, 
                                    HttpServletRequest request, 
                                    Connection conGlobal) throws SCAException {
        int iRet = 0;
        int rRet = 0;
        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                con.setAutoCommit(false);
            }
            InspectionsDO inspTmp = (InspectionsDO)doRow;
            if (inspTmp != null) {
                iRet = InspectionsDAO.insert(inspTmp, con);
                //Aqui se manda la conexion null porque necesita ir actualizando los registros en ese momento.
                rRet = 
update(buildRowForUpdateInspection(forma, request), buildFilterForUpdate(forma, 
                                                                         request), 
       null);
                con.commit();
            }
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException e1) {
                throw new SCAException(e1);
            }
            throw new SCAException(e);
        } finally {
            con = null;
        }
        return iRet;
    }

    protected DataObject buildRowForInsertInspections(FormBase form, 
                                                      HttpServletRequest request) throws SCAException {
        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        InspectionsDO doRow = new InspectionsDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        String sTmp = null;
        UserSession user = getUser(request);
        doRow.setCreatedUser(user.getUserId());
        doRow.setCreatedDatetime(dNow);
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setInsertDate(dNow);
        doRow.setOriginDep(user.getDepartment());
        doRow.setApplicant(user.getUserId());
        doRow.setStatus(Constants.POR_INSPECCIONAR);
        doRow.setAnomaly(Constants.NORMAL_ANM_ID);
        doRow.setFolId(Long.parseLong(forma.getFolId()));
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));

        try {
            doRow.setInsId(InspectionsDAO.getInsId());
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRow;

    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
RequestDAO.update((RequestDO)doRow, (RequestDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        RequestDO doRow = new RequestDO();
        Date dNow = new Timestamp(System.currentTimeMillis());
        UserSession user = getUser(request);

        String sTmp = null;
        if ((sTmp = forma.getLotId()) != null && sTmp.length() != 0)
            doRow.setLotId(Long.parseLong(sTmp));

        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setReqStatus(Constants.STATUS_LOCALIZACION_ASIGNADA);

        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {

        RequestDO doRow = new RequestDO();

        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        
        doRow.setReqId(Long.parseLong(forma.getReqId()));
        doRow.setReqStatus(Constants.STATUS_POR_ASIGNAR_LOCALIZACION);

        return doRow;
    }

    protected DataObject buildRowForUpdateProblems(FormBase form, 
                                                   HttpServletRequest request) {

        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        RequestDO doRow = new RequestDO();
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());

        String sTmp = null;
        if ((sTmp = forma.getLotId()) != null && sTmp.length() != 0)


            doRow.setLotId(Long.parseLong(sTmp));
        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setReqStatus(Constants.STATUS_CON_PROBLEMAS);

        return doRow;
    }

    protected DataObject buildRowForUpdateInspection(FormBase form, 
                                                     HttpServletRequest request) {

        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        RequestDO doRow = new RequestDO();
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());

        String sTmp = null;
        if ((sTmp = forma.getLotId()) != null && sTmp.length() != 0)
            doRow.setLotId(Long.parseLong(sTmp));

        doRow.setLastUpdateDateTime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setReqStatus(Constants.STATUS_POSIBLE_INSPECCION);

        return doRow;
    }


    protected int deleteMany(List doList, Connection conGlobal) {
        return 0;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) {
        return Collections.EMPTY_LIST;
    }

    /**Este metodo recibe un FormBase al cual le extrae la lisa de CbId que se enviaron desde la vista, los pasa a un
     * arreglo tipo string para luego recorrerlo y extraerle los valores que tiene como llavey luego regresarlos en 
     * una lista de arreglos.
     * 
     * @param form Es un objeto de tipo FormBase que tiene los datos que se agregaron desde la vista.
     * @return Regresa un List de arreglos con todas las llaves.
     * @throws com.tecmty.SCAException
     */
    protected List buildRows4(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            RequestDO doFilter = new RequestDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
RequestDAO.getSelectSolicitudes(doFilter, "R.REQ_ID,R.REQ_STATUS DESC");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        RequestVO doRow = new RequestVO();
        String sTmp = null;
        if ((sTmp = forma.getReqId()) != null && sTmp.length() > 0)
            doRow.setReqId(Long.parseLong(sTmp));
        if ((sTmp = forma.getReqStatus()) != null && sTmp.length() > 0)
            doRow.setReqStatus(sTmp);


        return doRow;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("lotes.SUBSISTEMA") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(-1);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.SUBSISTEMA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.SECTOR") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(-1);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.SECTOR", (Object)lTmp);
            }
            
            List lSubTmp = new ArrayList();
            SubsystemDO doSubTmp = new SubsystemDO();
            doSubTmp.setSubId(-1);
            doSubTmp.setSubName("");
            lSubTmp.add(0, doSubTmp);
            sesion.setAttribute("lotes.SUBSISTEMAALTA", (Object)lSubTmp);
            
            List lSecTmp = new ArrayList();
            SectorsDO doSecTmp = new SectorsDO();
            doSecTmp.setSecId(-1);
            doSecTmp.setSecName("");
            lSecTmp.add(0, doSecTmp);
            sesion.setAttribute("lotes.SECTORALTA", (Object)lSecTmp);
            
            if (sesion.getAttribute("lotes.TIPOCALLE") == null) {
                CatTipoCalleDO doOrder = new CatTipoCalleDO();
                doOrder.setSttDescription("");
                List lTmp = 
                    CatTipoCalleDAO.select((CatTipoCalleDO)null, doOrder, 
                                           null);
                CatTipoCalleDO dotmp = new CatTipoCalleDO();
                dotmp.setSttDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.TIPOCALLE", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOCALLEALTA") == null) {
                CatTipoCalleDO doOrder = new CatTipoCalleDO();
                doOrder.setSttDescription("");
                List lTmp = 
                    CatTipoCalleDAO.select((CatTipoCalleDO)null, doOrder, 
                                           null);
                sesion.setAttribute("lotes.TIPOCALLEALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.COLONIAALTA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneDO)null, 
                                                 doOrder, null);
                CatResidentialZoneDO doTmp = new CatResidentialZoneDO();
                doTmp.setRznId(-1);
                doTmp.setRznName("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotes.COLONIAALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOCOLONIA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneVO)null, 
                                                 doOrder, null);
                CatResidentialZoneVO dotmp = new CatResidentialZoneVO();
                dotmp.setRznId(-1);
                dotmp.setRznName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("lotes.TIPOCOLONIA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOCOLONIAALTA") == null) {
                CatResidentialZoneVO doOrder = new CatResidentialZoneVO();
                doOrder.setRznName("");
                List lTmp = 
                    CatResidentialZoneDAO.select((CatResidentialZoneVO)null, 
                                                 doOrder, null);
                sesion.setAttribute("lotes.TIPOCOLONIAALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("lotes.TIPOINTERIOR") == null) {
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
                sesion.setAttribute("lotes.TIPOINTERIOR", (Object)lTmp);
            }
            
            if(sesion.getAttribute("lotes.Circuit")==null){
                List lTmp = LotesDAO.getCircuit(null);
                LotesVO doTmp = new LotesVO();
                //doTmp.setUnitId(-1);
                //doTmp.setConDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotes.Circuit", lTmp);
            }
            
            
            if (sesion.getAttribute("lotes.ORIENTACION") == null) {
                sesion.setAttribute("lotes.ORIENTACION", 
                                    (Object)Constants.getOrientacionAlta());
            }
            if (sesion.getAttribute("lotes.ESTATUSALTA") == null) {
                sesion.setAttribute("lotes.ESTATUSALTA", 
                                    (Object)Constants.getEstadosACIN());
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }


    protected List findLot(DataObject doFilter) throws SCAException {
        List lTmp = new ArrayList();
        List lRet = new ArrayList();

        try {
            lTmp = LotesDAO.getSelectLotes((LotesVO)doFilter, "L.LOT_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add((LotesVO)i.next());
        }
        return lRet;
    }

    protected DataObject buildFilterForFindLot(FormBase form) {
        LigarCuentasLotesForm forma = (LigarCuentasLotesForm)form;
        LotesVO doRow = new LotesVO();
        String sTmp = null;
        log.debug("LOOTE " + forma.getLotId());
        if ((sTmp = forma.getLotId()) != null && sTmp.length() > 0)
            doRow.setLotId(Long.parseLong(sTmp));

        return doRow;
    }

    protected void setViewEmpty(HttpSession sesion, String tipo) {
        if ("Solicitud".equals(tipo)) {
            LotesVO doAcc = new LotesVO();
            doAcc.setLotBlock("");
            doAcc.setLotFraction("");
            doAcc.setLotLot("");
            doAcc.setSubName("");
            doAcc.setSecName("");
            sesion.setAttribute("solicitud", doAcc);
        }

    }

    
}
