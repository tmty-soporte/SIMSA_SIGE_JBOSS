package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.FeasibilitiesHeaderDO;
import com.tecmty.db.bean.NeighborhoodDO;
import com.tecmty.db.dao.FeasibilitiesHeaderDAO;
import com.tecmty.db.dao.NeighborhoodDAO;
import com.tecmty.mngr.AclaracionesMngr;
import com.tecmty.mngr.FactibilidadMngr;
import com.tecmty.struts.form.ConFoliosFactForm;
import com.tecmty.struts.form.FormBase;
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
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class ConFoliosFactAction extends ActionBase {
    private static Log log = LogFactory.getLog(ConFoliosFactAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        List regs = null;
        FormBase forma = (FormBase)form;
        ConFoliosFactForm fFolFact = (ConFoliosFactForm)forma;
        boolean paginacion = false;
        HttpSession sesion = request.getSession();
        UserSession user = (UserSession)sesion.getAttribute("session.user"); //getUser(request);
        int pgSize = user.getPageSize();
        if (pager != null) {
           // pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        
        if("findFolio".equals(forma.getAxn())) {
         try {
             regs = findFact(buildFilterForFind(fFolFact,request),null);
             paginacion=true;
         }
         catch (SCAException e) {
             throw new SCAException(e.getMessage());
         }
         sRet = "success";
        }
        
        if("self.view".equals(forma.getAxn())){
            try {
                String[] cbid = forma.getCbId();
                String sTmp = cbid[0];
                log.debug("sTmp "+sTmp);
                List lFactibilidadesHeader = new ArrayList();
                List lFactibilidades = 
                    AclaracionesMngr.getFeasibilitiesFolios(sTmp, 
                                                            lFactibilidadesHeader);
                request.setAttribute("aclara.factibilidades", 
                                     (Object)lFactibilidades);
                paginacion = false;
            } catch (SQLException e) {
                throw new SCAException(e);
            }
          paginacion = false;
          sRet = "consultaView";
        }
        
        if (paginacion) {
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            //navigate(pager, forma, sesion, request, user);
        }


        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
       /* int iRet = 0;
        try {
            iRet = 
TypePermissionsDAO.insert((TypePermissionsDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;*/
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
       /* int iRet = 0;
        try {
            iRet = TypePermissionsDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;*/
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
        /*int iRet = 0;
        try {
            iRet = 
TypePermissionsDAO.update((TypePermissionsDO)doRow, (TypePermissionsDO)doFilter, 
                          conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;*/
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        
        return null;
        /*DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)TypePermissionsDAO.select((TypePermissionsDO)doFilter, 
                                                          (TypePermissionsDO)null, 
                                                          conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;*/
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        return null;
    }
    
    private List findFact(DataObject doFilter, 
                             Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
        FeasibilitiesHeaderDAO.getSelectFoliosFact(doFilter, "FH.FOL_ID DESC");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
        /*TypePermissionsForm forma = (TypePermissionsForm)form;
        TypePermissionsDO doRow = new TypePermissionsDO();


        String sTmp = null;
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoName4e()) != null && sTmp.length() != 0)
            doRow.seTperName(sTmp);
        if ((sTmp = forma.getPermisoDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setTperDescription(sTmp);
        return doRow;*/
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        return null;
        /*TypePermissionsForm forma = (TypePermissionsForm)form;
        TypePermissionsDO doRow = new TypePermissionsDO();


        String sTmp = null;
        if ((sTmp = forma.getPermisoId4e()) != null && sTmp.length() != 0)
            doRow.setTperId(Long.parseLong(sTmp));
        if ((sTmp = forma.getPermisoName4e()) != null && sTmp.length() != 0)
            doRow.seTperName(sTmp);
        if ((sTmp = forma.getPermisoDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setTperDescription(sTmp);
        return doRow;*/
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
        /*List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            TypePermissionsDO doFilter = new TypePermissionsDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;*/
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) { 
                             
        ConFoliosFactForm forma = (ConFoliosFactForm)form;
        FeasibilitiesHeaderDO doRow = new FeasibilitiesHeaderDO();

        String sTmp = null;
 
        if ((sTmp = forma.getFolio()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getFraccionamiento()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setNbhdId(Long.parseLong(sTmp));
        if ((sTmp = forma.getConstructor()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setBldId((long)Double.parseDouble(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
       return null;
       /* String[] ids = form.getCbId();
        TypePermissionsDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new TypePermissionsDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;*/
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        return null;
        /*TypePermissionsDO doRow = new TypePermissionsDO();
        TypePermissionsForm forma = (TypePermissionsForm)form;
        doRow.setTperId(Long.parseLong(forma.getPermisoId4e()));
        return doRow;*/
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
       /* FeasibilitiesHeaderDO doRow = (FeasibilitiesHeaderDO)sourceDO;
        ConFoliosFactForm forma = (ConFoliosFactForm)form;
        forma.setPermisoId4e("" + doRow.getTperId());
        forma.setPermisoName4e(doRow.getTperName());
        forma.setPermisoDescription4e(doRow.getTperDescription());*/
    }
    
        /**Funcion encargada de cargar en sesion cada uno de los combos para cargar su informacion respectiva
         * @param sesion es el objeto mediante el cual se mantienen en sesion los combos
         * @param request
         * @param form es el objeto que contiene los datos que se van a tomar
         */
        protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                                 FormBase form) {
            super.setCombos(sesion, request, form);                         
            try {                   
            if (sesion.getAttribute("lotes.FRACCIONAMIENTOALTA") == null) {
                NeighborhoodDO doOrder = new NeighborhoodDO();
                doOrder.setNbhdName("");
                NeighborhoodDO doTmp = new NeighborhoodDO();
                List lTmp = 
                    NeighborhoodDAO.select((NeighborhoodDO)null, doOrder, 
                                           null);
                doTmp.setNbhdId(-1);
                doTmp.setNbhdName("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("lotes.FRACCIONAMIENTOALTA", (Object)lTmp);
            }
            if (sesion.getAttribute("TIPOBUILDERSALTA") == null) {
                List lTmp = FactibilidadMngr.TipoConstruccion();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("TIPOBUILDERSALTA", (Object)lTmp);
            }
            } catch (SQLException e) {
                log.error("Error al obtener los combos", e);
            }
        }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
}
