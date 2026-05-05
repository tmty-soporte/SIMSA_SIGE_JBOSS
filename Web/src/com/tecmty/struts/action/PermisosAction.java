package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.bean.PermisosVO;
import com.tecmty.db.bean.PermissionsDO;
import com.tecmty.db.bean.PermissionsVO;
import com.tecmty.db.bean.RolesDO;
import com.tecmty.db.bean.ScreensDO;
import com.tecmty.db.bean.TypePermissionsDO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.dao.ModulesDAO;
import com.tecmty.db.dao.PermisosDAO;
import com.tecmty.db.dao.PermissionsDAO;
import com.tecmty.db.dao.RolesDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.PermisosForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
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

import sun.misc.BASE64Encoder;


public class PermisosAction extends ActionBase {
    private static Log log = LogFactory.getLog(UserAction.class);
    
    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException{
        String sRet = "success";
       // HttpSession sesion = request.getSession();
        //UserSession us = (UserSession)sesion.getAttribute("session.user");
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        HttpSession sesion = request.getSession();
        PermisosForm forma = (PermisosForm)form;
        
            
            
        if ("self.insert".equals(forma.getAxn())) {
            request.setAttribute("ins","0");
            sRet = "editRow";

        }
        
        if ("self.edit".equals(forma.getAxn())) {
            
            String[] sTmp = forma.getCbId();
            String cad = sTmp[0];
            PermisosVO doTmp = new PermisosVO();
            doTmp.setRolId(Long.parseLong(cad.split("_")[3]));
            PermisosVO doTmp3 = (PermisosVO)edit2(doTmp, null);
            long fun_id= getFun(Long.parseLong(cad.split("_")[1]),null);
            
            forma.setRolName4e(doTmp3.getRolName());
            forma.setRolId4e(Long.toString(doTmp3.getRolId()));
            forma.setStatus4e(doTmp3.getRolStatus());
            forma.setRolNameOld4e(doTmp3.getRolName());
            forma.setRol(cad.split("_")[3]);
            forma.setPermiso(cad.split("_")[2]);
            forma.setFuncionalidad(Long.toString(fun_id));
           // forma.setCbId4e(sTmp);
            
            /*List doTmp2 = getMod(doTmp, null);
            sesion.setAttribute("modulosEdit", (Object)doTmp2);
            PermisosVO p = (PermisosVO)doTmp2.get(0);
            p.setRolId(Long.parseLong(forma.getRolId4e()));
            List gp = getPant(p, null);
            sesion.setAttribute("pantallasEdit", (Object)gp);
            PermisosVO pr = (PermisosVO)gp.get(0);
            pr.setRolId(Long.parseLong(forma.getRolId4e()));
            List gpr = getPer(pr, null);
            sesion.setAttribute("permisosEdit", (Object)gpr);*/
            
            
            request.setAttribute("ins","1");
            sRet = "editRow";
        }
        
        if ("self.asign".equals(forma.getAxn())) {
            
            //String[] sTmp = forma.getCbId();
            //String cad = sTmp[0];
            PermisosVO doTmp = new PermisosVO();
            doTmp.setRolId(Long.parseLong(forma.getRolId()));
            PermisosVO doTmp3 = (PermisosVO)edit2(doTmp, null);
            forma.setRolName4e(doTmp3.getRolName());
            forma.setRolId4e(forma.getRolId());
            forma.setStatus4e(doTmp3.getRolStatus());
            forma.setRolNameOld4e(doTmp3.getRolName());
           // forma.setCbId4e(sTmp);
            List doTmp2 = getMod(doTmp, null);
            sesion.setAttribute("modulosEdit", (Object)doTmp2);
            PermisosVO p = (PermisosVO)doTmp2.get(0);
            p.setRolId(Long.parseLong(forma.getRolId()));
            List gp = getPant(p, null);
            sesion.setAttribute("pantallasEdit", (Object)gp);
            PermisosVO pr = (PermisosVO)gp.get(0);
            pr.setRolId(Long.parseLong(forma.getRolId()));
            List gpr = getPer(pr, null);
            sesion.setAttribute("permisosEdit", (Object)gpr);
            //do2form4edit(doTmp2, forma);
            request.setAttribute("ins","2");
            sRet = "editRow";
        }
        
        if ("valida".equals(forma.getAxn())) {
            
                Connection con = null;
                
                try
                {
                con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                              Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                              Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                
                    RolesDO voFilter = new RolesDO();
                    voFilter.setRolName(forma.getRolName4e());
                    long regs1 = find2(voFilter, null);
                    if(regs1>0) {
                        request.setAttribute("RolDuplicado",Constants.ROL_DUPLICADO); 
                        forma.setModId4e("-1");
                        forma.setScrId4e("-1");
                        forma.setTperId4e("-1");
                        forma.setRolName4e("");
                        request.setAttribute("ins","0");
                        
                    }
                    else
                    {
                    //inserta en roles
                    insert(buildRowForInsertRoles(forma, request), con);
                    long rol_Id = PermisosDAO.getRolSeq(con);
                    long fun_id= getFun(Long.parseLong(forma.getScrId4e()),null);
                    
                    List lParam= new ArrayList();
                    String INSERT_PERMISOS_SQL = 
                    "INSERT INTO PERMISSIONS (ROL_ID, TPER_ID, FUN_ID) VALUES (?, ?, ?)";
                    lParam.add(new Long(rol_Id));
                    lParam.add(new Long(forma.getTperId4e()));
                    lParam.add(new Long(fun_id));
                    
                    DataAccessObject.executeUpdate(INSERT_PERMISOS_SQL, lParam, con, new ConnectorVO());
                       
                    request.setAttribute("correcto",Constants.CORRECTO); 
                    request.setAttribute("ins","0");
                    con.commit();
                       
                    }
                    
                    sRet = "editRow";
                    try
                    {
                         RolesDO doOrder = new RolesDO();
                         doOrder.setRolName("");
                         List lTmp = 
                             RolesDAO.select((RolesDO)null, doOrder, 
                                                     null);
                         RolesDO dotmp = new RolesDO();
                         dotmp.setRolId(-1);
                         dotmp.setRolName("");
                         lTmp.add(0, dotmp);
                         sesion.setAttribute("roles", (Object)lTmp);
                     }
                         catch (SQLException e) {
                                     log.error("error al cargar los combos: " + e.getMessage());}
                    
                    List regs = find(buildFilterForFind(forma, request), null);
                    UserSession us = (UserSession)sesion.getAttribute("session.user");
                    int pgSize = us.getPageSize();
                    pager.setPager(regs);
                    pager.setPageSize(pgSize);
                    
                    //con.rollback();
                } catch (SQLException e) {
                                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                                ActionErrors aes = getErrors(request);
                                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                                saveErrors(request, aes);
                                try {
                                    
                                    if (con != null)
                                        con.rollback();
                                } catch (SQLException ex) {
                                    log.error(e.getMessage());
                                }
                            }
                            finally {
                                                try {
                                                    if (con != null)
                                                        con.close();
                                                } catch (SQLException e) {
                                                    log.error(e.getMessage());
                                                }
                                            }
                            
                 
            }
            
        if ("edita".equals(forma.getAxn())) {
            Connection con = null;
            
            try
            {
            con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
            if (!forma.getRolNameOld4e().equals(forma.getRolName4e())){
                        RolesDO voFilter = new RolesDO();
                        voFilter.setRolName(forma.getRolName4e());
                        long regs1 = find2(voFilter, null);
                        if(regs1>0) {
                            request.setAttribute("RolDuplicado",Constants.ROL_DUPLICADO); 

                            PermisosVO doTmp = new PermisosVO();
                            doTmp.setRolId(Long.parseLong(forma.getRolId4e()));
                            PermisosVO doTmp3 = (PermisosVO)edit2(doTmp, null);
                            forma.setRolName4e(doTmp3.getRolName());
                            forma.setRolId4e(Long.toString(doTmp3.getRolId()));
                            forma.setStatus4e(doTmp3.getRolStatus());
                            forma.setRolNameOld4e(doTmp3.getRolName());
                            /*List doTmp2 = getMod(doTmp, null);
                            sesion.setAttribute("modulosEdit", (Object)doTmp2);
                            PermisosVO p = (PermisosVO)doTmp2.get(0);
                            p.setRolId(Long.parseLong(forma.getRolId4e()));
                            List gp = getPant(p, null);
                            sesion.setAttribute("pantallasEdit", (Object)gp);
                            PermisosVO pr = (PermisosVO)gp.get(0);
                            pr.setRolId(Long.parseLong(forma.getRolId4e()));
                            List gpr = getPer(pr, null);
                            sesion.setAttribute("permisosEdit", (Object)gpr);
                            forma.setRolName4e(forma.getRolNameOld4e());*/
                            
                            request.setAttribute("ins","1");
                            sRet = "editRow";
                        }
                        else
                        {
                         RolesDO doFilter2 =(RolesDO)buildFilterForUpdate(forma, request);
                         RolesDO doRow = (RolesDO)buildRowForUpdateRoles(forma, request);
                         update(doRow, doFilter2,con);
                         /*PermissionsVO voFilter3 = new PermissionsVO();
                         voFilter3.setRolId((Long.parseLong(forma.getRol())));
                         voFilter3.setTperId(Long.parseLong(forma.getPermiso()));
                         voFilter3.setFunId(Long.parseLong(forma.getFuncionalidad()));
                         long regs2 = find10(voFilter3, null);
                         if(regs2>0) {
                             long rol_Id = Long.parseLong(forma.getRolId4e());
                             long fun_id= getFun(Long.parseLong(forma.getScrId4e()),null);
                            List lParam= new ArrayList();
                            String UPDATE_PERMISOS_SQL = 
                             "UPDATE PERMISSIONS SET ROL_ID=?, TPER_ID=?, FUN_ID=? WHERE ROL_ID=? AND TPER_ID=? AND FUN_ID=?";
                            lParam.add(new Long(rol_Id));
                            lParam.add(new Long(forma.getTperId4e()));
                            lParam.add(new Long(fun_id));
                             lParam.add(new Long(forma.getRol()));
                             lParam.add(new Long(forma.getPermiso()));
                             lParam.add(new Long(forma.getFuncionalidad()));
                            DataAccessObject.executeUpdate(UPDATE_PERMISOS_SQL, lParam, con, new ConnectorVO());
                         }*/
                         
                         request.setAttribute("correcto",Constants.CORRECTO); 
                         con.commit();
                         sRet = "editRow";
                        }
            }
            else {
                RolesDO doFilter2 =(RolesDO)buildFilterForUpdate(forma, request);
                RolesDO doRow = (RolesDO)buildRowForUpdateRoles(forma, request);
                update(doRow, doFilter2,con);
               /* PermissionsVO voFilter = new PermissionsVO();
                voFilter.setRolId((Long.parseLong(forma.getRol())));
                voFilter.setTperId(Long.parseLong(forma.getPermiso()));
                voFilter.setFunId(Long.parseLong(forma.getFuncionalidad()));
                long regs1 = find10(voFilter, null);
                if(regs1>0) {
                    long rol_Id = Long.parseLong(forma.getRolId4e());
                    long fun_id= getFun(Long.parseLong(forma.getScrId4e()),null);
                   List lParam= new ArrayList();
                   String UPDATE_PERMISOS_SQL = 
                   "UPDATE PERMISSIONS SET ROL_ID=?, TPER_ID=?, FUN_ID=? WHERE ROL_ID=? AND TPER_ID=? AND FUN_ID=?";
                   lParam.add(new Long(rol_Id));
                   lParam.add(new Long(forma.getTperId4e()));
                   lParam.add(new Long(fun_id));
                    lParam.add(new Long(forma.getRol()));
                    lParam.add(new Long(forma.getPermiso()));
                    lParam.add(new Long(forma.getFuncionalidad()));
                   DataAccessObject.executeUpdate(UPDATE_PERMISOS_SQL, lParam, con, new ConnectorVO());
                }*/
            
                request.setAttribute("correcto",Constants.CORRECTO); 
                 con.commit();
                sRet = "editRow";
                
            }
                try
                {
                     RolesDO doOrder = new RolesDO();
                     doOrder.setRolName("");
                     List lTmp = 
                         RolesDAO.select((RolesDO)null, doOrder, 
                                                 null);
                     RolesDO dotmp = new RolesDO();
                     dotmp.setRolId(-1);
                     dotmp.setRolName("");
                     lTmp.add(0, dotmp);
                     sesion.setAttribute("roles", (Object)lTmp);
                 }
                     catch (SQLException e) {
                                 log.error("error al cargar los combos: " + e.getMessage());}
                //con.rollback();
                List regs = find(buildFilterForFind(forma, request), null);
                UserSession us = (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                
            } catch (SQLException e) {
                                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                                ActionErrors aes = getErrors(request);
                                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                                saveErrors(request, aes);
                                try {
                                    
                                    if (con != null)
                                        con.rollback();
                                } catch (SQLException ex) {
                                    log.error(e.getMessage());
                                }
                            }
                            finally {
                                                try {
                                                    if (con != null)
                                                        con.close();
                                                } catch (SQLException e) {
                                                    log.error(e.getMessage());
                                                }
                                            }
        }
          
          
        if ("asignaPermisos".equals(forma.getAxn())) {
            Connection con = null;
            
            try
            {
            con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                
                long fun_id= getFun(Long.parseLong(forma.getScrId4e()),null);
                //long fun_id= getFun(Long.parseLong(forma.getRolId()),null);
                //Se iteran los ids de tipos de permisos seleccionados
                 for (int i = 0; i < forma.getTperIdAssign4e().length; i++) {
                        
                        //long rol_Id = Long.parseLong(forma.getRolId());
                        List lParam= new ArrayList();
                        String INSERT_PERMISOS_SQL = 
                        "INSERT INTO PERMISSIONS (ROL_ID, TPER_ID, FUN_ID) VALUES (?, ?, ?)";
                        lParam.add(new Long(forma.getRolId()));
                        lParam.add(new Long( forma.getTperIdAssign4e()[i] ));
                        lParam.add(new Long(fun_id));
                        
                        DataAccessObject.executeUpdate(INSERT_PERMISOS_SQL, lParam, con, new ConnectorVO());
                
                }        
                request.setAttribute("correcto",Constants.CORRECTO);
                con.commit();
                sRet = "editRow";
                List regs = find(buildFilterForFind(forma, request), null);
                UserSession us = (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                
            } catch (SQLException e) {
                                log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                                 ActionErrors aes = getErrors(request);
                                aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                                saveErrors(request, aes);
                                try {
                                    
                                    if (con != null)
                                        con.rollback();
                                } catch (SQLException ex) {
                                    log.error(e.getMessage());
                                }
                            }
                            finally {
                                                try {
                                                    if (con != null)
                                                        con.close();
                                                } catch (SQLException e) {
                                                    log.error(e.getMessage());
                                                }
                                            }
        }
       
        if ("eliminar".equals(forma.getAxn())) {
            String elimi=
            "delete from permissions where rol_id= ? and tper_id=? and fun_id=?";
            try
            {
                String[] sTmp = forma.getCbId();
                for(int i =0; i<forma.getCbId().length; i++ )
                {
                String cad = sTmp[i];
                long fun_id= getFun(Long.parseLong(cad.split("_")[1]),null);
                PermissionsDO doTmp = new PermissionsDO();
                doTmp.setRolId(Long.parseLong(cad.split("_")[3]));
                doTmp.setTperId(Long.parseLong(cad.split("_")[2]));
                doTmp.setFunId((fun_id));
                
                
                List regs = find3(doTmp, null);
                if(regs!= null && regs.size()>0)  {
                List lParam = new ArrayList();
                lParam.add(new Long(Long.parseLong(cad.split("_")[3])));
                lParam.add(new Long(Long.parseLong(cad.split("_")[2])));
                lParam.add(new Long(fun_id));
                DataAccessObject.executeUpdate(elimi, lParam, null, new ConnectorVO());
                    
                }
                }
           
            List regs2 =null;//find(buildFilterForFind(uForma, request), null);
          //  HttpSession sesion = request.getSession();
            UserSession us = 
                (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs2);
            pager.setPageSize(pgSize);
            
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", 
                        new ActionMessage("BD.error " + e.getMessage()));
                saveErrors(request, aes);
            }
            catch (SQLException e) {
                       log.error(e.getMessage());request.setAttribute("finalizado","Error de BD: "+e.getMessage().trim());
                       ActionErrors aes = getErrors(request);
                       aes.add("errorBD", new ActionMessage("BD.error "+e.getMessage().trim()));
                       saveErrors(request, aes);
                       
                   }
        }   
                  
        if ("buscar".equals(forma.getAxn())) { // la accion por defecto es hacer una busqueda
            List regs = find(buildFilterForFind(forma, request), null);
            forma.setRolId("");
            forma.setStatus("");
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }     
        
        
        return sRet;
    }
    
    
    
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)PermisosDAO.select((PermisosVO)doFilter, (PermisosVO)null, 
                                                conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }
    
    protected DataObject edit2(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)PermisosDAO.getBusq2((PermisosVO)doFilter).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }
    
    protected long getFun(long doFilter, 
                              Connection conGlobal) throws SCAException {
        long doRet = 0;
        try {
            doRet = 
                    PermisosDAO.getFunId(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }
    
    protected List getMod(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = PermisosDAO.getModulo((PermisosVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
        
       
    }
    
    protected List getPant(DataObject doFilter,Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = PermisosDAO.getPantalla((PermisosVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
        
       
    }
    
    protected List getPer(DataObject doFilter,Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = PermisosDAO.getPermisos((PermisosVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
        
       
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        UsersDO doRow = new UsersDO();
        try {
            String id = form.getCbId()[0];
            doRow.buildPk(id);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new SCAException("NO_ROW_SELECTED");
        }
        return doRow;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = RolesDAO.insert((RolesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForInsertPermissions(FormBase form, 
                                           HttpServletRequest request, long band) throws SCAException {
        PermisosForm forma = (PermisosForm)form;
        PermisosVO doRow = new PermisosVO();

        String sTmp = null;
            if(band==1) {
                doRow.setRolId(Long.parseLong(forma.getRolId4e()));
                doRow.setRolStatus(forma.getStatus4e());
            }
            
            if ((sTmp = forma.getRolName4e()) != null && sTmp.length() != 0)
                doRow.setRolName(sTmp);
            if ((sTmp = forma.getModId4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setModId(Long.parseLong(sTmp));
            if ((sTmp = forma.getScrId4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setScrId(Long.parseLong(sTmp));
            if ((sTmp = forma.getTperId4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setTperId(Long.parseLong(sTmp));
           

        return doRow;
    }
    
    protected DataObject buildRowForInsertRoles(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        PermisosForm forma = (PermisosForm)form;
        RolesDO doRow = new RolesDO();

        String sTmp = null;
        if ((sTmp = forma.getRolName4e()) != null && sTmp.length() != 0)
                doRow.setRolName(sTmp);
        doRow.setRolStatus("ACTIVO");
        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
                 RolesDAO.update((RolesDO)doRow, (RolesDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdateRoles(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        

        PermisosForm forma = (PermisosForm)form;
        RolesDO doRow = new RolesDO();

        String sTmp = null;
        if ((sTmp = forma.getRolName4e()) != null && sTmp.length() != 0)
                doRow.setRolName(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setRolStatus(sTmp);
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        RolesDO doRow = new RolesDO();
        PermisosForm forma = (PermisosForm)form;
        doRow.setRolId(Long.parseLong(forma.getRolId4e()));
        return doRow;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = UsersDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            UsersDO doFilter = new UsersDO();
            doFilter.buildPk(ids[i]);
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = PermisosDAO.getBusq((PermisosVO)doFilter, "GROUP BY M.MOD_ID,M.MOD_NAME, S.SCR_ID,S.SCR_TITLE, P.TPER_ID, TP.TPER_DESCRIPTION,R.ROL_ID, R.ROL_NAME, R.ROL_STATUS  ORDER BY ROL_NAME");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
        
       
    }
    
    protected long find2(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        long lRet = 0;
        try {
            lRet = RolesDAO.getValida((RolesDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected long find10(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        long lRet = 0;
        try {
            lRet = PermissionsDAO.getPer((PermissionsVO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected List find3(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = PermissionsDAO.getPermisos((PermissionsDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
   

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        PermisosForm forma = (PermisosForm)form;
        PermisosVO doRow = new PermisosVO();

        String sTmp = null;
        if ((sTmp = forma.getModId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getScrId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setScrId(Long.parseLong(sTmp));
        if ((sTmp = forma.getTperId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getRolId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setRolStatus(sTmp);
        
        return doRow;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
                if (sesion.getAttribute("roles") == null) {
                    RolesDO doOrder = new RolesDO();
                    doOrder.setRolName("");
                    List lTmp = 
                        RolesDAO.select((RolesDO)null, doOrder, 
                                                null);
                    RolesDO dotmp = new RolesDO();
                    dotmp.setRolId(-1);
                    dotmp.setRolName("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("roles", (Object)lTmp);
                }
                if (sesion.getAttribute("pantallas") == null) {
                   
                     List lTmp = new ArrayList();
                    ScreensDO dotmp = new ScreensDO();
                    dotmp.setScrId(-1);
                    dotmp.setScrTitle("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("pantallas", (Object)lTmp);
                }
                if (sesion.getAttribute("permisos") == null) {
                    
                     List lTmp = new ArrayList();
                   TypePermissionsDO dotmp = new TypePermissionsDO();
                    dotmp.setTperId(-1);
                    dotmp.setTperDescription("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("permisos", (Object)lTmp);
                }
                
                if (sesion.getAttribute("modulos") == null) {
                   
                     List lTmp = new ArrayList();
                   ModulesDO dotmp = new ModulesDO();
                    dotmp.setModId(-1);
                    dotmp.setModName("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("modulos", (Object)lTmp);
                }
            
           
            if (sesion.getAttribute("pantallasEdit") == null) {
                
                List lTmp = new ArrayList();
                ScreensDO dotmp = new ScreensDO();
                dotmp.setScrId(-1);
                dotmp.setScrTitle("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("pantallasEdit", (Object)lTmp);
            }
            if (sesion.getAttribute("permisosEdit") == null) {
                
                 List lTmp = new ArrayList();
               TypePermissionsDO dotmp = new TypePermissionsDO();
                dotmp.setTperId(-1);
                dotmp.setTperDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("permisosEdit", (Object)lTmp);
            }
            
            if (sesion.getAttribute("modulosEdit") == null) {
                ModulesDO doOrder = new ModulesDO();
                doOrder.setModName("");
                List lTmp = 
                    ModulesDAO.select((ModulesDO)null, doOrder, 
                                            null);
                 
               ModulesDO dotmp = new ModulesDO();
                dotmp.setModId(-1);
                dotmp.setModName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("modulosEdit", (Object)lTmp);
            }
            
         

            if (sesion.getAttribute("statusEdit") == null) {
                sesion.setAttribute("statusEdit", 
                                    (Object)UsersDAO.getStatus());
            }
            
            if (sesion.getAttribute("status") == null) {
                sesion.setAttribute("status", 
                                    (Object)UsersDAO.getStatus1());
            }
            
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        // con el nombre de la clase buscamos en 
        user.getPermisos(UserAction.class.getSimpleName());
        return true;
    }
    
    private static String encPwd(String passwd) throws SCAException {
    try {
        MessageDigest md = MessageDigest.getInstance("SHA");
    
            byte[] aBytes = passwd.getBytes();
            String sTmp = "";
            for (int i = 0; i < aBytes.length; i++)
                sTmp += aBytes[i] + ".";
            log.debug(sTmp);
            md.update(passwd.getBytes());
            String hash = new BASE64Encoder().encode(md.digest());
            log.debug("password encriptado: " + hash);
            return hash;
      }catch (NoSuchAlgorithmException e) {
                throw new SCAException(e);
      }
        
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    
}
