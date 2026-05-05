package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.AccountsDO;
import com.tecmty.db.bean.BankAccountTypeDO;
import com.tecmty.db.bean.BankDomiciliationDO;
import com.tecmty.db.bean.BankDomiciliationVO;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.dao.AccountsDAO;
import com.tecmty.db.dao.BankDomiciliationDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.TDCMngr;
import com.tecmty.struts.form.CatCreditCardForm;
import com.tecmty.struts.form.DomicializacionReciboForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ForwardParameters;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Date;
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
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class DomicializacionReciboAction extends ActionBase {
    private static Log log = 
        LogFactory.getLog(DomicializacionReciboAction.class);


    /**
     * Este es el punto donde se manejan las acciones que no entran de manera natural dentro del framework
     * Aqui es donde se define el comportamiento secundario de la accion y el resultado de la misma.
     * 
     * validarLong:     Accion que valida la longitud permitida del numero de cuenta bancaria, en la edicion y  al momento de
     * domiciiar una cuenta por primera vez segun se haya seleccionado el banco receptor.
     * 
     * domiEdit:        Accion que permite  editar una cuenta ya domiciliada dependiendo si su estado 
     * se encuentra activo.
     * 
     * findAccount:      Accion que busca la cuenta  se asegura que este activo y pasa a la siguiente pagina.   
     * 
     * mostrarDom:      Aqui hace el cambio de pagina mostrando la pagina de editar y domiciliar.
     * 
     * domiCancel:      Esta accion permite regresar a la pagina anterior.  
     * 
     * activateM:       Esta accion se realiza para activar los registros.
     * 
     * calcReferencia:  Esta funcion calcula el numero de referencia a partir del numero de cuenta.
     * 
     * @param mapping
     * @param form
     * @param request
     * @param response
     * @param pager
     * @return
     * @throws com.tecmty.SCAException
     * @throws IOException
     * @throws ServletException
     */
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws SCAException, IOException, 
                                               ServletException {
        String sRet = "success";

        /*if(pager != null){pager.setPager(null);
        log.debug("mi mnensaje de debug: " + pager.getCurrentPage());}
        */
        boolean paginacion = false;
        List regs = null;
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        FormBase forma = (FormBase)form;
        if ("validarLong".equals(forma.getAxn())) {
            DomicializacionReciboForm domForm = 
                (DomicializacionReciboForm)forma;
            try {
                if (domForm.getBatId4e() != null) {
                    long ctaLong = 
                        BankDomiciliationDAO.getLongitudCuenta(Double.parseDouble(domForm.getBatId4e()));
                        
                    request.setAttribute("bid4e", 
                                          domForm.getBatId4e());
                                        
                    long catLongforma = domForm.getBdBankAccount4e().length();
                    if (ctaLong == catLongforma) {
                        if (domForm.getCheckForma().equals("insert")) {
                            BankDomiciliationDO doRow = 
                                (BankDomiciliationDO)buildRowForInsert(forma, 
                                                                       request);
                            insertAlgo(buildRowForInsert(forma, request), null, 
                                       doRow.getAccId(), us);
                        } else if (domForm.getCheckForma().equals("edit")) {
                            update(buildRowForUpdate(forma, request), 
                                   buildFilterForUpdate(forma, request), null);
                        }
                        forma.reset(mapping, request);
                        regs = find(buildFilterForFind(forma, request), null);
                        paginacion = true;
                        ((DomicializacionReciboForm)forma).setAccId("");
                        ((DomicializacionReciboForm)forma).setBdStatus("");

                    } else {
                        request.setAttribute("ctaLong", 
                                             "El campo No. de Cuenta Bancaria debe contener  " + 
                                             ctaLong + " digitos ");
                        forma.setAxn("findAccount");
                        sRet = "domderecibo";
                        if (domForm.getCheckForma().equals("edit"))
                            request.setAttribute("editarRegistro", "");
                    }
                }
            } catch (SQLException e) {
                //FIXME
                if (e.getMessage().indexOf("ORA-00001: unique constraint (" + 
                                           Constants.DO_SCHEMA + 
                                           ".PK_BANK_DOMICILIATION) violated") != 
                    -1) {
                    request.setAttribute("cuentaDomi", 
                                         "Esta cuenta se ha Domicliado con anterioridad");
                }
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
        }
        if ("domiEdit".equals(forma.getAxn())) {
            DomicializacionReciboForm domForm = 
                (DomicializacionReciboForm)forma;
            String[] cbid = forma.getCbId();
            if (cbid.length > 0) {
                String sTmp = cbid[0];
                String accId = sTmp.split("_")[0];
                String status = sTmp.split("_")[1];
                if (status.equals(Constants.ACTIV)) {
                    request.setAttribute("editarRegistro", "");
                    domForm.setAccId(accId);
                    BankDomiciliationVO domVO = 
                        BankDomiciliationDAO.Domicializacioneditar((long)Double.parseDouble(accId));
                    do2form4edit(domVO, domForm);
                    request.setAttribute("cuenta", domVO);
                    sRet = "domderecibo";
                    List lTmp = new ArrayList();
                   try {
                       lTmp = BankDomiciliationDAO.TipoCuentaBancaria(domVO.getBankId());
                   } catch (SQLException e) {
                       sRet = "success";
                       request.setAttribute("imposibleEditar", 
                                            "Imposible editar, ocurrio un error en BD.");
                   }
                   sesion.setAttribute("domicializacionrecibo.tipoCuentaBancaria", (Object)lTmp);
                   
                    List lBank4e = new ArrayList();
                    try {
                        for(Iterator it = BankDomiciliationDAO.getBankReceptor( domVO.getBankIdService() ).iterator(); it.hasNext();){
                            HashMap hmTmp = (HashMap)it.next();
                            CatBanksDO doTmp = new CatBanksDO();
                            doTmp.setBankId(new Double(String.valueOf((hmTmp.get("BANK_ID")))).longValue());
                            doTmp.setBankDescription(String.valueOf(hmTmp.get("BANK_DESCRIPTION")));
                            lBank4e.add(doTmp);
                        }
                    } catch (Exception e) {
                        // TODO
                    }               
                     sesion.setAttribute("receptor", (Object)lBank4e);
                } else {
                    request.setAttribute("imposibleEditar", 
                                         "Imposible editar, el registro esta INACTIVO");
                }
            }
        }
        if ("findAccount".equals(forma.getAxn())) {
            BankDomiciliationDAO formDao = null;
            DomicializacionReciboForm domForm = 
                (DomicializacionReciboForm)forma;
            List lTmp = null;
            try {

                lTmp = findCuenta(buildFilterForFindCuenta(forma));
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", new ActionMessage("BD.error"));
                saveErrors(request, aes);
            }
            if (lTmp.size() != 0) {
                request.setAttribute("cuenta", lTmp.get(0));
                ((DomicializacionReciboForm)form).setBdReferenceNum(AclaracionesMngr.calcReferencia(domForm.getAccId(),((BankDomiciliationVO)lTmp.get(0)).getLotBlock(),((BankDomiciliationVO)lTmp.get(0)).getLotLot()));
            }
            if (formDao.getBankDomiciliationcuentaVO(Long.parseLong(domForm.getAccId())) && 
                !formDao.getCuentaDomiciliadaVO(Long.parseLong(domForm.getAccId()))) {
                sRet = "domderecibo";
                request.setAttribute("agregarRegistro", "");
            } else {
                request.setAttribute("ctanofind", "");
            }
        }       
        if ("mostrarDom".equals(forma.getAxn())) {
            sRet = "domderecibo";
        }
        if ("domiCancel".equals(forma.getAxn())) {
            forma.reset(mapping, request);
            sRet = "success";
        }
        if ("domiLookUp".equals(forma.getAxn())) {
            sRet = "success";
        }
        if ("activateM".equals(forma.getAxn())) { // activa los registros especificados
            if (!((DomicializacionReciboForm)form).getBdStatus().equals(Constants.ACTIV)) {
                ActionErrors aes = getErrors(request);
                Connection con = null;
                try {
                    con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                    activateMany(buildFilterForActivate(forma), us, con);
                    con.commit();
                } catch (SQLException e) {
                    log.error("ERRROR " + e.getMessage());
                    aes.add("domiciliacion.errorDB", 
                            new ActionMessage("domiciliacion.errorDB"));
                    saveErrors(request, aes);
                    request.setAttribute("domiciliacion.errorDB", "OK");
                    //request.setAttribute("otroscargos.error","No se pudo finalizar el proceso, favor de volver a intentarlo, si vuelve a ocurrir favor de comunicarlo al administrador del sistema");
                    try {
                        con.rollback();
                    } catch (SQLException f) {
                        log.error(f.getMessage());
                    }
                } finally {
                    try {
                        if (con != null)
                            con.close();
                    } catch (SQLException e) {
                        log.error(e.getMessage());
                    }
                }
            }
            forma.reset(mapping, request);
            regs = find(buildFilterForFind(forma, request), null);
            paginacion = true;

        }
        if ("desactivateM".equals(forma.getAxn())) { // desactiva los registros especificados
            ActionErrors aes = getErrors(request);
            Connection con = null;
            try {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                deleteManys(buildRowsForDelete(forma, request), us, con);
                con.commit();
            } catch (SQLException e) {
                log.error("ERRROR " + e.getMessage());
                aes.add("domiciliacion.errorDB", 
                        new ActionMessage("domiciliacion.errorDB"));
                saveErrors(request, aes);
                request.setAttribute("domiciliacion.errorDB", "OK");
                //request.setAttribute("otroscargos.error","No se pudo finalizar el proceso, favor de volver a intentarlo, si vuelve a ocurrir favor de comunicarlo al administrador del sistema");
                try {
                    con.rollback();
                } catch (SQLException f) {
                    log.error(f.getMessage());
                }
            } finally {
                try {
                    if (con != null)
                        con.close();
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
            forma.reset(mapping, request);
            regs = find(buildFilterForFind(forma, request), null);
            paginacion = true;

        }
        if (paginacion) {
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
        }
        return sRet;


    }
    
    public ActionForward doForward(ActionMapping mapping, ActionForm form, 
                                   HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   Pager pager) throws IOException, 
                                                       SCAException, 
                                                       ServletException {
        FormBase lf = (FormBase)form;
        DomicializacionReciboForm dbForm = (DomicializacionReciboForm)lf;
        //CatCreditCardForm cccForm = (CatCreditCardForm)lf;
        ActionForward afRet = null;
        Connection con = null;
        List lTmp = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        try {
            lTmp= buildRowsForPrint(dbForm);
            con = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            String sTmp = TDCMngr.printCC(lTmp, user, con);
            if ("doForward.printDC".equals(lf.getAxn())) {
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = 
                    new ReportCaller("REP42_DC.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }

        } catch (SCAException ex) {
            log.error(ex);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        System.out.println("Se ha ejecutado el meotodo doForward");
        return afRet;
    }
    
    protected List buildRowsForPrint(FormBase form) throws SCAException {
        String delimiter = "_";
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String[] sTmp = ids[i].split(delimiter);
            lRet.add(new Long(Long.parseLong(sTmp[0])));
        }
        return lRet;
    }
    
    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        form.getAxn();
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
BankDomiciliationDAO.insert((BankDomiciliationDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    private int insertAlgo(DataObject doRow, Connection conGlobal, long accId, 
                           UserSession us) throws SQLException {
        int iRet = 0;
        iRet = 
BankDomiciliationDAO.insert((BankDomiciliationDO)doRow, conGlobal);
        AccountsDO doFilter = new AccountsDO();
        doFilter.setAccId(accId);
        AccountsDO doRow2 = new AccountsDO();
        Date dNow = new Date();
        doRow2.setCacId(Constants.CAC_ID_NO_PASA_A_CORTES);
        doRow2.setLastUpdateDateTime(dNow);
        doRow2.setLastUpdateUser(us.getUserId());
        if (iRet == 1)
            AccountsDAO.update(doRow2, doFilter, conGlobal);

        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {

        return 0;
    }

    //////////

    private int deleteManys(List doList, UserSession us, 
                            Connection conGlobal) throws SCAException {

        int iRet = 0;
        try {
            Date dNow2 = new Date();
            for (Iterator it = doList.iterator(); it.hasNext(); ) {

                BankDomiciliationDO doFilter = (BankDomiciliationDO)it.next();
                AccountsDO doFilter2 = new AccountsDO();
                doFilter2.setAccId(doFilter.getAccId());
                BankDomiciliationDO doRow = (BankDomiciliationDO)it.next();
                AccountsDO doRow2 = new AccountsDO();
                doRow2.setLastUpdateDateTime(dNow2);
                doRow2.setLastUpdateUser(us.getUserId());
                doRow2.setCacId(Constants.CAC_ID_NORMAL);
                iRet = BankDomiciliationDAO.update(doRow, doFilter, conGlobal);

                AccountsDAO.update(doRow2, doFilter2, conGlobal);

            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }


    //////////

    private int activateMany(List doList, UserSession us, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            Date dNow = new Timestamp(System.currentTimeMillis());
            Date dNow2 = new Date();
            for (Iterator it = doList.iterator(); it.hasNext(); ) {

                BankDomiciliationDO doRow = new BankDomiciliationDO();
                AccountsDO doRow2 = new AccountsDO();
                doRow2.setCacId(Constants.CAC_ID_NO_CORTE_NO_RECIBOS);
                doRow2.setLastUpdateDateTime(dNow2);
                doRow2.setLastUpdateUser(us.getUserId());
                BankDomiciliationDO doFilter = (BankDomiciliationDO)it.next();
                AccountsDO doFilter2 = new AccountsDO();
                doFilter2.setAccId(doFilter.getAccId());
                doFilter.setBdStatus(Constants.INACTIV);
                doRow.setBdAddedDate(dNow);
                doRow.setBdStatus(Constants.ACTIV);
                doRow.setLastUpdateDatetime(dNow);
                doRow.setLastUpdateUser(us.getUserId());
                iRet = BankDomiciliationDAO.update(doRow, doFilter, conGlobal);

                AccountsDAO.update(doRow2, doFilter2, conGlobal);
            }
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
BankDomiciliationDAO.update((BankDomiciliationDO)doRow, (BankDomiciliationDO)doFilter, 
                            conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)BankDomiciliationDAO.select((BankDomiciliationDO)doFilter, 
                                                            (BankDomiciliationDO)null, 
                                                            conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;

        BankDomiciliationDO doOrder = new BankDomiciliationDO();
        doOrder.setAccId(0);
        lRet = 
BankDomiciliationDAO.getDomiciliationShow((BankDomiciliationVO)doFilter, 
                                          "BD.ACC_ID ASC ");

        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {

        DomicializacionReciboForm forma = (DomicializacionReciboForm)form;
        BankDomiciliationDO doRow = new BankDomiciliationDO();
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());

        String sTmp = null;
        if ((sTmp = forma.getBankId4e()) != null && sTmp.length() != 0)
            doRow.setBankId((long)Double.parseDouble(sTmp));
        if ((sTmp = forma.getBatId4e()) != null && sTmp.length() != 0)
            doRow.setBatId(Long.parseLong(sTmp));
        if ((sTmp = forma.getBdBankAccount4e()) != null && sTmp.length() != 0)
            //doRow.setBdBankAccount(Long.parseLong(sTmp));
             doRow.setBdBankAccount(sTmp);
        if ((sTmp = forma.getBdBankAccOwner4e()) != null && sTmp.length() != 0)
            doRow.setBdBankAccOwner(sTmp);
        if ((sTmp = forma.getBdConsumptionLimit4e()) != null && 
            sTmp.length() != 0)
            doRow.setBdConsumptionLimit((long)Double.parseDouble(sTmp));
        if ((sTmp = forma.getBdNotes4e()) != null && sTmp.length() != 0)
            doRow.setBdNotes(sTmp);
        if(!(sTmp = forma.getBankIdService4e()).equals("0") && sTmp.length() != 0)
            doRow.setBankIdService((long)Double.parseDouble(sTmp));
        doRow.setLastUpdateDatetime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setBdOrigin(Constants.EMPRESA);
        return doRow;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        DomicializacionReciboForm forma = (DomicializacionReciboForm)form;
        BankDomiciliationDO doRow = new BankDomiciliationDO();
        UserSession user = getUser(request);
        Date dNow = new Timestamp(System.currentTimeMillis());
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId((long)Double.parseDouble(sTmp));
        if ((sTmp = forma.getBankId4e()) != null && sTmp.length() != 0)
            doRow.setBankId((long)Double.parseDouble(sTmp));
        if ((sTmp = forma.getBatId4e()) != null && sTmp.length() != 0)
            doRow.setBatId((long)Double.parseDouble(sTmp));
        if ((sTmp = forma.getBdReferenceNum()) != null && sTmp.length() != 0)
            doRow.setBdReferenceNum(sTmp);
        if ((sTmp = forma.getBdStatus()) != null && sTmp.length() != 0)
            doRow.setBdStatus(sTmp);
        if ((sTmp = forma.getBdConsumptionLimit4e()) != null && 
            sTmp.length() != 0)
            doRow.setBdConsumptionLimit((long)Double.parseDouble(sTmp));
        if ((sTmp = forma.getBdNotes4e()) != null && sTmp.length() != 0)
            doRow.setBdNotes(sTmp);
        if ((sTmp = forma.getBankIdService4e()) != null && sTmp.length() != 0)
            doRow.setBankIdService((long)Double.parseDouble(sTmp));
        doRow.setCreatedDatetime(dNow);
        doRow.setCreatedUser(user.getUserId());
        doRow.setLastUpdateDatetime(dNow);
        doRow.setLastUpdateUser(user.getUserId());
        doRow.setBdAddedDate(dNow);
        if ((sTmp = forma.getBdBankAccOwner4e()) != null && sTmp.length() != 0)
            doRow.setBdBankAccOwner(sTmp);
        if ((sTmp = forma.getBdBankAccount4e()) != null && sTmp.length() != 0)
            doRow.setBdBankAccount(sTmp);
        doRow.setBdOrigin(Constants.EMPRESA);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        Date dNow = new Timestamp(System.currentTimeMillis());
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String accId = ids[i].split("_")[0];
            String status = ids[i].split("_")[1];
            if (!(status.equals(Constants.INACTIV))) {
                BankDomiciliationDO doFilter = new BankDomiciliationDO();
                doFilter.setAccId(Long.parseLong(accId));
                lRet.add(doFilter);
                BankDomiciliationDO doRow = new BankDomiciliationDO();
                doRow.setBdRemovedDate(dNow);
                doRow.setBdStatus(Constants.INACTIV);
                doRow.setBdOrigin(Constants.EMPRESA);
                doRow.setLastUpdateDatetime(dNow);
                doRow.setLastUpdateUser(us.getUserId());
                lRet.add(doRow);
            }
        }
        return lRet;
    }

    protected List buildFilterForActivate(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String accId = ids[i].split("_")[0];
            String status = ids[i].split("_")[1];
            if (!status.equals(Constants.ACTIV)) {
                BankDomiciliationDO doFilter = new BankDomiciliationDO();
                doFilter.setAccId(Long.parseLong(accId));
                lRet.add(doFilter);

            }
        }
        return lRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        BankDomiciliationDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new BankDomiciliationDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        BankDomiciliationDO doRow = new BankDomiciliationDO();

        DomicializacionReciboForm forma = (DomicializacionReciboForm)form;
        doRow.setAccId(Long.parseLong(forma.getAccId()));
        return doRow;
    }

    protected void fdo2form4edit(DataObject sourceDO, FormBase form) {
        BankDomiciliationDO doRow = (BankDomiciliationDO)sourceDO;
        DomicializacionReciboForm forma = (DomicializacionReciboForm)form;
        forma.setAccId4e("" + doRow.getAccId());
        forma.setBankId4e("" + doRow.getBankId());
        forma.setBdBankAccOwner4e(doRow.getBdBankAccOwner());
        forma.setBatId4e("" + doRow.getBatId());
        forma.setBdBankAccount4e("" + doRow.getBdBankAccount());
        forma.setBdConsumptionLimit4e("" + doRow.getBdConsumptionLimit());
        forma.setBdNotes4e("" + doRow.getBdNotes());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        try {
            if (sesion.getAttribute("receptor") == null) {
               
                List lTmp = new ArrayList();
                BankDomiciliationVO doTmp = new BankDomiciliationVO();
                doTmp.setBankId(-1);
                doTmp.setBankDescription("");
                lTmp.add(doTmp);
                sesion.setAttribute("receptor", 
                (Object)lTmp);
            }
            if (sesion.getAttribute("domicializacionrecibo.tipoStatus") == 
                null)
                sesion.setAttribute("domicializacionrecibo.tipoStatus", 
                                    (Object)Constants.getEstadosTACIN());
            if (sesion.getAttribute("domicializacionrecibo.serviceBank") == 
                null)
                sesion.setAttribute("domicializacionrecibo.serviceBank", 
                                    (Object)AclaracionesMngr.getServiceBank());
            if (sesion.getAttribute("domicializacionrecibo.tipoBatId") == 
            null) {
                List lBanr = BankDomiciliationDAO.TipoBancoReceptor();
                CatBanksDO doTmp = new CatBanksDO();
                doTmp.setBankId(-1);
                doTmp.setBankDescription("");
                lBanr.add(0,doTmp);
                sesion.setAttribute("domicializacionrecibo.tipoBatId", 
                (Object)lBanr);
            }
            if (sesion.getAttribute("domicializacionrecibo.tipoCuentaBancaria") == 
            null) {
                //List lTmp = BankDomiciliationDAO.TipoCuentaBancaria();
                List lTmp = new ArrayList();
                BankAccountTypeDO doTmp = new BankAccountTypeDO();
                doTmp.setBatId(-1);
                doTmp.setBatDescription("");
                lTmp.add(doTmp);
                sesion.setAttribute("domicializacionrecibo.tipoCuentaBancaria", 
                (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        DomicializacionReciboForm forma = (DomicializacionReciboForm)form;
        BankDomiciliationVO doRow = new BankDomiciliationVO();

        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getBdStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setBdStatus(sTmp);
        if ((sTmp = forma.getBankIdService()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setBankIdService(new Double(sTmp).longValue());
        return doRow;
    }

    public static DataObject buildFilterForFindCuenta(FormBase form) {
        DomicializacionReciboForm forma = (DomicializacionReciboForm)form;
        BankDomiciliationVO doRow = new BankDomiciliationVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getBdStatus()) != null && sTmp.length() != 1 && 
            !sTmp.equals("-1"))
            doRow.setBdStatus(sTmp);
        return doRow;
    }

    private static List findCuenta(DataObject doFilter) throws SCAException {
        List lRet = new ArrayList();
        List lTmp = new ArrayList();
        try {
            lTmp = 
BankDomiciliationDAO.getBankDomiciliationVO((BankDomiciliationVO)doFilter, 
                                            "a.acc_id");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        for (Iterator i = lTmp.iterator(); i.hasNext(); ) {
            lRet.add(BankDomiciliationVO.buildFromDO((HashMap)i.next()));
        }
        return lRet;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
    //TODO
        BankDomiciliationVO doRow = (BankDomiciliationVO)sourceDO;
        DomicializacionReciboForm forma = (DomicializacionReciboForm)form;
        forma.setBankId4e("");
        forma.setBatId4e("");
        forma.setBdAddedDate4e("");
        forma.setBdBankAccount4e("");
        forma.setBdBankAccOwner4e("");
        forma.setBdConsumptionLimit4e("");
        forma.setBdNotes4e("");
        forma.setBdReferenceNum4e("");
        forma.setBdRemovedDate4e("");
        forma.setBdStatus("");
        forma.setCreatedDatetime4e("");
        forma.setCreatedUser4e("");
        String var = Long.toString((doRow.getBankIdService()));
        if (doRow != null) {

            forma.setAccId(Long.toString(doRow.getAccId()));
            forma.setBankId4e(Long.toString(doRow.getBankId()));
            forma.setBankId(Long.toString(doRow.getBankId()));
            forma.setBatId4e(Long.toString(doRow.getBatId()));
            forma.setBdBankAccount4e(doRow.getBdBankAccount());
            forma.setBdBankAccOwner4e(doRow.getBdBankAccOwner());
            forma.setBdConsumptionLimit4e(Long.toString(doRow.getBdConsumptionLimit()));
            forma.setBdNotes4e(doRow.getBdNotes());
            forma.setBdReferenceNum(doRow.getBdReferenceNum());
            forma.setBdStatus(doRow.getBdStatus());
            forma.setCreatedUser4e(doRow.getCreatedUser());
            forma.setBankIdService4e(Long.toString((doRow.getBankIdService())));

        }
    }
}
