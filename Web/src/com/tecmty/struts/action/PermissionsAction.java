package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.FunctionalitiesDO;
import com.tecmty.db.bean.PermissionsDO;
import com.tecmty.db.bean.PermissionsVO;
import com.tecmty.db.bean.RolesDO;
import com.tecmty.db.bean.TypePermissionsDO;
import com.tecmty.db.dao.FunctionalitiesDAO;
import com.tecmty.db.dao.PermissionsDAO;
import com.tecmty.db.dao.RolesDAO;
import com.tecmty.db.dao.TypePermissionsDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.PermissionsForm;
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


public class PermissionsAction extends ActionBase {
    private static Log log = LogFactory.getLog(PermissionsAction.class);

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
        PermissionsForm uForma = (PermissionsForm)forma;
        
        if ("self.insert".equals(forma.getAxn())) {
            sRet = "editRow";

        }
        
        if ("valida".equals(forma.getAxn())) {
            try
            {
            PermissionsVO voFilter = new PermissionsVO();
            voFilter.setFunId(Long.parseLong(uForma.getFuncId4e()));
            voFilter.setTperId(Long.parseLong(uForma.getPermisoId4e()));
            voFilter.setRolId(Long.parseLong(uForma.getRolId4e()));
                long regs = find2(voFilter, null);
            if(regs>0) {
                request.setAttribute("noInsert",Constants. PERMISO_ASIGNADO); 
                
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
        
        return sRet;
    }
    
    

    /* protected boolean tieneAcceso(List permisos) {
        permisos = null;
        return true;
    }*/

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = PermissionsDAO.insert((PermissionsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = PermissionsDAO.deleteMany(doList, conGlobal);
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
PermissionsDAO.update((PermissionsDO)doRow, (PermissionsDO)doFilter, 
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
                    (DataObject)PermissionsDAO.select((PermissionsDO)doFilter, (PermissionsDO)null, 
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
            lRet = 
PermissionsDAO.getPermisos(doFilter, "fun_Description,tper_Description,rol_Name");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
    protected long find2(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        long lRet = 0;
        try {
            lRet = PermissionsDAO.getValida((PermissionsDO)doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        PermissionsForm forma = (PermissionsForm)form;
        PermissionsDO doRow = new PermissionsDO();


        String sTmp = null;
            if ((sTmp = forma.getRolId4e()) != null && sTmp.length() != 0 && 
                !sTmp.equals("-1"))
            doRow.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setTperId(Long.parseLong(sTmp));
            if ((sTmp = forma.getFuncId4e()) != null && sTmp.length() != 0 && 
                !sTmp.equals("-1"))
            doRow.setFunId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        PermissionsForm forma = (PermissionsForm)form;
        PermissionsDO doRow = new PermissionsDO();


        String sTmp = null;
        if ((sTmp = forma.getRolId4e()) != null && sTmp.length() != 0)
            doRow.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFuncId4e()) != null && sTmp.length() != 0)
            doRow.setFunId(Long.parseLong(sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            PermissionsDO doFilter = new PermissionsDO();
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
        PermissionsForm forma = (PermissionsForm)form;
        PermissionsDO doFilter = new PermissionsDO();

        String sTmp = null;
        if ((sTmp = forma.getRolId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doFilter.setRolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1")) {
            String[] sSepara = sTmp.split(":");
            doFilter.setTperId(Long.parseLong(sSepara[0]));
        }
        if ((sTmp = forma.getFuncId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doFilter.setFunId(Long.parseLong(sTmp));
        return doFilter;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        PermissionsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new PermissionsDO();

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
        PermissionsDO doRow = new PermissionsDO();
        PermissionsForm forma = (PermissionsForm)form;
        doRow.setTperId(Long.parseLong(forma.getPermisoId4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        PermissionsDO doRow = (PermissionsDO)sourceDO;
        PermissionsForm forma = (PermissionsForm)form;
        forma.setRolId4e("" + doRow.getRolId());
        forma.setPermisoId4e("" + doRow.getTperId());
        forma.setFuncId4e("" + doRow.getFunId());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            PermissionsForm forma = (PermissionsForm)form;
           // String axn = forma.getAxn();
           // if ("popup.insert".equals(axn)) {
                if (sesion.getAttribute("Permisoins.FUNCIONID") == null) {
                    FunctionalitiesDO doOrder = new FunctionalitiesDO();
                    //doOrder.setFunDescription("");
                    List l3Tmp = 
                        FunctionalitiesDAO.select((FunctionalitiesDO)null, 
                                                  doOrder, null);
                    FunctionalitiesDO do3tmp = new FunctionalitiesDO();
                    do3tmp.setFunId(-1);
                    //do3tmp.setFunDescription("");
                    l3Tmp.add(0, do3tmp);
                    sesion.setAttribute("Permisoins.FUNCIONID", l3Tmp);
                }
                if (sesion.getAttribute("Permisoins.PERMISOID") == null) {
                    TypePermissionsDO doOrder = new TypePermissionsDO();
                    doOrder.setTperDescription("");
                    List l3Tmp = 
                        TypePermissionsDAO.select((TypePermissionsDO)null, 
                                                  doOrder, null);
                    TypePermissionsDO do3tmp = new TypePermissionsDO();
                    do3tmp.setTperId(-1);
                    do3tmp.setTperDescription("");
                    l3Tmp.add(0, do3tmp);
                    sesion.setAttribute("Permisoins.PERMISOID", l3Tmp);
                }
                if (sesion.getAttribute("Permisoins.ROLID") == null) {
                    RolesDO doOrder = new RolesDO();
                    doOrder.setRolName("");
                    List l3Tmp = RolesDAO.select((RolesDO)null, doOrder, null);
                    sesion.setAttribute("Permisoins.ROLID", l3Tmp);
                }
            //} else {
                if (sesion.getAttribute("Permiso.FUNCIONID") == null) {
                    FunctionalitiesDO doOrder = new FunctionalitiesDO();
                    //doOrder.setFunDescription("");
                    List l3Tmp = 
                        FunctionalitiesDAO.select((FunctionalitiesDO)null, 
                                                  doOrder, null);
                    FunctionalitiesDO do3tmp = new FunctionalitiesDO();
                    do3tmp.setFunId(-1);
                    //do3tmp.setFunDescription("");
                    l3Tmp.add(0, do3tmp);
                    sesion.setAttribute("Permiso.FUNCIONID", l3Tmp);
                }
                if (sesion.getAttribute("Permiso.PERMISOID") == null) {
                    TypePermissionsDO doOrder = new TypePermissionsDO();
                    doOrder.setTperDescription("");
                    List l3Tmp = 
                        TypePermissionsDAO.select((TypePermissionsDO)null, 
                                                  doOrder, null);
                    TypePermissionsDO do3tmp = new TypePermissionsDO();
                    do3tmp.setTperId(-1);
                    do3tmp.setTperDescription("");
                    l3Tmp.add(0, do3tmp);
                    sesion.setAttribute("Permiso.PERMISOID", l3Tmp);
                }
                if (sesion.getAttribute("Permiso.ROLID") == null) {
                    RolesDO doOrder = new RolesDO();
                    doOrder.setRolName("");
                    List l3Tmp = RolesDAO.select((RolesDO)null, doOrder, null);
                    RolesDO do3tmp = new RolesDO();
                    do3tmp.setRolId(-1);
                    do3tmp.setRolName("");
                    l3Tmp.add(0, do3tmp);
                    sesion.setAttribute("Permiso.ROLID", l3Tmp);
                }
            //}
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}
