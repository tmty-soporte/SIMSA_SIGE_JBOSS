package com.tecmty.struts.action;

import com.tecmty.Constants;
import com.tecmty.SCAException;
import com.tecmty.bc.UserSession;
import com.tecmty.db.DBConnector;
import com.tecmty.db.DataObject;
import com.tecmty.db.bean.CatLevelsDiscountsDO;
import com.tecmty.db.bean.CatLevelsDiscountsUsersDO;
import com.tecmty.db.bean.CatLevelsDiscountsUsersVO;
import com.tecmty.db.bean.UsersDO;
import com.tecmty.db.dao.CatLevelsDiscountsUsersDAO;
import com.tecmty.db.dao.UsersDAO;
import com.tecmty.struts.form.CatNivelesDescuentosUsuariosForm;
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


public class CatNivelesDescuentosUsuariosAction extends ActionBase {
    private static Log log = LogFactory.getLog(TypePermissionsAction.class);

    public String doAction(ActionMapping mapping, ActionForm form, 
                           HttpServletRequest request, 
                           HttpServletResponse response, 
                           Pager pager) throws IOException, ServletException, 
                                               SCAException {
        String sRet = "success";

        CatNivelesDescuentosUsuariosForm forma = 
            (CatNivelesDescuentosUsuariosForm)form;
        if (pager != null) {
            pager.setPager(null);
            log.debug("mi mnensaje de debug: " + pager.getCurrentPage());
        }


        if ("edit.descuento".equals(forma.getAxn())) {
            String cbId = forma.getCbId()[0];
            String userId = cbId.split("_")[1];
            List lRet = CatLevelsDiscountsUsersDAO.getDescuentosEdit(userId);
            CatLevelsDiscountsUsersVO voTmp = 
                (CatLevelsDiscountsUsersVO)lRet.get(0);
            request.setAttribute("discountEdit", voTmp);
            do2form4edit(voTmp, forma);
            forma.setAxn("update");
            
            sRet = "editRow";
        }
        
       
        
        
     
        return sRet;
    }

    protected int insert(DataObject doRow, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        Connection con = conGlobal;
        try {
            if (con == null) {
                con = 
DBConnector.getConnectionReadCommitted(Constants.URL_STR, Constants.DO_SCHEMA, 
                                       Constants.PASSWORD, 
                                       Constants.DATASOURCE_NAME, 
                                       Constants.DATA_SOURCE_CONNECTION, 
                                       Constants.DRIVER);
                con.setAutoCommit(false);
            }
            CatLevelsDiscountsUsersDO doTmp = 
                CatLevelsDiscountsUsersDAO.getDiscountsRows((CatLevelsDiscountsUsersVO)doRow);
            if (doTmp != null)

            {
                iRet = CatLevelsDiscountsUsersDAO.insert(doTmp, con);
            }

            con.commit();
            return 1;
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException el) {
                throw new SCAException(el);
            }
            log.error(e.getMessage());
        } finally {
            con = null;
        }
        return iRet;
    }

    protected int deleteMany(List doList, 
                             Connection conGlobal) throws SCAException {
        int iRet = 0;
        try{
            iRet = CatLevelsDiscountsUsersDAO.deleteMany(doList, conGlobal);
        }catch(SQLException e){
            throw new SCAException(e);
        }
        return iRet;
    }

    protected int update(DataObject doRow, DataObject doFilter, 
                         Connection conGlobal) throws SCAException {
        int iRet = 0;
        try {
            iRet = 
CatLevelsDiscountsUsersDAO.update((CatLevelsDiscountsUsersDO)doRow, 
                                  (CatLevelsDiscountsUsersDO)doFilter, 
                                  conGlobal);
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return iRet;
    }

    protected DataObject edit(DataObject doFilter, 
                              Connection conGlobal) throws SCAException {
        DataObject doRet = null;

        return doRet;
    }

    protected List find(DataObject doFilter, 
                        Connection conGlobal) throws SCAException {
        List lRet = null;
        try {
            lRet = 
CatLevelsDiscountsUsersDAO.getDescuentos(doFilter, "c.name,c.lastname1,c.lastname2");
        } catch (SQLException e) {
            throw new SCAException(e);
        }
        return lRet;
    }

    protected DataObject buildRowForInsert(FormBase form, 
                                           HttpServletRequest request) {

        CatLevelsDiscountsUsersVO doRow = new CatLevelsDiscountsUsersVO();
        CatNivelesDescuentosUsuariosForm forma = 
            (CatNivelesDescuentosUsuariosForm)form;

        String sTmp = null;
        if ((sTmp = forma.getUserId4e()) != null && sTmp.length() != 0)
            doRow.setUserId(sTmp);
        if ((sTmp = forma.getLdiscId4e()) != null && sTmp.length() != 0)
            doRow.setLdiscId(Long.parseLong(sTmp));

        if (!CatLevelsDiscountsUsersDAO.getValidacion(doRow.getUserId())) {
            return doRow;
        } else {
            request.setAttribute("validaDescuento", 
                                 Constants.DESCUENTOS_USUARIOS);
            return null;
        }


    }

    protected DataObject buildRowForUpdate(FormBase form, 
                                           HttpServletRequest request) {

        CatLevelsDiscountsUsersDO doRow = new CatLevelsDiscountsUsersDO();
        CatNivelesDescuentosUsuariosForm forma = 
            (CatNivelesDescuentosUsuariosForm)form;

        String sTmp = null;
        if ((sTmp = forma.getLdiscId4e()) != null && sTmp.length() != 0)
            doRow.setLdiscId(Long.parseLong(sTmp));

        return doRow;
    }

    protected List buildRowsForDelete(FormBase form, 
                                      HttpServletRequest request) throws SCAException {
        List lRet = new ArrayList();
        String[] ids = form.getCbId();
        for (int i = 0; i < ids.length; i++) {
            CatLevelsDiscountsUsersDO doFilter = new CatLevelsDiscountsUsersDO();
            
            try {
                //doFilter.buildPk(ids[i]);
                long lDiscId  = Long.parseLong(ids[i].split("_")[0]);
                String userId  = (ids[i].split("_")[1]);
                doFilter.setLdiscId(lDiscId);
                doFilter.setUserId(userId);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new SCAException("NO_ROW_SELECTED");
            }
            lRet.add(doFilter);
        }
        return lRet;
        }

    protected DataObject buildFilterForFind(FormBase form, 
                                            HttpServletRequest request) { //buildfilter->buildfilterforfind

        CatLevelsDiscountsUsersVO doRow = new CatLevelsDiscountsUsersVO();
        CatNivelesDescuentosUsuariosForm forma = 
            (CatNivelesDescuentosUsuariosForm)form;

        String sTmp = null;
        if ((sTmp = forma.getName()) != null && sTmp.length() != 0)
            doRow.setName(sTmp);
        if ((sTmp = forma.getLastName1()) != null && sTmp.length() != 0)
            doRow.setLastName1(sTmp);
        if ((sTmp = forma.getLastName2()) != null && sTmp.length() != 0)
            doRow.setLastName2(sTmp);
        if ((sTmp = forma.getLdiscId()) != null && !sTmp.equals(" "))
            doRow.setLdiscId(Long.parseLong(sTmp));
        return doRow;


    }

    protected DataObject buildRowForEdit(FormBase form, 
                                         HttpServletRequest request) throws SCAException {

        String[] ids = form.getCbId();
        CatLevelsDiscountsUsersDO doRow = null;
        for (int i = 0; i < ids.length; i++) {
            doRow = new CatLevelsDiscountsUsersDO();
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

        CatLevelsDiscountsUsersDO doRow = new CatLevelsDiscountsUsersDO();
        CatNivelesDescuentosUsuariosForm forma = (CatNivelesDescuentosUsuariosForm)form;
        
        doRow.setLdiscId(Long.parseLong(forma.getLdiscIdAux()));
        doRow.setUserId(forma.getUserIdAux());
        return doRow;
    }

    /**
     * @param sourceDO
     * @param form
     */
    protected void do2form4edit(DataObject sourceDO, FormBase form) {
        CatLevelsDiscountsUsersDO doTmp = (CatLevelsDiscountsUsersDO)sourceDO;
        CatNivelesDescuentosUsuariosForm forma = 
            (CatNivelesDescuentosUsuariosForm)form;
        forma.setUserId4e(doTmp.getUserId());
        forma.setUserIdAux(doTmp.getUserId());
        forma.setLdiscIdAux(Long.toString(doTmp.getLdiscId()));
        forma.setLdiscId4e(Long.toString(doTmp.getLdiscId()));
    }

    protected void setCombos(HttpSession sesion, HttpServletRequest request, 
                             FormBase form) {
        super.setCombos(sesion, request, form);
        if (sesion.getAttribute("descuentos.DESCUENTOS") == null) {
            CatLevelsDiscountsDO doTmp = new CatLevelsDiscountsDO();
            List lTmp = CatLevelsDiscountsUsersDAO.getTipoDescuento();
            doTmp.setLdiscDescription("");
            sesion.setAttribute("descuentos.DESCUENTOS", (Object)lTmp);
        }
        if (sesion.getAttribute("descuentos.DESC") == null) {
            CatLevelsDiscountsDO doTmp = new CatLevelsDiscountsDO();
            List lTmp = CatLevelsDiscountsUsersDAO.getTipoDescuento();
            doTmp.setLdiscDescription("");
            doTmp.setLdiscId(-1);
            lTmp.add(0, doTmp);
            sesion.setAttribute("descuentos.DESC", (Object)lTmp);
        }

        if (sesion.getAttribute("name.EDIT") == null) {

            UsersDO doOrder = new UsersDO();
            List lTmp = UsersDAO.getUsuarios();
            doOrder.setName("");
            sesion.setAttribute("name.EDIT", (Object)lTmp);
        }


    }

    protected boolean tieneAcceso(UserSession user) {
        user.getPermisos("");
        return true;
    }
}
