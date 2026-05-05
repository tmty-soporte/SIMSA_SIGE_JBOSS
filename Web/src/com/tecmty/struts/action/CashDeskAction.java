package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CashDeskDO;
import com.tecmty.db.dao.CashDeskDAO;
import com.tecmty.struts.form.CashDeskForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.ComboBean;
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


public class CashDeskAction extends ActionBase {
    private static Log log = LogFactory.getLog(CashDeskAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, SCAException {
        CashDeskForm forma = (CashDeskForm)form;
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        
        if("validaId".equals(forma.getAxn())) {

                   try {
                       insert(buildRowForInsert(forma, request), null);
                       request.setAttribute("buscarRegistradora", "OK");
                       sRet = "editRow";
                     
                   } catch (SCAException e) {
                       if (e.getMessage().indexOf("ORA-00001") != -1) {
                           request.setAttribute("errorId","Imposible agregar. El Id de usuario ya se encuentra registrado.");
                           sRet= "editRow";
                       } else {
                           throw new SCAException(e);
                       }

                   }
        } 
        
        if("self.edit".equals(forma.getAxn())) {
            update(buildRowForUpdate(forma,request),buildFilterForUpdate(forma,request),null);
            request.setAttribute("buscarRegistradora", "OK");
            sRet = "editRow";
        }
        

        return sRet;
    }

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CashDeskDAO.insert((CashDeskDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {

        int iRet = 0;
        try {
            iRet = CashDeskDAO.deleteMany(doList, conGlobal);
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
CashDeskDAO.update((CashDeskDO)doRow, (CashDeskDO)doFilter, conGlobal);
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
                    (DataObject)CashDeskDAO.select((CashDeskDO)doFilter, (CashDeskDO)null, 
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
            lRet = CashDeskDAO.getUsuario(doFilter, "CD.CDSK_ID");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CashDeskForm forma = (CashDeskForm)form;
        CashDeskDO doRow = new CashDeskDO();

        String sTmp = null;
        if ((sTmp = forma.getCdskId4e()) != null && sTmp.length() != 0)
            doRow.setCdskId(Long.parseLong(sTmp));
        if ((sTmp = forma.getUserId4e()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp);

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CashDeskDO doFilter = new CashDeskDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        CashDeskForm forma = (CashDeskForm)form;
        CashDeskDO doRow = new CashDeskDO();

        String sTmp = null;

        if ((sTmp = forma.getUserId4e()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CashDeskDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CashDeskDO();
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
        CashDeskDO doRow = new CashDeskDO();
        CashDeskForm forma = (CashDeskForm)form;
        doRow.setCdskId(Long.parseLong(forma.getCdskId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CashDeskDO doRow = (CashDeskDO)sourceDO;
        CashDeskForm forma = (CashDeskForm)form;
        forma.setCdskId4e("" + doRow.getCdskId());
        forma.setUserId4e(doRow.getUserId());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("userId.INS") == null) {
                List lTmp = CashDeskDAO.getUsuariosName();
                lTmp.add(0, new ComboBean("-1", ""));
                sesion.setAttribute("userId.INS", lTmp);
            }
            if (sesion.getAttribute("userId.EDIT") == null) {
                List lTmp = CashDeskDAO.getUsuariosToCashDesk();
                sesion.setAttribute("userId.EDIT", lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        CashDeskForm forma = (CashDeskForm)form;
        CashDeskDO doRow = new CashDeskDO();

        String sTmp = null;
        if ((sTmp = forma.getCdskId()) != null && sTmp.length() != 0)
            doRow.setCdskId(Long.parseLong(sTmp));
        if ((sTmp = forma.getUserId()) != null && !sTmp.equals("-1"))
            doRow.setUserId(sTmp);


        return doRow;
    }
}
