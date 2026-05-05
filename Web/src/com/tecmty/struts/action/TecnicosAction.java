package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.TecnicosDO;
import com.tecmty.db.bean.TecnicosVO;
import com.tecmty.db.dao.TecnicosDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.TecnicosForm;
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
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class TecnicosAction extends ActionBase {
    private static Log log = LogFactory.getLog(TecnicosAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        TecnicosForm forma = (TecnicosForm)form;


        if ("insert.tecnicos".equals(forma.getAxn())) {
            try {
                TecnicosVO doTmp = new TecnicosVO();
                doTmp.setUserId(forma.getUserId4e());
                if (find(doTmp, null).size() == 0) {
                    insert(buildRowForInsert(forma, request), null);
                } else {
                    request.setAttribute("tecnicoRegistrado", 
                                         Constants.TECNICO_REGISTRADO);
                }

                List regs = find(buildFilterForFind(forma, request), null);
                HttpSession sesion = request.getSession();
                UserSession us = 
                    (UserSession)sesion.getAttribute("session.user");
                int pgSize = us.getPageSize();
                pager.setPager(regs);
                pager.setPageSize(pgSize);
            } catch (SCAException e) {
                log.error(e.getMessage());
                ActionErrors aes = getErrors(request);
                aes.add("errorBD", 
                        new ActionMessage("BD.error " + e.getMessage()));
                saveErrors(request, aes);
            }


        }
     
        return sRet;


    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = TecnicosDAO.insert((TecnicosDO)doRow, conGlobal);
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
                TecnicosDO doRow = new TecnicosDO();
                TecnicosDO doFilter = (TecnicosDO)it.next();
                doRow.setTchnStatus("INACTIVO");
                iRet = TecnicosDAO.update(doRow, doFilter, conGlobal);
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
TecnicosDAO.update((TecnicosDO)doRow, (TecnicosDO)doFilter, conGlobal);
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
                    (DataObject)TecnicosDAO.select((TecnicosDO)doFilter, (TecnicosDO)null, 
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
TecnicosDAO.getDescription(doFilter, "c.name,c.lastname1,c.lastname2");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        TecnicosForm forma = (TecnicosForm)form;
        TecnicosDO doRow = new TecnicosDO();

        String sTmp = null;

        if ((sTmp = forma.getUserId4e()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp);
        doRow.setTchnStatus(forma.getTchnStatus4e());


        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            TecnicosDO doFilter = new TecnicosDO();
            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            //doFilter.setClnId(Long.parseLong(ids[i])); Esta linea se omitió
            lRet.add(doFilter);
        }
        return lRet;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        TecnicosForm forma = (TecnicosForm)form;
        TecnicosDO doRow = new TecnicosDO();

        String sTmp = null;

        if ((sTmp = forma.getUserId4e()) != null && !sTmp.equals("-1"))
            doRow.setUserId(sTmp);
        if ((sTmp = forma.getTchnStatus4e()) != null && sTmp.length() != 0)
            doRow.setTchnStatus(sTmp);

        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        TecnicosDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new TecnicosDO();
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
        TecnicosDO doRow = new TecnicosDO();
        TecnicosForm forma = (TecnicosForm)form;
        doRow.setTchnId(Long.parseLong(forma.getTchnId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        TecnicosDO doRow = (TecnicosDO)sourceDO;
        TecnicosForm forma = (TecnicosForm)form;
        forma.setTchnId4e("" + doRow.getTchnId());
        forma.setUserId4e("" + doRow.getUserId());
        forma.setTchnStatus4e(doRow.getTchnStatus());

    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        if (sesion.getAttribute("Tecnicos.tipoStatus") == null)
            sesion.setAttribute("Tecnicos.tipoStatus", 
                                (Object)Constants.getEstadosTACIN());
        if (sesion.getAttribute("Tecnicos.tipoStatusEdit") == null)
            sesion.setAttribute("Tecnicos.tipoStatusEdit", 
                                (Object)Constants.getEstadosACIN());


        if (sesion.getAttribute("name.EDIT") == null) {
           List lTmp = UsersDAO.getNames();
           sesion.setAttribute("name.EDIT", (Object)lTmp);
        }

    }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) {
        TecnicosForm forma = (TecnicosForm)form;
        TecnicosVO doRow = new TecnicosVO();

        String sTmp = null;
        if ((sTmp = forma.getNombre()) != null && sTmp.length() != 0)
            doRow.setName(sTmp);
        if ((sTmp = forma.getLastName1()) != null && sTmp.length() != 0)
            doRow.setLastName1(sTmp);
        if ((sTmp = forma.getLastName2()) != null && sTmp.length() != 0)
            doRow.setLastName2(sTmp);
        if ((sTmp = forma.getTchnStatus()) != null && !sTmp.equals(" "))
            doRow.setTchnStatus(sTmp);
        return doRow;
    }


}
