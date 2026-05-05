package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatCallTypeDO;
import com.tecmty.db.bean.CatComplaintType2DO;
import com.tecmty.db.bean.CatComplaintTypeDO;
import com.tecmty.db.dao.CatCallTypeDAO;
import com.tecmty.db.dao.CatComplaintType2DAO;
import com.tecmty.struts.form.CatComplaintType2Form;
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


public class CatComplaintType2Action extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        FormBase forma = (FormBase)form;
        CatComplaintType2Form cComplaintType2 = (CatComplaintType2Form)forma;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        
        if(forma.getAxn() == null){
            cComplaintType2.setcmpt2Description("");
            cComplaintType2.setCtId("-1");
            cComplaintType2.setCmptId("-1");
            cComplaintType2.setcmpt2Status("");
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatComplaintType2DAO.insert((CatComplaintType2DO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for (Iterator it = doList.iterator(); it.hasNext(); ) {
                CatComplaintType2DO doRow = new CatComplaintType2DO();
                CatComplaintType2DO doFilter = (CatComplaintType2DO)it.next();
                doRow.setCmpt2Status("INACTIVO");
                iRet = CatComplaintType2DAO.update(doRow, doFilter, conGlobal);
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
CatComplaintType2DAO.update((CatComplaintType2DO)doRow, (CatComplaintType2DO)doFilter, 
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
                    (DataObject)CatComplaintType2DAO.select((CatComplaintType2DO)doFilter, 
                                                            (CatComplaintType2DO)null, 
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
CatComplaintType2DAO.getCmpt2Description((CatComplaintType2DO)doFilter, 
                                         "cmpt2.ct_id , cmpt2.cmpt2_description");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatComplaintType2Form forma = (CatComplaintType2Form)form;
        CatComplaintType2DO doRow = new CatComplaintType2DO();


        String sTmp = null;
        if ((sTmp = forma.getCmpt2Id4e()) != null && sTmp.length() != 0)
            doRow.setCmpt2Id(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmptId4e()) != null && sTmp.length() != 0)
            doRow.setCmptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCtId4e()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getcmpt2Description4e()) != null && 
            sTmp.length() != 0)
            doRow.setCmpt2Description(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setCmpt2Status(sTmp);

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatComplaintType2Form forma = (CatComplaintType2Form)form;
        CatComplaintType2DO doRow = new CatComplaintType2DO();


        String sTmp = null;
        if ((sTmp = forma.getCmpt2Id4e()) != null && sTmp.length() != 0)
            doRow.setCmpt2Id(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmptId4e()) != null && sTmp.length() != 0)
            doRow.setCmptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCtId4e()) != null && sTmp.length() != 0)
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getcmpt2Description4e()) != null && 
            sTmp.length() != 0)
            doRow.setCmpt2Description(sTmp);
        if ((sTmp = forma.getStatus4e()) != null && sTmp.length() != 0)
            doRow.setCmpt2Status(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatComplaintType2DO doFilter = new CatComplaintType2DO();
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
        CatComplaintType2Form forma = (CatComplaintType2Form)form;
        CatComplaintType2DO doRow = new CatComplaintType2DO();

        String sTmp = null;

        if ((sTmp = forma.getCtId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setCtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmpt2Id()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1")) 
            doRow.setCmpt2Id(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmptId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setCmptId(Long.parseLong(sTmp));
        if ((sTmp = forma.getCmpt2Description()) != null && sTmp.length() != 0)
            doRow.setCmpt2Description(sTmp);
        if ((sTmp = forma.getcmpt2Status()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setCmpt2Status(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatComplaintType2DO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatComplaintType2DO();
            try {
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        request.setAttribute("edit.complaintType", "edit.complaintType");
        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatComplaintType2DO doRow = new CatComplaintType2DO();
        CatComplaintType2Form forma = (CatComplaintType2Form)form;
        doRow.setCmptId(Long.parseLong(forma.getCmptId4e()));
        doRow.setCtId(Long.parseLong(forma.getCtId4e()));
        doRow.setCmpt2Id(Long.parseLong(forma.getCmpt2Id4e()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatComplaintType2DO doRow = (CatComplaintType2DO)sourceDO;
        CatComplaintType2Form forma = (CatComplaintType2Form)form;
        forma.setCmptId4e("" + doRow.getCmptId());
        forma.setCtId4e("" + doRow.getCtId());
        forma.setCmpt2Id4e("" + doRow.getCmpt2Id());
        forma.setcmpt2Description4e(doRow.getCmpt2Description());
        forma.setStatus4e(doRow.getCmpt2Status());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("quejastype2.Status") == null)
            sesion.setAttribute("quejastype2.Status", (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("quejastype2.StatusEdit") == null)
            sesion.setAttribute("quejastype2.StatusEdit", (Object)Constants.getEstadosACIN());
        try {

            if (sesion.getAttribute("cmptId.EDIT") == null) {
                List l3Tmp = new ArrayList();
                CatComplaintTypeDO do3tmp = new CatComplaintTypeDO();
                do3tmp.setCmptId(-1);
                l3Tmp.add(0, do3tmp);
                sesion.setAttribute("cmptId.EDIT", (Object)l3Tmp);
            }

            if (sesion.getAttribute("ctId.EDIT") == null) {
                CatCallTypeDO doOrder = new CatCallTypeDO();
                doOrder.setCtId(0);
                CatCallTypeDO doFilter = new CatCallTypeDO();
                doFilter.setCtStatus(Constants.ACTIV);
                List l3Tmp = CatCallTypeDAO.select((CatCallTypeDO)doFilter, doOrder, null);
                sesion.setAttribute("ctId.EDIT", (Object)l3Tmp);

            }
            if (sesion.getAttribute("cmptId.FIND") == null) {
                List l3Tmp = new ArrayList();
                CatComplaintTypeDO do3tmp = new CatComplaintTypeDO();
                do3tmp.setCmptId(-1);
                l3Tmp.add(0, do3tmp);
                sesion.setAttribute("cmptId.FIND", (Object)l3Tmp);
            }

            if (sesion.getAttribute("ctId.FIND") == null) {
                CatCallTypeDO doOrder = new CatCallTypeDO();
                doOrder.setCtId(0);
                List l3Tmp = 
                    CatCallTypeDAO.select((CatCallTypeDO)null, doOrder, null);
                CatCallTypeDO do3tmp = new CatCallTypeDO();
                do3tmp.setCtId(-1);
                l3Tmp.add(0, do3tmp);
                sesion.setAttribute("ctId.FIND", (Object)l3Tmp);
            }

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

}
