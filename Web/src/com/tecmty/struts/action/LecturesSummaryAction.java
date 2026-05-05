package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataAccessObject;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCommercialCalendarVO;
import com.tecmty.db.bean.ConnectorVO;
import com.tecmty.db.bean.LecturesSummaryDO;
import com.tecmty.db.bean.SectorsDO;
import com.tecmty.db.bean.SubsystemDO;
import com.tecmty.db.dao.LecturesSummaryDAO;
import com.tecmty.db.dao.SectorsDAO;
import com.tecmty.db.dao.SubsystemDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.LecturesSummaryForm;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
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
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class LecturesSummaryAction extends ActionBase {
    private static Log log = LogFactory.getLog(LecturesSummaryAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        List regs = null;
        HttpSession sesion = request.getSession();
        log.debug("axn " + forma.getAxn());

        if (forma.getAxn() == null) {
            sesion.removeAttribute("lecturessummarycalendario");
            sesion.setAttribute("lecturessummarycalendario", null);
        }

        if ("findSummary".equals(forma.getAxn())) {
            try {
                List lComercialCalendar = 
                    LecturesSummaryDAO.getComercialCalendarVO(buildFilterForFind(forma, 
                                                                                 request));
                if (lComercialCalendar != null) {
                    CatCommercialCalendarVO voTmp = 
                        (CatCommercialCalendarVO)lComercialCalendar.get(0);
                    sesion.setAttribute("lecturessummarycalendario", voTmp);
                } else {
                    sesion.removeAttribute("lecturessummarycalendario");
                    sesion.setAttribute("lecturessummarycalendario", null);
                }

            } catch (SQLException e) {
                throw new SCAException(e);
            }
            regs = find(buildFilterForFind(forma, request), null);
            sRet = "find";
        }
        if ("find".equals(sRet)) {

            //HttpSession sesion = request.getSession();
            UserSession us = (UserSession)sesion.getAttribute("session.user");
            int pgSize = us.getPageSize();
            pager.setPager(regs);
            pager.setPageSize(pgSize);
            sRet = "success";
        }
        return sRet;
    }

    public LecturesSummaryAction() {
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;

        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;

        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
LecturesSummaryDAO.getLectSummaryVO(doFilter, "CCAL_ID desc,SUB_ID,SEC_NAME");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {


        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {

        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();

        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        LecturesSummaryForm forma = (LecturesSummaryForm)form;
        LecturesSummaryDO doRow = new LecturesSummaryDO();

        String sTmp = null;
        if ((sTmp = forma.getSubId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSubId(Long.parseLong(sTmp));
        if ((sTmp = forma.getSecId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setSecId(Long.parseLong(sTmp));
        if ((sTmp = forma.getComercialCal()) != null && sTmp.length() != 0 && 
            !sTmp.equals(""))
            doRow.setComercialCal(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {

        return null;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {

        return null;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("subsistemaLS") == null) {

                SubsystemDO doOrder = new SubsystemDO();
                doOrder.setSubId(0);
                List lTmp = 
                    SubsystemDAO.select((SubsystemDO)null, doOrder, null);
                SubsystemDO dotmp = new SubsystemDO();
                dotmp.setSubId(-1);
                dotmp.setSubName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("subsistemaLS", (Object)lTmp);
            }
            if (sesion.getAttribute("sectoresLS") == null) {
                SectorsDO doOrder = new SectorsDO();
                doOrder.setSecId(0);
                List lTmp = SectorsDAO.select((SectorsDO)null, doOrder, null);
                SectorsDO dotmp = new SectorsDO();
                dotmp.setSecId(-1);
                dotmp.setSecName("");
                lTmp.add(0, dotmp);
                sesion.setAttribute("sectoresLS", (Object)lTmp);
            }
            if (sesion.getAttribute("comercialCalendar") == null) {

                List lTmp = new ArrayList();
                for (Iterator i = 
                     DataAccessObject.select(GET_CCAL_ID_LECT_SUM_SQL, null, 
                                             null, null, 
                                             new ConnectorVO()).iterator(); 
                     i.hasNext(); )
                    lTmp.add(LecturesSummaryDO.buildFromDO((HashMap)i.next()));

                LecturesSummaryDO doTmp = new LecturesSummaryDO();
                doTmp.setComercialCal("");
                lTmp.add(0, doTmp);
                sesion.setAttribute("comercialCalendar", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }
    private static final String GET_CCAL_ID_LECT_SUM_SQL = 
        "SELECT DISTINCT CCAL_ID FROM LECTURES_SUMMARY";
}
