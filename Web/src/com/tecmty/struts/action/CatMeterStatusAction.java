package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatMeterStatusDO;
import com.tecmty.db.dao.CatMeterStatusDAO;
import com.tecmty.struts.form.CatMeterStatusForm;
import com.tecmty.struts.form.FormBase;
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

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatMeterStatusAction extends ActionBase {


    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {

        String sRet = "success";
        CatMeterStatusForm formas = (CatMeterStatusForm)form;
        FormBase forma = (FormBase)form;

        if ("borra".equals(forma.getAxn())) {

            try {
                deleteMany(buildRowsForDelete(formas, request), null);
                List regs = find(buildFilterForFind(forma, request), null);
                HttpSession sesion = request.getSession();
                UserSession us = (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
                sRet = "success";
                
            } catch (SCAException e) {
                if (e.getMessage().indexOf("ORA-02292") != -1) {
                    request.setAttribute("errorElimina", 
                                         "Imposible eliminar este registro esta siendo utilizado en otra tabla.");
                } else {
                    throw new SCAException(e);
                }

            }
        }
        if ("find".equals(sRet)) {
            List regs = find(buildFilterForFind(forma, request), null);
            HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }


        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatMeterStatusDAO.insert((CatMeterStatusDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatMeterStatusDAO.deleteMany(doList, conGlobal);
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
CatMeterStatusDAO.update((CatMeterStatusDO)doRow, (CatMeterStatusDO)doFilter, 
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
                    (DataObject)CatMeterStatusDAO.select((CatMeterStatusDO)doFilter, 
                                                         (CatMeterStatusDO)null, 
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
CatMeterStatusDAO.select((CatMeterStatusDO)doFilter, "mts_description", null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatMeterStatusForm forma = (CatMeterStatusForm)form;
        CatMeterStatusDO doRow = new CatMeterStatusDO();


        String sTmp = null;
        if ((sTmp = forma.getMtsId4e()) != null && sTmp.length() != 0)
            doRow.setMtsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtsDescription4e()) != null && sTmp.length() != 0)
            doRow.setMtsDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatMeterStatusForm forma = (CatMeterStatusForm)form;
        CatMeterStatusDO doRow = new CatMeterStatusDO();


        String sTmp = null;
        if ((sTmp = forma.getMtsId4e()) != null && sTmp.length() != 0)
            doRow.setMtsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtsDescription4e()) != null && sTmp.length() != 0)
            doRow.setMtsDescription(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatMeterStatusDO doFilter = new CatMeterStatusDO();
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
                                            HttpServletRequest request) { //buildfilter->buildfilterforfind
        CatMeterStatusForm forma = (CatMeterStatusForm)form;
        CatMeterStatusDO doRow = new CatMeterStatusDO();

        String sTmp = null;

        if ((sTmp = forma.getMtsId()) != null && sTmp.length() != 0)
            doRow.setMtsId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMtsDescription()) != null && sTmp.length() != 0)
            doRow.setMtsDescription(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatMeterStatusDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatMeterStatusDO();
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
        CatMeterStatusDO doRow = new CatMeterStatusDO();
        CatMeterStatusForm forma = (CatMeterStatusForm)form;
        doRow.setMtsId(Long.parseLong(forma.getMtsId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatMeterStatusDO doRow = (CatMeterStatusDO)sourceDO;
        CatMeterStatusForm forma = (CatMeterStatusForm)form;
        forma.setMtsId4e("" + doRow.getMtsId());
        forma.setMtsDescription4e(doRow.getMtsDescription());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}
