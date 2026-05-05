package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliesInfoDO;
import com.tecmty.db.dao.CatAnomaliesInfoDAO;
import com.tecmty.struts.form.CatAnomaliesInfoForm;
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

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class CatAnomaliesInfoAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatAnomaliesInfoAction.class);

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
            iRet = CatAnomaliesInfoDAO.insert((CatAnomaliesInfoDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            for(int i = 0; i < doList.size(); i++){
                CatAnomaliesInfoDO doRow = new CatAnomaliesInfoDO();
                CatAnomaliesInfoDO doFilter = new CatAnomaliesInfoDO();
                doFilter = (CatAnomaliesInfoDO)doList.get(i);
                doRow.setAnmInfoStatus(Constants.INACTIV);
                iRet = CatAnomaliesInfoDAO.update(doRow,doFilter,conGlobal);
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
CatAnomaliesInfoDAO.update((CatAnomaliesInfoDO)doRow, (CatAnomaliesInfoDO)doFilter, conGlobal);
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
                    (DataObject)CatAnomaliesInfoDAO.select((CatAnomaliesInfoDO)doFilter, (CatAnomaliesInfoDO)null, 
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
CatAnomaliesInfoDAO.getCatAnomaliesInfoVO(doFilter, "ANM_INFO_DESCRIPTION");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatAnomaliesInfoForm forma = (CatAnomaliesInfoForm)form;
        CatAnomaliesInfoDO doRow = new CatAnomaliesInfoDO();
        String sTmp = null;
        if ((sTmp = forma.getAnmInfoId4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmInfoEquiv4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoEquiv(sTmp);
        if ((sTmp = forma.getAnmInfoDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoDescription(sTmp);
        if ((sTmp = forma.getAnmInfoStatus4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoStatus(sTmp);
            
        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CatAnomaliesInfoForm forma = (CatAnomaliesInfoForm)form;
        CatAnomaliesInfoDO doRow = new CatAnomaliesInfoDO();
        String sTmp = null;
        if ((sTmp = forma.getAnmInfoId4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmInfoEquiv4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoEquiv(sTmp);
        if ((sTmp = forma.getAnmInfoDescripcion4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoDescription(sTmp);
        if ((sTmp = forma.getAnmInfoStatus4e()) != null && sTmp.length() != 0)
            doRow.setAnmInfoStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatAnomaliesInfoDO doFilter = new CatAnomaliesInfoDO();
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
        CatAnomaliesInfoForm forma = (CatAnomaliesInfoForm)form;
        CatAnomaliesInfoDO doRow = new CatAnomaliesInfoDO();

        String sTmp = null;
        if ((sTmp = forma.getAnmInfoId()) != null && sTmp.length() != 0 && !sTmp.equals("-1"))
            doRow.setAnmInfoId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmInfoEquiv()) != null && sTmp.length() != 0)
            doRow.setAnmInfoEquiv(sTmp);
        if ((sTmp = forma.getAnmInfoDescripcion()) != null && sTmp.length() != 0)
            doRow.setAnmInfoDescription(sTmp);
        if ((sTmp = forma.getAnmInfoStatus()) != null && sTmp.length() != 0 && !Constants.TODO.equals(sTmp))
            doRow.setAnmInfoStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatAnomaliesInfoDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatAnomaliesInfoDO();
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
        CatAnomaliesInfoDO doRow = new CatAnomaliesInfoDO();
        CatAnomaliesInfoForm forma = (CatAnomaliesInfoForm)form;
        doRow.setAnmInfoId(Long.parseLong(forma.getAnmInfoId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatAnomaliesInfoDO doRow = (CatAnomaliesInfoDO)sourceDO;
        CatAnomaliesInfoForm forma = (CatAnomaliesInfoForm)form;
        forma.setAnmInfoId4e("" + doRow.getAnmInfoId());
        forma.setAnmInfoEquiv4e("" + doRow.getAnmInfoEquiv());
        forma.setAnmInfoDescripcion4e(doRow.getAnmInfoDescription());
        forma.setAnmInfoStatus4e(doRow.getAnmInfoStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("catAnomaliesInfoEdicion.tipoStatus") == null) {
            sesion.setAttribute("catAnomaliesInfoEdicion.tipoStatus", (Object)Constants.getEstadosACIN());
        }
        if (sesion.getAttribute("catAnomaliesInfo.tipoStatus") == null) {
            sesion.setAttribute("catAnomaliesInfo.tipoStatus", (Object)Constants.getEstadosTACIN());
        }
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

}
