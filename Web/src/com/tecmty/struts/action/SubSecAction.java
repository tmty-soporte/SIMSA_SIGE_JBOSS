package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubSecDO;
import com.tecmty.db.bean.SubSecVO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.InvoiceSystemDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubSecDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.SubSecForm;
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


public class SubSecAction extends ActionBase {
    private static Log log = LogFactory.getLog(SubSecAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        HttpSession sesion = request.getSession();
        UserSession us = (UserSession)sesion.getAttribute("session.user");
        SubSecForm formas = (SubSecForm)form;
        FormBase forma1 = (FormBase)form;
        SubSecForm forma = (SubSecForm)form;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        if ("self.insert".equals(forma.getAxn())) {
            request.setAttribute("ins","0");
            sRet = "editRow";
        }       
        if ("inserta".equals(forma.getAxn())){
            List subSec = new ArrayList();
                
            Connection con = null;
            
            try
            {
                con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
                          
                SubSecVO doRow1 = new SubSecVO();
                doRow1.setSubId(Long.parseLong(forma.getSubId4e()));
                doRow1.setSecId(Long.parseLong(forma.getSecId4e()));
                List lTmp = Busq(doRow1);
                if (lTmp != null && lTmp.size() > 0) {
                    request.setAttribute("subsecexistente", Constants.SUBSISTEMA_SECTOR_EXISTENTE);
                }
                else {
                    //insertar en subsec
                    SubSecDO doRow = 
                    (SubSecDO)buildRowForInsert(forma, request);
                    insert(doRow, null);
                    con.commit();
                    request.setAttribute("correcto",Constants.CORRECTO); 
                    request.setAttribute("ins","0");
                    subSec = find(buildFilterForFind(forma, request), null);
                }
                int pgSize = us.getPageSize();
                pager.setPager(subSec);
                pager.setPageSize(pgSize);
                sRet = "success";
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
        if ("self.edit".equals(forma.getAxn())) { // edita el registro especificado
            String[] c=forma.getCbId();
            String cad = c[0];
            SubSecVO doTmp = new SubSecVO();
            doTmp.setSubId(Long.parseLong(cad.split("_")[0]));
            doTmp.setSecId(Long.parseLong(cad.split("_")[1]));
            SubSecVO doRow = (SubSecVO)edit2(doTmp, null);
            
            forma.setSubId4e(String.valueOf(doRow.getSubId()));
            forma.setSecId4e(String.valueOf(doRow.getSecId()));
            forma.setInsys4e(String.valueOf(doRow.getInsysId()));
           
            forma.setSubIdT(forma.getSubId4e());
            forma.setSecIdT(forma.getSecId4e());
            
            request.setAttribute("ins","1");
            sRet = "editRow";
        }
        if ("edita".equals(forma.getAxn())) {
            Connection con = null;
            List subSec = new ArrayList();
            try
            {
                con =  DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA,
                          Constants.PASSWORD, Constants.DATASOURCE_NAME, 
                          Constants.DATA_SOURCE_CONNECTION, Constants.DRIVER);
            
                //actualiza en roles
                SubSecDO doFilter2 =(SubSecDO)buildFilterForUpdate(forma, request);
                SubSecDO doRow = (SubSecDO)buildRowForUpdate(forma, request);
                update(doRow, doFilter2,con);
                con.commit();
                request.setAttribute("correcto",Constants.CORRECTO);
                sRet = "success";
                
                subSec = find(buildFilterForFind(forma, request), null);
                int pgSize = us.getPageSize();
                pager.setPager(subSec);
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
                    if (con != null){
                        con.close();
                    }
                } catch (SQLException e) {
                    log.error(e.getMessage());
                }
            }
        }
        if ("borra".equals(forma.getAxn())) {
            try {

                deleteMany(buildRowsForDelete(formas, request), null);
            } catch (SCAException e) {
                if (e.getMessage().indexOf("ORA-02292") != -1) {
                    request.setAttribute("errorElimina", 
                                         "Imposible elimnar el registro,se esta utilizado en otra tabla.");
                } else {
                    throw new SCAException(e);
                }

            } finally {
            }
            sRet = "find";
        }
        if ("find".equals(sRet)) {
            List regs = find(buildFilterForFind(forma, request), null);
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }

   

    protected DataObject edit2(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = (DataObject)SubSecDAO.getBusq((SubSecVO)doFilter).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }
    
    protected List Busq(DataObject doFilter) throws SCAException {
        List lRet = null;
        try {
            lRet = SubSecDAO.getBusq2(doFilter);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }
    
   

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = SubSecDAO.insert((SubSecDO)doRow, conGlobal);
        } catch (SQLException e) {
            if (e.getMessage().indexOf("ORA-01400") == -1) {
                throw new SCAException(e);
            }
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = SubSecDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = SubSecDAO.update((SubSecDO)doRow, (SubSecDO)doFilter, conGlobal);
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
                    (DataObject)SubSecDAO.select((SubSecDO)doFilter, (SubSecDO)null, 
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
            lRet = SubSecDAO.getSubSecVO(doFilter, "SUB_NAME,SEC_NAME");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        SubSecForm forma = (SubSecForm)form;
        SubSecDO doRow = new SubSecDO();
        String sTmp = null;
        if ((sTmp = forma.getSubId4e()) != null && sTmp.length() != 0)
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecId4e()) != null && sTmp.length() != 0)
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getInsys4e()) != null && sTmp.length() != 0)
            doRow.setInsysId(Long.parseLong(sTmp));
        doRow.setSxsStatus(Constants.ACTIV);
        doRow.setBillPeriod(Constants.REGISTRO_DE_LECTURAS);

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        SubSecForm forma = (SubSecForm)form;
        SubSecDO doRow = new SubSecDO();
        String sTmp = null;
        if ((sTmp = forma.getInsys4e()) != null && sTmp.length() != 0)
            doRow.setInsysId(Long.parseLong(sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            SubSecDO doFilter = new SubSecDO();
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
        SubSecForm forma = (SubSecForm)form;
        SubSecDO doRow = new SubSecDO();

        String sTmp = null;
        if ((sTmp = forma.getSubId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
            
        if ((sTmp = forma.getInsys()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setInsysId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        SubSecDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new SubSecDO();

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
        SubSecDO doRow = new SubSecDO();
        SubSecForm forma = (SubSecForm)form;
        doRow.setSubId(Long.parseLong(forma.getSubIdT()));
        doRow.setSecId(Long.parseLong(forma.getSecIdT()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        SubSecDO doRow = (SubSecDO)sourceDO;
        SubSecForm forma = (SubSecForm)form;
        forma.setSubId4e("" + doRow.getSubId());
        forma.setSecId4e("" + doRow.getSubId());

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            SubSecForm forma = (SubSecForm)form;
            String axn = forma.getAxn();
            
            if (sesion.getAttribute("subsistemaEdicion.SUBID") == null) {
                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                sesion.setAttribute("subsistemaEdicion.SUBID", lTmp);
            }

            if (sesion.getAttribute("sectoresEdicion.SECID") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = 
                    SectorsDAO.select((SectorsDO)null, doOrder, null);
                sesion.setAttribute("sectoresEdicion.SECID", lTmp);
            }
        
            if (sesion.getAttribute("subsistema.SUBID") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistema.SUBID", lTmp);
            }
            if (sesion.getAttribute("sectores.SECID") == null) {

                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = 
                    SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectores.SECID", lTmp);
            }
            
            if (sesion.getAttribute("insys") == null) {
                List lTmp = InvoiceSystemDAO.getInsys();
                sesion.setAttribute("insys", (Object)lTmp);
            }
                
            if (sesion.getAttribute("insysBusq") == null) {
                List lTmp = InvoiceSystemDAO.getInsys();
                InvoiceSystemDO dotmp = new InvoiceSystemDO();
                dotmp.setInsysId(-1);
                dotmp.setInsysDescription("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("insysBusq", (Object)lTmp);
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
