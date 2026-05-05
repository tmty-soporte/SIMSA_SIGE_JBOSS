package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CancelContractPriceDO;
import com.tecmty.db.bean.CancelContractPriceVO;
import com.tecmty.db.bean.CatConceptsDO;
import com.tecmty.db.bean.CatDiameterDO;
import com.tecmty.db.dao.CancelContractPriceDAO;
import com.tecmty.struts.form.FormBase;
import com.tecmty.struts.form.PrecioCancelacionContratoForm;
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


public class PrecioCancelacionContratoAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        PrecioCancelacionContratoForm forma = 
            (PrecioCancelacionContratoForm)form;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }
        if ("inserta".equals(forma.getAxn())) {
            CancelContractPriceVO voTmp = 
                (CancelContractPriceVO)buildRowForInsert(forma, request);
            if (CancelContractPriceDAO.diametrosValidacion(voTmp.getDmtId())) {
                request.setAttribute("validaDiametro", 
                                     Constants.VALIDA_DIAMETRO);
                return "editRow";
            } else
                insert(voTmp, null);
            request.setAttribute("buscarConcepto", "OK");
            sRet = "editRow";
        }
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CancelContractPriceDAO.insert((CancelContractPriceVO)doRow, conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = CancelContractPriceDAO.deleteMany(doList, conGlobal);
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
CancelContractPriceDAO.update((CancelContractPriceVO)doRow, (CancelContractPriceVO)doFilter, 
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
                    (DataObject)CancelContractPriceDAO.select((CancelContractPriceVO)doFilter, 
                                                              (CancelContractPriceDO)null, 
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
CancelContractPriceDAO.selectContrato((CancelContractPriceVO)doFilter, 
                                      "p.dmt_id,p.con_id");
        } catch (SQLException e) {
            throw new SCAException(e);

        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {
        PrecioCancelacionContratoForm forma = 
            (PrecioCancelacionContratoForm)form;
        CancelContractPriceVO doRow = new CancelContractPriceVO();


        String sTmp = null;
        if ((sTmp = forma.getDmtId4e()) != null && sTmp.length() != 0)
            doRow.setDmtId(Long.parseLong(sTmp));
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));

        return doRow;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {
        PrecioCancelacionContratoForm forma = 
            (PrecioCancelacionContratoForm)form;
        CancelContractPriceVO doRow = new CancelContractPriceVO();


        String sTmp = null;
        if ((sTmp = forma.getConId4e()) != null && sTmp.length() != 0)
            doRow.setConId(Long.parseLong(sTmp));
        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CancelContractPriceDO doFilter = new CancelContractPriceDO();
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
        PrecioCancelacionContratoForm forma = 
            (PrecioCancelacionContratoForm)form;
        CancelContractPriceVO doRow = new CancelContractPriceVO();

        String sTmp = null;

        if ((sTmp = forma.getConId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setConId(Long.parseLong(sTmp));
        if ((sTmp = forma.getDmtId()) != null && sTmp.length() != 0 && 
            !sTmp.equals("-1"))
            doRow.setDmtId(Long.parseLong(sTmp));
        return doRow;
    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {
        String[] ids = form.getCbId();
        CancelContractPriceVO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CancelContractPriceVO();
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
        CancelContractPriceVO doRow = new CancelContractPriceVO();
        PrecioCancelacionContratoForm forma = 
            (PrecioCancelacionContratoForm)form;
        // doRow.setDmtId(Long.parseLong(forma.getDmtId4e()));
        doRow.setDmtId(Long.parseLong(forma.getDmtIdAux()));
        doRow.setConId(Long.parseLong(forma.getConIdAux()));
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CancelContractPriceVO doRow = (CancelContractPriceVO)sourceDO;
        PrecioCancelacionContratoForm forma = 
            (PrecioCancelacionContratoForm)form;
        //forma.setConId4e(Long.toString(doRow.getConId()));
        //forma.setDmtId4e(Long.toString(doRow.getDmtId()));
        forma.setConIdAux(Long.toString(doRow.getConId()));
        forma.setDmtIdAux(Long.toString(doRow.getDmtId()));


    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);

        CatDiameterDO diTmp = new CatDiameterDO();
        diTmp.setDmtDescription("");
        diTmp.setDmtId(-1);
        List lTmpDiametros = CancelContractPriceDAO.getDiametro();
        lTmpDiametros.add(0, diTmp);
        sesion.setAttribute("diametro", (Object)lTmpDiametros);


        CatConceptsDO coTmp = new CatConceptsDO();
        coTmp.setConDescription("");
        coTmp.setConId(-1);
        List lTmpCon = CancelContractPriceDAO.getConcepto();
        lTmpCon.add(0, coTmp);
        sesion.setAttribute("concepto", (Object)lTmpCon);

        if (sesion.getAttribute("diametro.edit") == null) {
            List lTmp = CancelContractPriceDAO.getDiametroEdit();
            sesion.setAttribute("diametro.edit", (Object)lTmp);
        }
        if (sesion.getAttribute("concepto.edit") == null) {
            List lTmp = CancelContractPriceDAO.getConceptoEdit();
            sesion.setAttribute("concepto.edit", (Object)lTmp);
        }
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}
