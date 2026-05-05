package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.FoliosVO;
import com.tecmty.db.dao.FoliosDAO;
import com.tecmty.struts.form.FolLookUpForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;
import java.sql.SQLException;

import java.text.ParseException;

import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class FolLookUpAction extends ActionBase {
    private static Log log = LogFactory.getLog(FolLookUpAction.class);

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
        user.getPermisos("");
        form.getAxn();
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

            lRet = FoliosDAO.getVO(doFilter, "fol_id");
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
        if (sesion.getAttribute("anomalias.tipoStatus") == null)
            sesion.setAttribute("anomalias.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("anomalias.tipoStatusEdit") == null)
            sesion.setAttribute("anomalias.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        FolLookUpForm forma = (FolLookUpForm)form;
        FoliosVO doRow = new FoliosVO();

        String sTmp = null;
        if ((sTmp = forma.getFolId()) != null && sTmp.length() != 0)
            doRow.setFolId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnId()) != null && sTmp.length() != 0)
            doRow.setClnId(Long.parseLong(sTmp));
        if ((sTmp = forma.getClnName()) != null)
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
            doRow.setClnTelCel("%" + sTmp + "%");
        if ((sTmp = forma.getClnEMail()) != null && sTmp.length() != 0)
            doRow.setClnEMail("%" + sTmp + "%");
        try {
            if ((sTmp = forma.getFecha()) != null && sTmp.length() != 0) {
                Date fdateComp = Constants.DATE_FORMAT.parse(sTmp);
                doRow.setCreatedDateTime(fdateComp);
            }
        } catch (ParseException e) {
            log.error("Error al obtener las fechas", e);
        }
        return doRow;
    }
}
