package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatReasonRejectionDO;
import com.tecmty.db.bean.CatReasonRejectionVO;
import com.tecmty.db.dao.CatReasonRejectionDAO;
import com.tecmty.struts.form.CatReasonRejectionForm;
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


public class CatReasonRejectionAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        CatReasonRejectionForm formas = (CatReasonRejectionForm)form;
        FormBase forma = (FormBase)form;

        if ("validaId".equals(forma.getAxn())) {

            try {
                insert(buildRowForInsert(formas, request), null);
                request.setAttribute("buscarReason", "OK");
                sRet="editRow";
            } catch (SCAException e) {
                if (e.getMessage().indexOf("ORA-00001") != -1) {
                    request.setAttribute("errorId", 
                                         "Este Id ya ha sido utilizado.");
                    //request.setAttribute("buscarReason", "OK");
                   sRet="editRow";
                } else {
                    throw new SCAException(e);
                }

            }
        } 
            if ("validaEditId".equals(forma.getAxn())) {

                try {
                    CatReasonRejectionDO doTmp = (CatReasonRejectionDO)buildRowForUpdate(formas,request);
                    CatReasonRejectionDO doFilter = (CatReasonRejectionDO)buildFilterForUpdate(formas,request);
                    update(doTmp, doFilter, null);
                    request.setAttribute("buscarReason", "OK");
                    sRet="editRow";
                } catch (SCAException e) {
                    if (e.getMessage().indexOf("ORA-00001") != -1) {
                        request.setAttribute("errorId", 
                                             "Este Id ya ha sido utilizado.");
                        //request.setAttribute("buscarReason", "OK");
                       sRet="editRow";
                    } else {
                        throw new SCAException(e);
                    }

                }
           
        
            
        }
       
    
                  return sRet;                             }
    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatReasonRejectionDAO.insert((CatReasonRejectionDO)doRow, conGlobal);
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
                CatReasonRejectionDO doRow = new CatReasonRejectionDO();
                CatReasonRejectionDO doFilter = (CatReasonRejectionDO)it.next();
                doRow.setRsnrStatus(Constants.INACTIV);
                iRet = CatReasonRejectionDAO.update(doRow, doFilter, null);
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
CatReasonRejectionDAO.update((CatReasonRejectionDO)doRow, (CatReasonRejectionDO)doFilter, 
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
                    (DataObject)CatReasonRejectionDAO.select((CatReasonRejectionDO)doFilter, 
                                                             (CatReasonRejectionDO)null, 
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
CatReasonRejectionDAO.getRsnrDescription((CatReasonRejectionVO)doFilter, 
                                         "CRR.RSNR_ID, CRR.RSNR_DESCRIPTION");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {

        CatReasonRejectionForm forma = (CatReasonRejectionForm)form;
        CatReasonRejectionDO doRow = new CatReasonRejectionDO();


        String sTmp = null;
        if ((sTmp = forma.getRsnrId4e()) != null && sTmp.length() != 0)
            doRow.setRsnrId(sTmp);
        if ((sTmp = forma.getRsnrDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setRsnrDescription(sTmp);
        if ((sTmp = forma.getRsnrStatus4e()) != null && sTmp.length() != 0)
            doRow.setRsnrStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        CatReasonRejectionForm forma = (CatReasonRejectionForm)form;
        CatReasonRejectionDO doRow = new CatReasonRejectionDO();


        String sTmp = null;
        if ((sTmp = forma.getRsnrId4e()) != null && sTmp.length() != 0)
            doRow.setRsnrId(sTmp);
        if ((sTmp = forma.getRsnrDescription4e()) != null && 
            sTmp.length() != 0)
            doRow.setRsnrDescription(sTmp);
        if ((sTmp = forma.getRsnrStatus4e()) != null && sTmp.length() != 0)
            doRow.setRsnrStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatReasonRejectionDO doFilter = new CatReasonRejectionDO();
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
        CatReasonRejectionForm forma = (CatReasonRejectionForm)form;
        CatReasonRejectionVO doRow = new CatReasonRejectionVO();

        String sTmp = null;

        if ((sTmp = forma.getRsnrId()) != null && sTmp.length() != 0)
            doRow.setRsnrId(sTmp);
        if ((sTmp = forma.getRsnrDescription()) != null && sTmp.length() != 0)
            doRow.setRsnrDescription(sTmp);
        if ((sTmp = forma.getRsnrStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setRsnrStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatReasonRejectionDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatReasonRejectionDO();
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
        CatReasonRejectionDO doRow = new CatReasonRejectionDO();
        CatReasonRejectionForm forma = (CatReasonRejectionForm)form;
        doRow.setRsnrId(forma.getRsnrIdAux());

        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatReasonRejectionDO doRow = (CatReasonRejectionDO)sourceDO;
        CatReasonRejectionForm forma = (CatReasonRejectionForm)form;

        forma.setRsnrId4e(doRow.getRsnrId());
        forma.setRsnrIdAux(doRow.getRsnrId());
        forma.setRsnrDescription4e(doRow.getRsnrDescription());
        forma.setRsnrStatus4e(doRow.getRsnrStatus());
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("rejectiontype.Status") == null)
            sesion.setAttribute("rejectiontype.Status", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("rejectionype.StatusEdit") == null)
            sesion.setAttribute("rejectiontype.StatusEdit", 
                                (Object)Constants.getEstadosACIN());

    }
}
