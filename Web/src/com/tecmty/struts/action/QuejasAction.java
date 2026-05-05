package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCallTypeDO;
import com.tecmty.db.bean.CatComplaintType2DO;
import com.tecmty.db.bean.CatComplaintTypeDO;
import com.tecmty.db.bean.CatDepartmentsDO;
import com.tecmty.db.bean.ComplaintsDO;
import com.tecmty.db.bean.ComplaintsVO;
import com.tecmty.db.bean.DepartamentosDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.bean.TecnicosVO;
import com.tecmty.db.dao.CatCallTypeDAO;
import com.tecmty.db.dao.CatComplaintType2DAO;
import com.tecmty.db.dao.CatComplaintTypeDAO;
import com.tecmty.db.dao.CatDepartmentsDAO;
import com.tecmty.db.dao.ComplaintsDAO;
import com.tecmty.db.dao.DepartamentosDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.QuejasMngr;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.QuejasForm;
import com.tecmty.struts.util.ReportCaller;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.text.ParseException;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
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


public class QuejasAction extends ActionBase {
    private static Log log = LogFactory.getLog(QuejasAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        HttpSession sesion = request.getSession();
        UserSession user = 
            (UserSession)sesion.getAttribute("session.user"); //getUser(request);
        FormBase forma = (FormBase)form;
        QuejasForm quejasForm = (QuejasForm)form;
        List regs = null;
        long seq = 0;
        if (forma.getAxn() == null) {
            quejasForm.setAccId("");
            quejasForm.setAccId4e("");
            quejasForm.setAccIdAclaraciones("");
        }

        if ("self.insert".equals(forma.getAxn())) {
        
            if (quejasForm.getBandera() != null && 
                quejasForm.getBandera().equals("SI")) {
                sesion.setAttribute("Aclaraciones", "OK");
                quejasForm.setBandera("");
            } else {
                sesion.removeAttribute("Aclaraciones");
            }
            forma.reset(mapping, request);


            if (!"".equals(quejasForm.getAccIdAclaraciones()) && 
                quejasForm.getAccIdAclaraciones() != null) {
                quejasForm.setAccId4e(quejasForm.getAccIdAclaraciones());
                //quejasForm.setAccIdAclaraciones("");
                sesion.removeAttribute("cancelar");
                sesion.setAttribute("backToAclarations", "OK");


                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DAY_OF_MONTH, 1);
                Date dNow = calendar.getTime();
                //Date dNow = new Timestamp(System.currentTimeMillis());
                String fechaCompleta = 
                    Constants.DATE_TIME_FORMAT2.format(dNow);
                String sFecha = fechaCompleta.split("_")[0];
                String sHora = fechaCompleta.split("_")[1];
                String sMinuto = fechaCompleta.split("_")[3];
                String sMeridiano = fechaCompleta.split("_")[4];
                quejasForm.setVisitDate4e(sFecha);
                quejasForm.setHora4e(sHora);
                quejasForm.setMinuto4e(sMinuto);
                quejasForm.setAmPm4e(sMeridiano);
                quejasForm.setAxn("findAccount");
                sRet = "insertRow";
            } else{
                sesion.removeAttribute("backToAclarations");
            sesion.setAttribute("cancelar", "OK");


            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_MONTH, 1);
            Date dNow = calendar.getTime();
            //Date dNow = new Timestamp(System.currentTimeMillis());
            String fechaCompleta = Constants.DATE_TIME_FORMAT2.format(dNow);
            String sFecha = fechaCompleta.split("_")[0];
            String sHora = fechaCompleta.split("_")[1];
            String sMinuto = fechaCompleta.split("_")[3];
            String sMeridiano = fechaCompleta.split("_")[4];
            quejasForm.setVisitDate4e(sFecha);
            quejasForm.setHora4e(sHora);
            quejasForm.setMinuto4e(sMinuto);
            quejasForm.setAmPm4e(sMeridiano);
            sRet = "insertRow";
        }
        }
        if ("self.editAclarations".equals(forma.getAxn())) {
            sesion.setAttribute("Aclaraciones","OK");
            sesion.removeAttribute("cancelar");
            sesion.setAttribute("backToAclarations", "OK");
            String sQuejaId = quejasForm.getCmplsId4e();
            ComplaintsVO voTmp = QuejasMngr.getQueja(sQuejaId);
            do2form4edit(voTmp, forma);
            request.setAttribute("quejasModificacion", voTmp);
            CatComplaintTypeDO doFilterComplaintType = 
                new CatComplaintTypeDO();
            CatComplaintTypeDO doOrderComplaintType = new CatComplaintTypeDO();
            CatComplaintType2DO doFilterComplaintType2 = 
                new CatComplaintType2DO();
            CatComplaintType2DO doOrderComplaintType2 = 
                new CatComplaintType2DO();
            doFilterComplaintType.setCtId(voTmp.getCtId());
            doFilterComplaintType.setCmptStatus(Constants.ACTIV);
            doOrderComplaintType.setCmptId(0);
            doFilterComplaintType2.setCtId(voTmp.getCtId());
            doFilterComplaintType2.setCmptId(voTmp.getCmptId());
            doFilterComplaintType2.setCmpt2Status(Constants.ACTIV);
            doOrderComplaintType2.setCmpt2Id(0);
            try {
                List lTmpComplaintType = 
                    CatComplaintTypeDAO.select(doFilterComplaintType, 
                                               doOrderComplaintType, null);
                request.setAttribute("comboTipoQueja1", 
                                     (Object)lTmpComplaintType);
                List lTmpComplaintType2 = 
                    CatComplaintType2DAO.select(doFilterComplaintType2, 
                                                doOrderComplaintType2, null);
                request.setAttribute("comboTipoQueja2", 
                                     (Object)lTmpComplaintType2);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            try {
                List result = QuejasMngr.getGarantiaInstalacion(quejasForm.getAccId4e());
                if (!result.isEmpty()) {
                    HashMap rRes = (HashMap) result.get(0);
                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    Timestamp garantia = (Timestamp) rRes.get("GARANTIA");
                    Timestamp conversion = (Timestamp) rRes.get("CONVERSION");
                    
                    request.setAttribute("garantia", dateFormat.format(
                        new Date(garantia.getTime())
                    ));
                    if(conversion != null){
                        request.setAttribute("conversion", dateFormat.format(
                            new Date(conversion.getTime())
                        ));
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            sRet = "editRow";
        }

        if ("self.edit".equals(forma.getAxn())) {
            sesion.removeAttribute("Aclaraciones");
            sesion.removeAttribute("backToAclarations");
            sesion.setAttribute("cancelar", "OK");
            String sQuejaId = quejasForm.getCmplsId4e();
            ComplaintsVO voTmp = QuejasMngr.getQueja(sQuejaId);
            do2form4edit(voTmp, forma);
            request.setAttribute("quejasModificacion", voTmp);
            CatComplaintTypeDO doFilterComplaintType = 
                new CatComplaintTypeDO();
            CatComplaintTypeDO doOrderComplaintType = new CatComplaintTypeDO();
            CatComplaintType2DO doFilterComplaintType2 = 
                new CatComplaintType2DO();
            CatComplaintType2DO doOrderComplaintType2 = 
                new CatComplaintType2DO();
            doFilterComplaintType.setCtId(voTmp.getCtId());
            doFilterComplaintType.setCmptStatus(Constants.ACTIV);
            doOrderComplaintType.setCmptId(0);
            doFilterComplaintType2.setCtId(voTmp.getCtId());
            doFilterComplaintType2.setCmptId(voTmp.getCmptId());
            doFilterComplaintType2.setCmpt2Status(Constants.ACTIV);
            doOrderComplaintType2.setCmpt2Id(0);
            try {
                List lTmpComplaintType = 
                    CatComplaintTypeDAO.select(doFilterComplaintType, 
                                               doOrderComplaintType, null);
                request.setAttribute("comboTipoQueja1", 
                                     (Object)lTmpComplaintType);
                List lTmpComplaintType2 = 
                    CatComplaintType2DAO.select(doFilterComplaintType2, 
                                                doOrderComplaintType2, null);
                request.setAttribute("comboTipoQueja2", 
                                     (Object)lTmpComplaintType2);
            } catch (SQLException e) {
                throw new SCAException(e);
            }
            
            try {
               List result = QuejasMngr.getGarantiaInstalacion(quejasForm.getAccId4e());
               if (!result.isEmpty()) {
                   HashMap rRes = (HashMap) result.get(0);
                   SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                   Timestamp garantia = (Timestamp) rRes.get("GARANTIA");
                   Timestamp conversion = (Timestamp) rRes.get("CONVERSION");
                   
                   request.setAttribute("garantia", dateFormat.format(
                       new Date(garantia.getTime())
                   ));
                   if(conversion != null){
                       request.setAttribute("conversion", dateFormat.format(
                           new Date(conversion.getTime())
                       ));
                   }
               }
           } catch (SQLException e) {
               e.printStackTrace();
           }

            sRet = "editRow";
        }

        if ("findAccount".equals(forma.getAxn())) {
            ComplaintsVO voFilter = 
                (ComplaintsVO)buildFilterForFindCuenta(quejasForm);
            List lTmp = new ArrayList();
            if (voFilter.getAccId() > 0)
                lTmp = findAccount(voFilter);
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_MONTH, 1);
            Date dNow = calendar.getTime();
            //Date dNow = new Timestamp(System.currentTimeMillis());
            String fechaCompleta = 
                Constants.DATE_TIME_FORMAT2.format(dNow);
            String sFecha = fechaCompleta.split("_")[0];
            String sHora = fechaCompleta.split("_")[1];
            String sMinuto = fechaCompleta.split("_")[3];
            String sMeridiano = fechaCompleta.split("_")[4];
            quejasForm.setVisitDate4e(sFecha);
            quejasForm.setHora4e(sHora);
            quejasForm.setMinuto4e(sMinuto);
            quejasForm.setAmPm4e(sMeridiano);
            if (lTmp.size() > 0) {
                ComplaintsVO voTmp = (ComplaintsVO)lTmp.get(0);
                quejasForm.setAddress4e(voTmp.getDireccion());
                quejasForm.setCaller4e(voTmp.getCliente());
                request.setAttribute("busquedaAccount", voTmp);
                request.setAttribute("quejas.cuentaExistente", "OK");
            } else {
                quejasForm.setAddress4e("");
                request.setAttribute("quejas.cuentaExistente", "FAIL");
            }
            
            try {
                List result = QuejasMngr.getGarantiaInstalacion(quejasForm.getAccId4e());
                if (!result.isEmpty()) {
                    HashMap rRes = (HashMap) result.get(0);
                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    Timestamp garantia = (Timestamp) rRes.get("GARANTIA");
                    Timestamp conversion = (Timestamp) rRes.get("CONVERSION");
                    
                    request.setAttribute("garantia", dateFormat.format(
                        new Date(garantia.getTime())
                    ));
                    if(conversion != null){
                        request.setAttribute("conversion", dateFormat.format(
                            new Date(conversion.getTime())
                        ));
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            
            sRet = "insertRow";
        }

        if ("insert.queja".equals(forma.getAxn())) {
            try {
                ComplaintsDO doRow = 
                    (ComplaintsDO)buildRowForInsertQueja(forma, request);
                seq = doRow.getCmplsId();
                insertQueja(doRow, null);
                quejasForm.setDeptId(String.valueOf(doRow.getDeptId()));
                quejasForm.setStatus(Constants.LLAMADA_PENDIENTE);
                quejasForm.setBandera2("1");
                quejasForm.setAxn("findComplaint");
                quejasForm.setAfterInsert("1");
                
                
                if(sesion.getAttribute("Aclaraciones") != null && sesion.getAttribute("Aclaraciones").equals("OK")){
                    try{
                         List lQuejas = AclaracionesMngr.getComplaintsAccount(quejasForm.getAccId4e());
                         request.setAttribute("datosQuejas", (Object)lQuejas);
                         ///
                          Object oTmp = AclaracionesMngr.getColores();
                          request.setAttribute("limitesPrioridad",oTmp);
                         
                         
                         }catch(SQLException e){
                             throw new SCAException(e);
                         }  
                    sesion.removeAttribute("Aclaraciones");
                    sRet ="aclaraQuejas";
                   forma.setAxn("null");
                }
            } catch (SQLException e) {
                request.setAttribute("quejas.quejaserror", "OK");
                sRet = "insertRow";
            }
            quejasForm.setAccId("");
            quejasForm.setAccId4e("");
        }

        if ("self.update".equals(forma.getAxn())) {
            ComplaintsDO doFilter = 
                (ComplaintsDO)buildFilterForUpdate(forma, request);
            ComplaintsDO doRow = 
                (ComplaintsDO)buildRowForUpdateQueja(forma, request);
            update(doRow, doFilter, null);
            //quejasForm.reset(mapping,request);
            quejasForm.setDeptId(String.valueOf(doRow.getDeptId()));
            quejasForm.setStatus(Constants.LLAMADA_PENDIENTE);
            quejasForm.setBandera2("1");
            quejasForm.setAxn("findComplaint");
          
            if(sesion.getAttribute("Aclaraciones") != null && sesion.getAttribute("Aclaraciones").equals("OK")){
                try{
                     List lQuejas = AclaracionesMngr.getComplaintsAccount(quejasForm.getAccId());
                     request.setAttribute("datosQuejas", (Object)lQuejas);
                     ///
                      Object oTmp = AclaracionesMngr.getColores();
                      request.setAttribute("limitesPrioridad",oTmp);
                     
                     }catch(SQLException e){
                         throw new SCAException(e);
                     }  
                sesion.removeAttribute("Aclaraciones");
                sRet ="aclaraQuejas";
                forma.setAxn("null");
                
            }else{
                forma.setAxn("findComplaint");
                 seq = doFilter.getCmplsId();
                 quejasForm.setAfterInsert("1");
            }
            
            
            
        
        }

        if ("findComplaint".equals(forma.getAxn())) {
           long afterInsert = 2;
          if(quejasForm.getBandera2()!= null && quejasForm.getBandera2().equals("1")){
               afterInsert = 0;
          }else{
           afterInsert = 1;
          }
            if ("0".equals(quejasForm.getAfterInsert()))
                regs = findQuejas(buildFilterForFindQuejas(quejasForm, 0 , 0));
            else
                regs = 
            findQuejas(buildFilterForFindQuejas(quejasForm, afterInsert, seq)); //afterInsert debe ser 
            // 0 para que busque cuando regresa de una edicion o insercion 
            
            sRet = "find";
            List lTmp = (List)sesion.getAttribute("quejas.prioridadBusqueda");
            ComboBean cb1 = (ComboBean)lTmp.get(1);
            ComboBean cb2 = (ComboBean)lTmp.get(2);
            ComboBean cb3 = (ComboBean)lTmp.get(3);
            quejasForm.setLimSupV(cb1.getKey().split("_")[2]);
            quejasForm.setLimInfA(Long.toString(Long.parseLong(quejasForm.getLimSupV()) + 
                                                1));
            quejasForm.setLimSupA(cb2.getKey().split("_")[2]);
            quejasForm.setLimInfR(cb3.getKey().split("_")[1]);
            ComplaintsVO voTmp = new ComplaintsVO();
            voTmp.setLimSupV(Long.parseLong(quejasForm.getLimSupV()));
            voTmp.setLimInfA(Long.parseLong(quejasForm.getLimInfA()));
            voTmp.setLimSupA(Long.parseLong(quejasForm.getLimSupA()));
            voTmp.setLimInfR(Long.parseLong(quejasForm.getLimInfR()));
            request.setAttribute("limitesPrioridad", voTmp);
          
        }

        if ("cancelar".equals(forma.getAxn())) {
            forma.setAxn("");
            pager.setPager(null);
            pager.setPageSize(1);
            sRet = "success";
            forma.reset(mapping, request);
        }

        if ("find".equals(sRet)) {
            sesion = request.getSession();
            pager.setPager(regs);
            int pgSize = user.getPageSize();
            pager.setPageSize(pgSize);
            pager.setSRet(sRet);
            quejasForm.setAxn(quejasForm.getAxnPager());
            quejasForm.setCtId("-1");
            navigate(pager, quejasForm, sesion, request, user);
            
            sRet = "success";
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
        QuejasForm fQuejas = (QuejasForm)lf;
        ActionForward afRet = null;
        Connection con = null;
        List lTmp = null;
        UserSession user = getUser(request);
        HttpSession session = request.getSession();
        try {
            lTmp = buildRowsForPrint(fQuejas);
            con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            String sTmp = QuejasMngr.printQueja(lTmp, user, con);
           
            if("doForward.printRaiser".equals(lf.getAxn())){
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = 
                    new ReportCaller("REP39_RAISER.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
                
            }
            
            
            if ("doForward.printQueja".equals(lf.getAxn())) {
             
                long rdtId = Long.parseLong(sTmp);
                ReportCaller rc = 
                    new ReportCaller("REP35_QUEJAS.rdf", "CACHE", "", "PDF", (String)session.getAttribute("REP_PREFIX_NAME"), (String)session.getAttribute("DBUSR_REPORTS"));
                afRet = rc.runReport(rdtId);
            }

        } catch (Exception ex) {
            log.error(ex);
            try {
                con.rollback();
            } catch (SQLException e) {
                log.error( e.getMessage() );
            }
        } finally {
            try {
                if (con != null)
                    con.close();
            } catch (SQLException e) {
                log.debug(e.getMessage());
                throw new SCAException(e);
            }
        }

        return afRet;
    }


    public int insert(DataObject doRow, 
                      Connection conGlobal) throws SCAException {
        return 0;
    }

    private int insertQueja(DataObject doRow, 
                            Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ComplaintsDAO.insert((ComplaintsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ComplaintsDAO.deleteMany(doList, conGlobal);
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
QuejasMngr.UpdateComplaints((ComplaintsDO)doRow, (ComplaintsDO)doFilter, 
                            conGlobal);
            //ComplaintsDAO.update((ComplaintsDO)doRow,(ComplaintsDO)doFilter,conGlobal);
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
                    (DataObject)ComplaintsDAO.select((ComplaintsDO)doFilter, (ComplaintsDO)null, 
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
            ComplaintsDO doOrder = new ComplaintsDO();
            doOrder.setCmplsId(0);
            lRet = ComplaintsDAO.select((ComplaintsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    private DataObject buildRowForInsertQueja(FormBase form, 
                                              HttpServletRequest request) throws SQLException {
        QuejasForm forma = (QuejasForm)form;
        ComplaintsDO doRow = new ComplaintsDO();
        String sTmp = null;
        try {
            doRow.setCmplsId(QuejasMngr.getComplaintsSeq(null));
            if ((sTmp = forma.getAccId4e()) != null && sTmp.length() != 0)
                doRow.setAccId(Long.parseLong(sTmp));
            if ((sTmp = forma.getCaller4e()) != null && sTmp.length() != 0)
                doRow.setCmplsCaller(sTmp);
            if ((sTmp = forma.getAddress4e()) != null && sTmp.length() != 0)
                doRow.setCmplsAddress(sTmp);
            if ((sTmp = forma.getStreetsBetween4e()) != null && 
                sTmp.length() != 0)
                doRow.setCmplsStreetsBetween(sTmp);
            if ((sTmp = forma.getVisitDate4e()) != null && 
                sTmp.length() != 0) {
                doRow.setCmplsVisitDate(Constants.DATE_FORMAT.parse(sTmp));
            }
            if ((sTmp = forma.getVisitHour4e()) != null && sTmp.length() != 0)
                doRow.setCmplsVisitHour(sTmp);
            if ((sTmp = forma.getCtId4e()) != null && !sTmp.equals("-1"))
                doRow.setCtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getCmptId4e()) != null && !sTmp.equals("-1") && 
                !sTmp.equals(""))
                doRow.setCmptId(Long.parseLong(sTmp));
            if ((sTmp = forma.getCmpt2Id4e()) != null && !sTmp.equals("-1") && 
                !sTmp.equals(""))
                doRow.setCmpt2Id(Long.parseLong(sTmp));
            if ((sTmp = forma.getDeptId4e()) != null && !sTmp.equals("-1"))
                doRow.setDeptId(Long.parseLong(sTmp));
            if ((sTmp = forma.getLevel4e()) != null && sTmp.length() != 0)
                doRow.setCmplsLevel(Long.parseLong(sTmp));
            if ((sTmp = forma.getDescription4e()) != null && 
                sTmp.length() != 0)
                doRow.setCmplsDescription(sTmp);
            if ((sTmp = forma.getTchnId4e()) != null && 
                sTmp.length() != 0)
                doRow.setTchnId(Long.parseLong(sTmp));    
                
            UserSession user = getUser(request);
            doRow.setCreatedUser(user.getUserId());
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setCreatedDatetime(dNow);
            doRow.setCmplsStatus(Constants.LLAMADA_PENDIENTE);
            doRow.setLastUpdateDatetime(dNow);
            doRow.setLastUpdateUser(user.getUserId());
            //doRow.setDeptId(user.getDepartment()); Se almacenará el Departamento elegido
            return doRow;
        } catch (Exception e) {
            throw new SQLException(e.getMessage());
        }
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    private DataObject buildRowForUpdateQueja(FormBase form, 
                                              HttpServletRequest request) {
        QuejasForm forma = (QuejasForm)form;
        ComplaintsDO doRow = new ComplaintsDO();
        String sTmp = null;
        try {
            
            if ((sTmp = forma.getCaller4e()) != null && sTmp.length() != 0)
                doRow.setCmplsCaller(sTmp);
            if ((sTmp = forma.getAddress4e()) != null && sTmp.length() != 0)
                doRow.setCmplsAddress(sTmp);
            if ((sTmp = forma.getStreetsBetween4e()) != null && 
                sTmp.length() != 0)
                doRow.setCmplsStreetsBetween(sTmp);
            if ((sTmp = forma.getVisitDate4e()) != null && 
                sTmp.length() != 0) {
                doRow.setCmplsVisitDate(Constants.DATE_FORMAT.parse(sTmp));
            }
            if ((sTmp = forma.getVisitHour4e()) != null && sTmp.length() != 0)
                doRow.setCmplsVisitHour(sTmp);
            if ((sTmp = forma.getDescription4e()) != null && 
                sTmp.length() != 0)
                doRow.setCmplsDescription(sTmp);
            if ((sTmp = forma.getCtId4e()) != null && !sTmp.equals("-1"))
                doRow.setCtId(Long.parseLong(sTmp));
            if ((sTmp = forma.getCmptId4e()) != null && !sTmp.equals("-1") && 
                !sTmp.equals(""))
                doRow.setCmptId(Long.parseLong(sTmp));
            if ((sTmp = forma.getCmpt2Id4e()) != null && !sTmp.equals("-1") && 
                !sTmp.equals(""))
                doRow.setCmpt2Id(Long.parseLong(sTmp));
            if ((sTmp = forma.getLevel4e()) != null && sTmp.length() != 0)
                doRow.setCmplsLevel(Long.parseLong(sTmp));
            if ((sTmp = forma.getStatus4e()) != null && !sTmp.equals("-1"))
                doRow.setCmplsStatus(sTmp);
            if ((sTmp = forma.getSolution()) != null && sTmp.length() != 0)
                doRow.setCmplsSolution(sTmp);
            if ((sTmp = forma.getDeptId4e()) != null && !sTmp.equals("-1"))
                doRow.setDeptId(Long.parseLong(sTmp));
            if ((sTmp = forma.getTchnId4e()) != null && 
                sTmp.length() != 0)
                doRow.setTchnId(Long.parseLong(sTmp));     
            
            UserSession user = getUser(request);
            doRow.setLastUpdateUser(user.getUserId());
            Date dNow = new Timestamp(System.currentTimeMillis());
            doRow.setLastUpdateDatetime(dNow);
            //doRow.setDeptId(user.getDepartment());

        } catch (ParseException e) {
            log.error(e.getMessage());
        }
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ComplaintsDO doFilter = new ComplaintsDO();
            try {

                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        QuejasForm forma = (QuejasForm)form;
        ComplaintsDO doRow = new ComplaintsDO();
        String sTmp = null;
        if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCtId()) != null && !sTmp.equals("-1"))
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmptId()) != null && !sTmp.equals("-1"))
            doRow.setCmptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmpt2Id()) != null && !sTmp.equals("-1"))
            doRow.setCmpt2Id(Long.parseLong(sTmp));
        if ((sTmp = forma.getCaller()) != null && sTmp.length() != 0)
            doRow.setCmplsCaller(sTmp);
        if ((sTmp = forma.getDeptId()) != null && !sTmp.equals("-1"))
            doRow.setDeptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getStreetsBetween()) != null && sTmp.length() != 0)
            doRow.setCmplsStreetsBetween(sTmp);
        if ((sTmp = forma.getVisitDate()) != null && sTmp.length() != 0) {
            try {
                doRow.setCmplsVisitDate(Constants.DATE_FORMAT.parse(sTmp));
            } catch (ParseException e) {
                log.error(e.getMessage());
            }
        }
        if ((sTmp = forma.getVisitHour()) != null && sTmp.length() != 0)
            doRow.setCmplsVisitHour(sTmp);
        if ((sTmp = forma.getLevel()) != null && sTmp.length() != 0)
            doRow.setCmplsLevel(Long.parseLong(sTmp));
        if ((sTmp = forma.getDescription()) != null && sTmp.length() != 0)
            doRow.setCmplsDescription(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        ComplaintsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new ComplaintsDO();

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
        ComplaintsDO doRow = new ComplaintsDO();
        QuejasForm forma = (QuejasForm)form;
        doRow.setCmplsId(Long.parseLong(forma.getCmplsId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        ComplaintsDO doRow = (ComplaintsDO)sourceDO;
        QuejasForm forma = (QuejasForm)form;


        forma.setAccId4e("");
        forma.setCtId4e("");
        forma.setCmptId4e("");
        forma.setCmpt2Id4e("");
        forma.setCaller4e("");
        forma.setDeptId4e("");
        forma.setStreetsBetween4e("");
        forma.setVisitDate4e("");
        forma.setVisitHour4e("");
        forma.setMinuto4e("");
        forma.setAmPm4e("");
        forma.setLevel4e("");
        forma.setDescription4e("");
        forma.setAddress4e("");
        forma.setStreetsBetween4e("");
        forma.setLevel4e("");
        forma.setStatus4e("");
        forma.setTchnId4e("");  
        forma.setAccId4e(Long.toString(doRow.getAccId()));
        forma.setCtId4e(Long.toString(doRow.getCtId()));
        forma.setCmptId4e(Long.toString(doRow.getCmptId()));
        forma.setCmpt2Id4e(Long.toString(doRow.getCmpt2Id()));
        forma.setCaller4e(doRow.getCmplsCaller());
        forma.setDeptId4e(Long.toString(doRow.getDeptId()));
        forma.setStreetsBetween4e(doRow.getCmplsStreetsBetween());
        forma.setVisitDate4e(Constants.DATE_FORMAT.format(doRow.getCmplsVisitDate()));
        forma.setVisitHour4e(doRow.getCmplsVisitHour());
        forma.setAddress4e(doRow.getCmplsAddress());
        String sHora = forma.getVisitHour4e().split(":")[0];
        String sMinutos = forma.getVisitHour4e().split(":")[1].substring(0, 2);
        String sMeridiano = 
            forma.getVisitHour4e().split(":")[1].substring(forma.getVisitHour4e().split(":")[1].length() - 
                                                           2, 
                                                           forma.getVisitHour4e().split(":")[1].length());
        forma.setHora4e(sHora);
        forma.setMinuto4e(sMinutos);
        forma.setAmPm4e(sMeridiano.toUpperCase());
        forma.setLevel4e(Long.toString(doRow.getCmplsLevel()));
        forma.setDescription4e(doRow.getCmplsDescription());
        forma.setLevel4e(Long.toString(doRow.getCmplsLevel()));
        forma.setStatus4e(doRow.getCmplsStatus());
        forma.setTchnId4e(Long.toString(doRow.getTchnId()));
        forma.setSolution(doRow.getCmplsSolution());
       
    }

    private static boolean isNumeric(String cadena) {
        try {
            Integer.parseInt(cadena);
            return true;
        } catch (NumberFormatException nfe) {
            return false;
        }
    }

    private DataObject buildFilterForFindQuejas(FormBase form, 
                                                long afterInsert, 
                                                long seq) throws SCAException {
        QuejasForm forma = (QuejasForm)form;
        ComplaintsVO doRow = new ComplaintsVO();
        String sTmp = null;
        if (afterInsert == 0) {
            try {
                if ((sTmp = forma.getAccId()) != null && sTmp.length() != 0)
                    doRow.setAccId(Long.parseLong(sTmp));
                if ((sTmp = forma.getQuejaInicial()) != null && 
                    sTmp.length() != 0)
                    doRow.setCmplsId(Long.parseLong(sTmp));
                if ((sTmp = forma.getQuejaFinal()) != null && 
                    sTmp.length() != 0)
                    doRow.setCmplsIdFinal(Long.parseLong(sTmp));
                if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && 
                    !sTmp.equals("-1") && !Constants.TODO.equals(sTmp))
                    doRow.setCmplsStatus(sTmp);
                if ((sTmp = forma.getCtId()) != null && sTmp.length() != 0 && 
                    !sTmp.equals("-1"))
                    doRow.setCtId(Long.parseLong(sTmp));
                if ((sTmp = forma.getCmptId()) != null && sTmp.length() != 0 && 
                    !sTmp.equals("-1"))
                    doRow.setCmptId(Long.parseLong(sTmp));
                if ((sTmp = forma.getCmpt2Id()) != null && 
                    sTmp.length() != 0 && !sTmp.equals("-1"))
                    doRow.setCmpt2Id(Long.parseLong(sTmp));
                if ((sTmp = forma.getLevel()) != null && sTmp.length() != 0 && 
                    !sTmp.equals("-1") && !Constants.TODO.equals(sTmp))
                    doRow.setNivelPrioridad(sTmp);
                if ((sTmp = forma.getFechaInicial()) != null && 
                    sTmp.length() != 0)
                    doRow.setCreatedDatetime(Constants.DATE_FORMAT.parse(sTmp));
                if ((sTmp = forma.getFechaFinal()) != null && 
                    sTmp.length() != 0)
                    doRow.setFechaFinal(Constants.DATE_FORMAT.parse(sTmp));
                    
                if ((sTmp = forma.getFechaInicialV()) != null && 
                    sTmp.length() != 0)
                    doRow.setCmplsVisitDate(Constants.DATE_FORMAT.parse(sTmp));
                if ((sTmp = forma.getFechaFinalV()) != null && 
                    sTmp.length() != 0)
                    doRow.setFechaFinalV(Constants.DATE_FORMAT.parse(sTmp));
                    
                if ((sTmp = forma.getSubId()) != null && sTmp.length() != 0 && 
                    !sTmp.equals("-1"))
                    doRow.setSubsistema(Long.parseLong(sTmp));
                if ((sTmp = forma.getSecId()) != null && sTmp.length() != 0 && 
                    !sTmp.equals("-1"))
                    doRow.setSector(Long.parseLong(sTmp));
                if ((sTmp = forma.getTechniciansName()) != null && 
                    sTmp.length() != 0 && !sTmp.equals("-1"))
                    doRow.setTechniciansName(Long.parseLong(sTmp));
                if ((sTmp = forma.getCreatedUser()) != null && 
                    sTmp.length() != 0 && !sTmp.equals("-1"))
                    doRow.setCreatedUser(sTmp);
                

                if ((sTmp = forma.getDeptId()) != null && sTmp.length() != 0 && 
                    !sTmp.equals("-1"))
                    doRow.setDeptId(Long.parseLong(sTmp));

            } catch (ParseException e) {
                throw new SCAException(e.getMessage());
            }
            return doRow;
        } else {
            //doRow.setCmplsId(seq);
            doRow.setAfterUpdIns(1);            
            ///
            return doRow;
        }
    }

    private List findQuejas(DataObject doFilter) throws SCAException {
        List lRet = null;
        lRet = QuejasMngr.getConciliacionPlazas((ComplaintsVO)doFilter);
        return lRet;
    }

    private List findAccount(DataObject doFilter) throws SCAException {
        List lRet = null;
        lRet = QuejasMngr.getBusquedaAccount((ComplaintsVO)doFilter);
        return lRet;
    }

    private static DataObject buildFilterForFindCuenta(FormBase form) {
        QuejasForm forma = (QuejasForm)form;
        ComplaintsVO doRow = new ComplaintsVO();
        String sTmp = null;
        if ((sTmp = forma.getAccId4e()) != null && sTmp.length() != 0)
            doRow.setAccId(Long.parseLong(sTmp));

        return doRow;
    }

    protected List buildRowsForPrint(FormBase form) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ComplaintsDO doFilter = new ComplaintsDO();
            try {
                doFilter.setCmplsId(Long.parseLong(ids[i]));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(Long.toString(doFilter.getCmplsId()));
        }
        return lRet;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("quejas.AmPm") == null) {
                sesion.setAttribute("quejas.AmPm", 
                                    (Object)Constants.getAmPm());
            }
            if (sesion.getAttribute("comboTipoLlamada") == null) {
                CatCallTypeDO doOrder = new CatCallTypeDO();
                doOrder.setCtId(0);
                CatCallTypeDO doFilter = new CatCallTypeDO();
                doFilter.setCtStatus(Constants.ACTIV);
                List lTmp = 
                    CatCallTypeDAO.select((CatCallTypeDO)doFilter, doOrder, 
                                          null);
                CatCallTypeDO doTmp = new CatCallTypeDO();
                doTmp.setCtId(-1);
                doTmp.setCtDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("comboTipoLlamada", (Object)lTmp);
            }
            if (request.getAttribute("comboTipoQueja1") == null) {
                List lTmp = new ArrayList();
                CatComplaintTypeDO doTmp = new CatComplaintTypeDO();
                doTmp.setCmptId(-1);
                doTmp.setCmptDescription("");
                lTmp.add(0, doTmp);
                request.setAttribute("comboTipoQueja1", (Object)lTmp);
            }
            if (request.getAttribute("comboTipoQueja2") == null) {
                List lTmp = new ArrayList();
                CatComplaintType2DO doTmp = new CatComplaintType2DO();
                doTmp.setCmpt2Id(-1);
                doTmp.setCmpt2Description("");
                lTmp.add(0, doTmp);
                request.setAttribute("comboTipoQueja2", (Object)lTmp);
            }
            if (sesion.getAttribute("comboTipoLlamadaBusqueda") == null) {
                CatCallTypeDO doOrder = new CatCallTypeDO();
                doOrder.setCtId(0);
                List lTmp = 
                    CatCallTypeDAO.select((CatCallTypeDO)null, doOrder, null);
                CatCallTypeDO doTmp = new CatCallTypeDO();
                doTmp.setCtId(-1);
                doTmp.setCtDescription("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("comboTipoLlamadaBusqueda", (Object)lTmp);
            }
            if (request.getAttribute("comboTipoQueja1Busqueda") == null) {
                List lTmp = new ArrayList();
                CatComplaintTypeDO doTmp = new CatComplaintTypeDO();
                doTmp.setCmptId(-1);
                doTmp.setCmptDescription("");
                lTmp.add(0, doTmp);
                request.setAttribute("comboTipoQueja1Busqueda", (Object)lTmp);
            }
            if (request.getAttribute("comboTipoQueja2Busqueda") == null) {
                List lTmp = new ArrayList();
                CatComplaintType2DO doTmp = new CatComplaintType2DO();
                doTmp.setCmpt2Id(-1);
                doTmp.setCmpt2Description("");
                lTmp.add(0, doTmp);
                request.setAttribute("comboTipoQueja2Busqueda", (Object)lTmp);
            }
            if (sesion.getAttribute("quejas.prioridadBusqueda") == null) {
                List lTmp = QuejasMngr.getGenerarSegMonLlamada(null);
                String sVal1 = "";
                String sVal2 = "";
                for (int i = 0; i < lTmp.size(); i++) {
                    HashMap map = new HashMap();
                    map = (HashMap)lTmp.get(i);
                    if (map.get("NAME").equals(Constants.SEG_MON_LLAMADA1))
                        sVal1 = map.get("VALUE").toString();
                    if (map.get("NAME").equals(Constants.SEG_MON_LLAMADA2))
                        sVal2 = map.get("VALUE").toString();
                }
                if (sVal1 != null && !"".equals(sVal1) && sVal2 != null && 
                    !"".equals(sVal2)) {
                    if (isNumeric(sVal1) == true && isNumeric(sVal2) == true) {
                        if (Long.parseLong(sVal1) >= Long.parseLong(sVal2) || 
                            (Long.parseLong(sVal1) <= 0 || 
                             Long.parseLong(sVal2) <= 0)) {
                            sesion.setAttribute("quejas.prioridadBusqueda", 
                                                (Object)Constants.getSeguimientoSolicitud());
                        } else {
                            sesion.setAttribute("quejas.prioridadBusqueda", 
                                                (Object)QuejasMngr.getSeguimientoSolicitudGeneralParameters(sVal1, 
                                                                                                            sVal2));
                        }
                    } else {
                        sesion.setAttribute("quejas.prioridadBusqueda", 
                                            (Object)Constants.getSeguimientoSolicitud());
                    }

                } else {
                    sesion.setAttribute("quejas.prioridadBusqueda", 
                                        (Object)Constants.getSeguimientoSolicitud());
                }
            }
            if (sesion.getAttribute("quejas.subsistema") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("quejas.subsistema", (Object)lTmp);
            }
            if (sesion.getAttribute("quejas.sector") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("quejas.sector", (Object)lTmp);
            }
            if (sesion.getAttribute("quejas.depId") == null) {
                DepartamentosDO doOrder = new DepartamentosDO();
                doOrder.setDeptoName("");
                List lTmp = 
                    DepartamentosDAO.select((DepartamentosDO)null, doOrder, 
                                            null);
                DepartamentosDO dotmp = new DepartamentosDO();
                dotmp.setDeptoId(-1);
                dotmp.setDeptoName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("quejas.depId", (Object)lTmp);
            }
            if (sesion.getAttribute("quejas.estatus") == null) {
                sesion.setAttribute("quejas.estatus", 
                                    (Object)Constants.getEstatusSolicitud());
            }
            if (sesion.getAttribute("quejasactualizacion.estatus") == null) {
                sesion.setAttribute("quejasactualizacion.estatus", 
                                    (Object)Constants.getEstatusSolicitudAlta());
            }
            if (sesion.getAttribute("departamentos.Quejas") == null) {
                CatDepartmentsDO doOrder = new CatDepartmentsDO();
                doOrder.setDeptName("");
                CatDepartmentsDO doFilter = new CatDepartmentsDO();
                doFilter.setTargetComplaint(1);
                List lTmp = CatDepartmentsDAO.select(doFilter, doOrder, null);
                sesion.setAttribute("departamentos.Quejas", (Object)lTmp);
            }
            if (sesion.getAttribute("departamentos.QuejasFIND") == null) {
                CatDepartmentsDO doOrder = new CatDepartmentsDO();
                doOrder.setDeptName("");
                CatDepartmentsDO doFilter = new CatDepartmentsDO();
                doFilter.setTargetComplaint(1);
                List lTmp = CatDepartmentsDAO.select(doFilter, doOrder, null);
                CatDepartmentsDO doTmp = new CatDepartmentsDO();
                doTmp.setDeptId(-1);
                doTmp.setDeptName("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("departamentos.QuejasFIND", (Object)lTmp);
            }
            
            if (sesion.getAttribute("tchnName.FIND") == null) {
                List lTmp = QuejasMngr.getTecnicosName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("tchnName.FIND", (Object)lTmp);
            }
            
            if (sesion.getAttribute("createdUser.FIND") == null) {
               List lTmp = QuejasMngr.getCreatedUser();
               lTmp.add(0, new ComboBean("-1", ""));
               sesion.setAttribute("createdUser.FIND", (Object)lTmp);
            }
            
            if (sesion.getAttribute("tecnicos.EDIT") == null) {
                TecnicosVO teTmp = new TecnicosVO();
                teTmp.setName("");
                teTmp.setTchnId(-1);
                List lTmp = QuejasMngr.getTecnicos();
                lTmp.add(0, teTmp);
                sesion.setAttribute("tecnicos.EDIT", (Object)lTmp);
            }
            ////
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }


}
