package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.catCircuitDO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.catCircuitDAO;
import com.tecmty.struts.form.catCircuitForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class catCircuitAction extends ActionBase {
    private static Log log = LogFactory.getLog(catCircuitAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        
        try {
            iRet = catCircuitDAO.insert((catCircuitDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        
        return iRet;
    }

    /*protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
       
        try {
            for(int i = 0; i < doList.size(); i++){
                catCircuitDO doRow = new catCircuitDO();
                catCircuitDO doFilter = new catCircuitDO();
                doFilter = (catCircuitDO)doList.get(i);
                doRow.setCircuitStatus(Constants.INACTIV);
                iRet = catCircuitDAO.update(doRow,doFilter,conGlobal);
            }
        } catch (SQLException e) {
            throw new SCAException(e);
        }
    
        return iRet;


    }
    */
    
    
    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                catCircuitDO doRow = new catCircuitDO();
                catCircuitDO doFilter = (catCircuitDO)it.next();
                doRow.setCircuitStatus("INACTIVO");
                iRet = catCircuitDAO.update(doRow, doFilter, conGlobal);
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
catCircuitDAO.update((catCircuitDO)doRow, (catCircuitDO)doFilter, conGlobal);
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
                    (DataObject)catCircuitDAO.select((catCircuitDO)doFilter, (catCircuitDO)null, 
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
              catCircuitDAO.getcatCircuitVO(doFilter,"CIRCUIT_DESCRIPTION");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        catCircuitForm forma = (catCircuitForm)form;
        catCircuitDO doRow = new catCircuitDO();
        String sTmp = null;
        if ((sTmp = forma.getCircInfoId4e()) != null && sTmp.length() != 0)
            doRow.setCircuitId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCircInfoEquiv4e()) != null && sTmp.length() != 0)
            doRow.setCircuitEquiv(sTmp);
        if ((sTmp = forma.getCircInfoDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setCircuitDescription(sTmp);
        if ((sTmp = forma.getCircInfoStatus4e()) != null && sTmp.length() != 0)
            doRow.setCircuitStatus(sTmp);
            
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        catCircuitForm forma = (catCircuitForm)form;
        catCircuitDO doRow = new catCircuitDO();
        String sTmp = null;
        if ((sTmp = forma.getCircInfoId4e()) != null && sTmp.length() != 0)
            doRow.setCircuitId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCircInfoEquiv4e()) != null && sTmp.length() != 0)
            doRow.setCircuitEquiv(sTmp);
        if ((sTmp = forma.getCircInfoDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setCircuitDescription(sTmp);
        if ((sTmp = forma.getCircInfoStatus4e()) != null && sTmp.length() != 0)
            doRow.setCircuitStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            catCircuitDO doFilter = new catCircuitDO();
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
        catCircuitForm forma = (catCircuitForm)form;
        catCircuitDO doRow = new catCircuitDO();

        String sTmp = null;
        if ((sTmp = forma.getCircuitId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setCircuitId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCircuitEquiv()) != null && sTmp.length() != 0)
            doRow.setCircuitEquiv(sTmp);
        if ((sTmp = forma.getCircuitDescription()) != null && sTmp.length() != 0)
            doRow.setCircuitDescription(sTmp);
        if ((sTmp = forma.getCircuitStatus()) != null && sTmp.length() != 0 && !Constants.TODO.equals(sTmp))
            doRow.setCircuitStatus(sTmp);
        
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        System.out.println("ids"+ids);
        catCircuitDO doRow = null;
        for (int i = 0; i < ids.length; i++) 
        {
            doRow = new catCircuitDO();
            log.debug("Valor de doRow :" + doRow);
            try 
            {
                //String id = form.getCbId()[0];
                doRow.buildPk(ids[0]);
            } 
            catch (ArrayIndexOutOfBoundsException e) 
            {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        catCircuitDO doRow = new catCircuitDO();
        catCircuitForm forma = (catCircuitForm)form;
       doRow.setCircuitId(Long.parseLong(forma.getCircInfoId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        catCircuitDO doRow = (catCircuitDO)sourceDO;
        catCircuitForm forma = (catCircuitForm)form;
        forma.setCircInfoId4e("" + doRow.getCircuitId());
        forma.setCircInfoEquiv4e("" + doRow.getCircuitEquiv());
        forma.setCircInfoDescripcion4e(doRow.getCircuitDescription());
        forma.setCircInfoStatus4e(doRow.getCircuitStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("CircInfoEdicion.tipoStatus") == null) {
            sesion.setAttribute("CircInfoEdicion.tipoStatus", (Object)Constants.getEstadosACIN());
        }
        if (sesion.getAttribute("catCircuitInfo.tipoStatus") == null) {
            sesion.setAttribute("catCircuitInfo.tipoStatus", (Object)Constants.getEstadosTACIN());
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

}
