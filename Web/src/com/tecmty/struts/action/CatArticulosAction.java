package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatArticlesDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.bean.CatMedidoresDO;
import com.tecmty.db.dao.CatArticlesDAO;
import com.tecmty.db.dao.CatDiameterDAO;
import com.tecmty.db.dao.CatMedidoresDAO;
import com.tecmty.struts.form.CatArticulosForm;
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


public class CatArticulosAction extends ActionBase {
    private static Log log = LogFactory.getLog(CatArticulosAction.class);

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

    protected boolean tieneAcceso(UserSession user, FormBase form) {
        user.getPermisos("");
        return true;
    }


    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CatArticlesDAO.insert((CatArticlesDO)doRow, conGlobal);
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
                CatArticlesDO doRow = new CatArticlesDO();
                CatArticlesDO doFilter = (CatArticlesDO)it.next();
                doRow.setArtStatus("INACTIVO");
                iRet = CatArticlesDAO.update(doRow, doFilter, conGlobal);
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
CatArticlesDAO.update((CatArticlesDO)doRow, (CatArticlesDO)doFilter, 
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
                    (DataObject)CatArticlesDAO.select((CatArticlesDO)doFilter, (CatArticlesDO)null, 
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
            lRet = CatArticlesDAO.getVO(doFilter, "cd.dmt_description");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        CatArticulosForm forma = (CatArticulosForm)form;
        CatArticlesDO doRow = new CatArticlesDO();

        String sTmp = null;
        doRow.setArtStatus("ACTIVO");
        if ((sTmp = forma.getArtId4e()) != null && sTmp.length() != 0)
            doRow.setArtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getMedId4e()) != null)
            doRow.setMedId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null)
            doRow.setDmtId(Long.parseLong(sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatArticlesDO doFilter = new CatArticlesDO();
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
                                           HttpServletRequest request) {
        CatArticulosForm forma = (CatArticulosForm)form;
        CatArticlesDO doRow = new CatArticlesDO();

        String sTmp = null;
        if ((sTmp = forma.getArtId4e()) != null && sTmp.length() != 0)
            doRow.setArtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getArtStatus4e()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setArtStatus(sTmp);
        if ((sTmp = forma.getMedId4e()) != null && 
            !Constants.TODO.equals(sTmp))
            doRow.setMedId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId4e()) != null && 
            !Constants.TODO.equals(sTmp))
            doRow.setDmtId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CatArticlesDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatArticlesDO();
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
        CatArticlesDO doRow = new CatArticlesDO();
        CatArticulosForm forma = (CatArticulosForm)form;
        doRow.setArtId(Long.parseLong(forma.getArtId4e()));
        return doRow;
    }

    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatArticlesDO doRow = (CatArticlesDO)sourceDO;
        CatArticulosForm forma = (CatArticulosForm)form;
        forma.setArtId4e("" + doRow.getArtId());
        forma.setArtStatus4e(doRow.getArtStatus());
        forma.setMedId4e("" + doRow.getMedId());
        forma.setDmtId4e("" + doRow.getDmtId());
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("CatArticulos.tipoStatus") == null)
            sesion.setAttribute("CatArticulos.tipoStatus", 
                                Constants.getEstadosTACIN());
        if (sesion.getAttribute("CatArticulos.tipoStatusEdit") == null)
            sesion.setAttribute("CatArticulos.tipoStatusEdit", 
                                Constants.getEstadosACIN());

        try {
            CatArticulosForm forma = (CatArticulosForm)form;
            String axn = forma.getAxn();
            if ("popup.insert".equals(axn) || "popup.edit".equals(axn)) {
                if (sesion.getAttribute("medidoresEdit.MEDID") == null) {
                    CatMedidoresDO doOrder = new CatMedidoresDO();
                    doOrder.setMedDescription("");
                    List lTmp = 
                        CatMedidoresDAO.select((CatMedidoresDO)null, doOrder, 
                                               null);
                    sesion.setAttribute("medidoresEdit.MEDID", lTmp);
                }
                if (sesion.getAttribute("CatArticulos.medidoresEdit") == 
                    null) {
                    sesion.setAttribute("CatArticulos.medidoresEdit", 
                                        Constants.getEstadosACIN());
                }
                if (sesion.getAttribute("diametrosEdit.DMTID") == null) {
                    CatDiameterDO doOrder = new CatDiameterDO();
                    doOrder.setDmtValue(0);
                    List lTmp = 
                        CatDiameterDAO.select((CatDiameterDO)null, doOrder, 
                                              null);
                    sesion.setAttribute("diametrosEdit.DMTID", lTmp);
                }
                if (sesion.getAttribute("CatArticulos.diametrosEdit") == 
                    null) {
                    sesion.setAttribute("CatArticulos.diametrosEdit", 
                                        Constants.getEstadosACIN());
                }
            }

            else {
                if (sesion.getAttribute("medidores.MEDID") == null) {
                    CatMedidoresDO doOrder = new CatMedidoresDO();
                    doOrder.setMedDescription("");
                    List lTmp = 
                        CatMedidoresDAO.select((CatMedidoresDO)null, doOrder, 
                                               null);
                    CatMedidoresDO dotmp = new CatMedidoresDO();
                    dotmp.setMedId(-1);
                    dotmp.setMedDescription("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("medidores.MEDID", lTmp);
                }
                if (sesion.getAttribute("CatArticulos.medidores") == null) {
                    sesion.setAttribute("CatArticulos.medidores", 
                                        Constants.getEstadosTACIN());
                }
                if (sesion.getAttribute("diametros.DMTID") == null) {
                    CatDiameterDO doOrder = new CatDiameterDO();
                    doOrder.setDmtValue(0);
                    List lTmp = 
                        CatDiameterDAO.select((CatDiameterDO)null, doOrder, 
                                              null);
                    CatDiameterDO dotmp = new CatDiameterDO();
                    dotmp.setDmtId(-1);
                    dotmp.setDmtDescription("");
                    lTmp.add(0, dotmp);
                    sesion.setAttribute("diametros.DMTID", lTmp);
                }
                if (sesion.getAttribute("CatArticulos.diametros") == null) {
                    sesion.setAttribute("CatArticulos.diametros", 
                                        Constants.getEstadosTACIN());
                }

            }

        } catch (SQLException e) {
            log.error("Error al obtener los combos", e);
        }
    }


    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        CatArticulosForm forma = (CatArticulosForm)form;
        CatArticlesDO doRow = new CatArticlesDO();

        String sTmp = null;
        if ((sTmp = forma.getArtStatus()) != null && sTmp.length() != 0 && 
            !Constants.TODO.equals(sTmp))
            doRow.setArtStatus(sTmp);
        if ((sTmp = forma.getMedId()) != null)
            doRow.setMedId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId()) != null)
            doRow.setDmtId(Long.parseLong(sTmp));
        return doRow;
    }
}
