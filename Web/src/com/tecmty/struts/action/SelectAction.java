package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.db.bean.CatBanksDO;
import com.tecmty.db.bean.CatComplaintType2DO;
import com.tecmty.db.bean.CatComplaintTypeDO;
import com.tecmty.db.bean.CatRangesDO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.bean.ScreensDO;
import com.tecmty.db.bean.TypePermissionsDO;
import com.tecmty.db.dao.BankDomiciliationDAO;
import com.tecmty.db.dao.CatBanksDAO;
import com.tecmty.db.dao.CatComplaintType2DAO;
import com.tecmty.db.dao.CatComplaintTypeDAO;
import com.tecmty.db.dao.CatConceptPriceDAO;
import com.tecmty.db.dao.CatConceptsDAO;
import com.tecmty.db.dao.FuncPermissionsDAO;
import com.tecmty.db.dao.HisInvoiceDAO;
import com.tecmty.db.dao.InspectionsDAO;
import com.tecmty.db.dao.LotesDAO;
import com.tecmty.db.dao.ModulesDAO;
import com.tecmty.db.dao.PermissionsDAO;
import com.tecmty.db.dao.ScreensDAO;
import com.tecmty.db.dao.TypePermissionsDAO;

import com.tecmty.struts.form.DomiciliacionForm;

import java.io.IOException;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


public class SelectAction extends Action {

    private static Log log = LogFactory.getLog(SelectAction.class);

    public ActionForward execute(ActionMapping mapping, ActionForm form, 
                                 HttpServletRequest request, 
                                 HttpServletResponse response) throws IOException, 
                                                                      ServletException,
                                                                      SQLException{
        String sRet = "success";
        try {
            String axn = request.getParameter("axn");
            HttpSession session = request.getSession();
            List lTmp = null;
            log.debug("axn: " + axn);
            String aux = "";
            
            if ("getReceptorD".equals(axn)) {
                try{
                    String bankServiceId = request.getParameter("bankId");
                    bankServiceId = bankServiceId.split("_")[0];
                    log.debug("bankServiceId " + bankServiceId);
                    
                    if(!bankServiceId.equals("") && Long.parseLong(bankServiceId) > 0){
                        lTmp = BankDomiciliationDAO.getBankReceptorReporteDomi(Long.parseLong(bankServiceId));
                        HashMap hmTmp = new HashMap();
                        hmTmp.put("BANK_ID", "0");
                        hmTmp.put("BANK_DESCRIPTION","TODOS");
                        lTmp.add(0,hmTmp);
                    }else{
                    
                         lTmp = new ArrayList();
                    }
                    log.debug("bankId " + bankServiceId);
                    request.setAttribute("getSelect.idx", "BANK_ID");
                    request.setAttribute("getSelect.dsc", "BANK_DESCRIPTION");
                    request.setAttribute("getSelect.combo", (Object)lTmp);
                    
                }catch(Exception ex){
                    log.error(ex.getMessage());
                }
            }
            
            if ("getFuncXPer".equals(axn)) {
                lTmp = 
        FuncPermissionsDAO.getPerXFunc((String)request.getParameter("funId"), 
                               "fun_Description,tper_Description");
                HashMap hmtmp = new HashMap();
                hmtmp.put("TPER_ID", "-1");
                hmtmp.put("TPER_DESCRIPTION", "");
                lTmp.add(0, hmtmp);
                request.setAttribute("getSelect.idx", "TPER_ID");
                request.setAttribute("getSelect.dsc", "TPER_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }

            //
            if ("getConceptXCongId".equals(axn)) {
                lTmp = 
CatConceptsDAO.getcongDescXGruConId((String)request.getParameter("gruposConceptosId"), 
                                    "con_Description");
                request.setAttribute("getSelect.idx", "CON_ID");
                request.setAttribute("getSelect.dsc", "CON_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            //
            if ("getPermissions".equals(axn)) {
                lTmp = 
PermissionsDAO.getPermissions((String)request.getParameter("funId"), 
                              "tper_Description");
                HashMap hmtmp = new HashMap();
                hmtmp.put("TPER_ID", "-1");
                hmtmp.put("TPER_DESCRIPTION", "");
                lTmp.add(0, hmtmp);
                request.setAttribute("getSelect.idx", "TPER_ID");
                request.setAttribute("getSelect.dsc", "TPER_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            if ("getRoles".equals(axn)) {
                lTmp = 
PermissionsDAO.getRoles((String)request.getParameter("tperId"), "rol_Name");
                HashMap hmtmp = new HashMap();
                hmtmp.put("ROL_ID", "-1");
                hmtmp.put("ROL_NAME", "");
                lTmp.add(0, hmtmp);
                request.setAttribute("getSelect.idx", "ROL_ID");
                request.setAttribute("getSelect.dsc", "ROL_NAME");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("getRoles2".equals(axn)) {
                lTmp = 
            PermissionsDAO.getRoles2((String)request.getParameter("funId"));
                HashMap hmtmp = new HashMap();
                hmtmp.put("ROL_ID", "-1");
                hmtmp.put("ROL_NAME", "");
                lTmp.add(0, hmtmp);
                request.setAttribute("getSelect.idx", "ROL_ID");
                request.setAttribute("getSelect.dsc", "ROL_NAME");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("getPermissions2".equals(axn)) {
                lTmp = 
            PermissionsDAO.getPermissions2((String)request.getParameter("rolId"));
                HashMap hmtmp = new HashMap();
                hmtmp.put("TPER_ID", "-1");
                hmtmp.put("TPER_DESCRIPTION", "");
                lTmp.add(0, hmtmp);
                request.setAttribute("getSelect.idx", "TPER_ID");
                request.setAttribute("getSelect.dsc", "TPER_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("getTARID".equals(axn)) {
                HttpSession sesion = request.getSession();
                lTmp = 
InspectionsDAO.getGiro((String)request.getParameter("rteInd"));
                HashMap hmtmp = 
                    new HashMap(); /* Aqui se esta utilizando un hash map para poder agregar un registro */
                hmtmp.put("RTE_IND", 
                          "-1"); /* en blanco y agregarselo a la lista que se muestra en el combo */
                hmtmp.put("IND_DESCRIPTION", "");
                lTmp.add(0, hmtmp);
                request.setAttribute("getSelect.idx", "RTE_IND");
                request.setAttribute("getSelect.dsc", "IND_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);


            }
            if ("getGIRID".equals(axn)) {
                lTmp = 
InspectionsDAO.getTarifa((String)request.getParameter("indId"), null);
                request.setAttribute("getSelect.idx", "RTE_ID");
                request.setAttribute("getSelect.dsc", "RTE_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);

            }
            if ("getGIRIDADMONACC".equals(axn)) {
                String rteId = request.getParameter("rteInd");
                rteId = rteId.split("_")[0];
                log.debug("indId " + rteId);
                lTmp = LotesDAO.getTarifa(rteId, null);
                request.setAttribute("getSelect.idx", "RTE_ID");
                request.setAttribute("getSelect.dsc", "RTE_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            if ("getCatComplaintType".equals(axn)) {
                CatComplaintTypeDO doFilter = new CatComplaintTypeDO();
                if((String)request.getParameter("ctId4e")!=null)
                    doFilter.setCtId(Long.parseLong((String)request.getParameter("ctId4e")));
                else
                    doFilter.setCtId(Long.parseLong((String)request.getParameter("ctId")));
                doFilter.setCmptStatus(Constants.ACTIV);
                CatComplaintTypeDO doOrder = new CatComplaintTypeDO();
                doOrder.setCmptId(0);
                lTmp = new ArrayList();
                for(Iterator i = CatComplaintTypeDAO.select(doFilter, doOrder,null).iterator();i.hasNext();){
                    CatComplaintTypeDO doTmp = (CatComplaintTypeDO)i.next();
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("CMPT_ID",Long.toString(doTmp.getCmptId()));
                    hmTmp.put("CMPT_DESCRIPTION",doTmp.getCmptDescription());
                    lTmp.add((Object)hmTmp);
                }
                request.setAttribute("getSelect.idx", "CMPT_ID");
                request.setAttribute("getSelect.dsc", "CMPT_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
                      
            
            if ("getCatComplaintTypeFind".equals(axn)) {
                CatComplaintTypeDO doFilter = new CatComplaintTypeDO();
                doFilter.setCtId(Long.parseLong((String)request.getParameter("ctId")));
                CatComplaintTypeDO doOrder = new CatComplaintTypeDO();
                //doOrder.setCmptId(0);
                doOrder.setCmptDescription(" ");
                lTmp = new ArrayList();
                for(Iterator i = CatComplaintTypeDAO.select(doFilter, doOrder,null).iterator();i.hasNext();){
                    CatComplaintTypeDO doTmp = (CatComplaintTypeDO)i.next();
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("CMPT_ID",Long.toString(doTmp.getCmptId()));
                    hmTmp.put("CMPT_DESCRIPTION",doTmp.getCmptDescription());
                    lTmp.add((Object)hmTmp);
                }
                HashMap hmtmp = new HashMap();
                hmtmp.put("CMPT_ID", "-1");
                hmtmp.put("CMPT_DESCRIPTION", "");
                lTmp.add(0, (Object)hmtmp);                
                request.setAttribute("getSelect.idx", "CMPT_ID");
                request.setAttribute("getSelect.dsc", "CMPT_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            if ("getCatComplaintType2".equals(axn)) {
                CatComplaintType2DO doFilter = new CatComplaintType2DO();
                doFilter.setCmpt2Status(Constants.ACTIV);
                try{
                    if((String)request.getParameter("ctId4e")!=null)
                        doFilter.setCtId(Long.parseLong((String)request.getParameter("ctId4e")));
                    else
                        doFilter.setCtId(Long.parseLong((String)request.getParameter("ctId")));
                }catch(Exception e){
                    doFilter.setCtId(-1);
                }
                try{
                    if((String)request.getParameter("ctId4e")!=null)
                        doFilter.setCmptId(Long.parseLong((String)request.getParameter("cmptId4e")));
                    else
                        doFilter.setCmptId(Long.parseLong((String)request.getParameter("cmptId")));
                }catch(Exception e){
                    doFilter.setCmptId(-1);
                }
                CatComplaintType2DO doOrder = new CatComplaintType2DO();
                //doOrder.setCmpt2Id(0);
                doOrder.setCmpt2Description(" ");
                lTmp = new ArrayList();
                for(Iterator i = CatComplaintType2DAO.select(doFilter, doOrder,null).iterator();i.hasNext();){
                    CatComplaintType2DO doTmp = (CatComplaintType2DO)i.next();
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("CMPT2_ID",Long.toString(doTmp.getCmpt2Id()));
                    hmTmp.put("CMPT2_DESCRIPTION",doTmp.getCmpt2Description());
                    lTmp.add((Object)hmTmp);
                }
                request.setAttribute("getSelect.idx", "CMPT2_ID");
                request.setAttribute("getSelect.dsc", "CMPT2_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("getCatComplaintType2Find".equals(axn)) {
                CatComplaintType2DO doFilter = new CatComplaintType2DO();
                doFilter.setCmpt2Status(Constants.ACTIV);
                try{
                    if((String)request.getParameter("ctId4e")!=null)
                        doFilter.setCtId(Long.parseLong((String)request.getParameter("ctId4e")));
                    else
                        doFilter.setCtId(Long.parseLong((String)request.getParameter("ctId")));
                }catch(Exception e){
                    doFilter.setCtId(-1);
                }
                try{
                    if((String)request.getParameter("ctId4e")!=null)
                        doFilter.setCmptId(Long.parseLong((String)request.getParameter("cmptId4e")));
                    else
                        doFilter.setCmptId(Long.parseLong((String)request.getParameter("cmptId")));
                }catch(Exception e){
                    doFilter.setCmptId(-1);
                }
                CatComplaintType2DO doOrder = new CatComplaintType2DO();
                doOrder.setCmpt2Id(0);
                lTmp = new ArrayList();
                for(Iterator i = CatComplaintType2DAO.select(doFilter, doOrder,null).iterator();i.hasNext();){
                    CatComplaintType2DO doTmp = (CatComplaintType2DO)i.next();
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("CMPT2_ID",Long.toString(doTmp.getCmpt2Id()));
                    hmTmp.put("CMPT2_DESCRIPTION",doTmp.getCmpt2Description());
                    lTmp.add((Object)hmTmp);
                }
                HashMap hmtmp = new HashMap();
                hmtmp.put("CMPT2_ID", "-1");
                hmtmp.put("CMPT2_DESCRIPTION", "");
                lTmp.add(0, (Object)hmtmp);
                request.setAttribute("getSelect.idx", "CMPT2_ID");
                request.setAttribute("getSelect.dsc", "CMPT2_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            /*
            if ("getComboRango".equals(axn)) {
                long concepto = Long.parseLong(request.getParameter("concepto").toString());
                lTmp = CatConceptPriceDAO.getRangos(concepto,Constants.ACTIV,Constants.RANGO_UNICO_CAT_RANGES);
               List lCombo = new ArrayList();
                for(Iterator i =lTmp.iterator();i.hasNext();){
                    CatRangesDO doTmp = (CatRangesDO)(CatRangesDO.buildFromDO((HashMap)i.next()));
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("RAN_ID",Long.toString(doTmp.getRanId()));
                    hmTmp.put("RAN_DESCRIPTION",doTmp.getRanDescription());
                    lCombo.add((Object)hmTmp);
                }        
                request.setAttribute("getSelect.idx", "RAN_ID");
                request.setAttribute("getSelect.dsc", "RAN_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lCombo);
               
              //  request.setAttribute("rango.inicial",(Object)lCombo);
                //sRet ="altaPrecioConcepto";
            }*/
            if ("getBankAccType".equals(axn)) {
                lTmp = BankDomiciliationDAO.TipoCuentaBancariaCB(Long.parseLong(request.getParameter("bankId")));
                request.setAttribute("getSelect.idx", "BAT_ID");
                request.setAttribute("getSelect.dsc", "BAT_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("encuentraM".equals(axn)) {
               lTmp = HisInvoiceDAO.getInvoiceMes(request.getParameter("ano"));
                HashMap hmtmp = new HashMap();
                hmtmp.put("MES", "-1");
                hmtmp.put("MESDESC", "");
                lTmp.add(0, (Object)hmtmp);            
                request.setAttribute("getSelect.idx", "MES");
                request.setAttribute("getSelect.dsc", "MESDESC");
                request.setAttribute("getSelect.combo", (Object)lTmp);
                
            }
            
            
            
             if ("getModulos".equals(axn)) {
                
                 String consulta3=
                 "SELECT DISTINCT(MOD_ID), MOD_NAME FROM\n" + 
                 "(\n" + 
                 "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                 "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                 "WHERE \n" + 
                 "S.MOD_ID = M.MOD_ID\n" + 
                 "AND F.SCR_ID = S.SCR_ID\n" + 
                 "AND F.FUN_ID = P.FUN_ID\n" + 
                 "AND TP.TPER_ID = P.TPER_ID\n" + 
                 "AND MOD_STATUS='ACTIVO'\n" + 
                 "AND P.ROL_ID=?\n" + 
                 "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                 ") ORDER BY MOD_NAME" ;
                 
                 List lParams= new ArrayList();
                 ConnectorVO connectorVO = new ConnectorVO();
                 lParams.add(new Long (request.getParameter("rolId")));
                
                 lTmp = new ArrayList();
                 for(Iterator i = ModulesDAO.select(consulta3,lParams, null,connectorVO).iterator();i.hasNext();){
                     ModulesDO doTmp = (ModulesDO)(ModulesDO.buildFromDO((HashMap)i.next()));
                     HashMap hmTmp = new HashMap();
                     hmTmp.put("MOD_ID",Long.toString(doTmp.getModId()));
                     hmTmp.put("MOD_NAME",doTmp.getModName());
                     lTmp.add((Object)hmTmp);
                 }
                 HashMap hmtmp = new HashMap();
                 hmtmp.put("MOD_ID", "-1");
                 hmtmp.put("MOD_NAME", "");
                 lTmp.add(0, (Object)hmtmp);
                 request.setAttribute("getSelect.idx", "MOD_ID");
                 request.setAttribute("getSelect.dsc", "MOD_NAME");
                 request.setAttribute("getSelect.combo", (Object)lTmp);
             }
             
             if ("getPantallas".equals(axn)) {
                
                 String consulta4=
                 "SELECT DISTINCT(SCR_ID), SCR_TITLE FROM\n" + 
                 "(\n" + 
                 "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                 "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                 "WHERE \n" + 
                 "S.MOD_ID = M.MOD_ID\n" + 
                 "AND F.SCR_ID = S.SCR_ID\n" + 
                 "AND F.FUN_ID = P.FUN_ID\n" + 
                 "AND TP.TPER_ID = P.TPER_ID\n" + 
                 "AND MOD_STATUS='ACTIVO'\n" + 
                 "AND SCR_STATUS='ACTIVO'\n" + 
                 "AND P.ROL_ID=?\n" + 
                 "AND M.MOD_ID=?\n" + 
                 "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                 ") ORDER BY SCR_TITLE" ;
                 
                 List lParams= new ArrayList();
                 ConnectorVO connectorVO = new ConnectorVO();
                 lParams.add(new Long (request.getParameter("rolId")));
                 lParams.add(new Long (request.getParameter("modId")));
                 
                 
                
                 lTmp = new ArrayList();
                 for(Iterator i = ScreensDAO.select(consulta4,lParams, null,connectorVO).iterator();i.hasNext();){
                     ScreensDO doTmp = (ScreensDO)(ScreensDO.buildFromDO((HashMap)i.next()));
                     HashMap hmTmp = new HashMap();
                     hmTmp.put("SCR_ID",Long.toString(doTmp.getScrId()));
                     hmTmp.put("SCR_TITLE",doTmp.getScrTitle());
                     lTmp.add((Object)hmTmp);
                 }
                 HashMap hmtmp = new HashMap();
                 hmtmp.put("SCR_ID", "-1");
                 hmtmp.put("SCR_TITLE", "");
                 lTmp.add(0, (Object)hmtmp);
                 request.setAttribute("getSelect.idx", "SCR_ID");
                 request.setAttribute("getSelect.dsc", "SCR_TITLE");
                 request.setAttribute("getSelect.combo", (Object)lTmp);
             }
             
             if ("getPermisos".equals(axn)) {
                
                 String consulta5=
                 "SELECT DISTINCT(TPER_ID),TPER_DESCRIPTION FROM\n" + 
                 "(\n" + 
                 "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                 "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                 "WHERE \n" + 
                 "S.MOD_ID = M.MOD_ID\n" + 
                 "AND F.SCR_ID = S.SCR_ID\n" + 
                 "AND F.FUN_ID = P.FUN_ID\n" + 
                 "AND TP.TPER_ID = P.TPER_ID\n" + 
                 "AND MOD_STATUS='ACTIVO'\n" + 
                 "AND SCR_STATUS='ACTIVO'\n" + 
                 "AND P.ROL_ID=?\n" + 
                 "AND M.MOD_ID=?\n" + 
                 "AND S.SCR_ID IN (?)\n" + 
                 "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                 ") ORDER BY TPER_DESCRIPTION";
                 
                 List lParams= new ArrayList();
                 ConnectorVO connectorVO = new ConnectorVO();
                 lParams.add(new Long (request.getParameter("rolId")));
                 lParams.add(new Long (request.getParameter("modId")));
                 lParams.add(new Long (request.getParameter("scrId")));
                 
                 lTmp = new ArrayList();
                 for(Iterator i = TypePermissionsDAO.select(consulta5,lParams, null,connectorVO).iterator();i.hasNext();){
                     TypePermissionsDO doTmp = (TypePermissionsDO)(TypePermissionsDO.buildFromDO((HashMap)i.next()));
                     HashMap hmTmp = new HashMap();
                     hmTmp.put("TPER_ID",Long.toString(doTmp.getTperId()));
                     hmTmp.put("TPER_DESCRIPTION",doTmp.getTperDescription());
                     lTmp.add((Object)hmTmp);
                 }
                 HashMap hmtmp = new HashMap();
                 hmtmp.put("TPER_ID", "-1");
                 hmtmp.put("TPER_DESCRIPTION", "");
                 lTmp.add(0, (Object)hmtmp);
                 request.setAttribute("getSelect.idx", "TPER_ID");
                 request.setAttribute("getSelect.dsc", "TPER_DESCRIPTION");
                 request.setAttribute("getSelect.combo", (Object)lTmp);
             }
             
            if ("getPantallasEdit".equals(axn)) {
               
                String consulta4=
                
                "SELECT DISTINCT(SCR_ID), mod_id,SCR_TITLE FROM\n" + 
                "(\n" + 
                "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "FROM FUNC_X_PERMISSIONS FXP, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                "WHERE \n" + 
                "S.MOD_ID = M.MOD_ID\n" + 
                "AND F.SCR_ID = S.SCR_ID\n" + 
                "AND F.FUN_ID = FXP.FUN_ID\n" + 
                "AND TP.TPER_ID = FXP.TPER_ID\n" + 
                "AND M.MOD_ID=?\n" + 
                "AND MOD_STATUS='ACTIVO'\n" + 
                "AND SCR_STATUS='ACTIVO'\n" + 
                "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "\n" + 
                ") ORDER BY SCR_TITLE";
                
                List lParams= new ArrayList();
                ConnectorVO connectorVO = new ConnectorVO();
                lParams.add(new Long (request.getParameter("modId4e")));
                
               
                lTmp = new ArrayList();
                for(Iterator i = ScreensDAO.select(consulta4,lParams, null,connectorVO).iterator();i.hasNext();){
                    ScreensDO doTmp = (ScreensDO)(ScreensDO.buildFromDO((HashMap)i.next()));
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("SCR_ID",Long.toString(doTmp.getScrId()));
                    hmTmp.put("SCR_TITLE",doTmp.getScrTitle());
                    lTmp.add((Object)hmTmp);
                }
                request.setAttribute("getSelect.idx", "SCR_ID");
                request.setAttribute("getSelect.dsc", "SCR_TITLE");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("getPermisosEdit".equals(axn)) {
               String consulta5=
                
                "\n" + 
                "SELECT DISTINCT(TPER_ID),TPER_DESCRIPTION FROM\n" + 
                "(\n" + 
                "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "FROM FUNC_X_PERMISSIONS FXP, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                "WHERE \n" + 
                "S.MOD_ID = M.MOD_ID\n" + 
                "AND F.SCR_ID = S.SCR_ID\n" + 
                "AND F.FUN_ID = FXP.FUN_ID\n" + 
                "AND TP.TPER_ID = FXP.TPER_ID\n" + 
                "AND M.MOD_ID=?\n" + 
                "AND S.SCR_ID IN (?)\n" + 
                "AND MOD_STATUS='ACTIVO'\n" + 
                "AND SCR_STATUS='ACTIVO'\n" + 
                "\n" + 
                "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                ") ORDER BY TPER_DESCRIPTION" ;
                
                List lParams= new ArrayList();
                ConnectorVO connectorVO = new ConnectorVO();
                lParams.add(new Long (request.getParameter("modId4e")));
                if(aux.equals(""))
                    lParams.add(new Long (request.getParameter("scrId4e")));
                else
                    lParams.add(new Long ( aux ));
                    
                lTmp = new ArrayList();
                for(Iterator i = TypePermissionsDAO.select(consulta5,lParams, null,connectorVO).iterator();i.hasNext();){
                    TypePermissionsDO doTmp = (TypePermissionsDO)(TypePermissionsDO.buildFromDO((HashMap)i.next()));
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("TPER_ID",Long.toString(doTmp.getTperId()));
                    hmTmp.put("TPER_DESCRIPTION",doTmp.getTperDescription());
                    lTmp.add((Object)hmTmp);
                }
                request.setAttribute("getSelect.idx", "TPER_ID");
                request.setAttribute("getSelect.dsc", "TPER_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            
            
            if ("getPantallasEditM".equals(axn)) {
               
                String consulta4=
                "SELECT DISTINCT(SCR_ID), mod_id,SCR_TITLE FROM\n" + 
                "(\n" + 
                "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "FROM FUNC_X_PERMISSIONS FXP, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                "WHERE \n" + 
                "S.MOD_ID = M.MOD_ID\n" + 
                "AND F.SCR_ID = S.SCR_ID\n" + 
                "AND F.FUN_ID = FXP.FUN_ID\n" + 
                "AND TP.TPER_ID = FXP.TPER_ID\n" + 
                "AND M.MOD_ID=?\n" + 
                "AND MOD_STATUS='ACTIVO'\n" + 
                "AND SCR_STATUS='ACTIVO'\n" + 
                "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "MINUS\n" + 
                "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                "WHERE \n" + 
                "S.MOD_ID = M.MOD_ID\n" + 
                "AND F.SCR_ID = S.SCR_ID\n" + 
                "AND F.FUN_ID = P.FUN_ID\n" + 
                "AND TP.TPER_ID = P.TPER_ID\n" + 
                "AND MOD_STATUS='ACTIVO'\n" + 
                "AND SCR_STATUS='ACTIVO'\n" + 
                "AND P.ROL_ID=?\n" + 
                "AND M.MOD_ID=?\n" + 
                "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                ")\n" +
                "ORDER BY SCR_TITLE";
                
                List lParams= new ArrayList();
                ConnectorVO connectorVO = new ConnectorVO();
                lParams.add(new Long (request.getParameter("modId4e")));
                lParams.add(new Long (request.getParameter("rolId4e")));
                lParams.add(new Long (request.getParameter("modId4e")));
                
                
               
                lTmp = new ArrayList();
                for(Iterator i = ScreensDAO.select(consulta4,lParams, null,connectorVO).iterator();i.hasNext();){
                    ScreensDO doTmp = (ScreensDO)(ScreensDO.buildFromDO((HashMap)i.next()));
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("SCR_ID",Long.toString(doTmp.getScrId()));
                    hmTmp.put("SCR_TITLE",doTmp.getScrTitle());
                    lTmp.add((Object)hmTmp);
                    if(session.getAttribute("idPantalla") == null){
                        session.setAttribute("idPantalla",String.valueOf(doTmp.getScrId()));
                    }
                }
                
                request.setAttribute("getSelect.idx", "SCR_ID");
                request.setAttribute("getSelect.dsc", "SCR_TITLE");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("getPermisosEditM".equals(axn)) {
               String consulta5=
                "SELECT DISTINCT(TPER_ID),TPER_DESCRIPTION FROM\n" + 
                "(\n" + 
                "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "FROM FUNC_X_PERMISSIONS FXP, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                "WHERE \n" + 
                "S.MOD_ID = M.MOD_ID\n" + 
                "AND F.SCR_ID = S.SCR_ID\n" + 
                "AND F.FUN_ID = FXP.FUN_ID\n" + 
                "AND TP.TPER_ID = FXP.TPER_ID\n" + 
                "AND M.MOD_ID=?\n" + 
                "AND MOD_STATUS='ACTIVO'\n" + 
                "AND SCR_STATUS='ACTIVO'\n" + 
                "AND S.SCR_ID IN (?)\n" + 
                "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, FXP.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "MINUS\n" + 
                "SELECT M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                "FROM PERMISSIONS P, MODULES M, SCREENS S, FUNCTIONALITIES F, TYPE_PERMISSIONS TP\n" + 
                "WHERE \n" + 
                "S.MOD_ID = M.MOD_ID\n" + 
                "AND F.SCR_ID = S.SCR_ID\n" + 
                "AND F.FUN_ID = P.FUN_ID\n" + 
                "AND TP.TPER_ID = P.TPER_ID\n" + 
                "AND MOD_STATUS='ACTIVO'\n" + 
                "AND SCR_STATUS='ACTIVO'\n" + 
                "AND P.ROL_ID=?\n" + 
                "AND M.MOD_ID=?\n" + 
                "AND S.SCR_ID IN (?)\n" + 
                "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION\n" + 
                ")\n" +
                "ORDER BY TPER_DESCRIPTION";
                
                String scrId = request.getParameter("scrId4e");
                if(session.getAttribute("idPantalla") != null){
                    log.debug("Valor"+session.getAttribute("idPantalla"));
                    scrId = (String)session.getAttribute("idPantalla");
                    session.removeAttribute("idPantalla");
                }
                
                List lParams= new ArrayList();
                ConnectorVO connectorVO = new ConnectorVO();
                lParams.add(new Long (request.getParameter("modId4e")));
                lParams.add(new Long ( scrId ));
                lParams.add(new Long (request.getParameter("rolId4e")));
                lParams.add(new Long (request.getParameter("modId4e")));
                lParams.add(new Long ( scrId ));
                
                
                lTmp = new ArrayList();
                for(Iterator i = TypePermissionsDAO.select(consulta5,lParams, null,connectorVO).iterator();i.hasNext();){
                    TypePermissionsDO doTmp = (TypePermissionsDO)(TypePermissionsDO.buildFromDO((HashMap)i.next()));
                    HashMap hmTmp = new HashMap();
                    hmTmp.put("TPER_ID",Long.toString(doTmp.getTperId()));
                    hmTmp.put("TPER_DESCRIPTION",doTmp.getTperDescription());
                    lTmp.add((Object)hmTmp);
                }
                request.setAttribute("getSelect.idx", "TPER_ID");
                request.setAttribute("getSelect.dsc", "TPER_DESCRIPTION");
                request.setAttribute("getSelect.combo", (Object)lTmp);
            }
            
            if ("getReceptor".equals(axn)) {
                try{
                    String bankServiceId = request.getParameter("bankIdService4e");
                    bankServiceId = bankServiceId.split("_")[0];
                    log.debug("bankServiceId " + bankServiceId);
                    
                    if(!bankServiceId.equals("")){
                        lTmp = BankDomiciliationDAO.getBankReceptor(Long.parseLong(bankServiceId));
                    }else{
                        lTmp = new ArrayList();
                    }
                    log.debug("bankId " + bankServiceId);
                    request.setAttribute("getSelect.idx", "BANK_ID");
                    request.setAttribute("getSelect.dsc", "BANK_DESCRIPTION");
                    request.setAttribute("getSelect.combo", (Object)lTmp);
                }catch(Exception ex){
                    log.error(ex.getMessage());
                }
            }
            if ("getReceptorCredit".equals(axn)) {
                try{
                    String bankServiceId = request.getParameter("bankIdService4e");
                    bankServiceId = bankServiceId.split("_")[0];
                    log.debug("bankServiceId " + bankServiceId);
                    
                    if(!bankServiceId.equals("")){
                        lTmp = BankDomiciliationDAO.getBankCreditReceptor(Long.parseLong(bankServiceId));
                    }else{
                        lTmp = new ArrayList();
                    }
                    log.debug("bankId " + bankServiceId);
                    request.setAttribute("getSelect.idx", "BANK_ID");
                    request.setAttribute("getSelect.dsc", "BANK_DESCRIPTION");
                    request.setAttribute("getSelect.combo", (Object)lTmp);
                }catch(Exception ex){
                    log.error(ex.getMessage());
                }
            }           
            
        } catch (SQLException e) {
            log.error(e.getMessage(), e);
            sRet = "errorDB";
        }
        return mapping.findForward(sRet);
    }

    
}

             