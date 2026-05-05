package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.NeighborhoodDO;
import com.tecmty.db.dao.NeighborhoodDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.NeighborhoodForm;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;


public class NeighborhoodAction extends ActionBase {

    private static Log log = LogFactory.getLog(NeighborhoodAction.class);

    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {
        NeighborhoodDO doRow = (NeighborhoodDO)sourceDO;
        NeighborhoodForm forma = (NeighborhoodForm)targetForm;

        forma.setId4e(Long.toString(doRow.getNbhdId()));
        forma.setName4e(doRow.getNbhdName());
        forma.setTotal_area4e(Double.toString(doRow.getNbhdTotalArea()));
        forma.setRzntypeid4e(Long.toString(doRow.getRznTypeId()));
        forma.setRznid4e(Long.toString(doRow.getRznId()));
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet = 
                    (DataObject)NeighborhoodDAO.select((NeighborhoodDO)doFilter, 
                                                       (NeighborhoodDO)null, 
                                                       conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        NeighborhoodDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new NeighborhoodDO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = NeighborhoodDAO.insert((NeighborhoodDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        NeighborhoodForm forma = (NeighborhoodForm)form;
        NeighborhoodDO doRow = new NeighborhoodDO();
        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setNbhdId(Long.parseLong(sTmp));

        if ((sTmp = forma.getName4e()) != null && sTmp.length() != 0)
            doRow.setNbhdName(sTmp);

        if ((sTmp = forma.getTotal_area4e()) != null && sTmp.length() != 0)
            doRow.setNbhdTotalArea(Double.parseDouble(sTmp));

        if ((sTmp = forma.getRzntypeid4e()) != null && sTmp.length() != 0)
            doRow.setRznTypeId(Long.parseLong(sTmp));

        if ((sTmp = forma.getRznid4e()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));

        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
NeighborhoodDAO.update((NeighborhoodDO)doRow, (NeighborhoodDO)doFilter, 
                       conGlobal);
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        NeighborhoodForm forma = (NeighborhoodForm)form;
        NeighborhoodDO doRow = new NeighborhoodDO();

        String sTmp = null;
        if ((sTmp = forma.getName4e()) != null && sTmp.length() != 0)
            doRow.setNbhdName(sTmp);

        if ((sTmp = forma.getTotal_area4e()) != null && sTmp.length() != 0)
            doRow.setNbhdTotalArea(Double.parseDouble(sTmp));

        if ((sTmp = forma.getRzntypeid4e()) != null && sTmp.length() != 0)
            doRow.setRznTypeId(Long.parseLong(sTmp));

        if ((sTmp = forma.getRznid4e()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));

        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) {

        NeighborhoodForm forma = (NeighborhoodForm)form;
        NeighborhoodDO doRow = new NeighborhoodDO();
        String sTmp = null;
        if ((sTmp = forma.getId4e()) != null && sTmp.length() != 0)
            doRow.setNbhdId(Long.parseLong(sTmp));
        return doRow;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = NeighborhoodDAO.deleteMany(doList, conGlobal);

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
            NeighborhoodDO doFilter = new NeighborhoodDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }


    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            NeighborhoodDO doOrder = new NeighborhoodDO();
            doOrder.setNbhdId(0);
            lRet = 
NeighborhoodDAO.select((NeighborhoodDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        log.debug("por aqui pase");
        return lRet;
    }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        NeighborhoodForm forma = (NeighborhoodForm)form;
        NeighborhoodDO doRow = new NeighborhoodDO();

        String sTmp = null;
        if ((sTmp = forma.getId()) != null && sTmp.length() != 0)
            doRow.setNbhdId(Long.parseLong(sTmp));

        if ((sTmp = forma.getName()) != null && sTmp.length() != 0)
            doRow.setNbhdName(sTmp);

        if ((sTmp = forma.getTotal_area()) != null && sTmp.length() != 0)
            doRow.setNbhdTotalArea(Long.parseLong(sTmp));

        if ((sTmp = forma.getRzntypeid()) != null && sTmp.length() != 0)
            doRow.setRznTypeId(Long.parseLong(sTmp));

        if ((sTmp = forma.getRznid()) != null && sTmp.length() != 0)
            doRow.setRznId(Long.parseLong(sTmp));

        return doRow;
    }

    protected boolean tieneAcceso(String path, FormBase form, UserSession user, 
                                  HttpServletRequest request) {
        return true;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        if (sesion != null) {
            try {
                if (sesion.getAttribute("neighborhood.tipo") == null)
                    sesion.setAttribute("neighborhood.tipo", 
                                        (Object)NeighborhoodDAO.getTipoColonia());
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

