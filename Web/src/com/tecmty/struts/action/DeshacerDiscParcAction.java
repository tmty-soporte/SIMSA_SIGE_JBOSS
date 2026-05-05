package com.tecmty.struts.action;

import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DataObject;
import com.tecmty.mngr.DeshacerMngr;
import com.tecmty.mngr.DiscountsMngr;
import com.tecmty.struts.form.DeshacerDiscParcForm;
import com.tecmty.struts.form.FormBase;
import com.tecmty.util.Pager;

import java.io.IOException;

import java.sql.Connection;

import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;


public class DeshacerDiscParcAction extends ActionBase {

    private static Log log = LogFactory.getLog(AdmonCuentasAction.class);
    private static final String CAN_DISC = "DESHACER DESCUENTO EN PROCESO";


    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mensaje de debug: " + pager.getCurrentPage());
        }
        DeshacerDiscParcForm forma = (DeshacerDiscParcForm)form;
        HttpSession sesion = request.getSession();
        UserSession user = getUser(request);

        if (forma.getAxn() == null || "".equals(forma.getAxn())) {
        }
        if ("unDoDiscount".equals(forma.getAxn())) {
            if (DiscountsMngr.getStatusById(forma.getDiscId(),CAN_DISC).equals("")) {
                try {
                    DiscountsMngr.insertStatusById(forma.getDiscId(),CAN_DISC);
                    request.setAttribute("msjDisc", 
                                         DeshacerMngr.undoDiscount(forma.getDiscId(), user.getUserId(), "",request));
                } catch (Exception e) {
                    request.setAttribute("msjDisc", "Error");
                } finally {
                    DiscountsMngr.deleteStatusById(forma.getDiscId(),CAN_DISC);
                }
            } else {
                request.setAttribute("errorStatus", 
                                     "Se encuetra deshaciendo del descuento");
            }
            sRet = "success";
        }
        if ("undoPartiality".equals(forma.getAxn())) {
            request.setAttribute("msjParc", 
                                 DeshacerMngr.undoPartialities(forma.getHparId(), 
                                                               "", 
                                                               user.getUserId()));
            sRet = "success";
        }
        return sRet;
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
        return null;
    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) throws SCAException {
        return null;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) throws SCAException {
        return null;
    }

    protected DataObject buildRowForInsert(FormBase form, 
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
    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }

}
