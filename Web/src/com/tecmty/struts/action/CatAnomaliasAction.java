package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatAnomaliasDO;
import com.tecmty.db.bean.ModulesDO;
import com.tecmty.db.dao.CatAnomaliasDAO;
import com.tecmty.db.dao.ModulesDAO;
import com.tecmty.struts.form.CatAnomaliasForm;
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


public class CatAnomaliasAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatAnomaliasAction.class);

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
        int iRet = 0;
        try {
            iRet = CatAnomaliasDAO.insert((CatAnomaliasDO)doRow, conGlobal);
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
                CatAnomaliasDO doRow = new CatAnomaliasDO();
                CatAnomaliasDO doFilter = (CatAnomaliasDO)it.next();
                doRow.setAnmStatus("INACTIVO");
                iRet = CatAnomaliasDAO.update(doRow, doFilter, conGlobal);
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
CatAnomaliasDAO.update((CatAnomaliasDO)doRow, (CatAnomaliasDO)doFilter, 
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
                    (DataObject)CatAnomaliasDAO.select((CatAnomaliasDO)doFilter, 
                                                       (CatAnomaliasDO)null, 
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
            CatAnomaliasDO doOrder = new CatAnomaliasDO();
            doOrder.setAnmDescription("");
            lRet = 
CatAnomaliasDAO.select((CatAnomaliasDO)doFilter, doOrder, null);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatAnomaliasForm forma = (CatAnomaliasForm)form;
        CatAnomaliasDO doRow = new CatAnomaliasDO();

        String sTmp = null;
        if ((sTmp = forma.getAnmId4e()) != null && sTmp.length() != 0)
            doRow.setAnmId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmEquiv4e()) != null && sTmp.length() != 0)
            doRow.setAnmEquiv(sTmp);
        if ((sTmp = forma.getAnmDescription4e()) != null && sTmp.length() != 0)
            doRow.setAnmDescription(sTmp);
        if ((sTmp = forma.getModulo4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmStatus4e()) != null && sTmp.length() != 0)
            doRow.setAnmStatus(sTmp);
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatAnomaliasDO doFilter = new CatAnomaliasDO();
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
        CatAnomaliasForm forma = (CatAnomaliasForm)form;
        CatAnomaliasDO doRow = new CatAnomaliasDO();

        String sTmp = null;
        if ((sTmp = forma.getAnmId4e()) != null && sTmp.length() != 0)
            doRow.setAnmId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmEquiv4e()) != null && sTmp.length() != 0)
            doRow.setAnmEquiv(sTmp);
        if ((sTmp = forma.getAnmDescription4e()) != null && sTmp.length() != 0)
            doRow.setAnmDescription(sTmp);
        if ((sTmp = forma.getModulo4e()) != null && sTmp.length() != 0)
            doRow.setModId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmStatus4e()) != null && sTmp.length() != 0)
            doRow.setAnmStatus(sTmp);
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatAnomaliasDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatAnomaliasDO();
            try {
                //String id = form.getCbId()[0];
                doRow.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
        }
        return doRow;
    }


    protected DataObject buildFilterForUpdate(FormBase form, 
                                              HttpServletRequest request) throws SCAException {
        CatAnomaliasDO doRow = new CatAnomaliasDO();
        CatAnomaliasForm forma = (CatAnomaliasForm)form;
        doRow.setAnmId(Long.parseLong(forma.getAnmId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatAnomaliasDO doRow = (CatAnomaliasDO)sourceDO;
        CatAnomaliasForm forma = (CatAnomaliasForm)form;
        forma.setAnmId4e("" + doRow.getAnmId());
        forma.setAnmEquiv4e(doRow.getAnmEquiv());
        forma.setAnmDescription4e(doRow.getAnmDescription());
        forma.setModulo4e(Long.toString(doRow.getModId()));
        forma.setAnmStatus4e(doRow.getAnmStatus());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        try {
            if (sesion.getAttribute("anomalias.tipoStatus") == null)
                sesion.setAttribute("anomalias.tipoStatus", 
                                    (Object)Constants.getEstadosTACIN());
            if (sesion.getAttribute("anomalias.tipoStatusEdit") == null)
                sesion.setAttribute("anomalias.tipoStatusEdit", 
                                    (Object)Constants.getEstadosACIN());
            if (sesion.getAttribute("anomalias.moduloEdit") == null) {
                ModulesDO doOrder = new ModulesDO();
                doOrder.setModId(-1);
                List lTmp = ModulesDAO.select((ModulesDO)null, doOrder, null);
                sesion.setAttribute("anomalias.moduloEdit", (Object)lTmp);
            }
        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }

    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatAnomaliasForm forma = (CatAnomaliasForm)form;
        CatAnomaliasDO doRow = new CatAnomaliasDO();

        String sTmp = null;
        if ((sTmp = forma.getAnmId()) != null && sTmp.length() != 0)
            doRow.setAnmId(Long.parseLong(sTmp));
        if ((sTmp = forma.getAnmEquiv()) != null && sTmp.length() != 0)
            doRow.setAnmEquiv(sTmp);
        if ((sTmp = forma.getAnmDescription()) != null && sTmp.length() != 0)
            doRow.setAnmDescription(sTmp);
        if ((sTmp = forma.getAnmStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setAnmStatus(sTmp);
        return doRow;
    }
}
