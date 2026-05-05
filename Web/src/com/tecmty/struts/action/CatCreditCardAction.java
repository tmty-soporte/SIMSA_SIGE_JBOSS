package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.BankDomiciliationDO;
import com.tecmty.db.bean.BankDomiciliationVO;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.CatCreditCardDO;
import com.tecmty.db.bean.CatCreditCardVO;
import com.tecmty.db.dao.BankDomiciliationDAO;
import com.tecmty.db.dao.CatCreditCardDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.TDCMngr;
import com.tecmty.struts.form.CatCreditCardForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.Calendar;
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
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class CatCreditCardAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatCreditCardAction.class);
    long bandera=1;

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
       
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
            HttpSession sesion = request.getSession();
            UserSession user = 
                (UserSession)sesion.getAttribute("session.user"); //getUser(request);
            FormBase forma = (FormBase)form;
            CatCreditCardForm creditForm = (CatCreditCardForm)form;
          
            
             
            
            List regs = null;
            long seq = 0;
            
            if ("cancelar".equals(forma.getAxn())) {
                forma.setAxn("");
                pager.setPager(null);
                pager.setPageSize(1);
                sRet = "success";
                forma.reset(mapping, request);
            }
            
            if ("self.insert".equals(forma.getAxn())) {
            
                forma.reset(mapping, request);
                sesion.setAttribute("cancelar", "OK");
                creditForm.setAccId("");
                creditForm.setAccId4e("");
                creditForm.setCcBankAccOwner("");//("-1");
                creditForm.setCcBankAccount("");
                creditForm.setCcClavSeg("");
                creditForm.setCcReferenceNum("");
                creditForm.setCcConsumptionLimit("");
                creditForm.setCcObserv("");
                creditForm.setCcOrigin("-1");
                creditForm.setCcOrigin4e("-1");
                creditForm.setCcBankAccOwner4e("");//("-1");
                creditForm.setCcBankAccount4e("");
                creditForm.setCcClavSeg4e("");
                creditForm.setCcReferenceNum4e("");
                creditForm.setCcConsumptionLimit4e("");
                creditForm.setCcObserv4e("");
                //Calendar calendar = Calendar.getInstance();
                //calendar.add(Calendar.DAY_OF_MONTH, 1);
                
                //Date dNow = calendar.getTime();
                //Date dNow = new Timestamp(System.currentTimeMillis());
                //String fechaCompleta = Constants.DATE_TIME_FORMAT2.format(dNow);
                /*String sFecha = fechaCompleta.split("_")[0];
                String sHora = fechaCompleta.split("_")[1];
                String sMinuto = fechaCompleta.split("_")[3];
                String sMeridiano = fechaCompleta.split("_")[4];
                creditForm.setVisitDate4e(sFecha);
                creditForm.setHora4e(sHora);
                creditForm.setMinuto4e(sMinuto);
                creditForm.setAmPm4e(sMeridiano);*/
                sRet = "insertRow";
            }
            
            if ("findAccount".equals(forma.getAxn())) {
                
                CatCreditCardVO voFilter = 
                    (CatCreditCardVO)buildFilterForFindCuenta(creditForm);
                List lTmp = new ArrayList();
                if (voFilter.getAccId() > 0)
                    lTmp = findAccount(voFilter);
                
                
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DAY_OF_MONTH, 1);
                //Date dNow = calendar.getTime();
                //Date dNow = new Timestamp(System.currentTimeMillis());
                //String fechaCompleta = 
                   // Constants.DATE_TIME_FORMAT2.format(dNow);
                /*String sFecha = fechaCompleta.split("_")[0];
                String sHora = fechaCompleta.split("_")[1];
                String sMinuto = fechaCompleta.split("_")[3];
                String sMeridiano = fechaCompleta.split("_")[4];
                quejasForm.setVisitDate4e(sFecha);
                quejasForm.setHora4e(sHora);
                quejasForm.setMinuto4e(sMinuto);
                quejasForm.setAmPm4e(sMeridiano);*/
                if (lTmp.size() > 0) {
                    CatCreditCardVO voTmp = (CatCreditCardVO)lTmp.get(0);
                    creditForm.setAddress4e(voTmp.getDireccion()); //direccion
                    creditForm.setCliente4e(voTmp.getCliente());   //nombre cuenta
                    creditForm.setTel(voTmp.getTelefono());
                    request.setAttribute("busquedaAccount", voTmp);
                    request.setAttribute("tarjetas.cuentaExistente", "OK");
                } else {
                    creditForm.setAddress4e("");    //domicilio
                    request.setAttribute("tarjetas.cuentaExistente", "FAIL");
                }
                sRet = "insertRow";
            }
            
            
            
            if ("insert.tarjeta".equals(forma.getAxn())) {
                try {
                    CatCreditCardVO voFilter = 
                        (CatCreditCardVO)buildFilterForFindCuenta(creditForm);
                    List lTmp = new ArrayList();
                    lTmp = findCuenta2(voFilter);
                     if(lTmp!=null && lTmp.size()>0) {
                         request.setAttribute("duplicacionCliente",Constants.CLIENTE_DUPLICADO);
                         sesion = request.getSession();
                         pager.setPager(regs);
                         int pgSize = user.getPageSize();
                         pager.setPageSize(pgSize);
                         pager.setSRet(sRet);
                         navigate(pager, creditForm, sesion, request, user);
                         sRet = "insertRow";
                                               
                         
                     }
                     else{
                    CatCreditCardDO doRow = 
                    (CatCreditCardDO)buildRowForInsertTarjeta(forma, request);
                    seq = doRow.getCcId();
                    insertTarjeta(doRow, null);
                    forma.setAxn("findTarjetaC");
                    creditForm.setAfterInsert("0");
                       
                    }
                
                   
                } catch (SQLException e) {
                    request.setAttribute("tarjetas.tarjetaerror", "OK");
                    sRet = "insertRow";
                }
                creditForm.setAccId("");
                creditForm.setAccId4e("");
                creditForm.setCcBankAccOwner("");//("-1");
                creditForm.setCcBankAccount("");
                creditForm.setCcClavSeg("");
                creditForm.setCcReferenceNum("");
                creditForm.setCcConsumptionLimit("");
                creditForm.setCcObserv("");
                creditForm.setCcBankAccOwner4e("");//("-1");
                creditForm.setCcBankAccount4e("");
                creditForm.setCcClavSeg4e("");
                creditForm.setCcReferenceNum4e("");
                creditForm.setCcConsumptionLimit4e("");
                creditForm.setCcObserv4e("");
                creditForm.setCcOrigin("-1");
                creditForm.setCcOrigin4e("-1");
                creditForm.setExpirationMonth("");
                creditForm.setExpirationYear("");
            }

            if("deleteMCredito".equals(creditForm.getAxn())){
                deleteMany(buildRowsForDelete(forma, request), null);
               forma.setAxn("findTarjeta");
            }
            
            if ("findTarjeta".equals(creditForm.getAxn())) {
                regs = findTarjeta(buildFilterForFindTarjeta(creditForm));
                sRet = "find";
            }
           

            if ("self.edit".equals(forma.getAxn())) {

                sesion.setAttribute("cancelar", "OK");
                System.out.println("ID "+ creditForm.getAccId());
                String sAccId = creditForm.getAccId();
                CatCreditCardVO voTmp = CatCreditCardDAO.getCuenta(sAccId);
                do2form4edit(voTmp, forma);
                
                //Llamar funcion que llena combos
                List lBank4e = new ArrayList();
                try {
                    for(Iterator it = BankDomiciliationDAO.getBankCreditReceptor( voTmp.getBankIdService() ).iterator(); it.hasNext();){
                        HashMap hmTmp = (HashMap)it.next();
                        CatBanksDO doTmp = new CatBanksDO();
                        doTmp.setBankId(new Double(String.valueOf((hmTmp.get("BANK_ID")))).longValue());
                        doTmp.setBankDescription(String.valueOf(hmTmp.get("BANK_DESCRIPTION")));
                        lBank4e.add(doTmp);
                    }
                } catch (Exception e) {
                    // TODO
                }               
                 sesion.setAttribute("tarjetaCredito.tipoBankId", (Object)lBank4e);
                 
                request.setAttribute("tarjetasModificacion", voTmp);
               

                sRet = "editRow";
            }
            
             if ("self.update".equals(forma.getAxn())) {
                CatCreditCardDO doFilter = 
                    (CatCreditCardDO)buildFilterForUpdate(forma, request);
                CatCreditCardDO doRow = 
                    (CatCreditCardDO)buildRowForUpdateCatCreditCard(forma, 
                                                                    request);
                log.error("doRow.getBankId()" + doRow.getBankId());
                log.error("doRow.getBankIdService()" + doRow.getBankIdService());
                update(doRow, doFilter, null);

                forma.setAxn("findTarjetaC");
                seq = doFilter.getCcId();
                creditForm.setAfterInsert("1");


            }
            
            if ("findTarjetaC".equals(forma.getAxn())) {
                if ("0".equals(creditForm.getAfterInsert()))
                    regs = findTarjeta(buildFilterForFindCatCreditCard(creditForm, 0, 0));
                else
                    regs = 
            findTarjeta(buildFilterForFindCatCreditCard(creditForm, 1, seq));
                sRet = "find";
                
            }
            
            if ("find".equals(sRet)) {
                sesion = request.getSession();
                pager.setPager(regs);
                int pgSize = user.getPageSize();
                pager.setPageSize(pgSize);
                pager.setSRet(sRet);
                // creditForm.setAxn(creditForm.getAxnPager());
                //quejasForm.setCtId("-1");
                 creditForm.setAccId("");
                 creditForm.setCcBankAccOwner("");//("-1");
                 creditForm.setCcBankAccount("");
                 creditForm.setCcClavSeg("");
                 creditForm.setCcReferenceNum("");
                 creditForm.setCcStatus("-1");
                 
                 creditForm.setCcOrigin("-1");
                navigate(pager, creditForm, sesion, request, user);

                sRet = "success";
            }
           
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
        CatCreditCardForm cccForm = (CatCreditCardForm)lf;
        ActionForward afRet = null;
        Connection con = null;
        List lTmp = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        try {
            lTmp= buildRowsForPrint(cccForm);
            con = DBConnector.getConnection(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            String sTmp = TDCMngr.printCC(lTmp, user, con);
            if ("doForward.printCC".equals(lf.getAxn())) {
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = 
                    new ReportCaller("REP42_CC.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }

        } catch (SCAException ex) {
            log.error(ex);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }

        return afRet;
    }
    
    protected List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            String sTmp = ids[i];
            sTmp = sTmp.substring(8, sTmp.length() - 1);
            lRet.add(new Long(Long.parseLong(sTmp)));
        }
        return lRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

    private static DataObject buildFilterForFindCuenta(FormBase form) {
        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardVO doRow = new CatCreditCardVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId4e()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));

        return doRow;
    }
    
    private List findAccount(DataObject doFilter) throws SCAException {
        List lRet = null;
        lRet = CatCreditCardDAO.getBusquedaAccount((CatCreditCardVO)doFilter);
        return lRet;
    }
    
    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatCreditCardDAO.insert((CatCreditCardDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }
    
    private int insertTarjeta(DataObject doRow, 
                            Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatCreditCardDAO.insert((CatCreditCardDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        Date dt = new Date();
       
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatCreditCardDO doRow = new CatCreditCardDO();
                CatCreditCardDO doFilter = (CatCreditCardDO)it.next();
                doRow.setCcStatus("INACTIVO");
                doRow.setCcRemovedDate(dt);
                iRet = CatCreditCardDAO.update(doRow, doFilter, conGlobal);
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
CatCreditCardDAO.UpdateCatCreditCard((CatCreditCardDO)doRow, (CatCreditCardDO)doFilter, 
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
                    (DataObject)CatCreditCardDAO.select((CatCreditCardDO)doFilter, 
                                                        (CatCreditCardDO)null, 
                                                        conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            CatCreditCardDO doOrder = new CatCreditCardDO();

            lRet = 
CatCreditCardDAO.select((CatCreditCardDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardDO doRow = new CatCreditCardDO();

        String sTmp = null;
        /*  if ((sTmp = forma.getMovId4e()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));*/ //ejemplo para hacer lo mismo pero con el correspondiente catalago

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatCreditCardDO doFilter = new CatCreditCardDO();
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
        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardDO doRow = new CatCreditCardDO();

        String sTmp = null;
        /*if ((sTmp = forma.getMovId4e()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));*/ ///ejemplo para hacer lo mismo pero con el correspondiente catalago

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatCreditCardDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatCreditCardDO();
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
        CatCreditCardDO doRow = new CatCreditCardDO();
        CatCreditCardForm forma = (CatCreditCardForm)form;
        doRow.setCcId(Long.parseLong(forma.getCcId4e()));
        return doRow;
    }


    private DataObject buildRowForInsertTarjeta(FormBase form, 
                                              HttpServletRequest request) throws SQLException {
        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardDO doRow = new CatCreditCardDO();
        String sTmp = null;
        try {
            doRow.setCcId(CatCreditCardDAO.getTarjetasSeq(null));
            if ((sTmp = forma.getAccId4e()) != null && sTmp.length() != 0)
                doRow.setAccId(Long.parseLong(sTmp));
                if ((sTmp = forma.getCcBankAccOwner4e()) != null && 
                    sTmp.length() != 0)
                    doRow.setCcBankAccOwner(sTmp);
                if ((sTmp = forma.getCcBankAccount4e()) != null && 
                    sTmp.length() != 0)
                    doRow.setCcBankAccount(sTmp);
                if ((sTmp = forma.getCcClavSeg4e()) != null && sTmp.length() != 0)
                    doRow.setCcClavSeg(Long.parseLong(sTmp));
                if ((sTmp = forma.getCcReferenceNum4e()) != null && 
                    sTmp.length() != 0)
                    doRow.setCcReferenceNum(sTmp);
                if((sTmp = forma.getCcConsumptionLimit4e()) != null && 
                    sTmp.length() != 0)
                    doRow.setCcConsumptionLimit(Double.parseDouble(sTmp));
                if((sTmp = forma.getCcOrigin4e()) != null && sTmp.length() != 0)
                    doRow.setCcOrigin(sTmp);
                if((sTmp = forma.getBankId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                    doRow.setBankId(Long.parseLong(sTmp));
                if ((sTmp = forma.getBankIdService4e()) != null && sTmp.length() != 0)
                    doRow.setBankIdService((long)Double.parseDouble(sTmp));
                if((sTmp = forma.getExpirationYear()) != null && sTmp.length() != 0){
                    if((Integer.parseInt(forma.getExpirationMonth())+1) < 10)
                        doRow.setExpireMmyy("0"+(Integer.parseInt(forma.getExpirationMonth())+1)+"/"+forma.getExpirationYear());
                    else
                        doRow.setExpireMmyy((Integer.parseInt(forma.getExpirationMonth())+1)+"/"+forma.getExpirationYear());
                }

//NOTAS

                
                if ((sTmp = forma.getCcObserv4e()) != null && sTmp.length() != 0)
                    doRow.setCcObserv(sTmp);  
                
            UserSession user = getUser(request);
            doRow.setCreatedUser(user.getUserId());
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setCcAddedDate(dNow);
            doRow.setCreatedDatetime(dNow);
            doRow.setCcStatus(Constants.ACTIV);
            doRow.setBatId(Constants.BAT_ID_CREDITO);
            doRow.setLastUpdateDatetime(dNow);
            doRow.setLastUpdateUser(user.getUserId());
            //doRow.setDeptId(user.getDepartment()); Se almacenará el Departamento elegido
            return doRow;
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
    }

    private DataObject buildRowForUpdateCatCreditCard(FormBase form,
                                                        HttpServletRequest request) {
        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardDO doRow = new CatCreditCardDO();
        String sTmp = null;
        log.error("form.getBankId() " +forma.getBankId());
        log.error("form.getBankIdService4e() " +forma.getBankIdService4e());
        try {
            if ((sTmp = forma.getCcBankAccOwner4e()) != null && 
                sTmp.length() != 0)
                doRow.setCcBankAccOwner(sTmp);
            if ((sTmp = forma.getCcBankAccount4e()) != null && 
                sTmp.length() != 0)
                doRow.setCcBankAccount(sTmp);
            if ((sTmp = forma.getCcClavSeg4e()) != null && sTmp.length() != 0)
                doRow.setCcClavSeg(Long.parseLong(sTmp));
            if ((sTmp = forma.getCcReferenceNum4e()) != null && 
                sTmp.length() != 0)
                doRow.setCcReferenceNum(sTmp);
            if((sTmp = forma.getExpirationYear4e()) != null && sTmp.length() != 0){
                if((Integer.parseInt(forma.getExpirationMonth4e())+1) < 10)
                    doRow.setExpireMmyy("0"+(Integer.parseInt(forma.getExpirationMonth4e())+1)+"/"+forma.getExpirationYear4e());
                else
                    doRow.setExpireMmyy((Integer.parseInt(forma.getExpirationMonth4e())+1)+"/"+forma.getExpirationYear4e());
            }
            if ((sTmp = forma.getCcStatus4e()) != null && !sTmp.equals("-1"))
                doRow.setCcStatus(sTmp);
            if ((sTmp = forma.getCcObserv4e()) != null && sTmp.length() != 0)
                doRow.setCcObserv(sTmp);
            if ((sTmp = forma.getBankId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setBankId(Long.parseLong(sTmp));
            if ((sTmp = forma.getBankIdService4e()) != null && sTmp.length() != 0 && !sTmp.equals(" "))
                doRow.setBankIdService(Long.parseLong(sTmp));


            UserSession user = getUser(request);
            doRow.setLastUpdateUser(user.getUserId());
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setLastUpdateDatetime(dNow);


        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return doRow;
    }

    private DataObject buildFilterForFindCatCreditCard(FormBase form, 
                                                       long afterInsert, 
                                                       long seq) throws SCAException {
        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardVO doRow = new CatCreditCardVO();
        String sTmp = null;
        if (afterInsert == 0) {
            return doRow;

        } else {
            doRow.setCcId(seq);
            return doRow;
        }
    }

    private List findCreditCard(DataObject doFilter) throws SCAException {
        List lRet = null;
        //lRet = CatCreditCardDAO.getActualCreditCard((CatCreditCardVO)doFilter);
        return lRet;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatCreditCardDO doRow = (CatCreditCardDO)sourceDO;
        CatCreditCardForm forma = (CatCreditCardForm)form;

        forma.setAccId4e("");
        forma.setCcId4e("");
        forma.setCcBankAccOwner4e("");
        forma.setCcStatus4e("");
        forma.setCcObserv4e("");
        forma.setCcReferenceNum4e("");
        forma.setCcBankAccount4e("");
        forma.setCcClavSeg4e("");
        forma.setLastUpdateUser4e("");
        forma.setCreatedUser4e("");
        forma.setExpirationMonth4e("");
        forma.setExpirationYear4e("");
        forma.setExpirationMonth4ee("");
        forma.setBankId("");
        forma.setBankIdService4e("");

        String expiration = doRow.getExpireMmyy();
        if(expiration != null){
            String[] splitExpirationMonthYear = expiration.split("/");
            forma.setExpirationMonth4e(splitExpirationMonthYear[0]);
            forma.setExpirationMonth4ee(splitExpirationMonthYear[0]);
            forma.setExpirationYear4e(splitExpirationMonthYear[1]);
        }
        forma.setAccId4e(Long.toString(doRow.getAccId()));
        forma.setCcId4e(Long.toString(doRow.getCcId()));
        forma.setCcBankAccOwner4e(doRow.getCcBankAccOwner());
        forma.setCcStatus4e(doRow.getCcStatus());
        forma.setCcObserv4e(doRow.getCcObserv());
        forma.setCcReferenceNum4e(doRow.getCcReferenceNum());
        forma.setCcBankAccount4e(doRow.getCcBankAccount());
        forma.setCcClavSeg4e(Long.toString(doRow.getCcClavSeg()));
        forma.setLastUpdateUser4e(doRow.getLastUpdateUser());
        forma.setCreatedUser4e(doRow.getCreatedUser());       
        forma.setBankIdService4e(Long.toString(doRow.getBankIdService()));
        log.error("doRow.getBankId() " + doRow.getBankId());
        forma.setBankId(Long.toString(doRow.getBankId()));

    }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardDO doRow = new CatCreditCardDO();

        String sTmp = null;
        /* if ((sTmp = forma.getMovId()) != null && sTmp.length() != 0)
            doRow.setMovId(Long.parseLong(sTmp));*/ //ejemplo para hacer lo mismo pero con el correspondiente catalago

        return doRow;
    }

    private DataObject buildFilterForFindTarjeta(FormBase form) throws SCAException {

        CatCreditCardForm forma = (CatCreditCardForm)form;
        CatCreditCardVO voRow = new CatCreditCardVO();
        String sTmp = null;

        try {

            if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
                voRow.setAccId(Long.parseLong(sTmp));
            if ((sTmp = forma.getCcBankAccOwner()) != null && 
                sTmp.length() != 0)
                voRow.setCcBankAccOwner(sTmp);
            if ((sTmp = forma.getCcBankAccount()) != null && 
                sTmp.length() != 0)
                voRow.setCcBankAccount(sTmp);
            if ((sTmp = forma.getCcReferenceNum()) != null && 
                sTmp.length() != 0)
                voRow.setCcReferenceNum(sTmp);
            if ((sTmp = forma.getCcConsumptionLimit()) != null && 
                sTmp.length() != 0)
                voRow.setCcConsumptionLimit(Long.parseLong(sTmp));
            if ((sTmp = forma.getCcClavSeg()) != null && sTmp.length() != 0)
                voRow.setCcClavSeg(Long.parseLong(sTmp));
            if ((sTmp = forma.getCcStatus()) != null && sTmp.length() != 0 && 
                !sTmp.equals("-1") && !Constants.TODO.equals(sTmp))
                voRow.setCcStatus(sTmp);
            if ((sTmp = forma.getCcOrigin()) != null && sTmp.length() != 0 && 
                !sTmp.equals("-1") && !Constants.TODO.equals(sTmp))
                voRow.setCcOrigin(sTmp);
            if(!(sTmp = forma.getBankIdService4e()).equals(" ") && sTmp.length() != 0)
                voRow.setBankIdService((long)Double.parseDouble(sTmp));

        } catch (NumberFormatException e) {
            throw new SCAException(e.getMessage());
        } catch (Exception e) {
            throw new SCAException(e.getMessage());
        }
        return voRow;

    }

    private List findTarjeta(DataObject voFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = CatCreditCardDAO.buscaTarjeta((CatCreditCardVO)voFilter);
        } catch (SQLException e) {
            throw new SCAException(e.getMessage());
        }

        return lRet;
    }
    
    private List findCuenta2(DataObject voFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = CatCreditCardDAO.buscaTarjeta((CatCreditCardVO)voFilter);
        } catch (SQLException e) {
            throw new SCAException(e.getMessage());
        }

        return lRet;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
        if (sesion.getAttribute("tarjetaCredito.tipoBankId") == null) {
                 
            List lTmp = new ArrayList();
            CatBanksDO  doTmp = new CatBanksDO();
            doTmp.setBankId(0);
            doTmp.setBankDescription("");
            lTmp.add(doTmp);
            sesion.setAttribute("tarjetaCredito.tipoBankId", 
            (Object)lTmp);
        }
        if (sesion.getAttribute("combo.mes") == null) {
        /* FormBase forma = (FormBase)form;
         * CatCreditCardForm creditForm = (CatCreditCardForm)form;
         * String sTmp=null;
         * if((sTmp = creditForm.getAccId()) != null && sTmp.length() != 0)*/
            sesion.setAttribute("combo.mes", (Object)Constants.getMes());
        }
        if (sesion.getAttribute("combo.mes2") == null) {
            sesion.setAttribute("combo.mes2", (Object)Constants.getMes2());
        }
        if (sesion.getAttribute("tarjetaCredito.Status") == null)
            sesion.setAttribute("tarjetaCredito.Status", 
                                (Object)Constants.getEstadosTACIN());

        if (sesion.getAttribute("bandera.FIND") == null) {
            sesion.setAttribute("bandera.FIND", 
                                (Object)Constants.getBanderaTarjetaCredito());
        }
        
        if (sesion.getAttribute("tarjetaCredito.Status2") == null)
            sesion.setAttribute("tarjetaCredito.Status2", 
                                (Object)Constants.getEstadosEdit());
        if (sesion.getAttribute("tarjetaCredito.serviceBank") == 
            null)
            sesion.setAttribute("tarjetaCredito.serviceBank", 
                                (Object)AclaracionesMngr.getCreditServiceBank());
        if (sesion.getAttribute("tarjetaCreditoCaptura.tipoBankId") == null) {
                 
            List lTmp = new ArrayList();
            CatBanksDO  doTmp = new CatBanksDO();
            doTmp.setBankId(0);
            doTmp.setBankDescription("");
            lTmp.add(doTmp);
            sesion.setAttribute("tarjetaCreditoCaptura.tipoBankId", 
            (Object)lTmp);
        }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

}
