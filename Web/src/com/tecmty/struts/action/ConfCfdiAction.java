package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.ConfCfdiDO;
import com.tecmty.db.bean.InvoiceSystemDO;
import com.tecmty.db.dao.ConfCfdiDAO;
import com.tecmty.struts.form.ConfCfdiForm;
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


public class ConfCfdiAction extends ActionBase {

    private static Log log = LogFactory.getLog(ConfCfdiAction.class);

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

    protected void setCombos(HttpSession sesion, HttpServletRequest request,
                             FormBase form) {
        if (sesion.getAttribute("descripciones_de_empresas") == null) {
            List lTmp = null;

            try {
                lTmp = ConfCfdiDAO.getEmpresas();
            } catch (SQLException e) {
                // TODO
            }
            InvoiceSystemDO dotmp = new InvoiceSystemDO();
            dotmp.setInsysId(-1);
            dotmp.setInsysDescription("");
            lTmp.add(0, dotmp);

            sesion.setAttribute("descripciones_de_empresas", (Object)lTmp);
        }
    }


    protected void do2form4edit(DataObject sourceDO, FormBase targetForm) {

        ConfCfdiDO doRow = (ConfCfdiDO)sourceDO;
        ConfCfdiForm forma = (ConfCfdiForm)targetForm;
        forma.setINSYS_ID4E(String.valueOf(doRow.getINSYS_ID()));
        forma.setUSER_SERVICE4E(doRow.getUSER_SERVICE());
        forma.setPASSWORD_SERVICE4E(doRow.getPASSWORD_SERVICE());
        forma.setURL_WEBSERVICE4E(doRow.getURL_WEBSERVICE());
        forma.setURI_SERVER4E(doRow.getURI_SERVER());
    }

    protected DataObject edit(DataObject doFilter,
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;
        try {
            doRet =
(DataObject)ConfCfdiDAO.select((ConfCfdiDO)doFilter, null,
                                 conGlobal).get(0);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return doRet;
    }

    protected DataObject buildRowForEdit(FormBase form,
                                         HttpServletRequest request) throws SCAException {
        ConfCfdiDO doRow = new ConfCfdiDO();
        String id = form.getCbId()[0];
        try {
            doRow.buildPk(id);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new SCAException("No hay renglon seleccionado");
        }
        return doRow;
    }

    protected int insert(DataObject doRow,
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ConfCfdiDAO.insert((ConfCfdiDO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException("Error de Insercion");
        }
        return iRet;
    }

    protected DataObject buildRowForInsert(FormBase form,
                                           HttpServletRequest request) {
        ConfCfdiForm forma = (ConfCfdiForm)form;
        ConfCfdiDO doRow = new ConfCfdiDO();

        String sTmp = null;
        if ((sTmp = forma.getINSYS_ID4E()) != null && sTmp.length() != 0)
            doRow.setINSYS_ID(Long.parseLong(sTmp));

        if ((sTmp = forma.getUSER_SERVICE4E()) != null && sTmp.length() != 0)
            doRow.setUSER_SERVICE(sTmp);
        if ((sTmp = forma.getPASSWORD_SERVICE4E()) != null &&
            sTmp.length() != 0)
            doRow.setPASSWORD_SERVICE(sTmp);
        if ((sTmp = forma.getURL_WEBSERVICE4E()) != null && sTmp.length() != 0)
            doRow.setURL_WEBSERVICE(sTmp);
        if ((sTmp = forma.getURI_SERVER4E()) != null && sTmp.length() != 0)
            doRow.setURI_SERVER(sTmp);

        return doRow;
    }

    protected int update(DataObject doRow, DataObject doFilter,
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ConfCfdiDAO.update((ConfCfdiDO)doRow, (ConfCfdiDO)doFilter, conGlobal);
        } catch (SQLException e) {
            throw new SCAException("Error de Edicion");
        }
        return iRet;
    }

    protected DataObject buildRowForUpdate(FormBase form,
                                           HttpServletRequest request) {
        ConfCfdiForm forma = (ConfCfdiForm)form;
        ConfCfdiDO doRow = new ConfCfdiDO();

        String sTmp = null;
        if ((sTmp = forma.getINSYS_ID4E()) != null && sTmp.length() != 0)
            doRow.setINSYS_ID(Long.parseLong(sTmp));

        if ((sTmp = forma.getUSER_SERVICE4E()) != null && sTmp.length() != 0)
            doRow.setUSER_SERVICE(sTmp);
        if ((sTmp = forma.getPASSWORD_SERVICE4E()) != null &&
            sTmp.length() != 0)
            doRow.setPASSWORD_SERVICE(sTmp);
        if ((sTmp = forma.getURL_WEBSERVICE4E()) != null && sTmp.length() != 0)
            doRow.setURL_WEBSERVICE(sTmp);
        if ((sTmp = forma.getURI_SERVER4E()) != null && sTmp.length() != 0)
            doRow.setURI_SERVER(sTmp);

        return doRow;
    }

    protected DataObject buildFilterForUpdate(FormBase form,
                                              HttpServletRequest request) {
        ConfCfdiDO doRow = new ConfCfdiDO();
        ConfCfdiForm forma = (ConfCfdiForm)form;
        doRow.setINSYS_ID(Long.parseLong(forma.getINSYS_ID4E()));
        return doRow;
    }

    protected int deleteMany(List doList,
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = ConfCfdiDAO.deleteMany(doList, conGlobal);
        } catch (SQLException e) {
            throw new SCAException("Error al Borrar");
        }
        return iRet;
    }

    protected List buildRowsForDelete(FormBase form,
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            ConfCfdiDO doFilter = new ConfCfdiDO();

            try {
                doFilter.buildPk(ids[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("Sin Renglon Seleccionado");
            }

            lRet.add(doFilter);
        }
        return lRet;
    }

    protected List find(DataObject doFilter,
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = ConfCfdiDAO.select((ConfCfdiDO)doFilter, null, null);
        } catch (SQLException e) {
            throw new SCAException("Error al Buscar");
        }
        return lRet;
    }

    protected DataObject buildFilterForFind(FormBase form,
                                            HttpServletRequest request) {
        ConfCfdiForm forma = (ConfCfdiForm)form;
        ConfCfdiDO doRow = new ConfCfdiDO();

        String sTmp = null;
        if ((sTmp = forma.getINSYS_ID()) != null && sTmp.length() != 0)
            doRow.setINSYS_ID(Long.parseLong(sTmp));

        if ((sTmp = forma.getUSER_SERVICE()) != null && sTmp.length() != 0)
            doRow.setUSER_SERVICE(sTmp);
        if ((sTmp = forma.getPASSWORD_SERVICE()) != null && sTmp.length() != 0)
            doRow.setPASSWORD_SERVICE(sTmp);
        if ((sTmp = forma.getURL_WEBSERVICE()) != null && sTmp.length() != 0)
            doRow.setURL_WEBSERVICE(sTmp);
        if ((sTmp = forma.getURI_SERVER()) != null && sTmp.length() != 0)
            doRow.setURI_SERVER(sTmp);

        return doRow;
    }
}
