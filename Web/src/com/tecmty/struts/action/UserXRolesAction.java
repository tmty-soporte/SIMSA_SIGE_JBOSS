package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.RolesDO;
import com.tecmty.db.bean.UserXRolesDO;
import com.tecmty.db.bean.UserXRolesVO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.dao.RolesDAO;
import com.tecmty.db.dao.UserXRolesDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.UserForm;
import com.tecmty.struts.form.UserXRolesForm;
import com.tecmty.util.ComboBean;
import com.tecmty.util.Pager;

import java.io.IOException;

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


public class UserXRolesAction extends ActionBase {
    private static Log log = LogFactory.getLog(UserAction.class);
    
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
        
        FormBase forma = (FormBase)form;
        UserXRolesForm uForma = (UserXRolesForm)forma;
        
        if ("self.insert".equals(forma.getAxn())) {
            request.setAttribute("ins","0");
            sRet = "editRow";

        }
        
        if ("self.edit".equals(forma.getAxn())) {
            
            String[] sTmp = forma.getCbId();
            String cad = sTmp[0];
            UserXRolesDO doTmp = new UserXRolesDO();
            doTmp.setUserId(cad.split("_")[0]);
            doTmp.setRolId(Long.parseLong(cad.split("_")[1]));
         
            UserXRolesDO doTmp2 = (UserXRolesDO)edit(doTmp, null);
            //setinfo(uForma,sesion);
           // uForma.reset(mapping, request);
            do2form4edit(doTmp2, uForma);
            request.setAttribute("ins","1");
            sRet = "editRow";
        }
        
        if ("valida".equals(forma.getAxn())) {
            try
            {
            UserXRolesVO voFilter = new UserXRolesVO();
            voFilter.setUserId(uForma.getUser4e());
            voFilter.setRolId(Long.parseLong(uForma.getRol4e()));
            long regs = find2(voFilter, null);
            if(regs>0) {
                request.setAttribute("noInsert",Constants.ROL_ASIGNADO); 
                request.setAttribute("ins","0");
               
            }
            else {
                insert(buildRowForInsert(forma, request), null);
                List regs2 = find(buildFilterForFind(uForma, request), null);
                HttpSession sesion = request.getSession();
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs2);
                pager.setPageSize(pgSize);
                request.setAttribute("correcto",Constants.CORRECTO); 
                request.setAttribute("ins","0");
                //sRet = "success";
            }
            
           sRet = "editRow";
            
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", 
                        new ActionMessage("BD.error " + e.getMessage()));
                saveErrors(request, aes);
            }
        }
        
        if ("edita".equals(forma.getAxn())) {
            try
            {
            UserXRolesVO voFilter = new UserXRolesVO();
            voFilter.setUserId(uForma.getUserH());
            voFilter.setRolId(Long.parseLong(uForma.getRolH()));
            String u=uForma.getUserH();
            String r=uForma.getRolH();
            long regs = find2(voFilter, null);
            if(regs>0) {
                UserXRolesDAO.updateStatus(uForma.getStatus4e(),u,r,null);
                
            }
            List regs2 = find(buildFilterForFind(uForma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = 
                (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs2);
            pager.setPageSize(pgSize);
            sRet = "success";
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
        
        if ("eliminar".equals(forma.getAxn())) {
        
        
            try
            {
                String[] sTmp = forma.getCbId();
                for(int i =0; i<forma.getCbId().length; i++ )
                {
                String cad = sTmp[i];
                UserXRolesDO doTmp = new UserXRolesDO();
                doTmp.setUserId(cad.split("_")[0]);
                doTmp.setRolId(Long.parseLong(cad.split("_")[1]));
                List regs = find(doTmp, null);
                if(regs!= null && regs.size()>0)  {
                    UserXRolesDAO.updateStatus(Constants.INACTIV,cad.split("_")[0],cad.split("_")[1],null);
                    
                }
                }
           
            List regs2 = find(buildFilterForFind(uForma, request), null);
            HttpSession sesion = request.getSession();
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
        
        return sRet;
    }
    
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        UserXRolesVO doRow = (UserXRolesVO)sourceDO;
        UserXRolesForm forma = (UserXRolesForm)form;
        forma.setUser4e(doRow.getUserId());
        forma.setRol4e(Long.toString(doRow.getRolId()));
        forma.setStatus4e(doRow.getUxrStatus());
        forma.setUserH(doRow.getUserId());
        forma.setRolH(Long.toString(doRow.getRolId()));
        
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)UserXRolesDAO.select2((UserXRolesDO)doFilter, (UserXRolesDO)null, 
                                                null).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
        
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        
        return null;   
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = UserXRolesDAO.insert((UserXRolesDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        UserXRolesForm forma = (UserXRolesForm)form;
        UserXRolesDO doRow = new UserXRolesDO();

        String sTmp = null;
                
            
            if ((sTmp = forma.getUser4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setUserId(sTmp);
            if ((sTmp = forma.getRol4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setRolId(Long.parseLong(sTmp));
            if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
                doRow.setUxrStatus(sTmp);
           
        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
            UserXRolesDAO.update((UserXRolesDO)doRow, (UserXRolesDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        UserXRolesDO doRow = new UserXRolesDO();
        UserXRolesForm forma = (UserXRolesForm)form;
        doRow.setUxrStatus(forma.getStatus4e());
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        UsersDO doRow = new UsersDO();
        UserForm forma = (UserForm)form;
        doRow.setUserId(forma.getUserId4e());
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
            lRet = UserXRolesDAO.getUXR((UserXRolesDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected long find2(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        long lRet = 0;
        try {
            lRet = UserXRolesDAO.getValida((UserXRolesDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
 

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        UserXRolesForm forma = (UserXRolesForm)form;
        UserXRolesDO doRow = new UserXRolesDO();

        String sTmp = null;
        if ((sTmp = forma.getUser()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setUserId(sTmp);
        if ((sTmp = forma.getRol()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getStatus()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setUxrStatus(sTmp);
        
        return doRow;
    }
    
    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("usrXrls.users") == null) {
                UsersDO doOrder = new UsersDO();
                doOrder.setUserId("");
                List lTmp = 
                    UsersDAO.select((UsersDO)null, doOrder, 
                                            null);
                UsersDO dotmp = new UsersDO();
                dotmp.setEmployeeId(-1);
                dotmp.setUserId("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("usrXrls.users", (Object)lTmp);
            }
            if (sesion.getAttribute("usrXrls.roles") == null) {
                RolesDO doOrder = new RolesDO();
                doOrder.setRolName("");
                List lTmp = 
                   RolesDAO.select((RolesDO)null, doOrder, 
                                            null);
                RolesDO dotmp = new RolesDO();
                dotmp.setRolId(-1);
                dotmp.setRolName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("usrXrls.roles", (Object)lTmp);
            }
            
            if (sesion.getAttribute("usrXrls.status") == null) {
                List lTmp = UsersDAO.getStatus();
                lTmp.add(0,new ComboBean("-1", ""));
                sesion.setAttribute("usrXrls.status", 
                                    (Object)lTmp);
            }
           
            if (sesion.getAttribute("usrXrls.usersEdit") == null) {
                UsersDO doOrder = new UsersDO();
                doOrder.setUserId("");
                List lTmp = 
                    UsersDAO.select((UsersDO)null, doOrder, 
                                            null);
               sesion.setAttribute("usrXrls.usersEdit", (Object)lTmp);
            }
            if (sesion.getAttribute("usrXrls.rolesEdit") == null) {
                RolesDO doOrder = new RolesDO();
                doOrder.setRolName("");
                List lTmp = 
                   RolesDAO.select((RolesDO)null, doOrder, 
                                            null);
                
                sesion.setAttribute("usrXrls.rolesEdit", (Object)lTmp);
            }

            if (sesion.getAttribute("usrXrls.statusEdit") == null) {
                sesion.setAttribute("usrXrls.statusEdit", 
                                    (Object)UsersDAO.getStatus());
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
}
