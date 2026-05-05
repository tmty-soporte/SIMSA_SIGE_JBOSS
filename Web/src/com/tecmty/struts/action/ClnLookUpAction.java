package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ClientsDO;
import com.tecmty.db.dao.ClientsDAO;
import com.tecmty.struts.form.ClnLookUpForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class ClnLookUpAction extends ActionBase {
    private static Log log = LogFactory.getLog(ClnLookUpAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        form.getAxn();
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        return 0;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        return 0;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        return null;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            ClientsDO doOrder = new ClientsDO();
            doOrder.setClnId(0);
            lRet = ClientsDAO.select((ClientsDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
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
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        ClnLookUpForm forma = (ClnLookUpForm)form;
        ClientsDO doRow = new ClientsDO();

        String sTmp = null;
        if ((sTmp = forma.getClnId()) != null)
            doRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnName()) != null && sTmp.length() != 0)
            doRow.setClnName("%" + sTmp + "%");
        if ((sTmp = forma.getClnApPat()) != null && sTmp.length() != 0)
            doRow.setClnApPat("%" + sTmp + "%");
        if ((sTmp = forma.getClnApMat()) != null && sTmp.length() != 0)
            doRow.setClnApMat("%" + sTmp + "%");
        if ((sTmp = forma.getClnDirFis()) != null && sTmp.length() != 0)
            doRow.setClnDirFis("%" + sTmp + "%");
        if ((sTmp = forma.getClnRFC()) != null && sTmp.length() != 0)
            doRow.setClnRFC("%" + sTmp + "%");
        if ((sTmp = forma.getClnCURP()) != null && sTmp.length() != 0)
            doRow.setClnCURP("%" + sTmp + "%");
        if ((sTmp = forma.getClnTel()) != null && sTmp.length() != 0)
            doRow.setClnTel("%" + sTmp + "%");
        if ((sTmp = forma.getClnTel2()) != null && sTmp.length() != 0)
            doRow.setClnTel2("%" + sTmp + "%");
        if ((sTmp = forma.getClnTelCel()) != null && sTmp.length() != 0)
            doRow.setClnTelcel("%" + sTmp + "%");
        if ((sTmp = forma.getClnEMail()) != null && sTmp.length() != 0)
            doRow.setClnEMail("%" + sTmp + "%");
        return doRow;
    }
}
